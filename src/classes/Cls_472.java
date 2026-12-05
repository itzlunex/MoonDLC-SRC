package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Cls_472 {
    private static final Pattern id_7042 = Pattern.compile("\\[(\\d{2}):(\\d{2})\\.(\\d{2,3})\\]");
    private final String id_8039;
    private final String id_6305;
    private final String id_6543;
    private final long id_6359;
    private final List id_6478;
    private final boolean id_8040;
    private static final int id_8041 = 2143956818;
    private static final int id_8042 = 1187715933;
    private static final int id_8043 = 1649521946;
    private static final int id_2796 = 517618145;
    private static final int wibmyii9604yn = -2120585062;
    private static final int zc5pr0ceiugqt = 1312047794;

    public Cls_472(String var1, String var2, String var3, long var4, List var6, boolean var7) {
        this.id_8039 = var1;
        this.id_6305 = var2;
        this.id_6543 = var3;
        this.id_6359 = var4;
        this.id_6478 = var6 != null ? var6 : Collections.emptyList();
        this.id_8040 = var7;
    }



    private static String[] qk696j8nq8x(String var0) {
        return var0.split("\u0004\u001c", -1);
    }

    public String id_8044() {
        int var1 = 1192734284;
        var1 = Integer.rotateLeft(var1 * -1409086633, 15) ^ -2056405993;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 360980535;
        if ((var2 ^ var1) != 360980535) {
            int var10000 = (1385401979 ^ var1) - 31913425;
        }

        return this.id_6543;
    }

    public long Cls_778() {
        int var1 = -1584494685;
        var1 = Integer.rotateLeft(var1 * -732350363, 25) ^ 2097202929;
        int var2 = var1 ^ -993126155;
        if ((var2 ^ var1) != -993126155) {
            int var10000 = (1698733910 ^ var1) + 339434464;
        }

        return this.id_6359;
    }

    public List id_4773() {
        int var1 = 643309479;
        var1 = Integer.rotateLeft(var1 * -908392853, 23) ^ 1338871036;
        int var2 = var1 ^ 213624799;
        if ((var2 ^ var1) != 213624799) {
            int var10000 = (719566968 ^ var1) - -1454947846;
        }

        return this.id_6478;
    }

    private static CallSite id_8045(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -69977897;
            var15 = Integer.rotateLeft(var15 * 1022731431, 28) ^ 1235292148;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 23);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -664227769;
            if ((var16 ^ var15) != -664227769) {
                int var10000 = (599558288 ^ var15) + -1328337818;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_8043 ^ var1.hashCode()) + var5 + id_2796 + var8 ^ id_8043, 19) + id_2796);
            }

            String[] var9 = id_0597(new String(var7));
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

    public boolean id_8046() {
        int var1 = 128483431;
        var1 = Integer.rotateLeft(var1 * 1183822141, 10) ^ -1805762091;
        int var2 = var1 ^ -1660354453;
        if ((var2 ^ var1) != -1660354453) {
            int var10000 = (-1700691956 ^ var1) - -334251581;
        }

        return this.id_8040 && !this.id_6478.isEmpty();
    }

    public String id_4766() {
        int var1 = -790275463;
        var1 = Integer.rotateLeft(var1 * 1412506449, 5) ^ 1206964713;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ 58975272;
        if ((var2 ^ var1) != 58975272) {
            int var10000 = (-748241327 ^ var1) + -512067008;
        }

        return this.id_6305;
    }

    public String id_8047() {
        int var1 = 1812606770;
        var1 = Integer.rotateLeft(var1 * -1882087323, 6) ^ 234417775;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1377592300;
        if ((var2 ^ var1) != -1377592300) {
            int var10000 = (-1041648858 ^ var1) + -150499836;
        }

        return this.id_8039;
    }

    private static CallSite v6vdi9m9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateRight((var4 ^ wibmyii9604yn ^ var1.hashCode()) + var5 + zc5pr0ceiugqt + var8 ^ wibmyii9604yn, 14) + zc5pr0ceiugqt
                );
            }

            String[] var9 = qk696j8nq8x(new String(var7));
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

    public static Cls_472 id_6959(String var0, String var1, String var2, long var3, String var5) {
        try {
            int var22 = -1793129421;
            var22 = Integer.rotateLeft(var22 * 871466763, 22) ^ 2122392733;
            var22 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var22, 12);
            var22 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var22, 5);
            int var23 = var22 ^ -692141676;
            if ((var23 ^ var22) != -692141676) {
                int var10000 = (1134675367 ^ var22) - -914383419;
            }

            if ((840 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var24) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var5 != null && !var5.trim().isEmpty()) {
            ArrayList<id_4753> var6 = new ArrayList<>();
            String[] var7 = var5.split("\\r?\\n");

            for (String var11 : var7) {
                String var12 = var11.trim();
                if (!var12.isEmpty()) {
                    Matcher var13 = id_7042.matcher(var12);
                    ArrayList<Long> var14 = new ArrayList<>();

                    int var15;
                    for (var15 = 0; var13.find(); var15 = var13.end()) {
                        long var16 = Long.parseLong(var13.group(1));
                        double var18 = Double.parseDouble(var13.group(2));
                        long var20 = (long)(
                            var16 * (5725915991875265749L ^ 5725915991875309237L)
                                + var18 * Double.longBitsToDouble(1918659064283553956L ^ 6498468041598460068L)
                        );
                        var14.add(id_8048(var20));
                    }

                    if (!var14.isEmpty()) {
                        String var31 = id_8049(var12, var15).trim();
                        if (!var31.isEmpty()) {
                            for (Long var33 : var14) {
                                var6.add(new id_4753(var33, var31));
                            }
                        }
                    }
                }
            }

            if (var6.isEmpty()) {
                return id_5793(var0, var1, var2, var3);
            }

            var6.sort(Cls_472::id_8050);
            ArrayList var25 = new ArrayList(var6.size());

            for (int var26 = 0; var26 < var6.size(); var26++) {
                id_4753 var27 = (id_4753)var6.get(var26);
                long var28 = var27.id_1689;
                long var29 = var26 + 1 < var6.size() ? ((id_4753)var6.get(var26 + 1)).id_1689 : var28 + (-1102486089643352511L ^ -1102486089643356203L);
                long var30 = var29 - var28;
                long var32;
                if (var30 > (29390218409404148L ^ 29390218409409964L)) {
                    var32 = var28
                        + Math.min(
                            var30,
                            Math.max(-7968123012171344814L ^ -7968123012171341846L, var27.id_7374.length() * (-8431337981903914155L ^ -8431337981903914181L))
                        );
                } else {
                    var32 = Math.max(var28 + (-2387126318909211587L ^ -2387126318909210851L), var29 - (6411073095777135743L ^ 6411073095777135663L));
                }

                List var19 = id_8051(var27.id_7374, var28, var32);
                var25.add(new id_4759(var28, var32, var27.id_7374, var19));
            }

            return new Cls_472(var0, var1, var2, var3, var25, true);
        } else {
            return id_8052(var0, var1, var2, var3);
        }
    }

    public id_4759 id_4760(long var1) {
        int var6 = 414052329;
        var6 = Integer.rotateLeft(var6 * 710743631, 5) ^ -587594169;
        var6 = System.identityHashCode(this) ^ var6;
        int var7 = var6 ^ 119659720;
        if ((var7 ^ var6) != 119659720) {
            int var10000 = (529281825 ^ var6) - -355873005;
        }

        if (this.id_6478.isEmpty()) {
            return null;
        }

        if (var1 < ((id_4759)this.id_6478.get(0)).id_8053()) {
            return (id_4759)this.id_6478.get(0);
        }

        for (int var3 = 0; var3 < this.id_6478.size(); var3++) {
            id_4759 var4 = (id_4759)this.id_6478.get(var3);
            if (var1 >= var4.id_8053() && var1 <= id_8054(var4)) {
                return var4;
            }

            if (var1 < id_5752(var4)) {
                if (var3 > 0) {
                    id_4759 var5 = (id_4759)this.id_6478.get(var3 - 1);
                    if (var1 - id_8055(var5) < var4.id_8053() - var1) {
                        return var5;
                    }

                    return var4;
                }

                return var4;
            }
        }

        return (id_4759)this.id_6478.get(this.id_6478.size() - 1);
    }

    public int id_7637(long var1) {
        int var5 = id_6342.id_0565(-1708053579);
        int var6 = var5 ^ 1696742973;
        if ((var6 ^ var5) != 1696742973) {
            int var10000 = Integer.rotateLeft(-15526520 ^ var5, 18) + -408077645;
        }

        if (this.id_6478.isEmpty()) {
            return -1;
        }

        for (int var3 = 0; var3 < this.id_6478.size(); var3++) {
            id_4759 var4 = (id_4759)this.id_6478.get(var3);
            if (var1 >= var4.id_8053() && var1 <= id_6933(var4)) {
                return var3;
            }

            if (var1 < id_7983(var4)) {
                return var3 > 0 ? var3 - 1 : 0;
            }
        }

        return this.id_6478.size() - 1;
    }

    public static Cls_472 id_8056(String var0, String var1, String var2, long var3) {
        int var10 = 367942679;
        var10 = Integer.rotateLeft(var10 * 1916633693, 10) ^ -1447516487;
        var10 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var10, 2);
        var10 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var10, 15);
        int var11 = var10 ^ 1342313911;
        if ((var11 ^ var10) != 1342313911) {
            int var10000 = (1173113248 ^ var10) + 936570148;
        }

        if (!id_0469()) {
            Cls_834.id_0022();
            throw null;
        }

        String var5;
        if (var1 == null || id_8057(var1)) {
            var5 = id_3075("Music Pl", "aying");
        } else if (var2 != null && !var2.isEmpty()) {
            var5 = var1 + " • " + var2;
        } else {
            var5 = var1;
        }

        long var6 = var3 > 0L ? var3 : 4084352354385236264L ^ 4084352354385279144L;
        List var8 = id_8058(var5, 0L, var6);
        List var9 = List.of(new id_4759(0L, var6, var5, var8));
        return new Cls_472(var0, var1, var2, var3, var9, false);
    }

    private static String id_8059(String var0, int var1, int var2, int var3) {
        int var6 = 1850120137;
        var6 = Integer.rotateLeft(var6 * 315192981, 5) ^ 1623567883;
        var6 = var1 ^ var6;
        var6 = var3 ^ var6;
        int var7 = var6 ^ -623264990;
        if ((var7 ^ var6) != -623264990) {
            int var10000 = (-1264636693 ^ var6) - -1771458947;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -12354163) + var5 ^ id_8041, 18) ^ var2 + id_8042);
        }

        return new String(var4);
    }

    private static long id_5752(id_4759 var0) {
        int var1 = id_6342.id_0565(957898228);
        int var2 = var1 ^ -1760314692;
        if ((var2 ^ var1) != -1760314692) {
            int var10000 = Integer.rotateLeft(-1374951608 ^ var1, 8) + 399417587;
        }

        return var0.id_8053();
    }

    private static List id_8060(String var0, long var1, long var3) {
        int var18 = -1859298589;
        var18 = Integer.rotateLeft(var18 * 811519915, 5) ^ 1435667660;
        var18 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var18;
        var18 = (int)var1 ^ var18;
        int var19 = var18 ^ -1547558389;
        if ((var19 ^ var18) != -1547558389) {
            int var10000 = (854554856 ^ var18) - -2105968283;
        }

        ArrayList var5 = new ArrayList();
        String[] var6 = var0.trim().split("\\s+");
        if (var6.length != 0 && !var6[0].isEmpty()) {
            int var7 = 0;
            int[] var8 = new int[var6.length];

            for (int var9 = 0; var9 < var6.length; var9++) {
                int var10 = Math.max(1, var6[var9].length());
                var8[var9] = var10;
                var7 += var10;
            }

            long var20 = Math.max(1308426110928318639L ^ 1308426110928318783L, var3 - var1);
            long var11 = var1;

            for (int var13 = 0; var13 < var6.length; var13++) {
                long var14 = Math.round((double)var8[var13] / var7 * var20);
                var14 = Math.max(501865041641091891L ^ 501865041641091915L, var14);
                long var16 = var13 == var6.length - 1 ? var3 : var11 + var14;
                var5.add(new id_4285(var6[var13], var11, var16));
                var11 = var16;
            }

            return var5;
        } else {
            return var5;
        }
    }

    private static long id_8054(id_4759 var0) {
        int var1 = 205093175;
        var1 = Integer.rotateLeft(var1 * -1117571005, 21) ^ 830933784;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1370618971;
        if ((var2 ^ var1) != 1370618971) {
            int var10000 = (1569228140 ^ var1) - 893103542;
        }

        return var0.id_5631();
    }

    private static int id_8050(id_4753 var0, id_4753 var1) {
        int var2 = id_6342.id_0565(289984100);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 26);
        int var3 = var2 ^ -1256991035;
        if ((var3 ^ var2) != -1256991035) {
            int var10000 = Integer.rotateLeft(-1537533791 ^ var2, 7) + -345662790;
            var10000 = (int)(7415659043241651023L ^ var2 ^ -8050040185465249790L);
        }

        return Long.compare(var0.id_1689, var1.id_1689);
    }

    private static boolean id_0469() {
        int var0 = -1306996954;
        var0 = Integer.rotateLeft(var0 * -2142478659, 23) ^ -274132800;
        int var1 = var0 ^ 1443870076;
        if ((var1 ^ var0) != 1443870076) {
            int var10000 = (-468223398 ^ var0) - -843636018;
        }

        return Cls_834.id_0021();
    }

    private static String id_8049(String var0, int var1) {
        int var2 = -1541564368;
        var2 = Integer.rotateLeft(var2 * -692544953, 11) ^ -1876598806;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1385991434;
        if ((var3 ^ var2) != 1385991434) {
            int var10000 = (-159312582 ^ var2) + -2124821931;
        }

        return var0.substring(var1);
    }

    private static long id_6933(id_4759 var0) {
        int var1 = -1198147687;
        var1 = Integer.rotateLeft(var1 * -1562896485, 25) ^ 169722924;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ -620493411;
        if ((var2 ^ var1) != -620493411) {
            int var10000 = (1670492676 ^ var1) - 1518162342;
        }

        return var0.id_5631();
    }

    private static Long id_8048(long var0) {
        int var2 = 298073108;
        var2 = Integer.rotateLeft(var2 * -457417693, 8) ^ 273267432;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ 795108250;
        if ((var3 ^ var2) != 795108250) {
            int var10000 = (1050697614 ^ var2) - 536509370;
        }

        return var0;
    }

    private static List id_8051(String var0, long var1, long var3) {
        int var5 = id_6342.id_0565(699017346);
        var5 = Integer.rotateRight((int)var1 ^ var5, 7);
        var5 = Integer.rotateLeft((int)var3 ^ var5, 21);
        int var6 = var5 ^ 62425893;
        if ((var6 ^ var5) != 62425893) {
            int var10000 = Integer.rotateRight(705864615 ^ var5, 8) - 480211060;
        }

        return id_8060(var0, var1, var3);
    }

    private static String id_8061(String var0, int var1, int var2, int var3) {
        int var4 = -1141775271;
        var4 = Integer.rotateLeft(var4 * -1494597301, 20) ^ 922097573;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 25);
        var4 = Integer.rotateRight(var1 ^ var4, 27);
        int var5 = var4 ^ 1654656294;
        if ((var5 ^ var4) != 1654656294) {
            int var10000 = (-648943233 ^ var4) + 456251164;
        }

        return id_8059(var0, var1, var2, var3);
    }

    private static long id_7983(id_4759 var0) {
        int var1 = 238665315;
        var1 = Integer.rotateLeft(var1 * 2061217715, 16) ^ -615228843;
        int var2 = var1 ^ -1493190558;
        if ((var2 ^ var1) != -1493190558) {
            int var10000 = (-1463417343 ^ var1) - -1170622107;
        }

        return var0.id_8053();
    }

    private static List id_8058(String var0, long var1, long var3) {
        int var5 = id_6342.id_0565(-125762407);
        var5 = Integer.rotateLeft((int)var1 ^ var5, 22);
        int var6 = var5 ^ 1543795978;
        if ((var6 ^ var5) != 1543795978) {
            int var10000 = (Integer.rotateRight(-1534758509 ^ var5, 7) + -259629048) * -1534758509;
        }

        return id_8060(var0, var1, var3);
    }

    private static String[] id_0597(String var0) {
        int var1 = -728853359;
        var1 = Integer.rotateLeft(var1 * -215388273, 27) ^ 1507302395;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ -1918423918;
        if ((var2 ^ var1) != -1918423918) {
            int var10000 = (1495906307 ^ var1) + 141057398;
        }

        return var0.split("\u0004\u001b", -1);
    }

    private static boolean id_8057(String var0) {
        int var1 = 643470673;
        var1 = Integer.rotateLeft(var1 * -857137079, 18) ^ -1339823355;
        int var2 = var1 ^ -417927302;
        if ((var2 ^ var1) != -417927302) {
            int var10000 = (-1051952597 ^ var1) - -1414718441;
        }

        return var0.isEmpty();
    }

    private static String id_3075(String var0, String var1) {
        int var2 = 1554745805;
        var2 = Integer.rotateLeft(var2 * -22760501, 18) ^ -707637909;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 24);
        int var3 = var2 ^ 431822249;
        if ((var3 ^ var2) != 431822249) {
            int var10000 = (1159109732 ^ var2) + -1312412575;
        }

        return var0.concat(var1);
    }

    private static long id_8055(id_4759 var0) {
        int var1 = -694907572;
        var1 = Integer.rotateLeft(var1 * -678122501, 24) ^ -463859002;
        int var2 = var1 ^ 1408588893;
        if ((var2 ^ var1) != 1408588893) {
            int var10000 = (-2057187055 ^ var1) - -918942282;
        }

        return var0.id_5631();
    }

    private static Cls_472 id_8052(String var0, String var1, String var2, long var3) {
        int var5 = -15711771;
        var5 = Integer.rotateLeft(var5 * 2137075533, 10) ^ 2058297166;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 28);
        var5 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 27);
        int var6 = var5 ^ 507387063;
        if ((var6 ^ var5) != 507387063) {
            int var10000 = (-517055150 ^ var5) + 633065441;
        }

        return id_8056(var0, var1, var2, var3);
    }

    private static Cls_472 id_5793(String var0, String var1, String var2, long var3) {
        int var5 = id_6342.id_0565(952085125);
        int var6 = var5 ^ 422163619;
        if ((var6 ^ var5) != 422163619) {
            int var10000 = Integer.rotateRight(563486246 ^ var5, 7) - 361448917;
        }

        return id_8056(var0, var1, var2, var3);
    }
}
