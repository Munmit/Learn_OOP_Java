# Migration (Day 2 afternoon)

Read `data/legacy_clients.csv` -> transform -> validate with `RuleEngine` -> load valid rows -> write `rejects.csv` with a reason per bad row.

Finish with a reconciliation: `source rows = loaded + rejected`. If that doesn't hold, you have a bug.
