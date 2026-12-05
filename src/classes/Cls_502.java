package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import us.movy.moondlc.Moondlc;

public class Cls_502 implements Cls_412 {
    private static final int id_8419 = 304144557;
    private static final int id_7069 = -272097380;
    private static final int id_8420 = -562125143;
    private static final int id_3691 = -1204216066;
    private static final int jsvfbrzy = 1572665429;
    private static final int l9tgzymat = -1318812957;



    public Cls_046 id_8421() {
        int var1 = 132567146;
        var1 = Integer.rotateLeft(var1 * -1543138385, 11) ^ -47473766;
        int var2 = var1 ^ 1902974470;
        if ((var2 ^ var1) != 1902974470) {
            int var10000 = (1988871788 ^ var1) - -1867450508;
        }

        return id_7344(
            id_8422(Cls_104.id_2195("fakeplayer"), new String[]{"fp"})
                .WaypointsModule(
                    id_8423(
                        "ト䫢☹澜鵙\uf171ଢ\ue5b0ힴ벪쀔⫛婬㠮粋脣止ᤈ\uf7c6ಏꂬ툚㩕䡰\u2d28悅鍅禔܀\uecd1ỹ",
                        Integer.rotateLeft(-1162713495 ^ -1239942859, 24),
                        id_8319(526623583 ^ -553814583, 15),
                        753169443 ^ 1098607271
                    )
                )
                .id_0854("action", Cls_502::id_8424)
                .id_0855(this::id_0053)
        );
    }

    private static void id_8425(FakePlayerModule var0, boolean var1, boolean var2) {
        int var3 = -321865117;
        var3 = Integer.rotateLeft(var3 * 1824459419, 15) ^ 1911331929;
        var3 = (var2 ? 1 : 0) ^ var3;
        int var4 = var3 ^ -1776380120;
        if ((var4 ^ var3) != -1776380120) {
            int var10000 = (2060332363 ^ var3) - 881731377;
        }

        var0.id_1384(var1, (boolean)var2);
    }

    private static void id_4594(FakePlayerModule var0, boolean var1, boolean var2) {
        int var3 = -1078204019;
        var3 = Integer.rotateLeft(var3 * -540779453, 15) ^ -1929424894;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 3);
        var3 = Integer.rotateLeft((var1 ? 1 : 0) ^ var3, 7);
        int var4 = var3 ^ 252775060;
        if ((var4 ^ var3) != 252775060) {
            int var10000 = (-1330978023 ^ var3) + 1477490298;
        }

        var0.id_1384((boolean)var1, var2);
    }

    private static Cls_046 id_7344(Cls_104 var0) {
        int var1 = 1887217278;
        var1 = Integer.rotateLeft(var1 * -898983553, 26) ^ -1030607086;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ -154866473;
        if ((var2 ^ var1) != -154866473) {
            int var10000 = (-2034742615 ^ var1) + -1443595808;
        }

        return var0.id_0839();
    }

    private static void id_8426(FakePlayerModule var0, boolean var1, boolean var2) {
        int var3 = id_8427.id_7575(1741949318);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateRight((var2 ? 1 : 0) ^ var3, 18);
        int var4 = var3 ^ 839555475;
        if ((var4 ^ var3) != 839555475) {
            int var10000 = (Integer.rotateLeft(1440649237 ^ var3, 13) - 1783697862) * 1440649237;
            var10000 = (int)(-7535579734309803185L ^ var3 ^ -9142163095102651639L);
        }

        var0.id_1384(var1, (boolean)var2);
    }

    private static int id_8319(int var0, int var1) {
        int var2 = 1041820769;
        var2 = Integer.rotateLeft(var2 * 1042375477, 5) ^ 280173797;
        int var3 = var2 ^ 1369230962;
        if ((var3 ^ var2) != 1369230962) {
            int var10000 = (1870930451 ^ var2) + 1054309842;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static CallSite id_8428(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1213959542;
            var15 = Integer.rotateLeft(var15 * 340937429, 15) ^ -1937243062;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 3);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 11);
            int var16 = var15 ^ 1451986536;
            if ((var16 ^ var15) != 1451986536) {
                int var10000 = (516948766 ^ var15) + -1948158366;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8420 ^ var1.hashCode() ^ var5 + id_3691 ^ var8 * -1924651007 ^ id_8420, 4) ^ id_3691);
            }

            String[] var9 = id_8429(new String(var7));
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

    private static void id_8430(FakePlayerModule var0, boolean var1, boolean var2) {
        int var3 = 1845606046;
        var3 = Integer.rotateLeft(var3 * -1827219359, 6) ^ 218501913;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = (var1 ? 1 : 0) ^ var3;
        int var4 = var3 ^ -175957336;
        if ((var4 ^ var3) != -175957336) {
            int var10000 = (-1685935050 ^ var3) - -842494936;
        }

        var0.id_1384((boolean)var1, var2);
    }

    private static String id_6677(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -883697208;
            var6 = Integer.rotateLeft(var6 * 1550009723, 9) ^ 431332184;
            var6 = var1 ^ var6;
            var6 = Integer.rotateRight(var2 ^ var6, 14);
            int var7 = var6 ^ 849910566;
            if ((var7 ^ var6) != 849910566) {
                int var10000 = (-100973842 ^ var6) + -961848433;
            }

            if ((755 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1126243390) + id_8419 ^ Integer.reverse(var2 + var5 * -1556456007), 4) - id_7069);
        }

        return new String(var4);
    }

    private static String[] id_8429(String var0) {
        int var5 = -1184776833;
        var5 = Integer.rotateLeft(var5 * -914741767, 14) ^ -816824978;
        int var6 = var5 ^ -1068326915;
        if ((var6 ^ var5) != -1068326915) {
            int var10000 = (2033394306 ^ var5) + 1035776508;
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

    private static void id_8424(Cls_142 var0) {
        int var1 = -866248668;
        var1 = Integer.rotateLeft(var1 * -1997889655, 19) ^ 1336868219;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -1505250754;
        if ((var2 ^ var1) != -1505250754) {
            int var10000 = (1780066842 ^ var1) + -1993285616;
        }

        var0.id_0831("add", "del");
    }

    private void id_0053(Cls_041 var1) {
        int var7 = 2025165373;
        var7 = Integer.rotateLeft(var7 * -1647658035, 20) ^ 1644816878;
        var7 = System.identityHashCode(this) ^ var7;
        var7 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 13);
        int var8 = var7 ^ 641008787;
        if ((var8 ^ var7) != 641008787) {
            int var10000 = (1585485486 ^ var7) + -17419816;
        }

        String var2 = (String)id_7593(var1).getFirst();
        FakePlayerModule var3 = (FakePlayerModule)Moondlc.getInstance().getModuleManager().id_0006(FakePlayerModule.class);
        if (var3 != null) {
            String var4 = var2.toLowerCase();
            switch (var4) {
                case "add":
                    if (!var3.id_0007()) {
                        id_8430(var3, true, false);
                    } else {
                        id_4594(var3, false, false);
                        id_8426(var3, true, false);
                    }
                    break;
                case "del":
                    if (var3.id_0007()) {
                        id_8425(var3, false, false);
                    }
            }
        }
    }

    private static Cls_104 id_8422(Cls_104 var0, String[] var1) {
        int var2 = -1880257534;
        var2 = Integer.rotateLeft(var2 * 1680818795, 26) ^ 982061059;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 11);
        int var3 = var2 ^ 737941981;
        if ((var3 ^ var2) != 737941981) {
            int var10000 = (-1542351393 ^ var2) + 827266439;
        }

        return var0.VehicleBoostModule(var1);
    }

    private static String id_8423(String var0, int var1, int var2, int var3) {
        int var4 = 998398246;
        var4 = Integer.rotateLeft(var4 * -311495327, 16) ^ -1767310378;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -2080147748;
        if ((var5 ^ var4) != -2080147748) {
            int var10000 = (-1082052614 ^ var4) - -1285373316;
        }

        return id_6677(var0, var1, var2, var3);
    }

    private static String id_8431(String var0, int var1, int var2, int var3) {
        int var4 = id_8427.id_7575(1418705855);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 5);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1515360174;
        if ((var5 ^ var4) != -1515360174) {
            int var10000 = Integer.rotateLeft(-249377811 ^ var4, 17) - 932466926;
            var10000 = (int)(3715581637276527439L ^ var4 ^ 3949801021663464177L);
        }

        return id_6677(var0, var1, var2, var3);
    }

    private static List id_7593(Cls_041 var0) {
        int var1 = -1882218000;
        var1 = Integer.rotateLeft(var1 * -1402601965, 26) ^ -1080028482;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ 1116260528;
        if ((var2 ^ var1) != 1116260528) {
            int var10000 = (-850958016 ^ var1) - -126438916;
        }

        return var0.arguments();
    }

    private static CallSite lse3osa4y1t7xc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ jsvfbrzy ^ var1.hashCode()) + var5 + l9tgzymat + var8 ^ jsvfbrzy, 19) + l9tgzymat);
            }

            String[] var9 = ru17a3w1to1g(new String(var7));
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

    private static String[] ru17a3w1to1g(String var0) {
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
