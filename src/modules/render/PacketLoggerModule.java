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

@ModuleInfo(name = "Packet Logger", category = ModuleCategory.Cls_213, desc = "Logs outgoing packets to chat/console for debugging")
public class PacketLoggerModule extends ModuleBase {
    private long id_8367 = 0L;
    private int id_8368 = 0;
    private final Cls_255<Cls_729> id_8369 = this::id_8370;
    private static final int Cls_049 = 2048053497;
    private static final int id_3739 = -1591532940;

    @Override
    public void nt() {
        id_8373(
            this,
            "Packet Logger Enable"
                .concat(id_8039("횄蔈煌ⷾ首瑘•鳥䢼❿鍿伦㮙鞢䈘㸎\ueae5䚨㕺\ue132巪ৗ\ue5c4", 249925583, 1945732523, id_8374(718701040) ^ 1066981735))
        );
        this.id_8368 = 0;
        this.id_8367 = System.currentTimeMillis();
    }

    private static String[] id_3443(String var0) {
        return var0.split("\u0006\u0010", -1);
    }

    private static String[] nh397gtmjde6xe(String var0) {
        return var0.split("\u0004\u001f", -1);
    }

    private static String id_8039(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -286448997 ^ var2 ^ var5 * 640279335 ^ Cls_049, 25) ^ id_3739);
        }

        return new String(var4);
    }

    private void id_8370(Cls_729 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Packet var2 = var1.id_2280();
        long var3 = System.currentTimeMillis();
        if (var3 - this.id_8367 > (40L)) {
            this.id_8368++;
        }

        this.id_8367 = var3;
        String var5 = null;
        if (var2 instanceof PlayerMoveC2SPacket var6) {
            String var13 = "Move";
            if (var2 instanceof Full) {
                var13 = "Move.Full";
            } else if (var2 instanceof LookAndOnGround) {
                var13 = "Move.Look";
            } else if (var2 instanceof PositionAndOnGround) {
                var13 = "Move.Pos";
            }

            boolean var14 = var6.changesPosition();
            boolean var15 = var6.changesLook();
            StringBuilder var16 = new StringBuilder(String.format("[Tick %d] %s -> ", this.id_8368, var13));
            if (var14) {
                var16.append(String.format("Pos(%.4f, %.4f, %.4f) ", var6.getX(0.0), var6.getY(0.0), var6.getZ(0.0)));
            }

            if (var15) {
                float var17 = var6.getYaw(0.0F);
                float var18 = var6.getPitch(0.0F);
                float var19 = MathHelper.wrapDegrees(var17 - mc.player.prevYaw);
                float var20 = var18 - mc.player.prevPitch;
                var16.append(String.format("Rot(Y:%.4f, P:%.4f) Delta(dY:%.4f, dP:%.4f) ", var17, var18, var19, var20));
            }

            var16.append(String.format("Ground: %b", var6.isOnGround()));
            var5 = var16.toString();
        } else if (var2 instanceof PlayerInteractEntityC2SPacket) {
            var5 = String.format("[Tick %d] INTERACT_ENTITY", this.id_8368);
        } else if (var2 instanceof PlayerInteractBlockC2SPacket var7) {
            BlockHitResult var23 = var7.getBlockHitResult();
            BlockPos var24 = var23.getBlockPos();
            String var27 = "[Tick %d] INTERACT_BLOCK -> Pos(%d, %d, %d) Face(%s) Hand(%s)";
            Object[] var10001 = new Object[6];
            var10001[0] = this.id_8368;
            var10001[1] = var24.getX();
            var10001[2] = var24.getY();
            var10001[3] = var24.getZ();
            var10001[4] = var23.getSide().name();
            var10001[5] = var7.getHand().name();
            var5 = String.format(var27, var10001);
        } else if (var2 instanceof ClientCommandC2SPacket var8) {
            var5 = String.format("[Tick %d] COMMAND -> %s", this.id_8368, var8.getMode().name());
        } else if (var2 instanceof HandSwingC2SPacket var9) {
            var5 = String.format("[Tick %d] SWING -> Hand(%s)", this.id_8368, var9.getHand().name());
        } else if (var2 instanceof PlayerActionC2SPacket var10) {
            var5 = String.format(
                "[Tick %d] ACTION -> %s on Pos(%d, %d, %d)",
                this.id_8368,
                var10.getAction().name(),
                var10.getPos().getX(),
                var10.getPos().getY(),
                var10.getPos().getZ()
            );
        } else if (var2 instanceof PlayerInteractItemC2SPacket var11) {
            var5 = String.format("[Tick %d] INTERACT_ITEM -> Hand(%s)", this.id_8368, var11.getHand().name());
        } else if (var2 instanceof UpdateSelectedSlotC2SPacket var12) {
            var5 = String.format("[Tick %d] HELD_ITEM_CHANGE -> Slot %d", this.id_8368, var12.getSelectedSlot());
        }

        if (var5 != null) {
            System.out.println(var5);
            this.id_8376(var5);
        }
    }

    private void id_8376(String var1) {
        if (mc.player != null) {
            mc.player.sendMessage(Text.of("§8[§bLogger§8] §f" + var1), false);
        }
    }

    private static String id_8378(String var0, int var1, int var2, int var3) {
        return id_8039(var0, var1, var2, var3);
    }

    private static void id_8373(PacketLoggerModule var0, String var1) {
        var0.id_8376(var1);
    }

    private static int id_8374(int var0) {
        return Integer.reverse(var0);
    }
}
