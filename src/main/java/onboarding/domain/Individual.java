package onboarding.domain;

import java.time.LocalDate;

public class Individual extends Client {
    private final LocalDate dateOfBirth;

    public Individual(String name, Email email, LocalDate dateOfBirth) {
        super(name, email);
        // TODO: what makes a date of birth invalid? (future date, absurdly old, null)
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDate dateOfBirth() {
        return dateOfBirth;
    }

    @Override
    public String type() {
        return "INDIVIDUAL";
    }
}
