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

public class Cls_214 extends Cls_241 implements Cls_527 {
    private boolean id_4414;
    private static final int tstdhoixx0 = -1914325909;
    private static final int lpx4f6v12bhj = -518136397;

    public Cls_214(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_214(Cls_570 var1, String var2, String var3) {
        super(var1, var2);
    }

    public Cls_214(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_214(Cls_570 var1, String var2, String var3, BooleanSupplier var4) {
        super(var1, var2, var4);
    }



    @Override
    public void nt() {
    }

    @Override
    public void nc() {
    }

    @Override
    public void id_0470(JsonElement var1) {
        this.id_4415(var1.getAsBoolean());
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive(this.id_4414);
    }

    @Override
    public void id_3000() {
        this.id_4414 = !this.id_4414;
    }

    public Cls_214 id_4416() {
        this.id_4414 = true;
        return this;
    }

    public Cls_214 id_0305(boolean var1) {
        this.id_4414 = var1;
        return this;
    }

    private static String[] i83ztqb5hp(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void ESPModule(boolean var1) {
        this.id_4415(var1);
    }

    private static CallSite ecus1uo0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ tstdhoixx0 ^ var1.hashCode() ^ var5 + lpx4f6v12bhj + var8 * -782833427) + tstdhoixx0) ^ lpx4f6v12bhj
                );
            }

            String[] var9 = i83ztqb5hp(new String(var7));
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

    public boolean id_0195() {
        return this.id_4414;
    }

    public void id_4415(boolean var1) {
        this.id_4414 = var1;
    }

    public boolean id_0179() {
        return this.id_4414;
    }
}
