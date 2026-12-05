package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Cls_442 extends Cls_093 {
    private final List id_7473;
    private static final int y8ga5kxmfa = 1280183549;
    private static final int knc6i67g = -1375699565;

    public Cls_442(String var1, List var2, Set var3) {
        super(var1, new HashSet(var3));
        this.id_7473 = new ArrayList(var2);
    }



    @Override
    public String Cls_385() {
        return String.join(",", (Iterable<? extends CharSequence>)this.id_1922);
    }

    public void id_5709(String var1) {
        HashSet var2 = new HashSet((Collection)this.id_1922);
        if (var2.contains(var1)) {
            var2.remove(var1);
        } else {
            var2.add(var1);
        }

        this.id_1924(var2);
    }

    private static CallSite vo2f5q9je5kk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ y8ga5kxmfa ^ var1.hashCode() ^ var5 + knc6i67g ^ var8 * -854943989 ^ y8ga5kxmfa, 13) ^ knc6i67g
                );
            }

            String[] var9 = iss2ett6ibaajq(new String(var7));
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

    private static String[] iss2ett6ibaajq(String var0) {
        return var0.split("\u0003\u0010", -1);
    }

    public List id_4160() {
        return this.id_7473;
    }

    public boolean id_4769(String var1) {
        return ((Set)this.id_1922).contains(var1);
    }

    @Override
    public void id_1923(String var1) {
        if (var1 != null && !var1.trim().isEmpty()) {
            HashSet var2 = new HashSet();
            String[] var3 = var1.split(",");

            for (String var7 : var3) {
                String var8 = var7.trim();
                if (this.id_7473.contains(var8)) {
                    var2.add(var8);
                }
            }

            this.id_1924(var2);
        }
    }
}
