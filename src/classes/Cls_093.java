package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public abstract class Cls_093 {
    private final String Cls_483;
    protected Object id_1922;
    private final List<Consumer> HitParticlesModule = new ArrayList<>();
    private static final int r5jfc0g60juy = 808083407;
    private static final int y1xfgl2 = -1620689515;

    public String getName() {
        return this.Cls_483;
    }

    public Cls_093(String var1, Object var2) {
        this.Cls_483 = var1;
        this.id_1922 = var2;
    }



    public abstract String Cls_385();

    public abstract void id_1923(String var1);

    private static CallSite lxnsvi6j(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ r5jfc0g60juy ^ var1.hashCode()) + var5 + y1xfgl2 + var8 ^ r5jfc0g60juy, 26) + y1xfgl2
                );
            }

            String[] var9 = r9229aom09(new String(var7));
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

    public Cls_093 id_1769(Consumer var1) {
        this.HitParticlesModule.add(var1);
        return this;
    }

    private static String[] r9229aom09(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_1924(Object var1) {
        if (this.id_1922 == null || !this.id_1922.equals(var1)) {
            this.id_1922 = var1;

            for (Consumer var3 : this.HitParticlesModule) {
                var3.accept(var1);
            }

            Cls_784.id_0998().id_1925();
        }
    }

    public Object id_1926() {
        return this.id_1922;
    }
}
