package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class Cls_285 {
    public final int id_5482;
    public final int id_4814;
    public final long id_0340 = System.currentTimeMillis();
    public final Deque<class_243> id_1826 = new ArrayDeque<>();
    public final Cls_740 id_5483 = new Cls_740(-535269433003080270L ^ -535269433003080634L, 0.0F, Cls_546.id_5484);
    public class_243 id_5485;
    public class_243 id_5486;
    public class_243 id_5487;
    public boolean id_3317;
    private static final int id_5488 = 24536516;
    private static final int id_5489 = 175057970;
    private static final int fpq1osh48 = 64752514;
    private static final int zp4sx3b9h = 654768430;

    public Cls_285(class_243 var1, class_243 var2, int var3, int var4) {
        this.id_5485 = var1;
        this.id_5486 = var1;
        this.id_5487 = var2;
        this.id_5482 = var3;
        this.id_4814 = var4;
        this.id_1826.addLast(var1);
        this.id_5483.id_0255(1.0F);
    }



    private static CallSite id_5490(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1965310424;
            var15 = Integer.rotateLeft(var15 * -562425833, 9) ^ -247462970;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -966218618;
            if ((var16 ^ var15) != -966218618) {
                int var10000 = (-1286804130 ^ var15) - -112711638;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5488 ^ var1.hashCode() ^ var5 + id_5489 + var8 * -1135375815) + id_5488) ^ id_5489);
            }

            String[] var9 = id_4183(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public float id_5491() {
        int var3 = 814262559;
        var3 = Integer.rotateLeft(var3 * -883555223, 13) ^ -1092812514;
        int var4 = var3 ^ -1696683955;
        if ((var4 ^ var3) != -1696683955) {
            int var10000 = (-1437204142 ^ var3) + -224864896;
        }

        double var1 = (Math.sin(this.id_5492() / Double.longBitsToDouble(-4877486088103274830L ^ -270936988000856398L)) + 1.0)
            * Double.longBitsToDouble(4785251522492154993L ^ 9045656769984644209L);
        return (float)Math.min(id_5493(this.id_5483), var1);
    }

    public long id_5492() {
        int var1 = id_4479.id_5494(719753218);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -1562688661;
        if ((var2 ^ var1) != -1562688661) {
            int var10000 = Integer.rotateLeft(-2009214103 ^ var1, 4) + -2082850574;
            var10000 = (int)(5372650680875281231L ^ var1 ^ 565345901694499023L);
        }

        return System.currentTimeMillis() - this.id_0340;
    }

    private static CallSite eoh57jkzayqxtp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ fpq1osh48 ^ var1.hashCode()) + var5 + zp4sx3b9h + var8 ^ fpq1osh48, 25) + zp4sx3b9h
                );
            }

            String[] var9 = jrqwtbdvdhjdfh(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] jrqwtbdvdhjdfh(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] id_4183(String var0) {
        int var1 = 692598323;
        var1 = Integer.rotateLeft(var1 * 907579185, 22) ^ -1307683700;
        int var2 = var1 ^ -1012475854;
        if ((var2 ^ var1) != -1012475854) {
            int var10000 = (-353440255 ^ var1) + 140216864;
        }

        return var0.split("\b\u0013", -1);
    }

    private static float id_5493(Cls_740 var0) {
        int var1 = id_4479.id_5494(1561331139);
        int var2 = var1 ^ -2078723088;
        if ((var2 ^ var1) != -2078723088) {
            int var10000 = (Integer.rotateRight(-653707725 ^ var1, 14) + 1283141480) * -653707725;
        }

        return var0.id_0228();
    }

    public boolean id_3865(float var1, int var2, class_243 var3) {
        ThreadLocalRandom var4 = ThreadLocalRandom.current();
        double var5 = 0.01;
        double var7 = var1 * 1.5;
        this.id_5485 = this.id_5486;
        this.id_5487 = new class_243(
            class_3532.method_15350(this.id_5487.field_1352 + var4.nextDouble(-var5, var5), -var7, var7),
            class_3532.method_15350(this.id_5487.field_1351 + var4.nextDouble(-var5, var5), -var7, var7),
            class_3532.method_15350(this.id_5487.field_1350 + var4.nextDouble(-var5, var5), -var7, var7)
        );
        this.id_5486 = this.id_5486.method_1019(this.id_5487);
        this.id_1826.addLast(this.id_5486);

        while (this.id_1826.size() > Math.max(2, var2)) {
            this.id_1826.removeFirst();
        }

        if (!this.id_3317 && this.id_5492() >= 7500L) {
            this.id_3317 = true;
        }

        this.id_5483.id_0255(this.id_3317 ? 0.0F : 1.0F);
        return this.id_5492() >= 8000L || var3.method_1022(this.id_5486) >= 60.0;
    }
}
