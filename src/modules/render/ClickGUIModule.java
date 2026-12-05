package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Click GUI", category = ModuleCategory.Cls_213, key = 344, desc = "Opens the modern client settings interface")
public class ClickGUIModule extends ModuleBase {
    private static ClickGUIModule id_9407;
    private static final int tv1hjdd63ay = -140221272;
    private static final int mlzxqp1zvu = 600433342;



    @Override
    public void nt() {
        if (mc.field_1755 == null) {
            mc.method_1507(new Cls_445());
            this.Cls_368(false);
        }
    }

    public static ClickGUIModule id_9408() {
        return id_9407;
    }

    private static CallSite d8z4ixyzv789v0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ tv1hjdd63ay ^ var1.hashCode()) + var5 + mlzxqp1zvu + var8 ^ tv1hjdd63ay, 12) + mlzxqp1zvu
                );
            }

            String[] var9 = mxtuxz0ri9m(new String(var7));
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

    private static String[] mxtuxz0ri9m(String var0) {
        return var0.split("\u0006\u0018", -1);
    }
}
