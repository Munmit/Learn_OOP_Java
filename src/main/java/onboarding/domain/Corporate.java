package onboarding.domain;

public class Corporate extends Client {
    private final String registrationNumber;

    public Corporate(String name, Email email, String registrationNumber) {
        super(name, email);
        // TODO: registration number is mandatory for corporates. Why does this belong here and not in Client?
        this.registrationNumber = registrationNumber;
    }

    public String registrationNumber() {
        return registrationNumber;
    }

    @Override
    public String type() {
        return "CORPORATE";
    }
}
