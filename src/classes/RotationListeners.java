package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.Moondlc;

public class RotationListeners {
    private final EventListener<TickEvent> tickListener = RotationListeners::onTick;
    private final EventListener<Render3DEvent> render3DListener = RotationListeners::onRender3D;
    private final EventListener<MoveFixEvent> moveFixListener = this::onMoveFix;

    public RotationListeners() {
        Moondlc.getInstance().getEventManager().register(this);
    }

    private static void onRender3D(Render3DEvent event) {
        Moondlc.getInstance().getRotationHandler().id_4858(event.getTickDelta());
    }

    private void onMoveFix(MoveFixEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        RotationHandler rotationHandler = Moondlc.INSTANCE.getRotationHandler();
        RotationTask currentTask = rotationHandler.getCurrentTask();
        if (!rotationHandler.isIdle() && currentTask != null && currentTask.getMovementCorrection() == MovementCorrection.SILENT && !this.id_4859()) {
            event.correctMovement(Moondlc.getInstance().getRotationHandler().getServerRotation().getYaw());
        }
    }

    private boolean id_4859() {
        AuraModule auraModule = AuraModule.getInstance();
        return auraModule.isEnabled() && auraModule.getTarget() != null && (auraModule.moveFix.isSelected(auraModule.silent) || auraModule.moveFix.isSelected(auraModule.free));
    }

    private static void onTick(TickEvent event) {
        Moondlc.getInstance().getRotationHandler().id_0559();
    }
}
