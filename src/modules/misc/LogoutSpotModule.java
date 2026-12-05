package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_10142;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_7828;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Logout Spot", category = ModuleCategory.id_2775, desc = "Displays a ghost where players logged out")
public class LogoutSpotModule extends ModuleBase {
    private final Cls_366 id_5006 = new Cls_366(this, "Duration")
        .id_0154(Float.intBitsToFloat(-1351194017 ^ -296326561))
        .id_0155(Float.intBitsToFloat(-1795854597 ^ -681349381))
        .id_0156(Float.intBitsToFloat(1439544828 ^ 359511548))
        .id_0157(Float.intBitsToFloat(1464309116 ^ 368285052));
    private final Cls_214 Cls_357 = new Cls_214(this, "Show Friends").id_0305(true);
    private final Cls_214 id_3331 = new Cls_214(this, "Through Walls").id_0305(true);
    private final Cls_208 PearlParticlesModule = new Cls_208(this, "Player ".concat("Color"))
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-353958461 + 1486355005),
                Float.intBitsToFloat(-1826177805 ^ -779961101),
                Float.intBitsToFloat(-586946939 - -1704991099),
                Float.intBitsToFloat(-262712970 + 1389866634)
            )
        );
    private final Cls_208 id_5007 = new Cls_208(this, "Friend C".concat("olor"))
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-1103015968 - 2073645024),
                Float.intBitsToFloat(Integer.reverse(205870157) ^ -246046160),
                Float.intBitsToFloat(-1096468728 + -2074687240),
                Float.intBitsToFloat(-1059269220 - 2108544412)
            )
        );
    private final Map<UUID, Cls_051> id_4661 = new ConcurrentHashMap<>();
    private final Map id_2299 = new ConcurrentHashMap();
    private final Cls_255<Cls_261> id_5008 = this::id_3155;
    private final Cls_255<Cls_832> id_1628 = this::id_5009;
    private final Cls_255<Cls_657> Cls_687 = this::id_5010;
    private static final int id_5011 = 830811478;
    private static final int id_5012 = 297578839;
    private static final int id_5013 = 2004043397;
    private static final int id_4072 = -526220872;
    private static final int l40983o03pq1 = -1984748269;
    private static final int i8j0e4zkfjall = -605476269;



    @Override
    public void nc() {
        int var1 = -230480135;
        var1 = Integer.rotateLeft(var1 * -1744791203, 27) ^ -272736496;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -513374572;
        if ((var2 ^ var1) != -513374572) {
            int var10000 = (321233005 ^ var1) + -406133805;
        }

        this.id_4661.clear();
        this.id_2299.clear();
    }

    private void id_5014(class_287 var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
        int var10 = 1820396793;
        var10 = Integer.rotateLeft(var10 * -1954837123, 9) ^ -1159127457;
        var10 = Integer.rotateRight(System.identityHashCode(this) ^ var10, 15);
        var10 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var10;
        int var11 = var10 ^ -758977829;
        if ((var11 ^ var10) != -758977829) {
            int var10000 = (-1102846430 ^ var10) + -1479414150;
        }

        var1.method_22918(var2, var3, var4, var5).method_39415(var9);
        TotemParticleModule(var1, var2, var6, var7, var8).method_39415(var9);
    }

    private void id_1425(class_4587 var1, Cls_051 var2, float var3) {
        Color var4 = new Color((var2.id_1081 ? this.id_5007.id_0337() : this.PearlParticlesModule.id_0337()).Cls_623(), true);
        float var5 = 0.82F + (float)(Math.sin((System.currentTimeMillis() - var2.id_1082) / 180.0) * 0.18000000715255737);
        double var6 = var2.NoInteractModule * 0.5;
        double var8 = var2.id_1080;
        class_243 var10 = mc.field_1773.method_19418().method_19326();
        double var11 = var2.id_1079.field_1352 - var10.field_1352;
        double var13 = var2.id_1079.field_1351 - var10.field_1351;
        double var15 = var2.id_1079.field_1350 - var10.field_1350;
        class_238 var17 = new class_238(var11 - var6, var13, var15 - var6, var11 + var6, var13 + var8, var15 + var6).method_1014(0.004 + var5 * 0.004);
        Color var18 = this.id_5015(var4, Math.min(92, Math.round(var4.getAlpha() * 0.23F * var5)));
        Color var19 = this.id_5015(var4, Math.min(255, Math.round(var4.getAlpha() * 0.88F)));
        if (this.id_3331.id_0179()) {
            RenderSystem.disableDepthTest();
        }

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        this.id_5016(var1, var17, var18, var19);
        if (this.id_3331.id_0179()) {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.disableBlend();
    }

    private static CallSite id_5017(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -975186824;
            var15 = Integer.rotateLeft(var15 * 19375311, 24) ^ 1990717121;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 16);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1343113605;
            if ((var16 ^ var15) != -1343113605) {
                int var10000 = (1781424643 ^ var15) + 1484873607;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5013 ^ var1.hashCode() ^ var5 + id_4072 + var8 * -1268247761) + id_5013) ^ id_4072);
            }

            String[] var9 = id_5018(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite txzykmbk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ l40983o03pq1 ^ var1.hashCode() ^ var5 + i8j0e4zkfjall ^ var8 * -1928156819 ^ l40983o03pq1, 9)
                        ^ i8j0e4zkfjall
                );
            }

            String[] var9 = hb65bulr0(new String(var7));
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

    private void id_5016(class_4587 var1, class_238 var2, Color var3, Color var4) {
        Matrix4f var5 = var1.method_23760().method_23761();
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var6 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        float var7 = (float)var2.field_1323;
        float var8 = (float)var2.field_1322;
        float var9 = (float)var2.field_1321;
        float var10 = (float)var2.field_1320;
        float var11 = (float)var2.field_1325;
        float var12 = (float)var2.field_1324;
        var6.method_22918(var5, var7, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var11, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var9).method_39415(var3.getRGB());
        var6.method_22918(var5, var10, var8, var12).method_39415(var3.getRGB());
        var6.method_22918(var5, var7, var8, var12).method_39415(var3.getRGB());
        class_286.method_43433(var6.method_60800());
        RenderSystem.lineWidth(1.5F);
        class_287 var13 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
        int var14 = var4.getRGB();
        this.id_5014(var13, var5, var7, var8, var9, var10, var8, var9, var14);
        this.id_5014(var13, var5, var10, var8, var9, var10, var8, var12, var14);
        this.id_5014(var13, var5, var10, var8, var12, var7, var8, var12, var14);
        this.id_5014(var13, var5, var7, var8, var12, var7, var8, var9, var14);
        this.id_5014(var13, var5, var7, var11, var9, var10, var11, var9, var14);
        this.id_5014(var13, var5, var10, var11, var9, var10, var11, var12, var14);
        this.id_5014(var13, var5, var10, var11, var12, var7, var11, var12, var14);
        this.id_5014(var13, var5, var7, var11, var12, var7, var11, var9, var14);
        this.id_5014(var13, var5, var7, var8, var9, var7, var11, var9, var14);
        this.id_5014(var13, var5, var10, var8, var9, var10, var11, var9, var14);
        this.id_5014(var13, var5, var10, var8, var12, var10, var11, var12, var14);
        this.id_5014(var13, var5, var7, var8, var12, var7, var11, var12, var14);
        class_286.method_43433(var13.method_60800());
    }

    private void id_5009(Cls_832 var1) {
        int var7 = Cls_587.id_5019(1845037272);
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 20);
        var7 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 5);
        int var8 = var7 ^ -1055029143;
        if ((var8 ^ var7) != -1055029143) {
            int var10000 = (Integer.rotateLeft(-1394310991 ^ var7, 8) + -200723286) * -1394310991;
            var10000 = (int)(7950593371667753807L ^ var7 ^ -6888111481603657347L);
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1687 == null) {
            this.id_4661.clear();
        } else {
            long var2 = (long)(this.id_5006.id_0175() * Float.intBitsToFloat(571213737 ^ 1719011241));
            Iterator var4 = this.id_4661.entrySet().iterator();

            while (var4.hasNext()) {
                Entry var5 = (Entry)var4.next();
                Cls_051 var6 = (Cls_051)var5.getValue();
                if (System.currentTimeMillis() - var6.id_1082 > var2 || mc.field_1687.method_18470((UUID)var5.getKey()) != null) {
                    var4.remove();
                }
            }

            for (class_1657 var10 : mc.field_1687.method_18456()) {
                if (var10 != mc.field_1724) {
                    this.id_2299.put(var10.method_5667(), this.id_5020(var10));
                }
            }
        }
    }

    private void id_3155(Cls_261 var1) {
        int var7 = -483136528;
        var7 = Integer.rotateLeft(var7 * 1164097967, 19) ^ -689573586;
        var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 21);
        var7 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 13);
        int var8 = var7 ^ -2019770989;
        if ((var8 ^ var7) != -2019770989) {
            int var10000 = (1689212515 ^ var7) + 932676388;
        }

        if (var1.id_1704() instanceof class_7828 var2 && mc.field_1687 != null && mc.field_1724 != null) {
            for (UUID var4 : var2.comp_1105()) {
                class_1657 var5 = mc.field_1687.method_18470(var4);
                Cls_661 var6 = var5 != null ? this.id_5020(var5) : (Cls_661)this.id_2299.get(var4);
                if (var6 != null && (mc.field_1724 == null || !var4.equals(mc.field_1724.method_5667())) && (!var6.id_5021 || this.Cls_357.id_0179())) {
                    this.id_4661.put(var4, new Cls_051(var4, var6.id_5022, var6.id_5023, var6.id_2073, var6.id_5024, var6.id_5021, System.currentTimeMillis()));
                }
            }
        }
    }

    private void id_5010(Cls_657 var1) {
        int var4 = -1145762443;
        var4 = Integer.rotateLeft(var4 * -363099077, 8) ^ 138881906;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ 1240751324;
        if ((var5 ^ var4) != 1240751324) {
            int var10000 = (-230600279 ^ var4) + 109998046;
        }

        if (!this.id_4661.isEmpty()) {
            for (Cls_051 var3 : this.id_4661.values()) {
                this.id_1425(var1.id_0335(), var3, var1.id_0333());
            }
        }
    }

    private Color id_5015(Color var1, int var2) {
        int var5 = 0;
        int var3 = 844896340;
        var3 = Integer.rotateLeft(var3 * -1485815037, 19) ^ -172731310;
        var3 = var2 ^ var3;
        int var4 = var3 - 2006552090;

        while (true) {
            var5 = var3 - var4;
            switch (var5 & 7) {
                case 2:
                    if (var5 == 2006552090) {
                        int var70 = Integer.rotateRight(-305812530 ^ var3, 16) - -817009363;
                        if (Cls_834.id_0021()) {
                            var70 = (int)(6489328649539544873L ^ var3 ^ -8539817133122184756L);
                            var4 = var3 - 727794224 ^ -292516226 ^ -292516226;
                            var70 = (int)(-6275576879954708401L ^ var3 ^ -6532550452058719232L);
                            var4 = var3 - -1191787729 + 260429412 - 260429412;
                            var5 -= 2;
                        } else {
                            var70 = (int)(704130604046272020L ^ var3 ^ -2635925322816569766L);
                            var4 = Integer.reverse(Integer.reverse(var3 - -1539832296));
                            var70 = (int)(-5796954150412780723L ^ var3 ^ -3124629093186997557L);
                            var4 = var3 - 1155119114;
                            var5 += 4;
                        }
                        continue;
                    }

                    if (var5 == -2023908886) {
                        int var68 = (Integer.rotateLeft(1242831701 ^ var3, 12) - -53678458) * 1242831701;
                        var68 = (int)(-8599986979467891889L ^ var3 ^ -7520867229249258340L);

                        try {
                            var5 -= 2;
                            if ((2816258539685725429L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = var3 - 2006552090;
                        } catch (IllegalStateException var10) {
                            var4 = Integer.reverse(Integer.reverse(var3 - 2006552090));
                        }

                        var5--;
                        continue;
                    }

                    int var59 = (Integer.rotateLeft(1525802068 ^ var3, 14) - 128468327) * 1525802069;
                    if (var5 == 1155119114) {
                        var59 = Integer.rotateRight(986610343 ^ var3, 10) - 593394036;
                        id_5025();
                        var59 = (int)(6732796691454540564L ^ var3 ^ -7447182923338410226L);
                        var4 = var3 - -1191787729 + 871992421 - 871992421;
                        continue;
                    }

                    if (var5 == 1039536362) {
                        var59 = (Integer.rotateLeft(-917604675 ^ var3, 12) - 1692270622) * -917604675;
                        var59 = (int)(863803273483971407L ^ var3 ^ 5508046492733651496L);
                        var4 = Integer.reverse(Integer.reverse(var3 - 2006552090));
                        var59 = Integer.rotateLeft(-1570327959 ^ var3, 7) + -1362281998;
                        var59 = (int)(6977232870474836815L ^ var3 ^ -4190455304808731527L);
                        var5++;
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == -990113541) {
                        int var57 = Integer.rotateLeft(2117249996 ^ var3, 18) - 1283484911;
                        var4 = var3 - -757126537 + 1865723749 - 1865723749;
                        var57 = Integer.rotateRight(1423632674 ^ var3, 13) + 1256184409;
                        var4 = var3 - 2006552090 ^ -426071132 ^ -426071132;
                        var5 -= 5;
                        continue;
                    }

                    if (var5 == 1134969867) {
                        int var56 = Integer.rotateRight(-1969915482 ^ var3, 4) - -864593323;

                        try {
                            var5 += 5;
                            var4 = Integer.reverse(Integer.reverse(var3 - 2006552090));
                        } catch (NoSuchElementException var6) {
                            var4 = var3 - 2006552090 + -1981741158 - -1981741158;
                        }

                        var5 += 4;
                        continue;
                    }

                    int var52 = (Integer.rotateLeft(-104559980 ^ var3, 18) - 1126852391) * -104559979;
                    if (var5 == -108075821) {
                        var52 = (Integer.rotateRight(-1992996389 ^ var3, 4) + -1580101440) * -1992996389;
                        var4 = var3 - -514414003 ^ -792297460 ^ -792297460;
                        var52 = (Integer.rotateRight(-792574030 ^ var3, 13) + 1273253321) * -792574029;
                        var52 = (int)(3964941305651973878L ^ var3 ^ 7442393970175099869L);
                        var4 = Integer.reverse(Integer.reverse(var3 - 2006552090));
                        var5--;
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == -84646748) {
                        int var49 = Integer.rotateRight(-360889970 ^ var3, 16) - 1770557293;
                        var4 = var3 - 1706201716 + 1102842509 - 1102842509;
                        var49 = Integer.rotateLeft(490282017 ^ var3, 6) + -1907882182;
                        var49 = (int)(-2338579747491746993L ^ var3 ^ -7401521839123983674L);

                        try {
                            var5++;
                            var4 = var3 - 2006552090 ^ -1493216811 ^ -1493216811;
                        } catch (UnsupportedOperationException var11) {
                            var4 = Integer.reverse(Integer.reverse(var3 - 2006552090));
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == -1405685643) {
                        int var45 = (Integer.rotateLeft(1759134421 ^ var3, 16) - -1228163322) * 1759134421;
                        var45 = (int)(-6167419207839061169L ^ var3 ^ 2639253530098596096L);
                        var4 = var3 - 2006552090 ^ 1047124097 ^ 1047124097;
                        var45 = (Integer.rotateLeft(-1460266767 ^ var3, 8) + 2049614954) * -1460266767;
                        var45 = (int)(7657446254394534735L ^ var3 ^ -8005004189191538344L);
                        var5--;
                        continue;
                    }

                    if (var5 == -179669531) {
                        int var42 = Integer.rotateRight(2135945359 ^ var3, 18) - 1863041164;
                        var4 = var3 - -804969780 + 739504851 - 739504851;
                        var42 = Integer.rotateLeft(1963432685 ^ var3, 17) - 810115566;
                        var42 = (int)(-5209199325358003377L ^ var3 ^ -7723529212480929093L);

                        try {
                            var5++;
                            var4 = var3 - 2006552090 ^ 446420437 ^ 446420437;
                        } catch (ArithmeticException var7) {
                            var4 = (int)(var3 - 2006552090 ^ -6390486537644137667L ^ -6390486537644137667L);
                        }

                        var5++;
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == -1749965034) {
                        int var40 = (Integer.rotateRight(406596022 ^ var3, 6) - -207180731) * 406596023;
                        var4 = var3 - 35550047 + 392716364 - 392716364;
                        var40 = Integer.rotateRight(-1011642005 ^ var3, 11) + -1222886608;

                        try {
                            var5 -= 4;
                            var4 = (int)(var3 - 2006552090 ^ -1814675188600381203L ^ -1814675188600381203L);
                        } catch (IllegalArgumentException var9) {
                            var4 = var3 - 2006552090 + -1980355212 - -1980355212;
                        }

                        var5 -= 2;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == -254150297) {
                        int var37 = (Integer.rotateLeft(-1984179396 ^ var3, 4) - -1306774657) * -1984179395;
                        var4 = Integer.reverse(Integer.reverse(var3 - 2006552090));
                        var37 = (Integer.rotateLeft(1890813305 ^ var3, 17) + -1441085214) * 1890813305;
                        var37 = (int)(-5620163288255632561L ^ var3 ^ -6054945550540158509L);
                        var5 += 5;
                        continue;
                    }

                    if (var5 == 232289503) {
                        int var36 = Integer.rotateLeft(279185444 ^ var3, 5) - 138058647;

                        try {
                            if ((-7257532916344075345L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (int)(var3 - 2006552090 ^ -5745519912473027288L ^ -5745519912473027288L);
                        } catch (IllegalStateException var8) {
                            var4 = (int)(var3 - 2006552090 ^ -5820772279779401161L ^ -5820772279779401161L);
                        }

                        var5 += 2;
                        continue;
                    }

                    int var10000 = (Integer.rotateRight(49518834 ^ var3, 3) + 1608328329) * 49518835;
                    if (var5 == -1191787729) {
                        var10000 = Integer.rotateRight(2111252910 ^ var3, 18) - 1097575245;
                        return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), Math.max(0, Math.min(1399453933 + -1399453678, var2)));
                    }
            }

            int var60 = Integer.rotateLeft(-1442779987 ^ var3, 8) - -1703262162;
            var60 = (int)(7544165512709991247L ^ var3 ^ 8669573431147723957L);
            var4 = var3 - 2006552090 + -1690312243 - -1690312243;
        }
    }

    private static class_2561 id_5026(class_1657 var0) {
        int var1 = 571456025;
        var1 = Integer.rotateLeft(var1 * -1887214045, 3) ^ -1581544182;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -1462128060;
        if ((var2 ^ var1) != -1462128060) {
            int var10000 = (-1965684643 ^ var1) + 1703430962;
        }

        return var0.method_5477();
    }

    private static class_4588 TotemParticleModule(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = -822827096;
        var5 = Integer.rotateLeft(var5 * 1894146447, 12) ^ -1384983223;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 4);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ 955761450;
        if ((var6 ^ var5) != 955761450) {
            int var10000 = (-167549822 ^ var5) + 546706057;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static String[] hb65bulr0(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_1310(Cls_769 var0, String var1) {
        int var2 = -1622497614;
        var2 = Integer.rotateLeft(var2 * 1742715003, 5) ^ -2126703608;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1301520976;
        if ((var3 ^ var2) != -1301520976) {
            int var10000 = (757529346 ^ var2) - -1447071755;
        }

        return var0.id_0177(var1);
    }

    private static String[] id_5018(String var0) {
        int var5 = 201917430;
        var5 = Integer.rotateLeft(var5 * -1146495293, 16) ^ 981963460;
        int var6 = var5 ^ 1298395207;
        if ((var6 ^ var5) != 1298395207) {
            int var10000 = (1097528241 ^ var5) - -724003609;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private Cls_661 id_5020(class_1657 var1) {
        try {
            int var2 = 1375792971;
            var2 = Integer.rotateLeft(var2 * 1077315317, 16) ^ 596794681;
            var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 7);
            var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
            int var3 = var2 ^ -778175949;
            if ((var3 ^ var2) != -778175949) {
                int var10000 = (-2086857352 ^ var2) + -1667724881;
            }

            if ((612 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        return new Cls_661(
            id_5027(var1),
            id_5026(var1).getString(),
            id_5028(var1),
            var1.method_17681(),
            var1.method_17682(),
            id_1310(Moondlc.getInstance().getFriendManager(), var1.method_5477().getString())
        );
    }

    private static void id_5025() {
        int var0 = 844426929;
        var0 = Integer.rotateLeft(var0 * 177773181, 17) ^ -50339605;
        int var1 = var0 ^ 930586956;
        if ((var1 ^ var0) != 930586956) {
            int var10000 = (86200317 ^ var0) - 1646073622;
        }

        Cls_834.id_0022();
    }

    private static class_243 id_5028(class_1657 var0) {
        int var1 = 1792487975;
        var1 = Integer.rotateLeft(var1 * -571274769, 23) ^ 628342436;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 29);
        int var2 = var1 ^ 50324691;
        if ((var2 ^ var1) != 50324691) {
            int var10000 = (1747506932 ^ var1) - 2050070655;
        }

        return var0.method_19538();
    }

    private static String id_5029(String var0, int var1, int var2, int var3) {
        int var6 = Cls_587.id_5019(1324386945);
        var6 = var2 ^ var6;
        var6 = var3 ^ var6;
        int var7 = var6 ^ 293620319;
        if ((var7 ^ var6) != 293620319) {
            int var10000 = (Integer.rotateRight(1601224926 ^ var6, 14) - -1828390371) * 1601224927;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1169942132 ^ var2 ^ var5 * 1848261651 ^ id_5011, 18) ^ id_5012);
        }

        return new String(var4);
    }

    private static UUID id_5027(class_1657 var0) {
        int var1 = 634510080;
        var1 = Integer.rotateLeft(var1 * -1116334491, 12) ^ -1048348685;
        int var2 = var1 ^ -1485814481;
        if ((var2 ^ var1) != -1485814481) {
            int var10000 = (-2103337425 ^ var1) - -1250133252;
        }

        return var0.method_5667();
    }
}
