package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_10142;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_7172;
import net.minecraft.class_746;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

@ModuleInfo(name = "FreeCam", category = ModuleCategory.Cls_213, desc = "Detaches the camera from your player")
public class FreeCamModule extends ModuleBase {
    private static FreeCamModule id_2099;
    public final Cls_366 id_2100 = new Cls_366(this, "Speed")
        .id_0154(Float.intBitsToFloat(56616904 ^ 1049832197))
        .id_0155(Float.intBitsToFloat(Integer.reverse(50584016) ^ 1262207168))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1211244549) ^ -491290848))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-1877140882) ^ 1224810899));
    public final Cls_366 id_2101 = new Cls_366(this, "Motion Y")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(257095283 ^ 1765480469, 13)))
        .id_0155(Float.intBitsToFloat(879537550 ^ 1959570830))
        .id_0156(Float.intBitsToFloat(1977404088 - 948960747))
        .id_0157(Float.intBitsToFloat(-954793862 + 2005047584));
    public final Cls_214 id_2102 = new Cls_214(this, "SpeedModule Chunk Cull").id_0305(false);
    public final Cls_575 id_2103 = new Cls_575(this, "Render P".concat("osition"));
    public final Cls_743 id_0642 = new Cls_743(this.id_2103, "Hitbox").id_1416();
    public final Cls_743 id_2104 = new Cls_743(this.id_2103, "Player");
    public final Cls_208 Cls_756 = new Cls_208(this, "Hitbox Fill", this::id_2105)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-104446143) ^ -1046649953),
                Float.intBitsToFloat(Integer.reverse(1109243776) ^ 1134934082),
                Float.intBitsToFloat(Integer.reverse(-1085950423) ^ -679763203),
                Float.intBitsToFloat(Integer.reverse(1362031391) ^ -1173916534)
            )
        );
    public final Cls_208 id_2106 = new Cls_208(this, "Hitbo".concat("x Outline"), this::id_2107)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-1270910430 - 1912042018),
                Float.intBitsToFloat(-77367306 ^ -1200261130),
                Float.intBitsToFloat(Integer.rotateLeft(653116094 ^ -957494575, 19)),
                Float.intBitsToFloat(Integer.rotateLeft(815584701 ^ 287528381, 1))
            )
        );
    private boolean id_2108;
    private boolean id_2109;
    private boolean id_2110;
    private float id_2111;
    private float id_1387;
    private float id_2112;
    private float id_2113;
    private double id_2114;
    private double Cls_288;
    private double Cls_820;
    private double id_2115;
    private double id_2116;
    private double id_2117;
    private float id_2118;
    private float id_2119;
    private final Cls_255<Cls_517> id_2120 = FreeCamModule::id_2121;
    private final Cls_255<Cls_451> id_2122 = this::id_2123;
    private final Cls_255<Cls_657> id_2124 = this::id_2125;
    private final Cls_255<Cls_024> id_2126 = this::id_2127;
    private static final int id_2128 = -160290377;
    private static final int id_2129 = 1038713110;
    private static final int id_2130 = -1102331929;
    private static final int id_2131 = -1508455974;
    private static final int w7bb8uhr = 691665494;
    private static final int rlhcagx4kb9 = -832131882;

    public FreeCamModule() {
        id_2099 = this;
    }



    @Override
    public void nt() {
        try {
            int var1 = -57864038;
            var1 = Integer.rotateLeft(var1 * 575315829, 3) ^ 64545219;
            int var2 = var1 ^ 1968815338;
            if ((var2 ^ var1) != 1968815338) {
                int var10000 = (-1982550928 ^ var1) - 663553513;
            }

            if ((786 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            this.id_2108 = id_2132(mc.field_1724);
            mc.field_1724.method_5875(true);
            this.id_2109 = (Boolean)mc.field_1690.method_42448().method_41753();
            Cls_601(mc.field_1690).method_41748(false);
            if (this.id_2102.id_0179()) {
                mc.field_1730 = false;
            }

            this.id_2111 = mc.field_1724.method_36454();
            this.id_1387 = mc.field_1724.method_36455();
            this.id_2112 = this.id_2111;
            this.id_2113 = this.id_1387;
            this.id_2114 = id_2133(mc.field_1724);
            this.Cls_288 = mc.field_1724.method_23320();
            this.Cls_820 = mc.field_1724.method_23321();
            this.id_2115 = this.id_2114;
            this.id_2116 = this.Cls_288;
            this.id_2117 = this.Cls_820;
            this.id_2110 = id_2134(mc.field_1724);
            this.id_2118 = mc.field_1724.method_36454();
            this.id_2119 = id_2135(mc.field_1724);
            mc.field_1724.method_18799(class_243.field_1353);
        } else {
            this.Cls_368(false);
        }
    }

    @Override
    public void nc() {
        try {
            int var1 = 899251372;
            var1 = Integer.rotateLeft(var1 * -659121855, 10) ^ -499215882;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1756051709;
            if ((var2 ^ var1) != 1756051709) {
                int var10000 = (1563575377 ^ var1) + 245535880;
            }

            if ((628 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null) {
            mc.field_1724.method_5875(this.id_2108);
            mc.field_1724.method_18799(class_243.field_1353);
        }

        id_2136(mc.field_1690).method_41748(this.id_2109);
        mc.field_1730 = true;
    }

    private double id_2137(double var1, double var3, float var5) {
        double var6 = 0.0;
        int var10 = 0;
        int var8 = 1581457430;
        var8 = Integer.rotateLeft(var8 * 1572753149, 8) ^ 492963161;
        var8 = Integer.rotateRight(System.identityHashCode(this) ^ var8, 20);
        int var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712) ^ 388066461 ^ 388066461;

        while (true) {
            var10 = Integer.reverse(var9) ^ var8 ^ -815564712;
            switch (var10 & 7) {
                case 0:
                    if (var10 == 797776072) {
                        int var72 = (Integer.rotateLeft(390905625 ^ var8, 5) + -693583038) * 390905625;
                        var72 = (int)(-3026963052561634481L ^ var8 ^ -2361993856096401875L);
                        var72 = (int)(-8986857843178245527L ^ var8 ^ 8484544654962109249L);
                        var9 = (int)(Integer.reverse(var8 ^ 174513080 ^ -815564712) ^ 1369687238872947129L ^ 1369687238872947129L);
                        var72 = (int)(-5047013476058811796L ^ var8 ^ 3640986011640454715L);
                        var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712);
                        var10 -= 2;
                        continue;
                    }

                    if (var10 == -646148400) {
                        int var71 = (Integer.rotateLeft(-661118248 ^ var8, 14) + 1053415267) * -661118247;

                        try {
                            var10 -= 2;
                            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712) ^ 839819229 ^ 839819229;
                        } catch (UnsupportedOperationException var15) {
                            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712) ^ 1658593674 ^ 1658593674;
                        }

                        var10 -= 3;
                        continue;
                    }

                    int var68 = (Integer.rotateLeft(1611525593 ^ var8, 15) + -1509069694) * 1611525593;
                    var68 = (int)(-6719577471813620913L ^ var8 ^ 8842962016801450159L);
                    break;
                case 1:
                    if (var10 == 1675151265) {
                        int var64 = (Integer.rotateRight(-478636673 ^ var8, 15) - -1879590500) * -478636673;
                        if (!Cls_834.id_0021()) {
                            var9 = Integer.reverse(var8 ^ -1691015014 ^ -815564712);
                            var64 = (Integer.rotateRight(-993396290 ^ var8, 11) - -657269443) * -993396289;
                            var9 = Integer.reverse(var8 ^ -11844724 ^ -815564712);
                        } else {
                            var64 = (int)(-1338604703172979609L ^ var8 ^ 6434084596075755273L);
                            var9 = (int)(Integer.reverse(var8 ^ 107747033 ^ -815564712) ^ 3216936722965510919L ^ 3216936722965510919L);
                            var64 = (int)(8315561504622177855L ^ var8 ^ 7147812281220942620L);
                            var9 = Integer.reverse(var8 ^ -1236454149 ^ -815564712) ^ -1754424904 ^ -1754424904;
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var10 == -1009570830) {
                        int var62 = Integer.rotateLeft(-1850520375 ^ var8, 5) + -1458312302;
                        var62 = (int)(5981311318392892239L ^ var8 ^ 4078153611043474386L);
                        var9 = Integer.reverse(Integer.reverse(Integer.reverse(var8 ^ 1675151265 ^ -815564712)));
                        var10++;
                        continue;
                    }
                    break;
                case 3:
                    if (var10 == -1236454149) {
                        int var61 = Integer.rotateLeft(-1382207732 ^ var8, 8) - 174477743;
                        var6 = var1 + (var3 - var1) * var5;

                        try {
                            var10 -= 4;
                            if ((8127994326227087257L ^ var8 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var9 = Integer.reverse(Integer.reverse(Integer.reverse(var8 ^ 538324247 ^ -815564712)));
                        } catch (UnsupportedOperationException var17) {
                            var9 = Integer.reverse(var8 ^ 538324247 ^ -815564712) + -838130994 - -838130994;
                        }

                        var10 += 3;
                        continue;
                    }

                    if (var10 == 284797251) {
                        int var59 = Integer.rotateLeft(-375273920 ^ var8, 16) + 1324654843;
                        var9 = Integer.reverse(var8 ^ -2086250275 ^ -815564712) + -1381081882 - -1381081882;
                        var59 = Integer.rotateLeft(-988195796 ^ var8, 11) - -496054129;

                        try {
                            if ((7264571472941837879L ^ var8 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var9 = Integer.reverse(Integer.reverse(Integer.reverse(var8 ^ 1675151265 ^ -815564712)));
                        } catch (IllegalArgumentException var16) {
                            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712) + -625632538 - -625632538;
                        }

                        var10 += 2;
                        continue;
                    }

                    int var57 = (Integer.rotateLeft(443018009 ^ var8, 6) + 921900866) * 443018009;
                    var57 = (int)(-2822273569888343217L ^ var8 ^ 8590760437668650107L);
                    break;
                case 4:
                    if (var10 == -11844724) {
                        int var55 = (Integer.rotateLeft(1311019793 ^ var8, 12) + 2060152394) * 1311019793;
                        var55 = (int)(-8316392402036921521L ^ var8 ^ -8707565731061385987L);
                        Cls_834.id_0022();
                        throw null;
                    }

                    if (var10 == 1315180724) {
                        int var54 = (Integer.rotateRight(-820301638 ^ var8, 12) + 413697473) * -820301637;

                        try {
                            var10--;
                            if ((-1860980647448623677L ^ var8 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712) + 2057333682 - 2057333682;
                        } catch (IllegalStateException var13) {
                            var9 = (int)(Integer.reverse(var8 ^ 1675151265 ^ -815564712) ^ -7236979932260716652L ^ -7236979932260716652L);
                        }

                        var10 += 5;
                        continue;
                    }

                    int var53 = (Integer.rotateLeft(1995765208 ^ var8, 17) + 1812423779) * 1995765209;
                    break;
                case 5:
                    if (var10 == 636481357) {
                        int var50 = (Integer.rotateLeft(552030320 ^ var8, 7) + 6315211) * 552030321;
                        var9 = Integer.reverse(var8 ^ -1807380305 ^ -815564712);
                        var50 = (Integer.rotateRight(1738321394 ^ var8, 15) + -1873367159) * 1738321395;
                        var9 = Integer.reverse(var8 ^ 774453902 ^ -815564712) + -366729143 - -366729143;
                        var50 = Integer.rotateRight(1972858542 ^ var8, 17) - 1102317133;
                        var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712) + 1613411501 - 1613411501;
                        var10 -= 4;
                        continue;
                    }
                    break;
                case 6:
                    if (var10 == 628408606) {
                        int var48 = (Integer.rotateRight(-1789918437 ^ var8, 5) + 420347776) * -1789918437;
                        var9 = Integer.reverse(var8 ^ -1193432264 ^ -815564712);
                        var48 = (Integer.rotateRight(936072146 ^ var8, 9) + -973290071) * 936072147;

                        try {
                            if ((-1448821764992385217L ^ var8 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712);
                        } catch (UnsupportedOperationException var14) {
                            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712);
                        }
                        continue;
                    }

                    if (var10 == 331434398) {
                        int var46 = Integer.rotateRight(-815714046 ^ var8, 12) + 555912825;
                        var9 = Integer.reverse(Integer.reverse(Integer.reverse(var8 ^ 1410400735 ^ -815564712)));
                        var46 = Integer.rotateRight(-1002109725 ^ var8, 11) + -927385928;

                        try {
                            if ((5146504285532515857L ^ var8 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712) ^ -1337233353 ^ -1337233353;
                        } catch (IllegalArgumentException var11) {
                            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712);
                        }

                        var10 += 2;
                        continue;
                    }
                    break;
                case 7:
                    if (var10 == -687594545) {
                        int var42 = (Integer.rotateLeft(-1844951403 ^ var8, 5) - -1285674170) * -1844951403;
                        var42 = (int)(5817217677622831951L ^ var8 ^ 3179685485383060644L);
                        var9 = Integer.reverse(var8 ^ 682933656 ^ -815564712);
                        var42 = (Integer.rotateLeft(-1724519595 ^ var8, 6) - -1847255418) * -1724519595;
                        var42 = (int)(6595316492954561359L ^ var8 ^ 8620033835246623455L);

                        try {
                            var10 -= 5;
                            if ((-764372140262977541L ^ var8 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712);
                        } catch (IllegalStateException var12) {
                            var9 = Integer.reverse(Integer.reverse(Integer.reverse(var8 ^ 1675151265 ^ -815564712)));
                        }

                        var10++;
                        continue;
                    }

                    if (var10 == 538324247) {
                        return var6;
                    }

                    if (var10 == 1347661943) {
                        int var10000 = (Integer.rotateRight(-2032649477 ^ var8, 3) + 1485620128) * -2032649477;
                        var9 = Integer.reverse(Integer.reverse(Integer.reverse(var8 ^ 4356712 ^ -815564712)));
                        var10000 = Integer.rotateRight(542606731 ^ var8, 7) + -285816048;
                        var9 = (int)(Integer.reverse(var8 ^ 1675151265 ^ -815564712) ^ 2631626612619460386L ^ 2631626612619460386L);
                        var10 += 3;
                        continue;
                    }
            }

            int var70 = (Integer.rotateRight(-492623014 ^ var8, 15) + 1981800225) * -492623013;
            var9 = Integer.reverse(var8 ^ 1675151265 ^ -815564712) + -1299983 - -1299983;
        }
    }

    public float id_2138() {
        int var1 = -1553184027;
        var1 = Integer.rotateLeft(var1 * -1541279643, 27) ^ 81419702;
        int var2 = var1 ^ -342858812;
        if ((var2 ^ var1) != -342858812) {
            int var10000 = (1224485153 ^ var1) - -900976479;
        }

        return (float)this.id_2137(this.id_2112, this.id_2111, mc.method_61966().method_60637(true));
    }

    public float id_2139() {
        int var1 = 402532472;
        var1 = Integer.rotateLeft(var1 * -1048849943, 12) ^ 1058574915;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1567636844;
        if ((var2 ^ var1) != -1567636844) {
            int var10000 = (-1250825492 ^ var1) + 1514091225;
        }

        return (float)id_2140(this, this.id_2113, this.id_1387, id_2141(mc).method_60637(true));
    }

    public float id_2142() {
        int var1 = Cls_245.id_2143(542335624);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ -1269334523;
        if ((var2 ^ var1) != -1269334523) {
            int var10000 = Integer.rotateLeft(-1811669875 ^ var1, 5) - -253946802;
            var10000 = (int)(6248378002675395407L ^ var1 ^ -7489342031857647428L);
        }

        return this.id_2119;
    }

    private static class_7172 Cls_601(class_315 var0) {
        int var1 = -403953152;
        var1 = Integer.rotateLeft(var1 * -736010279, 5) ^ 483961995;
        int var2 = var1 ^ 54637758;
        if ((var2 ^ var1) != 54637758) {
            int var10000 = (-458383682 ^ var1) - -1277593715;
        }

        return var0.method_42448();
    }

    private static boolean id_2134(class_746 var0) {
        int var1 = 1414556772;
        var1 = Integer.rotateLeft(var1 * -53936581, 18) ^ 553837488;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1459299960;
        if ((var2 ^ var1) != -1459299960) {
            int var10000 = (-44780052 ^ var1) - 695996243;
        }

        return var0.method_24828();
    }

    public class_243 id_2144() {
        int var1 = 91053857;
        var1 = Integer.rotateLeft(var1 * -767699809, 17) ^ -1628366065;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ 1333054217;
        if ((var2 ^ var1) != 1333054217) {
            int var10000 = (1243190312 ^ var1) - -1325772667;
        }

        return this.id_2145();
    }

    public float id_2146() {
        int var1 = -718795440;
        var1 = Integer.rotateLeft(var1 * -1147386401, 22) ^ -1749690777;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 154040874;
        if ((var2 ^ var1) != 154040874) {
            int var10000 = (-603555974 ^ var1) - 1591089461;
        }

        return this.id_2118;
    }

    public boolean id_2147() {
        int var1 = Cls_245.id_2143(292407356);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ -1400274431;
        if ((var2 ^ var1) != -1400274431) {
            int var10000 = (Integer.rotateLeft(-1109112259 ^ var1, 10) - 50502814) * -1109112259;
            var10000 = (int)(9175771980133362511L ^ var1 ^ 3850721829861282684L);
        }

        return mc.field_1724 != null;
    }

    public boolean id_2148() {
        return this.id_0007() && this.id_2103.id_0343() == this.id_2104;
    }

    private static String IModule(String var0, int var1, int var2, int var3) {
        int var6 = 1044133836;
        var6 = Integer.rotateLeft(var6 * -807219485, 24) ^ -1938828178;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateLeft(var1 ^ var6, 10);
        int var7 = var6 ^ 894009774;
        if ((var7 ^ var6) != 894009774) {
            int var10000 = (192263778 ^ var6) - -1203753715;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1371633211 ^ var2 ^ var5 * -629506809 ^ id_2128, 22) ^ id_2129);
        }

        return new String(var4);
    }

    private static boolean id_2132(class_746 var0) {
        int var1 = 286243134;
        var1 = Integer.rotateLeft(var1 * 1597707313, 15) ^ 153205195;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1590947273;
        if ((var2 ^ var1) != -1590947273) {
            int var10000 = (-1339839735 ^ var1) - 2076212601;
        }

        return var0.method_5740();
    }

    private static double id_2133(class_746 var0) {
        int var1 = -398498471;
        var1 = Integer.rotateLeft(var1 * -1253628935, 10) ^ -701005260;
        int var2 = var1 ^ -323516326;
        if ((var2 ^ var1) != -323516326) {
            int var10000 = (76082435 ^ var1) - 325060777;
        }

        return var0.method_23317();
    }

    private static float id_2135(class_746 var0) {
        int var1 = Cls_245.id_2143(-703386419);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 10481671;
        if ((var2 ^ var1) != 10481671) {
            int var10000 = Integer.rotateRight(-695411510 ^ var1, 13) + -9675855;
        }

        return var0.method_36455();
    }

    private static class_7172 id_2136(class_315 var0) {
        int var1 = 12904529;
        var1 = Integer.rotateLeft(var1 * 1852964597, 22) ^ 972713151;
        int var2 = var1 ^ 304661647;
        if ((var2 ^ var1) != 304661647) {
            int var10000 = (317467870 ^ var1) + 1351791525;
        }

        return var0.method_42448();
    }

    private static double id_2149(class_243 var0, class_243 var1) {
        int var2 = -1363690176;
        var2 = Integer.rotateLeft(var2 * 866449765, 13) ^ -815391055;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 7);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 19);
        int var3 = var2 ^ -1975435302;
        if ((var3 ^ var2) != -1975435302) {
            int var10000 = (620135066 ^ var2) + 817026655;
        }

        return var0.method_1025(var1);
    }

    private static String[] rgu7ozp397(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_2150(float var0) {
        int var1 = -1057206083;
        var1 = Integer.rotateLeft(var1 * -115332793, 13) ^ -1858839839;
        var1 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var1, 16);
        int var2 = var1 ^ 274879181;
        if ((var2 ^ var1) != 274879181) {
            int var10000 = (-794951056 ^ var1) + -1325549317;
        }

        return class_3532.method_15362(var0);
    }

    private static double id_2151(class_243 var0, class_243 var1) {
        int var2 = Cls_245.id_2143(-344972076);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1471752701;
        if ((var3 ^ var2) != 1471752701) {
            int var10000 = Integer.rotateLeft(-1127674583 ^ var2, 10) + -524929230;
            var10000 = (int)(9114057577877269327L ^ var2 ^ -4947060042206981850L);
        }

        return var0.method_1025(var1);
    }

    private static float id_2152(float var0) {
        int var1 = Cls_245.id_2143(-1555751872);
        int var2 = var1 ^ -1748955257;
        if ((var2 ^ var1) != -1748955257) {
            int var10000 = Integer.rotateRight(881071047 ^ var1, 9) - 1616643156;
        }

        return class_3532.method_15374(var0);
    }

    private static double id_2153(double var0) {
        int var2 = Cls_245.id_2143(1404571911);
        var2 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var2, 7);
        int var3 = var2 ^ 1267753305;
        if ((var3 ^ var2) != 1267753305) {
            int var10000 = (Integer.rotateRight(405303390 ^ var2, 6) - -247252323) * 405303391;
        }

        return Math.cos(var0);
    }

    private static class_240 id_2154(class_239 var0) {
        int var1 = Cls_245.id_2143(-288553759);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -526572267;
        if ((var2 ^ var1) != -526572267) {
            int var10000 = (Integer.rotateLeft(240132596 ^ var1, 4) - -1072579641) * 240132597;
        }

        return var0.method_17783();
    }

    private static double id_1572(double var0) {
        int var2 = 1561260024;
        var2 = Integer.rotateLeft(var2 * 1411500035, 10) ^ 851728702;
        int var3 = var2 ^ 777452712;
        if ((var3 ^ var2) != 777452712) {
            int var10000 = (1935151952 ^ var2) + -533799927;
        }

        return Math.toRadians(var0);
    }

    private static int id_2155(class_2338 var0) {
        int var1 = 1190254804;
        var1 = Integer.rotateLeft(var1 * 2077286339, 28) ^ 262918782;
        int var2 = var1 ^ 274704295;
        if ((var2 ^ var1) != 274704295) {
            int var10000 = (1454276467 ^ var1) - -1222589811;
        }

        return var0.method_10260();
    }

    private static int id_2156(class_2338 var0) {
        int var1 = -1946951053;
        var1 = Integer.rotateLeft(var1 * 611161541, 20) ^ 1617353582;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1836267752;
        if ((var2 ^ var1) != 1836267752) {
            int var10000 = (-427763045 ^ var1) + 1711642794;
        }

        return var0.method_10264();
    }

    private static float[] id_2157(class_243 var0, class_243 var1) {
        int var2 = -358902489;
        var2 = Integer.rotateLeft(var2 * 1159760263, 5) ^ 1108166407;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -605703662;
        if ((var3 ^ var2) != -605703662) {
            int var10000 = (830351157 ^ var2) + 1597799951;
        }

        return Cls_187.id_1224(var0, var1);
    }

    private static int id_2158(class_2338 var0) {
        int var1 = Cls_245.id_2143(592028269);
        int var2 = var1 ^ 2072823766;
        if ((var2 ^ var1) != 2072823766) {
            int var10000 = (Integer.rotateRight(1489331643 ^ var1, 14) + -1002114848) * 1489331643;
        }

        return var0.method_10264();
    }

    private static double id_2159(FreeCamModule var0, double var1, double var3, float var5) {
        int var6 = -1941197568;
        var6 = Integer.rotateLeft(var6 * 1792728045, 14) ^ -134959173;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 13);
        var6 = (int)Double.doubleToLongBits(var1) ^ var6;
        int var7 = var6 ^ 24251865;
        if ((var7 ^ var6) != 24251865) {
            int var10000 = (-1925603111 ^ var6) - -1452485413;
        }

        return var0.id_2137(var1, var3, var5);
    }

    private static class_9779 id_2141(class_310 var0) {
        int var1 = -2006591226;
        var1 = Integer.rotateLeft(var1 * -1268961033, 17) ^ 1832840101;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 979349575;
        if ((var2 ^ var1) != 979349575) {
            int var10000 = (-1304794815 ^ var1) - -1445194615;
        }

        return var0.method_61966();
    }

    private static double id_2160(FreeCamModule var0, double var1, double var3, float var5) {
        int var6 = 2104416555;
        var6 = Integer.rotateLeft(var6 * 1525597859, 12) ^ 1406080057;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var1) ^ var6, 27);
        int var7 = var6 ^ 1990872552;
        if ((var7 ^ var6) != 1990872552) {
            int var10000 = (197432515 ^ var6) + 1807255179;
        }

        return var0.id_2137(var1, var3, var5);
    }

    private static boolean id_2161(class_304 var0) {
        int var1 = 1265666412;
        var1 = Integer.rotateLeft(var1 * -508329561, 6) ^ 1545139791;
        int var2 = var1 ^ 355300490;
        if ((var2 ^ var1) != 355300490) {
            int var10000 = (1583218150 ^ var1) - -1345320795;
        }

        return var0.method_1434();
    }

    private static float Cls_012(Cls_366 var0) {
        int var1 = 309898395;
        var1 = Integer.rotateLeft(var1 * -1434922975, 15) ^ 1674819477;
        int var2 = var1 ^ 2085114386;
        if ((var2 ^ var1) != 2085114386) {
            int var10000 = (1848704649 ^ var1) + 479337609;
        }

        return var0.id_1840();
    }

    private static int id_2162(class_2338 var0) {
        int var1 = -740573860;
        var1 = Integer.rotateLeft(var1 * 1428921693, 20) ^ 263467130;
        int var2 = var1 ^ -2029427295;
        if ((var2 ^ var1) != -2029427295) {
            int var10000 = (1423104253 ^ var1) + -444299312;
        }

        return var0.method_10263();
    }

    private static String[] id_2163(String var0) {
        int var5 = 1663665950;
        var5 = Integer.rotateLeft(var5 * 452124847, 8) ^ -1327177439;
        int var6 = var5 ^ -1459926751;
        if ((var6 ^ var5) != -1459926751) {
            int var10000 = (-875377089 ^ var5) + -254768592;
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

    private static class_2338 id_2164(class_3965 var0) {
        int var1 = Cls_245.id_2143(351228240);
        int var2 = var1 ^ -2052104563;
        if ((var2 ^ var1) != -2052104563) {
            int var10000 = (Integer.rotateLeft(-1858072611 ^ var1, 5) - -1692431618) * -1858072611;
            var10000 = (int)(6049075233625008975L ^ var1 ^ -4706117462142678476L);
        }

        return var0.method_17777();
    }

    private static double id_2140(FreeCamModule var0, double var1, double var3, float var5) {
        int var6 = 1002491041;
        var6 = Integer.rotateLeft(var6 * -1894533615, 4) ^ 2141759537;
        var6 = (int)Double.doubleToLongBits(var1) ^ var6;
        var6 = (int)Double.doubleToLongBits(var3) ^ var6;
        int var7 = var6 ^ -1002751967;
        if ((var7 ^ var6) != -1002751967) {
            int var10000 = (-265088 ^ var6) - 498702695;
        }

        return var0.id_2137(var1, var3, var5);
    }

    private static double Cls_295(double var0, double var2, double var4) {
        int var6 = Cls_245.id_2143(95817463);
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var6, 7);
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var4) ^ var6, 13);
        int var7 = var6 ^ 696676504;
        if ((var7 ^ var6) != 696676504) {
            int var10000 = Integer.rotateRight(741375599 ^ var6, 8) - 1581051564;
        }

        return class_3532.method_15350(var0, var2, var4);
    }

    private static double id_2165(double var0, double var2, double var4) {
        int var6 = 2141861693;
        var6 = Integer.rotateLeft(var6 * -1392217685, 4) ^ 260914409;
        var6 = (int)Double.doubleToLongBits(var2) ^ var6;
        int var7 = var6 ^ 2069185108;
        if ((var7 ^ var6) != 2069185108) {
            int var10000 = (83850601 ^ var6) + 1548875968;
        }

        return class_3532.method_15350(var0, var2, var4);
    }

    private static boolean id_2166() {
        int var0 = 1488583148;
        var0 = Integer.rotateLeft(var0 * -442673569, 18) ^ 1603436698;
        int var1 = var0 ^ 1652181037;
        if ((var1 ^ var0) != 1652181037) {
            int var10000 = (985903553 ^ var0) - 425874721;
        }

        return Cls_834.id_0025();
    }

    private static class_9779 id_2167(class_310 var0) {
        int var1 = 367704862;
        var1 = Integer.rotateLeft(var1 * 785936293, 15) ^ 1315853496;
        int var2 = var1 ^ 1019123879;
        if ((var2 ^ var1) != 1019123879) {
            int var10000 = (693380025 ^ var1) + -1880997025;
        }

        return var0.method_61966();
    }

    private static class_240 id_2168(class_3965 var0) {
        int var1 = Cls_245.id_2143(321412894);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ -1340047816;
        if ((var2 ^ var1) != -1340047816) {
            int var10000 = Integer.rotateRight(-1559748314 ^ var1, 7) - -1034313003;
        }

        return var0.method_17783();
    }

    private static boolean id_2169(class_304 var0) {
        int var1 = Cls_245.id_2143(-1688413325);
        int var2 = var1 ^ -651016196;
        if ((var2 ^ var1) != -651016196) {
            int var10000 = Integer.rotateRight(1114545295 ^ var1, 11) - 264410252;
        }

        return var0.method_1434();
    }

    public boolean id_2170() {
        int var1 = 1744265147;
        var1 = Integer.rotateLeft(var1 * -1956086389, 18) ^ 1364062555;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1233547356;
        if ((var2 ^ var1) != -1233547356) {
            int var10000 = (-779169761 ^ var1) + -1038018362;
        }

        return this.id_2110;
    }

    private static CallSite qh68v8h5gnv(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ w7bb8uhr ^ var1.hashCode()) + var5 + rlhcagx4kb9 + var8 ^ w7bb8uhr, 24) + rlhcagx4kb9
                );
            }

            String[] var9 = rgu7ozp397(new String(var7));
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

    public static FreeCamModule id_1990() {
        int var0 = Cls_245.id_2143(952525448);
        int var1 = var0 ^ -822813362;
        if ((var1 ^ var0) != -822813362) {
            int var10000 = Integer.rotateRight(-164446266 ^ var0, 17) - -729622475;
        }

        return id_2099;
    }

    public double id_2171() {
        int var1 = 515993971;
        var1 = Integer.rotateLeft(var1 * -1848972251, 23) ^ -464815927;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1989199271;
        if ((var2 ^ var1) != -1989199271) {
            int var10000 = (-1750185174 ^ var1) - -1000483717;
        }

        return this.id_2137(this.id_2115, this.id_2114, id_2167(mc).method_60637(true));
    }

    public double Cls_323() {
        int var1 = 1910144887;
        var1 = Integer.rotateLeft(var1 * 112644981, 22) ^ 572724040;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 144708352;
        if ((var2 ^ var1) != 144708352) {
            int var10000 = (2038066295 ^ var1) + 554917477;
        }

        return id_2160(this, this.id_2117, this.Cls_820, mc.method_61966().method_60637(true));
    }

    public boolean id_0542() {
        int var3 = -817664921;
        var3 = Integer.rotateLeft(var3 * 960867965, 13) ^ -1144736437;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ -2109475953;
        if ((var4 ^ var3) != -2109475953) {
            int var10000 = (1291886568 ^ var3) - -1749904675;
        }

        if (mc.field_1724 == null) {
            return false;
        }

        class_243 var1 = Cls_187.id_2172(mc.field_1724);
        class_243 var2 = new class_243(this.id_2114, this.Cls_288, this.Cls_820);
        return var1.method_1025(var2) > 1.0;
    }

    public double id_2173() {
        int var1 = 1974035855;
        var1 = Integer.rotateLeft(var1 * -876600857, 20) ^ 1635119914;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -2046980305;
        if ((var2 ^ var1) != -2046980305) {
            int var10000 = (-262870368 ^ var1) - -924288057;
        }

        return id_2159(this, this.id_2116, this.Cls_288, mc.method_61966().method_60637(true));
    }

    private void id_2125(Cls_657 var1) {
        try {
            int var8 = -1150659722;
            var8 = Integer.rotateLeft(var8 * -1078042225, 24) ^ 1544005564;
            var8 = Integer.rotateLeft(System.identityHashCode(this) ^ var8, 8);
            int var9 = var8 ^ 1233383228;
            if ((var9 ^ var8) != 1233383228) {
                int var10000 = (-219562934 ^ var8) - -2094281670;
            }

            if ((973 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (mc.field_1724 != null && this.id_2103.id_0343() == this.id_0642) {
            class_238 var2 = mc.field_1724.method_5829();
            Cls_653.id_2174(false);
            RenderSystem.setShader(class_10142.field_53876);
            class_4587 var3 = var1.id_0335();
            var3.method_22903();
            Cls_653.Cls_510(var3);
            class_289 var4 = class_289.method_1348();
            Cls_349 var5 = this.Cls_756.id_0337();
            Cls_349 var6 = this.id_2106.id_0337();
            if (var5.id_0326() > 0.0F) {
                class_287 var7 = var4.method_60827(class_5596.field_27382, class_290.field_1576);
                id_1594.id_2175(var3, var7, var2, var5);
                Cls_653.id_2176(var7);
            }

            if (var6.id_0326() > 0.0F) {
                RenderSystem.lineWidth(2.0F);
                class_287 var11 = var4.method_60827(class_5596.field_29344, class_290.field_1576);
                id_1594.id_2177(var3, var11, var2, var6);
                Cls_653.id_2176(var11);
            }

            var3.method_22909();
            Cls_653.id_2178();
            RenderSystem.lineWidth(1.0F);
        }
    }

    private void id_2179(class_243 var1) {
        int var5 = 0;
        int var3 = -584871757;
        var3 = Integer.rotateLeft(var3 * 1746640773, 23) ^ 1380938548;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = (int)(Integer.reverse(var3 ^ 1068244997 ^ -355924106) ^ -679055240079863643L ^ -679055240079863643L);

        while (true) {
            var5 = Integer.reverse(var4) ^ var3 ^ -355924106;
            if (var5 == 559647976) {
                int var10000 = (Integer.rotateLeft(1875489560 ^ var3, 16) + -1916121309) * 1875489561;
                var4 = Integer.reverse(var3 ^ -942750032 ^ -355924106) + -767588838 - -767588838;
                var10000 = Integer.rotateRight(-1426630677 ^ var3, 8) + -1202633552;
                var10000 = (int)(2925383145062670489L ^ var3 ^ -1908964994031682333L);
                var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106);
                var5--;
            } else if (var5 != 1050902167) {
                switch (var5) {
                    case -1895929001:
                        int var60 = (Integer.rotateLeft(-759393192 ^ var3, 13) + -1993107997) * -759393191;

                        try {
                            if ((756309082539699467L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (int)(Integer.reverse(var3 ^ 1068244997 ^ -355924106) ^ -3401409333202594551L ^ -3401409333202594551L);
                        } catch (IllegalStateException var11) {
                            var4 = (int)(Integer.reverse(var3 ^ 1068244997 ^ -355924106) ^ 1408597955869034035L ^ 1408597955869034035L);
                        }

                        var5 += 2;
                        break;
                    case -1664295212:
                        int var59 = (Integer.rotateRight(-1495257390 ^ var3, 7) + 964905641) * -1495257389;

                        try {
                            var5 -= 3;
                            if ((2939410042728323647L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106) ^ 1903170418 ^ 1903170418;
                        } catch (IllegalArgumentException var9) {
                            var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106) + 364624491 - 364624491;
                        }

                        var5--;
                        break;
                    case -561221121:
                        int var57 = Integer.rotateLeft(1192605321 ^ var3, 11) + -1610696238;
                        var57 = (int)(-8816050583513011377L ^ var3 ^ -3740095342071732577L);
                        float[] var2 = id_2157(Cls_187.id_2172(mc.field_1724), var1);
                        this.id_2118 = var2[0];
                        this.id_2119 = var2[1];
                        return;
                    case -418733326:
                        int var54 = (Integer.rotateRight(-1125290113 ^ var3, 10) - -451010660) * -1125290113;
                        var4 = (int)(Integer.reverse(var3 ^ -2054904996 ^ -355924106) ^ 7359296037248486404L ^ 7359296037248486404L);
                        var54 = Integer.rotateLeft(1846204429 ^ var3, 16) - 1471006926;
                        var54 = (int)(-6000916554272412849L ^ var3 ^ 1229626846731629729L);

                        try {
                            var5 -= 5;
                            if ((-2709605421977730043L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106);
                        } catch (NoSuchElementException var6) {
                            var4 = (int)(Integer.reverse(var3 ^ 1068244997 ^ -355924106) ^ -2982876542366807408L ^ -2982876542366807408L);
                        }
                        break;
                    case -333195104:
                        int var53 = (Integer.rotateRight(1627504255 ^ var3, 15) - -1013731172) * 1627504255;

                        try {
                            var5++;
                            if ((6439575223578741155L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106) + 1781685136 - 1781685136;
                        } catch (ArithmeticException var7) {
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1068244997 ^ -355924106)));
                        }

                        var5 -= 5;
                        break;
                    case -227623230:
                        int var51 = (Integer.rotateRight(-914708321 ^ var3, 12) - 1782057596) * -914708321;
                        var51 = (int)(-9120495751091656960L ^ var3 ^ 553773163979648779L);
                        var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106);
                        break;
                    case 208634265:
                        int var49 = (Integer.rotateLeft(1958884337 ^ var3, 17) + 669116778) * 1958884337;
                        var49 = (int)(-5300563261247919281L ^ var3 ^ -4113894111143476944L);
                        throw null;
                    case 616240544:
                        int var45 = Integer.rotateRight(-1335468854 ^ var3, 9) + 1623382961;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1220672527 ^ -355924106)));
                        var45 = (Integer.rotateRight(-642062145 ^ var3, 14) - 1644154460) * -642062145;
                        var45 = (int)(-8004292632251602002L ^ var3 ^ -1588596354937353209L);
                        var4 = Integer.reverse(var3 ^ 869940655 ^ -355924106) + 1699186613 - 1699186613;
                        var45 = (int)(-1346787616151862805L ^ var3 ^ -9013917215070587057L);
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1068244997 ^ -355924106)));
                        break;
                    case 681752813:
                        int var43 = Integer.rotateLeft(421910020 ^ var3, 6) - 267553207;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -102329689 ^ -355924106)));
                        var43 = (Integer.rotateRight(-1430088613 ^ var3, 8) + -1309829568) * -1430088613;

                        try {
                            if ((-2014873593456578483L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106) ^ 1964262629 ^ 1964262629;
                        } catch (ArithmeticException var10) {
                            var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106);
                        }
                        break;
                    case 1068244997:
                        int var41 = Integer.rotateLeft(-777325372 ^ var3, 13) - 1745961719;
                        if (!id_2166()) {
                            try {
                                var5 -= 3;
                                var4 = Integer.reverse(var3 ^ -561221121 ^ -355924106) + 1964401516 - 1964401516;
                            } catch (IllegalArgumentException var12) {
                                var4 = (int)(Integer.reverse(var3 ^ -561221121 ^ -355924106) ^ 1362699034027783360L ^ 1362699034027783360L);
                            }
                        } else {
                            var41 = (int)(4603679197384200704L ^ var3 ^ -1811103104860958186L);
                            var4 = Integer.reverse(var3 ^ 208634265 ^ -355924106) + 322742870 - 322742870;
                            var5--;
                        }
                        break;
                    case 1507137440:
                        int var38 = Integer.rotateLeft(-334510004 ^ var3, 16) - -1706631057;
                        var4 = Integer.reverse(var3 ^ -1564501449 ^ -355924106) ^ -226814205 ^ -226814205;
                        var38 = Integer.rotateLeft(-1879094676 ^ var3, 4) - 1950851663;
                        var4 = (int)(Integer.reverse(var3 ^ 334212433 ^ -355924106) ^ 4751751683045500109L ^ 4751751683045500109L);
                        var38 = (Integer.rotateLeft(1589927248 ^ var3, 14) + 2116348907) * 1589927249;
                        var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106);
                        break;
                    case 1971262280:
                        int var37 = Integer.rotateLeft(457160292 ^ var3, 6) - 1360311639;

                        try {
                            var5 -= 3;
                            if ((9200449123395376675L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106);
                        } catch (NoSuchElementException var8) {
                            var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106);
                        }

                        var5 += 5;
                        break;
                    default:
                        int var35 = (Integer.rotateLeft(-552157227 ^ var3, 14) - 136239622) * -552157227;
                        var35 = (int)(2135851812078807887L ^ var3 ^ -2404778052556319079L);
                        var4 = (int)(Integer.reverse(var3 ^ 1068244997 ^ -355924106) ^ 5819368243829137620L ^ 5819368243829137620L);
                }
            } else {
                int var61 = (Integer.rotateLeft(488356977 ^ var3, 6) + -1967558422) * 488356977;
                var61 = (int)(-2330311213892441265L ^ var3 ^ -2744799824422890877L);
                var4 = Integer.reverse(var3 ^ -462603489 ^ -355924106);
                var61 = Integer.rotateRight(396223394 ^ var3, 5) + -528732199;
                var4 = Integer.reverse(var3 ^ 1068244997 ^ -355924106);
                var5 += 4;
            }
        }
    }

    private void id_2127(Cls_024 var1) {
        int var4 = 0;
        int var2 = -1717419809;
        var2 = Integer.rotateLeft(var2 * -529043983, 27) ^ 1287831185;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 - -859707980 ^ 147250497 ^ 147250497;

        while (true) {
            var4 = var2 - var3;
            switch (var4 & 31) {
                case 0:
                    if (var4 == 1845592160) {
                        int var157 = Integer.rotateRight(-83775486 ^ var2, 18) + 1771171705;
                        var3 = var2 - 1060475268 + 1542457258 - 1542457258;
                        var157 = (Integer.rotateRight(-438980353 ^ var2, 15) - -650244580) * -438980353;
                        var3 = (int)(var2 - -859707980 ^ 5639835607162228399L ^ 5639835607162228399L);
                        var4 += 3;
                        continue;
                    }

                    if (var4 == -283068448) {
                        int var156 = Integer.rotateLeft(620069164 ^ var2, 7) - 2115519375;

                        try {
                            var4 -= 4;
                            if ((-2627007315764596731L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = var2 - -859707980 + 664313255 - 664313255;
                        } catch (UnsupportedOperationException var7) {
                            var3 = (int)(var2 - -859707980 ^ -7795660733787353471L ^ -7795660733787353471L);
                        }

                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -50086016) {
                        int var153 = (Integer.rotateLeft(-1382473547 ^ var2, 8) - 166237478) * -1382473547;
                        var153 = (int)(8010653077643520847L ^ var2 ^ -2278677262989954170L);
                        if (mc.field_1724.method_24828() == this.id_2110) {
                            var3 = Integer.reverse(Integer.reverse(var2 - -2117693901));
                            var153 = (Integer.rotateLeft(-1498421960 ^ var2, 7) + 866803971) * -1498421959;
                            var4 += 3;
                        } else {
                            try {
                                var4++;
                                if ((154318972388086109L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = var2 - 93140137 ^ 1602733390 ^ 1602733390;
                            } catch (IllegalStateException var10) {
                                var3 = var2 - 93140137 + -993486112 - -993486112;
                            }
                        }
                        continue;
                    }
                    break;
                case 1:
                    if (var4 == 1209776129) {
                        int var150 = Integer.rotateRight(-1572714866 ^ var2, 7) - -1436276115;
                        mc.field_1724.method_5875(true);
                        if (mc.field_1724.method_18798().method_1027() < Double.longBitsToDouble(7802485331373899141L ^ 5987427248600061049L)) {
                            var3 = var2 - 1626320236 + -1327669744 - -1327669744;
                        } else {
                            var150 = (int)(2526952752980442228L ^ var2 ^ -1641800093347615758L);
                            var3 = (int)(var2 - -50086016 ^ 5049612097224433034L ^ 5049612097224433034L);
                            var4 -= 2;
                        }
                        continue;
                    }

                    if (var4 == -1010199807) {
                        int var147 = (Integer.rotateRight(-1009492833 ^ var2, 11) - -1156262276) * -1009492833;
                        if (mc.field_1724.method_6047().method_31574(class_1802.field_8634)) {
                            try {
                                var4 -= 5;
                                var3 = Integer.reverse(Integer.reverse(var2 - 1906600531));
                            } catch (UnsupportedOperationException var13) {
                                var3 = var2 - 1906600531;
                            }

                            var4 += 5;
                        } else {
                            var147 = (int)(-2515694372248876647L ^ var2 ^ 1722884022529693693L);
                            var3 = Integer.reverse(Integer.reverse(var2 - -1148999768));
                            var147 = (int)(-1577607264360846197L ^ var2 ^ -8040431839158961689L);
                            var3 = Integer.reverse(Integer.reverse(var2 - -1073076248));
                            var4 -= 2;
                        }
                        continue;
                    }

                    int var146 = (Integer.rotateRight(-1224421198 ^ var2, 9) + 770893001) * -1224421197;
                    break;
                case 4:
                    if (var4 == -732846300) {
                        int var143 = (Integer.rotateRight(1341377238 ^ var2, 12) - -1293734107) * 1341377239;
                        var143 = (int)(8090845387691794699L ^ var2 ^ 1690661063964577089L);
                        var3 = Integer.reverse(Integer.reverse(var2 - -1783390214));
                        var143 = (int)(3829626889100648237L ^ var2 ^ -2320520448896546918L);
                        var3 = var2 - -859707980;
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -1546775164) {
                        int var140 = Integer.rotateRight(-441576574 ^ var2, 15) + -730727431;
                        this.id_2179(mc.field_1765.method_17784());
                        var3 = var2 - 633139832 + -780747963 - -780747963;
                        var140 = Integer.rotateLeft(-547936727 ^ var2, 14) + 267075122;
                        var140 = (int)(2154277616915639119L ^ var2 ^ -1344180340310567398L);
                        var3 = var2 - 2059655293;
                        var4 += 2;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == -886090267) {
                        int var137 = (Integer.rotateRight(-591922049 ^ var2, 14) - -1096469860) * -591922049;
                        var3 = (int)(var2 - 1185124438 ^ -7532420397069306268L ^ -7532420397069306268L);
                        var137 = (Integer.rotateLeft(-479870116 ^ var2, 15) - -1917827233) * -479870115;
                        var3 = var2 - 1725755048 ^ -1363648643 ^ -1363648643;
                        var137 = Integer.rotateRight(1741289390 ^ var2, 15) - -1781359283;
                        var3 = var2 - -859707980 ^ 1573084252 ^ 1573084252;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == 532297190) {
                        int var136 = Integer.rotateRight(-1230687134 ^ var2, 9) + 576648985;
                        if (mc.field_1690.field_1904.method_1434()) {
                            try {
                                var4 -= 2;
                                var3 = (int)(var2 - -1010199807 ^ 9115381097524971214L ^ 9115381097524971214L);
                            } catch (NoSuchElementException var14) {
                                var3 = var2 - -1010199807 ^ 1647022022 ^ 1647022022;
                            }

                            var4 += 3;
                        } else {
                            var3 = var2 - 1209776129;
                            var4 += 4;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == -1507751385) {
                        int var132 = Integer.rotateLeft(-1379071391 ^ var2, 8) + 271704314;
                        var132 = (int)(8034320975964465999L ^ var2 ^ -5347880409042947282L);
                        var3 = var2 - -1168360486;
                        var132 = Integer.rotateRight(338174478 ^ var2, 5) - 1966718701;
                        var132 = (int)(-7353449070331280296L ^ var2 ^ 7457694108481920567L);
                        var3 = var2 - -859707980 + -960902264 - -960902264;
                        continue;
                    }

                    if (var4 == -1327691417) {
                        int var131 = (Integer.rotateLeft(842751156 ^ var2, 9) - 428726535) * 842751157;
                        return;
                    }

                    int var130 = Integer.rotateRight(-1071650457 ^ var2, 11) - 1211818676;
                    break;
                case 8:
                    if (var4 == -1073076248) {
                        int var129 = Integer.rotateLeft(-1251836928 ^ var2, 9) + -78994629;
                        if (!mc.field_1724.method_6079().method_31574(class_1802.field_8634)) {
                            try {
                                var4 -= 2;
                                if ((3291708041891769079L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = (int)(var2 - 1209776129 ^ -7489160220726629881L ^ -7489160220726629881L);
                            } catch (IllegalArgumentException var12) {
                                var3 = var2 - 1209776129;
                            }
                        } else {
                            try {
                                var4--;
                                var3 = var2 - 1906600531;
                            } catch (NoSuchElementException var11) {
                                var3 = var2 - 1906600531;
                            }

                            var4--;
                        }
                        continue;
                    }
                    break;
                case 9:
                    if (var4 == 93140137) {
                        int var127 = Integer.rotateLeft(537822060 ^ var2, 7) - -434140849;
                        this.id_2110 = mc.field_1724.method_24828();
                        var3 = var2 - 1807089117 ^ 510360956 ^ 510360956;
                        var127 = Integer.rotateRight(1174683946 ^ var2, 11) + 2128708433;
                        var3 = Integer.reverse(Integer.reverse(var2 - -2117693901));
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 10:
                    if (var4 == 1463949642) {
                        int var123 = Integer.rotateRight(-451930489 ^ var2, 15) - -1051698796;
                        var3 = var2 - 668423023 + -1686423595 - -1686423595;
                        var123 = (Integer.rotateRight(1117411038 ^ var2, 11) - 353248285) * 1117411039;
                        var3 = (int)(var2 - -859707980 ^ 1808656046334455029L ^ 1808656046334455029L);
                        var123 = Integer.rotateLeft(-1984510259 ^ var2, 4) - -1317031410;
                        var123 = (int)(5405560833421142863L ^ var2 ^ 3211210682774666201L);
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 12:
                    if (var4 == 1626320236) {
                        int var120 = (Integer.rotateRight(382929651 ^ var2, 5) + -940838232) * 382929651;
                        mc.field_1724.method_18799(class_243.field_1353);
                        var120 = (int)(-3375364258607329417L ^ var2 ^ 7304549294747946881L);
                        var3 = var2 - -1614228371 ^ -606333153 ^ -606333153;
                        var120 = (int)(1820774580248649981L ^ var2 ^ -7144359222503956648L);
                        var3 = (int)(var2 - -50086016 ^ 195644043201176526L ^ 195644043201176526L);
                        var4 += 5;
                        continue;
                    }
                    break;
                case 15:
                    if (var4 == 403432111) {
                        int var119 = (Integer.rotateRight(507892786 ^ var2, 6) + -1361948343) * 507892787;
                        this.id_2118 = this.id_2111;
                        this.id_2119 = this.id_1387;
                        return;
                    }
                    break;
                case 18:
                    if (var4 == -92070510) {
                        int var115 = Integer.rotateRight(853862095 ^ var2, 9) - 773165644;
                        var3 = var2 - 1695694979 ^ -100363190 ^ -100363190;
                        var115 = (Integer.rotateRight(-2132751877 ^ var2, 3) + -1617554272) * -2132751877;
                        var3 = var2 - -616918810 ^ 1510680287 ^ 1510680287;
                        var115 = (Integer.rotateLeft(428692829 ^ var2, 6) - 477820286) * 428692829;
                        var115 = (int)(-2648121665466864817L ^ var2 ^ 842317278777711534L);
                        var3 = var2 - -859707980 ^ 2101968070 ^ 2101968070;
                        var4++;
                        continue;
                    }

                    if (var4 == -707051918) {
                        int var113 = (Integer.rotateRight(-1039788522 ^ var2, 11) - -2095428635) * -1039788521;
                        if (mc.field_1765.method_17783() == class_240.field_1333) {
                            try {
                                var4 -= 2;
                                if ((2078768334559193831L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = var2 - 501139546 + -1272712727 - -1272712727;
                            } catch (IllegalStateException var9) {
                                var3 = var2 - 501139546 + 2102542113 - 2102542113;
                            }

                            var4 += 4;
                        } else {
                            var113 = (int)(-2263609067825230618L ^ var2 ^ -1556187825741075203L);
                            var3 = var2 - -1546775164 ^ 1778462632 ^ 1778462632;
                            var4 -= 2;
                        }
                        continue;
                    }

                    int var112 = (Integer.rotateRight(-1484183853 ^ var2, 7) + 1308185288) * -1484183853;
                    break;
                case 19:
                    if (var4 == 1906600531) {
                        int var111 = Integer.rotateRight(1147236971 ^ var2, 11) + 1277852208;
                        this.Cls_368(false);
                        return;
                    }

                    if (var4 == -2117693901) {
                        int var110 = (Integer.rotateRight(-1502786853 ^ var2, 7) + 731492288) * -1502786853;
                        this.id_2112 = this.id_2111;
                        this.id_2113 = this.id_1387;
                        this.id_2111 = mc.field_1724.method_36454();
                        this.id_1387 = mc.field_1724.method_36455();
                        this.id_2115 = this.id_2114;
                        this.id_2116 = this.Cls_288;
                        this.id_2117 = this.Cls_820;
                        this.id_2180();
                        if (!this.id_0542()) {
                            try {
                                var3 = var2 - 403432111 + 2130589076 - 2130589076;
                            } catch (ArithmeticException var20) {
                                var3 = var2 - 403432111 + 910330727 - 910330727;
                            }

                            var4++;
                        } else {
                            try {
                                var4 -= 3;
                                var3 = var2 - 336823317;
                            } catch (NoSuchElementException var19) {
                                var3 = var2 - 336823317;
                            }

                            var4 += 3;
                        }
                        continue;
                    }

                    int var109 = (Integer.rotateRight(980395922 ^ var2, 10) + 400746985) * 980395923;
                    break;
                case 20:
                    if (var4 == 954423284) {
                        int var106 = Integer.rotateRight(1584412335 ^ var2, 14) - 1945386604;
                        var3 = Integer.reverse(Integer.reverse(var2 - 140162163));
                        var106 = Integer.rotateRight(-1038467893 ^ var2, 11) + -2054489136;
                        var3 = var2 - -414057141 + 1734986270 - 1734986270;
                        var106 = (Integer.rotateLeft(-1814527204 ^ var2, 5) - -342524001) * -1814527203;
                        var3 = Integer.reverse(Integer.reverse(var2 - -859707980));
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -859707980) {
                        int var103 = (Integer.rotateLeft(-534664847 ^ var2, 15) + 678503402) * -534664847;
                        var103 = (int)(2491343042533190479L ^ var2 ^ -871302379436644105L);
                        if (Cls_834.id_0021()) {
                            var3 = var2 - 1077477311 ^ 1511890793 ^ 1511890793;
                            var103 = (Integer.rotateRight(-1816393614 ^ var2, 5) + -400382711) * -1816393613;
                            var4 -= 3;
                        } else {
                            try {
                                var3 = var2 - 2061414073 ^ 536074061 ^ 536074061;
                            } catch (IllegalArgumentException var16) {
                                var3 = var2 - 2061414073;
                            }

                            var4 += 5;
                        }
                        continue;
                    }
                    break;
                case 21:
                    if (var4 == 336823317) {
                        int var100 = (Integer.rotateLeft(-1273842852 ^ var2, 9) - -761178273) * -1273842851;
                        if (mc.field_1765 != null) {
                            var100 = (int)(7619313890585475523L ^ var2 ^ -8770059180877709653L);
                            var3 = var2 - -727445156 + 1985565423 - 1985565423;
                            var100 = (int)(-3072416879621389248L ^ var2 ^ -2940714000542464152L);
                            var3 = Integer.reverse(Integer.reverse(var2 - -707051918));
                            var4++;
                        } else {
                            try {
                                var4 -= 5;
                                if ((-3401264644669391521L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = (int)(var2 - 501139546 ^ -9155582131677828927L ^ -9155582131677828927L);
                            } catch (NoSuchElementException var15) {
                                var3 = Integer.reverse(Integer.reverse(var2 - 501139546));
                            }

                            var4++;
                        }
                        continue;
                    }
                    break;
                case 22:
                    if (var4 == 386072118) {
                        int var98 = Integer.rotateLeft(-72092055 ^ var2, 18) + 2133358066;
                        var98 = (int)(4107661453607365455L ^ var2 ^ 5609377484349497299L);
                        return;
                    }

                    if (var4 == 231278038) {
                        int var96 = (Integer.rotateLeft(-2003715556 ^ var2, 4) - -1912395617) * -2003715555;
                        var96 = (int)(1838931452145699009L ^ var2 ^ -7375899671679099173L);
                        var3 = var2 - -859707980 ^ 1113210270 ^ 1113210270;
                        continue;
                    }
                    break;
                case 23:
                    if (var4 == 1161762871) {
                        int var93 = (Integer.rotateRight(-2142398405 ^ var2, 3) + -1916596640) * -2142398405;
                        var3 = var2 - -1298873638 + -647393490 - -647393490;
                        var93 = (Integer.rotateRight(893749106 ^ var2, 9) + 2009662985) * 893749107;
                        var3 = (int)(var2 - -859707980 ^ 5150739202284966377L ^ 5150739202284966377L);
                        var93 = Integer.rotateLeft(-1147247544 ^ var2, 10) + -1131691021;
                        var4++;
                        continue;
                    }
                    break;
                case 24:
                    if (var4 == 867262456) {
                        int var92 = (Integer.rotateLeft(-1284844780 ^ var2, 9) - -1102238041) * -1284844779;
                        Cls_834.id_0022();
                        throw null;
                    }
                    break;
                case 25:
                    if (var4 == 2061414073) {
                        int var91 = (Integer.rotateRight(-1799811845 ^ var2, 5) + 113652128) * -1799811845;
                        Cls_834.id_0022();
                        throw null;
                    }
                    break;
                case 26:
                    if (var4 == 501139546) {
                        int var90 = (Integer.rotateRight(648100851 ^ var2, 7) + -1310465624) * 648100851;
                        this.id_2118 = this.id_2111;
                        this.id_2119 = this.id_1387;

                        try {
                            var4 += 2;
                            if ((-8208116531139390127L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = var2 - 2059655293 ^ 375208455 ^ 375208455;
                        } catch (ArithmeticException var8) {
                            var3 = Integer.reverse(Integer.reverse(var2 - 2059655293));
                        }

                        var4 -= 4;
                        continue;
                    }
                    break;
                case 28:
                    if (var4 == 1875849948) {
                        int var89 = (Integer.rotateRight(-2128718305 ^ var2, 3) - -1492513540) * -2128718305;

                        try {
                            if ((3749414869144104731L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - -859707980));
                        } catch (IllegalStateException var6) {
                            var3 = var2 - -859707980 ^ 1291537676 ^ 1291537676;
                        }
                        continue;
                    }
                    break;
                case 29:
                    if (var4 == 2059655293) {
                        int var87 = (Integer.rotateLeft(1920459197 ^ var2, 17) - -522062562) * 1920459197;
                        var87 = (int)(-5709069540779562161L ^ var2 ^ 7093313561568005211L);
                        return;
                    }

                    if (var4 == 1955624989) {
                        int var85 = (Integer.rotateLeft(496887600 ^ var2, 6) + -1703109109) * 496887601;
                        var3 = var2 - 123219523;
                        var85 = Integer.rotateRight(1980810058 ^ var2, 17) + 1348814129;
                        var3 = (int)(var2 - -859707980 ^ -5874816134818453538L ^ -5874816134818453538L);
                        var4 += 5;
                        continue;
                    }

                    int var84 = (Integer.rotateRight(-770414630 ^ var2, 13) + 1960194721) * -770414629;
                    break;
                case 30:
                    if (var4 == 689480734) {
                        int var79 = Integer.rotateLeft(1798479652 ^ var2, 16) - -8461161;
                        var3 = var2 - 986632259 ^ -979154817 ^ -979154817;
                        var79 = Integer.rotateLeft(257687397 ^ var2, 4) - -528380810;
                        var79 = (int)(-3609264187293504689L ^ var2 ^ 6899658777591035395L);
                        var79 = (int)(-6400850198216663707L ^ var2 ^ -4314420754408217722L);
                        var3 = (int)(var2 - -1214260428 ^ 8584512883339823891L ^ 8584512883339823891L);
                        var79 = (int)(1150703278386451790L ^ var2 ^ -4584347177975041503L);
                        var3 = (int)(var2 - -859707980 ^ -923665549734231678L ^ -923665549734231678L);
                        var4 += 5;
                        continue;
                    }
                    break;
                case 31:
                    if (var4 == 1077477311) {
                        int var78 = Integer.rotateRight(466114314 ^ var2, 6) + 1637886321;
                        if (mc.field_1724 != null) {
                            try {
                                var4++;
                                if ((-9168356357818525155L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = var2 - 532297190;
                            } catch (IllegalArgumentException var18) {
                                var3 = var2 - 532297190;
                            }

                            var4 -= 3;
                        } else {
                            try {
                                var4 -= 3;
                                if ((-2691158832626466811L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = Integer.reverse(Integer.reverse(var2 - 386072118));
                            } catch (IllegalArgumentException var17) {
                                var3 = var2 - 386072118 + 624068866 - 624068866;
                            }

                            var4 += 5;
                        }
                        continue;
                    }

                    if (var4 == 986204671) {
                        int var10000 = Integer.rotateLeft(1027795236 ^ var2, 10) - 1870125719;
                        var3 = var2 - -587351759 + 707497430 - 707497430;
                        var10000 = (Integer.rotateRight(956266226 ^ var2, 10) + -347273591) * 956266227;

                        try {
                            if ((828248189127638377L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = var2 - -859707980 ^ 1048944679 ^ 1048944679;
                        } catch (IllegalArgumentException var5) {
                            var3 = (int)(var2 - -859707980 ^ -7912473704824344910L ^ -7912473704824344910L);
                        }

                        var4 += 2;
                        continue;
                    }
            }

            int var152 = (Integer.rotateRight(-21623306 ^ var2, 18) - -597078011) * -21623305;
            var3 = (int)(var2 - -859707980 ^ -4036132474978436237L ^ -4036132474978436237L);
        }
    }

    public class_3965 id_2181(class_3965 var1) {
        int var11 = 924821792;
        var11 = Integer.rotateLeft(var11 * -200546653, 9) ^ -446118700;
        var11 = System.identityHashCode(this) ^ var11;
        var11 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var11;
        int var12 = var11 ^ -156632609;
        if ((var12 ^ var11) != -156632609) {
            int var10000 = (-1045016321 ^ var11) + -788557352;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && var1 != null) {
            class_2338 var2 = var1.method_17777();
            class_243 var3 = Cls_187.id_2172(mc.field_1724);
            double var4 = mc.field_1724.method_55754();
            double var6 = var4 * var4;
            class_243 var8 = id_2182(var2, var3);
            if (id_2149(var3, var8) > var6) {
                return null;
            }

            class_3965 var9 = mc.field_1687
                .method_17742(new class_3959(var3, var1.method_17784(), class_3960.field_17559, class_242.field_1348, mc.field_1724));
            if (id_2168(var9) == class_240.field_1332 && id_2164(var9).equals(var2)) {
                return var9;
            }

            var9 = mc.field_1687.method_17742(new class_3959(var3, class_243.method_24953(var2), class_3960.field_17559, class_242.field_1348, mc.field_1724));
            if (var9.method_17783() == class_240.field_1332 && var9.method_17777().equals(var2)) {
                return var9;
            }

            class_243 var10 = id_2183(var2, var1.method_17780());
            return id_2151(var3, var10) > var6 ? null : new class_3965(var10, var1.method_17780(), var2, false);
        } else {
            return null;
        }
    }

    public float id_2184() {
        int var1 = Cls_245.id_2143(-2132278123);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 134445742;
        if ((var2 ^ var1) != 134445742) {
            int var10000 = (Integer.rotateRight(-1997832645 ^ var1, 4) + -1730025376) * -1997832645;
        }

        return class_3532.method_15363(
            this.id_2119, Float.intBitsToFloat(Integer.rotateLeft(-1448838166 ^ 77888474, 26)), Float.intBitsToFloat(1308915743 + -189823007)
        );
    }

    public float id_2185() {
        int var1 = 611290591;
        var1 = Integer.rotateLeft(var1 * -1983773583, 3) ^ -1488215255;
        int var2 = var1 ^ -832967796;
        if ((var2 ^ var1) != -832967796) {
            int var10000 = (-365533613 ^ var1) - 1876704761;
        }

        return class_3532.method_15393(this.id_2118);
    }

    private static class_243 id_2182(class_2338 var0, class_243 var1) {
        int var8 = -854640737;
        var8 = Integer.rotateLeft(var8 * -528465611, 21) ^ 643425633;
        var8 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var8, 9);
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        int var9 = var8 ^ 421311015;
        if ((var9 ^ var8) != 421311015) {
            int var10000 = (-736918088 ^ var8) - -355518869;
        }

        double var2 = id_2165(var1.field_1352, var0.method_10263(), var0.method_10263() + 1.0);
        double var4 = id_2129(var1.field_1351, id_2156(var0), var0.method_10264() + 1.0);
        double var6 = Cls_295(var1.field_1350, var0.method_10260(), var0.method_10260() + 1.0);
        return new class_243(var2, var4, var6);
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private static class_243 id_2183(class_2338 var0, class_2350 var1) {
        int var8 = -942410793;
        var8 = Integer.rotateLeft(var8 * -1548057121, 23) ^ -1859879337;
        int var9 = var8 ^ 479230122;
        if ((var9 ^ var8) != 479230122) {
            int var10000 = (-616330371 ^ var8) + 1134609601;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        double var2 = var0.method_10263() + Double.longBitsToDouble(-5307424259025688124L ^ -8522994392968222268L);
        double var4 = var0.method_10264() + Double.longBitsToDouble(-9030467703164189031L ^ -4806091252690663783L);
        double var6 = var0.method_10260() + Double.longBitsToDouble(-1144650111124024265L ^ -3459500319592459209L);

        return switch (var1.ordinal()) {
            case 1 -> new class_243(var2, var0.method_10264() + 1.0, var6);
            case 2 -> new class_243(var2, id_2158(var0), var6);
            case 3 -> new class_243(var2, var4, id_2155(var0));
            case 4 -> new class_243(var2, var4, var0.method_10260() + 1.0);
            case 5 -> new class_243(var0.method_10263(), var4, var6);
            case 6 -> new class_243(id_2162(var0) + 1.0, var4, var6);
            default -> throw new MatchException(null, null);
        };
    }

    private class_243 id_2145() {
        class_243 var3 = null;
        int var6 = 0;
        int var4 = 1619469863;
        var4 = Integer.rotateLeft(var4 * 1942344535, 12) ^ -1341134635;
        int var5 = var4 ^ 1313603554;

        while (true) {
            var6 = var5 ^ var4;
            if (var6 == -1654386949) {
                int var10000 = (Integer.rotateLeft(-574244871 ^ var4, 14) + -548477342) * -574244871;
                var10000 = (int)(2267309267676883791L ^ var4 ^ -3532929759212629185L);
                var10000 = (int)(-5048052210806344650L ^ var4 ^ -7785085253293777358L);
                var5 = var4 ^ 1994273560 ^ -1783762922 ^ -1783762922;
                var10000 = (int)(-7699053561425119726L ^ var4 ^ 1321601614636812191L);
                var5 = var4 ^ 1313603554 ^ 583351519 ^ 583351519;
                var6 -= 5;
            } else if (var6 != 1987648554) {
                int var42 = (Integer.rotateLeft(-988630768 ^ var4, 11) + -509538261) * -988630767;
                switch (var6) {
                    case -1917859995:
                        var42 = (Integer.rotateLeft(844509304 ^ var4, 9) + 483229123) * 844509305;
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 1313603554));
                        var42 = Integer.rotateLeft(604729285 ^ var4, 7) - 1639983126;
                        var42 = (int)(-1821211302730339505L ^ var4 ^ 9115429794257330338L);
                        var6 -= 3;
                        break;
                    case -1917728368:
                        var42 = Integer.rotateLeft(-89034620 ^ var4, 18) - 1608138551;
                        class_243 var1 = new class_243(this.id_2114, this.Cls_288, this.Cls_820);
                        class_243 var2 = id_2187(this.id_2111, this.id_1387);
                        var3 = var1.method_1019(var2.method_1021(Double.longBitsToDouble(2002577239039593215L ^ 6594560009097235199L)));
                        var42 = (int)(-2657553398816670549L ^ var4 ^ 1150664752736771053L);
                        var5 = (int)(var4 ^ 1604179731 ^ 5496718286684453365L ^ 5496718286684453365L);
                        var42 = (int)(-482659977086792433L ^ var4 ^ -8940366192582303925L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ -874988140));
                        var6 += 3;
                        break;
                    case -1459534569:
                        var42 = Integer.rotateRight(35898855 ^ var4, 3) - 1186108980;
                        var5 = var4 ^ 580579256;
                        var42 = Integer.rotateRight(-1086265145 ^ var4, 10) - 758763348;
                        var42 = (int)(8280141049925150327L ^ var4 ^ 983096873013823488L);
                        var5 = var4 ^ -1118293283;
                        var42 = (int)(2148922549082347002L ^ var4 ^ -132773238947998092L);
                        var5 = (int)(var4 ^ 1313603554 ^ -2285243721871696588L ^ -2285243721871696588L);
                        break;
                    case -1254507460:
                        var42 = Integer.rotateRight(-2062178706 ^ var4, 3) - 570214029;
                        var5 = (var4 ^ 679128523) + -1325092099 - -1325092099;
                        var42 = (Integer.rotateLeft(1001555005 ^ var4, 10) - 1056678558) * 1001555005;
                        var42 = (int)(-504356978108863665L ^ var4 ^ -6237341335448690735L);
                        var42 = (int)(-7322543943472678968L ^ var4 ^ -3506009922528175853L);
                        var5 = var4 ^ 1474627144;
                        var42 = (int)(3925652932012628399L ^ var4 ^ -8330229287173373660L);
                        var5 = (var4 ^ 1313603554) + 915780307 - 915780307;
                        var6 -= 2;
                        break;
                    case -1117711717:
                        var42 = Integer.rotateLeft(954693005 ^ var4, 10) - -396043442;
                        var42 = (int)(-408178641578169521L ^ var4 ^ 5336909706893482362L);
                        var5 = var4 ^ -1307683282 ^ 941400285 ^ 941400285;
                        var42 = Integer.rotateLeft(1241339533 ^ var4, 12) - -99935666;
                        var42 = (int)(-8408228543811228849L ^ var4 ^ 869338876541975374L);
                        var5 = var4 ^ 1313603554;
                        var6 -= 4;
                        break;
                    case -874988140:
                        return var3;
                    case -412966381:
                        var42 = Integer.rotateLeft(1606090145 ^ var4, 14) + -1677568582;
                        var42 = (int)(-7131358079792911537L ^ var4 ^ 6505593810196142017L);
                        if (id_2154(mc.field_1765) == class_240.field_1333) {
                            try {
                                var6 += 2;
                                var5 = var4 ^ -1917728368 ^ -1910501538 ^ -1910501538;
                            } catch (NoSuchElementException var8) {
                                var5 = (var4 ^ -1917728368) + -916783722 - -916783722;
                            }

                            var6 += 3;
                        } else {
                            var5 = (var4 ^ 1366118236) + -983993752 - -983993752;
                            var42 = Integer.rotateRight(-1788384958 ^ var4, 5) + 467885625;
                            var5 = (var4 ^ 419641551) + 2072895764 - 2072895764;
                            var6 -= 3;
                        }
                        break;
                    case -44891230:
                        var42 = (Integer.rotateRight(1389052122 ^ var4, 13) + 184187297) * 1389052123;
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 1313603554));
                        var42 = (Integer.rotateLeft(570528540 ^ var4, 7) - 579760031) * 570528541;
                        var6--;
                        break;
                    case 405678610:
                        var42 = (Integer.rotateRight(-1269930689 ^ var4, 9) - -639901220) * -1269930689;
                        var5 = (var4 ^ -701531481) + 1195152104 - 1195152104;
                        var42 = (Integer.rotateLeft(-205650287 ^ var4, 17) + -2006947126) * -205650287;
                        var42 = (int)(3534385264935103311L ^ var4 ^ -6041434751657979960L);
                        var5 = (var4 ^ 1903726455) + 1885262917 - 1885262917;
                        var42 = Integer.rotateLeft(1576855233 ^ var4, 14) + 1711116442;
                        var42 = (int)(-6967551325658354865L ^ var4 ^ 7820644901388325709L);
                        var5 = var4 ^ 1313603554 ^ -2059195376 ^ -2059195376;
                        var6--;
                        break;
                    case 419641551:
                        var42 = Integer.rotateLeft(279240301 ^ var4, 5) - 139759214;
                        var42 = (int)(-3308333386689090737L ^ var4 ^ 2148361170715150845L);
                        var3 = mc.field_1765.method_17784();

                        try {
                            var6 += 3;
                            var5 = var4 ^ -874988140 ^ -2010987179 ^ -2010987179;
                        } catch (UnsupportedOperationException var7) {
                            var5 = (int)(var4 ^ -874988140 ^ -4501957632652856448L ^ -4501957632652856448L);
                        }

                        var6 += 2;
                        break;
                    case 777279796:
                        var42 = (Integer.rotateRight(1323599223 ^ var4, 12) - -1844852572) * 1323599223;
                        var42 = (int)(7109066538574271474L ^ var4 ^ 703445653854054529L);
                        var5 = (var4 ^ -1054734800) + -1241863866 - -1241863866;
                        var42 = (int)(-2045075989611817844L ^ var4 ^ 2378680914289781485L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 1313603554));
                        break;
                    case 1313603554:
                        var42 = Integer.rotateRight(-1085283801 ^ var4, 10) - 789185012;
                        if (mc.field_1765 != null) {
                            var42 = (int)(-5450007194431514507L ^ var4 ^ -6639768614401686166L);
                            var5 = (var4 ^ 1931922911) + 1026345042 - 1026345042;
                            var42 = (int)(-8821410088570652543L ^ var4 ^ -2164395416565274887L);
                            var5 = var4 ^ -412966381;
                            var6 += 3;
                        } else {
                            var5 = var4 ^ -996889142;
                            var42 = (Integer.rotateLeft(1339350905 ^ var4, 12) + -1356550430) * 1339350905;
                            var42 = (int)(-8257788329197245617L ^ var4 ^ 2303735357859477277L);
                            var5 = (var4 ^ -1917728368) + -991541641 - -991541641;
                            var6 -= 3;
                        }
                        break;
                    case 1727821962:
                        var42 = (Integer.rotateLeft(1012424284 ^ var4, 10) - 1393626207) * 1012424285;
                        var5 = (var4 ^ 280342824) + -1492510589 - -1492510589;
                        var42 = (Integer.rotateRight(-1687263589 ^ var4, 6) + -692319232) * -1687263589;
                        var42 = (int)(3141583874019697396L ^ var4 ^ -5280969020910077213L);
                        var5 = (int)(var4 ^ 1313603554 ^ -4688092617748517103L ^ -4688092617748517103L);
                        var6++;
                        break;
                    default:
                        var42 = (Integer.rotateLeft(282637272 ^ var4, 5) + 245065315) * 282637273;
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 1313603554));
                }
            } else {
                int var86 = (Integer.rotateRight(80110431 ^ var4, 3) - -1738299460) * 80110431;
                var5 = var4 ^ 1420801222 ^ -194581023 ^ -194581023;
                var86 = (Integer.rotateLeft(724602813 ^ var4, 8) - 1061095198) * 724602813;
                var86 = (int)(-1620696081592161457L ^ var4 ^ -4724131860652196139L);
                var5 = (var4 ^ 1313603554) + 1584905175 - 1584905175;
            }
        }
    }

    private static class_243 id_2187(float var0, float var1) {
        int var5 = Cls_245.id_2143(-1910737217);
        var5 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var5, 19);
        var5 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var5, 25);
        int var6 = var5 ^ 1656417601;
        if ((var6 ^ var5) != 1656417601) {
            int var10000 = (Integer.rotateRight(-324625410 ^ var5, 16) - -1400208643) * -324625409;
        }

        float var2 = (float)Math.toRadians(var0);
        float var3 = (float)Math.toRadians(var1);
        float var4 = id_2150(-var3);
        return new class_243(-class_3532.method_15374(var2) * var4, -id_2152(-var3), class_3532.method_15362(var2) * var4);
    }

    private void id_2180() {
        double var1 = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        int var11 = 0;
        int var9 = 719684674;
        var9 = Integer.rotateLeft(var9 * 2060220753, 6) ^ 1004478782;
        var9 = Integer.rotateRight(System.identityHashCode(this) ^ var9, 5);
        int var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736;

        while (true) {
            var11 = var10 - -452004736 ^ -452004736 ^ var9;
            switch (var11 & 31) {
                case 3:
                    if (var11 == -525303581) {
                        int var176 = (Integer.rotateRight(2065973498 ^ var9, 18) + -306086527) * 2065973499;

                        try {
                            var11 -= 3;
                            if ((3171870058551164489L ^ var9 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 + -1858562795 - -1858562795;
                        } catch (IllegalArgumentException var18) {
                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736;
                        }

                        var11 -= 4;
                        continue;
                    }

                    if (var11 == -378815165) {
                        int var172 = (Integer.rotateRight(1246598843 ^ var9, 12) + 63102944) * 1246598843;
                        var10 = (var9 ^ 241826851 ^ -452004736) + -452004736 ^ 441099538 ^ 441099538;
                        var172 = Integer.rotateRight(1046199299 ^ var9, 10) + -1854315624;
                        var172 = (int)(4490173489432387043L ^ var9 ^ 7246184388690563441L);
                        var10 = (var9 ^ -371482447 ^ -452004736) + -452004736;
                        var172 = (int)(-4154687705840223599L ^ var9 ^ -2997631707718082178L);
                        var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736;
                        var11 -= 5;
                        continue;
                    }
                    break;
                case 5:
                    if (var11 == 14916197) {
                        int var168 = Integer.rotateLeft(1541288749 ^ var9, 14) - 608555438;
                        var168 = (int)(-7391360195708523697L ^ var9 ^ -4084620713565577464L);
                        var10 = Integer.reverse(Integer.reverse((var9 ^ -1386409765 ^ -452004736) + -452004736));
                        var168 = Integer.rotateLeft(-1836573912 ^ var9, 5) + -1025971949;

                        try {
                            if ((-2555754766960354343L ^ var9 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var10 = Integer.reverse(Integer.reverse((var9 ^ -1279218805 ^ -452004736) + -452004736));
                        } catch (IllegalStateException var20) {
                            var10 = (int)((var9 ^ -1279218805 ^ -452004736) + -452004736 ^ -4503165535287322826L ^ -4503165535287322826L);
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var11 == -19656986) {
                        int var165 = (Integer.rotateRight(-2103043714 ^ var9, 3) - -696601219) * -2103043713;
                        if (var3 == 0.0) {
                            var10 = (var9 ^ 1420135 ^ -452004736) + -452004736 ^ 2120579911 ^ 2120579911;
                            var165 = Integer.rotateLeft(-1179856692 ^ var9, 10) - -2142574609;
                            var11 -= 2;
                        } else {
                            var165 = (int)(4920968389426777321L ^ var9 ^ 7506315137300899140L);
                            var10 = (int)((var9 ^ -1704198273 ^ -452004736) + -452004736 ^ 6471698250438095011L ^ 6471698250438095011L);
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var11 == -1749102329) {
                        int var163 = Integer.rotateRight(-165241758 ^ var9, 17) + -754282727;
                        this.Cls_288 = this.Cls_288 + this.id_2101.id_1840();
                        var10 = (var9 ^ 952174317 ^ -452004736) + -452004736 ^ -1144853383 ^ -1144853383;
                        var163 = Integer.rotateLeft(1905186404 ^ var9, 17) - -995519145;
                        var10 = (var9 ^ 1600287293 ^ -452004736) + -452004736 ^ 876083492 ^ 876083492;
                        var11 -= 3;
                        continue;
                    }

                    if (var11 == 1420135) {
                        int var160 = (Integer.rotateLeft(1593857656 ^ var9, 14) + -2056775741) * 1593857657;
                        if (!id_2161(mc.field_1690.field_1903)) {
                            var10 = (var9 ^ 1600287293 ^ -452004736) + -452004736 ^ -1241729815 ^ -1241729815;
                            var160 = Integer.rotateRight(1840194914 ^ var9, 16) + 1284711961;
                            var11 -= 3;
                        } else {
                            var10 = (int)((var9 ^ 317901549 ^ -452004736) + -452004736 ^ 4214542443698469862L ^ 4214542443698469862L);
                            var160 = Integer.rotateLeft(-127287744 ^ var9, 18) + 422291707;
                            var10 = (var9 ^ -1749102329 ^ -452004736) + -452004736 ^ -1191290736 ^ -1191290736;
                            var11 -= 4;
                        }
                        continue;
                    }

                    int var158 = Integer.rotateLeft(-1336554047 ^ var9, 9) + 1589741978;
                    var158 = (int)(8279696374595119951L ^ var9 ^ 4217765199491975199L);
                    break;
                case 8:
                    if (var11 == -87868920) {
                        int var156 = Integer.rotateRight(1156394990 ^ var9, 11) - 1561750797;
                        if (!mc.field_1690.field_1913.method_1434()) {
                            try {
                                var11 += 4;
                                if ((2984659046590308225L ^ var9 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var10 = (var9 ^ 1967344983 ^ -452004736) + -452004736 + 1554837187 - 1554837187;
                            } catch (IllegalStateException var22) {
                                var10 = (int)((var9 ^ 1967344983 ^ -452004736) + -452004736 ^ 7320063853775203279L ^ 7320063853775203279L);
                            }

                            var11 -= 5;
                        } else {
                            var10 = (int)((var9 ^ 1556590679 ^ -452004736) + -452004736 ^ -1863291219813237421L ^ -1863291219813237421L);
                            var156 = Integer.rotateLeft(-1791467448 ^ var9, 5) + 372328435;
                            var10 = (var9 ^ 1179792458 ^ -452004736) + -452004736 ^ -1743941951 ^ -1743941951;
                        }
                        continue;
                    }
                    break;
                case 10:
                    if (var11 == 1179792458) {
                        int var154 = Integer.rotateLeft(1411563657 ^ var9, 13) + 882044882;
                        var154 = (int)(-7597450851332592817L ^ var9 ^ 2312742557114204401L);
                        var3++;

                        try {
                            var11 -= 4;
                            var10 = (int)((var9 ^ 1967344983 ^ -452004736) + -452004736 ^ 1126298960120607606L ^ 1126298960120607606L);
                        } catch (ArithmeticException var27) {
                            var10 = Integer.reverse(Integer.reverse((var9 ^ 1967344983 ^ -452004736) + -452004736));
                        }
                        continue;
                    }

                    if (var11 == 903887754) {
                        int var153 = (Integer.rotateRight(141910139 ^ var9, 4) + 177491488) * 141910139;

                        try {
                            var11 += 4;
                            var10 = (int)((var9 ^ -1279218805 ^ -452004736) + -452004736 ^ -4379244498324507964L ^ -4379244498324507964L);
                        } catch (IllegalArgumentException var16) {
                            var10 = Integer.reverse(Integer.reverse((var9 ^ -1279218805 ^ -452004736) + -452004736));
                        }

                        var11 -= 4;
                        continue;
                    }
                    break;
                case 11:
                    if (var11 == -324952853) {
                        int var152 = Integer.rotateLeft(-1045528664 ^ var9, 11) + 2021594259;
                        return;
                    }

                    if (var11 == -1279218805) {
                        int var148 = Integer.rotateLeft(2066125801 ^ var9, 18) + -301365134;
                        var148 = (int)(-5074362898729079985L ^ var9 ^ -8730083729198227719L);
                        var1 = 0.0;
                        var3 = 0.0;
                        if (!mc.field_1690.field_1894.method_1434()) {
                            try {
                                var11++;
                                if ((5316601198399078675L ^ var9 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var10 = Integer.reverse(Integer.reverse((var9 ^ 788114741 ^ -452004736) + -452004736));
                            } catch (IllegalStateException var24) {
                                var10 = (var9 ^ 788114741 ^ -452004736) + -452004736 + -335421941 - -335421941;
                            }

                            var11 += 5;
                        } else {
                            var148 = (int)(-2255051457905031095L ^ var9 ^ 1746242185049959609L);
                            var10 = Integer.reverse(Integer.reverse((var9 ^ 1214012344 ^ -452004736) + -452004736));
                            var148 = (int)(-6525485276609760803L ^ var9 ^ 6781583174865315632L);
                            var10 = Integer.reverse(Integer.reverse((var9 ^ 122431004 ^ -452004736) + -452004736));
                            var11 -= 4;
                        }
                        continue;
                    }
                    break;
                case 16:
                    if (var11 == 1296590832) {
                        int var146 = (Integer.rotateRight(-2131139822 ^ var9, 3) + -1567580567) * -2131139821;
                        var1--;
                        var10 = Integer.reverse(Integer.reverse((var9 ^ -87868920 ^ -452004736) + -452004736));
                        var146 = Integer.rotateLeft(743540300 ^ var9, 8) - 1648157295;
                        continue;
                    }
                    break;
                case 20:
                    if (var11 == -1446971116) {
                        int var145 = Integer.rotateRight(616441927 ^ var9, 7) - 2003075028;

                        try {
                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 ^ 1974599460 ^ 1974599460;
                        } catch (ArithmeticException var19) {
                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 + 151566411 - 151566411;
                        }

                        var11 -= 2;
                        continue;
                    }
                    break;
                case 21:
                    if (var11 == -927523787) {
                        int var142 = (Integer.rotateRight(1901180798 ^ var9, 17) - -1119692931) * 1901180799;
                        var10 = (int)((var9 ^ 781687699 ^ -452004736) + -452004736 ^ -6673037648222831613L ^ -6673037648222831613L);
                        var142 = (Integer.rotateLeft(-259789484 ^ var9, 17) - 609705063) * -259789483;
                        var10 = Integer.reverse(Integer.reverse((var9 ^ 1535366139 ^ -452004736) + -452004736));
                        var142 = (Integer.rotateRight(-1552310505 ^ var9, 7) - -803740924) * -1552310505;
                        var10 = Integer.reverse(Integer.reverse((var9 ^ -1279218805 ^ -452004736) + -452004736));
                        var11 += 3;
                        continue;
                    }

                    if (var11 == 788114741) {
                        int var140 = (Integer.rotateLeft(883023281 ^ var9, 9) + 1677162410) * 883023281;
                        var140 = (int)(-715100870020895921L ^ var9 ^ 1902914991023473143L);
                        if (id_2169(mc.field_1690.field_1881)) {
                            try {
                                if ((-3461348958539793301L ^ var9 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var10 = (var9 ^ 1296590832 ^ -452004736) + -452004736;
                            } catch (NoSuchElementException var30) {
                                var10 = (var9 ^ 1296590832 ^ -452004736) + -452004736;
                            }

                            var11 += 3;
                        } else {
                            try {
                                var11 += 4;
                                if ((-1757736343481916767L ^ var9 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var10 = (int)((var9 ^ -87868920 ^ -452004736) + -452004736 ^ -6053832374127517908L ^ -6053832374127517908L);
                            } catch (ArithmeticException var29) {
                                var10 = (int)((var9 ^ -87868920 ^ -452004736) + -452004736 ^ 6787278375665582111L ^ 6787278375665582111L);
                            }

                            var11 += 5;
                        }
                        continue;
                    }

                    int var139 = (Integer.rotateRight(1531624755 ^ var9, 14) + 308971624) * 1531624755;
                    break;
                case 23:
                    if (var11 == 1967344983) {
                        int var135 = Integer.rotateRight(-2059659378 ^ var9, 3) - 648313197;
                        if (!mc.field_1690.field_1849.method_1434()) {
                            var10 = (var9 ^ -1660167892 ^ -452004736) + -452004736 + 561391972 - 561391972;
                            var135 = (Integer.rotateLeft(1540899960 ^ var9, 14) + 596502979) * 1540899961;
                            var10 = (var9 ^ -1256654820 ^ -452004736) + -452004736;
                        } else {
                            var135 = (int)(514053166777841802L ^ var9 ^ 7796767079502422933L);
                            var10 = (var9 ^ -1258968895 ^ -452004736) + -452004736 + -319998506 - -319998506;
                            var135 = (int)(6348618946549330418L ^ var9 ^ 6622414014750334436L);
                            var10 = (var9 ^ -384040226 ^ -452004736) + -452004736 + 1541816751 - 1541816751;
                            var11 -= 2;
                        }
                        continue;
                    }
                    break;
                case 24:
                    if (var11 == 1509618136) {
                        int var133 = (Integer.rotateRight(452473754 ^ var9, 6) + 1215028961) * 452473755;
                        if (mc.field_1690.field_1913.method_1434()) {
                            try {
                                var11 += 5;
                                if ((7791386754759929269L ^ var9 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var10 = (var9 ^ 1179792458 ^ -452004736) + -452004736 ^ 1698939436 ^ 1698939436;
                            } catch (UnsupportedOperationException var23) {
                                var10 = (var9 ^ 1179792458 ^ -452004736) + -452004736 + 839439049 - 839439049;
                            }

                            var11 -= 3;
                        } else {
                            var133 = (int)(1524483386326093807L ^ var9 ^ -1850720696997935231L);
                            var10 = (var9 ^ 1967344983 ^ -452004736) + -452004736 ^ -743470198 ^ -743470198;
                        }
                        continue;
                    }

                    if (var11 == -1307194472) {
                        int var129 = (Integer.rotateLeft(-1703973743 ^ var9, 6) + -1210334006) * -1703973743;
                        var129 = (int)(6403488289849142095L ^ var9 ^ 8658314432079273066L);
                        var10 = (var9 ^ 778248539 ^ -452004736) + -452004736 + -1028704354 - -1028704354;
                        var129 = (Integer.rotateLeft(1633566461 ^ var9, 15) - -825802786) * 1633566461;
                        var129 = (int)(-6634768996047197361L ^ var9 ^ -2526375242495366648L);

                        try {
                            var11 -= 2;
                            if ((-7124724017097240569L ^ var9 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 ^ 74436140 ^ 74436140;
                        } catch (NoSuchElementException var21) {
                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 + 1630974394 - 1630974394;
                        }
                        continue;
                    }

                    int var128 = (Integer.rotateLeft(-968138248 ^ var9, 11) + 125729859) * -968138247;
                    break;
                case 25:
                    if (var11 == -1563602727) {
                        int var126 = Integer.rotateRight(516965123 ^ var9, 6) + -1080705896;
                        var10 = (int)((var9 ^ 199664026 ^ -452004736) + -452004736 ^ 5766887759958142952L ^ 5766887759958142952L);
                        var126 = (Integer.rotateRight(-641658574 ^ var9, 14) + 1656665161) * -641658573;
                        var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 + -336943962 - -336943962;
                        continue;
                    }

                    if (var11 == -2076885639) {
                        int var124 = (Integer.rotateRight(213142203 ^ var9, 4) + -1909281824) * 213142203;
                        var10 = (var9 ^ -201047352 ^ -452004736) + -452004736 + 366426850 - 366426850;
                        var124 = Integer.rotateRight(-1157462710 ^ var9, 10) + -1448361167;

                        try {
                            var11 -= 3;
                            var10 = (int)((var9 ^ -1279218805 ^ -452004736) + -452004736 ^ -1914699657512739933L ^ -1914699657512739933L);
                        } catch (ArithmeticException var14) {
                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 + -1465452222 - -1465452222;
                        }

                        var11 -= 5;
                        continue;
                    }
                    break;
                case 26:
                    if (var11 == 1551403642) {
                        int var121 = (Integer.rotateRight(-196896650 ^ var9, 17) - -1735584379) * -196896649;
                        var10 = (var9 ^ -348255816 ^ -452004736) + -452004736 ^ 1587660839 ^ 1587660839;
                        var121 = Integer.rotateLeft(-14629492 ^ var9, 18) - -380269777;
                        var10 = (int)((var9 ^ -1716979462 ^ -452004736) + -452004736 ^ 7110046522227921768L ^ 7110046522227921768L);
                        var121 = Integer.rotateLeft(-605524092 ^ var9, 14) - -1518133193;
                        var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736;
                        var11 += 5;
                        continue;
                    }
                    break;
                case 27:
                    if (var11 == -958294853) {
                        int var118 = Integer.rotateRight(-1566356886 ^ var9, 7) + -1239178735;
                        var10 = (var9 ^ -1176364840 ^ -452004736) + -452004736 ^ -1233739911 ^ -1233739911;
                        var118 = (Integer.rotateRight(-1817823502 ^ var9, 5) + -444709239) * -1817823501;
                        var118 = (int)(-4254532087345046183L ^ var9 ^ 5064188017746650168L);
                        var10 = (int)((var9 ^ -1279218805 ^ -452004736) + -452004736 ^ -2877507012009200574L ^ -2877507012009200574L);
                        continue;
                    }
                    break;
                case 28:
                    if (var11 == 122431004) {
                        int var116 = Integer.rotateLeft(-853577812 ^ var9, 12) - -617863921;
                        var1++;
                        var10 = (var9 ^ 2138516713 ^ -452004736) + -452004736;
                        var116 = (Integer.rotateRight(-2035789801 ^ var9, 3) - 1388270084) * -2035789801;
                        var10 = (var9 ^ 788114741 ^ -452004736) + -452004736;
                        var11 -= 5;
                        continue;
                    }

                    if (var11 == -1256654820) {
                        int var113 = (Integer.rotateRight(615327198 ^ var9, 7) - 1968518429) * 615327199;
                        var5 = id_1572(this.id_2111);
                        if (var1 != 0.0) {
                            var113 = (int)(-678874566852701739L ^ var9 ^ -5536177562049560327L);
                            var10 = (var9 ^ -537568822 ^ -452004736) + -452004736 ^ 1391522778 ^ 1391522778;
                            var113 = (int)(1222974791282018905L ^ var9 ^ 4566486802383604768L);
                            var10 = Integer.reverse(Integer.reverse((var9 ^ -1704198273 ^ -452004736) + -452004736));
                        } else {
                            try {
                                var11 += 5;
                                var10 = Integer.reverse(Integer.reverse((var9 ^ -19656986 ^ -452004736) + -452004736));
                            } catch (UnsupportedOperationException var26) {
                                var10 = (var9 ^ -19656986 ^ -452004736) + -452004736;
                            }

                            var11--;
                        }
                        continue;
                    }

                    int var108 = (Integer.rotateLeft(-180908011 ^ var9, 17) - -1239936570) * -180908011;
                    var108 = (int)(4000672186176432975L ^ var9 ^ -9142163095102569765L);
                    if (var11 == 1291709436) {
                        var108 = (Integer.rotateLeft(-1438649127 ^ var9, 8) + -1575205502) * -1438649127;
                        var108 = (int)(7533777687628016463L ^ var9 ^ 5240082314905091275L);
                        var10 = (var9 ^ 671550943 ^ -452004736) + -452004736 ^ 532374930 ^ 532374930;
                        var108 = Integer.rotateRight(-242702001 ^ var9, 17) - 1139417036;

                        try {
                            var10 = Integer.reverse(Integer.reverse((var9 ^ -1279218805 ^ -452004736) + -452004736));
                        } catch (IllegalArgumentException var17) {
                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736;
                        }
                        continue;
                    }
                    break;
                case 29:
                    if (var11 == 1600287293) {
                        int var106 = (Integer.rotateLeft(-791896107 ^ var9, 13) - 1294268934) * -791896107;
                        var106 = (int)(1332557412918684495L ^ var9 ^ -7016464070983710419L);
                        if (!mc.field_1690.field_1832.method_1434()) {
                            try {
                                var11 -= 5;
                                if ((-9021120010452896339L ^ var9 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var10 = (var9 ^ -324952853 ^ -452004736) + -452004736 ^ 2099750872 ^ 2099750872;
                            } catch (IllegalStateException var28) {
                                var10 = (var9 ^ -324952853 ^ -452004736) + -452004736 + -628391634 - -628391634;
                            }

                            var11 += 5;
                        } else {
                            var10 = (var9 ^ 227312479 ^ -452004736) + -452004736;
                            var11 += 4;
                        }
                        continue;
                    }

                    if (var11 == -624915363) {
                        int var104 = Integer.rotateLeft(-1351031963 ^ var9, 8) - 1140926582;
                        var104 = (int)(7911220736450423631L ^ var9 ^ 7476119529894540869L);

                        try {
                            var11 += 3;
                            var10 = (int)((var9 ^ -1279218805 ^ -452004736) + -452004736 ^ 3391826523235112998L ^ 3391826523235112998L);
                        } catch (IllegalStateException var13) {
                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 ^ -50365294 ^ -50365294;
                        }
                        continue;
                    }

                    int var103 = (Integer.rotateLeft(1669793620 ^ var9, 15) - 297239143) * 1669793621;
                    break;
                case 30:
                    if (var11 == -981922146) {
                        int var100 = Integer.rotateRight(1435316422 ^ var9, 13) - 1618380597;
                        var3--;
                        var100 = (int)(3204797459028727067L ^ var9 ^ -8507695222575991518L);
                        var10 = (int)((var9 ^ 1138196176 ^ -452004736) + -452004736 ^ -4545421068881310995L ^ -4545421068881310995L);
                        var100 = (int)(1825925185785848205L ^ var9 ^ 567531460404027260L);
                        var10 = (var9 ^ -1256654820 ^ -452004736) + -452004736 ^ 1869974919 ^ 1869974919;
                        var11 += 5;
                        continue;
                    }

                    if (var11 == -384040226) {
                        int var99 = Integer.rotateRight(1206762670 ^ var9, 11) - -1171818419;
                        var3--;

                        try {
                            var11--;
                            if ((-5479369645619624919L ^ var9 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var10 = (var9 ^ -1256654820 ^ -452004736) + -452004736 ^ -1931668426 ^ -1931668426;
                        } catch (IllegalStateException var25) {
                            var10 = (int)((var9 ^ -1256654820 ^ -452004736) + -452004736 ^ 931807441716213831L ^ 931807441716213831L);
                        }

                        var11 -= 5;
                        continue;
                    }

                    int var96 = (Integer.rotateLeft(1746579925 ^ var9, 16) - -1617352698) * 1746579925;
                    var96 = (int)(-6149630209213273265L ^ var9 ^ -4422390685618341759L);
                    if (var11 == 205131966) {
                        var96 = Integer.rotateLeft(-663923136 ^ var9, 14) + 966463739;

                        try {
                            var11 -= 4;
                            if ((69728693732232041L ^ var9 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736;
                        } catch (IllegalArgumentException var15) {
                            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 + -1873387059 - -1873387059;
                        }

                        var11 += 5;
                        continue;
                    }
                    break;
                case 31:
                    if (var11 == 227312479) {
                        int var94 = Integer.rotateLeft(-281472576 ^ var9, 16) + -62470789;
                        this.Cls_288 = this.Cls_288 - Cls_012(this.id_2101);
                        var10 = Integer.reverse(Integer.reverse((var9 ^ -956114079 ^ -452004736) + -452004736));
                        var94 = Integer.rotateRight(68444903 ^ var9, 3) - -2099930828;
                        var10 = Integer.reverse(Integer.reverse((var9 ^ -324952853 ^ -452004736) + -452004736));
                        var11 += 4;
                        continue;
                    }

                    if (var11 == -1678894113) {
                        int var89 = Integer.rotateRight(1961770894 ^ var9, 17) - 758600045;
                        var10 = (int)((var9 ^ -598841583 ^ -452004736) + -452004736 ^ 891520627460371940L ^ 891520627460371940L);
                        var89 = (Integer.rotateLeft(1882650841 ^ var9, 17) + -1694121598) * 1882650841;
                        var89 = (int)(-5583242100111774897L ^ var9 ^ 5816543067208468697L);
                        var10 = (var9 ^ -1931415132 ^ -452004736) + -452004736 ^ 1232976160 ^ 1232976160;
                        var89 = (Integer.rotateLeft(250447837 ^ var9, 4) - -752807170) * 250447837;
                        var89 = (int)(-3720208724467061937L ^ var9 ^ -5859038966749579921L);
                        var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 + -270499952 - -270499952;
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(-66117764 ^ var9, 18) - -1976406209) * -66117763;
                    if (var11 == -1704198273) {
                        var10000 = Integer.rotateRight(-975537022 ^ var9, 11) + -103632135;
                        var7 = Math.sqrt(var1 * var1 + var3 * var3);
                        var1 /= var7;
                        var3 /= var7;
                        this.id_2114 = this.id_2114 + (-Math.sin(var5) * var1 + id_2153(var5) * var3) * this.id_2100.id_1840();
                        this.Cls_820 = this.Cls_820 + (Math.cos(var5) * var1 + Math.sin(var5) * var3) * this.id_2100.id_1840();

                        try {
                            var10 = (int)((var9 ^ 1420135 ^ -452004736) + -452004736 ^ 6309446034764240928L ^ 6309446034764240928L);
                        } catch (NoSuchElementException var12) {
                            var10 = (var9 ^ 1420135 ^ -452004736) + -452004736 + 25655212 - 25655212;
                        }
                        continue;
                    }
            }

            int var171 = Integer.rotateRight(1557188775 ^ var9, 14) - 1101456244;
            var10 = (var9 ^ -1279218805 ^ -452004736) + -452004736 + -463107474 - -463107474;
        }
    }

    private static double id_2129(double var0, double var2, double var4) {
        int var6 = -865680732;
        var6 = Integer.rotateLeft(var6 * -998219163, 19) ^ 2027531047;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var2) ^ var6, 24);
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var4) ^ var6, 19);
        int var7 = var6 ^ -1156668049;
        if ((var7 ^ var6) != -1156668049) {
            int var10000 = (2003331019 ^ var6) - -1278857424;
        }

        return class_3532.method_15350(var0, var2, var4);
    }

    private static CallSite ModuleInfo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1174017492;
            var15 = Integer.rotateLeft(var15 * -1232337665, 23) ^ 1231437144;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 23);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1496640391;
            if ((var16 ^ var15) != 1496640391) {
                int var10000 = (483327571 ^ var15) + 2045081969;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_2130 ^ var1.hashCode()) + var5 + id_2131 + var8 ^ id_2130, 8) + id_2131);
            }

            String[] var9 = id_2163(new String(var7));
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

    private boolean id_2105() {
        int var1 = -2000247221;
        var1 = Integer.rotateLeft(var1 * 134898533, 9) ^ 415640588;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ 936817064;
        if ((var2 ^ var1) != 936817064) {
            int var10000 = (-1089464349 ^ var1) - 1515012377;
        }

        return this.id_2103.id_0343() != this.id_0642;
    }

    private boolean id_2107() {
        int var1 = 854533357;
        var1 = Integer.rotateLeft(var1 * 1257723011, 3) ^ 456919714;
        int var2 = var1 ^ 2111568611;
        if ((var2 ^ var1) != 2111568611) {
            int var10000 = (1328864782 ^ var1) + -954921030;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_2103.id_0343() != this.id_0642;
        }
    }

    private void id_2123(Cls_451 var1) {
        int var4 = 0;
        int var2 = -206212047;
        var2 = Integer.rotateLeft(var2 * -1737188291, 9) ^ -1003567288;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 25);
        int var3 = Integer.reverse(var2 ^ -2070851222 ^ -2117963683) + 395902738 - 395902738;

        while (true) {
            var4 = Integer.reverse(var3) ^ var2 ^ -2117963683;
            if (var4 == -359473875) {
                int var10000 = Integer.rotateRight(-786302298 ^ var2, 13) - 1467677013;
                var3 = Integer.reverse(var2 ^ -371970835 ^ -2117963683) + 1808187918 - 1808187918;
                var10000 = (Integer.rotateRight(1283002395 ^ var2, 12) + 1191613056) * 1283002395;
                var3 = Integer.reverse(var2 ^ -150257987 ^ -2117963683) + -66583828 - -66583828;
                var10000 = Integer.rotateRight(-2003259641 ^ var2, 4) - -1898262252;
                var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -2070851222 ^ -2117963683)));
                var4 -= 5;
            } else if (var4 != 750964986) {
                if (var4 != 194374473) {
                    if (var4 != -1727799356) {
                        if (var4 != 48919313) {
                            if (var4 != 441213279) {
                                if (var4 != 1811613180) {
                                    if (var4 != 1728149313) {
                                        int var37 = Integer.rotateRight(-641406654 ^ var2, 14) + 1664474681;
                                        if (var4 != -2070851222) {
                                            if (var4 != -732537066) {
                                                if (var4 != 1974857291) {
                                                    var37 = Integer.rotateRight(1608855847 ^ var2, 14) - -1591831820;
                                                    if (var4 != 1814915469) {
                                                        if (var4 == -229331687) {
                                                            var37 = Integer.rotateRight(814341666 ^ var2, 9) + -451967655;
                                                            return;
                                                        }

                                                        var37 = (Integer.rotateLeft(633240021 ^ var2, 7) - -1771151354) * 633240021;
                                                        var37 = (int)(-1797824759127020721L ^ var2 ^ 5953902855843242952L);
                                                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -2070851222 ^ -2117963683)));
                                                    } else {
                                                        var37 = Integer.rotateLeft(1565487756 ^ var2, 14) - 1358724655;

                                                        try {
                                                            var4++;
                                                            if ((-4484187532908670959L ^ var2 | 1L) == 0L) {
                                                                throw new ArithmeticException();
                                                            }

                                                            var3 = Integer.reverse(var2 ^ -2070851222 ^ -2117963683);
                                                        } catch (ArithmeticException var7) {
                                                            var3 = (int)(
                                                                Integer.reverse(var2 ^ -2070851222 ^ -2117963683)
                                                                    ^ -4384692846016989498L
                                                                    ^ -4384692846016989498L
                                                            );
                                                        }
                                                    }
                                                } else {
                                                    var37 = Integer.rotateLeft(741699360 ^ var2, 8) + 1591088155;
                                                    var3 = Integer.reverse(var2 ^ -938599021 ^ -2117963683) ^ -393448859 ^ -393448859;
                                                    var37 = (Integer.rotateLeft(-584440812 ^ var2, 14) - -864551513) * -584440811;
                                                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 569999449 ^ -2117963683)));
                                                    var37 = Integer.rotateLeft(-1201027004 ^ var2, 10) - 1496113015;
                                                    var3 = Integer.reverse(var2 ^ -2070851222 ^ -2117963683) + -156510041 - -156510041;
                                                    var4 -= 5;
                                                }
                                            } else {
                                                var37 = Integer.rotateRight(-1199959770 ^ var2, 10) - 1529197269;
                                                var3 = Integer.reverse(var2 ^ -833355206 ^ -2117963683);
                                                var37 = (Integer.rotateRight(-280671586 ^ var2, 16) - -37640099) * -280671585;
                                                var3 = (int)(Integer.reverse(var2 ^ -2070851222 ^ -2117963683) ^ -8932026632498032818L ^ -8932026632498032818L);
                                                var4--;
                                            }
                                        } else {
                                            var37 = Integer.rotateLeft(1754247940 ^ var2, 16) - -1379644233;
                                            if (!this.id_0007()) {
                                                try {
                                                    var4 -= 3;
                                                    var3 = Integer.reverse(var2 ^ -229331687 ^ -2117963683) ^ 835081868 ^ 835081868;
                                                } catch (IllegalArgumentException var9) {
                                                    var3 = Integer.reverse(var2 ^ -229331687 ^ -2117963683);
                                                }

                                                var4--;
                                            } else {
                                                var37 = (int)(-5867935976678674064L ^ var2 ^ 3734484756625551600L);
                                                var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -142397768 ^ -2117963683)));
                                                var37 = (int)(2477802848497554740L ^ var2 ^ 2616851934762494228L);
                                                var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1811613180 ^ -2117963683)));
                                            }
                                        }
                                    } else {
                                        int var51 = Integer.rotateLeft(-2043860120 ^ var2, 3) + 1138090195;
                                        var3 = (int)(Integer.reverse(var2 ^ -480497418 ^ -2117963683) ^ -518048107788258288L ^ -518048107788258288L);
                                        var51 = Integer.rotateRight(600518894 ^ var2, 7) - 1509461005;
                                        var3 = (int)(Integer.reverse(var2 ^ -2070851222 ^ -2117963683) ^ 7406200431021406741L ^ 7406200431021406741L);
                                        var4++;
                                    }
                                } else {
                                    int var53 = Integer.rotateLeft(-2010602899 ^ var2, 4) - -2125903250;
                                    var53 = (int)(5375622643625290575L ^ var2 ^ -1886864095408736027L);
                                    this.Cls_368(false);
                                    var53 = (int)(1617881805989392326L ^ var2 ^ 4660294957807665462L);
                                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -229331687 ^ -2117963683)));
                                    var4 += 2;
                                }
                            } else {
                                int var56 = (Integer.rotateLeft(-1209186255 ^ var2, 9) + 1243176234) * -1209186255;
                                var56 = (int)(8457731565107342159L ^ var2 ^ 3560239653895882606L);
                                var3 = Integer.reverse(var2 ^ -482399291 ^ -2117963683) + -118323886 - -118323886;
                                var56 = Integer.rotateLeft(-614845983 ^ var2, 14) + -1807111814;
                                var56 = (int)(1866917813454957391L ^ var2 ^ -4411131686549873152L);
                                var3 = (int)(Integer.reverse(var2 ^ -2070851222 ^ -2117963683) ^ -8672339699436347650L ^ -8672339699436347650L);
                                var4 += 2;
                            }
                        } else {
                            int var60 = Integer.rotateRight(1111876490 ^ var2, 11) + 181677297;

                            try {
                                if ((2214330035797707001L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = (int)(Integer.reverse(var2 ^ -2070851222 ^ -2117963683) ^ 4834071997519204166L ^ 4834071997519204166L);
                            } catch (ArithmeticException var5) {
                                var3 = Integer.reverse(var2 ^ -2070851222 ^ -2117963683);
                            }
                        }
                    } else {
                        int var61 = (Integer.rotateLeft(1828293308 ^ var2, 16) - 915762175) * 1828293309;
                        var3 = (int)(Integer.reverse(var2 ^ -2093011575 ^ -2117963683) ^ 6937780965731161661L ^ 6937780965731161661L);
                        var61 = Integer.rotateLeft(-1468929300 ^ var2, 8) - 1781076431;

                        try {
                            var4 -= 3;
                            if ((-2722572616707588887L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.reverse(var2 ^ -2070851222 ^ -2117963683) + 1701240685 - 1701240685;
                        } catch (NoSuchElementException var6) {
                            var3 = Integer.reverse(var2 ^ -2070851222 ^ -2117963683);
                        }

                        var4 -= 2;
                    }
                } else {
                    int var63 = Integer.rotateLeft(-587282035 ^ var2, 14) - -952629426;
                    var63 = (int)(2183233925648018255L ^ var2 ^ 3607527449983291721L);
                    var3 = Integer.reverse(var2 ^ 1373045848 ^ -2117963683);
                    var63 = Integer.rotateRight(-1636231737 ^ var2, 6) - 889668180;
                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -2070851222 ^ -2117963683)));
                    var63 = (Integer.rotateLeft(-351429547 ^ var2, 16) - 2063830406) * -351429547;
                    var63 = (int)(3008178499033033551L ^ var2 ^ -7376752041173320017L);
                    var4 -= 3;
                }
            } else {
                int var68 = Integer.rotateLeft(1134749356 ^ var2, 11) - 890736143;

                try {
                    var4 += 2;
                    if ((-1789206465571923675L ^ var2 | 1L) == 0L) {
                        throw new IllegalArgumentException();
                    }

                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -2070851222 ^ -2117963683)));
                } catch (IllegalArgumentException var8) {
                    var3 = (int)(Integer.reverse(var2 ^ -2070851222 ^ -2117963683) ^ -1187691019201949012L ^ -1187691019201949012L);
                }

                var4 += 2;
            }
        }
    }

    private static void id_2121(Cls_517 var0) {
        int var3 = 0;
        int var1 = 975631613;
        var1 = Integer.rotateLeft(var1 * -1506791927, 25) ^ -1558700132;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = (int)((var1 ^ -1463232265 ^ -984492638) + -984492638 ^ 8068352717998529812L ^ 8068352717998529812L);

        while (true) {
            switch (var2 - -984492638 ^ -984492638 ^ var1) {
                case -2049628943:
                    int var64 = (Integer.rotateRight(-1592037698 ^ var1, 7) - -2035283907) * -1592037697;
                    var2 = (var1 ^ 488294182 ^ -984492638) + -984492638 + -1280420870 - -1280420870;
                    var64 = Integer.rotateLeft(-674069915 ^ var1, 13) - 651913590;
                    var64 = (int)(1540279829697719119L ^ var1 ^ -6503053713463474415L);

                    try {
                        var3 += 4;
                        if ((-8442080440470743935L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = Integer.reverse(Integer.reverse((var1 ^ -1463232265 ^ -984492638) + -984492638));
                    } catch (ArithmeticException var5) {
                        var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638;
                    }

                    var3 += 5;
                    break;
                case -1463232265:
                    int var62 = (Integer.rotateRight(-1104892493 ^ var1, 10) + 181315560) * -1104892493;
                    if (Cls_834.id_0025()) {
                        var2 = (var1 ^ 507100784 ^ -984492638) + -984492638 ^ 1973222574 ^ 1973222574;
                        var62 = (Integer.rotateRight(-1659593229 ^ var1, 6) + 165461928) * -1659593229;
                        var2 = (var1 ^ -281869142 ^ -984492638) + -984492638;
                        var3 -= 2;
                    } else {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 2071302266 ^ -984492638) + -984492638));
                        var3 -= 2;
                    }
                    break;
                case -1296093384:
                    int var60 = (Integer.rotateLeft(-1076139172 ^ var1, 10) - 1072668511) * -1076139171;
                    var2 = (var1 ^ 1343564889 ^ -984492638) + -984492638 ^ 1355983023 ^ 1355983023;
                    var60 = (Integer.rotateRight(-1089767553 ^ var1, 10) - 650188700) * -1089767553;

                    try {
                        var3 -= 4;
                        if ((8311342819781254107L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = Integer.reverse(Integer.reverse((var1 ^ -1463232265 ^ -984492638) + -984492638));
                    } catch (IllegalStateException var9) {
                        var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638;
                    }

                    var3 += 2;
                    break;
                case -1082153360:
                    int var57 = Integer.rotateLeft(108341804 ^ var1, 3) - -863126897;
                    var2 = (var1 ^ 1866816911 ^ -984492638) + -984492638 + -1555601580 - -1555601580;
                    var57 = Integer.rotateLeft(1100068385 ^ var1, 11) + -184373958;
                    var57 = (int)(-8997321121349702833L ^ var1 ^ -3654526949151691881L);

                    try {
                        var3 += 5;
                        if ((-1500685343830655201L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = (int)((var1 ^ -1463232265 ^ -984492638) + -984492638 ^ 650421314279169532L ^ 650421314279169532L);
                    } catch (ArithmeticException var7) {
                        var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638 ^ 437685477 ^ 437685477;
                    }

                    var3++;
                    break;
                case -281869142:
                    int var56 = Integer.rotateRight(1175108743 ^ var1, 11) - 2141877140;
                    throw null;
                case -31290196:
                    int var53 = Integer.rotateLeft(-762692991 ^ var1, 13) + -2095401766;
                    var53 = (int)(1168847639145671503L ^ var1 ^ -3168138189395620448L);
                    var2 = (int)((var1 ^ -148394331 ^ -984492638) + -984492638 ^ -3438488879669577886L ^ -3438488879669577886L);
                    var53 = (Integer.rotateLeft(724314140 ^ var1, 8) - 1052146335) * 724314141;

                    try {
                        var3 += 5;
                        if ((6348462634219073989L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = Integer.reverse(Integer.reverse((var1 ^ -1463232265 ^ -984492638) + -984492638));
                    } catch (IllegalArgumentException var6) {
                        var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638 + 742817578 - 742817578;
                    }

                    var3 += 3;
                    break;
                case 229196140:
                    int var50 = (Integer.rotateLeft(2042761209 ^ var1, 18) + -1025667486) * 2042761209;
                    var50 = (int)(-4940270927371506865L ^ var1 ^ -4685851263819523280L);
                    var2 = (var1 ^ -696168888 ^ -984492638) + -984492638 + -609504568 - -609504568;
                    var50 = Integer.rotateLeft(151556004 ^ var1, 4) - 476513303;

                    try {
                        if ((-8841253250809970933L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638 ^ 2031216917 ^ 2031216917;
                    } catch (IllegalStateException var8) {
                        var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638;
                    }

                    var3++;
                    break;
                case 1474975709:
                    int var47 = Integer.rotateLeft(693682345 ^ var1, 8) + 102560690;
                    var47 = (int)(-1447222747643712689L ^ var1 ^ 2330756955623684613L);
                    var2 = (var1 ^ -1887086841 ^ -984492638) + -984492638 + -2138537033 - -2138537033;
                    var47 = Integer.rotateRight(1892500075 ^ var1, 17) + -1388795344;
                    var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638 + -1909299317 - -1909299317;
                    var3 -= 3;
                    break;
                case 1644667284:
                    int var43 = Integer.rotateLeft(-548038555 ^ var1, 14) - 263918454;
                    var43 = (int)(2154750698973358927L ^ var1 ^ -7944205594222029281L);
                    var2 = (var1 ^ -2085451723 ^ -984492638) + -984492638 + 587392510 - 587392510;
                    var43 = Integer.rotateLeft(-386977408 ^ var1, 16) + 961846715;
                    var2 = (var1 ^ 99102568 ^ -984492638) + -984492638 ^ -1468074874 ^ -1468074874;
                    var43 = Integer.rotateRight(473072935 ^ var1, 6) - 1853603572;
                    var2 = (int)((var1 ^ -1463232265 ^ -984492638) + -984492638 ^ -8534315091550421506L ^ -8534315091550421506L);
                    var3 -= 2;
                    break;
                case 1721861710:
                    int var40 = Integer.rotateLeft(1971417509 ^ var1, 17) - 1057645110;
                    var40 = (int)(-5245603296360207537L ^ var1 ^ 4773959753472197558L);
                    var2 = (var1 ^ 1610639960 ^ -984492638) + -984492638 ^ -1845624580 ^ -1845624580;
                    var40 = (Integer.rotateRight(-1201432225 ^ var1, 10) - 1483551164) * -1201432225;

                    try {
                        var3 -= 2;
                        if ((-585928571922778437L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638;
                    } catch (ArithmeticException var4) {
                        var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638 + -1540949533 - -1540949533;
                    }

                    var3++;
                    break;
                case 1733286290:
                    int var36 = Integer.rotateLeft(1287892065 ^ var1, 12) + 1343192826;
                    var36 = (int)(-8182756453126968497L ^ var1 ^ -447964014463897293L);
                    var2 = Integer.reverse(Integer.reverse((var1 ^ -484521889 ^ -984492638) + -984492638));
                    var36 = Integer.rotateRight(-1216057969 ^ var1, 9) - 1030153100;
                    var2 = (var1 ^ 616344456 ^ -984492638) + -984492638 ^ -1179183117 ^ -1179183117;
                    var36 = (Integer.rotateRight(-644388001 ^ var1, 14) - 1572052924) * -644388001;
                    var2 = (int)((var1 ^ -1463232265 ^ -984492638) + -984492638 ^ 6172873308179914000L ^ 6172873308179914000L);
                    var3 -= 3;
                    break;
                case 1904637702:
                    int var31 = (Integer.rotateLeft(-1638292815 ^ var1, 6) + 825774762) * -1638292815;
                    var31 = (int)(6695459067119594319L ^ var1 ^ -1988195087024581625L);
                    var2 = Integer.reverse(Integer.reverse((var1 ^ -792565217 ^ -984492638) + -984492638));
                    var31 = (Integer.rotateLeft(285146297 ^ var1, 5) + 322845090) * 285146297;
                    var31 = (int)(-3293166499957249201L ^ var1 ^ 6374989421002361161L);
                    var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638 ^ 355163890 ^ 355163890;
                    var31 = (Integer.rotateLeft(-366288132 ^ var1, 16) - 1603214271) * -366288131;
                    var3 -= 3;
                    break;
                case 1951952681:
                    int var28 = (Integer.rotateLeft(-237474252 ^ var1, 17) - 1301477255) * -237474251;
                    var2 = (var1 ^ -1618464964 ^ -984492638) + -984492638 + -229178345 - -229178345;
                    var28 = (Integer.rotateRight(-215627981 ^ var1, 17) + 1978711656) * -215627981;
                    var2 = (var1 ^ 85601056 ^ -984492638) + -984492638 + -1283861722 - -1283861722;
                    var28 = (Integer.rotateRight(-1233068134 ^ var1, 9) + 502837985) * -1233068133;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ -1463232265 ^ -984492638) + -984492638));
                    var3 -= 5;
                    break;
                case 2071302266:
                    int var27 = Integer.rotateRight(2140670894 ^ var1, 18) - 2009532749;
                    var0.id_0511(0.0F);
                    var0.id_0512(0.0F);
                    var0.id_2188(false);
                    var0.id_1547(false);
                    var0.id_0494(false);
                    return;
                default:
                    int var10000 = (Integer.rotateRight(-1265719086 ^ var1, 9) + -509341527) * -1265719085;
                    var2 = (var1 ^ -1463232265 ^ -984492638) + -984492638;
            }
        }
    }
}
