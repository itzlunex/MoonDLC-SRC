package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_746;

@ModuleInfo(name = "Vehicle Control", category = ModuleCategory.id_2773, desc = "Control your vehicle with increased speed and glide options")
public class VehicleControlModule extends ModuleBase {
    public final Cls_366 Cls_212 = new Cls_366(this, "Base Horizontal")
        .id_0154(Float.intBitsToFloat(-1526310883 ^ -1731554096))
        .id_0155(Float.intBitsToFloat(-965543105 - -2058159297))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-386773403) ^ -1682013222))
        .id_0157(Float.intBitsToFloat(-1075881606 - -2132846214));
    public final Cls_366 id_10625 = new Cls_366(this, "Base Vertical")
        .id_0154(Float.intBitsToFloat(-317911773 - -1354743722))
        .id_0155(Float.intBitsToFloat(-535961342 - -1628577534))
        .id_0156(Float.intBitsToFloat(-1086306954 - -2123138903))
        .id_0157(Float.intBitsToFloat(-1341982014 + -1901053839));
    public final Cls_214 Cls_535 = new Cls_214(this, "Sprint S".concat("peed")).id_0305(true);
    public final Cls_366 id_10626 = new Cls_366(this, "Sprint Horizontal", this::id_3616)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-1699362741 ^ -52681171, 13)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(874837592) ^ 1531913260))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-163800502) ^ 1872097442))
        .id_0157(Float.intBitsToFloat(-482973206 + 1567200790));
    public final Cls_366 id_5495 = new Cls_366(this, "Sprin".concat("t Vertical"), this::id_10627)
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1734775252) ^ 163206612))
        .id_0155(Float.intBitsToFloat(496264288 - -596351904))
        .id_0156(Float.intBitsToFloat(-1197672161 + -2060463186))
        .id_0157(2.0F);
    public final Cls_366 Cls_057 = new Cls_366(this, "Glide")
        .id_0154(Float.intBitsToFloat(-824327598 - 272902328))
        .id_0155(Float.intBitsToFloat(Integer.reverse(633074724) ^ 448152638))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-918798678 ^ 679197392, 11)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-46789378 ^ 1689039591, 16)));
    public final Cls_214 id_8733 = new Cls_214(this, "Mouse Co".concat("ntrol")).id_0305(false);
    public final Cls_214 id_10628 = new Cls_214(this, "SpeedModule Glide O".concat("n Sprint")).id_0305(false);
    public final Cls_214 Cls_372 = new Cls_214(this, "Rehook").id_0305(false);
    public final Cls_366 Cls_676 = new Cls_366(this, "Unhook After", this::id_10629)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(817359437) ^ -210244340))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(-70142223) ^ -806515745));
    public final Cls_366 id_5668 = new Cls_366(this, "Hook After", this::id_10630)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-493378879 ^ -494409023, 10)))
        .id_0156(1.0F)
        .id_0157(2.0F);
    private boolean id_10488 = false;
    private int id_7953 = -1;
    private boolean id_10631 = false;
    private int id_4000 = 0;
    private int id_10632 = 0;
    private final Cls_255<Cls_024> Cls_684 = this::id_10633;
    private static final int id_2310 = 281561645;
    private static final int id_10634 = 580829122;
    private static final int id_2729 = -7446947;
    private static final int id_10635 = 1486036433;
    private static final int yuq99lkyeo8 = 558031386;
    private static final int jj3iv46l6o4g = 1667309447;

    public VehicleControlModule() {
        Cls_508.id_8485().id_2266(new Cls_775<Cls_270>(1, this::id_9365));
    }



    @Override
    public void nt() {
        int var1 = 496828256;
        var1 = Integer.rotateLeft(var1 * 756453073, 12) ^ -213900950;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1767966203;
        if ((var2 ^ var1) != 1767966203) {
            int var10000 = (1962801819 ^ var1) + -227131240;
        }

        id_0847.id_0848(
            class_2561.method_30163(
                id_10636(
                    id_10637(
                        "æ¾™\ud900è¯·ä‘ã˜§\ue0e1åŠ™à½œï¤Šê¯ˆæ‘—í˜¬èƒ¤çŠ…â½Šé¤ˆä¯‚Ñˆ\uf67cêƒžáŠì½œë¥€æ¯¼â‘¾é˜´äƒ¢ãŠ‡\uef1aå¤ªà¯ì‘®",
                        id_0964(-1965850036 ^ -2135564909, 10),
                        Integer.rotateLeft(1495238556 ^ -756248058, 4),
                        id_10638(-838280670 ^ 1289713557, 25)
                    ),
                    " to go down, Jump Key to go up."
                )
            )
        );
        this.id_10488 = false;
        this.id_7953 = -1;
        this.id_4000 = 0;
        this.id_10632 = 0;
        this.id_10631 = false;
        super.nt();
    }

    @Override
    public void nc() {
        int var1 = 1957741385;
        var1 = Integer.rotateLeft(var1 * 1880715469, 5) ^ -1573329230;
        int var2 = var1 ^ 409928128;
        if ((var2 ^ var1) != 409928128) {
            int var10000 = (1826603657 ^ var1) - 1994293965;
        }

        this.id_7953 = -1;
        super.nc();
    }

    private static class_2561 id_10632(String var0) {
        int var1 = -1625877375;
        var1 = Integer.rotateLeft(var1 * 1159566087, 8) ^ 1025157524;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ 495660514;
        if ((var2 ^ var1) != 495660514) {
            int var10000 = (-2103690909 ^ var1) + 1990964515;
        }

        return class_2561.method_30163(var0);
    }

    private static CallSite id_10639(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 64861769;
            var15 = Integer.rotateLeft(var15 * -1027269539, 25) ^ 89738453;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1701039834;
            if ((var16 ^ var15) != 1701039834) {
                int var10000 = (1723758739 ^ var15) - -1914733147;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_2729 ^ var1.hashCode() ^ var5 + id_10635 + var8 * -541374259) + id_2729) ^ id_10635);
            }

            String[] var9 = id_10640(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private boolean id_3616() {
        int var1 = -260999915;
        var1 = Integer.rotateLeft(var1 * -1303902841, 24) ^ -861432615;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -1485891692;
        if ((var2 ^ var1) != -1485891692) {
            int var10000 = (1461609089 ^ var1) + -1702379499;
        }

        return !this.Cls_535.id_0179();
    }

    private boolean id_10627() {
        try {
            int var1 = 1875430240;
            var1 = Integer.rotateLeft(var1 * -1583367045, 27) ^ -169943296;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -570193912;
            if ((var2 ^ var1) != -570193912) {
                int var10000 = (-1312079000 ^ var1) - 197497180;
            }

            if ((665 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.Cls_535.id_0179();
        }
    }

    private void id_9365(Cls_270 var1) {
        int var5 = id_5565.HitBubblesModule(-165552205);
        var5 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 8);
        int var6 = var5 ^ 162697226;
        if ((var6 ^ var5) != 162697226) {
            int var10000 = (Integer.rotateLeft(-7123015 ^ var5, 18) + -147568990) * -7123015;
            var10000 = (int)(4405049868265253711L ^ var5 ^ 4501491976016353170L);
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (this.id_0007()) {
            class_310 var2 = class_310.method_1551();
            if (var2.field_1724 != null) {
                class_1297 var3 = var2.field_1724.method_5854();
                if (var3 != null || this.id_7953 >= 0) {
                    boolean var4 = var3 != null && (var3.method_24828() || var3.method_5799());
                    var1.id_1468(var1.id_5287() && var4);
                    if (var1.id_5287()) {
                        this.id_7953 = -1;
                    }
                }
            }
        }
    }

    private boolean id_10630() {
        int var1 = -926570902;
        var1 = Integer.rotateLeft(var1 * 1069021049, 20) ^ 287808560;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -136251047;
        if ((var2 ^ var1) != -136251047) {
            int var10000 = (1059413811 ^ var1) - -913398014;
        }

        return !this.Cls_372.id_0179();
    }

    private static String id_10636(String var0, String var1) {
        int var2 = 1247327320;
        var2 = Integer.rotateLeft(var2 * 1665332885, 17) ^ -1164968720;
        int var3 = var2 ^ 624506388;
        if ((var3 ^ var2) != 624506388) {
            int var10000 = (1868661324 ^ var2) - -1831151774;
        }

        return var0.concat(var1);
    }

    private boolean id_10629() {
        int var1 = id_5565.HitBubblesModule(213152677);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ -1069466483;
        if ((var2 ^ var1) != -1069466483) {
            int var10000 = Integer.rotateLeft(-856338648 ^ var1, 12) + -703449837;
        }

        return !this.Cls_372.id_0179();
    }

    private void id_10633(Cls_024 var1) {
        int var24 = 94032292;
        var24 = Integer.rotateLeft(var24 * 1955569313, 11) ^ 894716533;
        var24 = System.identityHashCode(this) ^ var24;
        var24 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var24;
        int var25 = var24 ^ 904858134;
        if ((var25 ^ var24) != 904858134) {
            int var10000 = (813030322 ^ var24) + 174467812;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_1297 var2 = mc.field_1724.method_5854();
            if (var2 == null) {
                this.id_10488 = false;
                this.Cls_381();
            } else {
                if (!this.id_10488) {
                    this.id_10488 = true;
                    id_0847.id_0848(class_2561.method_30163("Â§e[VehicleControl] Controlling vehicle: " + var2.method_5864().method_5897().getString()));
                }

                boolean var3 = mc.field_1690.field_1867.method_1434() && this.Cls_535.id_0179();
                double var4 = var3 ? this.id_10626.id_0175() : this.Cls_212.id_0175();
                double var6 = var3 ? this.id_5495.id_0175() : this.id_10625.id_0175();
                double var8 = mc.field_1724.field_6250 == 0.0F && mc.field_1724.field_6212 == 0.0F ? 0.0 : var4;
                if (this.id_8733.id_0179()) {
                    var2.method_36456(mc.field_1724.method_36454());
                }

                boolean var10 = mc.field_1690.field_1832.method_1434()
                    || Cls_119.id_0080(Integer.rotateLeft(1206210971 ^ 1206213427, 29))
                    || Cls_119.id_0080(1211983012 + -1211982667);
                double var11 = 0.0;
                if (mc.field_1690.field_1903.method_1434()) {
                    var11 = var6;
                } else if (var10) {
                    var11 = -var6;
                } else if (!var2.method_5799() && (!var3 || !this.id_10628.id_0179())) {
                    var11 = this.Cls_057.id_0175();
                }

                float var13 = mc.field_1724.field_3913.field_3905;
                float var14 = mc.field_1724.field_3913.field_3907;
                float var15 = this.id_8733.id_0179() ? mc.field_1724.method_36454() : var2.method_36454();
                if (var13 == 0.0F && var14 == 0.0F) {
                    var2.method_18800(0.0, var11, 0.0);
                } else {
                    if (var13 != 0.0F) {
                        if (var14 > 0.0F) {
                            var15 += var13 > 0.0F
                                ? Float.intBitsToFloat(Integer.reverse(1214220155) ^ 483785234)
                                : Float.intBitsToFloat(-1947830096 - 1236433072);
                        } else if (var14 < 0.0F) {
                            var15 += var13 > 0.0F
                                ? Float.intBitsToFloat(-1656878797 + -1527384371)
                                : Float.intBitsToFloat(Integer.reverse(1843881464) ^ -577574986);
                        }

                        var14 = 0.0F;
                        var13 = var13 > 0.0F ? 1.0F : Float.intBitsToFloat(1524941281 ^ -446381599);
                    }

                    double var16 = Math.sin(Math.toRadians(var15 + Float.intBitsToFloat(Integer.rotateLeft(-2108155652 ^ 1381505526, 22))));
                    double var18 = Math.cos(Math.toRadians(var15 + Float.intBitsToFloat(Integer.rotateLeft(-1854774773 ^ -1683856886, 30))));
                    double var20 = var13 * var8 * var18 + var14 * var8 * var16;
                    double var22 = var13 * var8 * var16 - var14 * var8 * var18;
                    var2.method_18800(var20, var11, var22);
                }

                this.Cls_381();
            }
        } else {
            this.id_10488 = false;
        }
    }

    private static int id_0964(int var0, int var1) {
        int var2 = id_5565.HitBubblesModule(88016433);
        var2 = var0 ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1034253017;
        if ((var3 ^ var2) != -1034253017) {
            int var10000 = (Integer.rotateRight(-949646570 ^ var2, 11) - 698971877) * -949646569;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private void Cls_381() {
        int var8 = -54683110;
        var8 = Integer.rotateLeft(var8 * -368593305, 26) ^ -1985992975;
        var8 = System.identityHashCode(this) ^ var8;
        int var9 = var8 ^ 311634175;
        if ((var9 ^ var8) != 311634175) {
            int var10000 = (-298929435 ^ var8) - 85949536;
        }

        if (!this.Cls_372.id_0179()) {
            this.id_4000 = 0;
            this.id_10632 = 0;
            this.id_7953 = -1;
            this.id_10631 = false;
        } else {
            class_310 var1 = class_310.method_1551();
            if (var1.field_1724 != null && var1.field_1687 != null) {
                class_1297 var2 = var1.field_1724.method_5854();
                if (var2 != null) {
                    this.id_4000++;
                    this.id_10632 = 0;
                    this.id_10631 = false;
                    if (this.id_4000 >= (int)this.Cls_676.id_0175()) {
                        this.id_7953 = var2.method_5628();
                        var1.field_1724.method_5848();
                        this.id_4000 = 0;
                    }
                } else if (this.id_7953 != -1) {
                    this.id_10632++;
                    this.id_4000 = 0;
                    if (this.id_10632 >= (int)this.id_5668.id_0175()) {
                        class_1297 var3 = var1.field_1687.method_8469(this.id_7953);
                        if (var3 != null && !var3.method_31481()) {
                            double var4 = var1.field_1724.method_5858(var3);
                            double var6 = id_10641(var1.field_1724);
                            if (var4 <= var6 * var6) {
                                if (!this.id_10631) {
                                    var1.field_1761.method_2905(var1.field_1724, var3, class_1268.field_5808);
                                    this.id_10631 = true;
                                } else {
                                    var1.field_1724.method_5873(var3, true);
                                    this.id_7953 = -1;
                                }
                            } else {
                                id_0847.id_0848(
                                    id_10642(
                                        "Â§c[VehicleContro"
                                            .concat("l] Rehook failed: V")
                                            .concat(
                                                id_7631(
                                                    "å£·\ueea1ë±©ç”Æ‚í€æ•¼ã£§ìº¥é±®åŽ˜\ue189ë‡ä”¯á¢´êºªç±µã˜ì†‰éœ‰",
                                                    Integer.rotateLeft(2141753135 ^ -150057758, 11),
                                                    -655603539 - 1413122192,
                                                    id_10286(-1768029210 ^ -618744530, 29)
                                                )
                                            )
                                    )
                                );
                                this.id_7953 = -1;
                            }
                        } else {
                            id_0847.id_0848(id_10632("Â§c[VehicleControl] Rehook failed: Vehicle is gone."));
                            this.id_7953 = -1;
                        }
                    }
                } else {
                    this.id_4000 = 0;
                    this.id_10632 = 0;
                    this.id_10631 = false;
                }
            }
        }
    }

    private static int id_10638(int var0, int var1) {
        int var2 = id_5565.HitBubblesModule(1715534000);
        var2 = var0 ^ var2;
        int var3 = var2 ^ 1205175544;
        if ((var3 ^ var2) != 1205175544) {
            int var10000 = Integer.rotateLeft(563444808 ^ var2, 7) + 360164339;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10637(String var0, int var1, int var2, int var3) {
        int var4 = id_5565.HitBubblesModule(955376805);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 13);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1762009130;
        if ((var5 ^ var4) != -1762009130) {
            int var10000 = (Integer.rotateRight(-1375192205 ^ var4, 8) + 391959080) * -1375192205;
        }

        return id_7631(var0, var1, var2, var3);
    }

    private static double id_10641(class_746 var0) {
        int var1 = -773062563;
        var1 = Integer.rotateLeft(var1 * -1121294403, 12) ^ 1779939591;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -13262563;
        if ((var2 ^ var1) != -13262563) {
            int var10000 = (786014528 ^ var1) - 1639828944;
        }

        return var0.method_55755();
    }

    private static int id_10286(int var0, int var1) {
        int var2 = 297988373;
        var2 = Integer.rotateLeft(var2 * -1473624797, 12) ^ -374145879;
        var2 = Integer.rotateRight(var0 ^ var2, 26);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 512298634;
        if ((var3 ^ var2) != 512298634) {
            int var10000 = (256638879 ^ var2) - 1664375527;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static class_2561 id_10642(String var0) {
        int var1 = -1674184638;
        var1 = Integer.rotateLeft(var1 * 445632571, 25) ^ -2130897515;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 22);
        int var2 = var1 ^ -455912735;
        if ((var2 ^ var1) != -455912735) {
            int var10000 = (2028382883 ^ var1) + -294623217;
        }

        return class_2561.method_30163(var0);
    }

    private static String id_6236(String var0, int var1, int var2, int var3) {
        int var4 = -214731575;
        var4 = Integer.rotateLeft(var4 * 683187915, 15) ^ -2025523876;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 11);
        int var5 = var4 ^ 450349685;
        if ((var5 ^ var4) != 450349685) {
            int var10000 = (-370884932 ^ var4) - -545624370;
        }

        return id_7631(var0, var1, var2, var3);
    }

    private static String[] id_10640(String var0) {
        int var1 = -130096787;
        var1 = Integer.rotateLeft(var1 * 2037599725, 27) ^ 603241393;
        int var2 = var1 ^ -685716091;
        if ((var2 ^ var1) != -685716091) {
            int var10000 = (790506728 ^ var1) - 1389902527;
        }

        return var0.split("\u0001\u001b", -1);
    }

    private static CallSite qavfrf9gj0z(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ yuq99lkyeo8 ^ var1.hashCode() ^ var5 + jj3iv46l6o4g + var8 * -1794171289) + yuq99lkyeo8)
                        ^ jj3iv46l6o4g
                );
            }

            String[] var9 = du5s206k70mdub(new String(var7));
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

    private static String[] du5s206k70mdub(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_7631(String var0, int var1, int var2, int var3) {
        int var6 = 157406211;
        var6 = Integer.rotateLeft(var6 * 199359421, 3) ^ -855616197;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 1505308060;
        if ((var7 ^ var6) != 1505308060) {
            int var10000 = (1356396959 ^ var6) - -1258338786;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1262396107 ^ var2 - var5) + id_10634, 16) ^ id_2310 + var5 * 1149153865);
        }

        return new String(var4);
    }
}
