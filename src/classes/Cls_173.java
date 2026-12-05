package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class Cls_173 {
    private final class_243 id_2264;
    private final class_238 id_3294;
    private static final int vdpi7gmdgvh0p = -1780998602;
    private static final int zonk2d69k = 1932840708;

    public Cls_173(class_243 point, class_238 box) {
        this.id_2264 = point;
        this.id_3294 = box;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = 774345860;
        var2 = Integer.rotateLeft(var2 * -1551137019, 7) ^ -374585507;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 27);
        int var3 = var2 ^ -1488428849;
        if ((var3 ^ var2) != -1488428849) {
            int var10000 = (-1989151669 ^ var2) - 444988160;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_173 that)) return false;
        return java.util.Objects.equals(this.id_2264, that.id_2264) && java.util.Objects.equals(this.id_3294, that.id_3294);
    }

    @Override
    public final String toString() {
        int var1 = -1632925794;
        var1 = Integer.rotateLeft(var1 * -2023320391, 28) ^ -1934597264;
        int var2 = var1 ^ -1456460396;
        if ((var2 ^ var1) != -1456460396) {
            int var10000 = (932948490 ^ var1) - 1096072876;
        }

        return "Cls_173[" + "id_2264=" + this.id_2264 + ", " + "id_3294=" + this.id_3294 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 487468725;
        var1 = Integer.rotateLeft(var1 * -968197445, 26) ^ 28334350;
        int var2 = var1 ^ -1993905610;
        if ((var2 ^ var1) != -1993905610) {
            int var10000 = (-1809234813 ^ var1) - 455795461;
        }

        return java.util.Objects.hash(this.id_2264, this.id_3294);
    }

    public class_238 box() {
        int var1 = 1052417937;
        var1 = Integer.rotateLeft(var1 * -2012133639, 3) ^ 1506322460;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1796119633;
        if ((var2 ^ var1) != -1796119633) {
            int var10000 = (-1437860802 ^ var1) + -1195103528;
        }

        return this.id_3294;
    }

    public class_243 point() {
        int var1 = id_3295.id_3296(-843544820);
        int var2 = var1 ^ -1693682429;
        if ((var2 ^ var1) != -1693682429) {
            int var10000 = Integer.rotateRight(1454699023 ^ var1, 13) - -2075726068;
        }

        return this.id_2264;
    }

    private static String[] e5ko4hafmwui9(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite ni4654lo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ vdpi7gmdgvh0p ^ var1.hashCode() ^ var5 + zonk2d69k + var8 * -1342274925) + vdpi7gmdgvh0p) ^ zonk2d69k
                );
            }

            String[] var9 = e5ko4hafmwui9(new String(var7));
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
