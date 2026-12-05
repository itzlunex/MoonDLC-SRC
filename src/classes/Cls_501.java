package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_243;

public class Cls_501 {
    private double id_8410;
    private double id_6335;
    private double id_8411;
    private static final int c3ka4i39i = 1916809870;
    private static final int oc3xpkd8h9h = -994277814;

    public Cls_501(double var1, double var3, double var5) {
        this.id_8410 = var1;
        this.id_6335 = var3;
        this.id_8411 = var5;
    }



    public double id_8412() {
        int var1 = 711871747;
        var1 = Integer.rotateLeft(var1 * 891145641, 27) ^ -1666197403;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ 1793325019;
        if ((var2 ^ var1) != 1793325019) {
            int var10000 = (1083030232 ^ var1) - 889044383;
        }

        return this.id_8410;
    }

    public double Cls_453() {
        int var1 = -1593564208;
        var1 = Integer.rotateLeft(var1 * -1397963591, 12) ^ 90671332;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -1041522279;
        if ((var2 ^ var1) != -1041522279) {
            int var10000 = (1626309193 ^ var1) - -376053680;
        }

        return this.id_8411;
    }

    public double id_8413() {
        int var1 = 398298085;
        var1 = Integer.rotateLeft(var1 * -1238404057, 14) ^ -1019368504;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1239356954;
        if ((var2 ^ var1) != -1239356954) {
            int var10000 = (-1583521277 ^ var1) + 1941178832;
        }

        return this.id_6335;
    }

    public void id_8414(double var1) {
        int var3 = 1800811130;
        var3 = Integer.rotateLeft(var3 * 1457422073, 8) ^ 872082359;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 753654062;
        if ((var4 ^ var3) != 753654062) {
            int var10000 = (1203628884 ^ var3) + -1378218633;
        }

        this.id_8410 = var1;
    }

    public void id_8415(class_243 var1) {
        try {
            int var2 = -966467790;
            var2 = Integer.rotateLeft(var2 * -1731175953, 28) ^ 1339843040;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 17);
            int var3 = var2 ^ -1149694308;
            if ((var3 ^ var2) != -1149694308) {
                int var10000 = (2099106222 ^ var2) + -1883705077;
            }

            if ((428 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_8410 = var1.method_10216();
        this.id_6335 = var1.method_10214();
        this.id_8411 = var1.method_10215();
    }

    public void id_8416(double var1) {
        int var3 = id_1317.id_8417(-1910195750);
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 12);
        var3 = Integer.rotateLeft((int)Double.doubleToLongBits(var1) ^ var3, 10);
        int var4 = var3 ^ -2040194212;
        if ((var4 ^ var3) != -2040194212) {
            int var10000 = Integer.rotateRight(138519174 ^ var3, 4) - 72371573;
        }

        this.id_6335 = var1;
    }

    public void id_8418(double var1) {
        int var3 = id_1317.id_8417(-521590953);
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (int)Double.doubleToLongBits(var1) ^ var3;
        int var4 = var3 ^ -1628343578;
        if ((var4 ^ var3) != -1628343578) {
            int var10000 = (Integer.rotateLeft(2115524017 ^ var3, 18) + 1229979562) * 2115524017;
            var10000 = (int)(-4851789069156029617L ^ var3 ^ 749993486416663684L);
        }

        this.id_8411 = var1;
    }

    private static String[] vlc4fgn1w3(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite lijzf0mwn28(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ c3ka4i39i ^ var1.hashCode() ^ var5 + oc3xpkd8h9h + var8 * 20061057) + c3ka4i39i) ^ oc3xpkd8h9h
                );
            }

            String[] var9 = vlc4fgn1w3(new String(var7));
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
