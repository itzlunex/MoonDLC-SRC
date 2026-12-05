package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import net.minecraft.class_2561;
import us.movy.moondlc.Moondlc;

public class Cls_610 {
    private static final int id_9418 = 87085321;
    private static final int id_9419 = -694894781;
    private static final int id_3799 = 1211482767;
    private static final int id_9420 = -256301026;
    private static final int bazhj6uh = -412388067;
    private static final int qot3z9ukyjf = -31057364;



    private static String id_9421(String var0, int var1, int var2, int var3) {
        int var4 = -1976147100;
        var4 = Integer.rotateLeft(var4 * -176595467, 13) ^ -1107903837;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 15);
        int var5 = var4 ^ 2095380542;
        if ((var5 ^ var4) != 2095380542) {
            int var10000 = (-153969830 ^ var4) + -912602130;
        }

        return id_9422(var0, var1, var2, var3);
    }

    private static String id_8797(String var0, int var1, int var2, int var3) {
        int var4 = -492750163;
        var4 = Integer.rotateLeft(var4 * -141205839, 15) ^ 172469413;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 22);
        int var5 = var4 ^ 1170989922;
        if ((var5 ^ var4) != 1170989922) {
            int var10000 = (-1486169649 ^ var4) - 699939244;
        }

        return id_9422(var0, var1, var2, var3);
    }

    private static void id_7984(Cls_142 var0) {
        int var1 = Cls_029.id_0885(1401124023);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1401709193;
        if ((var2 ^ var1) != -1401709193) {
            Cls_029.id_0883(-988736, var1);
            int var10000 = (int)(7045758993545460757L ^ var1 ^ -2485368901218767266L);
        }

        String[] var10001 = new String[Integer.reverse(1554631101) ^ -1114401476];
        var10001[0] = "add";
        var10001[1] = "remove";
        var10001[2] = "del";
        var10001[3] = "delete";
        var10001[4] = "clear";
        var10001[5] = "list";
        var0.id_0831(var10001);
    }

    private static List id_6357(Cls_041 var0) {
        int var1 = Cls_029.id_0885(-207025139);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 22);
        int var2 = var1 ^ 2145979749;
        if ((var2 ^ var1) != 2145979749) {
            int var10000 = Integer.rotateLeft(-1941962392 ^ var1, 4) + 1952467;
        }

        return var0.arguments();
    }

    private void id_9423(Cls_104 var1) {
        int var2 = Cls_029.id_0885(1898933528);
        int var3 = var2 ^ -2131512094;
        if ((var3 ^ var2) != -2131512094) {
            int var10000 = (Integer.rotateRight(-237184518 ^ var2, 17) + 1310459009) * -237184517;
        }

        var1.VehicleBoostModule("friends").WaypointsModule("commands.fri".concat("ends.description")).id_0854("action", Cls_610::id_7984).id_0854("id", Cls_610::id_9424).id_0855(this::id_9425);
    }

    private void id_9426() {
        try {
            int var3 = -1742471494;
            var3 = Integer.rotateLeft(var3 * -1471644373, 4) ^ -1653892714;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ -1259380721;
            if ((var4 ^ var3) != -1259380721) {
                int var10000 = (751607477 ^ var3) - -816735350;
            }

            if ((209 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        List var1 = Moondlc.getInstance().getFriendManager().id_1107();
        if (var1.isEmpty()) {
            id_0847.id_0848(
                id_2592(
                    Cls_681.id_1398(
                        "commands.frie"
                            .concat(id_9422("￫Ȓꄔ읾樤軟⽓䳘鉤", Integer.rotateLeft(-334550242 ^ 402517237, 18), id_9427(-2013094828) ^ 973648005, -1270944389 - 594215901))
                    )
                )
            );
        } else {
            id_0847.id_0848(
                id_9428(
                    Cls_681.id_1398(
                        id_9422("鼕恪쇹ꑎ\u0ad3\ue8af侴ⶬ\ueec0䲛㙾蟲穏\udcd7븬Ĥ\ue648䌙⻭轠毖", Cls_306(1445980648) ^ -225408373, 1071899152 + 1448669999, -440765626 ^ 1969855192)
                    )
                )
            );

            for (int var2 = 0; var2 < var1.size(); var2++) {
                id_0847.id_0848(id_9429("[" + (var2 + 1) + "] " + (String)var1.get(var2)));
            }
        }
    }

    private static CallSite id_9430(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 398974521;
            var15 = Integer.rotateLeft(var15 * -1783264311, 23) ^ -11651837;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 17);
            int var16 = var15 ^ 1042779254;
            if ((var16 ^ var15) != 1042779254) {
                int var10000 = (702566991 ^ var15) - 378525839;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_3799 ^ var1.hashCode() ^ var5 + id_9420 + var8 * 1211708977) + id_3799) ^ id_9420);
            }

            String[] var9 = id_7911(new String(var7));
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

    private void id_9425(Cls_041 var1) {
        int var8 = -235931663;
        var8 = Integer.rotateLeft(var8 * -1949634435, 23) ^ -517615100;
        int var9 = var8 ^ 1128706784;
        if ((var9 ^ var8) != 1128706784) {
            int var10000 = (-1297529583 ^ var8) - 2052815720;
        }

        String var2 = (String)id_9431(var1).get(0);
        String var3 = (String)id_6357(var1).get(1);
        Cls_769 var4 = id_9432(Moondlc.getInstance());
        String var5 = var2.toLowerCase();
        switch (var5) {
            case "add":
                var4.id_7603(var3);
                break;
            case "remove":
            case "del":
            case "delete":
                var4.id_7625(var3);
                break;
            case "clear":
                id_9433(var4);
                break;
            case "list":
                this.id_9426();
        }
    }

    public Cls_046 id_9434() {
        int var1 = Cls_029.id_0885(249156701);
        int var2 = var1 ^ 888466359;
        if ((var2 ^ var1) != 888466359) {
            int var10000 = Integer.rotateRight(976044010 ^ var1, 10) + 265837713;
        }

        return Cls_104.id_0856("friend", this::id_9423).id_0839();
    }

    private static List id_9431(Cls_041 var0) {
        int var1 = -1277633163;
        var1 = Integer.rotateLeft(var1 * -1057988409, 15) ^ 1151133786;
        int var2 = var1 ^ 364505598;
        if ((var2 ^ var1) != 364505598) {
            int var10000 = (-1503578997 ^ var1) - 603805368;
        }

        return var0.arguments();
    }

    private static String id_0142(String var0, int var1, int var2, int var3) {
        int var4 = 163084996;
        var4 = Integer.rotateLeft(var4 * -748466889, 5) ^ 424647532;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 4);
        var4 = Integer.rotateLeft(var1 ^ var4, 8);
        int var5 = var4 ^ 1286119301;
        if ((var5 ^ var4) != 1286119301) {
            int var10000 = (1158735169 ^ var4) + 1880353250;
        }

        return id_9422(var0, var1, var2, var3);
    }

    private static void id_9433(Cls_769 var0) {
        int var1 = 1502476549;
        var1 = Integer.rotateLeft(var1 * -2096918993, 16) ^ 929079762;
        int var2 = var1 ^ -1477828363;
        if ((var2 ^ var1) != -1477828363) {
            int var10000 = (-26748432 ^ var1) - -1931257230;
        }

        var0.id_9435();
    }

    private static Cls_769 id_9432(Moondlc var0) {
        int var1 = -1466977461;
        var1 = Integer.rotateLeft(var1 * 1578211981, 11) ^ 541905761;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 22);
        int var2 = var1 ^ -2125860612;
        if ((var2 ^ var1) != -2125860612) {
            int var10000 = (700859319 ^ var1) + -456805004;
        }

        return var0.getFriendManager();
    }

    private static class_2561 id_2592(String var0) {
        int var1 = 454542177;
        var1 = Integer.rotateLeft(var1 * 166681479, 16) ^ 143416411;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -510741137;
        if ((var2 ^ var1) != -510741137) {
            int var10000 = (-90606066 ^ var1) - 2002028608;
        }

        return class_2561.method_30163(var0);
    }

    private static String[] kd88tobj(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int Cls_306(int var0) {
        int var1 = 76209904;
        var1 = Integer.rotateLeft(var1 * 706958365, 15) ^ 1490537856;
        var1 = Integer.rotateRight(var0 ^ var1, 6);
        int var2 = var1 ^ -1499465420;
        if ((var2 ^ var1) != -1499465420) {
            int var10000 = (-1575671868 ^ var1) - -319804161;
        }

        return Integer.reverse(var0);
    }

    private static void id_9424(Cls_142 var0) {
        int var1 = Cls_029.id_0885(1073137717);
        int var2 = var1 ^ -593089346;
        if ((var2 ^ var1) != -593089346) {
            int var10000 = Integer.rotateRight(-481237877 ^ var1, 15) + -1960227824;
        }

        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static class_2561 id_9428(String var0) {
        int var1 = 1192364566;
        var1 = Integer.rotateLeft(var1 * 169230543, 18) ^ -1419112769;
        int var2 = var1 ^ -1904866528;
        if ((var2 ^ var1) != -1904866528) {
            int var10000 = (-916192970 ^ var1) - -1769966431;
        }

        return class_2561.method_30163(var0);
    }

    private static int id_9427(int var0) {
        int var1 = Cls_029.id_0885(1766689021);
        var1 = Integer.rotateLeft(var0 ^ var1, 25);
        int var2 = var1 ^ -830616674;
        if ((var2 ^ var1) != -830616674) {
            int var10000 = Integer.rotateRight(-1490009245 ^ var1, 7) + 1127598136;
        }

        return Integer.reverse(var0);
    }

    private static String[] id_7911(String var0) {
        int var1 = -119101450;
        var1 = Integer.rotateLeft(var1 * 322408111, 17) ^ -1834634529;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -880685324;
        if ((var2 ^ var1) != -880685324) {
            int var10000 = (862415106 ^ var1) - -30599718;
        }

        return var0.split("\u0004\u001c", -1);
    }

    private static String id_9422(String var0, int var1, int var2, int var3) {
        int var6 = -606188528;
        var6 = Integer.rotateLeft(var6 * -1659480705, 20) ^ -1269150285;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 13);
        var6 = Integer.rotateRight(var2 ^ var6, 16);
        int var7 = var6 ^ -1341517155;
        if ((var7 ^ var6) != -1341517155) {
            int var10000 = (1809079949 ^ var6) + -1280605619;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -988749898 ^ var2 - var5) + id_9419, 26) ^ id_9418 + var5 * -617128527);
        }

        return new String(var4);
    }

    private static class_2561 id_9429(String var0) {
        int var1 = 85883693;
        var1 = Integer.rotateLeft(var1 * 253140681, 17) ^ -707099000;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 4);
        int var2 = var1 ^ -91347042;
        if ((var2 ^ var1) != -91347042) {
            int var10000 = (-7316301 ^ var1) - -1008866095;
        }

        return class_2561.method_30163(var0);
    }

    private static CallSite w09hkpugcdgar(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ bazhj6uh ^ var1.hashCode() ^ var5 + qot3z9ukyjf ^ var8 * 1630402507 ^ bazhj6uh, 23) ^ qot3z9ukyjf
                );
            }

            String[] var9 = kd88tobj(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
