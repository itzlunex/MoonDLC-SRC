package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2960;

public final class Cls_530 {
    private static class_2960 id_6229 = class_2960.method_60655("moondlc", "textures/images/avatar.png");
    private static class_2960 id_5547;
    private static final int kguy0hjy0q8 = 14685828;
    private static final int bw3nh7fzpy7c = 356748223;

    private Cls_530() {
    }



    public static void id_7652() {
        int var0 = -1629440435;
        var0 = Integer.rotateLeft(var0 * -1198683859, 4) ^ 1014747712;
        int var1 = var0 ^ -640357206;
        if ((var1 ^ var0) != -640357206) {
            int var10000 = (1194613479 ^ var0) - -332680848;
        }
    }

    public static class_2960 id_1678() {
        int var0 = 1031837713;
        var0 = Integer.rotateLeft(var0 * 205277663, 13) ^ 1486600380;
        int var1 = var0 ^ -1046547668;
        if ((var1 ^ var0) != -1046547668) {
            int var10000 = (-65115331 ^ var0) + 1588161238;
        }

        return id_5547 != null ? id_5547 : id_6229;
    }

    public static void id_7608(class_2960 var0) {
        int var1 = -415402394;
        var1 = Integer.rotateLeft(var1 * -1130186487, 22) ^ -1740741717;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ -213197319;
        if ((var2 ^ var1) != -213197319) {
            int var10000 = (343387039 ^ var1) + 2121214132;
        }

        id_5547 = var0;
    }

    public static boolean id_8618() {
        int var0 = 924197240;
        var0 = Integer.rotateLeft(var0 * 1485726617, 13) ^ -183139000;
        int var1 = var0 ^ 861428157;
        if ((var1 ^ var0) != 861428157) {
            int var10000 = (72251589 ^ var0) + 494790242;
        }

        return true;
    }

    private static CallSite hmq1z7o7qqm3yb(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ kguy0hjy0q8 ^ var1.hashCode() ^ var5 + bw3nh7fzpy7c ^ var8 * -449529273 ^ kguy0hjy0q8, 25)
                        ^ bw3nh7fzpy7c
                );
            }

            String[] var9 = u56kozzxryz(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static String[] u56kozzxryz(String var0) {
        return var0.split("\u0003\u001a", -1);
    }
}
