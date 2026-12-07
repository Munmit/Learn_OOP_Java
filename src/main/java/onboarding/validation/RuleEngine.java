package onboarding.validation;

import java.util.ArrayList;
import java.util.List;

/** Runs every rule and collects ALL failures (not just the first), so the rejects report can list every reason. */
public class RuleEngine<T> {
    private final List<ValidationRule<T>> rules;

    public RuleEngine(List<ValidationRule<T>> rules) {
        this.rules = List.copyOf(rules); // defensive copy
    }

    public List<String> validate(T candidate) {
        List<String> errors = new ArrayList<>();
        for (ValidationRule<T> rule : rules) {
            rule.check(candidate).ifPresent(errors::add);
        }
        return errors;
    }
}
