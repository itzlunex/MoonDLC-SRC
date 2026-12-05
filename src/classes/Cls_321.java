package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_4587;

public class Cls_321 {
    public static CopyOnWriteArrayList<Cls_473> id_5767 = new CopyOnWriteArrayList<>();
    private static final int it0w3s4 = -1868379700;
    private static final int lcqz47ls = 97760532;



    private static void id_5768() {
        int var0 = id_5767.size() - 5;
        if (var0 > 0) {
            for (int var1 = 0; var1 < var0; var1++) {
                Cls_473 var2 = (Cls_473)id_5767.get(var1);
                if (!var2.id_5769() && !var2.id_5770()) {
                    var2.Cls_131 = System.currentTimeMillis() - var2.Cls_314;
                }
            }
        }
    }

    private static void id_5771(
        class_4587 var0,
        float var1,
        float var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        String var8,
        String var9,
        boolean var10,
        long var11
    ) {
        int var13 = Math.max(0, Math.min(255, (int)(200.0F * var7)));
        int var14 = Math.max(0, Math.min(255, (int)(255.0F * var7)));
        Color var15 = new Color(12, 12, 18, var13);
        Cls_058.id_1192.id_1790(var0, var1, var2, var3, var4, 3.0F * var6, var15);
        long var16 = System.currentTimeMillis() - var11;
        float var18 = 2000.0F;
        float var19 = Math.max(0.0F, 1.0F - (float)var16 / var18);
        float var20 = 1.5F * var6;
        float var21 = var3 - 4.0F * var6;
        float var22 = var21 * var19;
        Color var23 = Cls_217.id_1787(var14);
        if (var22 > 0.0F && (var8.equals("Disabled") || var8.equals("Enabled") || var8.equals("Loaded config"))) {
            Cls_058.id_1192.id_1790(var0, var1 + 2.0F * var6, var2 + var4 - var20 - 1.5F * var6, var22, var20, var20 / 2.0F, var23);
        }

        String var24 = "q";
        Cls_148 var25 = Cls_121.id_2593;
        float var26 = 11.0F * var6;
        Color var27 = var10 ? Cls_217.id_1787(var14) : new Color(150, 150, 150, var14);
        float var28 = var4 - var5 * 1.5F;
        float var29 = var2 + (var4 - var26) / 2.0F - 0.5F * var6;
        var25.id_1789(var0, var24, var1 + var5, var29, var26, var27, 0.0F);
        Cls_148 var30 = Cls_121.id_2586;
        float var31 = 6.8F * var6;
        float var32 = var1 + var5 * 1.5F + var28 + 2.0F * var6;
        String var33 = var9 + " " + id_5772(var8).toLowerCase() + "!";
        var30.id_1789(var0, var33, var32, var2 + var4 / 2.0F - var31 / 2.2F - 0.5F * var6, var31, new Color(220, 220, 220, var14), 0.0F);
    }

    public static void id_5692(String var0, String var1) {
        id_5767.add(new Cls_473(var0, var1, true, Cls_023.id_0861));
        id_5768();
    }

    public static void id_5704(String var0) {
        id_5767.add(new Cls_473("Loaded config", var0, true, Cls_023.id_0861));
        id_5768();
    }

    public static void id_5773(class_4587 var0, float var1, float var2) {
        float var3 = HUDModule.id_4128();
        Cls_148 var4 = Cls_121.id_1890;
        float var5 = 6.8F * var3;
        String var6 = "Aura";
        String var7 = id_5772("Disabled").toLowerCase() + "!";
        String var8 = var6 + " " + var7;
        float var9 = var4.id_1795(var8, var5);
        float var10 = 21.0F * var3;
        float var11 = 6.0F * var3;
        float var12 = var10 - var11 * 1.5F;
        float var13 = var12 + var11 * 2.5F + var9 + var11;
        id_5771(var0, var1, var2, var13, var10, var11, var3, 1.0F, "Disabled", var6, false, 0L);
    }

    public static void id_4774(String var0, String var1, long var2) {
        Cls_473 var4 = new Cls_473(var0, var1, true, Cls_023.id_0861);
        var4.Cls_314 = var2;
        id_5767.add(var4);
        id_5768();
    }

    public static void id_5774(class_4587 var0, float var1, float var2) {
        if (!id_5767.isEmpty()) {
            float var3 = HUDModule.id_4128();
            float var4 = var2;
            float var5 = 4.0F * var3;

            for (int var6 = 0; var6 < id_5767.size(); var6++) {
                Cls_473 var7 = (Cls_473)id_5767.get(var6);
                var7.id_5775.id_1125(1.0, 350L, Cls_381.Cls_368, true);
                var7.id_5775.id_1128();
                if (System.currentTimeMillis() - var7.Cls_131 > 2000L) {
                    var7.id_5776.id_1125(1.0, 300L, Cls_381.id_4355, true);
                    var7.id_5776.id_1128();
                }

                if (var7.id_5770()) {
                    id_5767.remove(var7);
                    var6--;
                } else {
                    float var8 = (float)var7.id_5775.id_1127();
                    float var9 = 1.0F - (float)var7.id_5776.id_1127();
                    float var10 = var9;
                    if (!(var10 <= 0.01F)) {
                        Cls_148 var11 = Cls_121.id_1890;
                        float var12 = 6.8F * var3;
                        float var13 = var11.id_1795(id_5772(var7.id_5777) + " ", var12);
                        float var14 = var11.id_1795(var7.id_3610, var12);
                        float var15 = 21.0F * var3;
                        float var16 = 6.0F * var3;
                        float var17 = var15 + var16;
                        float var18 = var17 + var13 + var14 + var16 * 2.0F;
                        float var19 = var4;
                        if (var7.Cls_560.id_1127() == -1.0) {
                            var7.Cls_560.id_0317(var19 - var15 * 0.5F);
                        }

                        var7.Cls_560.id_1125(var19, 250L, Cls_381.id_3933, true);
                        var7.Cls_560.id_1128();
                        float var20 = (float)var7.Cls_560.id_1127();
                        float var21 = var1;
                        id_5771(var0, var21, var20, var18, var15, var16, var3, var10, var7.id_5777, var7.id_3610, var7.id_4111, var7.Cls_131);
                        var4 += var15 + var5;
                    }
                }
            }
        }
    }

    public static void id_5703(String var0, boolean var1) {
        String var2 = var1 ? "Enabled" : "Disabled";
        id_5767.add(new Cls_473(var2, var0, var1, Cls_023.id_0860));
        id_5768();
    }

    public static String id_5772(String var0) {
        if (var0 != null && !var0.isEmpty()) {
            return switch (var0) {
                case "Enabled" -> Cls_722.id_5778("notification.enabled", "Enabled");
                case "Disabled" -> Cls_722.id_5778("notification.disabled", "Disabled");
                case "Loaded config" -> Cls_722.id_5778("notification.loaded_config", "Loaded config");
                default -> Cls_722.id_5778("notification." + Cls_722.id_5779(var0), var0);
            };
        } else {
            return "";
        }
    }

    private static String[] tencmqptg0zi(String var0) {
        return var0.split("\u0004\u0015", -1);
    }

    private static CallSite xt8w34gg3jsu1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ it0w3s4 ^ var1.hashCode() ^ var5 + lcqz47ls ^ var8 * 879170693 ^ it0w3s4, 9) ^ lcqz47ls
                );
            }

            String[] var9 = tencmqptg0zi(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
