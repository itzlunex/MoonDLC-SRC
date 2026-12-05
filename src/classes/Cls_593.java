package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_593 implements Cls_255<Cls_729> {
    public final BacktrackModule id_8702;
    private static final int pvna6utis = -1602772166;
    private static final int rx7fgui = 454849007;

    public Cls_593(BacktrackModule var1) {
        this.id_8702 = var1;
    }



    @Override
    public int getPriority() {
        int var1 = -1302166311;
        var1 = Integer.rotateLeft(var1 * 1539332107, 17) ^ 1116666824;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -998018677;
        if ((var2 ^ var1) != -998018677) {
            int var10000 = (1994519890 ^ var1) + 2010510172;
        }

        return -1141019984 + 1141020084;
    }

    public void onEvent(Cls_729 var1) {
        this.id_8702.id_2586();
        if (this.id_8702.id_4254.id_0172(this.id_8702.id_4255)) {
            this.id_8702.id_4352(var1);
        } else {
            this.id_8702.id_4318(var1);
        }
    }

    private static CallSite gvhecgirp9hr0v(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ pvna6utis ^ var1.hashCode() ^ var5 + rx7fgui ^ var8 * 1271117319 ^ pvna6utis, 17) ^ rx7fgui
                );
            }

            String[] var9 = xwpebmjy26u3l(new String(var7));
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

    private static String[] xwpebmjy26u3l(String var0) {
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
