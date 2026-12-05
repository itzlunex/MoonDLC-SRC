package us.m0vy.moondlc.m0vyguard;

import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import net.minecraft.class_1268;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.minecraft.class_745;
import net.minecraft.class_746;
import net.minecraft.class_1297.class_5529;

@ModuleInfo(name = "Fake Player", category = ModuleCategory.id_2775, desc = "Spawns a fake player for testing")
public class FakePlayerModule extends ModuleBase {
    private static final int id_4798 = 900;
    private static final int id_4799 = 800;
    private static final int id_4800 = 100;
    private final Cls_214 id_4801 = new Cls_214(this, "Copy Inve".concat("ntory")).id_0305(false);
    private final Cls_214 id_1455 = new Cls_214(this, "Record").id_0305(false);
    private final Cls_214 id_4802 = new Cls_214(this, "Play").id_0305(false);
    private final Cls_214 id_4803 = new Cls_214(this, "Auto Totem").id_0305(false);
    private final Cls_366 id_1594 = new Cls_366(this, "Totems", this::id_4804)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(788468634 ^ 1820267418))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(712510736) ^ 1236278868));
    public static class_745 id_4805;
    private final List id_4806 = new ArrayList();
    private int id_4807;
    private int id_4808;
    private int id_4809;
    private int id_4810;
    private final Cls_255<Cls_048> id_1095 = this::id_4427;
    private final Cls_255<Cls_024> Cls_548 = this::id_4811;
    private static final int id_4812 = 272153087;
    private static final int id_4197 = 217885394;
    private static final int JumpCirclesModule = -1489568581;
    private static final int id_4813 = -618118665;
    private static final int dujw15h8i4n5f = 110053606;
    private static final int y8zfd3nf = 1999129722;



    @Override
    public void nt() {
        int var2 = -648989797;
        var2 = Integer.rotateLeft(var2 * 715616019, 8) ^ -830341301;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 332407290;
        if ((var3 ^ var2) != 332407290) {
            int var10000 = (-897510815 ^ var2) - 1750033191;
        }

        if (mc != null && mc.field_1687 != null && mc.field_1724 != null) {
            GameProfile var1 = new GameProfile(id_4814(), id_4815(mc.field_1724.method_7334()));
            id_4816(var1.getProperties(), mc.field_1724.method_7334().getProperties());
            id_4805 = new class_745(mc.field_1687, var1);
            id_4805.method_5878(mc.field_1724);
            id_4817(id_4805, mc.field_1724.method_6032());
            id_4805.method_6073(mc.field_1724.method_6067());
            id_4805.field_6235 = 0;
            id_4805.field_6254 = 941038184 + -941038174;
            id_4805.method_5665(id_4818(id_4805));
            id_4805.method_5880(true);
            if (id_4819(this.id_4801)) {
                id_4820(id_4805, class_1268.field_5808, id_4821(mc.field_1724.method_6047()));
                id_4822(id_4805, class_1268.field_5810, mc.field_1724.method_6079().method_7972());
                id_4805.method_31548().method_5447(1039080646 - 1039080610, id_2897(id_4823(id_4824(mc.field_1724), Integer.reverse(-1663647485) ^ -1065129187)));
                id_2674(id_4805).method_5447(Integer.rotateLeft(-922348297 ^ -917760777, 15), id_4825(mc.field_1724.method_31548(), -502545960 - -502545997).method_7972());
                id_4826(id_4805.method_31548(), -143821676 ^ -143821646, id_4827(mc.field_1724.method_31548(), -461106504 ^ -461106530).method_7972());
                id_2983(id_4828(id_4805), 982700133 - 982700094, id_4829(mc.field_1724.method_31548().method_5438(id_4830(1805172167) ^ -474146319)));
            }

            mc.field_1687.method_53875(id_4805);
            this.id_4809 = this.id_4803.id_0179() ? Math.round(this.id_1594.id_0175()) : 0;
            this.id_4810 = 0;
            this.id_4831();
        } else {
            this.id_2790();
        }
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 1324756690;
        var1 = Integer.rotateLeft(var1 * 726845037, 21) ^ -1034222707;
        int var2 = Integer.reverse(Integer.reverse(var1 - 1166968954));

        while (true) {
            switch (var1 - var2) {
                case -2101748681:
                    int var58 = Integer.rotateRight(1106874466 ^ var1, 11) + 26614553;

                    try {
                        var3 += 2;
                        if ((6119974258313404803L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = var1 - 1166968954 ^ -1642468907 ^ -1642468907;
                    } catch (ArithmeticException var4) {
                        var2 = var1 - 1166968954 ^ -1485166108 ^ -1485166108;
                    }
                    break;
                case -1316893880:
                    int var55 = Integer.rotateLeft(71732193 ^ var1, 3) + -1998024838;
                    var55 = (int)(-4110618932391122097L ^ var1 ^ -5275822815005106119L);
                    var2 = var1 - 163063001;
                    var55 = Integer.rotateRight(-545572757 ^ var1, 14) + 340358192;
                    var2 = var1 - 1166968954;
                    var3 += 5;
                    break;
                case -1129047399:
                    int var50 = Integer.rotateLeft(-663984735 ^ var1, 14) + 964554170;
                    var50 = (int)(1936208761359493967L ^ var1 ^ 7658515314803054700L);
                    var2 = Integer.reverse(Integer.reverse(var1 - -1335549411));
                    var50 = (Integer.rotateRight(1578802974 ^ var1, 14) - 1771496413) * 1578802975;
                    var2 = var1 - 1166968954 + 1661343833 - 1661343833;
                    var50 = Integer.rotateLeft(5501601 ^ var1, 3) + 243794106;
                    var50 = (int)(-4404137134838715569L ^ var1 ^ 4920326741361698835L);
                    var3 -= 4;
                    break;
                case -1087562380:
                    int var48 = Integer.rotateLeft(815561325 ^ var1, 9) - -414158226;
                    var48 = (int)(-995625026871563441L ^ var1 ^ 6183586436839131532L);
                    this.id_4806.clear();
                    this.id_4808 = 0;
                    this.id_4807 = 0;
                    this.id_4809 = 0;
                    this.id_4810 = 0;
                    return;
                case -979140514:
                    int var45 = (Integer.rotateRight(-1485534602 ^ var1, 7) - 1266312069) * -1485534601;
                    var2 = Integer.reverse(Integer.reverse(var1 - -167146952));
                    var45 = Integer.rotateLeft(-1641682591 ^ var1, 6) + 720691706;
                    var45 = (int)(6671879834103507791L ^ var1 ^ 8343062458163336447L);
                    var2 = var1 - 1166968954;
                    var3++;
                    break;
                case -432040972:
                    int var42 = Integer.rotateLeft(1988454220 ^ var1, 17) - 1585783151;
                    var2 = (int)(var1 - 738030306 ^ -8283730158285923604L ^ -8283730158285923604L);
                    var42 = Integer.rotateLeft(-1787089279 ^ var1, 5) + 508051674;
                    var42 = (int)(6325728697229044559L ^ var1 ^ -285834427878538686L);
                    var2 = var1 - 1166968954 + -1158370629 - -1158370629;
                    var3 -= 4;
                    break;
                case -319259140:
                    int var40 = (Integer.rotateRight(507646642 ^ var1, 6) + -1369578807) * 507646643;
                    var2 = var1 - -52148465 ^ -1439485510 ^ -1439485510;
                    var40 = (Integer.rotateRight(365096278 ^ var1, 5) - -1493672795) * 365096279;
                    var2 = var1 - 1166968954;
                    var3 -= 2;
                    break;
                case -184147061:
                    int var39 = Integer.rotateRight(199697926 ^ var1, 4) - 1968912885;

                    try {
                        if ((-4491402465487033879L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (int)(var1 - 1166968954 ^ 6637123662774061956L ^ 6637123662774061956L);
                    } catch (IllegalStateException var7) {
                        var2 = (int)(var1 - 1166968954 ^ -2085232901325453307L ^ -2085232901325453307L);
                    }

                    var3++;
                    break;
                case 456825759:
                    int var37 = Integer.rotateLeft(1791729068 ^ var1, 16) - -217729265;
                    var2 = var1 - 262000405 + 1294585713 - 1294585713;
                    var37 = Integer.rotateRight(643474734 ^ var1, 7) - -1453875251;

                    try {
                        if ((8067631960910664911L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (int)(var1 - 1166968954 ^ 1532038952155818902L ^ 1532038952155818902L);
                    } catch (IllegalStateException var6) {
                        var2 = var1 - 1166968954;
                    }

                    var3 -= 2;
                    break;
                case 1073845142:
                    int var35 = Integer.rotateLeft(1992430341 ^ var1, 17) - 1709042902;
                    var35 = (int)(-5444643900606846129L ^ var1 ^ -8718824730129808080L);
                    id_4805.method_31745(class_5529.field_26998);
                    id_4805.method_36209();
                    id_4805 = null;

                    try {
                        var3--;
                        if ((982632754291966433L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = var1 - -1087562380 + 2026791092 - 2026791092;
                    } catch (UnsupportedOperationException var11) {
                        var2 = var1 - -1087562380;
                    }

                    var3--;
                    break;
                case 1166968954:
                    int var33 = Integer.rotateLeft(283151565 ^ var1, 5) - 261008398;
                    var33 = (int)(-3291529962798650545L ^ var1 ^ -5147470225625052811L);
                    if (id_4805 != null) {
                        try {
                            if ((-2201231160637036279L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = (int)(var1 - 1073845142 ^ -8103865191305042729L ^ -8103865191305042729L);
                        } catch (UnsupportedOperationException var10) {
                            var2 = (int)(var1 - 1073845142 ^ -4957667600999820919L ^ -4957667600999820919L);
                        }

                        var3 -= 2;
                    } else {
                        try {
                            var3 += 4;
                            if ((4245722013574124181L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = var1 - -1087562380 ^ 1298821203 ^ 1298821203;
                        } catch (UnsupportedOperationException var9) {
                            var2 = var1 - -1087562380 + -1747975104 - -1747975104;
                        }

                        var3 += 2;
                    }
                    break;
                case 1623509294:
                    int var28 = Integer.rotateLeft(1893171205 ^ var1, 17) - -1367990314;
                    var28 = (int)(-5592012543589291185L ^ var1 ^ -6845327285143680741L);
                    var2 = var1 - -1262110135;
                    var28 = Integer.rotateLeft(-91220628 ^ var1, 18) - 1540372303;
                    var28 = (int)(-5353664909276380356L ^ var1 ^ 1239128185457526454L);
                    var2 = var1 - 184732755;
                    var28 = (int)(6720165036957386446L ^ var1 ^ 6453318531805812564L);
                    var2 = (int)(var1 - 1166968954 ^ -1998549904829024719L ^ -1998549904829024719L);
                    var3 += 2;
                    break;
                case 1709239251:
                    int var25 = (Integer.rotateLeft(1303859376 ^ var1, 12) + 1838179467) * 1303859377;
                    var2 = var1 - -376096753;
                    var25 = (Integer.rotateLeft(-1093725195 ^ var1, 10) - 527501798) * -1093725195;
                    var25 = (int)(8970534700151270223L ^ var1 ^ -8727831929384512214L);

                    try {
                        var3 -= 4;
                        if ((1795105173634891833L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = var1 - 1166968954 ^ -243252902 ^ -243252902;
                    } catch (IllegalArgumentException var8) {
                        var2 = (int)(var1 - 1166968954 ^ -2793625545011451163L ^ -2793625545011451163L);
                    }

                    var3 += 5;
                    break;
                case 1823734545:
                    int var23 = (Integer.rotateLeft(203446353 ^ var1, 4) + 2085114122) * 203446353;
                    var23 = (int)(-3561513410911474865L ^ var1 ^ 1272411043191599348L);

                    try {
                        if ((-7848931822979619911L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = var1 - 1166968954 ^ 330947624 ^ 330947624;
                    } catch (ArithmeticException var5) {
                        var2 = Integer.reverse(Integer.reverse(var1 - 1166968954));
                    }

                    var3 -= 3;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(-915272311 ^ var1, 12) + 1764573906;
                    var10000 = (int)(846856724103359311L ^ var1 ^ -5037132034754364848L);
                    var2 = var1 - 1166968954 + -1076405574 - -1076405574;
            }
        }
    }

    private static boolean id_4816(PropertyMap var0, Multimap var1) {
        int var2 = 979912975;
        var2 = Integer.rotateLeft(var2 * 440022087, 23) ^ 408993036;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 6);
        int var3 = var2 ^ -1795553615;
        if ((var3 ^ var2) != -1795553615) {
            int var10000 = (-1366143042 ^ var2) + -907568435;
        }

        return var0.putAll(var1);
    }

    private static String[] rp8i9yl76gi(String var0) {
        return var0.split("\b\u001a", -1);
    }

    private static CallSite szdf5c5nyzkbtl(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ dujw15h8i4n5f ^ var1.hashCode() ^ var5 + y8zfd3nf ^ var8 * -100628441 ^ dujw15h8i4n5f, 11)
                        ^ y8zfd3nf
                );
            }

            String[] var9 = rp8i9yl76gi(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static int id_4830(int var0) {
        int var1 = -733026152;
        var1 = Integer.rotateLeft(var1 * -2030824049, 28) ^ -1640956745;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -320511863;
        if ((var2 ^ var1) != -320511863) {
            int var10000 = (950765585 ^ var1) - 141944373;
        }

        return Integer.reverse(var0);
    }

    private static class_1799 id_4832(class_745 var0) {
        int var1 = id_0017.id_4833(119741517);
        int var2 = var1 ^ 1332641011;
        if ((var2 ^ var1) != 1332641011) {
            int var10000 = (Integer.rotateRight(1213030590 ^ var1, 12) - -977512899) * 1213030591;
        }

        return var0.method_6079();
    }

    private static boolean id_4834(class_1657 var0) {
        int var1 = 83564844;
        var1 = Integer.rotateLeft(var1 * 635040629, 16) ^ 1983635613;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -185827315;
        if ((var2 ^ var1) != -185827315) {
            int var10000 = (-266888927 ^ var1) - -358290600;
        }

        return var0.method_6101();
    }

    private void id_4427(Cls_048 var1) {
        float var2 = 0.0F;
        int var5 = 0;
        int var3 = 990615668;
        var3 = Integer.rotateLeft(var3 * 1625320793, 18) ^ 954734154;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 23);
        int var4 = (var3 ^ 1857776946 ^ 283726956) + 283726956;

        while (true) {
            switch (var4 - 283726956 ^ 283726956 ^ var3) {
                case 1857776942:
                    int var67 = Integer.rotateRight(154533871 ^ var3, 4) - 568827180;
                    return;
                case 1857776943:
                    int var66 = (Integer.rotateRight(-884804105 ^ var3, 12) - -1585879004) * -884804105;
                    var2 = this.id_4835(mc.field_1724, false);
                    this.id_4836(var2, this.id_4837(mc.field_1724));
                    mc.field_1724.method_7350();
                    return;
                case 1857776944:
                    int var65 = (Integer.rotateLeft(1515285812 ^ var3, 14) - -197535609) * 1515285813;
                    if (id_4805 == null) {
                        try {
                            var5 -= 3;
                            if ((-1325017102652535927L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = (var3 ^ 1857776942 ^ 283726956) + 283726956 + -1341791171 - -1341791171;
                        } catch (UnsupportedOperationException var10) {
                            var4 = (var3 ^ 1857776942 ^ 283726956) + 283726956 + -1343377978 - -1343377978;
                        }

                        var5 -= 3;
                    } else {
                        try {
                            var5--;
                            if ((477580175361864805L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = (var3 ^ 1857776945 ^ 283726956) + 283726956;
                        } catch (IllegalArgumentException var9) {
                            var4 = (var3 ^ 1857776945 ^ 283726956) + 283726956 ^ 1768492288 ^ 1768492288;
                        }
                    }
                    break;
                case 1857776945:
                    int var61 = Integer.rotateRight(631325251 ^ var3, 7) + -1830509224;
                    if (var1.id_0453() != id_4805) {
                        var61 = (int)(2730005281867714046L ^ var3 ^ 2872493813024941588L);
                        var4 = (var3 ^ 1857776942 ^ 283726956) + 283726956 + 25596875 - 25596875;
                    } else {
                        var61 = (int)(6911651386293653460L ^ var3 ^ -4480736318618398201L);
                        var4 = (int)((var3 ^ -1744359205 ^ 283726956) + 283726956 ^ 3646307951470270082L ^ 3646307951470270082L);
                        var61 = (int)(3019465502624414856L ^ var3 ^ 7687682226526879263L);
                        var4 = Integer.reverse(Integer.reverse((var3 ^ 1857776943 ^ 283726956) + 283726956));
                        var5 -= 5;
                    }
                    break;
                case 1857776946:
                    int var60 = (Integer.rotateLeft(1319437020 ^ var3, 12) - -1973880865) * 1319437021;
                    if (mc.field_1724 != null) {
                        try {
                            var5 -= 4;
                            if ((-13496135344976809L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = (var3 ^ 1857776944 ^ 283726956) + 283726956 ^ 306524720 ^ 306524720;
                        } catch (ArithmeticException var8) {
                            var4 = (int)((var3 ^ 1857776944 ^ 283726956) + 283726956 ^ 31707639738457696L ^ 31707639738457696L);
                        }

                        var5 += 3;
                    } else {
                        try {
                            var5 += 4;
                            if ((-4999164634106680227L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = (int)((var3 ^ 1857776942 ^ 283726956) + 283726956 ^ -4560471801965374983L ^ -4560471801965374983L);
                        } catch (UnsupportedOperationException var7) {
                            var4 = (var3 ^ 1857776942 ^ 283726956) + 283726956;
                        }
                    }
                    break;
                case 1857776947:
                    int var57 = Integer.rotateRight(489722127 ^ var3, 6) - -1925238772;
                    var4 = (var3 ^ -539993301 ^ 283726956) + 283726956;
                    var57 = Integer.rotateLeft(-2012716987 ^ var3, 4) - 2103527318;
                    var57 = (int)(5384843319934511951L ^ var3 ^ 7025759567157475492L);
                    var4 = (var3 ^ 1857776946 ^ 283726956) + 283726956 + -64078682 - -64078682;
                    break;
                case 1857776948:
                    int var53 = (Integer.rotateLeft(-266059247 ^ var3, 17) + 415342410) * -266059247;
                    var53 = (int)(3645360622793976655L ^ var3 ^ 2677534126931298556L);
                    var4 = (var3 ^ -210168372 ^ 283726956) + 283726956 ^ 1924195746 ^ 1924195746;
                    var53 = Integer.rotateRight(-1289490489 ^ var3, 9) - -1246255020;
                    var4 = Integer.reverse(Integer.reverse((var3 ^ -1815673279 ^ 283726956) + 283726956));
                    var53 = Integer.rotateRight(-253174070 ^ var3, 17) + 814782897;
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1857776946 ^ 283726956) + 283726956));
                    var5 -= 4;
                    break;
                case 1857776949:
                    int var50 = (Integer.rotateLeft(-10384871 ^ var3, 18) + -248686526) * -10384871;
                    var50 = (int)(4454944194105240399L ^ var3 ^ -5388412805689256329L);
                    var4 = (var3 ^ -743381738 ^ 283726956) + 283726956 + 321771875 - 321771875;
                    var50 = Integer.rotateRight(735592454 ^ var3, 8) - 1401774069;

                    try {
                        var5 += 2;
                        if ((5335004577953000505L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = Integer.reverse(Integer.reverse((var3 ^ 1857776946 ^ 283726956) + 283726956));
                    } catch (IllegalArgumentException var6) {
                        var4 = (var3 ^ 1857776946 ^ 283726956) + 283726956 + -1746484210 - -1746484210;
                    }

                    var5 += 4;
                    break;
                case 1857776950:
                    int var48 = Integer.rotateLeft(2057669612 ^ var3, 18) - -563506993;
                    var48 = (int)(-4397182486380147247L ^ var3 ^ -2389702967750809563L);
                    var4 = (int)((var3 ^ 1857776946 ^ 283726956) + 283726956 ^ -7463092646931179289L ^ -7463092646931179289L);
                    var5 += 3;
                    break;
                case 1857776951:
                    int var46 = (Integer.rotateRight(-1246406657 ^ var3, 9) - 89343772) * -1246406657;
                    var4 = (var3 ^ -1376604346 ^ 283726956) + 283726956 ^ -841407704 ^ -841407704;
                    var46 = Integer.rotateLeft(-1578316660 ^ var3, 7) - -1609931729;
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1857776946 ^ 283726956) + 283726956));
                    var5 += 5;
                    break;
                case 1857776952:
                    int var42 = Integer.rotateLeft(-18281340 ^ var3, 18) - -493477065;
                    var4 = (var3 ^ 297789310 ^ 283726956) + 283726956;
                    var42 = (Integer.rotateLeft(1117660052 ^ var3, 11) - 360967719) * 1117660053;
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1857776946 ^ 283726956) + 283726956));
                    var42 = (Integer.rotateLeft(1027605905 ^ var3, 10) + 1864256458) * 1027605905;
                    var42 = (int)(-3751893782959281L ^ var3 ^ -6185549939733933516L);
                    break;
                case 1857776953:
                    int var40 = (Integer.rotateRight(-476186317 ^ var3, 15) + -1803629464) * -476186317;
                    var4 = (var3 ^ 1857776946 ^ 283726956) + 283726956 + 879391686 - 879391686;
                    var40 = Integer.rotateRight(-364574238 ^ var3, 16) + 1656344985;
                    var5 += 5;
                    break;
                case 1857776954:
                    int var38 = Integer.rotateLeft(-22713724 ^ var3, 18) - -630880969;
                    var4 = (var3 ^ -216216367 ^ 283726956) + 283726956 ^ -1714460381 ^ -1714460381;
                    var38 = (Integer.rotateRight(-861920234 ^ var3, 12) - -876479003) * -861920233;
                    var4 = (var3 ^ 1857776946 ^ 283726956) + 283726956;
                    break;
                case 1857776955:
                    int var35 = (Integer.rotateRight(1242486782 ^ var3, 12) - -64370947) * 1242486783;
                    var4 = (var3 ^ -1635112369 ^ 283726956) + 283726956 ^ -392711887 ^ -392711887;
                    var35 = (Integer.rotateLeft(1400984889 ^ var3, 13) + 554103074) * 1400984889;
                    var35 = (int)(-7983761719131051185L ^ var3 ^ 826554680081944502L);
                    var4 = (var3 ^ 1857776946 ^ 283726956) + 283726956;
                    break;
                case 1857776956:
                    int var33 = (Integer.rotateLeft(1983895540 ^ var3, 17) - 1444464071) * 1983895541;
                    var4 = (var3 ^ 1857776946 ^ 283726956) + 283726956;
                    var33 = Integer.rotateLeft(588043968 ^ var3, 7) + 1122738299;
                    var5 += 2;
                    break;
                case 1857776957:
                    int var27 = Integer.rotateLeft(-347867195 ^ var3, 16) - -2120703978;
                    var27 = (int)(3022295747297340239L ^ var3 ^ 5656665280436895283L);
                    var4 = (var3 ^ 2017475263 ^ 283726956) + 283726956;
                    var27 = (Integer.rotateLeft(-1604464099 ^ var3, 7) - 1874464958) * -1604464099;
                    var27 = (int)(7129053212699847503L ^ var3 ^ 373942917531265039L);
                    var4 = (int)((var3 ^ 820471067 ^ 283726956) + 283726956 ^ 5553636564929248269L ^ 5553636564929248269L);
                    var27 = Integer.rotateLeft(548672097 ^ var3, 7) + -97789702;
                    var27 = (int)(-2159831867286295729L ^ var3 ^ -8806644922863556132L);
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1857776946 ^ 283726956) + 283726956));
                    var5 -= 5;
                    break;
                case 1857776958:
                    int var25 = (Integer.rotateLeft(-70931911 ^ var3, 18) + -2125644766) * -70931911;
                    var25 = (int)(4140782798285105999L ^ var3 ^ -758712388752384193L);
                    var4 = (var3 ^ 1857776946 ^ 283726956) + 283726956 + 1908952776 - 1908952776;
                    var5 += 4;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-1757895748 ^ var3, 5) - 1413051135) * -1757895747;
                    var4 = Integer.reverse(Integer.reverse((var3 ^ 1857776946 ^ 283726956) + 283726956));
            }
        }
    }

    private void id_4811(Cls_024 var1) {
        try {
            int var3 = -1218640315;
            var3 = Integer.rotateLeft(var3 * 1831069599, 25) ^ 876523706;
            var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 3);
            int var4 = var3 ^ 172700097;
            if ((var4 ^ var3) != 172700097) {
                int var10000 = (-1122617468 ^ var3) - -1323339475;
            }

            if ((611 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && id_4805 != null) {
            if (this.id_1455.id_0179()) {
                this.id_4806
                    .add(
                        new id_0301(
                            mc.field_1724.method_23317(),
                            mc.field_1724.method_23318(),
                            mc.field_1724.method_23321(),
                            mc.field_1724.method_36454(),
                            mc.field_1724.method_36455()
                        )
                    );
            } else {
                if (this.id_4802.id_0179() && !this.id_4806.isEmpty()) {
                    this.id_4807++;
                    if (this.id_4807 >= this.id_4806.size()) {
                        this.id_4807 = 0;
                        return;
                    }

                    id_0301 var2 = (id_0301)this.id_4806.get(this.id_4807);
                    id_4805.method_36456(var2.yaw());
                    id_4805.method_36457(var2.pitch());
                    id_4805.method_5636(var2.yaw());
                    id_4805.method_5814(var2.x(), var2.y(), var2.z());
                } else {
                    this.id_4807 = 0;
                }

                this.id_4831();
                if (id_4805.method_29504()) {
                    this.id_4808++;
                    if (this.id_4808 > (-468241143 ^ -468241149)) {
                        this.id_2790();
                    }
                } else {
                    this.id_4808 = 0;
                }
            }
        }
    }

    private static class_1293 id_4800(class_745 var0, class_6880 var1) {
        int var2 = 144383475;
        var2 = Integer.rotateLeft(var2 * -2074717727, 20) ^ 1234321014;
        int var3 = var2 ^ 799308265;
        if ((var3 ^ var2) != 799308265) {
            int var10000 = (658465818 ^ var2) - 1638459460;
        }

        return var0.method_6112(var1);
    }

    private static CallSite id_4838(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -677364884;
            var15 = Integer.rotateLeft(var15 * 167989811, 18) ^ 748519687;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 18);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 29);
            int var16 = var15 ^ -1706384948;
            if ((var16 ^ var15) != -1706384948) {
                int var10000 = (1307220640 ^ var15) + -1526496892;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ JumpCirclesModule ^ var1.hashCode()) + var5 + id_4813 + var8 ^ JumpCirclesModule, 19) + id_4813);
            }

            String[] var9 = id_4839(new String(var7));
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

    private boolean id_4804() {
        int var1 = 666069859;
        var1 = Integer.rotateLeft(var1 * 997449749, 18) ^ -2075083636;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 567741209;
        if ((var2 ^ var1) != 567741209) {
            int var10000 = (107241594 ^ var1) - 999720003;
        }

        return !this.id_4803.id_0179();
    }

    private float id_4835(class_1657 var1, boolean var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        int var8 = 0;
        int var6 = -120065936;
        var6 = Integer.rotateLeft(var6 * 283933055, 27) ^ 237280625;
        var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 10);
        int var7 = Integer.rotateLeft(var6 ^ -2009681256, 22);

        while (true) {
            switch (Integer.rotateRight(var7, 22) ^ var6) {
                case -2009681256:
                    int var44 = Integer.rotateLeft(-580001880 ^ var6, 14) + -726944621;
                    var3 = var1.method_7261(Float.intBitsToFloat(-1245436683 + -1992566005));
                    var4 = Math.max(1.0F, (float)var1.method_45325(class_5134.field_23721));
                    var5 = var4 * (Float.intBitsToFloat(-1900806458 - 1348940281) + var3 * var3 * Float.intBitsToFloat(-927717730 ^ -134682029));
                    if (var2) {
                        var44 = (int)(-8894110493728795695L ^ var6 ^ 8517086186513409266L);
                        var7 = Integer.rotateLeft(var6 ^ -1938080834, 22) ^ -472768555 ^ -472768555;
                        var8 += 5;
                    } else {
                        var44 = (int)(7512521278102824082L ^ var6 ^ 5902395503567666514L);
                        var7 = Integer.rotateLeft(var6 ^ -1185143458, 22) ^ 37176487 ^ 37176487;
                        var44 = (int)(-3391832798842107552L ^ var6 ^ 7594267771910097930L);
                        var7 = (int)(Integer.rotateLeft(var6 ^ -1532106082, 22) ^ -5452511264561563450L ^ -5452511264561563450L);
                        var8 -= 4;
                    }
                    break;
                case -1982693684:
                    int var41 = (Integer.rotateRight(-2049549513 ^ var6, 3) - 961719012) * -2049549513;
                    var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -2009681256, 22)));
                    var41 = Integer.rotateLeft(-1785143803 ^ var6, 5) - 568361430;
                    var41 = (int)(6280956016810322767L ^ var6 ^ 2089814375559398277L);
                    var8 -= 2;
                    break;
                case -1938080834:
                    int var40 = (Integer.rotateLeft(-900102180 ^ var6, 12) - -2060119329) * -900102179;
                    if (!(var3 > Float.intBitsToFloat(Integer.reverse(1995438334) ^ 1078357748))) {
                        try {
                            var8 -= 3;
                            if ((4435489906980313359L ^ var6 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ -1532106082, 22) ^ -641529285 ^ -641529285;
                        } catch (UnsupportedOperationException var12) {
                            var7 = Integer.rotateLeft(var6 ^ -1532106082, 22) ^ -454396277 ^ -454396277;
                        }

                        var8++;
                    } else {
                        try {
                            var8 -= 2;
                            if ((-2116748244439822979L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ 815948172, 22) + -620981306 - -620981306;
                        } catch (IllegalStateException var11) {
                            var7 = (int)(Integer.rotateLeft(var6 ^ 815948172, 22) ^ 7907070112587678830L ^ 7907070112587678830L);
                        }

                        var8 += 3;
                    }
                    break;
                case -1532106082:
                    int var39 = (Integer.rotateRight(1359428922 ^ var6, 13) + -734131903) * 1359428923;
                    return Math.max(Float.intBitsToFloat(730827763 ^ 373507902), id_4840(this, var5));
                case -1180240996:
                    int var38 = (Integer.rotateLeft(1069654872 ^ var6, 10) + -1127192861) * 1069654873;
                    var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -2009681256, 22)));
                    var8 -= 4;
                    break;
                case -630257837:
                    int var35 = (Integer.rotateLeft(2128186877 ^ var6, 18) - 1622528222) * 2128186877;
                    var35 = (int)(-4869759263862101169L ^ var6 ^ -4976333439784921849L);
                    var35 = (int)(1041524473407490112L ^ var6 ^ -8895805414937480903L);
                    var7 = Integer.rotateLeft(var6 ^ -2009681256, 22);
                    var8 -= 5;
                    break;
                case -345737064:
                    int var33 = (Integer.rotateLeft(-904942608 ^ var6, 12) + 2084794699) * -904942607;
                    var7 = Integer.rotateLeft(var6 ^ 955085929, 22) ^ 842843680 ^ 842843680;
                    var33 = (Integer.rotateRight(-2136798789 ^ var6, 3) + -1743008544) * -2136798789;

                    try {
                        var8 -= 5;
                        if ((-1533188056583815107L ^ var6 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -2009681256, 22)));
                    } catch (NoSuchElementException var10) {
                        var7 = Integer.rotateLeft(var6 ^ -2009681256, 22) ^ -1698605118 ^ -1698605118;
                    }
                    break;
                case 325732225:
                    int var31 = Integer.rotateRight(-317093725 ^ var6, 16) + -1166726408;
                    var7 = Integer.rotateLeft(var6 ^ -2009681256, 22) ^ 167784678 ^ 167784678;
                    var31 = Integer.rotateRight(789790798 ^ var6, 8) - -1213044563;
                    var8 -= 5;
                    break;
                case 547459769:
                    int var30 = (Integer.rotateRight(81422010 ^ var6, 3) + -1697640511) * 81422011;
                    var7 = Integer.rotateLeft(var6 ^ -2009681256, 22);
                    var8 += 3;
                    break;
                case 815948172:
                    int var29 = Integer.rotateRight(-1671609878 ^ var6, 6) + -207054191;
                    var5 *= Float.intBitsToFloat(Integer.rotateLeft(2093412802 ^ 2093025730, 11));
                    var7 = Integer.rotateLeft(var6 ^ -1532106082, 22);
                    var8--;
                    break;
                case 989827868:
                    int var26 = Integer.rotateRight(-718769210 ^ var6, 13) - -733764555;
                    var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -2009681256, 22)));
                    var26 = (Integer.rotateLeft(978058649 ^ var6, 10) + 328291522) * 978058649;
                    var26 = (int)(-506281518594462897L ^ var6 ^ 6501090210568756259L);
                    var8 -= 4;
                    break;
                case 1240478687:
                    int var25 = Integer.rotateLeft(-1251691992 ^ var6, 9) + -74501613;

                    try {
                        var8 -= 4;
                        if ((-175350027215693673L ^ var6 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var7 = (int)(Integer.rotateLeft(var6 ^ -2009681256, 22) ^ 6750515677947340462L ^ 6750515677947340462L);
                    } catch (IllegalStateException var9) {
                        var7 = Integer.rotateLeft(var6 ^ -2009681256, 22);
                    }
                    break;
                case 1640480214:
                    int var23 = Integer.rotateRight(-162986706 ^ var6, 17) - -684376115;
                    var7 = (int)(Integer.rotateLeft(var6 ^ -1810755504, 22) ^ -5130435185818563118L ^ -5130435185818563118L);
                    var23 = Integer.rotateRight(995324038 ^ var6, 10) - 863518581;
                    var7 = Integer.rotateLeft(var6 ^ -2009681256, 22) ^ -1493755816 ^ -1493755816;
                    break;
                case 1975771858:
                    int var20 = Integer.rotateRight(-1374015222 ^ var6, 8) + 428445553;
                    var7 = (int)(Integer.rotateLeft(var6 ^ 1267631051, 22) ^ -3304493612553860356L ^ -3304493612553860356L);
                    var20 = Integer.rotateRight(-2072350654 ^ var6, 3) + 254883641;
                    var20 = (int)(-7555102508384732985L ^ var6 ^ 4172858363033977756L);
                    var7 = Integer.rotateLeft(var6 ^ -2009681256, 22);
                    break;
                default:
                    int var10000 = Integer.rotateLeft(-494966356 ^ var6, 15) - 1909156623;
                    var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -2009681256, 22)));
            }
        }
    }

    private boolean id_4837(class_1657 var1) {
        int var2 = 46334251;
        var2 = Integer.rotateLeft(var2 * 646532419, 25) ^ 1385286630;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1709064437;
        if ((var3 ^ var2) != -1709064437) {
            int var10000 = (-1729970656 ^ var2) + -1870125108;
        }

        return var1.field_6017 > 0.0F
            && !id_4841(var1)
            && !id_4834(var1)
            && !var1.method_5799()
            && !id_4842(var1)
            && !var1.method_5771()
            && !id_2912(var1, class_1294.field_5919)
            && !var1.method_5765()
            && !id_4843(var1)
            && !var1.method_31549().field_7479;
    }

    private void id_4836(float var1, boolean var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        int var8 = 0;
        int var6 = -1060974153;
        var6 = Integer.rotateLeft(var6 * -542853851, 6) ^ 457615574;
        var6 = (var2 ? 1 : 0) ^ var6;
        int var7 = Integer.rotateLeft(var6 ^ -784697958, 22) + 1904714846 - 1904714846;

        while (true) {
            var8 = Integer.rotateRight(var7, 22) ^ var6;
            switch (var8 & 15) {
                case 2:
                    if (var8 == -156981006) {
                        int var89 = (Integer.rotateLeft(-991918568 ^ var6, 11) + -611460061) * -991918567;
                        if (!this.id_4803.id_0179()) {
                            try {
                                var8 += 4;
                                if ((4629413255128217743L ^ var6 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1122873708, 22)));
                            } catch (ArithmeticException var19) {
                                var7 = Integer.rotateLeft(var6 ^ -1122873708, 22) + 244893040 - 244893040;
                            }
                        } else {
                            var89 = (int)(-2924205255591004067L ^ var6 ^ -5129431861770321145L);
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -962215620, 22)));
                            var89 = (int)(-4770242502083922506L ^ var6 ^ -7052785375096678840L);
                            var7 = Integer.rotateLeft(var6 ^ -748794551, 22) + -2008689680 - -2008689680;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var8 == -1122873708) {
                        int var87 = Integer.rotateRight(1382967342 ^ var6, 13) - -4440883;
                        id_4805.method_6033(Math.max(0.0F, var5));
                        return;
                    }

                    if (var8 == -477779468) {
                        int var84 = Integer.rotateLeft(2071039949 ^ var6, 18) - -149026546;
                        var84 = (int)(-5061164240890172593L ^ var6 ^ -4715124661397430697L);
                        var7 = Integer.rotateLeft(var6 ^ -784697958, 22) + 1458837547 - 1458837547;
                        var84 = (Integer.rotateLeft(826426192 ^ var6, 9) + -77347349) * 826426193;
                        var8 += 4;
                        continue;
                    }
                    break;
                case 5:
                    if (var8 == 927515765) {
                        int var83 = Integer.rotateLeft(561314304 ^ var6, 7) + 294118715;

                        try {
                            var7 = Integer.rotateLeft(var6 ^ -784697958, 22) + -173555846 - -173555846;
                        } catch (NoSuchElementException var9) {
                            var7 = (int)(Integer.rotateLeft(var6 ^ -784697958, 22) ^ -8643589542811196269L ^ -8643589542811196269L);
                        }
                        continue;
                    }

                    if (var8 == -1692864747) {
                        int var80 = (Integer.rotateLeft(-1100363855 ^ var6, 10) + 321703338) * -1100363855;
                        var80 = (int)(8996900731287300943L ^ var6 ^ 3344066871782102119L);
                        var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1838660271, 22)));
                        var80 = (Integer.rotateRight(1509432343 ^ var6, 14) - -378993148) * 1509432343;

                        try {
                            var8 -= 4;
                            if ((6944696779686182137L ^ var6 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ -784697958, 22);
                        } catch (UnsupportedOperationException var14) {
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -784697958, 22)));
                        }

                        var8 += 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var8 == -1807246329) {
                        int var79 = (Integer.rotateRight(-1752528417 ^ var6, 5) - 1579438396) * -1752528417;
                        var7 = Integer.rotateLeft(var6 ^ -784697958, 22) + -46831987 - -46831987;
                        var8 += 5;
                        continue;
                    }
                    break;
                case 9:
                    if (var8 == 1275473737) {
                        int var76 = (Integer.rotateRight(11224662 ^ var6, 3) - 421208997) * 11224663;
                        var76 = (int)(7450615863767725514L ^ var6 ^ 3620497400326742810L);
                        var7 = Integer.rotateLeft(var6 ^ -53535744, 22);
                        var76 = (int)(4796676385483668528L ^ var6 ^ -7857450702266226445L);
                        var7 = (int)(Integer.rotateLeft(var6 ^ -784697958, 22) ^ 7710044126609771145L ^ 7710044126609771145L);
                        var8 -= 5;
                        continue;
                    }

                    if (var8 == -748794551) {
                        int var75 = (Integer.rotateLeft(-195671268 ^ var6, 17) - -1697597537) * -195671267;
                        if (this.id_4809 <= 0) {
                            try {
                                var8 -= 2;
                                if ((-7767069367505289341L ^ var6 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var7 = Integer.rotateLeft(var6 ^ -1122873708, 22) + -125796663 - -125796663;
                            } catch (NoSuchElementException var18) {
                                var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1122873708, 22)));
                            }

                            var8 += 2;
                        } else {
                            var7 = Integer.rotateLeft(var6 ^ 63238479, 22) ^ 979655237 ^ 979655237;
                            var8 -= 5;
                        }
                        continue;
                    }

                    if (var8 == 1905466825) {
                        int var73 = (Integer.rotateRight(1623354490 ^ var6, 15) + -1142373887) * 1623354491;
                        var7 = (int)(Integer.rotateLeft(var6 ^ -754844019, 22) ^ -4926750698733035212L ^ -4926750698733035212L);
                        var73 = Integer.rotateRight(1394880655 ^ var6, 13) - 364871820;

                        try {
                            var8 += 3;
                            if ((871357417661923871L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ -784697958, 22) + 1460047943 - 1460047943;
                        } catch (IllegalStateException var12) {
                            var7 = Integer.rotateLeft(var6 ^ -784697958, 22) ^ 327861164 ^ 327861164;
                        }

                        var8 += 4;
                        continue;
                    }
                    break;
                case 10:
                    if (var8 == -784697958) {
                        int var72 = (Integer.rotateLeft(1229600092 ^ var6, 12) - -463858337) * 1229600093;
                        if (id_4805 != null) {
                            var7 = Integer.rotateLeft(var6 ^ -385163218, 22);
                        } else {
                            try {
                                var8 += 2;
                                if ((-3225703553771818821L ^ var6 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1492095109, 22)));
                            } catch (UnsupportedOperationException var17) {
                                var7 = (int)(Integer.rotateLeft(var6 ^ -1492095109, 22) ^ -3994089273130901793L ^ -3994089273130901793L);
                            }
                        }
                        continue;
                    }

                    if (var8 == 636203946) {
                        int var71 = (Integer.rotateLeft(303198968 ^ var6, 5) + 882477891) * 303198969;

                        try {
                            var8 += 4;
                            if ((4961813608298255463L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = (int)(Integer.rotateLeft(var6 ^ -784697958, 22) ^ -2264962619073468620L ^ -2264962619073468620L);
                        } catch (IllegalStateException var10) {
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -784697958, 22)));
                        }

                        var8 -= 2;
                        continue;
                    }

                    if (var8 == 65284586) {
                        int var68 = (Integer.rotateLeft(-237835088 ^ var6, 17) + 1290291339) * -237835087;
                        var7 = Integer.rotateLeft(var6 ^ -784697958, 22);
                        var68 = (Integer.rotateLeft(-147734827 ^ var6, 17) - -211567866) * -147734827;
                        var68 = (int)(3855944295245998927L ^ var6 ^ -2548893240632162601L);
                        var8 += 2;
                        continue;
                    }
                    break;
                case 11:
                    if (var8 == -1492095109) {
                        int var66 = Integer.rotateLeft(225060393 ^ var6, 4) + -1539817934;
                        var66 = (int)(-3469873892739978417L ^ var6 ^ -1344180340310658464L);
                        return;
                    }

                    if (var8 == -1774934277) {
                        int var63 = Integer.rotateRight(-1711785173 ^ var6, 6) + -1452488336;
                        var7 = Integer.rotateLeft(var6 ^ 2063527295, 22);
                        var63 = (Integer.rotateLeft(-1398602723 ^ var6, 8) - -333766978) * -1398602723;
                        var63 = (int)(7931307473860094799L ^ var6 ^ -6255355733958102542L);

                        try {
                            var7 = Integer.rotateLeft(var6 ^ -784697958, 22);
                        } catch (IllegalArgumentException var11) {
                            var7 = Integer.rotateLeft(var6 ^ -784697958, 22) ^ -484318684 ^ -484318684;
                        }

                        var8 -= 3;
                        continue;
                    }

                    int var62 = Integer.rotateRight(1864825518 ^ var6, 16) - 2048260685;
                    break;
                case 12:
                    if (var8 == -1962615012) {
                        int var61 = Integer.rotateRight(1054611023 ^ var6, 10) - -1593552180;

                        try {
                            var8 += 4;
                            if ((-7606009350255272077L ^ var6 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ -784697958, 22);
                        } catch (ArithmeticException var15) {
                            var7 = Integer.rotateLeft(var6 ^ -784697958, 22) ^ 1391427258 ^ 1391427258;
                        }

                        var8 += 5;
                        continue;
                    }
                    break;
                case 13:
                    if (var8 == 262563821) {
                        int var58 = (Integer.rotateLeft(-1389705607 ^ var6, 8) + -57956382) * -1389705607;
                        var58 = (int)(8041291776605350735L ^ var6 ^ 3312541674390516449L);
                        if (!this.id_4803.id_0179()) {
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1122873708, 22)));
                        } else {
                            var7 = Integer.rotateLeft(var6 ^ -748794551, 22) + 2093274383 - 2093274383;
                            var58 = (Integer.rotateRight(-1280877901 ^ var6, 9) + -979264792) * -1280877901;
                        }
                        continue;
                    }
                    break;
                case 14:
                    if (var8 == -385163218) {
                        int var56 = Integer.rotateLeft(-830159576 ^ var6, 12) + 108101395;
                        id_4805.field_6235 = -826241447 + 826241457;
                        id_4805.field_6254 = id_4844(-669583873) ^ -5281775;
                        id_4805.field_6008 = Integer.rotateLeft(981822345 ^ 975530889, 12);
                        this.id_4845((boolean)var2);
                        id_4846(this);
                        var3 = id_4805.method_6067();
                        var4 = Math.min(var3, var1);
                        id_4805.method_6073(Math.max(0.0F, var3 - var4));
                        var1 -= var4;
                        var5 = id_4847(id_4805) - var1;
                        if (!(var5 <= 0.0F)) {
                            var7 = Integer.rotateLeft(var6 ^ -495629312, 22) + -1640985066 - -1640985066;
                            var56 = Integer.rotateLeft(-1546386204 ^ var6, 7) - -620087593;
                            var7 = Integer.rotateLeft(var6 ^ -1122873708, 22) ^ -1110902829 ^ -1110902829;
                        } else {
                            try {
                                var8 += 4;
                                if ((-9144904144121924185L ^ var6 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var7 = Integer.rotateLeft(var6 ^ -156981006, 22) + -185967932 - -185967932;
                            } catch (UnsupportedOperationException var16) {
                                var7 = Integer.rotateLeft(var6 ^ -156981006, 22) + 694771210 - 694771210;
                            }
                        }
                        continue;
                    }

                    if (var8 == -1156599250) {
                        int var54 = (Integer.rotateRight(-1991478305 ^ var6, 4) - -1533040836) * -1991478305;
                        var7 = Integer.rotateLeft(var6 ^ -2124227659, 22) + -1857177668 - -1857177668;
                        var54 = (Integer.rotateRight(11760754 ^ var6, 3) + 437827849) * 11760755;

                        try {
                            var8 -= 2;
                            if ((1276132560215319439L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -784697958, 22)));
                        } catch (IllegalStateException var13) {
                            var7 = Integer.rotateLeft(var6 ^ -784697958, 22) + -602015022 - -602015022;
                        }

                        var8++;
                        continue;
                    }

                    int var53 = (Integer.rotateRight(1099222647 ^ var6, 11) - -210591836) * 1099222647;
                    break;
                case 15:
                    if (var8 == 63238479) {
                        int var51 = Integer.rotateLeft(-1545682259 ^ var6, 7) - -598265298;
                        var51 = (int)(7020105285563116367L ^ var6 ^ 2616735531961773833L);
                        this.id_4848();
                        return;
                    }

                    if (var8 == -1094699889) {
                        int var49 = (Integer.rotateRight(858212314 ^ var6, 9) + 908022433) * 858212315;
                        var7 = (int)(Integer.rotateLeft(var6 ^ -376647135, 22) ^ -2069723073565285396L ^ -2069723073565285396L);
                        var49 = (Integer.rotateRight(328454291 ^ var6, 5) + 1665392904) * 328454291;
                        var7 = Integer.rotateLeft(var6 ^ -784697958, 22);
                        var8 -= 5;
                        continue;
                    }

                    int var10000 = Integer.rotateLeft(-1812586240 ^ var6, 5) + -282354117;
            }

            int var88 = Integer.rotateLeft(-2093631960 ^ var6, 3) + -404836845;
            var7 = Integer.rotateLeft(var6 ^ -784697958, 22) + -694509086 - -694509086;
        }
    }

    private float id_4849(float var1) {
        try {
            int var7 = 1172170807;
            var7 = Integer.rotateLeft(var7 * 960561039, 8) ^ -94632029;
            var7 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var7, 5);
            int var8 = var7 ^ -1413438625;
            if ((var8 ^ var7) != -1413438625) {
                int var10000 = (-300070040 ^ var7) - -1626282573;
            }

            if ((110 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (id_4805 == null) {
            return var1;
        }

        float var2 = id_4805.method_6096();
        float var3 = (float)id_4805.method_45325(class_5134.field_23725);
        float var4 = 2.0F + var3 / Float.intBitsToFloat(Integer.reverse(-1341351814) ^ 513355789);
        float var5 = class_3532.method_15363(
            var2 - var1 / var4,
            var2 * Float.intBitsToFloat(Integer.rotateLeft(-1279158155 ^ 1460491430, 28)),
            Float.intBitsToFloat(Integer.rotateLeft(-613418685 ^ -71304893, 1))
        );
        var1 *= 1.0F - var5 / Float.intBitsToFloat(Integer.rotateLeft(-922499619 ^ -918417955, 8));
        class_1293 var6 = id_4800(id_4805, class_1294.field_5907);
        if (var6 != null) {
            var1 *= Math.max(0.0F, 1.0F - (var6.method_5578() + 1) * Float.intBitsToFloat(Integer.rotateLeft(827967462 ^ 1462777216, 13)));
        }

        return var1;
    }

    private void id_4848() {
        int var3 = 0;
        int var1 = 1470424022;
        var1 = Integer.rotateLeft(var1 * 519688103, 25) ^ 715156197;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = (var1 ^ 120797935 ^ -404673662) + -404673662 + 1843938805 - 1843938805;

        while (true) {
            var3 = var2 - -404673662 ^ -404673662 ^ var1;
            switch (var3 & 15) {
                case 1:
                    if (var3 == -572262511) {
                        int var86 = (Integer.rotateLeft(-1847793571 ^ var1, 5) - -1373781378) * -1847793571;
                        var86 = (int)(6011819931385260879L ^ var1 ^ 8192191870646422285L);
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 120797935 ^ -404673662) + -404673662));
                        var3--;
                        continue;
                    }
                    break;
                case 2:
                    if (var3 == -1203117054) {
                        int var83 = (Integer.rotateRight(188280598 ^ var1, 4) - 1614975717) * 188280599;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 120797935 ^ -404673662) + -404673662));
                        var83 = (Integer.rotateRight(1520267479 ^ var1, 14) - -43103932) * 1520267479;
                        var3++;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == 1801429763) {
                        int var82 = Integer.rotateRight(2046415650 ^ var1, 18) + -912379815;

                        try {
                            var3++;
                            var2 = (var1 ^ 120797935 ^ -404673662) + -404673662 ^ 1771179897 ^ 1771179897;
                        } catch (ArithmeticException var5) {
                            var2 = (var1 ^ 120797935 ^ -404673662) + -404673662;
                        }

                        var3 += 2;
                        continue;
                    }

                    if (var3 == -2091197533) {
                        int var79 = Integer.rotateRight(-1491328949 ^ var1, 7) + 1086687312;
                        var2 = (int)((var1 ^ -436392921 ^ -404673662) + -404673662 ^ 7228224508193771728L ^ 7228224508193771728L);
                        var79 = (Integer.rotateLeft(793912912 ^ var1, 8) + -1085259029) * 793912913;
                        var2 = (var1 ^ -1426168759 ^ -404673662) + -404673662;
                        var79 = Integer.rotateLeft(-1194023328 ^ var1, 10) + 1713226971;
                        var2 = (var1 ^ 120797935 ^ -404673662) + -404673662;
                        var3 += 3;
                        continue;
                    }

                    int var78 = (Integer.rotateRight(1112608895 ^ var1, 11) - 204381852) * 1112608895;
                    break;
                case 6:
                    if (var3 == 1987949222) {
                        int var76 = Integer.rotateRight(897868559 ^ var1, 9) - 2137366028;
                        var76 = (int)(-686430820829255164L ^ var1 ^ 6984132617447555363L);
                        var2 = (var1 ^ 120797935 ^ -404673662) + -404673662;
                        var3 -= 2;
                        continue;
                    }

                    if (var3 == -465495242) {
                        int var74 = Integer.rotateLeft(1780912261 ^ var1, 16) - -553050282;
                        var74 = (int)(-6299341018121311409L ^ var1 ^ -9223227888395289351L);
                        id_4805.method_6122(class_1268.field_5810, new class_1799(class_1802.field_8288));

                        try {
                            var3--;
                            if ((5141109537543607901L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (var1 ^ -84052689 ^ -404673662) + -404673662;
                        } catch (IllegalStateException var11) {
                            var2 = (var1 ^ -84052689 ^ -404673662) + -404673662 ^ -1695585976 ^ -1695585976;
                        }

                        var3--;
                        continue;
                    }

                    if (var3 == 1543830406) {
                        int var71 = (Integer.rotateLeft(-686323659 ^ var1, 13) - 272047526) * -686323659;
                        var71 = (int)(1559694662423604047L ^ var1 ^ -5665384182772562277L);
                        if (!id_4850(id_4832(id_4805), class_1802.field_8288)) {
                            var2 = (var1 ^ -507571239 ^ -404673662) + -404673662 ^ 2110037331 ^ 2110037331;
                            var71 = Integer.rotateRight(658261574 ^ var1, 7) - -995483211;
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -465495242 ^ -404673662) + -404673662));
                            var3--;
                        } else {
                            try {
                                if ((8399641694846089397L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.reverse(Integer.reverse((var1 ^ -84052689 ^ -404673662) + -404673662));
                            } catch (IllegalStateException var10) {
                                var2 = (var1 ^ -84052689 ^ -404673662) + -404673662;
                            }

                            var3 -= 5;
                        }
                        continue;
                    }
                    break;
                case 8:
                    if (var3 == -1132779032) {
                        int var69 = Integer.rotateRight(-1247988669 ^ var1, 9) + 40301400;
                        var69 = (int)(2313565041391561228L ^ var1 ^ 2538831156019719655L);
                        var2 = (int)((var1 ^ 120797935 ^ -404673662) + -404673662 ^ -9151514057213736639L ^ -9151514057213736639L);
                        continue;
                    }

                    if (var3 == 1005765976) {
                        int var67 = (Integer.rotateRight(1133838874 ^ var1, 11) + 862511201) * 1133838875;
                        var2 = (var1 ^ -1014333423 ^ -404673662) + -404673662 + 1553515507 - 1553515507;
                        var67 = (Integer.rotateLeft(-1821839056 ^ var1, 5) + -569191413) * -1821839055;
                        var2 = (var1 ^ 120797935 ^ -404673662) + -404673662 ^ 857895621 ^ 857895621;
                        var3 -= 5;
                        continue;
                    }

                    int var66 = (Integer.rotateRight(-1879325794 ^ var1, 4) - 1943687005) * -1879325793;
                    break;
                case 9:
                    if (var3 == -1081931751) {
                        int var64 = Integer.rotateLeft(-279096827 ^ var1, 16) - 11177430;
                        var64 = (int)(3310141569257237327L ^ var1 ^ 360432118649189902L);
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 120797935 ^ -404673662) + -404673662));
                        var3 += 2;
                        continue;
                    }
                    break;
                case 10:
                    if (var3 == -1134267190) {
                        int var63 = Integer.rotateRight(1708488138 ^ var1, 15) + 1496769201;
                        return;
                    }

                    if (var3 == -249616294) {
                        int var62 = (Integer.rotateRight(-1692877422 ^ var1, 6) + -866348055) * -1692877421;

                        try {
                            var3 += 4;
                            if ((-2359941811966977343L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (int)((var1 ^ 120797935 ^ -404673662) + -404673662 ^ 7408155765729976867L ^ 7408155765729976867L);
                        } catch (IllegalArgumentException var6) {
                            var2 = (var1 ^ 120797935 ^ -404673662) + -404673662;
                        }

                        var3 -= 2;
                        continue;
                    }

                    int var61 = Integer.rotateRight(-1463710366 ^ var1, 8) + 1942863385;
                    break;
                case 13:
                    if (var3 == -1899066947) {
                        int var58 = Integer.rotateRight(-1322694297 ^ var1, 9) - 2019394228;
                        if (id_4850(id_4832(id_4805), class_1802.field_8288)) {
                            var2 = (var1 ^ -1823076731 ^ -404673662) + -404673662 ^ -906187598 ^ -906187598;
                            var58 = Integer.rotateRight(1410187274 ^ var1, 13) + 839377009;
                            var2 = (var1 ^ -84052689 ^ -404673662) + -404673662 + 1298035812 - 1298035812;
                            var3 += 5;
                        } else {
                            var2 = (int)((var1 ^ -1095994052 ^ -404673662) + -404673662 ^ -4383848545741137807L ^ -4383848545741137807L);
                            var58 = Integer.rotateRight(-1086463962 ^ var1, 10) - 752600021;
                            var2 = (var1 ^ -465495242 ^ -404673662) + -404673662;
                            var3 += 2;
                        }
                        continue;
                    }

                    if (var3 == -1781838083) {
                        int var57 = Integer.rotateRight(-85954198 ^ var1, 18) + 1703631633;

                        try {
                            var3 += 3;
                            if ((5335397470362610743L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (var1 ^ 120797935 ^ -404673662) + -404673662 + -879780177 - -879780177;
                        } catch (IllegalStateException var7) {
                            var2 = (int)((var1 ^ 120797935 ^ -404673662) + -404673662 ^ -3775368646243132029L ^ -3775368646243132029L);
                        }

                        var3--;
                        continue;
                    }

                    int var56 = (Integer.rotateLeft(-1065759664 ^ var1, 11) + 1394433259) * -1065759663;
                    break;
                case 14:
                    if (var3 == 1383696238) {
                        int var55 = (Integer.rotateRight(993305719 ^ var1, 10) - 800950692) * 993305719;
                        var2 = (var1 ^ 120797935 ^ -404673662) + -404673662;
                        var3 += 5;
                        continue;
                    }

                    if (var3 == 47433070) {
                        int var51 = (Integer.rotateRight(1071231442 ^ var1, 10) + -1078319191) * 1071231443;
                        var2 = (var1 ^ -29062179 ^ -404673662) + -404673662 + 2137047332 - 2137047332;
                        var51 = Integer.rotateLeft(-2059702752 ^ var1, 3) + 646968603;
                        var2 = (var1 ^ -403514315 ^ -404673662) + -404673662;
                        var51 = Integer.rotateLeft(1873255297 ^ var1, 16) + -1985383462;
                        var51 = (int)(-5974810248398705841L ^ var1 ^ -7635709019747190789L);
                        var2 = (var1 ^ 120797935 ^ -404673662) + -404673662 + 48414424 - 48414424;
                        var3 += 4;
                        continue;
                    }

                    int var50 = (Integer.rotateRight(1212420890 ^ var1, 12) + -996413599) * 1212420891;
                    break;
                case 15:
                    if (var3 == -84052689) {
                        int var49 = (Integer.rotateRight(-1383799714 ^ var1, 8) - 125126301) * -1383799713;
                        this.id_4809 = Math.max(0, this.id_4809 - 1);
                        id_4805.method_6122(class_1268.field_5810, class_1799.field_8037);
                        id_4805.method_6012();
                        id_4805.method_6033(1.0F);
                        id_4805.method_6073(Float.intBitsToFloat(1692713618 ^ 635749010));
                        id_4805.method_5711((byte)(Integer.reverse(785045819) ^ -593800361));
                        mc.field_1687
                            .method_43128(
                                mc.field_1724,
                                id_4805.method_23317(),
                                id_4805.method_23318(),
                                id_4805.method_23321(),
                                class_3417.field_14931,
                                class_3419.field_15248,
                                1.0F,
                                1.0F
                            );
                        id_4805.method_6092(new class_1293(class_1294.field_5924, Integer.reverse(-1259088551) ^ -1700016983, 1));
                        id_4805.method_6092(new class_1293(class_1294.field_5898, 477012841 + -477012741, 1));
                        id_4805.method_6092(new class_1293(class_1294.field_5918, -137050378 - -137051178, 0));
                        this.id_4808 = 0;
                        this.id_4810 = 1;
                        return;
                    }

                    if (var3 == -1395332881) {
                        int var46 = (Integer.rotateRight(22685274 ^ var1, 3) + 776487969) * 22685275;
                        if (mc.field_1687 != null) {
                            var2 = (var1 ^ -1899066947 ^ -404673662) + -404673662 ^ -1037867399 ^ -1037867399;
                            var46 = Integer.rotateLeft(2041293224 ^ var1, 18) + -1071175021;
                        } else {
                            var46 = (int)(-8601002798492458838L ^ var1 ^ -3567840614685688681L);
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1134267190 ^ -404673662) + -404673662));
                            var3++;
                        }
                        continue;
                    }

                    if (var3 == 120797935) {
                        int var45 = (Integer.rotateRight(769810323 ^ var1, 8) + -1832439288) * 769810323;
                        if (id_4805 != null) {
                            try {
                                var3 += 3;
                                if ((6024470763158825579L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = (var1 ^ -1395332881 ^ -404673662) + -404673662 ^ -776532618 ^ -776532618;
                            } catch (NoSuchElementException var9) {
                                var2 = (var1 ^ -1395332881 ^ -404673662) + -404673662 ^ -543566300 ^ -543566300;
                            }

                            var3++;
                        } else {
                            try {
                                if ((-4825208973313405175L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = (var1 ^ -1134267190 ^ -404673662) + -404673662;
                            } catch (NoSuchElementException var8) {
                                var2 = (var1 ^ -1134267190 ^ -404673662) + -404673662 + -2053216367 - -2053216367;
                            }

                            var3 += 3;
                        }
                        continue;
                    }

                    if (var3 == -993550497) {
                        int var10000 = Integer.rotateLeft(-594594496 ^ var1, 14) + -1179315717;
                        var2 = (var1 ^ 1319543931 ^ -404673662) + -404673662;
                        var10000 = Integer.rotateRight(-570216370 ^ var1, 14) - -423593811;

                        try {
                            var3 += 5;
                            var2 = (var1 ^ 120797935 ^ -404673662) + -404673662 ^ -1003593770 ^ -1003593770;
                        } catch (IllegalArgumentException var4) {
                            var2 = (int)((var1 ^ 120797935 ^ -404673662) + -404673662 ^ -7063495954061904716L ^ -7063495954061904716L);
                        }

                        var3 -= 5;
                        continue;
                    }
            }

            int var85 = Integer.rotateRight(393091015 ^ var1, 5) - -625835948;
            var2 = (var1 ^ 120797935 ^ -404673662) + -404673662 ^ 164854545 ^ 164854545;
        }
    }

    private static UUID id_4814() {
        int var0 = id_0017.id_4833(1230886115);
        int var1 = var0 ^ 1261564747;
        if ((var1 ^ var0) != 1261564747) {
            int var10000 = Integer.rotateLeft(40642472 ^ var0, 3) + 1333161107;
        }

        return UUID.randomUUID();
    }

    private static boolean id_4819(Cls_214 var0) {
        int var1 = id_0017.id_4833(1801768541);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1890827990;
        if ((var2 ^ var1) != 1890827990) {
            int var10000 = Integer.rotateRight(467103883 ^ var1, 6) + 1668562960;
        }

        return var0.id_0179();
    }

    private static class_1661 id_4824(class_746 var0) {
        int var1 = 1061620417;
        var1 = Integer.rotateLeft(var1 * 2143500487, 7) ^ 721029313;
        int var2 = var1 ^ -1043918569;
        if ((var2 ^ var1) != -1043918569) {
            int var10000 = (-25158698 ^ var1) - 195441115;
        }

        return var0.method_31548();
    }

    private static String id_4815(GameProfile var0) {
        int var1 = -115982318;
        var1 = Integer.rotateLeft(var1 * 2109143749, 21) ^ -1783819896;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 11376923;
        if ((var2 ^ var1) != 11376923) {
            int var10000 = (-105129719 ^ var1) - -259447408;
        }

        return var0.getName();
    }

    private static class_1799 id_2897(class_1799 var0) {
        int var1 = 2144961055;
        var1 = Integer.rotateLeft(var1 * -738651319, 16) ^ 1704761454;
        int var2 = var1 ^ -1834235832;
        if ((var2 ^ var1) != -1834235832) {
            int var10000 = (-311276969 ^ var1) - -16042825;
        }

        return var0.method_7972();
    }

    private static class_1799 id_4821(class_1799 var0) {
        int var1 = 420958304;
        var1 = Integer.rotateLeft(var1 * -1118592675, 26) ^ -2084049299;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -871169079;
        if ((var2 ^ var1) != -871169079) {
            int var10000 = (-721136727 ^ var1) - -578190154;
        }

        return var0.method_7972();
    }

    private static class_1799 id_4825(class_1661 var0, int var1) {
        int var2 = -1640991326;
        var2 = Integer.rotateLeft(var2 * -1196085221, 27) ^ 259679634;
        var2 = Integer.rotateRight(var1 ^ var2, 9);
        int var3 = var2 ^ -2066683172;
        if ((var3 ^ var2) != -2066683172) {
            int var10000 = (450928510 ^ var2) - -1226099575;
        }

        return var0.method_5438(var1);
    }

    private static class_1799 id_4827(class_1661 var0, int var1) {
        int var2 = 206884155;
        var2 = Integer.rotateLeft(var2 * -686217979, 11) ^ 1912480444;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 24);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 56245040;
        if ((var3 ^ var2) != 56245040) {
            int var10000 = (252638731 ^ var2) + -2105607091;
        }

        return var0.method_5438(var1);
    }

    private static void id_4826(class_1661 var0, int var1, class_1799 var2) {
        int var3 = id_0017.id_4833(-1183771887);
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 17);
        int var4 = var3 ^ 969835990;
        if ((var4 ^ var3) != 969835990) {
            int var10000 = Integer.rotateRight(-2134927673 ^ var3, 3) - -1685003948;
        }

        var0.method_5447(var1, var2);
    }

    private static class_1661 id_4828(class_745 var0) {
        int var1 = -1026330438;
        var1 = Integer.rotateLeft(var1 * 2016933877, 21) ^ 1061087621;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -1501729831;
        if ((var2 ^ var1) != -1501729831) {
            int var10000 = (1689131875 ^ var1) + -75373270;
        }

        return var0.method_31548();
    }

    private static boolean id_4842(class_1657 var0) {
        int var1 = 930363930;
        var1 = Integer.rotateLeft(var1 * -1616159505, 21) ^ 1334818441;
        int var2 = var1 ^ -1059326425;
        if ((var2 ^ var1) != -1059326425) {
            int var10000 = (-139473859 ^ var1) + 2102280842;
        }

        return var0.method_5869();
    }

    private static void id_4822(class_745 var0, class_1268 var1, class_1799 var2) {
        int var3 = -226919363;
        var3 = Integer.rotateLeft(var3 * 471274925, 14) ^ -2145008124;
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 25);
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 9);
        int var4 = var3 ^ -332998349;
        if ((var4 ^ var3) != -332998349) {
            int var10000 = (509584654 ^ var3) - -1001248141;
        }

        var0.method_6122(var1, var2);
    }

    private static class_1799 id_4823(class_1661 var0, int var1) {
        int var2 = -157624640;
        var2 = Integer.rotateLeft(var2 * -558867139, 18) ^ 798068395;
        var2 = Integer.rotateRight(var1 ^ var2, 15);
        int var3 = var2 ^ 179162494;
        if ((var3 ^ var2) != 179162494) {
            int var10000 = (-63497282 ^ var2) + 1107081388;
        }

        return var0.method_5438(var1);
    }

    private static float id_4847(class_745 var0) {
        int var1 = 813736005;
        var1 = Integer.rotateLeft(var1 * 1735387013, 5) ^ -1952251916;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 987964097;
        if ((var2 ^ var1) != 987964097) {
            int var10000 = (174293636 ^ var1) - 157975640;
        }

        return var0.method_6032();
    }

    private static String id_4851(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -200344799;
            var6 = Integer.rotateLeft(var6 * -428977327, 18) ^ 725588948;
            var6 = var1 ^ var6;
            var6 = var2 ^ var6;
            int var7 = var6 ^ -1592056880;
            if ((var7 ^ var6) != -1592056880) {
                int var10000 = (1427495153 ^ var6) + -523431990;
            }

            if ((918 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -939621959 ^ var2 ^ var5 * -1603986555 ^ id_4812, 16) ^ id_4197);
        }

        return new String(var4);
    }

    private static boolean id_4843(class_1657 var0) {
        int var1 = 449023536;
        var1 = Integer.rotateLeft(var1 * 510656825, 11) ^ -1267596258;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ 586758083;
        if ((var2 ^ var1) != 586758083) {
            int var10000 = (943372787 ^ var1) + 1479929961;
        }

        return var0.method_5624();
    }

    private static boolean id_4850(class_1799 var0, class_1792 var1) {
        int var2 = id_0017.id_4833(1206538425);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 27);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 24);
        int var3 = var2 ^ 712637668;
        if ((var3 ^ var2) != 712637668) {
            int var10000 = (Integer.rotateLeft(1838394461 ^ var2, 16) - 1228897918) * 1838394461;
            var10000 = (int)(-5827373830832329905L ^ var2 ^ -454719413904936045L);
        }

        return var0.method_31574(var1);
    }

    private static class_2561 id_4818(class_745 var0) {
        int var1 = -770113358;
        var1 = Integer.rotateLeft(var1 * -2113975657, 25) ^ -772554567;
        int var2 = var1 ^ -54938641;
        if ((var2 ^ var1) != -54938641) {
            int var10000 = (782283613 ^ var1) - -2145647379;
        }

        return var0.method_5477();
    }

    private static String[] id_4839(String var0) {
        int var1 = -2077467845;
        var1 = Integer.rotateLeft(var1 * -1374043287, 12) ^ -1817434327;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ -504455456;
        if ((var2 ^ var1) != -504455456) {
            int var10000 = (1707263451 ^ var1) + 730511329;
        }

        return var0.split("\u0002\u0019", -1);
    }

    private static class_1661 id_2674(class_745 var0) {
        int var1 = 2051740024;
        var1 = Integer.rotateLeft(var1 * -1039274487, 12) ^ 1054208493;
        int var2 = var1 ^ 415633237;
        if ((var2 ^ var1) != 415633237) {
            int var10000 = (1653415469 ^ var1) + -1537839587;
        }

        return var0.method_31548();
    }

    private static float id_4840(FakePlayerModule var0, float var1) {
        int var2 = -1371711064;
        var2 = Integer.rotateLeft(var2 * 2016457065, 25) ^ -1468205795;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -925302530;
        if ((var3 ^ var2) != -925302530) {
            int var10000 = (1726241110 ^ var2) - 1325975119;
        }

        return var0.id_4849(var1);
    }

    private static class_1799 id_4829(class_1799 var0) {
        int var1 = 99807804;
        var1 = Integer.rotateLeft(var1 * -1973089829, 24) ^ -1321960725;
        int var2 = var1 ^ -1094200557;
        if ((var2 ^ var1) != -1094200557) {
            int var10000 = (-1154146001 ^ var1) - -803555101;
        }

        return var0.method_7972();
    }

    private static boolean id_2912(class_1657 var0, class_6880 var1) {
        int var2 = -1228268461;
        var2 = Integer.rotateLeft(var2 * -1995176957, 21) ^ 982937160;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1837885915;
        if ((var3 ^ var2) != -1837885915) {
            int var10000 = (616434294 ^ var2) - -537603899;
        }

        return var0.method_6059(var1);
    }

    private static int id_4844(int var0) {
        int var1 = id_0017.id_4833(-426979238);
        int var2 = var1 ^ 533930782;
        if ((var2 ^ var1) != 533930782) {
            int var10000 = Integer.rotateLeft(-111152316 ^ var1, 18) - 922489975;
        }

        return Integer.reverse(var0);
    }

    private static void id_4846(FakePlayerModule var0) {
        int var1 = 1315947469;
        var1 = Integer.rotateLeft(var1 * 1693354409, 19) ^ 1773043457;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1621998143;
        if ((var2 ^ var1) != -1621998143) {
            int var10000 = (-784497140 ^ var1) - -1530108075;
        }

        var0.id_4852();
    }

    private static void id_2983(class_1661 var0, int var1, class_1799 var2) {
        int var3 = 1902515512;
        var3 = Integer.rotateLeft(var3 * -27581931, 4) ^ -293179996;
        var3 = Integer.rotateLeft(var1 ^ var3, 17);
        int var4 = var3 ^ 726449130;
        if ((var4 ^ var3) != 726449130) {
            int var10000 = (1512746706 ^ var3) - 586748701;
        }

        var0.method_5447(var1, var2);
    }

    private static boolean id_4841(class_1657 var0) {
        int var1 = -524918133;
        var1 = Integer.rotateLeft(var1 * 426088325, 10) ^ 1543378807;
        int var2 = var1 ^ -390174740;
        if ((var2 ^ var1) != -390174740) {
            int var10000 = (134743399 ^ var1) - -957861147;
        }

        return var0.method_24828();
    }

    private static void id_4817(class_745 var0, float var1) {
        int var2 = id_0017.id_4833(-281063028);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 22);
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 13);
        int var3 = var2 ^ -1248357133;
        if ((var3 ^ var2) != -1248357133) {
            int var10000 = (Integer.rotateRight(1521010047 ^ var2, 14) - -20084324) * 1521010047;
        }

        var0.method_6033(var1);
    }

    private static void id_4820(class_745 var0, class_1268 var1, class_1799 var2) {
        int var3 = 2069970424;
        var3 = Integer.rotateLeft(var3 * -1748679665, 25) ^ -1189704837;
        int var4 = var3 ^ 597433851;
        if ((var4 ^ var3) != 597433851) {
            int var10000 = (1492983811 ^ var3) - -1506433585;
        }

        var0.method_6122(var1, var2);
    }

    private void id_4831() {
        try {
            int var1 = 1807801959;
            var1 = Integer.rotateLeft(var1 * 2053500601, 15) ^ 569621783;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1403199410;
            if ((var2 ^ var1) != 1403199410) {
                int var10000 = (946061781 ^ var1) + 1028226463;
            }

            if ((992 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (id_4805 != null && this.id_4803.id_0179() && !id_4805.method_6079().method_31574(class_1802.field_8288) && this.id_4809 > 0) {
            if (this.id_4810 > 0) {
                this.id_4810--;
            } else {
                id_4805.method_6122(class_1268.field_5810, new class_1799(class_1802.field_8288));
            }
        }
    }

    private void id_4852() {
        int var4 = -1553934016;
        var4 = Integer.rotateLeft(var4 * 1285217101, 3) ^ -658849646;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 5);
        int var5 = var4 ^ 579259322;
        if ((var5 ^ var4) != 579259322) {
            int var10000 = (-2115628294 ^ var4) + 316235735;
        }

        if (id_4805 != null && mc.field_1724 != null) {
            class_243 var1 = id_4805.method_19538().method_1020(mc.field_1724.method_19538());
            if (var1.method_1027() < Double.longBitsToDouble(-9222765910348585758L ^ -4676968807421745201L)) {
                var1 = mc.field_1724.method_5828(1.0F);
            }

            class_243 var2 = new class_243(var1.field_1352, 0.0, var1.field_1350);
            if (!(var2.method_1027() < Double.longBitsToDouble(9189581542434816065L ^ 4656094586623230828L))) {
                class_243 var3 = var2.method_1029().method_1021(Double.longBitsToDouble(5184068452801266522L ^ 8657115052042598041L));
                id_4805.method_18800(var3.field_1352, Double.longBitsToDouble(-7409738720456435910L ^ -6418654380939067344L), var3.field_1350);
                id_4805.field_6037 = true;
            }
        }
    }

    private void id_4845(boolean var1) {
        try {
            int var2 = -1387521299;
            var2 = Integer.rotateLeft(var2 * 1629052737, 17) ^ -612703775;
            var2 = (var1 ? 1 : 0) ^ var2;
            int var3 = var2 ^ 1008578198;
            if ((var3 ^ var2) != 1008578198) {
                int var10000 = (-1856916357 ^ var2) + -377891708;
            }

            if ((125 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1687 != null && mc.field_1724 != null && id_4805 != null) {
            mc.field_1687
                .method_43128(
                    mc.field_1724,
                    id_4805.method_23317(),
                    id_4805.method_23318(),
                    id_4805.method_23321(),
                    var1 ? class_3417.field_15016 : class_3417.field_15115,
                    class_3419.field_15248,
                    var1 ? 1.0F : Float.intBitsToFloat(1372946800 ^ 1855291760),
                    var1 ? 1.0F : Float.intBitsToFloat(2023094617 + -956734768)
                );
            if (var1) {
                mc.field_1724.method_7277(id_4805);
            }
        }
    }
}
