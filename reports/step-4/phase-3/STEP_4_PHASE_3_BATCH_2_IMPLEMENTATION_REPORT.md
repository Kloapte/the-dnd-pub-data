# Step 4 Phase 3 — Batch 2 Implementation Report

**Status:** Batch 2 is formally accepted. The user approved Batch 2 and reported successful local Maven regression execution on 2026-11-27. At the time of this batch report Phase 3 remained in progress; Phase 3 was formally closed after the subsequent Batch 3 acceptance and final representative review on 2026-11-28.

## Implemented scope

The six approved typed structures were added to the Spell schema while retaining the existing nine optional mechanic groups:

| Definition | Role |
|---|---|
| `causalTrigger` | Four bounded trigger categories: effect outcome, effect event, object event, and lifecycle event. Deferred timing is relative to the trigger. |
| `eventBinding` | Identifies a trigger participant by role and scope, with optional eligibility constraints and an explicit `allOf`/`anyOf` mode when multiple constraints occur. |
| `spellObjectInstance` | Provides a spell-local object identity, creation-effect reference, source-relative initial location, and object-owned lifecycle reference without duplicating creation. |
| `optionalActionPermission` | Records a permission within a source outcome, including actor binding, object, and optional distance; it does not assert action economy. |
| `conditionalRepeat` | Represents the bounded Chaos Bolt recurrence: matching dice results, a repeat target rule, new attack and damage rolls, and casting-wide target exclusion. |
| `damageTypeSelection` | Connects one selected die result to an exact damage effect, outcome, payload, dice group, and complete result-to-type table. |

The root Spell schema contains 81 definitions. The explicit local-reference contract contains 126 schema sites. The six structures add no mechanic group and no arbitrary expression or execution payload.

## Source-backed conversion updates

### Delayed Blast Fireball — PHB

Source: `src/main/resources/data/spells/spells-phb.json`, `$.spell[90]`, page 230. Phase 1 evidence: SPM-624–SPM-630.

`datasets/step-4/phase-3/spell/v1/spell-phb-delayed-blast-fireball.json` now represents the bead as an independently referenceable spell-local object created by `bead-creation`, placed at a chosen point within range, and owned by the spell lifecycle. The detonation area uses the bead's current location. Contact with the bead triggers a Dexterity save bound to the touching creature. Failure ends the spell; success grants that same event actor permission to throw the bead up to 40 feet. PHB impact with a creature or solid object also ends the spell. A single shared detonation effect is triggered by spell-lifecycle termination, avoiding repeated detonation payloads on each termination branch.

The spell-ending lifecycle includes concentration ending, caster release, duration expiry, failed contact save, and impact. The existing pending-effect accumulation (+1d6 at each caster turn end before detonation) and 7th-level upcast scaling remain separate. The optional throw does not add an action cost. No unprovided movement, collision, or maximum accumulation rule is inferred.

### Lifecycle termination semantics verified

For the PHB record, `spell-lifecycle.ends` lists alternative termination conditions. The lifecycle has one terminal transition; the single `spell-ended` trigger observes it, and the one `detonation-damage` application uses the bead's `objectCurrentLocation` as its area origin. The object identity and its last source-relative location remain referenceable for that termination consequence; the canonical record does not model a runtime object state or resolve coordinates. Multiple applicable termination clauses do not create one detonation per clause.

The bead references a spell-owned lifecycle because its availability is bounded by the spell. More generally, an `objectInstance`-owned lifecycle is a separate lifetime; the model defines no implicit edge from its termination to the creating spell's lifecycle. A spell may explicitly refer to a lifecycle event as a trigger or termination condition, but that is an authored relationship, not an automatic cascade. This is the current semantic contract; no schema extension or runtime execution logic was needed.

The focused XPHB collision fixture, `datasets/step-4/phase-2/spell/v1/delayed-blast-fireball-xphb-collision-focused.json`, retains the XPHB source distinction: ending on entering a creature's space or colliding with a solid object. It does not import the PHB wording verbatim.

### Finger of Death — PHB and XPHB

Sources: PHB `spells-phb.json`, `$.spell[135].entries[0..1]`, page 241; XPHB `spells-xphb.json`, `$.spell[139].entries[0..1]`, page 273. Phase 1 evidence: SPM-819–SPM-820, SPM-1862, and SPM-2244.

The existing records `spell-phb-finger-of-death.json` and `spell-xphb-finger-of-death.json` now connect a kill caused by the spell's damage effect to an eligible Humanoid binding and the animation procedure. The bound participant is the same creature killed by the spell; the procedure occurs at the start of the caster's next turn. Each save outcome applies one 7d8 + 30 Necrotic damage roll, with half applied to the combined amount on a successful save. The PHB command is permanently controlled and retains its source-backed “to the best of its ability” execution qualification. The XPHB command duration remains unspecified and does not inherit PHB wording. Zombie statistics and independent behavior remain Step 5 dependencies.

## Focused Chaos Bolt fixture

`datasets/step-4/phase-2/spell/v1/chaos-bolt-xge-focused.json` is a **focused source-backed** fixture, not a ninth Phase 3 representative conversion. Source: `src/main/resources/data/spells/spells-xge.json`, `$.spell[9]`, page 151; Phase 1 occurrence SPM-1624.

It exercises a hit's combined 2d8 + 1d6 damage roll; selection of a d8 result and the source's eight damage-type mappings; a repeat condition tied to two matching d8 results from that hit and payload; a new attack and damage roll against a different creature chosen within 30 feet of the previous target; and exclusion of previously targeted creatures during this casting. Upcast damage remains part of the same selected damage-type application. No arbitrary loop or general condition language is introduced.

Source verification: the initial attack and combined damage are at `spells-xge.json $.spell[9].entries[0]`; the eight table rows are at `$.spell[9].entries[1].rows[0..7]`; same-result recurrence and the 30-foot distance from the previous target are at `$.spell[9].entries[2]`; once-per-casting target exclusion is at `$.spell[9].entries[3]`; and upcast damage of the selected type is at `$.spell[9].entriesHigherLevel[0].entries[0]`. In the declarative model, `conditionalRepeat.condition` is the prerequisite for each next attack. If the two d8 results do not match, that repeat has no triggering condition and the chain does not continue; no explicit stop effect is invented. The validator verifies the condition is bound to the exact hit outcome, damage payload, and two-d8 group, but intentionally does not execute dice or gameplay.

## Follow-up source-fidelity verification

- **Finger of Death, XPHB:** source `src/main/resources/data/spells/spells-xphb.json`, `$.spell[139].entries[0..1]`; canonical `datasets/step-4/phase-3/spell/v1/spell-xphb-finger-of-death.json`. The Constitution save applies one 7d8 + 30 Necrotic roll, halved on success. The event is a Humanoid killed by the damage effect; the same affected-target binding drives animation at the start of the caster's next turn. “Follows your verbal orders” is represented; no permanence or “to the best of its ability” is imported from PHB. Command duration remains unspecified. `{@creature Zombie|XMM}` is accounted as a Step 5 identity/statistics dependency, not resolved or expanded here.
- **Delayed Blast Fireball, XPHB focused fixture:** source `spells-xphb.json`, `$.spell[92].entries[2]`; canonical `datasets/step-4/phase-2/spell/v1/delayed-blast-fireball-xphb-collision-focused.json`. It records spell termination on the bead entering a creature's space or colliding with a solid object. It does not import PHB's “strikes a creature or a solid object” collision wording. This fixture is limited to the collision distinction and does not claim complete XPHB spell coverage.
- **Chaos Bolt, XGE focused fixture:** canonical evidence at `datasets/step-4/phase-2/spell/v1/chaos-bolt-xge-focused.json`, with the exact source locators above. The source-backed table mapping, repeat target distance, new rolls, casting-wide exclusion, and upcast type are all present. The condition's false case produces no further repeat; this is represented by the conditional prerequisite rather than a separate termination payload.

## Contract and validator

The local-reference contract was updated for object instances, causal triggers, event bindings, optional action permissions, conditional repetition, and damage-type selections. Schema-site coverage is checked against the active schema and currently reconciles at 126 sites. Trigger bindings are declared on spell-local causal trigger records; consumers must reference a trigger and a binding in that trigger's scope. The validator resolves contract-declared IDs by category and checks:

- Trigger source, event, result, and referenced effect/lifecycle/object compatibility.
- Event participant roles, eligibility, scope, and bound-target use without repeating target selection.
- Object creation-effect and lifecycle references, current-location origins, and lifecycle ownership. Ending an object lifecycle does not implicitly end the Spell lifecycle.
- Optional-action actor/object references and valid outcome placement; an empty outcome is accepted only for a permitted action, a valid causal consumer, or a legitimate no-effect resolution (including a missed attack). An unconsumed empty custom outcome is rejected.
- Exact effect/outcome/damage-payload/dice-group attribution for matching-dice repetition and damage-type selection, full result mapping, and scaling references to the selected damage type.
- Circular prerequisite rejection while allowing the typed conditional-repeat structure and ordinary repeat schedules.

JSON Schema remains authoritative for structural constraints. The semantic validator does not attempt source interpretation or universal duplicate-mechanic detection.

## Shared damage-roll extension

The shared Common `damageRoll` accepts optional additive `additionalDice` terms, each with a positive count and die. Existing DICE bases, optional signed integer modifiers, FIXED bases, and records without `additionalDice` retain their prior shape. This is shared by Rule, Disease, Item (through Rule's damage DTO), and Spell schemas; no Spell DTO was added.

`RuleDamageRollValue` now has an optional `List<RuleAdditionalDamageDice>`; `DiseaseDamageRoll` has an optional `List<DiseaseAdditionalDamageDice>`. Null lists normalize to immutable empty lists and `NON_EMPTY` serialization omits absent/empty lists. The modifier remains nullable, so absence is preserved rather than serialized as zero. No other Java constructor call sites were found in the repository. Item DTOs use the Rule representation and need no separate DTO change.

Focused Rule and Disease tests cover positive, negative, zero, and absent signed modifiers; mixed additive dice round-trip; and legacy payloads with no additive dice. **Historical agent-environment attempts** could not reach test compilation: the default repository resolved to non-writable `C:\.m2\repository`; a workspace-local repository could not download Spring Boot parent `4.0.5` because network access was denied; an offline retry against `C:\Users\Erik\.m2\repository` could not open Maven's `.locks` file. These attempts were superseded by the user's successful local execution, recorded below.

## Fixtures and validation

Current fixture inventory: **20 positive** (3 complete source-backed, 7 focused source-backed, 10 synthetic schema tests) and **69 negative** (all required to fail their declared structural or semantic diagnostic). This comprises the accepted 18/50 baseline plus the focused XPHB Delayed Blast Fireball and Chaos Bolt positives and 19 causal/object/repetition/damage-type negatives.

| Check | Result |
|---|---|
| `npm run validate:spell-schema` | **PASS** — 81 definitions; 20 valid and 69 invalid examples; 126 local-reference contract sites. |
| `npm run validate:spell-phase3` | **PASS** — all eight representative records, using the same schema and semantic checks. |
| `npm run validate:core-rules` | **FAIL, known separate Step 2 debt** — validation reaches the existing `rule:dmg:alien-technology` source metadata discrepancy: source has an XDMG reprint reference absent from the Phase 3 canonical rule. No rule record or validator requirement was changed here. |
| Maven Rule/Disease DTO regression tests, user-reported local run (2026-11-27) | **PASS** — 77 tests; 0 failures, 0 errors, 0 skipped; BUILD SUCCESS. |

The focused semantic tests verify the negative fixtures for their declared reasons, including rejection of an unconsumed empty custom outcome and a non-actor participant used for an optional action. Follow-up integrity pass: all changed JSON parsed, no UTF-8 BOMs were found, and `git diff --check` passed. The user formally accepted Batch 2 and cleared the shared damage-roll DTO compatibility blocker based on the local Maven result above.

## Remaining limitations and deferred work

- Creature stat blocks, traits, actions, and independent creature behavior are deferred to Step 5; the spell-native eligibility, creation, binding, command, and lifecycle relationships represented here remain Step 4.
- Source-defined event semantics are bounded to the listed typed categories. Unspecified wording stays explicitly unspecified rather than becoming an inferred trigger.
- The creature lifecycle termination wording on Finger of Death remains source-defined; no creature-specific destruction behavior is inferred in Step 4.
- The PHB/XPHB Delayed Blast Fireball collision wording remains source-qualified. The focused XPHB fixture demonstrates the collision distinction; the approved representative remains PHB.
- The historical Alien Technology metadata defect remains separately registered Step 2 technical debt. Full core-rules validation is not passing.
- The earlier Maven limitation is cleared by the user's reported 77-test successful run. The historical Step 2 Alien Technology metadata defect remains separately registered technical debt and is not part of Batch 2 acceptance.

**Acceptance:** Batch 2 was formally accepted. GAP-02 is resolved, and shared damage-roll DTO compatibility is cleared. At that checkpoint, Batch 3 GAP-04/GAP-05 and final representative review remained. **Subsequent status:** Batch 3 was accepted and the user formally closed Phase 3 after final representative review on 2026-11-28. All ten identified gaps are resolved. No Phase 4 work has started.
