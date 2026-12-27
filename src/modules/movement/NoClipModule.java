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

@ModuleInfo(name = "NoClip", category = ModuleCategory.id_2773, desc = "Attempts to phase through blocks and desync position safely")
public class NoClipModule extends ModuleBase {
    private final List<Packet> id_8163 = new CopyOnWriteArrayList<>();
    private boolean id_9630 = false;
    private boolean id_3414 = false;
    private final Cls_255<Cls_729> id_9817 = this::Cls_316;
    private final Cls_255<Cls_301> id_7827 = NoClipModule::id_0725;
    private final Cls_255<Cls_024> id_8017 = this::id_5186;

    @Override
    public void nt() {
        this.id_8163.clear();
        this.id_9630 = false;
        this.id_3414 = false;
    }

    @Override
    public void nc() {
        if (!this.id_3414 && this.id_9630 && mc.player != null && mc.player.networkHandler != null) {
            double var1 = mc.player.getX();
            double var3 = mc.player.getY();
            double var5 = mc.player.getZ();
            float var7 = id_10733(mc.player);
            float var8 = id_10734(mc.player);
            mc.player
                .networkHandler
                .sendPacket(
                    new Full(
                        var1 - 5000.0,
                        var3,
                        var5 - 5000.0,
                        var7,
                        var8,
                        false,
                        false
                    )
                );
            mc.player.networkHandler.sendPacket(new Full(var1, var3, var5, var7, var8, id_0300(mc.player), false));
        }

        if (mc.player != null && mc.player.networkHandler != null && !this.id_8163.isEmpty()) {
            boolean var14 = Cls_768.id_4385;

            try {
                Cls_768.id_4385 = true;

                for (Packet var15 : this.id_8163) {
                    mc.player.networkHandler.sendPacket(var15);
                }
            } finally {
                Cls_768.id_4385 = var14;
            }

            this.id_8163.clear();
        }
    }

    private static float id_10733(ClientPlayerEntity var0) {
        return var0.getYaw();
    }

    private static float id_10734(ClientPlayerEntity var0) {
        return var0.getPitch();
    }

    private static String[] id_10736(String var0) {
        return var0.split("\u0006\u001c", -1);
    }

    private void Cls_316(Cls_729 var1) {
        if (mc.player != null) {
            Packet var2 = var1.id_2280();
            if (var2 instanceof PlayerMoveC2SPacket) {
                this.id_8163.add(var2);
                var1.id_4322();
            }
        }
    }

    private static boolean id_0300(ClientPlayerEntity var0) {
        return var0.isOnGround();
    }

    private void id_5186(Cls_024 var1) {
        if (mc.player != null && mc.world != null) {
            mc.player.setVelocity(mc.player.getVelocity().x, 0.0, mc.player.getVelocity().z);
            Box var2 = mc.player.getBoundingBox().expand(0.001);
            int var3 = MathHelper.floor(var2.minX);
            int var4 = MathHelper.floor(var2.minY);
            int var5 = MathHelper.floor(var2.minZ);
            int var6 = MathHelper.floor(var2.maxX);
            int var7 = MathHelper.floor(var2.maxY);
            int var8 = MathHelper.floor(var2.maxZ);
            long var9 = 0L;
            long var11 = 0L;

            for (int var13 = var3; var13 <= var6; var13++) {
                for (int var14 = var4; var14 <= var7; var14++) {
                    for (int var15 = var5; var15 <= var8; var15++) {
                        BlockPos var16 = new BlockPos(var13, var14, var15);
                        BlockState var17 = mc.world.getBlockState(var16);
                        var9++;
                        if (var17.isSolid()) {
                            var11++;
                        }
                    }
                }
            }

            boolean var27 = var11 == 0L;
            boolean var28 = var11 > 0L && var11 < var9;
            if (!this.id_9630 && var28) {
                double var29 = mc.player.getX();
                double var30 = mc.player.getY();
                double var19 = mc.player.getZ();
                float var21 = mc.player.getYaw();
                float var22 = mc.player.getPitch();
                boolean var23 = mc.player.isOnGround();

                for (int var24 = 0; var24 < 2; var24++) {
                    mc.player.networkHandler.sendPacket(new Full(var29, var30, var19, var21, var22, var23, false));
                }

                this.id_9630 = true;
            } else {
                if (this.id_9630 && var27) {
                    this.id_3414 = true;
                    this.id_3000();
                }
            }
        }
    }

    private static void id_0725(Cls_301 var0) {
        var0.id_4322();
    }

    private static String[] nxryv4u1zbon(String var0) {
        return var0.split("\u0007\u001a", -1);
    }
}
