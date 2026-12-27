package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.client.network.ClientPlayerEntity;

public class MovementCheck {
    private double id_5977;
    private double id_9860;
    private double id_9861;
    private double y;
    private boolean onGround;
    private boolean id_9197 = false;
    public double y2 = 0.0;
    public double y3 = 0.0;
    private static final int id_9864 = 160219190;
    private static final int id_9039 = 1252456317;

    private double id_9866(ClientPlayerEntity entity) {
        double var2 = 0.2863;
        if (entity.isSprinting()) {
            var2 *= 1.35;
        }

        if (entity.hasStatusEffect(StatusEffects.SPEED)) {
            int var4 = entity.getStatusEffect(StatusEffects.SPEED).getAmplifier() + 1;
            var2 *= 1.0 + 0.2 * var4;
        }

        if (!entity.isOnGround()) {
            var2 = Math.max(var2, 0.65);
        }

        return var2;
    }

    public List id_5352(MinecraftClient mc, ClientPlayerEntity entity, PlayerMoveC2SPacket packet, String text) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ArrayList list = new ArrayList();
        boolean changesPosition = packet.changesPosition();
        double var7 = changesPosition ? packet.getX(entity.getX()) : entity.getX();
        double var9 = changesPosition ? packet.getY(entity.getY()) : entity.getY();
        double var11 = changesPosition ? packet.getZ(entity.getZ()) : entity.getZ();
        boolean onGround = packet.isOnGround();
        if (!this.id_9197) {
            this.id_5977 = var7;
            this.id_9860 = var9;
            this.id_9861 = var11;
            this.y = entity.getVelocity().y;
            this.onGround = onGround;
            this.id_9197 = true;
            return list;
        }

        if (changesPosition) {
            double var14 = var7 - this.id_5977;
            double y = var9 - this.id_9860;
            double var18 = var11 - this.id_9861;
            double y2 = Math.hypot(var14, var18);
            this.y2 = y2;
            double var22 = this.id_9866(entity);
            String text2 = text;
            int var27 = -1;
            switch (text2.hashCode()) {
                case -1808119063:
                    if (text2.equals("Strict")) {
                        var27 = 1;
                    }
                    break;
                case 1727163223:
                    if (text2.equals("Lenient")) {
                        var27 = 2;
                    }
                    break;
                case 1838807491:
                    if (text2.equals("Polar Enterprise")) {
                        var27 = 0;
                    }
            }
            double var24 = switch (var27) {
                case 0 -> 0.02;
                case 1 -> 0.05;
                case 2 -> 0.16;
                default -> 0.08;
            };
            if (y2 > var22 + var24) {
                float var41 = MathHelper.clamp(
                    (float)(y2 / (var22 + var24)) - 0.2F,
                    0.7F,
                    0.99F
                );
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY5,
                        "POLAR-MOVE-B",
                        "Horizontal Speed / Friction Violation",
                        var41,
                        String.format("Horizontal displacement ΔXZ: %.4fm exceeds maximum allowed: %.4fm", new Object[]{((Double)y2), var22}),
                        y2,
                        var22,
                        "Adjust movement speed / strafe modifiers to stay within Minecraft friction limits."
                    )
                );
            }

            if (!entity.getAbilities().flying
                && !entity.isClimbing()
                && !entity.isTouchingWater()
                && !entity.isInLava()
                && !entity.hasVehicle()
                && !entity.isGliding()
                && !entity.hasStatusEffect(StatusEffects.LEVITATION)
                && !entity.hasStatusEffect(StatusEffects.SLOW_FALLING)
                && entity.hurtTime <= 0) {
                boolean var42 = (this.onGround || this.isSpaceEmpty(mc, entity)) && y > 0.2;
                var27 = entity.hasStatusEffect(StatusEffects.JUMP_BOOST) ? entity.getStatusEffect(StatusEffects.JUMP_BOOST).getAmplifier() + 1 : 0;
                double var28 = 0.42
                    + var27 * 0.1;
                if (var42) {
                    double var30 = Math.abs(y - var28);
                    double var32 = Math.abs(y - 0.5);
                    double var34 = Math.abs(y - 0.6);
                    if (var30 > 0.1
                        && var32 > 0.1
                        && var34 > 0.1
                        && y > 0.65) {
                        list.add(
                            new AuditorViolation(
                                ViolationSeverity.VIOLATION_SEVERITY5,
                                "POLAR-MOVE-A-JUMP",
                                "Illegal Jump Impulse",
                                0.92F,
                                String.format(
                                    "Vertical jump velocity %.4f does not match vanilla impulse %.4f",
                                    y,
                                    var28
                                ),
                                y,
                                var28,
                                "Ensure jump impulse equals vanilla 0.42m/s (+ 0.1 * JumpBoost)."
                            )
                        );
                    }
                } else if (!this.onGround && !onGround && Math.abs(y) > 0.02) {
                    double var45 = (this.y - 0.08)
                        * 0.98;
                    double y3 = Math.abs(y - var45);
                    this.y3 = y3;
                    String text3 = text;
                    byte var37 = -1;
                    switch (text3.hashCode()) {
                        case -1808119063:
                            if (text3.equals("Strict")) {
                                var37 = 1;
                            }
                            break;
                        case 1727163223:
                            if (text3.equals("Lenient")) {
                                var37 = 2;
                            }
                            break;
                        case 1838807491:
                            if (text3.equals("Polar Enterprise")) {
                                var37 = 0;
                            }
                    }
                    double var47 = switch (var37) {
                        case 0 -> 0.05;
                        case 1 -> 0.08;
                        case 2 -> 0.2;
                        default -> 0.12;
                    };
                    if (y3 > var47) {
                        list.add(
                            new AuditorViolation(
                                ViolationSeverity.VIOLATION_SEVERITY5,
                                "POLAR-MOVE-A-GRAVITY",
                                "1:1 Gravity Simulation Anomaly",
                                0.88F,
                                String.format(
                                    "Vertical acceleration deviated (Expected: %.4f, Actual: %.4f, Diff: %.4f)",
                                    var45,
                                    y,
                                    y3
                                ),
                                y3,
                                var47,
                                "Simulate vanilla falling curve: vY = (vY_prev - 0.08) * 0.98."
                            )
                        );
                    }
                }
            }

            boolean var43 = entity.isOnGround() || this.isSpaceEmpty(mc, entity);
            if (onGround
                && !var43
                && y < -0.1
                && entity.fallDistance > 0.25F) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY5,
                        "POLAR-MOVE-C",
                        "Ground Spoof / NoFall Packet Violation",
                        0.98F,
                        String.format("Packet onGround=true while falling in air at Y: %.2f", var9),
                        1.0,
                        0.0,
                        "Do not spoof packet onGround state while air-borne."
                    )
                );
            }

            this.id_5977 = var7;
            this.id_9860 = var9;
            this.id_9861 = var11;
            this.y = y;
        }

        this.onGround = onGround;
        return list;
    }

    public void reset() {
        this.id_9197 = false;
        this.id_5977 = 0.0;
        this.id_9860 = 0.0;
        this.id_9861 = 0.0;
        this.y = 0.0;
        this.onGround = false;
        this.y2 = 0.0;
        this.y3 = 0.0;
    }

    private boolean isSpaceEmpty(MinecraftClient mc, ClientPlayerEntity entity) {
        if (mc.world == null) {
            return false;
        }

        Box box = entity.getBoundingBox().offset(0.0, -0.06, 0.0);
        return !mc.world.isSpaceEmpty(entity, box);
    }
}
