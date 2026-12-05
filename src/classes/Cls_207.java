package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Supplier;

public class Cls_207 extends Cls_211 {
    private Cls_259 id_4141;
    private final Cls_652 Cls_716;
    private static final int wx1tm10jqv = -1898211829;
    private static final int bqwtu3i = 313031978;

    public Cls_207(String var1, Cls_259 var2, Supplier var3) {
        this(var1, var2, var3, () -> var2);
    }

    public Cls_207(String var1, Cls_652 var2) {
        this(var1, var2.getDefaultColor(), var2);
    }

    public Cls_207(String var1, Cls_259 var2) {
        this(var1, var2, (Cls_652)(() -> var2));
    }

    public Cls_207(String var1, Cls_259 var2, Cls_652 var3) {
        super(var1);
        if (var2 == null) {
            throw new RuntimeException(var1 + " color is null");
        }

        this.id_4141 = var2;
        this.id_2339(var2);
        this.Cls_716 = var3;
    }

    public Cls_207(String var1, Cls_259 var2, Supplier var3, Cls_652 var4) {
        this(var1, var2, var4);
        this.id_2242(var3);
    }



    public void id_4143() {
        this.id_4141 = this.Cls_716.getDefaultColor();
    }

    public void id_4144(int var1) {
        this.id_4141 = new Cls_259(var1);
    }

    @Override
    public void id_1210(JsonObject var1) {
        var1.addProperty(String.valueOf(this.id_2748), this.id_4145());
    }

    public void id_2339(Cls_259 var1) {
        this.id_4141 = var1;
    }

    private static CallSite ns4c8qv8p7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ wx1tm10jqv ^ var1.hashCode()) + var5 + bqwtu3i + var8 ^ wx1tm10jqv, 19) + bqwtu3i);
            }

            String[] var9 = aqz63wmi(new String(var7));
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

    private static Cls_259 id_4142(Cls_259 var0) {
        return var0;
    }

    public Cls_259 id_4146(float var1) {
        return this.id_4141.id_0724(var1);
    }

    private static String[] aqz63wmi(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public void id_1218(JsonObject var1) {
        this.id_4144(var1.get(String.valueOf(this.id_2748)).getAsInt());
    }

    private static Cls_259 Cls_110(Cls_259 var0) {
        return var0;
    }

    public void id_0558() {
    }

    public int id_4145() {
        return this.id_4141.id_2231();
    }

    public Cls_259 id_4147() {
        return this.id_4141;
    }
}
