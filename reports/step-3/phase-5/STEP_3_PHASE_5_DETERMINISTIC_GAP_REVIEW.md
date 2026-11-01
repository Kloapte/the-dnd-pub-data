# Step 3 — Phase 5 Deterministic Gap Review

**Status (2026-10-31):** Phase 5 was explicitly approved and closed by the user after review of the full-catalog normalization, approved remediation areas, validation evidence, and documented limitations. The 636 Item, 25 Item Property, and 8 Item Mastery datasets passed schema, identity, and typed-reference checks at closure. Historical checkpoints and the final Phase 5 results follow. Phase 6 is now authorized; see the [Phase 6 equipment integration report](../phase-6/STEP_3_PHASE_6_EQUIPMENT_DTO_API_INTEGRATION.md). Phase 4 remains approved and closed.

## Review scope and evidence

Reviewed the authoritative Phase 4 manifest dispositions for all **636 Step 3 records**: 230 `items-base.json` records and 406 `items.json` records. Step 9 (1,977) and out-of-scope (359) records were not reclassified. Each Step 3 source record was checked against the approved Item contract, its prior individual Phase 4 source-meaning review, and the representative fixtures.

The existing Item, Item Property, and Item Mastery schemas validate all 124 representative fixtures: 100 Items, 16 Item Properties, and 8 Item Masteries. This confirms fixture compatibility, not full source-mechanics coverage. The approved Item schema already represents ordinary weapon/armor facts, price and weight, capacity, pack references, light/fuel, poison coating, consumable damage, area hazards, traps, binding, equipment checks, limited uses, signals, durability, and ongoing damage. Phase 3 fixtures exercise representative examples of these structures.

A source-field census across the 636 records found no unrecognized `sourceTypeCode` values. The two records lacking source `type` are Orb of Gonging (`items.json $.item[1449]`) and Thessaltoxin (`$.item[2296]`); neither field is required by the canonical Item contract, and their source meaning remains represented by other fields. Notable structured-field coverage includes 26 `age` values, 37 `ammoType` links, 30 `packContents` records, three `attachedSpells` fields, and one `resist` field.

Reference checks found 255 `reprintedAs` links and one copy target, all resolvable to exact source identities. Of 37 ammunition links, 27 are source-qualified; the other 10 resolve using the weapon’s source context to the matching ammunition record. Pack contents contain 149 Item-like references: 146 source-qualified matches, two unqualified ammunition names that resolve uniquely in context, and one generic Holy Symbol group reference. Eight additional pack contents are source-labeled special contents without standalone Item identities. The three `attachedSpells` values match spell names, but each name has both PHB and XPHB candidates, so the source does not select a canonical edition target.

## Numbered gap register

### 1. Poison delivery and condition outcomes — high priority

**Type:** Schema and interpretation gap. **Affected records:** `items.json $.item[118..119]`, `[209]`, `[379..380]`, `[558]`, `[634]`, `[720..721]`, `[747]`, `[1131]`, `[1232]`, `[1269..1270]`, `[1432..1433]`, `[1479..1480]`, `[1670]`, `[2296]`, `[2332..2333]`, `[2352..2353]`, `[2360]`, and `[2501]`.

The current `poisonApplication` contract is specifically shaped around coating one weapon or three ammunition pieces, with a one-minute potency period. `poisonAdministration` records ingestion, inhalation, injury, or contact, but does not model those delivery procedures. `consumableOutcome` represents damage, ongoing damage, and coating, but not the recurring condition outcomes in these records: Poisoned/Blinded/Paralyzed/Unconscious, conditional incapacity, wake conditions, repeat saves, forced attacks, or the truth restriction. Ongoing damage already represents the repeated damage portion of Pale Tincture and Prespra, but not Pale Tincture’s no-healing clause or Prespra’s associated conditions.

**Recommended resolution:** Retain the coating procedure for weapon use. Review a small reusable poison/consumable outcome extension for source-supported delivery, conditions, repeat/end rules, and conditional restrictions, reusing Step 2 saving-throw, condition, and damage contracts. Treat Biza’s compelled attack (`$.item[209]`) separately if it cannot be represented without implying an execution engine. This affects a recurring catalog pattern, so item-specific poison schemas would multiply exceptions.

### 2. Thessaltoxin transformation — high priority

**Type:** Schema/mechanical gap. **Locator:** `items.json $.item[2296].entries[0]`.

Thessaltoxin changes a target’s form after a failed save, selects a random beast or a creature seen in the prior 24 hours, lasts until the next long rest, resists Dispel Magic and Remove Curse, and ends with Greater Restoration. Damage, ongoing damage, and condition outcomes cannot express that transformation or its exceptions. The source’s `attachedSpells: "polymorph"` is only a comparison; modeling the effect as ordinary Polymorph would contradict the explicit exceptions.

**Recommended resolution:** Review a narrow transformation outcome for Item use, reusing Step 2 save and canonical reference structures where meanings match. Preserve the target-selection and ending exceptions. Defer cross-domain mechanic consolidation as already approved.

### 3. Item-to-Spell reference identity — reference gap

**Type:** Reference gap. **Affected records:** Ivana’s Whisper (`items.json $.item[1131]`, `attachedSpells: dream`), Thessaltoxin (`$.item[2296]`, `polymorph`), and Truth Serum (`$.item[2352]`, `zone of truth`).

The Item contract’s common reference shape can target a Spell, but these source fields provide only unqualified names. Each target has both PHB and XPHB source identities in the spell catalog. In addition, the relationship differs: Ivana’s Whisper chemically induces a dream-like message, Thessaltoxin is “as if” affected by Polymorph with overrides, and Truth Serum compares its truth restriction to Zone of Truth.

**Recommended resolution:** Preserve the source tokens and resolve or retain ambiguity when the Spell domain is normalized. Do not select an edition by name alone or treat every attached spell as a spell cast by the Item. No Item identity change is indicated.

### 4. Timed damage resistance — schema gap

**Type:** Schema gap. **Locator:** Muroosa Balm, `items.json $.item[1369].entries[0]` and structured `resist` field.

The source specifies one minute of application, a quarter-pint amount, fire resistance, and a one-hour duration. The Item schema has no outcome that grants a timed damage resistance. Step 2 Rule already describes resistance as damage-type halving, but the Item contract cannot currently attach that effect to this activation and duration.

**Recommended resolution:** Reuse the Step 2 resistance semantics and add only an Item-use link for the source-supported application and duration if approved. Do not create a generalized effect evaluator.

### 5. Condition-dependent speed change — schema gap

**Type:** Schema gap. **Locator:** XDMG Torpor, `items.json $.item[2333].entries[0]`.

While Poisoned, the creature’s Speed is halved. Item condition references and checks are typed, but no Item outcome applies a movement modifier conditionally. The condition and movement concepts exist elsewhere in Step 2, but the Item relationship between them is missing.

**Recommended resolution:** Reuse the Step 2 condition and speed semantics through a small conditional modifier if approved. Preserve PHB Torpor (`$.item[2332]`) separately; its source instead applies Incapacitated.

### 6. Pack contents that are not Item references — schema and reference gap

**Type:** Schema/reference gap. **Affected records:** Burglar’s Pack PHB (`items.json $.item[338].packContents`), Monster Hunter’s Pack (`$.item[1353].packContents`), Priest’s Pack PHB (`$.item[1674].packContents`), and Scholar’s Pack PHB (`$.item[1923].packContents`).

The schema’s `contents` requires an Item reference and quantity. These source lists also include eight `special` entries with no standalone Item identity: string, wooden stake, alms box, block of incense, censer, vestments, bag of sand, and small knife. Monster Hunter’s Pack additionally names `holy symbol|phb`, a source Item group rather than one of the Amulet, Emblem, or Reliquary identities. Creating guessed Item IDs would lose the source’s actual level of specificity.

**Recommended resolution:** Review a small typed contents alternative for source-listed special contents and group references, preserving quantities and exact names without inventing canonical Item identities. Ordinary references already resolve; the two unqualified ammunition pack entries (`items-base.json $.baseitem[130]` and `[159]`) resolve uniquely in source context.

### 7. Equipment era field applies beyond weapons — schema/semantic gap

**Type:** Schema/semantic gap. **Affected source field:** `age` on 26 records; eight are not weapon-category records: Energy Cells (`items-base.json $.baseitem[57..58]`), Modern Bullets (`[129..130]`), Renaissance Bullets (`[158..159]`), Bomb (`items.json $.item[263]`), and Smoke Grenade (`$.item[2076]`).

The source’s `age` values are represented by Item `weaponEra`, whose name restricts the concept to weapons even though the source also applies it to ammunition and explosives. The existing three-value vocabulary (`renaissance`, `modern`, `futuristic`) covers the observed values.

**Recommended resolution:** If the field is used for canonical records, generalize its name to an equipment-era concept while retaining the observed enum. This is a narrow naming/coverage correction, not a new era model.

### 8. Moorbounder rider behavior — interpretation gap

**Type:** Interpretation gap. **Locator:** `items.json $.item[1359].entries[0]`.

The source warns that a Moorbounder may attack and eat an untrained or untrusted rider. The `mount` structure covers speed and carrying capacity, not rider training, trust, or the stated risk. The source does not specify a training procedure or a resolution check.

**Recommended resolution:** Preserve the exact warning for later review with creature/mount dependencies. Do not invent a check or general mount behavior based on this single source.

### 9. Clockwork Dog following behavior — schema gap

**Type:** Schema gap. **Locator:** `items.json $.item[461]`.

Under the approved classification, the source-supported wind-up activation, 12-hour following behavior, AC 5, HP 1, and 30-foot walking speed remain ordinary mechanical equipment. Object durability can carry AC/HP. The Item schema has no suitable speed field outside `mount` and no typed wind-up/follow duration. Do not infer autonomy, magic, or additional capabilities.

**Recommended resolution:** Review a small timed movement/follow procedure only if the source detail is required for faithful representation. Keep the user-approved scope decision unchanged.

### 10. Narycrash parachute procedure — schema gap

**Type:** Schema gap. **Locator:** `items.json $.item[1375].entries[0]`.

The source specifies reaction deployment while falling, descent at 60 feet per round, prevention of falling damage, and a d20 failure check near the ground. Existing activation and damage structures cover some primitives, but no Item structure ties together deployment, controlled descent, fall protection, and the failure condition.

**Recommended resolution:** Review a reusable equipment-deployment procedure using Step 2 reaction, movement, save/check, and damage semantics where compatible. Avoid a universal movement/effects engine.

### 11. Wielder constraints on Oversized Longbow — schema gap, narrower than previously recorded

**Type:** Schema gap. **Locator:** `items.json $.item[1469].entries[0]`.

The source requires a Medium-or-larger wielder with Strength 18 and deals 2d6 plus the wielder’s Strength modifier. The approved common `DamageRoll` already supports `abilityModifier`, so that portion is representable; the earlier Phase 4 gap note overstated it. The Item weapon contract still has no minimum wielder size or ability-score requirement.

**Recommended resolution:** Consider a small reusable wielder-requirement structure for size and ability thresholds. Preserve the existing damage representation without a schema change to `DamageRoll`.

### 12. Implanted Flensing Claws — schema gap

**Type:** Schema gap. **Affected records:** `items.json $.item[806..809]`.

The four size-specific weapons are implanted, noninterchangeable, and removable only by surgical amputation. Weapon fields cover their ordinary attack profiles; `bindingProcedure` covers restraint and escape, not integration into the wielder’s anatomy or surgical removal.

**Recommended resolution:** Review a reusable equipment attachment/installation relationship and wielder-size requirement only if this source detail is retained in Item. Otherwise document the unsupported procedure without inventing surgery rules.

### 13. Pride Silk Outfit armor formula — schema gap

**Type:** Schema gap. **Locator:** `items.json $.item[1673].entries[0]`.

The outfit sets base AC to 11 plus Dexterity while the wearer is unarmored. The approved armor contract requires a fixed AC and models armor categories; it does not represent a clothing item that replaces unarmored AC with an ability-based formula.

**Recommended resolution:** Review a narrow unarmored-AC modifier linked to the existing Dexterity concept. Do not classify this outfit as conventional armor or store the rule as prose.

### 14. Shatterstick seismic and structure effect — schema gap

**Type:** Schema gap. **Locator:** `items.json $.item[1993].entries[0]`.

The stake triggers a one-minute seismic vibration in a 20-foot radius; when the effect ends it breaks and deals 10d6 bludgeoning damage to nearby structures. Current area-hazard geometry is square, and Item durability only describes damage to the Item itself. The contract does not represent a timed circular area effect followed by structure-targeted damage and item breakage.

**Recommended resolution:** Review a reusable area-event pattern with radius, duration, affected target class, delayed result, and spent/broken Item outcome, reusing existing DamageRoll and timing structures. Keep it scoped to evidenced equipment events.

## Intentional limitations and approved decisions

- Spell-specific material requirements belong in the future Spell domain, with optional canonical Item references. Clairvoyance’s jeweled horn and glass eye, and Scrying’s alternative focus forms, do not require new Item identities. PHB Imprisonment’s unspecified component remains unresolved. Do not reclassify gemstones solely because spells consume them. See the [approved Phase 4 spell-component coverage record](../phase-4/STEP_3_PHASE_4_SPELL_COMPONENT_EQUIPMENT_COVERAGE.md).
- Crafting and creation remain deferred under the approved Phase 3 decision, not a request for Phase 5 modeling. Examples include PHB Holy Water at `items.json $.item[1008].entries[1]`, PHB Alchemist’s Supplies at `items-base.json $.baseitem[0].additionalEntries[4]`, and the tool procedures inventoried in the [Phase 3 report](../phase-3/STEP_3_EQUIPMENT_FOUNDATION_PHASE_3_REPRESENTATIVE_CONVERSION.md). Confirm the eventual domain through that approved later-scope review.
- Approved Step 9 magical/advanced equipment, out-of-scope treasure and vehicle records, source presentation/fluff, and unresolved dependencies remain under their prior dispositions. This review does not convert those records or create Item identities.

## Historical checkpoint: initial 14 approved gap resolutions

The entries below record the user's decision for each numbered gap and the Phase 5 implementation. They supersede the earlier “Recommended resolution” wording in the discovery register above. Shared Step 2 types are reused for saving throws, conditions, damage rolls, abilities, attack rolls, timing, and damage-type facts where the semantics match.

1. **Implemented — poison delivery, outcomes, and repeated procedures.** Added typed Item poison exposure and outcome structures for delivery route, saving throws including automatic success by a stated creature type, damage on failed or successful saves (including half damage), condition duration and conditional secondary conditions, failure margins, repeated saves and damage, damage-triggered or action-triggered waking, source-spell ending tokens, forced melee attacks, exhaustion-level gains, truth restrictions, and the restriction that damage dealt by this poison cannot be healed. Representative fixtures cover Assassin’s Blood (`items.json $.item[118]`), Biza’s Breath (`$.item[209]`), Carrion Crawler Mucus (DMG/XDMG `$.item[379..380]`), Deathdance (`$.item[558]`), Drow Poison (`$.item[634]`), Essence of Ether (DMG `$.item[720]`), Eyescratch (`$.item[747]`), Prespra (`$.item[1670]`), Pale Tincture (`$.item[1479..1480]`), Truth Serum (DMG/XDMG `$.item[2352..2353]`), and Ulcrun (`$.item[2360]`). The source-specific Carrion Crawler Mucus harvesting requirement (`$.item[379].entries[0]`) and Drow Poison manufacturing restriction (`$.item[634].entries[0]`) remain deferred creation/harvesting procedures. Ivana’s Whisper retains its `dream` source token, but the next-sleep chemical message is not modeled (`$.item[1131].entries[0]`). These are descriptions of source mechanics, not executable procedures.
2. **Implemented — Thessaltoxin transformation.** Added a typed transformation outcome with source-defined form selection, duration, and ending exceptions at `items.json $.item[2296].entries[0]`; representative fixture: `datasets/step-3/equipment/v1/item/imr-thessaltoxin.json`. This does not treat the transformation as the Polymorph spell itself.
3. **Deferred — edition-specific Spell references.** Added `sourceSpellMentions` to retain source token and relationship without canonical Spell IDs: Ivana’s Whisper (`$.item[1131]`, `dream`, effects of), Thessaltoxin (`$.item[2296]`, `polymorph`, analogous effect; `dispel magic`/`remove curse`, not ended by; `greater restoration`, ends or reverses), and Truth Serum (`$.item[2352]`, `zone of truth`, comparison). Edition resolution and canonical Spell references remain deferred to the Spell domain. The source does not select PHB versus XPHB for these unqualified names.
4. **Implemented — timed damage resistance.** Added a typed skin application with activation duration and liquid amount, plus a timed damage-resistance outcome. Muroosa Balm (`$.item[1369]`) records one minute of application, a quarter pint, and one hour of fire resistance in `datasets/step-3/equipment/v1/item/egw-muroosa-balm.json`. The source's separate sunburn description has no specified mechanical procedure and remains unmodeled.
5. **Implemented — condition-dependent speed.** Poison outcomes now allow a condition-linked speed multiplier; XDMG Torpor (`$.item[2333]`) records half Speed while Poisoned. PHB Torpor (`$.item[2332]`) remains distinct: its 4d6-hour Poisoned condition is associated with Incapacitated, not the XDMG speed rule.
6. **Implemented — non-Item pack contents.** Pack `contents` now distinguishes canonical Item references, exact named contents without an Item identity, and source-named Item groups. Fixtures cover Burglar’s Pack (`$.item[338]`), Monster Hunter’s Pack (`$.item[1353]`), Priest’s Pack (`$.item[1674]`), and Scholar’s Pack (`$.item[1923]`). Holy Symbol remains a PHB group, and listed special contents do not create standalone Items.
7. **Implemented — equipment era.** Replaced the weapon-only `weaponEra` field with `equipmentEra`, retaining the observed renaissance/modern/futuristic values. The Automatic Rifle fixture verifies the modern value. The schema supports the 26 source `age` fields from the Phase 5 census; this work does not convert the full catalog.
8. **Omitted — Moorbounder warning.** No rider behavior was added. Preserve the source warning at `items.json $.item[1359].entries[0]`: untrained or untrusted Moorbounders may attack and eat riders. The source supplies no training rule, trust procedure, or resolution check; no such behavior is inferred.
9. **Implemented — Clockwork Dog following.** Added a typed wind-up-key action, movement speed, following behavior, and 12-hour stop duration at `items.json $.item[461]`; AC 5 and HP 1 use the existing durability structure. No creature autonomy, magic, or other capability is inferred.
10. **Implemented — Narycrash deployment.** Added a typed worn-device reaction while falling, descent rate, fall-damage prevention, and d20 failure threshold/result at `items.json $.item[1375]`. The fall trigger stays Item-domain-specific because existing Step 2 timing has no matching fall trigger; no generalized movement engine was added.
11. **Implemented — wielder requirements.** Added reusable minimum creature-size and ability-score requirements. Oversized Longbow (`$.item[1469]`) records Medium-or-larger and Strength 18; its 2d6 plus Strength damage modifier uses the existing common `DamageRoll` contract.
12. **Partially implemented — Flensing Claws.** All four source identities (`items.json $.item[806..809].entries[0]`) now record arm implantation, fit for one specific creature, size restriction, and the source attack profile using existing attack and damage structures. Surgical amputation is deliberately omitted: the source gives no procedure to model, and the user approved omitting that unsupported surgery mechanic.
13. **Implemented — Pride Silk Outfit AC formula.** Added an unarmored base AC rule with Dexterity modifier at `items.json $.item[1673]`; the item remains clothing and is not represented as conventional armor.
14. **Implemented — Shatterstick area event.** Added activation by either source-stated method, a centered 20-foot-radius vibration for one minute, and the ending outcome (10d6 bludgeoning damage to structures and the stick broken/useless) at `items.json $.item[1993]`. The source gives length only (12 inches); the existing all-dimensions structure cannot represent it without inventing width and height, so length remains unmodeled.

## Historical checkpoint: initial representative validation and scope

- Registered and compiled all 13 repository JSON Schemas with Ajv 8.17.1. Compilation succeeded; Ajv emitted existing unregistered `date`-format notices while compiling the Source Registry schema.
- Validated all 124 Step 3 representative fixtures across Item, Item Property, and Item Mastery schemas: **124 valid, 0 invalid**.
- Validated seven intentionally invalid Item cases for missing source-group metadata, obsolete `weaponEra`, incompatible size bounds, unsupported speed multiplier, zero area radius, invalid save-failure margin, and applying a level gain to a non-level condition: **all seven rejected**.
- Checked all 30 newly authored Item fixture identities and Item references against the authoritative Phase 4 manifest: **no missing identities or references**. The Phase 4 scope manifest was not changed; its stored schema hash remains the approved Phase 4 baseline hash.
- Source JSON, normalized data, production code, Java tests, and the Phase 4 scope manifest were not changed. No full-catalog conversion or Step 3 production integration was performed.

## Historical checkpoint: initial Phase 5 decision gate

Implementation of approved gap resolutions and authorized full-catalog normalization are complete. Phase 5 remains open pending user review and explicit closure. Production integration and Phase 6 remain unstarted and unauthorized.

## Historical full-catalog conversion checkpoint — 2026-10-30

This earlier checkpoint recorded the initial staged batch. It is superseded by the final normalization results below. Conversion remained Codex-authored; no source-to-canonical conversion program was used.

- Staged the 91 Step 3 Item records already authored in the approved Phase 3 representative fixtures and matched them by canonical identity to the authoritative Phase 4 manifest. The nine other Item fixtures were excluded because their identities do not occur in the manifest's Step 3 set. The Phase 4 manifest remains unchanged.
- Staged the 16 existing Item Property fixtures and all 8 Item Mastery fixtures. The 8 Mastery definitions represent the complete XPHB mastery catalog. Item Property source-catalog accounting and conversion are not complete; the source has 27 definitions and the full Step 3 disposition still requires explicit record accounting.
- Wrote the staged records to `src/main/resources/normalized/equipment/items.json`, `item-properties.json`, and `item-masteries.json`. These arrays are an incomplete conversion batch and must not be treated as full-domain datasets.
- Ajv 8.17.1 validated all 115 staged records against the Item, Item Property, and Item Mastery schemas: 115 valid, 0 invalid, with unique IDs within each model. This check does not establish complete cross-record reference resolution or mechanical completeness.

| Model | Staged | Required/known scope | Remaining |
|---|---:|---:|---:|
| Item | 91 | 636 Step 3 manifest identities | 545 |
| Item Property | 16 | 27 source definitions inventoried; Step 3 disposition not yet reconciled | At least 11 source definitions unconverted |
| Item Mastery | 8 | 8 XPHB definitions | 0 |

The normalized Item dataset is therefore **14.3% identity coverage** by the authoritative Step 3 manifest. Mechanical completeness cannot yet be measured for the remaining Items. Source-accounted omissions, duplicates, deferred mechanics, and unresolved references must be completed alongside the remaining batches. Schema completeness and mechanical completeness for the full catalog remain unverified. Phase 5 remains open; no Phase 6, production integration, or API work has begun.

## Historical checkpoint: initial full-catalog normalization baseline — 2026-10-31 (superseded below)

Conversion used the approved Phase 4 scope manifest: 230 `items-base.json` records and 406 `items.json` records, all classified Step 3. The 1,977 Step 9 and 359 out-of-scope records were not converted. Records were interpreted and authored individually in batches; no semantic source-to-canonical converter was introduced. Approved schemas and the Phase 4 manifest were not changed. Source SHA-256 hashes for `items-base.json`, `items.json`, and `magicvariants.json` match the authoritative manifest. Source publication flags were copied verbatim where present.

| Model | Canonical records | Source accounting | Result |
|---|---:|---:|---|
| Item | 636 | 636 Step 3 identities | Complete identity coverage; 636 unique IDs |
| Item Property | 25 | 27 source definitions | 25 weapon properties normalized; 2 non-weapon magic-item progression markers excluded from this foundation: Evolving Item (`items-base.json $.itemProperty[8]`) and Vestige of Divergence (`$.itemProperty[26]`) |
| Item Mastery | 8 | 8 XPHB definitions | Complete |

**Schema validation:** Ajv 8.17.1 validated all 669 canonical records against the approved Item, Item Property, and Item Mastery schemas: 669 valid, 0 invalid. Item IDs are unique and exactly match all 636 Step 3 manifest identities; no Item IDs are missing or extra. Item Property and Item Mastery IDs are unique.

**Reference validation at the initial normalization checkpoint:** The XPHB Crossbow Bolt Case capacity reference was unresolved at that time. During the later approved remediation, the source token `bolt|xphb` at `items.json $.item[513].containerCapacity.item[0]` was matched to the existing `item:xphb:bolt` Item; current reference validation passes. The two Item Property exclusions above remain source-accounted.

**Duplicate accounting:** No duplicate canonical Item or Item Property identities were found. Source portions deliberately represented by shared property definitions remain listed in `doc/item/duplicate.md`; PHB/XPHB reprints retain distinct identities when the source does.

**Schema completeness and mechanical completeness are separate.** The 636 Item records conform to the approved contract, but the contract does not encode every prose-derived mechanic. Existing limitations remain in the numbered gap report and `doc/item/omitted.md`. The final batch adds further documented gaps for timed saving-throw and skill benefits, sleeping capacity, consumable condition cures, irregular area hazards and restraint resolution, signal ranges not supplied by sources, equipment state changes, and source spellbook contents. Poison damage and saves are represented for Wyvern Poison and Yellow Death; unmodeled mechanics are limited to the documented harvest, area, and condition details. These are preserved as limitations rather than inferred behavior or unauthorized schema redesign.

**Gate:** Full-catalog normalized data is ready for review. Phase 5 is still open pending the user's review and explicit approval. No Phase 6, production integration, API change, or Step 4 work has begun.



## Historical checkpoint: nine approved remediation areas — 2026-10-31 (superseded below)

Implemented the nine approved areas in the Item and Item Property contracts and normalized records. No production code, original source, Phase 4 manifest, crafting mechanics, Step 9 records, or API work was changed.

1. **Tool abilities, checks, DCs, and proficiency benefits.** Added reusable tool-mechanics coverage for 40 normalized Items, including PHB/XPHB tools and ten XPHB instruments. Examples include XPHB Alchemist’s Supplies and Brewer’s Supplies at items-base.json $.baseitem[1] and [26], PHB tool activities and proficiency benefits such as Calligrapher’s Supplies at $.baseitem[27], and instrument checks at Bagpipes $.baseitem[12]. Activities retain listed DCs; checks and skills reuse Step 2 ability-check, ability, and Skill references where the source supplies them. Tool crafting and construction remain deferred.
2. **Conditional modifiers.** Added scoped advantage/bonus modifiers with conditions, durations, limited uses, and source-stated activation where needed. Examples: PHB/XPHB Blanket (items.json $.item[232..233]), accurate nonfiction Book topic checks ($.item[268]), Sinda berries ($.item[2052]), Soothsalts ($.item[2083]), Theki Root ($.item[2293]), Winter Camouflage ($.item[2481]), and Yahcha disease saves ($.item[2500]). Accurate nonfiction Book checks are limited to Arcana, History, Nature, or Religion on the book topic; Yahcha grants advantage only to the immediate disease save. No modifier was inferred for non-quantified source wording.
3. **Circular area effects.** Extended area geometry/outcomes for source-supported circles, impact or ignition triggers, conditions, obscuration, wind dispersal, object damage, and delivery. Converted Blasting Powder ($.item[236], single pouch only), DMG/XDMG Bombs ($.item[263..264]), Catapult Munition ($.item[391]), Sleep Grenade ($.item[2064]), DMG/XDMG Smoke Grenades ($.item[2076..2077]), Tangler Grenade ($.item[2268]), and Zabou ($.item[2508]).
4. **Condition/effect removal.** Added item-use removal for Wildroot ending Poisoned ($.item[2466]), Willowshade Oil ending recent Petrified at the next turn start ($.item[2471]), and Thessaltoxin Antidote ending the effect imposed by the canonical Thessaltoxin Item ($.item[2297]).
5. **Ongoing damage termination.** PHB Alchemist’s Fire ($.item[59]) and Alchemist’s Doom ($.item[57]) now record repeated turn-start fire damage and ending with an action Dexterity check, DC 10. LoX Keg of Alchemist’s Fire ($.item[1172]) uses two target-scoped repeated-damage records to preserve creature turn-start versus object round cadence, with source-stated initial damage and three action-based smothering reductions.
6. **Ammunition use and state.** Ammunition properties now distinguish destruction, depletion, and source-authorized recharge. DMG/XDMG property evidence is items-base.json $.itemProperty[4..5]; XDMG energy cells retain recharge-at-DM-discretion requirements. XPHB Firearm Bullet records destruction when fired from a modern firearm (items-base.json $.baseitem[59]); the 10-bullet package at $.baseitem[60] is accounted as a duplicate mechanic in doc/item/duplicate.md. The obsolete blanket destroyedOnUse field was removed.
7. **Hooked Shortspear.** Added its optional on-hit Strength save at DC 8 + Strength modifier + proficiency bonus, replacing weapon damage and imposing Prone on failure (items-base.json $.baseitem[89]).
8. **Lance differences.** PHB Lance retains the 5-foot attack disadvantage and two-hand requirement while unmounted; XPHB Lance models the mounted Two-Handed exception without importing the PHB close-target penalty (items-base.json $.baseitem[99..100]).
9. **Light Repeating Crossbow.** Added six-shot automatic cartridge feeding and action reload (items-base.json $.baseitem[113]); its PHB Crossbow Bolt reference resolves.

### Coverage and validation

- Full normalized arrays: 636 Items, 25 Item Properties, and 8 Item Masteries. Ajv 8.17.1 validation: **669 valid, 0 invalid**; identities unique within each model. All seven existing intentional negative Item fixtures were rejected.
- Phase 4 manifest comparison: **636/636 Step 3 Item identities**, no missing, extra, or duplicate IDs.
- Equipment and shared-core typed reference check (Item, Item Property, Item Mastery, Condition, Disease, Skill, Action): **0 unresolved canonical references**. The XPHB Crossbow Bolt Case now points to the existing XPHB Bolt identity, item:xphb:bolt, at items.json $.item[513].
- Representative fixture validation after updates: **159 valid, 0 invalid** across Item, Item Property, and Item Mastery fixtures.
- Schema completeness is structural: every normalized record validates against its contract. Mechanical completeness remains partial as documented below and in doc/item/omitted.md.

### Remaining omissions and reference distinctions

- Blasting Powder’s multiple-pouch damage/radius scaling (items.json $.item[236].entries[1]), Sinda berry growth/regrowth/freshness ($.item[2052].entries[0]), and Soothsalts per-dose Constitution save/cumulative Exhaustion ($.item[2083].entries[1]) remain omitted. Remaining tool portions include deferred creation/construction/rest procedures, non-quantified Brewer’s Supplies Persuasion benefit, hide-identification without a stated check, pottery reconstruction, and Glassblower/Mason weak-point damage bonuses. No additional mechanic family was added for these.
- The generic DMG/XDMG Grenade references resolve to source templates items-base.json $.itemEntry[5..6], linked from Sleep/Smoke Grenade entries. They are source-level templates, not standalone canonical Items. Their ordinary action and 60-foot throw are represented; launcher delivery remains omitted and documented. This is distinct from an unresolved canonical Item reference.
- Two source expressions still lack a source-qualified canonical target: the Hunting Rifle’s unqualified “modern bullet” token (items-base.json $.baseitem[93].ammoType), and XPHB Alchemist’s Fire’s reference to a Burning Hazard with no canonical Hazard identity (items.json $.item[58].entries[0]). They remain in the omission register as source-level unresolved dependencies; neither is reported as a failed canonical reference.
- Existing approved Step 3/Step 9 exclusions, creation deferrals, source-spell-token decisions, and other limitations remain in place. No new Item identities were created for source templates.

**Gate:** Remediation and validation are complete for review. Phase 5 remains open. Do not begin Phase 6 or production integration.


## Current additional remediation results — 2026-10-31

Implemented the four newly approved remediation areas in the Item schema, normalized records, and corresponding representative fixtures. Source records and the Phase 4 scope manifest were not changed. Cartographer’s Tools (PHB) was reviewed and its previously omitted map-drawing activity is now represented; its proficiency benefits and listed checks were already represented.

1. **Automatic saving throw success.** Conditional modifiers now support automatic success specifically for saving throws. Bedroll (XPHB; `items.json $.item[182]`) requires the user to be inside it during Extreme Cold. Cold Weather Clothing (IDRotF; `$.item[467]`) requires the clothing to be worn and dry. Warm Fungal Clothing (`$.item[2434]`) requires it to be worn. Clothing’s temperature-specific conditions and the existing Coddling Clothes entry are preserved.
2. **Lifting capacity.** Added a reusable capacity modifier for the four-times lifting capacity of Block and Tackle (PHB/XPHB; `$.item[239..240]`). It remains separate from item weight and ordinary container capacity.
3. **Caltrops.** PHB Caltrop and Caltrops (bag of 20) (`$.item[344]`, `$.item[346]`) preserve the 5-foot-square area, DC 15 Dexterity save, piercing damage, half-speed avoidance, and now represent stopping movement and a 10-foot walking-speed reduction until the creature regains at least 1 hit point. XPHB Caltrops (`$.item[345]`) retains its distinct Speed 0 outcome until the start of the creature’s next turn, its existing save/damage/area, and 10-minute recovery.
4. **Soothsalts.** Added a per-dose oral Constitution save at DC 15 with a cumulative Exhaustion-level gain on failure (`$.item[2083].entries[1]`). Its already-normalized advantage on Intelligence checks for 1d4 hours (`entries[0]`) remains unchanged.

### Current validation

- Ajv validated all normalized equipment records: **636 Items, 25 Item Properties, and 8 Item Masteries; 669 valid, 0 invalid**, with unique IDs within each model.
- **167 representative fixture records** across the Item, Item Property, and Item Mastery contracts validated; **0 invalid**.
- All **11 intentional negative Item fixtures** were rejected, including cases for non-saving-throw automatic success, incomplete compound clothing conditions, an invalid capacity multiplier, and a non-Exhaustion condition-level outcome.
- The authoritative Phase 4 manifest comparison remains **636/636 Step 3 Item identities**, with no missing, extra, or duplicate identities. The typed reference check found **0 unresolved canonical references**.
- `git diff --check` passed. PowerShell reported line-ending normalization notices for existing CRLF files; no whitespace errors were reported.

### Completeness and remaining limitations

All newly approved mechanics are represented at schema level and in their applicable normalized records. This does not establish complete mechanical coverage for every source portion. The current schema limitations and intentional deferrals remain recorded in `doc/item/omitted.md`; in particular, Warm Fungal Clothing’s edible fungus and resulting change to mundane Traveler’s Clothes remain unmodeled (`items.json $.item[2434].entries[0]`). Other retained examples include Blasting Powder’s multi-pouch scaling, Sinda berries’ growth/regrowth/freshness, non-quantified Brewer’s Supplies Persuasion benefit, and deferred tool creation/construction procedures. No additional mechanic families were added.

The canonical-reference check concerns typed references between canonical records. Source-level dependencies without an identified canonical target remain distinct and documented: the Hunting Rifle’s unqualified “modern bullet” token (`items-base.json $.baseitem[93].ammoType`) and XPHB Alchemist’s Fire’s Burning Hazard reference (`items.json $.item[58].entries[0]`). Generic Grenade source templates remain locatable source entries rather than standalone canonical Items; launcher delivery remains omitted.

The earlier nine-area checkpoint’s Soothsalts omission is superseded by this implementation. The Cartographer’s Tools (PHB) omission is removed because its map-drawing activity at `items-base.json $.baseitem[31].additionalEntries[6]` is now represented alongside the already-normalized benefits and checks. The Cartographer’s Tools (XPHB) Craft Map procedure remains deferred as item creation.

**Phase 5 approval record (2026-10-31):** The user explicitly approved and closed Phase 5. Documented limitations and unresolved source-level references remain as recorded; closure did not authorize changes to normalized data or schemas. Phase 6 was authorized separately and is tracked in its own report.
