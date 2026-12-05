package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_10055;
import net.minecraft.class_10142;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5498;
import net.minecraft.class_572;
import net.minecraft.class_591;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "FriendRender", category = ModuleCategory.Cls_213, desc = "Renders extra friend visuals")
public class FriendRenderModule extends ModuleBase {
    private static FriendRenderModule id_9436;
    private final Cls_214 id_9437 = new Cls_214(this, "Crystal Marker").id_0305(true);
    private final Cls_208 id_9438 = new Cls_208(this, "Marker Color", this::id_9439)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(210724088 + 902601480),
                Float.intBitsToFloat(Integer.rotateLeft(70174677 ^ 68122709, 9)),
                Float.intBitsToFloat(854490397 + 265257699),
                Float.intBitsToFloat(287044064 + 845352480)
            )
        );
    private final Cls_366 Cls_432 = new Cls_366(this, "Marker Alpha", this::Cls_715)
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1776556582) ^ 1718293668))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-1516873009 - 1749650946))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(3683702 ^ 520085235, 11)));
    private final Cls_366 id_9440 = new Cls_366(this, "Marker Size", this::id_9441)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-336634129 ^ -1689480814, 18)))
        .id_0155(Float.intBitsToFloat(-551985002 ^ -531013482))
        .id_0156(Float.intBitsToFloat(-1678275396 - 1599321522))
        .id_0157(Float.intBitsToFloat(385291826 ^ 678971931));
    private final Cls_366 id_0902 = new Cls_366(this, "Marke".concat("r Height"), this::id_9442)
        .id_0154(Float.intBitsToFloat(-267020771 ^ -829681785))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1294694165) ^ -362944640))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1049379519 ^ -1049379652, 21)));
    private final Cls_366 id_9412 = new Cls_366(this, "Spin Speed", this::id_9443)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1520533494 ^ -1537441782, 6)))
        .id_0156(Float.intBitsToFloat(416088122 + 620743827))
        .id_0157(0.0F);
    private final Cls_366 id_9444 = new Cls_366(this, "Bob Amount", this::id_9445)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(1284254834 ^ 1914025448))
        .id_0156(Float.intBitsToFloat(1847223905 - 838242135))
        .id_0157(Float.intBitsToFloat(-394638401 + 1423081742));
    private final Cls_214 id_9446 = new Cls_214(this, "Pulse", this::id_9447).id_0305(true);
    private final Cls_214 id_9448 = new Cls_214(this, "Marker Outline", this::Cls_147).id_0305(true);
    private final Cls_366 id_1390 = new Cls_366(this, "Outline Width", this::id_8292)
        .id_0154(Float.intBitsToFloat(1442923687 + -385959079))
        .id_0155(Float.intBitsToFloat(1958495545 - 876365113))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-2056871578) ^ 1531554412))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1168202315 ^ 1170127435, 9)));
    private final Cls_214 id_7869 = new Cls_214(this, "Through Walls", this::id_4136).id_0305(false);
    private final Cls_214 id_9449 = new Cls_214(this, "Stylized Model").id_0305(true);
    private final Cls_366 id_9450 = new Cls_366(this, "Body Scale", this::id_9451)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-670241616 ^ -670244080, 18)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(1837810677) ^ -1873830533))
        .id_0156(Float.intBitsToFloat(-163840280 - -1192283621))
        .id_0157(Float.intBitsToFloat(-1652561379 + -1584602448));
    private final Cls_366 id_7100 = new Cls_366(this, "Head Scale", this::id_9452)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(951540241) ^ -932585937))
        .id_0156(Float.intBitsToFloat(-184233468 - -1212676809))
        .id_0157(Float.intBitsToFloat(Integer.reverse(697382983) ^ -571491673));
    private final Cls_366 id_9453 = new Cls_366(this, "Skin Laye".concat("r Scale"), this::id_9454)
        .id_0154(Float.intBitsToFloat(-1008748274 - -2070746047))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-385233895) ^ -1518379942))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-2112406537 ^ 234868277, 2)));
    private final Cls_366 id_4794 = new Cls_366(this, "Arm Scale", this::id_9455)
        .id_0154(Float.intBitsToFloat(-1245046726 - 1997989127))
        .id_0155(Float.intBitsToFloat(-1711376865 + -1516559493))
        .id_0156(Float.intBitsToFloat(-1717230860 + -1549293095))
        .id_0157(1.0F);
    private final Cls_366 id_1479 = new Cls_366(this, "Leg Scale", this::id_9456)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-1800062271 ^ 1484387899, 22)))
        .id_0155(Float.intBitsToFloat(1864683914 + -797652976))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1299844793) ^ -540840576))
        .id_0157(1.0F);
    private final Cls_214 id_9457 = new Cls_214(this, "Render Invisible").id_0305(false);
    private final Cls_214 id_6203 = new Cls_214(this, "Incl".concat("ude Self")).id_0305(false);
    private final Cls_366 id_9458 = new Cls_366(this, "Max ".concat("Distance"))
        .id_0154(Float.intBitsToFloat(-1945698699 + -1258749557))
        .id_0155(Float.intBitsToFloat(-1550261747 + -1612243469))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-613150020 ^ -646966596, 5)))
        .id_0157(Float.intBitsToFloat(667395632 + 452483536));
    private long id_8520;
    private final Cls_255<Cls_657> id_4007 = this::id_9459;
    private static final int id_9336 = -1130501938;
    private static final int id_9460 = -526706458;
    private static final int id_2168 = 247425515;
    private static final int id_9461 = -1636684916;
    private static final int asebydi = 241804120;
    private static final int ptx7snqie = -377664244;

    public FriendRenderModule() {
        id_9436 = this;
    }



    @Override
    public void nt() {
        int var1 = Cls_487.id_5943(894817438);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -772334190;
        if ((var2 ^ var1) != -772334190) {
            int var10000 = Integer.rotateLeft(-459093748 ^ var1, 15) - -1273759825;
        }

        this.id_8520 = System.nanoTime();
    }

    public static FriendRenderModule id_9250() {
        int var0 = Cls_487.id_5943(-1124851271);
        int var1 = var0 ^ -242248548;
        if ((var1 ^ var0) != -242248548) {
            int var10000 = Integer.rotateLeft(1299952933 ^ var0, 12) - 1717079734;
            var10000 = (int)(-8085901865405584561L ^ var0 ^ -3800893937041231293L);
        }

        return id_9436;
    }

    private boolean id_4136() {
        int var1 = 1775480555;
        var1 = Integer.rotateLeft(var1 * 1266590567, 5) ^ -1162860091;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -1061846437;
        if ((var2 ^ var1) != -1061846437) {
            int var10000 = (-1452921680 ^ var1) - -1230760171;
        }

        int var5 = !this.id_9437.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 58094;
        }

        return var5 != 0;
    }

    private static String[] w5m3sbm2fw7w(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_0498(class_10055 var1) {
        try {
            int var2 = -122873503;
            var2 = Integer.rotateLeft(var2 * 1185665025, 16) ^ -1648691568;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 20);
            int var3 = var2 ^ -113042818;
            if ((var3 ^ var2) != -113042818) {
                int var10000 = (32375583 ^ var2) - 1031895551;
            }

            if ((561 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (this.id_0007() && this.id_9449.id_0179() && var1 != null && mc.field_1724 != null && mc.field_1687 != null) {
            if ((!var1.field_53333 || this.id_9457.id_0179()) && !var1.field_53542 && var1.field_53529 != null) {
                return var1.field_53528 != mc.field_1724.method_5628()
                    ? this.id_9462(var1.field_53529)
                    : this.id_6203.id_0179() && mc.field_1690.method_31044() != class_5498.field_26664 && id_9463(this, var1.field_53529);
            } else {
                return false;
            }
        } else {
            int var7 = 0;
            if (Cls_834.id_0661() == 0) {
                var7 = 0 ^ '\u86F4';
            }

            return var7 != 0;
        }
    }

    private void id_9464(class_4587 var1, float var2) {
        class_4184 var3 = mc.field_1773.method_19418();
        double var4 = class_3532.method_27285(this.id_9458.id_0175());
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        if (this.id_7869.id_0179()) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
        }

        for (class_1657 var7 : mc.field_1687.method_18456()) {
            if (this.id_9465(var7, var4)) {
                this.id_4076(var1, var7, var3, var2);
            }
        }

        RenderSystem.lineWidth(1.0F);
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_4076(class_4587 var1, class_1657 var2, class_4184 var3, float var4) {
        class_243 var5 = var3.method_19326();
        double var6 = class_3532.method_16436(var4, var2.field_6014, var2.method_23317()) - var5.field_1352;
        double var8 = class_3532.method_16436(var4, var2.field_6036, var2.method_23318()) - var5.field_1351 + var2.method_17682() + this.id_0902.id_0175();
        double var10 = class_3532.method_16436(var4, var2.field_5969, var2.method_23321()) - var5.field_1350;
        double var12 = (System.nanoTime() - this.id_8520) / 1.0E9;
        double var14 = var12 * 2.15 + var2.method_5628() * 0.73;
        float var16 = this.id_9444.id_0175() <= 0.0F ? 0.0F : (float)Math.sin(var14) * this.id_9444.id_0175();
        float var17 = var2.method_5628() * 19.0F;
        float var18 = this.id_9446.id_0179() ? (float)(0.9 + 0.1 * Math.sin(var12 * 2.65 + var2.method_5628() * 0.4)) : 1.0F;
        float var19 = this.id_9446.id_0179() ? (float)(1.0 + 0.055 * Math.sin(var12 * 2.25 + var2.method_5628() * 0.55)) : 1.0F;
        Cls_349 var20 = this.id_9438.id_0337();
        float var21 = this.id_1021(var20.id_0349() / 255.0F * var18);
        float var22 = this.id_1021(var20.id_0325() / 255.0F * var18);
        float var23 = this.id_1021(var20.id_0352() / 255.0F * var18);
        float var24 = this.Cls_432.id_0175();
        var1.method_22903();
        var1.method_22904(var6, var8 + var16, var10);
        if (this.id_9412.id_0175() > 0.001F) {
            var17 += (float)(var12 * 120.0 * this.id_9412.id_0175());
            var1.method_22907(class_7833.field_40716.rotationDegrees(var17));
        }

        Matrix4f var25 = var1.method_23760().method_23761();
        float var26 = this.id_9440.id_0175() * var19;
        this.id_9466(var25, var26, var21, var22, var23, var24);
        if (this.id_9448.id_0179()) {
            this.id_9467(var25, var26, var21, var22, var23, Math.min(1.0F, var24 + 0.18F));
        }

        var1.method_22909();
    }

    private static CallSite bk8c5ibp5j(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ asebydi ^ var1.hashCode() ^ var5 + ptx7snqie ^ var8 * -1311482305 ^ asebydi, 26) ^ ptx7snqie
                );
            }

            String[] var9 = w5m3sbm2fw7w(new String(var7));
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

    private boolean id_9443() {
        int var1 = -1997382880;
        var1 = Integer.rotateLeft(var1 * -940979635, 22) ^ -1750651027;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ 1435606543;
        if ((var2 ^ var1) != 1435606543) {
            int var10000 = (-580664017 ^ var1) + -1298100143;
        }

        return !this.id_9437.id_0179();
    }

    private boolean Cls_715() {
        int var1 = 1482986184;
        var1 = Integer.rotateLeft(var1 * 860061687, 9) ^ -1451397363;
        int var2 = var1 ^ -1627039385;
        if ((var2 ^ var1) != -1627039385) {
            int var10000 = (-949892177 ^ var1) + -100640945;
        }

        return !this.id_9437.id_0179();
    }

    private boolean id_9441() {
        int var1 = -1855040575;
        var1 = Integer.rotateLeft(var1 * -2110978021, 9) ^ 1648324739;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1476905923;
        if ((var2 ^ var1) != 1476905923) {
            int var10000 = (-915826686 ^ var1) + 1004637053;
        }

        return !this.id_9437.id_0179();
    }

    private boolean id_9439() {
        try {
            int var1 = 1341964037;
            var1 = Integer.rotateLeft(var1 * -34206047, 23) ^ -1062273368;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 2091422275;
            if ((var2 ^ var1) != 2091422275) {
                int var10000 = (861154630 ^ var1) - -207681225;
            }

            if ((635 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_9437.id_0179();
    }

    private boolean id_9442() {
        int var1 = -782155911;
        var1 = Integer.rotateLeft(var1 * -691900371, 28) ^ 715473752;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 697662525;
        if ((var2 ^ var1) != 697662525) {
            int var10000 = (-118209724 ^ var1) - -1116573370;
        }

        return !this.id_9437.id_0179();
    }

    private static CallSite id_3738(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -75377652;
            var15 = Integer.rotateLeft(var15 * -1093873293, 19) ^ -1968625866;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 12);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -2051395985;
            if ((var16 ^ var15) != -2051395985) {
                int var10000 = (2117859939 ^ var15) + -1051147638;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_2168 ^ var1.hashCode() ^ var5 + id_9461 ^ var8 * -884528039 ^ id_2168, 8) ^ id_9461);
            }

            String[] var9 = id_1673(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private boolean id_9454() {
        int var1 = Cls_487.id_5943(1065522327);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ 886707273;
        if ((var2 ^ var1) != 886707273) {
            int var10000 = (Integer.rotateRight(190349534 ^ var1, 4) - 1679112733) * 190349535;
        }

        return !this.id_9449.id_0179();
    }

    private boolean id_8292() {
        int var1 = 1542718487;
        var1 = Integer.rotateLeft(var1 * 1911012987, 27) ^ 1016245917;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 1687513348;
        if ((var2 ^ var1) != 1687513348) {
            int var10000 = (1063349523 ^ var1) - 1000692787;
        }

        return !this.id_9437.id_0179() || !this.id_9448.id_0179();
    }

    private boolean id_9451() {
        try {
            int var1 = 367367870;
            var1 = Integer.rotateLeft(var1 * 1690062603, 24) ^ 1233975450;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
            int var2 = var1 ^ 1738400610;
            if ((var2 ^ var1) != 1738400610) {
                int var10000 = (1920497116 ^ var1) + -1795339765;
            }

            if ((161 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_9449.id_0179();
        }
    }

    private boolean Cls_147() {
        int var1 = -659880997;
        var1 = Integer.rotateLeft(var1 * 1603151651, 23) ^ -1495644567;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ -240942675;
        if ((var2 ^ var1) != -240942675) {
            int var10000 = (688423542 ^ var1) - 1889825950;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_9437.id_0179();
        }
    }

    private boolean id_9447() {
        int var1 = Cls_487.id_5943(461299878);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -832243483;
        if ((var2 ^ var1) != -832243483) {
            int var10000 = Integer.rotateRight(-719710141 ^ var1, 13) + -762933416;
        }

        int var4 = !this.id_9437.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 63769;
        }

        return var4 != 0;
    }

    private boolean id_9452() {
        int var1 = Cls_487.id_5943(-792376722);
        int var2 = var1 ^ 98536011;
        if ((var2 ^ var1) != 98536011) {
            int var10000 = Integer.rotateLeft(-719667163 ^ var1, 13) - -761601098;
            var10000 = (int)(1704733508986268495L ^ var1 ^ 2396059150220624513L);
        }

        int var4 = !this.id_9449.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 33733;
        }

        return var4 != 0;
    }

    private boolean id_9445() {
        try {
            int var1 = 2052257218;
            var1 = Integer.rotateLeft(var1 * -1312029297, 3) ^ 1138259190;
            int var2 = var1 ^ 1154757112;
            if ((var2 ^ var1) != 1154757112) {
                int var10000 = (1049019450 ^ var1) - -444378671;
            }

            if ((503 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_9437.id_0179();
        }
    }

    private boolean id_9456() {
        int var1 = Cls_487.id_5943(-149624904);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -1379749594;
        if ((var2 ^ var1) != -1379749594) {
            int var10000 = (Integer.rotateRight(1523996318 ^ var1, 14) - 72490077) * 1523996319;
        }

        return !this.id_9449.id_0179();
    }

    private void id_9459(Cls_657 var1) {
        int var4 = 0;
        int var2 = -1790578872;
        var2 = Integer.rotateLeft(var2 * 2142346387, 19) ^ 619348750;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 22);
        int var3 = (var2 ^ -307089317) + 503238986 - 503238986;

        while (true) {
            var4 = var3 ^ var2;
            if (var4 > -1195136484) {
                if (var4 > -479780969) {
                    if (var4 > 852973922) {
                        if (var4 == 1067018988) {
                            int var48 = Integer.rotateLeft(-1415742364 ^ var2, 8) - -865095849;
                            var48 = (int)(-1238770905033647363L ^ var2 ^ -168495272255786929L);
                            var3 = var2 ^ -307089317 ^ -1134375015 ^ -1134375015;
                            continue;
                        }

                        if (var4 == 1437919288) {
                            int var45 = Integer.rotateLeft(-255515615 ^ var2, 17) + 742195002;
                            var45 = (int)(3636527077656947535L ^ var2 ^ -1636914316089636546L);
                            var3 = var2 ^ 926715756 ^ -1510792705 ^ -1510792705;
                            var45 = (Integer.rotateLeft(-377504488 ^ var2, 16) + 1255507235) * -377504487;

                            try {
                                if ((3261493246236738351L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = var2 ^ -307089317;
                            } catch (ArithmeticException var6) {
                                var3 = (var2 ^ -307089317) + 105146005 - 105146005;
                            }

                            var4 += 4;
                            continue;
                        }

                        int var10000 = Integer.rotateRight(-665889754 ^ var2, 14) - 905498581;
                        if (var4 == 1538590146) {
                            var10000 = Integer.rotateRight(2130628711 ^ var2, 18) - 1698225076;
                            var3 = var2 ^ -1347635986 ^ -1405277759 ^ -1405277759;
                            var10000 = Integer.rotateLeft(-2126582651 ^ var2, 3) - -1426308266;
                            var10000 = (int)(4867338655990344527L ^ var2 ^ 8647055433010850505L);

                            try {
                                var4 += 2;
                                var3 = var2 ^ -307089317 ^ -1809329215 ^ -1809329215;
                            } catch (ArithmeticException var5) {
                                var3 = (int)(var2 ^ -307089317 ^ -508969051072188148L ^ -508969051072188148L);
                            }

                            var4 += 2;
                            continue;
                        }
                    } else {
                        if (var4 == -307089317) {
                            int var52 = Integer.rotateRight(-368832093 ^ var2, 16) + 1524351480;
                            if (!this.id_9437.id_0179()) {
                                var3 = Integer.reverse(Integer.reverse(var2 ^ 202073937));
                                var52 = Integer.rotateRight(287446539 ^ var2, 5) + 394152592;
                                var3 = Integer.reverse(Integer.reverse(var2 ^ 852973922));
                                var4--;
                            } else {
                                var3 = (int)(var2 ^ -1124082544 ^ 3816115896674280112L ^ 3816115896674280112L);
                                var4--;
                            }
                            continue;
                        }

                        if (var4 == 852973922) {
                            int var51 = (Integer.rotateRight(1230686490 ^ var2, 12) + -430179999) * 1230686491;
                            return;
                        }

                        int var50 = (Integer.rotateRight(-688516770 ^ var2, 13) - 204061085) * -688516769;
                    }
                } else if (var4 > -656053543) {
                    if (var4 == -562415741) {
                        int var55 = (Integer.rotateLeft(-36060707 ^ var2, 18) - -1044637442) * -36060707;
                        var55 = (int)(4569869255429122895L ^ var2 ^ 2499641941650166535L);

                        try {
                            var4 -= 4;
                            if ((1806224752943773305L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = var2 ^ -307089317;
                        } catch (ArithmeticException var9) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -307089317));
                        }
                        continue;
                    }

                    if (var4 == -479780969) {
                        int var54 = (Integer.rotateRight(1125401811 ^ var2, 11) + 600962248) * 1125401811;

                        try {
                            var4 -= 5;
                            var3 = var2 ^ -307089317 ^ -2131943057 ^ -2131943057;
                        } catch (UnsupportedOperationException var8) {
                            var3 = var2 ^ -307089317;
                        }

                        var4 += 4;
                        continue;
                    }
                } else {
                    if (var4 == -1124082544) {
                        int var62 = Integer.rotateRight(379623555 ^ var2, 5) + -1043327208;
                        if (mc.field_1724 == null) {
                            var62 = (int)(121368116051440518L ^ var2 ^ -6763874304411324785L);
                            var3 = var2 ^ 852973922 ^ 1431244198 ^ 1431244198;
                            var4 -= 4;
                        } else {
                            var3 = (int)(var2 ^ -1631234892 ^ 2906705355942885098L ^ 2906705355942885098L);
                            var62 = Integer.rotateLeft(-911661372 ^ var2, 12) - 1876513015;
                        }
                        continue;
                    }

                    if (var4 == -656053543) {
                        int var58 = (Integer.rotateLeft(1946929501 ^ var2, 17) - 298516862) * 1946929501;
                        var58 = (int)(-5280075425432409265L ^ var2 ^ 3724621040294871203L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1144210334));
                        var58 = Integer.rotateRight(-911419189 ^ var2, 12) + 1884020688;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -307089317));
                        var58 = (Integer.rotateRight(-428445001 ^ var2, 15) - -323648668) * -428445001;
                        var4 += 3;
                        continue;
                    }

                    int var57 = (Integer.rotateLeft(-683620424 ^ var2, 13) + 355847811) * -683620423;
                }
            } else if (var4 > -1631234892) {
                if (var4 > -1410493624) {
                    if (var4 == -1223881836) {
                        int var73 = Integer.rotateRight(-867081009 ^ var2, 12) - -1036463028;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -307089317));
                        var73 = Integer.rotateLeft(1879113516 ^ var2, 17) - -1803778673;
                        continue;
                    }

                    if (var4 == -1218884775) {
                        int var71 = (Integer.rotateLeft(170776981 ^ var2, 4) - 1072363590) * 170776981;
                        var71 = (int)(-3990339180720493745L ^ var2 ^ 1306188040396881135L);
                        var3 = var2 ^ -307089317;
                        var4--;
                        continue;
                    }

                    int var65 = (Integer.rotateLeft(1179080788 ^ var2, 11) - -2029956761) * 1179080789;
                    if (var4 == -1195136484) {
                        var65 = (Integer.rotateLeft(-1898974959 ^ var2, 4) + 1334562890) * -1898974959;
                        var65 = (int)(5511666162222820175L ^ var2 ^ 4839261948069098795L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 421279024));
                        var65 = (Integer.rotateLeft(252945489 ^ var2, 4) + -675379958) * 252945489;
                        var65 = (int)(-3629608365042898097L ^ var2 ^ -1609892718325516653L);
                        var3 = (var2 ^ 1379160933) + -568101925 - -568101925;
                        var65 = (Integer.rotateLeft(-1051730760 ^ var2, 11) + 1829329283) * -1051730759;
                        var3 = var2 ^ -307089317;
                        var4 -= 5;
                        continue;
                    }
                } else {
                    if (var4 == -1550655236) {
                        int var82 = (Integer.rotateLeft(-1960193483 ^ var2, 4) - -563211354) * -1960193483;
                        var82 = (int)(5303969360628738895L ^ var2 ^ 387453716413365991L);
                        var3 = var2 ^ -186573374 ^ -666585833 ^ -666585833;
                        var82 = (Integer.rotateRight(1017237054 ^ var2, 10) - 1542822077) * 1017237055;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -634552889));
                        var82 = (Integer.rotateRight(-1188904238 ^ var2, 10) + 1871918761) * -1188904237;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -307089317));
                        continue;
                    }

                    if (var4 == -1410493624) {
                        int var76 = Integer.rotateLeft(1878670917 ^ var2, 16) - -1817499242;
                        var76 = (int)(-5960355261086110897L ^ var2 ^ -2485842845849028800L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 834776786));
                        var76 = Integer.rotateLeft(263641097 ^ var2, 4) + -343816110;
                        var76 = (int)(-3673681429648839857L ^ var2 ^ 1231878646545266649L);
                        var76 = (int)(1138411245906630140L ^ var2 ^ 1769507378197148233L);
                        var3 = (int)(var2 ^ 190680016 ^ -5328844056810075282L ^ -5328844056810075282L);
                        var76 = (int)(7992918960936880480L ^ var2 ^ -1759641972623577080L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -307089317));
                        var4 -= 4;
                        continue;
                    }

                    int var75 = Integer.rotateRight(1204303975 ^ var2, 11) - -1248037964;
                }
            } else if (var4 > -2065786755) {
                if (var4 == -1730153025) {
                    int var88 = Integer.rotateRight(931576559 ^ var2, 9) - -1112653268;
                    var3 = var2 ^ -399882254;
                    var88 = (Integer.rotateLeft(-335619023 ^ var2, 16) + -1741010646) * -335619023;
                    var88 = (int)(2975878850318494543L ^ var2 ^ 1830857396985659209L);

                    try {
                        var4++;
                        if ((-1396752487440751169L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = var2 ^ -307089317;
                    } catch (IllegalArgumentException var7) {
                        var3 = (int)(var2 ^ -307089317 ^ -8382823743192202759L ^ -8382823743192202759L);
                    }
                    continue;
                }

                if (var4 == -1631234892) {
                    int var86 = Integer.rotateRight(-2060584029 ^ var2, 3) + 619649016;
                    if (mc.field_1687 != null) {
                        var86 = (int)(4056768457604535877L ^ var2 ^ -1178100605027230392L);
                        var3 = (var2 ^ -2098422848) + 61578337 - 61578337;
                        var4++;
                    } else {
                        var3 = var2 ^ 852973922;
                        var4 -= 4;
                    }
                    continue;
                }
            } else {
                if (var4 == -2098422848) {
                    int var97 = (Integer.rotateRight(-1223206822 ^ var2, 9) + 808538657) * -1223206821;
                    this.id_9464(var1.id_0335(), var1.id_0333());
                    var97 = (int)(-349032099574691919L ^ var2 ^ 522417537250778014L);
                    var3 = var2 ^ 1307453991;
                    var97 = (int)(-9082493195860247877L ^ var2 ^ -257058113162531272L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 852973922));
                    var4--;
                    continue;
                }

                if (var4 == -2065786755) {
                    int var94 = Integer.rotateLeft(-969189019 ^ var2, 11) - 93155958;
                    var94 = (int)(327064405958519631L ^ var2 ^ 1423281630708606146L);
                    var3 = (int)(var2 ^ 273515611 ^ -2710442262765173239L ^ -2710442262765173239L);
                    var94 = Integer.rotateLeft(-778698396 ^ var2, 13) - 1703397975;
                    var3 = (var2 ^ -307089317) + -946487440 - -946487440;
                    var4++;
                    continue;
                }

                int var91 = Integer.rotateLeft(-2141254303 ^ var2, 3) + -1881129478;
                var91 = (int)(4822690392184253263L ^ var2 ^ -4915534844815398902L);
            }

            int var93 = (Integer.rotateRight(1908730771 ^ var2, 17) + -885643768) * 1908730771;
            var3 = (int)(var2 ^ -307089317 ^ -3708783727155610260L ^ -3708783727155610260L);
        }
    }

    private boolean id_9455() {
        int var1 = Cls_487.id_5943(-886941454);
        int var2 = var1 ^ 2053508518;
        if ((var2 ^ var1) != 2053508518) {
            int var10000 = (Integer.rotateLeft(-1320921772 ^ var1, 9) - 2074342503) * -1320921771;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_9449.id_0179();
        }
    }

    private void id_9468(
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
        float var12
    ) {
        int var15 = 0;
        int var13 = 1841798108;
        var13 = Integer.rotateLeft(var13 * 1115325237, 11) ^ -304196869;
        var13 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var13, 5);
        var13 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var13;
        int var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ 367872302 ^ 1584711148)));

        while (true) {
            var15 = Integer.reverse(var14) ^ var13 ^ 1584711148;
            if (var15 == 1780868586) {
                int var74 = Integer.rotateRight(-1158959925 ^ var13, 10) + -1494774832;
                Cls_834.id_0022();
                throw null;
            }

            if (var15 != -337545650) {
                int var10000 = Integer.rotateLeft(495042188 ^ var13, 6) - -1760316881;
                switch (var15) {
                    case -736889482:
                        var10000 = Integer.rotateLeft(-400530647 ^ var13, 16) + 541696306;
                        var10000 = (int)(3067739782644034383L ^ var13 ^ 7446846132316666100L);
                        var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148) ^ -1135277473 ^ -1135277473;
                        var10000 = Integer.rotateRight(-1222943634 ^ var13, 9) - 816697485;
                        var15 -= 3;
                        break;
                    case -545668806:
                        var10000 = Integer.rotateRight(158850210 ^ var13, 4) + 702633689;
                        var14 = (int)(Integer.reverse(var13 ^ 1133293541 ^ 1584711148) ^ -7202714062436521080L ^ -7202714062436521080L);
                        var10000 = (Integer.rotateRight(-623710881 ^ var13, 14) - -2081923652) * -623710881;
                        var10000 = (int)(-751076102890822044L ^ var13 ^ -5334580402689521930L);
                        var14 = (int)(Integer.reverse(var13 ^ 367872302 ^ 1584711148) ^ -12911541634997267L ^ -12911541634997267L);
                        var15--;
                        break;
                    case -495143982:
                        var10000 = (Integer.rotateRight(-1184022446 ^ var13, 10) + 2023254313) * -1184022445;

                        try {
                            var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148);
                        } catch (IllegalStateException var16) {
                            var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148);
                        }

                        var15--;
                        break;
                    case -199402100:
                        var10000 = Integer.rotateLeft(-1397767220 ^ var13, 8) - -307866385;
                        var1.method_22918(var2, var3, var4, var5).method_22915(var9, var10, var11, var12);
                        id_9469(var1, var2, var6, var7, var8).method_22915(var9, var10, var11, var12);
                        return;
                    case -2515525:
                        var10000 = (Integer.rotateRight(486079002 ^ var13, 6) + -2038175647) * 486079003;
                        var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ 1589858069 ^ 1584711148)));
                        var10000 = (Integer.rotateLeft(775820501 ^ var13, 8) - -1646123770) * 775820501;
                        var10000 = (int)(-1401539877755622577L ^ var13 ^ -8601731139818195768L);
                        var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148) + -2024714374 - -2024714374;
                        var15 += 4;
                        break;
                    case 118738119:
                        var10000 = Integer.rotateRight(-1853115802 ^ var13, 5) - -1538770539;

                        try {
                            var15 -= 4;
                            var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148) ^ -1749084023 ^ -1749084023;
                        } catch (NoSuchElementException var17) {
                            var14 = (int)(Integer.reverse(var13 ^ 367872302 ^ 1584711148) ^ -3762950556660704737L ^ -3762950556660704737L);
                        }
                        break;
                    case 367872302:
                        var10000 = Integer.rotateLeft(2033912512 ^ var13, 18) + -1299977093;
                        if (!id_7169()) {
                            var14 = Integer.reverse(var13 ^ 1780868586 ^ 1584711148) ^ -411205678 ^ -411205678;
                            var10000 = Integer.rotateRight(-1371497301 ^ var13, 8) + 506501104;
                        } else {
                            try {
                                if ((4942378375217948463L ^ var13 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var14 = Integer.reverse(var13 ^ -199402100 ^ 1584711148);
                            } catch (IllegalArgumentException var18) {
                                var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ -199402100 ^ 1584711148)));
                            }

                            var15 += 3;
                        }
                        break;
                    case 558157180:
                        var10000 = Integer.rotateRight(-397567541 ^ var13, 16) + 633552592;
                        var14 = Integer.reverse(var13 ^ 1622504042 ^ 1584711148) ^ -1692482485 ^ -1692482485;
                        var10000 = (Integer.rotateRight(-1567876358 ^ var13, 7) + -1286282367) * -1567876357;
                        var10000 = (int)(1497019503475688464L ^ var13 ^ 859573674704340061L);
                        var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148) + 135882527 - 135882527;
                        break;
                    case 635521263:
                        var10000 = (Integer.rotateLeft(-837322640 ^ var13, 12) + -113953589) * -837322639;
                        var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ -1854173445 ^ 1584711148)));
                        var10000 = (Integer.rotateRight(-1390791621 ^ var13, 8) + -91622816) * -1390791621;
                        var14 = Integer.reverse(var13 ^ 1163036427 ^ 1584711148) + 595746288 - 595746288;
                        var10000 = Integer.rotateRight(2065664067 ^ var13, 18) + -315678888;
                        var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148) ^ -1522343590 ^ -1522343590;
                        var15 += 2;
                        break;
                    case 1297132678:
                        var10000 = Integer.rotateLeft(-1706710748 ^ var13, 6) - -1295181161;
                        var10000 = (int)(-5094674127290588295L ^ var13 ^ -3112070618744037559L);
                        var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148) + -861080241 - -861080241;
                        break;
                    case 1425094640:
                        var10000 = Integer.rotateRight(-883971378 ^ var13, 12) - -1560064467;
                        var14 = Integer.reverse(var13 ^ -1230314598 ^ 1584711148) + -1950898112 - -1950898112;
                        var10000 = (Integer.rotateRight(1889847218 ^ var13, 17) + -1471033911) * 1889847219;
                        var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148);
                        var15 += 3;
                        break;
                    case 1941098234:
                        var10000 = Integer.rotateRight(-1637229437 ^ var13, 6) + 858739480;
                        var14 = Integer.reverse(var13 ^ 1174603675 ^ 1584711148) + 1519305845 - 1519305845;
                        var10000 = (Integer.rotateLeft(-2034127948 ^ var13, 3) - 1439787527) * -2034127947;
                        var14 = (int)(Integer.reverse(var13 ^ -1949979790 ^ 1584711148) ^ -4456046365094193879L ^ -4456046365094193879L);
                        var10000 = Integer.rotateLeft(887946085 ^ var13, 9) - 1829769334;
                        var10000 = (int)(-694023455454729393L ^ var13 ^ 6323198025287614829L);
                        var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148);
                        break;
                    default:
                        var10000 = (Integer.rotateLeft(985224632 ^ var13, 10) + 550436995) * 985224633;
                        var14 = (int)(Integer.reverse(var13 ^ 367872302 ^ 1584711148) ^ -5318837862288883819L ^ -5318837862288883819L);
                }
            } else {
                int var71 = Integer.rotateRight(302982470 ^ var13, 5) - 875766453;
                var14 = Integer.reverse(var13 ^ 1100505300 ^ 1584711148);
                var71 = Integer.rotateRight(10637419 ^ var13, 3) + 403004464;
                var14 = Integer.reverse(Integer.reverse(Integer.reverse(var13 ^ 1169392845 ^ 1584711148)));
                var71 = Integer.rotateRight(605667846 ^ var13, 7) - 1669078517;
                var14 = Integer.reverse(var13 ^ 367872302 ^ 1584711148) + -1166796498 - -1166796498;
                var15 += 3;
            }
        }
    }

    private float id_1021(float var1) {
        int var2 = Cls_487.id_5943(1341116593);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 25);
        int var3 = var2 ^ 1611437538;
        if ((var3 ^ var2) != 1611437538) {
            int var10000 = (Integer.rotateRight(803423571 ^ var2, 8) + -790428600) * 803423571;
        }

        return id_9470(var1, 0.0F, 1.0F);
    }

    private void id_9466(Matrix4f var1, float var2, float var3, float var4, float var5, float var6) {
        float var7 = var2 * 0.44F;
        float var8 = var2 * 0.78F;
        float var9 = -var2 * 0.64F;
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var10 = class_289.method_1348().method_60827(class_5596.field_27379, class_290.field_1576);

        for (int var11 = 0; var11 < 4; var11++) {
            float var12 = (float)(1.5707963267948966 * var11 + 0.7853981633974483);
            float var13 = var12 + 1.5707964F;
            float var14 = class_3532.method_15362(var12) * var7;
            float var15 = class_3532.method_15374(var12) * var7;
            float var16 = class_3532.method_15362(var13) * var7;
            float var17 = class_3532.method_15374(var13) * var7;
            var10.method_22918(var1, 0.0F, var8, 0.0F).method_22915(this.id_1021(var3 * 1.12F), this.id_1021(var4 * 1.12F), this.id_1021(var5 * 1.12F), var6);
            var10.method_22918(var1, var14, 0.0F, var15).method_22915(var3, var4, var5, var6);
            var10.method_22918(var1, var16, 0.0F, var17).method_22915(var3, var4, var5, var6);
            var10.method_22918(var1, 0.0F, var9, 0.0F).method_22915(this.id_1021(var3 * 0.82F), this.id_1021(var4 * 0.82F), this.id_1021(var5 * 0.82F), var6);
            var10.method_22918(var1, var16, 0.0F, var17).method_22915(var3, var4, var5, var6);
            var10.method_22918(var1, var14, 0.0F, var15).method_22915(var3, var4, var5, var6);
        }

        class_286.method_43433(var10.method_60800());
    }

    private void id_9467(Matrix4f var1, float var2, float var3, float var4, float var5, float var6) {
        float var7 = var2 * 0.44F;
        float var8 = var2 * 0.78F;
        float var9 = -var2 * 0.64F;
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.lineWidth(this.id_1390.id_0175());
        class_287 var10 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);

        for (int var11 = 0; var11 < 4; var11++) {
            float var12 = (float)(1.5707963267948966 * var11 + 0.7853981633974483);
            float var13 = var12 + 1.5707964F;
            float var14 = class_3532.method_15362(var12) * var7;
            float var15 = class_3532.method_15374(var12) * var7;
            float var16 = class_3532.method_15362(var13) * var7;
            float var17 = class_3532.method_15374(var13) * var7;
            this.id_9468(var10, var1, 0.0F, var8, 0.0F, var14, 0.0F, var15, var3, var4, var5, var6);
            this.id_9468(var10, var1, 0.0F, var9, 0.0F, var14, 0.0F, var15, var3, var4, var5, var6);
            this.id_9468(var10, var1, var14, 0.0F, var15, var16, 0.0F, var17, var3, var4, var5, var6);
        }

        class_286.method_43433(var10.method_60800());
    }

    private boolean id_9465(class_1657 var1, double var2) {
        if (var1 == null || var1.method_31481() || var1.method_7325()) {
            return false;
        } else if (var1.method_5767() && !this.id_9457.id_0179()) {
            return false;
        } else {
            return var1 == mc.field_1724
                ? this.id_6203.id_0179() && mc.field_1690.method_31044() != class_5498.field_26664 && this.id_9462(var1.method_5477().getString())
                : this.id_9462(var1.method_5477().getString()) && mc.field_1724.method_5858(var1) <= var2;
        }
    }

    public Cls_362 id_9471(class_4587 var1, class_572 var2) {
        if (var1 != null && var2 != null) {
            Cls_362 var3 = new Cls_362();
            float var4 = this.id_9450.id_0175();
            float var5 = this.id_4794.id_0175();
            float var6 = this.id_1479.id_0175();
            var3.id_2610(var1);
            var1.method_46416(0.0F, 1.5F * (1.0F - var4), 0.0F);
            var1.method_22905(var4, var4, var4);
            var3.NoDesyncModule(var2.field_3398, this.id_7100.id_0175());
            var3.NoDesyncModule(var2.field_3401, var5);
            var3.NoDesyncModule(var2.field_27433, var5);
            var3.NoDesyncModule(var2.field_3392, var6);
            var3.NoDesyncModule(var2.field_3397, var6);
            if (var2 instanceof class_591 var7) {
                var3.NoDesyncModule(var7.field_3394, this.id_9453.id_0175());
                var3.NoDesyncModule(var7.field_3486, var5);
                var3.NoDesyncModule(var7.field_3484, var5);
                var3.NoDesyncModule(var7.field_3479, var6);
                var3.NoDesyncModule(var7.field_3482, var6);
            }

            return var3;
        } else {
            return Cls_362.id_6360();
        }
    }

    private boolean id_9462(String var1) {
        int var2 = 1620507610;
        var2 = Integer.rotateLeft(var2 * 1178355007, 18) ^ 2070039361;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -778969364;
        if ((var3 ^ var2) != -778969364) {
            int var10000 = (-1324931786 ^ var2) - 1551762866;
        }

        return var1 != null && id_9472(Moondlc.getInstance()).id_0177(var1);
    }

    private static boolean id_9463(FriendRenderModule var0, String var1) {
        int var2 = Cls_487.id_5943(-1919904288);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 28);
        int var3 = var2 ^ 1196605150;
        if ((var3 ^ var2) != 1196605150) {
            int var10000 = (Integer.rotateRight(-893244610 ^ var2, 12) - -1847534659) * -893244609;
        }

        return var0.id_9462(var1);
    }

    private static boolean id_7169() {
        int var0 = -1140531063;
        var0 = Integer.rotateLeft(var0 * 1385722889, 20) ^ -1232449170;
        int var1 = var0 ^ 416335021;
        if ((var1 ^ var0) != 416335021) {
            int var10000 = (-1529600988 ^ var0) - 1863323012;
        }

        return Cls_834.id_0021();
    }

    private static String id_9473(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 1098863482;
            var6 = Integer.rotateLeft(var6 * 551440205, 9) ^ -446826294;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = var2 ^ var6;
            int var7 = var6 ^ -403904605;
            if ((var7 ^ var6) != -403904605) {
                int var10000 = (-1500269351 ^ var6) + 1483455697;
            }

            if ((462 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1070449228 ^ var2 ^ var5 * 2040015275 ^ id_9336, 6) ^ id_9460);
        }

        return new String(var4);
    }

    private static class_4588 id_9469(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = -1373110698;
        var5 = Integer.rotateLeft(var5 * -137944181, 12) ^ -1348661141;
        var5 = Float.floatToIntBits(var2) ^ var5;
        var5 = Integer.rotateLeft(Float.floatToIntBits(var4) ^ var5, 3);
        int var6 = var5 ^ 1447376286;
        if ((var6 ^ var5) != 1447376286) {
            int var10000 = (-127743032 ^ var5) - 247111143;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static float id_9470(float var0, float var1, float var2) {
        int var3 = 930963229;
        var3 = Integer.rotateLeft(var3 * -1145968563, 7) ^ -716638202;
        var3 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var3, 3);
        int var4 = var3 ^ -450747720;
        if ((var4 ^ var3) != -450747720) {
            int var10000 = (-765493851 ^ var3) - -626356150;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static String[] id_1673(String var0) {
        int var1 = Cls_487.id_5943(-1107686687);
        int var2 = var1 ^ 625636585;
        if ((var2 ^ var1) != 625636585) {
            int var10000 = Integer.rotateLeft(-1733263864 ^ var1, 6) + -2118327757;
        }

        return var0.split("\u0001\u001c", -1);
    }

    private static Cls_769 id_9472(Moondlc var0) {
        int var1 = 940041471;
        var1 = Integer.rotateLeft(var1 * 1833054661, 25) ^ 671541435;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -630039238;
        if ((var2 ^ var1) != -630039238) {
            int var10000 = (-495601211 ^ var1) - -1667277106;
        }

        return var0.getFriendManager();
    }
}
