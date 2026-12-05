package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_482 extends Cls_211 {
    private Runnable id_6006;
    private static final int aqx300fyf = -2042712435;
    private static final int kzp5vrliwq = -1961483491;

    public Cls_482(String var1, Runnable var2) {
        super(var1);
        this.id_6006 = var2;
    }



    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    public Runnable id_8290() {
        return this.id_6006;
    }

    private static String[] iapsdgv52(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_8291(Runnable var1) {
        this.id_6006 = var1;
    }

    public void id_4106() {
        this.id_6006.run();
    }

    private static CallSite hronlk1cqrr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ aqx300fyf ^ var1.hashCode() ^ var5 + kzp5vrliwq ^ var8 * 1703429965 ^ aqx300fyf, 17) ^ kzp5vrliwq
                );
            }

            String[] var9 = iapsdgv52(new String(var7));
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
}
