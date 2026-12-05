package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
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
import net.minecraft.class_638;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Visual Range", category = ModuleCategory.Cls_213, desc = "Renders range circles around selected players")
public class VisualRangeModule extends ModuleBase {
    private final Cls_214 DamageMarkersModule = new Cls_214(this, "Show Self").id_0305(false);
    private final Cls_214 id_9021 = new Cls_214(this, "Show Pla".concat("yers")).id_0305(true);
    private final Cls_214 id_4339 = new Cls_214(this, "Show Fr".concat("iends")).id_0305(false);
    private final Cls_366 id_8995 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-2068952387 + -1135495869))
        .id_0156(Float.intBitsToFloat(-1336238095 ^ -1919528132))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1643035065 ^ 1106164121, 25)));
    private final Cls_366 id_9022 = new Cls_366(this, "Line Width")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(848398858) ^ 277973324))
        .id_0156(Float.intBitsToFloat(1607645732 + -559069732))
        .id_0157(2.0F);
    private final Cls_366 id_9023 = new Cls_366(this, "Fill Alpha")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-1830341791 - 1338454881))
        .id_0156(Float.intBitsToFloat(1867829930 + -783602346))
        .id_0157(Float.intBitsToFloat(Integer.reverse(991955198) ^ 1025770716));
    private final Cls_366 HUDModule = new Cls_366(this, "YOffset")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-190559599) ^ -1236130513))
        .id_0156(Float.intBitsToFloat(126921306 + 882060464))
        .id_0157(Float.intBitsToFloat(Integer.reverse(908935832) ^ 604928161));
    private final Cls_366 id_9024 = new Cls_366(this, "Quality")
        .id_0154(Float.intBitsToFloat(-246203305 + 1345110953))
        .id_0155(Float.intBitsToFloat(Integer.reverse(2133319559) ^ -1559501570))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-848791619 ^ -850905155, 9)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(534381418 ^ 255984490, 2)));
    private final Cls_208 id_2945 = new Cls_208(this, "Outside Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(151412003 ^ 318659873, 29)),
                Float.intBitsToFloat(Integer.reverse(-1764159739) ^ -495150231),
                Float.intBitsToFloat(Integer.rotateLeft(147093929 ^ 1497659809, 27)),
                Float.intBitsToFloat(Integer.reverse(1451805404) ^ 2013335914)
            )
        );
    private final Cls_208 Cls_048 = new Cls_208(this, "Inside Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(537983099 + 578488197),
                Float.intBitsToFloat(901495779 + 230900765),
                Float.intBitsToFloat(-214765099 - -1339952683),
                Float.intBitsToFloat(-2006558514 ^ -885368626)
            )
        );
    private final Cls_214 id_8414 = new Cls_214(this, "Pulse").id_0305(true);
    private final Cls_255<Cls_657> id_5545 = this::id_2759;
    private static final int id_9025 = 918085149;
    private static final int id_9026 = -266629092;
    private static final int id_9027 = -435150174;
    private static final int id_9028 = 272131833;
    private static final int dhhrhrm = 1873568233;
    private static final int jxbezpu4i6esu = -1074386136;



    private static CallSite id_9029(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1913993294;
            var15 = Integer.rotateLeft(var15 * 1055553595, 5) ^ -3269269;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 6);
            int var16 = var15 ^ 878303528;
            if ((var16 ^ var15) != 878303528) {
                int var10000 = (-1179443558 ^ var15) - 583761562;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_9027 ^ var1.hashCode() ^ var5 + id_9028 ^ var8 * 1861589621 ^ id_9027, 17) ^ id_9028);
            }

            String[] var9 = id_9030(new String(var7));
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

    private static CallSite xzov90tkfim(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ dhhrhrm ^ var1.hashCode() ^ var5 + jxbezpu4i6esu + var8 * 132298677) + dhhrhrm) ^ jxbezpu4i6esu
                );
            }

            String[] var9 = pj0gfhudg2(new String(var7));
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

    private void id_2759(Cls_657 var1) {
        int var19 = 849052921;
        var19 = Integer.rotateLeft(var19 * 1471756481, 16) ^ -2122844654;
        var19 = Integer.rotateLeft(System.identityHashCode(this) ^ var19, 25);
        var19 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var19;
        int var20 = var19 ^ -474131982;
        if ((var20 ^ var19) != -474131982) {
            int var10000 = (-785984245 ^ var19) + 2061480602;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (!(this.id_9022.id_0175() <= 0.0F)) {
                class_4184 var2 = mc.field_1773.method_19418();
                class_243 var3 = var2.method_19326();
                float var4 = var1.id_0333();
                int var5 = Math.round(this.id_9024.id_0175());
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA);
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShader(class_10142.field_53876);
                RenderSystem.lineWidth(this.id_9022.id_0175());
                class_4587 var6 = var1.id_0335();
                Matrix4f var7 = var6.method_23760().method_23761();

                for (class_1657 var9 : mc.field_1687.method_18456()) {
                    if (this.id_9031(var9)) {
                        double var10 = class_3532.method_16436(var4, var9.field_6014, var9.method_23317()) - var3.field_1352;
                        double var12 = class_3532.method_16436(var4, var9.field_6036, var9.method_23318()) - var3.field_1351 + this.HUDModule.id_0175();
                        double var14 = class_3532.method_16436(var4, var9.field_5969, var9.method_23321()) - var3.field_1350;
                        boolean var16 = this.id_9032(var9);
                        Color var17 = new Color((var16 ? this.Cls_048.id_0337() : this.id_2945.id_0337()).Cls_623(), true);
                        float var18 = this.id_8995.id_0175() + var9.method_17681() * Float.intBitsToFloat(Integer.rotateLeft(-1628190429 ^ 1660143907, 30));
                        if (this.id_8414.id_0179()) {
                            var18 += (float)Math.sin(
                                    (System.currentTimeMillis() + var9.method_5628() * (9043970451631534442L ^ 9043970451631534399L))
                                        / Double.longBitsToDouble(-460477864339516694L ^ -5045740419328191766L)
                                )
                                * Float.intBitsToFloat(676033880 - -348382929);
                        }

                        this.id_9033(var7, var10, var12, var14, var18, var17, var5);
                        this.id_9034(var7, var10, var12, var14, var18, var17, var5);
                    }
                }

                RenderSystem.lineWidth(1.0F);
                RenderSystem.depthMask(true);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private boolean id_9031(class_1657 var1) {
        if (var1 == null || !var1.method_5805() || var1.method_7325()) {
            return false;
        } else if (var1 == mc.field_1724) {
            return this.DamageMarkersModule.id_0179();
        } else {
            return Moondlc.getInstance().getFriendManager().id_0177(var1.method_5477().getString()) ? this.id_4339.id_0179() : this.id_9021.id_0179();
        }
    }

    private boolean Cls_687(class_1657 var1, class_1657 var2, float var3) {
        int var8 = id_9035.id_9036(-302241118);
        var8 = Integer.rotateLeft(System.identityHashCode(this) ^ var8, 2);
        var8 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var8;
        int var9 = var8 ^ -19849686;
        if ((var9 ^ var8) != -19849686) {
            int var10000 = Integer.rotateLeft(321729672 ^ var8, 5) + 1456929715;
        }

        if (id_9037()) {
            throw null;
        }

        double var4 = var1.method_23317() - var2.method_23317();
        double var6 = var1.method_23321() - var2.method_23321();
        return var4 * var4 + var6 * var6 <= var3 * var3;
    }

    private boolean id_9032(class_1657 var1) {
        int var5 = -380144524;
        var5 = Integer.rotateLeft(var5 * 1911499299, 7) ^ 825528449;
        var5 = System.identityHashCode(this) ^ var5;
        int var6 = var5 ^ 235444795;
        if ((var6 ^ var5) != 235444795) {
            int var10000 = (-413143473 ^ var5) - 151253024;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float var2 = id_9038(this.id_8995) + id_9039(var1) * Float.intBitsToFloat(22740349 ^ 1046150525);
        if (var1 != mc.field_1724) {
            return this.Cls_687(var1, mc.field_1724, var2);
        }

        for (class_1657 var4 : id_9040(mc.field_1687)) {
            if (var4 != mc.field_1724
                && var4.method_5805()
                && !var4.method_7325()
                && (id_2418(id_9041(id_9042()), var4.method_5477().getString()) ? id_9043(this.id_4339) : id_9044(this.id_9021))
                && this.Cls_687(var1, var4, var2)) {
                return true;
            }
        }

        return false;
    }

    private void id_9034(Matrix4f var1, double var2, double var4, double var6, float var8, Color var9, int var10) {
        class_287 var11 = class_289.method_1348().method_60827(class_5596.field_29345, class_290.field_1576);

        for (int var12 = 0; var12 <= var10; var12++) {
            double var13 = 6.283185307179586 * var12 / var10;
            float var15 = (float)(var2 + Math.cos(var13) * var8);
            float var16 = (float)(var6 + Math.sin(var13) * var8);
            var11.method_22918(var1, var15, (float)var4, var16).method_39415(var9.getRGB());
        }

        class_286.method_43433(var11.method_60800());
    }

    private static String id_6256(String var0, int var1, int var2, int var3) {
        int var6 = 526653890;
        var6 = Integer.rotateLeft(var6 * 1377377825, 4) ^ 658360494;
        var6 = var1 ^ var6;
        var6 = var2 ^ var6;
        int var7 = var6 ^ -249932480;
        if ((var7 ^ var6) != -249932480) {
            int var10000 = (-293712766 ^ var6) - -1320441080;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -667330051) + var5 ^ id_9025, 20) ^ var2 + id_9026);
        }

        return new String(var4);
    }

    private void id_9033(Matrix4f var1, double var2, double var4, double var6, float var8, Color var9, int var10) {
        int var11 = Math.max(0, Math.min(255, Math.round(this.id_9023.id_0175())));
        Color var12 = new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), var11);
        class_287 var13 = class_289.method_1348().method_60827(class_5596.field_27381, class_290.field_1576);
        var13.method_22918(var1, (float)var2, (float)var4, (float)var6).method_39415(var12.getRGB());

        for (int var14 = 0; var14 <= var10; var14++) {
            double var15 = 6.283185307179586 * var14 / var10;
            float var17 = (float)(var2 + Math.cos(var15) * var8);
            float var18 = (float)(var6 + Math.sin(var15) * var8);
            var13.method_22918(var1, var17, (float)var4, var18).method_39415(var12.getRGB());
        }

        class_286.method_43433(var13.method_60800());
    }

    private static float id_9038(Cls_366 var0) {
        int var1 = id_9035.id_9036(-482221067);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -627634348;
        if ((var2 ^ var1) != -627634348) {
            int var10000 = Integer.rotateLeft(970386593 ^ var1, 10) + 90457786;
            var10000 = (int)(-332067234067977393L ^ var1 ^ 8667321631333964569L);
        }

        return var0.id_0175();
    }

    private static Moondlc id_9042() {
        int var0 = -1147888693;
        var0 = Integer.rotateLeft(var0 * 696271017, 23) ^ 2097031034;
        int var1 = var0 ^ -1001194420;
        if ((var1 ^ var0) != -1001194420) {
            int var10000 = (2143709063 ^ var0) + -936005558;
        }

        return Moondlc.getInstance();
    }

    private static Cls_769 id_9041(Moondlc var0) {
        int var1 = -2136249148;
        var1 = Integer.rotateLeft(var1 * 2096100609, 21) ^ -56551965;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1920970549;
        if ((var2 ^ var1) != -1920970549) {
            int var10000 = (220937231 ^ var1) - -1053982315;
        }

        return var0.getFriendManager();
    }

    private static boolean id_9044(Cls_214 var0) {
        int var1 = 1541323960;
        var1 = Integer.rotateLeft(var1 * 236402729, 28) ^ 466312168;
        int var2 = var1 ^ 2126069369;
        if ((var2 ^ var1) != 2126069369) {
            int var10000 = (627540673 ^ var1) - 1668144170;
        }

        return var0.id_0179();
    }

    private static boolean id_9043(Cls_214 var0) {
        int var1 = id_9035.id_9036(898524937);
        int var2 = var1 ^ -1158108569;
        if ((var2 ^ var1) != -1158108569) {
            int var10000 = Integer.rotateRight(-1888039570 ^ var1, 4) - 1673559949;
        }

        return var0.id_0179();
    }

    private static boolean id_9037() {
        int var0 = -1709859217;
        var0 = Integer.rotateLeft(var0 * 1639045893, 17) ^ -1424155442;
        int var1 = var0 ^ 148296598;
        if ((var1 ^ var0) != 148296598) {
            int var10000 = (-1832694279 ^ var0) - 2024951149;
        }

        return Cls_834.id_0025();
    }

    private static String[] id_9030(String var0) {
        int var5 = -150354679;
        var5 = Integer.rotateLeft(var5 * 176035815, 10) ^ 1282724757;
        int var6 = var5 ^ 705563399;
        if ((var6 ^ var5) != 705563399) {
            int var10000 = (-586691058 ^ var5) - -878938375;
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

    private static String[] pj0gfhudg2(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static List<net.minecraft.class_742> id_9040(class_638 var0) {
        int var1 = -1068463790;
        var1 = Integer.rotateLeft(var1 * -528640717, 15) ^ -765340028;
        int var2 = var1 ^ 979983440;
        if ((var2 ^ var1) != 979983440) {
            int var10000 = (-96873214 ^ var1) - 1079758927;
        }

        return var0.method_18456();
    }

    private static float id_9039(class_1657 var0) {
        int var1 = id_9035.id_9036(-1453154947);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 456297969;
        if ((var2 ^ var1) != 456297969) {
            int var10000 = Integer.rotateLeft(-1303375732 ^ var1, 9) - -1676697553;
        }

        return var0.method_17681();
    }

    private static boolean id_2418(Cls_769 var0, String var1) {
        int var2 = 415212872;
        var2 = Integer.rotateLeft(var2 * -1540009639, 12) ^ 760812480;
        int var3 = var2 ^ 1339490032;
        if ((var3 ^ var2) != 1339490032) {
            int var10000 = (1466522552 ^ var2) - -814931618;
        }

        return var0.id_0177(var1);
    }
}
