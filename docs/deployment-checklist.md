# Deployment readiness checklist

- [ ] Build green on main, all tests pass
- [ ] No open critical/high defects
- [ ] UAT signed off
- [ ] Config and secrets stored outside the code (env vars / secrets manager)
- [ ] Database migration scripts reviewed and tested on a copy
- [ ] Rollback plan agreed and tested
- [ ] Monitoring and alerts in place
- [ ] Stakeholders informed of the deployment window
- [ ] Post-deployment smoke tests defined
