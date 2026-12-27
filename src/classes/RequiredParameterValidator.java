package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public class RequiredParameterValidator implements ParameterValidator {
    public final ParameterValidator parameterValidator;
    public final ParameterBuilder parameterBuilder;

    public RequiredParameterValidator(ParameterBuilder parameterBuilder, ParameterValidator validator2) {
        this.parameterBuilder = parameterBuilder;
        this.parameterValidator = validator2;
    }

    @Override
    public CommandResult validate(String text) {
        return this.parameterValidator.validate(text);
    }

    @Override
    public List suggestions(String text) {
        String text2 = text.toLowerCase();
        return this.parameterBuilder.strings.stream().filter(s -> RequiredParameterValidator.id_8783(text2, s)).toList();
    }

    private static boolean id_8783(String text, String s) {
        return s.toLowerCase().startsWith(text);
    }
}
