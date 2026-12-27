package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import us.movy.moondlc.Moondlc;

public class PacketOrderCheck {
    private long lastTime = 0L;
    private int id_9631 = 0;
    private boolean id_10925 = false;
    private boolean Cls_555 = false;
    private long lastTime2 = 0L;
    private int id_3596 = 0;
    public long y = 0L;
    public double y2 = 0.0;
    public double y22 = 0.0;
    public double y23 = 0.0;
    private static final int id_6008 = 663611260;
    private static final int id_11526 = -1753365580;

    public List id_5354(MinecraftClient mc, Packet packet, String text) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        ArrayList list = new ArrayList();
        ClientPlayerEntity player = mc.player;
        if (player != null && mc.world != null) {
            if (packet instanceof PlayerMoveC2SPacket) {
                this.id_10925 = true;
            } else if (packet instanceof HandSwingC2SPacket) {
                this.Cls_555 = false;
            } else if (packet instanceof PlayerInteractEntityC2SPacket) {
                this.id_3596++;
                long now = System.currentTimeMillis();
                if (!this.id_10925 && text.equals("Polar Enterprise")) {
                    list.add(
                        new AuditorViolation(
                            ViolationSeverity.VIOLATION_SEVERITY7,
                            "POLAR-ORDER-A",
                            "Pre-Rotation Attack Packet Order Violation",
                            0.95F,
                            "Attack packet sent before movement/rotation packet in the same tick",
                            0.0,
                            0.0,
                            "Send PlayerMoveC2SPacket (with updated rotation) BEFORE PlayerInteractEntityC2SPacket."
                        )
                    );
                }

                if (this.id_3596 > 1) {
                    list.add(
                        new AuditorViolation(
                            ViolationSeverity.VIOLATION_SEVERITY7,
                            "POLAR-ORDER-B",
                            "Duplicate Attack Packets in Single Tick",
                            0.99F,
                            String.format(
                                "Emitted %d interact packets in a single tick",
                                this.id_3596
                            ),
                            this.id_3596,
                            1.0,
                            "Throttle attack packets to at most 1 per tick."
                        )
                    );
                }

                this.Cls_555 = true;
                this.lastTime2 = now;
                if (this.lastTime > 0L) {
                    long y = now - this.lastTime;
                    this.y = y;
                    String text2 = text;
                    byte var13 = -1;
                    switch (text2.hashCode()) {
                        case -1808119063:
                            if (text2.equals("Strict")) {
                                var13 = 1;
                            }
                            break;
                        case 1727163223:
                            if (text2.equals("Lenient")) {
                                var13 = 2;
                            }
                            break;
                        case 1838807491:
                            if (text2.equals("Polar Enterprise")) {
                                var13 = 0;
                            }
                    }
                    long var10 = switch (var13) {
                        case 0 -> 45L;
                        case 1 -> 30L;
                        case 2 -> 10L;
                        default -> 20L;
                    };
                    if (y < var10) {
                        this.id_9631++;
                        if (this.id_9631 >= 2) {
                            float var17 = MathHelper.clamp(
                                1.0F - (float)y / (float)(var10 + 1L), 0.75F, 0.99F
                            );
                            list.add(
                                new AuditorViolation(
                                    ViolationSeverity.VIOLATION_SEVERITY8,
                                    "POLAR-COMBAT-A",
                                    "Bot Pattern 8 (0ms Cooldown Reaction Delay)",
                                    var17,
                                    String.format("Attacked immediately (%dms < %dms) upon 100%% weapon charge across %d hits", (Long)y, var10, this.id_9631),
                                    y,
                                    var10,
                                    "Add randomized human reaction latency (25-85ms) after weapon charge completes."
                                )
                            );
                        }
                    } else {
                        this.id_9631 = 0;
                    }
                }

                this.Cls_760(mc, player, text, list);
            }

            return list;
        } else {
            return list;
        }
    }

    public void id_5348(ClientPlayerEntity player) {
        this.id_10925 = false;
        this.id_3596 = 0;
        if (player.getAttackCooldownProgress(0.5F) >= 1.0F) {
            if (this.lastTime == 0L) {
                this.lastTime = System.currentTimeMillis();
            }
        } else {
            this.lastTime = 0L;
        }

        long now = System.currentTimeMillis();
        if (this.Cls_555 && now - this.lastTime2 > 180L) {
            this.Cls_555 = false;
        }
    }

    public void reset() {
        this.lastTime = 0L;
        this.id_9631 = 0;
        this.id_10925 = false;
        this.Cls_555 = false;
        this.lastTime2 = 0L;
        this.id_3596 = 0;
        this.y = 0L;
        this.y2 = 0.0;
        this.y22 = 0.0;
        this.y23 = 0.0;
    }

    private void Cls_760(MinecraftClient mc, ClientPlayerEntity entity, String text, List list) {
        float yaw = entity.getYaw();
        float pitch = entity.getPitch();
        if (BlockPlaceUtil.id_3123 != null && BlockPlaceUtil.id_3123.length >= 2) {
            yaw = BlockPlaceUtil.id_3123[0];
            pitch = BlockPlaceUtil.id_3123[1];
        } else {
            RotationHandler rotationHandler = Moondlc.getInstance().getRotationHandler();
            if (rotationHandler != null && !rotationHandler.isIdle()) {
                yaw = rotationHandler.getZero().getYaw();
                pitch = rotationHandler.getZero().getPitch();
            }
        }

        Vec3d vec = entity.getEyePos();
        float value = pitch * 0.017453292F;
        float value2 = -yaw * 0.017453292F;
        float var10 = MathHelper.cos(value);
        Vec3d position = new Vec3d(MathHelper.sin(value2) * var10, -MathHelper.sin(value), MathHelper.cos(value2) * var10);
        Vec3d to = vec.add(position.multiply(6.0));
        LivingEntity target = null;
        AuraModule auraModule = AuraModule.getInstance();
        if (auraModule != null && auraModule.isEnabled() && auraModule.getTarget() != null) {
            target = auraModule.getTarget();
        }

        if (target == null) {
            target = this.findEntity(entity, vec, to);
        }

        if (target != null) {
            Box boundingBox = target.getBoundingBox();
            double y = this.getDistanceToBox(vec, boundingBox);
            this.y2 = y;

            double var18 = switch (text) {
                case "Polar Enterprise" -> 3.01;
                case "Strict" -> 3.08;
                case "Lenient" -> 3.35;
                default -> 3.15;
            };
            if (y > var18) {
                float var36 = MathHelper.clamp((float)(y / var18) - 0.2F, 0.7F, 0.99F);
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY8,
                        "POLAR-COMBAT-B",
                        "Survival Reach Limit Violation",
                        var36,
                        String.format("Hit distance to unexpanded AABB: %.3fm > Max: %.2fm", y, var18),
                        y,
                        var18,
                        "Reduce Aura Attack Range to <= 3.00m."
                    )
                );
            }

            boolean present = boundingBox.raycast(vec, to).isPresent();
            if (!present && y > 0.4) {
                Vec3d center = boundingBox.getCenter();
                Vec3d vec2 = center.subtract(vec).normalize();
                double var23 = MathHelper.clamp(position.dotProduct(vec2), -1.0, 1.0);
                double var25 = Math.toDegrees(Math.acos(var23));
                double var27 = Math.toDegrees(Math.atan2(Math.max(boundingBox.getLengthX(), boundingBox.getLengthZ()) * 0.5, y));
                double y2 = Math.max(0.0, var25 - var27);
                this.y22 = y2;

                double var31 = switch (text) {
                    case "Polar Enterprise" -> 0.0;
                    case "Strict" -> 2.5;
                    case "Lenient" -> 12.0;
                    default -> 5.0;
                };
                if (y2 > var31) {
                    float var43 = MathHelper.clamp((float)(y2 / 15.0) + 0.6F, 0.75F, 0.99F);
                    list.add(
                        new AuditorViolation(
                            ViolationSeverity.VIOLATION_SEVERITY8,
                            "POLAR-COMBAT-C",
                            "Raycast Hitbox Miss / Angle Violation",
                            var43,
                            String.format("Crosshair missed entity AABB by %.2f° on attack packet", y2),
                            y2,
                            var31,
                            "Enable Strict Raycast verification in Aura settings before sending attack packets."
                        )
                    );
                }
            }

            BlockHitResult blockHitResult = mc.world.raycast(new RaycastContext(vec, boundingBox.getCenter(), ShapeType.COLLIDER, FluidHandling.NONE, entity));
            if (blockHitResult.getType() == Type.BLOCK && blockHitResult.getPos().distanceTo(vec) < y - 0.1) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY8,
                        "POLAR-COMBAT-E",
                        "Wall / Obstacle Occlusion Penetration",
                        0.95F,
                        String.format(
                            "Line of sight blocked by block: %s", mc.world.getBlockState(blockHitResult.getBlockPos()).getBlock().getName().getString()
                        ),
                        1.0,
                        0.0,
                        "Enable 'Require Line Of Sight' and disable 'Through Walls' in Aura."
                    )
                );
            }

            if (entity.input != null) {
                float movementForward = entity.input.movementForward;
                float movementSideways = entity.input.movementSideways;
                if (Math.abs(movementForward) > 0.01F || Math.abs(movementSideways) > 0.01F) {
                    float yaw2 = entity.getYaw();
                    float y2 = Math.abs(MathHelper.wrapDegrees(yaw - yaw2));
                    this.y23 = y2;
                    if (y2 > 45.0F && text.equals("Polar Enterprise")) {
                        list.add(
                            new AuditorViolation(
                                ViolationSeverity.VIOLATION_SEVERITY7,
                                "POLAR-COMBAT-F",
                                "Silent Move-Fix / Strafe Angle Desync",
                                0.88F,
                                String.format("Server yaw deviates from camera input yaw by %.1f° during strafing", y2),
                                y2,
                                45.0,
                                "Use 'Move Correction' mode or align silent strafing with server rotation vectors."
                            )
                        );
                    }
                }
            }
        }
    }

    private LivingEntity findEntity(ClientPlayerEntity entity2, Vec3d from, Vec3d to) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        LivingEntity entity3 = null;
        double var5 = 1.7976931348623157E308;
        if (entity2.clientWorld == null) {
            return null;
        }

        for (Entity entity : entity2.clientWorld.getEntities()) {
            if (entity != entity2 && entity instanceof LivingEntity entity4 && entity4.isAlive()) {
                Box boundingBox = entity4.getBoundingBox();
                if (boundingBox.raycast(from, to).isPresent() || this.getDistanceToBox(from, boundingBox) <= 3.8) {
                    double var11 = entity2.squaredDistanceTo(entity);
                    if (var11 < var5) {
                        var5 = var11;
                        entity3 = entity4;
                    }
                }
            }
        }

        return entity3;
    }

    private double getDistanceToBox(Vec3d vec, Box boundingBox) {
        double x = 0.0;
        double y = 0.0;
        double z = 0.0;

        if (LauncherSession.isVerified()) {
            x = MathHelper.clamp(vec.x, boundingBox.minX, boundingBox.maxX);
            y = MathHelper.clamp(vec.y, boundingBox.minY, boundingBox.maxY);
            z = MathHelper.clamp(vec.z, boundingBox.minZ, boundingBox.maxZ);
            return vec.distanceTo(new Vec3d(x, y, z));
        }

        LauncherSession.markUnverified();
        throw null;
    }
}
