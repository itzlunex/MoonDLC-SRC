package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.option.GameOptions;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "FreeLook", category = ModuleCategory.MISC, desc = "Look around freely without changing player rotation")
public class FreeLookModule extends ModuleBase {
    private static FreeLookModule instance;
    private final ModeSetting perspective = new ModeSetting(this, "Perspective");
    private final ModeOption back = new ModeOption(this.perspective, "Back");
    private final ModeOption front = new ModeOption(this.perspective, "Front");
    private final SliderSetting senseBoost = new SliderSetting(this, "SenseBoost")
        .min(0.1F)
        .max(2.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final BooleanSetting noPitchLimit = new BooleanSetting(this, "No Pitch Limit").defaultValue(false);
    private float yaw = 0.0F;
    private float pitch = 0.0F;
    private Perspective perspective2;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_5189 = 313103667;
    private static final int id_5190 = 935586335;

    public FreeLookModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.player != null) {
            this.yaw = mc.player.getYaw();
            this.pitch = mc.player.getPitch();
            this.perspective2 = mc.options.getPerspective();
            this.applyPerspective();
        }
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.perspective2 != null) {
            mc.options.setPerspective(this.perspective2);
            this.perspective2 = null;
        }
    }

    public float getYaw() {
        return this.yaw;
    }

    public void id_2106(double var1, double var3) {
        float senseBoost = this.senseBoost.getValue();
        this.yaw += (float)var1 * 0.15F * senseBoost;
        this.pitch += (float)var3 * 0.15F * senseBoost;
        this.updatePitch();
    }

    public static FreeLookModule getInstance() {
        return instance;
    }

    private void onTick(TickEvent event) {
        if (LauncherSession.isVerified()) {
            if (mc.player != null) {
                this.applyPerspective();
                this.updatePitch();
                return;
            }

            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public boolean isFront() {
        return this.front.isSelected();
    }

    private void updatePitch() {
        if (!this.noPitchLimit.isEnabled()) {
            this.pitch = MathHelper.clamp(
                this.pitch, -90.0F, 90.0F
            );
        }
    }

    private void applyPerspective() {
        if (mc.options != null) {
            mc.options.setPerspective(this.front.isSelected() ? Perspective.THIRD_PERSON_FRONT : Perspective.THIRD_PERSON_BACK);
        }
    }

    public float getPitch() {
        return this.pitch;
    }
}
