package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3532;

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
        if (mc.field_1724 == null || mc.field_1687 == null || mc.field_1755 != null) {
            return;
        }

        class_1309 bestTarget = null;
        double bestDist = this.range.id_1840();

        for (class_1297 entity : mc.field_1687.method_18112()) {
            if (!(entity instanceof class_1309 living) || living == mc.field_1724 || !living.method_5805()) {
                continue;
            }
            double dist = mc.field_1724.method_5739(living);
            if (dist <= bestDist) {
                bestDist = dist;
                bestTarget = living;
            }
        }

        if (bestTarget == null) {
            return;
        }

        class_243 eyePos = mc.field_1724.method_33571();
        class_243 targetPos = bestTarget.method_19538().method_1031(0.0, bestTarget.method_17682() * 0.5, 0.0);
        double dx = targetPos.field_1352 - eyePos.field_1352;
        double dy = targetPos.field_1351 - eyePos.field_1351;
        double dz = targetPos.field_1350 - eyePos.field_1350;
        double horiz = Math.sqrt(dx * dx + dz * dz);

        float targetYaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float targetPitch = (float) (-Math.toDegrees(Math.atan2(dy, horiz)));

        float yawDiff = class_3532.method_15393(targetYaw - mc.field_1724.method_36454());
        float pitchDiff = class_3532.method_15393(targetPitch - mc.field_1724.method_36455());

        if (Math.abs(yawDiff) > this.fov.id_1840()) {
            return;
        }

        float step = this.speed.id_1840();
        mc.field_1724.method_36456(mc.field_1724.method_36454() + class_3532.method_15363(yawDiff, -step, step));
        mc.field_1724.method_36457(class_3532.method_15363(mc.field_1724.method_36455() + class_3532.method_15363(pitchDiff, -step, step), -90.0F, 90.0F));
    }
}
