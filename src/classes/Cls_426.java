package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_426 extends Cls_627 {
    private static final Cls_426 id_7270 = new Cls_426();
    private static final int jg5jwmth1r7v8 = -569554576;
    private static final int eixx1cri = 951477501;



    private static String[] hklq070i1xs(String var0) {
        return var0.split("\u0007\u001c", -1);
    }

    private static CallSite egpb7wj7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ jg5jwmth1r7v8 ^ var1.hashCode()) + var5 + eixx1cri + var8 ^ jg5jwmth1r7v8, 16) + eixx1cri
                );
            }

            String[] var9 = hklq070i1xs(new String(var7));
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

    public static Cls_426 DisablerModule() {
        int var0 = Cls_303.id_5622(-767334840);
        int var1 = var0 ^ -76203434;
        if ((var1 ^ var0) != -76203434) {
            int var10000 = (Integer.rotateRight(691428382 ^ var0, 8) - 32687837) * 691428383;
        }

        return id_7270;
    }
}
