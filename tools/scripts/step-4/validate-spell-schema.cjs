const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const Ajv2020 = require('ajv/dist/2020').default;

const workspace = path.resolve(__dirname, '../../..');
const schemaDirectory = path.join(workspace, 'src/main/resources/schemas');
const exampleDirectory = path.join(workspace, 'datasets/step-4/phase-2/spell');
const commonSchema = JSON.parse(fs.readFileSync(path.join(schemaDirectory, 'common/schema.json'), 'utf8'));
const spellSchema = JSON.parse(fs.readFileSync(path.join(schemaDirectory, 'spell/schema.json'), 'utf8'));
const referenceContract = JSON.parse(fs.readFileSync(path.join(__dirname, 'spell-local-reference-contract.json'), 'utf8'));
const ajv = new Ajv2020({ allErrors: true, strict: true, strictRequired: false, validateSchema: true });

assert.equal(ajv.validateSchema(commonSchema), true, 'Common schema must be valid');
assert.equal(ajv.validateSchema(spellSchema), true, 'Spell schema must be valid');
ajv.addSchema(commonSchema);
const validateSpell = ajv.compile(spellSchema);

const localIdPattern = /^[a-z][a-z0-9-]{0,63}$/;
function readJson(filePath) {
    return JSON.parse(fs.readFileSync(filePath, 'utf8'));
}

function register(ids, id, type, location) {
    if (typeof id !== 'string' || !localIdPattern.test(id)) {
        return `Invalid local id at ${location}`;
    }
    if (ids.has(id)) {
        return `Duplicate local id "${id}" at ${location}; first declared at ${ids.get(id).location}`;
    }
    ids.set(id, { type, location });
    return null;
}

function allLocalIdError(value, seen = new Map(), location = '$') {
    if (Array.isArray(value)) {
        for (const [index, child] of value.entries()) {
            const error = allLocalIdError(child, seen, `${location}[${index}]`);
            if (error) return error;
        }
        return null;
    }
    if (!value || typeof value !== 'object') return null;
    if (typeof value.id === 'string' && localIdPattern.test(value.id)) {
        if (seen.has(value.id)) return `Duplicate local id "${value.id}" at ${location}.id; first declared at ${seen.get(value.id)}`;
        seen.set(value.id, `${location}.id`);
    }
    for (const [key, child] of Object.entries(value)) {
        const error = allLocalIdError(child, seen, `${location}.${key}`);
        if (error) return error;
    }
    return null;
}

function pathMatches(document, pathPattern) {
    const tokens = pathPattern.match(/\$|(?:\.[^.[\]]+)|\[\*\]/g) || [];
    let matches = [{ value: document, location: '$' }];
    for (const token of tokens.slice(1)) {
        const next = [];
        for (const match of matches) {
            if (token === '[*]') {
                if (Array.isArray(match.value)) {
                    match.value.forEach((value, index) => next.push({ value, location: `${match.location}[${index}]` }));
                }
                continue;
            }
            const key = token.slice(1);
            if (match.value && typeof match.value === 'object' && Object.hasOwn(match.value, key)) {
                next.push({ value: match.value[key], location: `${match.location}.${key}` });
            }
        }
        matches = next;
    }
    return matches;
}

function registerDeclaredIds(document) {
    const ids = new Map();
    for (const declaration of referenceContract.declarations) {
        for (const match of pathMatches(document, declaration.path)) {
            const node = match.value;
            if (!node || typeof node !== 'object' || Array.isArray(node) || !node.id) continue;
            const type = declaration.typeByKind
                ? declaration.typeByKind[node.kind] || declaration.typeByKind.default
                : declaration.type;
            const error = register(ids, node.id, type, `${match.location}.id`);
            if (error) return { error, ids };
        }
    }
    return { error: null, ids };
}

function declaredNodesOfType(document, expectedType) {
    const nodes = [];
    for (const declaration of referenceContract.declarations) {
        for (const match of pathMatches(document, declaration.path)) {
            const node = match.value;
            if (!node || typeof node !== 'object' || Array.isArray(node) || !node.id) continue;
            const type = declaration.typeByKind
                ? declaration.typeByKind[node.kind] || declaration.typeByKind.default
                : declaration.type;
            if (type === expectedType) nodes.push(node);
        }
    }
    return nodes;
}

function schemaLocalSites(schema) {
    const sites = [];
    const referenceableDefinitions = new Set([
        'areaGeometry', 'areaUse', 'effectApplication', 'effectOutcome', 'effectPayload', 'entityProcedure',
        'interactionPolicy', 'lifecycle', 'lifecycleUse', 'localReference', 'mechanicSelection', 'orderedSequence', 'repeatSchedule',
        'resolution', 'resolutionUse', 'resourceRule', 'scalingRule', 'simpleTrigger', 'simpleTriggerUse',
        'spellDelivery', 'spellRange', 'tableOutcome', 'targetSelector', 'targetingDefinition', 'targetingUse',
        'trigger', 'triggerUse'
    ]);
    function visit(node, pointer = '#') {
        if (Array.isArray(node)) {
            node.forEach((value, index) => visit(value, `${pointer}/${index}`));
            return;
        }
        if (!node || typeof node !== 'object') return;
        const referenceName = typeof node.$ref === 'string' ? node.$ref.split('/').at(-1) : null;
        if (node.$ref === '#/$defs/localId' || node.$ref === '#/$defs/localReference' ||
            referenceableDefinitions.has(referenceName)) {
            sites.push(pointer);
        }
        for (const [key, value] of Object.entries(node)) {
            visit(value, `${pointer}/${key.replace(/~/g, '~0').replace(/\//g, '~1')}`);
        }
    }
    visit(schema);
    return sites.sort();
}

function referenceContractCoverageError() {
    const actual = schemaLocalSites(spellSchema);
    const declared = [...referenceContract.schemaSites].sort();
    const missing = actual.filter(site => !declared.includes(site));
    const stale = declared.filter(site => !actual.includes(site));
    if (missing.length || stale.length) {
        return `Local-reference contract/schema mismatch; undeclared schema sites: ${missing.join(', ') || '(none)'}; stale contract sites: ${stale.join(', ') || '(none)'}`;
    }
    return null;
}

function referenceError(document) {
    const contractCoverageError = referenceContractCoverageError();
    if (contractCoverageError) return contractCoverageError;
    const duplicate = allLocalIdError(document);
    if (duplicate) return duplicate;
    const { ids, error } = registerDeclaredIds(document);
    if (error) return error;
    const references = referenceContract.references.flatMap(reference => pathMatches(document, reference.path)
        .filter(match => typeof match.value === 'string')
        .map(match => ({ id: match.value, expectedType: reference.type, location: match.location })));
    for (const reference of references) {
        const target = ids.get(reference.id);
        if (!target) return `Unresolved local reference "${reference.id}" at ${reference.location}`;
        if (reference.expectedType && target.type !== reference.expectedType) {
            return `Type-incompatible reference "${reference.id}" at ${reference.location}: expected ${reference.expectedType}, found ${target.type}`;
        }
    }
    return null;
}

function allEffects(document) {
    const effects = [];
    const mechanics = document.mechanics || {};
    for (const effect of mechanics.effects || []) {
        if (effect.kind === 'orderedEffects' || effect.kind === 'conditionalRepeat') continue;
        effects.push(effect);
    }
    for (const policy of mechanics.interactionPolicies || []) {
        for (const layer of policy.orderedLayers || []) effects.push(...(layer.effects || []));
    }
    return effects;
}

function outcomePayloads(effect) {
    return (effect.outcomes || []).flatMap((outcome, outcomeIndex) => (outcome.effects || []).map((payload, payloadIndex) => ({
        effect,
        outcome,
        outcomeIndex,
        payload,
        payloadIndex
    })));
}

function allEffectApplications(document) {
    return allEffects(document).filter(effect => effect.kind !== 'conditionalRepeat' && effect.kind !== 'orderedEffects');
}

function decimalParts(value) {
    if (typeof value !== 'number' || !Number.isFinite(value)) return null;
    const match = String(value).toLowerCase().match(/^(-?)(\d+)(?:\.(\d*))?(?:e([+-]?\d+))?$/);
    if (!match) return null;
    const fraction = match[3] || '';
    const exponent = Number(match[4] || 0);
    let scale = fraction.length - exponent;
    let coefficient = BigInt(`${match[1]}${match[2]}${fraction}`);
    if (scale < 0) {
        coefficient *= 10n ** BigInt(-scale);
        scale = 0;
    }
    return { coefficient, scale };
}

function scaledValue(value, scale, unitFactor) {
    const parts = decimalParts(value);
    if (!parts || parts.scale > scale) return null;
    return parts.coefficient * unitFactor * (10n ** BigInt(scale - parts.scale));
}

function positiveModulo(value, modulus) {
    const remainder = value % modulus;
    return remainder < 0n ? remainder + modulus : remainder;
}

function greatestCommonDivisor(left, right) {
    let a = left < 0n ? -left : left;
    let b = right < 0n ? -right : right;
    while (b !== 0n) {
        [a, b] = [b, a % b];
    }
    return a;
}

function modularInverse(value, modulus) {
    let oldR = value;
    let r = modulus;
    let oldS = 1n;
    let s = 0n;
    while (r !== 0n) {
        const quotient = oldR / r;
        [oldR, r] = [r, oldR - quotient * r];
        [oldS, s] = [s, oldS - quotient * s];
    }
    return positiveModulo(oldS, modulus);
}

function intersectProgressions(progressions) {
    let residue = progressions[0].start;
    let modulus = progressions[0].step;
    for (const progression of progressions.slice(1)) {
        const divisor = greatestCommonDivisor(modulus, progression.step);
        const difference = progression.start - residue;
        if (difference % divisor !== 0n) return null;
        const reducedModulus = modulus / divisor;
        const reducedStep = progression.step / divisor;
        const multiplier = reducedStep === 1n
            ? 0n
            : positiveModulo((difference / divisor) * modularInverse(reducedModulus, reducedStep), reducedStep);
        const combinedModulus = modulus * reducedStep;
        residue = positiveModulo(residue + modulus * multiplier, combinedModulus);
        modulus = combinedModulus;
    }
    return { residue, modulus };
}

function areaDimensionDomain(dimension, scale, unitFactor) {
    if (dimension.kind === 'boundedChoice') {
        const lower = scaledValue(dimension.minimum, scale, unitFactor);
        const upper = scaledValue(dimension.maximum, scale, unitFactor);
        const step = dimension.increment === undefined
            ? null
            : scaledValue(dimension.increment, scale, unitFactor);
        return { lower, upper, progression: step === null ? null : { start: lower, end: upper, step } };
    }

    const amount = scaledValue(dimension.amount, scale, unitFactor);
    switch (dimension.comparison || 'exactly') {
        case 'atLeast':
            return { lower: amount, upper: null, progression: null };
        case 'atMost':
            return { lower: 0n, upper: amount, progression: null };
        default:
            return { lower: amount, upper: amount, progression: null };
    }
}

function equalityComponentError(geometry, names, location) {
    const groupLocation = `${location}.dimensionConstraints`;
    const dimensions = geometry.dimensions || {};
    const selected = names.map(name => dimensions[name]);
    const units = selected.map(dimension => dimension.unit);
    const recognizedFactors = { inches: 1n, feet: 12n, miles: 63360n };
    const allRecognized = units.every(unit => Object.hasOwn(recognizedFactors, unit));
    const sameUnit = units.every(unit => unit === units[0]);
    if (!allRecognized && !sameUnit) {
        return `Equality component has incompatible units at ${groupLocation}`;
    }

    const values = selected.flatMap(dimension => dimension.kind === 'boundedChoice'
        ? [dimension.minimum, dimension.maximum, ...(dimension.increment === undefined ? [] : [dimension.increment])]
        : [dimension.amount]);
    const scale = Math.max(...values.map(value => decimalParts(value)?.scale ?? 0));
    const domains = selected.map(dimension => areaDimensionDomain(
        dimension,
        scale,
        allRecognized ? recognizedFactors[dimension.unit] : 1n
    ));
    const lower = domains.reduce((value, domain) => domain.lower > value ? domain.lower : value, domains[0].lower);
    const finiteUpperBounds = domains.map(domain => domain.upper).filter(value => value !== null);
    const upper = finiteUpperBounds.reduce((value, bound) => bound < value ? bound : value, finiteUpperBounds[0] ?? null);
    if (upper !== null && lower > upper) {
        return `Equality component has no compatible selectable value at ${groupLocation}`;
    }

    const progressions = domains.map(domain => domain.progression).filter(Boolean);
    if (progressions.length === 0) return null;

    const intersection = intersectProgressions(progressions);
    if (!intersection) return `Equality component has no compatible selectable value at ${groupLocation}`;
    const { residue, modulus } = intersection;
    const steps = lower <= residue ? 0n : (lower - residue + modulus - 1n) / modulus;
    const candidate = residue + steps * modulus;
    if (upper !== null && candidate > upper) {
        return `Equality component has no compatible selectable value at ${groupLocation}`;
    }
    return null;
}

function equalityGroupsError(geometry, groups, location) {
    const dimensions = geometry.dimensions || {};
    const parents = new Map();
    const find = name => {
        if (!parents.has(name)) parents.set(name, name);
        const parent = parents.get(name);
        if (parent !== name) parents.set(name, find(parent));
        return parents.get(name);
    };
    const union = (left, right) => {
        const leftRoot = find(left);
        const rightRoot = find(right);
        if (leftRoot !== rightRoot) parents.set(rightRoot, leftRoot);
    };

    for (const group of groups) {
        for (const name of group.dimensions) {
            if (!Object.hasOwn(dimensions, name)) {
                return `Equality group references missing dimension "${name}" at ${location}.dimensionConstraints`;
            }
        }
        for (const name of group.dimensions.slice(1)) union(group.dimensions[0], name);
    }

    const components = new Map();
    for (const name of parents.keys()) {
        const root = find(name);
        if (!components.has(root)) components.set(root, []);
        components.get(root).push(name);
    }
    for (const names of components.values()) {
        if (names.length < 2) continue;
        const error = equalityComponentError(geometry, names, location);
        if (error) return error;
    }
    return null;
}

function areaDimensionError(value, location = '$') {
    if (Array.isArray(value)) {
        for (const [index, child] of value.entries()) {
            const error = areaDimensionError(child, `${location}[${index}]`);
            if (error) return error;
        }
        return null;
    }
    if (!value || typeof value !== 'object') return null;

    if (value.kind === 'bounded' && typeof value.unit === 'string' && value.unit.startsWith('square-') &&
        value.minimum !== undefined && value.maximum !== undefined && value.minimum > value.maximum) {
        return `Bounded area measure minimum exceeds maximum at ${location}`;
    }

    if (value.dimensions && typeof value.dimensions === 'object' && !Array.isArray(value.dimensions)) {
        for (const [name, dimension] of Object.entries(value.dimensions)) {
            if (dimension?.kind === 'boundedChoice' && dimension.minimum > dimension.maximum) {
                return `Bounded area dimension minimum exceeds maximum at ${location}.dimensions.${name}`;
            }
        }
        const equalityError = equalityGroupsError(value, value.dimensionConstraints || [], location);
        if (equalityError) return equalityError;
    }

    for (const [key, child] of Object.entries(value)) {
        const error = areaDimensionError(child, `${location}.${key}`);
        if (error) return error;
    }
    return null;
}

function areaGeometryVariants(geometry) {
    if (geometry?.kind !== 'choice') return [geometry];
    return (geometry.options || []).flatMap(option => areaGeometryVariants(option.geometry));
}

function equalityDimensionComponents(geometry) {
    const parents = new Map();
    const find = name => {
        if (!parents.has(name)) parents.set(name, name);
        const parent = parents.get(name);
        if (parent !== name) parents.set(name, find(parent));
        return parents.get(name);
    };
    for (const group of geometry.dimensionConstraints || []) {
        for (const name of group.dimensions.slice(1)) {
            const root = find(group.dimensions[0]);
            const other = find(name);
            if (root !== other) parents.set(other, root);
        }
        find(group.dimensions[0]);
    }
    const components = new Map();
    for (const name of parents.keys()) {
        const root = find(name);
        if (!components.has(root)) components.set(root, new Set());
        components.get(root).add(name);
    }
    return [...components.values()];
}

function scalingRuleError(document, ids) {
    const mechanics = document.mechanics || {};
    const effects = allEffects(document);
    const areas = declaredNodesOfType(document, 'area');
    const distanceFactors = { inches: 1, feet: 12, miles: 63360 };
    for (const [index, rule] of (mechanics.scalingAndResources || []).entries()) {
        const location = `$.mechanics.scalingAndResources[${index}]`;
        if (rule.kind === 'accumulatingMagnitude') {
            const target = ids.get(rule.effectRef);
            const effect = effects.find(candidate => candidate.id === rule.effectRef);
            if (!target || target.type !== 'effect' || !effect) {
                return `Accumulating magnitude must reference an effect at ${location}.effectRef`;
            }
            const payloads = (effect.outcomes || []).flatMap(outcome => outcome.effects || []);
            if (!payloads.some(payload => payload.kind === 'damage' || payload.kind === 'hitPointChange')) {
                return `Accumulating magnitude target must have a damage or hit-point effect at ${location}.effectRef`;
            }
            if (rule.increment?.unit !== 'hit-points' ||
                (rule.maximumMagnitude && rule.maximumMagnitude.unit !== 'hit-points')) {
                return `Accumulating magnitude increment and maximum must use hit-points at ${location}`;
            }
        }
        if (rule.kind !== 'upcastAreaDimension') continue;

        const target = ids.get(rule.areaRef);
        const area = areas.find(candidate => candidate.id === rule.areaRef);
        if (!target || target.type !== 'area' || !area) {
            return `Upcast area reference must identify an area at ${location}.areaRef`;
        }
        const incrementUnit = rule.increment?.unit;
        if (!Object.hasOwn(distanceFactors, incrementUnit)) {
            return `Upcast area increment must use a distance unit at ${location}.increment.unit`;
        }
        const incrementInches = rule.increment.amount * distanceFactors[incrementUnit];
        const selectedNames = new Set(rule.dimensions || []);
        const geometries = areaGeometryVariants(area.geometry);
        if (geometries.length === 0) {
            return `Upcast area has no geometry variants at ${location}.areaRef`;
        }
        for (const geometry of geometries) {
            const dimensions = geometry?.dimensions || {};
            for (const name of selectedNames) {
                const dimension = dimensions[name];
                if (!dimension) {
                    return `Upcast area dimension "${name}" does not exist at ${location}.dimensions`;
                }
                const bounded = dimension.kind === 'boundedChoice';
                if ((bounded && rule.dimensionPart === 'amount') ||
                    (!bounded && rule.dimensionPart !== 'amount')) {
                    return `Upcast dimension property "${rule.dimensionPart}" is incompatible with ${bounded ? 'bounded' : 'fixed'} dimension "${name}" at ${location}`;
                }
                if (!Object.hasOwn(distanceFactors, dimension.unit) ||
                    incrementInches / distanceFactors[dimension.unit] <= 0) {
                    return `Upcast area increment unit is incompatible with dimension "${name}" at ${location}`;
                }
            }
            for (const component of equalityDimensionComponents(geometry)) {
                const affected = [...component].filter(name => selectedNames.has(name));
                if (affected.length > 0 && affected.length !== component.size) {
                    return `Upcast area scaling would break an equality constraint at ${location}.dimensions`;
                }
                if (affected.length > 1 && component.size > 1) {
                    const parts = new Set(affected.map(() => rule.dimensionPart));
                    if (parts.size !== 1) {
                        return `Upcast area scaling applies incompatible properties within an equality constraint at ${location}.dimensions`;
                    }
                }
            }
        }
    }
    return null;
}

function focusedSemanticError(document) {
    const duplicate = allLocalIdError(document);
    if (duplicate) return duplicate;
    const { ids, error } = registerDeclaredIds(document);
    if (error) return error;
    const mechanics = document.mechanics || {};
    const resolutions = new Map(declaredNodesOfType(document, 'resolution').map(item => [item.id, item]));
    const triggers = new Map((mechanics.spatial?.triggers || []).filter(item => item.id).map(item => [item.id, item.trigger]));
    const canonical = value => Array.isArray(value)
        ? `[${value.map(canonical).join(',')}]`
        : value && typeof value === 'object'
            ? `{${Object.keys(value).sort().map(key => `${JSON.stringify(key)}:${canonical(value[key])}`).join(',')}}`
            : JSON.stringify(value);
    const resolveTrigger = use => use?.ref ? triggers.get(use.ref) : use;
    for (const effect of allEffects(document)) {
        const resolution = effect.resolution?.ref ? resolutions.get(effect.resolution.ref) : effect.resolution;
        const resultTypes = {
            savingThrow: ['success', 'failure'],
            abilityCheck: ['success', 'failure'],
            attackRoll: ['hit', 'miss', 'criticalHit'],
            automatic: ['automatic'],
            noRoll: ['automatic'],
            table: ['custom']
        };
        for (const outcome of effect.outcomes || []) {
            if (!resolution && outcome.result !== 'always') {
                return `Outcome "${outcome.result}" at effect ${effect.id || '(inline)'} requires a resolution`;
            }
            if (resolution && !resultTypes[resolution.kind]?.includes(outcome.result)) {
                return `Outcome "${outcome.result}" is incompatible with ${resolution.kind} at effect ${effect.id || '(inline)'}`;
            }
            if (outcome.result === 'custom') {
                const row = ids.get(outcome.customOutcomeRef);
                if (!row || row.type !== 'tableOutcome') {
                    return `Custom outcome at effect ${effect.id || '(inline)'} must reference a table outcome`;
                }
                if (resolution?.kind !== 'table' || !resolution.table.some(item => item.id === outcome.customOutcomeRef)) {
                    return `Custom outcome "${outcome.customOutcomeRef}" is not a row of the effect's table resolution`;
                }
            }
        }
        if (effect.lifecycle?.repeat && effect.trigger) {
            const repeats = resolveTrigger(effect.lifecycle.repeat.trigger);
            const effectTrigger = resolveTrigger(effect.trigger);
            if (repeats && effectTrigger && canonical(repeats) === canonical(effectTrigger)) {
                return `Effect ${effect.id || '(inline)'} duplicates its trigger in the lifecycle repeat schedule`;
            }
        }
    }
    function checkCounts(value, location = '$') {
        if (Array.isArray(value)) {
            for (const [index, child] of value.entries()) {
                const error = checkCounts(child, `${location}[${index}]`);
                if (error) return error;
            }
        } else if (value && typeof value === 'object') {
            if (value.count && Number.isInteger(value.count.minimum) && Number.isInteger(value.count.maximum) &&
                value.count.minimum > value.count.maximum) {
                return `Target count minimum exceeds maximum at ${location}.count`;
            }
            for (const [key, child] of Object.entries(value)) {
                const error = checkCounts(child, `${location}.${key}`);
                if (error) return error;
            }
        }
        return null;
    }
    return checkCounts(document) || areaDimensionError(document) || scalingRuleError(document, ids);
}

function causalMechanicsError(document) {
    const mechanics = document.mechanics || {};
    const effects = allEffectApplications(document);
    const effectsById = new Map(effects.filter(effect => effect.id).map(effect => [effect.id, effect]));
    const triggerRecords = mechanics.spatial?.triggers || [];
    const triggersById = new Map(triggerRecords.filter(item => item.id).map(item => [item.id, item.trigger]));
    const bindings = new Map();
    for (const record of triggerRecords) {
        for (const binding of record.trigger?.bindings || []) {
            bindings.set(binding.id, { ...binding, triggerId: record.id, trigger: record.trigger });
        }
    }
    const targetings = new Map(declaredNodesOfType(document, 'targeting').filter(item => item.id)
        .map(item => [item.id, item]));
    const lifecycles = new Map(declaredNodesOfType(document, 'lifecycle').filter(item => item.id)
        .map(item => [item.id, item]));
    const canonical = value => Array.isArray(value)
        ? `[${value.map(canonical).join(',')}]`
        : value && typeof value === 'object'
            ? `{${Object.keys(value).sort().map(key => `${JSON.stringify(key)}:${canonical(value[key])}`).join(',')}}`
            : JSON.stringify(value);
    const triggerRefs = use => {
        if (!use) return [];
        if (use.ref) return [use.ref];
        if (use.kind === 'anyOf') return (use.triggers || []).flatMap(triggerRefs);
        return [];
    };
    const allCausalTriggers = [];
    const visit = (value, location = '$') => {
        if (Array.isArray(value)) {
            value.forEach((child, index) => visit(child, `${location}[${index}]`));
        } else if (value && typeof value === 'object') {
            if (['effectOutcome', 'effectEvent', 'objectEvent', 'lifecycleEvent'].includes(value.kind)) {
                allCausalTriggers.push({ value, location });
            }
            for (const [key, child] of Object.entries(value)) visit(child, `${location}.${key}`);
        }
    };
    visit(mechanics);
    const declaredCausalTriggerSet = new Set(triggerRecords.map(record => record.trigger)
        .filter(trigger => ['effectOutcome', 'effectEvent', 'objectEvent', 'lifecycleEvent'].includes(trigger?.kind)));
    for (const { value: trigger, location } of allCausalTriggers) {
        if (trigger.bindings?.length && !declaredCausalTriggerSet.has(trigger)) {
            return `Event bindings must be declared on a spell-local spatial trigger at ${location}.bindings`;
        }
    }

    const hasDamagePayload = effect => outcomePayloads(effect).some(({ payload }) => payload.kind === 'damage');
    for (const record of triggerRecords) {
        const trigger = record.trigger;
        if (!['effectOutcome', 'effectEvent', 'objectEvent', 'lifecycleEvent'].includes(trigger?.kind)) continue;
        if (trigger.kind === 'effectOutcome') {
            const source = effectsById.get(trigger.effectRef);
            if (!source || !(source.outcomes || []).some(outcome => outcome.result === trigger.result)) {
                return `Causal outcome trigger "${record.id}" does not identify an outcome on its source effect`;
            }
        } else if (trigger.kind === 'effectEvent') {
            const source = effectsById.get(trigger.effectRef);
            if (!source) return `Causal effect event "${record.id}" references a missing effect`;
            if (trigger.event === 'damageApplied' || trigger.event === 'targetKilledByEffect' ||
                trigger.event === 'targetReachesHitPointThreshold') {
                if (!hasDamagePayload(source)) {
                    return `Causal event "${trigger.event}" at ${record.id} requires a damage effect`;
                }
            }
            for (const binding of trigger.bindings || []) {
                if (binding.role === 'eventActor' || binding.role === 'impactTarget' || binding.role === 'eventLocation') {
                    return `Binding role "${binding.role}" is incompatible with effect event at ${record.id}`;
                }
            }
            if (trigger.event === 'targetKilledByEffect' && !(trigger.bindings || []).some(binding =>
                binding.role === 'affectedTarget')) {
                return `targetKilledByEffect at ${record.id} must bind the affected target`;
            }
        } else if (trigger.kind === 'objectEvent') {
            if (!mechanics.spatial?.objects?.some(object => object.id === trigger.objectRef)) {
                return `Causal object event "${record.id}" references a missing spell object`;
            }
            for (const binding of trigger.bindings || []) {
                const validRole = trigger.event === 'touched' || trigger.event === 'moved'
                    ? ['eventActor', 'eventLocation'].includes(binding.role)
                    : ['impactTarget', 'eventLocation'].includes(binding.role);
                if (!validRole) return `Binding role "${binding.role}" is incompatible with ${trigger.event} at ${record.id}`;
            }
        } else if (!lifecycles.has(trigger.lifecycleRef)) {
            return `Causal lifecycle event "${record.id}" references a missing lifecycle`;
        }
    }

    const bindingUses = new Set();
    const bindingAvailableFor = (bindingRef, triggerUse, location) => {
        const binding = bindings.get(bindingRef);
        if (!binding) return `Binding reference "${bindingRef}" has no declared causal event binding at ${location}`;
        if (!triggerRefs(triggerUse).includes(binding.triggerId)) {
            return `Binding "${bindingRef}" is outside its causal trigger scope at ${location}`;
        }
        bindingUses.add(bindingRef);
        return null;
    };
    for (const effect of effects) {
        const targeting = effect.targeting?.ref ? targetings.get(effect.targeting.ref) : effect.targeting;
        if (targeting?.kind === 'boundParticipant') {
            const binding = bindings.get(targeting.bindingRef);
            if (!binding) return `Bound target references an undeclared event binding at effect ${effect.id || '(inline)'}`;
            if (binding.role === 'eventLocation') return `Location binding cannot be used as a creature or object target at effect ${effect.id}`;
            if (targeting.eligibility && canonical(targeting.eligibility) !== canonical(binding.eligibility || [])) {
                return `Bound target eligibility changes its source binding at effect ${effect.id}`;
            }
            const error = bindingAvailableFor(targeting.bindingRef, effect.trigger, `effect ${effect.id || '(inline)'}.targeting`);
            if (error) return error;
        }
        for (const [outcomeIndex, outcome] of (effect.outcomes || []).entries()) {
            for (const [actionIndex, action] of (outcome.optionalActions || []).entries()) {
                const location = `effect ${effect.id || '(inline)'}.outcomes[${outcomeIndex}].optionalActions[${actionIndex}]`;
                const actorBinding = bindings.get(action.actorBindingRef);
                if (!actorBinding || !['eventActor', 'affectedTarget'].includes(actorBinding.role)) {
                    return `Optional action actor binding at ${location} must identify an acting participant`;
                }
                const error = bindingAvailableFor(action.actorBindingRef, effect.trigger, location);
                if (error) return error;
                if (!mechanics.spatial?.objects?.some(object => object.id === action.objectRef)) {
                    return `Optional action references a missing spell object at ${location}`;
                }
            }
        }
    }
    for (const procedure of mechanics.entityProcedures || []) {
        if (!procedure.subjectBindingRef) continue;
        const binding = bindings.get(procedure.subjectBindingRef);
        if (!binding || binding.role !== 'affectedTarget') {
            return `Entity procedure "${procedure.id}" must reference an affected-target binding`;
        }
        const error = bindingAvailableFor(procedure.subjectBindingRef, procedure.trigger, `entity procedure ${procedure.id}`);
        if (error) return error;
    }
    for (const [bindingId] of bindings) {
        if (!bindingUses.has(bindingId)) return `Event binding "${bindingId}" has no consumer in its causal scope`;
    }

    for (const object of mechanics.spatial?.objects || []) {
        const creator = effectsById.get(object.createdByEffectRef);
        const createsObject = creator && outcomePayloads(creator).filter(({ payload }) =>
            payload.kind === 'objectChange' && payload.operation === 'create').length === 1;
        if (!createsObject) return `Spell object "${object.id}" must reference exactly one object-creation effect`;
        const lifecycle = lifecycles.get(object.lifecycleRef);
        if (!lifecycle || !['spell', 'objectInstance'].includes(lifecycle.owner)) {
            return `Spell object "${object.id}" must reference a spell-owned or object-owned lifecycle`;
        }
    }
    for (const { value, location } of allCausalTriggers) {
        if (value.kind === 'lifecycleEvent' && lifecycles.get(value.lifecycleRef)?.owner === 'objectInstance') {
            // Object termination remains object-local; it never implies spell termination.
            continue;
        }
        if (value.kind === 'objectEvent' && !mechanics.spatial?.objects?.some(object => object.id === value.objectRef)) {
            return `Object event references a missing object at ${location}`;
        }
    }

    const damageTypeSelections = new Map();
    for (const effect of effects) {
        for (const { outcome, payload, payloadIndex } of outcomePayloads(effect)) {
            const selection = payload.damageTypeSelection;
            if (!selection) continue;
            if (selection.effectRef !== effect.id || selection.outcome !== outcome.result ||
                selection.damagePayloadIndex !== payloadIndex || payload.kind !== 'damage') {
                return `Damage-type selection at effect ${effect.id} is not bound to its exact damage payload and outcome`;
            }
            const group = selectedDiceGroup(payload.roll, selection.damageDiceGroup, selection.diceGroupIndex);
            if (!group || group.die !== selection.die || selection.selectionCount > group.count) {
                return `Damage-type selection at effect ${effect.id} references an incompatible dice group`;
            }
            const sides = Number(selection.die.slice(1));
            const results = (selection.table || []).map(row => row.result);
            if (new Set(results).size !== results.length || results.length !== sides ||
                results.some(value => !Number.isInteger(value) || value < 1 || value > sides)) {
                return `Damage-type selection at effect ${effect.id} must map each result of ${selection.die} exactly once`;
            }
            const mappedTypes = new Set(selection.table.map(row => row.damageType));
            const rolledTypes = new Set(payload.roll.damageTypes || []);
            if (mappedTypes.size !== rolledTypes.size || [...mappedTypes].some(type => !rolledTypes.has(type))) {
                return `Damage-type selection at effect ${effect.id} must match the combined damage roll's damage types`;
            }
            damageTypeSelections.set(selection.id, selection);
        }
    }
    for (const effect of effects) {
        for (const outcome of effect.outcomes || []) {
            const empty = !(outcome.effects || []).length;
            if (!empty) continue;
            const consumedByCausalTrigger = triggerRecords.some(record => record.trigger?.kind === 'effectOutcome' &&
                record.trigger.effectRef === effect.id && record.trigger.result === outcome.result);
            const legitimateMiss = outcome.result === 'miss' &&
                (effect.resolution?.kind === 'attackRoll' || resolutionsKind(effect.resolution, document) === 'attackRoll');
            if (!(outcome.optionalActions || []).length && !consumedByCausalTrigger && !legitimateMiss) {
                return `Outcome "${outcome.result}" at effect ${effect.id || '(inline)'} is empty and has no valid causal consumer or optional permission`;
            }
        }
    }
    for (const repeat of mechanics.effects || []) {
        if (repeat.kind !== 'conditionalRepeat') continue;
        const effect = effectsById.get(repeat.effectRef);
        if (!effect || repeat.condition.effectRef !== repeat.effectRef) {
            return `Conditional repeat "${repeat.id}" must reference its repeated effect for both effect and condition`;
        }
        const outcome = (effect.outcomes || []).find(item => item.result === repeat.condition.outcome);
        if (!outcome) return `Conditional repeat "${repeat.id}" references a missing source outcome`;
        if (resolutionsKind(effect.resolution, document) !== 'attackRoll') {
            return `Conditional repeat "${repeat.id}" requires an attack resolution for a new attack roll`;
        }
        const payload = (outcome.effects || [])[repeat.condition.damagePayloadIndex];
        if (payload?.kind !== 'damage') return `Conditional repeat "${repeat.id}" does not identify a damage payload`;
        const group = selectedDiceGroup(payload.roll, repeat.condition.damageDiceGroup, repeat.condition.diceGroupIndex);
        if (!group || group.die !== repeat.condition.die || repeat.condition.count > group.count) {
            return `Conditional repeat "${repeat.id}" references an incompatible matching-dice group`;
        }
        if (repeat.targetRule.excludePreviouslyTargetedIn !== 'spellCast' ||
            repeat.targetRule.kind !== 'differentCreatureNearPreviousTarget') {
            return `Conditional repeat "${repeat.id}" must preserve source target exclusion for the casting`;
        }
    }
    for (const rule of mechanics.scalingAndResources || []) {
        if (!rule.damageTypeRef) continue;
        const selection = damageTypeSelections.get(rule.damageTypeRef);
        if (!selection || selection.effectRef !== rule.effectRef) {
            return `Scaling rule at effect ${rule.effectRef} references an incompatible damage-type selection`;
        }
    }

    const graph = new Map();
    const addEdge = (from, to) => {
        if (!graph.has(from)) graph.set(from, new Set());
        if (!graph.has(to)) graph.set(to, new Set());
        graph.get(from).add(to);
    };
    for (const record of triggerRecords) {
        const trigger = record.trigger;
        const to = `trigger:${record.id}`;
        if (trigger?.effectRef) addEdge(`effect:${trigger.effectRef}`, to);
        if (trigger?.objectRef) addEdge(`object:${trigger.objectRef}`, to);
        if (trigger?.lifecycleRef) addEdge(`lifecycle:${trigger.lifecycleRef}`, to);
    }
    for (const effect of effects) {
        for (const triggerId of triggerRefs(effect.trigger)) addEdge(`trigger:${triggerId}`, `effect:${effect.id || '(inline)'}`);
    }
    for (const procedure of mechanics.entityProcedures || []) {
        for (const triggerId of triggerRefs(procedure.trigger)) addEdge(`trigger:${triggerId}`, `procedure:${procedure.id}`);
    }
    for (const lifecycle of lifecycles.values()) {
        for (const end of lifecycle.ends || []) {
            if (end.kind === 'causalTriggerOccurs') addEdge(`trigger:${end.triggerRef}`, `lifecycle:${lifecycle.id}`);
        }
    }
    for (const object of mechanics.spatial?.objects || []) addEdge(`effect:${object.createdByEffectRef}`, `object:${object.id}`);
    const visiting = new Set();
    const visited = new Set();
    const hasCycle = node => {
        if (visiting.has(node)) return true;
        if (visited.has(node)) return false;
        visiting.add(node);
        for (const child of graph.get(node) || []) if (hasCycle(child)) return true;
        visiting.delete(node);
        visited.add(node);
        return false;
    };
    for (const node of graph.keys()) {
        if (hasCycle(node)) return 'Causal prerequisite graph contains a circular dependency; use the typed conditional-repeat structure for source-defined recurrence';
    }
    return null;
}

function selectedDiceGroup(roll, groupName, groupIndex) {
    if (!roll || roll.kind !== 'DAMAGE_ROLL') return null;
    if (groupName === 'base') return roll.base?.kind === 'DICE' ? roll.base : null;
    if (groupName === 'additionalDice' && Number.isInteger(groupIndex)) return roll.additionalDice?.[groupIndex] || null;
    return null;
}

function batchThreeMechanicsError(document) {
    const mechanics = document.mechanics || {};
    const { ids } = registerDeclaredIds(document);
    const selections = [
        ...(mechanics.effects || []).filter(item => item.kind === 'mechanicSelection').map(item => ({ item, owner: 'effect' })),
        ...(mechanics.interactionPolicies || []).filter(item => item.kind === 'mechanicSelection')
            .map(item => ({ item, owner: 'interactionPolicy' }))
    ];
    const candidateOwners = new Map();
    for (const { item: selection, owner } of selections) {
        if (selection.candidateCategory !== owner) {
            return `Mechanic selection ${selection.id} candidate category does not match its containing group`;
        }
        const candidateIds = [];
        const candidateKeys = new Set();
        for (const candidate of selection.candidates || []) {
            if (candidate.kind === 'sourceDefinedAlternative') {
                if (selection.candidateCategory !== 'effect' || candidate.category !== 'effect') {
                    return `Source-defined alternative in ${selection.id} is incompatible with its candidate category`;
                }
                const alternativeKey = `${candidate.kind}:${candidate.category}:${candidate.provider}`;
                if (candidateKeys.has(alternativeKey)) return `Mechanic selection ${selection.id} contains duplicate candidates`;
                candidateKeys.add(alternativeKey);
                continue;
            }
            if (candidate.kind !== selection.candidateCategory) {
                return `Candidate category in ${selection.id} does not match selection category ${selection.candidateCategory}`;
            }
            const id = candidate.effectRef?.ref || candidate.policyRef?.ref;
            const expected = candidate.kind;
            const target = ids.get(id);
            if (!target || target.type !== expected) {
                return `Candidate reference "${id}" in ${selection.id} is not a ${expected}`;
            }
            if (target.type === 'mechanicSelection' || target.type === 'conditionalRepeat') {
                return `Mechanic selection ${selection.id} cannot select another selection or repeat controller`;
            }
            const candidateKey = `${candidate.kind}:${id}`;
            if (candidateKeys.has(candidateKey)) return `Mechanic selection ${selection.id} contains duplicate candidates`;
            candidateKeys.add(candidateKey);
            candidateIds.push(id);
            const prior = candidateOwners.get(id);
            if (prior) return `Candidate ${id} is controlled by multiple mechanic selections (${prior} and ${selection.id})`;
            candidateOwners.set(id, selection.id);
            const candidateNode = declaredNodesOfType(document, expected).find(node => node.id === id);
            const candidateLifecycle = candidateNode?.lifecycle;
            const candidateLifecycleIdentity = candidateLifecycle?.ref || candidateLifecycle?.id;
            if (candidateLifecycle && candidateLifecycleIdentity !== selection.lifecycleRef?.ref) {
                return `Candidate ${id} lifecycle is incompatible with mechanic selection ${selection.id}`;
            }
        }
        if (new Set(candidateIds).size !== candidateIds.length) {
            return `Mechanic selection ${selection.id} contains duplicate candidates`;
        }
        if (!candidateIds.length && !(selection.candidates || []).some(item => item.kind === 'sourceDefinedAlternative')) {
            return `Mechanic selection ${selection.id} has no available candidates`;
        }
    }

    function walk(value, location = '$') {
        if (Array.isArray(value)) {
            for (const [index, item] of value.entries()) {
                const error = walk(item, `${location}[${index}]`);
                if (error) return error;
            }
            return null;
        }
        if (!value || typeof value !== 'object') return null;
        if (value.kind === 'damage' && value.damageTypeChoice) {
            const choice = value.damageTypeChoice;
            const types = value.roll?.damageTypes || [];
            if (choice.kind !== 'oneDamageTypeFromOwningRoll' || types.length < 2) {
                return `Damage type choice at ${location} must select from at least two types on its owning damage roll`;
            }
        }
        if (value.kind === 'damage' && value.exceptions) {
            for (const exception of value.exceptions) {
                if (exception.kind === 'passwordException' && exception.consequence !== 'exemptFromOwningDamageEffect') {
                    return `Password exception at ${location} must exempt only its owning damage effect`;
                }
                if (exception.kind === 'passwordException' && exception.condition !== 'speaksChosenPasswordAsEnteringArea') {
                    return `Password exception at ${location} has a condition incompatible with its owning damage effect`;
                }
            }
        }
        if (value.exceptions && value.kind && value.kind !== 'damage') {
            for (const exception of value.exceptions) {
                if (exception.kind === 'passwordException' && exception.consequence !== 'suppressOwningPolicy') {
                    return `Password exception at ${location} must suppress only its owning policy`;
                }
                if (exception.kind === 'passwordException' && exception.condition !== 'speaksChosenPasswordWithinFiveFeetOfAffectedObject') {
                    return `Password exception at ${location} has a condition incompatible with its owning policy`;
                }
            }
        }
        if (value.kind === 'travelRestriction') {
            for (const rule of value.crossingRules || []) {
                if (rule.interaction === 'planarTravel' && rule.direction && !rule.scope) {
                    return `Planar crossing at ${location} must preserve its source-defined or general access scope`;
                }
            }
        }
        for (const [key, child] of Object.entries(value)) {
            const error = walk(child, `${location}.${key}`);
            if (error) return error;
        }
        return null;
    }
    for (const areaConstraint of mechanics.spatial?.areaConstraints || []) {
        const areaRef = areaConstraint.areaRef?.ref;
        const area = ids.get(areaRef);
        if (!area || area.type !== 'area') return `Area constraint references an unknown area ${areaRef}`;
    }
    return walk(document);
}

function resolutionsKind(resolutionUse, document) {
    if (!resolutionUse) return null;
    if (!resolutionUse.ref) return resolutionUse.kind;
    return declaredNodesOfType(document, 'resolution').find(item => item.id === resolutionUse.ref)?.kind || null;
}

function validationError(document) {
    if (!validateSpell(document)) return `Schema: ${JSON.stringify(validateSpell.errors)}`;
    return spellIdentityError(document) || referenceError(document) || focusedSemanticError(document) ||
        causalMechanicsError(document) || batchThreeMechanicsError(document);
}

function spellIdentityError(document) {
    const match = document.id.match(/^spell:([a-z0-9]+(?:-[a-z0-9]+)*):/);
    const source = document.sourceMetadata.source;
    if (match[1] === 'test' && source === 'TEST') return null;
    if (match[1] !== source.toLowerCase()) {
        return `Spell ID source segment "${match[1]}" does not match source metadata "${source}"`;
    }
    return null;
}

const validDirectory = path.join(exampleDirectory, 'v1');
const invalidDirectory = path.join(exampleDirectory, 'invalid');
assert.equal(referenceContractCoverageError(), null, 'The explicit local-reference contract must cover every schema local-ID/reference site');
const validFiles = fs.readdirSync(validDirectory).filter(file => file.endsWith('.json')).sort();
const invalidFiles = fs.readdirSync(invalidDirectory).filter(file => file.endsWith('.json')).sort();
assert.ok(validFiles.length > 0, 'At least one valid example is required');
assert.ok(invalidFiles.length > 0, 'At least one invalid example is required');

for (const file of validFiles) {
    const document = readJson(path.join(validDirectory, file));
    assert.equal(validationError(document), null, `${file} must satisfy focused validation`);
}
for (const file of invalidFiles) {
    const document = readJson(path.join(invalidDirectory, file));
    const error = validationError(document);
    assert.ok(error, `${file} unexpectedly passed focused validation`);
    const diagnostic = {
        'ambiguous-eligibility-combination.json': { path: '/mechanics/entityProcedures/0/sourceEntity', keyword: 'required', missingProperty: 'eligibilityMode' },
        'contradictory-target-count.json': /Target count minimum exceeds maximum/,
        'dangling-local-reference.json': /Unresolved local reference/,
        'duplicate-local-id.json': /Duplicate local id/,
        'duplicate-repeat-trigger.json': /duplicates its trigger/,
        'incompatible-interaction-policy.json': { path: '/mechanics/interactionPolicies/0/operation', keyword: 'enum' },
        'resolution-outcome-mismatch.json': /incompatible with savingThrow/,
        'threshold-without-value.json': { path: '/mechanics/entityProcedures/0/lifecycle/ends/0', keyword: 'required', missingProperty: 'value' },
        'wrong-type-local-reference.json': /Type-incompatible reference/,
        'repeat-permanence-missing-location.json': { path: '/mechanics/timingAndLifecycles/0/repeat', keyword: 'required', missingProperty: 'locationConstraint' },
        'divination-target-ward-wrong-school.json': { path: '/mechanics/interactionPolicies/0/affectedSpellSchool', keyword: 'const' },
        'inline-reference-wrong-category.json': /Type-incompatible reference/,
        'duplicate-inline-declaration.json': /Duplicate local id/,
        'resource-use-dangling-effect.json': /Unresolved local reference/,
        'service-obligation-incomplete.json': { path: '/mechanics/entityProcedures/0/control/0/serviceObligation', keyword: 'required', missingProperty: 'harmLimit' },
        'tracking-concealment-incomplete.json': { path: '/mechanics/interactionPolicies/1/tracking', keyword: 'required', missingProperty: 'magicalTracking' },
        'barrier-crossing-missing-direction.json': { path: '/mechanics/interactionPolicies/2/orderedLayers/0/crossingRules/0', keyword: 'required', missingProperty: 'direction' },
        'single-barrier-without-crossing-rules.json': { path: '/mechanics/interactionPolicies/3', keyword: 'required', missingProperty: 'crossingRules' },
        'area-dimension-minimum-exceeds-maximum.json': /Bounded area dimension minimum exceeds maximum/,
        'area-equality-missing-dimension.json': /Equality group references missing dimension/,
        'area-equality-incompatible-bounds.json': /Equality component has no compatible selectable value/,
        'area-equality-incompatible-increments.json': /Equality component has no compatible selectable value/,
        'area-equality-overlapping-groups-incompatible.json': /Equality component has no compatible selectable value/,
        'inline-resolution-outcome-mismatch.json': /incompatible with savingThrow/,
        'spell-id-source-mismatch.json': /Spell ID source segment "phb" does not match source metadata "XPHB"/,
        'area-fixed-nondistance-unit.json': { path: '/mechanics/spatial/areas/0/geometry/dimensions/length/unit', keyword: 'enum' },
        'accumulating-magnitude-incompatible-effect.json': /Accumulating magnitude target must have a damage or hit-point effect/,
        'accumulating-magnitude-wrong-unit.json': /Accumulating magnitude increment and maximum must use hit-points/,
        'floor-area-minimum-exceeds-maximum.json': /Bounded area measure minimum exceeds maximum/,
        'floor-area-nondistance-area-unit.json': { path: '/mechanics/spatial/areas/0/geometry/area/unit', keyword: 'enum' },
        'floor-area-bounded-without-bounds.json': { path: '/mechanics/spatial/areas/0/geometry/area', keyword: 'anyOf' },
        'upcast-area-dimension-missing.json': /Upcast area dimension "width" does not exist/,
        'upcast-area-fixed-maximum.json': /Upcast dimension property "maximum" is incompatible with fixed dimension/,
        'upcast-area-breaks-equality.json': /Upcast area scaling would break an equality constraint/,
        'upcast-area-reference-wrong-category.json': /Type-incompatible reference .* expected area, found targeting/,
        'upcast-area-increment-nondistance-unit.json': { path: '/mechanics/scalingAndResources/0/increment/unit', keyword: 'enum' },
        'entity-control-permanent-with-termination.json': { path: '/mechanics/entityProcedures/0/control/0/duration', keyword: 'additionalProperties', additionalProperty: 'ends' },
        'damage-roll-noninteger-modifier.json': { path: '/mechanics/effects/0/outcomes/0/effects/0/roll/base/modifier', keyword: 'type' },
        'repeat-schedule-both-completion-thresholds.json': { path: '/mechanics/timingAndLifecycles/0/repeat', keyword: 'oneOf' },
        'repeat-schedule-missing-completion-threshold.json': { path: '/mechanics/timingAndLifecycles/0/repeat', keyword: 'oneOf' },
        'area-equality-unknown-dimension.json': { path: '/mechanics/spatial/areas/0/geometry/dimensionConstraints/0/dimensions/2', keyword: 'enum' },
        'barrier-direction-choice-missing-reverse.json': { path: '/mechanics/interactionPolicies/0/crossingDirectionChoice/options', keyword: 'contains' },
        'barrier-eligibility-missing-match-mode.json': { path: '/mechanics/interactionPolicies/0/crossingRules/0', keyword: 'required', missingProperty: 'eligibilityMode' },
        'barrier-projectile-without-class.json': { path: '/mechanics/interactionPolicies/0/crossingRules/3', keyword: 'required', missingProperty: 'projectileClass' },
        'barrier-save-outcome-missing-failure.json': { path: '/mechanics/interactionPolicies/0/crossingRules/1/outcomes/0/result', keyword: 'const', allowedValue: 'failure' },
        'bounded-area-dimension-missing-maximum.json': { path: '/mechanics/spatial/areas/0/geometry/dimensions/length', keyword: 'required', missingProperty: 'maximum' },
        'bounded-area-dimension-zero-increment.json': { path: '/mechanics/spatial/areas/0/geometry/dimensions/length/increment', keyword: 'exclusiveMinimum' },
        'missing-required-field.json': { path: '', keyword: 'required', missingProperty: 'castingTime' },
        'nonstandard-resolution-result.json': { path: '/mechanics/effects/0/outcomes/0/result', keyword: 'enum' },
        'untyped-effect-payload.json': { path: '/mechanics/effects/0/outcomes/0/effects/0', keyword: 'additionalProperties', additionalProperty: 'payload' },
        'causal-outcome-missing-source-result.json': /does not identify an outcome on its source effect/,
        'causal-event-requires-damage.json': /requires a damage effect/,
        'causal-binding-outside-trigger-scope.json': /outside its causal trigger scope/,
        'causal-binding-role-incompatible.json': /Binding role .* incompatible with effect event/,
        'empty-unconsumed-outcome.json': /is empty and has no valid causal consumer or optional permission/,
        'object-creator-missing.json': /Unresolved local reference/,
        'object-current-location-missing.json': /Unresolved local reference/,
        'optional-action-binding-missing.json': /Unresolved local reference/,
        'empty-unconsumed-custom-outcome.json': /is empty and has no valid causal consumer or optional permission/,
        'optional-action-nonactor-binding.json': /must identify an acting participant/,
        'object-lifecycle-owner-incompatible.json': /must reference a spell-owned or object-owned lifecycle/,
        'conditional-repeat-incompatible-dice-group.json': /references an incompatible matching-dice group/,
        'damage-type-table-incomplete.json': /must map each result/,
        'damage-type-selection-wrong-payload.json': /not bound to its exact damage payload/,
        'damage-type-table-duplicate-result.json': /must map each result/,
        'conditional-repeat-no-new-roll.json': { path: '/mechanics/effects/1/repeatResolution', keyword: 'const', allowedValue: 'newAttackAndDamageRoll' },
        'conditional-repeat-missing-cast-exclusion.json': { path: '/mechanics/effects/1/targetRule/excludePreviouslyTargetedIn', keyword: 'const', allowedValue: 'spellCast' },
        'causal-prerequisite-cycle.json': /circular dependency/,
        'damage-type-scaling-mismatch.json': /references an incompatible damage-type selection/,
        'mechanic-selection-dangling-candidate.json': /Unresolved local reference "missing-policy"/,
        'mechanic-selection-wrong-reference-category.json': /Type-incompatible reference "sanctum-area"/,
        'mechanic-selection-incompatible-category.json': /Type-incompatible reference "sanctum-targeting-policy"/,
        'mechanic-selection-candidate-category-mismatch.json': /Candidate category in invalid-effect-selection does not match selection category effect/,
        'mechanic-selection-duplicate-candidate.json': /contains duplicate candidates/,
        'mechanic-selection-empty-candidate-set.json': { path: '/mechanics/interactionPolicies/6/candidates', keyword: 'minItems' },
        'mechanic-selection-invalid-cardinality.json': { path: '/mechanics/interactionPolicies/6/cardinality', keyword: 'enum' },
        'mechanic-candidate-multiple-selection-owners.json': /controlled by multiple mechanic selections/,
        'mechanic-selection-selects-selection.json': /Type-incompatible reference .* expected interactionPolicy, found mechanicSelection/,
        'mechanic-selection-incompatible-lifecycle.json': /lifecycle is incompatible with mechanic selection/,
        'typed-value-choice-invalid-option.json': { path: '/mechanics/targeting/0/eligibilityChoice/options/0', keyword: 'enum' },
        'password-exception-incompatible-owner.json': /must exempt only its owning damage effect/,
        'password-exception-incompatible-condition.json': /condition incompatible with its owning damage effect/,
        'area-constraint-missing-area.json': /Unresolved local reference "unknown-area"/,
        'within-area-interaction-has-crossing-direction.json': { path: '/mechanics/interactionPolicies/5/withinAreaRules/0', keyword: 'additionalProperties', additionalProperty: 'direction' },
        'per-creature-frequency-invalid-cadence.json': { path: '/mechanics/spatial/triggers/0/trigger/frequency/kind', keyword: 'const', allowedValue: 'oncePerTurn' }
    }[file];
    assert.ok(diagnostic, `${file} must declare its expected rejection reason`);
    if (diagnostic instanceof RegExp) {
        assert.match(error, diagnostic, `${file} must fail for the intended reason`);
    } else {
        assert.ok(error.startsWith('Schema: '), `${file} must fail schema validation`);
        const errors = JSON.parse(error.slice('Schema: '.length));
        assert.ok(errors.some(issue => issue.instancePath === diagnostic.path && issue.keyword === diagnostic.keyword &&
            (diagnostic.missingProperty === undefined || issue.params.missingProperty === diagnostic.missingProperty) &&
            (diagnostic.allowedValue === undefined || issue.params.allowedValue === diagnostic.allowedValue) &&
            (diagnostic.additionalProperty === undefined || issue.params.additionalProperty === diagnostic.additionalProperty)),
        `${file} must fail for ${diagnostic.keyword} at ${diagnostic.path}`);
    }
}

if (process.argv.includes('--phase3')) {
    const phase3Directory = path.join(workspace, 'datasets/step-4/phase-3/spell/v1');
    const phase3Files = fs.readdirSync(phase3Directory).filter(file => file.endsWith('.json')).sort();
    assert.equal(phase3Files.length, 8, 'The approved Phase 3 representative batch must contain exactly eight records');
    for (const file of phase3Files) {
        const document = readJson(path.join(phase3Directory, file));
        assert.equal(validationError(document), null, `${file} must satisfy the same schema and semantic validation`);
    }
    console.log(`Validated ${phase3Files.length} Phase 3 representative records with the same schema and semantic checks.`);
}

console.log(`Spell Schema: ${Object.keys(spellSchema.$defs).length} local definitions`);
console.log(`Validated ${validFiles.length} valid and ${invalidFiles.length} invalid examples`);
console.log(`Local-reference contract covers ${referenceContract.schemaSites.length} declaration/reference-capable schema sites.`);
console.log('Focused checks cover source identity, contract-scoped references, mechanic selection ownership/lifecycles, password exception ownership, resolution outcomes, target counts, lifecycle consistency, and joint area-dimension constraints.');
