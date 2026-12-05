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
import net.minecraft.class_3532;

public class Cls_366 extends Cls_241 {
    protected float id_5068;
    protected float id_6398;
    protected float id_6399;
    protected float id_6400;
    private Cls_726 OutlinesModule = Cls_366::id_6401;
    private static final int xs0djeks9v665 = -285250508;
    private static final int y6o1ab7bsy = -288223043;

    public Cls_366(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_366(Cls_570 var1, String var2, String var3) {
        super(var1, var2);
    }

    public Cls_366(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_366(Cls_570 var1, String var2, String var3, BooleanSupplier var4) {
        super(var1, var2, var4);
    }



    private static CallSite bx42bev7lsh1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ xs0djeks9v665 ^ var1.hashCode() ^ var5 + y6o1ab7bsy ^ var8 * 1282883731 ^ xs0djeks9v665, 22)
                        ^ y6o1ab7bsy
                );
            }

            String[] var9 = jfafntda(new String(var7));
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

    public float Cls_204() {
        return this.id_6399;
    }

    private static String[] jfafntda(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    public Cls_366 id_6402(Cls_726 var1) {
        this.OutlinesModule = var1;
        return this;
    }

    @Override
    public void id_0470(JsonElement var1) {
        if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber()) {
            this.id_2628(var1.getAsFloat());
        }
    }

    public void id_6403(float var1) {
        this.id_2628(var1);
    }

    public void id_2628(float var1) {
        this.id_6400 = class_3532.method_15363((float)(Math.round(var1 * (1.0 / this.id_6399)) / (1.0 / this.id_6399)), this.id_5068, this.id_6398);
    }

    public Cls_366 id_0154(float var1) {
        this.id_5068 = var1;
        return this;
    }

    public String id_2948() {
        return this.OutlinesModule.apply(this.id_0175()).contains(" ") ? " " + Cls_681.id_1398(this.OutlinesModule.apply(this.id_0175()).replace(" ", "")) : Cls_681.id_1398(this.OutlinesModule.apply(this.id_0175()));
    }

    public Cls_366 id_0155(float var1) {
        this.id_6398 = var1;
        return this;
    }

    public Cls_366 id_4266(String var1) {
        this.OutlinesModule = v -> id_6404(var1, (Float)v);
        return this;
    }

    public Cls_366 id_0156(float var1) {
        this.id_6399 = var1;
        return this;
    }

    private static String id_6401(float var0) {
        return "";
    }

    public float id_2624() {
        return this.id_5068;
    }

    public float id_2625() {
        return this.id_6398;
    }

    public float id_0175() {
        return this.id_6400;
    }

    private static String id_6404(String var0, float var1) {
        return var0;
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive(this.id_6400);
    }

    public Cls_366 id_0157(float var1) {
        this.id_2628(var1);
        return this;
    }

    public float id_1840() {
        return this.id_6400;
    }
}
