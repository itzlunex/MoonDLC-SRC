package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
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
import us.movy.moondlc.Moondlc;

public final class Cls_747 extends Cls_241 {
    public static final int id_10808 = 2;
    public static final int Cls_254 = 32;
    public static final int id_3826 = 5;
    private static float[] id_9468 = new float[0];
    private static float[] id_10809 = new float[0];
    private float[] id_10810;
    private float[] id_10811;
    private static final int z523xwh012l4 = -1598599300;
    private static final int jkqkyeqq = -924827418;

    public Cls_747(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
        this.id_10810 = (float[])id_9468.clone();
        this.id_10811 = (float[])id_10809.clone();
    }



    @Override
    public void id_0470(JsonElement var1) {
        if (var1 != null && var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            this.id_10812(var2, "yaw", id_4756.Cls_281);
            this.id_10812(var2, "pitch", id_4756.id_1862);
        } else {
            Moondlc.id_0872.warn("Ignoring non-object value for pattern setting '{}'", this.getName());
        }
    }

    @Override
    public JsonElement Cls_455() {
        JsonObject var1 = new JsonObject();
        var1.add("yaw", this.id_10813(this.id_10810));
        var1.add("pitch", this.id_10813(this.id_10811));
        return var1;
    }

    private static String[] xypr5pqsh9o(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite u8pubf0bpkbqbx(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ z523xwh012l4 ^ var1.hashCode()) + var5 + jkqkyeqq + var8 ^ z523xwh012l4, 10) + jkqkyeqq
                );
            }

            String[] var9 = xypr5pqsh9o(new String(var7));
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

    public float id_10814(id_4756 var1, int var2) {
        float[] var3 = this.id_10815(var1);
        return var3[this.id_10816(var3, var2)];
    }

    public void id_10817(id_4756 var1, int var2, float var3) {
        if (Float.isFinite(var3)) {
            float[] var4 = this.id_10815(var1);
            var4[this.id_10816(var4, var2)] = class_3532.method_15363(var3, -1.0F, 1.0F);
        }
    }

    private float[] id_10815(id_4756 var1) {
        return var1 == id_4756.Cls_281 ? this.id_10810 : this.id_10811;
    }

    public boolean id_10818(id_4756 var1, float var2, float var3) {
        float[] var4 = this.id_10815(var1);
        if (var4.length < 32 && Float.isFinite(var2) && Float.isFinite(var3)) {
            int var5 = class_3532.method_15340((int)Math.ceil(class_3532.method_15363(var2, 0.0F, 1.0F) * var4.length), 1, var4.length - 1);
            float[] var6 = new float[var4.length + 1];
            System.arraycopy(var4, 0, var6, 0, var5);
            var6[var5] = class_3532.method_15363(var3, -1.0F, 1.0F);
            System.arraycopy(var4, var5, var6, var5 + 1, var4.length - var5);
            this.id_10819(var1, var6);
            return true;
        } else {
            return false;
        }
    }

    private void id_10812(JsonObject var1, String var2, id_4756 var3) {
        if (var1.has(var2) && var1.get(var2).isJsonArray()) {
            try {
                JsonArray var4 = var1.getAsJsonArray(var2);
                if (var4.size() < 2 || var4.size() > 32) {
                    Moondlc.id_0872.warn("Pattern setting '{}' has an invalid '{}' point count: {}", new Object[]{this.getName(), var2, var4.size()});
                    return;
                }

                float[] var5 = new float[var4.size()];

                for (int var6 = 0; var6 < var5.length; var6++) {
                    float var7 = var4.get(var6).getAsFloat();
                    if (!Float.isFinite(var7)) {
                        Moondlc.id_0872.warn("Pattern setting '{}' has a non-finite '{}' point at index {}", new Object[]{this.getName(), var2, var6});
                        return;
                    }

                    var5[var6] = class_3532.method_15363(var7, -1.0F, 1.0F);
                }

                this.id_10819(var3, var5);
            } catch (RuntimeException var8) {
                Moondlc.id_0872.warn("Failed to load '{}' curve for pattern setting '{}'", new Object[]{var2, this.getName(), var8});
            }
        } else {
            Moondlc.id_0872.warn("Pattern setting '{}' has no valid '{}' curve; keeping the current curve", this.getName(), var2);
        }
    }

    public float id_10820(id_4756 var1, float var2) {
        float[] var3 = this.id_10815(var1);
        float var4 = class_3532.method_15363(var2, 0.0F, 1.0F);
        float var5 = var4 * (var3.length - 1);
        int var6 = Math.min((int)var5, var3.length - 2);
        float var7 = var5 - var6;
        return class_3532.method_16439(var7, var3[var6], var3[var6 + 1]);
    }

    private void id_10819(id_4756 var1, float[] var2) {
        if (var1 == id_4756.Cls_281) {
            this.id_10810 = var2;
        } else {
            this.id_10811 = var2;
        }
    }

    public void id_10821(id_4756 var1) {
        float[] var2 = this.id_10815(var1);

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = 0.0F;
        }
    }

    private JsonArray id_10813(float[] var1) {
        JsonArray var2 = new JsonArray(var1.length);

        for (float var6 : var1) {
            var2.add(var6);
        }

        return var2;
    }

    public int id_10822(id_4756 var1) {
        return this.id_10815(var1).length;
    }

    public void Cls_731(id_4756 var1) {
        float[] var2 = var1 == id_4756.Cls_281 ? id_9468 : id_10809;
        this.id_10819(var1, (float[])var2.clone());
    }

    private int id_10816(float[] var1, int var2) {
        if (var2 >= 0 && var2 < var1.length) {
            return var2;
        } else {
            throw new IndexOutOfBoundsException("Pattern point index must be between 0 and " + (var1.length - 1) + ": " + var2);
        }
    }
}
