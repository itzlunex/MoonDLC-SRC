package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;
import us.movy.moondlc.Moondlc;

public class AuraMovementCorrectionListener implements EventListener<MoveFixEvent> {
    public final AuraModule auraModule;

    public AuraMovementCorrectionListener(AuraModule auraModule) {
        this.auraModule = auraModule;
    }

    @Override
    public int getPriority() {
        return -100;
    }

    public void onEvent(MoveFixEvent event) {
        if (ClientAccess.mc.player != null && this.auraModule.target != null) {
            if (this.auraModule.auraAttackTiming.isOnGround()) {
                event.setSprint(false);
            } else if (this.auraModule.sprintMode.isSelected(this.auraModule.keepSprint) && this.auraModule.id_0497(event)) {
                event.setSprint(true);
            } else if (this.auraModule.sprintMode.isSelected(this.auraModule.legitOption) && this.auraModule.id_0499(event) && this.auraModule.isSneaking(event)) {
                event.setSprint(true);
            }

            if (!this.auraModule.moveFix.isSelected(this.auraModule.moveFixNone)) {
                RotationHandler rotationHandler = Moondlc.getInstance().getRotationHandler();
                if (rotationHandler.getCurrentTask() != null || !rotationHandler.isIdle()) {
                    float yaw = rotationHandler.getServerRotation().getYaw();
                    float forward = event.getForward();
                    float strafe = event.getStrafe();
                    if (forward != 0.0F || strafe != 0.0F) {
                        double var6;
                        if (this.auraModule.moveFix.isSelected(this.auraModule.targeted) && forward > 0.0F && strafe == 0.0F && this.auraModule.target != null) {
                            double var8 = this.auraModule.target.getX() - ClientAccess.mc.player.getX();
                            double var10 = this.auraModule.target.getZ() - ClientAccess.mc.player.getZ();
                            var6 = MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var10, var8)) - 90.0);
                        } else {
                            var6 = MathHelper.wrapDegrees(Math.toDegrees(MovementUtil.id_0509(ClientAccess.mc.player.getYaw(), forward, strafe)));
                        }

                        float[] values = AngleMath.id_0510(var6, yaw);
                        event.setForward(values[0]);
                        event.setStrafe(values[1]);
                    }
                }
            }
        }
    }
}
