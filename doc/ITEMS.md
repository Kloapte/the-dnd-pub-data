# Equipment Item API

The read-only Equipment Foundation API serves the approved canonical datasets from `normalized/equipment/`:

| Dataset | Records | Collection endpoint | Exact ID endpoint | Exact name endpoint |
| --- | ---: | --- | --- | --- |
| Items | 636 | `/api/items` | `/api/items/{id}` | `/api/items/name/{name}` |
| Item Properties | 25 | `/api/item-properties` | `/api/item-properties/{id}` | `/api/item-properties/name/{name}` |
| Item Masteries | 8 | `/api/item-masteries` | `/api/item-masteries/{id}` | `/api/item-masteries/name/{name}` |

IDs remain source-qualified, so editions and source-specific versions are independently retrievable. Collection results preserve canonical dataset order. A lookup with an unknown ID returns HTTP 404; name lookup returns every exact match.

The service loads canonical records only. It does not read 5eTools source entries, interpret mechanics, or execute game rules. Item Properties and Item Masteries use typed, bounded mechanic DTO variants. Item records use typed DTOs for identity, source metadata, price, weight, dimensions, category, armor, weapons and their Item Property/Item Mastery/ammunition references, capacity, and light emissions. The remaining schema-defined heterogeneous Item mechanic structures are retained as Jackson JSON nodes so the current approved variants round-trip without loss. These fields are passed through unchanged and are not evaluated; dedicated Java DTO variants for all nested Item mechanic definitions remain a Phase 6 limitation.

Canonical schemas remain the structural authority. This integration does not change normalized datasets or schema contracts.
