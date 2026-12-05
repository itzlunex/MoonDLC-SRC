package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public class Cls_319 {
    private String Cls_720 = "?";
    private class_2960 id_5759;
    private class_2960 id_5760;
    private static final int wjrijpwry3 = 1781663670;
    private static final int ndweega933op = -1668679427;

    public Cls_319() {
    }



    public Cls_319 id_5755(String var1) {
        this.id_5759 = class_2960.method_60655("moondlc", "fonts/msdf/" + var1 + ".json");
        return this;
    }

    public Cls_319 id_5761(String var1) {
        this.Cls_720 = var1;
        return this;
    }

    private static Integer id_4165(Cls_666 var0) {
        return var0.unicode();
    }

    private static Cls_585 id_4543(float var0, float var1, Cls_666 var2) {
        return new Cls_585(var2, var0, var1);
    }

    private static CallSite u8ipufkjq32(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ wjrijpwry3 ^ var1.hashCode() ^ var5 + ndweega933op + var8 * -2122994945) + wjrijpwry3) ^ ndweega933op
                );
            }

            String[] var9 = z220ympnva2o(new String(var7));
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

    private static String[] z220ympnva2o(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_319 id_5754(String var1) {
        this.id_5760 = class_2960.method_60655("moondlc", "fonts/msdf/" + var1 + ".png");
        return this;
    }

    public Cls_701 id_5756() {
        Cls_152 var1 = (Cls_152)Cls_263.id_4593(this.id_5759, Cls_152.class);
        class_1044 var2 = class_310.method_1551().method_1531().method_4619(this.id_5760);
        if (var1 == null) {
            throw new RuntimeException(
                "Failed to read font data file: " + this.id_5759.toString() + "; Are you sure this is json file? Try to check the correctness of its syntax."
            );
        }

        RenderSystem.recordRenderCall(() -> id_5762(var2));
        float var3 = var1.atlas().width();
        float var4 = var1.atlas().height();
        Map var5 = (Map)var1.glyphs().stream().collect(Collectors.toMap(g -> id_4165((Cls_666)g), g -> id_4543(var3, var4, (Cls_666)g)));
        HashMap var6 = new HashMap();
        var1.kernings().forEach(k -> id_5763(var6, (Cls_782)k));
        return new Cls_701(this.Cls_720, var2, var1.atlas(), var1.metrics(), var5, var6);
    }

    private static void id_5762(class_1044 var0) {
        var0.method_4527(true, false);
    }

    private static void id_5763(Map var0, Cls_782 var1) {
        Map var2 = (Map)var0.get(var1.leftChar());
        if (var2 == null) {
            var2 = new HashMap();
            var0.put(var1.leftChar(), var2);
        }

        var2.put(var1.rightChar(), var1.advance());
    }
}
