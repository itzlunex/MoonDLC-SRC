package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1309;

public final class Cls_359 {
    private long id_6308 = System.currentTimeMillis();
    private long id_6309;
    private class_1309 id_6310;
    private boolean Cls_171;
    private final Runnable id_6311;
    private static final int id_6312 = 674830311;
    private static final int id_6313 = 153473752;
    private static final int abwgh23pg23 = -648721847;
    private static final int rmh3miw = 1126246802;

    public Cls_359(FragEffectsModule var1, class_1309 var2, long var3, Runnable var5) {
        this.id_6310 = var2;
        this.id_6309 = var3;
        this.id_6311 = var5;
    }



    private static String[] id_6314(String var0) {
        int var1 = 909188290;
        var1 = Integer.rotateLeft(var1 * -522736441, 27) ^ 1598095198;
        int var2 = var1 ^ 1699692439;
        if ((var2 ^ var1) != 1699692439) {
            int var10000 = (1400775509 ^ var1) + -156388430;
        }

        return var0.split("\u0007\u000f", -1);
    }

    public boolean id_6315() {
        int var1 = id_6316.id_6317(-165906900);
        int var2 = var1 ^ 1805937715;
        if ((var2 ^ var1) != 1805937715) {
            int var10000 = (Integer.rotateRight(-1648879073 ^ var1, 6) - 497600764) * -1648879073;
        }

        return this.id_6310 != null && this.id_6309 != 0L && System.currentTimeMillis() - this.id_6308 < this.id_6309;
    }

    public boolean id_6318(class_1309 var1) {
        int var2 = id_6316.id_6317(825204978);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 955667181;
        if ((var3 ^ var2) != 955667181) {
            int var10000 = (Integer.rotateRight(165278239 ^ var2, 4) - 901902588) * 165278239;
        }

        return this.id_6310 != null && var1 != null && this.id_6310.method_5628() == var1.method_5628();
    }

    private static boolean id_3734(Cls_359 var0) {
        int var1 = id_6316.id_6317(-1929896704);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ -429772859;
        if ((var2 ^ var1) != -429772859) {
            int var10000 = Integer.rotateLeft(1788490437 ^ var1, 16) - -318126826;
            var10000 = (int)(-6329636686635144369L ^ var1 ^ -4287282696797225600L);
        }

        return var0.id_6315();
    }

    public void id_6319() {
        if (this.id_6315() && !this.Cls_171 && (this.id_6310.method_6032() <= 0.0F || !this.id_6310.method_5805())) {
            this.id_6311.run();
            this.Cls_171 = true;
            this.id_6309 = 300L;
            this.id_6308 = System.currentTimeMillis();
        }
    }

    private static CallSite Cls_629(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 518142030;
            var15 = Integer.rotateLeft(var15 * -944535703, 13) ^ 963230061;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 7);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1498070127;
            if ((var16 ^ var15) != -1498070127) {
                int var10000 = (-1202226209 ^ var15) + 1135352003;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_6312 ^ var1.hashCode() ^ var5 + id_6313 ^ var8 * 835032475 ^ id_6312, 15) ^ id_6313);
            }

            String[] var9 = id_6314(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public void id_6320(class_1309 var1, long var2) {
        try {
            int var4 = 822856666;
            var4 = Integer.rotateLeft(var4 * 537088917, 25) ^ -18820207;
            var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 19);
            var4 = (int)var2 ^ var4;
            int var5 = var4 ^ 1905142955;
            if ((var5 ^ var4) != 1905142955) {
                int var10000 = (1082517361 ^ var4) - 1769492738;
            }

            if ((819 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_6310 == null || this.id_6310.method_6032() > 0.0F) {
            this.id_6310 = var1;
            this.id_6309 = var2;
            this.id_6308 = System.currentTimeMillis();
            this.Cls_171 = false;
        }
    }

    private static String[] fvdun7ev(String var0) {
        return var0.split("\u0001\u0012", -1);
    }

    public boolean id_6321() {
        int var1 = id_6316.id_6317(-755854068);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 830796060;
        if ((var2 ^ var1) != 830796060) {
            int var10000 = (Integer.rotateLeft(-478780400 ^ var1, 15) + -1884046037) * -478780399;
        }

        return !id_3734(this);
    }

    private static CallSite ygwn3qr480j(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ abwgh23pg23 ^ var1.hashCode()) + var5 + rmh3miw + var8 ^ abwgh23pg23, 28) + rmh3miw
                );
            }

            String[] var9 = fvdun7ev(new String(var7));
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
}
