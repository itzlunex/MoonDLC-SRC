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

public final class Cls_263 {
    private static class_3300 id_5235;
    private static Gson id_5236 = new Gson();
    private static final int pw8usflr = -1887515661;
    private static final int pp18giy = -1687091381;



    public static Object id_4593(class_2960 var0, Class var1) {
        return id_5236.fromJson(id_5237(var0), var1);
    }

    public static class_2960 id_5238(String var0) {
        return class_2960.method_60655("moondlc", "core/" + var0);
    }

    public static String id_5237(class_2960 var0) {
        return id_5239(var0, "\n");
    }

    public static String id_5239(class_2960 var0, String var1) {
        try (
            InputStream var3 = (id_5235 != null ? id_5235 : class_310.method_1551().method_1478()).open(var0);
            BufferedReader var4 = new BufferedReader(new InputStreamReader(var3));
        ) {
            return var4.lines().collect(Collectors.joining(var1));
        } catch (IOException var11) {
            throw new RuntimeException(var11);
        }
    }

    private static CallSite ykedml6c(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ pw8usflr ^ var1.hashCode() ^ var5 + pp18giy + var8 * 211826551) + pw8usflr) ^ pp18giy);
            }

            String[] var9 = fnsbnzt0r(new String(var7));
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

    private static String[] fnsbnzt0r(String var0) {
        return var0.split("\u0005\u0018", -1);
    }
}
