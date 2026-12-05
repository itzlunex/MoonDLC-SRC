package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_473 {
    public String id_5777;
    public String id_3610;
    public boolean id_4111;
    public Cls_023 id_6158;
    public long Cls_131;
    public long Cls_314 = 2000L;
    public Cls_054 id_5775 = new Cls_054();
    public Cls_054 id_5776 = new Cls_054();
    public Cls_054 Cls_560 = new Cls_054();
    private static final int iqxlg23jeceh = 1110213182;
    private static final int o1xggt9 = 455779016;

    public Cls_473(String var1, String var2, boolean var3) {
        this(var1, var2, var3, Cls_023.id_0860);
    }

    public Cls_473(String var1, String var2, boolean var3, Cls_023 var4) {
        this.id_5777 = var1;
        this.id_3610 = var2;
        this.id_4111 = var3;
        this.id_6158 = var4;
        this.Cls_131 = System.currentTimeMillis();
        this.id_5775.id_1135(350L);
        this.id_5776.id_1135(300L);
        this.Cls_560.id_1135(250L);
        this.id_5775.id_0317(0.0);
        this.id_5776.id_0317(0.0);
        this.Cls_560.id_0317(-1.0);
    }



    public boolean id_5769() {
        return System.currentTimeMillis() - this.Cls_131 > this.Cls_314;
    }

    public boolean id_5770() {
        return this.id_5769() && this.id_5776.id_1127() >= 0.95;
    }

    private static String[] f4t1p51o(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite wvj1rjumhl7s(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ iqxlg23jeceh ^ var1.hashCode()) + var5 + o1xggt9 + var8 ^ iqxlg23jeceh, 28) + o1xggt9
                );
            }

            String[] var9 = f4t1p51o(new String(var7));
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
