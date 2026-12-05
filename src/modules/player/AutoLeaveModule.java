package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_742;

@ModuleInfo(name = "AutoLeave", category = ModuleCategory.id_2774, desc = "Automatically leaves server when a player is nearby")
public class AutoLeaveModule extends ModuleBase {
    private final Cls_366 id_9332 = new Cls_366(this, "Distance")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(1374999891) ^ -2006765686))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-117057239 ^ -82339543, 5)));
    private final Cls_575 id_2696 = new Cls_575(this, "Action");
    private final Cls_743 id_8929 = new Cls_743(this.id_2696, "Hub");
    private final Cls_743 Cls_477 = new Cls_743(this.id_2696, "Spawn");
    private final Cls_743 id_2764 = new Cls_743(this.id_2696, "Home");
    private final Cls_255<Cls_024> M3DCubeModule = this::Cls_797;
    private static final int id_3204 = 1485719901;
    private static final int id_6548 = -35083701;
    private static final int id_8654 = -57816465;
    private static final int id_3504 = 454228455;
    private static final int y4calis05ub1 = 137484532;
    private static final int ob3pqhpp3wi = 1981602101;



    private static CallSite id_6066(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 405859570;
            var15 = Integer.rotateLeft(var15 * 320565707, 8) ^ -1518842356;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 10);
            int var16 = var15 ^ 296083530;
            if ((var16 ^ var15) != 296083530) {
                int var10000 = (160763064 ^ var15) + 17627017;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8654 ^ var1.hashCode() ^ var5 + id_3504 ^ var8 * 1147359841 ^ id_8654, 18) ^ id_3504);
            }

            String[] var9 = id_9333(new String(var7));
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

    private void Cls_797(Cls_024 var1) {
        int var4 = -156287543;
        var4 = Integer.rotateLeft(var4 * 543096585, 19) ^ 691910543;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 18);
        int var5 = var4 ^ -471566368;
        if ((var5 ^ var4) != -471566368) {
            int var10000 = (357255721 ^ var4) - 431981687;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            for (class_742 var3 : mc.field_1687.method_18456()) {
                if (var3 != mc.field_1724 && var3.method_19538().method_1022(mc.field_1724.method_19538()) <= this.id_9332.id_0175()) {
                    this.id_9334();
                    this.id_2790();
                    break;
                }
            }
        }
    }

    private void id_9334() {
        try {
            int var1 = 1481438665;
            var1 = Integer.rotateLeft(var1 * 929896627, 7) ^ 601824387;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -2068442121;
            if ((var2 ^ var1) != -2068442121) {
                int var10000 = (-587536834 ^ var1) + -291995869;
            }

            if ((871 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null) {
            if (this.id_8929.id_0328()) {
                mc.field_1724.field_3944.method_45730("hub");
            } else if (this.Cls_477.id_0328()) {
                mc.field_1724.field_3944.method_45730("spawn");
            } else if (id_9335(this.id_2764)) {
                mc.field_1724.field_3944.method_45730("home home");
            }
        }
    }

    private static boolean id_9335(Cls_743 var0) {
        int var1 = id_6694.id_9336(1824734831);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ -148764929;
        if ((var2 ^ var1) != -148764929) {
            int var10000 = (Integer.rotateLeft(-1679738736 ^ var1, 6) + -459048789) * -1679738735;
        }

        return var0.id_0328();
    }

    private static String id_9337(String var0, int var1, int var2, int var3) {
        int var4 = 918254046;
        var4 = Integer.rotateLeft(var4 * -492070539, 19) ^ 25003158;
        var4 = var3 ^ var4;
        int var5 = var4 ^ 17652632;
        if ((var5 ^ var4) != 17652632) {
            int var10000 = (934685254 ^ var4) + -559351306;
        }

        return id_1575(var0, var1, var2, var3);
    }

    private static String id_1575(String var0, int var1, int var2, int var3) {
        int var6 = 1089155601;
        var6 = Integer.rotateLeft(var6 * -883860835, 8) ^ -509821756;
        var6 = Integer.rotateLeft(var1 ^ var6, 8);
        int var7 = var6 ^ -1614132406;
        if ((var7 ^ var6) != -1614132406) {
            int var10000 = (-551454373 ^ var6) - -1478578198;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1687725248 ^ var2 ^ var5 * -715378893 ^ id_3204, 24) ^ id_6548);
        }

        return new String(var4);
    }

    private static String[] id_9333(String var0) {
        int var1 = 1669122625;
        var1 = Integer.rotateLeft(var1 * 889601247, 3) ^ -657684053;
        int var2 = var1 ^ 1511940382;
        if ((var2 ^ var1) != 1511940382) {
            int var10000 = (962767711 ^ var1) + -371451634;
        }

        return var0.split("\u0003\u000f", -1);
    }

    private static String id_9338(String var0, int var1, int var2, int var3) {
        int var4 = id_6694.id_9336(-1582130633);
        var4 = Integer.rotateLeft(var2 ^ var4, 18);
        int var5 = var4 ^ -463797316;
        if ((var5 ^ var4) != -463797316) {
            int var10000 = Integer.rotateRight(1172937099 ^ var4, 11) + 2074556176;
        }

        return id_1575(var0, var1, var2, var3);
    }

    private static String id_9339(String var0, int var1, int var2, int var3) {
        int var4 = 1273715126;
        var4 = Integer.rotateLeft(var4 * 496379721, 27) ^ -1801627863;
        int var5 = var4 ^ -780958962;
        if ((var5 ^ var4) != -780958962) {
            int var10000 = (-1701258568 ^ var4) + -878815551;
        }

        return id_1575(var0, var1, var2, var3);
    }

    private static CallSite o0wqu3kza2e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ y4calis05ub1 ^ var1.hashCode() ^ var5 + ob3pqhpp3wi + var8 * 2115603771) + y4calis05ub1) ^ ob3pqhpp3wi
                );
            }

            String[] var9 = snj0w46f0jemi(new String(var7));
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

    private static String[] snj0w46f0jemi(String var0) {
        return var0.split("\u0004\u0011", -1);
    }
}
