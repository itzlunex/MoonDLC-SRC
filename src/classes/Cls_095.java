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

public class Cls_095 extends Cls_241 {
    private int id_1932 = -1;
    private static final int gou3kep = -1133433552;
    private static final int vs1vcklr88d08 = 962522733;

    public Cls_095(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_095(Cls_570 var1, String var2) {
        super(var1, var2);
    }



    @Override
    public void id_0470(JsonElement var1) {
        if (var1 != null && var1.isJsonPrimitive()) {
            this.id_0887(-1);
            int var2 = var1.getAsInt();
            if (var2 != -1) {
                this.id_0887(var2);
            }
        }
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive(this.id_1932);
    }

    public int id_1933() {
        return this.id_1932;
    }

    public int id_1934() {
        return this.id_1932;
    }

    public boolean id_1935(int var1) {
        return this.id_1932 == var1 && this.id_1936();
    }

    private static String[] vfmabyy2(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_095 id_1937(int var1) {
        this.id_1932 = var1;
        return this;
    }

    public void id_1938(int var1) {
        this.id_1932 = var1;
    }

    public void id_0887(int var1) {
        this.id_1932 = var1;
    }

    private static CallSite najn414kxvu8(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ gou3kep ^ var1.hashCode() ^ var5 + vs1vcklr88d08 ^ var8 * 1110849151 ^ gou3kep, 26) ^ vs1vcklr88d08
                );
            }

            String[] var9 = vfmabyy2(new String(var7));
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
