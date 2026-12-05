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
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public class Cls_733 {
    private static final List<Runnable> id_9785 = new java.util.ArrayList<>();
    protected class_5944 id_8250;
    protected class_10156 id_10025;
    private static final int ezpl7bd9ms3c = 1586603037;
    private static final int q1887f7h7 = -1308177689;

    public Cls_733(class_2960 var1, class_293 var2) {
        this.id_10025 = new class_10156(var1.method_45138("core/"), var2, class_10149.field_53930);
        id_9785.add(this::id_10711);
    }



    public static void id_7020() {
        id_9785.forEach(Runnable::run);
    }

    public void Cls_756(class_5944 var1) {
    }

    public class_10156 id_0003() {
        return this.id_10025;
    }

    private static CallSite yulghztutb(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ezpl7bd9ms3c ^ var1.hashCode() ^ var5 + q1887f7h7 + var8 * -314217633) + ezpl7bd9ms3c) ^ q1887f7h7
                );
            }

            String[] var9 = hdk90386rs(new String(var7));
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

    private static String[] hdk90386rs(String var0) {
        return var0.split("\u0006\u001d", -1);
    }

    protected void id_3644() {
    }

    public Cls_668 id_10712() {
        return new Cls_668(this);
    }

    private void id_10711() {
        try {
            this.id_8250 = class_310.method_1551().method_62887().method_64062(this.id_10025);
            this.id_3644();
        } catch (class_10152 var2) {
            throw new RuntimeException("Failed to initialize shader program", var2);
        }
    }

    public class_284 id_1958(String var1) {
        if (this.id_8250 == null) {
            try {
                this.id_8250 = class_310.method_1551().method_62887().method_64062(this.id_10025);
                if (this.id_8250 != null) {
                    this.id_3644();
                }
            } catch (Exception var3) {
            }
        }

        if (this.id_8250 == null) {
            return null;
        }

        Map var2 = ((ShaderProgramAccessor)this.id_8250).getUniformsByName();
        return var2 != null ? (class_284)var2.get(var1) : null;
    }

    public class_5944 id_0986() {
        return RenderSystem.setShader(this.id_10025);
    }
}
