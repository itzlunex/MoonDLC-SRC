package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Supplier;

public class Cls_519 extends Cls_211 {
    private String id_8522;
    private int id_8523;
    private static final int a4hz2q8uho = -1088246453;
    private static final int pvbea4b = 1497577541;

    public Cls_519(String var1, int var2) {
        super(var1);
        this.id_8523 = var2;
        this.id_8522 = Cls_322.getKeyName(var2);
    }

    public Cls_519(String var1, int var2, Supplier var3) {
        super(var1);
        this.id_2242(var3);
        this.id_8523 = var2;
        this.id_8522 = Cls_322.getKeyName(var2);
    }

    public Cls_519(String var1, Supplier var2) {
        super(var1);
        this.id_2242(var2);
        this.id_8523 = -1;
        this.id_8522 = Cls_322.getKeyName(this.id_8523);
    }

    public Cls_519(String var1) {
        super(var1);
        this.id_8523 = -1;
        this.id_8522 = "";
    }



    private static CallSite nye9izs4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ a4hz2q8uho ^ var1.hashCode() ^ var5 + pvbea4b ^ var8 * -21630411 ^ a4hz2q8uho, 20) ^ pvbea4b
                );
            }

            String[] var9 = nafc8wz6r8s2(new String(var7));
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

    public String id_6886() {
        return this.id_8522;
    }

    @Override
    public void id_1210(JsonObject var1) {
        var1.addProperty(String.valueOf(this.id_2748), this.id_6958());
    }

    @Override
    public void id_1218(JsonObject var1) {
        this.id_8524(var1.get(String.valueOf(this.id_2748)).getAsInt());
    }

    public void id_8524(int var1) {
        this.id_8523 = var1;
        this.id_8522 = Cls_322.getKeyName(var1);
    }

    public int id_6958() {
        return this.id_8523;
    }

    private static String[] nafc8wz6r8s2(String var0) {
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
