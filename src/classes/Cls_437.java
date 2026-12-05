package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.Optional;

public final class Cls_437 {
    private static Cls_677 Cls_220;
    private static final int id_7456 = -479563045;
    private static final int id_7457 = -2137814327;
    private static final int id_7458 = -1740102180;
    private static final int id_1887 = 1711342275;
    private static final int t715mp83 = 1737127754;
    private static final int mobakp9 = 1590300949;



    private static String[] id_7459(String var0) {
        int var5 = 1077784055;
        var5 = Integer.rotateLeft(var5 * -1636094699, 18) ^ 941079846;
        int var6 = var5 ^ 558435462;
        if ((var6 ^ var5) != 558435462) {
            int var10000 = (1635033457 ^ var5) + -1112154610;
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

    private static CallSite id_7460(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1717030235;
            var15 = Integer.rotateLeft(var15 * -894692919, 17) ^ -1190034351;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1256748241;
            if ((var16 ^ var15) != -1256748241) {
                int var10000 = (-750762380 ^ var15) - 1341698680;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_7458 ^ var1.hashCode() ^ var5 + id_1887 + var8 * 1797170347) + id_7458) ^ id_1887);
            }

            String[] var9 = id_7459(new String(var7));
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

    private void id_1086(Cls_041 var1) {
        try {
            int var4 = -203548515;
            var4 = Integer.rotateLeft(var4 * -1237923279, 11) ^ -687887518;
            var4 = System.identityHashCode(this) ^ var4;
            int var5 = var4 ^ -39978414;
            if ((var5 ^ var4) != -39978414) {
                int var10000 = (239329999 ^ var4) - 1208399042;
            }

            if ((105 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Cls_163 var2 = (Cls_163)var1.arguments().get(0);
        String var3 = (String)var1.arguments().get(1);
        var2.createHandler().accept(var3);
    }

    private void id_7461(List var1, Cls_104 var2) {
        int var3 = Cls_420.id_7165(1097069465);
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 13);
        int var4 = var3 ^ -845319642;
        if ((var4 ^ var3) != -845319642) {
            int var10000 = (Integer.rotateRight(-1929477697 ^ var3, 4) - 388978012) * -1929477697;
        }

        var2.VehicleBoostModule("cfg").WaypointsModule("commands.config.description").id_0854("action", Cls_437::id_7462).id_0854("id", x -> Cls_437.id_7463(var1, x)).id_0855(this::id_1086);
    }

    public Cls_046 id_4169() {
        int var2 = 199236512;
        var2 = Integer.rotateLeft(var2 * -1575529697, 3) ^ 2043423597;
        int var3 = var2 ^ -513593474;
        if ((var3 ^ var2) != -513593474) {
            int var10000 = (-360500002 ^ var2) - 1937356055;
        }

        List var1 = Cls_067.id_0873().id_1392();
        return id_0001(Cls_104.id_0856("config", x -> this.id_7461(var1, x)));
    }

    private static String id_3299(String var0, int var1, int var2, int var3) {
        int var6 = 1272288892;
        var6 = Integer.rotateLeft(var6 * 1994745539, 13) ^ 129856701;
        var6 = Integer.rotateLeft(var1 ^ var6, 13);
        int var7 = var6 ^ 634705942;
        if ((var7 ^ var6) != 634705942) {
            int var10000 = (1845579370 ^ var6) + 1289157558;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 293676690 ^ var2 ^ var5 * 1806673131 ^ id_7456, 22) ^ id_7457);
        }

        return new String(var4);
    }

    private static Cls_714 id_7464(String var0) {
        int var2 = 28141256;
        var2 = Integer.rotateLeft(var2 * 1551588531, 11) ^ -994178773;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 17);
        int var3 = var2 ^ -1662074440;
        if ((var3 ^ var2) != -1662074440) {
            int var10000 = (-1656510608 ^ var2) + 388003501;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Optional var1 = Cls_163.from(var0);
        return var1.isPresent() ? Cls_714.Cls_521((Cls_163)var1.get()) : Cls_714.id_0857(Cls_681.id_1398("commands.config".concat(".invalid_action")));
    }

    private static void id_7462(Cls_142 var0) {
        int var1 = 229978650;
        var1 = Integer.rotateLeft(var1 * -1554698367, 7) ^ 33203207;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1963072476;
        if ((var2 ^ var1) != -1963072476) {
            int var10000 = (-2025269698 ^ var1) + 1609307175;
        }

        var0.id_0828(Cls_437::id_7464).id_2808(Cls_163.allNames());
    }

    private static CallSite nh3my2214v(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ t715mp83 ^ var1.hashCode() ^ var5 + mobakp9 + var8 * 1643504133) + t715mp83) ^ mobakp9);
            }

            String[] var9 = zck3r458rsyc0(new String(var7));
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

    private static Cls_046 id_0001(Cls_104 var0) {
        int var1 = 1295203397;
        var1 = Integer.rotateLeft(var1 * 2106494785, 19) ^ 610823981;
        int var2 = var1 ^ -1763431207;
        if ((var2 ^ var1) != -1763431207) {
            int var10000 = (-606662500 ^ var1) + -1235928740;
        }

        return var0.id_0839();
    }

    private static void id_7463(List var0, Cls_142 var1) {
        int var2 = Cls_420.id_7165(1702320585);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 622945000;
        if ((var3 ^ var2) != 622945000) {
            int var10000 = Integer.rotateLeft(1079393057 ^ var2, 11) + -825309126;
            var10000 = (int)(-9014916605929002161L ^ var2 ^ -2933951008772413416L);
        }

        var1.id_0827().id_0828(Cls_220).id_2808(var0);
    }

    private static String[] zck3r458rsyc0(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
