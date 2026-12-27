package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.network.AbstractClientPlayerEntity;

@ModuleInfo(name = "AutoLeave", category = ModuleCategory.id_2774, desc = "Automatically leaves server when a player is nearby")
public class AutoLeaveModule extends ModuleBase {
    private final Cls_366 id_9332 = new Cls_366(this, "Distance")
        .id_0154(1.0F)
        .id_0155(100.0F)
        .id_0156(1.0F)
        .id_0157(50.0F);
    private final Cls_575 id_2696 = new Cls_575(this, "Action");
    private final Cls_743 id_8929 = new Cls_743(this.id_2696, "Hub");
    private final Cls_743 Cls_477 = new Cls_743(this.id_2696, "Spawn");
    private final Cls_743 id_2764 = new Cls_743(this.id_2696, "Home");
    private final Cls_255<Cls_024> M3DCubeModule = this::Cls_797;
    private static final int id_3204 = 1485719901;
    private static final int id_6548 = -35083701;

    private void Cls_797(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null && mc.world != null) {
            for (AbstractClientPlayerEntity var3 : mc.world.getPlayers()) {
                if (var3 != mc.player && var3.getPos().distanceTo(mc.player.getPos()) <= this.id_9332.id_0175()) {
                    this.id_9334();
                    this.id_2790();
                    break;
                }
            }
        }
    }

    private void id_9334() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.player != null) {
            if (this.id_8929.id_0328()) {
                mc.player.networkHandler.sendChatCommand("hub");
            } else if (this.Cls_477.id_0328()) {
                mc.player.networkHandler.sendChatCommand("spawn");
            } else if (id_9335(this.id_2764)) {
                mc.player.networkHandler.sendChatCommand("home home");
            }
        }
    }

    private static boolean id_9335(Cls_743 var0) {
        return var0.id_0328();
    }

    private static String id_9337(String var0, int var1, int var2, int var3) {
        return id_1575(var0, var1, var2, var3);
    }

    private static String id_1575(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1687725248 ^ var2 ^ var5 * -715378893 ^ id_3204, 24) ^ id_6548);
        }

        return new String(var4);
    }

    private static String[] id_9333(String var0) {
        return var0.split("\u0003\u000f", -1);
    }

    private static String id_9338(String var0, int var1, int var2, int var3) {
        return id_1575(var0, var1, var2, var3);
    }

    private static String id_9339(String var0, int var1, int var2, int var3) {
        return id_1575(var0, var1, var2, var3);
    }

    private static String[] snj0w46f0jemi(String var0) {
        return var0.split("\u0004\u0011", -1);
    }
}
