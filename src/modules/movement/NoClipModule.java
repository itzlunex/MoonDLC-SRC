package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.network.packet.Packet;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;

@ModuleInfo(name = "NoClip", category = ModuleCategory.MOVEMENT, desc = "Attempts to phase through blocks and desync position safely")
public class NoClipModule extends ModuleBase {
    private final List<Packet> packets = new CopyOnWriteArrayList<>();
    private boolean id_9630 = false;
    private boolean id_3414 = false;
    private final EventListener<PacketSendEvent> packetSendListener = this::onPacketSend;
    private final EventListener<BlockCollisionShapeEvent> blockCollisionShapeListener = NoClipModule::onBlockCollisionShape;
    private final EventListener<TickEvent> tickListener = this::onTick;

    @Override
    public void onEnable() {
        this.packets.clear();
        this.id_9630 = false;
        this.id_3414 = false;
    }

    @Override
    public void onDisable() {
        if (!this.id_3414 && this.id_9630 && mc.player != null && mc.player.networkHandler != null) {
            double x = mc.player.getX();
            double y = mc.player.getY();
            double z = mc.player.getZ();
            float yaw = mc.player.getYaw();
            float pitch = mc.player.getPitch();
            mc.player
                .networkHandler
                .sendPacket(
                    new Full(
                        x - 5000.0,
                        y,
                        z - 5000.0,
                        yaw,
                        pitch,
                        false,
                        false
                    )
                );
            mc.player.networkHandler.sendPacket(new Full(x, y, z, yaw, pitch, mc.player.isOnGround(), false));
        }

        if (mc.player != null && mc.player.networkHandler != null && !this.packets.isEmpty()) {
            boolean var14 = ModuleFlags.id_4385;

            try {
                ModuleFlags.id_4385 = true;

                for (Packet packet : this.packets) {
                    mc.player.networkHandler.sendPacket(packet);
                }
            } finally {
                ModuleFlags.id_4385 = var14;
            }

            this.packets.clear();
        }
    }

    private void onPacketSend(PacketSendEvent event) {
        if (mc.player != null) {
            Packet packet = event.getPacket();
            if (packet instanceof PlayerMoveC2SPacket) {
                this.packets.add(packet);
                event.cancel();
            }
        }
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            mc.player.setVelocity(mc.player.getVelocity().x, 0.0, mc.player.getVelocity().z);
            Box box = mc.player.getBoundingBox().expand(0.001);
            int minX = MathHelper.floor(box.minX);
            int minY = MathHelper.floor(box.minY);
            int minZ = MathHelper.floor(box.minZ);
            int maxX = MathHelper.floor(box.maxX);
            int maxY = MathHelper.floor(box.maxY);
            int maxZ = MathHelper.floor(box.maxZ);
            long var9 = 0L;
            long var11 = 0L;

            for (int minX2 = minX; minX2 <= maxX; minX2++) {
                for (int minY2 = minY; minY2 <= maxY; minY2++) {
                    for (int minZ2 = minZ; minZ2 <= maxZ; minZ2++) {
                        BlockPos pos = new BlockPos(minX2, minY2, minZ2);
                        BlockState blockState = mc.world.getBlockState(pos);
                        var9++;
                        if (blockState.isSolid()) {
                            var11++;
                        }
                    }
                }
            }

            boolean var27 = var11 == 0L;
            boolean var28 = var11 > 0L && var11 < var9;
            if (!this.id_9630 && var28) {
                double x = mc.player.getX();
                double y = mc.player.getY();
                double z = mc.player.getZ();
                float yaw = mc.player.getYaw();
                float pitch = mc.player.getPitch();
                boolean onGround = mc.player.isOnGround();

                for (int i = 0; i < 2; i++) {
                    mc.player.networkHandler.sendPacket(new Full(x, y, z, yaw, pitch, onGround, false));
                }

                this.id_9630 = true;
            } else {
                if (this.id_9630 && var27) {
                    this.id_3414 = true;
                    this.toggle();
                }
            }
        }
    }

    private static void onBlockCollisionShape(BlockCollisionShapeEvent event) {
        event.cancel();
    }
}
