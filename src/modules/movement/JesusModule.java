package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "Jesus", category = ModuleCategory.id_2773, desc = "Walk on water and lava")
public class JesusModule extends ModuleBase {
    private final Cls_575 id_4681 = new Cls_575(this, "Mode");
    private final Cls_743 id_0064 = new Cls_743(this.id_4681, "Solid");
    private final Cls_743 id_4682 = new Cls_743(this.id_4681, "Dolphin");
    private final Cls_743 Cls_581 = new Cls_743(this.id_4681, "Bounce");
    private final Cls_743 Cls_589 = new Cls_743(this.id_4681, "MetaHvH");
    private final Cls_255<Cls_024> id_4683 = this::id_4684;
    private static final int id_4685 = 213388326;
    private static final int id_4686 = 259506200;

    private static void id_4689(double var0) {
    }

    private static Vec3d id_4691(ClientPlayerEntity var0) {
        return var0.getVelocity();
    }

    private void id_4684(Cls_024 var1) {
        if (mc.player != null) {
            if (this.Cls_589.id_0328()) {
                this.id_4692();
                return;
            }

            if (this.id_0064.id_0328()) {
                if (mc.player.isTouchingWater()) {
                    if (!mc.player.isSubmergedInWater()) {
                        mc.player
                            .setVelocity(
                                mc.player.getVelocity().x,
                                0.1,
                                mc.player.getVelocity().z
                            );
                    }
                }
            }

            return;
        }
    }

    private static Vec3d id_4693(ClientPlayerEntity var0) {
        return var0.getVelocity();
    }

    private boolean id_4695(String var1) {
        return var1.contains("Melon") || var1.contains("Slice") || id_4696(var1, "Ломтик Дыни");
    }

    private static int id_4697(StatusEffectInstance var0) {
        return var0.getAmplifier();
    }

    private static String id_4698(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1772340292) + var2 ^ var5 * -679791803) ^ id_4685) + id_4686);
        }

        return new String(var4);
    }

    private void id_4692() {
        if (mc.player != null && (mc.player.isTouchingWater() || mc.player.isInLava())) {
            StatusEffectInstance var1 = mc.player.getStatusEffect(StatusEffects.SPEED);
            StatusEffectInstance var2 = mc.player.getStatusEffect(StatusEffects.SLOWNESS);
            String var3 = mc.player.getOffHandStack().getName().getString();
            float var4;
            if (id_4699(this, var3) && var1 != null && id_4700(var1) == 2) {
                var4 = 0.49254498F;
            } else if (var1 != null) {
                if (var1.getAmplifier() == 2) {
                    var4 = 0.506F;
                } else if (id_4697(var1) == 1) {
                    var4 = 0.44F;
                } else {
                    var4 = 0.44F * (1.0F + 0.1F * (var1.getAmplifier() + 1));
                }
            } else {
                var4 = 0.2992F;
            }

            if (var2 != null) {
                var4 *= 0.85F;
            }

            id_4689(var4);
            if (!id_0508.id_4702()) {
                mc.player.setVelocity(0.0, mc.player.getVelocity().y, 0.0);
            }

            id_4703(
                mc.player,
                id_4691(mc.player).x,
                mc.options.jumpKey.isPressed()
                    ? 0.019
                    : 0.003,
                id_4693(mc.player).z
            );
        }
    }

    private static boolean id_4699(JesusModule var0, String var1) {
        return var0.id_4695(var1);
    }

    private static int id_4700(StatusEffectInstance var0) {
        return var0.getAmplifier();
    }

    private static String[] Cls_425(String var0) {
        return var0.split("\u0001\u0016", -1);
    }

    private static String[] p2mglt1ga(String var0) {
        return var0.split("\b\u0019", -1);
    }

    private static boolean id_4696(String var0, CharSequence var1) {
        return var0.contains(var1);
    }

    private static void id_4703(ClientPlayerEntity var0, double var1, double var3, double var5) {
        var0.setVelocity(var1, var3, var5);
    }
}
