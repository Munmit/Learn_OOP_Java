package onboarding.validation;

import java.util.Optional;
import onboarding.domain.Client;

/** Worked example of a rule. Add: AdultOnlyRule, UniqueEmailRule, RegistrationNumberFormatRule... */
public class NameNotBlankRule implements ValidationRule<Client> {
    @Override
    public Optional<String> check(Client client) {
        if (client.name() == null || client.name().isBlank()) {
            return Optional.of("Name must not be blank");
        }
        return Optional.empty();
    }
}
