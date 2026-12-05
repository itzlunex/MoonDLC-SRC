package us.m0vy.moondlc.m0vyguard;

import dev.redstones.mediaplayerinfo.IMediaSession;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import us.movy.moondlc.Moondlc;

public class Cls_771 {
    public String id_6007;
    public String id_2834;
    public IMediaSession id_6003;
    private static final int cwsy40hq = 707662879;
    private static final int y8wbrqjwn = 1949332;

    public Cls_771() {
    }



    private static CallSite vsoyc36o(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ cwsy40hq ^ var1.hashCode() ^ var5 + y8wbrqjwn + var8 * -1865009241) + cwsy40hq) ^ y8wbrqjwn
                );
            }

            String[] var9 = zxs53o4agwfc(new String(var7));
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

    public class_1044 id_6006() {
        Cls_751 var1 = Moondlc.getInstance().getMusicTracker();
        if (var1 != null) {
            class_2960 var2 = var1.Cls_107();
            if (var2 != null) {
                return class_310.method_1551().method_1531().method_4619(var2);
            }
        }

        return null;
    }

    private static String[] zxs53o4agwfc(String var0) {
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
