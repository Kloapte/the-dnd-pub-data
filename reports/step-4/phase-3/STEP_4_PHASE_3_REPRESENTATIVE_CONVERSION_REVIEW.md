# Step 4 Phase 3 — Final Representative Conversion Review

**Formal acceptance (2026-11-28):** The user approved this final review and formally closed Step 4 Phase 3. Batches 1, 2, and 3 are accepted; all ten identified gaps are resolved; all eight representative records are complete within approved Step 4 scope; and the final Spell schema is approved. The documented limitations, source ambiguities, and Step 5 dependencies below are accepted. Phase 4 has not started.

This is the authoritative current account of the eight approved representative conversions. Earlier implementation checkpoints and intermediate totals are retained in the individual batch reports, not treated as current status here.

## Scope and review method

Each canonical record was independently compared with its complete source record, including root fields, nested entries, and higher-level entries where present. Source locators below refer to immutable JSON under `src/main/resources/data/spells/`. Canonical locators are relative to the matching record under `datasets/step-4/phase-3/spell/v1/`.

Source metadata flags, source-qualified identity, and root spell properties were checked separately from prose-derived mechanics. Index tags and navigation references are called out as duplicates or nonmechanical omissions where they add no distinct spell behavior. An explicit limitation or Step 5 dependency is not treated as a complete representation of that deferred data.

## Representative inventory

| Canonical identity | Source record | Phase 1 evidence | Current Step 4 disposition |
|---|---|---|---|
| `spell:phb:fireball` | `spells-phb.json` `$.spell[139]` | SPM-832–835 | Complete within Step 4 scope. |
| `spell:phb:wall-of-fire` | `spells-phb.json` `$.spell[344]` | SPM-1491–1494 | Complete within Step 4 scope; passage is not asserted to be physically blocked. |
| `spell:phb:delayed-blast-fireball` | `spells-phb.json` `$.spell[90]` | SPM-624–630 | Complete within Step 4 scope; the focused XPHB fixture preserves the other edition's collision wording. |
| `spell:phb:forbiddance` | `spells-phb.json` `$.spell[146]` | SPM-860–866 | Complete for represented PHB spell-native mechanics; missed-day continuity and cross-edition overlap remain source-unspecified. |
| `spell:xphb:mordenkainens-private-sanctum` | `spells-xphb.json` `$.spell[246]` | SPM-1969 | Complete for represented XPHB spell-native mechanics; repeated-casting selection consistency is unspecified. |
| `spell:phb:finger-of-death` | `spells-phb.json` `$.spell[135]` | SPM-819–820 | Complete for Step 4 spell-native mechanics; Zombie data is deferred to Step 5. |
| `spell:xphb:finger-of-death` | `spells-xphb.json` `$.spell[139]` | SPM-1862, SPM-2244 | Complete for Step 4 spell-native mechanics; XMM Zombie data is deferred to Step 5. |
| `spell:xphb:simulacrum` | `spells-xphb.json` `$.spell[311]` | SPM-2034 | Complete for Step 4 spell-native mechanics; source creature statistics are a Step 5 dependency. |

The representatives use all nine optional mechanic groups across the batch except that `spellDelivery` is not applicable to these spells. The set exercises direct and compound effects, source-qualified edition differences, causal events, scaling, lifecycle ownership, interaction policies, selectable mechanics, and creature-generation procedures. It is a verification sample, not a claim that all 969 spells have been converted.

## Source-fidelity dispositions

### 1. Fireball — PHB

Source: `spells-phb.json`, `$.spell[139]`. Canonical: `spell-phb-fireball.json`.

| Source evidence | Disposition and canonical evidence |
|---|---|
| Root `name`, `source`, `page`, `level`, `school`, `time[0]`, `range`, `components`, `duration` | Represented at the canonical root: PHB source/page and source flags; level 3 Evocation; action; 150-foot point range; V/S and tiny bat-guano/sulfur material; instantaneous duration. The RMR p. 53 alternate citation and XPHB reprint identity are preserved in `sourceMetadata.citations` and `.reprintedAs`. |
| `$.spell[139].entries[0]` | Represented by `mechanics.spatial.areas[0]`, `mechanics.targeting[0]`, and `mechanics.effects[0]`: point within range, centered 20-foot-radius sphere, creatures in the area, Dexterity save, 8d6 Fire damage on failure and half on success. |
| `$.spell[139].entries[1]` | Corner propagation is `mechanics.spatial.areas[0].geometry.propagation`; ignition of flammable objects that are not worn or carried is `mechanics.effects[1]`. No further object damage is inferred. |
| `$.spell[139].entriesHigherLevel[0].entries[0]` | +1d6 per slot above 3rd is `mechanics.scalingAndResources[0]`, referencing the damage effect. |
| `damageInflict`, `savingThrow`, `areaTags`, `miscTags` | Duplicate index evidence where it restates the represented Fire damage, Dexterity save, area, or casting facts. `referenceSources` and `hasFluffImages` are omitted as navigation/presentation metadata. |

**Assessment:** Complete for source-defined Step 4 mechanics. No unresolved source mechanic or external creature dependency was found.

### 2. Wall of Fire — PHB

Source: `spells-phb.json`, `$.spell[344]`. Canonical: `spell-phb-wall-of-fire.json`.

| Source evidence | Disposition and canonical evidence |
|---|---|
| Root `name`, `source`, `page`, `level`, `school`, `time[0]`, `range`, `components`, `duration[0]` | Represented at root: PHB identity/flags/reprint, level 4 Evocation, action, 120-foot point range, V/S and phosphorus material, one-minute concentration. |
| `$.spell[344].entries[0]` | `mechanics.spatial.areas[0]` represents a casting-time choice between a wall (length up to 60 feet) and ring (diameter up to 20 feet), each with fixed 20-foot height and 1-foot thickness, placed on a solid surface within range. The geometry is opaque for the spell duration. No minimum length/diameter or increment is inferred. |
| `$.spell[344].entries[1]` | `mechanics.spatial.triggers[0]` and `mechanics.effects[0]` represent manifestation damage to creatures in the wall, Dexterity save, 5d8 Fire or half on success. |
| `$.spell[344].entries[2]` | `mechanics.spatial.triggers[1]` and `mechanics.effects[1]` represent the caster's casting-time choice of damaging side; exposure within 10 feet of that selected side or inside the wall at turn end; first entry per turn; and turn-end exposure inside. The opposite side has no damaging effect assigned. The recurrence is separate from manifestation damage. |
| `$.spell[344].entriesHigherLevel[0].entries[0]` | +1d8 per slot above 4th applies to both manifestation and recurring damage through two scaling references. |
| Index fields and `referenceSources` | Damage/save/shape tags duplicate represented facts; reference-source list is omitted navigation metadata. |

**Assessment:** Complete for source-defined Step 4 mechanics. The source does not say the wall blocks physical passage, so no such restriction is represented. The non-damaging side is conveyed by assigning the recurring damage only to the selected side; there is no separate zero-damage payload.

### 3. Delayed Blast Fireball — PHB

Source: `spells-phb.json`, `$.spell[90]`. Canonical: `spell-phb-delayed-blast-fireball.json`.

| Source evidence | Disposition and canonical evidence |
|---|---|
| Root `name`, `source`, `page`, `level`, `school`, `time[0]`, `range`, `components`, `duration[0]` | Represented at root: PHB identity/flags/reprint, level 7 Evocation, action, 150-foot point range, V/S/M, one-minute concentration. |
| `$.spell[90].entries[0]` | `mechanics.spatial.areas[0]` centers the 20-foot-radius sphere at the bead's current location and preserves corner propagation. The damage effect uses Dexterity save, accumulated Fire damage, and half on success. Spell-owned lifecycle termination includes concentration ending, caster release, duration expiry, failed contact save, and bead impact. One termination event triggers the shared detonation effects. |
| `$.spell[90].entries[1]` | Base damage is 12d6 in the detonation effect. `mechanics.scalingAndResources[0]` adds 1d6 at each caster turn end while detonation remains pending. No maximum is inferred from the one-minute duration. |
| `$.spell[90].entries[2]` | Contact before the duration expires triggers a Dexterity save by the touching creature. Failure ends the spell. Success grants that creature permission to throw the bead up to 40 feet. Impact with a creature or solid object ends the spell. These bindings, optional permission, impact trigger, and spell-ending lifecycle references are in `mechanics.spatial.triggers`, `mechanics.effects[1]`, and `mechanics.timingAndLifecycles[0]`. |
| `$.spell[90].entries[3]` | Separate termination-triggered effects represent damage to objects in the area and ignition of flammable objects that are neither worn nor carried. The source supplies no separate object damage quantity; none is invented. |
| `$.spell[90].entriesHigherLevel[0].entries[0]` | Base damage increases by 1d6 per slot above 7th through `mechanics.scalingAndResources[1]`, separate from pending accumulation. |
| Index fields and `referenceSources` | Damage/save/area tags duplicate represented facts; reference-source list is omitted navigation metadata. |

**Assessment:** Complete for PHB Step 4 mechanics. The XPHB focused fixture is not a ninth representative; it preserves that edition's distinct collision semantics and does not import PHB's creature-or-solid-object impact wording. Object movement remains declarative and bounded by the optional throw permission; no physics or execution model is introduced.

### 4. Forbiddance — PHB

Source: `spells-phb.json`, `$.spell[146]`. Canonical: `spell-phb-forbiddance.json`.

| Source evidence | Disposition and canonical evidence |
|---|---|
| Root `name`, `source`, `page`, `level`, `school`, `time[0]`, `range`, `components`, `duration[0]`, `meta.ritual` | Represented at root: PHB identity/reprint, level 6 Abjuration, 10-minute casting, touch, V/S/M with at-least-1,000-GP component cost, one-day duration, and ritual. Consumption is attached to repeat completion, not treated as occurring on every casting. |
| `$.spell[146].entries[0]` | `mechanics.spatial.areas[0]` represents up to 40,000 square feet of floor area and a 30-foot height without inventing a footprint. `interactionPolicies[0..2]` distinguish inward teleportation, portal entry, and general inward planar access. The listed planes and Plane Shift are not encoded as an exhaustive set. |
| `$.spell[146].entries[1]` | `mechanics.targeting[0].eligibilityChoice` represents a casting-time selection of one or more of the five listed creature types. The independently selected damage type and 5d10 Radiant/Necrotic damage are in `mechanics.effects[0].outcomes[0].effects[0]`. Entry-first-time-per-turn damage is once per affected creature; start-of-turn damage has its own trigger/frequency. |
| `$.spell[146].entries[2]` | The optional password is established by the caster at casting. A creature speaking it while entering is exempt only from the owning damage effect. Persistence is explicitly `sourceDefined`; no password value is stored and travel restrictions are unaffected. |
| `$.spell[146].entries[3]` | `mechanics.spatial.areaConstraints[0]` bars overlap between independent resulting areas of the same source-qualified spell without inventing cast-failure behavior. The repeat schedule preserves daily casting at the same location for a required period of 30 days, permanence until dispelled, and final-casting material consumption. |
| Structured `damageInflict`, `affectsCreatureType`, `miscTags`; absent higher-level entry | Damage, creature-type choice and permanence tags duplicate represented mechanics; no upcast is asserted. `referenceSources` is omitted navigation metadata. |

**Assessment:** Complete for represented PHB Step 4 mechanics. Missed-day/continuity behavior and comparison with an area created under another source-qualified edition remain unspecified by the source/model decision. The same-location permanence procedure is compatible with the independent-resulting-area non-overlap relation.

### 5. Mordenkainen's Private Sanctum — XPHB

Source: `spells-xphb.json`, `$.spell[246]`. Canonical: `spell-xphb-mordenkainens-private-sanctum.json`.

| Source evidence | Disposition and canonical evidence |
|---|---|
| Root `name`, `source`, `page`, `srd52`, `basicRules2024`, `level`, `school`, `time[0]`, `range`, `components`, `duration[0]` | Represented at root: XPHB identity and flags, level 4 Abjuration, 10-minute casting, 120-foot point range, V/S/M thin lead, 24-hour duration. |
| `$.spell[246].entries[0]` | `mechanics.spatial.areas[0]` represents a cube with equal length/width/height independently selectable from 5 to 100 feet. No increment is inferred. The cube is placed within range. |
| `$.spell[246].entries[1]` and `$.spell[246].entries[2].items[0..5]` | Six independently declared policies are available through `mechanics.interactionPolicies[6]`, a casting-time `anySubset` selection: sound blocked through the perimeter; vision including Darkvision blocked through it; sensors cannot appear inside or cross the perimeter; creatures inside cannot be targeted by Divination; teleportation is blocked inward and outward; planar travel is blocked within the area without an invented crossing direction. The selector and all candidates use the same spell lifecycle. |
| `$.spell[246].entries[3]` | Daily casting at the same spot for a required period of 365 days leads to permanence until dispelled in `mechanics.timingAndLifecycles[0]`. The repeat schedule does not require identical selections or assert that selections can change. |
| `$.spell[246].entriesHigherLevel[0].entries[0]` | Upcast scaling references all three maximum cube dimensions and adds 100 feet per slot above 4th. The 5-foot minimum is unchanged. This is the documented source-supported interpretation of “increase the size of the cube”; the source does not explicitly name the maximum bound. |
| `areaTags`, `miscTags` | Shape/permanence tags duplicate the area and lifecycle facts; no other higher-level mechanic is omitted. |

**Assessment:** Complete for represented XPHB Step 4 mechanics. The source leaves selection consistency across repeated castings unspecified. The fixture set also contains a focused Divination ward example; it does not claim complete spell conversion.

### 6. Finger of Death — PHB

Source: `spells-phb.json`, `$.spell[135]`. Canonical: `spell-phb-finger-of-death.json`.

| Source evidence | Disposition and canonical evidence |
|---|---|
| Root `name`, `source`, `page`, `level`, `school`, `time[0]`, `range`, `components`, `duration[0]` | Represented at root: PHB identity/reprint, level 7 Necromancy, action, 60-foot point range, V/S, instantaneous duration. |
| `$.spell[135].entries[0]`, `savingThrow`, `damageInflict` | One visible creature, Constitution save, one combined 7d8+30 Necrotic damage application, half on success are represented in `mechanics.targeting[0]`, `mechanics.resolutions[0]`, and both damage outcomes. |
| `$.spell[135].entries[1]` | Damage-caused death of a Humanoid binds the same target and triggers animation at the start of the caster's next turn. PHB command is verbal, permanent, and follows orders to the best of the Zombie's ability (`entityProcedures[0].control[0]`). |
| `$.spell[135].entries[1]` creature reference `{@creature zombie}` | Exact Zombie identity, statistics, traits, actions and independent behavior are deferred to Step 5. The PHB canonical record preserves the source-supported undead creature category but does not fabricate a resolved monster ID. |
| No higher-level entry; index tags and `referenceSources` | No upcast is asserted. Damage/save tags duplicate mechanics; summoning tags add no independent mechanic; reference-source list is omitted navigation metadata. |

**Assessment:** Complete for spell-native Step 4 behavior. Step 5 must resolve the referenced Zombie data.

### 7. Finger of Death — XPHB

Source: `spells-xphb.json`, `$.spell[139]`. Canonical: `spell-xphb-finger-of-death.json`.

| Source evidence | Disposition and canonical evidence |
|---|---|
| Root `name`, `source`, `page`, `srd52`, `basicRules2024`, `level`, `school`, `time[0]`, `range`, `components`, `duration[0]` | Represented at root: distinct XPHB identity/flags, level 7 Necromancy, action, 60-foot point range, V/S, instantaneous duration. |
| `$.spell[139].entries[0]`, `savingThrow`, `damageInflict` | One visible creature, Constitution save, one combined 7d8+30 Necrotic damage application, half on success. |
| `$.spell[139].entries[1]` | Spell-caused death of a Humanoid binds the same target and triggers animation at start of caster's next turn. Commands are verbal. Control duration remains unspecified; PHB permanence and “to the best of its ability” are not imported. |
| `$.spell[139].entries[1]` creature reference `{@creature Zombie|XMM}` | XMM-qualified Zombie identity, statistics, traits, actions and independent behavior are deferred to Step 5; no target ID is invented before that domain is normalized. |
| No higher-level entry; index tags | No upcast is asserted; damage/save indexes duplicate represented facts and other tags add no independent mechanic. |

**Assessment:** Complete for source-native Step 4 behavior while preserving the XPHB difference from PHB. Step 5 must resolve the edition-qualified Zombie data.

### 8. Simulacrum — XPHB

Source: `spells-xphb.json`, `$.spell[311]`. Canonical: `spell-xphb-simulacrum.json`.

| Source evidence | Disposition and canonical evidence |
|---|---|
| Root `name`, `source`, `page`, `srd52`, `basicRules2024`, `level`, `school`, `time[0]`, `range`, `components.m`, `duration[0]` | Represented: XPHB identity/flags, level 7 Illusion, 12-hour casting, touch, consumed powdered ruby worth at least 1,500 GP, permanent spell duration ending when dispelled. No spell-specific uninterrupted requirement is added. |
| `$.spell[311].entries[0]` | `entityProcedures[0]` represents an eligible Beast or Humanoid within 10 feet throughout casting; same-size ice/snow substrate; completion by touching source creature and substrate; snapshot at casting; Construct type, half maximum HP, and inability to cast Simulacrum. The copied base statistics remain dependent on the selected creature and Step 5. |
| `$.spell[311].entries[1]` | Friendly attitude to caster/designated creatures, obeying commands, acting on caster's turn, no levels, and no Short/Long Rests are represented as entity controls and limitations. Designation timing remains source-defined. |
| `$.spell[311].entries[2]` | Only-restoration repair during caster's Long Rest, 100 GP per HP, and within 5 feet of caster are represented in the entity repair structure. |
| `$.spell[311].entries[3]` and root `duration[0].ends[0]` | Created entity lifecycle represents dispelling, 0 HP with reversion to snow/melting, and immediate destruction when caster casts Simulacrum again. Spell duration and created-entity termination remain separate owners; the approved GAP-09 conversion correction uses existing structures. |
| `affectsCreatureType`, `areaTags`; no higher-level entry | Creature eligibility tags duplicate the procedure. No upcast is asserted. |

**Assessment:** Complete for spell-defined Step 4 procedure, control, repair and lifecycle. The copied creature's full statistics and independent behavior are Step 5 dependencies; the per-casting snapshot remains a spell-native procedure.

## Disposition of the ten Phase 3 gaps

| Gap | Accepted disposition |
|---|---|
| GAP-01 — Accumulating effect magnitude | Resolved with typed `accumulatingMagnitude` referencing the pending effect, trigger, and increment. No unsupported cap is inferred. |
| GAP-02 — Causal triggers, chaining, and target binding | Resolved with typed triggers, participant bindings, spell-local objects, optional action permissions, conditional repeat, and damage-type selection. No runtime execution engine was added. |
| GAP-03 — Floor-area geometry | Resolved with bounded `floorArea` geometry and dedicated area units, without invented footprint shape/dimensions. |
| GAP-04 — Interaction policies, restrictions and exceptions | Resolved in Batch 3: typed travel and within-area interactions, sensor/vision/Divination distinctions, damage-owned password exception, and non-overlap relation. |
| GAP-05 — Selectable mechanic groups | Resolved in Batch 3 with reference-based typed mechanic selection, source-defined alternatives, `anySubset`, candidate ownership and lifecycle association. Canonical data declares choices, not player state. |
| GAP-06 — Geometry scaling | Resolved with `upcastAreaDimension`; Private Sanctum scales maximum equal cube dimensions while preserving the 5-foot minimum. |
| GAP-07 — Entity control duration | Resolved with permanent PHB Finger of Death control and unspecified XPHB control, distinct from the entity lifecycle. |
| GAP-08 — Combined damage rolls | Resolved with one shared 7d8+30 roll/application. Optional modifier/additional-dice structures preserve existing consumers; Java Rule and Disease DTO compatibility passed regression tests. |
| GAP-09 — Simulacrum dispel/entity lifecycle | Resolved by adding dispelling to the created-entity lifecycle while retaining 0-HP and recast termination. No new lifecycle schema was introduced. |
| GAP-10 — Calendar duration | Resolved with `requiredPeriod`: PHB Forbiddance 30 days, PHB Private Sanctum one year, and XPHB Private Sanctum 365 days remain distinct source values. No missed-day behavior is inferred. |

All ten gaps are accepted as resolved for the representative scope. This is not a claim that every catalog spell has been converted.

## Architecture, validation, and fixtures

- The approved nine optional mechanic groups remain intact. The current schema has **85 definitions** and **18 effect variants**; Batch 3 added four reusable definitions and did not add an effect variant.
- The local-reference contract covers **133 declaration/reference sites**. Schema remains authoritative for structure; the semantic validator checks local identity/category, outcome compatibility, selection ownership and lifecycle consistency, exception ownership, and the approved cross-field rules.
- New structures remain bounded, typed and declarative. No arbitrary mechanic payload, spell-specific Java implementation, player-selection state, or runtime rules engine was added.
- Shared `common.damageRoll` changes are optional additive dice and signed modifiers. Existing Rule, Disease and Item consumers remain backward compatible for records omitting the additions. No Spell DTO was introduced.
- Positive fixtures: **24** total — 3 complete source-backed, 11 focused source-backed, and 10 synthetic schema tests. Negative fixtures: **85**, with intended diagnostic assertions. The focused fixture manifest declares scope; focused examples are not counted as full spell conversions.
- The four Batch 3 focused examples cover XPHB Forbiddance, Guards and Wards candidate-selection structure, Hallow's typed DM-provided alternative, and Arcane Lock's one-minute password exception. Guards and Wards candidate payloads are intentionally abbreviated for selector validation; their omitted option-specific quantities, placement, programming, and other effects are not claimed as represented by that fixture.

## Current verification results

| Check | Result |
|---|---|
| `npm run validate:spell-schema` | **PASS** — 85 definitions; 24 positive and 85 negative fixtures; 133 local-reference sites. |
| `npm run validate:spell-phase3` | **PASS** — all eight representative records using the same schema and semantic checks. |
| Local-reference contract coverage | **PASS** — checked as part of focused schema validation; contract has 133 sites. |
| `mvn test` | **PASS** — 77 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS (2026-11-28 local run). |
| JSON / UTF-8 / BOM checks | **PASS** — 119 relevant schema, contract, fixture, and canonical JSON files parsed as strict UTF-8 with no BOM. |
| `git diff --check` | **PASS** — no whitespace errors; Git emitted line-ending normalization warnings for existing modified files. |

The historical Step 2 Alien Technology metadata discrepancy remains separately registered technical debt. It is outside this Step 4 review and was not changed. No claim is made that full core-rules validation passes.

## Remaining limitations and dependencies

- Forbiddance does not specify missed-day/reset behavior. The source says no area may overlap another Forbiddance area; the accepted comparison is source-qualified identity for independent resulting areas. Cross-edition overlap interaction remains unresolved. No cast-failure or overlap-resolution procedure is invented.
- Private Sanctum does not say whether its six selected properties can change during repeated casting or whether identical selections are required to establish permanence. Selection choices are lifecycle-bound; no selection state is stored.
- Forbiddance's password persistence beyond the source condition is unspecified and remains `sourceDefined`. The exception is scoped only to the damage mechanic.
- Private Sanctum's higher-level wording says the cube's size increases; applying the increment to each maximum selectable dimension is the approved source-supported interpretation, not an explicit source statement naming that bound.
- Wall of Fire's opposite side is represented by the recurring damaging effect applying only to the selected side; there is no independent zero-damage effect object.
- Finger of Death Zombie identities/statistics/traits/actions/independent behavior and Simulacrum's copied base statistics require Step 5. These are external data dependencies, not unrepresented spell-native procedures.
- Some source mechanics are represented as typed source-defined dispositions where the source itself leaves the value or duration unspecified. No default behavior is inferred.

## Final review findings and recommendation

Independent source comparison found no newly identified defect or unsupported in-scope spell mechanic in the eight canonical records. Source-qualified PHB/XPHB differences remain distinct. The three accepted complete-source fixtures and the eight representative records pass validation; schema validity is supplemented here by source comparison rather than treated as proof of fidelity.

**Closure:** Phase 3 is formally completed and approved by the user on 2026-11-28. The accepted limitations and Step 5 dependencies remain documented above. Phase 4 has not started.
