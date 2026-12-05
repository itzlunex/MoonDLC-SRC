package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.BooleanSupplier;

public class Cls_742 extends Cls_241 {
    private Runnable id_6173 = System.out::println;
    private static final int ey87tx3myag = -2131140455;
    private static final int ecvc6xwq9eid = -455518252;

    public Cls_742(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_742(Cls_570 var1, String var2, String var3) {
        super(var1, var2);
    }

    public Cls_742(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_742(Cls_570 var1, String var2, String var3, BooleanSupplier var4) {
        super(var1, var2, var4);
    }



    @Override
    public void id_0470(JsonElement var1) {
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive("button");
    }

    public void id_8095(Runnable var1) {
        this.id_6173 = var1;
    }

    private static String[] tto3s57tzcra(String var0) {
        return var0.split("\u0002\u0015", -1);
    }

    public Runnable id_7624() {
        return this.id_6173;
    }

    private static CallSite cwqye1feaq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ey87tx3myag ^ var1.hashCode()) + var5 + ecvc6xwq9eid + var8 ^ ey87tx3myag, 7) + ecvc6xwq9eid
                );
            }

            String[] var9 = tto3s57tzcra(new String(var7));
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

    public Cls_742 id_10185(Runnable var1) {
        this.id_6173 = var1;
        return this;
    }
}
