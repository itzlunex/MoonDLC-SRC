package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import java.util.List;

public class ChoiceParameterValidator implements ParameterValidator {
    public final String[] parts;
    public final String text;

    public ChoiceParameterValidator(ParameterBuilder parameterBuilder, String[] parts, String text) {
        this.parts = parts;
        this.text = text;
    }

    @Override
    public CommandResult validate(String value) {
        for (String text : this.parts) {
            if (text.equalsIgnoreCase(value)) {
                return CommandResult.success(value);
            }
        }

        return CommandResult.computeCommandErrorResult("Expected one of: " + this.text);
    }

    @Override
    public List suggestions(String text) {
        return Arrays.stream(this.parts).filter(s -> ChoiceParameterValidator.id_8803(text, s)).toList();
    }

    private static boolean id_8803(String text, String s) {
        return s.toLowerCase().startsWith(text.toLowerCase());
    }
}
