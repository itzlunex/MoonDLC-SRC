package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "Jump Effect", category = ModuleCategory.RENDER, desc = "Wave highlight on blocks when you jump")
public class JumpEffectModule extends ModuleBase {
    private final SliderSetting radius = new SliderSetting(this, "Radius")
        .min(2.0F)
        .max(8.0F)
        .step(1.0F)
        .defaultValue(4.0F);
    private final SliderSetting speed = new SliderSetting(this, "Speed")
        .min(300.0F)
        .max(2000.0F)
        .step(50.0F)
        .defaultValue(800.0F);
    private final BooleanSetting themeColor = new BooleanSetting(this, "Theme Color").defaultValue(true);
    private final ColorSetting color1 = new ColorSetting(this, "Color 1", this::isThemeColor)
        .defaultColor(
            new ClientColor(
                100.0F,
                200.0F,
                255.0F,
                255.0F
            )
        );
    private final ColorSetting color2 = new ColorSetting(this, "Color 2", this::id_11700)
        .defaultColor(
            new ClientColor(
                255.0F,
                100.0F,
                200.0F,
                255.0F
            )
        );
    private final List<JumpEffect> jumpEffects = new ArrayList<>();
    private boolean onGround = true;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int Cls_246 = 201255710;
    private static final int id_10171 = -510084701;

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.jumpEffects.clear();
        this.onGround = true;
    }

    int getColorAt(int offset) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else if (this.themeColor.isEnabled()) {
            ClientColor color = ThemeColorSetting.AutoToolModule();
            return color.toArgb();
        } else {
            float delta = (float)(
                (
                        Math.sin(
                                offset * 0.02
                                    + System.currentTimeMillis() * 0.002
                            )
                            + 1.0
                    )
                    / 2.0
            );
            ClientColor color = this.color1.getColor();
            ClientColor color2 = this.color2.getColor();
            float red = MathHelper.lerp(delta, color.getRed(), color2.getRed());
            float green = MathHelper.lerp(delta, color.getGreen(), color2.getGreen());
            float blue = MathHelper.lerp(delta, color.getBlue(), color2.getBlue());
            float alpha = MathHelper.lerp(delta, color.getAlpha(), color2.getAlpha());
            return new ClientColor(red, green, blue, alpha).toArgb();
        }
    }

    private boolean isThemeColor() {
        return this.themeColor.isEnabled();
    }

    private boolean id_11700() {
        return this.themeColor.isEnabled();
    }

    private void onTick(TickEvent event) {
        boolean onGround = false;

        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player == null || mc.world == null) {
            return;
        }

        onGround = mc.player.isOnGround();
        if (this.onGround) {
            if (!onGround) {
                BlockPos pos = mc.player.getBlockPos().down();
                this.jumpEffects.add(new JumpEffect(this, mc.world, pos, this.radius.getValue(), this.speed.getValue()));
            }
        }

        this.onGround = onGround;
        this.jumpEffects.removeIf(JumpEffect::isExpired);
    }

    private void onRender3D(Render3DEvent event) {
        if (!this.jumpEffects.isEmpty()) {
            for (JumpEffect jumpEffect : this.jumpEffects) {
                jumpEffect.render(event);
            }
        }
    }
}
