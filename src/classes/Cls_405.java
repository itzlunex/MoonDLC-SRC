package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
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
    private static final int id_7003 = 1752839767;
    private static final int id_7004 = -1144100278;
    private static final int vv0rfen6ni0 = -942796507;
    private static final int njlw0xb3qw = -1601749306;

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
        int var9 = 1812052526;
        var9 = Integer.rotateLeft(var9 * -118258567, 3) ^ 1675991866;
        var9 = Integer.rotateRight(var2 ^ var9, 23);
        var9 = Integer.rotateLeft((int)var4 ^ var9, 27);
        int var10 = var9 ^ 1079793105;
        if ((var10 ^ var9) != 1079793105) {
            int var10000 = (744353791 ^ var9) + 183354296;
        }

        float var6 = (float)((var1 + var4 / (-3289599969133776279L ^ -3289599969133776285L)) % (-4392298431561613809L ^ -4392298431561613465L));
        float var7 = var6 / Float.intBitsToFloat(598384951 - -537485001);
        float var8 = (float)(
            (
                    Math.sin(
                            var7
                                * v1knt8zd0mj(-7899733039677001826L ^ -3289981383045905786L)
                                * Double.longBitsToDouble(-3542335952714235381L ^ -8154021971141623285L)
                                * var0
                        )
                        + 1.0
                )
                / Double.longBitsToDouble(6863418668326106596L ^ 2251732649898718692L)
        );
        return blendColors(var2, var3, var8);
    }

    private static CallSite uehst2kr8sqamk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ vv0rfen6ni0 ^ var1.hashCode() ^ var5 + njlw0xb3qw ^ var8 * -344041013 ^ vv0rfen6ni0, 11)
                        ^ njlw0xb3qw
                );
            }

            String[] var9 = rxunnvoes(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static int eykdfcqaqybq0z(int var0) {
        int var1 = id_7005.id_1734(907214817);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 127952349;
        if ((var2 ^ var1) != 127952349) {
            int var10000 = (Integer.rotateLeft(833788476 ^ var1, 9) - 150883455) * 833788477;
        }

        return Integer.reverse(var0);
    }

    private static int blendColors(int var0, int var1, float var2) {
        int var15 = -2058301058;
        var15 = Integer.rotateLeft(var15 * -1759760251, 8) ^ 1709461557;
        var15 = Integer.rotateRight(var0 ^ var15, 28);
        int var16 = var15 ^ -769297063;
        if ((var16 ^ var15) != -769297063) {
            int var10000 = (1467327527 ^ var15) - -798505817;
        }

        int var3 = var0 >> 510693189 + -510693165 & 2012469252 - 2012468997;
        int var4 = var0 >> Integer.rotateLeft(-2001341456 ^ -1997147152, 14) & Integer.rotateLeft(1805024982 ^ 337018582, 9);
        int var5 = var0 >> (Integer.reverse(776331741) ^ -1148738948) & (zb1yvv9f7(509502063) ^ -163153273);
        int var6 = var0 & -1813357509 - -1813357764;
        int var7 = var1 >> (-383251076 ^ -383251100) & Integer.rotateLeft(95782457 ^ 92948025, 18);
        int var8 = var1 >> Integer.rotateLeft(476865222 ^ -1670618426, 5) & 1601527008 - 1601526753;
        int var9 = var1 >> Integer.rotateLeft(376462175 ^ 376462174, 3) & Integer.rotateLeft(1021481790 ^ 1058968382, 14);
        int var10 = var1 & 1852991921 + -1852991666;
        int var11 = (int)(var3 + (var7 - var3) * var2);
        int var12 = (int)(var4 + (var8 - var4) * var2);
        int var13 = (int)(var5 + (var9 - var5) * var2);
        int var14 = (int)(var6 + (var10 - var6) * var2);
        return var11 << -1226005830 - -1226005854 | var12 << (Integer.reverse(-834646576) ^ 196215395) | var13 << 2143749065 - 2143749057 | var14;
    }

    private static CallSite n31wbmxmmdn2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1302019719;
            var15 = Integer.rotateLeft(var15 * -1241284569, 20) ^ 1535494920;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 13);
            int var16 = var15 ^ -806061853;
            if ((var16 ^ var15) != -806061853) {
                int var10000 = (-2106636700 ^ var15) + 1986300327;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_7003 ^ var1.hashCode()) + var5 + id_7004 + var8 ^ id_7003, 12) + id_7004);
            }

            String[] var9 = eyp40qcsh(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static int fvhji901yit(float var0) {
        int var1 = 408913608;
        var1 = Integer.rotateLeft(var1 * -456759339, 8) ^ -932005906;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 991371203;
        if ((var2 ^ var1) != 991371203) {
            int var10000 = (591960331 ^ var1) - -715426545;
        }

        return Math.round(var0);
    }

    private static double v1knt8zd0mj(long var0) {
        int var2 = -1501641249;
        var2 = Integer.rotateLeft(var2 * -476993269, 7) ^ -30802035;
        var2 = Integer.rotateRight((int)var0 ^ var2, 27);
        int var3 = var2 ^ 1772465553;
        if ((var3 ^ var2) != 1772465553) {
            int var10000 = (-807704498 ^ var2) + -1814241030;
        }

        return Double.longBitsToDouble(var0);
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
        int var3 = id_7005.id_1734(-588784000);
        var3 = var0 ^ var3;
        int var4 = var3 ^ 2003758067;
        if ((var4 ^ var3) != 2003758067) {
            int var10000 = (Integer.rotateRight(-1417071245 ^ var3, 8) + -906291160) * -1417071245;
        }

        int var2 = class_3532.method_15340(
            fvhji901yit((var0 >>> -1049797641 + 1049797665 & (eykdfcqaqybq0z(837638372) ^ 656062323)) * class_3532.method_15363(var1, 0.0F, 1.0F)),
            0,
            -8261638 - -8261893
        );
        return var2 << -624235545 - -624235569 | var0 & -1294659698 - -1311436913;
    }

    private static void addVertex(class_4588 var0, Matrix4f var1, float var2, float var3, float var4, int var5) {
        try {
            int var10 = -64573785;
            var10 = Integer.rotateLeft(var10 * -2053900427, 25) ^ 925720518;
            var10 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var10, 8);
            var10 = Float.floatToIntBits(var4) ^ var10;
            int var11 = var10 ^ -47373941;
            if ((var11 ^ var10) != -47373941) {
                int var10000 = (17534764 ^ var10) - -1241105772;
            }

            if ((158 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var12) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        int var6 = var5 >> -955046906 - -955046922 & 433257075 - 433256820;
        int var7 = var5 >> (-767029978 ^ -767029970) & 1780265038 - 1780264783;
        int var8 = var5 & (-702333849 ^ -702333800);
        int var9 = var5 >> Integer.rotateLeft(1714095104 ^ 1739260928, 12) & (1353228493 ^ 1353228338);
        var0.method_22918(var1, var2, var3, var4).method_1336(var6, var7, var8, var9);
    }

    private static String[] rxunnvoes(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int zb1yvv9f7(int var0) {
        int var1 = -640603358;
        var1 = Integer.rotateLeft(var1 * 175963061, 21) ^ -973934832;
        var1 = Integer.rotateLeft(var0 ^ var1, 20);
        int var2 = var1 ^ 846837329;
        if ((var2 ^ var1) != 846837329) {
            int var10000 = (-341271181 ^ var1) - -122168605;
        }

        return Integer.reverse(var0);
    }

    private static String[] eyp40qcsh(String var0) {
        int var5 = id_7005.id_1734(1933516956);
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 28);
        int var6 = var5 ^ -1448728054;
        if ((var6 ^ var5) != -1448728054) {
            int var10000 = (Integer.rotateRight(-627504490 ^ var5, 14) - 2095441765) * -627504489;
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
}
