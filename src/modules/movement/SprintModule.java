package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.effect.StatusEffects;

@ModuleInfo(name = "Sprint", category = ModuleCategory.MOVEMENT, desc = "Automatically enables sprint when moving")
public class SprintModule extends ModuleBase {
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    public final ModeOption legit = new ModeOption(this.mode, "Legit").select();
    public final ModeOption packet = new ModeOption(this.mode, "Packet");
    public final ModeOption none = new ModeOption(this.mode, "None");
    private static SprintModule instance;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<MoveFixEvent> moveFixListener = this::onMoveFix;
    private static final int id_5382 = -1555978915;
    private static final int id_5383 = 1582753409;

    public SprintModule() {
        instance = this;
        this.setEnabled(true, true);
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            if (!this.none.isSelected()) {
                boolean var2 = mc.player.input != null
                    && mc.player.input.movementForward > 0.0F
                    && !mc.player.isSneaking()
                    && !mc.player.hasStatusEffect(StatusEffects.BLINDNESS)
                    && (mc.player.getAbilities().invulnerable || mc.player.getHungerManager().getFoodLevel() > 6);
                if (this.legit.isSelected()) {
                    var2 = var2 && !mc.player.horizontalCollision && !mc.player.isUsingItem();
                }

                if (var2 && !AuraModule.blockingSprint) {
                    mc.player.setSprinting(true);
                }
            }
        }
    }

    private void onMoveFix(MoveFixEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null) {
            if (!this.none.isSelected()) {
                if (event.getForward() > 0.0F && !event.isSneak() && !AuraModule.blockingSprint) {
                    boolean var2 = mc.player.getAbilities().invulnerable
                        || mc.player.getHungerManager().getFoodLevel() > 6;
                    boolean var3 = !mc.player.hasStatusEffect(StatusEffects.BLINDNESS);
                    if (var2 && var3 && (!this.legit.isSelected() || !mc.player.horizontalCollision && !mc.player.isUsingItem())) {
                        event.setSprint(true);
                    }
                }
            }
        }
    }

    public void id_5387(boolean pressed) {
        if (mc.player != null) {
            mc.options.sprintKey.setPressed(pressed);
            mc.player.setSprinting(pressed);
            return;
        }
    }

    public static SprintModule getInstance() {
        return instance;
    }

    public ModeSetting getMode() {
        return this.mode;
    }
}
