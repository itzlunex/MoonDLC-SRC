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

@ModuleInfo(name = "Boat Tp", category = ModuleCategory.MOVEMENT, desc = "Teleports player and boat to looked block on key press")
public class BoatTpModule extends ModuleBase {
    public final KeyBindSetting teleportKey = new KeyBindSetting(this, "Teleport Key").withKey(-1);
    public final SliderSetting range = new SliderSetting(this, "Range")
        .min(10.0F)
        .max(250.0F)
        .step(5.0F)
        .defaultValue(100.0F);
    public final SliderSetting stepSize = new SliderSetting(this, "Step Size")
        .min(1.0F)
        .max(20.0F)
        .step(0.5F)
        .defaultValue(8.0F);
    private final EventListener<KeyEvent> keyListener = this::onKey;
    private static final int id_2824 = 112925214;
    private static final int id_2825 = -628429150;

    private Vec3d computePosition(double value) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) {
                return null;
            } else {
                Vec3d eyePos = client.player.getEyePos();
                Vec3d rotationVec = client.player.getRotationVec(1.0F);
                Vec3d end = eyePos.add(rotationVec.multiply(value));
                BlockHitResult blockHitResult = client.world.raycast(new RaycastContext(eyePos, end, ShapeType.COLLIDER, FluidHandling.NONE, client.player));
                if (blockHitResult != null && blockHitResult.getType() == Type.BLOCK) {
                    BlockPos blockPos = blockHitResult.getBlockPos();
                    BlockPos vec = blockPos.offset(blockHitResult.getSide());
                    return Vec3d.ofBottomCenter(vec);
                } else {
                    return null;
                }
            }
        }
    }

    private void onKey(KeyEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null && mc.world != null) {
            if (event.getAction() == 1 && this.teleportKey.getKey() != -1 && event.getKey() == this.teleportKey.getKey()) {
                Entity vehicle = mc.player.getVehicle();
                if (vehicle != null) {
                    Vec3d vec = this.computePosition(this.range.getValue());
                    if (vec != null) {
                        Vec3d pos = vehicle.getPos();
                        double var5 = pos.distanceTo(vec);
                        double stepSize = this.stepSize.getValue();
                        int var9 = (int)Math.ceil(var5 / stepSize);

                        for (int i = 1; i <= var9; i++) {
                            double var11 = (double)i / var9;
                            double x = pos.x + (vec.x - pos.x) * var11;
                            double y = pos.y + (vec.y - pos.y) * var11;
                            double z = pos.z + (vec.z - pos.z) * var11;
                            vehicle.setPosition(x, y, z);
                            mc.player.setPosition(x, y, z);
                            mc.player
                                .networkHandler
                                .sendPacket(new VehicleMoveC2SPacket(vehicle.getPos(), vehicle.getYaw(), vehicle.getPitch(), vehicle.isOnGround()));
                            mc.player.networkHandler.sendPacket(new PositionAndOnGround(x, y, z, true, false));
                        }

                        ChatUtil.sendMessage(Text.of("§a[BoatTp] Teleported " + String.format("%.1f", var5) + " blocks."));
                    } else {
                        ChatUtil.sendMessage(Text.of("§c[BoatTp] Cannot find target block to teleport to."));
                    }
                } else {
                    ChatUtil.sendMessage(Text.of("§c[BoatTp] You must be in a boat/vehicle to teleport."));
                }
            }
        }
    }
}
