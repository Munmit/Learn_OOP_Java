package onboarding.validation;

import java.util.Optional;

/**
 * Strategy pattern: one small class per business rule.
 * Returns an error message if the rule is broken, or empty if it passes.
 */
@FunctionalInterface
public interface ValidationRule<T> {
    Optional<String> check(T candidate);
}
