# Requirements

## Context
The company is replacing a spreadsheet-based client system. We need to onboard clients through an API and migrate the legacy data.

## Business goals
1. Single source of truth for client records
2. No invalid clients enter the new system
3. Every legacy row is accounted for (loaded or rejected, with a reason)

## In scope
- Create and fetch clients (individual and corporate)
- Migrate `data/legacy_clients.csv`
- Rejects report

## Out of scope (for now)
- Authentication, UI, real external KYC integration

## Assumptions / open questions
- [ ] What is the minimum client age?
- [ ] Is email the unique key, or legacy_id?
- [ ] What should happen to duplicates: skip, merge, or reject?
