package us.m0vy.moondlc.m0vyguard;

import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_2561;

public class Cls_812 {
    private final List<Cls_046> id_3905 = new ArrayList<>();
    private String id_11326 = ".";
    private static final int id_8629 = -583800718;
    private static final int id_1350 = 1796278392;
    private static final int id_11481 = -1462138913;
    private static final int id_11482 = 1908519908;
    private static final int x92p9qa1s = 446628155;
    private static final int yi4bqd6be24ns = 1040625902;



    public void id_11483() {
        int var1 = -1399006750;
        var1 = Integer.rotateLeft(var1 * 134912495, 24) ^ -1600447272;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -57543139;
        if ((var2 ^ var1) != -57543139) {
            int var10000 = (1343041535 ^ var1) - 1522813811;
        }

        this.id_6444(new Cls_437().id_4169());
        this.id_6444(new Cls_502().id_8421());
        this.id_6444(new Cls_610().id_9434());
        id_7986(this, new Cls_816().id_11484());
        this.id_6444(new Cls_562().id_8104());
        id_8392(this, id_7471(new Cls_199()));
        this.id_6444(Cls_027(new Cls_667()));
        this.id_6444(id_11485(new Cls_453()));
        id_11486(this, new Cls_035().id_0947());
        this.id_6444(new Cls_022().id_0048());
        id_7358(this, new Cls_676().id_10144());
        this.id_6444(id_4431(new Cls_379()));
    }

    public String id_4970() {
        int var1 = -1355130171;
        var1 = Integer.rotateLeft(var1 * -635173665, 13) ^ -1131161661;
        int var2 = var1 ^ -1728362761;
        if ((var2 ^ var1) != -1728362761) {
            int var10000 = (935402546 ^ var1) - -1982418937;
        }

        return this.id_11326;
    }

    public void id_6444(Cls_046 var1) {
        int var2 = 539110309;
        var2 = Integer.rotateLeft(var2 * 1677666645, 21) ^ -777173908;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -539855223;
        if ((var3 ^ var2) != -539855223) {
            int var10000 = (-1024724 ^ var2) + 1344095070;
        }

        this.id_3905.add(var1);
    }

    public List id_11487() {
        int var1 = Cls_070.id_1482(-1315371288);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -1226655864;
        if ((var2 ^ var1) != -1226655864) {
            int var10000 = Integer.rotateLeft(125546848 ^ var1, 3) + -329770533;
        }

        return Collections.unmodifiableList(this.id_3905);
    }

    private static CallSite k8o2x918fm(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ x92p9qa1s ^ var1.hashCode() ^ var5 + yi4bqd6be24ns ^ var8 * 1196815433 ^ x92p9qa1s, 11)
                        ^ yi4bqd6be24ns
                );
            }

            String[] var9 = ehfguajk(new String(var7));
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

    private static CallSite id_6817(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 427929697;
            var15 = Integer.rotateLeft(var15 * -583791829, 13) ^ -1613823448;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 7);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 27);
            int var16 = var15 ^ -1509397438;
            if ((var16 ^ var15) != -1509397438) {
                int var10000 = (-1081484253 ^ var15) - -608732232;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_11481 ^ var1.hashCode() ^ var5 + id_11482 + var8 * -7574811) + id_11481) ^ id_11482);
            }

            String[] var9 = id_7262(new String(var7));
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

    private Cls_745 id_6225(List var1, Cls_046 var2, int var3) {
        int var11 = -2006037342;
        var11 = Integer.rotateLeft(var11 * 1156635477, 4) ^ -732774991;
        var11 = Integer.rotateLeft(System.identityHashCode(this) ^ var11, 7);
        var11 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var11;
        int var12 = var11 ^ -1614787869;
        if ((var12 ^ var11) != -1614787869) {
            int var10000 = (397280833 ^ var11) + -1169954471;
        }

        List<Cls_046> var4 = var2 == null ? this.id_3905 : var2.subcommands();
        if (var3 >= var1.size()) {
            return id_7559(this, var2, var3 - 1);
        }

        String var5 = (String)var1.get(var3);

        for (Cls_046 var7 : var4) {
            for (String var9 : var7.names()) {
                if (var9.equalsIgnoreCase(var5)) {
                    Cls_745 var10 = id_5734(this, var1, var7, var3 + 1);
                    if (var10 != null) {
                        return var10;
                    }

                    return new Cls_745(var7, var3);
                }
            }
        }

        return this.id_7217(var2, var3 - 1);
    }

    private Cls_745 id_7217(Cls_046 var1, int var2) {
        int var3 = Cls_070.id_1482(417236366);
        int var4 = var3 ^ -1192151089;
        if ((var4 ^ var3) != -1192151089) {
            int var10000 = Integer.rotateLeft(-1607486911 ^ var3, 7) + 1780757786;
            var10000 = (int)(7105867106630298447L ^ var3 ^ -4212973302945584917L);
        }

        return var1 != null ? new Cls_745(var1, var2) : null;
    }

    private List id_9741(Cls_046 var1, String[] var2, int var3) {
        int var13 = 1559863299;
        var13 = Integer.rotateLeft(var13 * -1286311823, 18) ^ -1616624107;
        var13 = System.identityHashCode(this) ^ var13;
        var13 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var13, 11);
        int var14 = var13 ^ -271497041;
        if ((var14 ^ var13) != -271497041) {
            int var10000 = (-1289164628 ^ var13) + -1439396921;
        }

        if (!Cls_834.id_0021()) {
            id_11488();
        }

        List<Cls_647> var4 = var1.parameters();
        ArrayList var5 = new ArrayList();
        int var6 = var3 + 1;
        int var7 = var2.length;

        for (Cls_647 var9 : var4) {
            if (var9.vararg()) {
                ArrayList var15 = new ArrayList();

                for (int var11 = var6; var11 < var7; var11++) {
                    Cls_714 var12 = var9.validator().validate(var2[var11]);
                    if (var12 instanceof Cls_609) {
                        return null;
                    }

                    var15.add(((Cls_034)var12).value());
                }

                var5.add(var15);
                return var5;
            }

            if (var6 >= var7) {
                if (var9.required()) {
                    return null;
                }

                var5.add(null);
            } else {
                Cls_714 var10 = id_9493(var9).validate(var2[var6]);
                if (var10 instanceof Cls_609) {
                    return null;
                }

                var5.add(((Cls_034)var10).value());
                var6++;
            }
        }

        return var5;
    }

    public CompletableFuture id_11489(String var1, int var2) {
        try {
            int var22 = 440038459;
            var22 = Integer.rotateLeft(var22 * 1510565833, 8) ^ -2002931076;
            var22 = Integer.rotateRight(System.identityHashCode(this) ^ var22, 27);
            var22 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var22, 12);
            int var23 = var22 ^ 93523335;
            if ((var23 ^ var22) != 93523335) {
                int var10000 = (531200444 ^ var22) - 589523343;
            }

            if ((694 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var24) {
            throw null;
        }

        if (var1.startsWith(this.id_11326) && var2 >= id_10084(this.id_11326)) {
            String var3 = var1.substring(0, Math.min(var2, var1.length()));
            String var4 = var3.substring(this.id_11326.length());
            boolean var5 = var4.endsWith(" ");
            String var6 = var4.trim();
            String[] var7 = var6.isEmpty() ? new String[0] : id_3997(var6, "\\s+");
            List<Cls_046> var8 = this.id_3905;
            Cls_046 var9 = null;
            int var10 = 0;

            for (int var11 = 0; var11 < var7.length; var11++) {
                Cls_046 var12 = this.Cls_351(var8, var7[var11]);
                if (var12 == null) {
                    break;
                }

                var9 = var12;
                var10 = var11 + 1;
                var8 = var12.subcommands();
                if (var8.isEmpty()) {
                    break;
                }
            }

            int var25 = var7.length - var10;
            String var26 = !var5 && var7.length > 0 ? var7[var7.length - 1] : "";
            int var13 = id_11490(this.id_11326.length(), var1.lastIndexOf(Integer.rotateLeft(-732099696 ^ -1000535152, 9), Math.max(0, var2 - 1)) + 1);
            StringRange var14 = StringRange.between(var13, var2);
            ArrayList var15 = new ArrayList();
            if (var9 == null) {
                String var16 = var26.toLowerCase();

                for (Cls_046 var18 : var8) {
                    String var19 = (String)var18.names().getFirst();
                    if (var19.toLowerCase().startsWith(var16)) {
                        var15.add(new Suggestion(var14, var19));
                    }
                }
            } else if (!var8.isEmpty() && var25 == 0) {
                String var28 = var26.toLowerCase();

                for (Cls_046 var32 : var8) {
                    String var34 = (String)var32.names().getFirst();
                    if (id_11491(var34.toLowerCase(), var28)) {
                        var15.add(new Suggestion(var14, var34));
                    }
                }
            } else {
                List var27 = var9.parameters();
                int var29 = var25 - (var5 ? 0 : 1);
                if (var29 < 0) {
                    var29 = 0;
                }

                Cls_647 var31 = null;
                if (var29 >= var27.size()) {
                    if (!var27.isEmpty() && ((Cls_647)var27.getLast()).vararg()) {
                        var31 = (Cls_647)var27.getLast();
                    }
                } else {
                    var31 = (Cls_647)var27.get(var29);
                }

                if (var31 != null) {
                    String var33 = var26.toLowerCase();

                    for (String var21 : var31.validator().suggestions(var33)) {
                        var15.add(new Suggestion(var14, var21));
                    }
                }
            }

            return !var15.isEmpty() ? CompletableFuture.completedFuture(new Suggestions(var14, var15)) : Suggestions.empty();
        } else {
            return Suggestions.empty();
        }
    }

    private static String id_5153(String var0, int var1) {
        int var2 = -1198809673;
        var2 = Integer.rotateLeft(var2 * 1590689267, 18) ^ 1644396582;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1401012569;
        if ((var3 ^ var2) != 1401012569) {
            int var10000 = (-351642386 ^ var2) - -2083119805;
        }

        return var0.substring(var1);
    }

    private static Cls_046 id_7471(Cls_199 var0) {
        int var1 = -2035065746;
        var1 = Integer.rotateLeft(var1 * 1926867073, 14) ^ -1959303916;
        int var2 = var1 ^ -138381039;
        if ((var2 ^ var1) != -138381039) {
            int var10000 = (1903371647 ^ var1) - -1626218344;
        }

        return var0.id_3945();
    }

    private static StringBuilder id_7570(StringBuilder var0, String var1) {
        int var2 = 873636742;
        var2 = Integer.rotateLeft(var2 * -471741941, 15) ^ -1806029774;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 2);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -988474516;
        if ((var3 ^ var2) != -988474516) {
            int var10000 = (-251154198 ^ var2) - -428021867;
        }

        return var0.append(var1);
    }

    private static StringBuilder id_11175(StringBuilder var0, String var1) {
        int var2 = Cls_070.id_1482(-985074697);
        int var3 = var2 ^ 1940888051;
        if ((var3 ^ var2) != 1940888051) {
            int var10000 = Integer.rotateLeft(-1226348028 ^ var2, 9) - 711161271;
        }

        return var0.append(var1);
    }

    private static String id_6328(String var0, int var1, int var2, int var3) {
        int var4 = 1023393391;
        var4 = Integer.rotateLeft(var4 * -797851795, 14) ^ 1751146647;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 19);
        var4 = Integer.rotateLeft(var3 ^ var4, 18);
        int var5 = var4 ^ 1092737274;
        if ((var5 ^ var4) != 1092737274) {
            int var10000 = (2111727253 ^ var4) + 344876211;
        }

        return id_4180(var0, var1, var2, var3);
    }

    private static Cls_745 id_5734(Cls_812 var0, List var1, Cls_046 var2, int var3) {
        int var4 = -46827576;
        var4 = Integer.rotateLeft(var4 * -998650813, 5) ^ -695153680;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -809094844;
        if ((var5 ^ var4) != -809094844) {
            int var10000 = (854804108 ^ var4) - 1194013103;
        }

        return var0.id_6225(var1, var2, var3);
    }

    public void id_4958(String var1) {
        int var2 = -1913518438;
        var2 = Integer.rotateLeft(var2 * 1612137425, 15) ^ 2077281501;
        int var3 = var2 ^ -797949804;
        if ((var3 ^ var2) != -797949804) {
            int var10000 = (1568818702 ^ var2) - -1996538176;
        }

        this.id_11326 = var1;
    }

    private static String id_7497(String var0, int var1, int var2, int var3) {
        int var4 = -349111156;
        var4 = Integer.rotateLeft(var4 * 1930682239, 25) ^ -706022438;
        var4 = Integer.rotateLeft(var1 ^ var4, 22);
        var4 = Integer.rotateRight(var3 ^ var4, 9);
        int var5 = var4 ^ -1331301867;
        if ((var5 ^ var4) != -1331301867) {
            int var10000 = (1536495257 ^ var4) - 1154179107;
        }

        return id_4180(var0, var1, var2, var3);
    }

    private static void id_11488() {
        int var0 = -855645866;
        var0 = Integer.rotateLeft(var0 * 2067511849, 5) ^ 199064500;
        int var1 = var0 ^ 1904591671;
        if ((var1 ^ var0) != 1904591671) {
            int var10000 = (-1116069279 ^ var0) - 408025987;
        }

        Cls_834.id_0022();
    }

    private static String id_11492(String var0, int var1, int var2, int var3) {
        int var4 = Cls_070.id_1482(-77424593);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 22);
        var4 = Integer.rotateLeft(var3 ^ var4, 10);
        int var5 = var4 ^ 1541525789;
        if ((var5 ^ var4) != 1541525789) {
            int var10000 = (Integer.rotateRight(-1602008782 ^ var4, 7) + 1950579785) * -1602008781;
        }

        return id_4180(var0, var1, var2, var3);
    }

    private static Cls_677 id_9493(Cls_647 var0) {
        int var1 = 1222265856;
        var1 = Integer.rotateLeft(var1 * -2127559563, 22) ^ -747842120;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ -734187563;
        if ((var2 ^ var1) != -734187563) {
            int var10000 = (-1662557227 ^ var1) - -2123536447;
        }

        return var0.validator();
    }

    private static int id_10084(String var0) {
        int var1 = 1447741396;
        var1 = Integer.rotateLeft(var1 * -1400081287, 5) ^ 461098331;
        int var2 = var1 ^ -110189435;
        if ((var2 ^ var1) != -110189435) {
            int var10000 = (-1356569775 ^ var1) - -215080040;
        }

        return var0.length();
    }

    private static Cls_046 Cls_027(Cls_667 var0) {
        int var1 = 206355988;
        var1 = Integer.rotateLeft(var1 * -1694716045, 17) ^ -814884738;
        int var2 = var1 ^ -747187956;
        if ((var2 ^ var1) != -747187956) {
            int var10000 = (-549818600 ^ var1) + 47700301;
        }

        return var0.id_8082();
    }

    private static String[] id_3997(String var0, String var1) {
        int var2 = Cls_070.id_1482(575220442);
        int var3 = var2 ^ -543458405;
        if ((var3 ^ var2) != -543458405) {
            int var10000 = Integer.rotateLeft(-36548287 ^ var2, 18) + -1059752422;
            var10000 = (int)(4566930930862975823L ^ var2 ^ 254597527405974288L);
        }

        return var0.split(var1);
    }

    private static String id_9850(String var0, int var1, int var2, int var3) {
        int var4 = -1047834147;
        var4 = Integer.rotateLeft(var4 * -2074929115, 11) ^ -951022715;
        var4 = Integer.rotateLeft(var3 ^ var4, 21);
        int var5 = var4 ^ -610401034;
        if ((var5 ^ var4) != -610401034) {
            int var10000 = (437605675 ^ var4) + 1349235969;
        }

        return id_4180(var0, var1, var2, var3);
    }

    private static int id_11490(int var0, int var1) {
        int var2 = -2034112900;
        var2 = Integer.rotateLeft(var2 * -546364837, 9) ^ 2105417208;
        var2 = Integer.rotateLeft(var1 ^ var2, 5);
        int var3 = var2 ^ -233321569;
        if ((var3 ^ var2) != -233321569) {
            int var10000 = (1960193507 ^ var2) + -1742414096;
        }

        return Math.max(var0, var1);
    }

    private static void id_7663(class_2561 var0) {
        int var1 = 228974921;
        var1 = Integer.rotateLeft(var1 * 1458932423, 10) ^ 1026657884;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ 233864291;
        if ((var2 ^ var1) != 233864291) {
            int var10000 = (5610794 ^ var1) - -1981076798;
        }

        id_0847.id_0850(var0);
    }

    private static boolean id_11491(String var0, String var1) {
        int var2 = -1650134549;
        var2 = Integer.rotateLeft(var2 * 1651818077, 4) ^ 232037729;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 16);
        int var3 = var2 ^ -1011547671;
        if ((var3 ^ var2) != -1011547671) {
            int var10000 = (1578233858 ^ var2) - -608752704;
        }

        return var0.startsWith(var1);
    }

    private static String[] ehfguajk(String var0) {
        return var0.split("\u0003\u001e", -1);
    }

    private static boolean id_10067(String var0) {
        int var1 = Cls_070.id_1482(1943549542);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ 1380150574;
        if ((var2 ^ var1) != 1380150574) {
            int var10000 = Integer.rotateLeft(563829576 ^ var1, 7) + 372092147;
        }

        return var0.isEmpty();
    }

    private static String id_11493(String var0, int var1, int var2, int var3) {
        int var4 = Cls_070.id_1482(1983995110);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1556946478;
        if ((var5 ^ var4) != -1556946478) {
            int var10000 = (Integer.rotateLeft(-713835212 ^ var4, 13) - -580810617) * -713835211;
        }

        return id_4180(var0, var1, var2, var3);
    }

    private static String[] id_7262(String var0) {
        int var5 = 1665176962;
        var5 = Integer.rotateLeft(var5 * -547303475, 20) ^ -719003213;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 22);
        int var6 = var5 ^ -1564660014;
        if ((var6 ^ var5) != -1564660014) {
            int var10000 = (-1040336048 ^ var5) - 946536431;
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

    private static void id_11486(Cls_812 var0, Cls_046 var1) {
        int var2 = -42906604;
        var2 = Integer.rotateLeft(var2 * 984374763, 11) ^ -1274745923;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 9);
        int var3 = var2 ^ 500208914;
        if ((var3 ^ var2) != 500208914) {
            int var10000 = (-526264058 ^ var2) - 887882605;
        }

        var0.id_6444(var1);
    }

    private static Cls_046 id_11485(Cls_453 var0) {
        int var1 = 1412814033;
        var1 = Integer.rotateLeft(var1 * -1926907009, 7) ^ -633957761;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 28);
        int var2 = var1 ^ 1992733480;
        if ((var2 ^ var1) != 1992733480) {
            int var10000 = (586377209 ^ var1) + 2031235616;
        }

        return var0.id_6082();
    }

    private static class_2561 id_8922(String var0) {
        int var1 = 47036401;
        var1 = Integer.rotateLeft(var1 * 93268671, 13) ^ 1534586031;
        int var2 = var1 ^ -313519160;
        if ((var2 ^ var1) != -313519160) {
            int var10000 = (-274881479 ^ var1) + 1368216670;
        }

        return class_2561.method_30163(var0);
    }

    private Cls_046 Cls_351(List<Cls_046> var1, String var2) {
        int var7 = 1307289097;
        var7 = Integer.rotateLeft(var7 * -1265443199, 11) ^ 51573783;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 12);
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ -349404343;
        if ((var8 ^ var7) != -349404343) {
            int var10000 = (-1496898240 ^ var7) + -48280649;
        }

        for (Cls_046 var4 : var1) {
            for (String var6 : var4.names()) {
                if (var6.equalsIgnoreCase(var2)) {
                    return var4;
                }
            }
        }

        return null;
    }

    private static Cls_046 id_4431(Cls_379 var0) {
        int var1 = -602828456;
        var1 = Integer.rotateLeft(var1 * -1668916087, 16) ^ -1025255824;
        int var2 = var1 ^ -818878387;
        if ((var2 ^ var1) != -818878387) {
            int var10000 = (320960789 ^ var1) - 882285408;
        }

        return var0.id_6478();
    }

    private static Cls_745 id_7559(Cls_812 var0, Cls_046 var1, int var2) {
        int var3 = 537129388;
        var3 = Integer.rotateLeft(var3 * -214868327, 23) ^ 1194227165;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 29);
        var3 = var2 ^ var3;
        int var4 = var3 ^ -566469720;
        if ((var4 ^ var3) != -566469720) {
            int var10000 = (-29382140 ^ var3) - 1153682730;
        }

        return var0.id_7217(var1, var2);
    }

    private static int id_11494(int var0, int var1) {
        int var2 = -1219355940;
        var2 = Integer.rotateLeft(var2 * 196760443, 28) ^ 1356590661;
        var2 = Integer.rotateRight(var0 ^ var2, 26);
        int var3 = var2 ^ -1588053311;
        if ((var3 ^ var2) != -1588053311) {
            int var10000 = (369762333 ^ var2) + 33836807;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11495(String var0, int var1, int var2, int var3) {
        int var4 = Cls_070.id_1482(1046599681);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 12);
        var4 = Integer.rotateLeft(var1 ^ var4, 7);
        int var5 = var4 ^ -622931746;
        if ((var5 ^ var4) != -622931746) {
            int var10000 = (Integer.rotateRight(-457242401 ^ var4, 15) - -1216368068) * -457242401;
        }

        return id_4180(var0, var1, var2, var3);
    }

    private static void id_11496(Exception var0) {
        int var1 = -365263730;
        var1 = Integer.rotateLeft(var1 * 511582975, 22) ^ 2043242566;
        int var2 = var1 ^ -1164370451;
        if ((var2 ^ var1) != -1164370451) {
            int var10000 = (1352898915 ^ var1) + -1858006128;
        }

        var0.printStackTrace();
    }

    private static String id_4180(String var0, int var1, int var2, int var3) {
        int var6 = Cls_070.id_1482(-1181449650);
        var6 = Integer.rotateLeft(var1 ^ var6, 2);
        var6 = Integer.rotateLeft(var2 ^ var6, 14);
        int var7 = var6 ^ 429008081;
        if ((var7 ^ var6) != 429008081) {
            int var10000 = (Integer.rotateRight(-1610176865 ^ var6, 7) - 1697369212) * -1610176865;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1214261895 ^ var2 ^ var5 * 1344630807 ^ id_8629, 15) ^ id_1350);
        }

        return new String(var4);
    }

    private static void id_7358(Cls_812 var0, Cls_046 var1) {
        int var2 = Cls_070.id_1482(-1999101196);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ 642335475;
        if ((var3 ^ var2) != 642335475) {
            int var10000 = Integer.rotateRight(-1366204409 ^ var2, 8) - 670580756;
        }

        var0.id_6444(var1);
    }

    private static void id_7986(Cls_812 var0, Cls_046 var1) {
        int var2 = -572446807;
        var2 = Integer.rotateLeft(var2 * -482416767, 9) ^ 2117704767;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 2);
        int var3 = var2 ^ -922949357;
        if ((var3 ^ var2) != -922949357) {
            int var10000 = (354275002 ^ var2) + -142124772;
        }

        var0.id_6444(var1);
    }

    private static void id_8392(Cls_812 var0, Cls_046 var1) {
        int var2 = Cls_070.id_1482(1806018636);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 15);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ -1950825954;
        if ((var3 ^ var2) != -1950825954) {
            int var10000 = (Integer.rotateRight(-534943150 ^ var2, 15) + 669876009) * -534943149;
        }

        var0.id_6444(var1);
    }

    public boolean id_7886(String var1) {
        int var11 = 716684032;
        var11 = Integer.rotateLeft(var11 * 1185407843, 7) ^ 172379195;
        var11 = Integer.rotateRight(System.identityHashCode(this) ^ var11, 15);
        var11 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var11, 4);
        int var12 = var11 ^ 683018100;
        if ((var12 ^ var11) != 683018100) {
            int var10000 = (33668212 ^ var11) + 1101243663;
        }

        if (!var1.startsWith(this.id_11326)) {
            return false;
        }

        try {
            String[] var2 = id_5153(var1, this.id_11326.length()).split("\\s+");
            if (var2.length == 0 || id_10067(var2[0])) {
                return true;
            }

            List var3 = Arrays.asList(var2);
            Cls_745 var4 = this.id_6225(var3, null, 0);
            if (var4 == null) {
                id_0847.id_0850(id_8922("Unknown command."));
                return true;
            }

            Cls_046 var5 = (Cls_046)var4.command();
            int var6 = (Integer)var4.index();
            if (!var5.executable()) {
                id_7663(class_2561.method_30163("Command is not".concat(" executable.")));
                return true;
            }

            List var7 = this.id_9741(var5, var2, var6);
            if (var7 == null) {
                StringBuilder var8 = new StringBuilder(
                    id_11492(
                        "䁽\ue848ၧ롭怒蠀〠\ud897Âꣳ僢\uf894₵좩煖餌䅾\ue978ᄃ뤢愯觘㇁\ud9eeƆ꧉凲輦≋쩋牢騕䉙\uea7d",
                        -1260134624 ^ 407065697,
                        Integer.reverse(1963835031) ^ 874755305,
                        id_11494(-2036910252 ^ -1104443680, 4)
                    )
                );
                id_7570(var8, this.id_11326).append((String)var5.names().getFirst());

                for (Cls_647 var10 : var5.parameters()) {
                    var8.append(" ");
                    if (var10.required()) {
                        id_11175(var8, "<").append(var10.name()).append(">");
                    } else {
                        var8.append("[").append(var10.name()).append("]");
                    }
                }

                id_0847.id_0850(class_2561.method_30163(var8.toString()));
                return true;
            }

            var5.handler().execute(new Cls_041(var5, var7));
        } catch (Exception var13) {
            id_0847.id_0850(class_2561.method_30163("Error executing command: " + var13.getMessage()));
            id_11496(var13);
        }

        return true;
    }
}
