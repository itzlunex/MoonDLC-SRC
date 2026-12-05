package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Camera Clip", category = ModuleCategory.Cls_213, desc = "Allows the third-person camera to clip through blocks")
public class CameraClipModule extends ModuleBase {
    private static CameraClipModule id_5908;
    private final Cls_366 id_5909 = new Cls_366(this, "Distance")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(61922347 ^ 1116789803))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1095530142 - 13399710));
    private static final int id_5910 = -235118521;
    private static final int id_2573 = -583488344;
    private static final int id_5911 = 1930586658;
    private static final int id_5912 = 2108376258;
    private static final int tlw8jb2 = -504351561;
    private static final int nlspnk3eai = -1677653811;

    public CameraClipModule() {
        id_5908 = this;
    }



    private static String[] u6ksvtmc7qfe(String var0) {
        return var0.split("\u0003\u0014", -1);
    }

    private static CallSite vu1g50p5rqjz0x(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ tlw8jb2 ^ var1.hashCode()) + var5 + nlspnk3eai + var8 ^ tlw8jb2, 12) + nlspnk3eai);
            }

            String[] var9 = u6ksvtmc7qfe(new String(var7));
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

    private static float id_5913(Cls_366 var0) {
        int var1 = id_5914.id_0555(-788952472);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2077917070;
        if ((var2 ^ var1) != 2077917070) {
            int var10000 = Integer.rotateRight(-1423706650 ^ var1, 8) - -1111988715;
        }

        return var0.id_0175();
    }

    private static String[] id_5915(String var0) {
        int var5 = 1904262417;
        var5 = Integer.rotateLeft(var5 * -518268547, 6) ^ -1500243889;
        int var6 = var5 ^ -1042051265;
        if ((var6 ^ var5) != -1042051265) {
            int var10000 = (-1335676370 ^ var5) - 520800435;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float id_5916() {
        int var1 = -1722981317;
        var1 = Integer.rotateLeft(var1 * -872534421, 10) ^ -1369341476;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -930082095;
        if ((var2 ^ var1) != -930082095) {
            int var10000 = (1373468394 ^ var1) + 1510866289;
        }

        return id_5913(this.id_5909);
    }

    private static CallSite id_5917(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1877350729;
            var15 = Integer.rotateLeft(var15 * -216439485, 8) ^ -798084705;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 5);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -606632323;
            if ((var16 ^ var15) != -606632323) {
                int var10000 = (1271816394 ^ var15) + 913353960;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_5911 ^ var1.hashCode()) + var5 + id_5912 + var8 ^ id_5911, 12) + id_5912);
            }

            String[] var9 = id_5915(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public static CameraClipModule id_5918() {
        int var0 = 150292784;
        var0 = Integer.rotateLeft(var0 * 290201443, 26) ^ -162581225;
        int var1 = var0 ^ -874389943;
        if ((var1 ^ var0) != -874389943) {
            int var10000 = (-1022060679 ^ var0) + -1544375899;
        }

        return id_5908;
    }

    private static String id_5919(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1059189803;
            var6 = Integer.rotateLeft(var6 * 1474540251, 23) ^ -432135860;
            var6 = Integer.rotateRight(var2 ^ var6, 23);
            int var7 = var6 ^ 1566829762;
            if ((var7 ^ var6) != 1566829762) {
                int var10000 = (-1648498921 ^ var6) + 1212573125;
            }

            if ((855 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1611148277) + id_5910 ^ Integer.reverse(var2 + var5 * 1579767343), 16) - id_2573);
        }

        return new String(var4);
    }
}
