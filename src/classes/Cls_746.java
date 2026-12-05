package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public final class Cls_746 extends Cls_493 {
    private static final int SlotLockerModule = 0;
    private static final int id_10616 = 1;
    private static final int id_7702 = 2;
    private static final int id_10772 = 3;
    private static final int id_9292 = 8;
    private static final long id_10043 = 1000000L;
    private static final double id_10441 = 1.0E9;
    private static final float id_3090 = 6.2831855F;
    private static final int id_10773 = 6;
    private static final int id_4492 = 16;
    private static final float[][] id_8757 = new float[0][0];
    private static final float[][] id_6190 = new float[0][0];
    private static final float[][] Cls_337 = new float[0][0];
    private static final float[][] id_10774 = new float[0][0];
    private final double[] Cls_792 = new double[3];
    private final double[] id_5493 = new double[3];
    private final double[] id_0482 = new double[3];
    private final long[] id_9482 = new long[3];
    private final long[] id_10775 = new long[3];
    private final int[] id_6026 = new int[Integer.rotateLeft(1763140211 ^ 1767334515, 13)];
    private final int[] id_1233 = new int[-91229046 - -91229054];
    private final long id_10776 = System.nanoTime();
    private int id_5463 = 1089316237 + 1058167411;
    private int id_5438 = 1;
    private int id_10777 = 1;
    private int id_0483 = Integer.rotateLeft(1480111976 ^ 1479063400, 11);
    private long id_6169 = 7047551486408578190L ^ -2175820550446197618L;
    private int id_9701 = -1270543372 + -876940276;
    private int id_5053;
    private static final int Cls_167 = 592002071;
    private static final int id_10778 = 1534065020;
    private static final int VehicleControlModule = -738858867;
    private static final int id_0258 = -2084739808;
    private static final int t7ruwud4 = -607847632;
    private static final int mv82z17su = -878544476;



    private static void id_10779() {
        int var0 = Cls_254.Cls_589(1301870540);
        int var1 = var0 ^ 715489444;
        if ((var1 ^ var0) != 715489444) {
            int var10000 = Integer.rotateLeft(1732081512 ^ var0, 15) + -2066803501;
        }

        Cls_834.id_0022();
    }

    private void id_0321(
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        int var12,
        int var13,
        int var14,
        int var15
    ) {
        int var16 = Cls_254.Cls_589(1874445818);
        var16 = Integer.rotateLeft(System.identityHashCode(this) ^ var16, 21);
        var16 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var16;
        int var17 = var16 ^ 928998987;
        if ((var17 ^ var16) != 928998987) {
            int var10000 = (Integer.rotateLeft(1491510193 ^ var16, 14) + -934579798) * 1491510193;
            var10000 = (int)(-7326215798210106545L ^ var16 ^ -1844079898948757127L);
        }

        id_4086(var1, var2, var3, var4, var5).method_1336(var12, var13, var14, var15);
        var1.method_22918(var2, var6, var7, var8).method_1336(var12, var13, var14, var15);
        id_10780(var1, var2, var9, var10, var11).method_1336(var12, var13, var14, var15);
    }

    private static boolean id_4414(Cls_575 var0, String var1) {
        int var2 = Cls_254.Cls_589(839382137);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 25);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 18);
        int var3 = var2 ^ 1675026453;
        if ((var3 ^ var2) != 1675026453) {
            int var10000 = Integer.rotateLeft(1372656748 ^ var2, 13) - -324069297;
        }

        return var0.id_1907(var1);
    }

    private static String id_1559(String var0, int var1, int var2, int var3) {
        int var6 = -759279478;
        var6 = Integer.rotateLeft(var6 * -177121261, 3) ^ 828323654;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 5);
        var6 = Integer.rotateRight(var2 ^ var6, 23);
        int var7 = var6 ^ -562293478;
        if ((var7 ^ var6) != -562293478) {
            int var10000 = (214058384 ^ var6) - 709205284;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -2061712333) + Cls_167 ^ Integer.reverse(var2 + var5 * -1603720413), 11) - id_10778);
        }

        return new String(var4);
    }

    private void id_5947(
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        int var6,
        int var7,
        int var8,
        int var9,
        float var10,
        float var11,
        float var12,
        float var13,
        int var14,
        int var15,
        int var16,
        int var17,
        int var18,
        int var19
    ) {
        int var39 = 186046455;
        var39 = Integer.rotateLeft(var39 * 2140297985, 24) ^ 1409512002;
        var39 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var39, 9);
        var39 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var39;
        int var40 = var39 ^ 295483570;
        if ((var40 ^ var39) != 295483570) {
            int var10000 = (445280069 ^ var39) - -266805444;
        }

        float var20 = var3 - (var9 == 0 ? var6 * var10 : 0.0F);
        float var21 = var4 - (var9 == 1 ? var7 * var10 : 0.0F);
        float var22 = var5 - (var9 == 2 ? var8 * var10 : 0.0F);
        float var23 = 1.0F - var12;
        float var24 = var9 == 0 ? (var3 + var20) * id_10781(Integer.reverse(-1493084773) ^ -425033499) : var6 * var11 * var23;
        float var25 = var9 == 1 ? (var4 + var21) * id_10782(-1477500235 - 1760502453) : var7 * var11 * var23;
        float var26 = var9 == 2 ? (var5 + var22) * id_10783(-2049707697 + -1188294991) : var8 * var11 * var23;
        float var27 = var3;
        float var28 = var4;
        float var29 = var5;

        for (int var30 = 1; var30 <= var14; var30++) {
            float var31 = (float)var30 / var14;
            float var32 = 1.0F - var31;
            float var33 = var32 * var32;
            float var34 = 2.0F * var32 * var31;
            float var35 = var31 * var31;
            float var36 = var33 * var3 + var34 * var24 + var35 * var20;
            float var37 = var33 * var4 + var34 * var25 + var35 * var21;
            float var38 = var33 * var5 + var34 * var26 + var35 * var22;
            this.id_8576(var1, var2, var27, var28, var29, var36, var37, var38, var13, var15, var16, var17, var18, var19);
            if (var30 == var14) {
                this.id_10784(var1, var2, var36, var37, var38, var13, var15, var16, var17, var18, var19);
            }

            var27 = var36;
            var28 = var37;
            var29 = var38;
        }
    }

    private float id_3159(long var1, TargetEspModule var3) {
        float var4 = var3.id_3188().id_0175();
        if (var4 <= 0.001F) {
            return 1.0F;
        }

        double var5 = this.id_10785(var1) * var3.id_8201().id_0175() * 6.2831854820251465;
        return 1.0F + (float)Math.sin(var5) * var4;
    }

    private void id_2024(TargetEspModule var1) {
        if (var1.id_8206().id_0179()) {
            for (int var5 = 0; var5 < 8; var5++) {
                int var6 = var1.id_8186(var5 * 45, 255).getRGB();
                this.id_6026[var5] = var6;
                this.id_1233[var5] = var6;
            }
        } else {
            int var2 = var1.id_7195().id_0337().Cls_623();
            int var3 = var1.id_2781().id_0337().Cls_623();

            for (int var4 = 0; var4 < 8; var4++) {
                this.id_6026[var4] = var2;
                this.id_1233[var4] = var3;
            }
        }
    }

    private static String id_5184(String var0, int var1, int var2, int var3) {
        int var4 = Cls_254.Cls_589(1082487585);
        var4 = Integer.rotateRight(var1 ^ var4, 12);
        var4 = Integer.rotateRight(var2 ^ var4, 3);
        int var5 = var4 ^ -1416143387;
        if ((var5 ^ var4) != -1416143387) {
            int var10000 = Integer.rotateLeft(-351129916 ^ var4, 16) - 2073118967;
        }

        return id_1559(var0, var1, var2, var3);
    }

    private void id_5909(int var1, TargetEspModule var2, long var3) {
        try {
            int var7 = -635854329;
            var7 = Integer.rotateLeft(var7 * 1909390661, 11) ^ 627680008;
            var7 = System.identityHashCode(this) ^ var7;
            var7 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var7, 4);
            int var8 = var7 ^ -1829033570;
            if ((var8 ^ var7) != -1829033570) {
                int var10000 = (1222806425 ^ var7) + 946852247;
            }

            if ((285 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_9701 == var1 && this.id_5053 > 0) {
            int var5 = this.id_5053;
            this.id_9701 = 378621282 - -1768862366;
            this.id_5053 = 0;

            for (int var6 = 0; var6 < var5; var6++) {
                this.id_2837(var1, var2, var3);
            }
        }
    }

    @Override
    public void id_0448() {
        class_1309 var1 = this.id_1493();
        if (var1 == null || var1.method_31481()) {
            this.id_5463 = -2147483648;
        }
    }

    private static Cls_575 Cls_779(TargetEspModule var0) {
        int var1 = -447135513;
        var1 = Integer.rotateLeft(var1 * 932862817, 25) ^ -487106780;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1974251056;
        if ((var2 ^ var1) != -1974251056) {
            int var10000 = (1862930743 ^ var1) + 1168748946;
        }

        return var0.id_8205();
    }

    private static boolean id_10786() {
        int var0 = -1854165800;
        var0 = Integer.rotateLeft(var0 * -1533033031, 14) ^ -378690078;
        int var1 = var0 ^ -68740637;
        if ((var1 ^ var0) != -68740637) {
            int var10000 = (1788654907 ^ var0) - -573523892;
        }

        return Cls_834.id_0021();
    }

    public void id_8173(class_1297 var1) {
        try {
            int var8 = 1143816426;
            var8 = Integer.rotateLeft(var8 * -1675563973, 10) ^ -625569422;
            int var9 = var8 ^ -1927441021;
            if ((var9 ^ var8) != -1927441021) {
                int var10000 = (-919546519 ^ var8) + 1148506346;
            }

            if ((997 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_10779();
            throw null;
        }

        if (var1 instanceof class_1309 var2 && !id_10787(var2)) {
            int var3 = id_7540(var2);
            class_1309 var4 = this.id_1493();
            if (var4 != null && var4.method_5628() == var3) {
                TargetEspModule var5 = id_10788();
                long var6 = System.nanoTime();
                if (this.id_5463 != var3) {
                    id_10561(this, var3);
                }

                this.id_5909(var3, var5, var6);
                id_6469(this, var3, var5, var6);
            } else {
                if (this.id_9701 != var3) {
                    this.id_9701 = var3;
                    this.id_5053 = 0;
                }

                this.id_5053 = Math.min(1231800461 + -1231800453, this.id_5053 + 1);
            }
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        class_1309 var2 = this.id_1493();
        float var3 = this.id_1494();
        if (var2 != null && !var2.method_31481() && !(var3 <= 0.001F)) {
            int var4 = var2.method_5628();
            if (this.id_5463 != var4) {
                this.id_0206(var4);
            }

            TargetEspModule var5 = TargetEspModule.Cls_479();
            long var6 = System.nanoTime();
            this.id_5909(var4, var5, var6);
            double var8 = this.Cls_454(0, var6, var5) + var5.id_8164().id_0175();
            double var10 = this.Cls_454(1, var6, var5) + var5.id_8197().id_0175();
            double var12 = this.Cls_454(2, var6, var5);
            var10 += this.id_10785(var6) * var5.id_8202().id_0175() % 360.0;
            float var14 = var1.id_0333();
            float var15 = Math.max(0.0F, class_3532.method_16439(var14, this.id_8360, (float)id_8358.id_1127()));
            float var16 = this.id_3159(var6, var5);
            float var17 = var15 * var16;
            if (!(var17 <= 0.001F)) {
                float var18 = var5.id_7842().id_0175() * var17;
                float var19 = var18 * 0.5F;
                float var20 = var5.id_8194().id_0175() / 100.0F;
                float var21 = Math.min(var19, var18 * var20);
                float var22 = var5.id_7666().id_0175() * var17;
                float var23 = var5.id_8198().id_0175();
                int var24 = class_3532.method_15340(Math.round(var5.id_8199().id_0175()), 3, 10);
                int var25 = class_3532.method_15340(Math.round(var5.id_8196().id_0175()), 6, 16);
                this.id_2024(var5);
                float var26 = this.id_10789(var6, var4, var5);
                int var27 = var5.id_2841().id_0337().Cls_623();
                float var28 = class_3532.method_15363(var3 * var5.id_8167().id_0175(), 0.0F, 1.0F);
                class_243 var29 = this.id_1500(var2);
                class_243 var30 = var1.id_2095().method_19326();
                class_4587 var31 = var1.id_0335();
                var31.method_22903();

                try {
                    var31.method_22904(
                        var29.field_1352 - var30.field_1352,
                        var29.field_1351 - var30.field_1351 + var2.method_17682() * var5.id_4419().id_0175() / 100.0F,
                        var29.field_1350 - var30.field_1350
                    );
                    if (var5.id_5938().id_0179()) {
                        var31.method_22907(class_7833.field_40716.rotationDegrees(-var1.id_2095().method_19330()));
                    }

                    var31.method_22907(class_7833.field_40714.rotationDegrees((float)var8));
                    var31.method_22907(class_7833.field_40716.rotationDegrees((float)var10));
                    var31.method_22907(class_7833.field_40718.rotationDegrees((float)var12));
                    RenderSystem.enableBlend();
                    RenderSystem.disableCull();
                    RenderSystem.depthMask(false);
                    if (var5.id_7976().id_0179()) {
                        RenderSystem.disableDepthTest();
                    } else {
                        RenderSystem.enableDepthTest();
                    }

                    RenderSystem.setShader(class_10142.field_53876);
                    float var32 = var5.id_8200().id_0175();
                    if (var32 > 0.001F) {
                        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                        float var33 = var5.id_1820().id_0175();
                        int var34 = Math.max(3, var24 / 2 + 1);
                        int var35 = Math.max(6, var25 - 4);
                        this.id_10790(
                            var31.method_23760().method_23761(),
                            var19,
                            var21,
                            var22 * var33 * 1.35F,
                            var23,
                            var34,
                            var35,
                            var28 * var32 * 0.045F,
                            var26,
                            var27,
                            this.id_1233
                        );
                        this.id_10790(
                            var31.method_23760().method_23761(), var19, var21, var22 * var33, var23, var34, var35, var28 * var32 * 0.1F, var26, var27, this.id_1233
                        );
                    }

                    RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA);
                    this.id_10790(var31.method_23760().method_23761(), var19, var21, var22, var23, var24, var25, var28, var26, var27, this.id_6026);
                } finally {
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableBlend();
                    RenderSystem.enableCull();
                    RenderSystem.depthMask(true);
                    RenderSystem.enableDepthTest();
                    var31.method_22909();
                }
            }
        }
    }

    private int id_8901(TargetEspModule var1) {
        if (var1.id_8203().id_1907("Left")) {
            return -1;
        } else if (var1.id_8203().id_1907("Alternating")) {
            int var2 = this.id_10777;
            this.id_10777 = -this.id_10777;
            return var2;
        } else {
            return 1;
        }
    }

    private static double id_10061(double var0, double var2, double var4) {
        int var6 = Cls_254.Cls_589(-1211035664);
        var6 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var6, 27);
        var6 = (int)Double.doubleToLongBits(var4) ^ var6;
        int var7 = var6 ^ 2096870540;
        if ((var7 ^ var6) != 2096870540) {
            int var10000 = (Integer.rotateLeft(-886391940 ^ var6, 12) - -1635101889) * -886391939;
        }

        return class_3532.method_15350(var0, var2, var4);
    }

    private static class_4588 id_4086(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = 1562842455;
        var5 = Integer.rotateLeft(var5 * -1981516853, 18) ^ 1062615300;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 26);
        var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 14);
        int var6 = var5 ^ -972270295;
        if ((var6 ^ var5) != -972270295) {
            int var10000 = (-1691664258 ^ var5) - 1420452034;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static boolean id_10624() {
        int var0 = 1931504856;
        var0 = Integer.rotateLeft(var0 * -211894703, 19) ^ -836964677;
        int var1 = var0 ^ -539705645;
        if ((var1 ^ var0) != -539705645) {
            int var10000 = (-1393241589 ^ var0) + -1323019181;
        }

        return Cls_834.id_0025();
    }

    private static String[] g6w8ww21m6z(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private double id_10611(double var1) {
        try {
            int var3 = -1703269534;
            var3 = Integer.rotateLeft(var3 * 861288079, 28) ^ 1870197811;
            var3 = System.identityHashCode(this) ^ var3;
            var3 = Integer.rotateLeft((int)Double.doubleToLongBits(var1) ^ var3, 15);
            int var4 = var3 ^ 39198609;
            if ((var4 ^ var3) != 39198609) {
                int var10000 = (-1741933325 ^ var3) + -1076415134;
            }

            if ((723 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        return var1
            * var1
            * (
                Double.longBitsToDouble(-2909298404679761013L ^ -7518732623293463669L)
                    - Double.longBitsToDouble(-7811380798354269246L ^ -3199694779926881342L) * var1
            );
    }

    private static void id_6469(Cls_746 var0, int var1, TargetEspModule var2, long var3) {
        int var5 = 807003199;
        var5 = Integer.rotateLeft(var5 * 1177903649, 8) ^ -1342347656;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 21);
        var5 = var1 ^ var5;
        int var6 = var5 ^ 1885940985;
        if ((var6 ^ var5) != 1885940985) {
            int var10000 = (1081133254 ^ var5) - 666509575;
        }

        var0.id_2837(var1, var2, var3);
    }

    private static CallSite o7go69a7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ t7ruwud4 ^ var1.hashCode() ^ var5 + mv82z17su + var8 * 919118725) + t7ruwud4) ^ mv82z17su
                );
            }

            String[] var9 = g6w8ww21m6z(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private void id_2837(int var1, TargetEspModule var2, long var3) {
        try {
            int var13 = 1055000445;
            var13 = Integer.rotateLeft(var13 * -1733845313, 22) ^ -563347980;
            var13 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var13;
            int var14 = var13 ^ -1311024068;
            if ((var14 ^ var13) != -1311024068) {
                int var10000 = (-1892066495 ^ var13) - 909097131;
            }

            if ((842 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var15) {
            throw null;
        }

        int var5 = this.id_10791(var2);
        double var6 = id_10792(this, var5, var3, var2);
        double var8 = var2.id_8204().id_0175();
        int var10 = this.id_8901(var2);
        this.Cls_792[var5] = var6;
        this.id_5493[var5] = this.id_1915(this.id_5493[var5], var8) + var8 * var10;
        this.id_9482[var5] = var3;
        long var11 = Math.max(1L, Math.round(id_10793(var2.id_0215()))) * (654798330778007344L ^ 654798330777695600L);
        this.id_10775[var5] = var11;
        this.id_0483 = var1;
        this.id_6169 = var3;
    }

    private static CallSite id_10794(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1835707204;
            var15 = Integer.rotateLeft(var15 * -455112959, 16) ^ -931578087;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 20);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 2);
            int var16 = var15 ^ 159057879;
            if ((var16 ^ var15) != 159057879) {
                int var10000 = (1678879891 ^ var15) - -1450611939;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ VehicleControlModule ^ var1.hashCode()) + var5 + id_0258 + var8 ^ VehicleControlModule, 5) + id_0258);
            }

            String[] var9 = id_10795(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public void id_7039() {
        int var1 = -42630864;
        var1 = Integer.rotateLeft(var1 * -884262409, 23) ^ 1812172612;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ -292556945;
        if ((var2 ^ var1) != -292556945) {
            int var10000 = (335179359 ^ var1) + -426393178;
        }

        this.id_5463 = Integer.rotateLeft(-1620984895 ^ -1620853823, 14);
        this.id_0483 = 101754138 + 2045729510;
        this.id_6169 = 3407737350624056738L ^ -5815634686230719070L;
        this.id_9701 = 500779122 - -1646704526;
        this.id_5053 = 0;
        this.id_5438 = 1;
        this.id_10777 = 1;
        this.id_10796();
    }

    private void id_10790(Matrix4f var1, float var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9, int var10, int[] var11) {
        int var12 = var10 >> 16 & 0xFF;
        int var13 = var10 >> 8 & 0xFF;
        int var14 = var10 & 0xFF;
        int var15 = class_3532.method_15340(Math.round(var8 * 255.0F), 0, 255);
        class_287 var16 = class_289.method_1348().method_60827(class_5596.field_27379, class_290.field_1576);
        int var17 = 0;

        for (byte var18 = -1; var18 <= 1; var18 += 2) {
            for (byte var19 = -1; var19 <= 1; var19 += 2) {
                for (byte var20 = -1; var20 <= 1; var20 += 2) {
                    int var21 = var11[var17++];
                    int var22 = this.id_10797(var21 >> 16 & 0xFF, var12, var9);
                    int var23 = this.id_10797(var21 >> 8 & 0xFF, var13, var9);
                    int var24 = this.id_10797(var21 & 0xFF, var14, var9);
                    float var25 = var18 * var2;
                    float var26 = var19 * var2;
                    float var27 = var20 * var2;
                    this.id_10784(var16, var1, var25, var26, var27, var4, var7, var22, var23, var24, var15);
                    this.id_5947(var16, var1, var25, var26, var27, var18, var19, var20, 0, var3, var2, var5, var4, var6, var7, var22, var23, var24, var15);
                    this.id_5947(var16, var1, var25, var26, var27, var18, var19, var20, 1, var3, var2, var5, var4, var6, var7, var22, var23, var24, var15);
                    this.id_5947(var16, var1, var25, var26, var27, var18, var19, var20, 2, var3, var2, var5, var4, var6, var7, var22, var23, var24, var15);
                }
            }
        }

        class_286.method_43433(var16.method_60800());
    }

    private double Cls_454(int var1, long var2, TargetEspModule var4) {
        long var5 = 0L;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        int var15 = 0;
        int var13 = -1956947665;
        var13 = Integer.rotateLeft(var13 * 26546657, 6) ^ 1752747665;
        var13 = Integer.rotateRight(System.identityHashCode(this) ^ var13, 28);
        var13 = var1 ^ var13;
        int var14 = (int)(-296468234 * 322543817 + -898524962 ^ var13 ^ -4004709343516035523L ^ -4004709343516035523L);

        while (true) {
            var15 = ((var14 ^ var13) - -898524962) * 1285847417;
            switch (var15 & 15) {
                case 0:
                    if (var15 == -1054235408) {
                        int var120 = Integer.rotateLeft(-965658492 ^ var13, 11) - 202602295;
                        var9 = class_3532.method_15338(this.id_5493[var1]);
                        this.id_0482[var1] = var9;
                        this.Cls_792[var1] = var9;
                        this.id_5493[var1] = var9;
                        this.id_10775[var1] = 0L;
                        var11 = this.id_0482[var1];

                        try {
                            var15 += 3;
                            if ((-8684816652871898105L ^ var13 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var14 = Integer.reverse(Integer.reverse(72190187 * 322543817 + -898524962 ^ var13));
                        } catch (IllegalStateException var27) {
                            var14 = (int)(72190187 * 322543817 + -898524962 ^ var13 ^ -6788465427171622149L ^ -6788465427171622149L);
                        }

                        var15 -= 4;
                        continue;
                    }

                    if (var15 == -1252395360) {
                        int var119 = Integer.rotateRight(1891783242 ^ var13, 17) + -1411017167;

                        try {
                            var15 -= 4;
                            var14 = -296468234 * 322543817 + -898524962 ^ var13;
                        } catch (IllegalStateException var22) {
                            var14 = (int)(-296468234 * 322543817 + -898524962 ^ var13 ^ 6281796918773504070L ^ 6281796918773504070L);
                        }

                        var15 -= 2;
                        continue;
                    }

                    int var116 = Integer.rotateLeft(305270593 ^ var13, 5) + 946698266;
                    var116 = (int)(-3422558162185295025L ^ var13 ^ -4645318867173241648L);
                case 1:
                case 2:
                case 4:
                case 8:
                case 12:
                case 13:
                case 15:
                default:
                    break;
                case 3:
                    if (var15 == 239575203) {
                        int var114 = (Integer.rotateRight(-1364447310 ^ var13, 8) + 725050825) * -1364447309;
                        this.id_0482[var1] = this.id_5493[var1];
                        var11 = this.id_0482[var1];
                        var114 = (int)(5777867994566058098L ^ var13 ^ -4190332438443782769L);
                        var14 = Integer.reverse(Integer.reverse(72190187 * 322543817 + -898524962 ^ var13));
                        continue;
                    }
                    break;
                case 5:
                    if (var15 == 497216917) {
                        int var113 = (Integer.rotateRight(-639932141 ^ var13, 14) + 1710184584) * -639932141;

                        try {
                            if ((4339375231833787471L ^ var13 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var14 = -296468234 * 322543817 + -898524962 ^ var13 ^ -1312465086 ^ -1312465086;
                        } catch (UnsupportedOperationException var20) {
                            var14 = -296468234 * 322543817 + -898524962 ^ var13;
                        }

                        var15--;
                        continue;
                    }

                    if (var15 == -1654870635) {
                        int var111 = (Integer.rotateLeft(234508080 ^ var13, 4) + -1246939637) * 234508081;
                        var14 = Integer.reverse(Integer.reverse(-1126901916 * 322543817 + -898524962 ^ var13));
                        var111 = (Integer.rotateRight(-145687914 ^ var13, 17) - -148113563) * -145687913;

                        try {
                            var15 += 4;
                            if ((-8032497805283047837L ^ var13 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var14 = (-296468234 * 322543817 + -898524962 ^ var13) + 1334693089 - 1334693089;
                        } catch (NoSuchElementException var18) {
                            var14 = (int)(-296468234 * 322543817 + -898524962 ^ var13 ^ 210443406147527885L ^ 210443406147527885L);
                        }

                        var15 += 2;
                        continue;
                    }

                    int var109 = (Integer.rotateLeft(-1029930051 ^ var13, 11) - -1789816034) * -1029930051;
                    var109 = (int)(12997877376019279L ^ var13 ^ -6453514117562389107L);
                    break;
                case 6:
                    if (var15 == 44901526) {
                        int var106 = (Integer.rotateRight(-308632677 ^ var13, 16) + -904433920) * -308632677;
                        var14 = -1872686183 * 322543817 + -898524962 ^ var13 ^ -1442501596 ^ -1442501596;
                        var106 = (Integer.rotateLeft(-1241786756 ^ var13, 9) - 232560703) * -1241786755;
                        var14 = (-296468234 * 322543817 + -898524962 ^ var13) + 2000431227 - 2000431227;
                        var106 = (Integer.rotateRight(681495834 ^ var13, 8) + -275221151) * 681495835;
                        continue;
                    }

                    if (var15 == 728289158) {
                        int var102 = (Integer.rotateLeft(-571895371 ^ var13, 14) - -475642842) * -571895371;
                        var102 = (int)(2259469492072803151L ^ var13 ^ -9052091102555171993L);
                        var14 = Integer.reverse(Integer.reverse(2015261271 * 322543817 + -898524962 ^ var13));
                        var102 = (Integer.rotateLeft(1545643696 ^ var13, 14) + 743558795) * 1545643697;
                        var102 = (int)(1708779748905017949L ^ var13 ^ 7003472393748185788L);
                        var14 = (-296468234 * 322543817 + -898524962 ^ var13) + -503730670 - -503730670;
                        var15 += 2;
                        continue;
                    }

                    int var91 = (Integer.rotateRight(412650331 ^ var13, 6) + -19497152) * 412650331;
                    if (var15 == 412082262) {
                        var91 = (Integer.rotateLeft(-783446027 ^ var13, 13) - 1556221414) * -783446027;
                        var91 = (int)(1440907549327289167L ^ var13 ^ -4692606663260534225L);
                        if (id_10786()) {
                            var91 = (int)(-660587712589008915L ^ var13 ^ -4574622606115979141L);
                            var14 = (-1469835779 * 322543817 + -898524962 ^ var13) + -2041423624 - -2041423624;
                            var91 = (int)(-2467376254032019964L ^ var13 ^ -4481773307826399659L);
                            var14 = (2020838009 * 322543817 + -898524962 ^ var13) + 1249450659 - 1249450659;
                            var15 -= 5;
                        } else {
                            var14 = Integer.reverse(Integer.reverse(940383900 * 322543817 + -898524962 ^ var13));
                            var91 = (Integer.rotateLeft(-1396803172 ^ var13, 8) - -277980897) * -1396803171;
                            var14 = (657702842 * 322543817 + -898524962 ^ var13) + 910199469 - 910199469;
                            var15 -= 3;
                        }
                        continue;
                    }

                    if (var15 == -1080238506) {
                        var91 = Integer.rotateRight(572507786 ^ var13, 7) + 641116657;
                        var14 = 122776128 * 322543817 + -898524962 ^ var13;
                        var91 = Integer.rotateRight(-1324161842 ^ var13, 9) - 1973900333;

                        try {
                            var15--;
                            var14 = Integer.reverse(Integer.reverse(-296468234 * 322543817 + -898524962 ^ var13));
                        } catch (IllegalStateException var21) {
                            var14 = (int)(-296468234 * 322543817 + -898524962 ^ var13 ^ -6431894981562922588L ^ -6431894981562922588L);
                        }

                        var15 -= 2;
                        continue;
                    }

                    if (var15 == -122918410) {
                        var91 = Integer.rotateLeft(-2095524059 ^ var13, 3) - -463491914;
                        var91 = (int)(4731727503160568655L ^ var13 ^ 1099022457537900165L);
                        var14 = -296468234 * 322543817 + -898524962 ^ var13;
                        var15 += 4;
                        continue;
                    }

                    if (var15 == -296468234) {
                        var91 = (Integer.rotateRight(785357498 ^ var13, 8) + -1350476863) * 785357499;
                        if (id_10786()) {
                            try {
                                if ((6258848965528780799L ^ var13 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var14 = Integer.reverse(Integer.reverse(2020838009 * 322543817 + -898524962 ^ var13));
                            } catch (IllegalArgumentException var24) {
                                var14 = Integer.reverse(Integer.reverse(2020838009 * 322543817 + -898524962 ^ var13));
                            }

                            var15 -= 4;
                        } else {
                            try {
                                var15 += 3;
                                if ((-1674511768628656711L ^ var13 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var14 = (int)(657702842 * 322543817 + -898524962 ^ var13 ^ 6195700895607344236L ^ 6195700895607344236L);
                            } catch (NoSuchElementException var23) {
                                var14 = Integer.reverse(Integer.reverse(657702842 * 322543817 + -898524962 ^ var13));
                            }

                            var15 -= 5;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var15 == 373456391) {
                        int var89 = Integer.rotateLeft(425808044 ^ var13, 6) - 388391951;
                        var7 = id_10061((double)(var2 - this.id_9482[var1]) / var5, 0.0, 1.0);
                        if (var7 >= 1.0) {
                            var89 = (int)(2556304960236263177L ^ var13 ^ 6832598715819485986L);
                            var14 = (int)(-1054235408 * 322543817 + -898524962 ^ var13 ^ -3534752999320780509L ^ -3534752999320780509L);
                            var15 -= 5;
                        } else {
                            try {
                                if ((6368425859374465275L ^ var13 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var14 = 497825978 * 322543817 + -898524962 ^ var13 ^ -147432716 ^ -147432716;
                            } catch (IllegalArgumentException var26) {
                                var14 = (int)(497825978 * 322543817 + -898524962 ^ var13 ^ -3962493696390978530L ^ -3962493696390978530L);
                            }
                        }
                        continue;
                    }

                    if (var15 == 1037937159) {
                        int var87 = (Integer.rotateLeft(1009571509 ^ var13, 10) - 1305190182) * 1009571509;
                        var87 = (int)(-99509615576421553L ^ var13 ^ 891856874678800621L);
                        var14 = Integer.reverse(Integer.reverse(-296468234 * 322543817 + -898524962 ^ var13));
                        var15 -= 4;
                        continue;
                    }

                    int var83 = Integer.rotateLeft(-53144987 ^ var13, 18) - -1574250122;
                    var83 = (int)(4496769839764138831L ^ var13 ^ -8808896722677149410L);
                    if (var15 == 1528357959) {
                        var83 = (Integer.rotateLeft(-1209056591 ^ var13, 9) + 1247195818) * -1209056591;
                        var83 = (int)(8457175761979501391L ^ var13 ^ 2623490931402819434L);

                        try {
                            var15 += 5;
                            if ((5716597902763521423L ^ var13 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var14 = -296468234 * 322543817 + -898524962 ^ var13 ^ -951520039 ^ -951520039;
                        } catch (IllegalArgumentException var19) {
                            var14 = (-296468234 * 322543817 + -898524962 ^ var13) + 1297642091 - 1297642091;
                        }

                        var15 -= 5;
                        continue;
                    }
                    break;
                case 9:
                    if (var15 == 1795808857) {
                        int var81 = Integer.rotateRight(-311206482 ^ var13, 16) - -984221875;
                        var14 = -1437818498 * 322543817 + -898524962 ^ var13 ^ -1883511122 ^ -1883511122;
                        var81 = Integer.rotateLeft(405976324 ^ var13, 6) - -226391369;
                        var14 = -296468234 * 322543817 + -898524962 ^ var13;
                        var15 += 3;
                        continue;
                    }

                    if (var15 == 2020838009) {
                        int var79 = Integer.rotateRight(-1187293014 ^ var13, 10) + 1921866705;
                        var5 = this.id_10775[var1];
                        if (var5 <= 0L) {
                            try {
                                var15 -= 3;
                                if ((-5869345482805824171L ^ var13 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var14 = (239575203 * 322543817 + -898524962 ^ var13) + -24385608 - -24385608;
                            } catch (ArithmeticException var25) {
                                var14 = (int)(239575203 * 322543817 + -898524962 ^ var13 ^ -5531630888786441989L ^ -5531630888786441989L);
                            }
                        } else {
                            var14 = (int)(373456391 * 322543817 + -898524962 ^ var13 ^ 5533575033372797559L ^ 5533575033372797559L);
                            var79 = (Integer.rotateLeft(1986065212 ^ var13, 17) - 1511723903) * 1986065213;
                            var15--;
                        }
                        continue;
                    }

                    int var78 = (Integer.rotateRight(618627679 ^ var13, 7) - 2070833340) * 618627679;
                    break;
                case 10:
                    if (var15 == 657702842) {
                        int var77 = (Integer.rotateRight(-1517550478 ^ var13, 7) + 273819913) * -1517550477;
                        Cls_834.id_0022();
                        throw null;
                    }

                    if (var15 == 497825978) {
                        int var74 = (Integer.rotateLeft(2079278672 ^ var13, 18) + 106373867) * 2079278673;
                        var9 = id_10516(this, var7, var4);
                        this.id_0482[var1] = id_10798(var9, this.Cls_792[var1], this.id_5493[var1]);
                        var11 = this.id_0482[var1];
                        var14 = -2069409676 * 322543817 + -898524962 ^ var13 ^ 448227401 ^ 448227401;
                        var74 = (Integer.rotateLeft(-1897188803 ^ var13, 4) - 1389933726) * -1897188803;
                        var74 = (int)(5501599944291969871L ^ var13 ^ -4219728702386653854L);
                        var14 = (int)(72190187 * 322543817 + -898524962 ^ var13 ^ -2722812364319029823L ^ -2722812364319029823L);
                        var15 += 3;
                        continue;
                    }

                    if (var15 == -2125429878) {
                        int var68 = (Integer.rotateLeft(-280007139 ^ var13, 16) - -17042242) * -280007139;
                        var68 = (int)(3314016145154304847L ^ var13 ^ 9020854202082653738L);
                        var14 = 481900773 * 322543817 + -898524962 ^ var13;
                        var68 = Integer.rotateLeft(-1624226139 ^ var13, 6) - 1261841718;
                        var68 = (int)(6738203732700621647L ^ var13 ^ 3188692684637804244L);
                        var68 = (int)(1694247872002919336L ^ var13 ^ -6368700274181700905L);
                        var14 = (int)(-1175683577 * 322543817 + -898524962 ^ var13 ^ -6538990828281076513L ^ -6538990828281076513L);
                        var68 = (int)(1508887807735822344L ^ var13 ^ -5215668963925064656L);
                        var14 = -296468234 * 322543817 + -898524962 ^ var13;
                        var15 -= 4;
                        continue;
                    }
                    break;
                case 11:
                    if (var15 == 72190187) {
                        return var11;
                    }

                    if (var15 == 667505883) {
                        int var67 = Integer.rotateRight(-520522777 ^ var13, 15) - 1116907572;

                        try {
                            var15 -= 4;
                            var14 = (int)(-296468234 * 322543817 + -898524962 ^ var13 ^ 8081630878185878886L ^ 8081630878185878886L);
                        } catch (NoSuchElementException var17) {
                            var14 = -296468234 * 322543817 + -898524962 ^ var13 ^ 47705040 ^ 47705040;
                        }

                        var15--;
                        continue;
                    }

                    int var66 = (Integer.rotateLeft(1698370608 ^ var13, 15) + 1183125771) * 1698370609;
                    break;
                case 14:
                    if (var15 == 536424894) {
                        int var10000 = Integer.rotateRight(1222871142 ^ var13, 12) - -672455787;
                        var14 = (-2129276950 * 322543817 + -898524962 ^ var13) + 27031661 - 27031661;
                        var10000 = Integer.rotateLeft(277734220 ^ var13, 5) - 93070703;

                        try {
                            if ((5226557203598540001L ^ var13 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var14 = -296468234 * 322543817 + -898524962 ^ var13;
                        } catch (ArithmeticException var16) {
                            var14 = (-296468234 * 322543817 + -898524962 ^ var13) + -256728278 - -256728278;
                        }
                        continue;
                    }
            }

            int var118 = Integer.rotateRight(155273634 ^ var13, 4) + 591759833;
            var14 = Integer.reverse(Integer.reverse(-296468234 * 322543817 + -898524962 ^ var13));
        }
    }

    private float id_10789(long var1, int var3, TargetEspModule var4) {
        if (var4.ItemChamsModule().id_0179() && var3 == this.id_0483 && this.id_6169 != -9223372036854775808L) {
            long var5 = Math.max(1L, Math.round(var4.id_0215().id_0175())) * 1000000L;
            float var7 = class_3532.method_15363((float)(var1 - this.id_6169) / (float)var5, 0.0F, 1.0F);
            float var8 = 1.0F - this.id_10799(var7);
            return class_3532.method_15363(var8 * var4.Cls_105().id_0175(), 0.0F, 1.0F);
        } else {
            return 0.0F;
        }
    }

    private double id_10785(long var1) {
        int var3 = 6603297;
        var3 = Integer.rotateLeft(var3 * -823141617, 21) ^ 929946882;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 14);
        int var4 = var3 ^ 981999319;
        if ((var4 ^ var3) != 981999319) {
            int var10000 = (988601590 ^ var3) + 125581434;
        }

        return (var1 - this.id_10776) / Double.longBitsToDouble(1942887733034596798L ^ 6573931078870743486L);
    }

    private void id_10784(class_287 var1, Matrix4f var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, int var10, int var11) {
        try {
            int var32 = 957382401;
            var32 = Integer.rotateLeft(var32 * 615075917, 23) ^ -1424818344;
            var32 = System.identityHashCode(this) ^ var32;
            var32 = Float.floatToIntBits(var3) ^ var32;
            int var33 = var32 ^ -1494086056;
            if ((var33 ^ var32) != -1494086056) {
                int var10000 = (-1612549799 ^ var32) + 1600250493;
            }

            if ((626 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var34) {
            throw null;
        }

        if (id_10624()) {
            throw null;
        }

        float[] var12 = id_8757[var7];
        float[] var13 = id_6190[var7];
        float[] var14 = Cls_337[var7];
        float[] var15 = id_10774[var7];
        int var16 = var14.length - 1;

        for (int var17 = 0; var17 < var16; var17++) {
            float var18 = var6 * var14[var17];
            float var19 = var4 + var6 * var15[var17];
            float var20 = var6 * var14[var17 + 1];
            float var21 = var4 + var6 * var15[var17 + 1];

            for (int var22 = 0; var22 < var7; var22++) {
                int var23 = var22 + 1 == var7 ? 0 : var22 + 1;
                float var24 = var3 + var18 * var12[var22];
                float var25 = var5 + var18 * var13[var22];
                float var26 = var3 + var18 * var12[var23];
                float var27 = var5 + var18 * var13[var23];
                float var28 = var3 + var20 * var12[var22];
                float var29 = var5 + var20 * var13[var22];
                float var30 = var3 + var20 * var12[var23];
                float var31 = var5 + var20 * var13[var23];
                if (var17 == 0) {
                    id_10800(this, var1, var2, var3, var19, var5, var30, var21, var31, var28, var21, var29, var8, var9, var10, var11);
                } else if (var17 == var16 - 1) {
                    this.id_0321(var1, var2, var24, var19, var25, var26, var19, var27, var3, var21, var5, var8, var9, var10, var11);
                } else {
                    this.id_0321(var1, var2, var24, var19, var25, var26, var19, var27, var30, var21, var31, var8, var9, var10, var11);
                    this.id_0321(var1, var2, var24, var19, var25, var30, var21, var31, var28, var21, var29, var8, var9, var10, var11);
                }
            }
        }
    }

    private void id_8576(
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        int var10,
        int var11,
        int var12,
        int var13,
        int var14
    ) {
        int var45 = -2071880809;
        var45 = Integer.rotateLeft(var45 * 1404064479, 6) ^ -1332235774;
        var45 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var45, 17);
        var45 = Integer.rotateLeft(Float.floatToIntBits(var3) ^ var45, 11);
        int var46 = var45 ^ 2044919260;
        if ((var46 ^ var45) != 2044919260) {
            int var10000 = (-43817397 ^ var45) + 1977899051;
        }

        float var15 = var6 - var3;
        float var16 = var7 - var4;
        float var17 = var8 - var5;
        float var18 = var15 * var15 + var16 * var16 + var17 * var17;
        if (!(var18 <= Float.intBitsToFloat(-2082042819 - 1371193286))) {
            float var19 = class_3532.method_48119(var18);
            var15 *= var19;
            var16 *= var19;
            var17 *= var19;
            float var20 = var9 * Float.intBitsToFloat(-371651196 ^ -690634423);
            float var21 = var3 - var15 * var20;
            float var22 = var4 - var16 * var20;
            float var23 = var5 - var17 * var20;
            float var24 = var6 + var15 * var20;
            float var25 = var7 + var16 * var20;
            float var26 = var8 + var17 * var20;
            float var27;
            float var28;
            float var29;
            if (Math.abs(var16) < Float.intBitsToFloat(-882272077 ^ -200278315)) {
                var27 = -var17;
                var28 = 0.0F;
                var29 = var15;
            } else {
                var27 = 0.0F;
                var28 = var17;
                var29 = -var16;
            }

            float var30 = var27 * var27 + var28 * var28 + var29 * var29;
            float var31 = class_3532.method_48119(var30);
            var27 *= var31;
            var28 *= var31;
            var29 *= var31;
            float var32 = var16 * var29 - var17 * var28;
            float var33 = var17 * var27 - var15 * var29;
            float var34 = var15 * var28 - var16 * var27;
            float[] var35 = id_8757[var10];
            float[] var36 = id_6190[var10];

            for (int var37 = 0; var37 < var10; var37++) {
                int var38 = var37 + 1 == var10 ? 0 : var37 + 1;
                float var39 = (var27 * var35[var37] + var32 * var36[var37]) * var9;
                float var40 = (var28 * var35[var37] + var33 * var36[var37]) * var9;
                float var41 = (var29 * var35[var37] + var34 * var36[var37]) * var9;
                float var42 = (var27 * var35[var38] + var32 * var36[var38]) * var9;
                float var43 = (var28 * var35[var38] + var33 * var36[var38]) * var9;
                float var44 = (var29 * var35[var38] + var34 * var36[var38]) * var9;
                id_10801(
                    this,
                    var1,
                    var2,
                    var21 + var39,
                    var22 + var40,
                    var23 + var41,
                    var24 + var39,
                    var25 + var40,
                    var26 + var41,
                    var24 + var42,
                    var25 + var43,
                    var26 + var44,
                    var11,
                    var12,
                    var13,
                    var14
                );
                id_10802(
                    this,
                    var1,
                    var2,
                    var21 + var39,
                    var22 + var40,
                    var23 + var41,
                    var24 + var42,
                    var25 + var43,
                    var26 + var44,
                    var21 + var42,
                    var22 + var43,
                    var23 + var44,
                    var11,
                    var12,
                    var13,
                    var14
                );
            }
        }
    }

    private double id_1915(double var1, double var3) {
        double var5 = 0.0;
        int var9 = 0;
        int var7 = 1999564019;
        var7 = Integer.rotateLeft(var7 * -1946608567, 7) ^ 788273298;
        var7 = System.identityHashCode(this) ^ var7;
        int var8 = var7 - 2097819254 + -484014194 - -484014194;

        while (true) {
            var9 = var7 - var8;
            if (var9 > -165409175) {
                if (var9 > 782120409) {
                    if (var9 > 916167063) {
                        if (var9 == 1278768809) {
                            int var55 = Integer.rotateRight(127100174 ^ var7, 3) - -281617427;
                            var55 = (int)(-590534231833541463L ^ var7 ^ -212325561090686387L);
                            var8 = var7 - 14661158 + 478069501 - 478069501;
                            var55 = (int)(-4374145849457694749L ^ var7 ^ 3349572107295009606L);
                            var8 = (int)(var7 - 2097819254 ^ -7339682609679546245L ^ -7339682609679546245L);
                            var9 += 2;
                            continue;
                        }

                        if (var9 == 1459039898) {
                            int var54 = Integer.rotateLeft(1963084964 ^ var7, 17) - 799336215;

                            try {
                                var9 -= 2;
                                if ((4703261895484712477L ^ var7 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var8 = (int)(var7 - 2097819254 ^ -1919358884972860550L ^ -1919358884972860550L);
                            } catch (NoSuchElementException var14) {
                                var8 = var7 - 2097819254 ^ 1204767602 ^ 1204767602;
                            }

                            var9 += 4;
                            continue;
                        }

                        if (var9 == 2097819254) {
                            int var10000 = (Integer.rotateRight(-1114416585 ^ var7, 10) - -113931292) * -1114416585;
                            if (!Cls_834.id_0021()) {
                                try {
                                    var9 -= 2;
                                    if ((6428012024808453177L ^ var7 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var8 = var7 - 827203029;
                                } catch (NoSuchElementException var10) {
                                    var8 = var7 - 827203029 + -1222502770 - -1222502770;
                                }

                                var9 += 5;
                            } else {
                                var10000 = (int)(-8385702075743329553L ^ var7 ^ -164202630951159151L);
                                var8 = var7 - 904576592;
                                var10000 = (int)(-1527744828754163103L ^ var7 ^ 4983393404443719753L);
                                var8 = Integer.reverse(Integer.reverse(var7 - 683256671));
                            }
                            continue;
                        }
                    } else {
                        if (var9 == 827203029) {
                            int var62 = Integer.rotateRight(-1611932797 ^ var7, 6) + 1642935320;
                            id_1955();

                            try {
                                var9 += 3;
                                if ((-5212313641169864475L ^ var7 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var8 = (int)(var7 - 683256671 ^ 6612982871945289959L ^ 6612982871945289959L);
                            } catch (ArithmeticException var18) {
                                var8 = var7 - 683256671 + -1194235653 - -1194235653;
                            }

                            var9--;
                            continue;
                        }

                        if (var9 == 916167063) {
                            int var59 = (Integer.rotateRight(-1117998766 ^ var7, 10) + -224978903) * -1117998765;
                            var5 = Math.rint(var1 / var3) * var3;
                            var59 = (int)(-6242636385830783873L ^ var7 ^ -7214575345673371798L);
                            var8 = var7 - 634101688 ^ -2030859841 ^ -2030859841;
                            var59 = (int)(2109283030429917938L ^ var7 ^ -6481819360506439846L);
                            var8 = Integer.reverse(Integer.reverse(var7 - -165409175));
                            var9 -= 3;
                            continue;
                        }

                        int var58 = (Integer.rotateRight(475948186 ^ var7, 6) + 1942736353) * 475948187;
                    }
                } else if (var9 > 435181032) {
                    if (var9 == 683256671) {
                        int var68 = (Integer.rotateRight(221738131 ^ var7, 4) + -1642808056) * 221738131;
                        if (var3 <= 0.0) {
                            var8 = Integer.reverse(Integer.reverse(var7 - -778451061));
                            var68 = (Integer.rotateRight(73396734 ^ var7, 3) - -1946424067) * 73396735;
                            var9++;
                        } else {
                            try {
                                var9 += 2;
                                if ((-2895030092800107055L ^ var7 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var8 = var7 - 916167063 ^ 1826642943 ^ 1826642943;
                            } catch (IllegalArgumentException var17) {
                                var8 = var7 - 916167063 ^ -666170565 ^ -666170565;
                            }

                            var9 += 2;
                        }
                        continue;
                    }

                    if (var9 == 782120409) {
                        int var64 = Integer.rotateLeft(-1030820823 ^ var7, 11) + -1817429966;
                        var64 = (int)(16961152937683791L ^ var7 ^ 8743882824999349673L);
                        var8 = Integer.reverse(Integer.reverse(var7 - -599137522));
                        var64 = (Integer.rotateLeft(228692797 ^ var7, 4) - -1427213410) * 228692797;
                        var64 = (int)(-3525407012423406769L ^ var7 ^ -8687299532738251785L);
                        var8 = Integer.reverse(Integer.reverse(var7 - 2097819254));
                        var9++;
                        continue;
                    }

                    int var63 = (Integer.rotateRight(-79543077 ^ var7, 18) + 1902376384) * -79543077;
                } else {
                    if (var9 == 150208463) {
                        int var74 = (Integer.rotateRight(1929812759 ^ var7, 17) - -232102140) * 1929812759;
                        var8 = var7 - 633417748;
                        var74 = (Integer.rotateRight(2042761115 ^ var7, 18) + -1025670400) * 2042761115;
                        var74 = (int)(2541806000404012617L ^ var7 ^ 7160425030901689181L);
                        var8 = Integer.reverse(Integer.reverse(var7 - 1354074075));
                        var74 = (int)(6825952083704867783L ^ var7 ^ -5480130251765247836L);
                        var8 = var7 - 2097819254 + -1324555471 - -1324555471;
                        var9 += 5;
                        continue;
                    }

                    if (var9 == 435181032) {
                        int var71 = (Integer.rotateRight(-1146760486 ^ var7, 10) + -1116592223) * -1146760485;
                        var8 = var7 - -1936781892 + 807956063 - 807956063;
                        var71 = (Integer.rotateLeft(-1293359307 ^ var7, 9) - -1366188378) * -1293359307;
                        var71 = (int)(8095863579528719183L ^ var7 ^ 8025558684433730917L);

                        try {
                            var9--;
                            if ((-4104925723953616785L ^ var7 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var8 = (int)(var7 - 2097819254 ^ 2950301826283572731L ^ 2950301826283572731L);
                        } catch (ArithmeticException var16) {
                            var8 = var7 - 2097819254 ^ 551356093 ^ 551356093;
                        }

                        var9 += 2;
                        continue;
                    }

                    int var70 = Integer.rotateRight(1220944166 ^ var7, 12) - -732192043;
                }
            } else if (var9 > -1239289103) {
                if (var9 > -778451061) {
                    if (var9 == -490294802) {
                        int var81 = (Integer.rotateRight(-823082982 ^ var7, 12) + 327475809) * -823082981;
                        var8 = var7 - 733189207;
                        var81 = (Integer.rotateLeft(1199688473 ^ var7, 11) + -1391118526) * 1199688473;
                        var81 = (int)(-8848617636891399345L ^ var7 ^ 3979074419241297847L);
                        var81 = (int)(-7367515572539884461L ^ var7 ^ 6507410640783580755L);
                        var8 = var7 - 2097819254;
                        var9++;
                        continue;
                    }

                    if (var9 == -183664154) {
                        int var78 = Integer.rotateLeft(1950673836 ^ var7, 17) - 414591247;
                        var8 = Integer.reverse(Integer.reverse(var7 - -161438991));
                        var78 = Integer.rotateLeft(1437695365 ^ var7, 13) - 1692127830;
                        var78 = (int)(-7564970161156592817L ^ var7 ^ 6485327611872969686L);

                        try {
                            var9 += 5;
                            if ((48447574006070813L ^ var7 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var8 = (int)(var7 - 2097819254 ^ -6319117176858006368L ^ -6319117176858006368L);
                        } catch (IllegalArgumentException var11) {
                            var8 = Integer.reverse(Integer.reverse(var7 - 2097819254));
                        }

                        var9 += 4;
                        continue;
                    }

                    if (var9 == -165409175) {
                        return var5;
                    }
                } else {
                    if (var9 == -973753659) {
                        int var87 = Integer.rotateLeft(1606429733 ^ var7, 14) - -1667041354;
                        var87 = (int)(-7101470622150759601L ^ var7 ^ -486244611296553164L);

                        try {
                            var9 += 5;
                            if ((3307064845421844595L ^ var7 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var8 = (int)(var7 - 2097819254 ^ -327434134527301393L ^ -327434134527301393L);
                        } catch (ArithmeticException var12) {
                            var8 = Integer.reverse(Integer.reverse(var7 - 2097819254));
                        }

                        var9 -= 3;
                        continue;
                    }

                    if (var9 == -778451061) {
                        int var85 = (Integer.rotateRight(337488854 ^ var7, 5) - 1945464357) * 337488855;
                        var5 = var1;
                        var85 = (int)(-5648167430110723544L ^ var7 ^ -6468475213859860758L);
                        var8 = Integer.reverse(Integer.reverse(var7 - -165409175));
                        var9 += 2;
                        continue;
                    }
                }
            } else if (var9 > -1649036899) {
                if (var9 == -1275116277) {
                    int var92 = Integer.rotateLeft(-2003939871 ^ var7, 4) + -1919349382;
                    var92 = (int)(5349400992109882191L ^ var7 ^ 4235779598001453480L);
                    var8 = var7 - -305663312 ^ 1322781702 ^ 1322781702;
                    var92 = Integer.rotateLeft(-729312051 ^ var7, 13) - -1060592626;
                    var92 = (int)(1600250045734906703L ^ var7 ^ -8606234739445497413L);
                    var8 = (int)(var7 - 2097819254 ^ -6480609792133344431L ^ -6480609792133344431L);
                    var9 -= 5;
                    continue;
                }

                if (var9 == -1239289103) {
                    int var90 = (Integer.rotateRight(690000690 ^ var7, 8) + -11570615) * 690000691;
                    var8 = Integer.reverse(Integer.reverse(var7 - 1687658262));
                    var90 = (Integer.rotateLeft(-690527404 ^ var7, 13) - 141731431) * -690527403;

                    try {
                        var9++;
                        if ((-2791824677622869147L ^ var7 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var8 = var7 - 2097819254 + -1182331078 - -1182331078;
                    } catch (UnsupportedOperationException var15) {
                        var8 = var7 - 2097819254 + 137416834 - 137416834;
                    }

                    var9 += 2;
                    continue;
                }

                int var89 = (Integer.rotateRight(261011323 ^ var7, 4) + -425339104) * 261011323;
            } else {
                if (var9 == -1975558780) {
                    int var101 = Integer.rotateRight(-1026251805 ^ var7, 11) + -1675790408;
                    var101 = (int)(-284345522457684797L ^ var7 ^ 7489825295141197258L);
                    var8 = var7 - 2097819254;
                    var9 -= 5;
                    continue;
                }

                if (var9 == -1649036899) {
                    int var98 = (Integer.rotateLeft(144301397 ^ var7, 4) - 251620486) * 144301397;
                    var98 = (int)(-3878879762867492017L ^ var7 ^ 1990735183757195655L);
                    var8 = (int)(var7 - -1830169384 ^ 7978593843307971372L ^ 7978593843307971372L);
                    var98 = (Integer.rotateLeft(1526530396 ^ var7, 14) - 151046495) * 1526530397;

                    try {
                        var9++;
                        var8 = Integer.reverse(Integer.reverse(var7 - 2097819254));
                    } catch (UnsupportedOperationException var13) {
                        var8 = var7 - 2097819254;
                    }

                    var9 -= 5;
                    continue;
                }

                int var96 = (Integer.rotateLeft(754549112 ^ var7, 8) + 1989430467) * 754549113;
            }

            int var97 = Integer.rotateLeft(1280249740 ^ var7, 12) - 1106280751;
            var8 = Integer.reverse(Integer.reverse(var7 - 2097819254));
        }
    }

    private double id_10803(double var1, TargetEspModule var3) {
        try {
            int var6 = -303389561;
            var6 = Integer.rotateLeft(var6 * 1905788865, 12) ^ 1894496676;
            var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 6);
            var6 = (int)Double.doubleToLongBits(var1) ^ var6;
            int var7 = var6 ^ -2056614768;
            if ((var7 ^ var6) != -2056614768) {
                int var10000 = (1753229335 ^ var6) - 768775413;
            }

            if ((286 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var3.id_8207().id_1907("Linear")) {
            return var1;
        } else if (id_4414(var3.id_8207(), "Snappy")) {
            double var4 = 1.0 - var1;
            return 1.0 - var4 * var4 * var4 * var4;
        } else {
            return this.id_10611(var1);
        }
    }

    private int id_10791(TargetEspModule var1) {
        try {
            int var3 = -1164698571;
            var3 = Integer.rotateLeft(var3 * 1640504919, 14) ^ -71841614;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ -323399119;
            if ((var4 ^ var3) != -323399119) {
                int var10000 = (1445809668 ^ var3) - 1766309237;
            }

            if ((811 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (id_10804(var1).id_1907("Sideways")) {
            return 1;
        }

        if (id_10805(var1.id_8205(), "Flip")) {
            return 0;
        }

        if (var1.id_8205().id_1907("Roll")) {
            return 2;
        }

        if (Cls_779(var1).id_1907("Random")) {
            return id_5797(ThreadLocalRandom.current(), 3);
        }

        int var2 = this.id_5438;

        this.id_5438 = switch (this.id_5438) {
            case 0 -> 2;
            case 1 -> 0;
            default -> 1;
        };
        return var2;
    }

    private float id_10799(float var1) {
        int var4 = 0;
        int var2 = 1245821074;
        var2 = Integer.rotateLeft(var2 * 1095801909, 28) ^ -1359679547;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 24);
        int var3 = (var2 ^ 68677559 ^ 781389231) + 781389231;

        while (true) {
            var4 = var3 - 781389231 ^ 781389231 ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 104684136) {
                        int var63 = Integer.rotateRight(-1583234358 ^ var2, 7) + -1762380367;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -305841680 ^ 781389231) + 781389231));
                        var63 = (Integer.rotateLeft(-1570249771 ^ var2, 7) - -1359858170) * -1570249771;
                        var63 = (int)(6977568857176468303L ^ var2 ^ 7395054736601869435L);
                        var3 = (var2 ^ 68677559 ^ 781389231) + 781389231 ^ -1021532323 ^ -1021532323;
                        var4 += 5;
                        continue;
                    }

                    if (var4 == -2051509608) {
                        int var61 = Integer.rotateLeft(1086841512 ^ var2, 11) + -594407021;
                        var61 = (int)(611111241590123446L ^ var2 ^ -3913699786363257561L);
                        var3 = (var2 ^ 68677559 ^ 781389231) + 781389231 ^ 972796042 ^ 972796042;
                        var4 += 3;
                        continue;
                    }

                    int var59 = (Integer.rotateRight(1850605151 ^ var2, 16) - 1607429308) * 1850605151;
                    break;
                case 2:
                    if (var4 == 1935318826) {
                        int var55 = (Integer.rotateRight(1116461875 ^ var2, 11) + 323824232) * 1116461875;
                        var3 = (var2 ^ -657785347 ^ 781389231) + 781389231 + 1234222693 - 1234222693;
                        var55 = Integer.rotateLeft(-819195988 ^ var2, 12) - 447972623;
                        var3 = (var2 ^ -147946596 ^ 781389231) + 781389231;
                        var55 = (Integer.rotateLeft(789109077 ^ var2, 8) - -1234177914) * 789109077;
                        var55 = (int)(-1316608651823879345L ^ var2 ^ 1414274431453787813L);
                        var3 = (var2 ^ 68677559 ^ 781389231) + 781389231 ^ -1756145157 ^ -1756145157;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == 67300803) {
                        int var53 = (Integer.rotateLeft(-2141026824 ^ var2, 3) + -1874077629) * -2141026823;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 68677559 ^ 781389231) + 781389231));
                        var53 = (Integer.rotateRight(-479664449 ^ var2, 15) - -1911451556) * -479664449;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -930144204) {
                        int var51 = (Integer.rotateLeft(-1476264899 ^ var2, 8) - 1553672862) * -1476264899;
                        var51 = (int)(7688579149473311567L ^ var2 ^ 6444795215226697911L);

                        try {
                            var4--;
                            if ((3022054570187982195L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (int)((var2 ^ 68677559 ^ 781389231) + 781389231 ^ 6722652718637689646L ^ 6722652718637689646L);
                        } catch (NoSuchElementException var5) {
                            var3 = (int)((var2 ^ 68677559 ^ 781389231) + 781389231 ^ 7836798976553998118L ^ 7836798976553998118L);
                        }
                        continue;
                    }

                    if (var4 == 371679036) {
                        int var47 = (Integer.rotateRight(474052447 ^ var2, 6) - 1883968444) * 474052447;
                        var3 = (var2 ^ -200611724 ^ 781389231) + 781389231 ^ 2136981938 ^ 2136981938;
                        var47 = Integer.rotateRight(-926502545 ^ var2, 12) - 1416436652;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1489796915 ^ 781389231) + 781389231));
                        var47 = Integer.rotateLeft(-280029751 ^ var2, 16) + -17743214;
                        var47 = (int)(3314011558129232719L ^ var2 ^ -8459867751555926486L);
                        var3 = (var2 ^ 68677559 ^ 781389231) + 781389231;
                        var4 += 2;
                        continue;
                    }

                    if (var4 == -40775372) {
                        int var44 = Integer.rotateRight(902891150 ^ var2, 9) - -2001900947;
                        var3 = (var2 ^ 1140803488 ^ 781389231) + 781389231 + 508791249 - 508791249;
                        var44 = (Integer.rotateLeft(1668207640 ^ var2, 15) + 248073763) * 1668207641;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 68677559 ^ 781389231) + 781389231));
                        var44 = Integer.rotateLeft(1345097920 ^ var2, 13) + -1178392965;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == 35831965) {
                        int var43 = Integer.rotateRight(1901400331 ^ var2, 17) + -1112887408;

                        try {
                            var4++;
                            if ((8611413150621658521L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)((var2 ^ 68677559 ^ 781389231) + 781389231 ^ 5175862026571501019L ^ 5175862026571501019L);
                        } catch (IllegalStateException var6) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 68677559 ^ 781389231) + 781389231));
                        }

                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 568897933) {
                        int var42 = Integer.rotateLeft(574437580 ^ var2, 7) - 700940271;
                        return var1 * var1 * (Float.intBitsToFloat(-601092824 - -1679028952) - 2.0F * var1);
                    }

                    if (var4 == 450499141) {
                        int var41 = (Integer.rotateRight(-529392557 ^ var2, 15) + 841944392) * -529392557;

                        try {
                            var4 -= 5;
                            if ((-1530950745233984487L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (var2 ^ 68677559 ^ 781389231) + 781389231 + 1222181132 - 1222181132;
                        } catch (IllegalStateException var7) {
                            var3 = (int)((var2 ^ 68677559 ^ 781389231) + 781389231 ^ 1386625678656453842L ^ 1386625678656453842L);
                        }

                        var4 += 4;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == 1405532694) {
                        int var40 = (Integer.rotateRight(1508985211 ^ var2, 14) + -392854240) * 1508985211;
                        id_10806();
                        throw null;
                    }

                    if (var4 == 1252963726) {
                        int var38 = (Integer.rotateRight(-482640354 ^ var2, 15) - -2003704611) * -482640353;
                        var3 = (var2 ^ -466723646 ^ 781389231) + 781389231;
                        var38 = (Integer.rotateRight(220474551 ^ var2, 4) - -1681979036) * 220474551;
                        var3 = (var2 ^ 68677559 ^ 781389231) + 781389231 + 1663870448 - 1663870448;
                        continue;
                    }

                    int var37 = (Integer.rotateRight(1964290963 ^ var2, 17) + 836722184) * 1964290963;
                    break;
                case 7:
                    if (var4 == 133244943) {
                        int var34 = (Integer.rotateRight(1645284698 ^ var2, 15) + -462537439) * 1645284699;
                        var3 = (var2 ^ 1043950768 ^ 781389231) + 781389231;
                        var34 = (Integer.rotateRight(886010430 ^ var2, 9) - 1769764029) * 886010431;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1323070397 ^ 781389231) + 781389231));
                        var34 = (Integer.rotateLeft(-1281630244 ^ var2, 9) - -1002587425) * -1281630243;
                        var3 = (var2 ^ 68677559 ^ 781389231) + 781389231 + 1997338762 - 1997338762;
                        var4++;
                        continue;
                    }

                    if (var4 == 68677559) {
                        int var31 = (Integer.rotateRight(-931220937 ^ var2, 12) - 1270166500) * -931220937;
                        if (id_7159()) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -937161196 ^ 781389231) + 781389231));
                            var31 = Integer.rotateRight(-628754101 ^ var2, 14) + 2056703824;
                            var3 = (var2 ^ 568897933 ^ 781389231) + 781389231;
                            var4 += 2;
                        } else {
                            var3 = (int)((var2 ^ -1963849235 ^ 781389231) + 781389231 ^ -2999462482973877011L ^ -2999462482973877011L);
                            var31 = Integer.rotateRight(-2003203346 ^ var2, 4) - -1896517107;
                            var3 = (var2 ^ 1405532694 ^ 781389231) + 781389231;
                        }
                        continue;
                    }

                    int var10000 = Integer.rotateRight(-2036631325 ^ var2, 3) + 1362182840;
            }

            int var60 = Integer.rotateLeft(1049295456 ^ var2, 10) + -1758334757;
            var3 = Integer.reverse(Integer.reverse((var2 ^ 68677559 ^ 781389231) + 781389231));
        }
    }

    private void id_10796() {
        int var1 = 0;
        int var4 = 0;
        int var2 = 1822339041;
        var2 = Integer.rotateLeft(var2 * 1566868807, 24) ^ -1445158011;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 5);
        int var3 = (int)(Integer.rotateLeft(var2 ^ 121047229, 14) ^ 3607560534693423918L ^ 3607560534693423918L);

        while (true) {
            var4 = Integer.rotateRight(var3, 14) ^ var2;
            if (var4 == 562615865) {
                int var10000 = Integer.rotateLeft(-950805624 ^ var2, 11) + 663041203;
                var3 = (int)(Integer.rotateLeft(var2 ^ -593794110, 14) ^ -468951531063618546L ^ -468951531063618546L);
                var10000 = Integer.rotateLeft(1199393153 ^ var2, 11) + -1400273446;
                var10000 = (int)(-8804563951177897137L ^ var2 ^ 3605275650169546318L);
                var3 = Integer.rotateLeft(var2 ^ -1236611809, 14);
                var10000 = Integer.rotateLeft(526871045 ^ var2, 6) - -773622314;
                var10000 = (int)(-2461845875822630065L ^ var2 ^ 8430882650896995962L);
                var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 121047229, 14)));
                var4 -= 2;
            } else if (var4 != 121047229) {
                if (var4 != 1976341412) {
                    switch (var4) {
                        case -2055712258:
                            int var59 = (Integer.rotateLeft(2019849424 ^ var2, 18) + -1735932821) * 2019849425;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 121047229, 14)));
                            var59 = (Integer.rotateRight(967267762 ^ var2, 10) + -6225975) * 967267763;
                            var4 += 4;
                            break;
                        case -926551935:
                            int var56 = (Integer.rotateRight(707348123 ^ var2, 8) + 526199808) * 707348123;
                            var56 = (int)(6211994326714263328L ^ var2 ^ 2497845934632141243L);
                            var3 = Integer.rotateLeft(var2 ^ -1049531349, 14);
                            var56 = (int)(-1909578306534993484L ^ var2 ^ 6646007735757203246L);
                            var3 = Integer.rotateLeft(var2 ^ 121047229, 14);
                            var4 -= 3;
                            break;
                        case -614080661:
                            int var53 = Integer.rotateLeft(9282820 ^ var2, 3) - 361011895;
                            var3 = (int)(Integer.rotateLeft(var2 ^ 121047229, 14) ^ -98099890885096500L ^ -98099890885096500L);
                            var53 = Integer.rotateLeft(1318877293 ^ var2, 12) - -1991232402;
                            var53 = (int)(-8345497419716957361L ^ var2 ^ 5895356060687447436L);
                            var4++;
                            break;
                        case -492618794:
                            int var51 = Integer.rotateLeft(-314259700 ^ var2, 16) - -1078871633;
                            var3 = Integer.rotateLeft(var2 ^ 121047229, 14);
                            var51 = Integer.rotateRight(-916518942 ^ var2, 12) + 1725928345;
                            var4 -= 5;
                            break;
                        case 39524966:
                            int var48 = (Integer.rotateLeft(517642613 ^ var2, 6) - -1059703706) * 517642613;
                            var48 = (int)(-2564739204742059185L ^ var2 ^ -7791083206891531007L);
                            if (var1 >= 3) {
                                var3 = (int)(Integer.rotateLeft(var2 ^ 120791234, 14) ^ -1872252839176543834L ^ -1872252839176543834L);
                                var48 = Integer.rotateLeft(-1657298772 ^ var2, 6) - 236590095;
                                var3 = (int)(Integer.rotateLeft(var2 ^ 1738280697, 14) ^ -5305666199756033925L ^ -5305666199756033925L);
                                var4 += 2;
                            } else {
                                try {
                                    var4 += 2;
                                    if ((4264465503298017469L ^ var2 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var3 = Integer.rotateLeft(var2 ^ 1959671110, 14) + -1151092656 - -1151092656;
                                } catch (ArithmeticException var8) {
                                    var3 = Integer.rotateLeft(var2 ^ 1959671110, 14) ^ 72695512 ^ 72695512;
                                }

                                var4 -= 5;
                            }
                            break;
                        case 78544508:
                            int var47 = (Integer.rotateLeft(-1652139340 ^ var2, 6) - 396532487) * -1652139339;

                            try {
                                var4 -= 4;
                                if ((1877099663793901121L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ 121047229, 14);
                            } catch (IllegalStateException var7) {
                                var3 = (int)(Integer.rotateLeft(var2 ^ 121047229, 14) ^ -7298809152487924148L ^ -7298809152487924148L);
                            }
                            break;
                        case 949314640:
                            int var45 = Integer.rotateRight(-565467582 ^ var2, 14) + -276381383;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1623903976, 14)));
                            var45 = Integer.rotateLeft(-264446012 ^ var2, 17) - 465352695;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 121047229, 14)));
                            break;
                        case 964063277:
                            int var41 = (Integer.rotateLeft(-816123691 ^ var2, 12) - 543213830) * -816123691;
                            var41 = (int)(1002155268283624271L ^ var2 ^ 4656866163160626689L);
                            var3 = Integer.rotateLeft(var2 ^ 1146931204, 14);
                            var41 = Integer.rotateLeft(1647518889 ^ var2, 15) + -393277518;
                            var41 = (int)(-6881066386717349041L ^ var2 ^ -1704468310500250414L);

                            try {
                                if ((-8629433991803325255L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ 121047229, 14) ^ 1347659994 ^ 1347659994;
                            } catch (IllegalStateException var5) {
                                var3 = Integer.rotateLeft(var2 ^ 121047229, 14) ^ 141751408 ^ 141751408;
                            }

                            var4 -= 5;
                            break;
                        case 1411093825:
                            int var40 = Integer.rotateLeft(333495564 ^ var2, 5) - 1821672367;

                            try {
                                if ((-4806029854269129523L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ 121047229, 14) + 1291219046 - 1291219046;
                            } catch (ArithmeticException var6) {
                                var3 = Integer.rotateLeft(var2 ^ 121047229, 14) + 726057535 - 726057535;
                            }

                            var4 += 2;
                            break;
                        case 1738280697:
                            int var39 = (Integer.rotateRight(28550774 ^ var2, 3) - 958318469) * 28550775;
                            return;
                        case 1959671110:
                            int var37 = Integer.rotateLeft(166532109 ^ var2, 4) - 940772558;
                            var37 = (int)(-3792107645233206449L ^ var2 ^ -8570205942426616978L);
                            this.Cls_792[var1] = 0.0;
                            this.id_5493[var1] = 0.0;
                            this.id_0482[var1] = 0.0;
                            this.id_9482[var1] = 0L;
                            this.id_10775[var1] = 0L;
                            var1++;

                            try {
                                var4 += 5;
                                var3 = Integer.rotateLeft(var2 ^ 39524966, 14) ^ -609735213 ^ -609735213;
                            } catch (NoSuchElementException var9) {
                                var3 = Integer.rotateLeft(var2 ^ 39524966, 14) ^ 1229388721 ^ 1229388721;
                            }
                            break;
                        default:
                            int var36 = Integer.rotateLeft(228084480 ^ var2, 4) + -1446071237;
                            var3 = Integer.rotateLeft(var2 ^ 121047229, 14) ^ -576589781 ^ -576589781;
                    }
                } else {
                    int var61 = Integer.rotateLeft(-1658788224 ^ var2, 6) + 190417083;
                    var3 = Integer.rotateLeft(var2 ^ -1967774521, 14);
                    var61 = (Integer.rotateLeft(-552115011 ^ var2, 14) - 137548318) * -552115011;
                    var61 = (int)(2136336250030058319L ^ var2 ^ 7525659125795624602L);
                    var3 = Integer.rotateLeft(var2 ^ 121047229, 14);
                    var61 = Integer.rotateLeft(2106725956 ^ var2, 18) - 957239671;
                }
            } else {
                int var65 = (Integer.rotateLeft(708381744 ^ var2, 8) + 558242059) * 708381745;
                var1 = 0;
                var3 = Integer.rotateLeft(var2 ^ 39524966, 14) + 1683997582 - 1683997582;
                var4++;
            }
        }
    }

    private int id_10797(int var1, int var2, float var3) {
        try {
            int var4 = -1168029661;
            var4 = Integer.rotateLeft(var4 * 208854953, 13) ^ -1458344639;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 7);
            var4 = Integer.rotateLeft(var1 ^ var4, 25);
            int var5 = var4 ^ -1888447482;
            if ((var5 ^ var4) != -1888447482) {
                int var10000 = (890362917 ^ var4) - -526167350;
            }

            if ((352 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        return class_3532.method_15340(Math.round(var1 + (var2 - var1) * var3), 0, 934911554 - 934911299);
    }

    private void id_0206(int var1) {
        int var2 = Cls_254.Cls_589(1440879888);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -546529217;
        if ((var3 ^ var2) != -546529217) {
            int var10000 = Integer.rotateRight(-1970358993 ^ var2, 4) - -878342164;
        }

        this.id_5463 = var1;
        this.id_5438 = 1;
        this.id_10777 = 1;
        this.id_0483 = Integer.rotateLeft(1210172529 ^ 1210156145, 17);
        this.id_6169 = -1319839749552591380L ^ 7903532287302184428L;
        this.id_10796();
    }

    private static float id_10783(int var0) {
        int var1 = -835742104;
        var1 = Integer.rotateLeft(var1 * 1699716139, 25) ^ 1986936007;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -2023473647;
        if ((var2 ^ var1) != -2023473647) {
            int var10000 = (1229695097 ^ var1) - -1668070207;
        }

        return Float.intBitsToFloat(var0);
    }

    private static void id_10800(
        Cls_746 var0,
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        int var12,
        int var13,
        int var14,
        int var15
    ) {
        int var16 = 1445577021;
        var16 = Integer.rotateLeft(var16 * 2006599933, 18) ^ -1802097821;
        var16 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var16, 24);
        var16 = Integer.rotateLeft(Float.floatToIntBits(var4) ^ var16, 8);
        int var17 = var16 ^ 778962605;
        if ((var17 ^ var16) != 778962605) {
            int var10000 = (2017970064 ^ var16) - 538465513;
        }

        var0.id_0321(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
    }

    private static int id_7540(class_1309 var0) {
        int var1 = 320806333;
        var1 = Integer.rotateLeft(var1 * -944546357, 4) ^ 153964833;
        int var2 = var1 ^ 1780451693;
        if ((var2 ^ var1) != 1780451693) {
            int var10000 = (2030081232 ^ var1) - -1325252088;
        }

        return var0.method_5628();
    }

    private static double id_10516(Cls_746 var0, double var1, TargetEspModule var3) {
        int var4 = -259300597;
        var4 = Integer.rotateLeft(var4 * 414554391, 23) ^ -634759848;
        var4 = (int)Double.doubleToLongBits(var1) ^ var4;
        int var5 = var4 ^ 293513246;
        if ((var5 ^ var4) != 293513246) {
            int var10000 = (-503985387 ^ var4) + -760310873;
        }

        return var0.id_10803(var1, var3);
    }

    private static String[] id_10795(String var0) {
        int var5 = Cls_254.Cls_589(-1673069870);
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 5);
        int var6 = var5 ^ 1671092016;
        if ((var6 ^ var5) != 1671092016) {
            int var10000 = Integer.rotateRight(-2347550 ^ var5, 18) + 470425;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_10787(class_1309 var0) {
        int var1 = Cls_254.Cls_589(260894727);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1940329645;
        if ((var2 ^ var1) != -1940329645) {
            int var10000 = (Integer.rotateLeft(-2083251372 ^ var1, 3) - -83038617) * -2083251371;
        }

        return var0.method_31481();
    }

    private static void id_1955() {
        int var0 = -619430970;
        var0 = Integer.rotateLeft(var0 * -1530352911, 28) ^ -1138907928;
        int var1 = var0 ^ 1305001825;
        if ((var1 ^ var0) != 1305001825) {
            int var10000 = (-1763933017 ^ var0) - -312580972;
        }

        Cls_834.id_0022();
    }

    private static String id_4742(String var0, int var1, int var2, int var3) {
        int var4 = 1752348587;
        var4 = Integer.rotateLeft(var4 * -112147873, 21) ^ -1007863365;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 11);
        var4 = Integer.rotateLeft(var1 ^ var4, 22);
        int var5 = var4 ^ 1079459475;
        if ((var5 ^ var4) != 1079459475) {
            int var10000 = (673548600 ^ var4) - 1536381537;
        }

        return id_1559(var0, var1, var2, var3);
    }

    private static void id_10561(Cls_746 var0, int var1) {
        int var2 = 1851587970;
        var2 = Integer.rotateLeft(var2 * 535990237, 11) ^ -299620967;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft(var1 ^ var2, 2);
        int var3 = var2 ^ 1330589401;
        if ((var3 ^ var2) != 1330589401) {
            int var10000 = (554947419 ^ var2) + 989758509;
        }

        var0.id_0206(var1);
    }

    private static float id_10793(Cls_366 var0) {
        int var1 = -642479326;
        var1 = Integer.rotateLeft(var1 * 1989909797, 3) ^ 808493752;
        int var2 = var1 ^ -2016747752;
        if ((var2 ^ var1) != -2016747752) {
            int var10000 = (1585337402 ^ var1) + -2095635084;
        }

        return var0.id_0175();
    }

    private static boolean id_7159() {
        int var0 = 1428039593;
        var0 = Integer.rotateLeft(var0 * 1387968397, 11) ^ 1855327446;
        int var1 = var0 ^ -982059277;
        if ((var1 ^ var0) != -982059277) {
            int var10000 = (-1872178854 ^ var0) - 26704444;
        }

        return Cls_834.id_0021();
    }

    private static void id_10806() {
        int var0 = -715643386;
        var0 = Integer.rotateLeft(var0 * 1768332915, 22) ^ -783156887;
        int var1 = var0 ^ 1221465134;
        if ((var1 ^ var0) != 1221465134) {
            int var10000 = (-1651101144 ^ var0) - -1185807178;
        }

        Cls_834.id_0022();
    }

    private static TargetEspModule id_10788() {
        int var0 = -1504524904;
        var0 = Integer.rotateLeft(var0 * -1055446567, 22) ^ 1199585492;
        int var1 = var0 ^ -795441975;
        if ((var1 ^ var0) != -795441975) {
            int var10000 = (1992573265 ^ var0) - 679143639;
        }

        return TargetEspModule.Cls_479();
    }

    private static void id_10801(
        Cls_746 var0,
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        int var12,
        int var13,
        int var14,
        int var15
    ) {
        int var16 = 1507660551;
        var16 = Integer.rotateLeft(var16 * 128855455, 27) ^ -1972838861;
        var16 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var16, 12);
        var16 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var16, 20);
        int var17 = var16 ^ 463098729;
        if ((var17 ^ var16) != 463098729) {
            int var10000 = (1111965806 ^ var16) + -1128883754;
        }

        var0.id_0321(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
    }

    private static double id_10798(double var0, double var2, double var4) {
        int var6 = -1362414091;
        var6 = Integer.rotateLeft(var6 * 304448645, 25) ^ -526031228;
        var6 = (int)Double.doubleToLongBits(var0) ^ var6;
        var6 = (int)Double.doubleToLongBits(var4) ^ var6;
        int var7 = var6 ^ 1370413289;
        if ((var7 ^ var6) != 1370413289) {
            int var10000 = (-10097380 ^ var6) - -106118839;
        }

        return class_3532.method_16436(var0, var2, var4);
    }

    private static float id_10781(int var0) {
        int var1 = -6392580;
        var1 = Integer.rotateLeft(var1 * -107430591, 21) ^ -1549236687;
        int var2 = var1 ^ -1963881058;
        if ((var2 ^ var1) != -1963881058) {
            int var10000 = (1970272610 ^ var1) + -1416922388;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_10805(Cls_575 var0, String var1) {
        int var2 = -978370742;
        var2 = Integer.rotateLeft(var2 * -1048295189, 4) ^ 350715938;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 19);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 29);
        int var3 = var2 ^ -1135064005;
        if ((var3 ^ var2) != -1135064005) {
            int var10000 = (2046260081 ^ var2) + -2019973577;
        }

        return var0.id_1907(var1);
    }

    private static class_4588 id_10780(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = -2062560204;
        var5 = Integer.rotateLeft(var5 * -1608978869, 16) ^ 1023310554;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 18);
        var5 = Float.floatToIntBits(var2) ^ var5;
        int var6 = var5 ^ 168366378;
        if ((var6 ^ var5) != 168366378) {
            int var10000 = (-1895381730 ^ var5) - -915976358;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static void id_10802(
        Cls_746 var0,
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        int var12,
        int var13,
        int var14,
        int var15
    ) {
        int var16 = 354365246;
        var16 = Integer.rotateLeft(var16 * -951278723, 24) ^ 2055013530;
        var16 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var16, 25);
        var16 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var16;
        int var17 = var16 ^ 893256644;
        if ((var17 ^ var16) != 893256644) {
            int var10000 = (539045114 ^ var16) - -453958544;
        }

        var0.id_0321(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
    }

    private static String id_10807(String var0, int var1, int var2, int var3) {
        int var4 = 1064019322;
        var4 = Integer.rotateLeft(var4 * 1245164303, 26) ^ 927101365;
        var4 = Integer.rotateLeft(var2 ^ var4, 8);
        var4 = var3 ^ var4;
        int var5 = var4 ^ 1159315563;
        if ((var5 ^ var4) != 1159315563) {
            int var10000 = (2054317329 ^ var4) + -969625554;
        }

        return id_1559(var0, var1, var2, var3);
    }

    private static Cls_575 id_10804(TargetEspModule var0) {
        int var1 = -1949791996;
        var1 = Integer.rotateLeft(var1 * -1832341803, 25) ^ -1040212433;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1949151684;
        if ((var2 ^ var1) != 1949151684) {
            int var10000 = (-1754944 ^ var1) - 464437002;
        }

        return var0.id_8205();
    }

    private static int id_5797(ThreadLocalRandom var0, int var1) {
        int var2 = 985229844;
        var2 = Integer.rotateLeft(var2 * -732765557, 15) ^ 1252750180;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 684447655;
        if ((var3 ^ var2) != 684447655) {
            int var10000 = (309509555 ^ var2) + 1747329498;
        }

        return var0.nextInt(var1);
    }

    private static float id_10782(int var0) {
        int var1 = -1389351011;
        var1 = Integer.rotateLeft(var1 * -1787848471, 8) ^ -1103677183;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -15765408;
        if ((var2 ^ var1) != -15765408) {
            int var10000 = (1379885053 ^ var1) - 1076824090;
        }

        return Float.intBitsToFloat(var0);
    }

    private static double id_10792(Cls_746 var0, int var1, long var2, TargetEspModule var4) {
        int var5 = 410760045;
        var5 = Integer.rotateLeft(var5 * -11281755, 15) ^ 16290538;
        int var6 = var5 ^ -562794339;
        if ((var6 ^ var5) != -562794339) {
            int var10000 = (-972045328 ^ var5) + -133307855;
        }

        return var0.Cls_454(var1, var2, var4);
    }
}
