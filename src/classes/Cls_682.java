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

public class Cls_682 extends Cls_241 {
    private String id_10264;
    private static final int poldjm6t1h6f = 1590457530;
    private static final int dg0jfve = 1741808354;

    public Cls_682(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_682(Cls_570 var1, String var2, String var3) {
        super(var1, var2);
    }

    public Cls_682(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_682(Cls_570 var1, String var2, String var3, BooleanSupplier var4) {
        super(var1, var2, var4);
    }



    public String id_1111() {
        return this.id_10264;
    }

    @Override
    public void id_0470(JsonElement var1) {
        this.id_1085(var1.getAsString());
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive(this.id_10264);
    }

    public void id_7601(String var1) {
        this.id_10264 = var1;
    }

    private static String[] khcy3n81zjsa9s(String var0) {
        return var0.split("\u0004\u000e", -1);
    }

    private static CallSite wpb1igbkqh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ poldjm6t1h6f ^ var1.hashCode()) + var5 + dg0jfve + var8 ^ poldjm6t1h6f, 19) + dg0jfve
                );
            }

            String[] var9 = khcy3n81zjsa9s(new String(var7));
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

    public Cls_682 id_1085(String var1) {
        this.id_10264 = var1;
        return this;
    }
}
