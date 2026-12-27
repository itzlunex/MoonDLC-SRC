package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.hit.HitResult.Type;

public abstract class TargetEspRenderer implements ClientHolder {
    public static final TimedAnimation TIMED_ANIMATION = null;
    public static final TimedAnimation TIMED_ANIMATION2 = null;
    public static LivingEntity entity3;
    public float timedAnimation = 0.0F;
    public float timedAnimation2 = 0.0F;
    public static float id_8361;
    public static float id_6800;
    private static double id_1133;
    private static double id_8362;
    private static double id_0405;
    private static double id_1899;
    private static double id_4067;
    private static double id_6392;

    private LivingEntity getEntity() {
        if (TargetEspModule.getInstance().getLook().isEnabled()) {
            return mc.world != null
                    && mc.crosshairTarget instanceof EntityHitResult entityHitResult
                    && entityHitResult.getType() == Type.ENTITY
                    && entityHitResult.getEntity() instanceof LivingEntity entity
                ? entity
                : null;
        } else {
            return TargetUtil.getEntity();
        }
    }

    public float getAngle(float delta) {
        return MathHelper.lerp(delta, id_6800, id_8361);
    }

    public static double id_4037() {
        return id_0405;
    }

    public abstract void updateTarget();

    public void id_8172(long speedMs, String name, float size, float inSize, float outSize) {
        this.timedAnimation = (float)TIMED_ANIMATION.getValue();
        this.timedAnimation2 = (float)TIMED_ANIMATION2.getValue();
        TIMED_ANIMATION2.update();

        double var7 = switch (name) {
            case "In" -> inSize;
            case "Out" -> outSize;
            default -> size;
        };
        TIMED_ANIMATION2.computeTimedAnimation(this.shouldShowLooked() ? size : var7, speedMs, EasingFunction.SINE_OUT);
        TIMED_ANIMATION.update();
        TIMED_ANIMATION.computeTimedAnimation(this.shouldShowLooked() ? 1.0 : 0.0, speedMs, EasingFunction.SINE_OUT);
    }

    public void rememberTarget() {
        LivingEntity entity = this.getEntity();
        if (entity != null) {
            entity3 = entity;
        }
    }

    public static void id_8161() {
        float timedAnimation = (float)TIMED_ANIMATION.getValue();
        float targetValue = (float)TIMED_ANIMATION.getTargetValue();
        boolean lastPosition = TargetEspModule.getInstance().lastPosition.isEnabled();
        boolean var3 = lastPosition && targetValue == 0.0 && timedAnimation <= 0.9F;
        if (entity3 != null && !var3) {
            id_1899 = RandomMath.lerpToFrame((float)entity3.prevX, (float)entity3.getX());
            id_4067 = RandomMath.lerpToFrame((float)entity3.prevY, (float)entity3.getY());
            id_6392 = RandomMath.lerpToFrame((float)entity3.prevZ, (float)entity3.getZ());
        }

        id_1133 = id_1899;
        id_8362 = id_4067;
        id_0405 = id_6392;
        id_6800 = id_8361;
        boolean var4 = mc.player != null && !mc.player.isOnGround() && !mc.player.isClimbing() && !mc.player.isSwimming();
        float end = var4 ? 1.15F : 1.0F;
        id_8361 = MathHelper.lerp(0.1F, id_8361, end);
    }

    public abstract void render(Render3DEvent event);

    public boolean id_5399() {
        return false;
    }

    public LivingEntity getEntity3() {
        return entity3;
    }

    public boolean shouldShowLooked() {
        if (TargetEspModule.getInstance().getLook().isEnabled()) {
            return mc.world != null && mc.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getType() == Type.ENTITY
                ? entityHitResult.getEntity() instanceof LivingEntity
                : false;
        } else {
            return TargetUtil.getEntity() != null;
        }
    }

    public Vec3d computePosition(LivingEntity target) {
        float tickDelta = mc.getRenderTickCounter().getTickDelta(false);
        double x = RandomMath.lerp(target.prevX, target.getX(), tickDelta);
        double y = RandomMath.lerp(target.prevY, target.getY(), tickDelta);
        double z = RandomMath.lerp(target.prevZ, target.getZ(), tickDelta);
        return new Vec3d(x, y, z);
    }

    public float getTimedAnimation() {
        return (float)TIMED_ANIMATION.getValue();
    }

    public static double id_4040() {
        return id_8362;
    }

    public static double id_4036() {
        return id_1133;
    }

    public boolean isVisible() {
        return mc.player != null && mc.world != null ? TIMED_ANIMATION.getValue() > 0.0 : false;
    }
}
