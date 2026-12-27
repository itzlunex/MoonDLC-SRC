package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1309;
import net.minecraft.class_241;
import net.minecraft.class_3532;

@ModuleInfo(name = "ElytraBooster", category = ModuleCategory.id_2773, desc = "Adjusts firework acceleration while gliding")
public final class ElytraBoosterModule extends ModuleBase {
    private static String[] id_0062 = new String[0];
    private final Cls_575 id_4739 = new Cls_575(this, "Mode");
    private final Cls_743 id_6176 = new Cls_743(this.id_4739, "Custom").id_1416();
    private final Cls_743 id_4449 = new Cls_743(this.id_4739, "LonyGrief");
    private final Cls_743 id_6177 = new Cls_743(this.id_4739, "BravoHVH");
    private final Cls_743 id_2869 = new Cls_743(this.id_4739, "ReallyWorld");
    private final Cls_743 Cls_312 = new Cls_743(this.id_4739, "SlimeWorld");
    private final Cls_366[] id_6178;
    private final Cls_366[] id_6179;
    private static final int id_6180 = -2039649667;
    private static final int id_1962 = 654416570;

    public ElytraBoosterModule() {
        this.id_6178 = new Cls_366[id_0062.length];
        this.id_6179 = new Cls_366[id_0062.length];

        for (int var1 = 0; var1 < id_0062.length; var1++) {
            String var2 = id_0062[var1];
            this.id_6178[var1] = this.id_6183("Yaw " + var2);
            this.id_6179[var1] = this.id_6183("Pitch " + var2);
        }
    }

    private class_241 id_6186(float var1, float var2) {
        int var3 = 0;
        int var4 = 0;
        float var5 = 0.0F;
        float var6 = 0.0F;
        class_241 var7 = null;

        var3 = id_6187(var1);
        var4 = id_6187(var2);
        var5 = id_6188(this.id_6178[var3]);
        var6 = id_4786(this.id_6179[var4]);
        if (var6 > var5) {
            var5 = var6;
        }

        var7 = new class_241(var5, var6);
        return var7;
    }

    private Cls_366 id_6183(String var1) {
        return new Cls_366(this, var1, this::id_6189)
            .id_0154(1.5F)
            .id_0155(2.5F)
            .id_0156(0.01F)
            .id_0157(1.5F);
    }

    private boolean id_6189() {
        return !this.id_6176.id_0328();
    }

    private static float id_2848(float var0, float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;

        if (!id_6195()) {
            id_6194();
        }

        var2 = id_6190(var0);
        var3 = Math.abs(
            class_3532.method_15363(
                var1, -90.0F, 90.0F
            )
        );
        if (!(var3 >= 70.0F)) {
            var4 = 1.61F
                + 0.74F * (float)Math.sin(Math.toRadians(var2 * 2.0F));
            var5 = 1.61F
                + 0.63F
                    * (float)Math.sin(Math.toRadians(id_6191(var3, 90.0F) * 2.0F));
            var6 = id_6192(1.61F, Math.max(var4, var5));
        } else {
            var6 = 1.615F;
        }

        return var6;
    }

    private static class_241 id_6196(float var0, float var1, float var2) {
        float var3 = id_6197(var0);
        float var4 = 1.0F - var3 / 45.0F;
        float var5 = id_6199(var1);
        float var6 = Math.min(var2 * 0.7F, 1.67F);
        float var7 = var6 + (var2 - var6) * var4 * var5;
        return new class_241(var7, var7);
    }

    private static int id_6187(float var0) {
        float var1 = id_6200(var0);
        return Math.min((int)(var1 / 5.0F), id_0062.length - 1);
    }

    private static float id_6190(float var0) {
        float var1 = 0.0F;
        float var2 = 0.0F;

        var1 = Math.abs(class_3532.method_15393(var0));
        if (var1 > 90.0F) {
            var1 = 180.0F - var1;
        }

        if (var1 > 45.0F) {
            var1 = 90.0F - var1;
        }

        var2 = class_3532.method_15363(var1, 0.0F, 45.0F);
        return var2;
    }

    private static float id_6202(float var0) {
        float var1 = Math.abs(class_3532.method_15393(var0));
        float var2 = Math.abs(var1 - 45.0F);
        var2 = Math.min(var2, Math.abs(var1 - 135.0F));
        return Math.min(45.0F, var2);
    }

    private static float id_6205(float var0) {
        float var1 = 0.0F;
        float var2 = 0.0F;

        var1 = id_6206(
            class_3532.method_15363(var0, -90.0F, 90.0F)
        );
        if (var1 <= 5.0F) {
            var2 = 1.0F;
        } else if (var1 <= Float.intBitsToFloat(id_6208(-1073741563, 22))) {
            var2 = 0.95F;
        } else if (!(var1 <= 25.0F)) {
            if (var1 <= 35.0F) {
                var2 = 0.75F;
            } else if (var1 <= 45.0F) {
                var2 = 0.65F;
            } else if (!(var1 <= 55.0F)) {
                if (!(var1 <= 65.0F)) {
                    if (var1 <= 75.0F) {
                        var2 = 0.35F;
                    } else {
                        var2 = 0.25F;
                    }
                } else {
                    var2 = 0.45F;
                }
            } else {
                var2 = 0.55F;
            }
        } else {
            var2 = 0.85F;
        }

        return var2;
    }

    private static String id_6209(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1740038437) + var5 ^ id_6180, 17) ^ var2 + id_1962);
        }

        return new String(var4);
    }

    private static float id_6210(class_1309 var0) {
        return var0.method_36455();
    }

    private static float id_3189(float var0, float var1) {
        return id_2848(var0, var1);
    }

    private static class_241 id_1317(float var0, float var1, float var2) {
        return id_6196(var0, var1, var2);
    }

    private static class_241 id_0929(ElytraBoosterModule var0, float var1, float var2) {
        return var0.id_6186(var1, var2);
    }

    private static boolean id_6212(Cls_575 var0, Cls_743 var1) {
        return var0.id_0172(var1);
    }

    private static float Cls_471(class_1309 var0) {
        return var0.method_36454();
    }

    private static float id_6213(class_1309 var0) {
        return var0.method_36454();
    }

    private static class_241 id_6214(float var0, float var1, float var2) {
        return id_6196(var0, var1, var2);
    }

    private static float id_6188(Cls_366 var0) {
        return var0.id_0175();
    }

    private static float id_6197(float var0) {
        return id_6202(var0);
    }

    private static float id_6199(float var0) {
        return id_6205(var0);
    }

    private static float id_6191(float var0, float var1) {
        return Math.min(var0, var1);
    }

    private static float id_4786(Cls_366 var0) {
        return var0.id_0175();
    }

    private static boolean id_6195() {
        return Cls_834.id_0021();
    }

    private static float id_6200(float var0) {
        return id_6190(var0);
    }

    private static int id_6208(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static float id_6192(float var0, float var1) {
        return Math.max(var0, var1);
    }

    private static float id_6206(float var0) {
        return Math.abs(var0);
    }

    private static void id_6194() {
        Cls_834.id_0022();
    }

    public class_241 id_6215(class_1309 var1) {
        float var2 = 0.0F;
        class_241 var3 = null;

        if (var1 != null) {
            if (!this.id_4739.id_0172(this.id_6176)) {
                if (id_6212(this.id_4739, this.id_4449)) {
                    var2 = id_3189(var1.method_36454(), var1.method_36455());
                    var3 = new class_241(var2, var2);
                } else if (!this.id_4739.id_0172(this.id_6177)) {
                    if (!this.id_4739.id_0172(this.id_2869)) {
                        if (this.id_4739.id_0172(this.Cls_312)) {
                            var3 = id_6196(var1.method_36454(), var1.method_36455(), 2.1F);
                        } else {
                            var3 = new class_241(
                                1.5F, 1.5F
                            );
                        }
                    } else {
                        var3 = id_6214(id_6213(var1), var1.method_36455(), 1.66F);
                    }
                } else {
                    var3 = id_1317(Cls_471(var1), var1.method_36455(), 1.95F);
                }
            } else {
                var3 = id_0929(this, var1.method_36454(), id_6210(var1));
            }
        } else {
            var3 = new class_241(1.5F, 1.5F);
        }

        return var3;
    }
}
