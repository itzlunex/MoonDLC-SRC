package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

@ModuleInfo(name = "Crystal Optimizer", category = ModuleCategory.id_2772, desc = "Optimizes crystal placing and breaking packet flow")
public class CrystalOptimizerModule extends ModuleBase {
    private static CrystalOptimizerModule id_11497;
    private final Cls_366 id_6004 = new Cls_366(this, "Break Delay")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-1296419834 - 1869755398))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1531307142 ^ 1539810438, 7)))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1020334288 ^ -1127148300, 20)));
    private final Cls_366 id_11498 = new Cls_366(this, "Place Delay")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(138212178 ^ 138214262, 19)))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(446033547 ^ 445965227, 14)))
        .id_0156(Float.intBitsToFloat(Integer.reverse(285931096) ^ 1531924616))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1666176256 ^ -1146082556, 28)));
    private final Cls_214 id_8688 = new Cls_214(this, "Instant Break").id_0305(true);
    private final Cls_366 id_0739 = new Cls_366(this, "Packet Limit").id_0154(1.0F).id_0155(Float.intBitsToFloat(-1669426420 - 1541313292)).id_0156(1.0F).id_0157(2.0F);
    private final Cls_214 id_11499 = new Cls_214(this, "Adaptive".concat(" Packet Limit")).id_0305(true);
    private final Cls_366 id_5963 = new Cls_366(this, "Max Ping")
        .id_0154(Float.intBitsToFloat(Integer.reverse(534137880) ^ 1502768120))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(1751377825 ^ -1469845549, 19)))
        .id_0156(Float.intBitsToFloat(1946658142 - 854041950))
        .id_0157(Float.intBitsToFloat(-3735295 - -1124138751));
    private final Cls_214 id_7787 = new Cls_214(this, "Break Crystals").id_0305(true);
    private final Cls_214 id_11500 = new Cls_214(this, "Place Crystals").id_0305(true);
    private final ScheduledExecutorService id_10439 = Executors.newSingleThreadScheduledExecutor();
    private int id_1344;
    private int id_8232;
    private long id_7376;
    private long id_4109;
    private boolean Cls_110;
    private boolean id_4313;
    private boolean id_11501;
    private final Cls_255<Cls_024> id_11502 = this::id_11503;
    private final Cls_255<Cls_235> id_11504 = this::id_11505;
    private final Cls_255<Cls_265> FragEffectsModule = this::id_11506;
    private static final int id_9390 = 836928516;
    private static final int id_8783 = 106735983;
    private static final int id_9626 = -21082490;
    private static final int id_0764 = 1909408265;
    private static final int eknpfs2cr = -1734055833;
    private static final int fsf8fidy1 = 423152552;



    @Override
    public void nt() {
        int var1 = 1344090713;
        var1 = Integer.rotateLeft(var1 * 1697163741, 14) ^ 1795314622;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1810251307;
        if ((var2 ^ var1) != -1810251307) {
            int var10000 = (-1006308468 ^ var1) + -2140327534;
        }

        this.id_1344 = 0;
        this.id_8232 = 0;
        this.Cls_110 = false;
        this.id_4313 = false;
        this.id_11501 = false;
    }

    @Override
    public void nc() {
        try {
            int var1 = -1449693135;
            var1 = Integer.rotateLeft(var1 * 632995073, 7) ^ 1424080756;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 9);
            int var2 = var1 ^ 1527982056;
            if ((var2 ^ var1) != 1527982056) {
                int var10000 = (-226207783 ^ var1) - -1583070588;
            }

            if ((953 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.Cls_110 = false;
        this.id_4313 = false;
        this.id_11501 = false;
    }

    private int id_6058() {
        int var2 = 2052204497;
        var2 = Integer.rotateLeft(var2 * -805235819, 15) ^ -49934311;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -307853054;
        if ((var3 ^ var2) != -307853054) {
            int var10000 = (-1745572141 ^ var2) + 2042745983;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else if (mc.method_1562() != null && mc.field_1724 != null) {
            class_640 var1 = mc.method_1562().method_2871(mc.field_1724.method_5667());
            return var1 == null ? 0 : id_3145(var1);
        } else {
            return 0;
        }
    }

    private static boolean id_3396(CrystalOptimizerModule var0, class_2338 var1) {
        int var2 = 1809164027;
        var2 = Integer.rotateLeft(var2 * 778912771, 27) ^ -118781050;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 19);
        int var3 = var2 ^ 1880908046;
        if ((var3 ^ var2) != 1880908046) {
            int var10000 = (466208757 ^ var2) - -103782036;
        }

        return var0.id_7018(var1);
    }

    private boolean id_0863(class_2338 var1) {
        if (mc.field_1687 == null) {
            return false;
        }

        class_2338 var2 = var1.method_10084();
        if (!mc.field_1687.method_22347(var2)) {
            return false;
        }

        class_238 var3 = new class_238(
            var2.method_10263(), var2.method_10264(), var2.method_10260(), var2.method_10263() + 1.0, var2.method_10264() + 2.0, var2.method_10260() + 1.0
        );
        List var4 = mc.field_1687.method_8335(null, var3);
        return var4.isEmpty();
    }

    private boolean id_7018(class_2338 var1) {
        int var3 = -1738859331;
        var3 = Integer.rotateLeft(var3 * -1712936721, 3) ^ -912544328;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 5);
        int var4 = var3 ^ -1364748834;
        if ((var4 ^ var3) != -1364748834) {
            int var10000 = (922519907 ^ var3) - -1518042527;
        }

        if (mc.field_1687 == null) {
            return false;
        }

        class_2680 var2 = mc.field_1687.method_8320(var1);
        return var2.method_27852(class_2246.field_10540) || var2.method_27852(class_2246.field_9987);
    }

    private static long id_8869() {
        int var0 = 1556314084;
        var0 = Integer.rotateLeft(var0 * -203123403, 14) ^ -211763688;
        int var1 = var0 ^ 1315252930;
        if ((var1 ^ var0) != 1315252930) {
            int var10000 = (312892710 ^ var0) - 2122221327;
        }

        return System.currentTimeMillis();
    }

    private static float id_11507(class_746 var0) {
        int var1 = -1012551184;
        var1 = Integer.rotateLeft(var1 * 928321045, 7) ^ -1104261369;
        int var2 = var1 ^ -1357732901;
        if ((var2 ^ var1) != -1357732901) {
            int var10000 = (1823937067 ^ var1) - 640780543;
        }

        return var0.method_36455();
    }

    private static float Cls_669(class_746 var0) {
        int var1 = id_11508.id_11509(-270006611);
        int var2 = var1 ^ 1816239235;
        if ((var2 ^ var1) != 1816239235) {
            int var10000 = Integer.rotateRight(-2086036946 ^ var1, 3) - -169391411;
        }

        return var0.method_36455();
    }

    private static int id_3145(class_640 var0) {
        int var1 = -926861691;
        var1 = Integer.rotateLeft(var1 * -370908507, 19) ^ -1829155161;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -51975589;
        if ((var2 ^ var1) != -51975589) {
            int var10000 = (875027678 ^ var1) + -1259792413;
        }

        return var0.method_2959();
    }

    private static String[] id_0388(String var0) {
        int var5 = 1746321955;
        var5 = Integer.rotateLeft(var5 * 1181451339, 24) ^ -2144590737;
        int var6 = var5 ^ 1421748307;
        if ((var6 ^ var5) != 1421748307) {
            int var10000 = (1017703024 ^ var5) + 447127857;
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

    private static boolean id_11510() {
        int var0 = -1228890614;
        var0 = Integer.rotateLeft(var0 * -1822325789, 18) ^ -1869612189;
        int var1 = var0 ^ 1590128040;
        if ((var1 ^ var0) != 1590128040) {
            int var10000 = (-402132062 ^ var0) - -932149;
        }

        return Cls_834.id_0025();
    }

    private static int id_5564(CrystalOptimizerModule var0) {
        int var1 = -1129597909;
        var1 = Integer.rotateLeft(var1 * -2040613057, 27) ^ -1271363553;
        int var2 = var1 ^ -760635517;
        if ((var2 ^ var1) != -760635517) {
            int var10000 = (1845636008 ^ var1) - -1135571940;
        }

        return var0.id_6058();
    }

    private static boolean id_11511(CrystalOptimizerModule var0, class_1297 var1) {
        int var2 = -1717956720;
        var2 = Integer.rotateLeft(var2 * -1352672073, 26) ^ 2040978911;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1309576768;
        if ((var3 ^ var2) != -1309576768) {
            int var10000 = (678133328 ^ var2) - -573775819;
        }

        return var0.id_7035(var1);
    }

    private static float id_5743(float var0) {
        int var1 = -1115777434;
        var1 = Integer.rotateLeft(var1 * -225712539, 19) ^ 633022514;
        int var2 = var1 ^ -469834396;
        if ((var2 ^ var1) != -469834396) {
            int var10000 = (1585476354 ^ var1) + -1291892681;
        }

        return class_3532.method_15374(var0);
    }

    private static String id_10952(String var0, int var1, int var2, int var3) {
        int var6 = -1883456023;
        var6 = Integer.rotateLeft(var6 * 1584973331, 5) ^ -799034200;
        var6 = var2 ^ var6;
        var6 = Integer.rotateRight(var3 ^ var6, 27);
        int var7 = var6 ^ -1681497182;
        if ((var7 ^ var6) != -1681497182) {
            int var10000 = (343596619 ^ var6) - 1922815595;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1270661849 ^ var2 - var5) + id_8783, 21) ^ id_9390 + var5 * 1485378339);
        }

        return new String(var4);
    }

    private void id_6441(class_3965 var1) {
        if (this.id_0007() && mc.field_1724 != null && mc.field_1687 != null) {
            this.id_11501 = true;

            try {
                class_1269 var2 = mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, var1);
                if (var2.method_23665()) {
                    mc.field_1724.method_6104(class_1268.field_5808);
                    this.id_4109 = System.currentTimeMillis();
                }
            } finally {
                this.id_11501 = false;
                this.Cls_110 = false;
            }
        } else {
            this.Cls_110 = false;
        }
    }

    private static float id_5666(float var0) {
        int var1 = id_11508.id_11509(387842358);
        int var2 = var1 ^ 2107114539;
        if ((var2 ^ var1) != 2107114539) {
            int var10000 = (Integer.rotateLeft(1787168029 ^ var1, 16) - -359121474) * 1787168029;
            var10000 = (int)(-6326243421953135793L ^ var1 ^ -6111240545882276424L);
        }

        return class_3532.method_15362(var0);
    }

    private static float id_11512(class_746 var0) {
        int var1 = -852953030;
        var1 = Integer.rotateLeft(var1 * 1381131861, 24) ^ 1223538620;
        int var2 = var1 ^ 948245688;
        if ((var2 ^ var1) != 948245688) {
            int var10000 = (-173151102 ^ var1) + 320510858;
        }

        return var0.method_36454();
    }

    public static CrystalOptimizerModule id_2618() {
        int var0 = 1481438516;
        var0 = Integer.rotateLeft(var0 * 1589316613, 13) ^ -2106638813;
        int var1 = var0 ^ -521058843;
        if ((var1 ^ var0) != -521058843) {
            int var10000 = (-1195527983 ^ var0) - -15731616;
        }

        return id_11497;
    }

    private static float ClickGUIModule(Cls_366 var0) {
        int var1 = id_11508.id_11509(1720475310);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1893445776;
        if ((var2 ^ var1) != -1893445776) {
            int var10000 = (Integer.rotateRight(-374861346 ^ var1, 16) - 1337444637) * -374861345;
        }

        return var0.id_0175();
    }

    private static String[] y62qzf7r(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_11513(Cls_366 var0) {
        int var1 = -520013942;
        var1 = Integer.rotateLeft(var1 * -1767900599, 24) ^ 282539725;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1174273291;
        if ((var2 ^ var1) != 1174273291) {
            int var10000 = (-1526936959 ^ var1) + -1758701865;
        }

        return var0.id_0175();
    }

    private static float id_11514(class_746 var0) {
        int var1 = id_11508.id_11509(1557659014);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1625042471;
        if ((var2 ^ var1) != 1625042471) {
            int var10000 = Integer.rotateLeft(1007408033 ^ var1, 10) + 1238122426;
            var10000 = (int)(-91904207747749041L ^ var1 ^ 452755911010177187L);
        }

        return var0.method_36454();
    }

    private static void id_1813() {
        int var0 = -1424609663;
        var0 = Integer.rotateLeft(var0 * -680892073, 25) ^ 363655715;
        int var1 = var0 ^ 1563041546;
        if ((var1 ^ var0) != 1563041546) {
            int var10000 = (-163827317 ^ var0) + -720376229;
        }

        Cls_834.id_0022();
    }

    private static boolean id_5270(class_1799 var0, class_1792 var1) {
        int var2 = id_11508.id_11509(694982752);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 28);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1041775461;
        if ((var3 ^ var2) != -1041775461) {
            int var10000 = (Integer.rotateRight(-393519877 ^ var2, 16) + 759030176) * -393519877;
        }

        return var0.method_31574(var1);
    }

    private static CallSite gf29lcwq2b(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ eknpfs2cr ^ var1.hashCode() ^ var5 + fsf8fidy1 ^ var8 * -1933328291 ^ eknpfs2cr, 10) ^ fsf8fidy1
                );
            }

            String[] var9 = y62qzf7r(new String(var7));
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

    private static CallSite id_11515(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 785530233;
            var15 = Integer.rotateLeft(var15 * 1613841019, 13) ^ -459852807;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 26);
            int var16 = var15 ^ 1071528643;
            if ((var16 ^ var15) != 1071528643) {
                int var10000 = (286001082 ^ var15) - -2050249169;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_9626 ^ var1.hashCode() ^ var5 + id_0764 + var8 * -1444317729) + id_9626) ^ id_0764);
            }

            String[] var9 = id_0388(new String(var7));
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

    private void id_11505(Cls_235 var1) {
        try {
            int var2 = 703171234;
            var2 = Integer.rotateLeft(var2 * -767670551, 27) ^ -1942028882;
            var2 = System.identityHashCode(this) ^ var2;
            int var3 = var2 ^ -21602625;
            if ((var3 ^ var2) != -21602625) {
                int var10000 = (-681585635 ^ var2) + 1471328810;
            }

            if ((682 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1.id_4797() == mc.field_1724) {
            this.Cls_368(false);
        }
    }

    private boolean id_1477() {
        int var3 = id_11508.id_11509(-708626696);
        int var4 = var3 ^ -874072675;
        if ((var4 ^ var3) != -874072675) {
            int var10000 = Integer.rotateLeft(505774949 ^ var3, 6) - -1427601290;
            var10000 = (int)(-2551520807233459377L ^ var3 ^ -6358938525387713281L);
        }

        return mc.field_1765 instanceof class_3966 var1 && this.id_7035(var1.method_17782());
    }

    private void id_11506(Cls_265 var1) {
        try {
            int var4 = -1184966010;
            var4 = Integer.rotateLeft(var4 * 679890845, 26) ^ -1686027686;
            var4 = System.identityHashCode(this) ^ var4;
            int var5 = var4 ^ -1630882627;
            if ((var5 ^ var4) != -1630882627) {
                int var10000 = (664038971 ^ var4) + 1254725886;
            }

            if ((773 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (this.id_0007() && mc.field_1724 != null && !this.id_4313 && this.id_7035(var1.id_5242())) {
            if (this.id_1344 >= this.id_3882()) {
                var1.id_4322();
            } else {
                long var2 = System.currentTimeMillis();
                if (var2 - this.id_7376 < Math.round(this.id_6004.id_0175())) {
                    var1.id_4322();
                } else {
                    if (this.id_8688.id_0179() && this.id_1344 >= 1) {
                        this.id_11516(var1.id_5242());
                    }

                    this.id_1344++;
                    this.id_7376 = var2;
                }
            }
        }
    }

    public class_1269 id_11517(class_1657 var1, class_1268 var2, class_3965 var3) {
        int var6 = -1911214802;
        var6 = Integer.rotateLeft(var6 * -346305167, 16) ^ -1333798912;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        var6 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var6;
        int var7 = var6 ^ 1581705592;
        if ((var7 ^ var6) != 1581705592) {
            int var10000 = (-799816618 ^ var6) + 1098695565;
        }

        if (this.id_0007() && var1 == mc.field_1724 && !this.id_11501 && this.id_11500.id_0179()) {
            class_1799 var4 = var1.method_5998(var2);
            if (!id_5270(var4, class_1802.field_8301)) {
                return class_1269.field_5811;
            }

            if (this.id_1344 >= this.id_3882()) {
                return class_1269.field_5814;
            }

            class_2338 var5 = var3.method_17777();
            return (class_1269)(id_3396(this, var5) && this.id_0863(var5) ? class_1269.field_5811 : class_1269.field_5814);
        } else {
            return class_1269.field_5811;
        }
    }

    private boolean id_1658() {
        int var1 = -1681666769;
        var1 = Integer.rotateLeft(var1 * -1603749701, 13) ^ 572217914;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2105717610;
        if ((var2 ^ var1) != -2105717610) {
            int var10000 = (431915449 ^ var1) - 1643964381;
        }

        return mc.field_1724 != null && mc.field_1687 != null && !this.Cls_110;
    }

    private void id_11503(Cls_024 var1) {
        int var2 = 2043818103;
        var2 = Integer.rotateLeft(var2 * 532917595, 6) ^ -972893897;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 26);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 28);
        int var3 = var2 ^ -1547729606;
        if ((var3 ^ var2) != -1547729606) {
            int var10000 = (-630344371 ^ var2) - 1830882061;
        }

        this.id_8282();
    }

    private void id_1868() {
        int var5 = 569780439;
        var5 = Integer.rotateLeft(var5 * -885516291, 8) ^ 325127274;
        var5 = System.identityHashCode(this) ^ var5;
        int var6 = var5 ^ 1530325937;
        if ((var6 ^ var5) != 1530325937) {
            int var10000 = (2059453286 ^ var5) + -148667583;
        }

        long var1 = id_8869();
        if (var1 - this.id_7376 >= Math.round(this.id_6004.id_0175())) {
            class_1297 var3 = this.id_8593();
            if (var3 != null) {
                if (this.id_8688.id_0179() && this.id_1344 >= 1) {
                    this.id_11516(var3);
                }

                this.id_4313 = true;

                try {
                    mc.field_1761.method_2918(mc.field_1724, var3);
                    mc.field_1724.method_6104(class_1268.field_5808);
                } finally {
                    this.id_4313 = false;
                }

                this.id_1344++;
                this.id_7376 = var1;
            }
        }
    }

    private void id_7339() {
        long var1 = System.currentTimeMillis();
        if (var1 - this.id_4109 >= Math.round(this.id_11498.id_0175())) {
            class_3965 var3 = this.id_0413();
            if (var3 != null) {
                class_2338 var4 = var3.method_17777();
                if (this.id_7018(var4) && this.id_0863(var4)) {
                    this.Cls_110 = true;
                    this.id_10439.schedule(() -> this.id_11518(var3), 10L, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    private class_3965 id_0413() {
        class_243 var1 = mc.field_1724.method_33571();
        class_243 var2 = this.id_11519();
        return mc.field_1687
            .method_17742(new class_3959(var1, var1.method_1019(var2.method_1021(4.5)), class_3960.field_17559, class_242.field_1348, mc.field_1724));
    }

    private class_1297 id_8593() {
        int var3 = 2147433449;
        var3 = Integer.rotateLeft(var3 * 1644014055, 23) ^ 697653316;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 308029560;
        if ((var4 ^ var3) != 308029560) {
            int var10000 = (1839403921 ^ var3) - -1443283199;
        }

        if (mc.field_1765 instanceof class_3966 var1) {
            class_1297 var5 = var1.method_17782();
            if (id_11511(this, var5)) {
                return var5;
            }
        }

        return null;
    }

    private boolean id_7035(class_1297 var1) {
        int var2 = -530261747;
        var2 = Integer.rotateLeft(var2 * -205346559, 25) ^ 1331949965;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -484091300;
        if ((var3 ^ var2) != -484091300) {
            int var10000 = (54625105 ^ var2) - -1720848121;
        }

        return var1 instanceof class_1511 && this.id_7787.id_0179();
    }

    private void id_11518(class_3965 var1) {
        mc.execute(() -> this.id_6441(var1));
    }

    private class_243 id_11519() {
        float var1 = 0.0F;
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        int var9 = 0;
        int var7 = 985392191;
        var7 = Integer.rotateLeft(var7 * 2031040815, 21) ^ 1873065489;
        var7 = System.identityHashCode(this) ^ var7;
        int var8 = Integer.rotateLeft(var7 ^ 1513502867, 22) ^ 1925447381 ^ 1925447381;

        while (true) {
            switch (Integer.rotateRight(var8, 22) ^ var7) {
                case -1810385572:
                    int var67 = (Integer.rotateRight(1925159762 ^ var7, 17) + -376345047) * 1925159763;

                    try {
                        var9 -= 5;
                        var8 = Integer.rotateLeft(var7 ^ 1513502867, 22) + 311219415 - 311219415;
                    } catch (IllegalStateException var13) {
                        var8 = (int)(Integer.rotateLeft(var7 ^ 1513502867, 22) ^ 7939615761906732862L ^ 7939615761906732862L);
                    }

                    var9 += 2;
                    break;
                case -1781689642:
                    int var65 = Integer.rotateRight(160554734 ^ var7, 4) - 755473933;
                    var8 = (int)(Integer.rotateLeft(var7 ^ 574716641, 22) ^ -9119618139340887891L ^ -9119618139340887891L);
                    var65 = Integer.rotateRight(-1633850621 ^ var7, 6) + 963482776;

                    try {
                        var9 += 2;
                        if ((-7914195174048414081L ^ var7 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var8 = Integer.rotateLeft(var7 ^ 1513502867, 22);
                    } catch (IllegalStateException var10) {
                        var8 = Integer.rotateLeft(var7 ^ 1513502867, 22) + 497505159 - 497505159;
                    }
                    break;
                case -1757357116:
                    int var63 = Integer.rotateLeft(-261503956 ^ var7, 17) - 556556431;
                    var8 = (int)(Integer.rotateLeft(var7 ^ 654666, 22) ^ -107698951546476270L ^ -107698951546476270L);
                    var63 = Integer.rotateLeft(1803302084 ^ var7, 16) - 141034231;
                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 1513502867, 22)));
                    break;
                case -1657886281:
                    int var61 = (Integer.rotateLeft(-2012610860 ^ var7, 4) - 2106817255) * -2012610859;
                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -815330894, 22)));
                    var61 = (Integer.rotateLeft(-229046636 ^ var7, 17) - 1562733351) * -229046635;

                    try {
                        if ((-1250380572304791543L ^ var7 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var8 = (int)(Integer.rotateLeft(var7 ^ 1513502867, 22) ^ -3835212717893414904L ^ -3835212717893414904L);
                    } catch (IllegalArgumentException var12) {
                        var8 = Integer.rotateLeft(var7 ^ 1513502867, 22) ^ 907010711 ^ 907010711;
                    }

                    var9 -= 4;
                    break;
                case -1407332371:
                    int var58 = Integer.rotateRight(1214302343 ^ var7, 12) - -938088556;
                    var58 = (int)(-4078288308355460949L ^ var7 ^ -452439122675490017L);
                    var8 = Integer.rotateLeft(var7 ^ -1895949706, 22) + -1893872168 - -1893872168;
                    var58 = (int)(-6181694401206370142L ^ var7 ^ -7632571579210991171L);
                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ 1513502867, 22)));
                    var9--;
                    break;
                case -975699759:
                    int var56 = Integer.rotateRight(-2018301746 ^ var7, 3) - 1930399789;
                    var8 = Integer.rotateLeft(var7 ^ -1555666342, 22);
                    var56 = (Integer.rotateRight(-561063842 ^ var7, 14) - -139865443) * -561063841;
                    var8 = (int)(Integer.rotateLeft(var7 ^ 1513502867, 22) ^ -7560539796521411915L ^ -7560539796521411915L);
                    break;
                case -418319205:
                    int var55 = Integer.rotateLeft(-175171548 ^ var7, 17) - -1062106217;
                    throw null;
                case -274458831:
                    int var50 = (Integer.rotateLeft(-1859681488 ^ var7, 5) + -1742306805) * -1859681487;
                    var8 = Integer.rotateLeft(var7 ^ 292527525, 22) + 671505299 - 671505299;
                    var50 = (Integer.rotateLeft(-688391983 ^ var7, 13) + 207929482) * -688391983;
                    var50 = (int)(1460669226432129871L ^ var7 ^ 5812039467581146459L);
                    var50 = (int)(-4171651480184878735L ^ var7 ^ 6870598581049631207L);
                    var8 = Integer.rotateLeft(var7 ^ 1454369671, 22);
                    var50 = (int)(7898209861939441326L ^ var7 ^ -3063731470888896791L);
                    var8 = Integer.rotateLeft(var7 ^ 1513502867, 22) ^ 227477031 ^ 227477031;
                    break;
                case 365949659:
                    int var48 = (Integer.rotateLeft(1758891477 ^ var7, 16) - -1235694586) * 1758891477;
                    var48 = (int)(-6168766109583086769L ^ var7 ^ -4998851437921765095L);
                    var1 = Float.intBitsToFloat(-463715980 + 1479719105);
                    var2 = Float.intBitsToFloat(Integer.rotateLeft(717389996 ^ 239430924, 25));
                    var3 = class_3532.method_15362(-id_11512(mc.field_1724) * var1 - var2);
                    var4 = id_5743(-id_11514(mc.field_1724) * var1 - var2);
                    var5 = -id_5666(-id_11507(mc.field_1724) * var1);
                    var6 = class_3532.method_15374(-Cls_669(mc.field_1724) * var1);
                    return new class_243(var4 * var5, var6, var3 * var5).method_1029();
                case 426453849:
                    int var44 = (Integer.rotateLeft(335873301 ^ var7, 5) - 1895382214) * 335873301;
                    var44 = (int)(-2974720839899616433L ^ var7 ^ -6115744145509711682L);
                    var8 = Integer.rotateLeft(var7 ^ -1402310160, 22) ^ 891892821 ^ 891892821;
                    var44 = (Integer.rotateLeft(-828592228 ^ var7, 12) - 156689183) * -828592227;
                    var8 = Integer.rotateLeft(var7 ^ 1513502867, 22) ^ 916717466 ^ 916717466;
                    var44 = Integer.rotateRight(-111529721 ^ var7, 18) - 910790420;
                    var9--;
                    break;
                case 1513502867:
                    int var40 = (Integer.rotateLeft(702512148 ^ var7, 8) - 376284583) * 702512149;
                    if (Cls_834.id_0025()) {
                        var40 = (int)(8276036366759462012L ^ var7 ^ 4252688191785486437L);
                        var8 = Integer.rotateLeft(var7 ^ 993128766, 22) ^ 605135794 ^ 605135794;
                        var40 = (int)(6042232239807747044L ^ var7 ^ 6420951082304735845L);
                        var8 = Integer.rotateLeft(var7 ^ -418319205, 22) ^ 1010772332 ^ 1010772332;
                    } else {
                        var8 = (int)(Integer.rotateLeft(var7 ^ -1759661309, 22) ^ 4769241202666661782L ^ 4769241202666661782L);
                        var40 = (Integer.rotateLeft(-631027824 ^ var7, 14) + 1986218411) * -631027823;
                        var8 = Integer.rotateLeft(var7 ^ 365949659, 22);
                        var9 -= 3;
                    }
                    break;
                case 1651071694:
                    int var36 = Integer.rotateLeft(-1036535455 ^ var7, 11) + -1994583558;
                    var36 = (int)(37461856475212623L ^ var7 ^ -3186152587905094437L);
                    var8 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var7 ^ -2116910227, 22)));
                    var36 = (Integer.rotateLeft(780589113 ^ var7, 8) + -1498296798) * 780589113;
                    var36 = (int)(-1426385421749392561L ^ var7 ^ 1258900244309505465L);

                    try {
                        var9 += 3;
                        if ((-4591100192843984117L ^ var7 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var8 = (int)(Integer.rotateLeft(var7 ^ 1513502867, 22) ^ -353944843042458192L ^ -353944843042458192L);
                    } catch (IllegalArgumentException var11) {
                        var8 = Integer.rotateLeft(var7 ^ 1513502867, 22) ^ -1794560127 ^ -1794560127;
                    }

                    var9++;
                    break;
                case 1997330041:
                    int var33 = (Integer.rotateLeft(620300409 ^ var7, 7) + 2122687970) * 620300409;
                    var33 = (int)(-1852204010076574897L ^ var7 ^ -5622599986312617658L);
                    var8 = Integer.rotateLeft(var7 ^ 1513502867, 22) ^ -2129306585 ^ -2129306585;
                    var33 = Integer.rotateRight(-1380171609 ^ var7, 8) - 237597556;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-1631315813 ^ var7, 6) + 1042061824) * -1631315813;
                    var8 = Integer.rotateLeft(var7 ^ 1513502867, 22) + -471093020 - -471093020;
            }
        }
    }

    private int id_3882() {
        int var1 = 0;
        int var2 = 0;
        int var5 = 0;
        int var3 = -517702574;
        var3 = Integer.rotateLeft(var3 * -1503183, 9) ^ -558205455;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 9);
        int var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066) + 248225393 - 248225393;

        while (true) {
            var5 = Integer.reverse(var4) ^ var3 ^ -1208251066;
            if (var5 > -459321337) {
                if (var5 > 291102057) {
                    if (var5 > 1469761846) {
                        if (var5 == 1558883261) {
                            int var66 = (Integer.rotateLeft(-393707755 ^ var3, 16) - 753205958) * -393707755;
                            var66 = (int)(3042974468639353679L ^ var3 ^ 6854622781317446052L);
                            var4 = (int)(Integer.reverse(var3 ^ -761235088 ^ -1208251066) ^ -4904688037872122759L ^ -4904688037872122759L);
                            var66 = (Integer.rotateLeft(292373045 ^ var3, 5) - 546874278) * 292373045;
                            var66 = (int)(-3179563292128122033L ^ var3 ^ 2693296725626980974L);
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1782440946 ^ -1208251066)));
                            var66 = Integer.rotateLeft(-1332059768 ^ var3, 9) + 1729064627;
                            continue;
                        }

                        if (var5 == 1890329723) {
                            int var62 = Integer.rotateLeft(-2094672916 ^ var3, 3) - -437106481;
                            var4 = (int)(Integer.reverse(var3 ^ -2035760538 ^ -1208251066) ^ 4310204404136550151L ^ 4310204404136550151L);
                            var62 = (Integer.rotateRight(1060239095 ^ var3, 10) - -1419081948) * 1060239095;
                            var62 = (int)(6914768361028549996L ^ var3 ^ -6984903951946673603L);
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1964431311 ^ -1208251066)));
                            var62 = (int)(3135038271097896887L ^ var3 ^ 3753144067736337106L);
                            var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066) ^ 1310900813 ^ 1310900813;
                            var5 -= 2;
                            continue;
                        }

                        if (var5 == 1929050025) {
                            int var10000 = (Integer.rotateLeft(-264608103 ^ var3, 17) + 460327874) * -264608103;
                            var10000 = (int)(3641380906097503055L ^ var3 ^ 7798126903251552448L);
                            if (var1 < -1340276330 - -1340276380) {
                                var10000 = (int)(515902170702416694L ^ var3 ^ 5324419794886960000L);
                                var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1655598708 ^ -1208251066)));
                                var10000 = (int)(-7824308743667546471L ^ var3 ^ 882404118878259973L);
                                var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -459321337 ^ -1208251066)));
                                var5 += 4;
                            } else {
                                try {
                                    if ((-716284176722185609L ^ var3 | 1L) == 0L) {
                                        throw new IllegalArgumentException();
                                    }

                                    var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1118374421 ^ -1208251066)));
                                } catch (IllegalArgumentException var18) {
                                    var4 = Integer.reverse(var3 ^ -1118374421 ^ -1208251066) + -1024764045 - -1024764045;
                                }
                            }
                            continue;
                        }
                    } else {
                        if (var5 == 510080147) {
                            int var76 = Integer.rotateRight(-1316633046 ^ var3, 9) + -2087674287;
                            var2 = Math.max(1, Math.round(ClickGUIModule(this.id_0739)) - 1);
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1754747632 ^ -1208251066)));
                            var76 = (Integer.rotateLeft(1429699957 ^ var3, 13) - 1444270182) * 1429699957;
                            var76 = (int)(-7528378895220544689L ^ var3 ^ 6620435600694084314L);
                            var4 = Integer.reverse(var3 ^ 5971687 ^ -1208251066);
                            var5 -= 3;
                            continue;
                        }

                        if (var5 == 651971136) {
                            int var72 = Integer.rotateLeft(-1217519195 ^ var3, 9) - 984855094;
                            var72 = (int)(8492820880979979087L ^ var3 ^ -2143569274168850840L);
                            var4 = Integer.reverse(var3 ^ -1662136857 ^ -1208251066);
                            var72 = (Integer.rotateLeft(333619673 ^ var3, 5) + 1825519746) * 333619673;
                            var72 = (int)(-3364171449050535089L ^ var3 ^ -2109792276963651727L);

                            try {
                                var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1782440946 ^ -1208251066)));
                            } catch (IllegalArgumentException var6) {
                                var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066);
                            }

                            var5--;
                            continue;
                        }

                        if (var5 == 1469761846) {
                            int var71 = Integer.rotateLeft(-1744833812 ^ var3, 5) - 1817971151;
                            var2 = Math.round(id_11513(this.id_0739));

                            try {
                                var4 = Integer.reverse(var3 ^ 5971687 ^ -1208251066) + 298213129 - 298213129;
                            } catch (IllegalStateException var14) {
                                var4 = (int)(Integer.reverse(var3 ^ 5971687 ^ -1208251066) ^ 6643258004446215054L ^ 6643258004446215054L);
                            }

                            var5 += 4;
                            continue;
                        }
                    }
                } else if (var5 > -64786224) {
                    if (var5 == 5971687) {
                        return var2;
                    }

                    if (var5 == 105199150) {
                        int var80 = (Integer.rotateRight(-310692142 ^ var3, 16) + -968277335) * -310692141;

                        try {
                            if ((5887370735889371425L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066) ^ 159180308 ^ 159180308;
                        } catch (UnsupportedOperationException var7) {
                            var4 = (int)(Integer.reverse(var3 ^ -1782440946 ^ -1208251066) ^ -249771085642663844L ^ -249771085642663844L);
                        }

                        var5 += 4;
                        continue;
                    }

                    if (var5 == 291102057) {
                        int var79 = Integer.rotateRight(-2084668414 ^ var3, 3) + -126966919;

                        try {
                            var5 += 4;
                            if ((-5599414918776778619L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066) + 471292031 - 471292031;
                        } catch (UnsupportedOperationException var11) {
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1782440946 ^ -1208251066)));
                        }
                        continue;
                    }
                } else {
                    if (var5 == -328884818) {
                        int var86 = Integer.rotateRight(-1755316153 ^ var3, 5) - 1493018580;
                        var4 = (int)(Integer.reverse(var3 ^ 1723563393 ^ -1208251066) ^ -6429204481213568081L ^ -6429204481213568081L);
                        var86 = (Integer.rotateLeft(-740780972 ^ var3, 13) - -1416129177) * -740780971;

                        try {
                            var5 += 5;
                            if ((-2582580079512943653L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066) + 1031403380 - 1031403380;
                        } catch (IllegalStateException var8) {
                            var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066) ^ 1216804466 ^ 1216804466;
                        }

                        var5++;
                        continue;
                    }

                    if (var5 == -79881028) {
                        int var83 = Integer.rotateRight(761643202 ^ var3, 8) + -2085620039;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1350710610 ^ -1208251066)));
                        var83 = (Integer.rotateLeft(-707355656 ^ var3, 13) + -379944381) * -707355655;
                        var4 = Integer.reverse(var3 ^ -26117147 ^ -1208251066) ^ -1749479185 ^ -1749479185;
                        var83 = (Integer.rotateRight(580889851 ^ var3, 7) + 900960672) * 580889851;
                        var4 = (int)(Integer.reverse(var3 ^ -1782440946 ^ -1208251066) ^ 7003966512227477842L ^ 7003966512227477842L);
                        var5++;
                        continue;
                    }

                    if (var5 == -64786224) {
                        int var81 = (Integer.rotateLeft(990697917 ^ var3, 10) - 720108830) * 990697917;
                        var81 = (int)(-450791520382686385L ^ var3 ^ 1328706038533742253L);
                        var2 = Math.round(id_11513(this.id_0739));

                        try {
                            var5 -= 5;
                            if ((-7045483087287933531L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = (int)(Integer.reverse(var3 ^ 5971687 ^ -1208251066) ^ 8329490241808895211L ^ 8329490241808895211L);
                        } catch (UnsupportedOperationException var15) {
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 5971687 ^ -1208251066)));
                        }

                        var5++;
                        continue;
                    }
                }
            } else if (var5 > -1303534611) {
                if (var5 > -907581691) {
                    if (var5 == -868500952) {
                        int var93 = (Integer.rotateLeft(1001300181 ^ var3, 10) - 1048779014) * 1001300181;
                        var93 = (int)(-496505468654130353L ^ var3 ^ -2260662864480542743L);
                        var4 = Integer.reverse(var3 ^ 796505555 ^ -1208251066);
                        var93 = (Integer.rotateLeft(1428357105 ^ var3, 13) + 1402641770) * 1428357105;
                        var93 = (int)(-7525425040052655281L ^ var3 ^ 6838860182621553393L);
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1782440946 ^ -1208251066)));
                        var5 -= 5;
                        continue;
                    }

                    if (var5 == -669025553) {
                        int var91 = (Integer.rotateRight(-1291408421 ^ var3, 9) + -1305710912) * -1291408421;
                        var1 = id_5564(this);
                        if (var1 > this.id_5963.id_0175()) {
                            try {
                                var5 -= 2;
                                if ((4616756524868526559L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = Integer.reverse(var3 ^ 510080147 ^ -1208251066) ^ -274788247 ^ -274788247;
                            } catch (NoSuchElementException var12) {
                                var4 = Integer.reverse(var3 ^ 510080147 ^ -1208251066) ^ 129033665 ^ 129033665;
                            }

                            var5--;
                        } else {
                            var4 = (int)(Integer.reverse(var3 ^ -521805672 ^ -1208251066) ^ 3861010968744188248L ^ 3861010968744188248L);
                            var91 = (Integer.rotateRight(1195738967 ^ var3, 11) - -1513553212) * 1195738967;
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1929050025 ^ -1208251066)));
                        }
                        continue;
                    }

                    int var88 = (Integer.rotateRight(-913017505 ^ var3, 12) - 1834472892) * -913017505;
                    if (var5 == -459321337) {
                        var88 = (Integer.rotateLeft(1088320473 ^ var3, 11) + -548559230) * 1088320473;
                        var88 = (int)(-9048613579303621809L ^ var3 ^ 5095967126829181192L);
                        var2 = 1;

                        try {
                            var5++;
                            if ((5951463873824975991L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.reverse(var3 ^ 5971687 ^ -1208251066);
                        } catch (IllegalStateException var17) {
                            var4 = (int)(Integer.reverse(var3 ^ 5971687 ^ -1208251066) ^ 859439147160554472L ^ 859439147160554472L);
                        }
                        continue;
                    }
                } else {
                    if (var5 == -1251423309) {
                        int var102 = (Integer.rotateLeft(-898606764 ^ var3, 12) - -2013761433) * -898606763;
                        var4 = Integer.reverse(var3 ^ 16128447 ^ -1208251066) ^ -294765689 ^ -294765689;
                        var102 = (Integer.rotateRight(-1364964778 ^ var3, 8) - 709009317) * -1364964777;

                        try {
                            var5 -= 5;
                            var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066) ^ 797943649 ^ 797943649;
                        } catch (UnsupportedOperationException var10) {
                            var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066);
                        }
                        continue;
                    }

                    if (var5 == -1118374421) {
                        int var100 = (Integer.rotateLeft(1078813501 ^ var3, 11) - -843275362) * 1078813501;
                        var100 = (int)(-9007255329165743281L ^ var3 ^ 7453601531757635630L);
                        var2 = Math.round(this.id_0739.id_0175());

                        try {
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 5971687 ^ -1208251066)));
                        } catch (UnsupportedOperationException var13) {
                            var4 = Integer.reverse(var3 ^ 5971687 ^ -1208251066) + -971004177 - -971004177;
                        }

                        var5 -= 3;
                        continue;
                    }

                    int var97 = (Integer.rotateLeft(1047039412 ^ var3, 10) - -1828272121) * 1047039413;
                    if (var5 == -907581691) {
                        var97 = (Integer.rotateLeft(-636525603 ^ var3, 14) - 1815787262) * -636525603;
                        var97 = (int)(1782807390133218127L ^ var3 ^ 7399558336229252266L);

                        try {
                            var5 -= 4;
                            var4 = (int)(Integer.reverse(var3 ^ -1782440946 ^ -1208251066) ^ 7184548778102033053L ^ 7184548778102033053L);
                        } catch (IllegalArgumentException var9) {
                            var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066);
                        }
                        continue;
                    }
                }
            } else if (var5 > -1782440946) {
                if (var5 == -1588236635) {
                    int var112 = Integer.rotateLeft(1128487976 ^ var3, 11) + 696633363;
                    throw null;
                }

                if (var5 == -1351806316) {
                    int var108 = Integer.rotateRight(-1501986010 ^ var3, 7) - 756318421;
                    var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1609811578 ^ -1208251066)));
                    var108 = (Integer.rotateRight(-926481058 ^ var3, 12) - 1417102749) * -926481057;
                    var108 = (int)(4309107453993351288L ^ var3 ^ -1027700092215764405L);
                    var4 = Integer.reverse(var3 ^ 1980250687 ^ -1208251066);
                    var108 = (int)(-6734423230023700064L ^ var3 ^ -652562165015320380L);
                    var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066);
                    var5--;
                    continue;
                }

                int var104 = (Integer.rotateRight(1286875899 ^ var3, 12) + 1311691680) * 1286875899;
                if (var5 == -1303534611) {
                    var104 = (Integer.rotateRight(1073491514 ^ var3, 10) + -1008256959) * 1073491515;
                    var4 = (int)(Integer.reverse(var3 ^ 756207465 ^ -1208251066) ^ -5462495293536122129L ^ -5462495293536122129L);
                    var104 = (Integer.rotateLeft(-645985227 ^ var3, 14) - 1522538918) * -645985227;
                    var104 = (int)(2003435565161442127L ^ var3 ^ -5088923430469133750L);
                    var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1782440946 ^ -1208251066)));
                    var5 += 3;
                    continue;
                }
            } else {
                if (var5 == -1984952187) {
                    int var117 = (Integer.rotateLeft(-1888933903 ^ var3, 4) + 1645835626) * -1888933903;
                    var117 = (int)(5610229270754683727L ^ var3 ^ -1231590349626329498L);
                    if (!this.id_11499.id_0179()) {
                        var4 = Integer.reverse(var3 ^ -1752536455 ^ -1208251066) ^ 1250947271 ^ 1250947271;
                        var117 = Integer.rotateRight(987232039 ^ var3, 10) - 612666612;
                        var4 = Integer.reverse(var3 ^ 1469761846 ^ -1208251066);
                    } else {
                        try {
                            if ((-1718411948108700981L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.reverse(var3 ^ -669025553 ^ -1208251066) + -306344901 - -306344901;
                        } catch (IllegalStateException var16) {
                            var4 = (int)(Integer.reverse(var3 ^ -669025553 ^ -1208251066) ^ -9077606999144076880L ^ -9077606999144076880L);
                        }

                        var5 += 3;
                    }
                    continue;
                }

                if (var5 == -1782440946) {
                    int var114 = (Integer.rotateRight(-309850474 ^ var3, 16) - -942185627) * -309850473;
                    if (!id_11510()) {
                        var114 = (int)(-6472532464746682649L ^ var3 ^ 1835392347880874376L);
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1984952187 ^ -1208251066)));
                        var5 -= 3;
                    } else {
                        var4 = Integer.reverse(var3 ^ -1588236635 ^ -1208251066) ^ 637966910 ^ 637966910;
                        var114 = Integer.rotateRight(1942264942 ^ var3, 17) - 153915533;
                        var5 -= 2;
                    }
                    continue;
                }
            }

            int var113 = (Integer.rotateRight(-1303321633 ^ var3, 9) - -1675020484) * -1303321633;
            var4 = Integer.reverse(var3 ^ -1782440946 ^ -1208251066);
        }
    }

    private void id_11516(class_1297 var1) {
        int var4 = 0;
        int var2 = 1646331437;
        var2 = Integer.rotateLeft(var2 * 118088167, 19) ^ 335686819;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 2);
        int var3 = Integer.reverse(Integer.reverse(var2 ^ -454277045));

        while (true) {
            var4 = var3 ^ var2;
            if (var4 > -454277045) {
                if (var4 > 335170677) {
                    if (var4 > 695379813) {
                        if (var4 == 825097437) {
                            int var37 = Integer.rotateLeft(-411425084 ^ var2, 15) - 203968759;
                            var3 = var2 ^ 1768611197 ^ -1078767090 ^ -1078767090;
                            var37 = (Integer.rotateRight(1421649459 ^ var2, 13) + 1194704744) * 1421649459;

                            try {
                                var4 += 2;
                                var3 = (var2 ^ -454277045) + -797491135 - -797491135;
                            } catch (IllegalStateException var8) {
                                var3 = Integer.reverse(Integer.reverse(var2 ^ -454277045));
                            }
                            continue;
                        }

                        if (var4 == 1754957214) {
                            int var34 = (Integer.rotateLeft(-1824993735 ^ var2, 5) + -666986462) * -1824993735;
                            var34 = (int)(5875614234822634319L ^ var2 ^ 4429434381978373829L);
                            var3 = (var2 ^ 8399459) + 1411317020 - 1411317020;
                            var34 = Integer.rotateRight(-1741681150 ^ var2, 6) + 1915703673;

                            try {
                                var4 -= 3;
                                if ((2870277430794069713L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = var2 ^ -454277045;
                            } catch (IllegalArgumentException var6) {
                                var3 = (var2 ^ -454277045) + -2029253590 - -2029253590;
                            }
                            continue;
                        }

                        int var10000 = Integer.rotateRight(1835278058 ^ var2, 16) + 1132289425;
                    } else {
                        if (var4 == 465900359) {
                            int var43 = Integer.rotateRight(-1233178834 ^ var2, 9) - 499406285;
                            var3 = var2 ^ 692049118;
                            var43 = (Integer.rotateLeft(-1342614151 ^ var2, 8) + 1401878754) * -1342614151;
                            var43 = (int)(7875664643532057423L ^ var2 ^ 862583477100967750L);
                            var43 = (int)(6881039954228903209L ^ var2 ^ 5166709150166881069L);
                            var3 = var2 ^ 1644550886 ^ -1856111645 ^ -1856111645;
                            var43 = (int)(-1477244148079613721L ^ var2 ^ 8213610050018114350L);
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -454277045));
                            continue;
                        }

                        if (var4 == 695379813) {
                            int var40 = (Integer.rotateLeft(1153828793 ^ var2, 11) + 1482198690) * 1153828793;
                            var40 = (int)(-8758188990259729585L ^ var2 ^ -5874801565445349064L);
                            var3 = var2 ^ -852555;
                            var40 = (Integer.rotateLeft(-1259816424 ^ var2, 9) + -326359005) * -1259816423;
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -454277045));
                            var4++;
                            continue;
                        }

                        int var39 = (Integer.rotateRight(522117567 ^ var2, 6) - -920980132) * 522117567;
                    }
                } else {
                    if (var4 == -342776473) {
                        int var52 = (Integer.rotateRight(-617485869 ^ var2, 14) + -1888948280) * -617485869;
                        var1.method_31472();
                        var1.method_31745(class_5529.field_26998);
                        var1.method_36209();
                        return;
                    }

                    if (var4 == 305591441) {
                        int var51 = Integer.rotateLeft(466022468 ^ var2, 6) - 1635039095;

                        try {
                            var4 -= 3;
                            if ((-1388480925064860085L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 ^ -454277045));
                        } catch (ArithmeticException var7) {
                            var3 = var2 ^ -454277045;
                        }

                        var4 -= 4;
                        continue;
                    }

                    int var48 = (Integer.rotateRight(1021721371 ^ var2, 10) + 1681835904) * 1021721371;
                    if (var4 == 335170677) {
                        var48 = Integer.rotateLeft(-1117984639 ^ var2, 10) + -224540966;
                        var48 = (int)(9218383261210045263L ^ var2 ^ 8072846480521122317L);
                        id_1813();

                        try {
                            var4 -= 2;
                            if ((5443152220774313419L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 ^ -342776473));
                        } catch (UnsupportedOperationException var9) {
                            var3 = var2 ^ -342776473;
                        }
                        continue;
                    }
                }
            } else if (var4 > -1543856731) {
                if (var4 == -1505984379) {
                    int var60 = Integer.rotateLeft(517469128 ^ var2, 6) + -1065081741;
                    var3 = var2 ^ -454277045;
                    var4 -= 5;
                    continue;
                }

                if (var4 == -693960253) {
                    int var59 = (Integer.rotateLeft(2041046620 ^ var2, 18) - -1078819745) * 2041046621;
                    var3 = (int)(var2 ^ -454277045 ^ -6788274314735634653L ^ -6788274314735634653L);
                    continue;
                }

                int var53 = (Integer.rotateLeft(-1447855556 ^ var2, 8) - -1860604801) * -1447855555;
                if (var4 == -454277045) {
                    var53 = (Integer.rotateLeft(1276478289 ^ var2, 12) + 989365770) * 1276478289;
                    var53 = (int)(-8167509456665121969L ^ var2 ^ -6365693924828729185L);
                    if (!Cls_834.id_0021()) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 335170677));
                        var53 = Integer.rotateLeft(1321764041 ^ var2, 12) + -1901743214;
                        var53 = (int)(-8324293733112288433L ^ var2 ^ -6298139930418170587L);
                        var4 -= 2;
                    } else {
                        var3 = var2 ^ -701787951;
                        var53 = (Integer.rotateLeft(-1216078928 ^ var2, 9) + 1029503371) * -1216078927;
                        var3 = var2 ^ -342776473;
                        var4 -= 5;
                    }
                    continue;
                }
            } else {
                if (var4 == -1860200434) {
                    int var68 = (Integer.rotateRight(-1156816193 ^ var2, 10) - -1428319140) * -1156816193;
                    var68 = (int)(9108208095143001073L ^ var2 ^ 5436524351715627292L);
                    var3 = var2 ^ 1983673352;
                    var68 = (int)(-1883100162174388254L ^ var2 ^ 4157550921521456746L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -454277045));
                    var4 += 4;
                    continue;
                }

                if (var4 == -1573483624) {
                    int var64 = (Integer.rotateLeft(-1608752303 ^ var2, 7) + 1741530634) * -1608752303;
                    var64 = (int)(7110846726073019215L ^ var2 ^ 7469364130453481612L);
                    var64 = (int)(-6556403778971962772L ^ var2 ^ 1040577813653940180L);
                    var3 = var2 ^ 1519511466 ^ -1796555773 ^ -1796555773;
                    var64 = (int)(-640510205759806556L ^ var2 ^ 2002344723270747113L);
                    var3 = var2 ^ -454277045 ^ 514754790 ^ 514754790;
                    var4 -= 3;
                    continue;
                }

                if (var4 == -1543856731) {
                    int var62 = Integer.rotateRight(-326565917 ^ var2, 16) + -1460364360;
                    var3 = (int)(var2 ^ 1859161764 ^ -8076571148494372073L ^ -8076571148494372073L);
                    var62 = Integer.rotateLeft(-1608897372 ^ var2, 7) - 1737033495;

                    try {
                        var4 -= 2;
                        if ((5793183341492758829L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = (int)(var2 ^ -454277045 ^ 2653251474984352572L ^ 2653251474984352572L);
                    } catch (IllegalStateException var5) {
                        var3 = var2 ^ -454277045 ^ 2055054355 ^ 2055054355;
                    }

                    var4 += 2;
                    continue;
                }
            }

            int var61 = Integer.rotateRight(783235626 ^ var2, 8) + -1416254895;
            var3 = Integer.reverse(Integer.reverse(var2 ^ -454277045));
        }
    }

    private void id_8282() {
        if (this.id_0007() && this.id_1658()) {
            if (mc.field_1690.field_1886.method_1434()) {
                this.id_8232++;
            } else {
                this.id_8232 = 0;
            }

            if (this.id_8232 <= 2) {
                if (!mc.field_1690.field_1904.method_1434() && !mc.field_1690.field_1886.method_1434()) {
                    this.id_1344 = 0;
                }

                if (this.id_1344 < this.id_3882()) {
                    if (this.id_1477() && mc.field_1690.field_1886.method_1434()) {
                        this.id_1868();
                    }

                    if (this.id_11500.id_0179() && mc.field_1724.method_6047().method_31574(class_1802.field_8301) && mc.field_1690.field_1904.method_1434()) {
                        this.id_7339();
                    }
                }
            }
        }
    }
}
