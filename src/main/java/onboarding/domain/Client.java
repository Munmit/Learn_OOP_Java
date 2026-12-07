package onboarding.domain;

/**
 * Base type for anything we onboard.
 * TODO (Day 1): decide what must be true for EVERY client (invariants),
 * enforce it in the constructor, and write the tests first.
 */
public abstract class Client {
    private final String name;
    private final Email email;

    protected Client(String name, Email email) {
        // TODO: reject null/blank name, null email
        this.name = name;
        this.email = email;
    }

    public String name() {
        return name;
    }

    public Email email() {
        return email;
    }

    /** Each subtype says what kind of client it is, e.g. "INDIVIDUAL". */
    public abstract String type();
}
