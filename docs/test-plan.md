# SIT / UAT test plan

## SIT (system integration testing)
| ID | Scenario | Steps | Expected | Status |
|---|---|---|---|---|
| SIT-01 | API creates client and persists it | POST then GET | 201, then 200 with same data | |
| SIT-02 | Migration reconciles | Run migration on sample CSV | loaded + rejected = 12 | |

## UAT (user acceptance testing)
| ID | Story | Scenario | Expected | Signed off by |
|---|---|---|---|---|
| UAT-01 | US-01 | Officer onboards a new individual | Client appears with correct details | |

## Entry / exit criteria
- Entry: build green, test data loaded
- Exit: no open critical/high defects, all UAT scenarios passed
