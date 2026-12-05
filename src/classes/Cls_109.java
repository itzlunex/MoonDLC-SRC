package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Supplier;

public class Cls_109 extends Cls_211 {
    private final Cls_528 Cls_504;
    private static final int p3ewa12d = 577980658;
    private static final int e4chctspfly = -1404082026;

    public Cls_109(Cls_528 var1, Supplier var2) {
        super(var1.getName());
        this.Cls_504 = var1;
        this.id_2242(var2);
    }



    public float id_2243() {
        return this.Cls_504.id_2244();
    }

    public float id_2245() {
        return this.Cls_504.id_2246();
    }

    public float id_2247() {
        return this.Cls_504.id_2248();
    }

    public float id_2249() {
        return this.Cls_504.id_2250();
    }

    public void id_2251(float var1) {
        this.Cls_504.id_2252(var1);
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    public float id_2253() {
        return this.Cls_504.id_2254();
    }

    public void id_2255(float var1) {
        this.Cls_504.id_2256(var1);
    }

    private static CallSite bo8clwo1til9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ p3ewa12d ^ var1.hashCode() ^ var5 + e4chctspfly ^ var8 * 441213951 ^ p3ewa12d, 4) ^ e4chctspfly
                );
            }

            String[] var9 = w5vqcfdgnbk4(new String(var7));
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

    private static String[] w5vqcfdgnbk4(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
