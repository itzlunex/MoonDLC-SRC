package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Function;
import org.apache.commons.lang3.StringUtils;

public enum Cls_381 {
    Cls_036(Cls_381::deobf_lambda_static_0),
    id_6611(Cls_381::deobf_lambda_static_1),
    id_6612(Cls_381::deobf_lambda_static_2),
    id_6613(Cls_381::deobf_lambda_static_3),
    id_0095(Cls_381::deobf_lambda_static_4),
    id_6364(Cls_381::deobf_lambda_static_5),
    id_3933(Cls_381::deobf_lambda_static_6),
    Cls_771(Cls_381::deobf_lambda_static_7),
    id_6614(Cls_381::deobf_lambda_static_8),
    id_2940(Cls_381::deobf_lambda_static_9),
    id_3927(Cls_381::deobf_lambda_static_10),
    id_6615(Cls_381::deobf_lambda_static_11),
    id_2938(Cls_381::deobf_lambda_static_12),
    Cls_137(Cls_381::deobf_lambda_static_13),
    id_6616(Cls_381::deobf_lambda_static_14),
    id_4355(Cls_381::deobf_lambda_static_15),
    id_2886(Cls_381::deobf_lambda_static_16),
    id_1852(Cls_381::deobf_lambda_static_17),
    id_2087(Cls_381::deobf_lambda_static_18),
    id_6591(Cls_381::deobf_lambda_static_19),
    Cls_728(Cls_381::deobf_lambda_static_20),
    id_2016(Cls_381::deobf_lambda_static_21),
    Cls_536(Cls_381::deobf_lambda_static_22),
    id_5581(Cls_381::deobf_lambda_static_23),
    Cls_368(Cls_381::deobf_lambda_static_24),
    id_6617(Cls_381::deobf_lambda_static_25),
    id_6618(Cls_381::deobf_lambda_static_26),
    id_2230(Cls_381::deobf_lambda_static_27),
    id_6619(Cls_381::deobf_lambda_static_28),
    id_0847(Cls_381::deobf_lambda_static_29);

    private final Function<Double, Double> id_5692;
    private static final Cls_381[] id_6620 = $values();
    private static final int cmtlpxx2i = -530700777;
    private static final int afs3a72 = 907077618;

    Cls_381(Function<Double, Double> var3) {
        this.id_5692 = var3;
    }

    @Override
    public String toString() {
        return StringUtils.capitalize(super.toString().toLowerCase().replace("_", " "));
    }

    public float apply(float var1) {
        return ((Double)this.getFunction().apply((double)var1)).floatValue();
    }

    public double apply(double var1) {
        return (Double)this.getFunction().apply(var1);
    }

    public Function getFunction() {
        return this.id_5692;
    }

    private static Cls_381[] $values() {
        return new Cls_381[]{
            Cls_036, id_6611, id_6612, id_6613, id_0095, id_6364, id_3933, Cls_771, id_6614, id_2940, id_3927, id_6615, id_2938, Cls_137, id_6616, id_4355, id_2886, id_1852, id_2087, id_6591, Cls_728, id_2016, Cls_536, id_5581, Cls_368, id_6617, id_6618, id_2230, id_6619, id_0847
        };
    }

    private static Double deobf_lambda_static_0(Double var0) {
        return var0;
    }

    private static Double deobf_lambda_static_1(Double var0) {
        return 1.0 / (1.0 + Math.exp(-var0));
    }

    private static Double deobf_lambda_static_19(Double var0) {
        return var0 == 0.0
            ? 0.0
            : (var0 == 1.0 ? 1.0 : (var0 < 0.5 ? Math.pow(2.0, 20.0 * var0 - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * var0 + 10.0)) / 2.0));
    }

    private static Double deobf_lambda_static_14(Double var0) {
        return 1.0 - Math.cos(var0 * 3.141592653589793 / 2.0);
    }

    private static Double deobf_lambda_static_24(Double var0) {
        return 1.0 + 2.70158 * Math.pow(var0 - 1.0, 3.0) + 1.70158 * Math.pow(var0 - 1.0, 2.0);
    }

    private static Double deobf_lambda_static_22(Double var0) {
        return var0 < 0.5 ? (1.0 - Math.sqrt(1.0 - 4.0 * var0 * var0)) / 2.0 : (Math.sqrt(1.0 - 4.0 * (var0 - 1.0) * var0) + 1.0) / 2.0;
    }

    private static Double deobf_lambda_static_20(Double var0) {
        return 1.0 - Math.sqrt(1.0 - var0 * var0);
    }

    private static Double deobf_lambda_static_27(Double var0) {
        return var0 == 0.0 ? 0.0 : (var0 == 1.0 ? 1.0 : Math.pow(2.0, -10.0 * var0) * Math.sin((var0 * 10.0 - 0.75) * 2.0943951023931953) + 1.0);
    }

    private static Double deobf_lambda_static_12(Double var0) {
        double var1 = var0 - 1.0;
        return 1.0 + var1 * var1 * var1 * var1 * var1;
    }

    private static Double deobf_lambda_static_21(Double var0) {
        double var1 = var0 - 1.0;
        return Math.sqrt(1.0 - var1 * var1);
    }

    private static Double deobf_lambda_static_23(Double var0) {
        return 2.70158 * var0 * var0 * var0 - 1.70158 * var0 * var0;
    }

    private static Double deobf_lambda_static_11(Double var0) {
        return var0 * var0 * var0 * var0 * var0;
    }

    private static Double deobf_lambda_static_13(Double var0) {
        if (var0 < 0.5) return 16.0 * var0 * var0 * var0 * var0 * var0;
        double var1 = var0 - 1.0;
        return 1.0 + 16.0 * var1 * var1 * var1 * var1 * var1;
    }

    private static Double deobf_lambda_static_15(Double var0) {
        return Math.sin(var0 * 3.141592653589793 / 2.0);
    }

    private static Double deobf_lambda_static_18(Double var0) {
        return var0 == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * var0);
    }

    private static Double deobf_lambda_static_25(Double var0) {
        double var1 = 2.5949095;
        double var3 = var1 + 1.0;
        return var0 < 0.5
            ? Math.pow(2.0 * var0, 2.0) * (var3 * 2.0 * var0 - var1) / 2.0
            : (Math.pow(2.0 * var0 - 2.0, 2.0) * (var3 * (2.0 * var0 - 2.0) + var1) + 2.0) / 2.0;
    }

    private static Double deobf_lambda_static_28(Double var0) {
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

    private static Double deobf_lambda_static_16(Double var0) {
        return (1.0 - Math.cos(3.141592653589793 * var0)) / 2.0;
    }

    private static Double deobf_lambda_static_29(Double var0) {
        float var1 = 1.3F;
        float var2 = var1 + 1.0F;
        return Math.max(0.0, 1.0 + var2 * Math.pow(var0 - 1.0, 3.0) + var1 * Math.pow(var0 - 1.0, 2.0));
    }

    private static Double deobf_lambda_static_3(Double var0) {
        return var0 * (2.0 - var0);
    }

    private static Double deobf_lambda_static_4(Double var0) {
        return var0 < 0.5 ? 2.0 * var0 * var0 : -1.0 + (4.0 - 2.0 * var0) * var0;
    }

    private static Double deobf_lambda_static_6(Double var0) {
        double var1 = var0 - 1.0;
        return var1 * var1 * var1 + 1.0;
    }

    private static Double deobf_lambda_static_26(Double var0) {
        return var0 == 0.0 ? 0.0 : (var0 == 1.0 ? 1.0 : -Math.pow(2.0, 10.0 * var0 - 10.0) * Math.sin((var0 * 10.0 - 10.75) * 2.0943951023931953));
    }

    private static Double deobf_lambda_static_7(Double var0) {
        return var0 < 0.5 ? 4.0 * var0 * var0 * var0 : (var0 - 1.0) * (2.0 * var0 - 2.0) * (2.0 * var0 - 2.0) + 1.0;
    }

    private static Double deobf_lambda_static_9(Double var0) {
        double var1 = var0 - 1.0;
        return 1.0 - var1 * var1 * var1 * var1;
    }

    private static Double deobf_lambda_static_2(Double var0) {
        return var0 * var0;
    }

    private static Double deobf_lambda_static_5(Double var0) {
        return var0 * var0 * var0;
    }

    private static Double deobf_lambda_static_8(Double var0) {
        return var0 * var0 * var0 * var0;
    }

    private static Double deobf_lambda_static_10(Double var0) {
        if (var0 < 0.5) return 8.0 * var0 * var0 * var0 * var0;
        double var1 = var0 - 1.0;
        return 1.0 - 8.0 * var1 * var1 * var1 * var1;
    }

    private static Double deobf_lambda_static_17(Double var0) {
        return var0 == 0.0 ? 0.0 : Math.pow(2.0, 10.0 * var0 - 10.0);
    }

    private static CallSite lw83k1gi33obi2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ cmtlpxx2i ^ var1.hashCode() ^ var5 + afs3a72 + var8 * -246364301) + cmtlpxx2i) ^ afs3a72
                );
            }

            String[] var9 = m9ra238wc(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] m9ra238wc(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
