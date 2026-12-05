package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_016 extends Cls_575 {
    private static final int id_0466 = 1954695665;
    private static final int id_0467 = 118190870;
    private static final int id_0468 = -612469067;
    private static final int id_0469 = 1274000621;
    private static final int oqcbivqv = 733297912;
    private static final int bp3bcfg = -545872857;

    public Cls_016(AuraModule var1, Cls_570 var2, String var3) {
        super(var2, var3);
    }



    @Override
    public void id_0470(JsonElement var1) {
        int var3 = Cls_145.id_0471(1121414467);
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 989577414;
        if ((var4 ^ var3) != 989577414) {
            int var10000 = Integer.rotateLeft(2016193925 ^ var3, 18) - -1849253290;
            var10000 = (int)(-4999554446857540785L ^ var3 ^ -432201415768090387L);
        }

        if (var1 != null && var1.isJsonPrimitive()) {
            String var2 = id_0472(var1);
            if (Cls_291("뻡͠헆Ꙑ", id_0473(-1655554830 ^ -1509120665, 13), 1199200655 ^ -211857097, -889616764 + 1058787412).equalsIgnoreCase(var2)) {
                super.id_0470(new JsonPrimitive("Legit"));
                return;
            }
        }

        super.id_0470(var1);
    }

    private static CallSite jcn4vor92i1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ oqcbivqv ^ var1.hashCode() ^ var5 + bp3bcfg ^ var8 * 333687373 ^ oqcbivqv, 19) ^ bp3bcfg
                );
            }

            String[] var9 = u8tdcmzinc8(new String(var7));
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

    private static String[] u8tdcmzinc8(String var0) {
        return var0.split("\u0006\u001a", -1);
    }

    private static CallSite id_0474(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1064713665;
            var15 = Integer.rotateLeft(var15 * -1140383467, 16) ^ 647569787;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 11);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 11);
            int var16 = var15 ^ 1373733809;
            if ((var16 ^ var15) != 1373733809) {
                int var10000 = (1855438448 ^ var15) - -2138088849;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_0468 ^ var1.hashCode() ^ var5 + id_0469 ^ var8 * -1296766771 ^ id_0468, 13) ^ id_0469);
            }

            String[] var9 = id_0475(new String(var7));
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

    private static String id_0472(JsonElement var0) {
        int var1 = Cls_145.id_0471(-226288703);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ 657368400;
        if ((var2 ^ var1) != 657368400) {
            int var10000 = (Integer.rotateLeft(-710033775 ^ var1, 13) + -462966070) * -710033775;
            var10000 = (int)(1666068718739057487L ^ var1 ^ -2582670237837458449L);
        }

        return var0.getAsString();
    }

    private static int id_0473(int var0, int var1) {
        int var2 = 1901848472;
        var2 = Integer.rotateLeft(var2 * 1719804071, 4) ^ -2020189749;
        var2 = Integer.rotateRight(var1 ^ var2, 4);
        int var3 = var2 ^ -2094450954;
        if ((var3 ^ var2) != -2094450954) {
            int var10000 = (-227356306 ^ var2) + 1861484438;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] id_0475(String var0) {
        int var1 = 1358392056;
        var1 = Integer.rotateLeft(var1 * -1840930897, 5) ^ 868073324;
        int var2 = var1 ^ 794230055;
        if ((var2 ^ var1) != 794230055) {
            int var10000 = (2141296607 ^ var1) + -506464643;
        }

        return var0.split("\u0005\u0018", -1);
    }

    private static String Cls_291(String var0, int var1, int var2, int var3) {
        int var6 = Cls_145.id_0471(2051781504);
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateLeft(var2 ^ var6, 20);
        int var7 = var6 ^ -340755551;
        if ((var7 ^ var6) != -340755551) {
            int var10000 = Integer.rotateLeft(-1845770207 ^ var6, 5) + -1311057094;
            var10000 = (int)(6001440249561279311L ^ var6 ^ 3551232454641126211L);
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1011749786 ^ var2 ^ var5 * -653811413 ^ id_0466, 12) ^ id_0467);
        }

        return new String(var4);
    }
}
