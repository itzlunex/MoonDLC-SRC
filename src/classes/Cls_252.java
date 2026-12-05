package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_10142;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_4587;

public class Cls_252 extends Cls_419 {
    private final class_4587 id_5122;
    private static final int c4jnktn0m7bn = 1535834640;
    private static final int y0kpruk = -2003150563;

    public Cls_252(class_293 var1, class_4587 var2) {
        super(var1);
        this.id_5122 = var2;
    }

    public Cls_252(class_4587 var1) {
        super(class_290.field_1576);
        this.id_5122 = var1;
    }



    @Override
    public void id_0253() {
        RenderSystem.setShader(class_10142.field_53876);
        Cls_097.id_1959();
        this.id_1190();
        Cls_097.id_1960();
        if (id_1191 == this) {
            id_1191 = null;
        }
    }

    public class_4587 id_1963() {
        return this.id_5122;
    }

    private static CallSite ej3fr924q19(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ c4jnktn0m7bn ^ var1.hashCode() ^ var5 + y0kpruk + var8 * -331526953) + c4jnktn0m7bn) ^ y0kpruk
                );
            }

            String[] var9 = x01kgws81ti213(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] x01kgws81ti213(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
