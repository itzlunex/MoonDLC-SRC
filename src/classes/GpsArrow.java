package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.util.math.Vec2f;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Vector2i;

public class GpsArrow implements ClientHolder {
    private static final GpsArrow INSTANCE = null;
    private Vector2i vector2i = null;
    private Vector2i vector2i2 = null;
    private final TimedAnimation timedAnimation = new TimedAnimation();
    private final TimedAnimation timedAnimation2 = new TimedAnimation();

    public void setVector2i(Vector2i vector2i) {
        this.vector2i = vector2i;
    }

    public TimedAnimation getTimedAnimation2() {
        return this.timedAnimation2;
    }

    public static GpsArrow getInstance() {
        return INSTANCE;
    }

    public Vector2i getVector2i() {
        return this.vector2i;
    }

    public void render(DrawContext drawContext) {
        if (this.vector2i != null) {
            this.vector2i2 = this.vector2i;
        }

        if (drawContext != null) {
            float scale = GuiScale.getInstance().getScale();
            boolean var3 = this.vector2i == null;
            boolean var4 = this.vector2i2 == null;
            float var5 = !var4 ? this.getDistance(this.vector2i2) : this.getDistance(new Vector2i(0, 0));
            float var6 = 10.0F;
            float var7 = 3.0F;
            this.timedAnimation.update();
            this.timedAnimation2.update();
            this.timedAnimation.computeTimedAnimation(var5 <= var7 ? 0.0 : (var5 >= var6 ? 1.0 : (var5 - var7) / (var6 - var7)), 500L, EasingFunction.EXPO_OUT);
            this.timedAnimation2.computeTimedAnimation(var3 ? 0.0 : 1.0, 500L, EasingFunction.EXPO_OUT);
            if (!(this.timedAnimation.getValue() < 0.1) && !(this.timedAnimation2.getValue() < 0.1)) {
                float timedAnimation2 = (float)this.timedAnimation2.getValue();
                double var9 = this.timedAnimation.getValue() * timedAnimation2;
                float x2 = mc.getWindow().getScaledWidth() / 2.0F;
                float y2 = mc.getWindow().getScaledHeight() / 6.0F;
                float x = var3 ? 0.0F : this.vector2i2.x;
                float y = var3 ? 0.0F : this.vector2i2.y;
                float deg = this.id_3151(new Vec2f(x, y)) - mc.player.getYaw();
                float var16 = 12.0F * scale;
                drawContext.getMatrices().push();
                drawContext.getMatrices().translate(x2, y2, 0.0F);
                drawContext.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(deg));
                drawContext.getMatrices().translate(-x2, -y2, 0.0F);
                Color color2 = ColorUtil.createColor(ThemeColorUtil.getCycledColor((int)var9), (int)(255.0 * var9));
                ClientColor color = new ClientColor(color2.getRed(), color2.getGreen(), color2.getBlue(), color2.getAlpha());
                ArrowsModule.getInstance().drawTexture(ClientDrawContext.of(drawContext), x2, y2 - var16 * 1.75F, 22.0F * scale, color, true);
                drawContext.getMatrices().pop();
                float y3 = y2 + var16 * (2.0F - timedAnimation2);
                Fonts.PRODUCT_SANS_BOLD.render(drawContext.getMatrices(), String.format("%.1f", var5) + "m", x2, y3, 8.0F * scale, ThemeColorUtil.getSecondaryColor((int)(255.0 * var9)));
            }
        }
    }

    private float id_3151(Vec2f vec2f) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player == null) {
            return 0.0F;
        }

        double var2 = vec2f.x - mc.player.getPos().x;
        double var4 = vec2f.y - mc.player.getPos().z;
        return (float)(-Math.toDegrees(Math.atan2(var2, var4)));
    }

    private float getDistance(Vector2i vector2i) {
        double var2 = mc.player.getPos().x - vector2i.x;
        double var4 = mc.player.getPos().z - vector2i.y;
        return MathHelper.sqrt((float)(var2 * var2 + var4 * var4));
    }

    public TimedAnimation getTimedAnimation() {
        return this.timedAnimation;
    }

    public void setVector2i2(Vector2i vector2i) {
        this.vector2i2 = vector2i;
    }

    public Vector2i getVector2i2() {
        return this.vector2i2;
    }
}
