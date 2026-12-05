package us.m0vy.moondlc.m0vyguard;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1657;
import net.minecraft.class_310;

@ModuleInfo(name = "Auto Message", category = ModuleCategory.id_2773, desc = "Sends configurable messages for kills, deaths and timer spam")
public class AutoMessageModule extends ModuleBase {
    private static final String id_0143 = "type your spammer message here";
    private final Cls_214 id_6623 = new Cls_214(this, "On Kill").id_0305(true);
    private final Cls_682 id_6624 = new Cls_682(this, "Kill Message").id_1085("%player% d".concat("eleted"));
    private final Cls_214 id_6625 = new Cls_214(this, "On Death").id_0305(false);
    private final Cls_682 id_6626 = new Cls_682(this, "Deat".concat("h Message")).id_1085("nice try %".concat("player%"));
    private final Cls_214 id_6627 = new Cls_214(this, "Spammer").id_0305(false);
    private final Cls_366 id_5699 = new Cls_366(this, "Spam Delay", this::id_6628)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-132137024 ^ -1167081536))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(918611834 ^ -692000899, 27)))
        .id_0157(Float.intBitsToFloat(526274632 ^ 1583239240));
    private final Cls_214 id_6629 = new Cls_214(this, "Anti Spam").id_0305(true);
    private final Map id_6630 = new ConcurrentHashMap();
    private final Random id_6631 = new Random();
    private long id_6632;
    private long id_6633;
    private final Cls_255<Cls_048> id_6634 = this::id_6635;
    private final Cls_255<Cls_235> id_2172 = this::id_3213;
    private final Cls_255<Cls_024> id_6636 = this::id_5737;
    private static final int id_6637 = -2005903156;
    private static final int id_3583 = -1429375589;
    private static final int id_6638 = -1078423020;
    private static final int id_0832 = 121858951;
    private static final int rdc9fepyqlglt = -747959827;
    private static final int cjcbt6qtitaww = -1406193754;



    @Override
    public void nc() {
        int var1 = -231698682;
        var1 = Integer.rotateLeft(var1 * -2124658309, 25) ^ 82088001;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -529707600;
        if ((var2 ^ var1) != -529707600) {
            int var10000 = (308134582 ^ var1) + -766687369;
        }

        this.id_6630.clear();
        this.id_6632 = 0L;
        this.id_6633 = 0L;
    }

    private static String id_4777(String var0, int var1, int var2, int var3) {
        int var4 = id_1441.id_6639(-1143124020);
        var4 = Integer.rotateRight(var2 ^ var4, 22);
        int var5 = var4 ^ -2082318830;
        if ((var5 ^ var4) != -2082318830) {
            int var10000 = (Integer.rotateRight(943659486 ^ var4, 10) - -738082531) * 943659487;
        }

        return id_4404(var0, var1, var2, var3);
    }

    private static String id_4404(String var0, int var1, int var2, int var3) {
        int var6 = -2014430759;
        var6 = Integer.rotateLeft(var6 * 2054128385, 20) ^ 208424844;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ -39381337;
        if ((var7 ^ var6) != -39381337) {
            int var10000 = (2051616638 ^ var6) - -2122424663;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 10548373 ^ var2 ^ var5 * -1804544409 ^ id_6637, 17) ^ id_3583);
        }

        return new String(var4);
    }

    private static String id_5523(String var0, int var1, int var2, int var3) {
        int var4 = -1899536785;
        var4 = Integer.rotateLeft(var4 * -1403769075, 27) ^ -1101351734;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -512593925;
        if ((var5 ^ var4) != -512593925) {
            int var10000 = (1874145684 ^ var4) - 1330878094;
        }

        return id_4404(var0, var1, var2, var3);
    }

    private static String[] id_6640(String var0) {
        int var5 = 1776882631;
        var5 = Integer.rotateLeft(var5 * -662077197, 26) ^ -672830066;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -1579531758;
        if ((var6 ^ var5) != -1579531758) {
            int var10000 = (-936160811 ^ var5) - 1501274248;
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

    private static String[] eg3jvyevzgfr4(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_6641(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 574959060;
            var15 = Integer.rotateLeft(var15 * -661479277, 24) ^ -19060828;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 14);
            var15 = Integer.rotateLeft((var6 != null ? System.identityHashCode(var6) : 0) ^ var15, 10);
            int var16 = var15 ^ -785180346;
            if ((var16 ^ var15) != -785180346) {
                int var10000 = (-210357102 ^ var15) - 2108278536;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6638 ^ var1.hashCode() ^ var5 + id_0832 + var8 * -1133538273) + id_6638) ^ id_0832);
            }

            String[] var9 = id_6640(new String(var7));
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

    private boolean id_6628() {
        int var1 = -1148904713;
        var1 = Integer.rotateLeft(var1 * 714187125, 8) ^ -1413337914;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 808445909;
        if ((var2 ^ var1) != 808445909) {
            int var10000 = (-1951728350 ^ var1) + -58915621;
        }

        return !this.id_6627.id_0179();
    }

    private static CallSite zhdesu72ei(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ rdc9fepyqlglt ^ var1.hashCode()) + var5 + cjcbt6qtitaww + var8 ^ rdc9fepyqlglt, 5) + cjcbt6qtitaww
                );
            }

            String[] var9 = eg3jvyevzgfr4(new String(var7));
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

    private String id_6642() {
        int var3 = -1217706259;
        var3 = Integer.rotateLeft(var3 * -356311311, 4) ^ -1284550470;
        int var4 = var3 ^ -68058268;
        if ((var4 ^ var3) != -68058268) {
            int var10000 = (1285211529 ^ var3) + -1783440439;
        }

        Path var1 = this.id_6643();
        id_6644(this, var1);

        try {
            String var2 = id_6645(var1, StandardCharsets.UTF_8).replace("\r", " ").replace("\n", " ").trim();
            return id_6646(var2)
                ? "type your spam".concat(id_4404("ã¨±á‹˜æ¯­äƒ™é¦·\uf651ì½¥â„ç´°å—”ê‹©id_6647í‚ â¥Œid_6648å¼€", 1140671155 ^ 1194059658, id_6649(1285696287) ^ 1736120900, -705561779 ^ -507824062))
                : var2;
        } catch (IOException var5) {
            return "type your spamm".concat("er message here");
        }
    }

    private void id_6650() {
        int var4 = -740038174;
        var4 = Integer.rotateLeft(var4 * -992660375, 13) ^ 672742329;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ 388061486;
        if ((var5 ^ var4) != 388061486) {
            int var10000 = (-993873716 ^ var4) - 1641155;
        }

        long var1 = System.currentTimeMillis();
        Iterator var3 = this.id_6630.entrySet().iterator();

        while (var3.hasNext()) {
            if (var1 - (Long)((Entry)var3.next()).getValue() > (3054769831760707704L ^ 3054769831760719512L)) {
                var3.remove();
            }
        }
    }

    private void id_5737(Cls_024 var1) {
        try {
            int var6 = 1234616834;
            var6 = Integer.rotateLeft(var6 * 33582851, 18) ^ 346870351;
            var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 14);
            int var7 = var6 ^ -676423270;
            if ((var7 ^ var6) != -676423270) {
                int var10000 = (-1640473704 ^ var6) - 1378723034;
            }

            if ((785 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_6650();
        if (this.id_6627.id_0179() && mc.field_1724 != null && mc.field_1687 != null) {
            long var2 = System.currentTimeMillis();
            long var4 = (long)(this.id_5699.id_0175() * Float.intBitsToFloat(-1183044867 + -1963076349));
            if (var2 - this.id_6633 >= var4) {
                this.id_6651(this.id_6642(), mc.field_1724.method_5477().getString());
                this.id_6633 = var2;
            }
        }
    }

    private void id_3213(Cls_235 var1) {
        try {
            int var6 = -1883714061;
            var6 = Integer.rotateLeft(var6 * -357980441, 5) ^ -295230824;
            int var7 = var6 ^ -709076535;
            if ((var7 ^ var6) != -709076535) {
                int var10000 = (1510249530 ^ var6) + 1939858740;
            }

            if ((848 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null) {
            if (var1.id_4797() instanceof class_1657 var2) {
                if (var2 == mc.field_1724) {
                    if (this.id_6625.id_0179()) {
                        String var10 = "";
                        if (var1.id_4148().method_5529() instanceof class_1657 var4) {
                            var10 = var4.method_5477().getString();
                        } else {
                            var10 = mc.field_1724.method_5477().getString();
                        }

                        this.id_6651(this.id_6626.id_1111(), var10);
                    }
                } else if (this.id_6623.id_0179()) {
                    Long var9 = (Long)this.id_6630.get(var2.method_5667());
                    if (var9 != null && System.currentTimeMillis() - var9 <= (-6130447088405525184L ^ -6130447088405519456L)) {
                        this.id_6651(this.id_6624.id_1111(), var2.method_5477().getString());
                        this.id_6630.remove(var2.method_5667());
                    }
                }
            }
        }
    }

    private void id_6635(Cls_048 var1) {
        int var4 = id_1441.id_6639(-1572004665);
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 11);
        int var5 = var4 ^ -436237662;
        if ((var5 ^ var4) != -436237662) {
            int var10000 = Integer.rotateLeft(1202886245 ^ var4, 11) - -1291987594;
            var10000 = (int)(-8863022115388593329L ^ var4 ^ -8232435970373802031L);
        }

        if (var1.id_0453() instanceof class_1657 var2 && mc.field_1724 != null && var2 != mc.field_1724) {
            this.id_6630.put(var2.method_5667(), System.currentTimeMillis());
        }
    }

    private String id_2753() {
        int var4 = -230514608;
        var4 = Integer.rotateLeft(var4 * 264935675, 23) ^ 1289103156;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 9);
        int var5 = var4 ^ 1991623207;
        if ((var5 ^ var4) != 1991623207) {
            int var10000 = (-2064162185 ^ var4) - -178462966;
        }

        String var1 = "abcdefghijklmnopqrst".concat("uvwxyz0123456789");
        StringBuilder var2 = new StringBuilder(4);

        for (int var3 = 0; var3 < 4; var3++) {
            var2.append(
                id_6652("abcdefghijk", "lmnopqrstuvwxy")
                    .concat("z0123456789")
                    .charAt(
                        this.id_6631
                            .nextInt(
                                id_4777(
                                        "éœˆë¿ªì›‰\ueda8ã’Šå­§æ‰„è¤ªí€\uf8ecà¿’åš·ç¶",
                                        Integer.rotateLeft(447198322 ^ -1857419568, 27),
                                        id_6653(65016294) ^ 525334234,
                                        Integer.rotateLeft(-1492061537 ^ 1068228885, 25)
                                    )
                                    .concat("nopqrstuv")
                                    .concat("wxyz0123456789")
                                    .length()
                            )
                    )
            );
        }

        return id_6654(var2);
    }

    private void id_6651(String var1, String var2) {
        int var7 = 1862931221;
        var7 = Integer.rotateLeft(var7 * -1278295747, 7) ^ -1957594662;
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        var7 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var7;
        int var8 = var7 ^ -836928239;
        if ((var8 ^ var7) != -836928239) {
            int var10000 = (-1592300028 ^ var7) - 1240667750;
        }

        if (mc.field_1724 != null && mc.method_1562() != null) {
            long var3 = id_6655();
            if (var3 - this.id_6632 >= (-1584243813120782243L ^ -1584243813120781351L)) {
                String var5 = var2 == null ? "" : var2;
                String var6 = var1.replace("%player%", var5).trim();
                if (!id_6656(var6)) {
                    if (this.id_6629.id_0179()) {
                        var6 = var6 + " [" + id_6657(this) + "]";
                    }

                    mc.field_1724.field_3944.method_45729(var6);
                    this.id_6632 = var3;
                }
            }
        }
    }

    private static int id_6658(int var0) {
        int var1 = id_1441.id_6639(-447637227);
        int var2 = var1 ^ 1559290092;
        if ((var2 ^ var1) != 1559290092) {
            int var10000 = (Integer.rotateLeft(-1180599815 ^ var1, 10) + 2129355874) * -1180599815;
            var10000 = (int)(8868669328704465743L ^ var1 ^ 5978672653793844214L);
        }

        return Integer.reverse(var0);
    }

    private static String id_2594(String var0, int var1, int var2, int var3) {
        int var4 = id_1441.id_6639(-1398625710);
        var4 = Integer.rotateLeft(var3 ^ var4, 3);
        int var5 = var4 ^ -1394520643;
        if ((var5 ^ var4) != -1394520643) {
            int var10000 = Integer.rotateRight(4450287 ^ var4, 3) - 211203372;
        }

        return id_4404(var0, var1, var2, var3);
    }

    private static String id_6659(String var0, int var1, int var2, int var3) {
        int var4 = -1993903291;
        var4 = Integer.rotateLeft(var4 * -1430494381, 24) ^ 1789694324;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 12);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -854613481;
        if ((var5 ^ var4) != -854613481) {
            int var10000 = (1143525714 ^ var4) + -376477914;
        }

        return id_4404(var0, var1, var2, var3);
    }

    private static String id_2505(String var0) {
        int var1 = -561728519;
        var1 = Integer.rotateLeft(var1 * 77177911, 25) ^ 1043763615;
        int var2 = var1 ^ -2072747742;
        if ((var2 ^ var1) != -2072747742) {
            int var10000 = (1525732059 ^ var1) + -346533;
        }

        return var0.toLowerCase();
    }

    private void id_5910(Path var1) {
        try {
            try {
                int var3 = -1183152122;
                var3 = Integer.rotateLeft(var3 * -151410151, 4) ^ -25041280;
                var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
                int var4 = var3 ^ 436674825;
                if ((var4 ^ var3) != 436674825) {
                    int var10000 = (-1552045809 ^ var3) + -417813695;
                }

                if ((137 & 0) != 0) {
                    throw new RuntimeException();
                }
            } catch (RuntimeException var5) {
                throw null;
            }

            if (Cls_834.id_0025()) {
                throw null;
            }

            id_3995(var1.getParent(), new FileAttribute[0]);
            if (!Files.exists(var1)) {
                Files.writeString(
                    var1,
                    id_4404("ä»ºæ˜–á¼½ã‘Ž\ued28èŠŸë®«åƒà§±â…í˜­è½Œê‘»å¶–", id_6516(1712919224 ^ 325251128, 6), 1378620594 + 675149733, -1406882243 - 2052857832).concat("mer message here"),
                    StandardCharsets.UTF_8
                );
            }
        } catch (IOException var6) {
        }
    }

    private static void id_6644(AutoMessageModule var0, Path var1) {
        int var2 = 2064580747;
        var2 = Integer.rotateLeft(var2 * 1604470997, 16) ^ 268973203;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 8);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -983457886;
        if ((var3 ^ var2) != -983457886) {
            int var10000 = (-1100046551 ^ var2) - 419994299;
        }

        var0.id_5910(var1);
    }

    private static int id_6653(int var0) {
        int var1 = id_1441.id_6639(-545405150);
        int var2 = var1 ^ 669087131;
        if ((var2 ^ var1) != 669087131) {
            int var10000 = (Integer.rotateLeft(-123948359 ^ var1, 18) + 525812642) * -123948359;
            var10000 = (int)(4192319657058036559L ^ var1 ^ -4289534496610854515L);
        }

        return Integer.reverse(var0);
    }

    private static String id_6645(Path var0, Charset var1) throws IOException {
        int var2 = -1046774015;
        var2 = Integer.rotateLeft(var2 * -1499934867, 14) ^ 1325976252;
        int var3 = var2 ^ 580608465;
        if ((var3 ^ var2) != 580608465) {
            int var10000 = (-486531376 ^ var2) - -26293971;
        }

        return Files.readString(var0, var1);
    }

    private static int id_6649(int var0) {
        int var1 = id_1441.id_6639(-1467133140);
        int var2 = var1 ^ 1841741328;
        if ((var2 ^ var1) != 1841741328) {
            int var10000 = (Integer.rotateLeft(-984879812 ^ var1, 11) - -393258625) * -984879811;
        }

        return Integer.reverse(var0);
    }

    private static String id_0129(String var0, int var1, int var2, int var3) {
        int var4 = 1159454320;
        var4 = Integer.rotateLeft(var4 * 2102541467, 7) ^ -198060719;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 18);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -908416395;
        if ((var5 ^ var4) != -908416395) {
            int var10000 = (-1933478907 ^ var4) - 1406384738;
        }

        return id_4404(var0, var1, var2, var3);
    }

    private static long id_6655() {
        int var0 = id_1441.id_6639(295714026);
        int var1 = var0 ^ 1944837802;
        if ((var1 ^ var0) != 1944837802) {
            int var10000 = Integer.rotateLeft(1649140288 ^ var0, 15) + -343014149;
        }

        return System.currentTimeMillis();
    }

    private static String id_6657(AutoMessageModule var0) {
        int var1 = -349513478;
        var1 = Integer.rotateLeft(var1 * -859762971, 4) ^ -1037226058;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ 1389390041;
        if ((var2 ^ var1) != 1389390041) {
            int var10000 = (-1174753245 ^ var1) - -591617963;
        }

        return var0.id_2753();
    }

    private static String id_6660(String var0, int var1, int var2, int var3) {
        int var4 = -815113568;
        var4 = Integer.rotateLeft(var4 * -637588307, 23) ^ -1896785116;
        var4 = Integer.rotateLeft(var2 ^ var4, 7);
        var4 = var3 ^ var4;
        int var5 = var4 ^ 810740666;
        if ((var5 ^ var4) != 810740666) {
            int var10000 = (-13061862 ^ var4) - 1900824852;
        }

        return id_4404(var0, var1, var2, var3);
    }

    private static int id_6516(int var0, int var1) {
        int var2 = 742767915;
        var2 = Integer.rotateLeft(var2 * 1638313207, 16) ^ -278755758;
        var2 = var0 ^ var2;
        int var3 = var2 ^ -2067712576;
        if ((var3 ^ var2) != -2067712576) {
            int var10000 = (-1467709205 ^ var2) + -1335206321;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_6661(String var0, int var1, int var2, int var3) {
        int var4 = id_1441.id_6639(661340117);
        var4 = Integer.rotateLeft(var3 ^ var4, 20);
        int var5 = var4 ^ -450418944;
        if ((var5 ^ var4) != -450418944) {
            int var10000 = (Integer.rotateLeft(-1035200299 ^ var4, 11) - -1953193722) * -1035200299;
            var10000 = (int)(71695752301439823L ^ var4 ^ -8025270387514692564L);
        }

        return id_4404(var0, var1, var2, var3);
    }

    private static boolean id_6656(String var0) {
        int var1 = 134715122;
        var1 = Integer.rotateLeft(var1 * -332866599, 3) ^ 43052895;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 903475050;
        if ((var2 ^ var1) != 903475050) {
            int var10000 = (1037990296 ^ var1) - 703578036;
        }

        return var0.isEmpty();
    }

    private static boolean id_6646(String var0) {
        int var1 = -1171172304;
        var1 = Integer.rotateLeft(var1 * 701905861, 7) ^ 1938549276;
        int var2 = var1 ^ -869481396;
        if ((var2 ^ var1) != -869481396) {
            int var10000 = (1981649020 ^ var1) + -570755873;
        }

        return var0.isEmpty();
    }

    private static String id_6652(String var0, String var1) {
        int var2 = 938498233;
        var2 = Integer.rotateLeft(var2 * 218571311, 12) ^ -1107841565;
        int var3 = var2 ^ 1842352826;
        if ((var3 ^ var2) != 1842352826) {
            int var10000 = (1512065539 ^ var2) - -1183124050;
        }

        return var0.concat(var1);
    }

    private static String id_6654(StringBuilder var0) {
        int var1 = -456915606;
        var1 = Integer.rotateLeft(var1 * -326659823, 16) ^ 363743968;
        int var2 = var1 ^ 1295498038;
        if ((var2 ^ var1) != 1295498038) {
            int var10000 = (-1443643812 ^ var1) + -2041440269;
        }

        return var0.toString();
    }

    private static Path id_3995(Path var0, FileAttribute[] var1) throws IOException {
        int var2 = id_1441.id_6639(1436905517);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -466379738;
        if ((var3 ^ var2) != -466379738) {
            int var10000 = Integer.rotateRight(-1315509237 ^ var2, 9) + -2052836208;
        }

        return Files.createDirectories(var0, var1);
    }

    private Path id_6643() {
        int var1 = 1426631410;
        var1 = Integer.rotateLeft(var1 * 1136956301, 14) ^ 70190850;
        int var2 = var1 ^ -1828391716;
        if ((var2 ^ var1) != -1828391716) {
            int var10000 = (-972267986 ^ var1) - -1398127693;
        }

        return class_310.method_1551()
            .field_1697
            .toPath()
            .resolve(id_2505(id_4404("ç„™å§š\u20f8à®ŸíŠ¶ëµè‘½", id_6658(-670984590) ^ -780484400, Integer.rotateLeft(-2124127595 ^ -866535738, 3), 1719226365 + 366054460)))
            .resolve("spammer.txt");
    }
}
