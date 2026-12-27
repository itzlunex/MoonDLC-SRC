package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.effect.StatusEffects;

@ModuleInfo(name = "Sprint", category = ModuleCategory.id_2773, desc = "Automatically enables sprint when moving")
public class SprintModule extends ModuleBase {
    private final Cls_575 id_5376 = new Cls_575(this, "Mode");
    public final Cls_743 id_5377 = new Cls_743(this.id_5376, "Legit").id_1416();
    public final Cls_743 id_5378 = new Cls_743(this.id_5376, "Packet");
    public final Cls_743 id_4689 = new Cls_743(this.id_5376, "None");
    private static SprintModule id_5379;
    private final Cls_255<Cls_024> id_4461 = this::id_4989;
    private final Cls_255<Cls_517> id_5380 = this::id_5381;
    private static final int id_5382 = -1555978915;
    private static final int id_5383 = 1582753409;

    public SprintModule() {
        id_5379 = this;
        this.id_1384(true, true);
    }

    private void id_4989(Cls_024 var1) {
        if (mc.player != null && mc.world != null) {
            if (!this.id_4689.id_0328()) {
                boolean var2 = mc.player.input != null
                    && mc.player.input.movementForward > 0.0F
                    && !mc.player.isSneaking()
                    && !mc.player.hasStatusEffect(StatusEffects.BLINDNESS)
                    && (mc.player.getAbilities().invulnerable || mc.player.getHungerManager().getFoodLevel() > (6));
                if (this.id_5377.id_0328()) {
                    var2 = var2 && !mc.player.horizontalCollision && !mc.player.isUsingItem();
                }

                if (var2 && !AuraModule.id_4446) {
                    mc.player.setSprinting(true);
                }
            }
        }
    }

    private void id_5381(Cls_517 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null && mc.world != null) {
            if (!this.id_4689.id_0328()) {
                if (var1.id_0506() > 0.0F && !var1.id_5386() && !AuraModule.id_4446) {
                    boolean var2 = mc.player.getAbilities().invulnerable
                        || mc.player.getHungerManager().getFoodLevel() > 6;
                    boolean var3 = !mc.player.hasStatusEffect(StatusEffects.BLINDNESS);
                    if (var2 && var3 && (!this.id_5377.id_0328() || !mc.player.horizontalCollision && !mc.player.isUsingItem())) {
                        var1.id_0494(true);
                    }
                }
            }
        }
    }

    public void id_5387(boolean var1) {
        if (mc.player != null) {
            mc.options.sprintKey.setPressed((boolean)var1);
            mc.player.setSprinting((boolean)var1);
            return;
        }
    }

    public static SprintModule id_5388() {
        return id_5379;
    }

    public Cls_575 id_5390() {
        return this.id_5376;
    }
}
