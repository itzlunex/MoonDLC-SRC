package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import net.minecraft.class_2561;
import net.minecraft.class_418;

@ModuleInfo(name = "Death Coords", category = ModuleCategory.Cls_213, desc = "Saves and displays your death coordinates in chat")
public class DeathCoordsModule extends ModuleBase {
    private double id_8967;
    private double id_8968;
    private double id_6022;
    private boolean id_5865 = false;
    private final Cls_255<Cls_024> id_8969 = this::Cls_435;
    private static final int id_8932 = -198900693;
    private static final int id_1641 = 1031013574;



    private static String id_8970(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1021630309;
            var6 = Integer.rotateLeft(var6 * -1168925141, 13) ^ -1265747431;
            var6 = var2 ^ var6;
            int var7 = var6 ^ 41900077;
            if ((var7 ^ var6) != 41900077) {
                int var10000 = (-1050382154 ^ var6) + 1068892009;
            }

            if ((993 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -619501329) + var2 ^ var5 * 439215827) ^ id_8932) + id_1641);
        }

        return new String(var4);
    }

    private void Cls_435(Cls_024 var1) {
        try {
            int var3 = 2136250968;
            var3 = Integer.rotateLeft(var3 * 389640069, 7) ^ 1409341799;
            int var4 = var3 ^ -1793989272;
            if ((var4 ^ var3) != -1793989272) {
                int var10000 = (-364544208 ^ var3) - -317281941;
            }

            if ((943 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null) {
            boolean var2 = mc.field_1724.method_6032() <= 0.0F || mc.field_1755 instanceof class_418;
            if (var2 && !this.id_5865) {
                this.id_8967 = mc.field_1724.method_23317();
                this.id_8968 = mc.field_1724.method_23318();
                this.id_6022 = mc.field_1724.method_23321();
                this.id_5865 = true;
            }

            if (!var2 && this.id_5865 && mc.field_1724.method_5805()) {
                mc.field_1724
                    .method_7353(
                        class_2561.method_43470(String.format("Â§a[Moondlc] Â§fDeath coords: Â§e%d, %d, %d", (int)this.id_8967, (int)this.id_8968, (int)this.id_6022)), false
                    );
                this.id_5865 = false;
            }
        }
    }
}
