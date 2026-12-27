package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "Aim Assist", category = ModuleCategory.id_2772, desc = "Smoothly aims at nearby targets")
public class AimAssistModule extends ModuleBase {
    public final Cls_366 range = new Cls_366(this, "Range")
        .id_0154(2.0F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(4.5F);
    public final Cls_366 speed = new Cls_366(this, "Speed")
        .id_0154(1.0F)
        .id_0155(20.0F)
        .id_0156(0.5F)
        .id_0157(8.0F);
    public final Cls_366 fov = new Cls_366(this, "FOV")
        .id_0154(15.0F)
        .id_0155(180.0F)
        .id_0156(5.0F)
        .id_0157(90.0F);

    private final Cls_255<Cls_024> onTick = this::handleTick;

    private void handleTick(Cls_024 event) {
        if (mc.player == null || mc.world == null || mc.currentScreen != null) {
            return;
        }

        LivingEntity bestTarget = null;
        double bestDist = this.range.id_1840();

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

        if (Math.abs(yawDiff) > this.fov.id_1840()) {
            return;
        }

        float step = this.speed.id_1840();
        mc.player.setYaw(mc.player.getYaw() + MathHelper.clamp(yawDiff, -step, step));
        mc.player.setPitch(MathHelper.clamp(mc.player.getPitch() + MathHelper.clamp(pitchDiff, -step, step), -90.0F, 90.0F));
    }
}
