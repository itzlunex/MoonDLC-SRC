package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.BlockPos;
import net.minecraft.text.Text;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;

@ModuleInfo(name = "Packet Logger", category = ModuleCategory.RENDER, desc = "Logs outgoing packets to chat/console for debugging")
public class PacketLoggerModule extends ModuleBase {
    private long lastTime = 0L;
    private int id_8368 = 0;
    private final EventListener<PacketSendEvent> packetSendListener = this::onPacketSend;
    private static final int Cls_049 = 2048053497;
    private static final int id_3739 = -1591532940;

    @Override
    public void onEnable() {
        this.sendMessage("Packet Logger Enabled. Logging C2S packets.");
        this.id_8368 = 0;
        this.lastTime = System.currentTimeMillis();
    }

    private void onPacketSend(PacketSendEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        Packet packet = event.getPacket();
        long now = System.currentTimeMillis();
        if (now - this.lastTime > 40L) {
            this.id_8368++;
        }

        this.lastTime = now;
        String builder2 = null;
        if (packet instanceof PlayerMoveC2SPacket packet2) {
            String text = "Move";
            if (packet instanceof Full) {
                text = "Move.Full";
            } else if (packet instanceof LookAndOnGround) {
                text = "Move.Look";
            } else if (packet instanceof PositionAndOnGround) {
                text = "Move.Pos";
            }

            boolean changesPosition = packet2.changesPosition();
            boolean changesLook = packet2.changesLook();
            StringBuilder builder = new StringBuilder(String.format("[Tick %d] %s -> ", this.id_8368, text));
            if (changesPosition) {
                builder.append(String.format("Pos(%.4f, %.4f, %.4f) ", packet2.getX(0.0), packet2.getY(0.0), packet2.getZ(0.0)));
            }

            if (changesLook) {
                float yaw = packet2.getYaw(0.0F);
                float pitch = packet2.getPitch(0.0F);
                float var19 = MathHelper.wrapDegrees(yaw - mc.player.prevYaw);
                float var20 = pitch - mc.player.prevPitch;
                builder.append(String.format("Rot(Y:%.4f, P:%.4f) Delta(dY:%.4f, dP:%.4f) ", yaw, pitch, var19, var20));
            }

            builder.append(String.format("Ground: %b", packet2.isOnGround()));
            builder2 = builder.toString();
        } else if (packet instanceof PlayerInteractEntityC2SPacket) {
            builder2 = String.format("[Tick %d] INTERACT_ENTITY", this.id_8368);
        } else if (packet instanceof PlayerInteractBlockC2SPacket packet3) {
            BlockHitResult blockHitResult = packet3.getBlockHitResult();
            BlockPos blockPos = blockHitResult.getBlockPos();
            String text = "[Tick %d] INTERACT_BLOCK -> Pos(%d, %d, %d) Face(%s) Hand(%s)";
            Object[] objects = new Object[6];
            objects[0] = this.id_8368;
            objects[1] = blockPos.getX();
            objects[2] = blockPos.getY();
            objects[3] = blockPos.getZ();
            objects[4] = blockHitResult.getSide().name();
            objects[5] = packet3.getHand().name();
            builder2 = String.format(text, objects);
        } else if (packet instanceof ClientCommandC2SPacket packet4) {
            builder2 = String.format("[Tick %d] COMMAND -> %s", this.id_8368, packet4.getMode().name());
        } else if (packet instanceof HandSwingC2SPacket packet5) {
            builder2 = String.format("[Tick %d] SWING -> Hand(%s)", this.id_8368, packet5.getHand().name());
        } else if (packet instanceof PlayerActionC2SPacket packet6) {
            builder2 = String.format(
                "[Tick %d] ACTION -> %s on Pos(%d, %d, %d)",
                this.id_8368,
                packet6.getAction().name(),
                packet6.getPos().getX(),
                packet6.getPos().getY(),
                packet6.getPos().getZ()
            );
        } else if (packet instanceof PlayerInteractItemC2SPacket packet7) {
            builder2 = String.format("[Tick %d] INTERACT_ITEM -> Hand(%s)", this.id_8368, packet7.getHand().name());
        } else if (packet instanceof UpdateSelectedSlotC2SPacket packet8) {
            builder2 = String.format("[Tick %d] HELD_ITEM_CHANGE -> Slot %d", this.id_8368, packet8.getSelectedSlot());
        }

        if (builder2 != null) {
            System.out.println(builder2);
            this.sendMessage(builder2);
        }
    }

    private void sendMessage(String builder2) {
        if (mc.player != null) {
            mc.player.sendMessage(Text.of("§8[§bLogger§8] §f" + builder2), false);
        }
    }
}
