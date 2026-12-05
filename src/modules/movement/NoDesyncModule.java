package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2708;
import net.minecraft.class_2735;
import us.movy.moondlc.mixin.accessors.PlayerPositionAccessor;

@ModuleInfo(name = "SpeedModule Desync", category = ModuleCategory.id_2773, desc = "Prevents client-server desynchronization")
public class NoDesyncModule extends ModuleBase {
    private final Cls_214 id_8109 = new Cls_214(this, "SpeedModule Rotate").id_0305(true);
    private final Cls_255<Cls_261> id_2570 = this::id_8966;
    private static final int id_6813 = -29511760;
    private static final int id_6744 = 295350290;
    private static final int xs8bjmv9y227i = 514548864;
    private static final int djakchi = -517387225;



    private void id_8966(Cls_261 var1) {
        try {
            int var4 = 220145753;
            var4 = Integer.rotateLeft(var4 * 67543231, 18) ^ -1323047268;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 22);
            var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 25);
            int var5 = var4 ^ 1583146738;
            if ((var5 ^ var4) != 1583146738) {
                int var10000 = (1396952747 ^ var4) + -1392110880;
            }

            if ((715 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null) {
            if (var1.id_1704() instanceof class_2735) {
                var1.id_4322();
                id_3873.id_7150(mc.field_1724.method_31548().field_7545);
            }

            if (this.id_8109.id_0179() && var1.id_1704() instanceof class_2708) {
                class_2708 var2 = (class_2708)var1.id_1704();
                if (var2.comp_3228() != null) {
                    PlayerPositionAccessor var3 = (PlayerPositionAccessor)(Object)var2.comp_3228();
                    var3.setYaw(mc.field_1724.method_36454());
                    var3.setPitch(mc.field_1724.method_36455());
                }
            }
        }
    }

    private static String id_0205(String var0, int var1, int var2, int var3) {
        int var6 = -1645247651;
        var6 = Integer.rotateLeft(var6 * 121681843, 8) ^ -58602570;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 715507185;
        if ((var7 ^ var6) != 715507185) {
            int var10000 = (-1219869012 ^ var6) - -1065728068;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1317684805 ^ var2 - var5) + id_6744, 13) ^ id_6813 + var5 * -125108621);
        }

        return new String(var4);
    }

    private static CallSite xt1pkampeec(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ xs8bjmv9y227i ^ var1.hashCode() ^ var5 + djakchi + var8 * 2033799563) + xs8bjmv9y227i) ^ djakchi
                );
            }

            String[] var9 = uvudvdh4eun(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] uvudvdh4eun(String var0) {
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
