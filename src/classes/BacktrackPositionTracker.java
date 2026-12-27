package us.m0vy.moondlc.m0vyguard;

import java.util.Set;
import net.minecraft.entity.player.PlayerPosition;
import net.minecraft.network.packet.s2c.play.EntityPositionSyncS2CPacket;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.TrackedPosition;

public final class BacktrackPositionTracker {
    private final TrackedPosition trackedPosition = new TrackedPosition();

    public BacktrackPositionTracker() {
    }

    public Vec3d getPos() {
        return this.trackedPosition.getPos();
    }

    public void setPos(Entity target) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.trackedPosition.setPos(target.getTrackedPosition().getPos());
    }

    private Vec3d computePosition(EntityPositionS2CPacket packet, Entity entity) {
        Vec3d position = null;

        if (packet.relatives().isEmpty()) {
            position = packet.change().position();
        } else {
            PlayerPosition playerPosition = new PlayerPosition(this.trackedPosition.getPos(), entity.getVelocity(), entity.getYaw(), entity.getPitch());
            position = PlayerPosition.apply(playerPosition, packet.change(), packet.relatives()).position();
        }

        return position;
    }

    public void setPos(Vec3d pos) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.trackedPosition.setPos(pos);
    }

    public Vec3d computePosition(Packet packet, ClientWorld world, Entity entity) {
        Vec3d position;
        if (packet instanceof EntityS2CPacket packet2 && packet2.isPositionChanged() && packet2.getEntity(world) == entity) {
            position = this.trackedPosition.withDelta(packet2.getDeltaX(), packet2.getDeltaY(), packet2.getDeltaZ());
        } else if (packet instanceof EntityPositionS2CPacket packet3 && packet3.entityId() == entity.getId()) {
            position = this.computePosition(packet3, entity);
        } else {
            if (!(packet instanceof EntityPositionSyncS2CPacket packet4) || packet4.id() != entity.getId()) {
                return null;
            }

            position = packet4.values().position();
        }

        this.trackedPosition.setPos(position);
        return position;
    }
}
