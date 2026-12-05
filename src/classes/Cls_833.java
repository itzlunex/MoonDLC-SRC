package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3532;

public final class Cls_833 {
    public final PositionRenderModule id_11649;
    public final Cls_761 InventorySorterModule;
    public final float id_6393;
    private static final int id_6369 = 1257535947;
    private static final int id_11650 = -392805959;
    private static final int ayranuan = -999352339;
    private static final int e3g6qlqb5 = -1177572491;

    public Cls_833(PositionRenderModule var1, Cls_761 var2, float var3) {
        this.id_11649 = var1;
        this.InventorySorterModule = var2;
        this.id_6393 = var3;
    }



    private static int id_3426(int var0, int var1, int var2) {
        int var3 = -44463265;
        var3 = Integer.rotateLeft(var3 * 320975933, 18) ^ 2036566027;
        var3 = var1 ^ var3;
        var3 = Integer.rotateRight(var2 ^ var3, 25);
        int var4 = var3 ^ 1510279937;
        if ((var4 ^ var3) != 1510279937) {
            int var10000 = (-1487110050 ^ var3) + 1182386254;
        }

        return class_3532.method_15340(var0, var1, var2);
    }

    public boolean id_10273() {
        int var1 = id_9487.id_0732(2029151535);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ -1558310511;
        if ((var2 ^ var1) != -1558310511) {
            int var10000 = (Integer.rotateRight(-605260610 ^ var1, 14) - -1509965251) * -605260609;
        }

        return id_2122(this.id_11649);
    }

    public float id_9088() {
        int var1 = 2133975305;
        var1 = Integer.rotateLeft(var1 * -1813428587, 11) ^ 1630344474;
        int var2 = var1 ^ -945894700;
        if ((var2 ^ var1) != -945894700) {
            int var10000 = (-1196479523 ^ var1) + 2135267014;
        }

        return this.id_11649.id_1171.id_0175();
    }

    public float Cls_211() {
        int var1 = -1917202173;
        var1 = Integer.rotateLeft(var1 * -1744088049, 8) ^ 379288564;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -811601395;
        if ((var2 ^ var1) != -811601395) {
            int var10000 = (1109795598 ^ var1) + -636956820;
        }

        return id_4550(this.id_11649.id_10084);
    }

    public boolean id_9234() {
        int var1 = id_9487.id_0732(-1267478082);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 284879247;
        if ((var2 ^ var1) != 284879247) {
            int var10000 = (Integer.rotateLeft(-1534511055 ^ var1, 7) + -251957974) * -1534511055;
            var10000 = (int)(7366646594446617423L ^ var1 ^ -3357289373745192538L);
        }

        return id_7588(this.id_11649);
    }

    private static boolean id_2122(PositionRenderModule var0) {
        int var1 = -321903393;
        var1 = Integer.rotateLeft(var1 * -1000724775, 27) ^ -709664987;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ -647463055;
        if ((var2 ^ var1) != -647463055) {
            int var10000 = (901274542 ^ var1) - 87072910;
        }

        return var0.id_8582();
    }

    public class_1921 id_5285(class_2960 var1, class_1921 var2) {
        if (var1 == null) {
            return var2;
        } else {
            return this.id_11649.id_10074.id_0179() ? id_0315.getChamsThroughWalls(var1) : id_0315.getChamsNormal(var1);
        }
    }

    public int id_0368() {
        int var1 = 1356325421;
        var1 = Integer.rotateLeft(var1 * -42172227, 12) ^ 1662496018;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1783273930;
        if ((var2 ^ var1) != -1783273930) {
            int var10000 = (-983399397 ^ var1) + -2117421969;
        }

        return Math.max(1, Math.round(this.id_11649.id_10078.id_0175()));
    }

    private static boolean Cls_606(PositionRenderModule var0) {
        int var1 = 626937896;
        var1 = Integer.rotateLeft(var1 * 1853937773, 13) ^ 125194425;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ 18812097;
        if ((var2 ^ var1) != 18812097) {
            int var10000 = (608263401 ^ var1) - -661298286;
        }

        return var0.id_9361();
    }

    private static boolean id_7588(PositionRenderModule var0) {
        int var1 = -1539031978;
        var1 = Integer.rotateLeft(var1 * 2010074421, 12) ^ -893644483;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2132913816;
        if ((var2 ^ var1) != -2132913816) {
            int var10000 = (614100286 ^ var1) + 476648703;
        }

        return var0.id_10118();
    }

    public Cls_349 Cls_251() {
        int var1 = 1799736518;
        var1 = Integer.rotateLeft(var1 * 1558433513, 18) ^ -937997513;
        int var2 = var1 ^ -1237285646;
        if ((var2 ^ var1) != -1237285646) {
            int var10000 = (-586856396 ^ var1) + 1632153837;
        }

        return this.id_11649.id_0264.id_0337();
    }

    public int id_11422() {
        int var1 = -1649213344;
        var1 = Integer.rotateLeft(var1 * 1083230425, 28) ^ -674402777;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ 70446486;
        if ((var2 ^ var1) != 70446486) {
            int var10000 = (-1719538186 ^ var1) - 2080459936;
        }

        return id_3426(Math.round(this.id_11649.id_10072.id_0175() * this.id_6393), 0, Integer.reverse(-900849452) ^ 721711788);
    }

    public boolean id_11413() {
        int var1 = id_9487.id_0732(-1908516203);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -383457980;
        if ((var2 ^ var1) != -383457980) {
            int var10000 = (Integer.rotateLeft(1729806289 ^ var1, 15) + -2137335414) * 1729806289;
            var10000 = (int)(-6509933555385832625L ^ var1 ^ -2402526252742678911L);
        }

        return Cls_606(this.id_11649);
    }

    public float id_11427() {
        int var1 = -823289201;
        var1 = Integer.rotateLeft(var1 * 1972394239, 17) ^ 1680869964;
        int var2 = var1 ^ 230214038;
        if ((var2 ^ var1) != 230214038) {
            int var10000 = (-1017818343 ^ var1) + -1807358429;
        }

        return this.id_11649.id_10077.id_0175();
    }

    public Cls_349 id_11421() {
        int var1 = -421143828;
        var1 = Integer.rotateLeft(var1 * -33541227, 6) ^ -163074061;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ -1289393914;
        if ((var2 ^ var1) != -1289393914) {
            int var10000 = (1438692330 ^ var1) + 1813436817;
        }

        return this.id_11649.id_10125(this.InventorySorterModule);
    }

    public boolean id_11408() {
        int var1 = 1222994962;
        var1 = Integer.rotateLeft(var1 * -553893477, 23) ^ -1748728983;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1475612567;
        if ((var2 ^ var1) != -1475612567) {
            int var10000 = (-521233285 ^ var1) + 1854362648;
        }

        return this.id_11649.id_9214();
    }

    public int id_11426() {
        try {
            int var1 = 1704038228;
            var1 = Integer.rotateLeft(var1 * 1934210005, 7) ^ -276361744;
            int var2 = var1 ^ -2136925988;
            if ((var2 ^ var1) != -2136925988) {
                int var10000 = (-449800312 ^ var1) + -12465340;
            }

            if ((759 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var5 = class_3532.method_15340(Math.round(this.id_11649.id_10075.id_0175() * this.id_6393), 0, 1225063570 - 1225063315);
        if (id_11651() == 0) {
            var5 ^= 31450;
        }

        return var5;
    }

    public boolean id_11420() {
        int var1 = 636908988;
        var1 = Integer.rotateLeft(var1 * -1770493053, 16) ^ 1970949102;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ -867814900;
        if ((var2 ^ var1) != -867814900) {
            int var10000 = (-374323280 ^ var1) + 2086766233;
        }

        return id_11652(this.id_11649.id_10074);
    }

    public boolean id_11409() {
        int var1 = 342414362;
        var1 = Integer.rotateLeft(var1 * -1951447427, 5) ^ 804047136;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -872256100;
        if ((var2 ^ var1) != -872256100) {
            int var10000 = (-664094330 ^ var1) - -452879111;
        }

        return id_11653(this.id_11649);
    }

    public boolean id_11411() {
        int var1 = -1166824987;
        var1 = Integer.rotateLeft(var1 * -1060401909, 7) ^ 650107674;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -295200047;
        if ((var2 ^ var1) != -295200047) {
            int var10000 = (1410609972 ^ var1) + 1806120003;
        }

        return this.id_11649.id_10117();
    }

    public boolean id_7934() {
        int var1 = -809928356;
        var1 = Integer.rotateLeft(var1 * -1454028039, 14) ^ -1478396528;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 586396749;
        if ((var2 ^ var1) != 586396749) {
            int var10000 = (-313864943 ^ var1) - 345890519;
        }

        return this.id_11649.id_10107();
    }

    private static String[] m040e4vj1cvte(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite hc7zvxsyi1l(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ayranuan ^ var1.hashCode() ^ var5 + e3g6qlqb5 + var8 * -2085041549) + ayranuan) ^ e3g6qlqb5
                );
            }

            String[] var9 = m040e4vj1cvte(new String(var7));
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

    public boolean id_10112() {
        return this.id_11649.id_10078() || this.id_11649.id_10107();
    }

    private static CallSite id_3628(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 224993961;
            var15 = Integer.rotateLeft(var15 * -509569881, 4) ^ 366081176;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 17);
            var15 = Integer.rotateLeft(var4 ^ var15, 13);
            int var16 = var15 ^ -673552146;
            if ((var16 ^ var15) != -673552146) {
                int var10000 = (-625784249 ^ var15) - 7060853;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_6369 ^ var1.hashCode() ^ var5 + id_11650 ^ var8 * 124748081 ^ id_6369, 26) ^ id_11650);
            }

            String[] var9 = id_11654(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public float id_11447() {
        int var1 = 1352692544;
        var1 = Integer.rotateLeft(var1 * -1148372725, 16) ^ 1576624030;
        int var2 = var1 ^ 2069766427;
        if ((var2 ^ var1) != 2069766427) {
            int var10000 = (738087515 ^ var1) - -798587104;
        }

        return this.id_11649.id_10083.id_0175();
    }

    public boolean id_11449() {
        int var1 = 1812203432;
        var1 = Integer.rotateLeft(var1 * -1011945297, 23) ^ 857112082;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1222045643;
        if ((var2 ^ var1) != 1222045643) {
            int var10000 = (617801827 ^ var1) - 1558596785;
        }

        return this.id_11649.id_10086.id_0179();
    }

    public int id_10132(int var1) {
        try {
            int var4 = 1919470487;
            var4 = Integer.rotateLeft(var4 * -59731881, 8) ^ 746238220;
            int var5 = var4 ^ -294945488;
            if ((var5 ^ var4) != -294945488) {
                int var10000 = (-1677478233 ^ var4) - -512481727;
            }

            if ((851 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        int var2 = class_3532.method_15340(Math.round(this.id_11649.id_10072.id_0175() * this.id_6393), 0, Integer.rotateLeft(1910334197 ^ 1982161653, 13));
        if (this.id_11649.id_2380.id_0343() == this.id_11649.id_9402) {
            return var2 << -1191152092 + 1191152116 | var1 & (963290860 ^ 966088979);
        }

        Cls_349 var3 = id_7910(this.id_11649) ? this.id_11649.id_0264.id_0337() : this.id_11649.id_10125(this.InventorySorterModule);
        return new Cls_349(var3.id_0349(), id_11211(var3), var3.id_0352(), var2).Cls_623();
    }

    public float id_11440() {
        int var1 = -1184718573;
        var1 = Integer.rotateLeft(var1 * -45039993, 7) ^ 1327325345;
        int var2 = var1 ^ -385227124;
        if ((var2 ^ var1) != -385227124) {
            int var10000 = (1349207967 ^ var1) + -1487831105;
        }

        return this.id_11649.BoatTpModule.id_0175();
    }

    public float id_11442() {
        int var1 = 1871321165;
        var1 = Integer.rotateLeft(var1 * -622464247, 13) ^ 455138750;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ -1447698693;
        if ((var2 ^ var1) != -1447698693) {
            int var10000 = (-968898890 ^ var1) - -2020256749;
        }

        return this.id_11649.id_10088.id_0175();
    }

    public float id_11443() {
        int var1 = id_9487.id_0732(582918674);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ -436189844;
        if ((var2 ^ var1) != -436189844) {
            int var10000 = (Integer.rotateRight(-994121858 ^ var1, 11) - -679762051) * -994121857;
        }

        return this.id_11649.id_3244.id_0175();
    }

    private static boolean id_11653(PositionRenderModule var0) {
        int var1 = -1362922785;
        var1 = Integer.rotateLeft(var1 * -986105849, 7) ^ 1044948567;
        int var2 = var1 ^ -1865201332;
        if ((var2 ^ var1) != -1865201332) {
            int var10000 = (1041251219 ^ var1) + -49063145;
        }

        return var0.id_1701();
    }

    private static boolean id_11652(Cls_214 var0) {
        int var1 = 225402749;
        var1 = Integer.rotateLeft(var1 * 2144907271, 20) ^ -1303600319;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ 1957503084;
        if ((var2 ^ var1) != 1957503084) {
            int var10000 = (2042789649 ^ var1) - -1724056469;
        }

        return var0.id_0179();
    }

    private static float id_11508(Cls_366 var0) {
        int var1 = id_9487.id_0732(-1835010562);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -477296153;
        if ((var2 ^ var1) != -477296153) {
            int var10000 = (Integer.rotateLeft(1897069593 ^ var1, 17) + -1247140286) * 1897069593;
            var10000 = (int)(-5503308429406180529L ^ var1 ^ 6429032616530856593L);
        }

        return var0.id_0175();
    }

    private static String[] id_11654(String var0) {
        int var5 = id_9487.id_0732(-85898964);
        int var6 = var5 ^ 158216462;
        if ((var6 ^ var5) != 158216462) {
            int var10000 = Integer.rotateRight(-208701406 ^ var5, 17) + -2101531815;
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

    public Cls_349 id_9600() {
        int var1 = -2101448506;
        var1 = Integer.rotateLeft(var1 * 1929776315, 6) ^ -1787028251;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -992837125;
        if ((var2 ^ var1) != -992837125) {
            int var10000 = (1181544765 ^ var1) - 160694300;
        }

        return id_11655(this.id_11649.id_10087);
    }

    private static float id_11211(Cls_349 var0) {
        int var1 = id_9487.id_0732(-1793305922);
        int var2 = var1 ^ 1699592770;
        if ((var2 ^ var1) != 1699592770) {
            int var10000 = (Integer.rotateLeft(-263067396 ^ var1, 17) - 508089791) * -263067395;
        }

        return var0.id_0325();
    }

    private static Cls_349 id_11655(Cls_208 var0) {
        int var1 = -176944385;
        var1 = Integer.rotateLeft(var1 * -1234760175, 6) ^ 1819065607;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1889617161;
        if ((var2 ^ var1) != -1889617161) {
            int var10000 = (2049617928 ^ var1) + 1240042112;
        }

        return var0.id_0337();
    }

    private static int id_11651() {
        int var0 = -1116253574;
        var0 = Integer.rotateLeft(var0 * 677381817, 14) ^ -2125725675;
        int var1 = var0 ^ 1854975940;
        if ((var1 ^ var0) != 1854975940) {
            int var10000 = (-739770946 ^ var0) - 1657061556;
        }

        return Cls_834.id_0661();
    }

    private static float id_4550(Cls_366 var0) {
        int var1 = 892689126;
        var1 = Integer.rotateLeft(var1 * 667893913, 12) ^ 877653774;
        int var2 = var1 ^ -912693189;
        if ((var2 ^ var1) != -912693189) {
            int var10000 = (-55823651 ^ var1) + 1698701757;
        }

        return var0.id_0175();
    }

    public float id_11430() {
        int var1 = 506104698;
        var1 = Integer.rotateLeft(var1 * -1815186553, 16) ^ -2022391795;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ -565720043;
        if ((var2 ^ var1) != -565720043) {
            int var10000 = (-1066580113 ^ var1) + 1867825772;
        }

        return this.id_11649.id_10081.id_0175();
    }

    private static boolean id_7910(PositionRenderModule var0) {
        int var1 = 1524544293;
        var1 = Integer.rotateLeft(var1 * -1692008539, 16) ^ -1168068475;
        int var2 = var1 ^ -780847172;
        if ((var2 ^ var1) != -780847172) {
            int var10000 = (-1951693671 ^ var1) - 793641989;
        }

        return var0.id_10107();
    }

    public float id_11433() {
        int var1 = 1271856396;
        var1 = Integer.rotateLeft(var1 * 648076003, 8) ^ -1971966205;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1178396453;
        if ((var2 ^ var1) != -1178396453) {
            int var10000 = (-233970217 ^ var1) - -122283878;
        }

        return id_11508(this.id_11649.id_0935);
    }

    public float id_11428() {
        int var1 = id_9487.id_0732(-858294359);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ 1030949289;
        if ((var2 ^ var1) != 1030949289) {
            int var10000 = Integer.rotateLeft(-240878080 ^ var1, 17) + 1195958587;
        }

        return this.id_11649.id_10079.id_0175();
    }
}
