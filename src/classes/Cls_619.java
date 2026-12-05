package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;

public class Cls_619 extends Cls_093 {
    private final List<String> id_9551;
    private static final int e8jyvpao = -2022723077;
    private static final int o58haqc68tc = 893201869;

    public Cls_619(String var1, List<String> var2, String var3) {
        super(var1, var2.contains(var3) ? var3 : (String)var2.get(0));
        this.id_9551 = List.copyOf(var2);
    }



    public boolean id_1782(String var1) {
        return this.id_1922 != null && ((String)this.id_1922).equalsIgnoreCase(var1);
    }

    @Override
    public String Cls_385() {
        return (String)this.id_1922;
    }

    public int id_7947() {
        return Math.max(0, this.id_9551.indexOf(this.id_1922));
    }

    @Override
    public void id_1923(String var1) {
        if (var1 != null) {
            this.id_9552(var1.trim());
        }
    }

    public void id_9553(int var1) {
        if (var1 >= 0 && var1 < this.id_9551.size()) {
            this.id_1924((String)this.id_9551.get(var1));
        }
    }

    public void id_9552(String var1) {
        for (String var3 : this.id_9551) {
            if (var3.equalsIgnoreCase(var1)) {
                this.id_1924(var3);
                return;
            }
        }
    }

    private static CallSite yjpgnjj2ny5lbw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ e8jyvpao ^ var1.hashCode()) + var5 + o58haqc68tc + var8 ^ e8jyvpao, 16) + o58haqc68tc
                );
            }

            String[] var9 = ubmxb52cen6d5i(new String(var7));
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

    private static String[] ubmxb52cen6d5i(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public List id_6903() {
        return this.id_9551;
    }
}
