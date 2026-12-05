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
import net.minecraft.class_10149;
import net.minecraft.class_10156;
import net.minecraft.class_284;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4668;
import net.minecraft.class_5944;
import net.minecraft.class_10151.class_10152;
import net.minecraft.class_4668.class_5942;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public class Cls_461 implements Cls_466 {
    private static List<Runnable> id_7903 = new java.util.concurrent.CopyOnWriteArrayList<>();
    protected class_5944 id_6295;
    protected class_10156 id_4487;
    private static final int vrtikddp3mdl = 1988301192;
    private static final int ba307yactz61 = -1183535382;

    public Cls_461(class_2960 var1, class_293 var2) {
        this.id_4487 = new class_10156(var1.method_45138("core/"), var2, class_10149.field_53930);
        id_7903.add(this::id_0247);
    }



    public class_4668 id_7904() {
        return new class_5942(this.id_4487);
    }

    public class_284 id_6284(String var1) {
        if (this.id_6295 == null) {
            System.err.println("[MoonDLC] Warning: Shader program not loaded, cannot find uniform: " + var1);
            return null;
        } else {
            return ((ShaderProgramAccessor)this.id_6295).getUniformsByName().get(var1);
        }
    }

    protected void id_3630() {
    }

    private static String[] z32s1uec7upkfe(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite qboa6wkw4wjo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ vrtikddp3mdl ^ var1.hashCode()) + var5 + ba307yactz61 + var8 ^ vrtikddp3mdl, 17) + ba307yactz61
                );
            }

            String[] var9 = z32s1uec7upkfe(new String(var7));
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

    public static void id_2661() {
        id_7903.forEach(Runnable::run);
    }

    private void id_0247() {
        try {
            this.id_6295 = mc.method_62887().method_64062(this.id_4487);
            this.id_3630();
        } catch (class_10152 var2) {
        }
    }

    public class_5944 id_3867() {
        if (this.id_6295 == null) {
            System.err.println("[MoonDLC] Warning: Shader program not loaded, cannot use: " + this.id_4487);
            return null;
        } else {
            return RenderSystem.setShader(this.id_4487);
        }
    }
}
