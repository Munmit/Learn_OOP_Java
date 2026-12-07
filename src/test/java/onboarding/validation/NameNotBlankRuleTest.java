package onboarding.validation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import onboarding.domain.Email;
import onboarding.domain.Individual;
import org.junit.jupiter.api.Test;

class NameNotBlankRuleTest {

    @Test
    void passesForNormalName() {
        var client = new Individual("Ada", new Email("ada@example.com"), LocalDate.of(1990, 1, 1));
        assertTrue(new NameNotBlankRule().check(client).isEmpty());
    }

    // TODO (Day 1): write the failing tests FIRST for the rules you add, e.g.
    //  - blank name is reported
    //  - client under 18 is reported
    //  - RuleEngine returns ALL errors when several rules fail
}
