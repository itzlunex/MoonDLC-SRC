package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Supplier;

public abstract class Cls_211 {
    protected final String id_2748;
    private final Cls_323 id_4399 = new Cls_323(250L, Cls_086.id_1740);
    protected Supplier id_3385;
    private static final int hbxz8q6vkt = -2136121722;
    private static final int vtgoxqpno4p = 917206852;

    public String getName() {
        return this.id_2748;
    }

    public Cls_211(String var1) {
        this.id_2748 = var1;
        this.id_2242(Cls_211::id_4400);
    }



    public Cls_323 id_4401() {
        return this.id_4399;
    }

    private static CallSite olox1d15nc59x(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ hbxz8q6vkt ^ var1.hashCode()) + var5 + vtgoxqpno4p + var8 ^ hbxz8q6vkt, 12) + vtgoxqpno4p
                );
            }

            String[] var9 = ml216xcn5a(new String(var7));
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

    public abstract void id_1210(JsonObject var1);

    private static String[] ml216xcn5a(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public abstract void id_1218(JsonObject var1);

    public boolean Cls_008() {
        return (Boolean)this.id_3385.get();
    }

    public Supplier id_4402() {
        return this.id_3385;
    }

    private static Boolean id_4400() {
        return true;
    }

    public void id_2242(Supplier var1) {
        this.id_3385 = var1;
    }
}
