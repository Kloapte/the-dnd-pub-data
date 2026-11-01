# Item duplicate source portions

This register identifies source portions that add no information beyond a named canonical representation. Distinct source-edition Item identities are retained even when their entries are similar; similarity alone is not a duplicate disposition.

## Full-catalog audit status

The full-catalog identity and source-portion audit is complete for the 636 Step 3 Items. No duplicate canonical identities were found. Distinct source-edition Item identities remain separate; only individually verified repeated portions are listed below with exact locators and represented targets.

## Interpreted Item batch: ammunition

| Source identity | Source locator | Repeated portion | Represented canonical record |
|---|---|---|---|
| Arrow (XPHB) | `items-base.json $.baseitem[5].entries[0]` | Ammunition use, expenditure, drawing, free-hand requirement, and recovery fraction repeat the XPHB Ammunition property definition. The property source's recovery duration and round-down detail remain separately documented as unsupported. | `item-property:xphb:ammunition` |
| Arrows (20) (XPHB) | `items-base.json $.baseitem[7].entries[0]` | Ammunition use, expenditure, drawing, free-hand requirement, and recovery fraction repeat the XPHB Ammunition property definition. The property source's recovery duration and round-down detail remain separately documented as unsupported. | `item-property:xphb:ammunition` |
| Needle (XPHB) | `items-base.json $.baseitem[135].entries[0]` | Ammunition use, expenditure, drawing, free-hand requirement, and recovery fraction repeat the XPHB Ammunition property definition. | `item-property:xphb:ammunition` |
| Needles (50) (XPHB) | `items-base.json $.baseitem[136].entries[0]` | Ammunition use, expenditure, drawing, free-hand requirement, and recovery fraction repeat the XPHB Ammunition property definition. | `item-property:xphb:ammunition` |
| Bolt (XPHB) | `items-base.json $.baseitem[21].entries[0]` | Ammunition use, expenditure, drawing, free-hand requirement, and recovery fraction repeat the XPHB Ammunition property definition. | `item-property:xphb:ammunition` |
| Bolts (20) (XPHB) | `items-base.json $.baseitem[22].entries[0]` | Ammunition use, expenditure, drawing, free-hand requirement, and recovery fraction repeat the XPHB Ammunition property definition. | `item-property:xphb:ammunition` |


| Firearm Bullets (10) (XPHB) | `items-base.json $.baseitem[60].entries[0]` | The package repeats the Firearm Bullet destruction-on-use rule | `item:xphb:firearm-bullet` owns the shared source-supported destruction mechanic; the package contents retain their ten-bullet capacity. |

| Caltrops (bag of 20) (PHB) | `items.json $.item[346].entries[0]` | Repeats the PHB Caltrop area/save/stop/damage/avoidance/speed-reduction procedure at `items.json $.item[344].entries[0]` | The same source procedure is represented on `item:phb:caltrop`; the bag-of-20 Item retains its independently usable source mechanics. |
