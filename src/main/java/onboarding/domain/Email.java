package onboarding.domain;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Worked example of a value object: immutable, validated on creation,
 * equality by value. Use it as the model for the other domain classes.
 */
public final class Email {
    private static final Pattern SIMPLE = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final String value;

    public Email(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("Email must not be blank");
        }
        String normalised = raw.trim().toLowerCase(Locale.ROOT);
        if (!SIMPLE.matcher(normalised).matches()) {
            throw new IllegalArgumentException("Invalid email: " + raw);
        }
        this.value = normalised;
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Email other && value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return value;
    }
}
