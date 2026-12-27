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

public final class Cls_762 {
    private final TrackedPosition id_10749 = new TrackedPosition();

    public Cls_762() {
    }

    public Vec3d id_4327() {
        return this.id_10749.getPos();
    }

    public void id_4362(Entity var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_10749.setPos(var1.getTrackedPosition().getPos());
    }

    private Vec3d id_7590(EntityPositionS2CPacket var1, Entity var2) {
        Vec3d var4 = null;

        if (var1.relatives().isEmpty()) {
            var4 = var1.change().position();
        } else {
            PlayerPosition var3 = new PlayerPosition(this.id_10749.getPos(), var2.getVelocity(), var2.getYaw(), var2.getPitch());
            var4 = PlayerPosition.apply(var3, var1.change(), var1.relatives()).position();
        }

        return var4;
    }

    public void id_4381(Vec3d var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_10749.setPos(var1);
    }

    public Vec3d id_4343(Packet var1, ClientWorld var2, Entity var3) {
        Vec3d var4;
        if (var1 instanceof EntityS2CPacket var6 && var6.isPositionChanged() && var6.getEntity(var2) == var3) {
            var4 = this.id_10749.withDelta(var6.getDeltaX(), var6.getDeltaY(), var6.getDeltaZ());
        } else if (var1 instanceof EntityPositionS2CPacket var7 && var7.entityId() == var3.getId()) {
            var4 = this.id_7590(var7, var3);
        } else {
            if (!(var1 instanceof EntityPositionSyncS2CPacket var5) || var5.id() != var3.getId()) {
                return null;
            }

            var4 = var5.values().position();
        }

        this.id_10749.setPos(var4);
        return var4;
    }
}
