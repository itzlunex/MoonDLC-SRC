package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_709 extends Cls_329 {
    private final Cls_019 id_10505;
    private static final int id_10506 = -556360526;
    private static final int id_3677 = 702782458;
    private static final int m60lrau = -321317305;
    private static final int gum64duz00qm = 1306517552;

    public Cls_709(Cls_019 var1, Cls_015 var2) {
        super(var1.getName());
        this.id_10505 = var1;
        this.id_2242(var2::visible);

        for (Cls_658 var4 : var1.id_0533()) {
            this.id_3175().add(new Cls_337(var1, var4));
        }

        this.id_10507();
    }



    @Override
    public void id_1210(JsonObject var1) {
        int var2 = 1177833260;
        var2 = Integer.rotateLeft(var2 * 1721647853, 20) ^ 2064886394;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 849249471;
        if ((var3 ^ var2) != 849249471) {
            int var10000 = (1957350291 ^ var2) - -86574264;
        }
    }

    private static CallSite vd56o7u4w(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ m60lrau ^ var1.hashCode()) + var5 + gum64duz00qm + var8 ^ m60lrau, 9) + gum64duz00qm
                );
            }

            String[] var9 = xecuiibngf(new String(var7));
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

    private static void id_10508() {
        int var0 = -628143852;
        var0 = Integer.rotateLeft(var0 * 1194885971, 6) ^ -1262677002;
        int var1 = var0 ^ -821189718;
        if ((var1 ^ var0) != -821189718) {
            int var10000 = (360901310 ^ var0) - -1465633705;
        }

        Cls_834.id_0022();
    }

    public void id_10507() {
        try {
            int var4 = 337308316;
            var4 = Integer.rotateLeft(var4 * 675906781, 25) ^ 1437310067;
            var4 = System.identityHashCode(this) ^ var4;
            int var5 = var4 ^ -775825578;
            if ((var5 ^ var4) != -775825578) {
                int var10000 = (-975487542 ^ var4) - -91217568;
            }

            if ((921 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_10508();
        }

        for (Cls_375 var2 : this.id_3175()) {
            if (var2 instanceof Cls_337 var3) {
                id_10509(var3);
            }
        }
    }

    private static void id_10509(Cls_337 var0) {
        int var1 = -2092540002;
        var1 = Integer.rotateLeft(var1 * 2146921855, 27) ^ -1779199542;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ -226202716;
        if ((var2 ^ var1) != -226202716) {
            int var10000 = (1908552762 ^ var1) - 575894364;
        }

        var0.id_6051();
    }

    private static String[] id_10510(String var0) {
        int var5 = -1789559777;
        var5 = Integer.rotateLeft(var5 * -2090259715, 4) ^ -1384767098;
        int var6 = var5 ^ -288603476;
        if ((var6 ^ var5) != -288603476) {
            int var10000 = (2073640627 ^ var5) + 2102765562;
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

    private static String[] xecuiibngf(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public void id_1218(JsonObject var1) {
        int var2 = -1578096488;
        var2 = Integer.rotateLeft(var2 * -141900211, 14) ^ -1351781194;
        int var3 = var2 ^ 1647588008;
        if ((var3 ^ var2) != 1647588008) {
            int var10000 = (-1010558416 ^ var2) - -1140545686;
        }
    }

    private static CallSite id_9360(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1083079011;
            var15 = Integer.rotateLeft(var15 * -492911629, 26) ^ -1894287408;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 2114758813;
            if ((var16 ^ var15) != 2114758813) {
                int var10000 = (-1048760832 ^ var15) - 2043469751;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_10506 ^ var1.hashCode()) + var5 + id_3677 + var8 ^ id_10506, 17) + id_3677);
            }

            String[] var9 = id_10510(new String(var7));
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
