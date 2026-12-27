package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import us.movy.moondlc.Moondlc;

public class ParameterBuilder {
    private final String name;
    private boolean required = true;
    private boolean vararg = false;
    private ParameterValidator choiceParameterValidator;
    public List<String> strings;
    public static final ParameterValidator PARAMETER_VALIDATOR = null;
    public static final ParameterValidator VALIDATOR = null;
    private static final int id_2803 = -1696222218;
    private static final int id_2804 = 1263822990;

    private ParameterBuilder(String name) {
        this.name = name;
    }

    public void setStrings(List allNames) {
        this.strings = allNames;
    }

    public ParameterBuilder optional() {
        ParameterBuilder parameterBuilder = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.required = false;
        parameterBuilder = this;
        return parameterBuilder;
    }

    public static ParameterBuilder createParameterBuilder(String name) {
        return new ParameterBuilder(name);
    }

    public ParameterBuilder getParameterBuilder() {
        this.vararg = true;
        return this;
    }

    private static String id_2813(String text) {
        return "'" + text + "'";
    }

    public CommandParameter getCommandParameter() {
        ParameterValidator validator = this.choiceParameterValidator;
        if (this.strings != null) {
            ParameterValidator validator2 = validator;
            validator = new RequiredParameterValidator(this, validator2);
        }

        return new CommandParameter(this.name, this.required, this.vararg, validator);
    }

    public void updateStrings(String... parts) {
        this.strings = List.of(parts);
    }

    public ParameterBuilder computeParameterBuilder(String... parts) {
        String text = Arrays.stream(parts)
            .map(ParameterBuilder::id_2813)
            .collect(Collectors.joining(" | "));
        this.choiceParameterValidator = new ChoiceParameterValidator(this, parts, text);
        this.strings = List.of(parts);
        return this;
    }

    public ParameterBuilder validator(ParameterValidator validator) {
        this.choiceParameterValidator = validator;
        return this;
    }
}
