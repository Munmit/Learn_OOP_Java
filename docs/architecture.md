# Architecture

```mermaid
flowchart LR
    User[Onboarding officer] -->|REST/JSON| API[Onboarding API<br/>Spring Boot]
    API --> DB[(Database<br/>H2 now, RDS later)]
    API -->|HTTPS| KYC[External KYC check<br/>mocked]
    CSV[Legacy CSV] --> MIG[Migration job]
    MIG --> API
    MIG --> REJ[rejects.csv]
```

## Notes to expand
- Responsibilities of each component
- What happens when the KYC call is slow or down
- Where it would run on AWS (ALB -> ECS -> RDS, Secrets Manager, IAM roles, security groups)
