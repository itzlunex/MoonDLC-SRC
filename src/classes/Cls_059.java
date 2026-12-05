package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;

public final class Cls_059 extends Cls_615 {
    private final Cls_575 id_0763;
    private static final int id_1200 = -1248259050;
    private static final int id_1201 = -1174789860;
    private static final int zvm1linm = 1377624656;
    private static final int zn0wtwu = 1434863727;

    public Cls_059(Cls_575 var1, Cls_015 var2) {
        super(var1.getName(), var2::visible, var1.id_1202().stream().map(Cls_743::getName).toArray(Cls_059::id_1203));
        this.id_0763 = var1;
        this.id_1204();
    }



    @Override
    public boolean id_1205(String var1) {
        int var2 = Cls_634.id_1206(1980460242);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 28);
        int var3 = var2 ^ 2043896943;
        if ((var3 ^ var2) != 2043896943) {
            int var10000 = (Integer.rotateLeft(265816253 ^ var2, 4) - -276386274) * 265816253;
            var10000 = (int)(-3644917879048705201L ^ var2 ^ -5732938177183205628L);
        }

        return id_1207(this).equalsIgnoreCase(var1);
    }

    private static String[] id_1203(int var0) {
        int var1 = Cls_634.id_1206(-447316506);
        var1 = Integer.rotateRight(var0 ^ var1, 5);
        int var2 = var1 ^ 1631246678;
        if ((var2 ^ var1) != 1631246678) {
            int var10000 = (Integer.rotateLeft(-2073254736 ^ var1, 3) + 226857099) * -2073254735;
        }

        return new String[var0];
    }

    public void id_1204() {
        try {
            int var3 = -1082117387;
            var3 = Integer.rotateLeft(var3 * -1558289693, 18) ^ 660052532;
            var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 3);
            int var4 = var3 ^ 796153967;
            if ((var4 ^ var3) != 796153967) {
                int var10000 = (-1863030118 ^ var3) + -2118417222;
            }

            if ((627 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        List var1 = id_1208(this.id_0763);
        int var2 = var1.indexOf(this.id_0763.id_0343());
        if (var2 < 0 || var2 >= this.Cls_276().size()) {
            var2 = 0;
        }

        if (!id_0227(this).isEmpty()) {
            super.id_1209((Cls_641)this.Cls_276().get(var2));
        }
    }

    @Override
    public void id_1210(JsonObject var1) {
        int var2 = Cls_634.id_1206(-412867310);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 22);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 21);
        int var3 = var2 ^ 809087960;
        if ((var3 ^ var2) != 809087960) {
            int var10000 = Integer.rotateRight(-681732406 ^ var2, 13) + 414376369;
        }
    }

    private static CallSite bjy5pv5u52(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ zvm1linm ^ var1.hashCode() ^ var5 + zn0wtwu + var8 * -1302653213) + zvm1linm) ^ zn0wtwu
                );
            }

            String[] var9 = ghbl919sz(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite id_1211(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -820169273;
            var15 = Integer.rotateLeft(var15 * 469514969, 9) ^ -22191349;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 27);
            int var16 = var15 ^ -1198773491;
            if ((var16 ^ var15) != -1198773491) {
                int var10000 = (2005999306 ^ var15) - 629508392;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_1200 ^ var1.hashCode()) + var5 + id_1201 + var8 ^ id_1200, 10) + id_1201);
            }

            String[] var9 = Cls_371(new String(var7));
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

    private static List id_1212(Cls_575 var0) {
        int var1 = -1430863147;
        var1 = Integer.rotateLeft(var1 * -1751643261, 19) ^ 1916352785;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 437918367;
        if ((var2 ^ var1) != 437918367) {
            int var10000 = (-1330849718 ^ var1) + 327154042;
        }

        return var0.id_1202();
    }

    private static List id_1208(Cls_575 var0) {
        int var1 = -246973254;
        var1 = Integer.rotateLeft(var1 * 876628649, 17) ^ -995494360;
        int var2 = var1 ^ 1422437746;
        if ((var2 ^ var1) != 1422437746) {
            int var10000 = (-1517301304 ^ var1) + -903689718;
        }

        return var0.id_1202();
    }

    private static Cls_743 id_1213(Cls_575 var0) {
        int var1 = 856356047;
        var1 = Integer.rotateLeft(var1 * 321531449, 23) ^ -1904978235;
        int var2 = var1 ^ 344896463;
        if ((var2 ^ var1) != 344896463) {
            int var10000 = (662980352 ^ var1) + -615019837;
        }

        return var0.id_0343();
    }

    private static void id_1214(Cls_575 var0, Cls_743 var1) {
        int var2 = -2069023242;
        var2 = Integer.rotateLeft(var2 * -728031331, 23) ^ -1011183967;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1740343785;
        if ((var3 ^ var2) != -1740343785) {
            int var10000 = (485049313 ^ var2) - -211028015;
        }

        var0.id_1215(var1);
    }

    private static List id_1216(Cls_059 var0) {
        int var1 = 330130203;
        var1 = Integer.rotateLeft(var1 * -1370019771, 15) ^ -912413444;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ 107478482;
        if ((var2 ^ var1) != 107478482) {
            int var10000 = (365600457 ^ var1) - -588339151;
        }

        return var0.Cls_276();
    }

    private static String[] ghbl919sz(String var0) {
        return var0.split("\u0007\u000f", -1);
    }

    private static List id_0227(Cls_059 var0) {
        int var1 = 1595530815;
        var1 = Integer.rotateLeft(var1 * 1888683157, 15) ^ 1077599843;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -257440794;
        if ((var2 ^ var1) != -257440794) {
            int var10000 = (-1346495015 ^ var1) + -598735860;
        }

        return var0.Cls_276();
    }

    private static Cls_743 id_1217(Cls_575 var0) {
        int var1 = 794229216;
        var1 = Integer.rotateLeft(var1 * -1603364571, 23) ^ -275768048;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 439714834;
        if ((var2 ^ var1) != 439714834) {
            int var10000 = (895712754 ^ var1) - -530175543;
        }

        return var0.id_0343();
    }

    private static String[] Cls_371(String var0) {
        int var5 = -1539390932;
        var5 = Integer.rotateLeft(var5 * -233070741, 16) ^ -1844303543;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -901142161;
        if ((var6 ^ var5) != -901142161) {
            int var10000 = (1853320003 ^ var5) - 762709688;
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

    @Override
    public void id_1218(JsonObject var1) {
        int var2 = Cls_634.id_1206(1162303386);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 24);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 6);
        int var3 = var2 ^ 999202493;
        if ((var3 ^ var2) != 999202493) {
            int var10000 = Integer.rotateRight(2127153447 ^ var2, 18) - 1590491892;
        }
    }

    private static String id_1207(Cls_059 var0) {
        int var1 = Cls_634.id_1206(-1472065001);
        int var2 = var1 ^ 339907044;
        if ((var2 ^ var1) != 339907044) {
            int var10000 = (Integer.rotateRight(-1140816909 ^ var1, 10) + -932341336) * -1140816909;
        }

        return var0.id_1219();
    }

    @Override
    public void id_1209(Cls_641 var1) {
        try {
            int var3 = -608935538;
            var3 = Integer.rotateLeft(var3 * -1169873197, 21) ^ 87938029;
            int var4 = var3 ^ -5322695;
            if ((var4 ^ var3) != -5322695) {
                int var10000 = (605727159 ^ var3) + 43658405;
            }

            if ((143 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (var1 != null) {
            int var2 = id_1216(this).indexOf(var1);
            if (var2 >= 0 && var2 < id_1220(this.id_0763).size()) {
                id_1214(this.id_0763, (Cls_743)id_1212(this.id_0763).get(var2));
            }

            super.id_1209(var1);
        }
    }

    private static List id_1220(Cls_575 var0) {
        int var1 = Cls_634.id_1206(1090255241);
        int var2 = var1 ^ -1666950147;
        if ((var2 ^ var1) != -1666950147) {
            int var10000 = (Integer.rotateLeft(-597712268 ^ var1, 14) - -1275966649) * -597712267;
        }

        return var0.id_1202();
    }

    @Override
    public void id_1221(String var1) {
        int var4 = -160763373;
        var4 = Integer.rotateLeft(var4 * -600949365, 26) ^ -1520001288;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ -1137877461;
        if ((var5 ^ var4) != -1137877461) {
            int var10000 = (1246211128 ^ var4) - 1504222491;
        }

        for (Cls_743 var3 : this.id_0763.id_1202()) {
            if (var3.getName().equalsIgnoreCase(var1)) {
                id_1222(this.id_0763, var3);
                break;
            }
        }

        this.id_1204();
    }

    private static String id_1223(Cls_743 var0) {
        int var1 = 2035213160;
        var1 = Integer.rotateLeft(var1 * 465741091, 5) ^ 1645226860;
        int var2 = var1 ^ 1510585039;
        if ((var2 ^ var1) != 1510585039) {
            int var10000 = (591876519 ^ var1) - 880700785;
        }

        return var0.getName();
    }

    private static void id_1222(Cls_575 var0, Cls_743 var1) {
        int var2 = Cls_634.id_1206(-1209689270);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 22);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 13);
        int var3 = var2 ^ -195465294;
        if ((var3 ^ var2) != -195465294) {
            int var10000 = (Integer.rotateLeft(1136456952 ^ var2, 11) + 943671619) * 1136456953;
        }

        var0.id_1215(var1);
    }

    @Override
    public String id_1219() {
        int var1 = -1875820380;
        var1 = Integer.rotateLeft(var1 * -93655763, 24) ^ 1531787184;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ 2120247660;
        if ((var2 ^ var1) != 2120247660) {
            int var10000 = (-296670776 ^ var1) - 1172837604;
        }

        return id_1213(this.id_0763) == null ? "" : id_1223(id_1217(this.id_0763));
    }
}
