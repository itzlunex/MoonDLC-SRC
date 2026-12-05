package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.UUID;
import net.minecraft.class_243;

public final class Cls_051 {
    public final UUID id_1078;
    public final String Cls_832;
    public final class_243 id_1079;
    public final float NoInteractModule;
    public final float id_1080;
    public final boolean id_1081;
    public final long id_1082;
    private static final int kouxtlzhgnw = 1814859880;
    private static final int i1zdjx82 = 964082327;

    public Cls_051(UUID uuid, String name, class_243 position, float width, float height, boolean friend, long logoutTime) {
        this.id_1078 = uuid;
        this.Cls_832 = name;
        this.id_1079 = position;
        this.NoInteractModule = width;
        this.id_1080 = height;
        this.id_1081 = friend;
        this.id_1082 = logoutTime;
    }



    public String name() {
        int var1 = -1570467724;
        var1 = Integer.rotateLeft(var1 * 1200697579, 26) ^ 1486460123;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ -785071715;
        if ((var2 ^ var1) != -785071715) {
            int var10000 = (1934643689 ^ var1) + -1528379805;
        }

        return this.Cls_832;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = -320057247;
        var2 = Integer.rotateLeft(var2 * -35856871, 18) ^ 1250906466;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -2094943048;
        if ((var3 ^ var2) != -2094943048) {
            int var10000 = (1875764441 ^ var2) + -2112190181;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_051 that)) return false;
        return java.util.Objects.equals(this.id_1078, that.id_1078) && java.util.Objects.equals(this.Cls_832, that.Cls_832) && java.util.Objects.equals(this.id_1079, that.id_1079) && java.util.Objects.equals(this.NoInteractModule, that.NoInteractModule) && java.util.Objects.equals(this.id_1080, that.id_1080) && java.util.Objects.equals(this.id_1081, that.id_1081) && java.util.Objects.equals(this.id_1082, that.id_1082);
    }

    @Override
    public final String toString() {
        int var1 = 1233143146;
        var1 = Integer.rotateLeft(var1 * 1430892355, 23) ^ -541398417;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 479706078;
        if ((var2 ^ var1) != 479706078) {
            int var10000 = (1427635892 ^ var1) - -1801548674;
        }

        return "Cls_051[" + "id_1078=" + this.id_1078 + ", " + "Cls_832=" + this.Cls_832 + ", " + "id_1079=" + this.id_1079 + ", " + "NoInteractModule=" + this.NoInteractModule + ", " + "id_1080=" + this.id_1080 + ", " + "id_1081=" + this.id_1081 + ", " + "id_1082=" + this.id_1082 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = id_1083.id_1084(-1744864497);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 691543899;
        if ((var2 ^ var1) != 691543899) {
            int var10000 = (Integer.rotateLeft(-1094228908 ^ var1, 10) - 511886695) * -1094228907;
        }

        return java.util.Objects.hash(this.id_1078, this.Cls_832, this.id_1079, this.NoInteractModule, this.id_1080, this.id_1081, this.id_1082);
    }

    public class_243 position() {
        int var1 = id_1083.id_1084(1787311766);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ 295534328;
        if ((var2 ^ var1) != 295534328) {
            int var10000 = Integer.rotateRight(2064992366 ^ var1, 18) - -336501619;
        }

        return this.id_1079;
    }

    public float width() {
        int var1 = 1706964324;
        var1 = Integer.rotateLeft(var1 * -1295715159, 9) ^ -1664347984;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -1344628643;
        if ((var2 ^ var1) != -1344628643) {
            int var10000 = (-899371719 ^ var1) - -1383904755;
        }

        return this.NoInteractModule;
    }

    public UUID uuid() {
        int var1 = id_1083.id_1084(507804845);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1190144977;
        if ((var2 ^ var1) != 1190144977) {
            int var10000 = (Integer.rotateLeft(1488213884 ^ var1, 14) - -1036765377) * 1488213885;
        }

        return this.id_1078;
    }

    public float height() {
        int var1 = -115922156;
        var1 = Integer.rotateLeft(var1 * -265206627, 23) ^ -1775493;
        int var2 = var1 ^ -1000765409;
        if ((var2 ^ var1) != -1000765409) {
            int var10000 = (1028563723 ^ var1) + 985572645;
        }

        return this.id_1080;
    }

    public boolean friend() {
        int var1 = -1850427056;
        var1 = Integer.rotateLeft(var1 * 603936007, 28) ^ -1193181654;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 310027353;
        if ((var2 ^ var1) != 310027353) {
            int var10000 = (-2083644151 ^ var1) - -1921973248;
        }

        return this.id_1081;
    }

    private static CallSite w4uyw0smvqo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ kouxtlzhgnw ^ var1.hashCode() ^ var5 + i1zdjx82 + var8 * 145412505) + kouxtlzhgnw) ^ i1zdjx82
                );
            }

            String[] var9 = r39o1pphb3(new String(var7));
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

    public long logoutTime() {
        int var1 = -1810227719;
        var1 = Integer.rotateLeft(var1 * 1220395285, 4) ^ 1344078442;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ -1488001339;
        if ((var2 ^ var1) != -1488001339) {
            int var10000 = (861207356 ^ var1) - 1380526396;
        }

        return this.id_1082;
    }

    private static String[] r39o1pphb3(String var0) {
        return var0.split("\b\u001d", -1);
    }
}
