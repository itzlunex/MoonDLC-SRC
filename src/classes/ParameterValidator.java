package us.m0vy.moondlc.m0vyguard;

import java.util.Collections;
import java.util.List;

@FunctionalInterface
public interface ParameterValidator {
    CommandResult validate(String text);

    default List<String> suggestions(String text) {
        return Collections.emptyList();
    }
}
