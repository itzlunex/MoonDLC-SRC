package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_800 {
    private final String id_11373;
    public final String Cls_758;
    private final int id_6658;
    private static final int ceecz8e8r = 1344782240;
    private static final int mo04z9n = 607014776;

    public String getName() {
        return this.id_11373;
    }

    public Cls_800(String var1, String var2, int var3) {
        this.id_11373 = var1;
        this.Cls_758 = var2;
        this.id_6658 = var3;
    }



    public boolean id_11374(Object var1) {
        if (var1 == this) {
            return true;
        } else if (!(var1 instanceof Cls_800 var2)) {
            return false;
        } else if (this.id_6111() != var2.id_6111()) {
            return false;
        } else {
            String var3 = this.getName();
            String var4 = var2.getName();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
                String var5 = this.id_4801();
                String var6 = var2.id_4801();
                return var5 == null ? var6 == null : var5.equals(var6);
            } else {
                return false;
            }
        }
    }

    public String id_4801() {
        return this.Cls_758;
    }

    public int id_11005() {
        byte var1 = 59;
        int var2 = 1;
        var2 = var2 * 59 + this.id_6111();
        String var3 = this.getName();
        var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
        String var4 = this.id_4801();
        return var2 * 59 + (var4 == null ? 43 : var4.hashCode());
    }

    public String id_6509() {
        return "MacroManager.Macro(name=" + this.getName() + ", message=" + this.id_4801() + ", key=" + this.id_6111() + ")";
    }

    public int id_6111() {
        return this.id_6658;
    }

    private static CallSite p6fmuqhj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ ceecz8e8r ^ var1.hashCode()) + var5 + mo04z9n + var8 ^ ceecz8e8r, 26) + mo04z9n);
            }

            String[] var9 = gnwaq0e09(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] gnwaq0e09(String var0) {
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
