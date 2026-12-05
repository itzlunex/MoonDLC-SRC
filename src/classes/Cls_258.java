package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1044;
import net.minecraft.class_2561;
import net.minecraft.class_4588;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public final class Cls_258 {
    private final String id_3371;
    private final class_1044 id_5127;
    private final Cls_837 id_5128;
    private final Cls_306 id_1061;
    private final Map id_4732;
    private final Map id_5129;
    private final ConcurrentHashMap id_5130 = new ConcurrentHashMap();
    private static final int id_5131 = 1229787787;
    private static final int id_5132 = 458561302;
    private static final int id_5133 = -1106881244;
    private static final int id_5134 = 1377640754;
    private static final int vrwbvp37w1rwc = -1333982450;
    private static final int re4dbk9fp8t = 1169864389;

    public String getName() {
        int var1 = Cls_157.id_2964(621548626);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1373962234;
        if ((var2 ^ var1) != 1373962234) {
            int var10000 = Integer.rotateLeft(1961421736 ^ var1, 17) + 747776147;
        }

        return this.id_3371;
    }

    public static Cls_258 fallback(String name) {
        return new Cls_258(name, null, new Cls_837(), null, new java.util.HashMap<>(), new java.util.HashMap<>());
    }

    public Cls_258(String var1, class_1044 var2, Cls_837 var3, Cls_306 var4, Map var5, Map var6) {
        this.id_3371 = var1;
        this.id_5127 = var2;
        this.id_5128 = var3;
        this.id_1061 = var4;
        this.id_4732 = var5;
        this.id_5129 = var6;
    }



    public void id_5135() {
        int var1 = -1142968924;
        var1 = Integer.rotateLeft(var1 * -1816182739, 19) ^ 1416931074;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ 1286549633;
        if ((var2 ^ var1) != 1286549633) {
            int var10000 = (-143614683 ^ var1) - -828610143;
        }

        this.id_5130.clear();
    }

    public Cls_837 id_1189() {
        int var1 = Cls_157.id_2964(-1939399141);
        int var2 = var1 ^ -11113684;
        if ((var2 ^ var1) != -11113684) {
            int var10000 = (Integer.rotateRight(1932621111 ^ var1, 17) - -145043228) * 1932621111;
        }

        return this.id_5128;
    }

    private static Integer id_5136(int var0) {
        int var1 = 1817490659;
        var1 = Integer.rotateLeft(var1 * -410838975, 26) ^ 191046505;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 523599904;
        if ((var2 ^ var1) != 523599904) {
            int var10000 = (1935750339 ^ var1) - 1397716231;
        }

        return var0;
    }

    private static String id_5137(String var0, CharSequence var1, CharSequence var2) {
        int var3 = 1837799567;
        var3 = Integer.rotateLeft(var3 * -712807671, 17) ^ 1572801603;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 27);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 20297634;
        if ((var4 ^ var3) != 20297634) {
            int var10000 = (1824468781 ^ var3) + -883187042;
        }

        return var0.replace(var1, var2);
    }

    private static String id_5138(String var0, int var1, int var2, int var3) {
        int var4 = Cls_157.id_2964(1621804942);
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 8);
        int var5 = var4 ^ -921284399;
        if ((var5 ^ var4) != -921284399) {
            int var10000 = (Integer.rotateRight(-1447258273 ^ var4, 8) - -1842089028) * -1447258273;
        }

        return id_1001(var0, var1, var2, var3);
    }

    private static String[] id_5139(String var0) {
        int var5 = Cls_157.id_2964(1019381177);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -1558045516;
        if ((var6 ^ var5) != -1558045516) {
            int var10000 = Integer.rotateLeft(-1612670707 ^ var5, 6) - 1620060110;
            var10000 = (int)(6724497873583795023L ^ var5 ^ -7849630002047281291L);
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

    private static float id_5140(Cls_258 var0, String var1, float var2) {
        int var3 = -149288517;
        var3 = Integer.rotateLeft(var3 * -1416410951, 13) ^ 203318211;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 18);
        int var4 = var3 ^ 516095723;
        if ((var4 ^ var3) != 516095723) {
            int var10000 = (-371656880 ^ var3) + 1861421866;
        }

        return var0.id_5141(var1, var2);
    }

    private static Float id_5142(float var0) {
        int var1 = -676525129;
        var1 = Integer.rotateLeft(var1 * 4069289, 23) ^ -57481129;
        var1 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var1, 6);
        int var2 = var1 ^ 1700410241;
        if ((var2 ^ var1) != 1700410241) {
            int var10000 = (-1292421066 ^ var1) - 1235792380;
        }

        return var0;
    }

    private static int id_5143(int var0, int var1) {
        int var2 = Cls_157.id_2964(-724222964);
        int var3 = var2 ^ 851991549;
        if ((var3 ^ var2) != 851991549) {
            int var10000 = (Integer.rotateLeft(-434280463 ^ var2, 15) + -504547990) * -434280463;
            var10000 = (int)(2643553384968547151L ^ var2 ^ 7991781687228490894L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] l44gqyd8cxs0(String var0) {
        return var0.split("\u0007\u0011", -1);
    }

    private static Float id_5144(float var0) {
        int var1 = Cls_157.id_2964(-111905526);
        var1 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var1, 14);
        int var2 = var1 ^ 1801472863;
        if ((var2 ^ var1) != 1801472863) {
            int var10000 = (Integer.rotateLeft(-1842069931 ^ var1, 5) - -1196348538) * -1842069931;
            var10000 = (int)(5802483946932726607L ^ var1 ^ -2476835646594282276L);
        }

        return var0;
    }

    public Cls_481 id_1295(float var1) {
        int var2 = -142243809;
        var2 = Integer.rotateLeft(var2 * -238957797, 22) ^ 1838044246;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 532747278;
        if ((var3 ^ var2) != 532747278) {
            int var10000 = (-398156783 ^ var2) - -2141632735;
        }

        return new Cls_481(this, var1);
    }

    private static long id_0734(String var0, float var1, boolean var2) {
        int var4 = Cls_157.id_2964(-77071231);
        var4 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var4, 16);
        int var5 = var4 ^ -569497000;
        if ((var5 ^ var4) != -569497000) {
            int var10000 = (Integer.rotateLeft(627693273 ^ var4, 7) + -1943100542) * 627693273;
            var10000 = (int)(-1739663909732422833L ^ var4 ^ 916626672629342823L);
        }

        int var3 = var0.hashCode();
        return var3 & (-2892583495849653086L ^ -2892583498759621795L)
            ^ (long)Float.floatToIntBits(var1) << -2007222400 + 2007222432
            ^ (var2 ? 9083694056448094443L ^ -2289875744226013954L : 0L);
    }

    public Cls_306 id_1294() {
        int var1 = -389376834;
        var1 = Integer.rotateLeft(var1 * -1522444775, 10) ^ -1783075294;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1927101191;
        if ((var2 ^ var1) != -1927101191) {
            int var10000 = (1709723719 ^ var1) - -131007152;
        }

        return this.id_1061;
    }

    public float id_4633(String var1, float var2) {
        int var9 = -901611186;
        var9 = Integer.rotateLeft(var9 * -2074587369, 9) ^ 1489873027;
        var9 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var9;
        var9 = Float.floatToIntBits(var2) ^ var9;
        int var10 = var9 ^ 1800460264;
        if ((var10 ^ var9) != 1800460264) {
            int var10000 = (-1592633690 ^ var9) - 1377827830;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var1 = var1.replace("і", "i")
            .replace("І", id_1001("弁", 325962600 - -1142071917, id_5143(-1597917978 ^ -2103094995, 18), Integer.reverse(872067758) ^ 1676353996));
        NameProtectModule var3 = (NameProtectModule)Moondlc.getInstance().getModuleManager().id_0006(NameProtectModule.class);
        boolean var4 = var3.id_0007();
        if (var4) {
            var1 = var3.id_5145(var1);
        }

        long var5 = id_0734(var1, var2, var4);
        Float var7 = (Float)this.id_5130.get(var5);
        if (var7 != null) {
            return var7;
        }

        float var8 = id_5140(this, var1, var2);
        this.id_5130.put(var5, var8);
        return var8;
    }

    private static CallSite id_5146(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1728749879;
            var15 = Integer.rotateLeft(var15 * -244458487, 19) ^ -459577276;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 25);
            var15 = var4 ^ var15;
            int var16 = var15 ^ 1701708925;
            if ((var16 ^ var15) != 1701708925) {
                int var10000 = (-40150348 ^ var15) - -926060660;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5133 ^ var1.hashCode() ^ var5 + id_5134 + var8 * -464749293) + id_5133) ^ id_5134);
            }

            String[] var9 = id_5139(new String(var7));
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

    private static Integer id_5147(int var0) {
        int var1 = Cls_157.id_2964(1302801846);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -3249600;
        if ((var2 ^ var1) != -3249600) {
            int var10000 = (Integer.rotateRight(-1301723146 ^ var1, 9) - -1625467387) * -1301723145;
        }

        return var0;
    }

    private static int id_5148(class_1044 var0) {
        int var1 = Cls_157.id_2964(-529390422);
        int var2 = var1 ^ -775686223;
        if ((var2 ^ var1) != -775686223) {
            int var10000 = (Integer.rotateRight(833737499 ^ var1, 9) + 149303168) * 833737499;
        }

        return var0.method_4624();
    }

    private static boolean id_5149(NameProtectModule var0) {
        int var1 = 110411581;
        var1 = Integer.rotateLeft(var1 * -1294757549, 18) ^ 27960193;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ -613165579;
        if ((var2 ^ var1) != -613165579) {
            int var10000 = (-572036408 ^ var1) - 1280047486;
        }

        return var0.id_0007();
    }

    private static String id_1001(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -2062048478;
            var6 = Integer.rotateLeft(var6 * -404320121, 13) ^ -64421399;
            var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 3);
            var6 = var2 ^ var6;
            int var7 = var6 ^ 174447153;
            if ((var7 ^ var6) != 174447153) {
                int var10000 = (-1888323309 ^ var6) - 730930027;
            }

            if ((367 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1191940960) + var2 ^ var5 * 971457001) ^ id_5131) + id_5132);
        }

        return new String(var4);
    }

    public float id_5150(class_2561 var1, float var2) {
        int var3 = 2076376596;
        var3 = Integer.rotateLeft(var3 * 1380082145, 11) ^ -206853934;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 798921525;
        if ((var4 ^ var3) != 798921525) {
            int var10000 = (1415343393 ^ var3) + -1200116742;
        }

        return this.id_4633(var1.getString(), var2);
    }

    public static Cls_153 id_5151() {
        return new Cls_153();
    }

    public int id_1187() {
        if (this.id_5127 == null) {
            return 0;
        }
        int var1 = 220051477;
        var1 = Integer.rotateLeft(var1 * 2097164649, 17) ^ -689704149;
        int var2 = var1 ^ -1819639946;
        if ((var2 ^ var1) != -1819639946) {
            int var10000 = (-1634220189 ^ var1) + -127606681;
        }

        return id_5148(this.id_5127);
    }

    public void id_2748(Matrix4f var1, class_4588 var2, String var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
        if (this.id_5127 == null) {
            return;
        }
        int var17 = -1139298336;
        var17 = Integer.rotateLeft(var17 * 386638637, 15) ^ -1505208749;
        var17 = System.identityHashCode(this) ^ var17;
        var17 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var17, 22);
        int var18 = var17 ^ -1932220728;
        if ((var18 ^ var17) != -1932220728) {
            int var10000 = (818088232 ^ var17) + -2067619970;
        }

        int var11 = -1;
        boolean var12 = false;

        for (int var13 = 0; var13 < var3.length(); var13++) {
            char var14 = var3.charAt(var13);
            if (var12) {
                var12 = false;
            } else if (var14 == (Integer.reverse(-180002002) ^ 1959174664)) {
                var12 = true;
            } else {
                Cls_030 var15 = (Cls_030)this.id_4732.get(Integer.valueOf(var14));
                if (var15 != null) {
                    Map var16 = (Map)this.id_5129.get(var11);
                    if (var16 != null) {
                        var7 += ((Number)var16.getOrDefault(Integer.valueOf(var14), id_5142(0.0F))).floatValue() * var4;
                    }

                    var7 += var15.id_0898(var1, var2, var4, var7, var8, var9, var10) + var5 + var6;
                    var11 = var14;
                }
            }
        }
    }

    public float id_5141(String var1, float var2) {
        try {
            int var12 = 425726380;
            var12 = Integer.rotateLeft(var12 * -1795851469, 28) ^ 93780792;
            var12 = System.identityHashCode(this) ^ var12;
            var12 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var12, 17);
            int var13 = var12 ^ -1792640523;
            if ((var13 ^ var12) != -1792640523) {
                int var10000 = (-1941542823 ^ var12) - -1862176103;
            }

            if ((654 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var14) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1 = id_5137(var1, "і", "i").replace("І", "I");
        int var3 = -1;
        float var4 = 0.0F;
        boolean var5 = false;
        NameProtectModule var6 = (NameProtectModule)Moondlc.getInstance().getModuleManager().id_0006(NameProtectModule.class);
        if (var6 != null && id_5149(var6)) {
            var1 = var6.id_5145(var1);
        }

        if (this.id_5127 == null) {
            return us.movy.moondlc.RenderFallback.textWidth(var1, var2);
        }

        float var7 = Float.intBitsToFloat(375256665 + 644798068) * var2;

        for (int var8 = 0; var8 < var1.length(); var8++) {
            char var9 = var1.charAt(var8);
            if (var5) {
                var5 = false;
            } else if (var9 == (-883945148 ^ -883944989)) {
                var5 = true;
            } else {
                Cls_030 var10 = (Cls_030)this.id_4732.get(id_5136(var9));
                if (var10 != null) {
                    Map var11 = (Map)this.id_5129.get(var3);
                    if (var11 != null) {
                        var4 += ((Number)var11.getOrDefault(id_5147(var9), id_5144(0.0F))).floatValue() * var2;
                    }

                    var4 += var10.id_0897(var2) + var7;
                    var3 = var9;
                }
            }
        }

        return var4;
    }

    private static CallSite vikp7eahlx(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ vrwbvp37w1rwc ^ var1.hashCode() ^ var5 + re4dbk9fp8t ^ var8 * -1001696623 ^ vrwbvp37w1rwc, 10)
                        ^ re4dbk9fp8t
                );
            }

            String[] var9 = l44gqyd8cxs0(new String(var7));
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
}
