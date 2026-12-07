# Edge-case catalogue

| # | Area | Edge case | Expected behaviour | Covered by test? |
|---|---|---|---|---|
| 1 | Name | null, blank, only whitespace | Rejected | |
| 2 | Email | missing @, no domain, uppercase, trailing spaces | Rejected / normalised | |
| 3 | Email | duplicate across rows | Per requirements decision | |
| 4 | DOB | future date, under minimum age, absurdly old, null | Rejected | |
| 5 | DOB | mixed date formats in CSV (`14/08/1980`) | Parsed or rejected with reason | |
| 6 | Type | unknown type (`PERSON`) | Rejected with reason | |
| 7 | Corporate | missing registration number | Rejected | |
| 8 | Migration | empty file, header only, extra columns | Defined behaviour | |
| 9 | Migration | failure halfway through | No partial load (or defined recovery) | |
| 10 | API | external check times out | Defined retry / failure response | |
| 11 | API | same request sent twice | Idempotent or 409 | |
