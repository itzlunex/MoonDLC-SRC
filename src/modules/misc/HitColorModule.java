package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_10042;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

@ModuleInfo(name = "Hit Color", category = ModuleCategory.id_2775, desc = "Changes the hurt color overlay when entities are hit")
public class HitColorModule extends ModuleBase {
    private static HitColorModule id_7449;
    private final Cls_208 id_9657 = new Cls_208(this, "Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(1592331490 ^ 1584394978, 7)),
                Float.intBitsToFloat(1084553213 ^ 36239357),
                Float.intBitsToFloat(-617905477 - -1734376773),
                Float.intBitsToFloat(-725954306 + 1858350850)
            )
        );
    private final Cls_366 id_1131 = new Cls_366(this, "Alpha")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(1168486325) ^ -292903518))
        .id_0156(Float.intBitsToFloat(-1897806872 - 1312932840))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(708434242 ^ 171561248, 19)));
    private final Cls_366 id_9290 = new Cls_366(this, "Length")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-1385301522 + -1803418094))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(676874209 ^ 675811297, 10)));
    private final Cls_366 id_9658 = new Cls_366(this, "Fade")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1448463660) ^ 369138008))
        .id_0157(Float.intBitsToFloat(2107423946 ^ 1120216400));
    private final Cls_366 id_9659 = new Cls_366(this, "Brightness")
        .id_0154(Float.intBitsToFloat(1356814005 ^ 1851741877))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(1285648566) ^ 1346521599))
        .id_0157(1.0F);
    private final Cls_214 id_2777 = new Cls_214(this, "Pulse").id_0305(false);
    private final Cls_366 id_5717 = new Cls_366(this, "Pulse Speed", this.id_2777::id_0179)
        .id_0154(Float.intBitsToFloat(10583256 + 1034637301))
        .id_0155(Float.intBitsToFloat(241811487 ^ 1323941919))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-1818220813 ^ -171325291, 13)))
        .id_0157(1.0F);
    private final Map id_9660 = new WeakHashMap();
    private final Map id_6836 = new HashMap();
    private static final int id_5097 = -732089331;
    private static final int id_0193 = 524747992;
    private static final int id_4474 = 1077777509;
    private static final int id_9661 = -1121972541;
    private static final int y5eu33e = -1786144870;
    private static final int rysstkb4ncuu = -50735323;

    public HitColorModule() {
        id_7449 = this;
    }



    @Override
    public void nc() {
        int var1 = Cls_796.id_1808(-51528312);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ 1633091384;
        if ((var2 ^ var1) != 1633091384) {
            int var10000 = (Integer.rotateLeft(-1648672080 ^ var1, 6) + 504017547) * -1648672079;
        }

        this.id_9660.clear();
        this.id_6836.clear();
    }

    private static String id_7833(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -763551491;
            var6 = Integer.rotateLeft(var6 * 120109527, 8) ^ -1350146350;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = Integer.rotateRight(var1 ^ var6, 21);
            int var7 = var6 ^ 1270689780;
            if ((var7 ^ var6) != 1270689780) {
                int var10000 = (-1715466487 ^ var6) - -1336301871;
            }

            if ((337 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -2111384720 ^ var2 - var5) + id_0193, 15) ^ id_5097 + var5 * -879121059);
        }

        return new String(var4);
    }

    private static int id_8789(int var0, int var1, int var2) {
        int var3 = -42347382;
        var3 = Integer.rotateLeft(var3 * 217193869, 8) ^ -717977990;
        var3 = Integer.rotateRight(var1 ^ var3, 23);
        int var4 = var3 ^ -1206325691;
        if ((var4 ^ var3) != -1206325691) {
            int var10000 = (1163999951 ^ var3) + 564792802;
        }

        return class_3532.method_15340(var0, var1, var2);
    }

    private static float id_7685(Cls_366 var0) {
        int var1 = Cls_796.id_1808(47460057);
        int var2 = var1 ^ 1179307621;
        if ((var2 ^ var1) != 1179307621) {
            int var10000 = (Integer.rotateLeft(1151262908 ^ var1, 11) - 1402656255) * 1151262909;
        }

        return var0.id_0175();
    }

    private static double id_4650(long var0) {
        int var2 = -951709126;
        var2 = Integer.rotateLeft(var2 * 2011000439, 16) ^ 1452432958;
        int var3 = var2 ^ 1011974589;
        if ((var3 ^ var2) != 1011974589) {
            int var10000 = (-82340985 ^ var2) + -1153805202;
        }

        return Double.longBitsToDouble(var0);
    }

    private float id_9662(class_10042 var1) {
        int var8 = 1316058349;
        var8 = Integer.rotateLeft(var8 * 788904777, 21) ^ -1703362295;
        var8 = Integer.rotateLeft(System.identityHashCode(this) ^ var8, 6);
        int var9 = var8 ^ 1270324822;
        if ((var9 ^ var8) != 1270324822) {
            int var10000 = (96922299 ^ var8) + 2047658764;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            Integer var2 = var1 == null ? null : (Integer)this.id_9660.get(var1);
            id_3043 var3 = var2 == null ? null : (id_3043)this.id_6836.get(var2);
            if (var3 == null) {
                return 0.0F;
            } else {
                long var4 = System.currentTimeMillis() - var3.id_1037;
                long var6 = this.id_9663();
                if (var4 >= var6) {
                    this.id_6836.remove(var2);
                    return 0.0F;
                } else {
                    return class_3532.method_15363(1.0F - (float)var4 / (float)var6, 0.0F, 1.0F);
                }
            }
        }
    }

    public int id_9664(class_10042 var1, int var2) {
        int var11 = Cls_796.id_1808(1934229175);
        var11 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var11;
        int var12 = var11 ^ 1829107453;
        if ((var12 ^ var11) != 1829107453) {
            int var10000 = Integer.rotateRight(508299338 ^ var11, 6) + -1349345231;
        }

        float var3 = this.id_9662(var1);
        Cls_349 var4 = this.id_9657.id_0337();
        float var5 = 1.0F - this.id_9658.id_0175() + this.id_9658.id_0175() * var3;
        if (id_1075(this.id_2777)) {
            float var6 = (float)(
                Math.sin(
                            System.nanoTime()
                                / id_4650(8064783313700282077L ^ 3325363881263128285L)
                                * id_7685(this.id_5717)
                                * Double.longBitsToDouble(-4270701786434616279L ^ -8884957057859163855L)
                                * Double.longBitsToDouble(6767344336387530129L ^ 2155658317960142225L)
                        )
                        * Double.longBitsToDouble(6531310560372644979L ^ 7296922497025629299L)
                    + Double.longBitsToDouble(-2399931956673015852L ^ -2210780772323455020L)
            );
            var5 *= Float.intBitsToFloat(Integer.rotateLeft(261741694 ^ -65224003, 28)) + var6 * Float.intBitsToFloat(id_9665(1364280496) ^ 867030691);
        }

        int var13 = class_3532.method_15340(Math.round(this.id_1131.id_0175() * var5), 0, Integer.rotateLeft(-806860239 ^ -806767567, 23));
        float var7 = Cls_330(this.id_9659);
        int var8 = id_8789(Math.round(var4.id_0349() * var7), 0, id_9666(1582089171 ^ 567067603, 9));
        int var9 = class_3532.method_15340(Math.round(var4.id_0325() * var7), 0, 1436931763 + -1436931508);
        int var10 = class_3532.method_15340(Math.round(var4.id_0352() * var7), 0, 1072737785 + -1072737530);
        return var13 << -1332841182 + 1332841206 | var8 << (1866600094 ^ 1866600078) | var9 << Integer.rotateLeft(426125007 ^ 426125006, 3) | var10;
    }

    public void id_9667(class_1309 var1, class_10042 var2) {
        if (var1 != null && var2 != null) {
            int var3 = var1.method_5628();
            this.id_9660.put(var2, var3);
            id_3043 var4 = (id_3043)this.id_6836.get(var3);
            long var5 = System.currentTimeMillis();
            if (var1.field_6235 <= 0) {
                if (var4 != null && var5 - var4.id_1037 > this.id_9663()) {
                    this.id_6836.remove(var3);
                }
            } else {
                boolean var7 = var4 == null || var1.field_6235 > var4.id_4932 || var5 - var4.id_1037 > this.id_9663();
                long var8 = var7 ? var5 : var4.id_1037;
                this.id_6836.put(var3, new id_3043(var1.field_6235, var8, var5));
            }
        }
    }

    private long id_9663() {
        try {
            int var1 = -366324782;
            var1 = Integer.rotateLeft(var1 * 1760230759, 24) ^ 1628598708;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
            int var2 = var1 ^ -1910824232;
            if ((var2 ^ var1) != -1910824232) {
                int var10000 = (1680961802 ^ var1) - -951178494;
            }

            if ((800 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!id_9668()) {
            id_8359();
        }

        return Math.max(
            -2096535594562190727L ^ -2096535594562190773L, Math.round(id_9669(this.id_9290) * Float.intBitsToFloat(Integer.reverse(-1733286186) ^ 690752793))
        );
    }

    public boolean id_9670(class_10042 var1, int var2) {
        int var3 = -2123905569;
        var3 = Integer.rotateLeft(var3 * -1355002163, 21) ^ 992651386;
        var3 = Integer.rotateRight(var2 ^ var3, 21);
        int var4 = var3 ^ 694592587;
        if ((var4 ^ var3) != 694592587) {
            int var10000 = (-1476304492 ^ var3) - -180911649;
        }

        return id_2374(this, var1) > 0.0F;
    }

    private static float id_2374(HitColorModule var0, class_10042 var1) {
        int var2 = -1764035819;
        var2 = Integer.rotateLeft(var2 * 1466937457, 13) ^ 293921374;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = var2 ^ 1899361965;
        if ((var3 ^ var2) != 1899361965) {
            int var10000 = (-403765832 ^ var2) + 1702222789;
        }

        return var0.id_9662(var1);
    }

    private static boolean id_1075(Cls_214 var0) {
        int var1 = Cls_796.id_1808(1759828228);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1319118260;
        if ((var2 ^ var1) != -1319118260) {
            int var10000 = Integer.rotateLeft(-642055352 ^ var1, 14) + 1644365043;
        }

        return var0.id_0179();
    }

    private static float id_9669(Cls_366 var0) {
        int var1 = Cls_796.id_1808(1516364995);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ 1511581385;
        if ((var2 ^ var1) != 1511581385) {
            int var10000 = Integer.rotateRight(7930378 ^ var1, 3) + 319086193;
        }

        return var0.id_0175();
    }

    private static boolean id_9668() {
        int var0 = -466631894;
        var0 = Integer.rotateLeft(var0 * -882197537, 4) ^ 1036832629;
        int var1 = var0 ^ -1524086093;
        if ((var1 ^ var0) != -1524086093) {
            int var10000 = (1091013017 ^ var0) + -425984785;
        }

        return Cls_834.id_0021();
    }

    private static int id_9666(int var0, int var1) {
        int var2 = Cls_796.id_1808(452252932);
        int var3 = var2 ^ 789430531;
        if ((var3 ^ var2) != 789430531) {
            int var10000 = Integer.rotateRight(905516039 ^ var2, 9) - -1920529388;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static void id_8359() {
        int var0 = -1128899996;
        var0 = Integer.rotateLeft(var0 * 1846281507, 16) ^ 1893078143;
        int var1 = var0 ^ 1222122935;
        if ((var1 ^ var0) != 1222122935) {
            int var10000 = (-194099245 ^ var0) + 659239618;
        }

        Cls_834.id_0022();
    }

    private static int id_9665(int var0) {
        int var1 = Cls_796.id_1808(-535243939);
        var1 = Integer.rotateRight(var0 ^ var1, 27);
        int var2 = var1 ^ -1313485486;
        if ((var2 ^ var1) != -1313485486) {
            int var10000 = Integer.rotateRight(1370299919 ^ var1, 13) - -397130996;
        }

        return Integer.reverse(var0);
    }

    private static String[] id_9671(String var0) {
        int var5 = Cls_796.id_1808(-845646004);
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 21);
        int var6 = var5 ^ 1388028570;
        if ((var6 ^ var5) != 1388028570) {
            int var10000 = (Integer.rotateRight(-1625041450 ^ var5, 6) - 1236567077) * -1625041449;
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

    private static float Cls_330(Cls_366 var0) {
        int var1 = 1580163250;
        var1 = Integer.rotateLeft(var1 * 1908853567, 25) ^ -3061567;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ 2075203541;
        if ((var2 ^ var1) != 2075203541) {
            int var10000 = (631142247 ^ var1) + -1834241107;
        }

        return var0.id_0175();
    }

    private static String[] lkcx0r6175h19m(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite o6216p7tjl63(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ y5eu33e ^ var1.hashCode()) + var5 + rysstkb4ncuu + var8 ^ y5eu33e, 15) + rysstkb4ncuu
                );
            }

            String[] var9 = lkcx0r6175h19m(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public static HitColorModule id_9672() {
        int var0 = Cls_796.id_1808(1057981304);
        int var1 = var0 ^ 1767834129;
        if ((var1 ^ var0) != 1767834129) {
            int var10000 = Integer.rotateLeft(1448116585 ^ var0, 13) + 2015185650;
            var10000 = (int)(-7718554772867585201L ^ var0 ^ -6640413502098340843L);
        }

        return id_7449;
    }

    private static CallSite id_9673(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1681775049;
            var15 = Integer.rotateLeft(var15 * -1447307681, 21) ^ 975292734;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 24);
            int var16 = var15 ^ -215262746;
            if ((var16 ^ var15) != -215262746) {
                int var10000 = (-1760133073 ^ var15) + 1294319748;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4474 ^ var1.hashCode() ^ var5 + id_9661 + var8 * 892219743) + id_4474) ^ id_9661);
            }

            String[] var9 = id_9671(new String(var7));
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
}
