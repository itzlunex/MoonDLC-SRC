package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.block.entity.BlockEntity;

@ModuleInfo(name = "Optimization", category = ModuleCategory.RENDER, desc = "Reduces expensive client rendering work")
public class OptimizationModule extends ModuleBase {
    private final BooleanSetting disableParticles = new BooleanSetting(this, "Disable Particles").defaultValue(false);
    private final BooleanSetting particleBudget = new BooleanSetting(this, "Particle Budget").defaultValue(true);
    private final SliderSetting particlesPerTick = new SliderSetting(this, "Particles Per Tick", this::id_6921)
        .min(16.0F)
        .max(1024.0F)
        .step(16.0F)
        .defaultValue(256.0F);
    private final BooleanSetting disableBlockEntities = new BooleanSetting(this, "Disable Block Entities").defaultValue(false);
    private final BooleanSetting blockEntityDistance = new BooleanSetting(this, "Block Entity Distance").defaultValue(true);
    private final SliderSetting blockEntityRange = new SliderSetting(this, "Block Entity Range", this::id_6924)
        .min(8.0F)
        .max(128.0F)
        .step(4.0F)
        .defaultValue(64.0F);
    private final BooleanSetting entityDistance = new BooleanSetting(this, "Entity Distance").defaultValue(false);
    private final SliderSetting entityRange = new SliderSetting(this, "Entity Range", this::id_2337)
        .min(16.0F)
        .max(256.0F)
        .step(8.0F)
        .defaultValue(128.0F);
    private final BooleanSetting cullInvisibleEntities = new BooleanSetting(this, "Cull Invisible Entities").defaultValue(false);
    private final BooleanSetting disableWeather = new BooleanSetting(this, "Disable Weather").defaultValue(false);
    private final BooleanSetting disableClouds = new BooleanSetting(this, "Disable Clouds").defaultValue(false);
    private final BooleanSetting disableEnchantGlint = new BooleanSetting(this, "Disable Enchant Glint").defaultValue(false);
    private final BooleanSetting disableNausea = new BooleanSetting(this, "Disable Nausea").defaultValue(true);
    private int id_4129;
    private static OptimizationModule instance;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_1399 = 11398020;
    private static final int id_6935 = 948421357;

    public OptimizationModule() {
        instance = this;
    }

    public boolean id_6937() {
        return this.isEnabled() && this.disableEnchantGlint.isEnabled();
    }

    public static OptimizationModule getInstance() {
        return instance;
    }

    public boolean id_6939(ParticleEffect particleEffect) {
        boolean var2 = false;

        if (this.isEnabled()) {
            if (!this.disableParticles.isEnabled()) {
                if (!this.particleBudget.isEnabled()) {
                    var2 = true;
                } else if (this.id_4129 < Math.round(this.particlesPerTick.getCurrentValue())) {
                    this.id_4129++;
                    var2 = true;
                } else {
                    var2 = false;
                }
            } else {
                var2 = false;
            }
        } else {
            var2 = true;
        }

        return var2;
    }

    public boolean id_6941() {
        return this.isEnabled() && this.disableParticles.isEnabled();
    }

    private boolean id_6921() {
        int var5 = this.particleBudget.isEnabled() && !this.disableParticles.isEnabled() ? 0 : 1;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 2773;
        }

        return var5 != 0;
    }

    private void onTick(TickEvent event) {
        this.id_4129 = 0;
    }

    private boolean id_2337() {
        return !this.entityDistance.isEnabled();
    }

    private boolean id_6924() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.blockEntityDistance.isEnabled() || this.disableBlockEntities.isEnabled();
        }
    }

    public boolean id_6943(BlockEntity blockEntity) {
        if (!this.isEnabled() || blockEntity == null) {
            return true;
        } else if (this.disableBlockEntities.isEnabled()) {
            return false;
        } else if (this.blockEntityDistance.isEnabled() && mc.player != null) {
            double blockEntityRange = this.blockEntityRange.getCurrentValue();
            return mc.player.squaredDistanceTo(blockEntity.getPos().toCenterPos()) <= blockEntityRange * blockEntityRange;
        } else {
            return true;
        }
    }

    public boolean isInvisible(Entity entity) {
        if (!this.isEnabled() || entity == null || entity == mc.player || entity instanceof PlayerEntity) {
            return true;
        } else if (this.cullInvisibleEntities.isEnabled() && entity.isInvisible()) {
            return false;
        } else if (this.entityDistance.isEnabled() && mc.player != null) {
            double entityRange = this.entityRange.getCurrentValue();
            return mc.player.squaredDistanceTo(entity) <= entityRange * entityRange;
        } else {
            return true;
        }
    }

    public boolean id_6945() {
        return this.isEnabled() && this.disableNausea.isEnabled();
    }

    public boolean id_6946() {
        return this.isEnabled() && this.disableWeather.isEnabled();
    }

    public boolean id_6948() {
        return this.isEnabled() && this.disableClouds.isEnabled();
    }
}
