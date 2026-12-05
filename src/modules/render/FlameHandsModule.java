package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1306;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5498;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "FlameHands", category = ModuleCategory.Cls_213, desc = "Spawns dynamic glowing flames wrapping your hands/items")
public class FlameHandsModule extends ModuleBase {
    private static FlameHandsModule id_7983;
    private final Cls_575 id_4693 = new Cls_575(this, "Hands");
    private final Cls_743 id_7984 = new Cls_743(this.id_4693, "Both");
    private final Cls_743 Cls_507 = new Cls_743(this.id_4693, "Main Only");
    private final Cls_743 id_7985 = new Cls_743(this.id_4693, "Off Only");
    private final Cls_575 id_7986 = new Cls_575(this, "Render Mode");
    private final Cls_743 id_7987 = new Cls_743(this.id_7986, "Bloom");
    private final Cls_743 id_1480 = new Cls_743(this.id_7986, "Glow");
    private final Cls_575 id_5373 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_0834 = new Cls_743(this.id_5373, "Static");
    private final Cls_743 VehicleBoostModule = new Cls_743(this.id_5373, "Gradient");
    private final Cls_743 Cls_391 = new Cls_743(this.id_5373, "Rainbow");
    private final Cls_208 id_7988 = new Cls_208(this, "Primary ".concat("Color"))
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(1738354441 ^ 618802953),
                Float.intBitsToFloat(-2040312109 + -1136873171),
                Float.intBitsToFloat(1640908877 + -539904077),
                Float.intBitsToFloat(717261159 ^ 1774160231)
            )
        );
    private final Cls_208 Cls_809 = new Cls_208(this, "Secondar".concat("y Color"))
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-522041647 - -1654438191),
                Float.intBitsToFloat(Integer.rotateLeft(-1835677756 ^ -1818695740, 6)),
                0.0F,
                Float.intBitsToFloat(Integer.rotateLeft(544740968 ^ 1335367264, 27))
            )
        );
    private final Cls_366 id_7989 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(351082566 + 677360775))
        .id_0155(Float.intBitsToFloat(-1899170381 ^ -1316996738))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1285848232 ^ 277646375, 14)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(135418227 ^ 135417991, 21)));
    private final Cls_366 id_7990 = new Cls_366(this, "Density")
        .id_0154(Float.intBitsToFloat(1785289064 + -692672872))
        .id_0155(Float.intBitsToFloat(1559792524 - 425888652))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1331340196 ^ 1298113444, 5)))
        .id_0157(Float.intBitsToFloat(1080897753 - -39505703));
    private final Cls_366 id_7991 = new Cls_366(this, "Lifetime")
        .id_0154(Float.intBitsToFloat(581052361 ^ 527362820))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(2065447780) ^ 462484499))
        .id_0157(Float.intBitsToFloat(Integer.reverse(1873375561) ^ -1405245755));
    private final Cls_366 id_7992 = new Cls_366(this, "Buoyancy")
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-1765041860 ^ 258748581, 11)))
        .id_0157(Float.intBitsToFloat(-1655682504 + -1582320184));
    private final Cls_366 id_7993 = new Cls_366(this, "Turbulence")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(1149956668) ^ 17014255))
        .id_0157(Float.intBitsToFloat(1638952110 - 588698388));
    private final Cls_366 id_5779 = new Cls_366(this, "Inertia/Lag")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(658908137) ^ -1433883095))
        .id_0157(Float.intBitsToFloat(2133983479 + -1077018871));
    private final Cls_214 id_4721 = new Cls_214(this, "Only When Holding").id_0305(false);
    private final CopyOnWriteArrayList id_7994 = new CopyOnWriteArrayList();
    private final CopyOnWriteArrayList id_7148 = new CopyOnWriteArrayList();
    private final Map id_1895 = new HashMap();
    private final Map<Object, Float> id_6653 = new HashMap<>();
    private final Map<Object, Float> id_7995 = new HashMap<>();
    private final Map<Object, Float> id_6425 = new HashMap<>();
    private static final int Cls_407 = 750305347;
    private static final int Cls_084 = 1758675520;
    private static final int id_7996 = -184142153;
    private static final int id_7997 = 127874698;
    private static final int tczid30c1itl = -79383313;
    private static final int zevpktyo0k = 612541723;

    public FlameHandsModule() {
        id_7983 = this;
    }



    @Override
    public void nc() {
        int var1 = 1045376591;
        var1 = Integer.rotateLeft(var1 * -172423481, 15) ^ 612510613;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -1861517886;
        if ((var2 ^ var1) != -1861517886) {
            int var10000 = (-1354476659 ^ var1) + 281789721;
        }

        this.id_7994.clear();
        id_5158(this.id_7148);
        this.id_1895.clear();
        this.id_6653.clear();
        this.id_7995.clear();
        this.id_6425.clear();
    }

    private static Cls_349 id_4994(Cls_208 var0) {
        int var1 = 1027266637;
        var1 = Integer.rotateLeft(var1 * 1248152985, 26) ^ -1189420243;
        int var2 = var1 ^ -322462744;
        if ((var2 ^ var1) != -322462744) {
            int var10000 = (-771931227 ^ var1) + -1365885720;
        }

        return var0.id_0337();
    }

    public static FlameHandsModule id_2617() {
        int var0 = 34194971;
        var0 = Integer.rotateLeft(var0 * 904922437, 9) ^ -1174526670;
        int var1 = var0 ^ 1051760758;
        if ((var1 ^ var0) != 1051760758) {
            int var10000 = (1018781293 ^ var0) - -1335797199;
        }

        return id_7983;
    }

    private static CallSite pc4r23or(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ tczid30c1itl ^ var1.hashCode() ^ var5 + zevpktyo0k + var8 * -124534809) + tczid30c1itl) ^ zevpktyo0k
                );
            }

            String[] var9 = xgw13diz(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite id_7998(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 141579140;
            var15 = Integer.rotateLeft(var15 * 753640773, 10) ^ -1976872261;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 25);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 29);
            int var16 = var15 ^ 241775745;
            if ((var16 ^ var15) != 241775745) {
                int var10000 = (102328069 ^ var15) - -723623803;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_7996 ^ var1.hashCode() ^ var5 + id_7997 + var8 * -224778389) + id_7996) ^ id_7997);
            }

            String[] var9 = id_7999(new String(var7));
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

    public void id_8000(class_1306 var1, class_4587 var2, class_4597 var3, int var4, boolean var5) {
        if (this.id_0007() && mc.field_1724 != null && mc.field_1773 != null && mc.field_1773.method_19418() != null) {
            if (mc.field_1690.method_31044() == class_5498.field_26664) {
                boolean var6 = var1 == mc.field_1724.method_6068();
                if (!var6 || this.id_4693.id_0343() != this.id_7985) {
                    if (var6 || this.id_4693.id_0343() != this.Cls_507) {
                        if (!this.id_4721.id_0179() || var5) {
                            long var7 = System.currentTimeMillis();
                            if (!this.id_1895.containsKey(var1)) {
                                this.id_1895.put(var1, var7);
                                this.id_7995.put(var1, mc.field_1773.method_19418().method_19330());
                                this.id_6425.put(var1, mc.field_1773.method_19418().method_19329());
                            } else {
                                long var9 = (Long)this.id_1895.get(var1);
                                float var11 = (float)(var7 - var9) / 1000.0F;
                                this.id_1895.put(var1, var7);
                                if (var11 > 0.05F) {
                                    var11 = 0.05F;
                                }

                                if (var11 <= 0.0F) {
                                    var11 = 0.001F;
                                }

                                float var12 = mc.field_1773.method_19418().method_19330();
                                float var13 = mc.field_1773.method_19418().method_19329();
                                float var14 = this.id_7995.getOrDefault(var1, var12);
                                float var15 = this.id_6425.getOrDefault(var1, var13);
                                float var16 = var12 - var14;
                                float var17 = var13 - var15;
                                if (var16 > 180.0F) {
                                    var16 -= 360.0F;
                                }

                                if (var16 < -180.0F) {
                                    var16 += 360.0F;
                                }

                                this.id_7995.put(var1, var12);
                                this.id_6425.put(var1, var13);
                                float var18 = this.id_5779.id_0175() * 0.008F;
                                float var19 = -var16 * var18;
                                float var20 = var17 * var18;
                                float var21 = 0.0F;
                                float var22 = 0.0F;
                                float var23 = 0.0F;
                                float var24 = 0.0F;
                                if (mc.field_1724 != null) {
                                    class_243 var25 = mc.field_1724.method_18798();
                                    Vector3f var26 = new Vector3f((float)var25.field_1352, (float)var25.field_1351, (float)var25.field_1350);
                                    Quaternionf var27 = new Quaternionf(mc.field_1773.method_19418().method_23767()).conjugate();
                                    var26.rotate(var27);
                                    float var28 = this.id_5779.id_0175() * 0.15F;
                                    var22 = -var26.x * var28;
                                    var23 = -var26.y * var28;
                                    var24 = -var26.z * var28;
                                }

                                float var51 = var19 + var22;
                                float var52 = var20 + var23;
                                float var53 = var21 + var24;
                                float var54 = this.id_7992.id_0175() * 0.012F;
                                float var29 = this.id_7993.id_0175() * 0.008F;
                                float var30 = 0.86F;
                                CopyOnWriteArrayList<id_1592> var31 = var1 == class_1306.field_6183 ? this.id_7994 : this.id_7148;

                                for (id_1592 var33 : var31) {
                                    if (var33.id_8001(var11, var51, var52 + var54, var53, var30, var29)) {
                                        var31.remove(var33);
                                    }
                                }

                                float var55 = this.id_7990.id_0175();
                                float var34 = 1.0F / var55;
                                float var35 = this.id_6653.getOrDefault(var1, 0.0F);
                                var35 += var11;
                                float var36 = var5 ? 0.45F : 0.15F;
                                float var37 = var5 ? 0.06F : 0.04F;
                                ThreadLocalRandom var38 = ThreadLocalRandom.current();

                                while (var35 >= var34) {
                                    var35 -= var34;
                                    float var39 = var38.nextFloat();
                                    float var40 = var38.nextFloat(-var37, var37);
                                    float var41 = var39 * var36 + var38.nextFloat(-0.015F, 0.015F);
                                    float var42 = -var39 * var36 * 0.35F + var38.nextFloat(-0.015F, 0.015F);
                                    float var43 = var38.nextFloat(-0.001F, 0.001F);
                                    float var44 = var38.nextFloat(0.003F, 0.008F);
                                    float var45 = var38.nextFloat(-0.001F, 0.001F);
                                    float var46 = this.id_7989.id_0175() * var38.nextFloat(0.7F, 1.3F);
                                    var46 *= 1.0F - var39 * 0.4F;
                                    float var47 = this.id_7991.id_0175() * var38.nextFloat(0.8F, 1.2F);
                                    if (var47 < 0.1F) {
                                        var47 = 0.1F;
                                    }

                                    float var48 = var38.nextFloat() * 360.0F;
                                    float var49 = var38.nextFloat(-90.0F, 90.0F);
                                    Cls_349 var50 = this.id_8002(var7);
                                    var31.add(new id_1592(var40, var41, var42, var43, var44, var45, var46, var47, var50, var48, var49));
                                }

                                this.id_6653.put(var1, var35);
                                if (!var31.isEmpty()) {
                                    class_2960 var57 = this.id_7986.id_0343() == this.id_7987
                                        ? Moondlc.id("images/particles/bloom.png")
                                        : Moondlc.id("images/particles/glow.png");
                                    class_4588 var58 = var3.getBuffer(class_1921.method_23580(var57));
                                    Matrix4f var59 = var2.method_23760().method_23761();

                                    for (id_1592 var61 : var31) {
                                        Vector4f var62 = new Vector4f(var61.Cls_628, var61.id_8003, var61.id_6581, 1.0F);
                                        var59.transform(var62);
                                        var2.method_22903();
                                        var2.method_34426();
                                        var2.method_46416(var62.x, var62.y, var62.z);
                                        var2.method_22907(class_7833.field_40718.rotationDegrees(var61.id_8004));
                                        Matrix4f var63 = var2.method_23760().method_23761();
                                        Cls_349 var65 = this.id_8005(var61.id_8006(), var61.id_8007);
                                        float var66 = var61.id_4479 / 2.0F;
                                        var58.method_22918(var63, -var66, var66, 0.0F)
                                            .method_1336((int)var65.id_0349(), (int)var65.id_0325(), (int)var65.id_0352(), (int)var65.id_0326())
                                            .method_22913(0.0F, 1.0F)
                                            .method_22922(class_4608.field_21444)
                                            .method_60803(var4)
                                            .method_22914(0.0F, 1.0F, 0.0F);
                                        var58.method_22918(var63, var66, var66, 0.0F)
                                            .method_1336((int)var65.id_0349(), (int)var65.id_0325(), (int)var65.id_0352(), (int)var65.id_0326())
                                            .method_22913(1.0F, 1.0F)
                                            .method_22922(class_4608.field_21444)
                                            .method_60803(var4)
                                            .method_22914(0.0F, 1.0F, 0.0F);
                                        var58.method_22918(var63, var66, -var66, 0.0F)
                                            .method_1336((int)var65.id_0349(), (int)var65.id_0325(), (int)var65.id_0352(), (int)var65.id_0326())
                                            .method_22913(1.0F, 0.0F)
                                            .method_22922(class_4608.field_21444)
                                            .method_60803(var4)
                                            .method_22914(0.0F, 1.0F, 0.0F);
                                        var58.method_22918(var63, -var66, -var66, 0.0F)
                                            .method_1336((int)var65.id_0349(), (int)var65.id_0325(), (int)var65.id_0352(), (int)var65.id_0326())
                                            .method_22913(0.0F, 0.0F)
                                            .method_22922(class_4608.field_21444)
                                            .method_60803(var4)
                                            .method_22914(0.0F, 1.0F, 0.0F);
                                        var2.method_22909();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private Cls_349 id_8005(float var1, Cls_349 var2) {
        int var7 = 1964506831;
        var7 = Integer.rotateLeft(var7 * 1013175109, 8) ^ 890883576;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 25);
        var7 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var7, 21);
        int var8 = var7 ^ 1748521774;
        if ((var8 ^ var7) != 1748521774) {
            int var10000 = (489663969 ^ var7) - -1531498277;
        }

        if (!Cls_834.id_0021()) {
            id_8008();
        }

        Cls_349 var3 = var2;
        Cls_349 var4 = id_8009(this.id_5373) == this.VehicleBoostModule ? id_4994(this.Cls_809) : var2;
        Cls_349 var5 = id_8010(var3, var4, var1);
        float var6 = 1.0F - var1;
        return var5.id_0251(var6);
    }

    private Cls_349 id_8002(long var1) {
        try {
            int var4 = -412892190;
            var4 = Integer.rotateLeft(var4 * 1936189961, 8) ^ -681015726;
            var4 = System.identityHashCode(this) ^ var4;
            var4 = Integer.rotateRight((int)var1 ^ var4, 9);
            int var5 = var4 ^ 582230702;
            if ((var5 ^ var4) != 582230702) {
                int var10000 = (-975707828 ^ var4) - 962817376;
            }

            if ((836 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (id_8011()) {
            throw null;
        } else if (this.id_5373.id_0343() == this.id_0834) {
            return this.id_7988.id_0337();
        } else if (this.id_5373.id_0343() == this.VehicleBoostModule) {
            float var7 = (float)(
                Math.sin(var1 * id_8012(9188544671623757903L ^ 4678351360995573429L)) * Double.longBitsToDouble(8582353601803988459L ^ 5258697076804562411L)
                    + Double.longBitsToDouble(725628557406529563L ^ 3887155495820617755L)
            );
            return this.id_7988.id_0337().id_0248(this.Cls_809.id_0337(), var7);
        } else {
            float var3 = (float)(var1 % (1906849780928944621L ^ 1906849780928943693L)) / Float.intBitsToFloat(1523059063 - 357435767);
            return Cls_349.id_0686(var3, 1.0F, 1.0F);
        }
    }

    private static boolean id_8011() {
        int var0 = 391515620;
        var0 = Integer.rotateLeft(var0 * -896930377, 23) ^ 884211118;
        int var1 = var0 ^ 1892522138;
        if ((var1 ^ var0) != 1892522138) {
            int var10000 = (1738249598 ^ var0) + 43693439;
        }

        return Cls_834.id_0025();
    }

    private static String id_8013(String var0, int var1, int var2, int var3) {
        int var6 = Cls_441.id_3807(-85422476);
        var6 = Integer.rotateRight(var1 ^ var6, 10);
        var6 = var2 ^ var6;
        int var7 = var6 ^ 2010226930;
        if ((var7 ^ var6) != 2010226930) {
            int var10000 = Integer.rotateRight(-1925632378 ^ var6, 4) - 508182901;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1291280977) + var2 ^ var5 * -876727663) ^ Cls_407) + Cls_084);
        }

        return new String(var4);
    }

    private static double id_8012(long var0) {
        int var2 = -1404087964;
        var2 = Integer.rotateLeft(var2 * 964587559, 12) ^ 1676037868;
        var2 = Integer.rotateLeft((int)var0 ^ var2, 5);
        int var3 = var2 ^ -718986849;
        if ((var3 ^ var2) != -718986849) {
            int var10000 = (2037018875 ^ var2) - -1585269531;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] id_7999(String var0) {
        int var1 = Cls_441.id_3807(415020576);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1846492820;
        if ((var2 ^ var1) != 1846492820) {
            int var10000 = (Integer.rotateLeft(1991477428 ^ var1, 17) - 1679502599) * 1991477429;
        }

        return var0.split("\u0007\u0013", -1);
    }

    private static void id_8008() {
        int var0 = Cls_441.id_3807(413981470);
        int var1 = var0 ^ -332506501;
        if ((var1 ^ var0) != -332506501) {
            int var10000 = Integer.rotateLeft(-192773787 ^ var0, 17) - -1607775626;
            var10000 = (int)(3904672932602112847L ^ var0 ^ -6647168901539315279L);
        }

        Cls_834.id_0022();
    }

    private static String[] xgw13diz(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_5158(CopyOnWriteArrayList var0) {
        int var1 = -2116436834;
        var1 = Integer.rotateLeft(var1 * -1710458515, 21) ^ 1708271057;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1596677846;
        if ((var2 ^ var1) != -1596677846) {
            int var10000 = (554507700 ^ var1) + 622875589;
        }

        var0.clear();
    }

    private static Cls_743 id_8009(Cls_575 var0) {
        int var1 = 734334604;
        var1 = Integer.rotateLeft(var1 * -1660989015, 6) ^ -2006917895;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ 540280681;
        if ((var2 ^ var1) != 540280681) {
            int var10000 = (200346085 ^ var1) - -1230035286;
        }

        return var0.id_0343();
    }

    private static Cls_349 id_8010(Cls_349 var0, Cls_349 var1, float var2) {
        int var3 = 1169384929;
        var3 = Integer.rotateLeft(var3 * 1972200601, 7) ^ -1024590008;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -1002622735;
        if ((var4 ^ var3) != -1002622735) {
            int var10000 = (-2121378544 ^ var3) + -1625570865;
        }

        return var0.id_0248(var1, var2);
    }
}
