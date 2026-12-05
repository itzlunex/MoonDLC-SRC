package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_6880;
import net.minecraft.class_746;

public class Cls_649 {
    private double id_5977;
    private double id_9860;
    private double id_9861;
    private double id_9862;
    private boolean id_9863;
    private boolean id_9197 = false;
    public double id_8559 = 0.0;
    public double id_5346 = 0.0;
    private static final int id_9864 = 160219190;
    private static final int id_9039 = 1252456317;
    private static final int id_4586 = 2134946451;
    private static final int id_7929 = 353254828;
    private static final int ft4ia6n00 = 1077844410;
    private static final int fj7sesm9ho3qp = 1771583858;



    private static boolean id_9865(class_746 var0, class_6880 var1) {
        int var2 = -1762480734;
        var2 = Integer.rotateLeft(var2 * -98922183, 18) ^ 1877217634;
        int var3 = var2 ^ 1178834553;
        if ((var3 ^ var2) != 1178834553) {
            int var10000 = (-793691173 ^ var2) + 822974065;
        }

        return var0.method_6059(var1);
    }

    private double id_9866(class_746 var1) {
        double var2 = 0.2863;
        if (var1.method_5624()) {
            var2 *= 1.35;
        }

        if (var1.method_6059(class_1294.field_5904)) {
            int var4 = var1.method_6112(class_1294.field_5904).method_5578() + 1;
            var2 *= 1.0 + 0.2 * var4;
        }

        if (!var1.method_24828()) {
            var2 = Math.max(var2, 0.65);
        }

        return var2;
    }

    private static String id_3441(String var0, int var1, int var2, int var3) {
        int var4 = id_8488.id_9867(-98977447);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 1717100182;
        if ((var5 ^ var4) != 1717100182) {
            int var10000 = Integer.rotateRight(-1673435185 ^ var4, 6) - -263638708;
        }

        return id_8532(var0, var1, var2, var3);
    }

    private static double id_8982(long var0) {
        int var2 = 1648081127;
        var2 = Integer.rotateLeft(var2 * -336443125, 14) ^ -1835348349;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -544807181;
        if ((var3 ^ var2) != -544807181) {
            int var10000 = (-1111663084 ^ var2) + -1028453930;
        }

        return Double.longBitsToDouble(var0);
    }

    private static boolean id_9868(class_746 var0) {
        int var1 = 1405071544;
        var1 = Integer.rotateLeft(var1 * -12581125, 8) ^ 467372722;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1528874958;
        if ((var2 ^ var1) != 1528874958) {
            int var10000 = (144668534 ^ var1) - -1483522392;
        }

        return var0.method_6128();
    }

    public List id_5352(class_310 var1, class_746 var2, class_2828 var3, String var4) {
        try {
            int var38 = -148858486;
            var38 = Integer.rotateLeft(var38 * 1181306625, 7) ^ 2086391487;
            var38 = Integer.rotateRight(System.identityHashCode(this) ^ var38, 27);
            var38 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var38;
            int var39 = var38 ^ -1047986542;
            if ((var39 ^ var38) != -1047986542) {
                int var10000 = (917006104 ^ var38) - -1464606223;
            }

            if ((481 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var40) {
            throw null;
        }

        if (!id_9869()) {
            Cls_834.id_0022();
        }

        ArrayList var5 = new ArrayList();
        boolean var6 = var3.method_36171();
        double var7 = var6 ? var3.method_12269(var2.method_23317()) : var2.method_23317();
        double var9 = var6 ? var3.method_12268(var2.method_23318()) : id_9870(var2);
        double var11 = var6 ? var3.method_12274(id_9871(var2)) : var2.method_23321();
        boolean var13 = id_6220(var3);
        if (!this.id_9197) {
            this.id_5977 = var7;
            this.id_9860 = var9;
            this.id_9861 = var11;
            this.id_9862 = id_2754(var2).field_1351;
            this.id_9863 = var13;
            this.id_9197 = true;
            return var5;
        }

        if (var6) {
            double var14 = var7 - this.id_5977;
            double var16 = var9 - this.id_9860;
            double var18 = var11 - this.id_9861;
            double var20 = Math.hypot(var14, var18);
            this.id_8559 = var20;
            double var22 = this.id_9866(var2);
            String var26 = var4;
            int var27 = -1;
            switch (var26.hashCode()) {
                case -1808119063:
                    if (var26.equals("Strict")) {
                        var27 = 1;
                    }
                    break;
                case 1727163223:
                    if (var26.equals("Lenient")) {
                        var27 = 2;
                    }
                    break;
                case 1838807491:
                    if (id_9872(var26, "Polar E".concat("nterprise"))) {
                        var27 = 0;
                    }
            }
            double var24 = switch (var27) {
                case 0 -> Cls_554(-6806234339974334071L ^ -7052884352817058318L);
                case 1 -> Double.longBitsToDouble(9079962989548758511L ^ 4731906218969726069L);
                case 2 -> Cls_420(-6790962601293780172L ^ -7059993162554146993L);
                default -> Double.longBitsToDouble(980453073752434439L ^ 3616177201903973244L);
            };
            if (var20 > var22 + var24) {
                float var41 = class_3532.method_15363(
                    (float)(var20 / (var22 + var24)) - Float.intBitsToFloat(Integer.rotateLeft(-616220978 ^ 377190914, 8)),
                    Float.intBitsToFloat(Integer.rotateLeft(-1928707183 ^ 345225736, 13)),
                    Float.intBitsToFloat(Integer.reverse(1482444474) ^ 1645169342)
                );
                var5.add(
                    new Cls_640(
                        id_1775.id_3248,
                        "POLAR-MO".concat("VE-B"),
                        "Horizontal Speed / Friction Violation",
                        var41,
                        id_9873(
                            id_8532(
                                    "\ue125뺏帅ﾣ鼢㳀\udc4c緄ᵦ뫶嫉福鮛㬲\ud8a7硆᧘륬囧\uf67c阁㞔휽瓼ំ뗹啮\uf2b0鈹㉉폍獅",
                                    id_9874(-751865658 ^ 612391145, 15),
                                    Integer.rotateLeft(106703078 ^ -1175589724, 5),
                                    1491348835 + -707933845
                                )
                                .concat("fm exceeds maximum allowed: %.4fm"),
                            new Object[]{id_9875(var20), var22}
                        ),
                        var20,
                        var22,
                        "Adjust movement speed / strafe modifiers to stay within Minecraft friction limits."
                    )
                );
            }

            if (!var2.method_31549().field_7479
                && !var2.method_6101()
                && !id_6366(var2)
                && !var2.method_5771()
                && !var2.method_5765()
                && !id_9868(var2)
                && !var2.method_6059(class_1294.field_5902)
                && !var2.method_6059(class_1294.field_5906)
                && var2.field_6235 <= 0) {
                boolean var42 = (this.id_9863 || this.id_9876(var1, var2)) && var16 > id_8982(8457829777062875878L ^ 5380014605396626300L);
                var27 = id_9865(var2, class_1294.field_5913) ? id_8484(var2, class_1294.field_5913).method_5578() + 1 : 0;
                double var28 = Double.longBitsToDouble(3250654011222177089L ^ 1352845558201241504L)
                    + var27 * id_9877(-5528414259579182907L ^ -8286982734018135713L);
                if (var42) {
                    double var30 = Math.abs(var16 - var28);
                    double var32 = Math.abs(var16 - Double.longBitsToDouble(-7340720314316929903L ^ -6503050783626017647L));
                    double var34 = Math.abs(var16 - Double.longBitsToDouble(-3170389009909110037L ^ -1449120260507330088L));
                    if (var30 > Double.longBitsToDouble(-5900570168343182448L ^ -7951827347882452470L)
                        && var32 > Double.longBitsToDouble(2579129308026125698L ^ 2050107502051959832L)
                        && var34 > Double.longBitsToDouble(4806364789927046859L ^ 9010078696195913553L)
                        && var16 > Double.longBitsToDouble(704774547540640220L ^ 3900979823843560721L)) {
                        var5.add(
                            new Cls_640(
                                id_1775.id_3248,
                                "POLAR-MOV".concat("E-A-JUMP"),
                                "Illegal Jump Impulse",
                                id_9878(350142911 + 713868128),
                                String.format(
                                    id_8532(
                                        "ᆣ丝꺝༦澩챔ⳛ资\uedbf䩨ꨄઊ欚쯹⠹裗\ue94d䧸ꙹid_9879暈윛⟱葡\ue4e4䔍ꗊȲ抠싉⍛莌\ue024䂳ꅔǇ繟\udefc㽨齉ￆ山복ᵺ線",
                                        -2035277067 + -595660128,
                                        id_6966(2134974262 ^ -1099078515, 27),
                                        -1734900692 + -1776651614
                                    ),
                                    var16,
                                    var28
                                ),
                                var16,
                                var28,
                                "Ensure jump impulse e"
                                    .concat(
                                        id_8532("掸㰱\udcb2紂ᶏ븫廰ｵ鿍㡗\ud821碷ᤷ맅婃猪鬩㮙푋", id_9880(-324639242 ^ -921944598, 29), -637715093 + -458016889, 1273454248 - 490039258)
                                    )
                                    .concat(
                                        id_8532(
                                            "ვ伄꿀\u0e75滤촘ⶅ谉\ueca1䬭ꭔை樯쪣⤭觍\ue86c䣷ꝺߵ枇완⛰",
                                            -629790408 ^ -153374279,
                                            -483494471 ^ -1028266640,
                                            id_9881(-1560728655) ^ -1553634933
                                        )
                                    )
                            )
                        );
                    }
                } else if (!this.id_9863 && !var13 && id_9882(var16) > id_9883(175252284631149330L ^ 4466134762874863465L)) {
                    double var45 = (this.id_9862 - id_9385(-557863964041488318L ^ -4037922027066176455L))
                        * Double.longBitsToDouble(-4689871890242007232L ^ -9149794411716313060L);
                    double var46 = Math.abs(var16 - var45);
                    this.id_5346 = var46;
                    String var36 = var4;
                    byte var37 = -1;
                    switch (id_9884(var36)) {
                        case -1808119063:
                            if (var36.equals("Strict")) {
                                var37 = 1;
                            }
                            break;
                        case 1727163223:
                            if (id_9885(var36, "Lenient")) {
                                var37 = 2;
                            }
                            break;
                        case 1838807491:
                            if (var36.equals("Polar Enterprise")) {
                                var37 = 0;
                            }
                    }
                    double var47 = switch (var37) {
                        case 0 -> Double.longBitsToDouble(-1401398195243519915L ^ -3232280109172168241L);
                        case 1 -> id_2313(-8085505392641251948L ^ -5728867560725483025L);
                        case 2 -> Double.longBitsToDouble(778841297325603640L ^ 3820910182303965858L);
                        default -> Double.longBitsToDouble(8609585402629334299L ^ 5243839366989167523L);
                    };
                    if (var46 > var47) {
                        var5.add(
                            new Cls_640(
                                id_1775.id_3248,
                                "POLAR-MOVE".concat("-A-GRAVITY"),
                                "1:1 Gravity Simul".concat("ation Anomaly"),
                                Float.intBitsToFloat(1197288079 + -133948129),
                                String.format(
                                    "Vertical acceleratio".concat("n deviated (Expecte").concat("d: %.4f, Actual: %").concat(".4f, Diff: %.4f)"),
                                    var45,
                                    var16,
                                    var46
                                ),
                                var46,
                                var47,
                                "Simulate vanilla falling curve: vY = (vY_prev - 0.08) * 0.98."
                            )
                        );
                    }
                }
            }

            boolean var43 = var2.method_24828() || this.id_9876(var1, var2);
            if (var13
                && !var43
                && var16 < Double.longBitsToDouble(1910067465444779296L ^ -6541349107237880646L)
                && var2.field_6017 > Float.intBitsToFloat(Integer.reverse(860040196) ^ 515162828)) {
                var5.add(
                    new Cls_640(
                        id_1775.id_3248,
                        "POLAR-MOVE-C",
                        "Ground Spoof / NoFall Packet Violation",
                        Float.intBitsToFloat(-977686336 - -2042704008),
                        String.format("Packet onGro".concat("und=true whi").concat("le falling in").concat(" air at Y: %.2f"), var9),
                        1.0,
                        0.0,
                        "Do not spoof packet onGround state while air-borne."
                    )
                );
            }

            this.id_5977 = var7;
            this.id_9860 = var9;
            this.id_9861 = var11;
            this.id_9862 = var16;
        }

        this.id_9863 = var13;
        return var5;
    }

    private static class_243 id_2754(class_746 var0) {
        int var1 = id_8488.id_9867(1101680758);
        int var2 = var1 ^ 747863503;
        if ((var2 ^ var1) != 747863503) {
            int var10000 = (Integer.rotateLeft(1832463801 ^ var1, 16) + 1045047458) * 1832463801;
            var10000 = (int)(-5797395491682194609L ^ var1 ^ -398424418562805050L);
        }

        return var0.method_18798();
    }

    private static double id_2313(long var0) {
        int var2 = 1565310716;
        var2 = Integer.rotateLeft(var2 * 1754518357, 18) ^ -498771358;
        int var3 = var2 ^ 365959283;
        if ((var3 ^ var2) != 365959283) {
            int var10000 = (1218225807 ^ var2) - 867439743;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String id_6517(String var0, int var1, int var2, int var3) {
        int var4 = -621877332;
        var4 = Integer.rotateLeft(var4 * -213110333, 17) ^ 1669855980;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 16);
        int var5 = var4 ^ -945103613;
        if ((var5 ^ var4) != -945103613) {
            int var10000 = (491010735 ^ var4) + -592944404;
        }

        return id_8532(var0, var1, var2, var3);
    }

    private static double id_9883(long var0) {
        int var2 = -174894799;
        var2 = Integer.rotateLeft(var2 * 1733233521, 13) ^ 1208061202;
        var2 = Integer.rotateLeft((int)var0 ^ var2, 20);
        int var3 = var2 ^ 66373451;
        if ((var3 ^ var2) != 66373451) {
            int var10000 = (-160983430 ^ var2) + 1732117948;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_9870(class_746 var0) {
        int var1 = 877805284;
        var1 = Integer.rotateLeft(var1 * 617971877, 14) ^ -1090797593;
        int var2 = var1 ^ -1344337773;
        if ((var2 ^ var1) != -1344337773) {
            int var10000 = (-1685244297 ^ var1) + 638690677;
        }

        return var0.method_23318();
    }

    public void id_5361() {
        int var1 = id_8488.id_9867(-503887162);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 961624134;
        if ((var2 ^ var1) != 961624134) {
            int var10000 = Integer.rotateLeft(-660180352 ^ var1, 14) + 1082490043;
        }

        this.id_9197 = false;
        this.id_5977 = 0.0;
        this.id_9860 = 0.0;
        this.id_9861 = 0.0;
        this.id_9862 = 0.0;
        this.id_9863 = false;
        this.id_8559 = 0.0;
        this.id_5346 = 0.0;
    }

    private static class_1293 id_8484(class_746 var0, class_6880 var1) {
        int var2 = id_8488.id_9867(-2092867357);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 20);
        int var3 = var2 ^ 165882891;
        if ((var3 ^ var2) != 165882891) {
            int var10000 = Integer.rotateLeft(-1969074968 ^ var2, 4) + -838537389;
        }

        return var0.method_6112(var1);
    }

    private static int id_6966(int var0, int var1) {
        int var2 = id_8488.id_9867(-391426336);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -987998215;
        if ((var3 ^ var2) != -987998215) {
            int var10000 = (Integer.rotateLeft(766974233 ^ var2, 8) + -1920358078) * 766974233;
            var10000 = (int)(-1223370357846250673L ^ var2 ^ -7838371002978896934L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static CallSite id_1920(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -87644223;
            var15 = Integer.rotateLeft(var15 * -155672683, 19) ^ -893770036;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 22);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1154647087;
            if ((var16 ^ var15) != 1154647087) {
                int var10000 = (-1105976338 ^ var15) + 1920159161;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4586 ^ var1.hashCode() ^ var5 + id_7929 + var8 * 875000509) + id_4586) ^ id_7929);
            }

            String[] var9 = id_9886(new String(var7));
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

    private static CallSite te7gjn25a(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ft4ia6n00 ^ var1.hashCode()) + var5 + fj7sesm9ho3qp + var8 ^ ft4ia6n00, 16) + fj7sesm9ho3qp
                );
            }

            String[] var9 = a9zt112p7(new String(var7));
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

    private static boolean id_9869() {
        int var0 = id_8488.id_9867(1898281299);
        int var1 = var0 ^ 735589612;
        if ((var1 ^ var0) != 735589612) {
            int var10000 = (Integer.rotateRight(1526549951 ^ var0, 14) - 151652700) * 1526549951;
        }

        return Cls_834.id_0021();
    }

    private boolean id_9876(class_310 var1, class_746 var2) {
        int var4 = 192968214;
        var4 = Integer.rotateLeft(var4 * 59110985, 20) ^ -1510254216;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var4;
        int var5 = var4 ^ -1023785565;
        if ((var5 ^ var4) != -1023785565) {
            int var10000 = (-914738251 ^ var4) + 2142138194;
        }

        if (var1.field_1687 == null) {
            return false;
        }

        class_238 var3 = var2.method_5829().method_989(0.0, Double.longBitsToDouble(5547209113624484L ^ -4630530025585426148L), 0.0);
        return !var1.field_1687.method_8587(var2, var3);
    }

    private static double Cls_554(long var0) {
        int var2 = 2066604926;
        var2 = Integer.rotateLeft(var2 * -1076187253, 16) ^ -245198237;
        int var3 = var2 ^ -1887920716;
        if ((var3 ^ var2) != -1887920716) {
            int var10000 = (-195723574 ^ var2) - 1292600444;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double Cls_420(long var0) {
        int var2 = 999616468;
        var2 = Integer.rotateLeft(var2 * -633285399, 18) ^ 2032576313;
        var2 = Integer.rotateRight((int)var0 ^ var2, 4);
        int var3 = var2 ^ -544639340;
        if ((var3 ^ var2) != -544639340) {
            int var10000 = (-467822272 ^ var2) - -1163315681;
        }

        return Double.longBitsToDouble(var0);
    }

    private static int id_9874(int var0, int var1) {
        int var2 = 1307518550;
        var2 = Integer.rotateLeft(var2 * -979256661, 28) ^ 1192647450;
        var2 = Integer.rotateRight(var0 ^ var2, 19);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 2026246029;
        if ((var3 ^ var2) != 2026246029) {
            int var10000 = (891890139 ^ var2) - -759332220;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_9887(String var0, int var1, int var2, int var3) {
        int var4 = 3812310;
        var4 = Integer.rotateLeft(var4 * 1506232777, 8) ^ -176088452;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -129836036;
        if ((var5 ^ var4) != -129836036) {
            int var10000 = (-126291926 ^ var4) + 64442447;
        }

        return id_8532(var0, var1, var2, var3);
    }

    private static int id_9880(int var0, int var1) {
        int var2 = -141577405;
        var2 = Integer.rotateLeft(var2 * 1191550807, 28) ^ -766729553;
        var2 = Integer.rotateRight(var0 ^ var2, 11);
        int var3 = var2 ^ -1664225414;
        if ((var3 ^ var2) != -1664225414) {
            int var10000 = (1799511097 ^ var2) + 1612127410;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static double id_9882(double var0) {
        int var2 = id_8488.id_9867(-1792016875);
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ -2066489229;
        if ((var3 ^ var2) != -2066489229) {
            int var10000 = Integer.rotateRight(301735526 ^ var2, 5) - 837111189;
        }

        return Math.abs(var0);
    }

    private static double id_9385(long var0) {
        int var2 = -1435099298;
        var2 = Integer.rotateLeft(var2 * -604750167, 18) ^ -1703970928;
        var2 = Integer.rotateRight((int)var0 ^ var2, 20);
        int var3 = var2 ^ -1781505336;
        if ((var3 ^ var2) != -1781505336) {
            int var10000 = (1067875734 ^ var2) + -1678837329;
        }

        return Double.longBitsToDouble(var0);
    }

    private static Double id_9875(double var0) {
        int var2 = -600820614;
        var2 = Integer.rotateLeft(var2 * 658023193, 5) ^ 29816476;
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ 359725642;
        if ((var3 ^ var2) != 359725642) {
            int var10000 = (-918499792 ^ var2) + 740216535;
        }

        return var0;
    }

    private static String id_9873(String var0, Object[] var1) {
        int var2 = 184533624;
        var2 = Integer.rotateLeft(var2 * -992492803, 4) ^ 2087197044;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -531147982;
        if ((var3 ^ var2) != -531147982) {
            int var10000 = (-358051510 ^ var2) + 1949841794;
        }

        return String.format(var0, var1);
    }

    private static boolean id_9885(String var0, Object var1) {
        int var2 = id_8488.id_9867(1061425759);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 23);
        int var3 = var2 ^ 1880418137;
        if ((var3 ^ var2) != 1880418137) {
            int var10000 = Integer.rotateRight(1330705670 ^ var2, 12) - -1624552715;
        }

        return var0.equals(var1);
    }

    private static String id_8532(String var0, int var1, int var2, int var3) {
        int var6 = -1323109347;
        var6 = Integer.rotateLeft(var6 * -1683969663, 10) ^ -456685215;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateLeft(var1 ^ var6, 23);
        int var7 = var6 ^ 412957713;
        if ((var7 ^ var6) != 412957713) {
            int var10000 = (-1447049204 ^ var6) + -1718160348;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 879969753 ^ var2 ^ var5 * 1442370763 ^ id_9864, 20) ^ id_9039);
        }

        return new String(var4);
    }

    private static double id_9871(class_746 var0) {
        int var1 = -1038802283;
        var1 = Integer.rotateLeft(var1 * 488084949, 10) ^ 1274986660;
        int var2 = var1 ^ 896315442;
        if ((var2 ^ var1) != 896315442) {
            int var10000 = (-143027545 ^ var1) - 1166282354;
        }

        return var0.method_23321();
    }

    private static boolean id_6220(class_2828 var0) {
        int var1 = -2041181513;
        var1 = Integer.rotateLeft(var1 * 1249603107, 11) ^ -1182584073;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 892369917;
        if ((var2 ^ var1) != 892369917) {
            int var10000 = (-1285131958 ^ var1) - -435509040;
        }

        return var0.method_12273();
    }

    private static String id_7545(String var0, int var1, int var2, int var3) {
        int var4 = 335014636;
        var4 = Integer.rotateLeft(var4 * -1263078877, 16) ^ 2087960434;
        var4 = Integer.rotateRight(var2 ^ var4, 29);
        var4 = Integer.rotateRight(var3 ^ var4, 25);
        int var5 = var4 ^ -638866577;
        if ((var5 ^ var4) != -638866577) {
            int var10000 = (-904117885 ^ var4) + 250972648;
        }

        return id_8532(var0, var1, var2, var3);
    }

    private static boolean id_9872(String var0, Object var1) {
        int var2 = -150928779;
        var2 = Integer.rotateLeft(var2 * 2115371521, 23) ^ 308005209;
        int var3 = var2 ^ -1100937720;
        if ((var3 ^ var2) != -1100937720) {
            int var10000 = (1231029373 ^ var2) + -820632040;
        }

        return var0.equals(var1);
    }

    private static boolean id_6366(class_746 var0) {
        int var1 = -567789601;
        var1 = Integer.rotateLeft(var1 * -565427527, 9) ^ -621789703;
        int var2 = var1 ^ -24289891;
        if ((var2 ^ var1) != -24289891) {
            int var10000 = (547711554 ^ var1) + 1569087132;
        }

        return var0.method_5799();
    }

    private static double id_9877(long var0) {
        int var2 = -163678719;
        var2 = Integer.rotateLeft(var2 * 291950223, 9) ^ -1298798656;
        var2 = Integer.rotateLeft((int)var0 ^ var2, 15);
        int var3 = var2 ^ -1405314286;
        if ((var3 ^ var2) != -1405314286) {
            int var10000 = (1510141203 ^ var2) - -1770394442;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] id_9886(String var0) {
        int var5 = -1043014528;
        var5 = Integer.rotateLeft(var5 * -278997347, 25) ^ -832018167;
        int var6 = var5 ^ 364137476;
        if ((var6 ^ var5) != 364137476) {
            int var10000 = (-731869052 ^ var5) - 261388405;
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

    private static int id_9884(String var0) {
        int var1 = -2023021889;
        var1 = Integer.rotateLeft(var1 * 1171316737, 4) ^ 1623240785;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1577677043;
        if ((var2 ^ var1) != 1577677043) {
            int var10000 = (-647867828 ^ var1) + -1658098954;
        }

        return var0.hashCode();
    }

    private static String[] a9zt112p7(String var0) {
        return var0.split("\u0007\u000e", -1);
    }

    private static int id_9881(int var0) {
        int var1 = 506832702;
        var1 = Integer.rotateLeft(var1 * 68300127, 10) ^ -90716226;
        int var2 = var1 ^ 510732484;
        if ((var2 ^ var1) != 510732484) {
            int var10000 = (4493306 ^ var1) - 852993932;
        }

        return Integer.reverse(var0);
    }

    private static float id_9878(int var0) {
        int var1 = 892281614;
        var1 = Integer.rotateLeft(var1 * 1796799285, 12) ^ 1679945105;
        int var2 = var1 ^ -823680577;
        if ((var2 ^ var1) != -823680577) {
            int var10000 = (-70745423 ^ var1) + 1032871755;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String id_9888(String var0, int var1, int var2, int var3) {
        int var4 = id_8488.id_9867(-678895705);
        var4 = var2 ^ var4;
        var4 = Integer.rotateRight(var3 ^ var4, 14);
        int var5 = var4 ^ -391363080;
        if ((var5 ^ var4) != -391363080) {
            int var10000 = (Integer.rotateRight(1059363423 ^ var4, 10) - -1446227780) * 1059363423;
        }

        return id_8532(var0, var1, var2, var3);
    }
}
