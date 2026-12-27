package us.m0vy.moondlc.m0vyguard;

import java.util.function.Function;
import org.apache.commons.lang3.StringUtils;

public enum EasingFunction {
    LINEAR(EasingFunction::lambda0),
    SIGMOID(EasingFunction::lambda1),
    QUAD_IN(EasingFunction::lambda2),
    QUAD_OUT(EasingFunction::lambda3),
    QUAD_IN_OUT(EasingFunction::lambda4),
    CUBIC_IN(EasingFunction::lambda5),
    CUBIC_OUT(EasingFunction::lambda6),
    CUBIC_IN_OUT(EasingFunction::lambda7),
    QUART_IN(EasingFunction::lambda8),
    QUART_OUT(EasingFunction::lambda9),
    QUART_IN_OUT(EasingFunction::lambda10),
    QUINT_IN(EasingFunction::lambda11),
    QUINT_OUT(EasingFunction::lambda12),
    QUINT_IN_OUT(EasingFunction::lambda13),
    SINE_IN(EasingFunction::lambda14),
    SINE_OUT(EasingFunction::lambda15),
    SINE_IN_OUT(EasingFunction::lambda16),
    EXPO_IN(EasingFunction::lambda17),
    EXPO_OUT(EasingFunction::lambda18),
    EXPO_IN_OUT(EasingFunction::lambda19),
    CIRC_IN(EasingFunction::lambda20),
    CIRC_OUT(EasingFunction::lambda21),
    CIRC_IN_OUT(EasingFunction::lambda22),
    BACK_IN(EasingFunction::lambda23),
    BACK_OUT(EasingFunction::lambda24),
    BACK_IN_OUT(EasingFunction::lambda25),
    ELASTIC_IN(EasingFunction::lambda26),
    ELASTIC_OUT(EasingFunction::lambda27),
    ELASTIC_IN_OUT(EasingFunction::lambda28),
    SHRINK(EasingFunction::lambda29);

    private final Function<Double, Double> function;
    private static final EasingFunction[] VALUES = $values();

    EasingFunction(Function<Double, Double> function) {
        this.function = function;
    }

    @Override
    public String toString() {
        return StringUtils.capitalize(super.toString().toLowerCase().replace("_", " "));
    }

    public float apply(float var1) {
        return ((Double)this.getFunction().apply((double)var1)).floatValue();
    }

    public double apply(double progress) {
        return (Double)this.getFunction().apply(progress);
    }

    public Function getFunction() {
        return this.function;
    }

    private static EasingFunction[] $values() {
        return new EasingFunction[]{
            LINEAR, SIGMOID, QUAD_IN, QUAD_OUT, QUAD_IN_OUT, CUBIC_IN, CUBIC_OUT, CUBIC_IN_OUT, QUART_IN, QUART_OUT, QUART_IN_OUT, QUINT_IN, QUINT_OUT, QUINT_IN_OUT, SINE_IN, SINE_OUT, SINE_IN_OUT, EXPO_IN, EXPO_OUT, EXPO_IN_OUT, CIRC_IN, CIRC_OUT, CIRC_IN_OUT, BACK_IN, BACK_OUT, BACK_IN_OUT, ELASTIC_IN, ELASTIC_OUT, ELASTIC_IN_OUT, SHRINK
        };
    }

    private static Double lambda0(Double var0) {
        return var0;
    }

    private static Double lambda1(Double var0) {
        return 1.0 / (1.0 + Math.exp(-var0));
    }

    private static Double lambda19(Double var0) {
        return var0 == 0.0
            ? 0.0
            : (var0 == 1.0 ? 1.0 : (var0 < 0.5 ? Math.pow(2.0, 20.0 * var0 - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * var0 + 10.0)) / 2.0));
    }

    private static Double lambda14(Double var0) {
        return 1.0 - Math.cos(var0 * 3.141592653589793 / 2.0);
    }

    private static Double lambda24(Double var0) {
        return 1.0 + 2.70158 * Math.pow(var0 - 1.0, 3.0) + 1.70158 * Math.pow(var0 - 1.0, 2.0);
    }

    private static Double lambda22(Double var0) {
        return var0 < 0.5 ? (1.0 - Math.sqrt(1.0 - 4.0 * var0 * var0)) / 2.0 : (Math.sqrt(1.0 - 4.0 * (var0 - 1.0) * var0) + 1.0) / 2.0;
    }

    private static Double lambda20(Double var0) {
        return 1.0 - Math.sqrt(1.0 - var0 * var0);
    }

    private static Double lambda27(Double var0) {
        return var0 == 0.0 ? 0.0 : (var0 == 1.0 ? 1.0 : Math.pow(2.0, -10.0 * var0) * Math.sin((var0 * 10.0 - 0.75) * 2.0943951023931953) + 1.0);
    }

    private static Double lambda12(Double var0) {
        double var1 = var0 - 1.0;
        return 1.0 + var1 * var1 * var1 * var1 * var1;
    }

    private static Double lambda21(Double var0) {
        double var1 = var0 - 1.0;
        return Math.sqrt(1.0 - var1 * var1);
    }

    private static Double lambda23(Double var0) {
        return 2.70158 * var0 * var0 * var0 - 1.70158 * var0 * var0;
    }

    private static Double lambda11(Double var0) {
        return var0 * var0 * var0 * var0 * var0;
    }

    private static Double lambda13(Double var0) {
        if (var0 < 0.5) return 16.0 * var0 * var0 * var0 * var0 * var0;
        double var1 = var0 - 1.0;
        return 1.0 + 16.0 * var1 * var1 * var1 * var1 * var1;
    }

    private static Double lambda15(Double var0) {
        return Math.sin(var0 * 3.141592653589793 / 2.0);
    }

    private static Double lambda18(Double var0) {
        return var0 == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * var0);
    }

    private static Double lambda25(Double var0) {
        double var1 = 2.5949095;
        double var3 = var1 + 1.0;
        return var0 < 0.5
            ? Math.pow(2.0 * var0, 2.0) * (var3 * 2.0 * var0 - var1) / 2.0
            : (Math.pow(2.0 * var0 - 2.0, 2.0) * (var3 * (2.0 * var0 - 2.0) + var1) + 2.0) / 2.0;
    }

    private static Double lambda28(Double var0) {
        return var0 == 0.0
            ? 0.0
            : (
                var0 == 1.0
                    ? 1.0
                    : (
                        var0 < 0.5
                            ? -(Math.pow(2.0, 20.0 * var0 - 10.0) * Math.sin((20.0 * var0 - 11.125) * 0.6981317007977318))
                            : (Math.pow(2.0, -20.0 * var0 + 10.0) * Math.sin((20.0 * var0 - 11.125) * 0.6981317007977318) + 2.0) / 2.0
                    )
            );
    }

    private static Double lambda16(Double var0) {
        return (1.0 - Math.cos(3.141592653589793 * var0)) / 2.0;
    }

    private static Double lambda29(Double var0) {
        float var1 = 1.3F;
        float var2 = var1 + 1.0F;
        return Math.max(0.0, 1.0 + var2 * Math.pow(var0 - 1.0, 3.0) + var1 * Math.pow(var0 - 1.0, 2.0));
    }

    private static Double lambda3(Double var0) {
        return var0 * (2.0 - var0);
    }

    private static Double lambda4(Double var0) {
        return var0 < 0.5 ? 2.0 * var0 * var0 : -1.0 + (4.0 - 2.0 * var0) * var0;
    }

    private static Double lambda6(Double var0) {
        double var1 = var0 - 1.0;
        return var1 * var1 * var1 + 1.0;
    }

    private static Double lambda26(Double var0) {
        return var0 == 0.0 ? 0.0 : (var0 == 1.0 ? 1.0 : -Math.pow(2.0, 10.0 * var0 - 10.0) * Math.sin((var0 * 10.0 - 10.75) * 2.0943951023931953));
    }

    private static Double lambda7(Double var0) {
        return var0 < 0.5 ? 4.0 * var0 * var0 * var0 : (var0 - 1.0) * (2.0 * var0 - 2.0) * (2.0 * var0 - 2.0) + 1.0;
    }

    private static Double lambda9(Double var0) {
        double var1 = var0 - 1.0;
        return 1.0 - var1 * var1 * var1 * var1;
    }

    private static Double lambda2(Double var0) {
        return var0 * var0;
    }

    private static Double lambda5(Double var0) {
        return var0 * var0 * var0;
    }

    private static Double lambda8(Double var0) {
        return var0 * var0 * var0 * var0;
    }

    private static Double lambda10(Double var0) {
        if (var0 < 0.5) return 8.0 * var0 * var0 * var0 * var0;
        double var1 = var0 - 1.0;
        return 1.0 - 8.0 * var1 * var1 * var1 * var1;
    }

    private static Double lambda17(Double var0) {
        return var0 == 0.0 ? 0.0 : Math.pow(2.0, 10.0 * var0 - 10.0);
    }
}
