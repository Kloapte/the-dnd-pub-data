# Step 4 Phase 3 — Batch 3 Implementation Report

**Status (updated 2026-11-28):** Batch 3 is formally accepted by the user. GAP-04 and GAP-05 are resolved. Step 4 Phase 3 is formally completed and approved following final representative review. Phase 4 has not started.

## Scope and outcome

This pass implements GAP-04 (interaction policies, restrictions, and exceptions) and GAP-05 (selectable mechanic groups). It preserves the nine optional mechanic groups and all eight approved representative records. No canonical source data, Java DTO, API, or runtime behavior was changed. No shared Common schema change was needed.

The Spell schema now has 85 definitions (four added to the 81-definition Batch 2 baseline). The local-reference contract has 133 schema sites (seven added to the 126-site baseline). It declares selection identities, category-specific candidate references, selection lifecycle references, and area-constraint references. Contract coverage checks still derive the set of schema declaration/reference sites and reject schema/contract drift.

## Implemented structures

- `mechanicSelection` describes available effect or interaction-policy candidates, cardinality (`one`, `oneOrMore`, `anySubset`), actor, selection timing, lifecycle reference, and `onlySelectedCandidates` activation. Candidate references are typed and local. DM-provided effect alternatives have a bounded `sourceDefinedAlternative` form without an arbitrary payload.
- `typedValueChoice` describes caster-selected creature-type subsets and selecting one damage type from the owning damage roll. It reuses the owning roll's damage-type list.
- `areaConstraint` describes non-overlap between independent resulting areas using the same source-qualified spell identity. It does not prescribe cast failure or overlap resolution.
- `withinAreaInteractionRule` represents an interaction occurring inside an area without a boundary-crossing direction.
- Existing interaction policies and password exceptions were extended for travel restrictions, portal entry, sensor placement/crossing, blocked perception modes, and owning-mechanic exception consequences.
- Trigger frequency supports `perAffectedCreature` for once-per-turn triggers. This keeps a creature's first-entry cadence independent of other creatures and of a separate start/end-turn trigger.

Semantic validation checks selection category and candidate types, unique candidate ownership, duplicate candidates, selection lifecycle compatibility, local area existence, and password-exception owner/consequence/condition alignment. Selection cannot reference another selection: category-typed references reject that structure, preventing selection-of-selection and circular activation by construction. Schema validation remains authoritative for structure; the validator does not create player-selection state or execute mechanics.

## Source-fidelity review

### PHB Forbiddance

Canonical: `datasets/step-4/phase-3/spell/v1/spell-phb-forbiddance.json`.

Source: `src/main/resources/data/spells/spells-phb.json`, `$.spell[146]`.

- Root geometry and casting fields remain source-aligned: touch range, 10-minute casting time, one-day duration, ritual, up to 40,000 square feet of floor area, and 30-foot height (`$.spell[146]` root and `$.spell[146].entries[0]`).
- Three distinct inbound travel rules represent teleportation, portal entry, and general planar access (`$.spell[146].entries[0]`). The named planar origins and Plane Shift references are not made exhaustive.
- The caster's one-or-more creature-type choice and radiant/necrotic damage-type choice remain separate (`$.spell[146].entries[1]`).
- First entry once per turn is scoped per affected creature. Damage to a creature starting its turn in the area is a separate every-occurrence trigger (`$.spell[146].entries[1]`).
- A caster-established optional password exempts only from the owning damage effect; exemption persistence remains source-defined (`$.spell[146].entries[2]`). No password value is stored.
- Non-overlap applies to independent resulting areas of the same source-qualified spell; it does not invent cast failure (`$.spell[146].entries[3]`). Daily same-location casting for 30 days, permanence until dispelled, and final-casting material consumption remain represented. Missed-day reset and cross-edition area comparison remain unspecified.

### XPHB Forbiddance focused fixture

Fixture: `datasets/step-4/phase-2/spell/v1/focused-source-backed--forbiddance-xphb.json`.

Source: `src/main/resources/data/spells/spells-xphb.json`, `$.spell[150]` and `$.spell[150].entries[0..3]`; Phase 1 occurrence SPM-1873.

The fixture retains XPHB's additional Aberration option and end-of-turn-in-area trigger. It does not import PHB's start-of-turn trigger. Other common ward mechanics are represented within the declared focused scope.

### XPHB Mordenkainen's Private Sanctum

Canonical: `datasets/step-4/phase-3/spell/v1/spell-xphb-mordenkainens-private-sanctum.json`.

Source: `src/main/resources/data/spells/spells-xphb.json`, `$.spell[246]`.

One `anySubset` selection owns six independently declared policies: sound restriction; vision restriction including Darkvision; sensor appearance and perimeter crossing; Divination targeting; inward and outward teleportation; and planar travel within the area (`$.spell[246].entries[2].items[0..5]`). All six policy candidates and the selection reference the same spell lifecycle. The source does not state that policy choices can change during repeated casting or that identical selections are required to establish permanence.

Previously approved details remain: equal bounded cube dimensions (5–100 feet), the maximum-dimension upcast interpretation, daily casting for 365 days, and permanent-until-dispelled completion (`$.spell[246].entries[0]`, `$.spell[246].entries[3]`, `$.spell[246].entriesHigherLevel[0].entries[0]`).

Canonical mechanics are located at PHB Forbiddance `$.mechanics.targeting[0].eligibilityChoice`, `$.mechanics.spatial.triggers[0..1]`, `$.mechanics.effects[0].outcomes[0].effects[0]`, `$.mechanics.interactionPolicies[0..2]`, and `$.mechanics.spatial.areaConstraints[0]`. Private Sanctum's six candidates are `$.mechanics.interactionPolicies[0..5]`; the selector is `$.mechanics.interactionPolicies[6]`, whose candidate references point to those policy IDs.

## Additional focused fixtures

| Fixture | Source evidence | Coverage |
|---|---|---|
| `focused-source-backed--guards-and-wards-xphb-selection.json` | `spells-xphb.json`, `$.spell[170].entries[6].entries[1].items[0]` and `[3]`; SPM-2250 | Focuses on selection references and ownership. The two candidate payloads are abbreviated to typed light/weather changes; option quantities, placement, programming, and other independently stated effect details are outside this fixture's declared scope. The remaining three choices are also outside scope. |
| `focused-source-backed--hallow-dm-alternative-phb.json` | `spells-phb.json`, `$.spell[170].entries[2]`; SPM-979 | Typed DM-provided alternative with no generic payload. |
| `focused-source-backed--arcane-lock-password-phb.json` | `spells-phb.json`, `$.spell[14].entries[0]`; SPM-553 | Optional caster-established password suppresses only the owning policy for one minute. |

These are focused schema fixtures, not new representative conversions. Canonical records describe available choices only; none records actual player choices.

## Validation results

- `npm run validate:spell-schema`: **PASS** — 24 positive fixtures accepted (3 complete source-backed, 11 focused source-backed, 10 synthetic); 85 negative fixtures rejected for their asserted reasons.
- `npm run validate:spell-phase3`: **PASS** — all eight representative records accepted by the same structural and semantic validator.
- Local-reference contract site coverage: **PASS** — all 133 sites are declared; stale and missing sites are rejected by the coverage checker.
- JSON parsing and strict UTF-8/no-BOM checks: **PASS** — 113 Spell schema, contract, fixture, and canonical JSON files parsed and contained no UTF-8 BOM.
- `mvn test`: **PASS** — 77 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS.
- `git diff --check`: **PASS** — no whitespace errors. Git emitted line-ending normalization warnings for several pre-existing modified files; no content changes were made to those unrelated files.

The historical Step 2 Alien Technology validator discrepancy remains separate technical debt and was not investigated or modified in this pass.

## Fixture changes

The positive suite increased from 20 to 24 with four focused source-backed examples. The negative suite increased from 69 to 85 with 16 selection, ownership, lifecycle, typed-choice, exception, area-reference, interaction-direction, and trigger-frequency cases. Negative fixtures assert specific schema errors or semantic-validator diagnostics rather than accepting arbitrary rejection.

## Remaining limitations and ambiguities

- Forbiddance does not specify missed-day reset behavior. Comparison with an area created under another source-qualified edition remains an unresolved cross-edition interaction question.
- Private Sanctum does not state whether selected policies may change across repeated castings or whether the same selection is needed for permanence.
- `anySubset` describes available choices and allows an empty through complete selection; player selections are intentionally not stored.
- Area overlap is represented as a prohibited relationship between resulting areas; the source does not establish a casting failure or resolution procedure.
- Hallow's DM-provided alternative remains source-defined because the DM's alternative is not specified by the spell.
- Creature statistics, traits, actions, and independent creature behavior remain Step 5 data.

No unapproved effect variant or generic expression/payload was introduced. No unexpected cross-domain schema or DTO changes were required.

## Acceptance and current Phase 3 status

The user formally accepted Batch 3. GAP-04 and GAP-05 are resolved for the approved implementation scope. The remaining source ambiguities listed above are documented limitations accepted at Phase 3 closure. All ten originally identified Phase 3 gaps are resolved across the three accepted batches. The final representative conversion review formally closed Phase 3 on 2026-11-28. No Phase 4 work has started.
