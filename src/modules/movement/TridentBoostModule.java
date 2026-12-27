package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.MovementType;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "TridentBoost", category = ModuleCategory.id_2773, desc = "Boosts riptide trident movement")
public class TridentBoostModule extends ModuleBase {
    private final Cls_575 id_9726 = new Cls_575(this, "Mode");
    private final Cls_743 id_2440 = new Cls_743(this.id_9726, "Motion");
    private final Cls_743 id_10329 = new Cls_743(this.id_9726, "Factor");
    private final Cls_743 id_10653 = new Cls_743(this.id_9726, "None");
    private final Cls_366 id_10654 = new Cls_366(this, "Factor")
        .id_0154(0.1F)
        .id_0155(20.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_366 Cls_806 = new Cls_366(this, "Cooldown")
        .id_0154(0.0F)
        .id_0155(20.0F)
        .id_0156(1.0F)
        .id_0157(10.0F);
    private final Cls_214 id_0395 = new Cls_214(this, "AnyWeather").id_0305(true);
    private static TridentBoostModule id_7819;
    private final Cls_255<Cls_791> id_10655 = this::id_7835;
    private static final int id_10656 = -1181118838;
    private static final int id_10657 = 393582519;

    public TridentBoostModule() {
        id_7819 = this;
    }

    private static String id_10659(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1214346571) + id_10656 ^ Integer.reverse(var2 + var5 * -812519569), 28) - id_10657);
        }

        return new String(var4);
    }

    public static TridentBoostModule id_10660() {
        return id_7819;
    }

    private void id_7835(Cls_791 var1) {
        if (mc.player != null && mc.world != null) {
            if (mc.player.getItemUseTime() >= this.Cls_806.id_0175()) {
                float var2 = EnchantmentHelper.getTridentSpinAttackStrength(mc.player.getActiveItem(), mc.player);
                boolean var3 = this.id_0395.id_0179() || mc.player.isTouchingWaterOrRain() || this.id_10653.id_0328();
                if (var3 && var2 > 0.0F) {
                    float var4 = mc.player.getYaw();
                    float var5 = mc.player.getPitch();
                    float var6 = -MathHelper.sin(var4 * 0.017453292F)
                        * MathHelper.cos(var5 * 0.017453292F);
                    float var7 = -MathHelper.sin(var5 * 0.017453292F);
                    float var8 = MathHelper.cos(var4 * 0.017453292F)
                        * MathHelper.cos(var5 * 0.017453292F);
                    float var9 = MathHelper.sqrt(var6 * var6 + var7 * var7 + var8 * var8);
                    float var10;
                    if (this.id_10329.id_0328()) {
                        var10 = this.id_10654.id_0175()
                            * 3.0F
                            * ((1.0F + var2) / 4.0F);
                    } else if (this.id_2440.id_0328()) {
                        var10 = this.id_10654.id_0175();
                    } else {
                        var10 = 3.0F;
                    }

                    var6 *= var10 / var9;
                    var7 *= var10 / var9;
                    var8 *= var10 / var9;
                    mc.player.addVelocity(var6, var7, var8);
                    mc.player
                        .useRiptide(20, 8.0F, mc.player.getActiveItem());
                    if (mc.player.isOnGround()) {
                        mc.player
                            .move(MovementType.SELF, new Vec3d(0.0, 1.1999999284744263, 0.0));
                    }

                    mc.world.playSoundFromEntity(null, mc.player, (SoundEvent)SoundEvents.ITEM_TRIDENT_RIPTIDE_1.value(), SoundCategory.PLAYERS, 1.0F, 1.0F);
                }
            }

            var1.id_4322();
        }
    }

    public boolean id_5723() {
        return this.id_0395.id_0179();
    }
}
