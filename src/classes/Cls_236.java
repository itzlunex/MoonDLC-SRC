package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import us.movy.moondlc.Moondlc;

public class Cls_236 {
    private final Cls_255<Cls_024> id_2002 = Cls_236::id_0655;
    private final Cls_255<Cls_657> id_4853 = Cls_236::id_4854;
    private final Cls_255<Cls_517> id_4855 = this::id_4856;
    private static final int b7e7lwq7 = -738720742;
    private static final int q04v6mgqvws = -1874509074;

    public Cls_236() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }



    private static void id_4854(Cls_657 var0) {
        int var1 = Cls_637.id_4857(1637813094);
        int var2 = var1 ^ -732110110;
        if ((var2 ^ var1) != -732110110) {
            int var10000 = Integer.rotateLeft(-1245451900 ^ var1, 9) - 118941239;
        }

        Moondlc.getInstance().getRotationHandler().id_4858(var0.id_0333());
    }

    private void id_4856(Cls_517 var1) {
        int var4 = Cls_637.id_4857(772449165);
        int var5 = var4 ^ -810017872;
        if ((var5 ^ var4) != -810017872) {
            int var10000 = (Integer.rotateLeft(-508381123 ^ var4, 15) - 1493298846) * -508381123;
            var10000 = (int)(2522039981251554127L ^ var4 ^ -3355037573931471919L);
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Cls_802 var2 = Moondlc.INSTANCE.getRotationHandler();
        Cls_790 var3 = var2.id_0503();
        if (!var2.id_0504() && var3 != null && var3.id_3662() == Cls_299.id_3496 && !this.id_4859()) {
            var1.id_4860(Moondlc.getInstance().getRotationHandler().id_0505().id_0036());
        }
    }

    private boolean id_4859() {
        int var2 = Cls_637.id_4857(-1270449113);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 12);
        int var3 = var2 ^ -644397781;
        if ((var3 ^ var2) != -644397781) {
            int var10000 = Integer.rotateLeft(1842428172 ^ var2, 16) - 1353942959;
        }

        AuraModule var1 = AuraModule.id_4217();
        return var1.id_0007() && var1.id_4673() != null && (id_4861(var1.id_0501, var1.id_4862) || id_4863(var1.id_0501, var1.id_4864));
    }

    private static void id_0655(Cls_024 var0) {
        int var1 = -2058465368;
        var1 = Integer.rotateLeft(var1 * -558033523, 20) ^ -1698577183;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -667098950;
        if ((var2 ^ var1) != -667098950) {
            int var10000 = (1567797010 ^ var1) - 798930719;
        }

        Moondlc.getInstance().getRotationHandler().id_0559();
    }

    private static CallSite gkykx4br8(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ b7e7lwq7 ^ var1.hashCode()) + var5 + q04v6mgqvws + var8 ^ b7e7lwq7, 24) + q04v6mgqvws
                );
            }

            String[] var9 = ktnn5ckts(new String(var7));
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

    private static boolean id_4861(Cls_575 var0, Cls_743 var1) {
        int var2 = Cls_637.id_4857(-1308268353);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1103771978;
        if ((var3 ^ var2) != -1103771978) {
            int var10000 = Integer.rotateLeft(204516873 ^ var2, 4) + 2118300242;
            var10000 = (int)(-3566287730917446833L ^ var2 ^ -209273234213293867L);
        }

        return var0.id_0172(var1);
    }

    private static boolean id_4863(Cls_575 var0, Cls_743 var1) {
        int var2 = Cls_637.id_4857(-1042277530);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 4);
        int var3 = var2 ^ 226101112;
        if ((var3 ^ var2) != 226101112) {
            int var10000 = (Integer.rotateRight(-862315490 ^ var2, 12) - -888731939) * -862315489;
        }

        return var0.id_0172(var1);
    }

    private static String[] ktnn5ckts(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
