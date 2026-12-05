package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.BooleanSupplier;

public abstract class Cls_241 implements Cls_113 {
    private final String id_4935;
    private final BooleanSupplier id_3219;
    private static final int qh6zcg82idiax = -1950880501;
    private static final int j3toix66zsasm = -723404301;

    @Override
    public String getName() {
        return this.id_4935;
    }

    public Cls_241(Cls_570 var1, String var2, BooleanSupplier var3) {
        this.id_4935 = var2;
        this.id_3219 = var3;
        this.id_2294(var1);
    }

    public Cls_241(Cls_570 var1, String var2) {
        this(var1, var2, Cls_241::FastBreakModule);
    }



    private static CallSite hsaqaieev(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ qh6zcg82idiax ^ var1.hashCode() ^ var5 + j3toix66zsasm + var8 * 648949505) + qh6zcg82idiax)
                        ^ j3toix66zsasm
                );
            }

            String[] var9 = hs2etyzwgaaru(new String(var7));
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

    private static boolean FastBreakModule() {
        return false;
    }

    @Override
    public BooleanSupplier id_2292() {
        return this.id_3219;
    }

    @Override
    public String id_2293() {
        return this.getName() + ".description";
    }

    @Override
    public void id_2294(Cls_570 var1) {
        var1.id_1382().add(this);
    }

    private static String[] hs2etyzwgaaru(String var0) {
        return var0.split("\u0004\u0016", -1);
    }
}
