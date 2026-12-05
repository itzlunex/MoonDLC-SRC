package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import us.movy.moondlc.Moondlc;

public final class Cls_364 {
    private final List<Cls_513> Cls_243 = new ArrayList<>();
    private final Map Cls_786 = new IdentityHashMap();
    private static final int id_6386 = 988830778;
    private static final int id_6387 = -1808578783;
    private static final int hajwwmuk8uk = 1791242441;
    private static final int xowl695rhzxgg = -2122745401;



    private static void id_6388(Cls_513 var0) {
        int var1 = Cls_536.id_5587(1422404973);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 58156888;
        if ((var2 ^ var1) != 58156888) {
            int var10000 = (Integer.rotateLeft(1472154165 ^ var1, 13) - -1534616666) * 1472154165;
            var10000 = (int)(-7706252663681914033L ^ var1 ^ 3846218230233860042L);
        }

        var0.refreshAnimations();
    }

    private static Moondlc id_6389() {
        int var0 = Cls_536.id_5587(-1182996799);
        int var1 = var0 ^ 1436901720;
        if ((var1 ^ var0) != 1436901720) {
            int var10000 = (Integer.rotateLeft(-321288295 ^ var0, 16) + -1296758078) * -321288295;
            var10000 = (int)(3344812933272365903L ^ var0 ^ -5892815963954745081L);
        }

        return Moondlc.getInstance();
    }

    private static String[] b5sgn73g(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public List<Cls_513> id_6390() {
        int var3 = Cls_536.id_5587(-112987225);
        int var4 = var3 ^ 190794181;
        if ((var4 ^ var3) != 190794181) {
            int var10000 = Integer.rotateRight(-232998302 ^ var3, 17) + 1440231705;
        }

        this.Cls_614();

        for (Cls_513 var2 : this.Cls_243) {
            id_6388(var2);
        }

        return this.Cls_243;
    }

    private static int id_5935(Cls_513 var0, Cls_513 var1) {
        int var2 = Cls_536.id_5587(-637170876);
        int var3 = var2 ^ 29629480;
        if ((var3 ^ var2) != 29629480) {
            int var10000 = Integer.rotateLeft(-608069780 ^ var2, 14) - -1597049521;
        }

        return var0.getName().compareToIgnoreCase(var1.getName());
    }

    private static CallSite aww0ywu3zqq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ hajwwmuk8uk ^ var1.hashCode() ^ var5 + xowl695rhzxgg ^ var8 * -153166437 ^ hajwwmuk8uk, 26)
                        ^ xowl695rhzxgg
                );
            }

            String[] var9 = b5sgn73g(new String(var7));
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

    public void Cls_614() {
        int var6 = -1151781743;
        var6 = Integer.rotateLeft(var6 * 2111682017, 11) ^ 625919281;
        int var7 = var6 ^ 71564628;
        if ((var7 ^ var6) != 71564628) {
            int var10000 = (-1088763451 ^ var6) + 1092309248;
        }

        List<IModule> var1 = id_6389().getModuleManager().id_1400();
        boolean var2 = false;

        for (IModule var4 : var1) {
            if (!var4.id_2794() && !this.Cls_786.containsKey(var4)) {
                Cls_513 var5 = new Cls_513(var4);
                this.Cls_786.put(var4, var5);
                this.Cls_243.add(var5);
                var2 = true;
            }
        }

        if (var2) {
            this.Cls_243.sort(Cls_364::id_5935);
        }
    }

    public void Cls_770() {
        Cls_716 var1 = Cls_126.getInstance().getFigmaMenuScreen();
        if (var1 != null && var1.Cls_077) {
            if (var1.id_6391 != null) {
                var1.id_6391.run();
            }

            if (var1.id_2465.id_5323() <= 0.01F) {
                var1.id_6391 = null;
                var1.Cls_077 = false;
                var1.id_2465.id_3027(0.0F);
                var1.id_2465.id_5862(0.0F);
            }
        }
    }

    private static CallSite id_6392(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 133064536;
            var15 = Integer.rotateLeft(var15 * -1224608475, 5) ^ 1138351779;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 14);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -2121601787;
            if ((var16 ^ var15) != -2121601787) {
                int var10000 = (-2040231331 ^ var15) - -504828557;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_6386 ^ var1.hashCode() ^ var5 + id_6387 ^ var8 * 315680627 ^ id_6386, 15) ^ id_6387);
            }

            String[] var9 = id_6393(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_6393(String var0) {
        int var5 = 123137663;
        var5 = Integer.rotateLeft(var5 * 111619829, 16) ^ 873447360;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -814598713;
        if ((var6 ^ var5) != -814598713) {
            int var10000 = (-937108552 ^ var5) + 772707745;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
