package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_4587;

public final class Cls_135 {
    private static final int id_2719 = 4;
    private final Cls_148 id_2720;
    private final String id_2721;
    private final float id_2722;
    private final Cls_462[] id_2723;
    private final char[] id_2724 = new char[4];
    private final char[] id_2725 = new char[4];
    private final int[] id_2726 = new int[4];
    private int id_2727;
    private int id_2728;
    private int NitroFireworkModule = -1;
    private static final int zm4rmkuk = 1758102184;
    private static final int wev1l27u = -1514463124;

    public Cls_135(Cls_148 var1, String var2, float var3, long var4, Cls_195 var6) {
        this.id_2720 = var1;
        this.id_2721 = var2;
        this.id_2722 = var3;
        this.id_2723 = new Cls_462[4];

        for (int var7 = 0; var7 < 4; var7++) {
            this.id_2723[var7] = new Cls_462(var4, 1.0F, var6);
        }
    }



    public void id_2729(class_4587 var1, float var2, float var3, float var4, Color var5) {
        for (Cls_462 var9 : this.id_2723) {
            var9.id_2730(1.0F);
        }

        float var24 = this.id_2720.id_2731(var4);
        float var25 = var4 * 0.25F;
        float var26 = var2;
        int var27 = 4 - Math.max(this.id_2727, this.id_2728);

        for (int var10 = var27; var10 < 4; var10++) {
            char var11 = this.id_2724[var10];
            char var12 = this.id_2725[var10];
            float var13 = this.id_2723[var10].id_2732();
            int var14 = this.id_2726[var10];
            if (var11 != 0 || var12 != 0) {
                float var15 = this.Cls_641(var11, var12, var4);
                float var16 = var15;
                Cls_506.id_2733(var1, var26 - 0.5F, var3 - var25, var16 + 1.0F, var24 + var25 * 2.0F);
                if (var13 >= 0.999F) {
                    if (var11 != 0) {
                        this.id_2734(var1, var11, var26, var3, var4, var5);
                    }
                } else {
                    float var17 = this.id_2722 * var14;
                    float var18 = var3 + var17 * var13;
                    float var19 = var3 - var17 + var17 * var13;
                    int var20 = Math.round(var5.getAlpha() / 255.0F * (1.0F - var13) * 255.0F);
                    int var21 = Math.round(var5.getAlpha() / 255.0F * var13 * 255.0F);
                    Color var22 = new Color(var5.getRed(), var5.getGreen(), var5.getBlue(), id_1906(var20));
                    Color var23 = new Color(var5.getRed(), var5.getGreen(), var5.getBlue(), id_1906(var21));
                    if (var12 != 0) {
                        this.id_2734(var1, var12, var26, var18, var4, var22);
                    }

                    if (var11 != 0) {
                        this.id_2734(var1, var11, var26, var19, var4, var23);
                    }
                }

                Cls_506.id_2735(var1);
                var26 += var16;
            }
        }

        if (!this.id_2721.isEmpty()) {
            this.id_2720.id_1789(var1, this.id_2721, var26, var3, var4, var5, 0.0F);
        }
    }

    public void id_2736(int var1) {
        int var2 = Math.max(0, Math.min(9999, var1));
        if (var2 != this.NitroFireworkModule) {
            this.NitroFireworkModule = var2;
            this.id_2728 = this.id_2727;
            String var3 = Integer.toString(var2);
            int var4 = var3.length();
            int var5 = 4 - var4;

            for (int var6 = 0; var6 < 4; var6++) {
                char var7 = var6 < var5 ? '\u0000' : var3.charAt(var6 - var5);
                char var8 = this.id_2724[var6];
                if (var7 != var8) {
                    this.id_2725[var6] = var8;
                    this.id_2724[var6] = var7;
                    this.id_2723[var6].id_2737(0.0F);
                    if (var8 != 0 && var7 != 0) {
                        this.id_2726[var6] = var7 > var8 ? 1 : -1;
                    } else {
                        this.id_2726[var6] = 1;
                    }
                }
            }

            this.id_2727 = var4;
        }
    }

    private static int id_1906(int var0) {
        return Math.max(0, Math.min(255, var0));
    }

    public float id_2738(float var1) {
        float var2 = 0.0F;
        int var3 = 4 - Math.max(this.id_2727, this.id_2728);

        for (int var4 = var3; var4 < 4; var4++) {
            var2 += this.Cls_641(this.id_2724[var4], this.id_2725[var4], var1);
        }

        return var2 + this.id_2720.id_1795(this.id_2721, var1);
    }

    private static CallSite sjw5suz82b(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ zm4rmkuk ^ var1.hashCode() ^ var5 + wev1l27u ^ var8 * 1478791143 ^ zm4rmkuk, 15) ^ wev1l27u
                );
            }

            String[] var9 = pokxwouf1yr6pw(new String(var7));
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

    private void id_2734(class_4587 var1, char var2, float var3, float var4, float var5, Color var6) {
        this.id_2720.id_2739(var1, String.valueOf(var2), var3, var4, var5, var6, 0.0F);
    }

    public float id_2740(float var1) {
        return this.id_2720.id_1795("9999" + this.id_2721, var1);
    }

    private float Cls_641(char var1, char var2, float var3) {
        float var4 = var1 != 0 ? this.id_2720.id_2741(String.valueOf(var1), var3) : 0.0F;
        float var5 = var2 != 0 ? this.id_2720.id_2741(String.valueOf(var2), var3) : 0.0F;
        return Math.max(var4, var5);
    }

    private static String[] pokxwouf1yr6pw(String var0) {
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
