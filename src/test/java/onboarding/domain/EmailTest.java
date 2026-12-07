package onboarding.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class EmailTest {

    @Test
    void normalisesCaseAndWhitespace() {
        assertEquals(new Email("a@b.com"), new Email("  A@B.COM "));
    }

    @Test
    void rejectsBlankAndMalformed() {
        assertThrows(IllegalArgumentException.class, () -> new Email(null));
        assertThrows(IllegalArgumentException.class, () -> new Email("  "));
        assertThrows(IllegalArgumentException.class, () -> new Email("no-at-sign"));
        assertThrows(IllegalArgumentException.class, () -> new Email("a@b"));
    }
}
