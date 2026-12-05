package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10149;
import net.minecraft.class_10156;
import net.minecraft.class_284;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5944;
import net.minecraft.class_10151.class_10152;
import net.minecraft.class_4668.class_5942;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public class Cls_603 {
    private static final List<Runnable> id_9380 = new ArrayList<>();
    protected class_5944 id_4357;
    protected class_10156 id_9381;
    private static final int dkf6kp0 = 715417118;
    private static final int fscj87qzh5i2v = -1425364123;

    public Cls_603(class_2960 var1, class_293 var2) {
        this.id_9381 = new class_10156(var1.method_12832().startsWith("core/") ? var1 : var1.method_45138("core/"), var2, class_10149.field_53930);
        id_9380.add(this::id_4975);
    }



    public static void id_9382() {
        id_9380.forEach(Runnable::run);
    }

    public class_5944 id_2890() {
        return RenderSystem.setShader(this.id_9381);
    }

    private static String[] sgwxufeog(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public class_5942 id_9383() {
        return new class_5942(this.id_9381);
    }

    protected void id_9384() {
    }

    public class_284 id_2891(String var1) {
        if (this.id_4357 == null) {
            try {
                this.id_4357 = class_310.method_1551().method_62887().method_64062(this.id_9381);
                if (this.id_4357 != null) {
                    this.id_9384();
                }
            } catch (Exception var3) {
            }
        }

        if (this.id_4357 == null) {
            return null;
        }

        Map var2 = ((ShaderProgramAccessor)this.id_4357).getUniformsByName();
        return var2 != null ? (class_284)var2.get(var1) : null;
    }

    private static CallSite m60zlslwbokdh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ dkf6kp0 ^ var1.hashCode() ^ var5 + fscj87qzh5i2v + var8 * -1333531997) + dkf6kp0) ^ fscj87qzh5i2v
                );
            }

            String[] var9 = sgwxufeog(new String(var7));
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

    private void id_4975() {
        try {
            this.id_4357 = class_310.method_1551().method_62887().method_64062(this.id_9381);
            this.id_9384();
        } catch (class_10152 var2) {
            throw new RuntimeException("Failed to initialize shader program", var2);
        }
    }
}
