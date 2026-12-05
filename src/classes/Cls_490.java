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

public class Cls_490 {
    private String id_5120;
    private class_2960 id_0303;
    private class_2960 id_5465;
    private static final int sdo66khc = 1222347639;
    private static final int vbhc93lb = 1130179331;



    public Cls_490 id_2603(String var1) {
        this.id_5120 = var1;
        this.id_0303 = class_2960.method_60655("MoonDLC".toLowerCase(), "fonts/" + var1 + ".json");
        this.id_5465 = class_2960.method_60655("MoonDLC".toLowerCase(), "fonts/" + var1 + ".png");
        return this;
    }

    public Cls_148 id_2604() {
        Cls_646 var1 = (Cls_646)Cls_713.id_2528(this.id_0303, Cls_646.class);
        class_1044 var2 = class_310.method_1551().method_1531().method_4619(this.id_5465);
        if (var1 == null) {
            throw new RuntimeException(
                "Failed to read font data file: " + this.id_0303.toString() + "; Are you sure this is json file? Try to check the correctness of its syntax."
            );
        }

        RenderSystem.recordRenderCall(() -> id_8336(var2));
        float var3 = var1.atlas().width();
        float var4 = var1.atlas().height();
        Map var5 = (Map)var1.glyphs().stream().collect(Collectors.toMap(g -> ((Cls_075)g).unicode(), g -> id_8337(var3, var4, (Cls_075)g)));
        HashMap var6 = new HashMap();
        var1.kernings().forEach(k -> id_8338(var6, (Cls_836)k));
        return new Cls_148(this.id_5120, var2, var1.atlas(), var1.metrics(), var5, var6);
    }

    private static void id_8336(class_1044 var0) {
        var0.method_4527(true, false);
    }

    private static void id_8338(Map var0, Cls_836 var1) {
        Map var2 = (Map)var0.get(var1.leftChar());
        if (var2 == null) {
            var2 = new HashMap();
            var0.put(var1.leftChar(), var2);
        }

        var2.put(var1.rightChar(), var1.advance());
    }

    private static Cls_688 id_8337(float var0, float var1, Cls_075 var2) {
        return new Cls_688(var2, var0, var1);
    }

    private static String[] ul581ycdd47(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite ydkf5pur2upe(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ sdo66khc ^ var1.hashCode() ^ var5 + vbhc93lb ^ var8 * 917304093 ^ sdo66khc, 24) ^ vbhc93lb
                );
            }

            String[] var9 = ul581ycdd47(new String(var7));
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
