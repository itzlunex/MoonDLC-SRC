package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_650 extends Cls_093 {
    private static final int jpq1vmlpr = -1987802415;
    private static final int rfbk8jzh = 1016629281;

    public Cls_650(String var1, boolean var2) {
        super(var1, var2);
    }



    @Override
    public String Cls_385() {
        return String.valueOf(this.id_1922);
    }

    public void id_9889() {
        this.id_1924(!this.id_4775());
    }

    public boolean id_4775() {
        return Boolean.TRUE.equals(this.id_1922);
    }

    @Override
    public void id_1923(String var1) {
        if (var1 != null) {
            this.id_1924(Boolean.parseBoolean(var1.trim()));
        }
    }

    public void id_6912(boolean var1) {
        this.id_1924(var1);
    }

    private static CallSite ptwj68qs17ghmz(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ jpq1vmlpr ^ var1.hashCode() ^ var5 + rfbk8jzh + var8 * 641939389) + jpq1vmlpr) ^ rfbk8jzh
                );
            }

            String[] var9 = bank22v1so4(new String(var7));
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

    private static String[] bank22v1so4(String var0) {
        return var0.split("\u0007\u0019", -1);
    }
}
