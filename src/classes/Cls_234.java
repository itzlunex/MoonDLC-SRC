package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_234 {
    @SerializedName("unicode1")
    private int leftChar;
    @SerializedName("unicode2")
    private int rightChar;
    private float advance;
    private static final int lg45sbogx = -1250152642;
    private static final int xh2ky3y06 = -2138177525;



    public float advance() {
        int var1 = id_4792.id_0977(1268910475);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1026576223;
        if ((var2 ^ var1) != -1026576223) {
            int var10000 = Integer.rotateRight(-1989297878 ^ var1, 4) + -1465447599;
        }

        return this.advance;
    }

    private static String[] eoeytti98(String var0) {
        return var0.split("\u0007\u0016", -1);
    }

    private static CallSite qktku39owk0j(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ lg45sbogx ^ var1.hashCode()) + var5 + xh2ky3y06 + var8 ^ lg45sbogx, 6) + xh2ky3y06);
            }

            String[] var9 = eoeytti98(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public int rightChar() {
        int var1 = id_4792.id_0977(-1084594604);
        int var2 = var1 ^ -1621255785;
        if ((var2 ^ var1) != -1621255785) {
            int var10000 = Integer.rotateRight(537395139 ^ var1, 7) + -447375400;
        }

        return this.rightChar;
    }

    public int leftChar() {
        int var1 = -1396398151;
        var1 = Integer.rotateLeft(var1 * 1765837715, 3) ^ 1441845437;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 827312692;
        if ((var2 ^ var1) != 827312692) {
            int var10000 = (-1651806835 ^ var1) - 1037984083;
        }

        return this.leftChar;
    }
}
