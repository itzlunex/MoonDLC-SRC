package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Item Physic", category = ModuleCategory.id_2775, desc = "Items lie on the ground with physics")
public class ItemPhysicModule extends ModuleBase {
    private static ItemPhysicModule id_4922;
    public final Cls_575 id_4923 = new Cls_575(this, "Physics");
    private final Cls_743 id_4924 = new Cls_743(this.id_4923, "Normal");
    private final Cls_743 Cls_590 = new Cls_743(this.id_4923, "2D");
    private static final int id_4925 = 633859156;
    private static final int id_4926 = -1453446277;
    private static final int id_4927 = -1195378834;
    private static final int Cls_192 = 777749612;
    private static final int d44qz27f9g = 714853419;
    private static final int f6w5ezj = 829504736;

    public ItemPhysicModule() {
        id_4922 = this;
    }



    private static String[] pfm85slasre46p(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite d3kca18i9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ d44qz27f9g ^ var1.hashCode() ^ var5 + f6w5ezj + var8 * -728427237) + d44qz27f9g) ^ f6w5ezj
                );
            }

            String[] var9 = pfm85slasre46p(new String(var7));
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

    private static CallSite id_4928(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1073062708;
            var15 = Integer.rotateLeft(var15 * -1718244027, 26) ^ 314478479;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 5);
            int var16 = var15 ^ 1960156102;
            if ((var16 ^ var15) != 1960156102) {
                int var10000 = (-1260402934 ^ var15) - 395976603;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_4927 ^ var1.hashCode()) + var5 + Cls_192 + var8 ^ id_4927, 7) + Cls_192);
            }

            String[] var9 = id_4929(new String(var7));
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

    public boolean id_3796() {
        int var1 = 1166206859;
        var1 = Integer.rotateLeft(var1 * 1184437075, 23) ^ 1431500885;
        int var2 = var1 ^ -1778535288;
        if ((var2 ^ var1) != -1778535288) {
            int var10000 = (-796962045 ^ var1) - -865478725;
        }

        return id_4930(this.Cls_590);
    }

    public static ItemPhysicModule id_4931() {
        int var0 = 1461796814;
        var0 = Integer.rotateLeft(var0 * 153317999, 9) ^ -652239489;
        int var1 = var0 ^ -908060945;
        if ((var1 ^ var0) != -908060945) {
            int var10000 = (-1631508191 ^ var0) + 801358215;
        }

        return id_4922;
    }

    private static boolean id_4930(Cls_743 var0) {
        int var1 = id_4932.id_3742(89027095);
        int var2 = var1 ^ -1991230647;
        if ((var2 ^ var1) != -1991230647) {
            int var10000 = (Integer.rotateRight(-1944172194 ^ var1, 4) - -66551395) * -1944172193;
        }

        return var0.id_0328();
    }

    private static String id_4933(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 260105170;
            var6 = Integer.rotateLeft(var6 * 1386435067, 21) ^ 1819628868;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = Integer.rotateLeft(var1 ^ var6, 2);
            int var7 = var6 ^ 52554328;
            if ((var7 ^ var6) != 52554328) {
                int var10000 = (211880330 ^ var6) - -1091757457;
            }

            if ((570 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1232341119 ^ var2 - var5) + id_4926, 16) ^ id_4925 + var5 * -1590819469);
        }

        return new String(var4);
    }

    private static String[] id_4929(String var0) {
        int var1 = -1319767845;
        var1 = Integer.rotateLeft(var1 * 1087909731, 25) ^ 1501222999;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 2113882889;
        if ((var2 ^ var1) != 2113882889) {
            int var10000 = (-861226030 ^ var1) + -553435684;
        }

        return var0.split("\u0005\u0018", -1);
    }
}
