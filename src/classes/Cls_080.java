package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_080 {
    protected final Cls_349 id_1601;
    protected final Cls_349 id_1602;
    protected final Cls_349 id_1603;
    protected final Cls_349 id_1604;
    private static final int vlrd8kb5nf = -349715446;
    private static final int sdlc45wpepn2 = -308055547;

    protected Cls_080(Cls_349 var1, Cls_349 var2, Cls_349 var3, Cls_349 var4) {
        this.id_1601 = var1;
        this.id_1602 = var2;
        this.id_1603 = var3;
        this.id_1604 = var4;
    }



    public Cls_349 id_1605() {
        int var1 = -626654110;
        var1 = Integer.rotateLeft(var1 * -255415729, 10) ^ 22273541;
        int var2 = var1 ^ -1698821465;
        if ((var2 ^ var1) != -1698821465) {
            int var10000 = (1075318469 ^ var1) - -1515149915;
        }

        return this.id_1601;
    }

    public Cls_349 id_1606() {
        int var1 = Cls_134.id_1607(2134572666);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -88354534;
        if ((var2 ^ var1) != -88354534) {
            int var10000 = Integer.rotateLeft(-2055131296 ^ var1, 3) + 788683739;
        }

        return this.id_1604;
    }

    public Cls_080 id_1608() {
        int var1 = 1820585725;
        var1 = Integer.rotateLeft(var1 * -1616561349, 25) ^ 478749521;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ 2000605898;
        if ((var2 ^ var1) != 2000605898) {
            int var10000 = (465386551 ^ var1) + -998502939;
        }

        return this;
    }

    public static Cls_080 id_1609(Cls_349 var0, Cls_349 var1, Cls_349 var2, Cls_349 var3) {
        int var4 = 271673251;
        var4 = Integer.rotateLeft(var4 * -295177929, 16) ^ 413660231;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ -1391704908;
        if ((var5 ^ var4) != -1391704908) {
            int var10000 = (-1120066793 ^ var4) - -1805671934;
        }

        return new Cls_080(var0, var1, var2, var3);
    }

    public Cls_349 id_1610() {
        int var1 = Cls_134.id_1607(427108249);
        int var2 = var1 ^ -2129728329;
        if ((var2 ^ var1) != -2129728329) {
            int var10000 = Integer.rotateRight(-1736717522 ^ var1, 6) - 2069576141;
        }

        return this.id_1603;
    }

    public Cls_349 id_1611() {
        int var1 = -966155114;
        var1 = Integer.rotateLeft(var1 * 1273936871, 24) ^ -457648353;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1285526511;
        if ((var2 ^ var1) != -1285526511) {
            int var10000 = (1963575431 ^ var1) + 835245663;
        }

        return this.id_1602;
    }

    private static CallSite u9vrvk2riy46z(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ vlrd8kb5nf ^ var1.hashCode() ^ var5 + sdlc45wpepn2 ^ var8 * -1205811993 ^ vlrd8kb5nf, 16)
                        ^ sdlc45wpepn2
                );
            }

            String[] var9 = n5s51rrklkrtxz(new String(var7));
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

    private static String[] n5s51rrklkrtxz(String var0) {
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
