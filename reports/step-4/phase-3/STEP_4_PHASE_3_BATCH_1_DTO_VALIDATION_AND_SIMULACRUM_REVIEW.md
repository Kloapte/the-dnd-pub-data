# Step 4 Phase 3 — Batch 1 DTO Compatibility, Validator, and Simulacrum Review

**Status:** Batch 1 is formally accepted by the user. This report records DTO compatibility, Step 2 source indexing and validator repairs, the approved Simulacrum conversion correction, and validation results. At the time of this batch report, Phase 3 remained in progress; Phase 3 was formally closed after subsequent Batch 2/3 acceptance and final representative review on 2026-11-28. No schema was changed during this follow-up.

## Shared damage-roll DTO compatibility

The shared `common.damageRoll` schema is referenced by the Item, Disease, Rule, and Spell schemas. Item DTOs use `RuleDamageRollValue` and its polymorphic `RuleDamageRollBase`; Rule uses the same roll model. `RuleDiceDamageBase` is the DICE base DTO. Disease's `DamageOnTriggerEffect` instead uses `DiseaseDamageRoll`, which currently has its own narrower `count`/`die` shape. No Spell DTO exists or was added.

`RuleDiceDamageBase` and `DiseaseDamageRoll` now each carry a nullable `Integer modifier`. Their existing `NON_EMPTY` inclusion omits a null modifier while retaining an explicit zero. Existing constructors/deserialization remain compatible because the new record component is optional. Existing records without a modifier continue to deserialize with `modifier == null` and serialize without a new field. Item required no separate DTO change because it reuses the Rule roll base.

Added DTO round-trip assertions cover positive (`5`), negative (`-3`), zero (`0`), and absent modifiers for both DTOs. The absent case asserts that round-trip output omits `modifier`, while the explicit zero case asserts that `modifier: 0` is retained.

## Step 2 validator path and manifest investigation

`tools/scripts/step-2/validate-core-rules.cjs` derived the repository root with `path.resolve(__dirname, '../..')`. From `tools/scripts/step-2`, that resolves to the `tools` directory and caused reads under `tools/src/...`. The root calculation now uses `../../..`.

The source-accounting manifest was not missing, regenerated, or fabricated. Git history confirms it was moved intact from `reports/step-2/CORE_RULES_PHASE_3_SOURCE_ACCOUNTING.json` to `reports/step-2/phase-3/CORE_RULES_PHASE_3_SOURCE_ACCOUNTING.json` in commit `e84099d` (“Started Step 3”), as a 100% rename. The validator's four references now use the current path.

Spell source indexing now derives from the same approved source-catalog inventory used to reconcile `source-identities.json`: it recursively includes JSON catalogs under `src/main/resources/data/spells/`, rather than hardcoding PHB or XPHB editions. The identity remains the exact triple of target type, source code, and slugged name. This does not broaden the source scope beyond the existing all-spell-catalog inventory. Focused regression checks cover PHB and XPHB Heal, a nonexistent spell, a wrong edition qualifier, an out-of-catalog source qualifier, and a PHB-only Branding Smite name that must not resolve as XPHB.

After these repairs, `npm run validate:core-rules` passes the previously failing `disease:fraif:mudpox` → `spell:xphb:heal` source-reference check and advances to a separate metadata mismatch: source `rule:dmg:alien-technology` has `reprintedAs: Alien Technology|XDMG`, while its existing Phase 3 canonical record omits the resulting `rule:xdmg:alien-technology` reference. This unrelated Step 2 canonical/source metadata discrepancy is reported and left unchanged, as requested. No source-resolution rule was weakened.

## Simulacrum source-fidelity review and GAP-09 correction

Source: `src/main/resources/data/spells/spells-xphb.json`, `$.spell[311].duration[0]` and `$.spell[311].entries[3]`.

- The root duration is permanent and has `ends: ["dispel"]`.
- The prose says the simulacrum lasts until it drops to 0 hit points, then reverts to snow and melts away. It separately says that casting this spell again instantly destroys simulacra created by the caster.
- The Phase 2 complete fixture includes `effectDispelled`, the 0-HP threshold, and recasting in the created-entity lifecycle.
- The Phase 3 record initially included the 0-HP threshold and recasting, but omitted `effectDispelled`.
- The schema already supports an `effectDispelled` lifecycle termination. This is not a schema limitation, and the source does not say that the prose clauses override the spell's root duration.

Finding and correction: the Phase 3 record initially had an incomplete lifecycle relative to the root duration and Phase 2 fixture. The approved correction added `effectDispelled` to `simulacrum-lifecycle.ends`, retaining the independent entity-control references and the 0-HP/recast outcomes. This is a conversion correction, not a schema extension or lifecycle dependency structure.

## Verification

- `npm run validate:spell-schema`: **PASS** — 18 positive and 50 intended negative fixtures; 75 Spell schema definitions and 106 local-reference contract sites.
- `npm run validate:spell-phase3`: **PASS** — all eight Phase 3 representative records accepted using the same schema and semantic validator.
- `npm run validate:core-rules`: **FAIL on an additional existing mismatch** — `rule:dmg:alien-technology` omits its source-backed XDMG reprint identity. The exact-source spell-index regression checks pass before the validator reaches this failure. No unrelated correction was made and no failing check was bypassed.
- Maven DTO/API regression tests: **previous execution PASS — 33 tests**. The latest requested execution was **BLOCKED**: the configured repository at `C:\.m2\repository` is inaccessible, and a workspace-local retry could not resolve Spring Boot parent POM `4.0.5` because Maven Central network access is denied. The blocked latest execution is not reported as passing.
- UTF-8/no-BOM and JSON parsing checks: **PASS** for affected JSON artifacts. `git diff --check`: **PASS**.

## Accepted limitation and separate historical Step 2 debt

Git history confirms the source-data mismatch predates Batch 1: the Alien Technology canonical record was authored in commit `f03d303` on 2026-10-26, with DMG page 268 metadata and no XDMG reprint identity. The repaired full core-rules validator now detects that inherited discrepancy. It is accepted as a non-blocking limitation for Step 4 Batch 1 and tracked separately in the Step 2 roadmap entry for a dedicated canonical-data review against the repaired validator, correction of any historical defects found, and full Step 2 regression validation. No Step 2 canonical record or validator requirement was changed in this closure.

GAP-09's Simulacrum correction is implemented and validated. The shared modifier is implemented in Rule and Disease DTOs; Item reuses the Rule DTO. The previous 33-test Maven pass is recorded, while the latest requested test attempt remains blocked by environment dependency resolution.

At the time this Batch 1 closure was recorded, Batch 2 and Batch 3 and the final representative review remained. No Batch 2 or Batch 3 design/implementation, Phase 4 work, commit, or push was performed in that closure.

## Batch 1 acceptance summary

| Gap | Status | Remaining boundary |
|---|---|---|
| GAP-01 — accumulating magnitude | Resolved by the approved typed scaling rule and Delayed Blast Fireball conversion. | Causal detonation branches remain Batch 2. |
| GAP-03 — floor-area geometry | Resolved for Forbiddance's bounded floor area and fixed height without invented footprint dimensions. | Portal, password, and overlap policies remain Batch 3. |
| GAP-06 — geometry scaling | Resolved for XPHB Private Sanctum's +100-foot upcast increase to each selectable maximum. | Maximum-bound meaning remains documented as a source-supported interpretation. |
| GAP-07 — entity control duration | Resolved; PHB Finger of Death is permanent and XPHB duration remains unspecified. | Finger of Death causal animation timing remains Batch 2. |
| GAP-08 — combined damage roll | Resolved in shared schema and Rule/Item/Disease DTOs; positive, negative, zero, and absent modifier round trips pass. | No Spell DTO was introduced at this stage. |
| GAP-10 — calendar period | Resolved with distinct PHB one-year, XPHB 365-day, and PHB Forbiddance 30-day periods. | Missed-day continuity remains source-defined where silent. |
| GAP-09 — Simulacrum lifecycle | Resolved by conversion correction; dispelling, 0 HP, and recasting are separate lifecycle terminations. | Creature statistics and independent behavior remain Step 5. |

Batch 1 is formally accepted. At its closure checkpoint, schema checks passed with 18 positive and 50 negative fixtures, 75 definitions, and 106 reference-contract sites; the then-current Maven execution was blocked by environment dependency resolution. Those figures and test status are historical and superseded by current totals/results in `STEP_4_PHASE_3_REPRESENTATIVE_CONVERSION_REVIEW.md`. The historical Alien Technology discrepancy remains separately registered Step 2 technical debt. **Current Phase 3 status:** Batches 1, 2, and 3 are accepted; all ten identified gaps are resolved; and Phase 3 was formally completed and approved after final representative review on 2026-11-28.
