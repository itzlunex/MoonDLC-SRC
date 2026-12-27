package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.screen.slot.Slot;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.RenderTickCounter;

@ModuleInfo(name = "Animation", category = ModuleCategory.RENDER, desc = "Animates selected actions")
public class AnimationModule extends ModuleBase {
    private static AnimationModule instance;
    private final MultiSelectSetting animate = new MultiSelectSetting(this, "Animate");
    private final MultiSelectOption playerList = new MultiSelectOption(this.animate, "Player List").select();
    private final MultiSelectOption inventory = new MultiSelectOption(this.animate, "Inventory").select();
    private final MultiSelectOption cameraZoom = new MultiSelectOption(this.animate, "Camera Zoom");
    private final MultiSelectOption chunkUpdate = new MultiSelectOption(this.animate, "Chunk Update").select();
    private final MultiSelectOption perspectiveChange = new MultiSelectOption(this.animate, "Perspective Change");
    private final MultiSelectOption chatMessages = new MultiSelectOption(this.animate, "Chat Messages").select();
    private final MultiSelectOption items = new MultiSelectOption(this.animate, "Items").select();
    private final ModeSetting chunkAnimation = new ModeSetting(this, "Chunk Animation", this::Cls_769);
    private final ModeOption quart = new ModeOption(this.chunkAnimation, "Quart").select();
    private final ModeOption circ = new ModeOption(this.chunkAnimation, "Circ");
    private final ModeOption sine = new ModeOption(this.chunkAnimation, "Sine");
    private final ModeOption cubic = new ModeOption(this.chunkAnimation, "Cubic");
    private final SliderSetting speed = new SliderSetting(this, "Speed", this::id_3892)
        .min(2.0F)
        .max(10.0F)
        .step(1.0F)
        .defaultValue(6.0F);
    private final TimedAnimation timedAnimation = new TimedAnimation();
    private boolean pressed;
    private Perspective perspective;
    private double id_3895;
    private double PositionRenderModule;
    private double Cls_331;
    private long lastTime;
    private final Map<Object, Float> map = new WeakHashMap<>();
    private static final int id_3897 = -948247072;
    private static final int id_3898 = 844824493;

    public AnimationModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.pressed = false;
        this.timedAnimation.setValue(0.0);
        this.reset();
    }

    @Override
    public void onDisable() {
        this.pressed = false;
        this.timedAnimation.setValue(0.0);
        this.reset();
    }

    private void updateTransition() {
        if (this.lastTime == 0L) {
            this.id_3895 = this.Cls_331;
        } else {
            double var1 = (System.nanoTime() - this.lastTime) / 3.2E8;
            if (var1 >= 1.0) {
                this.id_3895 = this.Cls_331;
                this.lastTime = 0L;
            } else {
                double var3 = Math.max(0.0, var1);
                double var5 = 1.0 - Math.pow(1.0 - var3, 3.0);
                this.id_3895 = this.PositionRenderModule + (this.Cls_331 - this.PositionRenderModule) * var5;
            }
        }
    }

    public double id_3906(double var1) {
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        var3 = Math.max(0.0, Math.min(1.0, var1));
        if (this.chunkAnimation.getSelected() != this.circ) {
            if (this.chunkAnimation.getSelected() != this.sine) {
                if (this.chunkAnimation.getSelected() == this.cubic) {
                    var5 = 1.0 - var3;
                    var7 = 1.0 - var5 * var5 * var5;
                } else {
                    var5 = 1.0 - var3;
                    var7 = 1.0 - var5 * var5 * var5 * var5;
                }
            } else {
                var7 = Math.sin(
                    var3
                        * 3.141592653589793
                        / 2.0
                );
            }
        } else {
            var7 = Math.sqrt(1.0 - Math.pow(var3 - 1.0, 2.0));
        }

        return var7;
    }

    private void reset() {
        this.perspective = null;
        this.id_3895 = 0.0;
        this.PositionRenderModule = 0.0;
        this.Cls_331 = 0.0;
        this.lastTime = 0L;
    }

    public boolean isCameraZoom() {
        return this.cameraZoom.isSelected();
    }

    public float id_3910(boolean var1) {
        double var2 = var1 ? 1.0 : 0.0;
        if (this.isEnabled() && this.isPerspectiveChange() && mc.options != null) {
            Perspective perspective = mc.options.getPerspective();
            if (this.perspective == null) {
                this.perspective = perspective;
                this.id_3895 = var2;
                this.PositionRenderModule = var2;
                this.Cls_331 = var2;
                return (float)var2;
            }

            this.updateTransition();
            if (perspective != this.perspective || var2 != this.Cls_331) {
                boolean var5 = perspective != this.perspective && !perspective.isFirstPerson() && !this.perspective.isFirstPerson();
                if (var5) {
                    this.id_3895 = 0.0;
                }

                this.perspective = perspective;
                this.PositionRenderModule = this.id_3895;
                this.Cls_331 = var2;
                this.lastTime = System.nanoTime();
            }

            this.updateTransition();
            return (float)Math.max(0.0, Math.min(1.0, this.id_3895));
        } else {
            this.id_3895 = var2;
            this.Cls_331 = var2;
            this.PositionRenderModule = var2;
            this.lastTime = 0L;
            this.perspective = mc.options == null ? null : mc.options.getPerspective();
            return (float)var2;
        }
    }

    public boolean isPerspectiveChange() {
        return this.perspectiveChange.isSelected();
    }

    private float id_3925(float var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            float var2 = Math.max(0.0F, Math.min(1.0F, var1));
            float var3 = 1.70158F;
            float var4 = var3 + 1.0F;
            return 1.0F
                + var4 * (float)Math.pow(var2 - 1.0F, 3.0)
                + var3 * (float)Math.pow(var2 - 1.0F, 2.0);
        }
    }

    public boolean isChatMessages() {
        return this.chatMessages.isSelected();
    }

    public boolean isItems() {
        return this.items.isSelected();
    }

    public float id_3928(long var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else if (this.isEnabled() && this.isInventory()) {
            float var3 = Math.min(1.0F, (float)(System.currentTimeMillis() - var1)
                    / Math.max(80.0F, this.speed.getValue() * 35.0F));
            return 0.86F + 0.14F * this.id_3925(var3);
        } else {
            return 1.0F;
        }
    }

    public float id_3931(Slot slot, boolean var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        float var3 = this.map.getOrDefault(slot, (Float)1.0F);
        float var4 = var2 ? 1.25F : 1.0F;
        float var5 = var2 ? 6.5F : 5.0F;
        float var6 = mc.getRenderTickCounter() != null ? mc.getRenderTickCounter().getLastFrameDuration() : 0.05F;
        float var7 = var3 + (var4 - var3) * (1.0F - (float)Math.exp((double)(-var5 * var6)));
        this.map.put(slot, var7);
        return var7;
    }

    public boolean isInventory() {
        return this.inventory.isSelected();
    }

    public boolean isPlayerList() {
        return this.playerList.isSelected();
    }

    public float getTimedAnimation() {
        if (this.isEnabled() && this.isPlayerList() && mc.options != null) {
            boolean pressed = mc.options.playerListKey.isPressed();
            if (pressed != this.pressed) {
                this.pressed = pressed;
                this.timedAnimation
                    .computeTimedAnimation(
                        pressed ? 1.0 : 0.0,
                        pressed ? 240L : 190L,
                        pressed ? EasingFunction.CUBIC_OUT : EasingFunction.CUBIC_IN_OUT
                    );
            }

            this.timedAnimation.update();
            return (float)Math.max(0.0, Math.min(1.0, this.timedAnimation.getValue()));
        } else {
            return 0.0F;
        }
    }

    public static AnimationModule getInstance() {
        return instance;
    }

    private boolean id_3892() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.chunkUpdate.isSelected();
    }

    private boolean Cls_769() {
        return !this.chunkUpdate.isSelected();
    }

    public boolean isChunkUpdate() {
        return this.chunkUpdate.isSelected();
    }

    public long id_3937() {
        long var1 = 0L;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        var1 = (long)(this.speed.getValue() * 100.0F);
        return var1;
    }
}
