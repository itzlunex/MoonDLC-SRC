package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Supplier;

public class Cls_651 extends Cls_211 {
    private final Cls_682 id_4028;
    private static final int tcosoix48ps8 = 938864211;
    private static final int oilan5p = -1228562113;

    public Cls_651(Cls_682 var1, Supplier var2) {
        super(var1.getName());
        this.id_4028 = var1;
        this.id_2242(var2);
    }



    public void id_9890(char var1) {
        this.id_9891(this.id_6665() + var1);
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    public void id_9891(String var1) {
        this.id_4028.id_7601(var1 == null ? "" : var1);
    }

    public void id_4409() {
        String var1 = this.id_6665();
        if (!var1.isEmpty()) {
            this.id_9891(var1.substring(0, var1.length() - 1));
        }
    }

    public String id_6665() {
        return this.id_4028.id_1111() == null ? "" : this.id_4028.id_1111();
    }

    private static String[] atlftgj1e2w384(String var0) {
        return var0.split("\u0007\u0017", -1);
    }

    private static CallSite fkuna9cs9u07m0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ tcosoix48ps8 ^ var1.hashCode() ^ var5 + oilan5p + var8 * -819696581) + tcosoix48ps8) ^ oilan5p
                );
            }

            String[] var9 = atlftgj1e2w384(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
