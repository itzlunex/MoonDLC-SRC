package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.BooleanSupplier;
import net.minecraft.class_3532;

public class Cls_528 extends Cls_241 {
    private float id_8569;
    private float id_0692;
    private float id_2604;
    private float id_4638;
    private float id_1850;
    private static final int u1n0jglo = -260011890;
    private static final int ky8yf97m73a = 813490340;

    public Cls_528(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_528(Cls_570 var1, String var2) {
        super(var1, var2);
    }



    @Override
    public void id_0470(JsonElement var1) {
        if (var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            if (var2.has("first")) {
                this.id_2252(var2.get("first").getAsFloat());
            }

            if (var2.has("second")) {
                this.id_2256(var2.get("second").getAsFloat());
            }
        }
    }

    @Override
    public JsonElement Cls_455() {
        JsonObject var1 = new JsonObject();
        var1.addProperty("first", this.id_8569);
        var1.addProperty("second", this.id_0692);
        return var1;
    }

    public float id_2250() {
        return this.id_0692;
    }

    public void id_2252(float var1) {
        this.id_8569 = (float)class_3532.method_15350(Math.round(var1 * (1.0 / this.id_1850)) / (1.0 / this.id_1850), this.id_2604, this.id_4638);
    }

    public Cls_528 id_1019(float var1) {
        this.id_2604 = var1;
        return this;
    }

    public float id_3350() {
        return this.id_8569;
    }

    public Cls_528 id_4258(float var1) {
        this.id_4638 = var1;
        return this;
    }

    public void id_2256(float var1) {
        this.id_0692 = (float)class_3532.method_15350(Math.round(var1 * (1.0 / this.id_1850)) / (1.0 / this.id_1850), this.id_2604, this.id_4638);
    }

    public Cls_528 id_4261(float var1) {
        this.id_0692 = var1;
        return this;
    }

    public float id_2246() {
        return this.id_8569;
    }

    public float id_2248() {
        return this.id_2604;
    }

    public void id_8570(float var1) {
        this.id_1850 = var1;
    }

    public Cls_528 id_4259(float var1) {
        this.id_1850 = var1;
        return this;
    }

    public float id_7619() {
        return this.id_0692;
    }

    public void id_7586(float var1) {
        this.id_4638 = var1;
    }

    public float id_2254() {
        return this.id_4638;
    }

    public void id_7622(float var1) {
        this.id_2256(var1);
    }

    public Cls_528 id_4260(float var1) {
        this.id_8569 = var1;
        return this;
    }

    public void id_5504(float var1) {
        this.id_2252(var1);
    }

    public float id_2244() {
        return this.id_1850;
    }

    public void id_8273(float var1) {
        this.id_2604 = var1;
    }

    private static String[] se6sbwl0944(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite cxdd25juabx(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ u1n0jglo ^ var1.hashCode() ^ var5 + ky8yf97m73a + var8 * -1055653225) + u1n0jglo) ^ ky8yf97m73a
                );
            }

            String[] var9 = se6sbwl0944(new String(var7));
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
}
