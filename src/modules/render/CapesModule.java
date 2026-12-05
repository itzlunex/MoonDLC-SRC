package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_10055;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1060;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import net.minecraft.class_8685.class_7920;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Capes", category = ModuleCategory.Cls_213, desc = "Selects and smoothly animates player capes")
public class CapesModule extends ModuleBase {
    private static class_2960 id_10526 = class_2960.method_60655("moondlc", "capes/client");
    private static final int id_6841 = 17;
    private static final long id_10527 = 15000000000L;
    private static final Map<String, class_2960> id_10220 = new java.util.HashMap<>();
    private static CapesModule id_10528;
    private final Cls_575 Cls_618 = new Cls_575(this, "Cape");
    private final Cls_019 id_1351 = new Cls_019(this, "Targets");
    private final Cls_658 id_6692 = new Cls_658(this.id_1351, "Self").id_0577();
    private final Cls_658 id_10529 = new Cls_658(this.id_1351, "Friends");
    private final Cls_658 id_4010 = new Cls_658(this.id_1351, "Enemies");
    private final Cls_214 id_7400 = new Cls_214(this, "Elytra").id_0305(false);
    private final Cls_214 id_10530 = new Cls_214(this, "Wave Cape").id_0305(true);
    private final Cls_366 id_5428 = new Cls_366(this, "Wave Strength", this::id_10531)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1604557998 ^ -1604817070, 12)))
        .id_0156(Float.intBitsToFloat(542069746 ^ 495165247))
        .id_0157(Float.intBitsToFloat(-699020896 - -1773601581));
    private final Cls_366 id_10532 = new Cls_366(this, "Wave Speed", this::id_9506)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-2103086998 ^ -2059046806, 3)))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(634062369 ^ 566429217, 4)))
        .id_0156(Float.intBitsToFloat(-758785856 ^ -284617715))
        .id_0157(Float.intBitsToFloat(-1220242147 ^ -2002586757));
    private final Cls_366 id_10533 = new Cls_366(this, "Wave S".concat("moothness"), this::id_10534)
        .id_0154(Float.intBitsToFloat(958740163 - -119195965))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(382614174 ^ 2127444622, 26)))
        .id_0156(Float.intBitsToFloat(Integer.reverse(1905232531) ^ -162401906))
        .id_0157(Float.intBitsToFloat(269264680 + 824400088));
    private final Map<Integer, Cls_568> id_9100 = new HashMap<>();
    private class_1043 id_0235;
    private static final int id_10535 = 1369772023;
    private static final int id_9614 = 801273334;
    private static final int id_10536 = 1442887443;
    private static final int id_10537 = 1254634280;
    private static final int a7leoy4fke5n = 686253490;
    private static final int ch3shvmylhysl = 768527026;

    public CapesModule() {
        id_10528 = this;
        new Cls_743(this.Cls_618, "Client").id_1416();
        new Cls_743(this.Cls_618, "Vanilla");

        for (String var2 : id_10220.keySet()) {
            new Cls_743(this.Cls_618, var2);
        }
    }



    @Override
    public void nc() {
        int var3 = 0;
        int var1 = -1820808346;
        var1 = Integer.rotateLeft(var1 * 303943805, 5) ^ 1143867886;
        int var2 = (var1 ^ 785338041 ^ 716566514) + 716566514;

        while (true) {
            switch (var2 - 716566514 ^ 716566514 ^ var1) {
                case 785338040:
                    int var53 = (Integer.rotateLeft(-1920706672 ^ var1, 4) + 660879787) * -1920706671;
                    if (id_10539(mc) != null) {
                        var2 = (int)((var1 ^ 210730512 ^ 716566514) + 716566514 ^ 8920514112309706418L ^ 8920514112309706418L);
                        var53 = Integer.rotateRight(1580375047 ^ var1, 14) - 1820230676;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 785338043 ^ 716566514) + 716566514));
                        var3--;
                    } else {
                        var53 = (int)(-2500987340839644048L ^ var1 ^ -7496347468623898812L);
                        var2 = (var1 ^ 785338042 ^ 716566514) + 716566514 ^ 2139742282 ^ 2139742282;
                        var3 += 4;
                    }
                    break;
                case 785338041:
                    int var51 = (Integer.rotateLeft(1434810064 ^ var1, 13) + 1602683499) * 1434810065;
                    if (this.id_0235 == null) {
                        try {
                            var3--;
                            if ((-8102532803181104879L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (var1 ^ 785338042 ^ 716566514) + 716566514;
                        } catch (IllegalStateException var4) {
                            var2 = (var1 ^ 785338042 ^ 716566514) + 716566514 + -1323264006 - -1323264006;
                        }
                    } else {
                        var2 = (var1 ^ 785338040 ^ 716566514) + 716566514 + 1958215990 - 1958215990;
                        var51 = (Integer.rotateLeft(-864188932 ^ var1, 12) - -946808641) * -864188931;
                        var3 += 5;
                    }
                    break;
                case 785338042:
                    int var50 = (Integer.rotateRight(1475281755 ^ var1, 13) + -1437661376) * 1475281755;
                    this.id_0235 = null;
                    this.id_9100.clear();
                    return;
                case 785338043:
                    int var49 = (Integer.rotateRight(1219984762 ^ var1, 12) + -761933567) * 1219984763;
                    mc.method_1531().method_4615(id_10526);

                    try {
                        var3 += 3;
                        if ((8412742961834226477L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (int)((var1 ^ 785338042 ^ 716566514) + 716566514 ^ -2288259188019287721L ^ -2288259188019287721L);
                    } catch (IllegalStateException var5) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 785338042 ^ 716566514) + 716566514));
                    }

                    var3 += 2;
                    break;
                case 785338044:
                    int var48 = Integer.rotateRight(-305082258 ^ var1, 16) - -794370931;
                    var2 = (var1 ^ 785338041 ^ 716566514) + 716566514;
                    break;
                case 785338045:
                    int var45 = Integer.rotateRight(1022452230 ^ var1, 10) - 1704492533;
                    var2 = (var1 ^ -1004884326 ^ 716566514) + 716566514 + 19417684 - 19417684;
                    var45 = (Integer.rotateRight(-1500317254 ^ var1, 7) + 808049857) * -1500317253;
                    var2 = (var1 ^ -1779916302 ^ 716566514) + 716566514 ^ -2133514394 ^ -2133514394;
                    var45 = (Integer.rotateLeft(1680472788 ^ var1, 15) - 628293351) * 1680472789;
                    var2 = (int)((var1 ^ 785338041 ^ 716566514) + 716566514 ^ 5510947608765490936L ^ 5510947608765490936L);
                    break;
                case 785338046:
                    int var42 = (Integer.rotateLeft(1122261116 ^ var1, 11) - 503600703) * 1122261117;
                    var2 = (var1 ^ 496792145 ^ 716566514) + 716566514 + -1287370327 - -1287370327;
                    var42 = (Integer.rotateLeft(-1538292079 ^ var1, 7) + -369169718) * -1538292079;
                    var42 = (int)(7421132480844196687L ^ var1 ^ -6041434751658008533L);
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 785338041 ^ 716566514) + 716566514));
                    var3 += 3;
                    break;
                case 785338047:
                    int var40 = Integer.rotateLeft(810162440 ^ var1, 9) + -581523661;
                    var2 = (var1 ^ 477373103 ^ 716566514) + 716566514;
                    var40 = (Integer.rotateRight(-342181166 ^ var1, 16) + -1944437079) * -342181165;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 785338041 ^ 716566514) + 716566514));
                    var3 -= 3;
                    break;
                case 785338048:
                    int var36 = (Integer.rotateRight(1714778231 ^ var1, 15) - 1691762084) * 1714778231;
                    var2 = (var1 ^ 1668820357 ^ 716566514) + 716566514 ^ -2033637083 ^ -2033637083;
                    var36 = Integer.rotateLeft(1808343269 ^ var1, 16) - 297310966;
                    var36 = (int)(-6234232200131974321L ^ var1 ^ -2251655665225760986L);
                    var2 = (var1 ^ 785338041 ^ 716566514) + 716566514 ^ -726974327 ^ -726974327;
                    var36 = Integer.rotateRight(-1442696822 ^ var1, 8) + -1700684047;
                    break;
                case 785338049:
                    int var30 = Integer.rotateLeft(525016517 ^ var1, 6) - -831112682;
                    var30 = (int)(-2451730643724997809L ^ var1 ^ -7313701646390258142L);
                    var2 = (var1 ^ 660826423 ^ 716566514) + 716566514 ^ 1969081082 ^ 1969081082;
                    var30 = (Integer.rotateLeft(2020407349 ^ var1, 18) - -1718637146) * 2020407349;
                    var30 = (int)(-4981449544797197489L ^ var1 ^ 5863830863295862893L);
                    var30 = (int)(-380575991587206352L ^ var1 ^ 2683330081136728254L);
                    var2 = (var1 ^ 438281414 ^ 716566514) + 716566514;
                    var30 = (int)(3500507538937299817L ^ var1 ^ 7452898202144328953L);
                    var2 = (var1 ^ 785338041 ^ 716566514) + 716566514;
                    var3 += 4;
                    break;
                case 785338050:
                    int var26 = Integer.rotateLeft(-855031615 ^ var1, 12) + -662931814;
                    var26 = (int)(1133762497981246287L ^ var1 ^ 2344267754505876134L);
                    var2 = (var1 ^ -1104349133 ^ 716566514) + 716566514 ^ -2085957396 ^ -2085957396;
                    var26 = Integer.rotateRight(1147477099 ^ var1, 11) + 1285296176;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ -1431137083 ^ 716566514) + 716566514));
                    var26 = (Integer.rotateLeft(-1800466472 ^ var1, 5) + 93358691) * -1800466471;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 785338041 ^ 716566514) + 716566514));
                    break;
                case 785338051:
                    int var24 = (Integer.rotateLeft(-1197074768 ^ var1, 10) + 1618632331) * -1197074767;
                    var2 = (var1 ^ -829394510 ^ 716566514) + 716566514 + -1494576121 - -1494576121;
                    var24 = Integer.rotateLeft(538892 ^ var1, 3) - 89950127;
                    var2 = (var1 ^ 785338041 ^ 716566514) + 716566514 ^ 883225436 ^ 883225436;
                    var3 -= 2;
                    break;
                case 785338052:
                    int var21 = Integer.rotateRight(53579847 ^ var1, 3) - 1734219732;
                    var2 = (var1 ^ 7431640 ^ 716566514) + 716566514 ^ 104171367 ^ 104171367;
                    var21 = Integer.rotateLeft(475459909 ^ var1, 6) - 1927599766;
                    var21 = (int)(-2385676932930540721L ^ var1 ^ 4864031746019561497L);
                    var2 = (var1 ^ 785338041 ^ 716566514) + 716566514 ^ 2112110085 ^ 2112110085;
                    var3++;
                    break;
                case 785338053:
                    int var19 = Integer.rotateRight(753794470 ^ var1, 8) - 1966036565;
                    var19 = (int)(-5469359950008256068L ^ var1 ^ 2397079071182734816L);
                    var2 = (int)((var1 ^ 785338041 ^ 716566514) + 716566514 ^ -340766529495855514L ^ -340766529495855514L);
                    var3 += 4;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-1756186049 ^ var1, 5) - 1466051804) * -1756186049;
                    var2 = (int)((var1 ^ 785338041 ^ 716566514) + 716566514 ^ -632941338767553470L ^ -632941338767553470L);
            }
        }
    }

    private static void id_2669(Map var0, String var1, String var2) {
        int var3 = Cls_106.id_2223(-516369433);
        int var4 = var3 ^ -162225528;
        if ((var4 ^ var3) != -162225528) {
            int var10000 = Integer.rotateRight(392982895 ^ var3, 5) - -629187668;
        }

        id_3872(var0, var1, var2);
    }

    private static String id_7848(String var0, int var1, int var2, int var3) {
        int var4 = -1788431328;
        var4 = Integer.rotateLeft(var4 * -1980872491, 14) ^ 1558433514;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 3);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1458260990;
        if ((var5 ^ var4) != -1458260990) {
            int var10000 = (1014104098 ^ var4) - -380544398;
        }

        return id_6920(var0, var1, var2, var3);
    }

    public boolean id_7282(class_10055 var1) {
        return this.id_0007()
            && this.id_10530.id_0179()
            && var1 != null
            && !var1.field_53333
            && var1.field_53532
            && var1.field_53520 != null
            && var1.field_53520.comp_1627() != null
            && this.id_9100.containsKey(var1.field_53528);
    }

    private static int id_10540(int var0, int var1) {
        int var2 = 1562640324;
        var2 = Integer.rotateLeft(var2 * -1131145297, 28) ^ -1977964538;
        var2 = var0 ^ var2;
        int var3 = var2 ^ 1910350690;
        if ((var3 ^ var2) != 1910350690) {
            int var10000 = (754867366 ^ var2) + 970643525;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] id_4556(String var0) {
        int var5 = Cls_106.id_2223(-139305420);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 56154157;
        if ((var6 ^ var5) != 56154157) {
            int var10000 = (Integer.rotateLeft(-185956839 ^ var5, 17) + -1396450238) * -185956839;
            var10000 = (int)(3915924011750845263L ^ var5 ^ -5964873557992685215L);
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

    public boolean id_7030(class_4587 var1, class_4597 var2, int var3, class_10055 var4) {
        return Cls_150.id_2900(this, var1, var2, var3, var4);
    }

    private static int Cls_633(int var0, int var1) {
        int var2 = Cls_106.id_2223(704337959);
        var2 = Integer.rotateRight(var1 ^ var2, 16);
        int var3 = var2 ^ -607655423;
        if ((var3 ^ var2) != -607655423) {
            int var10000 = Integer.rotateRight(-230903258 ^ var2, 17) - 1505178069;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public class_8685 id_10197(class_8685 var1, GameProfile var2) {
        int var5 = 1370800408;
        var5 = Integer.rotateLeft(var5 * -1877907805, 27) ^ 277965379;
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 17);
        var5 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var5, 22);
        int var6 = var5 ^ -556751930;
        if ((var6 ^ var5) != -556751930) {
            int var10000 = (-1889246498 ^ var5) + 287178794;
        }

        if (id_10541(this) && var1 != null && var2 != null && id_10542(this, var2)) {
            class_2960 var3;
            if (this.Cls_618.id_1907("Vanilla")) {
                var3 = id_5812(var1);
            } else if (this.Cls_618.id_1907("Client")) {
                var3 = this.id_10543();
            } else {
                var3 = (class_2960)id_10220.get(this.Cls_618.id_0343().getName());
            }

            if (var3 == null) {
                return var1;
            }

            class_2960 var4 = id_10544(this.id_7400)
                ? var3
                : (
                    var1.comp_1628() != null
                        ? var1.comp_1628()
                        : id_10545(
                            id_10546(
                                    "Ì©\ufdeb\ude83ë¾ é¡´ç¤€å¯Šã“«á—š\uf643í½ë€¸é‹çŽžæ²¾",
                                    Integer.rotateLeft(-48809735 ^ -713341022, 23),
                                    id_10547(502644080) ^ 1522592074,
                                    Integer.rotateLeft(1937612771 ^ -50308790, 28)
                                )
                                .concat("/equipment/win")
                                .concat("gs/elytra.png")
                        )
                );
            return new class_8685(var1.comp_1626(), var1.comp_1911(), var3, var4, id_10396(var1), var1.comp_1630());
        } else {
            return var1;
        }
    }

    private boolean id_9506() {
        int var1 = -1946957452;
        var1 = Integer.rotateLeft(var1 * 971629723, 23) ^ -1520603781;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -190156776;
        if ((var2 ^ var1) != -190156776) {
            int var10000 = (2136586604 ^ var1) + -1015913065;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_10530.id_0179();
    }

    private static String id_8122(String var0, int var1, int var2, int var3) {
        int var4 = 2023911058;
        var4 = Integer.rotateLeft(var4 * 1545238435, 4) ^ -1271992742;
        var4 = var1 ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 13);
        int var5 = var4 ^ -560125904;
        if ((var5 ^ var4) != -560125904) {
            int var10000 = (-1505802590 ^ var4) - -35754661;
        }

        return id_6920(var0, var1, var2, var3);
    }

    private static CallSite id_9687(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -794016556;
            var15 = Integer.rotateLeft(var15 * 1774553089, 6) ^ -1565470076;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = var5 ^ var15;
            int var16 = var15 ^ 153821776;
            if ((var16 ^ var15) != 153821776) {
                int var10000 = (-645437820 ^ var15) + 2607412;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_10536 ^ var1.hashCode()) + var5 + id_10537 + var8 ^ id_10536, 5) + id_10537);
            }

            String[] var9 = id_4556(new String(var7));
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

    private static int id_1270(int var0) {
        int var1 = 1592896117;
        var1 = Integer.rotateLeft(var1 * 1899939513, 16) ^ 953789182;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 816338362;
        if ((var2 ^ var1) != 816338362) {
            int var10000 = (1851391951 ^ var1) + 758286394;
        }

        return Integer.reverse(var0);
    }

    public Cls_568 id_2518(int var1) {
        int var2 = 1573326013;
        var2 = Integer.rotateLeft(var2 * -440315491, 3) ^ -946324110;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 4);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 871130973;
        if ((var3 ^ var2) != 871130973) {
            int var10000 = (1848339424 ^ var2) + 1114241486;
        }

        return (Cls_568)this.id_9100.get(var1);
    }

    public void id_1018(class_742 var1, class_10055 var2, float var3) {
        if (this.id_0007()
            && this.id_10530.id_0179()
            && var1 != null
            && var2 != null
            && var2.field_53520 != null
            && var2.field_53520.comp_1627() != null
            && this.id_10548(var1.method_7334())) {
            long var4 = System.nanoTime();
            Cls_568 var6 = this.id_9100.computeIfAbsent(var2.field_53528, var3x -> CapesModule.id_10549(var1, var4, var3x));
            var6.id_9140(var3, var4);
            var6.id_9141(var1, this.id_5428.id_0175(), this.id_10532.id_0175(), this.id_10533.id_0175());
            if (this.id_9100.size() > 256) {
                this.id_9100.entrySet().removeIf(entry -> CapesModule.id_10550(var4, entry));
            }
        } else {
            if (var2 != null) {
                this.id_9100.remove(var2.field_53528);
            }
        }
    }

    private static String id_8851(String var0, int var1, int var2, int var3) {
        int var4 = -1932512736;
        var4 = Integer.rotateLeft(var4 * 1162367745, 8) ^ 1242689510;
        var4 = Integer.rotateLeft(var2 ^ var4, 25);
        var4 = Integer.rotateRight(var3 ^ var4, 2);
        int var5 = var4 ^ -90911772;
        if ((var5 ^ var4) != -90911772) {
            int var10000 = (1984231876 ^ var4) + 838810786;
        }

        return id_6920(var0, var1, var2, var3);
    }

    private boolean id_10534() {
        int var1 = 642614247;
        var1 = Integer.rotateLeft(var1 * 431042425, 11) ^ 1941845559;
        int var2 = var1 ^ 1441049977;
        if ((var2 ^ var1) != 1441049977) {
            int var10000 = (1940467358 ^ var1) - 1633324060;
        }

        return !this.id_10530.id_0179();
    }

    private boolean id_10531() {
        try {
            int var1 = 665892378;
            var1 = Integer.rotateLeft(var1 * 117827637, 17) ^ -116679379;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1161395171;
            if ((var2 ^ var1) != -1161395171) {
                int var10000 = (-1653198329 ^ var1) - 1892016062;
            }

            if ((592 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_10530.id_0179();
        }
    }

    private static CallSite mh04oepw82(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ a7leoy4fke5n ^ var1.hashCode() ^ var5 + ch3shvmylhysl ^ var8 * -236974737 ^ a7leoy4fke5n, 12)
                        ^ ch3shvmylhysl
                );
            }

            String[] var9 = xawaqm89(new String(var7));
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

    public static CapesModule id_2331() {
        int var0 = Cls_106.id_2223(-2034541671);
        int var1 = var0 ^ 170600981;
        if ((var1 ^ var0) != 170600981) {
            int var10000 = Integer.rotateLeft(-1936690804 ^ var0, 4) - 165371695;
        }

        return id_10528;
    }

    private static boolean id_10550(long var0, Entry var2) {
        return var0 - ((Cls_568)var2.getValue()).id_9133 > 15000000000L;
    }

    private boolean id_10548(GameProfile var1) {
        int var6 = -1479354046;
        var6 = Integer.rotateLeft(var6 * 1365956553, 25) ^ 840444430;
        var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 16);
        int var7 = var6 ^ 1782795898;
        if ((var7 ^ var6) != 1782795898) {
            int var10000 = (-846096584 ^ var6) + -943926331;
        }

        boolean var2 = mc.method_52701(var1.getId());
        String var3 = id_10551(var1);
        boolean var4 = var3 != null && id_6064(Moondlc.getInstance()).id_0177(var3);
        boolean var5 = !var2 && !var4;
        return var2 && this.id_6692.id_0525() || var4 && this.id_10529.id_0525() || var5 && this.id_4010.id_0525();
    }

    private class_2960 id_10543() {
        int var4 = -1120552114;
        var4 = Integer.rotateLeft(var4 * -303178197, 3) ^ -1615712575;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 29);
        int var5 = var4 ^ -1200454574;
        if ((var5 ^ var4) != -1200454574) {
            int var10000 = (88555292 ^ var4) - -1497641200;
        }

        if (this.id_0235 != null) {
            return id_10526;
        }

        try (InputStream var1 = CapesModule.class.getResourceAsStream("/assets/moondlc/textures/m0vy/2p/2pud0th4inazv.png")) {
            if (var1 == null) {
                Moondlc.id_0872
                    .error(
                        id_10553("Client cape", id_6920("è¹­çƒªåŽŽãŠ¼á•¥\uf417í›ë§­é£…ç­Ÿå©°", id_10554(42809173) ^ -1071338303, 1383350147 ^ -1229608470, id_10540(-61489898 ^ -2122223843, 27)))
                            .concat(" missing from ")
                            .concat("mod resources")
                    );
                return null;
            } else {
                class_1011 var2 = id_10555(var1);
                this.id_0235 = new class_1043(var2);
                mc.method_1531().method_4616(id_10526, this.id_0235);
                return id_10526;
            }
        } catch (Exception var8) {
            Moondlc.id_0872.error(id_10556("Failed to load c", "lient cape texture"), var8);
            return null;
        }
    }

    private static Cls_568 id_10549(class_742 var0, long var1, Integer var3) {
        return new Cls_568(var0.field_6012, var1);
    }

    private static Map id_10538() {
        int var1 = -1758966806;
        var1 = Integer.rotateLeft(var1 * 63869155, 8) ^ -782018694;
        int var2 = var1 ^ 1824449937;
        if ((var2 ^ var1) != 1824449937) {
            int var10000 = (-74011013 ^ var1) - 686491328;
        }

        LinkedHashMap var0 = new LinkedHashMap();
        id_3872(
            var0,
            id_6920("ê¾ å…·ç‰ƒá°ã“­í—¿", Integer.reverse(1908307468) ^ 1381254645, 2064321259 ^ -19712050, id_7822(1077798207 ^ 1324716260, 24))
                .concat(id_2850("æ®°é•£ë˜‘íœ¡\uf0e7á†ƒãŸå±ºç´„é»œ", -674531804 + 722444557, 2137520778 ^ 1010860406, Cls_633(170507128 ^ 392132810, 10))),
            "15th_anni".concat("versary")
        );
        id_2669(var0, "Bacon", "bacon");
        id_3872(var0, id_6920("ã­ºì–‚\ue6ecèŸ…ê€Œä…³æŽ«à²„", Integer.rotateLeft(1040676965 ^ -1068598399, 26), id_1270(1492405591) ^ -905072330, 681699819 - 1301487990), "birthday");
        id_3872(var0, id_7564("Cherry Bl", "ossom"), "cherry_blossom");
        id_3872(var0, id_6920("\uf2ecà°“â½«ä¹‡æ¦Ÿè£´", -1834599713 - -65527166, Integer.rotateLeft(64682552 ^ -469929162, 29), Cls_111(131902247 ^ 447375509, 10)), "cobalt");
        id_3872(var0, "Common", "common");
        id_3872(var0, "Danny ".concat("Bstyle"), "danny_bstyle");
        id_3872(var0, "Followers", "followers");
        id_3872(var0, "Home", "home");
        id_3872(var0, "MCC 15th".concat(" Year"), "mcc_1".concat("5th_years"));
        id_3872(var0, "Menace", "menace");
        id_3872(var0, "Migrator", "migrator");
        id_3872(var0, "Millionth Customer", "millionth".concat("_customer"));
        id_3872(var0, "Minecon 2011", "minecon_2011");
        id_3872(var0, "Mine".concat("con 2012"), "mineco".concat("n_2012"));
        id_3872(var0, "Minecon 2013", "mineco".concat("n_2013"));
        id_3872(var0, "Minecon 2014", "mine".concat("con_2014"));
        id_3872(var0, "Minecon 2015", "mine".concat("con_2015"));
        id_3872(var0, "Minecon 2016", "minecon_2016");
        id_3872(var0, "Mine".concat("con 2017"), "minec".concat("on_2017"));
        id_3872(var0, "Minecon 2018", "minec".concat("on_2018"));
        id_3872(var0, "Minec".concat("on 2019"), "minecon".concat("_2019"));
        id_3872(var0, "Minecraft E".concat("xperience"), "minecraft_".concat("experience"));
        id_3872(var0, "Mojang", "mojang");
        id_3872(var0, "Mojang C".concat("lassic"), "mojang_old");
        id_3872(var0, "Mojang St".concat("udios"), "mojang_s".concat("tudios"));
        id_3872(var0, "Mojira".concat(" Moderator"), "mojira_moderator");
        id_3872(var0, "New Years 2010", "new_ye".concat("ars_2010"));
        id_3872(var0, "New Year".concat("s 2011"), "new_years_2011");
        id_3872(var0, "Office", "office");
        id_3872(var0, "Pancake", "pancake");
        id_3872(var0, "Prismarine", "prismarine");
        id_3872(var0, "Purple H".concat("eart"), "purpl".concat("e_heart"));
        id_3872(var0, "Realms", "realms_new");
        id_3872(var0, "Realms Classic", "realms_old");
        id_3872(var0, "Scrolls", "scrolls");
        id_3872(var0, "Snowman", "snowman");
        id_3872(var0, "Spade", "spade");
        id_3872(var0, "Translator", "translator");
        id_3872(var0, "Turtle", "turtle");
        id_3872(var0, "Valentine", "valentine");
        id_3872(var0, "Yearn", "yearn");
        return Collections.unmodifiableMap(var0);
    }

    private static Cls_769 id_6064(Moondlc var0) {
        int var1 = 2101267455;
        var1 = Integer.rotateLeft(var1 * -311647187, 10) ^ -1037390929;
        int var2 = var1 ^ -1642259936;
        if ((var2 ^ var1) != -1642259936) {
            int var10000 = (-484191777 ^ var1) + 592595830;
        }

        return var0.getFriendManager();
    }

    private static String id_10557(String var0, int var1, int var2, int var3) {
        int var4 = 433836238;
        var4 = Integer.rotateLeft(var4 * 440013507, 20) ^ -1993265757;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -2131484866;
        if ((var5 ^ var4) != -2131484866) {
            int var10000 = (-1724919824 ^ var4) - 1801507103;
        }

        return id_6920(var0, var1, var2, var3);
    }

    private static class_1011 id_10555(InputStream var0) {
        int var1 = 718752917;
        var1 = Integer.rotateLeft(var1 * -34520937, 14) ^ -562055315;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 579657150;
        if ((var2 ^ var1) != 579657150) {
            int var10000 = (140218667 ^ var1) + 1530478425;
        }

        try {
            return class_1011.method_4309(var0);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static String id_10551(GameProfile var0) {
        int var1 = 585552368;
        var1 = Integer.rotateLeft(var1 * 306552279, 13) ^ -628761372;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ 824680562;
        if ((var2 ^ var1) != 824680562) {
            int var10000 = (331444610 ^ var1) - 1690587470;
        }

        return var0.getName();
    }

    private static int id_10547(int var0) {
        int var1 = Cls_106.id_2223(-1873153894);
        int var2 = var1 ^ 650624962;
        if ((var2 ^ var1) != 650624962) {
            int var10000 = (Integer.rotateLeft(-1231138984 ^ var1, 9) + 562641635) * -1231138983;
        }

        return Integer.reverse(var0);
    }

    private static String id_2850(String var0, int var1, int var2, int var3) {
        int var4 = 180962911;
        var4 = Integer.rotateLeft(var4 * 1956396595, 24) ^ 1592437390;
        var4 = Integer.rotateLeft(var1 ^ var4, 17);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -771365734;
        if ((var5 ^ var4) != -771365734) {
            int var10000 = (-657677627 ^ var4) + 1508369090;
        }

        return id_6920(var0, var1, var2, var3);
    }

    private static int id_10554(int var0) {
        int var1 = 1359183973;
        var1 = Integer.rotateLeft(var1 * -1336370897, 5) ^ -1040333821;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -160077315;
        if ((var2 ^ var1) != -160077315) {
            int var10000 = (-1485379176 ^ var1) - 2049954153;
        }

        return Integer.reverse(var0);
    }

    private static String id_10558(String var0, int var1, int var2, int var3) {
        int var4 = -1778184822;
        var4 = Integer.rotateLeft(var4 * 1680644747, 26) ^ -347408665;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -2048502903;
        if ((var5 ^ var4) != -2048502903) {
            int var10000 = (333798915 ^ var4) - 439379593;
        }

        return id_6920(var0, var1, var2, var3);
    }

    private static String id_10553(String var0, String var1) {
        int var2 = 554426807;
        var2 = Integer.rotateLeft(var2 * 348506347, 8) ^ 2029366173;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 2);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 21);
        int var3 = var2 ^ 1814433319;
        if ((var3 ^ var2) != 1814433319) {
            int var10000 = (1294856080 ^ var2) + -157509562;
        }

        return var0.concat(var1);
    }

    private static int id_7822(int var0, int var1) {
        int var2 = Cls_106.id_2223(287448638);
        int var3 = var2 ^ -426811016;
        if ((var3 ^ var2) != -426811016) {
            int var10000 = Integer.rotateRight(-139624634 ^ var2, 17) - 39848117;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10556(String var0, String var1) {
        int var2 = -235017360;
        var2 = Integer.rotateLeft(var2 * 961373065, 5) ^ -652814975;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -200932390;
        if ((var3 ^ var2) != -200932390) {
            int var10000 = (100395178 ^ var2) - 23684766;
        }

        return var0.concat(var1);
    }

    private static class_2960 id_10545(String var0) {
        int var1 = 295248822;
        var1 = Integer.rotateLeft(var1 * -1156677003, 22) ^ -1109773424;
        int var2 = var1 ^ 2066926431;
        if ((var2 ^ var1) != 2066926431) {
            int var10000 = (1789651177 ^ var1) + 1062106490;
        }

        return class_2960.method_60656(var0);
    }

    private static boolean id_10544(Cls_214 var0) {
        int var1 = Cls_106.id_2223(-427826446);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 114265671;
        if ((var2 ^ var1) != 114265671) {
            int var10000 = (Integer.rotateLeft(-525308747 ^ var1, 15) - 968542502) * -525308747;
            var10000 = (int)(2450735037282577231L ^ var1 ^ 8674077030775122388L);
        }

        return var0.id_0179();
    }

    private static class_1060 id_10539(class_310 var0) {
        int var1 = -1322550966;
        var1 = Integer.rotateLeft(var1 * 485301265, 4) ^ 629845242;
        int var2 = var1 ^ 597101827;
        if ((var2 ^ var1) != 597101827) {
            int var10000 = (-1833143223 ^ var1) - 246922191;
        }

        return var0.method_1531();
    }

    private static class_2960 id_5812(class_8685 var0) {
        int var1 = -256067836;
        var1 = Integer.rotateLeft(var1 * 1690615291, 22) ^ -2059819090;
        int var2 = var1 ^ -702079769;
        if ((var2 ^ var1) != -702079769) {
            int var10000 = (647736291 ^ var1) + -1536430984;
        }

        return var0.comp_1627();
    }

    private static int Cls_111(int var0, int var1) {
        int var2 = 809125101;
        var2 = Integer.rotateLeft(var2 * -1318678317, 22) ^ -2133354855;
        var2 = Integer.rotateRight(var0 ^ var2, 14);
        var2 = Integer.rotateLeft(var1 ^ var2, 8);
        int var3 = var2 ^ 1037279660;
        if ((var3 ^ var2) != 1037279660) {
            int var10000 = (233432385 ^ var2) + -1343934741;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_6920(String var0, int var1, int var2, int var3) {
        int var6 = Cls_106.id_2223(647543371);
        var6 = var1 ^ var6;
        var6 = Integer.rotateLeft(var3 ^ var6, 11);
        int var7 = var6 ^ -51555173;
        if ((var7 ^ var6) != -51555173) {
            int var10000 = (Integer.rotateLeft(-629805360 ^ var6, 14) + 2024114795) * -629805359;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 430731550 ^ var2 - var5) + id_9614, 11) ^ id_10535 + var5 * 392093997);
        }

        return new String(var4);
    }

    private static boolean id_10541(CapesModule var0) {
        int var1 = 446666982;
        var1 = Integer.rotateLeft(var1 * -1219691669, 8) ^ -714761823;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ -580761684;
        if ((var2 ^ var1) != -580761684) {
            int var10000 = (-939663542 ^ var1) - 872639936;
        }

        return var0.id_0007();
    }

    private static String id_10546(String var0, int var1, int var2, int var3) {
        int var4 = Cls_106.id_2223(-1391974880);
        var4 = Integer.rotateLeft(var1 ^ var4, 14);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1531255428;
        if ((var5 ^ var4) != -1531255428) {
            int var10000 = (Integer.rotateLeft(162710364 ^ var4, 4) - 822298463) * 162710365;
        }

        return id_6920(var0, var1, var2, var3);
    }

    private static class_7920 id_10396(class_8685 var0) {
        int var1 = 231208718;
        var1 = Integer.rotateLeft(var1 * 1417025871, 3) ^ 374837237;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ 1516631817;
        if ((var2 ^ var1) != 1516631817) {
            int var10000 = (1470234631 ^ var1) - -1336841223;
        }

        return var0.comp_1629();
    }

    private static void id_3872(Map var0, String var1, String var2) {
        int var3 = 100287062;
        var3 = Integer.rotateLeft(var3 * -1811215937, 24) ^ 416967714;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ 808047690;
        if ((var4 ^ var3) != 808047690) {
            int var10000 = (903058972 ^ var3) - 912406957;
        }

        var0.put(var1, class_2960.method_60655("moondlc", "textures/cape/minecraft/" + var2 + ".png"));
    }

    private static String id_10552(String var0, String var1) {
        int var2 = -726100396;
        var2 = Integer.rotateLeft(var2 * 1771866287, 18) ^ -1296439502;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1140169268;
        if ((var3 ^ var2) != -1140169268) {
            int var10000 = (1756558232 ^ var2) + -1871415986;
        }

        return var0.concat(var1);
    }

    private static String id_2287(String var0, int var1, int var2, int var3) {
        int var4 = Cls_106.id_2223(287563398);
        var4 = Integer.rotateRight(var1 ^ var4, 22);
        var4 = var3 ^ var4;
        int var5 = var4 ^ 81808761;
        if ((var5 ^ var4) != 81808761) {
            int var10000 = (Integer.rotateRight(365138943 ^ var4, 5) - -1492350180) * 365138943;
        }

        return id_6920(var0, var1, var2, var3);
    }

    private static void id_10559(Throwable var0, Throwable var1) {
        int var2 = Cls_106.id_2223(-456646698);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = var2 ^ 248933508;
        if ((var3 ^ var2) != 248933508) {
            int var10000 = (Integer.rotateRight(-367103150 ^ var2, 16) + 1577948713) * -367103149;
        }

        var0.addSuppressed(var1);
    }

    private static boolean id_10542(CapesModule var0, GameProfile var1) {
        int var2 = -1999931208;
        var2 = Integer.rotateLeft(var2 * 28601545, 23) ^ -1438257843;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 7);
        int var3 = var2 ^ 530471046;
        if ((var3 ^ var2) != 530471046) {
            int var10000 = (-1756028866 ^ var2) + -1339088362;
        }

        return var0.id_10548(var1);
    }

    private static String id_10560(String var0, int var1, int var2, int var3) {
        int var4 = -382525001;
        var4 = Integer.rotateLeft(var4 * 1114413693, 6) ^ -1613064249;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 5);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1774636891;
        if ((var5 ^ var4) != -1774636891) {
            int var10000 = (2131366162 ^ var4) + 1676604705;
        }

        return id_6920(var0, var1, var2, var3);
    }

    private static String id_7564(String var0, String var1) {
        int var2 = 1309414340;
        var2 = Integer.rotateLeft(var2 * -25534195, 13) ^ -463527304;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -193888506;
        if ((var3 ^ var2) != -193888506) {
            int var10000 = (-1166185278 ^ var2) - 1036715117;
        }

        return var0.concat(var1);
    }

    private static String[] xawaqm89(String var0) {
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
