package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "Aim Assist", category = ModuleCategory.COMBAT, desc = "Smoothly aims at nearby targets")
public class AimAssistModule extends ModuleBase {
    public final SliderSetting range = new SliderSetting(this, "Range")
        .min(2.0F)
        .max(6.0F)
        .step(0.1F)
        .defaultValue(4.5F);
    public final SliderSetting speed = new SliderSetting(this, "Speed")
        .min(1.0F)
        .max(20.0F)
        .step(0.5F)
        .defaultValue(8.0F);
    public final SliderSetting fov = new SliderSetting(this, "FOV")
        .min(15.0F)
        .max(180.0F)
        .step(5.0F)
        .defaultValue(90.0F);

    private final EventListener<TickEvent> onTick = this::handleTick;

    private void handleTick(TickEvent event) {
        if (mc.player == null || mc.world == null || mc.currentScreen != null) {
            return;
        }

        LivingEntity bestTarget = null;
        double bestDist = this.range.getCurrentValue();

        for (Entity entity : mc.world.getEntities()) {
            if (!(entity instanceof LivingEntity living) || living == mc.player || !living.isAlive()) {
                continue;
            }
            double dist = mc.player.distanceTo(living);
            if (dist <= bestDist) {
                bestDist = dist;
                bestTarget = living;
            }
        }

        if (bestTarget == null) {
            return;
        }

        Vec3d eyePos = mc.player.getEyePos();
        Vec3d targetPos = bestTarget.getPos().add(0.0, bestTarget.getHeight() * 0.5, 0.0);
        double dx = targetPos.x - eyePos.x;
        double dy = targetPos.y - eyePos.y;
        double dz = targetPos.z - eyePos.z;
        double horiz = Math.sqrt(dx * dx + dz * dz);

        float targetYaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float targetPitch = (float) (-Math.toDegrees(Math.atan2(dy, horiz)));

        float yawDiff = MathHelper.wrapDegrees(targetYaw - mc.player.getYaw());
        float pitchDiff = MathHelper.wrapDegrees(targetPitch - mc.player.getPitch());

        if (Math.abs(yawDiff) > this.fov.getCurrentValue()) {
            return;
        }

        float step = this.speed.getCurrentValue();
        mc.player.setYaw(mc.player.getYaw() + MathHelper.clamp(yawDiff, -step, step));
        mc.player.setPitch(MathHelper.clamp(mc.player.getPitch() + MathHelper.clamp(pitchDiff, -step, step), -90.0F, 90.0F));
    }
}
