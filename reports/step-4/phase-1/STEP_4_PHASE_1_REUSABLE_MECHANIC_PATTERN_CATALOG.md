# Step 4 — Phase 1 Reusable Spell Mechanic Pattern Consolidation

**Current status (2026-11-10):** Phase 1 discovery and approved classification/documentation corrections are complete, pending formal approval. All 969 source-qualified spells are `ANALYZED_COMPLETE`; current reconciled totals are 2,255 occurrences, 7,534 assignments, 53 reusable patterns, 74 unique exceptions, one nonmechanical classification, and 128 active catalog entries across seven families. Phase 2 has not started.

### Current disposition and historical-checkpoint convention

This catalog began as a partial 70-spell consolidation. Its initial definitions, counts, review questions, and chronological batch addenda below are retained as historical checkpoints and are not current recommendations where later approved corrections supersede them. The active CSV catalog, occurrence mapping, crosswalk, count inventory, and latest correction summary govern current classifications. The formerly open SPM-012 classification and R48/U40, R49/U26, U15/U58, and R52/U38 consolidation questions are resolved in the later updates; retired U15, U26, U38, U40, and U58 are historical references only. Current U05, U23/U60, Finger of Death, SPM-022, SPM-060, and SPM-098 classifications are reflected in the final correction updates.

Accepted historical limitations: original fixed selection CSVs for Batches 01-06 are missing and have not been recreated; 259 early-batch prose-mechanic list entries reconcile to 256 surviving ledger occurrences through documented duplicate dispositions SPM-135, SPM-147, and SPM-237; the first 30 records have a completed structural evidence supplement at `SPELL_PHASE_1_EARLY_BATCH_STRUCTURAL_EVIDENCE_SUPPLEMENT_BATCHES_01-04.md`; U41 remains unexplained; the historical 550/552 assignment discrepancy and eight sequence gaps (SPM-269-SPM-274, SPM-557-SPM-558) remain unrecoverable and were not fabricated or renumbered. Source ambiguities and Step 5 creature-statistics, traits, actions, and independent-behavior dependencies remain explicit in the inventories. All spell-native mechanics are analyzed; the deferrals do not mean their spells are unexamined.

`spell-batch-08-ordinals-81-100-working.json` is superseded and non-authoritative. Its historical contents remain unchanged; it must not be used as current evidence or as the source of active assignments.

## Scope and method

Reviewed all 86 existing occurrence rows and their linked evidence summaries in `spell-mechanics-batch-01.json` through `spell-mechanics-batch-03.json`. This work consolidates their classifications only; it does not revise the underlying spell mechanics, prose summaries, evidence locators, dependencies, or ambiguities. The original interim pattern labels remain in `spell-mechanic-occurrences.csv` as `pattern`; each occurrence now also has a stable `occurrenceId` (`SPM-001`–`SPM-086`).

The manual label crosswalk maps each of the 81 original labels to one or more reusable pattern IDs. The resulting occurrence mapping duplicates the original evidence fields on each mapping row so each assignment can be reviewed without losing its original source context.

## Consolidation totals

| Measure | Count |
|---|---:|
| Mechanical families | 7 |
| Reusable patterns | 27 |
| Unique exception patterns | 8 |
| Nonmechanical source-cue classifications | 1 |
| Original occurrence rows | 86 |
| Original occurrence rows mapped at least once | 86 |
| Occurrence-to-pattern assignments | 177 |
| Distinct spells with mapped occurrences | 20 |

The 177 assignments exceed 86 because a source occurrence may contain independent reusable mechanics. Pattern-level occurrence counts sum to 177; deduplicating by `occurrenceId` reconciles to exactly 86 originals. Eight unique exceptions are pattern categories, not a count of source rows: `U04` occurs three times in Linked Glyphs. One of the 86 source rows, Dueling Ground's conditional crown-like visual cue, is classified as nonmechanical because the source states no game-state consequence; it remains preserved as `N01`, so it is included in reconciliation.

## Family catalog and counts

Affected-spell counts are distinct `(source, name)` records within each pattern. They overlap across patterns.

| Family | Theme | Assignment count |
|---|---|---:|
| F1 | Targeting and spatial structure | 33 |
| F2 | Resolution and roll outcomes | 28 |
| F3 | Effects and state changes | 41 |
| F4 | Timing, duration, and lifecycle | 37 |
| F5 | Components, resources, and scaling | 14 |
| F6 | Summoning and spell composition | 13 |
| F7 | Unique exceptions and source-only cues | 11 |
| **Total** |  | **177** |

The complete definitions, spell-specific parameters to retain, and Step 2/3/5 dependencies are in `spell-reusable-pattern-catalog.csv`. Reconciled occurrence and affected-spell counts for each catalog ID are in `spell-pattern-consolidation-counts.csv`.

### F1 — Targeting and spatial structure

| ID | Reusable pattern | Occurrences | Spells |
|---|---|---:|---:|
| R01 | Target eligibility and selection | 10 | 10 |
| R02 | Target cardinality and per-target choice | 10 | 9 |
| R03 | Area geometry, origin, and placement | 8 | 7 |
| R04 | Spatial event trigger and frequency | 5 | 2 |

The shared structure is eligibility, count/choice, spatial form, and event boundary. Preserve each spell's exact visibility/willingness/type/size limits, geometry, origin, and trigger cadence as parameters. Step 2 movement/area concepts and Step 5 creature identities are dependencies where applicable.

### F2 — Resolution and roll outcomes

| ID | Reusable pattern | Occurrences | Spells |
|---|---|---:|---:|
| R05 | Saving throw gate and outcome | 11 | 10 |
| R06 | Repeated saving throw schedule | 5 | 5 |
| R07 | Ability or skill check against DC | 2 | 2 |
| R08 | Attack rolls and projectile sequences | 1 | 1 |
| R09 | Roll modifiers and resolution exceptions | 9 | 7 |

R05 captures save ability/DC dependency and success/failure branching; source-specific half damage, no damage, condition, and follow-up outcomes remain explicit. R06 preserves the exact start/end-turn schedule and per-target success consequence. R08 captures separate attack/projectile resolution. U02/U03 retain the unusual critical-hit and volley-wide attack-roll exceptions as named exceptions rather than treating them as ordinary roll modifiers. These patterns can reuse Step 2 checks, saves, attacks, damage, and roll modifiers when their meanings match.

### F3 — Effects and state changes

| ID | Reusable pattern | Occurrences | Spells |
|---|---|---:|---:|
| R10 | Damage application | 12 | 7 |
| R11 | Condition or status application and exclusion | 8 | 6 |
| R12 | Numeric modifier or benefit | 2 | 2 |
| R13 | Movement restriction or displacement | 4 | 3 |
| R14 | Hit point, temporary hit point, and recovery change | 5 | 4 |
| R15 | Object, environmental, and transformation effect | 6 | 6 |
| R16 | Illusion and perceptual effect | 4 | 4 |

These separate effect payloads from how a spell targets or resolves them. Exact damage types/amounts/repetition, condition duration and exceptions, movement changes, HP attribution, environmental consequences, and perception scope remain spell parameters. Existing Step 2 conditions/status, damage, movement, and HP concepts are relevant; Step 3 item references are dependencies for object effects. U01 distinguishes a specific memory rewrite/substitution from general illusion or perceptual effects.

### F4 — Timing, duration, and lifecycle

| ID | Reusable pattern | Occurrences | Spells |
|---|---|---:|---:|
| R17 | Action economy and event timing | 9 | 8 |
| R18 | Duration, concentration, and persistence | 11 | 7 |
| R19 | Termination, per-target lifecycle, and reapplication | 17 | 12 |

R17 separates reaction, bonus-action, turn-start/end, and other event timing. R18 records duration/concentration/permanent placement. R19 captures target-specific termination, replacement, repeat eligibility, and cooldown. Keep the event and duration distinct even when they occur in one source sentence. Step 2's Action, Status/Concentration, and ending-condition patterns are possible precedents. U05 marks Linked Glyphs' full-duration concentration override as an exception.

### F5 — Components, resources, and scaling

| ID | Reusable pattern | Occurrences | Spells |
|---|---|---:|---:|
| R20 | Material cost and consumption | 3 | 3 |
| R21 | Upcast target-count scaling | 3 | 3 |
| R22 | Upcast effect-magnitude scaling | 4 | 4 |
| R23 | Upcast created-quantity scaling | 2 | 2 |
| R24 | Upcast resource or capacity scaling | 2 | 2 |

Scaling is classified by what changes: target count, effect magnitude/size, created quantity, or resource/capacity. Preserve the threshold, increment, selected effect, and whether another quantity scales. R20 retains cost and consumption independently. Step 3 component/item records are possible references; do not infer item identities from component prose.

### F6 — Summoning and spell composition

| ID | Reusable pattern | Occurrences | Spells |
|---|---|---:|---:|
| R25 | Summon manifestation and eligibility | 2 | 2 |
| R26 | Summoned entity control, choice, and lifecycle | 7 | 1 |
| R27 | Linked or stored spell activation and target routing | 4 | 1 |

R25 covers appearance, space, and eligible identity/type; R26 covers form choices, initiative/control instructions, recasting/replacement, spell-native termination, and slot-level inputs; R27 covers delayed spell storage/linkage/activation/routing. Battle Familiar's monster statistics, form-specific traits/actions, and combat behavior are analyzed and deferred to Step 5; its spell-native selection, initiative instruction, replacement, temporary-HP rule, and scaling input remain in scope. Linked Glyphs' summons/object placement instruction remains a property of the stored spell's activation path. These counts reflect only the first 20 analyzed spells and do not revise the provisional 63-record summoning inventory.

### F7 — Unique exceptions and source-only cues

| ID | Exception | Occurrences | Spells |
|---|---|---:|---:|
| U01 | Cognitive memory replacement | 1 | 1 |
| U02 | Critical-hit damage replacement | 1 | 1 |
| U03 | Attack-roll cascade failure | 1 | 1 |
| U04 | Two-glyph linked trigger architecture | 3 | 1 |
| U05 | Concentration-duration override | 1 | 1 |
| U06 | Existing familiar stat-block conversion | 1 | 1 |
| U07 | Instant-death interception and relocation | 1 | 1 |
| U08 | Rest benefit with reapplication lockout | 1 | 1 |
| N01 | Conditional narrative signifier (nonmechanical) | 1 | 1 |

These are retained separately because the current evidence does not justify folding their distinctive semantics into a broader reusable mechanic without losing a source-defined exception. Each still maps to a broader reusable pattern where appropriate (for example, U02/U03 also map to R09, U06 to R26, and U07 to R13/R14/R19). N01 is explicitly not counted as a mechanical pattern or as one of the eight unique exceptions.

## Reconciliation and preservation

- The crosswalk has one row for each of the 81 original interim labels, with no missing or extra labels.
- All 86 original occurrences have stable IDs and map to at least one catalog row.
- The expanded mapping has 177 rows. No source occurrence is lost when it maps to multiple independent concepts.
- The per-pattern count file's `occurrenceCount` values sum to 177 assignments; deduplicating occurrence IDs yields 86 originals. `affectedSpellCount` is counted distinctly per pattern.
- Every mapping row copies the original label, mechanic text, exact evidence locator, evidence basis, dependency, and ambiguity from `spell-mechanic-occurrences.csv`.
- The original 86 interpretations and three batch evidence files were not changed. Only stable occurrence IDs were added to the occurrence CSV; pattern assignments are separate files.

## Classification questions for review

1. Should U01, U02, U03, U06, U07, and U08 remain named exceptions, or should later full-catalog evidence show they are instances of broader reusable patterns? They remain separate now to avoid flattening distinctive semantics based on only 20 spells.
2. Is U04 best treated as one unique linked-glyph architecture with R27/R04 component patterns, or should future spells establish a reusable persistent trigger-and-stored-effect family?
3. Does R09 appropriately cover ordinary advantage/disadvantage and the generic location for U02/U03 while preserving those exceptions independently?
4. Are R04 (spatial event triggers), R17 (action/turn timing), and R19 (effect termination) sufficiently distinct? Several occurrences intentionally map to more than one because they encode both trigger cadence and lifecycle result.
5. N01 reclassifies the Dueling Ground crown cue from an interim mechanic-pattern label to a preserved nonmechanical source cue, consistent with the prior record analysis that it specifies no game-state outcome. Confirm this disposition during review.
6. R26 and R27 have occurrences concentrated in one spell each. They are retained as reusable structural patterns because the semantics are independently meaningful and likely recur across the in-scope summoning/spell catalog; counts are explicitly limited to the analyzed subset.

No schema design or runtime change is proposed here. This catalog is a Phase 1 research artifact only.

## Cumulative consolidation update - Batches 04-06

The initial 20-spell consolidation remains documented above as a historical checkpoint. Batches 04-06 add 173 occurrence rows and 391 occurrence-to-pattern assignments from the next 50 selected spells. Cumulative reconciliation is 259 source occurrence rows, 568 assignments, and 70 distinct analyzed spells. Assignment counts in `spell-pattern-consolidation-counts.csv` sum to 568; all 259 occurrence IDs appear in the mapping.

The source artifacts already carried R28, R29, and U09 as earlier evidence-based extensions to the provisional seed of 27 reusable patterns and 8 unique exceptions. This update retains those patterns. The cumulative catalog now has 7 families, 35 reusable patterns, 13 unique exceptions, and 1 nonmechanical cue category. Newly added IDs are R30-R35 and U10-U13. The interim source-label count is 183; these labels are preserved as evidence labels, not proposed schema types.

New reusable patterns are bounded resource accumulation/expenditure (R30), linked effect transfer (R31), table-driven conditional outcomes (R32), task assistance with production-time changes (R33), character-level effect scaling (R34), and zero-HP annihilation (R35). New source-specific exceptions are Circle-casting mode (U10), barrier-independent planar rift (U11), remaining-lifespan aging (U12), and no-save death at an HP threshold (U13). R35 is supported by Dark Star and Ravenous Void; creature death and carried-item treatment remain parameterized by the source wording.

Previous exceptions U01-U09 were reviewed against the 50 new spells. None could be consolidated without erasing distinct semantics. In particular, U13 differs from U07's death interception; Circle casting has a separate caster/resource/duration/effect mode; and U11 states barrier traversal that ordinary rift placement/attack patterns do not capture.

The detailed current catalog definitions and dependency notes remain in `spell-reusable-pattern-catalog.csv`; source occurrence mappings and evidence are in `spell-mechanic-occurrences.csv` and `spell-pattern-occurrence-mapping.csv`. Counts are subset counts. No schema design, canonical conversion, or runtime implementation is proposed.

R28's definition now includes fixed damage reduction as well as resistance/immunity, supported by FRHoF Backlash. The reduction amount, triggering reaction, and retaliatory damage remain independent source-specific mechanics; this is a definition refinement, not a new pattern ID.

## Historical audited catalog state at 70 records

The classification-quality audit supersedes the initial 86-occurrence consolidation totals below. The current occurrence ledger covers 70 completed records and contains 265 distinct occurrence rows mapped by 552 assignments. The catalog has 7 families, 38 reusable patterns (R01-R38), 13 unique exception patterns (U01-U13), and one nonmechanical cue (N01). The 185 interim labels are source-specific evidence labels, not the reusable-pattern count. Current per-pattern totals are in `spell-pattern-consolidation-counts.csv`.

R15 is limited to actual entity form or functional-identity transformation. R36 covers object creation, state, position, damage, destruction, and interaction. R37 covers environmental field and hazard changes, including air, light, sound, terrain, ecology, and ignition. R28 covers damage reduction/resistance/immunity; R11 covers condition/status application, prevention, immunity, and removal; R38 covers spellcasting capability restrictions. These boundaries are reflected in the catalog CSV and occurrence crosswalk.

The audited occurrence ledger removes three confirmed duplicate occurrence rows and adds nine missing or separated source-backed outcomes; SPM-165 retains the Wither and Bloom plant effect as a distinct outcome. All three deleted duplicate rows are documented in Discovery Report Section 15. All retained occurrences preserve their source evidence locator and existing IDs. Multi-pattern assignment remains valid when a source occurrence contains independent constituent mechanics, or where a U-pattern records an exceptional architecture in addition to reusable constituent behavior.

At this checkpoint the catalog was partial: 70 of 969 records were analyzed and 899 were unexamined. That status was superseded by the completed record-level analysis and later approved updates documented below. Step 5 creature-specific mechanics remain deferred as documented in the current deferral inventory.

## Superseded Batch 07 snapshot before classification-quality corrections

This snapshot was current before the classification-quality correction section below. It reflects 170 analyzed spell records and the then-current CSV mapping; use the following correction snapshot for current totals. The catalog has 7 families, 40 reusable patterns, 16 unique exceptions, and 1 nonmechanical cue category. Batch 07 added R40 Damage vulnerability; no new unique exception was introduced.

| ID | Reusable or exception pattern | Assignments | Affected spells |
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

Pattern counts are exact totals from spell-pattern-consolidation-counts.csv; evidence and occurrence assignments remain in spell-pattern-occurrence-mapping.csv. The current active occurrence ledger has 434 distinct source-specific interim labels. Historical unused crosswalk labels are retained.

Before the subsequent correction pass, the crosswalk yielded 550 assignments across the pre-batch 265 occurrences, while the prior audit prose stated 552. The then-current cumulative mapping was 1,260 assignments across 561 occurrences; this snapshot is superseded by the following correction section.

## Batch 07 classification-quality correction snapshot

This update supersedes the previous current cumulative table. It reflects 170 analyzed spells, 563 occurrence rows, and 1245 assignments. R27 now covers triggered/stored or proxy-mediated spell delivery; R15 excludes Astral Projection's independently projected body. U17-U19 record source-backed exception architectures. Batch 07 has 298 occurrences and 695 assignments; no additional spell records were analyzed.

| ID | Pattern | Assignments | Affected spells |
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

The historical 552-versus-550 pre-batch assignment discrepancy cannot be reconstructed: the original mapping snapshot is absent, and the duplicate-disposition CSV does not preserve pattern-assignment rows. The current crosswalk reproducibly maps the pre-batch occurrence ledger to 550 assignments. It is not padded to match the historical report. Current cumulative mapping and pattern counts reconcile at 1245.



## Batch 08 progress checkpoint — ordinals 1–20

The first 20 records in the fixed Batch 08 selection have 67 source-backed mechanic occurrences and 141 pattern assignments. The cumulative occurrence ledger has 630 occurrences and 1,386 assignments; all totals reconcile with `spell-pattern-occurrence-mapping.csv`.

New catalog entries:

| ID | Classification | Definition | Batch 08 count |
|---|---|---|---:|
| R41 | Reusable | Create or remove nonliving matter with source-defined kind, quantity, placement, or material limits. | 6 assignments / 3 spells |
| R42 | Reusable | Sense the presence or location of specified entities, substances, conditions, or magical properties and identify source-defined kinds. | 3 assignments / 3 spells |
| U20 | Unique exception | Select whether a created door connects to a new demiplane, the caster's prior demiplane, or another caster's demiplane subject to source-defined knowledge. | 1 assignment / 1 spell |

Classification quality review kept generic event timing under R17 rather than spatial-trigger R04, kept detection distinct from target selection, and did not use U07's interception-and-relocation exception for Death Ward, which has no relocation. Independent supply perishability, light appearance, and prone outcomes have separate occurrence rows. See the batch JSON and occurrence mapping for exact source evidence and dependencies.

Catalog totals are 42 reusable patterns, 20 unique exceptions, and one non-mechanical label across seven families. Batch 08 remains in progress; the remaining 80 selected spells have not been analyzed.
### Batch 08 classification reconciliation update

This update supersedes the preceding Batch 08 catalog totals and affected-pattern assignments. The audit distinguished upcast capacity from created quantity, assigned Create Undead's upcast creature counts to created-quantity scaling, and kept the Death Ward instant-death clause in resolution exceptions rather than spatial triggers or magical suppression. Delayed Blast Fireball's repeated end-turn damage growth does not fit the upcast or bounded-resource patterns, so it is recorded as unique exception U21.

| ID | Classification | Definition | Cumulative assignments / spells |
|---|---|---|---:|
| R41 | Reusable | Create or remove nonliving matter with source-defined kind, quantity, placement, or material limits. | 6 / 3 |
| R42 | Reusable | Sense the presence or location of specified entities, substances, conditions, or magical properties and identify source-defined kinds. | 3 / 3 |
| U20 | Unique exception | Select a new or persistent demiplane destination for the created door under source-defined knowledge conditions. | 1 / 1 |
| U21 | Unique exception | Accumulate damage by a fixed increment at the end of successive turns until a separate trigger detonates the effect. | 1 / 1 |

Current catalog totals: 42 reusable patterns, 21 unique exceptions, and N01, for 64 entries across seven families. The current cumulative occurrence and assignment totals remain 630 and 1,386, respectively. See the CSV count inventory for all pattern totals.
## Batch 08 ordinals 21–40 pattern update

The next 20 spells contribute 92 occurrences and 235 assignments. R43 consolidates the repeated mental command and precise control rules across the three Dominate spells while keeping them distinct from R26's summoned-entity control. U22–U24 retain source-specific patterns for bounded future-question answers, cumulative repeat-casting risk, and thought reading/probing. The catalog now has 43 reusable patterns, 24 unique exceptions, and N01 (68 entries across seven families). Cumulative totals are 722 occurrences and 1,621 assignments.

The CSV catalog and counts are authoritative for exact per-pattern counts. All 92 new occurrences retain individual source locators; the `Earthquake` source's malformed `Ã—` token is recorded literally and not normalized.
## Batch 08 ordinals 41–60 pattern update

The 20 newly reviewed spells contribute 88 occurrences and 211 assignments. They reuse existing patterns except for U25, Divinatory route and path-choice guidance (one occurrence in Find the Path), a unique exception for resolving route choices by shortest/direct criteria without guaranteeing safety. No reusable pattern was added. These records exercise patterns across all seven mechanical families, including target eligibility and choices, save gates, conditions, object/environment changes, timing and termination, upcast scaling, and summon/control boundaries. R19 appears in 25 assignments, R01 in 22, R12 and R17 in 13 each, R05 in 12, and R26 in 10. U25 appears once. All exact affected-spell and occurrence counts are in spell-pattern-consolidation-counts.csv.

Batch 08 now contains 60 completed records. Cumulative discovery totals are 810 occurrences, 1,832 assignments, and 671 interim labels; 230 of 969 records are complete. Find Familiar and Find Steed retain their complete spell-native selection, command, lifecycle, communication, and spell-routing mechanics. Finger of Death's conditional zombie creation and permanent command are also Step 4; referenced creature records and creature-specific statistics/actions/traits/behavior are deferred to Step 5. U25 is recorded in the CSV pattern catalog and count inventory.
## Batch 08 ordinals 61–80 pattern update

The 20 reviewed spells contribute 87 occurrences and 211 assignments. Three new unique exceptions address source mechanics not adequately expressed by existing patterns: U26 daily same-location casting that makes Forbiddance permanent, U27 Geas's commanded service/refrain rule with a daily breach penalty and suicide-command termination, and U28 a planar ruler's authority to veto Gate portal creation. Each pattern affects one spell and has one occurrence. The remaining mechanics reuse existing patterns; no reusable pattern was added.

The batch includes structured character-level scaling, two-choice damage/defense modes, connected cube and cylinder geometries, environmental ignition and visibility, repeated-save tallies, escape and movement constraints, cross-planar portal routing, and spell-native creature transformation/control. Giant Insect creature stat blocks, traits, actions, abilities, and behavior are documented for Step 5, while the spell's choices and command/lifecycle rules stay in Step 4.

Cumulative totals are 897 occurrences, 2,043 assignments, and 757 interim labels; 250 of 969 spells are complete. Catalog totals are 43 reusable patterns, 28 unique exceptions, and N01 (72 entries across seven families). Exact pattern and affected-spell counts are in spell-pattern-consolidation-counts.csv.
## Batch 08 ordinals 81-100 pattern update

The final 20 selected records add 95 occurrences and 240 assignments. No reusable pattern was added. U26 is generalized to repeated daily casting that produces permanent warding after a source-defined period; it now covers Forbiddance and Guards and Wards (2 occurrences / 2 spells). U29, Truth-detection magic reports a compelled signal, captures Glibness's distinct alteration of what truth-detection magic reports (1 occurrence / 1 spell). Catalog classification totals are 43 reusable patterns, 29 unique exceptions, and N01 (73 rows across seven families).

Batch 08 is complete for its fixed 100-record selection: 429 occurrences and 1,038 assignments. The tranche-specific counts are reconciled at 95 occurrences / 240 assignments. However, the mapping CSV currently recovers only 1,733 cumulative assignments (Batch 07: 695; Batch 08: 1,038), while the prior checkpoint plus this tranche implies 2,283. The 550 pre-Batch-07 assignments are absent from remaining occurrence-level files and cannot be regenerated without restoring the prior mapping/crosswalk. Per-pattern cumulative counts are therefore incomplete; do not interpret the current CSV as a complete cumulative catalog count. No inferred legacy assignments were added.
## Targeted cumulative mapping recovery audit

Repository history, reflog, unreachable Git objects, local workspace/temp backups, and the other same-project checkout contained no recoverable pre-Batch-08 mapping/crosswalk. The surviving mapping verifies Batch 07 (695 assignments) and Batch 08 (1,038 assignments), totaling 1,733. Its pattern counts reconcile to those rows. The historical pre-Batch-07 550 assignments are absent at occurrence level; a separate report's 552 remains a distinct, unresolved discrepancy. The current 852-label crosswalk has 174 unmapped labels. See `STEP_4_SPELLS_PHASE_1_DISCOVERY.md` for the recovery evidence, occurrence-ID gaps, and a proposed separately reviewed source-by-source reclassification approach. No legacy assignments were inferred or added.
## Pre-Batch-07 source reclassification - first 50 surviving occurrences

The first 50 ledger rows (SPM-001-SPM-050) were checked against source records. This adds 123 `RECLASSIFIED_FROM_SOURCE` assignments across 49 fully mapped occurrences. U01-U06 are reused where exact catalog semantics apply, including the three U04 Linked Glyphs branches. SPM-012 remains without a matching catalog assignment for Fast Friends' service compulsion; R43 requires a mental link and U27 is Geas-specific. No pattern was added. The cumulative mapping is 1,856 rows (1,733 verified Batch 07-08 plus 123 source-reclassified); pattern counts sum to this verified/reclassified subset. 216 of the 992 ledger rows still have no assignment, including 215 legacy rows outside this pass. The prior 550/552 aggregates are not treated as targets. Exact assignments and the source locators, provenance, corrections, Step 5 boundary, and sequence-gap investigation are in the discovery report and CSV inventories.
## Pre-Batch-07 source reclassification - SPM-051 through SPM-100

The next 50 surviving ledger occurrences are source-reviewed and assigned 145 existing catalog patterns, all with `RECLASSIFIED_FROM_SOURCE` provenance. U06-U09 and N01 apply where their definitions fit; no new pattern was introduced. SPM-012 remains the only unresolved service-compulsion facet in the first 100 rows because this batch provides no comparable source example and the current command/service patterns do not fit its semantics. The mapping now totals 2,001 rows (1,733 verified Batch 07-08 plus 268 reclassified); pattern counts sum to 2,001, while 166 of 992 ledger rows remain unmapped. The historic 550/552 assignment discrepancy remains a comparison only. See the discovery checkpoint for per-pattern assignments, source locators, and outstanding questions.
## Evidence-based legacy reclassification checkpoint - SPM-101 through SPM-152 surviving rows

The 50 next surviving legacy occurrences were source-checked in order and received 92 assignments to existing patterns, except for one evidence-justified addition. R44, **Conditional spell-native creature creation**, is a reusable F3 effect/state pattern supported by Negative Energy Flood SPM-122: a Humanoid killed by the spell rises as a Zombie at the start of the caster's next turn. R26 independently captures the spell-granted 24-hour verbal-command boundary. This is not classified as summoned manifestation. Zombie statistics, traits, actions, and post-command autonomous behavior remain Step 5 dependencies and are fully documented in the creature-reference and deferral inventories.

The assignment mapping and catalog counts now reconcile to 2,093 assignments across 74 catalog patterns. This checkpoint's per-pattern counts and source evidence are in the discovery report and CSV inventories. SPM-150 and SPM-151 remain separate stable rows, partitioned between repeated-save/termination and movement restriction to prevent duplicate effect counting. SPM-114 maps the effect payload separately from the area geometry recorded at SPM-113. The historical aggregate discrepancy, unexplained ID gaps, and SPM-012 service-compulsion question remain open; this pass did not infer historical assignments or force a classification. Phase 1 remains unapproved.
## Evidence-based legacy reclassification checkpoint - SPM-153 through SPM-206 ledger slice

The next 50 ledger rows were source-checked and assigned 118 current catalog mappings. U30, **Compelled reaction attack with fallback**, was added as a unique exception for Antagonize SPM-169. It records the immediate reaction attack and disadvantage fallback; R17 and R09 preserve the independent timing and roll modifier. It remains distinct from R43's mental-link command semantics. Dark Star SPM-179 was corrected to say nonmagical light cannot illuminate the area; the source does not say such light is extinguished. Gravity Fissure SPM-187/188 and Gravity Sinkhole SPM-191 were corrected to Constitution saves and the exact SPM-188 outside-line target. SPM-179 no longer duplicates the Deafened condition recorded at SPM-268.

The mapping and per-pattern counts reconcile to 2,211 assignments across 75 catalog entries. Step 4 spell-native summoning rules remain classified while Reaper Spirit and Homunculus Servant creature statistics, traits, actions, and behavior are deferred to Step 5. SPM-012, the historical 550/552 aggregate discrepancy, and the eight unexplained occurrence-ID gaps remain open. Phase 1 remains unapproved.

## Final legacy recovery catalog update

The source-based recovery is complete for all surviving ledger occurrences. The catalog contains 45 reusable patterns (R01-R45), 31 unique exceptions (U01-U31), and the non-mechanical cue N01, organized into seven families. The occurrence mapping contains 2,364 assignments over 992 surviving occurrence IDs; the consolidated count inventory reconciles to these assignments.

R45, **Compelled service or task obligation**, captures an ongoing caster-requested service/activity duty with source-defined choice, replacement, and release limits. Fast Friends SPM-012 is mapped to R45. Geas SPM-898 remains on its verified U27 assignment; that mapping was not altered. R45 does not absorb R43 mental-link commands or immediate forced actions such as U30.

U31, **Temporal shunt with origin return and memory loss**, preserves Temporal Shunt SPM-217's save-gated removal from the current time, attack/spell consequence, next-turn return placement, and memory loss. It remains a unique exception because the catalog has no reusable temporal transition with that complete lifecycle.

R14's definition now includes prevention of HP recovery in addition to temporary HP changes, restoration, and HP/stability changes. This supports SPM-256 and SPM-259. The source-specific prevention scope remains recorded in each occurrence. No other catalog definition was broadened in this completion pass.

The 550-versus-552 historical assignment totals remain unreconciled with each other. The evidence-based mapping currently has 631 reclassified pre-Batch-07 assignments; historical totals were not used as targets. Eight unexplained sequence gaps remain unfilled, and the three removed-duplicate dispositions remain separate from the 992 surviving occurrences. Phase 1 remains in progress and unapproved.

## Batch 09 catalog update

Batch 09 adds R46 and R47 as reusable patterns, plus unique exceptions U32-U40. R46 represents a spell-established channel for deliberate messages while preserving its source-defined topology and limits. R47 represents selective passage and interaction rules imposed by a spell-created boundary, including direction, eligibility, breach, and termination details. U32-U40 each retain a bounded source mechanic that is not yet supported by a second equivalent occurrence. The current CSV catalog contains 47 reusable patterns, 40 unique exceptions, and N01 (88 entries across seven families). Batch 09 adds 281 occurrence rows and 785 assignments; cumulative totals are 1,273 occurrences and 3,149 assignments. Exact pattern occurrence and affected-spell counts are maintained in `spell-pattern-consolidation-counts.csv`.
## Batch 10 catalog update

Batch 10 adds R48-R49 and U42-U55. R48 captures body-part restoration and integrity outcomes when a creature returns to life; it has 4 assigned occurrences across 3 spells. R49 captures repeated casting at the same location to make an effect permanent; one Teleportation Circle occurrence uses it. U42-U55 preserve bounded mechanics without a second semantically matching occurrence, including Simulacrum's progression/repair rules, Sleep's HP allocation, Slow's delayed spell, Storm of Vengeance's round schedule, Speak with Dead's corpse limits, Suggestion, Time Stop, Tsunami's decay, Borrowed Knowledge, Wish modes/stress, and Dream of the Blue Veil. Exact definitions and source dependencies are in the CSV catalog; cumulative assignment counts are in the count inventory. The catalog totals are 49 reusable patterns, 54 unique exceptions, and N01 (104 entries across seven families).
## Batch 11 catalog update

Batch 11 adds no reusable pattern. U56 captures the unique reaction-triggered capture of a dying humanoid soul in a cage, prevention of revival while trapped, and up to six uses across distinct benefits. U57 captures Create Homunculus's caster-linked death and Hit-Dice-funded, temporary transfer of vitality. Both retain Step 2 death/HP dependencies and Step 5 creature-stat dependencies as specified in the CSV. U41 remains undocumented in all available artifact and Git history inspected for this batch; intentional reservation versus lost definition cannot be determined, so the gap is preserved. R48/U40 and R49/U26 remain open consolidation questions.

The catalog now contains 49 reusable patterns, 56 unique exceptions (U01-U40 and U42-U57), and N01, totaling 106 entries across seven families. Batch 11 adds 124 occurrences and 681 pattern assignments; cumulative occurrence and assignment counts are in the discovery report and count inventory.

### Batch 12 partial checkpoint � XGE ordinals 1�8

No catalog definitions changed. Wall of Sand, Wall of Water, Warding Wind, Watery Sphere, Whirlwind, Word of Radiance, Wrath of Nature, and Zephyr Strike add 61 assignments to existing patterns. Updated per-pattern totals are maintained in `spell-pattern-consolidation-counts.csv`. The remaining 92 Batch 12 selections are still unexamined for persisted occurrence accounting.

### Batch 12 progress checkpoint � XPHB ordinals 9�33

No catalog entry was added or redefined. These records add 172 assignments to existing patterns. Creature references and Step 5 deferrals are recorded by source locator in the supporting CSV inventories. Batch 12 has 33/100 selections persisted; the remaining 67 are outside this checkpoint. Exact pattern totals are in `spell-pattern-consolidation-counts.csv`.

Batch 12 source comparison retained source-specific XPHB and PHB behavior separately. Differences in Alter Self, Animal Shapes, Animate Dead, Animate Objects, Antimagic Field and Awaken are documented in the discovery report and occurrence-level ambiguity fields. No cross-version merging or new pattern was made.

### Batch 12 progress checkpoint — XPHB ordinals 34–58


The 25 records reuse the existing pattern catalog; no entry or definition was added. Six mismatched provisional assignments were removed after semantic review. Source-version differences for six PHB/XPHB reprints are recorded in the discovery report and affected occurrences. Beast Sense's creature-sense dependency remains assigned to Step 5 while the spell's perception link stays Step 4. Updated pattern totals are in `spell-pattern-consolidation-counts.csv`.

### Batch 12 progress checkpoint — XPHB ordinals 59–83

The 25 records add 171 assignments to existing patterns; no catalog entry or definition changed. The review reuses R46 for deliberate question-and-answer contact, R25 for source-described Conjure manifestations, and existing area, timing, save, damage, lifecycle, and scaling patterns for spell-native effects. Creature statistics are not inferred where the XPHB Conjure versions cite no stat block. Clone remains a creature-data dependency because its created duplicate copies the source creature's abilities. Per-pattern occurrence and affected-spell counts are reconciled in spell-pattern-consolidation-counts.csv.

Assignment review excluded target-count R02 from records that specify no target-count choice, and excluded area-geometry/command-control R03/R26 from Conjure Fey's spirit placement and teleportation. Contact Other Plane uses R46 for bounded two-way inquiry; no new pattern was required.

### Batch 12 completion update — XPHB ordinals 84–100

Batch 12's final 17 records add 98 assignments to existing patterns and U58. U58 captures the XPHB Counterspell reaction/save interruption that expends the caster's action while preserving the spell slot. Its boundary excludes generic save outcomes and ongoing spell suppression. The CSV catalog and reconciled count inventory contain the definition and exact counts. Create Undead spell-native mechanics remain in Step 4; referenced XMM creature statistics, traits, actions, and behavior remain deferred to Step 5.

The fixed Batch 12 selection is complete: 100 records, 100 analyzed-complete status rows, 100 occurrence clusters, and 681 assignments total across the batch. The cumulative inventory contains 1,803 occurrences and 5,301 assignments. U41 remains an unexplained gap; no IDs were renumbered. Phase 1 remains unapproved.

### Batch 13 checkpoint - ordinals 1-25

Batch 13 adds 159 assignments for its first 25 selected records. U59 records Dream's failed-save rest-benefit denial as a distinct outcome from awakening damage; it is applied to both XPHB Dream and the source-evidenced PHB occurrence SPM-703, whose earlier classification omitted that mechanic. U60 captures XPHB Divination's cumulative chance of receiving no answer, distinct from PHB Divination's random-reading outcome under U23. Both exceptions preserve their Step 2 dependencies and exact source evidence. No later Batch 13 ordinals are analyzed.

The cumulative catalog now contains 49 reusable patterns, 59 unique exceptions (U01-U40 and U42-U60), and N01: 109 entries across seven families. After the first 25 Batch 13 records, cumulative coverage is 695 of 969 spells, with 1,828 occurrence IDs and 5,461 assignments. Batch 13 ordinals 1-25 are complete; ordinals 26-100 remain unprocessed.


### Batch 13 checkpoint - ordinals 26-50

U61, a unique exception for verbal orders to a conditionally animated creature, was added from Finger of Death evidence. The 25 source occurrences map to 158 assignments. R06 is reused for Evard's Black Tentacles repeated save schedule; its damage occurs on a failed save, not automatically for an already-restrained creature. R04 is not used for Ensnaring Strike's weapon-hit trigger. The updated per-pattern occurrence and affected-spell totals are in `spell-pattern-consolidation-counts.csv`. Batch 13 ordinals 1-50 are persisted; ordinals 51-100 remain unexamined.


The cumulative catalog now contains 49 reusable patterns, 60 unique exceptions (U01-U40 and U42-U61), and N01: 110 entries across seven families. SPM-820 (PHB Finger of Death) retains its earlier R25/R26 assignment pending a separate legacy correction review; its source wording also describes conditional animation and permanent verbal command, which may map with U61.


### Batch 13 checkpoint - ordinals 51-75

No catalog definitions changed. The 25 source occurrences add 187 assignments across 35 existing catalog entries. R45 covers Geas's service obligation; R27 and R24 cover Glyph of Warding's trigger-mediated spell delivery and stored-spell capacity, respectively. Gate reuses U28 for planar-authority veto; Glibness reuses U29 for truth-detection magic. Giant Insect spell-native control remains R26; creature-specific stat-block scaling and actions are Step 5 deferrals. Grasping Vine remains a Step 4 spell effect with unresolved creature-entity boundary and no inferred stat block. Per-pattern counts are reconciled in `spell-pattern-consolidation-counts.csv`. Batch 13 ordinals 1-75 are persisted; ordinals 76-100 remain unexamined.


### Batch 13 completion - ordinals 76-100

The final 25 source occurrences add 183 assignments across 32 existing catalog entries; no pattern or exception definition changed. U26 is reused for Guards and Wards repeated-casting permanence. Hallow uses existing condition, barrier, environmental, resistance/vulnerability and communication concepts. Guardian of Faith's spell-defined appearance/trigger remain Step 4 with no inferred monster block. Counts and affected-spell totals are reconciled in `spell-pattern-consolidation-counts.csv`. Batch 13 is complete; Phase 1 remains unapproved.

### Batch 14 checkpoint - ordinals 1-25

The first 25 records in the fixed Batch 14 selection reuse existing catalog entries; no pattern or exception definition changed. They add 145 assignments across the existing patterns. U32 captures Legend Lore's bounded legendary-lore result, and U33 captures Secret Chest's delayed cumulative-loss procedure. Insect Plague is classified as a spell-native area hazard rather than creature summoning; no creature statistics or behavior are inferred. Updated per-pattern occurrence and affected-spell counts are in `spell-pattern-consolidation-counts.csv`. Batch 14 ordinals 26-100 remain unexamined.


### Batch 14 checkpoint - ordinals 26-50

R50, **Automatic hit outcome**, separates Magic Missile's no-attack-roll/no-save strikes from attack-roll pattern R08; projectile quantity, target allocation and damage remain separately classified. U62 records Mage Hand's bounded spectral proxy; U63 Mind Blank's compound mental/remote-observation ward; U64 Mirror Image's hit-triggered, die-based duplicate redirection; and U65 Mislead's sensory projection through an illusory double. Each is limited to source-defined behavior and does not imply creature statistics. The 25 records add 140 assignments after three evidence-backed overassignments were removed; the updated cumulative pattern counts are in the CSV inventory.

At Batch 14 ordinal 50, the catalog has 50 reusable patterns, 64 unique exceptions (U01-U40 and U42-U65), and N01, for 115 entries across seven families. Cumulative occurrence and assignment totals are 1,953 and 6,274. U41 remains an unexplained gap; no catalog IDs were renumbered. Phase 1 remains in progress and unapproved.

## Additions through Batch 14 ordinal 75

| ID | Family | Reusable pattern | Boundary |
| --- | --- | --- | --- |
| R51 | F3 | Divination targeting and remote-sensing ward | Record whether the ward blocks targetability, sensor passage/appearance, or remote perception; these are related but distinct effects. |
| R52 | F3 | Tracking and trace concealment | Preserve physical trace suppression, tracking limits and whether magical tracking is explicitly allowed or addressed. Do not infer a magical-tracking exception from silence. |
| U66 | F7 | Creature-type masking and object false-aura illusion | A perceived/type-treatment illusion and object aura misrepresentation; it does not transform the creature or object. Source-defined repeated-casting permanence remains a parameter. |

Batch 14 adds assignments to R51, R52 and U66. R52 is intentionally not consolidated with U38 while U38's express magical-tracking exception is absent from the XPHB Pass without Trace text. U66 remains distinct from R15 because Mask changes how magical effects treat the target without changing actual form/type. R51 applies only to supported Divination ward effects; it does not absorb all Private Sanctum property choices.
## Additions through Batch 14 completion

| ID | Family | Pattern | Boundary |
| --- | --- | --- | --- |
| U67 | F7 | Bounded minor-magic option menu and concurrent effect cap | Preserve Prestidigitation's distinct option payloads and the cap on simultaneous noninstantaneous effects. |
| U68 | F7 | Ordered seven-layer prismatic barrier | Preserve ordered traversal, distinct per-layer payload and crossing rules, and each layer's destruction conditions. |
| U69 | F7 | Triggered scripted illusion with dormant reactivation | Keep the local sensory trigger, bounded performance, recognition interaction, and 10-minute dormant cycle. |
| U70 | F7 | Timed body-part regeneration | Keep timed regrowth distinct from revival-time body-part restoration (R48). |

R28 was clarified to accept fixed or rolled damage reduction because XPHB Resistance reduces one eligible damage instance by 1d4. R48 and U40 remain separate pending the documented consolidation decision. R32 applies to Prismatic Spray's random ray table; it was not extended to the nonrandom ordered Prismatic Wall layer sequence, which uses U68.

### U71 - Ability-modifier-capped exploding damage dice

Sorcerous Burst has a source-defined recursive maximum-result trigger: each damage d8 showing 8 permits an additional d8, with the number of added dice capped by the spellcasting ability modifier. The effect is not ordinary upcast or character-level scaling; the per-cast ability-modifier cap is part of this unique exception. Source: XPHB $.spell[315].entries[1].


### U72 - Creature-copy creation from a selected source stat block

Simulacrum creates a creature copy of a caster-selected Beast or Humanoid and applies source-defined copied-stat, Construct, control, rest/progression, repair, and lifecycle rules. Keep these spell-native procedures in Step 4; defer the copied source stat block and creature-specific traits/actions to Step 5. Source: XPHB $.spell[311].entries[0..3].

### U73 - Temporary immunity to a specifically named spell

Shield grants no-damage protection from Magic Missile for its reaction duration. This source-specific immunity is distinct from resistance or immunity to a general damage type under R28. Source: XPHB $.spell[304].time[0] and $.spell[304].entries[0].


## Batch 15 ordinal 26–50 count refresh

No reusable pattern definition or ID changed. The catalog now contains 126 entries across seven families: 52 reusable R-patterns, 73 unique U-patterns (U01–U40 and U42–U74), and N01. U74 is the source-backed plant animation/task-direction exception; U41 remains absent. The consolidated occurrence-count inventory was regenerated from the complete occurrence mapping: cumulative reconciliation is 2063 occurrences and 6950 assignments. This segment adds 35 occurrences and 164 assignments; the per-pattern assignment contributions are:

| Pattern | New assignments |
| --- | ---: |
| R01 | 22 |
| R02 | 3 |
| R03 | 8 |
| R04 | 4 |
| R05 | 6 |
| R07 | 1 |
| R08 | 4 |
| R10 | 8 |
| R11 | 6 |
| R12 | 2 |
| R13 | 7 |
| R15 | 1 |
| R16 | 1 |
| R17 | 23 |
| R18 | 13 |
| R19 | 3 |
| R20 | 11 |
| R21 | 1 |
| R22 | 3 |
| R25 | 9 |
| R26 | 9 |
| R28 | 1 |
| R34 | 1 |
| R36 | 3 |
| R37 | 6 |
| R41 | 1 |
| R46 | 3 |
| U45 | 1 |
| U46 | 1 |
| U48 | 1 |
| U74 | 1 |

See spell-pattern-consolidation-counts.csv for cumulative occurrences and affected source-qualified spell counts. Phase 1 remains in progress and unapproved.


## Batch 15 ordinal 51–75 count refresh

The catalog now contains 127 entries across seven families: 52 reusable R-patterns, 74 unique U-patterns (including U74 and new U75; U41 remains absent), and N01. U75 records object-to-creature transformation with expiring caster control, distinct from summoning and selected-creature copying. This segment adds 80 occurrences and 238 assignments; cumulative reconciliation is 2143 occurrences and 7188 assignments. New assignment counts by pattern:

| Pattern | New assignments |
| --- | ---: |
| R01 | 18 |
| R02 | 6 |
| R03 | 13 |
| R04 | 2 |
| R05 | 18 |
| R06 | 3 |
| R07 | 1 |
| R08 | 3 |
| R09 | 4 |
| R10 | 11 |
| R11 | 12 |
| R12 | 5 |
| R13 | 14 |
| R14 | 3 |
| R15 | 7 |
| R16 | 1 |
| R17 | 14 |
| R18 | 19 |
| R19 | 21 |
| R20 | 7 |
| R21 | 1 |
| R22 | 2 |
| R27 | 2 |
| R32 | 5 |
| R34 | 4 |
| R36 | 15 |
| R37 | 9 |
| R39 | 1 |
| R41 | 3 |
| R42 | 4 |
| R46 | 3 |
| R48 | 2 |
| R49 | 1 |
| U49 | 2 |
| U67 | 1 |
| U75 | 1 |

Cumulative pattern counts and source-qualified affected-spell totals are in spell-pattern-consolidation-counts.csv. Phase 1 remains in progress and unapproved.


## Batch 15 ordinal 76-99 catalog additions and count refresh

| ID | Pattern | Definition | Dependency |
| --- | --- | --- | --- |
| U76 | Eligibility-gated feat replacement | Replace one selected feat with another eligible feat; remove former benefits, grant new benefits, and preserve the prerequisite exclusion. | Step 8 feat/feature identity and eligibility. |
| U77 | Recent event die-roll redo with chosen result | Reroll one die roll from the last round, choose Advantage or Disadvantage, then choose the original or new result. | Step 2 roll history and reroll resolution. |
| U78 | Prepared sanctuary teleportation | Teleport a bounded group to a previously prepared sanctuary; use nearest unoccupied space and no effect if none was prepared. | Step 2 prepared destinations and spatial occupancy. |
| U79 | Save-gated truthful-speech compulsion with awareness | A failed save prevents deliberate lies while targets remain aware/evasive and caster knows save outcomes. | Step 2 speech and Charisma saves. |
| U80 | Bounded spell or magical-effect immunity grant | Grant temporary immunity to one selected spell or magical effect, distinct from damage-type or spell-damage immunity. | Step 2 magical effects and spell interactions. |

The catalog now contains 132 entries across seven families: 52 reusable R-patterns, 79 unique U-patterns (U41 remains absent), and N01. This segment adds 74 occurrences and 229 assignments; Batch 15 added 74 occurrences and 229 assignments; after the approved targeted corrections (net minus 2 assignments), cumulative reconciliation is 2217 surviving occurrences and 7415 assignments. Cumulative pattern counts and source-qualified affected-spell totals are in spell-pattern-consolidation-counts.csv. The full 969-spell status inventory has 969 complete records and 0 remaining. Phase 1 remains in progress and unapproved.


## Approved targeted classification correction update

U05 is limited to stored-spell post-activation concentration/duration overrides. SPM-1742 and SPM-1780 use U60 for the cumulative no-answer outcome; U23 remains for random-reading risk. PHB Finger of Death SPM-820 maps to R17, R44, and U61, preserving the permanent control duration; XPHB SPM-1862 remains unchanged. Counts now reconcile to 2217 occurrences and 7415 assignments; the catalog remains at 132 entries across seven families.
## Approved pattern consolidation update

The four approved consolidations are now reflected in active assignments and counts. U40 was retired into R48; U26 into R49; U15 and U58 into reusable R53; and U38 into R52. R49 now records casting schedule, location, final-cast component consumption, resulting duration, and dispelling/termination conditions. R52 explicitly preserves whether magical tracking is addressed and does not infer an effect from silence. R53 represents failed-save spell interruption that wastes the casting action while preserving a spell slot; its source-specific trigger and eligibility remain parameters. PHB Counterspell is not assigned R53.

Historical reconciliation before the approved early-batch occurrence correction: 969/969 spells complete, 2,255 occurrences, and 7,537 assignments. The subsequent correction removed three duplicate assignments, yielding the current 7,534. The active catalog remains 128 entries across seven families: 53 reusable patterns, 74 unique exceptions, and one nonmechanical classification. Retired IDs U15, U26, U38, U40, and U58 remain only in historical discussion/audit context and are excluded from active catalog, mapping, crosswalk, and counts. Phase 1 is complete pending formal approval; Phase 2 has not started.

## Approved early-batch occurrence correction update

SPM-022 now uses the 1-action and 60-foot source-root facts for Jim's Glowing Coin placement and states any spot within range; R36 and the separate SPM-264 Light effect remain. SPM-060 now records Detonate's qualifying object damage as the explosion's 10d10 Fire damage and maps to R01/R10/R36; SPM-265/R37 remains the separate flammable-object ignition. SPM-098 is narrowed to Illusory Dragon manifestation, placement, space, duration, and illusion properties; R11/R28 are removed there while SPM-099/R28 and SPM-263/R11 preserve the distinct immunity mechanics. SPM-038 and its R18/U05 assignments remain unchanged, including the unresolved concentration interaction.

The ledger remains at 2,255 occurrences. Removing one duplicate assignment each from R11, R28, and R37 produces the current 7,534 assignments. Pattern occurrence counts are now R11=362, R28=71, and R37=263; affected-spell counts remain unchanged. The active catalog stays at 128 entries (53 reusable, 74 unique exceptions, one nonmechanical classification). No pattern definition changed.
