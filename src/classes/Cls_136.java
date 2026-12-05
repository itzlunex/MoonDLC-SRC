package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Supplier;

public class Cls_136 extends Cls_211 {
    private final String id_2742;
    private float id_1645;
    private final float id_2743;
    private final float id_2744;
    private final float id_2745;
    private Cls_334 Cls_169;
    private static final int m8vk81rcp = 305348179;
    private static final int llqqwseh = -309691294;

    public Cls_136(String var1, float var2, float var3, float var4, float var5, Supplier var6) {
        super(var1);
        this.id_2743 = var3;
        this.id_2744 = var4;
        this.id_1645 = var2;
        this.id_2745 = var5;
        this.id_2242(var6);
        this.id_2742 = "";
    }

    public Cls_136(String var1, float var2, float var3, float var4, float var5) {
        super(var1);
        this.id_2743 = var3;
        this.id_2744 = var4;
        this.id_1645 = var2;
        this.id_2745 = var5;
        this.id_2742 = "";
    }

    public Cls_136(String var1, float var2, float var3, float var4, float var5, String var6) {
        super(var1);
        this.id_2743 = var3;
        this.id_2744 = var4;
        this.id_1645 = var2;
        this.id_2745 = var5;
        this.id_2742 = var6;
    }

    public Cls_136(String var1, float var2, float var3, float var4, float var5, Cls_334 var6) {
        super(var1);
        this.id_2743 = var3;
        this.id_2744 = var4;
        this.id_1645 = var2;
        this.id_2745 = var5;
        this.Cls_169 = var6;
        this.id_2742 = "";
    }



    private static String[] pd01tz4gj4i(String var0) {
        return var0.split("\u0002\u0015", -1);
    }

    public float id_2746() {
        return this.id_2743;
    }

    public float id_2626() {
        return this.id_1645;
    }

    public void id_2627(float var1) {
        float var2 = this.id_1645;
        this.id_1645 = var1;
        if (this.Cls_169 != null) {
            this.Cls_169.id_2747(var2, var1);
        }
    }

    @Override
    public void id_1210(JsonObject var1) {
        var1.addProperty(String.valueOf(this.id_2748), this.id_2626());
    }

    private static CallSite juccvgzm(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ m8vk81rcp ^ var1.hashCode() ^ var5 + llqqwseh ^ var8 * 1139319005 ^ m8vk81rcp, 17) ^ llqqwseh
                );
            }

            String[] var9 = pd01tz4gj4i(new String(var7));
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

    public String id_2749() {
        return this.id_2742;
    }

    public Cls_334 id_2750() {
        return this.Cls_169;
    }

    public float Cls_508() {
        return this.id_2745;
    }

    @Override
    public void id_1218(JsonObject var1) {
        this.id_2627(var1.get(String.valueOf(this.id_2748)).getAsFloat());
    }

    public float id_2751() {
        return this.id_2744;
    }
}
