package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.mixin.accessors.EntityAccessor;

public class RotationController implements ClientHolder {
    private static final RotationController ROTATION_CONTROLLER = new RotationController();
    private RotationRequest lastRequest;
    private final PriorityTaskQueue taskQueue = new PriorityTaskQueue();
    private Rotation currentRotation;
    private Rotation previousRotation;
    private Rotation serverRotation = Rotation.ZERO;

    public void init() {
        MovementInputHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler<RotationMovement>(this::id_11105));
        RotationUpdateHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler<PacketEvent>(this::updateServerRotation));
        PlayerInputHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler<MovementInputEvent>(RotationController::id_4098));
        MovementTickHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler<MovementTickHandlers>(this::id_8588));
    }

    private float angleDifference(float first, float second) {
        return MathHelper.wrapDegrees(first - second);
    }

    public Rotation getCurrentRotation() {
        return this.currentRotation;
    }

    public RotationRequest getActiveRequest() {
        return this.taskQueue.getRequest() != null ? (RotationRequest)this.taskQueue.getRequest() : this.lastRequest;
    }

    public static RotationController getInstance() {
        return ROTATION_CONTROLLER;
    }

    public Rotation getEffectiveRotation() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else if (mc.player == null) {
            return Rotation.ZERO;
        } else {
            return this.currentRotation != null ? this.currentRotation : AimPointUtil.createRotation(mc.player.getRotationClient());
        }
    }

    public Rotation getServerRotation() {
        return this.serverRotation;
    }

    private static void id_4098(MovementInputEvent event) {
    }

    public void rotateTo(Rotation rotation, RotationSettings settings, RotationPriority priority, Object owner) {
        this.submit(settings.computeRotationRequest(rotation, owner), priority, owner);
    }

    private void id_11105(RotationMovement rotationMovement) {
        if (BlockPlaceUtil.overrideYaw != null) {
            rotationMovement.setPosition2(EntityAccessor.callMovementInputToVelocity(rotationMovement.getPosition(), rotationMovement.id_9391(), BlockPlaceUtil.overrideYaw));
            return;
        }

        if (this.getActiveRequest() != null) {
            if (this.getActiveRequest().id_6020()) {
                rotationMovement.setPosition2(EntityAccessor.callMovementInputToVelocity(rotationMovement.getPosition(), rotationMovement.id_9391(), this.getEffectiveRotation().getYaw()));
                return;
            }
        }
    }

    private void setCurrentRotation(Rotation rotation) {
        this.previousRotation = rotation == null
            ? (this.currentRotation != null ? this.currentRotation : (mc.player != null ? new Rotation(mc.player.getYaw(), mc.player.getPitch()) : Rotation.ZERO))
            : this.currentRotation;
        this.currentRotation = rotation;
    }

    private void updateServerRotation(PacketEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (event.isSend()) {
            Rotation rotation;
            if (event.packet() instanceof PlayerMoveC2SPacket packet) {
                if (!packet.changesLook()) {
                    return;
                }

                rotation = new Rotation(packet.getYaw(1.0F), packet.getPitch(1.0F));
            } else {
                if (!(event.packet() instanceof PlayerPositionLookS2CPacket packet2)) {
                    return;
                }

                rotation = new Rotation(packet2.change().yaw(), packet2.change().pitch());
            }

            if (!RotationUpdateHandlers.getInstance().id_9595()) {
                this.serverRotation = rotation;
            }
        }
    }

    private void id_8588(MovementTickHandlers movementTickHandlers) {
        if (mc.player != null) {
            this.updateLastRequest();
            return;
        }
    }

    private void submit(RotationRequest request, RotationPriority priority, Object owner) {
        if (!LauncherSession.isTampered()) {
            this.taskQueue.add(new PriorityTask(request.id_6027(), priority.getPriority(), owner, request));
            return;
        }

        throw null;
    }

    public void aimAt(VecRotation target, LivingEntity entity, RotationSettings settings, RotationPriority priority, Object owner) {
        this.submit(settings.computeRotationRequest(target.rotation(), target.vec(), entity, owner), priority, owner);
    }

    private void updateLastRequest() {
        this.updateLastRequest(true);
    }

    private void updateLastRequest(boolean var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        RotationRequest lastRequest = this.getActiveRequest();
        if (lastRequest != null) {
            Rotation rotation2 = AimPointUtil.createRotation(mc.player.getRotationClient());
            RotationRequest rotationRequest = (RotationRequest)this.taskQueue.getRequest();
            if (rotationRequest == null) {
                double var5 = this.id_11125(this.serverRotation, rotation2);
                if (var5 < lastRequest.id_6031()) {
                    if (this.currentRotation != null) {
                        float gcd = MouseSensitivityUtil.getGcd();
                        float var8 = mc.player.getYaw() - this.currentRotation.getYaw();
                        float var9 = mc.player.getPitch() - this.currentRotation.getPitch();
                        long var10 = Math.round(var8 / gcd);
                        long var12 = Math.round(var9 / gcd);
                        mc.player.setYaw(this.currentRotation.getYaw() + (float)var10 * gcd);
                        mc.player.setPitch(this.currentRotation.getPitch() + (float)var12 * gcd);
                    }

                    this.setCurrentRotation(null);
                    this.lastRequest = null;
                    return;
                }
            }

            Rotation rotation = lastRequest.computeRotation(this.currentRotation != null ? this.currentRotation : rotation2, rotationRequest == null).snappedToGcd();
            this.setCurrentRotation(rotation);
            if (lastRequest.id_6029()) {
                mc.player.setYaw(rotation.getYaw());
                mc.player.setPitch(rotation.getPitch());
            }

            this.lastRequest = lastRequest;
            if (var1) {
                this.taskQueue.id_6728(1);
            }
        }
    }

    public void id_8683() {
        if (mc.player != null) {
            this.updateLastRequest(false);
            return;
        }
    }

    public void id_8703(Object object) {
        this.taskQueue.id_6724(object);
        if (this.lastRequest != null && this.lastRequest.getOwner() == object) {
            this.lastRequest = null;
        }

        RotationRequest rotationRequest = (RotationRequest)this.taskQueue.getRequest();
        if (rotationRequest == null || rotationRequest.getOwner() == object) {
            this.setCurrentRotation(null);
        }
    }

    public void setServerRotation(Rotation serverRotation) {
        this.serverRotation = serverRotation;
    }

    public PriorityTaskQueue getTaskQueue() {
        return this.taskQueue;
    }

    public void setLastRequest(RotationRequest lastRequest) {
        this.lastRequest = lastRequest;
    }

    private double id_11125(Rotation serverRotation, Rotation rotation2) {
        return Math.hypot(MathHelper.abs(this.angleDifference(serverRotation.getYaw(), rotation2.getYaw())), MathHelper.abs(this.angleDifference(serverRotation.getPitch(), rotation2.getPitch())));
    }

    public void setPreviousRotation(Rotation previousRotation) {
        this.previousRotation = previousRotation;
    }

    public void updateCurrentRotation(Rotation currentRotation) {
        this.currentRotation = currentRotation;
    }

    public RotationRequest getLastRequest() {
        return this.lastRequest;
    }

    public Rotation getRotation() {
        if (mc.player == null) {
            return Rotation.ZERO;
        } else {
            return this.previousRotation != null ? this.previousRotation : AimPointUtil.createRotation(mc.player.getRotationClient());
        }
    }
}
