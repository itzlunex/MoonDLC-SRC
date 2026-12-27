package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "Boat Tp", category = ModuleCategory.id_2773, desc = "Teleports player and boat to looked block on key press")
public class BoatTpModule extends ModuleBase {
    public final Cls_095 id_2819 = new Cls_095(this, "Teleport Key").id_1937(-1);
    public final Cls_366 id_2820 = new Cls_366(this, "Range")
        .id_0154(10.0F)
        .id_0155(250.0F)
        .id_0156(5.0F)
        .id_0157(100.0F);
    public final Cls_366 id_2821 = new Cls_366(this, "Step Size")
        .id_0154(1.0F)
        .id_0155(20.0F)
        .id_0156(0.5F)
        .id_0157(8.0F);
    private final Cls_255<Cls_757> id_2822 = this::id_2823;
    private static final int id_2824 = 112925214;
    private static final int id_2825 = -628429150;

    private static BlockPos id_2827(BlockHitResult var0) {
        return var0.getBlockPos();
    }

    private static MinecraftClient id_2829() {
        return MinecraftClient.getInstance();
    }

    private static String id_2832(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 671689750) + id_2824 ^ Integer.reverse(var2 + var5 * -37515153), 14) - id_2825);
        }

        return new String(var4);
    }

    private static Vec3d id_2833(ClientPlayerEntity var0) {
        return var0.getEyePos();
    }

    private Vec3d id_2834(double var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            MinecraftClient var3 = id_2829();
            if (var3.player == null) {
                return null;
            } else {
                Vec3d var4 = id_2833(var3.player);
                Vec3d var5 = var3.player.getRotationVec(1.0F);
                Vec3d var6 = var4.add(var5.multiply(var1));
                BlockHitResult var7 = var3.world.raycast(new RaycastContext(var4, var6, ShapeType.COLLIDER, FluidHandling.NONE, var3.player));
                if (var7 != null && var7.getType() == Type.BLOCK) {
                    BlockPos var8 = id_2827(var7);
                    BlockPos var9 = var8.offset(var7.getSide());
                    return Vec3d.ofBottomCenter(var9);
                } else {
                    return null;
                }
            }
        }
    }

    private void id_2823(Cls_757 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.player != null && mc.world != null) {
            if (var1.id_2835() == 1 && this.id_2819.id_1934() != -1 && var1.id_2836() == this.id_2819.id_1934()) {
                Entity var2 = mc.player.getVehicle();
                if (var2 != null) {
                    Vec3d var3 = this.id_2834(this.id_2820.id_0175());
                    if (var3 != null) {
                        Vec3d var4 = var2.getPos();
                        double var5 = var4.distanceTo(var3);
                        double var7 = this.id_2821.id_0175();
                        int var9 = (int)Math.ceil(var5 / var7);

                        for (int var10 = 1; var10 <= var9; var10++) {
                            double var11 = (double)var10 / var9;
                            double var13 = var4.x + (var3.x - var4.x) * var11;
                            double var15 = var4.y + (var3.y - var4.y) * var11;
                            double var17 = var4.z + (var3.z - var4.z) * var11;
                            var2.setPosition(var13, var15, var17);
                            mc.player.setPosition(var13, var15, var17);
                            mc.player
                                .networkHandler
                                .sendPacket(new VehicleMoveC2SPacket(var2.getPos(), var2.getYaw(), var2.getPitch(), var2.isOnGround()));
                            mc.player.networkHandler.sendPacket(new PositionAndOnGround(var13, var15, var17, true, false));
                        }

                        id_0847.id_0848(Text.of("§a[BoatTp] Teleported " + String.format("%.1f", var5) + " blocks."));
                    } else {
                        id_0847.id_0848(Text.of("§c[BoatTp] Cannot find target block to teleport to."));
                    }
                } else {
                    id_0847.id_0848(Text.of("§c[BoatTp] You must be in a boat/vehicle to teleport."));
                }
            }
        }
    }

    private static String[] csrv44p5mspw(String var0) {
        return var0.split("\u0006\u000e", -1);
    }
}
