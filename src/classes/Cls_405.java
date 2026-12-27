package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_10055;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_591;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public class Cls_405 extends class_3887<class_10055, class_591> {
    public Cls_405(class_3883 var1) {
        super(var1);
    }

    @Override
    public void method_4199(class_4587 var1, class_4597 var2, int var3, class_10055 var4, float var5, float var6) {
        HatModule var7 = HatModule.id_0170();
        if (var7 != null && var7.id_0007()) {
            if (var7.type.id_0172(var7.chinaHat)) {
                if (this.shouldRender(var7, var4)) {
                    class_310 var8 = class_310.method_1551();
                    class_591 var9 = (class_591)this.method_17165();
                    var1.method_22903();
                    var9.field_3398.method_22703(var1);
                    boolean var11 = (var8.field_1687 != null ? var8.field_1687.method_8469(var4.field_53528) : null) instanceof class_1657 var12
                        && !var12.method_31548().method_5438(39).method_7960();
                    float var39 = var11 ? 0.48F : 0.45F;
                    var1.method_46416(0.0F, -var39, 0.0F);
                    var1.method_22907(class_7833.field_40717.rotationDegrees(180.0F));
                    var1.method_22907(class_7833.field_40716.rotationDegrees(90.0F));
                    Matrix4f var13 = var1.method_23760().method_23761();
                    class_4588 var14 = var2.getBuffer(class_1921.method_49042());
                    long var15 = System.currentTimeMillis();
                    int var17 = var7.color1.id_0337().Cls_623();
                    int var18 = var7.color2.id_0337().Cls_623();
                    float var19 = var7.scale.id_0175();
                    float var20 = var7.range.id_0175();
                    int var21 = withAlpha(var17, var20);
                    int var22 = withAlpha(var18, var20);
                    double var23 = var4.field_53329 * var19;
                    if (var23 <= 0.01) {
                        var23 = 0.6 * var19;
                    }

                    for (int var25 = 0; var25 < 360; var25++) {
                        float var26 = var25 * 0.06981317F;
                        float var27 = (var25 + 1) * 0.06981317F;
                        int var28 = var25 * 8;
                        int var29 = getGradientColor(3, var28, var21, var22, var15);
                        float var30 = class_3532.method_15374(var26) * (float)var23;
                        float var31 = class_3532.method_15362(var26) * (float)var23;
                        float var32 = class_3532.method_15374(var27) * (float)var23;
                        float var33 = class_3532.method_15362(var27) * (float)var23;
                        addVertex(var14, var13, var30, 0.0F, var31, var29);
                        addVertex(var14, var13, var32, 0.0F, var33, var29);
                        addVertex(var14, var13, 0.0F, 0.3F * var19, 0.0F, var21);
                        addVertex(var14, var13, 0.0F, 0.3F * var19, 0.0F, var21);
                    }

                    float var40 = (float)var23 + 0.01F * var19;
                    float var41 = (float)var23 - 0.01F * var19;
                    float var42 = class_3532.method_15374(0.0F) * var40;
                    float var43 = class_3532.method_15362(0.0F) * var40;
                    float var44 = class_3532.method_15374(0.0F) * var41;
                    float var45 = class_3532.method_15362(0.0F) * var41;

                    for (int var46 = 1; var46 <= 180; var46++) {
                        float var47 = var46 * 0.06981317F;
                        int var48 = (var46 - 1) * 8;
                        int var34 = getGradientColor(3, var48, var21, var22, var15);
                        float var35 = class_3532.method_15374(var47) * var40;
                        float var36 = class_3532.method_15362(var47) * var40;
                        float var37 = class_3532.method_15374(var47) * var41;
                        float var38 = class_3532.method_15362(var47) * var41;
                        addVertex(var14, var13, var42, -0.01F * var19, var43, var34);
                        addVertex(var14, var13, var42, 0.0F, var43, var34);
                        addVertex(var14, var13, var35, 0.0F, var36, var34);
                        addVertex(var14, var13, var35, -0.01F * var19, var36, var34);
                        addVertex(var14, var13, var44, 0.0F, var45, var34);
                        addVertex(var14, var13, var37, 0.0F, var38, var34);
                        addVertex(var14, var13, var35, 0.0F, var36, var34);
                        addVertex(var14, var13, var42, 0.0F, var43, var34);
                        var42 = var35;
                        var43 = var36;
                        var44 = var37;
                        var45 = var38;
                    }

                    var1.method_22909();
                }
            }
        }
    }

    private static int getGradientColor(int var0, int var1, int var2, int var3, long var4) {
        float var6 = (float)((var1 + var4 / (10L)) % (360L));
        float var7 = var6 / 360.0F;
        float var8 = (float)(
            (
                    Math.sin(
                            var7
                                * 3.141592653589793
                                * 2.0
                                * var0
                        )
                        + 1.0
                )
                / 2.0
        );
        return blendColors(var2, var3, var8);
    }

    private static int eykdfcqaqybq0z(int var0) {
        return Integer.reverse(var0);
    }

    private static int blendColors(int var0, int var1, float var2) {
        int var3 = var0 >> 24 & 255;
        int var4 = var0 >> 16 & 255;
        int var5 = var0 >> (8) & (zb1yvv9f7(509502063) ^ -163153273);
        int var6 = var0 & 255;
        int var7 = var1 >> (24) & 255;
        int var8 = var1 >> 16 & 255;
        int var9 = var1 >> 8 & 255;
        int var10 = var1 & 255;
        int var11 = (int)(var3 + (var7 - var3) * var2);
        int var12 = (int)(var4 + (var8 - var4) * var2);
        int var13 = (int)(var5 + (var9 - var5) * var2);
        int var14 = (int)(var6 + (var10 - var6) * var2);
        return var11 << 24 | var12 << (16) | var13 << 8 | var14;
    }

    private static int fvhji901yit(float var0) {
        return Math.round(var0);
    }

    private boolean shouldRender(HatModule var1, class_10055 var2) {
        class_310 var3 = class_310.method_1551();
        if (var3.field_1724 != null && var3.field_1687 != null) {
            if (var2.field_53528 != var3.field_1724.method_5628()) {
                class_1297 var4 = var3.field_1687.method_8469(var2.field_53528);
                if (var4 == null) {
                    return false;
                }

                boolean var5 = Moondlc.getInstance().getFriendManager().id_0177(var4.method_5477().getString());
                return var5 ? var1.onFriends.id_0179() : var1.onPlayers.id_0179();
            } else {
                return var1.onSelf.id_0179() && !var3.field_1690.method_31044().method_31034();
            }
        } else {
            return false;
        }
    }

    private static int withAlpha(int var0, float var1) {
        int var2 = class_3532.method_15340(
            fvhji901yit((var0 >>> 24 & (eykdfcqaqybq0z(837638372) ^ 656062323)) * class_3532.method_15363(var1, 0.0F, 1.0F)),
            0,
            255
        );
        return var2 << 24 | var0 & 16777215;
    }

    private static void addVertex(class_4588 var0, Matrix4f var1, float var2, float var3, float var4, int var5) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        int var6 = var5 >> 16 & 255;
        int var7 = var5 >> (8) & 255;
        int var8 = var5 & (255);
        int var9 = var5 >> 24 & (255);
        var0.method_22918(var1, var2, var3, var4).method_1336(var6, var7, var8, var9);
    }

    private static int zb1yvv9f7(int var0) {
        return Integer.reverse(var0);
    }

    private static String[] eyp40qcsh(String var0) {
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
