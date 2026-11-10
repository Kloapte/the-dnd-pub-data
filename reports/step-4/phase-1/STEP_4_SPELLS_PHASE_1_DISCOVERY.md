# Step 4 — Spells: Phase 1 Discovery and Inventory

**Current status (2026-11-10):** Phase 1 discovery and approved classification/documentation corrections are complete, pending formal approval. All 969 source-qualified spells are `ANALYZED_COMPLETE`. The reconciled current totals are 2,255 occurrences, 7,534 assignments, 53 reusable patterns, 74 unique exceptions, one nonmechanical classification, and 128 active catalog entries across seven families. Phase 2 has not started.

### Current disposition and historical-checkpoint convention

The latest verified status and totals above, together with the final approved correction/consolidation updates at the end of this report and the active CSV inventories, are authoritative. Earlier batch summaries, provisional inventories, open-question lists, and count snapshots are historical checkpoints; read them as statements made at their recorded stage, not as current status. Later approved corrections supersede earlier recommendations and dispositions. Current classifications include SPM-012/R45; R48 consolidating U40; R49 consolidating U26; R53 replacing U15/U58; and R52 consolidating U38. U05 remains only on SPM-038 and SPM-925 for stored-spell post-activation overrides; U23/U60 retain their random-reading/no-answer distinction; PHB Finger of Death SPM-820 is R17/R44/U61. The SPM-022, SPM-060, and SPM-098 evidence corrections are also applied. The historical U41 gap, 550/552 assignment discrepancy, and unexplained occurrence-ID gaps remain documented limitations.

The file `spell-batch-08-ordinals-81-100-working.json` is a superseded, non-authoritative working snapshot. Its historical contents are retained unchanged for auditability; use the fixed selection, persisted Batch 08 analysis, current occurrence ledger, active mapping, and current catalog/count inventories as authority.

Accepted historical limitations are: original fixed selection CSVs for Batches 01-06 are missing and have not been recreated; their surviving batch analyses contain 259 prose-mechanic list entries reconciled to 256 surviving early-batch ledger occurrences through three documented duplicate dispositions (SPM-135, SPM-147, SPM-237); the completed `SPELL_PHASE_1_EARLY_BATCH_STRUCTURAL_EVIDENCE_SUPPLEMENT_BATCHES_01-04.md` covers the first 30 early-batch records; U41 remains unexplained; the historical 550-versus-552 assignment aggregate cannot be recovered and is not a current target; and eight sequence gaps (SPM-269-SPM-274 and SPM-557-SPM-558) remain unfilled, distinct from the three documented duplicate removals. These facts do not invalidate the current evidence-based mapping reconciliation.

Remaining source ambiguities and dependencies are preserved in the record-level inventories. Examples include Linked Glyphs' concentration interaction, Grasping Vine's entity boundary, Find Familiar's CR 0 Beast eligibility, Harm's maximum-HP reduction duration, Shapechange's level/Challenge Rating comparator, Wish's open-ended effects, Word of Recall's prepared-sanctuary identity, and Warding Bond's structured/prose material-cost mismatch. Step 5 still owns referenced or deferred creature statistics, traits, actions, and independent behavior; creature-data dependencies do not defer analyzed spell-native procedures, choices, commands, control, effects, or lifecycles.

## Scope and method

Inspected all JSON files directly under `src/main/resources/data/spells/`, enumerated each `spell[]` row, and counted source-provided fields and nested values across the complete catalog. The row-level inventory and source-file SHA-256 values are included in this directory. Structural counts and inline-tag counts are mechanical scans of source JSON; they are evidence about source encoding, not interpretations of spell behavior. The approved Step 3 component coverage report was reviewed as a dependency input. Step 2 action, rule, condition, status, and reference models were checked as existing semantic precedents.

No source data, canonical records, schemas, DTOs, APIs, runtime code, or tests were changed.

## 1. Full source inventory and reconciliation

There are **18 files, 969 spell records, 583 distinct exact names, and 18 source codes**. Every spell has `name`, `source`, and a unique `(name, source)` key. No exact `(name, source)` duplicate was found. The 386 records beyond the distinct-name count are alternate source/edition records; maximum same-name multiplicity is two. PHB and XPHB share 359 names (359 records in each); each remains a distinct source record. The PHB source has explicit `reprintedAs` on 361/361 records; XPHB has none. Across the catalog, 389 records have `reprintedAs`, 105 `otherSources`, 469 `referenceSources`, and two `alias` fields. These source relationships do not establish mechanical equivalence by themselves.

### Record counts by file and primary source

| File | Source | Records |
|---|---|---:|
| `spells-aag.json` | AAG | 2 |
| `spells-ai.json` | AI | 7 |
| `spells-aitfr-avt.json` | AitFR-AVT | 1 |
| `spells-au.json` | AU | 33 |
| `spells-bmt.json` | BMT | 3 |
| `spells-efa.json` | EFA | 1 |
| `spells-egw.json` | EGW | 15 |
| `spells-frhof.json` | FRHoF | 19 |
| `spells-ftd.json` | FTD | 7 |
| `spells-ggr.json` | GGR | 1 |
| `spells-idrotf.json` | IDRotF | 2 |
| `spells-llk.json` | LLK | 3 |
| `spells-phb.json` | PHB | 361 |
| `spells-sato.json` | SatO | 2 |
| `spells-scc.json` | SCC | 5 |
| `spells-tce.json` | TCE | 21 |
| `spells-xge.json` | XGE | 95 |
| `spells-xphb.json` | XPHB | 391 |
| **Total** | **18 source codes** | **969** |

PHB and XPHB account for 752 records; XGE contributes 95; the other 15 source codes contribute 122. PHB/XPHB represent the clearest edition comparison in the catalog; other source codes identify books or source collections, not a uniform rules edition. Spell level totals: 0—80, 1—145, 2—160, 3—133, 4—100, 5—119, 6—85, 7—55, 8—48, 9—44. The source school codes occur as follows: A 118, C 176, D 74, E 99, I 67, N 83, T 171, V 181.

`spell-record-inventory.csv` enumerates all 969 rows with exact source code, display name, level, school code, file, array name, zero-based source array index, and direct field set. `source-file-sha256.csv` records the 18 input file hashes for this inventory snapshot.

## 2. Structural field catalog

All 969 rows contain `name`, `source`, `page`, `level`, `school`, `time`, `range`, `components`, `duration`, and `entries`. Root fields below are counted by presence; optional fields are not inferred when absent.

| Root field | Records | Root field | Records |
|---|---:|---|---:|
| `abilityCheck` | 57 | `additionalSources` | 1 |
| `affectsCreatureType` | 77 | `alias` | 2 |
| `areaTags` | 643 | `basicRules` | 127 |
| `basicRules2024` | 339 | `components` | 969 |
| `conditionImmune` | 12 | `conditionInflict` | 184 |
| `damageImmune` | 17 | `damageInflict` | 361 |
| `damageResist` | 30 | `damageVulnerable` | 2 |
| `duration` | 969 | `entries` | 969 |
| `entriesHigherLevel` | 354 | `hasFluff` | 1 |
| `hasFluffImages` | 91 | `level` | 969 |
| `meta` | 68 | `miscTags` | 721 |
| `name` | 969 | `otherSources` | 105 |
| `page` | 969 | `range` | 969 |
| `referenceSources` | 469 | `reprintedAs` | 389 |
| `savingThrow` | 406 | `scalingLevelDice` | 41 |
| `school` | 969 | `source` | 969 |
| `spellAttack` | 65 | `srd` | 319 |
| `srd52` | 339 | `time` | 969 |

`range` and `components` are objects in every record. `time` is a one-element array in 967 and a two-element array in 2; `duration` is a one-element array in 966 and two-element array in 3. `savingThrow` appears as arrays of lengths 1 (381), 2 (19), 3 (5), and 4 (1). `abilityCheck` is length 1 in 54 and length 2 in 3. `scalingLevelDice` is an object in 36, a one-element array in 1, and a two-element array in 4. Other arrays permit multiple concurrent damage, condition, area, or miscellaneous tags; cardinality varies substantially.

Nested `entries` are not plain text. The root and nested entry tree scan found typed objects including `entries` (233), `list` (56), `item` (58), `table` (27), `cell` (29), `quote` (3), and `inset` (1), as well as 2,078 string leaves. This is a node occurrence count, not a record count; most spells contain multiple nested nodes and markup tags. Entry markup also encodes dice, damage, DCs, conditions, creatures, spells, actions, rules, skills, senses, items, and presentation/reference constructs.

## 3. Structured mechanical pattern catalog

The following counts are direct source-field occurrences or record counts, as labeled. They identify normalization candidates and do not claim that the prose effects have been completely interpreted.

| Pattern / evidence | Occurrences | Records | Interpretation boundary |
|---|---:|---:|---|
| Casting-time unit `action` | 733 | — | Structured in `time`; other units below. |
| Casting-time unit `minute` | 104 | — | Structured. |
| Casting-time unit `bonus` | 83 | — | Structured. |
| Casting-time unit `hour` | 35 | — | Structured. |
| Casting-time unit `reaction` | 16 | — | Structured; reaction trigger detail may be in prose. |
| Material component `components.m` | — | 523 | Structured; 172 records include cost; 82 mark material consumed. Both can occur together. |
| Verbal component `components.v` | — | 919 | Structured. |
| Somatic component `components.s` | — | 838 | Structured. |
| Ritual flag (`meta.ritual`) | — | 68 | Structured boolean marker; it is nested in `meta`, not a root `ritual` field. |
| Timed duration | — | 662 | `duration[].type`; concentration is separately marked. |
| Instant duration | — | 279 | `duration[].type`. |
| Permanent duration | — | 28 | `duration[].type`. |
| Special duration | — | 3 | `duration[].type`; details need interpretation. |
| Concentration | — | 423 | Structured `duration[].concentration`; ending conditions can add prose mechanics. |
| Range kind `point` | 890 | — | Structured `range.type`; does not alone specify all targets. |
| Range kind `emanation` | 26 | — | Structured area/range form. |
| Range kind `cone` | 17 | — | Structured area/range form. |
| Range kind `radius` | 16 | — | Structured area/range form. |
| Range kind `line` | 10 | — | Structured area/range form. |
| Range kind `sphere` | 5 | — | Structured area/range form. |
| Range kind `cube` | 3 | — | Structured area/range form. |
| Range kind `hemisphere` | 1 | — | Structured exceptional area form. |
| Range kind `special` | 1 | — | Structured exceptional form. |
| Saving-throw metadata | — | 406 | `savingThrow`; save timing, partial outcomes, repeated saves, and consequences may be prose. |
| Spell attack metadata | — | 65 | `spellAttack`; attack details/outcomes may be prose. |
| Ability-check metadata | — | 57 | `abilityCheck`; DC/contest/choice may require prose interpretation. |
| Damage-type metadata | — | 361 | `damageInflict`; damage amounts, triggers, repetition and scaling may be elsewhere. |
| Condition metadata | — | 184 | `conditionInflict`; timing, duration, immunity and termination may be prose. |
| Damage resistance/immunity/vulnerability metadata | 49 fields | 47 | `damageResist` 30, `damageImmune` 17, `damageVulnerable` 2; overlaps between records. |
| Condition immunity metadata | — | 12 | Structured `conditionImmune`. |
| Creature-type applicability | — | 77 | Structured `affectsCreatureType`; not a summoned-stat-block representation. |
| Area tags | — | 643 | Structured `areaTags`; retain distinction from exact prose-defined shape/target behavior. |
| Miscellaneous classification tags | — | 721 | Structured `miscTags`; code vocabulary and intended normalization require review. |
| Higher-level text | — | 354 | `entriesHigherLevel` is a prose tree; it is not an interpreted scaling model. |
| Scaling dice metadata | — | 41 | `scalingLevelDice`; relation to full spell scaling and editions requires source-by-source review. |

### Inline-tag incidence in spell `entries`

Counts below are **records containing the tag / total occurrences**, and tags can overlap within a spell. They are exact markup evidence, not necessarily complete conceptual reference counts: prose can mention a concept without a tag.

| Tag | Records / occurrences | Tag | Records / occurrences |
|---|---:|---|---:|
| `{@damage}` | 359 / 560 | `{@dice}` | 90 / 120 |
| `{@condition}` | 266 / 580 | `{@dc}` | 11 / 11 |
| `{@creature}` | 59 / 115 | `{@spell}` | 86 / 159 |
| `{@action}` | 97 / 117 | `{@variantrule}` | 294 / 705 |
| `{@skill}` | 58 / 67 | `{@sense}` | 27 / 29 |
| `{@status}` | 30 / 35 | `{@item}` | 9 / 13 |
| `{@race}` | 2 / 24 | `{@filter}` | 23 / 43 |
| `{@quickref}` | 41 / 49 | `{@chance}` | 19 / 19 |
| `{@book}` | 6 / 6 | `{@hazard}` | 8 / 8 |

The remaining observed tags are low-frequency/presentation or other references: `{@b}` 4 records/23 occurrences, `{@i}` 4/33, `{@hit}` 1/5, `{@d20}` 1/2, `{@note}` 1/1, `{@adventure}` 1/1, and `{@classFeature}` 1/1. Inline reference counts should guide an exact dependency audit, not be treated as already-resolved canonical links.

### Semantic patterns visible in the source

Structured metadata supports a broad first-pass pattern map: damage, attack, save, check, condition, immunity/resistance/vulnerability, area, duration/concentration, component/cost/consumption, casting time, higher-level text, and scaling. Prose and nested entry structures additionally express healing and temporary HP, targeting and target choice, repeated/per-turn effects, movement and forced movement, teleportation/planar travel, environmental creation/control, transformation, illusions and perceptions, barriers/objects, summons, spell interactions, conditional gates, effect termination, and special-case procedures. The latter list is a discovered pattern taxonomy from the corpus and tag/entry structure; exact per-pattern spell counts have not been assigned through a record-by-record semantic annotation in this discovery snapshot. Counts for prose-only patterns must not be inferred from lexical/tag search.

## 4. Reprints, variants, edition/source differences

- PHB and XPHB provide 359 exact-name pairs, while XPHB has 32 additional names relative to PHB. Same names are separate records and the source shows widespread differences in wording, mechanics, fields/tags, and page/source attribution. They must not be collapsed by name.
- PHB `reprintedAs` and cross-source `referenceSources`/`otherSources` are explicit relationship evidence. The row inventory permits direct lookup of every record and source locator; pair-by-pair mechanic comparison remains necessary before claiming equivalence.
- Spell data includes supplemental, setting, playtest/unearthed, and adventure sources (e.g. AU, EFA, FRHoF, AitFR-AVT) alongside PHB, XPHB, XGE, and TCE. Source code—not filename resemblance or spell name—must govern provenance.
- `alias` occurs twice; no `_copy` root field was observed. Alternate spell definitions are represented as source-qualified records, with supplied reprint/source references retained as evidence.
- Source flags are edition-specific: `srd` 319, `srd52` 339, `basicRules` 127, and `basicRules2024` 339. They are not interchangeable identity or equivalence flags.

## 5. Summoning and creature-generation boundary

The following **63 source records (40 distinct names)** were identified as spells whose entries create, summon, animate, call, or provision a creature or creature-like summon, including source-specific versions. Creature-specific statistics, actions, traits, abilities, behavior, and modifications/scaling of those creature statistics are deferred under the user's Step 4 boundary. Spell identity and independently representable spell properties/effects stay in scope: casting time, components, range, duration/concentration, summoning conditions, quantity/choice, source-supported creature reference intent, spell-level scaling outside creature statistics, and spell termination/return conditions. Creature targets remain unresolved until Step 5 where necessary; this is not a reason to drop the spell or its independent mechanics.

| Source | Records in this set | Spell names |
|---|---:|---|
| AU | 3 | Battle Familiar; Summon Dinosaur; Summon Plant |
| EFA | 1 | Homunculus Servant |
| FRHoF | 2 | Conjure Constructs; Deryan's Helpful Homunculi |
| FTD | 1 | Summon Draconic Spirit |
| LLK | 1 | Flock of Familiars |
| IDRotF | 1 | Create Magen |
| PHB | 15 | Animate Dead; Animate Objects; Conjure Animals; Conjure Celestial; Conjure Elemental; Conjure Fey; Conjure Minor Elementals; Conjure Woodland Beings; Create Undead; Find Familiar; Find Steed; Giant Insect; Mordenkainen's Faithful Hound; Phantom Steed; Simulacrum |
| TCE | 9 | Summon Aberration; Summon Beast; Summon Celestial; Summon Construct; Summon Elemental; Summon Fey; Summon Fiend; Summon Shadowspawn; Summon Undead |
| XGE | 6 | Create Homunculus; Danse Macabre; Find Greater Steed; Infernal Calling; Summon Greater Demon; Summon Lesser Demons |
| XPHB | 24 | Animate Dead; Animate Objects; Conjure Animals; Conjure Celestial; Conjure Elemental; Conjure Fey; Conjure Minor Elementals; Conjure Woodland Beings; Create Undead; Find Familiar; Find Steed; Giant Insect; Mordenkainen's Faithful Hound; Phantom Steed; Simulacrum; Summon Aberration; Summon Beast; Summon Celestial; Summon Construct; Summon Dragon; Summon Elemental; Summon Fey; Summon Fiend; Summon Undead |
| **Total** | **63** | **40 distinct spell names across source records** |

This boundary specifically defers summoned/created creature stat blocks and their combat behavior, creature-specific choices/stat scaling, and dependencies on monster identities/data. It does **not** defer ordinary damage or other spell effects merely because a summoned creature causes them, where those effects are independently described by the spell. Conjure Barrage, Conjure Volley, and Drawmij's Instant Summons are not included in this creature set: their names use summon/conjure terminology, but they do not summon a creature. Awaken is a creature-transformation case rather than a summon and needs explicit Phase 2 boundary review. The 63-record list is a provisional classification based on source names and full-corpus entry/tag scanning; the promised per-record nested creature-stat-block locator audit remains outstanding.

The Step 3 component report established 523 material-component records, 172 with cost and 82 consumed; it also records approved handling for costly/consumed components, spell-specific requirements, and unresolved PHB Imprisonment material. These component decisions are direct dependencies for spell modeling and should be carried forward without inventing Item identities.

## 6. Comparison with approved Step 2 and Step 3 foundations

- Step 2 provides typed precedents for source-qualified identity/provenance, references, attacks, checks/DCs, damage, condition/status changes, conditions, and ending conditions. These concepts are potentially reusable when semantics match; spell-specific timing, target selection, area, concentration, components, and scaling need domain analysis. Existing approved contracts are not modified by this report.
- Step 3 Item data already includes `ItemSourceSpellMention` and attached-spell references, and Phase 4 reviewed every spell record's material component in relation to foundational and advanced equipment. The Step 3 report's 969 spell count agrees with this raw recount. Its component decisions are evidence for dependencies, not a Spell schema.
- No existing Spell schema, canonical spell dataset, or Spell DTO was found in the inspected paths. This is the expected starting condition for Step 4; Phase 1 makes no schema proposal.

## 7. Coverage gaps, ambiguities, and Phase 2 questions

### Structured-schema completeness questions

1. Which of the 30 observed root fields are canonical spell facts, source/edition flags, reprint/reference provenance, classification metadata, or source-only presentation, and how should each be covered or explicitly excluded?
2. What typed distinctions are needed for heterogeneous casting time, range/area, components (including compound cost/consumption), duration variants, repeated saves, multiple checks, mixed scaling forms, and the many tag arrays?
3. Which values in `miscTags`, `areaTags`, and `affectsCreatureType` have stable meanings that should survive normalization, and which need a source-convention audit first?
4. How should spell-to-spell, creature, item, condition/status, action/rule, and other references be distinguished from inline display markup, book references, and unresolved future-domain targets?
5. How should same-name PHB/XPHB records, the 32 XPHB-only names, and the various source reprint/other-source links be represented without asserting equivalence?
6. Which edition-specific component/material decisions from Step 3 remain relevant to all sources, and which are explicitly record-specific?

### Mechanical-completeness questions

1. Phase 2/3 must examine representative and difficult prose for healing/temp HP, damage triggers/repetition, save outcomes, attack resolution, target selection, conditional effects, forced/voluntary movement, teleportation, persistent areas, environmental changes, transformations, spell interactions, and termination conditions.
2. Structured hints such as `damageInflict`, `conditionInflict`, `savingThrow`, `spellAttack`, `abilityCheck`, `entriesHigherLevel`, and `scalingLevelDice` do not by themselves capture the full mechanic or prove it is complete.
3. Some tags refer to non-spell domains not yet normalized, and some references are untagged in prose. A later reference audit must preserve exact source intent and leave unresolved target identity explicit rather than guessing.
4. Summoning sources differ in whether they reference a monster, provide a bespoke stat block, permit choices, use a template, or describe a creature procedurally. Spell-native requirements and duration/termination can be modeled independently, while creature statistics and behavior depend on Step 5. Determine which source records have custom creature details and record the deferred locator during conversion.
5. Transformations, animated objects, awakened creatures, illusions with apparent creature behavior, and creations that are not conventional summons need a clear boundary decision; they are not silently classified as summons or excluded.

## 8. Completeness and accepted limitations

The source inventory and record-level analysis are complete for all 969 source-qualified records. Current record status, occurrence ledger, pattern mapping, crosswalk, counts, batch analyses, and creature-deferral/reference inventories are reconciled in the current artifact set. Structural review of the first 30 Batches 01-04 records is supplemented by `SPELL_PHASE_1_EARLY_BATCH_STRUCTURAL_EVIDENCE_SUPPLEMENT_BATCHES_01-04.md`; the report records the fields, roots, and entry trees inspected and the resulting per-record conclusions.

The remaining limitations are historical or source-dependent, not claims that selected spells remain unexamined: (1) original fixed selection CSVs for Batches 01-06 are unavailable; (2) the early-batch source analyses have 259 prose-mechanic list entries against 256 surviving ledger occurrences, reconciled by three documented duplicate dispositions (SPM-135, SPM-147, SPM-237); (3) U41, the old 550/552 assignment aggregate discrepancy, and eight historical occurrence-ID gaps (SPM-269-SPM-274 and SPM-557-SPM-558) are unexplained and have not been fabricated or renumbered; (4) source ambiguities remain explicit at occurrence level; and (5) creature-specific statistics, traits, actions, and independent behavior remain Step 5 dependencies. The current evidence-based assignment mapping reconciles to 7,534; neither historical aggregate is used as its target.

## 9. Artifacts and checks

- `spell-record-inventory.csv` — all 969 spell rows and source array locators.
- `spell-record-analysis-status.csv` — all 969 spells, current status, and exact locator; all 969 are `ANALYZED_COMPLETE`.
- `spell-mechanics-batch-01.json`, `spell-mechanics-batch-02.json`, `spell-mechanics-batch-03.json` — complete manually interpreted records and occurrence-level evidence for reviewed batches.
- `spell-mechanic-occurrences.csv` — flattened occurrence ledger with source record, exact evidence locator, interpretation, dependency, and ambiguity.
- `spell-pattern-counts-interim.csv` — reconciled counts for patterns found in completed batches only.
- `STEP_4_PHASE_1_REUSABLE_MECHANIC_PATTERN_CATALOG.md` — consolidation rationale, families/patterns, unique exceptions, and reconciliation.
- `spell-pattern-label-crosswalk.csv` — manual crosswalk for all 81 original labels.
- `spell-reusable-pattern-catalog.csv` and `spell-pattern-consolidation-counts.csv` — consolidated definitions/dependencies and per-pattern occurrence/affected-spell counts.
- `spell-pattern-occurrence-mapping.csv` — all original occurrences mapped to one or more patterns, retaining the original evidence fields.
- `summoning-creature-deferral-inventory.csv` — reconciled source-qualified creature-generation and deferral inventory; spell-mechanics status is complete, with Step 5 creature-data dependencies distinguished from spells without external stat blocks and variable creature identities.
- `spell-creature-reference-review.csv` — source-qualified creature reference review, including external creature locators and non-stat-block entity cases.
- `spell-batch-08-ordinals-81-100-working.json` — superseded, non-authoritative historical working snapshot, intentionally preserved unchanged.
- `source-file-sha256.csv` — SHA-256 for each of the 18 source files.
- This Markdown report — discovery findings, structural/mechanical evidence, dependencies, deferrals, questions, and explicit limitations.

Reconciliation checks: 18 files; 969 source rows; per-file and per-source totals sum to 969; 583 distinct names; zero repeated `(name, source)` keys. Current status inventory has 969 complete records; current occurrence, assignment, and catalog totals are stated at the top of this report and in the final correction updates. No tests were run because this was a research-only phase.

## 10. Record-level review progress — Batch 01

Batch 01 manually reviewed the complete source record, including every nested `entries` node and every `entriesHigherLevel` node, for the first ten records in source-file order: both AAG spells, all seven AI spells, and AitFR-AVT's one spell. The individual mechanic occurrences, exact locators, source evidence summaries, dependencies, deferred-boundary notes, and ambiguities are recorded in `spell-mechanics-batch-01.json` and flattened into `spell-mechanic-occurrences.csv`. Its measures below are a historical checkpoint after Batch 01.

| Batch measure | Count |
|---|---:|
| Source records fully reviewed, including nested prose | 10 |
| Mechanic occurrences recorded | 40 |
| Distinct pattern labels found in this batch | 38 |
| Records with at least one recorded mechanic | 10 |
| Records remaining unexamined | 959 |

The 38 pattern labels and 40 occurrence counts are an **interim batch catalog**, not whole-domain totals. `spell-pattern-counts-interim.csv` reconciles each current pattern's occurrence count and affected spell count against the 40 occurrence rows. Two patterns recur in this batch (`targeting_and_eligibility`: 2 occurrences across 2 spells; `costed_consumed_material`: 2 occurrences across 2 spells); all other current labels have one occurrence each. As additional records are analyzed, pattern definitions may be consolidated or split when evidence shows distinct semantics; earlier occurrence rows must remain traceable.

### Source-backed exceptional mechanics found in Batch 01

- **Linked Glyphs** (`spells-aitfr-avt.json $.spell[0]`) has two linked glyph modes, persistent placement constraints, customizable triggers and exclusions, different 100-mile/100-foot separation limits, stored prepared-spell rules, trigger-dependent target redirection, and a concentration-duration override. It also places summoned hostile creatures or harmful objects/traps near the effect glyph. The latter is a dependent stored-spell placement instruction; it does not make Linked Glyphs itself a creature-summoning spell.
- **Jim's Magic Missile** (`spells-ai.json $.spell[5]`) uses three separately attacked darts, a spell-specific critical-hit damage exception, a natural-1 clause that makes all darts miss and damages the caster, and per-slot scaling of both dart count and the source's `r` component amount.
- **Fast Friends** (`spells-ai.json $.spell[1]`) grants a task-oriented charm with task changes, a repeat save conditioned on harm/conflicting desires, advantage when the caster's side is fighting the target, certain-death termination, and post-effect awareness.
- **Motivational Speech** (`spells-ai.json $.spell[6]`) combines temporary HP, save advantage, a triggered next-attack advantage, a per-target end condition, and upcast numeric scaling.
- **Gift of Gab** (`spells-ai.json $.spell[2]`) rewrites a chosen recent speech in listeners' memory, replacing it with the verbal component; the record also carries an unexplained `components.r` marker.
- **Distort Value** (`spells-ai.json $.spell[0]`) changes perceived object value by an exact factor and exposes it to an Investigation check against spell save DC, with object-size scaling.

### Review decisions and unresolved interpretation questions exposed so far

1. Source component key `components.r` appears on Gift of Gab, Jim's Glowing Coin, and Jim's Magic Missile, and Jim's Magic Missile calls its scaling amount a royalty component. Confirm the authoritative meaning and requirements before mapping it.
2. Linked Glyphs has an `otherSources`/`referenceSources` association to AitFR-FCD. Its record has been counted and analyzed, but the alternate source's full spell record has not yet been compared; do not claim the variants identical.
3. Create Spelljamming Helm references a Spelljamming Helm Item. Its item identity and assignment between foundational equipment and later advanced/world content require source/roadmap review; the spell's transformation and consumed material are independently inventoried.
4. For Motivational Speech, the end condition refers to losing the temporary hit points granted by this spell; interaction with other simultaneous temporary hit points is unspecified in this record.
5. Fast Friends' “would result in certain death” clause is source-backed but depends on adjudication of the requested service; no deterministic threshold is supplied.

### Exact remaining record coverage

At the Batch 01 checkpoint, `spell-record-analysis-status.csv` had 10 `ANALYZED_COMPLETE` and 959 `UNEXAMINED`. It gives exact source, display name, source file, and `$.spell[index]` locator for every row.

Batch 01 contains no spell that is itself provisionally classified as summoning/creature generation. Linked Glyphs' nested stored-spell clause is recorded as a dependency and placement mechanic only.

The record-level semantic reconciliation at that checkpoint was **10/969 complete**. Pattern totals in this report's earlier structural sections remain source-field/tag counts; only the occurrence rows then present were manually interpreted mechanic occurrences.

## 11. Record-level review progress — Batch 02

Batch 02 fully reviewed AU `spell[0..4]`: Aura of Evasion, Battle Familiar, Catnap, Detonate, and Disruptive Tune. Each record's complete `entries` and `entriesHigherLevel` content was included. Detailed occurrences and locators are in `spell-mechanics-batch-02.json`; the shared occurrence CSV and interim pattern-count CSV have been regenerated cumulatively from Batches 01–02.

| Cumulative measure after Batch 02 | Count |
|---|---:|
| Records fully reviewed | 15 / 969 |
| Mechanic occurrence rows | 62 |
| Distinct pattern labels | 59 |
| Records remaining unexamined | 954 |
| Pattern-count reconciliation | 62 occurrence rows = sum of interim pattern counts |

Batch 02 adds save-outcome conversion, aura exclusion by condition, summon manifestation/selection, independent initiative, single-instance/replacement rules, stat replacement while retaining named fields, creature-dependent temporary HP, rest benefits and reapplication restrictions, two-stage area damage, conditional save disadvantage, object ignition, and concentration disruption. These are interim catalog counts only; the per-pattern CSV gives affected spell counts and examples.

### Complete deferred Battle Familiar analysis

The provisional 63-record set includes AU Battle Familiar, and this membership is source-verified. The spell's tagged creature reference at `spells-au.json $.spell[1].entries[0]` resolves directly to `monsters/bestiary-au.json $.monster[2]`, whose `summonedBySpell` and `summonedBySpellLevel` point back to Battle Familiar (AU), level 2. The monster record has Brute, Flyer, and Stalker variants at `$.monster[2]._versions[0]`, `[1]`, and `[2]` respectively.

The creature review in `spell-mechanics-batch-02.json` accounts for the referenced block's type/size/alignment, AC and HP formulas, speed and hover differences, ability scores, passive Perception, condition immunities, language comprehension, proficiency bonus, traits, multiattack, Rend, Prowl, and Flyby. Those details were analyzed solely to identify the dependency and complete deferred accounting; they remain creature-domain mechanics for Step 5. The spell-native form/type choices, use of slot level, initiative, familiar replacement, retained characteristics, temporary-HP grant, reversion, and termination conditions remain recorded as Step 4 mechanics. The summoning inventory now marks this one row reviewed and deferred; the remaining 62 rows still have provisional membership and unexamined mechanics/stat blocks.

### Exact remaining record coverage after Batch 02

`spell-record-analysis-status.csv` currently reports 15 `ANALYZED_COMPLETE` and 954 `UNEXAMINED`. Pending records by source: AU 28; BMT 3; EFA 1; EGW 15; FRHoF 19; FTD 7; GGR 1; IDRotF 2; LLK 3; PHB 361; SatO 2; SCC 5; TCE 21; XGE 95; XPHB 391. The CSV names and locates every pending record individually. `summoning-creature-deferral-inventory.csv` separately reports one source-reviewed creature-generation record and 62 provisional, unreviewed candidates; neither count is a claim that the 63 set is final.

The record-level semantic reconciliation at the Batch 02 checkpoint was **15/969 complete**. The aggregate mechanic catalog is still interim and must be reconciled again after every batch.

## 12. Record-level review progress — Batch 03

Batch 03 manually reviewed AU `spell[5..9]`: Distorted Distance, Dueling Ground, Enervation, Entrancing Mirrors, and Festering Blast. Every nested list/item, prose entry, and higher-level entry in these records was reviewed and recorded in `spell-mechanics-batch-03.json`.

| Cumulative measure after Batch 03 | Count |
|---|---:|
| Records fully reviewed | 20 / 969 |
| Mechanic occurrence rows | 86 |
| Distinct pattern labels | 81 |
| Records remaining unexamined | 949 |
| Pattern-count reconciliation | 86 occurrence rows = sum of interim pattern counts |

The records add per-creature effect choices and once-per-turn area triggers; ritual-created bounded arenas, target eligibility, extra-target scaling, zero-HP stabilization, instant-death prevention, and teleportation; repeated bonus-action damage with damage-based healing; repeated saves and per-target termination; speed changes and difficult terrain; recurring start-turn damage; and object/creature-triggered environmental and combat effects. `spell-pattern-counts-interim.csv` contains the current pattern/record counts and representative spell IDs; it is explicitly limited to Batches 01–03.

### Batch 03 review questions and exceptions

1. **Distorted Distance** (`spells-au.json $.spell[5]`): subsequent entry/end-turn triggers can apply either listed effect, and the only-once-per-turn restriction is explicit. Confirm whether each repeat of Dizzying Elongation invokes its listed Intelligence save anew; the repeated-trigger clause does not restate the save.
2. **Dueling Ground** (`spells-au.json $.spell[6]`): the target count increases when upcast, which affects who counts as a non-target for the early-end condition. The spell also replaces an instant, no-damage death outcome with 0 HP, Unconscious, Stable, and teleportation; treatment of that exception depends on Step 2 death/status rules.
3. **Enervation** (`spells-au.json $.spell[7]`): healing is half of each necrotic damage instance, including the repeated automatic damage. The source does not state rounding for odd amounts.
4. **Entrancing Mirrors** (`spells-au.json $.spell[8]`): the text separately says a Stunned target's speed is halved. The interaction with the source edition's Stunned condition requires edition-aware review.
5. **Festering Blast** (`spells-au.json $.spell[9]`): targets take recurring poison damage at the start of their turns, then repeat the save at turn end; success ends the spell on that target. Preserve this turn order and per-target termination.

All five records are in AU and complete for this batch. Cumulative exact status is **20 `ANALYZED_COMPLETE`, 949 `UNEXAMINED`**. AU now has 10/33 analyzed and 23 unexamined; pending rows in every other source remain exact in `spell-record-analysis-status.csv`. The current source-level unexamined counts are AAG 0; AI 0; AitFR-AVT 0; AU 23; BMT 3; EFA 1; EGW 15; FRHoF 19; FTD 7; GGR 1; IDRotF 2; LLK 3; PHB 361; SatO 2; SCC 5; TCE 21; XGE 95; XPHB 391.

No summoning candidate beyond Battle Familiar was in Batch 03. The creature-generation inventory still has one reviewed member and 62 provisional/unreviewed members. Phase 1 remains incomplete at **20/969 records**, and the whole-domain mechanic pattern catalog is not yet reconciled.

## 13. Reusable pattern consolidation update

At this historical checkpoint, the consolidation report grouped the first 86 mechanic occurrences into 7 families, 27 reusable patterns, and 8 unique exceptions. The later cumulative update in Section 14 supersedes those totals and retains the original occurrence mappings.

## 14. Record-level mechanical review - Batches 04-06

The next 50 unexamined records were selected in deterministic `spell-record-analysis-status.csv` source-file and record order: AU `spells-au.json` `spell[10..32]` (23); BMT `spells-bmt.json` `spell[0..2]` (3); EFA `spells-efa.json` `spell[0]` (1); EGW `spells-egw.json` `spell[0..14]` (15); and FRHoF `spells-frhof.json` `spell[0..7]` (8). Every selected spell has an `ANALYZED_COMPLETE` record in batches 04-06. Every root source field other than prose-bearing `entries`/`entriesHigherLevel` and fluff fields is preserved source-exact in `structuredSourceFields` in batches 05-06. Batch 04 retains its reviewed structured-field summaries. Occurrences include exact spell and evidence locators, evidence basis, dependencies, ambiguities, and exceptions where present.

| Batch | Spell records | Mechanic occurrences |
|---|---:|---:|
| 04 | 10 | 33 |
| 05 | 17 | 58 |
| 06 | 23 | 82 |
| **This 50-record selection** | **50** | **173** |

Across the reviewed subset, status is **70 `ANALYZED_COMPLETE` / 969 total**, **899 `UNEXAMINED`**. The occurrence ledger contains **259** rows, including 173 in this selection. The occurrence mapping contains **568** occurrence-to-pattern assignments, including **391** assignments from this selection. Every occurrence has at least one pattern assignment. Pattern assignment counts sum to 568; the sum exceeds occurrence rows because composite occurrences map to multiple patterns.

The catalog has **7 mechanical families, 35 reusable patterns, 13 unique exceptions, and 1 nonmechanical cue category**. The artifacts already included R28, R29, and U09 as evidence-based extensions to the task's specified provisional seed of 27 reusable patterns and 8 exceptions; these prior additions are retained. This batch adds R30-R35 and U10-U13. Counts are cumulative over the 70 analyzed records, not whole-catalog prevalence.

### Newly observed reusable patterns

| ID | Pattern | Assignments | Affected spells | Evidence |
|---|---|---:|---:|---|
| R30 | Bounded resource accumulation and expenditure | 4 | 2 | AU Spirit Lantern; AU Wither and Bloom |
| R31 | Linked effect transfer | 1 | 1 | EGW Tether Essence |
| R32 | Table-driven conditional outcome | 2 | 1 | EGW Reality Break; table selection and outcome bundle are separately traceable |
| R33 | Task assistance and production time modifier | 1 | 1 | FRHoF Deryan's Helpful Homunculi |
| R34 | Character-level effect scaling | 1 | 1 | EGW Sapping Sting, including structured `scalingLevelDice` and prose thresholds |
| R35 | Zero-HP annihilation | 2 | 2 | EGW Dark Star; EGW Ravenous Void |

New unique exceptions U10-U13 are Circle-casting mode (FRHoF Dirge); barrier-independent planar rift (FRHoF Blade of Disaster); remaining-lifespan aging (EGW Time Ravage); and no-save death at a current-HP threshold (AU Wail of the Banshee). No earlier exception was consolidated. U13 remains distinct from U07: U13 kills at a source-defined HP threshold without a save; U07 intercepts an instant-death outcome and stabilizes/relocates the target.

### Coverage and source evidence

The occurrence records cover reaction/event timing; resource accrual, capacity and expenditure; Hit Point Dice expenditure; random table branches; linked damage and healing transfer; forced movement; object movement, destruction, fixation and weight limits; sound/light and verbal-component restrictions; damage reduction and resistance; conditions; repeated effects; extradimensional object storage; spell-slot and character-level scaling; creature creation and commands; and Circle-casting differences. Mechanics occur in prose, structured root metadata, nested options, higher-level entries, and Reality Break's nested table. Structured values are separately preserved from prose interpretations.

The selection spans five source codes and contains no same-name PHB/XPHB edition pair. No paired-reprint comparison is claimed. Directly evidenced source encodings include several scaling forms (`scaledamage`, ordinary dice prose, `scalingLevelDice`) and the AU monster `_versions` structure. These do not establish rules equivalence across sources.

### Summoning, creation, and creature boundary

Reviewed candidates include AU Summon Dinosaur, AU Summon Plant, BMT Spirit of Death, EFA Homunculus Servant, and conditional AU Negative Energy Flood. FRHoF Conjure Constructs and Deryan's Helpful Homunculi were also reviewed as creature-like generation without an external stat block. AU Illusory Dragon is recorded as a boundary review case, not as a summon: it is a tangible creature-shaped illusion with defined placement and behavior but no creature identity/stat block.

Five external monster blocks and their nested content were inspected at exact locators recorded in `spell-creature-reference-review.csv`: AU Dinosaur Spirit `bestiary-au.json $.monster[5]` and `_versions[0..2]`; AU Plant Spirit `bestiary-au.json $.monster[17]` and `_versions[0..2]`; BMT Reaper Spirit `bestiary-bmt.json $.monster[33]`; and EFA Homunculus Servant `bestiary-efa.json $.monster[10]`. Negative Energy Flood references XMM Zombie at `bestiary-xmm.json $.monster[502]`. Their statistics, traits, actions, reactions, bonuses, variant changes, and creature behavior were examined and summarized in the reference review, then deferred to Step 5. Spell-native prerequisites, creature choice, manifestation, command/initiative, level inputs, replacement/termination, and spell-defined effects remain in Step 4. Conjure Constructs and Deryan's helpers have no cited stat block; none was invented. The inventory now contains 7 source-reviewed creature-generation rows, 1 conditional creature-creation row, 1 illusion boundary row, and 57 provisional candidates still unreviewed.

### Human review questions and limitations

Ten records in this selection carry open questions: Hindsight, Illusory Dragon, Lightning Ring, Moment of Prescience, Temporal Shunt, Time Ravage, Backlash, Conjure Constructs, Deryan's Helpful Homunculi, and Dirge. Questions concern viewing-range reference, illusion/helper boundaries, trigger frequency, reaction resolution, additional reaction targets, creature aging, structured reaction wording, and Circle-casting mode. Exact questions appear in the record status and batch files.

These 50 records are complete for the inspected source records, but ambiguous semantics remain open. Summoned-creature mechanics were fully examined and documented but not normalized or implemented. The other 899 spells remain unexamined, so Phase 1 is incomplete. No schema, canonical data, DTO, API, or runtime change was made, and Phase 2 remains unstarted.

### Classification reconciliation notes

The 50-record pass added 28 occurrence rows beyond the initial 231-row ledger to separate or fully classify independent effects that had been bundled: attack/reaction outcomes, conditions versus damage, linked transfer versus lifecycle, repeated-area cadence versus damage/condition payloads, environmental/object outcomes, and table result bundles. This expands audit granularity without changing the source-backed spell interpretations. Three interim labels were narrowed where their prior reuse conflated different semantics: Backlash damage-source targeting is distinct from Linked Glyphs stored-spell routing; Death Armor does not require a willing target; and non-illusion object restrictions are not illusion mechanics. Power Word Pain's HP threshold state was separated from its forced-save damage because its initial effect has no saving throw. Root structured-field shorthand in batches 05-06 was replaced by source-exact `structuredSourceFields` to remove paraphrase inaccuracies. These changes are documented in the batch records and crosswalk; original evidence and all prior 86 occurrence rows remain traceable.

The locator audit corrected four historical Linked Glyphs evidence paths to the nested Spell Glyph at $.spell[0].entries[6].entries[0] and corrected Alustriel's Mooncloak nested option locators to entries[2].items[...]. These are locator-only corrections; no spell interpretation changed.

The existing R28 definition was broadened to include fixed damage reduction as well as resistance/immunity after FRHoF Backlash evidence; its source-specific amount, reaction trigger, and return-damage clause remain separate parameters and occurrences.

## 15. Classification-quality audit of the 70 completed records

Inventory reconciliation for the prior audit: the authoritative disposition CSV contains exactly 3 removed duplicate occurrence rows, and the authoritative interim label count contains 185 distinct labels. The prior catalog text saying 7 removals and 178 labels was incorrect and is superseded here.

This audit reviewed the existing occurrence evidence and corrected classifications and duplicate accounting without selecting additional spell records. It supersedes earlier cumulative totals in Sections 13-14 and the historical totals in the original catalog consolidation section. The 70 records remain the same reviewed set: 70 `ANALYZED_COMPLETE`, 899 `UNEXAMINED` of 969 total.

| Reconciliation measure | Current audited total |
|---|---:|
| Distinct completed spell records | 70 |
| Occurrence rows after corrections | 265 |
| Occurrences mapped at least once | 265 |
| Occurrence-to-pattern assignments | 552 |
| Reusable patterns | 38 |
| Unique exception patterns | 13 |
| Nonmechanical cue patterns | 1 |
| Mechanical families | 7 |
| Interim occurrence labels represented | 185 |

Per-pattern occurrence and affected-record counts are regenerated in `spell-pattern-consolidation-counts.csv`; original-label counts are in `spell-pattern-counts-interim.csv`. `spell-pattern-occurrence-mapping.csv` retains the source evidence and ambiguity for every assignment. `spell-occurrence-audit-dispositions.csv` retains the source evidence and represented occurrence for each removed duplicate. Three confirmed duplicate rows were removed: Spirit Lantern SPM-135, Transfix SPM-147, and Backlash SPM-237. Their source locators, original descriptions, and representing occurrence IDs are retained in `spell-occurrence-audit-dispositions.csv`. SPM-154 (external rescue termination) and SPM-161 (save/exhaustion payload) were retained after narrowing their composite rows; SPM-157 (Wail of the Banshee Deafened outcome) and SPM-165 (Wither and Bloom plant outcome) also remain distinct under their stable IDs.

### Confirmed classification and occurrence corrections

- Split R15's former object/environment/transformation scope. R15 now means actual form or functional-identity transformation. R36 covers object state and interaction; R37 covers environmental fields and hazards. Light/visibility and difficult-terrain mappings remain separately represented where applicable.
- Narrowed R28 to damage reduction, resistance, and immunity. Condition immunity and application map to R11. Added R38 for spellcasting restrictions. Illusory Dragon's damage immunity and condition immunity are separate at `$.spell[13].entries[0]`; Dark Star's deafened state is separately recorded at `$.spell[0].entries[1]`.
- Removed repeated descriptions of the same outcome while preserving independent clauses: repeated soul-fragment capacity (Spirit Lantern), repeated Charmed/incapacitated/movement description (Transfix), repeated Charmed/incapacitation/movement composite (Transfix), repeated resource-capacity description (Spirit Lantern), and repeated Backlash upcast scaling. External rescue termination (Vision of Elapsing Eons), Wail of the Banshee Deafened duration, Waves of Exhaustion save payload, and Wither and Bloom plant effect remain as distinct occurrences after narrowing their parent rows.
- Narrowed composite rows so conditions, damage, forced movement, resource limits, triggers, and object/environment outcomes do not count as duplicate instances of one another. Examples include Gravity Fissure and Gravity Sinkhole damage versus pull, Ravenous Void cadence versus failed-save pull, and Alustriel's Mooncloak field/duration versus cover/resistance.
- Added nine source-backed occurrences that had been omitted or bundled: Spirit Lantern Drain Life and Repair Undead, Tether Essence's linked damage/healing transfer, Illusory Dragon condition immunity, Jim's Glowing Coin light, Detonate ignition, Illusory Dragon forced item drop, Ravenous Void object destruction, and Dark Star Deafened. These nine additions are SPM-260 through SPM-268. The Wail of the Banshee Deafened outcome remains under its original ID, SPM-157.
- Corrected Dark Star's chosen-point occurrence to area placement only, Gravity Fissure's line-save row to damage without a nonexistent condition, and Sapping Sting to include Prone. Corrected Mooncloak eligibility versus area benefits and Cacophonic Shield resistance versus ranged-attack disadvantage.

### Pattern boundaries, exceptions, and source evidence

A multi-pattern mapping is retained only when one occurrence contains independent mechanics. For example, an area-save-and-condition source clause may map to geometry, save, damage, and condition patterns. U-pattern assignments are retained alongside reusable constituents only when the source defines an exceptional architecture or override whose meaning is not captured by the generic pattern alone; examples include Glyph of Warding's linked triggers, critical-hit replacement, concentration override, and instant-death interception. These are deliberate compositional mappings, not duplicate occurrences.

Summoning spells remain represented as complete spell records. Their spell-native targeting, costs, quantity, duration, command interface, initiative timing, replacement rules, and spell-level scaling remain in Step 4. Summoned-creature stat blocks, creature actions/traits, behavior execution, and creature-stat scaling remain explicit Step 5 deferrals. No creature behavior was reclassified as a general spell effect during this audit. The existing creature-reference review and deferral inventory remain the detailed source-locator register.

### Remaining ambiguities and limits

The audit does not resolve ambiguous source semantics. Open questions retained in occurrence rows include Tether Essence transfer ordering when damage/healing events coincide; whether an illusion that is tangible under a spell's wording is treated as a creature for every condition rule; source-specific eligibility based on creature traits or physiology; and interactions between spell-created objects and general object rules. Existing Step 2/3/5 dependencies remain attached to the individual occurrences. Pattern totals describe the 70-record audited subset only; they are not whole-catalog totals. The separate batch JSON files retain their original narrative review snapshots; the corrected flattened occurrence ledger, crosswalk, mapping, status inventory, and count tables are authoritative for this audit. Phase 1 remains incomplete and unapproved.

### Audit checks

- Reconciliation: 265 occurrence rows, 265 distinct mapped occurrence IDs, 552 assignments, and 70 completed spell records.
- Source evidence paths: all 265 occurrence evidence locators resolve against the named immutable spell source files.
- Status accounting: 70 complete and 899 unexamined; no additional spell was analyzed.
- No schemas, canonical datasets, DTOs, APIs, or runtime code were changed. No tests were run because this was a discovery-artifact-only audit.

## 16. Step 4 Phase 1 — Batch 07 (next 100 records)

This section supersedes the 70-record cumulative totals above. It records the next 100 previously UNEXAMINED spell records in the status inventory's deterministic source-file and record-index order. The selection is preserved in spell-batch-07-selection.csv; record-level findings and exact evidence locators are in spell-mechanics-batch-07.json and spell-mechanic-occurrences.csv.

| Source file | Completed in batch |
|---|---:|
| spells-frhof.json | 11 |
| spells-ftd.json | 7 |
| spells-ggr.json | 1 |
| spells-idrotf.json | 2 |
| spells-llk.json | 3 |
| spells-phb.json | 76 |

| Source code | Completed in batch |
|---|---:|
| FRHoF | 11 |
| FTD | 7 |
| GGR | 1 |
| IDRotF | 2 |
| LLK | 3 |
| PHB | 76 |

Every selected record was inspected across its structured root properties, complete entries tree (including nested lists and tables), and entriesHigherLevel content where present. The batch JSON preserves relevant structured source properties without the prose trees; the occurrence ledger records each manually interpreted mechanic, evidence basis, exact locator, dependency, and ambiguity. No selected record was marked complete without at least one source-backed occurrence.

### Reconciliation

| Measure | Batch 07 | Cumulative |
|---|---:|---:|
| Spell records | 100 | 170 / 969 |
| Remaining unexamined | — | 799 / 969 |
| Mechanical occurrence rows | 296 | 561 |
| Occurrence-to-pattern assignments | 710 | 1260 |
| Distinct original/interim labels in occurrence ledger | 434 | 434 |
| Reusable pattern catalog entries | — | 40 |
| Unique exception patterns | — | 16 |
| Nonmechanical cue categories | — | 1 |
| Mechanical families | — | 7 |

The prior classification audit's authoritative artifacts recorded 3 removed duplicate occurrences and 185 interim labels for the 70-record snapshot; the earlier prose claims of 7 duplicates and 178 labels were incorrect. Current artifacts now contain the expanded 170-record ledger and 434 active labels. A crosswalk regeneration yields 550 assignments for the pre-batch occurrences, while the earlier audit report states 552. All 265 pre-batch occurrences remain present and mapped, and every mapping reconciles to the current occurrence ledger, but the two-assignment historical discrepancy cannot be attributed to a source interpretation change from available artifacts and remains flagged for manual review. The current machine-readable mapping has 1260 rows and is internally reconciled. The batch-07 occurrence IDs were shifted by nine where needed to preserve the three pre-existing audit IDs that had collided with the initial batch range; source evidence and mechanics were unchanged.

### Consolidated patterns and batch counts

One reusable pattern was added: **R40 Damage vulnerability**, supported by Contagion's Flesh Rot option. No new unique exception was required. Existing exceptional architectures are reused where appropriate. Batch 07 assignments to the exception catalog include U05 (1), U10 (6), U14 (1), U15 (1), and U16 (2); these remain separate from their reusable component patterns.

The full current catalog and reconciliation are in the CSVs. The pattern table below reports cumulative mapped occurrence assignments and affected analyzed spells:

| ID | Pattern | Occurrence assignments | Affected spells |
|---|---|---:|---:|
| R01 | Target eligibility and selection | 61 | 54 |
| R02 | Target cardinality and per-target choice | 37 | 36 |
| R03 | Area geometry origin and placement | 56 | 46 |
| R04 | Spatial event trigger and frequency | 28 | 21 |
| R05 | Saving throw gate and outcome | 97 | 81 |
| R06 | Repeated saving throw schedule | 17 | 17 |
| R07 | Ability or skill check against DC | 13 | 10 |
| R08 | Attack rolls and projectile sequences | 13 | 13 |
| R09 | Roll modifiers and resolution exceptions | 50 | 41 |
| R10 | Damage application | 85 | 71 |
| R11 | Condition or status application, prevention and removal | 72 | 47 |
| R12 | Numeric modifier or benefit | 27 | 27 |
| R13 | Movement restriction or displacement | 53 | 40 |
| R14 | Hit point temporary hit point and recovery change | 26 | 21 |
| R15 | Entity transformation | 14 | 10 |
| R16 | Illusion and perceptual effect | 21 | 17 |
| R17 | Action economy and event timing | 114 | 86 |
| R18 | Duration concentration and persistence | 55 | 41 |
| R19 | Termination per-target lifecycle and reapplication | 88 | 69 |
| R20 | Material cost and consumption | 20 | 19 |
| R21 | Upcast target-count scaling | 21 | 21 |
| R22 | Upcast effect-magnitude scaling | 42 | 42 |
| R23 | Upcast created-quantity scaling | 5 | 5 |
| R24 | Upcast resource or capacity scaling | 10 | 10 |
| R25 | Summon manifestation and eligibility | 49 | 27 |
| R26 | Summoned entity control choice and lifecycle | 33 | 19 |
| R27 | Linked or stored spell activation and target routing | 12 | 6 |
| R28 | Damage reduction, resistance and immunity | 14 | 13 |
| R29 | Spell-slot or limited-use resource recovery | 2 | 1 |
| U01 | Cognitive memory replacement | 1 | 1 |
| U02 | Critical hit damage replacement | 1 | 1 |
| U03 | Attack roll cascade failure | 1 | 1 |
| U04 | Two-glyph linked trigger architecture | 3 | 1 |
| U05 | Concentration duration override | 2 | 2 |
| U06 | Existing familiar stat-block conversion | 1 | 1 |
| U07 | Instant-death interception and relocation | 1 | 1 |
| U08 | Rest benefit with reapplication lockout | 1 | 1 |
| U09 | Retrospective temporal observation | 1 | 1 |
| N01 | Conditional narrative signifier | 1 | 1 |
| R30 | Bounded resource accumulation and expenditure | 6 | 4 |
| R31 | Linked effect transfer | 2 | 1 |
| R32 | Table-driven conditional outcome | 13 | 11 |
| R33 | Task assistance and production time modifier | 1 | 1 |
| R34 | Character-level effect scaling | 3 | 3 |
| U10 | Circle-casting mode | 8 | 4 |
| U11 | Barrier-independent planar rift | 1 | 1 |
| U12 | Remaining lifespan aging outcome | 2 | 1 |
| U13 | Hit-point-threshold instant death | 1 | 1 |
| R35 | Zero-HP annihilation | 2 | 2 |
| R36 | Object state and interaction | 26 | 19 |
| R37 | Environmental field and hazard alteration | 30 | 24 |
| R38 | Spellcasting capability restriction | 4 | 4 |
| U14 | Reflected spell redirection | 1 | 1 |
| U15 | Area-triggered spell interruption with slot preservation | 1 | 1 |
| R39 | Magical effect suppression | 8 | 3 |
| U16 | Embedded animated-object stat block | 2 | 1 |
| R40 | Damage vulnerability | 1 | 1 |

Batch assignment counts by family:

| Family | Assignments |
|---|---:|
| F1 | 91 |
| F2 | 106 |
| F3 | 232 |
| F4 | 144 |
| F5 | 63 |
| F6 | 63 |
| F7 | 11 |

### Creature generation, transformation, and deferral boundary

The creature deferral inventory now includes 16 reviewed batch-07 cases:
- SOURCE_REVIEWED_CREATURE_GENERATION: 11
- SOURCE_REVIEWED_EMBEDDED_CREATURE_STAT_BLOCK: 1
- SOURCE_REVIEWED_CREATURE_TRANSFORMATION: 2
- BOUNDARY_REVIEW_CREATURE_DEPENDENCY: 1
- BOUNDARY_REVIEW_SUMMONED_ENTITY_INTERACTION: 1

Spell-native mechanics remain in the spell occurrence inventory, including creation/manifestation procedure, prerequisites, selection and quantity, commands and initiative, duration and termination, spell-level scaling, target transformation effects, and interactions with summoned entities. Creature stat blocks, traits, actions, abilities, variant statistics, and creature behavior are documented in `spell-creature-reference-review.csv` and deferred to Step 5. Fixed external references inspected include Draconic Spirit (`bestiary-ftd.json $.monster[36]` and its three `_versions`), three Magen records (`bestiary-idrotf.json $.monster[19]`, `[26]`, `[39]`), Skeleton and Zombie, Couatl, and the Awakened Shrub/Tree examples. Animate Objects full size table and actions are embedded at `spells-phb.json $.spell[8].entries[2].rows`, `entries[3]`, and `entries[4]`, and are explicitly deferred as creature statistics. DM-selected creature types without fixed stat blocks remain unresolved references rather than invented targets. Galder's Speedy Courier says “Small Air Elemental”; its equivalence to the MM Air Elemental remains ambiguous.

### Open questions

Eight batch records retain explicit open questions:
- **FRHoF: Doomtide:** Secondary-caster count effects beyond stated requirements need review.
- **FRHoF: Holy Star of Mystra:** The source does not state how reflected effects resolve if the original spell has no save.
- **FRHoF: Simbul's Synostodweomer:** The source allows the target to choose whether to use healing after casting.
- **FRHoF: Songal's Elemental Suffusion:** The source does not state whether additional creatures must be within a distance of the primary caster.
- **FRHoF: Spellfire Storm:** Table row 1-3 may include one primary caster; exact counting convention needs review.
- **IDRotF: Create Magen:** Relationship between multiple castings and cumulative HP maximum reduction is not specified here.
- **PHB: Antipathy/Sympathy:** Clarify source conjunction/disjunction in phrase not within 60 feet or able to see it.
- **PHB: Bestow Curse:** DM may choose an alternative no more powerful curse and has final say; those alternative semantics are not specified.

Additional source-boundary questions remain for chooser-supplied or DM-selected creatures and for whether the Small Air Elemental in Galder's Speedy Courier resolves to a published Air Elemental identity. These do not block spell-native interpretation; they require reference/model decisions before later phases.

### Audit checks and limitations

- Selected 100 records match the first 100 UNEXAMINED status entries and are unique by source identity.
- All 561 occurrence IDs are unique; all 1,260 occurrence-to-pattern assignments have known catalog IDs; no duplicate (occurrenceId, patternId) pair exists; no occurrence is unmapped.
- Every spell record locator and evidence locator in the occurrence ledger resolves against its immutable spell source file. The batch selection's per-record occurrence counts reconcile with the status inventory. The 314 explicitly qualified nested monster/spell locators in the creature-reference audit also resolve.
- The pattern count table sums to the occurrence mapping row count. The occurrence ledger currently represents 434 distinct active interim labels; crosswalk rows for unused historical labels are retained for auditability.
- Current coverage is 170 complete spells and 799 unexamined spells. Phase 1 remains incomplete and unapproved. This report does not assert whole-catalog mechanical completeness.
- The historical two-assignment mismatch for the pre-batch subset remains unresolved; source evidence and all current records are retained for review.
- No source data, canonical datasets, schemas, DTOs, APIs, or runtime behavior were modified. No tests were run because this was discovery-only work.


## 17. Batch 07 classification-quality correction pass

This pass corrects existing Batch 07 classifications only; it analyzes no additional spells. Occurrence IDs and source identities were retained. Two source clauses were separated into new, locator-specific occurrences: Call Lightning upcast damage (SPM-573) and Spellfire Storm Circle-casting recast termination (SPM-574).

### Historical assignment reconciliation

The saved prior audit report states 552 assignments for the 265 pre-Batch-07 occurrences. Recomputing from the current 265 occurrence rows and current crosswalk yields 550 assignments. The original 552-row mapping is not available in the workspace: spell-pattern-occurrence-mapping.csv is the regenerated mapping, the Phase 1 report directory has no versioned prior copy, and spell-occurrence-audit-dispositions.csv records removed occurrence rows rather than occurrence-to-pattern rows. The exact two historical assignments, their occurrence IDs, and whether they were lost or intentionally changed therefore cannot be recovered from current artifacts. No assignments were invented to force the historical total. All pre-batch occurrences still map through the current crosswalk; the unresolved historical difference is exactly two assignments.

| Mapping reconciliation | Assignments |
|---|---:|
| Current crosswalk over pre-Batch-07 occurrences | 550 |
| Batch 07 after this correction pass | 695 |
| Current cumulative mapping | 1245 |
| Current pattern-count sum | 1245 |

### Confirmed corrections

- **Ashardalon's Stride (SPM-314):** removed the incorrect R14 hit-point and R24 resource/capacity assignments. Its upcast movement and damage magnitude increase maps to R22; its base speed benefit remains R12 on SPM-312.
- **Doomtide (SPM-279, SPM-281):** narrowed the Circle-mode occurrence to caster threshold, range/duration changes, and recast termination (R18, R19, U10). The consumed black-pearl component is represented once at SPM-281 (R20); the duplicate R20 assignment was removed from SPM-279.
- **Nathair's Mischief (SPM-323, SPM-324, SPM-559–SPM-562):** SPM-323 records cube placement/movement and repeated roll timing (R03, R04, R17); SPM-324 records the d4-to-branch table architecture (R32); each result row retains its separate save, condition, movement, or terrain mechanics. The table architecture is no longer counted twice as R32 on both parent occurrences.
- **Fizban's Platinum Shield (SPM-322):** removed R27 because the persistent field is retargeted, not stored, triggered, or proxy-delivered. The move action maps to target selection, action timing, and per-target lifecycle (R01, R17, R19).
- **Draconic Transformation (SPM-315):** confirmed R15 is supported by the source's explicit self-transformation and gained draconic features; R16 separately captures the blindsight/perception benefit. No correction was needed.
- **Scaling:** sphere quantity (SPM-285), additional blasts (SPM-300), and familiar/summon/object quantities (SPM-345, SPM-383, SPM-388, SPM-505, SPM-517, SPM-521) now use R23 rather than target-count or summon-eligibility patterns. Chain Lightning (SPM-462) retains R21 target-count and R23 bolt-quantity scaling. Tower stories (SPM-356) use R22 with R36; Animal Messenger duration scaling (SPM-376) uses R18; Confusion radius scaling (SPM-502) uses R03 and R22. Summon CR ceilings retain R22 plus R25 because both the numeric threshold and creature eligibility are represented.
- **Dual scaling and resources:** Syluné's Viper (SPM-309) and Armor of Agathys (SPM-556) retain R14 and R22 for temporary-HP and damage changes; R24 was removed. Synostodweomer (SPM-293) is a triggered Hit Dice expenditure and healing effect (R30, R14), not upcast resource-capacity scaling. R30's definition now explicitly includes spending units from a finite external resource pool; it does not imply that Synostodweomer accumulates Hit Dice.
- **Effect routing:** R27 now covers stored/triggered or proxy-mediated spell delivery. Flock of Familiars (SPM-344) remains R27 as proxy delivery. Thought-strand occurrences (SPM-335, SPM-336) moved off R27 to U19; Galder's Speedy Courier recipient teleport (SPM-347) maps to R01/R03/R13/R17, and its cross-planar slot threshold (SPM-351) maps to R13/U18.
- **Transformation boundaries:** Astral Projection (SPM-400, SPM-402, SPM-404) no longer maps to R15 because it projects a tethered astral body without transforming the material body; U17 records that architecture alongside independent target, state, duration, travel, and lifecycle patterns. Clone (SPM-477) no longer maps to R14 because the source states no HP change; R15/R19 preserve identity transfer and lifecycle.
- **Composite occurrence separation:** Call Lightning's storm-condition damage mode (SPM-457, R10/R37) is separate from higher-level damage scaling (SPM-573, R22). Spellfire Storm's Circle table (SPM-305) is separate from recast termination (SPM-574, R19/U10).

Three source-backed unique exceptions were added: U17 Astral-body projection with tethered physical body, U18 Cross-planar courier delivery threshold, and U19 Thought-strand encoding and retrieval. No source mechanics or documented ambiguities were removed; the eight record-level open questions remain in the status inventory.

### Current reconciliation after correction

| Measure | Current total |
|---|---:|
| Complete spell records | 170 / 969 |
| Unexamined spell records | 799 |
| Batch 07 occurrence rows | 298 |
| Cumulative occurrence rows | 563 |
| Batch 07 assignments | 695 |
| Cumulative assignments | 1245 |
| Distinct active interim labels | 437 |
| Mechanical families | 7 |
| Reusable patterns | 40 |
| Unique exceptions | 19 |
| Nonmechanical cue categories | 1 |

Current cumulative pattern assignments and affected-spell counts:

| ID | Pattern | Assignments | Spells |
|---|---|---:|---:|
| R01 | Target eligibility and selection | 61 | 54 |
| R02 | Target cardinality and per-target choice | 37 | 36 |
| R03 | Area geometry origin and placement | 57 | 47 |
| R04 | Spatial event trigger and frequency | 28 | 21 |
| R05 | Saving throw gate and outcome | 97 | 81 |
| R06 | Repeated saving throw schedule | 17 | 17 |
| R07 | Ability or skill check against DC | 13 | 10 |
| R08 | Attack rolls and projectile sequences | 13 | 13 |
| R09 | Roll modifiers and resolution exceptions | 50 | 41 |
| R10 | Damage application | 85 | 71 |
| R11 | Condition or status application, prevention and removal | 72 | 47 |
| R12 | Numeric modifier or benefit | 27 | 27 |
| R13 | Movement restriction or displacement | 55 | 40 |
| R14 | Hit point temporary hit point and recovery change | 24 | 19 |
| R15 | Entity transformation | 11 | 9 |
| R16 | Illusion and perceptual effect | 21 | 17 |
| R17 | Action economy and event timing | 112 | 84 |
| R18 | Duration concentration and persistence | 54 | 41 |
| R19 | Termination per-target lifecycle and reapplication | 92 | 72 |
| R20 | Material cost and consumption | 16 | 16 |
| R21 | Upcast target-count scaling | 13 | 13 |
| R22 | Upcast effect-magnitude scaling | 43 | 43 |
| R23 | Upcast created-quantity scaling | 12 | 12 |
| R24 | Upcast resource or capacity scaling | 5 | 5 |
| R25 | Summon manifestation and eligibility | 43 | 27 |
| R26 | Summoned entity control choice and lifecycle | 33 | 19 |
| R27 | Triggered or proxy-mediated spell delivery and target routing | 7 | 3 |
| R28 | Damage reduction, resistance and immunity | 14 | 13 |
| R29 | Spell-slot or limited-use resource recovery | 2 | 1 |
| U01 | Cognitive memory replacement | 1 | 1 |
| U02 | Critical hit damage replacement | 1 | 1 |
| U03 | Attack roll cascade failure | 1 | 1 |
| U04 | Two-glyph linked trigger architecture | 3 | 1 |
| U05 | Concentration duration override | 2 | 2 |
| U06 | Existing familiar stat-block conversion | 1 | 1 |
| U07 | Instant-death interception and relocation | 1 | 1 |
| U08 | Rest benefit with reapplication lockout | 1 | 1 |
| U09 | Retrospective temporal observation | 1 | 1 |
| N01 | Conditional narrative signifier | 1 | 1 |
| R30 | Bounded resource accumulation and expenditure | 6 | 4 |
| R31 | Linked effect transfer | 2 | 1 |
| R32 | Table-driven conditional outcome | 12 | 11 |
| R33 | Task assistance and production time modifier | 1 | 1 |
| R34 | Character-level effect scaling | 3 | 3 |
| U10 | Circle-casting mode | 9 | 4 |
| U11 | Barrier-independent planar rift | 1 | 1 |
| U12 | Remaining lifespan aging outcome | 2 | 1 |
| U13 | Hit-point-threshold instant death | 1 | 1 |
| R35 | Zero-HP annihilation | 2 | 2 |
| R36 | Object state and interaction | 26 | 19 |
| R37 | Environmental field and hazard alteration | 30 | 24 |
| R38 | Spellcasting capability restriction | 4 | 4 |
| U14 | Reflected spell redirection | 1 | 1 |
| U15 | Area-triggered spell interruption with slot preservation | 1 | 1 |
| R39 | Magical effect suppression | 8 | 3 |
| U16 | Embedded animated-object stat block | 2 | 1 |
| R40 | Damage vulnerability | 1 | 1 |
| U17 | Astral-body projection with tethered physical body | 3 | 1 |
| U18 | Cross-planar courier delivery threshold | 1 | 1 |
| U19 | Thought-strand encoding and retrieval | 2 | 1 |

Batch 07 assignments by family:

| Family | Assignments |
|---|---:|
| F1 | 92 |
| F2 | 105 |
| F3 | 229 |
| F4 | 144 |
| F5 | 55 |
| F6 | 52 |
| F7 | 18 |

### Checks

All 563 occurrence IDs are unique; every occurrence maps at least once; all 1245 assignments use a catalog ID; no duplicate occurrence/pattern pair exists; cumulative pattern counts sum to 1245. The batch still covers the same 100 selected spell records, and status remains 170 complete / 799 unexamined. All source record and evidence locators validate against immutable spell files. The exact two-assignment historical discrepancy remains unrecoverable; current mapping is internally consistent.


## Batch 08 progress checkpoint — ordinals 1–20

Batch 08 uses the preserved `spell-batch-08-selection.csv` order. Ordinals 1–20 (PHB `spells-phb.json` `$.spell[76]` through `$.spell[95]`) are now `ANALYZED_COMPLETE`; ordinals 21–100 remain unexamined. The 20 reviewed spells are Cordon of Arrows, Counterspell, Create Food and Water, Create or Destroy Water, Create Undead, Creation, Crown of Madness, Crusader's Mantle, Cure Wounds, Dancing Lights, Darkness, Darkvision, Daylight, Death Ward, Delayed Blast Fireball, Demiplane, Destructive Wave, Detect Evil and Good, Detect Magic, and Detect Poison and Disease.

The batch JSON records complete source root-field lists and complete-entry-tree review, with 67 distinct mechanics at `SPM-575`–`SPM-641`. Every occurrence has a source locator and dependencies/ambiguities where applicable. The occurrence ledger has 630 rows cumulatively; the pattern mapping has 1,386 assignments; interim original-pattern counts sum to 630. Coverage is 190 of 969 complete and 779 unexamined. The 100-record Batch 08 selection remains fixed.

Two reusable patterns were added: R41, Creation and removal of nonliving matter (6 assignments across 3 spells), and R42, Presence, location, and property detection (3 assignments across 3 spells). U20, Persistent demiplane connection selection, is recorded as one source-specific exception. The catalog now contains 42 reusable patterns, 20 unique exceptions, and N01, for 63 catalog entries across the existing seven families.

Create Undead remains in Step 4 for its night requirement, corpse eligibility, material, creation choices, control commands, duration/reassertion, and upcast choices. Creature statistics, traits, actions, and creature-specific behavior for ghoul, ghast, wight, and mummy are deferred to Step 5. The spell has named references but no embedded creature stat block; their source/version resolution remains open.

Open questions retained: the structured Create Undead component cost is `15000` while prose says `150 gp` per corpse (unit convention to confirm); mixed food/water recipient groups; the exact qualifying knowledge for another caster's demiplane; the undefined thickness of a “thin sheet” of lead in the three detection spells; and the documented per-spell ambiguities in the status and occurrence ledgers. PHB records identify XPHB reprints, but this batch did not compare those separate source records.

This checkpoint supersedes earlier cumulative coverage and assignment totals only. The historical pre-Batch-07 552-versus-550 discrepancy remains documented as unrecoverable; no assignments were added to reconcile it. Phase 1 remains incomplete and unapproved; Phase 2 has not started.
### Batch 08 classification reconciliation update

A classification review corrected the new batch assignments without changing spell interpretations or the 67 source occurrences. Cordon of Arrows' upcast ammunition capacity maps to R24; Create Undead's upcast creature quantity maps to R23 and its control reassertion to R19/R26. Death Ward's non-damaging instant-death clause maps to the resolution exception pattern R09, with R17/R19 timing and lifecycle. Daylight's overlap dispel maps to spatial overlap R03 and suppression R39. Delayed Blast Fireball's end-turn damage accumulation is represented by unique exception U21; its detonation trigger maps to R03/R17/R18/R19. These assignments are reflected in the current crosswalk and pattern counts.

U21 raises the catalog to 42 reusable patterns, 21 unique exceptions, and one non-mechanical label (64 total entries across seven families). Cumulative totals remain 630 occurrences and 1,386 assignments. The historical 552-versus-550 discrepancy remains unchanged.
## Batch 08 progress checkpoint — ordinals 21–40

Using the unchanged selection, ordinals 21–40 (PHB `spells-phb.json` `$.spell[96]`–`$.spell[115]`) are now complete: Detect Thoughts, Dimension Door, Disguise Self, Disintegrate, Dispel Evil and Good, Dispel Magic, Dissonant Whispers, Divination, Divine Favor, Divine Word, Dominate Beast, Dominate Monster, Dominate Person, Drawmij's Instant Summons, Dream, Druidcraft, Earthquake, Eldritch Blast, Elemental Weapon, and Enhance Ability. Batch 08 now has 40 complete spells and 159 mechanic occurrences (`SPM-575`–`SPM-733`); ordinals 41–100 remain unexamined.

This checkpoint reconciles at 722 cumulative occurrences, 1,621 pattern assignments, and 583 interim original-pattern labels. Coverage is 210 of 969 spells complete and 759 unexamined. Occurrence and assignment counts are reconciled against the record status and mapping inventories.

New patterns in this batch: R43, Compelled creature command and control (6 assignments across Dominate Beast, Dominate Monster, and Dominate Person); U22, bounded future-question divination (1); U23, repeat-cast cumulative random-reading risk (1); U24, thought reading and deeper mental probing (3 occurrences in Detect Thoughts). Current catalog totals are 43 reusable patterns, 24 unique exceptions, and N01, for 68 entries across seven families.

No selected spell creates or summons a creature. Drawmij's Instant Summons transports an object. The three Dominate spells' command/control rules are recorded as spell-native mechanics, with the target creature's unspecified behavior and stat details noted as Step 5 dependencies where applicable. Existing Create Undead deferrals from the prior batch are unchanged.

Open issues preserved in the ledger include the literal malformed `Ã—` token in Earthquake's fissure-depth expression (source data is unchanged), overlapping Divine Word hit-point thresholds, the cap for Divination's cumulative random-reading chance, details left to DM adjudication in Earthquake, and source-specific wording differences in Dispel Evil and Good. PHB records point to XPHB reprints; those separate records were not analyzed in this batch.

This is a progress update only. The historical pre-Batch-07 552-versus-550 discrepancy remains documented and was not altered. Phase 1 remains incomplete and unapproved; Phase 2 has not started.
## Batch 08 progress checkpoint — ordinals 41–60

Using the preserved selection and order, ordinals 41–60 (PHB spells-phb.json $.spell[116]–$.spell[135]) are complete: Enlarge/Reduce, Ensnaring Strike, Entangle, Enthrall, Etherealness, Evard's Black Tentacles, Expeditious Retreat, Eyebite, Fabricate, Faerie Fire, False Life, Fear, Feather Fall, Feeblemind, Feign Death, Find Familiar, Find Steed, Find the Path, Find Traps, and Finger of Death. Each record's full root-field list and nested entries tree, including higher-level entries, were reviewed. Batch 08 now has 60 complete records; ordinals 61–100 remain unexamined.

This batch adds 88 distinct source-backed mechanic occurrences (SPM-734–SPM-821) and 211 pattern assignments. One new F7 unique exception, U25 Divinatory route and path-choice guidance, separates automatic shortest/direct path-choice resolution from the general distance/direction information pattern; no reusable pattern was added. U25 maps the separate path-choice occurrence in Find the Path. Most frequent assignments in this batch are R19 termination/per-target lifecycle (25), R01 target eligibility/selection (22), R12 numeric modifier/benefit and R17 action timing (13 each), R05 saving-throw outcomes (12), R11 condition/status (11), and R13 movement (10). U25 is one occurrence in Find the Path. The catalog now has 43 reusable patterns, 25 unique exceptions, and N01, for 69 entries across seven families.

Cumulative reconciliation: 810 mechanic occurrences, 1,832 pattern assignments, and 671 interim labels. Coverage is 230 of 969 records complete and 739 unexamined. The occurrence ledger, assignment mapping, crosswalk, interim counts, catalog counts, and status inventory were regenerated from the record-level analysis; exact pattern occurrence and affected-spell totals are in the CSV inventories.

Creature-generation review identified Find Familiar and Find Steed as summoning spells, and Finger of Death as conditional creature creation when its damage kills a humanoid. Step 4 retains the selected forms/types, appearance, command and initiative rules, dismissal and reappearance, senses and communication, spell delivery/target-sharing, kill prerequisite, rise timing, and command duration. The 15 familiar forms, five steed forms, and zombie monster records are referenced in spell-creature-reference-review.csv; their complete creature statistics, traits, actions, abilities, and creature-specific behavior are explicitly deferred to Step 5. The creature-deferral inventory now records these three PHB spells as reviewed.

Open questions include Eyebite's concurrent retargeting/effect scope; path selection when safest and shortest routes conflict; Fabricate's high degree of craftsmanship boundary; Feeblemind's persistent prose effect despite structured instant duration; Find Familiar's discretionary forms and recast form/type persistence; Find Steed's optional self-target sharing and Intelligence consequences; and Find Traps' information granularity with multiple traps. Other per-occurrence uncertainties remain in the ledger. PHB reprint pointers to XPHB were recorded but those separate spell records were not compared.

This checkpoint supersedes the preceding cumulative coverage and assignment totals. The historical pre-Batch-07 552-versus-550 discrepancy remains preserved without invented assignments. Phase 1 remains incomplete and unapproved; Phase 2 has not started.
## Batch 08 progress checkpoint — ordinals 61–80

Using the unchanged selection, ordinals 61–80 (PHB spells-phb.json $.spell[136]–$.spell[155]) are complete: Fire Bolt, Fire Shield, Fire Storm, Fireball, Flame Blade, Flame Strike, Flaming Sphere, Flesh to Stone, Fly, Fog Cloud, Forbiddance, Forcecage, Foresight, Freedom of Movement, Friends, Gaseous Form, Gate, Geas, Gentle Repose, and Giant Insect. All structured root fields, prose entries, nested entries, and higher-level text were reviewed. Batch 08 now has 80 complete records; ordinals 81–100 remain unexamined.

This batch adds 87 source-backed mechanic occurrences (SPM-822–SPM-908) and 211 pattern assignments. Three unique exceptions were added: U26, Daily same-location ward permanence sequence (Forbiddance); U27, Geas constrained service command and suicide termination; and U28, Planar authority veto on portal creation (Gate). Each has one source-backed occurrence in one spell. No reusable pattern was added. The most frequent assignments are R18 duration/persistence (20), R19 lifecycle/termination (16), R01 targeting (15), R13 movement (15), R03 geometry (14), R17 timing (14), and R36 object interaction (14).

Cumulative reconciliation: 897 occurrences, 2,043 pattern assignments, and 757 interim labels. Coverage is 250 of 969 spells complete and 719 unexamined. The catalog now contains 43 reusable patterns, 28 unique exceptions, and N01, for 72 entries across seven families. Per-pattern occurrence and affected-spell totals are in the consolidation count inventory.

Giant Insect transforms existing insects rather than summoning them. Its source-defined type/quantity choices, transformation, commands, turn timing, and per-creature termination remain Step 4. Four referenced MM stat blocks (Giant Centipede, Giant Spider, Giant Wasp, Giant Scorpion) and their creature-specific actions, traits, statistics, and behavior are deferred to Step 5; the source explicitly delegates statistics and action/movement resolution to the DM. Gate's named-creature transport is recorded as forced planar movement with no granted control, not as a summoning. Existing Find Familiar, Find Steed, and Finger of Death deferrals remain in the creature audit.

Open questions recorded in the ledger include Forbiddance's missed-day reset for its 30-casting permanence sequence; Forcecage's cage/box wording in containment and Ethereal-plane clauses; Gate's portal placement when the named creature is not on another plane and planar rulers' domain boundaries; Geas's certain-death/direct-counteraction thresholds and 9th-level dismissal interaction; Flesh to Stone's broken-body outcome and lasting stone duration; and Giant Insect's mixed insect selection and discretionary alternative forms. Other uncertainties are preserved per occurrence. PHB XPHB reprint pointers were recorded but those versions were not compared.

ROADMAP.md now states that Step 4 Phase 1 is in progress through Batch 08 ordinal 80; the approved scope and phase requirements are unchanged. Phase 1 remains unapproved and Phase 2 has not started. The historical pre-Batch-07 552-versus-550 discrepancy remains documented without invented assignments.
## Batch 08 progress checkpoint - ordinals 81-100

The final 20 records in the preserved selection (PHB `spells-phb.json` `$.spell[156]` through `$.spell[175]`) are complete: Glibness, Globe of Invulnerability, Glyph of Warding, Goodberry, Grasping Vine, Grease, Greater Invisibility, Greater Restoration, Guardian of Faith, Guards and Wards, Guidance, Guiding Bolt, Gust of Wind, Hail of Thorns, Hallow, Hallucinatory Terrain, Harm, Haste, Heal, and Healing Word. Each source root field and full nested `entries` / `entriesHigherLevel` tree was reviewed. The batch JSON records 20 completed records and 95 source-backed mechanic occurrences (`SPM-909`-`SPM-1003`).

This tranche adds 240 pattern assignments. It reuses R01-R40 and the existing U26; no reusable pattern was added. U26 is generalized from Forbiddance's fixed 30-day sequence to repeated daily casting that makes a ward permanent after a source-defined fixed period; it now has two occurrences across Forbiddance and Guards and Wards. U29, Truth-detection magic reports a compelled signal, is added for Glibness (one occurrence / one spell) because existing roll-modifier and condition patterns do not represent magical truth-detection output being made to report a false state. The catalog has 43 reusable patterns, 29 unique exceptions, and N01 (73 catalog rows across seven families).

Batch 08 now has 100 completed records, 429 occurrences, and 1,038 assignments. Domain coverage is 270 of 969 complete and 699 unexamined. The 20 new records use PHB source records; any PHB reprint pointers remain source metadata and the corresponding XPHB records were not compared. Per-pattern tranche assignments and affected-spell counts are in the occurrence mapping and consolidation-count inventory.

### Creature-generation boundary

Glyph of Warding's stored-spell eligibility, trigger, target routing, near-intruder placement, and hostile attack clause are spell-native Step 4 mechanics. Creature statistics, traits, actions, and behavior of any creature produced by an arbitrary stored spell remain Step 5 dependencies; Glyph contains no fixed creature selection or stat block. Guardian of Faith's spectral manifestation, placement, hostile-proximity trigger, saving throw, radiant damage, and damage-cap disappearance are recorded as source-defined spell mechanics. It supplies no independent creature stat block or actions, so none are inferred or deferred as missing facts. These reviews are added to the creature-reference and deferral inventories.

### Assignment reconciliation limitation requiring repair

The prior checkpoint reported 2,043 assignments. The new tranche adds 240, so the expected cumulative total is 2,283. The current occurrence-level mapping file contains 1,733 recoverable assignments: all 695 assignments from Batch 07 and all 1,038 assignments from Batch 08. The prior 550 assignments from Batches 01-06 cannot be reconstructed from the remaining files: those batch JSON records and the occurrence ledger retain interim labels but not consolidated pattern IDs, and the prior crosswalk/mapping rows were overwritten during cumulative regeneration. The current CSV count and crosswalk therefore do not reconcile to the prior cumulative total: 174 interim labels currently have no consolidated ID mapping. They must not be treated as a complete cumulative assignment inventory. No substitute assignments have been invented. The historical 552-versus-550 discrepancy remains separate and unchanged. Record coverage, source evidence, and per-spell analyses are complete for this tranche; cumulative assignment completeness remains unresolved pending restoration of those legacy rows from a backup or reviewable source.

Open questions retained at occurrence level include the scope/interactions of Glibness truth-detection effects; Glyph of Warding custom-trigger adjudication and the arbitrary stored-spell dependency; Guards and Wards' one-year casting schedule edge cases; Hallow's optional DM-defined effect and target-filter semantics; and the spell-specific save, timing, spatial, and cross-effect ambiguities recorded in the ledger. Phase 1 remains unapproved; Phase 2 has not started.
## Targeted cumulative-mapping recovery audit - 2026-11-03

### Recovery sources checked

- `git log --all --follow` has no history for the occurrence-mapping or label-crosswalk paths; the report directory is untracked in the current repository. HEAD is `fbdc175` and the reflog contains only repository commits predating these Step 4 report artifacts.
- `git fsck --full --no-reflogs --unreachable` found five unreachable blobs (76, 10,684, 53,999, 21,826, and 17,026 bytes). Inspection identified Java/source-instruction/roadmap material, not the mapping or crosswalk.
- No matching mapping/crosswalk backup was found in this workspace, its temporary directory, or the other same-project checkout inspected. The Volume Shadow Copy query could not enumerate snapshots because the command still requires administrator privileges.
- Earlier Phase 1 reports preserve aggregate counts and pattern definitions, but not the missing per-occurrence assignment rows. Batch 01-06 JSON and the surviving occurrence ledger preserve source-specific mechanics and interim labels, not consolidated pattern IDs.

### Verified recovery and reconciliation

The current mapping was retained and checked against the batch JSON records that still contain consolidated IDs. Batch 07 contributes 695 assignment rows over 298 occurrences; Batch 08 contributes 1,038 rows over 429 occurrences. All 1,733 rows match their Batch 07-08 JSON occurrence/pattern assignments, have unique occurrence/pattern pairs, use catalog IDs, and resolve to source evidence. Rebuilt catalog counts sum to 1,733. The crosswalk has 852 interim labels: 678 have verified IDs from the surviving mapped batches and 174 remain unmapped. These are verified-subset totals, not complete historical cumulative totals.

The prior checkpoint was 2,043 assignments: 550 from the pre-Batch-07 crosswalk, 695 from Batch 07, and 798 from Batch 08 ordinals 1-80. Adding the verified 240 assignments for ordinals 81-100 gives the expected 2,283 if the prior 550 aggregate is accepted. The exact missing rows are the 550 pre-Batch-07 assignments; their pattern distribution and occurrence-level pairings are not present in recoverable artifacts. A separate earlier report claimed 552 for that same pre-Batch-07 set. That two-assignment historical discrepancy remains unresolved and is not added to either the verified mapping or the expected 2,283 total. Using 552 would imply 2,285, not 2,283.

The ledger contains 992 unique occurrence rows with IDs in the range SPM-001 through SPM-1003. Three absent IDs (SPM-135, SPM-147, SPM-237) have explicit removed-duplicate dispositions. Eight further sequence gaps (SPM-269 through SPM-274, SPM-557, and SPM-558) have no matching disposition or surviving occurrence record; their intended status is unknown. Existing IDs and Batch 07-08 mappings were not changed to fill these gaps.

### Candidate overlap and proposed next step

Eleven legacy interim labels also occur in mapped Batches 07-08. Applying their surviving label mappings would yield 66 candidate assignments across older rows. These are not restored as historical facts: the prior crosswalk is absent, and later assignments alone do not prove that each earlier occurrence had the same classification at the time. The other 174 legacy-only labels have no surviving consolidated IDs.

If restoration from an external backup is unavailable, a separate evidence-based reclassification should be proposed for review before execution. It should inspect each of the 265 pre-Batch-07 ledger rows, including the nine `AUDIT` rows, against its immutable source record and exact nested locator; use current catalog definitions; record provenance distinguishing recovered mappings from newly reviewed assignments; and independently account for the eight unexplained ID gaps. Shared-label matches should be treated only as hypotheses until each source occurrence is checked. The 550/552 totals should be comparison checkpoints, never targets for adding assignments.

Validation passed for the recoverable subset: 1,733 mapping rows exactly match Batch 07-08 JSON; all 727 mapped occurrences are represented; mapping pairs are unique; all catalog IDs and source evidence locators resolve; crosswalk IDs agree with the mapping; consolidation counts sum to the mapping; interim label counts sum to all 992 ledger rows; CSV/JSON files parse as UTF-8. Cumulative assignment completeness remains unresolved pending backup restoration or approval of the separate evidence-based review.
## Evidence-based legacy reclassification checkpoint - first 50 surviving occurrences

The first 50 surviving pre-Batch-07 ledger rows (`SPM-001`-`SPM-050`) were reviewed in ledger order against their original records and exact evidence locators. They cover 12 records from `spells-aag.json` (2), `spells-ai.json` (7), `spells-aitfr-avt.json` (1), and `spells-au.json` (2): Air Bubble, Create Spelljamming Helm, Distort Value, Fast Friends, Gift of Gab, Incite Greed, Jim's Glowing Coin, Jim's Magic Missile, Motivational Speech, Linked Glyphs, Aura of Evasion, and Battle Familiar.

The pass adds **123 source-reclassified assignment rows** across **49 of the 50 occurrences**, all tagged `RECLASSIFIED_FROM_SOURCE` in the assignment mapping and occurrence ledger. SPM-012 (Fast Friends' friendly service/activity compulsion) remains without a catalog assignment: R43 explicitly requires a mental link, while U27 is Geas-specific. The associated Charmed condition is separately mapped at SPM-011. The behavior facet and proposed need for a reusable compelled-service pattern are recorded as an open question; no pattern was forced. No catalog pattern was added.

### Pattern assignments in this pass

| Pattern | Assignments | Example occurrence IDs |
|---|---:|---|
| R01 | 14 | SPM-001, SPM-010, SPM-024, SPM-045 |
| R02 | 11 | SPM-001, SPM-019, SPM-028, SPM-049 |
| R03 | 7 | SPM-032, SPM-034, SPM-035, SPM-045 |
| R05 | 6 | SPM-011, SPM-013, SPM-019, SPM-043 |
| R06 | 2 | SPM-013, SPM-021 |
| R07 | 2 | SPM-008, SPM-033 |
| R08 | 3 | SPM-024, SPM-025, SPM-026 |
| R09 | 7 | SPM-013, SPM-023, SPM-025, SPM-028 |
| R10 | 3 | SPM-024, SPM-025, SPM-026 |
| R11 | 6 | SPM-002, SPM-011, SPM-019, SPM-032 |
| R13 | 1 | SPM-020 |
| R14 | 2 | SPM-028, SPM-031 |
| R15 | 2 | SPM-006, SPM-050 |
| R16 | 5 | SPM-007, SPM-014, SPM-017, SPM-032 |
| R17 | 4 | SPM-016, SPM-029, SPM-032, SPM-050 |
| R18 | 9 | SPM-002, SPM-006, SPM-007, SPM-014 |
| R19 | 7 | SPM-013, SPM-014, SPM-021, SPM-029 |
| R20 | 3 | SPM-004, SPM-018, SPM-040 |
| R21 | 1 | SPM-015 |
| R22 | 2 | SPM-009, SPM-031 |
| R23 | 2 | SPM-003, SPM-027 |
| R24 | 2 | SPM-027, SPM-039 |
| R25 | 4 | SPM-037, SPM-045, SPM-046, SPM-049 |
| R26 | 2 | SPM-047, SPM-049 |
| R27 | 3 | SPM-034, SPM-035, SPM-036 |
| R36 | 4 | SPM-022, SPM-032, SPM-037, SPM-048 |
| R37 | 1 | SPM-002 |
| U01 | 1 | SPM-017 |
| U02 | 1 | SPM-025 |
| U03 | 1 | SPM-026 |
| U04 | 3 | SPM-034, SPM-035, SPM-036 |
| U05 | 1 | SPM-038 |
| U06 | 1 | SPM-050 |

The specialized assignments U01-U06 reuse existing catalog definitions: cognitive memory replacement; critical-hit damage replacement; attack-roll cascade failure; paired glyph architecture (three Linked Glyphs occurrences); stored-spell concentration override; and existing-familiar stat-block conversion. Generic patterns capture independent eligibility, targeting, roll, damage, lifecycle, and spatial mechanics where the evidence supports them.

### Classification corrections and boundaries

- SPM-043 (Aura of Evasion) maps to R05 only for converting successful/failed save damage outcomes. R10 was removed because the aura does not itself apply a damage payload.
- SPM-034 no longer duplicates its trigger event as generic R17; the alarm branch is represented by U04/R27 plus its separate distance termination and alarm-signal effects.
- SPM-049 uses R02/R25/R26 for one-at-a-time choice and summoned-familiar replacement; the generic R19 assignment was removed because R26 already covers this summoned-entity lifecycle.
- SPM-050 describes eligibility, stat-block conversion, and the added attack permission, mapped to R01/R15/R17/U06. Its temporary-HP depletion and reversion mechanics are separately recorded at SPM-051, and spell-slot input scaling at SPM-052; both are outside this 50-occurrence pass and were left unchanged.
- Source review corrected SPM-037 and its Batch 01 JSON analysis to include the exact conditional placement: creatures or harmful objects/traps from the stored spell appear as close as possible to the effect glyph. The same occurrence ID, locator, dependencies, and Step 5 behavior boundary are preserved.

Battle Familiar's spell-native creation, eligible form choice, initiative/lifecycle rules, existing-familiar conversion, and added attack permission remain discoverable in Step 4. Creature stat blocks, Brute/Flyer/Stalker statistics, traits, actions, and creature-specific combat behavior remain deferred to Step 5. Linked Glyphs records its AitFR-AVT two-glyph alarm/stored-spell architecture, distinct distance limits, effect-glyph area origin, and conditional near-glyph placement. Its AitFR-FCD `otherSources` reference was not independently compared in this pass.

### Cumulative reconciliation after this pass

The mapping contains **1,856 assignments**: 1,733 verified Batch 07-08 rows plus 123 `RECLASSIFIED_FROM_SOURCE` rows. The 73-row consolidation count inventory sums to 1,856; the 852-label crosswalk has 131 labels without a mapped ID. The occurrence ledger remains at 992 rows and the interim occurrence counts sum to 992. There are 776 mapped occurrence IDs and 216 unmapped ledger rows: the one unresolved SPM-012 plus 215 legacy rows outside this pass. The 50-row scope has not forced the prior aggregate discrepancy: if the pre-Batch-07 total of 550 is used, 427 assignments remain against that aggregate; the separate 552 claim would leave 429 and remains unresolved. The earlier expected total 2,283 is still not reached, and is not used to generate assignments.

### Sequence-gap investigation

The three absent IDs SPM-135, SPM-147, and SPM-237 have removed-duplicate dispositions. The six IDs SPM-269-SPM-274 are between the nine `AUDIT` ledger rows (SPM-260-SPM-268) and the first Batch 07 occurrence (SPM-275); no surviving source occurrence, batch record, report locator, or disposition identifies them. SPM-557 and SPM-558 precede Nathair's Mischief outcome rows SPM-559-SPM-562. The source and Batch 07 analysis contain the parent table occurrences SPM-323/324 and four individual outcome rows, while historical report notes discuss a parent-table/outcome classification correction, but no artifact connects that correction to IDs 557/558. All eight gaps remain unexplained; none were created, assigned, or renumbered.

The occurrence mapping now carries `assignmentProvenance`; the occurrence ledger carries `classificationProvenance` and a classification note for unresolved facets. Batch 07-08 rows retain their assignments and are labeled `VERIFIED_FROM_BATCH_JSON`. Phase 1 remains unapproved and Phase 2 has not started.
## Evidence-based legacy reclassification checkpoint - SPM-051 through SPM-100

The next 50 surviving pre-Batch-07 ledger rows (SPM-051-SPM-100) were reviewed in ledger order against their source records and exact evidence locators. They cover 13 AU records: Battle Familiar, Catnap, Detonate, Disruptive Tune, Distorted Distance, Dueling Ground, Enervation, Entrancing Mirrors, Festering Blast, Fractured Awareness, Grave Ground, Hindsight, and Illusory Dragon. All 50 received at least one existing catalog assignment, with `RECLASSIFIED_FROM_SOURCE` provenance. No catalog definition was added or broadened.

### Pattern assignments in this pass

| Pattern | Assignments | Example occurrence IDs |
|---|---:|---|
| N01 | 1 | SPM-073 |
| R01 | 14 | SPM-053, SPM-057, SPM-058, SPM-060 |
| R02 | 8 | SPM-053, SPM-058, SPM-064, SPM-067 |
| R03 | 7 | SPM-058, SPM-061, SPM-063, SPM-068 |
| R04 | 3 | SPM-067, SPM-069, SPM-091 |
| R05 | 15 | SPM-057, SPM-058, SPM-061, SPM-062 |
| R06 | 4 | SPM-082, SPM-085, SPM-089, SPM-091 |
| R09 | 4 | SPM-059, SPM-062, SPM-088, SPM-092 |
| R10 | 11 | SPM-057, SPM-058, SPM-060, SPM-065 |
| R11 | 10 | SPM-053, SPM-062, SPM-071, SPM-080 |
| R12 | 3 | SPM-066, SPM-081, SPM-092 |
| R13 | 3 | SPM-065, SPM-070, SPM-071 |
| R14 | 4 | SPM-051, SPM-070, SPM-071, SPM-077 |
| R15 | 1 | SPM-051 |
| R16 | 3 | SPM-063, SPM-079, SPM-098 |
| R17 | 12 | SPM-054, SPM-066, SPM-067, SPM-068 |
| R18 | 12 | SPM-053, SPM-062, SPM-063, SPM-066 |
| R19 | 12 | SPM-051, SPM-054, SPM-055, SPM-067 |
| R20 | 1 | SPM-094 |
| R21 | 2 | SPM-056, SPM-072 |
| R22 | 3 | SPM-078, SPM-086, SPM-093 |
| R26 | 1 | SPM-052 |
| R28 | 2 | SPM-098, SPM-099 |
| R31 | 1 | SPM-077 |
| R36 | 2 | SPM-060, SPM-100 |
| R37 | 2 | SPM-060, SPM-090 |
| U06 | 1 | SPM-051 |
| U07 | 1 | SPM-071 |
| U08 | 1 | SPM-055 |
| U09 | 1 | SPM-095 |

This adds 145 assignments across the 50 occurrences. Existing exceptions are used where their definitions fit: U06 for Battle Familiar's temporary-HP layer on an existing familiar; U07 for Dueling Ground's prevention of instant death with stabilization/relocation; U08 for Catnap's completed-rest benefit and Long Rest reapplication lockout; U09 for Hindsight's bounded retrospective viewing and playback. SPM-073 maps to N01 because its brief crown-like rune flash has no stated game-state consequence.

### SPM-012 service compulsion review

This pass provides no second source example of a creature being compelled to perform friendly services or activities. Battle Familiar specifies ally status and initiative, while Catnap, Dueling Ground, and the remaining reviewed spells impose conditions, outcomes, or triggers rather than a requested-service obligation. This does not establish a reusable service-compulsion pattern. SPM-012 remains unassigned: R43's definition requires a mental link, and U27 remains specific to Geas's service/restraint rule and suicide-command termination. No pattern was forced or added.

### Source and boundary notes

Battle Familiar's SPM-051 temporary-HP award, per-target depletion ending, and form reversion map to R14/R19/R15 with U06. SPM-052's spell-slot level input maps to R26; the corresponding stat-block values and creature behavior remain Step 5 dependencies. Illusory Dragon is recorded as an illusion, not a summoned creature or embedded stat block: its manifestation and perceptual effects, damage and condition immunities, save outcomes, dropped objects, and fear remain spell-defined effects.

Classification keeps outcome families distinct: SPM-070's ordinary 0-HP stabilization/teleport maps to R14/R13; SPM-071's no-damage instant-death interception additionally maps to U07. SPM-077 maps the damage-triggered healing transfer to R31/R14. SPM-060 separately represents damage to eligible objects, object interaction, and flammable-object ignition. The source ambiguities in SPM-062, SPM-067, SPM-077, and SPM-081 remain in the occurrence ledger.

### Cumulative reconciliation

The mapping now contains **2,001 assignments**: 1,733 verified Batch 07-08 assignments and 268 `RECLASSIFIED_FROM_SOURCE` assignments across the first 100 surviving pre-Batch-07 occurrences. The 73-row catalog-count inventory sums to 2,001; the 852-label crosswalk has 94 labels without a mapped ID. The interim label counts still sum to all 992 ledger rows. There are 826 mapped occurrence IDs and 166 unmapped ledger rows: SPM-012 plus 165 pre-Batch-07 rows outside the first 100. The pre-Batch-07 aggregate gap is 282 if the historical 550 count is used, or 284 against the separate 552 claim. Neither total is forced. The eight unexplained occurrence-ID gaps remain unchanged and unresolved.

Phase 1 remains unapproved; Phase 2 has not started.
## Evidence-based legacy reclassification checkpoint - SPM-101 through SPM-152 surviving rows

The next 50 surviving pre-Batch-07 occurrence rows after SPM-100 were reviewed in ledger order. Their IDs span SPM-101-SPM-152, with the already documented gaps SPM-135 and SPM-147 excluded. They cover 16 AU source records (`spells-au.json` `$.spell[13]`-`$.spell[28]`): Illusory Dragon, Inflict Doubt, Invulnerability, Iron Body, Lightning Ring, Moment of Prescience, Mordenkainen's Lucubration, Negative Energy Flood, Power Word Pain, Reweave Fate, Spirit Lantern, Summon Dinosaur, Summon Plant, Transfix, Uncertain Footing, and Vision of Elapsing Eons. Every selected row received source-backed catalog assignment(s) with `RECLASSIFIED_FROM_SOURCE` provenance. Source JSON roots and each ledger evidence locator were inspected; assignment rows preserve the ledger locator, evidence basis, dependencies, and ambiguity.

### New pattern and classification decisions

One reusable pattern was added, R44, under F3 Effects and state changes: **Conditional spell-native creature creation**. SPM-122 (Negative Energy Flood, `$.spell[20].entries[0]`) is the evidence: a Humanoid killed by the spell rises as a Zombie at the start of the caster's next turn. R44 captures the conditional creation and identity; R26 separately captures the 24-hour verbal-command period and the change to behavior after that command window. This is creature creation, not a summoned-entity manifestation. The Zombie's referenced XMM stat block, traits, Slam action, statistics, and autonomous behavior after 24 hours remain explicitly deferred to Step 5; the creature-reference and deferral inventories already preserve the exact nested monster locators and are retained.

R29 represents spell-slot recovery, with R24 for the higher-level slot thresholds that increase the maximum recoverable slot level (SPM-118/119). Summon Dinosaur and Summon Plant keep appearance, form choice, spell-native command/initiative/lifecycle, and slot-level input in R25/R26; their referenced stat blocks, variant traits/actions, and spell-level-dependent creature statistics remain Step 5 deferrals. Other assignments reuse current catalog semantics; no other new pattern or exception was needed.

SPM-150 and SPM-151 cite the same Uncertain Footing source entry. Their classification facets are separated to avoid counting the same effect twice: SPM-150 carries the repeated-save schedule and target-specific termination (R06/R19), while SPM-151 carries the speed and Dash restrictions (R13). Both occurrence IDs and their full source evidence remain in the ledger. SPM-114 maps only the save, damage, and Deafened outcome; its emanation geometry and spatial triggers are represented once at SPM-113.

### Assignments in this pass

| Pattern | Assignments |
|---|---:|
| R01 | 7 |
| R02 | 1 |
| R03 | 3 |
| R04 | 4 |
| R05 | 7 |
| R06 | 5 |
| R07 | 1 |
| R09 | 6 |
| R10 | 7 |
| R11 | 7 |
| R12 | 1 |
| R13 | 3 |
| R14 | 2 |
| R15 | 1 |
| R16 | 2 |
| R17 | 7 |
| R18 | 1 |
| R19 | 6 |
| R20 | 2 |
| R22 | 2 |
| R24 | 1 |
| R25 | 2 |
| R26 | 5 |
| R28 | 2 |
| R29 | 2 |
| R30 | 2 |
| R37 | 1 |
| R38 | 1 |
| R44 | 1 |
| **Total** | **92** |

### Cumulative reconciliation

The cumulative mapping contains **2,093 assignments**: **1,733** `VERIFIED_FROM_BATCH_JSON` assignments for Batches 07-08 and **360** `RECLASSIFIED_FROM_SOURCE` assignments across the first 150 surviving pre-Batch-07 rows. The 74 catalog-count rows sum to 2,093 assignments. There are 876 mapped occurrence IDs among 992 surviving ledger rows, leaving 116 unmapped rows: SPM-012 and 115 legacy rows not yet reviewed. SPM-012 remains explicitly unresolved; this pass provides no new evidence about service compulsion. Current spell-record coverage remains 270 of 969 analyzed and 699 unexamined.

The historical 550-versus-552 pre-Batch-07 assignment discrepancy and eight unexplained occurrence-ID gaps remain unresolved. No historical assignment was reconstructed from aggregate totals, and no occurrence ID was created or renumbered. Phase 1 remains unapproved; Phase 2 has not started.

## Evidence-based legacy reclassification checkpoint - SPM-153 through SPM-206 ledger slice

The next 50 unreviewed pre-Batch-07 rows immediately following SPM-152 in ledger order were checked against their source records and exact evidence locators. The reviewed IDs are SPM-153, SPM-155-SPM-156, SPM-158-SPM-160, SPM-162-SPM-164, and SPM-166-SPM-206. Existing ID gaps and rows located elsewhere in the ledger were not filled or reordered. The 50 rows cover 18 spell records: five AU, three BMT, one EFA, and nine EGW records. Every selected root, nested entry, and higher-level passage was inspected. All selected occurrences received source-backed assignments with `RECLASSIFIED_FROM_SOURCE` provenance.

### New exception and source correction

Added U30, **Compelled reaction attack with fallback**, from Antagonize SPM-169 (`spells-bmt.json` `$.spell[0].entries[0]`). A failed Wisdom save requires the target to use its reaction immediately to make a melee attack against another creature chosen by the caster; if the attack cannot be made, the target has disadvantage on its next attack roll before the caster's next turn. R17 records reaction timing and R09 the fallback modifier; U30 captures the forced-action/fallback architecture. R43 is not assigned because the source states no mental link or ongoing command. U30 is a unique exception pending evidence of another spell with the same bounded behavior.

Source review corrected SPM-179 (Dark Star): the source says nonmagical light cannot illuminate the area, not that nonmagical light is extinguished. The revised occurrence text and note retain this distinction. Deafened is separately recorded under SPM-268, so SPM-179 maps the area field, persistence, and spellcasting restriction without duplicating the condition. Source review also corrected SPM-187 and SPM-188 (Gravity Fissure) and SPM-191 (Gravity Sinkhole): each uses a Constitution save per the source prose and structured savingThrow field; SPM-188 also targets creatures within 10 feet of but outside the line. Corrected summaries are preserved in the ledger and assignment mapping.

### Creature boundary

Spirit of Death references Reaper Spirit at `bestiary-bmt.json $.monster[33]`; Homunculus Servant references its stat block at `bestiary-efa.json $.monster[10]`. Their spell-native manifestation, replacement (where stated), form/appearance choices, initiative, commands, default Dodge behavior, termination, and slot-level input stay in Step 4. Creature statistics, traits, actions, and creature-specific behavior, including Homunculus Servant's Channel Magic feature, remain Step 5 deferrals. Existing creature-reference and deferral inventories already enumerate nested source locators and are retained. Dark Star, Ravenous Void, and other non-summoning fields in this slice are mapped to existing environmental, object, damage, status, timing, and lifecycle patterns.

### Assignments in this pass

| Pattern | Assignments |
|---|---:|
| R01 | 8 |
| R02 | 4 |
| R03 | 11 |
| R04 | 3 |
| R05 | 11 |
| R06 | 1 |
| R07 | 2 |
| R09 | 4 |
| R10 | 10 |
| R11 | 4 |
| R12 | 1 |
| R13 | 8 |
| R14 | 1 |
| R17 | 7 |
| R18 | 8 |
| R19 | 2 |
| R21 | 1 |
| R22 | 8 |
| R24 | 1 |
| R25 | 2 |
| R26 | 5 |
| R28 | 1 |
| R30 | 1 |
| R35 | 1 |
| R36 | 5 |
| R37 | 3 |
| R38 | 2 |
| R39 | 1 |
| U13 | 1 |
| U30 | 1 |
| **Total** | **118** |

### Cumulative reconciliation

The cumulative mapping contains **2,211 assignments**: 1,733 `VERIFIED_FROM_BATCH_JSON` assignments and 478 `RECLASSIFIED_FROM_SOURCE` assignments across the first 200 surviving legacy rows reviewed in sequence. The 75 catalog-count rows sum to 2,211. There are 926 mapped occurrence IDs among 992 ledger rows, leaving 66 unmapped rows: SPM-012 and 65 other legacy rows not yet reviewed. SPM-012 remains explicitly unassigned; this slice does not supply evidence for service compulsion. Current spell-record coverage remains 270 of 969 analyzed and 699 unexamined.

The historical 550-versus-552 assignment discrepancy and eight unexplained ID gaps remain unresolved and were not used to create assignments. U30's unique-exception scope can be revisited only if additional source evidence demonstrates the same bounded forced-action mechanic. Phase 1 remains unapproved; Phase 2 has not started.

## Final legacy reclassification checkpoint - all surviving pre-Batch-07 rows

The remaining 66 previously unmapped occurrences were reviewed against the original source records and exact evidence locators: SPM-012; SPM-154, SPM-157, SPM-161, and SPM-165; SPM-207-SPM-236; SPM-238-SPM-259; and AUDIT rows SPM-260-SPM-268. SPM-237 is not a surviving occurrence and remains documented as a removed duplicate of SPM-235. All 66 received source-based mappings with `RECLASSIFIED_FROM_SOURCE` provenance. Their original IDs, text, locators, dependencies, and ambiguity fields remain intact, apart from the documented SPM-217 label correction and the classification notes for SPM-012, SPM-217, and SPM-256.

### Classification changes

Added R45, **Compelled service or task obligation**, for SPM-012 (Fast Friends). Its source requires a charmed target to undertake requested services or activities as a friendly creature would, and lets the caster give a new task after completion or end the current task. This service obligation is distinct from R43's mental-link command and U27's Geas-specific architecture. Geas at SPM-898 provides comparative source evidence, but its verified Batch 08 U27 assignment was preserved unchanged. SPM-012 is therefore classified; no occurrence remains unmapped.

Added U31, **Temporal shunt with origin return and memory loss**, for SPM-217. Temporal Shunt's source-gated disappearance makes an attack miss or a spell fail, returns the target at the start of its next turn to its origin or nearest unoccupied space, and removes the target's memory of the effect. This combination has no matching reusable pattern. R05 captures its Wisdom save; the interim label's reference to damage was corrected because the source states no damage. R14's definition was clarified to include source-defined prevention of HP recovery, supporting Spirit Lantern SPM-256 and Circle of Death SPM-259 without adding another pattern.

The other 151 new assignments across these rows use existing patterns. The cumulative catalog now has 45 reusable patterns, 31 unique exceptions, and N01, across seven mechanical families. R45 and U31 are the only new catalog entries in this completion pass. The pattern-count CSV was rebuilt from occurrence-level assignments.

### Final reconciliation and limits

All **992 surviving occurrence rows** have at least one classification mapping: **2,364 assignments** across **77 catalog entries**. This includes 1,733 unchanged `VERIFIED_FROM_BATCH_JSON` assignments and 631 `RECLASSIFIED_FROM_SOURCE` assignments. The 77 pattern-count rows sum to 2,364; all 852 interim-label crosswalk rows match the mapping. No duplicate occurrence-pattern assignments, unknown pattern IDs, duplicate ledger IDs, or unmapped surviving rows remain. N01 is a non-mechanical source cue, not a mechanical behavior. The occurrence ledger retains 187 source-record ambiguity annotations; these are documented interpretation questions, not unmapped dispositions.

Three removed duplicate IDs remain outside the 992 surviving rows and retain explicit dispositions: SPM-135 represented by SPM-132, SPM-147 represented by SPM-142 and SPM-143, and SPM-237 represented by SPM-235. Eight sequence gaps remain unexplained: SPM-269-SPM-274 and SPM-557-SPM-558. Git history, reflog, unreachable objects, source/batch inventories, and report artifacts were searched; the available objects repeat gap summaries but contain no source-backed occurrence rows or exact locators. No IDs or assignments were invented, restored, or renumbered.

The historical pre-Batch-07 aggregate totals of 550 and 552 remain conflicting historical claims. The current evidence-based source reclassification contributes 631 assignments; this result is not forced to either historic total and does not establish which earlier aggregate was correct. Verified Batch 07-08 assignments were preserved exactly. Current source-record analysis coverage remains 270 of 969 spells; this recovery classified existing occurrences and did not analyze additional spells. Spell-native summoning and creation rules remain in Step 4. Creature stat blocks, traits, actions, statistics, and creature-specific behavior remain Step 5 deferrals, as detailed in the creature-reference inventory. Phase 1 remains unapproved and Phase 2 has not started.

Validation: all 992 ledger records and evidence locators resolve against the 13 original spell source files; occurrence and assignment IDs are unique; assignment provenance and catalog references are valid; pattern counts and crosswalk reconcile exactly; CSV inventories parse; and no Phase 1 source datasets, schemas, DTOs, APIs, or runtime files were changed.

## Batch 09 - PHB spells $.spell[176] through $.spell[275]

The fixed Batch 09 selection contains 100 consecutive PHB records in source order, from Heat Metal at `$.spell[176]` through Regenerate at `$.spell[275]`. Each spell's structured root fields, full nested `entries` tree, tables, branches, and higher-level text were reviewed. The batch adds 281 distinct source-backed occurrences and 785 pattern assignments. Each occurrence retains its stable ID and exact evidence locator in the occurrence ledger and batch JSON.

### Pattern assignments in Batch 09

| Pattern | Catalog entry | Assignments | Affected spells |
|---|---|---:|---:|
| R01 | Target eligibility and selection | 67 | 64 |
| R02 | Target cardinality and per-target choice | 28 | 28 |
| R03 | Area geometry origin and placement | 27 | 23 |
| R04 | Spatial event trigger and frequency | 13 | 12 |
| R05 | Saving throw gate and outcome | 48 | 35 |
| R06 | Repeated saving throw schedule | 7 | 7 |
| R07 | Ability or skill check against DC | 8 | 8 |
| R08 | Attack rolls and projectile sequences | 10 | 10 |
| R09 | Roll modifiers and resolution exceptions | 15 | 14 |
| R10 | Damage application | 32 | 27 |
| R11 | Condition or status application, prevention and removal | 41 | 32 |
| R12 | Numeric modifier or benefit | 16 | 16 |
| R13 | Movement restriction or displacement | 39 | 27 |
| R14 | Hit point temporary hit point and recovery change | 10 | 10 |
| R15 | Entity transformation | 12 | 9 |
| R16 | Illusion and perceptual effect | 34 | 18 |
| R17 | Action economy and event timing | 53 | 47 |
| R18 | Duration concentration and persistence | 67 | 58 |
| R19 | Termination per-target lifecycle and reapplication | 65 | 51 |
| R20 | Material cost and consumption | 20 | 19 |
| R21 | Upcast target-count scaling | 5 | 5 |
| R22 | Upcast effect-magnitude scaling | 20 | 20 |
| R23 | Upcast created-quantity scaling | 1 | 1 |
| R25 | Summon manifestation and eligibility | 5 | 4 |
| R26 | Summoned entity control choice and lifecycle | 8 | 4 |
| R27 | Triggered or proxy-mediated spell delivery and target routing | 4 | 3 |
| R28 | Damage reduction, resistance and immunity | 5 | 5 |
| R32 | Table-driven conditional outcome | 5 | 2 |
| R34 | Character-level effect scaling | 3 | 3 |
| R36 | Object state and interaction | 28 | 20 |
| R37 | Environmental field and hazard alteration | 29 | 22 |
| R38 | Spellcasting capability restriction | 3 | 3 |
| R39 | Magical effect suppression | 9 | 7 |
| R41 | Creation and removal of nonliving matter | 3 | 3 |
| R42 | Presence, location, and property detection | 6 | 4 |
| R45 | Compelled service or task obligation | 3 | 2 |
| R46 | Spell-mediated communication channel | 4 | 2 |
| R47 | Barrier passage and interaction restrictions | 15 | 6 |
| U05 | Concentration duration override | 1 | 1 |
| U13 | Hit-point-threshold instant death | 1 | 1 |
| U26 | Repeated daily casting creates permanent ward | 1 | 1 |
| U32 | Legendary lore divination | 1 | 1 |
| U33 | Delayed cumulative chance of extradimensional chest loss | 1 | 1 |
| U34 | Soul transfer through a receptacle and host possession | 4 | 1 |
| U35 | Delayed episodic memory alteration | 3 | 1 |
| U36 | Negotiated planar aid and payment | 1 | 1 |
| U37 | Stored freezing sphere with optional delayed release | 1 | 1 |
| U38 | Trackless concealment with magical tracking exception | 1 | 1 |
| U39 | Summoned ally receives a full experience share | 1 | 1 |
| U40 | Raise Dead body-integrity prerequisite | 1 | 1 |

### Catalog changes

The catalog now has 47 reusable patterns (R01-R47), 40 unique exceptions (U01-U40), and N01, totaling 88 entries in seven mechanical families. R46 captures spell-mediated communication channels with source-specific topology, modality, direction, distance, planar and barrier limits. R47 captures selective passage and interaction restrictions imposed by a magical boundary. New bounded exceptions U32-U40 cover legendary-lore divination, the cumulative extradimensional-chest loss chance, soul transfer and host possession, delayed episodic memory alteration, negotiated planar aid/payment, stored freezing sphere release, trackless concealment with a magical-tracking exception, full experience share for a planar ally, and Raise Dead's body-integrity prerequisite. Existing patterns were reused where semantics fit; no effect is assigned solely because a source keyword resembles a catalog label.

### Summoning and creature boundary

Spell-native effects remain in Step 4. For Mordenkainen's Faithful Hound, the spell itself defines its attack, senses, trigger, and duration; no external fixed stat block was inferred. Phantom Steed's spell-defined mount properties, travel, tack, rider, and exit remain Step 4. Its referenced Riding Horse statistics and creature actions are deferred to Step 5. The PHB and XMM Riding Horse source versions differ in AC, Dexterity, and Hooves damage; these variants are retained as source differences, not normalized here. Magnificent Mansion's created servants, Planar Ally's selected ally, Planar Binding's existing target, Magic Jar's host, and Polymorph's selected Beast were reviewed at the spell level. Creature-specific statistics and abilities remain Step 5 dependencies. Planar Ally does not identify a fixed creature record, so entity selection remains unresolved. Maze's named Minotaur/Goristro escape references likewise depend on monster identity data while its spell-native termination rule remains in Step 4.

### Cumulative reconciliation and limits

Batch 09 contributes 281 occurrences and 785 assignments. Cumulative discovery now covers 370 of 969 spell records; 599 remain unexamined. The ledger contains 1,273 surviving occurrences and the mapping contains 3,149 assignments. The mapping provenance totals 2,518 `VERIFIED_FROM_BATCH_JSON` assignments and 631 `RECLASSIFIED_FROM_SOURCE` assignments. The existing 992 recovered occurrences and their 2,364 assignments were preserved before appending this batch. The crosswalk and pattern-count inventory were rebuilt from the cumulative mapping.

The historical pre-Batch-07 totals of 550 versus 552 assignments and the eight unexplained occurrence-ID gaps remain unresolved; neither was used to create an assignment or occurrence. Batch 09 is discovery only. Phase 1 remains unapproved, and Phase 2 has not started. No source data, schemas, canonical datasets, DTOs, APIs, or runtime behavior were modified.
## Batch 10 - source-order ordinals 1-100

The fixed selection contains 100 records in deterministic source/record order: 85 PHB spells (`spells-phb.json` `$.spell[276]` through `$.spell[360]`), two SatO spells (`$.spell[0]` through `$.spell[1]`), five SCC spells (`$.spell[0]` through `$.spell[4]`), and eight TCE spells (`$.spell[0]` through `$.spell[7]`). Every selected spell's structured root fields, complete nested `entries` and `entriesHigherLevel` trees, lists, tables, branches, and spell-native mechanics were reviewed. The batch JSON preserves all structured root properties separately from source prose; the occurrence ledger records 306 distinct mechanics with exact locators and 790 pattern assignments. Every costed or consumed material component has a separate R20 occurrence at its structured `components.m` locator.

### Batch pattern reconciliation

| Pattern | Catalog entry | Assignments | Affected spells |
|---|---|---:|---:|
| R01 | Target eligibility and selection | 63 | 55 |
| R02 | Target cardinality and per-target choice | 22 | 19 |
| R03 | Area geometry origin and placement | 36 | 34 |
| R04 | Spatial event trigger and frequency | 21 | 18 |
| R05 | Saving throw gate and outcome | 46 | 34 |
| R06 | Repeated saving throw schedule | 5 | 5 |
| R07 | Ability or skill check against DC | 10 | 9 |
| R08 | Attack rolls and projectile sequences | 11 | 10 |
| R09 | Roll modifiers and resolution exceptions | 22 | 20 |
| R10 | Damage application | 46 | 37 |
| R11 | Condition or status application, prevention and removal | 31 | 23 |
| R12 | Numeric modifier or benefit | 15 | 15 |
| R13 | Movement restriction or displacement | 44 | 35 |
| R14 | Hit point temporary hit point and recovery change | 12 | 11 |
| R15 | Entity transformation | 17 | 8 |
| R16 | Illusion and perceptual effect | 20 | 15 |
| R17 | Action economy and event timing | 68 | 45 |
| R18 | Duration concentration and persistence | 30 | 28 |
| R19 | Termination per-target lifecycle and reapplication | 55 | 43 |
| R20 | Material cost and consumption | 17 | 17 |
| R21 | Upcast target-count scaling | 1 | 1 |
| R22 | Upcast effect-magnitude scaling | 15 | 15 |
| R23 | Upcast created-quantity scaling | 1 | 1 |
| R24 | Upcast resource or capacity scaling | 2 | 1 |
| R25 | Summon manifestation and eligibility | 5 | 5 |
| R26 | Summoned entity control choice and lifecycle | 8 | 4 |
| R27 | Triggered or proxy-mediated spell delivery and target routing | 6 | 5 |
| R28 | Damage reduction, resistance and immunity | 9 | 8 |
| R31 | Linked effect transfer | 3 | 2 |
| R32 | Table-driven conditional outcome | 9 | 4 |
| R34 | Character-level effect scaling | 8 | 8 |
| R36 | Object state and interaction | 32 | 24 |
| R37 | Environmental field and hazard alteration | 23 | 20 |
| R38 | Spellcasting capability restriction | 5 | 5 |
| R39 | Magical effect suppression | 7 | 7 |
| R40 | Damage vulnerability | 1 | 1 |
| R41 | Creation and removal of nonliving matter | 4 | 4 |
| R42 | Presence, location, and property detection | 9 | 8 |
| R46 | Spell-mediated communication channel | 10 | 7 |
| R47 | Barrier passage and interaction restrictions | 14 | 11 |
| R48 | Body-part restoration and integrity in revival | 4 | 3 |
| R49 | Repeated casting produces permanent effect | 1 | 1 |
| U11 | Barrier-independent planar rift | 1 | 1 |
| U42 | Simulacrum fixed progression limits and laboratory repair | 2 | 1 |
| U43 | HP-budget priority selection | 1 | 1 |
| U44 | Delayed one-action spell resolution under slowed time | 1 | 1 |
| U45 | Fixed round-indexed storm effect sequence | 1 | 1 |
| U46 | Corpse interrogation through bounded animating spirit | 2 | 1 |
| U47 | Discretionary beast favor after communication | 1 | 1 |
| U48 | Reasonable course-of-activity magical suggestion | 1 | 1 |
| U49 | Personal turns during global time stop | 2 | 1 |
| U50 | Moving wall with round-by-round height and damage decay | 1 | 1 |
| U51 | Temporary acquisition of a missing skill proficiency | 1 | 1 |
| U52 | Spell duplication without copied requirements | 1 | 1 |
| U53 | Open-ended wish with adjudicated partial or adverse result | 1 | 1 |
| U54 | Wish casting stress and lasting ability risk | 3 | 1 |
| U55 | Six-hour dream-mediated travel between worlds | 3 | 1 |

### Catalog changes

The catalog adds two reusable patterns and fourteen bounded exceptions. It now has 49 reusable patterns (R01-R49), 54 unique exceptions (U01-U55, with earlier IDs retained), and N01, for 104 entries across seven families.

- R48 records source-defined body-part outcomes on revival: restoration, non-restoration, or survival-critical eligibility. It is supported by Resurrection, Revivify, and True Resurrection (4 occurrences across 3 spells); the earlier U40 assignment remains preserved.
- R49 records repeated same-location daily casting that makes an effect permanent. It is currently assigned to Teleportation Circle (1 occurrence/1 spell); the two earlier U26 ward classifications remain unchanged.
- U42 Simulacrum's no-progression/no-slot-recovery rule and alchemical repair (2/1).
- U43 Sleep's rolled HP-budget allocation in ascending current-HP order (1/1).
- U44 Slow's die-gated delay and later action completion of a one-action spell (1/1).
- U45 Storm of Vengeance's fixed round-indexed storm sequence (1/1).
- U46 Speak with Dead's bounded corpse interrogation, knowledge, truth, and soul limits (2/1).
- U47 Speak with Animals' discretionary small favor, without compulsion (1/1).
- U48 Suggestion's reasonable activity command, conditional activity, and harm/completion limits (1/1).
- U49 Time Stop's random consecutive caster turns and termination boundaries (2/1).
- U50 Tsunami's moving wall with round-by-round height and damage decay (1/1).
- U51 Borrowed Knowledge's temporary acquisition of a missing skill proficiency (1/1).
- U52 Wish's spell duplication without copied requirements (1/1).
- U53 Wish's open-ended adjudicated outcome, including failure or adverse consequence (1/1).
- U54 Wish's unavoidable casting stress, ability reduction/recovery, and permanent lockout chance (3/1).
- U55 Dream of the Blue Veil's duration-gated travel between worlds and source-dependent destination (3/1).

Batch-local and cumulative occurrence-level counts are in `spell-pattern-consolidation-counts.csv`; occurrence-to-pattern assignments are in `spell-pattern-occurrence-mapping.csv`.

### Source-version differences

Blade of Disaster has a TCE/FRHoF version difference. TCE (`spells-tce.json` `$.spell[0]`) deals 4d12 force and adds 8d12 on a critical hit (12d12 total), and moves the blade up to 30 feet on later turns. FRHoF (`spells-frhof.json` `$.spell[2]`) deals 10d6 on a hit, states no additional critical damage, and permits movement up to 60 feet. The separate existing FRHoF occurrences and IDs were retained; this batch records the TCE form and U11 barrier interaction.

Wither and Bloom also varies by source. SCC (`spells-scc.json` `$.spell[4]`) deals 2d6 necrotic damage; the AU reprint (`spells-au.json` `$.spell[31]`) deals 3d6. AU higher-level text explicitly adds the spellcasting modifier only once when multiple Hit Dice are rolled, while SCC higher-level text omits that sentence. The source-specific wording and unresolved modifier scope are recorded. PHB reprint pointers to XPHB and TCE's SCAG other-source citations remain references; those alternate records were not added to this fixed selection or assumed mechanically identical.

### Creature generation, transformation, and Step 5 dependencies

Simulacrum and Unseen Servant create spell-defined entities. Shapechange and True Polymorph transform or create forms selected from creature data. Spirit Guardians and Spirit Shroud name manifested spirits but supply no independent stat blocks or actions; their sourced appearance and all effects remain spell-native. Their exact source locators, Step 4 mechanics, Step 5 statistic/behavior scope, and unresolved entity identities are in the creature-reference and deferral inventories.

For Simulacrum, the selected source creature's statistics, traits, attacks, and abilities remain Step 5 inputs; half HP, construct type, no equipment, spoken command, initiative, inability to advance/regain slots, repair price, and destruction/recast behavior are documented as spell-native rules. Shapechange's form statistics are deferred while eligibility, retained caster values, HP transfer, form capability, equipment, and remorph rules remain Step 4. True Polymorph's selected creature block is deferred while both transformation directions and its object-to-creature command/control change are retained. Unseen Servant's explicit AC 10, 1 HP, Strength 2, Medium size, and inability to attack are recorded as creature-domain data for Step 5 review; its manifestation, tasks, command timing, and termination stay in Step 4. No external creature record was invented for selected forms or created spirits.

### Cumulative coverage, open questions, and limits

Batch 10 brings spell-record coverage to 470 of 969; 499 records remain unexamined. The cumulative ledger contains 1,579 occurrences and the mapping contains 3,939 assignments. The 1,273 prior occurrences and 3,149 assignments remain in place, including the verified legacy reclassification and Batch 07-09 provenance. The historical 550-versus-552 assignment claim and eight unexplained occurrence-ID gaps remain unresolved and were not used to infer records or assignments.

Open review points include Reincarnate's source table encoding for its final d100 band (`min: 97`, `max: 0`, `pad: true`), the SCC/AU Wither and Bloom differences above, the reuse boundary between new R48 and existing U40, and whether R49 should later consolidate prior U26 daily-casting examples. Wish's undefined requests remain intentionally DM-adjudicated. Creature forms without fixed IDs remain unresolved until a form or target is selected. These are discovery notes, not Phase 2 schema decisions.

The count and crosswalk artifacts reconcile to the mapping; new evidence locators were checked against immutable spell source records; occurrence IDs are unique; all occurrences have known catalog assignments; and the new batch provenance is `VERIFIED_FROM_BATCH_JSON`. CSV/JSON parsing and UTF-8 integrity checks are recorded for this batch. Phase 1 remains in progress and unapproved. Phase 2 has not started. No source datasets, canonical datasets, schemas, DTOs, APIs, or runtime files were changed.
## Batch 11 - source-order ordinals 1-100

The fixed selection contains 13 TCE records (spells-tce.json $.spell[8] through $.spell[20]) followed by 87 XGE records (spells-xge.json $.spell[0] through $.spell[86]). All 100 structured roots and complete nested entries/entriesHigherLevel trees, including tables, choices, and conditional branches, were reviewed. The batch JSON retains each selected root field and the occurrence ledger links source-backed effect clusters to the complete entry subtree. Batch 11 adds 124 occurrences (100 entry-mechanics clusters plus 24 separately recorded material-component facts) and 681 assignments. New occurrence IDs are SPM-1591 through SPM-1714. All new assignments use VERIFIED_FROM_BATCH_JSON provenance.

### Batch assignment reconciliation

| Pattern | Catalog entry | Assignments | Affected spells |
|---|---|---:|---:|
| N01 | Conditional narrative signifier | 1 | 1 |
| R01 | Target eligibility and selection | 47 | 47 |
| R02 | Target cardinality and per-target choice | 17 | 17 |
| R03 | Area geometry origin and placement | 32 | 32 |
| R04 | Spatial event trigger and frequency | 17 | 17 |
| R05 | Saving throw gate and outcome | 57 | 57 |
| R06 | Repeated saving throw schedule | 6 | 6 |
| R07 | Ability or skill check against DC | 8 | 8 |
| R08 | Attack rolls and projectile sequences | 12 | 12 |
| R09 | Roll modifiers and resolution exceptions | 20 | 20 |
| R10 | Damage application | 55 | 55 |
| R11 | Condition or status application, prevention and removal | 28 | 28 |
| R12 | Numeric modifier or benefit | 17 | 17 |
| R13 | Movement restriction or displacement | 24 | 24 |
| R14 | Hit point temporary hit point and recovery change | 12 | 12 |
| R15 | Entity transformation | 12 | 12 |
| R16 | Illusion and perceptual effect | 7 | 7 |
| R17 | Action economy and event timing | 45 | 45 |
| R18 | Duration concentration and persistence | 22 | 22 |
| R19 | Termination per-target lifecycle and reapplication | 51 | 51 |
| R20 | Material cost and consumption | 24 | 24 |
| R21 | Upcast target-count scaling | 7 | 7 |
| R22 | Upcast effect-magnitude scaling | 20 | 20 |
| R23 | Upcast created-quantity scaling | 8 | 8 |
| R25 | Summon manifestation and eligibility | 19 | 19 |
| R26 | Summoned entity control choice and lifecycle | 18 | 18 |
| R27 | Triggered or proxy-mediated spell delivery and target routing | 1 | 1 |
| R28 | Damage reduction, resistance and immunity | 14 | 14 |
| R30 | Bounded resource accumulation and expenditure | 4 | 4 |
| R31 | Linked effect transfer | 1 | 1 |
| R32 | Table-driven conditional outcome | 3 | 3 |
| R34 | Character-level effect scaling | 6 | 6 |
| R35 | Zero-HP annihilation | 2 | 2 |
| R36 | Object state and interaction | 13 | 13 |
| R37 | Environmental field and hazard alteration | 29 | 29 |
| R38 | Spellcasting capability restriction | 4 | 4 |
| R39 | Magical effect suppression | 2 | 2 |
| R41 | Creation and removal of nonliving matter | 5 | 5 |
| R42 | Presence, location, and property detection | 3 | 3 |
| R44 | Conditional spell-native creature creation | 1 | 1 |
| R46 | Spell-mediated communication channel | 2 | 2 |
| R49 | Repeated casting produces permanent effect | 3 | 3 |
| U56 | Captured humanoid soul as a six-use multi-purpose resource | 1 | 1 |
| U57 | Homunculus life-force sharing and creator-bound death | 1 | 1 |

The mapping was regenerated from the occurrence ledger and the cumulative pattern counts and crosswalk from those mappings. Batch 11 adds no reusable pattern. It adds unique exceptions U56 and U57. Catalog totals are 49 reusable patterns, 56 unique exceptions (U01-U40 and U42-U57), and N01: 106 entries in seven families. U41 is left unassigned pending evidence.

### Summoning, creation, transformation, and Step 5 boundary

The nine TCE Summon spells use the same source structure: a 90-foot visible unoccupied-space manifestation, a spell-defined choice that controls creature stat-block traits or attacks, disappearance at 0 HP or spell end, allied initiative immediately after the caster, verbal command without an action, and default Dodge/avoid-danger behavior. Higher-level text substitutes slot level into the referenced stat block; this scaling rule is recorded as spell-native instruction, while the resulting creature statistics remain deferred. The referenced TCE stat blocks and all traits/actions/attacks are Step 5 dependencies.

Other reviewed cases include Create Homunculus (component/blood creation and creator-linked HP/death rules), Danse Macabre (corpse choice, shared command and post-duration reversion), Druid Grove (animated Awakened Tree guardians and ward-bound behavior), Find Greater Steed (form/type choice, control, telepathy, shared self-targeted spells, resummoning and release), Healing Spirit (spell-defined healing triggers and finite uses without independent creature behavior), Infernal Calling and both Summon Demon spells (initiative, hostility, commands, contested or repeat control saves, protective circle and release), Negative Energy Flood (delayed Zombie creation), Mass Polymorph (Beast statistic replacement deferred while transformation/reversion rules remain in scope), and Tiny Servant (object animation, command, reversion and damage carryover). The Illusory Dragon is a spell-defined tangible illusion, not an external creature-stat block. The 21 source-reference rows and exact nested spell locators are in the creature review and deferral inventories.

### Source and edition differences

The selected XGE records point to several source variants; a pointer alone was not treated as proof of equivalence. Six AU reprints are available: five materially alter mechanics and Catnap is semantically aligned but modernizes its terminology.

- Catnap AU (spells-au.json $.spell[2]) modernizes condition and rest references; its target count, duration, rest benefit and long-rest lockout align with XGE.
- Enervation AU (`spells-au.json` `$.spell[7]`) uses 6d8 initial damage and 2d8 bonus-action recurring damage, versus XGE's failed-save 4d8 and action-based recurring 4d8; the upcast scope also differs.
- Illusory Dragon AU (`spells-au.json` `$.spell[13]`) uses 6d6 breath damage versus XGE's 7d6, and changes fear/illusion-discovery outcomes.
- Invulnerability AU (`spells-au.json` `$.spell[15]`) lasts 1 minute versus XGE's 10 minutes; both grant all-damage immunity and consume adamantine.
- Negative Energy Flood AU (`spells-au.json` `$.spell[20]`) uses different damage and temporary-HP formulas and specifies Humanoid-only zombie creation; XGE specifies the broader killed-target zombie outcome and 5d12 formulas.
- Power Word Pain AU (`spells-au.json` `$.spell[21]`) deals force damage and applies Charmed at the HP threshold, unlike the XGE pain-only effect; its casting interruption also preserves a spell slot.

TCE reprint pointers to XPHB and XGE pointers to XPHB, EEPC, GGR, SCAG, and other sources remain explicit references. No unselected reprint was silently merged. Find Greater Steed's FTD inset permits Dragonnel only with DM permission and is retained as a bounded source variation.

### Catalog gap, preserved questions, and cumulative coverage

An exact search of the current Phase 1 artifacts and available Git history found no U41 definition, mapping, crosswalk, or report reference. Available evidence cannot establish whether U41 was intentionally reserved or its prior definition was removed. U41 remains an unexplained catalog-ID gap; existing IDs were not renumbered and no assignment was fabricated. The R48/U40 body-integrity question and R49/U26 repeated-casting question remain open exactly as before Batch 11; no prior assignments were consolidated.

Coverage is now 570 of 969 spells, with 399 unexamined. The cumulative ledger contains 1703 occurrences and the mapping contains 4620 assignments. The prior 1,579 occurrences and 3,939 assignments are preserved. The historical 550-versus-552 mapping discrepancy and eight unexplained occurrence-ID gaps remain unresolved and were not used to infer records or assignments. Phase 1 remains in progress and unapproved; Phase 2 has not started.

Mighty Fortress also references 100 Unseen Servants (PHB); this is recorded as a Step 4 spell-to-spell dependency at spells-xge.json $.spell[53].entries[3], with no Step 5 stat-block dependency.

The nine TCE summon records are not identical in source metadata: eight carry an XPHB `reprintedAs` pointer while Summon Shadowspawn does not. This metadata difference is recorded as-is; it does not prove a mechanical-version difference. The three Batch 11 repeated-casting permanence mechanics (Druid Grove, Mighty Fortress, and Temple of the Gods) use R49. Prior U26 assignments remain unchanged while the R49/U26 consolidation boundary stays open.

## Batch 12 progress checkpoint � ordinals 1�8

The first eight records in the preserved Batch 12 selection are complete: XGE `$.spell[87]`�`$.spell[94]` (Wall of Sand through Zephyr Strike). The records were reviewed from their complete source roots and entries, then recorded as eight source-backed effect clusters with exact record-entry locators and 61 assignments to existing patterns. No new catalog pattern was justified in this XGE segment. The batch JSON preserves every structured field and complete entry tree.

The cumulative ledger now has 1,711 occurrences and the mapping has 4,681 assignments. Eight of the 100 selected records are complete; 92 remain uncompleted: XPHB `$.spell[0]`�`$.spell[91]` (selection ordinals 9�100). No XPHB records are marked complete. This checkpoint does not claim Batch 12 completion.

The first segment contains no spell-created or summoned creature stat blocks requiring Step 5 deferral. Whirlwind's restraint, displacement, carried-creature and escape outcomes remain spell-native effects. Edition comparisons have not yet been made for the remaining XPHB reprints; no equivalence is inferred from names.

## Batch 12 progress checkpoint � ordinals 9�33

The next 25 fixed selections are complete: XPHB `$.spell[0]`�`$.spell[24]` (Acid Splash through Bane). Their full source roots, including all structured fields, entry branches, nested lists and higher-level text, are retained in `spell-mechanics-batch-12.json`. Twenty-five source-backed mechanic clusters were added with nested evidence locators and 172 assignments to existing catalog patterns. No new reusable pattern or unique exception was introduced. The distinct source-qualified XPHB versions remain separate; source-name similarity and `srd52`/`basicRules2024` metadata are not treated as proof of equivalence to PHB records.

The batch preserves XPHB-specific option, limitation, control, lifecycle, and targeting language, including Alter Self's appearance/statistic constraints, Animate Dead's named XMM creature references and control procedure, Antimagic Field's portal clause, and Awaken's eligible creature/natural-plant alternatives. Comprehensive PHB/XPHB mechanical equivalence review remains open; no unselected spell records were merged.

Animate Dead, Animate Objects, Awaken, Animal Shapes, and Animal Messenger have explicit Step 5 creature-data dependencies. Summoned/created creature statistics, actions, traits, and behavior are deferred; spell-native eligibility, creation/transformation, commands, duration, termination, and scaling instructions remain in Step 4. Exact monster references and locators are in the creature-reference review and deferral inventories.

Cumulative coverage is 603 of 969 spells. The ledger contains 1,736 occurrences and the mapping 4,853 assignments. Batch 12 has 33 of 100 selections complete; 67 remain: XPHB `$.spell[25]`�`$.spell[91]` (selection ordinals 34�100). Phase 1 remains in progress and unapproved.

### XPHB / PHB differences observed in Batch 12 ordinals 9�33

These are source-qualified records, not aliases assumed equivalent. Manual comparison against the selected PHB reprints found material differences in Alter Self (PHB `$.spell[3]`, XPHB `$.spell[3]`: the PHB natural weapon option grants proficiency and +1 magic attack/damage, which XPHB omits); Animal Shapes (PHB `$.spell[6]`, XPHB `$.spell[6]`: concentration and HP/form/reversion treatment differ); Animate Dead (PHB `$.spell[7]`, XPHB `$.spell[7]`: the no-command behavior differs); Animate Objects (PHB `$.spell[8]`, XPHB `$.spell[8]`: PHB embeds the creature size-stat table and upcasts quantity, while XPHB references a stat block and upcasts Slam damage under a revised eligible-object/size-weighted cap); Antimagic Field (PHB `$.spell[10]`, XPHB `$.spell[10]`: PHB expressly covers summoned/created creature disappearance and consumed slots, while XPHB adds Magic-action and portal language); and Awaken (PHB `$.spell[22]`, XPHB `$.spell[23]`: eligibility and attitude language differ). Antimagic Field's general suppression wording leaves the treatment of specific PHB cases ambiguous; both versions remain separately inventoried.

## Batch 12 progress checkpoint — ordinals 34–58

The next 25 fixed selections are complete: XPHB `$.spell[25]`–`$.spell[49]` (Banishing Smite through Circle of Death). The complete source roots, structured fields, nested lists, and higher-level text are retained in the batch JSON. Twenty-five source-backed effect clusters add 179 assignments, all to existing patterns. No catalog entry was added or redefined. Classification review removed six mismatched provisional assignments: Beast Sense is perception routing rather than presence detection; Bestow Curse upcasting changes duration/concentration rather than effect magnitude; Bigby's Hand uses saves rather than ability checks and does not mechanically block passage; Blade Barrier does not state that passage is barred; and Blur's exceptional attackers are immune to its disadvantage effect, not damage.

Manual comparison with the PHB reprints found material changes in Barkskin (PHB `$.spell[26]`, XPHB `$.spell[27]`: action/concentration and AC floor differ); Bigby's Hand (PHB `$.spell[30]`, XPHB `$.spell[32]`: object ability-score/contested-check details and attack/crush damage differ); Blade Ward (PHB `$.spell[32]`, XPHB `$.spell[34]`: weapon-damage resistance versus attack-roll penalty); Blink (PHB `$.spell[37]`, XPHB `$.spell[39]`: trigger die/threshold, Ethereal interaction, and dismissal differ); Calm Emotions (PHB `$.spell[42]`, XPHB `$.spell[43]`: voluntary save and condition suppression/immunity outcomes differ); and Chill Touch (PHB `$.spell[45]`, XPHB `$.spell[47]`: range, attack type, damage, undead rider, and recovery-prevention window differ). Source identities remain separate. Other same-name versions were not presumed equivalent; comparison beyond these inspected reprints remains open.

Beast Sense has a Step 5 dependency for the touched Beast's specific senses; its perception link remains spell-native. No creature is summoned or created in this slice, so no creature statistics are embedded or instantiated here.

## Batch 12 progress checkpoint — XPHB ordinals 59–83

The next 25 records in the fixed selection are complete: XPHB $.spell[50]–$.spell[74] (Circle of Power through Contingency). Complete source roots, structured fields, nested lists, the Confusion table, and higher-level text are retained in spell-mechanics-batch-12.json. The slice adds 25 source-backed spell occurrences and 171 assignments to existing patterns. No reusable pattern definition or unique exception was added. Assignment review kept question counts, selected creature forms, area triggers, and target cardinality distinct; R46 represents deliberate question-and-answer contact in Commune and Contact Other Plane.

The most material XPHB/PHB changes in this reprint segment are: Clairvoyance switches senses as a Bonus Action and describes an intangible/invulnerable sensor; Cloud of Daggers gains area movement and additional once-per-turn triggers; Cloudkill changes its area-trigger wording and omits PHB statements about corner-spread, breath-holding, and sinking fog; Color Spray replaces the PHB hit-point-budget allocation with a Constitution save; Command changes its express target exclusions, command set, and upcast spacing; Compelled Duel replaces repeated movement saves with a direct voluntary-movement restriction; Compulsion removes hearing/charmability gates and instead specifies the safest route; Confusion changes the behavior table and adds a Bonus Action restriction; and Contact Other Plane replaces PHB's Insanity outcome with Incapacitated. Conjure Animals, Celestial, Elemental, Fey, Minor Elementals, and Woodland Beings are substantially redesigned from CR-based creature summons into spell-described packs, spirits, emanations, and direct effects. Conjure Barrage and Conjure Volley also fix Force damage rather than inheriting weapon damage type. Clone, Commune, Commune with Nature, and Comprehend Languages have source-specific eligibility, information, repeat-casting, or language wording; source versions remain separate. Cone of Cold and Contingency have no material outcome difference identified in this review.

Clone and the six XPHB Conjure spells are recorded in the creature-generation/deferral inventory. Clone's duplicate-body statistics and abilities depend on the source creature and remain a Step 5 dependency; its vessel, 120-day growth, age choice, soul transfer, and original-remains consequences are Step 4 spell mechanics. The six Conjure records cite no external monster stat blocks or independent monster actions/traits; their source-defined manifestations and effects remain Step 4, with any later creature statistics deferred. Conjure Barrage and Conjure Volley create spectral weapons, not creatures. Commune with Nature's possible location of a CR 10+ creature depends on Step 5 creature identity/CR, but does not summon it.

Cumulative coverage is 653 of 969 spells. The ledger contains 1,786 occurrences and the mapping contains 5,203 assignments. Batch 12 has 83 of 100 selections complete; 17 remain: XPHB $.spell[75]–$.spell[91] (ordinals 84–100). Phase 1 remains in progress and unapproved. Open review questions are whether Clone's copied statistics should be represented through a Step 5 creature reference or another future relation, and whether general spell-created spirit manifestations without external stat blocks need any creature-domain linkage. No mechanics are inferred from omitted PHB text.

Assignment-quality review excluded target-count pattern R02 from Commune with Nature, Conjure Animals, Conjure Barrage, Conjure Elemental, and Conjure Volley because these choices do not select target cardinality; R03 and R26 were excluded from Conjure Fey because its spirit placement is not area geometry or command-based control. Contact Other Plane's bounded two-way inquiry uses R46; R02 target cardinality and R09 roll-modifier patterns were not applied. R02 remains on Conjure Celestial, where each target receives an independent choice of light.

## Batch 12 completion checkpoint — ordinals 84–100

The final 17 fixed selections are complete: XPHB `$.spell[75]`–`$.spell[91]` (Continual Flame through Death Ward). Each complete structured source root and its nested entries/higher-level text is persisted in `spell-mechanics-batch-12.json`; 17 occurrence records and their pattern mappings were added with exact source locators. This segment adds 98 assignments. The complete fixed selection contains 100/100 completed records; no selected spell was skipped or duplicated.

The segment reuses existing patterns for environmental control, object and light effects, creation, targeting, saves, damage, commands, lifecycle, and scaling. U58, **Reactive spell interruption with slot preservation**, is added for XPHB Counterspell: its reaction interrupts an observed component-bearing spell after a Constitution save while wasting the casting action and preserving the slot. This differs from the generic save gate and ongoing magical-effect suppression patterns. No other catalog entry was added.

Create Undead retains its spell-native procedure, eligibility, quantity/type choices, component consumption, command rules, duration/control renewal, and upcast scaling. XMM Ghoul, Ghast, Wight, and Mummy statistics, traits, actions, and creature behavior are recorded as Step 5 deferrals with source locators in the monster dataset and spell entry tree. No creature mechanics were normalized into Step 4 patterns.

PHB/XPHB source differences are recorded per occurrence. Material examples include Counterspell's revised save and slot outcome; Create Food and Water's removed feeding/water permanence statements; Create Undead's changed uncontrolled behavior and XMM references; Crown of Madness's target and maintenance wording; Crusader's Mantle's ally/Unarmed Strike scope; Cure Wounds' healing dice and omitted creature exclusion; Darkness/Daylight object-origin wording; Darkvision range; and Death Ward's no-damage instant-death clause. These source versions remain separately inventoried.

Cumulative coverage is 670 of 969 spells. The ledger contains 1,803 surviving occurrences and the mapping contains 5,301 assignments. Batch 12 is complete at 100/100 selections. Existing mappings, occurrence IDs, and provenance were preserved; no occurrence was removed or renumbered. Phase 1 remains in progress and unapproved; Phase 2 has not started. Existing U41 gap, R48/U40 and R49/U26 questions, historical 550/552 discrepancy, and unexplained legacy occurrence-ID gaps remain unresolved.

Source-root reconciliation also found two stale nested-entry snapshots from earlier Batch 12 persistence: XGE Whirlwind (`$.spell[91]`) and XPHB Astral Projection (`$.spell[18]`). Their `structuredRootFields` were refreshed directly from the immutable spell sources; existing interpretations, occurrence IDs, and assignments were not changed.

Locator validation corrected unsupported array paths before completion: Control Weather, Counterspell, Create Undead, and Crown of Madness now point only to existing source entries; XGE Word of Radiance now points to its structured `scalingLevelDice` field rather than nonexistent higher-level prose. The corrected locators were synchronized across the batch JSON, occurrence ledger, mappings, and status inventory. These are evidence-locator corrections only; pattern assignments and occurrence IDs were unchanged.

## Batch 13 progress checkpoint - ordinals 1-25

Batch 13's fixed selection contains the next 100 unexamined spells in the source-file and record order preserved by the spell inventory. The complete selection is stored in `spell-batch-13-selection.csv`; it was persisted before analysis and was not changed. This checkpoint processes only ordinals 1-25: XPHB `$.spell[92]` through `$.spell[116]` (Delayed Blast Fireball through Earthquake). Each full structured root, nested prose/tree, table and higher-level entry is retained in `spell-mechanics-batch-13.json`. Twenty-five effect-cluster occurrences and their source locators were added.

The records add 159 assignments to existing patterns and two evidence-supported unique exceptions: U59 for Dream's failed-save denial of a rest benefit, and U60 for Divination's cumulative chance of no answer on repeated casting. U59 was also added to PHB Dream occurrence SPM-703 because its source expressly has the same rest-denial outcome; that assignment is recorded as `RECLASSIFIED_FROM_SOURCE`. U23 remains limited to the PHB random-reading outcome. No summoned or created creature stat blocks were found in these 25 records. Dragon's Breath grants an action/effect to an existing willing creature and does not create creature statistics.

Manual PHB/XGE comparison preserves material version differences, including Demiplane's optional shunting instead of trapping occupants; Detect Evil and Good's Hallow detection and changed barriers; Detect Thoughts' revised sensing/read modes; Dimension Door's removal of carried-object and passenger-size rules; Dispel Evil and Good's removal of the melee spell attack; Dissonant Whispers' removal of hearing/Deafened gates and safer-route wording; Divination's no-answer versus random-reading outcome; Divine Favor's lack of concentration; Divine Word's removal of hearing requirement; Dominate spells' removal of precise-control action and new reaction-command cost; and Earthquake's fissure timing/placement, structure timing/damage, and collapse outcomes. Dragon's Breath XGE requires a mouth and says action; XPHB omits that qualification and uses Magic action. Divine Smite has no PHB spell record.

The PHB Dream mapping change is an evidence-backed classification correction only; all previous assignments and occurrence IDs are otherwise preserved. Pattern counts and crosswalk reconcile from the mapping. Phase 1 remains in progress and unapproved; Phase 2 has not started. No Batch 13 ordinal after 25 is marked complete.

Cumulative Phase 1 checkpoint after Batch 13 ordinals 1-25: 695 of 969 spells complete; 274 remain. The occurrence ledger has 1,828 IDs and the mapping has 5,461 assignments, including 159 assignments for the processed Batch 13 records and one documented U59 reclassification assignment to prior PHB Dream SPM-703. Batch 13 retains its complete 100-record selection; only ordinals 1-25 are complete. The remaining 75 selected records begin at XPHB `$.spell[117]` and are not analyzed here.

## Batch 13 progress checkpoint - ordinals 26-50

The next 25 records in the fixed selection are complete: XPHB `$.spell[117]`-`$.spell[141]` (Eldritch Blast through Fire Shield). Each complete structured root, nested entry tree, table/list and higher-level field is retained in `spell-mechanics-batch-13.json`; occurrences SPM-1840-SPM-1864 and exact locators were added. This slice adds 158 assignments. U61 was added as a unique exception for verbal orders to a conditionally animated creature; all other assignments reuse the existing catalog.

PHB/XPHB comparisons retain source-specific behavior. Material differences include Enhance Ability choice and target scaling, Enlarge/Reduce size and damage semantics, Ensnaring Strike timing, Enthrall's eligibility and numeric penalty, Evard's Black Tentacles trigger/save schedule, False Life temporary HP amount/timing, Find Familiar's eligible forms, Find Steed's Otherworldly Steed stat-block model, and Finger of Death's Zombie command duration. PHB gives creatures being fought advantage on Enthrall; XPHB makes them automatically succeed. Elementalism has no PHB/XGE counterpart found in the source catalog.

Find Familiar, Find Steed and Finger of Death remain in Step 4 for spell-native choices, triggers, placement, commands, timing, delivery and lifecycle. Familiar Beast statistics/actions, Otherworldly Steed base and variant statistics/actions, and XMM Zombie statistics/traits/actions/behavior are recorded as Step 5 deferrals with complete nested monster locators. Find Familiar's permission to use any CR 0 Beast leaves its full eligible set dependent on later monster-catalog resolution.

Classification review removed spatial-trigger R04 from Ensnaring Strike, transformation R15 from Elemental Weapon, roll-modifier R09 from Enthrall, redundant action-timing R17 from Etherealness, and general compulsion R43 from Find Familiar. Finger of Death's animated Zombie uses U61 because R26 is limited to summons and R43 requires mental-link compulsion. The correction pass made seven assignment-row changes (six removals and one addition), for a net reduction of five assignments; one additional R06 assignment captures Evard's repeated save schedule. SPM-820 (PHB Finger of Death) remains unchanged pending a separate legacy correction review. Existing occurrence IDs and source evidence were preserved.

Cumulative coverage is 720 of 969 spells complete. The occurrence ledger contains 1,853 surviving occurrences and the mapping contains 5,619 assignments across all 1,853 mapped occurrences. Batch 13 is complete through ordinal 50; ordinals 51-100 remain unexamined. Phase 1 remains in progress and unapproved; Phase 2 has not started. Existing U41 gap, R48/U40 and R49/U26 questions, historical 550/552 discrepancy, and unexplained legacy occurrence-ID gaps remain open.


## Batch 13 progress checkpoint - ordinals 51-75

The next 25 records in the fixed selection are complete: XPHB `$.spell[142]`-`$.spell[166]` (Fire Storm through Grease). Complete source roots, every nested entry/table/list node, and higher-level text are persisted in `spell-mechanics-batch-13.json`; SPM-1865-SPM-1889 carry exact locators. The batch adds 187 assignments to existing catalog patterns. No new catalog pattern or unique exception was introduced.

XPHB/PHB differences include Fire Storm's cube adjacency/object/plant outcomes; Fireball corner-spread; Flame Blade attack action, modifier damage and scaling; Flame Strike's damage amounts/scaling; Flesh to Stone's Construct/success outcomes; Fog Cloud's obscuration/wind wording; Forbiddance's creature types and turn trigger; Foresight's D20 scope/surprise outcome; Freedom of Movement's swim benefit; Friends' changed Charmed-save effect; Gaseous Form's resistances/immunities and restrictions; Geas's comprehension and dismissal; Giant Insect's transform-versus-summon model; Glyph of Warding's detection/trigger/capacity rules; Goodberry's count/eating timing; and Grasping Vine's attack, pull and grapple outcomes. Fount of Moonlight has no PHB/XGE counterpart found. Other same-name records were compared and source identities remain separate.

Giant Insect's spell-native form choice, placement, Initiative, commands/default action, termination and stat-level input remain Step 4. The XPHB Giant Insect block and Centipede/Spider/Wasp variants (including all formulas, actions, traits and variant edits) are inventoried for Step 5. Glyph of Warding is also marked as a conditional creature-data dependency only when its caster-selected stored spell summons creatures; its glyph trigger and stored-spell routing remain Step 4. Gate's named creature is transported, not created or controlled, and has no fixed monster stat-block dependency.

Cumulative coverage is 745 of 969 spells complete. The ledger contains 1,878 surviving occurrences and the mapping contains 5,806 assignments across all 1,878 occurrences. Batch 13 is complete through ordinal 75; ordinals 76-100 remain unexamined. Phase 1 remains in progress and unapproved; Phase 2 has not started. Open items include the Find Familiar CR 0 Beast candidate set, SPM-820 PHB Finger of Death legacy assignment review, U41 gap, R48/U40 and R49/U26 consolidation questions, historical 550/552 discrepancy, and unexplained occurrence-ID gaps.


Boundary review: XPHB Grasping Vine conjures a directed plant effect with attack and grapple mechanics but supplies no creature identity or stat block. The spell-native behavior is retained in Step 4; whether the vine is a creature-domain entity for Step 5 linking remains explicitly unresolved in both creature-reference inventories.


## Batch 13 completion checkpoint - ordinals 76-100

The final 25 fixed records are complete: XPHB `$.spell[167]`-`$.spell[191]` (Greater Invisibility through Hypnotic Pattern). Full source roots and recursively enumerated nested entries, tables and lists are persisted in `spell-mechanics-batch-13.json`; SPM-1890-SPM-1914 carry exact locators. This slice adds 183 assignments to existing patterns. No catalog definitions or exceptions were added. U26 is reused for Guards and Wards repeated-casting permanence.

Material PHB/XPHB differences include Greater Invisibility's target/equipment wording; Guardian of Faith's start-turn trigger; Guards and Wards' ward tilings, exclusions, dispelling and 365-day permanence; Guidance's repeated skill-check bonus; Gust of Wind's save cadence; Hail of Thorns' immediate-hit timing; Hallow's removed extra-effect save and changed type/effect choices; Harm's HP-maximum floor and unspecified reduction duration; Haste's end state/action options; Heal's condition and creature eligibility; Healing Word's dice and eligibility; Heroes' Feast's disease/Wisdom-save benefits and poison resistance; Heroism's THP expiry; Hex and Hunter's Mark trigger/damage and slot-duration differences; Hold Monster's Undead restriction and clustered-target rule; Holy Aura's aura timing/blinding duration; and Hallucinatory Terrain's Study-action test. Other same-name records were compared and source identities retained.

Guardian of Faith is a spell-defined spectral guardian with no external stat block, traits or independent action sequence to defer. Guards and Wards' named spell effects remain spell-native references. Hunger of Hadar's gateway/tentacles are area-effect prose and do not identify a summoned creature. The earlier Grasping Vine creature-entity boundary and Find Familiar CR 0 Beast candidate set remain unresolved.

Batch 13 is complete at 100/100 selected records. Cumulative coverage is 770 of 969 spells complete; 199 remain. The ledger contains 1,903 occurrences and the mapping contains 5,989 assignments. All prior occurrence IDs, assignments and provenance were preserved. Phase 1 remains in progress and unapproved; Phase 2 has not started. U41, R48/U40 and R49/U26, SPM-820, historical 550/552 and unexplained legacy ID gaps remain open.

## Batch 14 checkpoint - ordinals 1-25

The fixed Batch 14 selection contains 100 unexamined records in established source/inventory order and was persisted before analysis. Ordinals 1-25 are complete: XPHB `$.spell[192]`-`$.spell[216]` (Ice Knife through Mage Armor). The remaining 75 selected records, XPHB `$.spell[217]`-`$.spell[291]`, remain unexamined. The full fixed selection is preserved in `spell-batch-14-selection.csv`; complete source roots and spell-native summaries/evidence are persisted in `spell-mechanics-batch-14.json`.

This segment adds 25 occurrences (SPM-1915-SPM-1939) and 145 assignments, all mapped to existing catalog patterns. No pattern definitions or unique exceptions were added. Cumulative coverage is 795 of 969 spells complete (174 remain); the occurrence ledger contains 1,928 occurrences and the mapping contains 6,134 assignments. Existing occurrence IDs, assignments, and provenance were retained. Phase 1 remains in progress and unapproved; Phase 2 has not started.

Source differences are recorded per occurrence. Material PHB/XPHB differences include Imprisonment's component, save-immunity, termination trigger, and prior-captive rules; Incendiary Cloud's movement-into-space damage trigger; Inflict Wounds' attack-versus-save resolution and base damage; Jump's action and jump procedure; Tiny Hut's capacity/boundary formulation; Lesser Restoration's action and disease removal; Light's object eligibility; Lightning Arrow's delayed attack versus immediate triggered replacement; Locate Creature/Object's different blocking barriers; and Mage Armor's dismissal. Ice Knife's XGE reprint is noted. No same-name source records were merged.

No spell in this slice supplies an independent summoned-creature stat block or creature behavior. Insect Plague's locusts are described as a persistent area hazard with obscuration, terrain, and recurring damage; no autonomous creature identity, actions, traits, or monster-data dependency is inferred. The creature-reference review records that boundary and preserves the spell-native effects.

Open interpretation points include the exact probability semantics of Secret Chest's “cumulative 5 percent chance” after 60 days, the DM agreement condition and 10-year likelihood language in Imprisonment, and whether Locate Animals or Plants distinguishes Plant creatures from nonmagical plants as separate target classes. Existing questions remain open: Grasping Vine entity boundary, Find Familiar CR 0 Beast eligibility, Harm's HP-maximum reduction duration, U41, R48/U40 and R49/U26 consolidation, SPM-820, historical 550/552, and unexplained occurrence-ID gaps.


## Batch 14 checkpoint - ordinals 26-50

The next 25 records in the preserved Batch 14 selection are complete: XPHB `$.spell[217]`-`$.spell[241]` (Mage Hand through Misty Step). Complete UTF-8 source roots, including all nested entry trees and higher-level sections, and occurrence evidence are persisted in `spell-mechanics-batch-14.json`. This segment adds 25 occurrences (SPM-1940-SPM-1964) and 140 assignments. Evidence review removed three provisional assignments: R15 from Magic Jar (possession/statistic use is represented by U34, not body transformation), R08 from Mirror Image (the spell redirects an incoming hit rather than resolving an attack sequence), and R42 from Mirage Arcane (Truesight perception of an illusion is represented by R16). New catalog entries are R50 and U62-U65; cumulative pattern counts are reconciled in `spell-pattern-consolidation-counts.csv`. Batch 14 ordinals 51-100 remain unexamined.

Source-version differences include Mage Hand dismissal/control action; Magic Circle materials; Magic Jar replaced and retained statistics; Magic Weapon concentration and bonus thresholds; Major Image sensory/damage restrictions and fourth-level duration; Mass Cure Wounds/Healing Word healing dice and creature exclusions; Mass Heal removal outcomes; Mass Suggestion target result/word limits/conditional mode; Maze's Study check and removed monster exceptions; Meld into Stone damage type and movement cost; Melf's Acid Arrow miss outcome; Mending's construct repair; Message barrier thickness/routing; Meteor Swarm object and corner rules; Mind Blank's protection scope; Mind Spike range; Minor Illusion branch and dismissal presentation; Mirage Arcane's terrain-shape restriction; Mirror Image's redirection procedure; and Mislead's sensory switching. Mind Sliver's TCE text and Mind Spike's XGE text were also compared; their reprinted mechanics are substantially aligned apart from Mind Spike's range. Other same-name reprints are source-qualified and retained separately.

Magic Jar has no fixed host creature record, but its possession rule uses host-specific statistics and abilities. The host data dependency is recorded for Step 5; soul transfer, control, stat replacement boundaries, return, and death outcomes remain Step 4. No other spell in this segment summons or creates an independently statted creature. Mage Hand, Major Image, Minor Illusion, Mirror Image, and Mislead create spell-defined projections or illusions, not inferred creature stat blocks.

Open interpretation points include whether Mage Hand's spectral proxy is best understood as a summoned entity or spell-created tool (no creature statistics are supplied), the allocation of Magic Missile's no-roll strike semantics to new reusable R50, Mind Blank's compound protective scope, and the boundary between attack redirection and illusion in Mirror Image (U64) and Mislead sensory projection (U65). Existing Grasping Vine, Find Familiar, Harm, U41, R48/U40, R49/U26, SPM-820, historical 550/552, and legacy ID-gap questions remain open. Phase 1 remains in progress and unapproved; Phase 2 has not started.

Batch 14 now has 50 of 100 selected records complete; ordinals 51-100 remain unexamined. Cumulative coverage is 820 of 969 spells complete (149 remain). The ledger contains 1,953 occurrences and the mapping contains 6,274 assignments. The catalog contains 50 reusable patterns (R01-R50), 64 unique exceptions (U01-U40 and U42-U65), and N01: 115 entries across seven families. No prior occurrence IDs, assignments, or provenance were changed.

### Batch 14 checkpoint - ordinals 51-75

The next 25 records in the fixed selection are XPHB $.spell[242]-$.spell[266] (Modify Memory through Power Word Heal). Each complete structured root and all nested entries, lists, and higher-level text are persisted in spell-mechanics-batch-14.json; occurrences SPM-1965 through SPM-1989 have recursive source locators. The records add 184 assignments. New entries are R51 for Divination target/sensor wards, R52 for track/trace concealment with explicit modality distinctions, and U66 for Nystul-style creature-type masking/object false-aura illusion. U38 was not applied to XPHB Pass without Trace because that source does not expressly allow magical tracking. Passwall uses passage/barrier and object-lifecycle patterns; R41 was not assigned because the text creates a passage without expressly stating that nonliving matter is created or removed.

PHB comparisons preserve Moonbeam trigger/shapechanger differences; Faithful Hound attack and sensing differences; Private Sanctum dismissal; Nystul's alignment branch; Freezing Sphere liquid/escape condition; Otto's target restriction; Phantasmal Force eligibility/damage; Phantasmal Killer's initial/recurring save sequence; Planar Ally's eligible types and XP share; Plane Shift's removed hostile mode; Plant Growth's annual limit; Poison Spray's attack/save/range; Polymorph's HP/reversion model; and Power Word Heal's range, creature eligibility and condition removal. Other same-name comparisons are recorded in the occurrence evidence.

Creature boundaries: Faithful Hound and Magnificent Mansion servants have no external stat blocks, so only expressly described behavior is Step 4 scope. Phantom Steed references XMM Riding Horse at bestiary-xmm.json $.monster[374]; its monster statistics and Hooves action are explicitly deferred while spell-defined speed/travel, equipment, rider, and termination remain Step 4. Planar Ally selects an unspecified external planar creature; Planar Binding targets an externally selected creature but does not summon it; Polymorph depends on a selected Beast stat block. Those creature data are deferred to Step 5, with each spell's own procedure and effects retained here.

Batch 14 is complete through ordinal 75; ordinals 76-100 remain unexamined. Cumulative spell coverage is 845/969 (124 remaining), with 1,978 occurrences and 6,458 assignments. Existing occurrence IDs, mappings, and provenance were preserved. Three catalog entries were added, bringing the catalog to 52 reusable patterns, 65 unique exceptions, and N01: 118 entries across seven families. Grasping Vine, Find Familiar, Harm, U41, R48/U40, R49/U26, SPM-820, historical 550/552, and legacy ID gaps remain unresolved. Phase 1 is in progress and unapproved; Phase 2 has not started.
### Batch 14 completion - ordinals 76-100

Before final reconciliation, nine Batch 14 embedded source roots were restored from the immutable UTF-8 source after a full source-root comparison found nested prose encoding corruption. Three recoverable interpretation-text spans in Secret Chest, Locate Animals or Plants, and Magic Weapon were also repaired. No mechanic interpretations, occurrence IDs, assignments, or provenance changed. The final 25 records in the fixed Batch 14 selection are complete: XPHB $.spell[267]-$.spell[291] (Power Word Kill through Revivify). Each full structured source root, all nested entries/table cells/higher-level content, and exact recursive leaf locators are persisted in spell-mechanics-batch-14.json. Occurrences SPM-1990 through SPM-2014 add 167 assignments. The original 100-record selection and ordinal order were preserved; no records outside Batch 14 were analyzed.

Catalog changes: U67 records Prestidigitation's distinct effect menu and three-persistent-effect cap; U68 records Prismatic Wall's ordered seven-layer barrier and distinct layer interactions; U69 records Programmed Illusion's trigger/performance/dormancy cycle; U70 records Regenerate's delayed body-part regrowth alongside ongoing healing. R28's definition now allows fixed or rolled damage reduction, supported by Resistance's 1d4 reduction. Prismatic Spray uses existing R32 for table-driven random outcomes. No unresolved R48/U40 consolidation was forced; XPHB Raise Dead remains mapped to U40, while the existing R48 body-integrity pattern remains separate pending review.

PHB/XPHB differences retained include Power Word Kill's over-threshold damage; Power Word Stun's Speed-0 branch; Prayer of Healing's Short Rest benefit/target cap/creature eligibility; Prestidigitation's action dismissal; Prismatic Spray and Wall damage and result details; Produce Flame's casting/action/range/light/lifecycle; Project Image's movement and sensory controls; Protection from Poison's immediate poison handling; Raise Dead's soul/disease rules; Rary's Telepathic Bond's eligibility gate; Ray of Enfeeblement's attack/save resolution; Ray of Sickness's Poisoned save and scaling; Regenerate's limb knitting; Reincarnate's body/species table and soul gate; Resistance's entirely changed effect; and Resurrection eligibility wording for Undead, plus revival penalties. Other counterpart mechanics are aligned or differences are recorded in their occurrence evidence.

Creature boundary: Programmed Illusion, Project Image, and Prestidigitation can produce illusions, not independently statted creatures; all source-defined triggers, sensory effects, controls, recognition rules, and lifecycles remain Step 4. Raise Dead, Resurrection, and Revivify restore an existing creature and do not supply a new stat block. Reincarnate creates a new body and selects a playable species; that source-defined procedure remains Step 4, with species traits/identity dependencies recorded for Step 8 and creature statistics for later reference review as applicable. No monster stat block is embedded or fixed in these records.

Batch 14 is complete at 100/100. Cumulative coverage is 870/969 spells complete (99 remain); the occurrence ledger contains 2,003 occurrences and the mapping contains 6,625 assignments. The catalog contains 52 reusable patterns, 69 unique exceptions, and N01: 122 entries across seven families. Existing 1,978 occurrences, 6,458 assignments, IDs, and provenance were preserved. Grasping Vine, Find Familiar, Harm, U41, R48/U40, R49/U26, SPM-820, historical 550/552 and legacy ID gaps remain unresolved. Phase 1 is in progress and unapproved; Phase 2 has not started.
## Batch 15 checkpoint - ordinals 1-25

Batch 15's fixed selection contains all 99 remaining unexamined records in status/inventory order, persisted in `spell-batch-15-selection.csv` before analysis. The selection is XPHB `$.spell[292]`-`$.spell[390]`; ordinals 1-25 are complete, XPHB `$.spell[292]`-`$.spell[316]` (Rope Trick through Spare the Dying). Ordinals 26-99 remain unexamined. Full structured roots, nested entries/tables, and exact recursive source-node locators for the completed records are preserved in `spell-mechanics-batch-15.json`.

This segment adds SPM-2015-SPM-2039: 25 occurrences and 161 pattern assignments. U71 records Sorcerous Burst's ability-modifier-capped recursive damage dice; U72 records Simulacrum's selected-creature copy creation; U73 records Shield's temporary immunity to Magic Missile damage. Evidence review replaced R28 on Shield with U73 because the protection is spell-specific, not damage-type immunity. No prior occurrence IDs or pre-Batch-15 assignments changed. Batch 15 counts and the crosswalk were rebuilt from the complete mapping.

Source-version differences include Rope Trick's rope limit, portal visibility/passage wording; Sacred Flame's cover wording; Sanctuary's attack/damaging-spell trigger and ward termination; Scrying's target awareness and save modifiers; Searing Smite's trigger, save/damage cadence, termination, concentration, and upcast scope; Seeming's illusion options and dismissal; Sending's target eligibility, Instant versus PHB 1-round duration, and recipient blocking; Sequester's protection/suspended-animation details; Shapechange's HP/stat retention, form-switching, and equipment rules; Shatter's Construct versus inorganic-material disadvantage; Shield's trigger wording; Shillelagh's range, magical-weapon and damage-type clauses; Shining Smite (reprinted from PHB Branding Smite) changes its trigger, Advantage/light output, and Invisible interaction; Shocking Grasp's Advantage and Reaction scope; Simulacrum's creation/command/repair restrictions; Sleep's complete HP-pool to repeated-save redesign; Sleet Storm's area dimensions and Concentration loss; Slow's spell-failure rule; and Spare the Dying's range and eligible-creature wording. Scorching Ray, See Invisibility, Shield of Faith, and Silence are substantively aligned; Sorcerous Burst has no same-name PHB record.

Creature boundary: Shapechange is an actual transformation; its eligible form statistics and creature-specific capabilities depend on Step 5 records, while all spell-defined selection, eligibility, retained/replaced statistics, temporary HP, switching, equipment, and duration rules remain Step 4. Simulacrum explicitly creates a creature; its source-creature stat block and creature-specific traits/actions are deferred, while the spell's creation, modified statistics, Friendly command/initiative, rest/progression restrictions, repair, and lifecycle remain in scope. Rope Trick's occupants and visual illusions do not create additional creature mechanics.

Open interpretation points include Shapechange's literal CR comparator (`your level or Challenge Rating`) where the source does not explain which value governs for every caster; this wording is preserved without inference. Existing open questions remain unresolved: Grasping Vine entity boundary, Find Familiar CR 0 Beast eligibility, Harm's HP-maximum reduction duration, U41, R48/U40, R49/U26, SPM-820, historical 550/552, and unexplained legacy occurrence-ID gaps.

Batch 15 has 25 of 99 selections complete; 74 remain unexamined. Cumulative coverage is 895/969 spells complete (74 remaining), with 2,028 occurrences and 6,786 assignments. The catalog contains 52 reusable patterns, 72 unique exceptions, and N01: 125 entries across seven families. Phase 1 remains in progress and unapproved; Phase 2 has not started. No records beyond Batch 15 ordinals 1-25 were analyzed.


## Batch 15 ordinals 26–50 — XPHB spell records 317–341

Completed the fixed selection ordinals 26–50 (25 records), preserving the selection file. Each source root and all nested entries, tables, and higher-level entries were reviewed; the Batch 15 JSON retains exact source root objects and recursively enumerated locators. The batch adds 35 distinct mechanic occurrences and 164 pattern assignments. One evidence-backed unique exception, U74, records bounded plant animation and directed tasks; no reusable pattern was added or renamed.

The analyzed spells are Speak with Animals, Speak with Dead, Speak with Plants, Spider Climb, Spike Growth, Spirit Guardians, Spiritual Weapon, Staggering Smite, Starry Wisp, Steel Wind Strike, Stinking Cloud, Stone Shape, Stoneskin, Storm of Vengeance, Suggestion, Summon Aberration, Summon Beast, Summon Celestial, Summon Construct, Summon Dragon, Summon Elemental, Summon Fey, Summon Fiend, Summon Undead, and Sunbeam.

Spell-native summoning procedures, choices, costs, manifestation, control, initiative, default behavior, duration, termination, and slot-level inputs remain Step 4 findings. The complete XPHB creature stat blocks, traits, actions, variant behavior, and statistic scaling for the nine summoned spirits are explicitly deferred to Step 5 in the creature-reference and deferral inventories. TCE/FTD versions remain distinct source records; Aberration form options differ (Mind Flayer in XPHB versus Star Spawn in TCE), and no cross-edition stat-block equivalence is assumed.

Edition comparisons include PHB changes to Speak with Animals/Dead/Plants, Spike Growth, Spirit Guardians, Spiritual Weapon, Staggering Smite, Stinking Cloud, Stone Shape, Stoneskin, Storm of Vengeance, Suggestion, and Sunbeam. Starry Wisp has no PHB counterpart; Steel Wind Strike is an XPHB reprint of XGE and its selection/attack/teleport source is separately qualified. Storm of Vengeance retains the fixed turn-indexed U45 sequence; Speak with Dead retains U46 and Suggestion U48. The altered plant-influence wording, Spirit Guardians’ once-per-turn trigger and designated unaffected targets, XPHB Spiritual Weapon’s lack of a recast-ending clause, and version-specific summoning/stat-block text remain source-scoped without importing other editions’ rules. U74 captures the plant command/animation combination; whether the animated plants count as creature entities for future Step 5 identity/reference work remains open.

Cumulative reconciliation: 2063 surviving occurrence rows and 6950 pattern assignments; 920 records complete and 49 unexamined in the all-source status inventory. Batch 15 is complete through ordinal 50; ordinals 51–99 remain unexamined.


## Batch 15 ordinals 51–75 — XPHB spell records 342–366

Completed the existing fixed selection at ordinals 51–75 (25 records), preserving the selection. All source root fields and complete nested entries/higher-level structures were retained in the Batch 15 JSON with recursive locators. This segment records 80 mechanic occurrences and 238 assignments; one new unique exception, U75, represents object-to-creature transformation with expiring caster control.

Analyzed records: Sunburst, Swift Quiver, Symbol, Synaptic Static, Tasha’s Bubbling Cauldron, Tasha’s Hideous Laughter, Telekinesis, Telepathy, Teleport, Teleportation Circle, Tenser’s Floating Disk, Thaumaturgy, Thorn Whip, Thunderclap, Thunderous Smite, Thunderwave, Time Stop, Toll the Dead, Tongues, Transport via Plants, Tree Stride, True Polymorph, True Resurrection, True Seeing, and True Strike.

Symbol’s structured savingThrow field includes Intelligence, but its six XPHB effect branches contain no Intelligence save; the source inconsistency is preserved and no effect is inferred. U75 and the occurrence mapping retain the Step 4 transformation procedure/control mechanics while deferring dynamically selected creature statistics, traits, actions, senses, movement, defenses, and anatomy-specific capabilities to Step 5. The “target’s Challenge Rating or level” comparator remains unresolved. Step 3 potion/item definitions are dependencies for Cauldron-produced potions; no potion properties were inferred.

Source-version notes: XPHB Symbol has six effects and uses Wisdom (Perception), unlike PHB’s eight glyph options and Intelligence (Investigation); its trigger refinements and fear consequence also differ. XPHB Teleport revises object-size eligibility and familiarity/outcome table entries, including a fixed 2d12-mile Off Target distance. Teleportation Circle defines two learned destinations and 1-minute study to memorize a new sigil; Tree Stride limits traversal to once per turn (PHB once per round) and explicitly requires ending outside a tree. True Seeing in XPHB states Truesight only; PHB additionally names magically hidden doors and the Ethereal Plane. True Strike is redesigned from PHB’s later-attack Advantage into an immediate weapon attack using spellcasting ability, selectable damage type, and character-level Radiant scaling. Other matched-version differences and exact evidence locators remain in each record occurrence.

Cumulative reconciliation: 2143 occurrences, 7188 assignments, 945/969 records complete, and 24 unexamined. Batch 15 is complete through ordinal 75; ordinals 76–99 remain unexamined. Phase 1 remains in progress and unapproved.


## Batch 15 ordinals 76-99 - XPHB spell records 367-390

Completed the final 24 records in the preserved fixed selection, XPHB $.spell[367]-$.spell[390] (Tsunami through Zone of Truth). All 24 source roots, every structured root field, complete nested entry/list trees, tables, and higher-level sections were reviewed and persisted in spell-mechanics-batch-15.json with recursive source locators. This segment adds 74 distinct mechanic occurrences and 229 assignments.

The new catalog entries are U76 for eligibility-gated feat replacement, U77 for a recent die-roll redo with selected result, U78 for prepared-sanctuary teleportation, U79 for save-gated truthful-speech compulsion with awareness, and U80 for bounded spell or magical-effect immunity. Existing reusable patterns were reused for the wall, damage, condition, timing, movement, barrier, scaling, resource, healing, and creature-control mechanics. No existing occurrence ID or assignment was changed.

Creature boundary: XPHB Unseen Servant is a spell-created force, not a summoned fixed monster. Its spell-native creation, commands, task scope, movement, object interaction, and termination remain Step 4. The expressly supplied AC 10, 1 HP, Strength 2, Medium form, and no-attack limit are recorded as Step 5 deferrals without inventing a monster reference. No other selected spell introduces a summoned creature stat block.

Material XPHB/PHB differences include Vicious Mockery's visible-or-audible targeting and d6 damage scaling (PHB d4); Wall of Ice's added Cold/Poison/Psychic immunity; Water Walk's Bonus Action surface transitions in place of PHB's submerged-target ascent; Weird's initial Psychic damage and repeated 5d10 damage payload (PHB only has recurring 4d10 after fear); Wind Walk's Prone immunity, physical damage resistance, Magic Action reversion, and Stunned transition (PHB uses nonmagical-weapon resistance and Incapacitated/no-movement); Wind Wall's 4d8 rather than 3d8 initial damage; Wish's feat-replacement option and Strength wording; Word of Recall's removal of PHB's deity-dedication requirement; Wrathful Smite's immediate post-hit Bonus Action, Necrotic damage, and repeated saves (PHB uses a next-hit Psychic effect and action-based check); and Witch Bolt's stronger initial hit, Bonus Action repeated damage even after a miss, and changed termination triggers. Differences and aligned records remain source-qualified; editions were not merged.

Open questions retained: Wish's open-ended effect remains dependent on DM adjudication; Word of Recall does not explain how a prepared sanctuary is recognized as the same location. Warding Bond has a structured material cost of 5000 while its prose values each ring at 50+ GP; the relation between the structured value and pair remains unresolved. U41 remains absent and the catalog consolidation questions remain unresolved.

Cumulative reconciliation: 2217 surviving occurrence rows, 7415 assignments, and 969/969 spell records complete. Batch 15 is complete for all 99 selected records. Full-source inventory reconciliation is reported by the all-source status inventory; no records outside Batch 15 were analyzed. Phase 1 remains in progress and unapproved.


## Approved targeted classification corrections

U05 remains assigned to SPM-038 and SPM-925 with R18; it was removed from SPM-428 and SPM-1121. Its catalog definition now limits it to stored-spell post-activation concentration/duration overrides, excluding ordinary upcast duration changes. U23 remains on PHB Divination SPM-672 for random-reading risk; XPHB Augury SPM-1742 and Commune SPM-1780 now use U60 for no-answer risk, as does XPHB Divination SPM-1828. PHB Finger of Death SPM-820 now maps to R17, R44, and U61, preserving its start-of-turn animation and permanent verbal-order control; XPHB SPM-1862 remains unchanged and its source does not state the control duration. Occurrence IDs and source evidence are unchanged. These corrections reduce assignments by two; final totals are 969 completed spells, 2217 occurrences, and 7415 assignments. Catalog membership remains 52 reusable patterns, 79 unique exceptions, and N01 (132 entries across seven families).


## Approved occurrence-granularity correction — Batches 12–14

The approved roster review was implemented for exactly its 28 split parents. Each parent retained its original occurrence ID for the first documented mechanic, and 38 new occurrence IDs (SPM-2229–SPM-2266) were allocated to the additional independently traceable mechanics. The 21 borderline occurrences, eight combined option sets, and 243 sufficiently granular occurrences remain unchanged. The three batch analyses, occurrence ledger, mappings, crosswalk, per-pattern counts, interim-label counts, and roster report now reflect the split records and evidence locators.

The occurrence total increased from 2,217 to 2,255 (+38). The assignment total increased from 7,415 to 7,537 (+122): split remapping adds 123 assignment rows, while SPM-1825's inherited R28 assignment was replaced by R09 for the source-defined attack-roll Disadvantage. No mechanic coverage was removed by that correction. The existing 132 catalog entries were unchanged. All 969 spells remain ANALYZED_COMPLETE; Phase 1 remains unapproved and Phase 2 has not started.
## Approved pattern consolidation update

The four approved consolidations are now reflected in active assignments and counts. U40 was retired into R48; U26 into R49; U15 and U58 into reusable R53; and U38 into R52. R49 now records casting schedule, location, final-cast component consumption, resulting duration, and dispelling/termination conditions. R52 explicitly preserves whether magical tracking is addressed and does not infer an effect from silence. R53 represents failed-save spell interruption that wastes the casting action while preserving a spell slot; its source-specific trigger and eligibility remain parameters. PHB Counterspell is not assigned R53.

Historical reconciliation before the approved early-batch occurrence correction: 969/969 spells complete, 2,255 occurrences, and 7,537 assignments. The following correction removed three duplicate assignments; the current assignment total is 7,534. The active catalog has 128 entries across seven families: 53 reusable patterns, 74 unique exceptions, and one nonmechanical classification. Retired IDs U15, U26, U38, U40, and U58 remain only in historical discussion/audit context and are excluded from active catalog, mapping, crosswalk, and counts. Phase 1 is complete pending formal approval; Phase 2 has not started.

## Approved early-batch source-evidence corrections

The approved targeted review of the early-batch supplement corrected SPM-022 (Jim's Glowing Coin) to the source's 1-action casting time and placement at any spot within the 60-foot spell range; R36 is retained, and SPM-264 remains the separate Light-reference effect. SPM-060 (Detonate) now describes qualifying nonmagical objects not worn or carried in the 60-foot emanation taking the explosion's 10d10 Fire damage, with assignments R01/R10/R36. R37 was removed from SPM-060; SPM-265/R37 continues to represent flammable-object ignition separately. SPM-098 (Illusory Dragon) now covers manifestation, placement, space, duration, and illusion properties; its duplicate R11/R28 assignments were removed, while SPM-099/R28 and SPM-263/R11 separately preserve damage and condition immunity. SPM-038 (Linked Glyphs) remains R18/U05 with the source-unresolved interaction with other concentration spells explicitly retained.

No occurrence IDs were added or removed. The assignment total decreases by three, from the historical 7,537 snapshot to the current **7,534**; the occurrence total remains **2,255**. All 969 spell status records remain complete. The active catalog remains 128 entries (53 reusable patterns, 74 unique exceptions, one nonmechanical classification). Pattern occurrence counts change by −1 each for R11, R28, and R37; their affected-spell counts do not change. Phase 1 discovery is complete pending formal approval; Phase 2 has not started.
