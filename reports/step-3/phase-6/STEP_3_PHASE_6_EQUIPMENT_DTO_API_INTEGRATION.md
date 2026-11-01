# Step 3 — Phase 6 Equipment DTO and API Integration

**Status:** Phase 6 was explicitly approved and closed on 2026-11-01. Step 3 — Equipment Foundation is completed and approved. This report records the implementation, final validation, accepted limitations, and preserved omissions. Step 4 has not begun.

## Integrated datasets

Read-only repositories load the approved canonical datasets without modifying or remapping their contents:

| Dataset | Loaded records |
| --- | ---: |
| Items | 636 |
| Item Properties | 25 |
| Item Masteries | 8 |

Repositories reject empty or wrong-sized datasets and duplicate IDs. Services provide exact ID and name lookup. Controllers expose collection, ID, and exact-name GET endpoints under `/api/items`, `/api/item-properties`, and `/api/item-masteries`. Unknown ID lookups return HTTP 404. Source-qualified identities and edition distinctions are preserved.

The DTO layer includes typed Item identity/source metadata, category, price, weight, dimensions, weapon and armor structures, armor Dexterity contribution, rarity, Item Property/Item Mastery/ammunition references, capacity, durability, wielder requirements, light emissions, equipment signals, check modifiers, weapon range/damage, binding procedures, tool mechanics, conditional modifiers, weapon special mechanics, and all Item use mechanics. Item Property, Item Mastery, binding resolution, conditional modifier, condition, weapon special-mechanic, use-mechanic, and nested outcome variants use bounded polymorphic DTO records. No schema-defined Item mechanics remain represented by `JsonNode`. No D&D mechanics are interpreted or executed at runtime.

## Remaining `JsonNode` inventory

No schema-defined Item mechanic field remains represented by `JsonNode`. Group 3 completed the then-approved 16 `ItemRecord.useMechanics` variants: poison application, consumable attack, area hazard, trap, binding, ignition, item attack damage, stabilization, ongoing damage, poison exposure, item application, following movement, deployment, area event, condition/effect removal, and consumable saving throw. The later Climber's Kit correction added a seventeenth bounded variant, `ANCHORING_PROCEDURE`.

Implementation groups 1, 2, and 3 are complete. Group 2 adds typed binding procedures and escape/resolution variants, tool activities/proficiency benefits, conditional modifier scopes and condition variants, and all weapon special-mechanic variants. Group 3 adds typed records for all 16 Item use-mechanic variants, including polymorphic resolutions, area geometries/outcomes, consumable and poison outcomes, repeat resolutions, termination procedures, and effect-removal targets. Existing Step 2 DTO structures are reused for ability checks (`RuleAbilityCheck`), damage (`RuleDamageRollValue`), saving throws, attack rolls, d20 modifiers, turn timing (`RuleTurnTiming`), conditions, and typed references. Focused tests exercise every root use-mechanic variant and synthetic schema-supported branches absent from canonical records. No approved schema or canonical dataset was changed.

## Typed DTO continuation checkpoint

Previous typed coverage includes the Item Property, Item Mastery, and Item contents variants; typed Item references; and records for mount, cartridge feed, and other straightforward structures. Groups 1 and 2 typed supporting equipment mechanics, binding, tool, conditional modifier, and weapon special mechanics. Group 3 typed the then-approved 16-variant `useMechanics` union and its nested schema definitions; the Climber's Kit correction adds `ANCHORING_PROCEDURE` as the seventeenth variant. Focused synthetic fixtures cover binding as a `useMechanics` variant, the poison-application saving-throw resolution, and ongoing-damage termination branches absent from canonical records.

No approved-schema incompatibility has been found. Groups 1–3 were implemented and validated before the 2026-11-01 manual review. At that checkpoint Phase 6 remained open pending final review; the corrections and subsequent explicit closure are recorded below.

## Manual-review corrections (2026-11-01)

### Duplicate discriminator properties

Jackson's default `JsonTypeInfo.As.PROPERTY` output writes a type discriminator while the serialized record also emits its own `kind`, `shape`, or `trigger` component. `visible = true` affects deserialization and does not suppress that second serialized property. Item polymorphic DTOs and the reused Rule damage/timing DTOs now use `JsonTypeInfo.As.EXISTING_PROPERTY`, so their DTO component supplies the discriminator once. A raw-token regression test scans each actual API collection response and rejects duplicate object property names at every nesting level.

### Root `sourceTypeCode` removal

Following review, `sourceTypeCode` was removed completely from the Item schema, all 636 normalized Items, all 142 valid representative Item fixtures, all 11 negative Item fixtures, the `ItemRecord` DTO, and API output. It was present in 636 canonical Items, 139 valid fixtures, and 4 negative fixtures. The field had copied the source record's `type` taxonomy; it was not equivalent to canonical `category` and was not needed to preserve domain meaning. Canonical `category`, nested equipment classifications, `sourceMetadata`, and source-qualified identities remain unchanged. The original source files were not modified, and the source taxonomy field was not relocated or replaced.

### Edition removal

Removed root `edition` from the Item schema, `ItemRecord`, the DTO/API representation, all 636 normalized Items, and the 142 representative Item fixtures. The prior dataset contained 255 `classic` and 272 `one` values; 109 records had no edition value. Source-qualified IDs (including `item:phb:*` and `item:xphb:*`) and `sourceMetadata.source` remain unchanged and continue to distinguish records. No Java logic reconstructs edition.

### Rarity cleanup

Removed root `rarity: "none"` from 609 records and `rarity: "unknown"` from 26 records; the remaining record had no rarity field. The schema now permits meaningful source rarity values (`common`, `uncommon`, `rare`, `very rare`, `legendary`, `artifact`, and `varies`) while these absent markers remain invalid. `marketValueRarity` is a separate canonical property and was preserved. DTO/API code performs no rarity mapping or response transformation.

### Armor Dexterity contribution

Added `armor.dexterityContribution` with values `FULL`, `CAPPED_AT_TWO`, and `NONE`. The schema requires the corresponding value for light, medium, and heavy armor. PHB and XPHB light armor receives `FULL` (6 records); medium armor receives `CAPPED_AT_TWO` (10 PHB/XPHB records plus SCAG Spiked Armor); heavy armor receives `NONE` (8 records). The two shield records have no Dexterity-contribution value because their armor class is a separate shield bonus.

Affected Items:

- `FULL`: `item:phb:leather-armor`, `item:phb:padded-armor`, `item:phb:studded-leather-armor`, and the corresponding three `item:xphb:*` records.
- `CAPPED_AT_TWO`: PHB and XPHB `breastplate`, `chain-shirt`, `half-plate-armor`, `hide-armor`, and `scale-mail`, plus `item:scag:spiked-armor`.
- `NONE`: PHB and XPHB `chain-mail`, `plate-armor`, `ring-mail`, and `splint-armor`.

This change leaves armor AC, minimum Strength, and Stealth-disadvantage values unchanged.

## Mechanical corrections (2026-11-01)

### Lance

PHB source `src/main/resources/data/items-base.json $.baseitem[99].entries[0].entries[0]` independently states the close-target disadvantage and the two-handed-when-unmounted restriction. `item:phb:lance` now has separate `LANCE_RESTRICTIONS` and `LANCE_CLOSE_TARGET_PENALTY` mechanics; the latter retains the within-5-feet boundary and disadvantage on attack rolls. The same split is reflected in `datasets/step-3/equipment/v1/item/phb-lance.json`. The Item schema and DTO special-mechanic union now define the close-target case as its own bounded variant.

XPHB source `$.baseitem[100].entries[0]` retains its two-handed-when-unmounted rule and `$.baseitem[100].mastery[0]` references `Topple|XPHB`. `item:xphb:lance` continues to reference `item-mastery:xphb:topple`; its special mechanics do not duplicate Topple or the Hooked Shortspear alternative-save mechanic. Its XPHB Two-Handed property, damage, and source-qualified identity are unchanged.

### Heavy armor Strength movement penalty

The PHB and XPHB base records specify Strength 13 for Chain Mail (`items-base.json $.baseitem[33]` and `[34]`) and Strength 15 for Plate Armor (`[150]` and `[151]`) and Splint Armor (`[196]` and `[197]`). Ring Mail (`[162]` and `[163]`) has no Strength requirement. Each of the six Chain Mail, Plate Armor, and Splint Armor records now expresses a −10-foot walking-speed change under `CONDITIONAL_MOVEMENT_MODIFIER`, conditioned on the wearer being below that armor's requirement. The PHB and XPHB Splint records now also preserve the source Strength 15 value, previously absent from their canonical `minimumStrength`. The same mechanics are included in the available PHB Chain Mail representative fixture. No penalty was added to Ring Mail or armor without a minimum Strength requirement.

The Item schema extends the existing conditional modifier with a typed movement scope, movement-speed change, and below-armor-requirement condition. Java DTOs provide corresponding enum and record types. The extension applies to conditional movement modifiers while retaining the existing D20 modifier contract.

### Oil (flask)

Reviewed independently against PHB `src/main/resources/data/items.json $.item[1425]` and XPHB `$.item[1424]`. No canonical schema, DTO, or data change was needed: the current records already model the applications separately and preserve the edition differences. `item:phb:oil-flask` uses the action and ranged weapon attack, the 5-foot splash and 20-foot throw options, coating on a hit, the 1-minute drying window, and an additional 5 fire damage if the target takes fire damage before drying. Its separate ground application covers a 5-foot square, burns for 2 rounds, deals 5 fire damage on entry or end of turn, and limits each creature to once per turn. `item:xphb:oil` instead uses the Attack action to replace one attack, a Dexterity save against 8 + Dexterity modifier + proficiency bonus, coating on a failed save for 1 minute, and a separate Utilize ground application with the same 2-round duration, damage, and per-turn limit. XPHB's six-hour lamp/lantern fuel behavior remains represented through the corresponding XPHB lantern `lightSource.fuel` references; PHB fuel references remain on the PHB lantern records.

Focused regression coverage verifies the two independent PHB Lance mechanics, the XPHB Topple reference, all six armor penalties and the Ring Mail exception, and both Oil application/resolution variants. No other item-specific manual-review findings were changed.

## Equipment corrections (2026-11-01, continued)

### Ball Bearings and Caltrops

Compared against PHB `src/main/resources/data/items.json $.item[156]` (Ball Bearings) and `$.item[346]` (Caltrops), plus XPHB `$.item[155]` and `$.item[345]` respectively. `sideFeet` now consistently represents the square's side length; `withinFeet` is only the placement distance from the user. The Item schema documents those meanings.

For PHB Ball Bearings (`item:phb:ball-bearings-bag-of-1-000`), the affected square is 10 feet on a side, with no source-specified placement distance or recovery time. The trigger is crossing the area; a DC 10 Dexterity save can avoid Prone, and moving through at half speed avoids the save. Removed the inferred 10-minute recovery and first-entry-per-turn limit. XPHB Ball Bearings (`item:xphb:ball-bearings`) explicitly specifies placement within 10 feet, first entry on a turn, and 10-minute recovery; those remain.

For PHB Caltrops (`item:phb:caltrops-bag-of-20`), the 5-foot-square area has no source-specified placement distance or recovery time. Entering requires a DC 15 Dexterity save; failure stops movement, deals 1 piercing damage, and reduces walking speed by 10 feet until the creature regains at least 1 hit point. Moving through at half speed avoids the save. Removed the inferred placement distance and first-entry-per-turn limit. XPHB Caltrops (`item:xphb:caltrops`) explicitly specifies placement within 5 feet, first entry on a turn, and 10-minute recovery; its DC 15 save and failed-save Prone/speed-to-zero effects remain as normalized.

### Antitoxin

Compared against PHB `items.json $.item[96]` and XPHB `$.item[95]`. PHB says a creature drinks the vial and gains advantage on saving throws against poison for 1 hour, with no benefit to undead or constructs; it specifies no activation timing. XPHB explicitly says the user drinks it as a Bonus Action and gains advantage on saves to avoid or end Poisoned for 1 hour. These are source-version differences for the same operation, not separate operations requiring interchangeable Action/Bonus Action choices. No PHB Action was inferred. Both modifiers now target saving throws; PHB's creature-type exclusions remain, and XPHB's previous `Poisoned`-state restriction was removed because it incorrectly excluded saves to avoid that condition. XPHB's Bonus Action and self-use semantics remain.

### Individual PHB Caltrop

PHB `src/main/resources/data/items.json $.item[344]` (`Caltrop`) and `$.item[346]` (`Caltrops (bag of 20)`) have identical entry text, including the procedure to spread a single bag over a 5-foot square. That is the bag's use mechanic, not an independently defined use for one loose Caltrop. Removed `useMechanics` from `item:phb:caltrop` and its representative fixture only. The individual record retains its source metadata, identity, category, 5-copper price, and 0.1-pound weight. `item:phb:caltrops-bag-of-20` retains its `AREA_HAZARD` unchanged and continues to reference the individual Caltrop with quantity 20.

### Military Saddle

Compared against PHB `items.json $.item[1328]` and XPHB `$.item[1329]`. Both grant advantage on checks to remain mounted; XPHB explicitly names ability checks. `item:phb:military-saddle` and `item:xphb:military-saddle` now scope advantage to ability checks about remaining mounted and condition it on the user using that Item. Added the reusable `USER_USING_ITEM` condition and `REMAIN_MOUNTED` check topic to the existing conditional modifier schema/DTO vocabulary. Added representative PHB and XPHB Military Saddle fixtures. No unconditional riding-check advantage was introduced.

### Climber's Kit and Backpack (2026-11-01)

Compared the original PHB and XPHB source entries independently: `src/main/resources/data/items.json $.item[438]` (PHB Climber's Kit), `$.item[439]` (XPHB Climber's Kit), `$.item[135]` (PHB Backpack), `$.item[136]` (XPHB Backpack), `$.item[730]` (PHB Explorer's Pack), and `$.item[731]` (XPHB Explorer's Pack). Original source files were not changed.

The Climber's Kit records no longer encode anchoring as an ability-check activity or an untyped task description. Both now use a typed `ANCHORING_PROCEDURE` with an action activation, fixed anchor point, 25-foot fall limit, 25-foot distance restriction, and a distinct release requirement. PHB scopes the distance restriction to climbing and specifies no release timing. XPHB scopes it to all movement and specifies a Bonus Action to undo the anchor. The XPHB activation references its Utilize action; the PHB activation references Use an Object. Neither record grants general advantage on climbing checks. The Item schema and DTO union gained this bounded use-mechanic variant and its typed restrictions/release structures.

Both Backpack records retain the source-supported internal capacity of 30 pounds and 1 cubic foot. The standalone Items have no `contents`; Explorer's Pack records separately reference one Backpack and their other contents. PHB alone says items such as a bedroll or coil of rope can be strapped outside the Backpack; because no amount is specified, the PHB record now has separate qualitative `externalAttachmentCapacity` data with those examples and no numerical limit. XPHB says the Backpack can serve as a saddlebag but defines no additional capacity or distinct procedure; that alternate-use phrase remains an interpretation limitation and was not conflated with PHB's outside-strapping allowance. This small schema/DTO extension is separate from internal storage and performs no weight or inventory calculations.

Added representative PHB/XPHB Climber's Kit fixtures and an XPHB Backpack fixture; updated the PHB Backpack fixture. No other Items changed.

### Signal Whistle and Tent (2026-11-01)

Audited the `signals` property across all 636 canonical Items. Exactly four Items use it: `item:xphb:bell`, `item:xphb:signal-whistle`, `item:toa:arcanaloth-s-music-box`, and `item:wdmm:orb-of-gonging`. They share a genuine equipment capability—action-activated audible output with a source-defined range—while retaining item-specific ranges and activation references. The dedicated signal schema, `ItemSignal` DTO, and tests remain in place; no signal was migrated into `useMechanics`.

Source checks: XPHB Bell is `src/main/resources/data/items.json $.item[190]` (60 feet); XPHB Signal Whistle is `$.item[2016]` (Utilize action, 600 feet); Arcanaloth's Music Box is `$.item[101].entries[0]` (action-operated music, 60 feet); and Orb of Gonging is `$.item[1449].entries[0]` (action-operated gonging, 600 feet). PHB Signal Whistle at `$.item[2015]` has no entry describing a signal or audible range, so `item:phb:signal-whistle` remains without signal mechanics; no distance or effect was inferred. The audit test asserts the exact four-record usage set and the PHB omission.

Compared the tent entries independently: XPHB Tent is `src/main/resources/data/items.json $.item[2283].entries[0]` and PHB Two-Person Tent is `$.item[2358].entries[0]`. Both explicitly sleep two creatures, so `capacity.creatureCount` is 2 on `item:xphb:tent` and `item:phb:two-person-tent`. The existing Item schema capacity definition and `ItemCapacity` DTO gained an optional positive integer `creatureCount`; source identities, names, reprint link, price, weight, properties, and contents remain distinct and unchanged. No resting, weather-protection, or other shelter effects were added. XPHB's Small-or-Medium qualifier is documented but is not represented by the requested count-only capacity field; no separate occupancy model was introduced.

Added representative PHB Two-Person Tent and XPHB Tent fixtures. The valid representative fixture total is now 149.

### Validation for this correction set

At the preceding correction checkpoint (before the Climber's Kit fixtures were added), schema validation passed for all 669 canonical records and all 144 representative Item fixtures. All 11 negative Item fixtures failed validation as expected. The focused tests covered the source-specific area geometry, movement/save/recovery behavior, standalone Caltrop/bag relationship, Antitoxin timing and limits, and conditional Saddle advantage. Round-trip and collection/ID/name API-equivalence tests passed for all 669 records; the full Maven suite passed with 91 tests across 14 suites.

For the Climber's Kit and Backpack correction, schema validation passes for all 636 canonical Items, 25 Item Properties, and 8 Item Masteries. All 147 representative Item fixtures validate, and all 11 negative Item fixtures remain invalid. The focused Item suite passes all 13 tests, including new edition-specific anchor and Backpack assertions. Round-trip and collection/ID/name API-equivalence checks pass across all 669 canonical records. The full Maven suite passes with 92 tests across 14 suites and no failures or errors. `git diff --check` reports no whitespace errors; it emits LF-to-CRLF working-tree warnings.

For the Signal Whistle audit and tent capacity correction, schema validation passes for all 636 canonical Items, 25 Item Properties, and 8 Item Masteries; all 149 representative Item fixtures validate, and all 11 negative fixtures remain invalid. The focused Item suite passes all 14 tests. Full-catalog DTO round-trip and collection/ID/name API-equivalence checks pass for all 669 records. The full Maven suite passes with 93 tests across 14 suites, 0 failures, and 0 errors. No original source files changed.

### Final focused manual-review cleanup (2026-11-01)

| Finding | Source evidence and current representation | Assessment and action |
| --- | --- | --- |
| Soothsalts | `src/main/resources/data/items.json $.item[2083].entries[0..1]` explicitly describes oral lozenge-sized doses, Intelligence-check advantage for 1d4 hours, and a cumulative DC 15 Constitution save per dose against Exhaustion. Canonical `item:egw:soothsalts` already represents `method: ORAL`, the per-dose save, cumulative Exhaustion, and the benefit duration. | **Minor correction.** The `ORAL` method and save mechanics are source-backed. The advantage trigger's `EAT` value narrowed the source's oral dose wording without support. Changed only that condition to generic `USE`; preserved the `ORAL` consumable method and all other mechanics. |
| Potion of Healing | Manifest records `$.records[1840]` / `items.json $.item[1610]` (`Potion of Healing|DMG`) and `$.records[1841]` / `$.item[1611]` (`Potion of Healing|XDMG`) both have `scopeDisposition: STEP_9`. Their respective rationales cite the magical healing effect, with XDMG additionally allowing administration to a nearby creature. | **Correct.** Assigned to Step 9; no canonical Step 3 Item and no scope change. No approval requested. |
| Powered Armor | Manifest records `$.records[1894]` / `items.json $.item[1664]` (`Powered Armor|LLK`) and `$.records[1895]` / `$.item[1665]` (`Powered Armor|QftIS`) both have `scopeDisposition: STEP_9`. Reasons identify advanced powered functions, including life support, flight, and other powered defenses or capabilities. | **Correct.** Assigned to Step 9 under the approved advanced-equipment boundary; no scope change. No approval requested. |
| Carriage | Manifest records `$.records[607]` / `items.json $.item[377]` (PHB) and `$.records[608]` / `$.item[378]` (XPHB) have `scopeDisposition: STEP_3`; the basis says ordinary carriage with price/weight only and no vehicle stat block or supernatural function. Neither source item has `entries`; `src/main/resources/data/vehicles.json` contains no Carriage stat-block record. Canonical PHB/XPHB Items are `LAND_TRANSPORT` with price and weight only. | **Correct.** Classified and represented as ordinary Step 3 transport equipment, distinct from vehicle stat blocks. No change. |
| Sinda berries | Source `src/main/resources/data/items.json $.item[2052].entries[0..1]` describes growth, 1d4-month regrowth, 24-hour freshness, and advantage on disease/poison saves for 24 hours after consuming at least ten fresh berries. Manifest record `$.records[2282]` (`Sinda berries (10)|ToA`) classifies it `STEP_3` as an ordinary consumable plant with those source-defined properties. Canonical `item:toa:sinda-berries-10` contains the disease/poison saving-throw benefit and duration. | **Minor correction.** The benefit is represented. Its `EAT` trigger excluded the source's crushed-into-a-drink option, so changed only the trigger to generic `USE`. Growth, regrowth, and freshness remain deferred and are explicitly listed in `doc/item/omitted.md` under Sinda berries at `items.json $.item[2052].entries[0]`; no deferred mechanics were implemented. |

Added focused regression assertions for Soothsalts' oral per-dose save and the generic consumption conditions for Soothsalts and Sinda berries. Updated only their two canonical records and their two existing representative fixtures. No schema, manifest, source data, or other Items changed.

Validation after this manual-review cleanup: all 636 canonical Items, 25 Item Properties, and 8 Item Masteries pass schema validation; all 149 representative Item fixtures validate and all 11 negative fixtures remain invalid. The focused Item suite passes all 15 tests. DTO round-trip and collection/ID/name API-equivalence checks pass for all 669 canonical records. The full Maven suite passes with 94 tests across 14 suites, 0 failures, and 0 errors. At that correction checkpoint, no Step 3 scope classifications or phase/step statuses were changed; the user approved closure subsequently on 2026-11-01.

## API contract

| Dataset | Collection | Identity | Exact name |
| --- | --- | --- | --- |
| Items | `GET /api/items` | `GET /api/items/{id}` | `GET /api/items/name/{name}` |
| Item Properties | `GET /api/item-properties` | `GET /api/item-properties/{id}` | `GET /api/item-properties/name/{name}` |
| Item Masteries | `GET /api/item-masteries` | `GET /api/item-masteries/{id}` | `GET /api/item-masteries/name/{name}` |

## Validation

- All 669 records deserialize and serialize to JSON semantically equivalent to their canonical datasets.
- JSON Schema Draft 2020-12 validation passes for all 669 normalized Items, Item Properties, and Item Masteries; all 149 current representative Item fixtures also validate against the updated Item schema.
- The `sourceTypeCode`-free Item schema and records pass validation; no Java DTO, API response, test, or representative/canonical Item record retains the field.
- All 11 negative Item fixtures still fail Item schema validation for their intended invalid content and contain no `sourceTypeCode`.
- API collection, identity, and exact-name responses were compared against canonical data for all 669 records, including repeated names and source-qualified IDs.
- Item references, Item Property references, Item Mastery references, and other canonical relationship values are included in the no-loss round-trip and response comparisons.
- Raw API JSON duplicate-property checks pass for the Items, Item Properties, and Item Masteries collections, including nested polymorphic structures.
- Focused equipment integration tests: 15 passed, 0 failed.
- Full Maven test suite: 94 tests across 14 suites passed, 0 failures, 0 errors.
- Schema validation passes for all 669 canonical records and all 149 representative Item fixtures; all 11 negative Item fixtures remain invalid. Additional positive and negative cases cover conditional movement modifiers; split PHB Lance schema validation passes.
- The Item schema, normalized Item dataset, and representative Item fixtures changed as documented above. Original source files were not changed.

## Phase 6 closure

The user explicitly approved Phase 6 and closed Step 3 on 2026-11-01. The final approved integration contains 636 Items, 25 Item Properties, and 8 Item Masteries (669 canonical records total). DTO serialization/deserialization round-trip and collection, ID, and exact-name API-equivalence checks passed for all 669 records. All 149 representative Item fixtures validate, and all 11 negative fixtures remain invalid as intended. The full Maven test suite passed: 94 tests across 14 suites, with 0 failures and 0 errors.

All documented omissions, unresolved references, accepted limitations, deferred mechanics, and Step 9 scope assignments remain in force. No Step 4 work has begun.

No Step 4 or unrelated work was started.
