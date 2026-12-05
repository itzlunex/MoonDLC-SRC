package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_310;
import net.minecraft.class_437;

@ModuleInfo(name = "Modern ClickGUI", category = ModuleCategory.Cls_213, desc = "Modern clean user interface for managing modules and configs")
public class ModernClickGUIModule extends ModuleBase {
    public static ModernClickGUIModule id_9347;
    private static final int rah06958s = 123677633;
    private static final int ye66iye = 2098979697;

    public ModernClickGUIModule() {
        id_9347 = this;
    }



    @Override
    public void nt() {
        int var1 = id_9207.id_8795(1094030062);
        int var2 = var1 ^ 602654803;
        if ((var2 ^ var1) != 602654803) {
            int var10000 = (Integer.rotateLeft(1658739389 ^ var1, 15) - -45442018) * 1658739389;
            var10000 = (int)(-6886860898895074481L ^ var1 ^ 1472821226609634568L);
        }

        id_9348(mc, new Cls_445());
    }

    private static String[] utmjic1rix(String var0) {
        return var0.split("\u0001\u001a", -1);
    }

    private static void id_9348(class_310 var0, class_437 var1) {
        int var2 = 58258788;
        var2 = Integer.rotateLeft(var2 * -1588667241, 5) ^ -1493151709;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 29);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ -403124842;
        if ((var3 ^ var2) != -403124842) {
            int var10000 = (-461358862 ^ var2) + -125757408;
        }

        var0.method_1507(var1);
    }

    private static CallSite vnnpgt7u(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ rah06958s ^ var1.hashCode() ^ var5 + ye66iye + var8 * -597310879) + rah06958s) ^ ye66iye
                );
            }

            String[] var9 = utmjic1rix(new String(var7));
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
}
