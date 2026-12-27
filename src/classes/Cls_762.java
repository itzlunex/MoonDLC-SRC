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

    private static Set id_3481(EntityPositionS2CPacket var0) {
        return var0.relatives();
    }

    private static float JumpCirclesModule(Entity var0) {
        return var0.getPitch();
    }

    private static void id_5021(TrackedPosition var0, Vec3d var1) {
        var0.setPos(var1);
    }

    public Vec3d id_4327() {
        return this.id_10749.getPos();
    }

    private static Vec3d id_10953(PlayerPosition var0) {
        return var0.position();
    }

    private static Vec3d id_10954(Entity var0) {
        return var0.getVelocity();
    }

    public void id_4362(Entity var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        id_10955(this.id_10749, id_10956(var1.getTrackedPosition()));
    }

    private Vec3d id_7590(EntityPositionS2CPacket var1, Entity var2) {
        Vec3d var4 = null;

        if (id_3481(var1).isEmpty()) {
            var4 = id_10953(var1.change());
        } else {
            PlayerPosition var3 = new PlayerPosition(this.id_10749.getPos(), id_10954(var2), var2.getYaw(), JumpCirclesModule(var2));
            var4 = PlayerPosition.apply(var3, var1.change(), var1.relatives()).position();
        }

        return var4;
    }

    public void id_4381(Vec3d var1) {
        if (id_6145()) {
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

            var4 = id_10959(var5).position();
        }

        id_5021(this.id_10749, var4);
        return var4;
    }

    private static Vec3d id_10956(TrackedPosition var0) {
        return var0.getPos();
    }

    private static PlayerPosition id_10959(EntityPositionSyncS2CPacket var0) {
        return var0.values();
    }

    private static void id_10955(TrackedPosition var0, Vec3d var1) {
        var0.setPos(var1);
    }

    private static boolean id_6145() {
        return Cls_834.id_0025();
    }
}
