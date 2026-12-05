package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.stream.Collectors;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import us.movy.moondlc.Moondlc;

public final class Cls_534 {
    private static class_3300 id_2893;
    private static Gson id_8641 = new Gson();
    private static final int id_8642 = 1352290594;
    private static final int Cls_256 = 868654671;
    private static final int id_0500 = 464785557;
    private static final int id_8643 = -1062075585;
    private static final int qbfpcny3x = -695358281;
    private static final int go8cpyqhvmqw = 346648779;



    private static String id_3398(String var0, int var1, int var2, int var3) {
        int var6 = 1671704323;
        var6 = Integer.rotateLeft(var6 * -1700305245, 6) ^ 1634221300;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 4);
        var6 = var1 ^ var6;
        int var7 = var6 ^ -2105890669;
        if ((var7 ^ var6) != -2105890669) {
            int var10000 = (-505510000 ^ var6) + -1502747607;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -804960920) + var5 ^ id_8642, 5) ^ var2 + Cls_256);
        }

        return new String(var4);
    }

    public static class_2960 id_6415(String var0) {
        int var1 = -439289414;
        var1 = Integer.rotateLeft(var1 * 11956861, 7) ^ 332925538;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 29);
        int var2 = var1 ^ 516136877;
        if ((var2 ^ var1) != 516136877) {
            int var10000 = (-82614761 ^ var1) + 561532934;
        }

        return Moondlc.id("core/" + var0);
    }

    private static CallSite zpskug64w(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ qbfpcny3x ^ var1.hashCode()) + var5 + go8cpyqhvmqw + var8 ^ qbfpcny3x, 21) + go8cpyqhvmqw
                );
            }

            String[] var9 = dhpr1wzkcv2c(new String(var7));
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

    private static CallSite id_8644(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1067422008;
            var15 = Integer.rotateLeft(var15 * 334964003, 14) ^ 692240;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 26);
            int var16 = var15 ^ -383018403;
            if ((var16 ^ var15) != -383018403) {
                int var10000 = (-692843675 ^ var15) + -1953267402;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0500 ^ var1.hashCode()) + var5 + id_8643 + var8 ^ id_0500, 9) + id_8643);
            }

            String[] var9 = id_5154(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public static Object id_1736(class_2960 var0, Class var1) {
        int var2 = 568669891;
        var2 = Integer.rotateLeft(var2 * -175854949, 19) ^ -1119351601;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 25);
        int var3 = var2 ^ 1367540319;
        if ((var3 ^ var2) != 1367540319) {
            int var10000 = (1885746332 ^ var2) + 1718679072;
        }

        return id_8641.fromJson(id_8645(var0), var1);
    }

    public static String id_8645(class_2960 var0) {
        try {
            int var1 = 2085921255;
            var1 = Integer.rotateLeft(var1 * 608655307, 19) ^ -311757738;
            int var2 = var1 ^ -450970619;
            if ((var2 ^ var1) != -450970619) {
                int var10000 = (-1723195934 ^ var1) - -150480309;
            }

            if ((613 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return id_8646(var0, "\n");
    }

    private static String[] id_5154(String var0) {
        int var5 = 1238073560;
        var5 = Integer.rotateLeft(var5 * 1862696029, 9) ^ -990781624;
        int var6 = var5 ^ -1098255673;
        if ((var6 ^ var5) != -1098255673) {
            int var10000 = (-146640353 ^ var5) - 597713083;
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

    private static String id_8647(String var0, int var1, int var2, int var3) {
        int var4 = -1491404066;
        var4 = Integer.rotateLeft(var4 * -2130069023, 3) ^ 462504489;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1140783099;
        if ((var5 ^ var4) != -1140783099) {
            int var10000 = (454816475 ^ var4) - 18533154;
        }

        return id_3398(var0, var1, var2, var3);
    }

    private static String[] dhpr1wzkcv2c(String var0) {
        return var0.split("\u0001\u001e", -1);
    }

    public static String id_8646(class_2960 var0, String var1) {
        try {
            int var6 = -1006887811;
            var6 = Integer.rotateLeft(var6 * 1115039019, 26) ^ -144125276;
            var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 27);
            var6 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var6, 9);
            int var7 = var6 ^ 778839359;
            if ((var7 ^ var6) != 778839359) {
                int var10000 = (-309315262 ^ var6) + -2038540309;
            }

            try (
                InputStream var2 = (id_2893 != null ? id_2893 : class_310.method_1551().method_1478()).open(var0);
                BufferedReader var3 = new BufferedReader(new InputStreamReader(var2));
            ) {
                return var3.lines().collect(Collectors.joining(var1));
            }
        } catch (IOException var12) {
            throw new RuntimeException(var12);
        }
    }

    private static void id_6663(Throwable var0, Throwable var1) {
        int var2 = -1919708863;
        var2 = Integer.rotateLeft(var2 * -516964481, 9) ^ -1411037819;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ 242674220;
        if ((var3 ^ var2) != 242674220) {
            int var10000 = (-2082112659 ^ var2) - -702322252;
        }

        var0.addSuppressed(var1);
    }
}
