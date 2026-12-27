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

public class Cls_814 {
    private long Cls_793 = 0L;
    private int id_9631 = 0;
    private boolean id_10925 = false;
    private boolean Cls_555 = false;
    private long id_5596 = 0L;
    private int id_3596 = 0;
    public long id_1226 = 0L;
    public double id_7068 = 0.0;
    public double id_6270 = 0.0;
    public double id_5356 = 0.0;
    private static final int id_6008 = 663611260;
    private static final int id_11526 = -1753365580;

    private static boolean id_6057(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String id_4935(String var0, int var1, int var2, int var3) {
        return id_8587(var0, var1, var2, var3);
    }

    private static String id_4566(String var0, int var1, int var2, int var3) {
        return id_8587(var0, var1, var2, var3);
    }

    public List id_5354(MinecraftClient var1, Packet var2, String var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        ArrayList var4 = new ArrayList();
        ClientPlayerEntity var5 = var1.player;
        if (var5 != null && var1.world != null) {
            if (var2 instanceof PlayerMoveC2SPacket) {
                this.id_10925 = true;
            } else if (var2 instanceof HandSwingC2SPacket) {
                this.Cls_555 = false;
            } else if (var2 instanceof PlayerInteractEntityC2SPacket) {
                this.id_3596++;
                long var6 = System.currentTimeMillis();
                if (!this.id_10925 && id_6057(var3, "Polar Enterprise")) {
                    var4.add(
                        new Cls_640(
                            id_1775.id_4849,
                            "POLAR-"
                                .concat(
                                    id_8587("坫漩id_11529\u0e6c㘒ⷊ앿", 1066250531, HitSoundModule(1043214937) ^ 554772678, -1475421218)
                                ),
                            id_8587("ᲱⓌ䴲ׁ㷗♍캏웱\udf5dꞯ述졚㣭ᤫॷবᨐ㩭쫌ଡ଼㭅寓", 999373737, MenuModule(2139475524) ^ -1404058628, -1475421218)
                                .concat(
                                    id_8587(
                                        "郃ꂔ텳쇙\uf1e4\ue22c㋈ʵግ揵叾䰣듥鵄\uf52e跸附븦嚉体",
                                        -1496907999,
                                        52842025,
                                        id_11530(661336923) ^ 1925319994
                                    )
                                ),
                            Float.intBitsToFloat(id_11531(-590558001, 26)),
                            "Attack packet sent before movement/rotation packet in the same tick",
                            0.0,
                            0.0,
                            "Send PlayerMoveC2SPacket (with updated rotation) BEFORE PlayerInteractEntityC2SPacket."
                        )
                    );
                }

                if (this.id_3596 > 1) {
                    var4.add(
                        new Cls_640(
                            id_1775.id_4849,
                            "POLAR-ORDER-B",
                            id_11532("Duplicate Attack Packets in", " Single Tick"),
                            0.99F,
                            String.format(
                                id_7067(
                                    "囎ẹ睔濲垛ᰭ\uf4f5쳚핦鷈뗕ꈷ勉ꍴ댌쏀큺\u0007\uf0b9\ue136턏憹繂䛡꺶蝈뿶꟎챞꓾볙䔣涋և稴嫈䭨\ueb04id_11533\ud83aꠄ袭른夛䧧깔웠\udeb1\ue750",
                                    1531297509,
                                    id_11534(1003667426, 29),
                                    -1475421218
                                ),
                                this.id_3596
                            ),
                            this.id_3596,
                            1.0,
                            "Throttle attack packets to at most 1 per tick."
                        )
                    );
                }

                this.Cls_555 = true;
                this.id_5596 = var6;
                if (this.Cls_793 > 0L) {
                    long var8 = var6 - this.Cls_793;
                    this.id_1226 = var8;
                    String var12 = var3;
                    byte var13 = -1;
                    switch (var12.hashCode()) {
                        case -1808119063:
                            if (var12.equals("Strict")) {
                                var13 = 1;
                            }
                            break;
                        case 1727163223:
                            if (id_2523(var12, "Lenient")) {
                                var13 = 2;
                            }
                            break;
                        case 1838807491:
                            if (id_11535(var12, "Polar Enterprise")) {
                                var13 = 0;
                            }
                    }
                    long var10 = switch (var13) {
                        case 0 -> 45L;
                        case 1 -> 30L;
                        case 2 -> 10L;
                        default -> 20L;
                    };
                    if (var8 < var10) {
                        this.id_9631++;
                        if (this.id_9631 >= 2) {
                            float var17 = MathHelper.clamp(
                                1.0F - (float)var8 / (float)(var10 + 1L), 0.75F, 0.99F
                            );
                            var4.add(
                                new Cls_640(
                                    id_1775.id_9481,
                                    "POLAR-COMBAT-A",
                                    "Bot Pattern 8 (0ms Cooldown Reaction Delay)",
                                    var17,
                                    String.format("Attacked immediately (%dms < %dms) upon 100%% weapon charge across %d hits", id_11537(var8), var10, this.id_9631),
                                    var8,
                                    var10,
                                    "Add randomized human reaction latency (25-85ms) after weapon charge completes."
                                )
                            );
                        }
                    } else {
                        this.id_9631 = 0;
                    }
                }

                this.Cls_760(var1, var5, var3, var4);
            }

            return var4;
        } else {
            return var4;
        }
    }

    public void id_5348(ClientPlayerEntity var1) {
        this.id_10925 = false;
        this.id_3596 = 0;
        if (var1.getAttackCooldownProgress(0.5F) >= 1.0F) {
            if (this.Cls_793 == 0L) {
                this.Cls_793 = System.currentTimeMillis();
            }
        } else {
            this.Cls_793 = 0L;
        }

        long var2 = System.currentTimeMillis();
        if (this.Cls_555 && var2 - this.id_5596 > 180L) {
            this.Cls_555 = false;
        }
    }

    public void id_5372() {
        this.Cls_793 = 0L;
        this.id_9631 = 0;
        this.id_10925 = false;
        this.Cls_555 = false;
        this.id_5596 = 0L;
        this.id_3596 = 0;
        this.id_1226 = 0L;
        this.id_7068 = 0.0;
        this.id_6270 = 0.0;
        this.id_5356 = 0.0;
    }

    private void Cls_760(MinecraftClient var1, ClientPlayerEntity var2, String var3, List var4) {
        float var5 = var2.getYaw();
        float var6 = var2.getPitch();
        if (Cls_187.id_3123 != null && Cls_187.id_3123.length >= 2) {
            var5 = Cls_187.id_3123[0];
            var6 = Cls_187.id_3123[1];
        } else {
            Cls_802 var7 = Moondlc.getInstance().getRotationHandler();
            if (var7 != null && !var7.id_0504()) {
                var5 = var7.Cls_820().id_0036();
                var6 = var7.Cls_820().id_0029();
            }
        }

        Vec3d var35 = var2.getEyePos();
        float var8 = var6 * 0.017453292F;
        float var9 = -var5 * 0.017453292F;
        float var10 = MathHelper.cos(var8);
        Vec3d var11 = new Vec3d(MathHelper.sin(var9) * var10, -MathHelper.sin(var8), MathHelper.cos(var9) * var10);
        Vec3d var12 = var35.add(var11.multiply(6.0));
        LivingEntity var13 = null;
        AuraModule var14 = AuraModule.id_4217();
        if (var14 != null && var14.id_0007() && var14.id_4673() != null) {
            var13 = var14.id_4673();
        }

        if (var13 == null) {
            var13 = this.id_11538(var2, var35, var12);
        }

        if (var13 != null) {
            Box var15 = var13.getBoundingBox();
            double var16 = this.id_11539(var35, var15);
            this.id_7068 = var16;

            double var18 = switch (var3) {
                case "Polar Enterprise" -> 3.01;
                case "Strict" -> 3.08;
                case "Lenient" -> 3.35;
                default -> 3.15;
            };
            if (var16 > var18) {
                float var36 = MathHelper.clamp((float)(var16 / var18) - 0.2F, 0.7F, 0.99F);
                var4.add(
                    new Cls_640(
                        id_1775.id_9481,
                        "POLAR-COMBAT-B",
                        "Survival Reach Limit Violation",
                        var36,
                        String.format("Hit distance to unexpanded AABB: %.3fm > Max: %.2fm", var16, var18),
                        var16,
                        var18,
                        "Reduce Aura Attack Range to <= 3.00m."
                    )
                );
            }

            boolean var37 = var15.raycast(var35, var12).isPresent();
            if (!var37 && var16 > 0.4) {
                Vec3d var38 = var15.getCenter();
                Vec3d var22 = var38.subtract(var35).normalize();
                double var23 = MathHelper.clamp(var11.dotProduct(var22), -1.0, 1.0);
                double var25 = Math.toDegrees(Math.acos(var23));
                double var27 = Math.toDegrees(Math.atan2(Math.max(var15.getLengthX(), var15.getLengthZ()) * 0.5, var16));
                double var29 = Math.max(0.0, var25 - var27);
                this.id_6270 = var29;

                double var31 = switch (var3) {
                    case "Polar Enterprise" -> 0.0;
                    case "Strict" -> 2.5;
                    case "Lenient" -> 12.0;
                    default -> 5.0;
                };
                if (var29 > var31) {
                    float var43 = MathHelper.clamp((float)(var29 / 15.0) + 0.6F, 0.75F, 0.99F);
                    var4.add(
                        new Cls_640(
                            id_1775.id_9481,
                            "POLAR-COMBAT-C",
                            "Raycast Hitbox Miss / Angle Violation",
                            var43,
                            String.format("Crosshair missed entity AABB by %.2f° on attack packet", var29),
                            var29,
                            var31,
                            "Enable Strict Raycast verification in Aura settings before sending attack packets."
                        )
                    );
                }
            }

            BlockHitResult var39 = var1.world.raycast(new RaycastContext(var35, var15.getCenter(), ShapeType.COLLIDER, FluidHandling.NONE, var2));
            if (var39.getType() == Type.BLOCK && var39.getPos().distanceTo(var35) < var16 - 0.1) {
                var4.add(
                    new Cls_640(
                        id_1775.id_9481,
                        "POLAR-COMBAT-E",
                        "Wall / Obstacle Occlusion Penetration",
                        0.95F,
                        String.format(
                            "Line of sight blocked by block: %s", var1.world.getBlockState(var39.getBlockPos()).getBlock().getName().getString()
                        ),
                        1.0,
                        0.0,
                        "Enable 'Require Line Of Sight' and disable 'Through Walls' in Aura."
                    )
                );
            }

            if (var2.input != null) {
                float var40 = var2.input.movementForward;
                float var41 = var2.input.movementSideways;
                if (Math.abs(var40) > 0.01F || Math.abs(var41) > 0.01F) {
                    float var24 = var2.getYaw();
                    float var42 = Math.abs(MathHelper.wrapDegrees(var5 - var24));
                    this.id_5356 = var42;
                    if (var42 > 45.0F && var3.equals("Polar Enterprise")) {
                        var4.add(
                            new Cls_640(
                                id_1775.id_4849,
                                "POLAR-COMBAT-F",
                                "Silent Move-Fix / Strafe Angle Desync",
                                0.88F,
                                String.format("Server yaw deviates from camera input yaw by %.1f° during strafing", var42),
                                var42,
                                45.0,
                                "Use 'Move Correction' mode or align silent strafing with server rotation vectors."
                            )
                        );
                    }
                }
            }
        }
    }

    private static double id_5292(double var0, double var2, double var4) {
        return MathHelper.clamp(var0, var2, var4);
    }

    private static boolean id_2523(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static boolean id_0611() {
        return Cls_834.id_0021();
    }

    private static String id_10390(String var0, int var1, int var2, int var3) {
        return id_8587(var0, var1, var2, var3);
    }

    private LivingEntity id_11538(ClientPlayerEntity var1, Vec3d var2, Vec3d var3) {
        if (!id_6792()) {
            Cls_834.id_0022();
            throw null;
        }

        LivingEntity var4 = null;
        double var5 = 1.7976931348623157E308;
        if (var1.clientWorld == null) {
            return null;
        }

        for (Entity var8 : var1.clientWorld.getEntities()) {
            if (var8 != var1 && var8 instanceof LivingEntity var9 && var9.isAlive()) {
                Box var10 = var9.getBoundingBox();
                if (var10.raycast(var2, var3).isPresent() || this.id_11539(var2, var10) <= 3.8) {
                    double var11 = var1.squaredDistanceTo(var8);
                    if (var11 < var5) {
                        var5 = var11;
                        var4 = var9;
                    }
                }
            }
        }

        return var4;
    }

    private double id_11539(Vec3d var1, Box var2) {
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;

        if (id_0611()) {
            var3 = id_5292(var1.x, var2.minX, var2.maxX);
            var5 = MathHelper.clamp(var1.y, var2.minY, var2.maxY);
            var7 = MathHelper.clamp(var1.z, var2.minZ, var2.maxZ);
            return var1.distanceTo(new Vec3d(var3, var5, var7));
        }

        Cls_834.id_0022();
        throw null;
    }

    private static String id_11532(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_7067(String var0, int var1, int var2, int var3) {
        return id_8587(var0, var1, var2, var3);
    }

    private static String id_11542(String var0, int var1, int var2, int var3) {
        return id_8587(var0, var1, var2, var3);
    }

    private static boolean id_6792() {
        return Cls_834.id_0021();
    }

    private static String[] FriendRenderModule(String var0) {
        return var0.split("\u0005\u0016", -1);
    }

    private static String[] glxre117(String var0) {
        return var0.split("\u0002\u000e", -1);
    }

    private static String id_11543(String var0, int var1, int var2, int var3) {
        return id_8587(var0, var1, var2, var3);
    }

    private static Long id_11537(long var0) {
        return var0;
    }

    private static String id_11544(String var0, int var1, int var2, int var3) {
        return id_8587(var0, var1, var2, var3);
    }

    private static int HitSoundModule(int var0) {
        return Integer.reverse(var0);
    }

    private static int MenuModule(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_11530(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_8587(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1382665407 ^ var2 - var5) + id_11526, 22) ^ id_6008 + var5 * -89330777);
        }

        return new String(var4);
    }

    private static int id_11534(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11545(String var0, int var1, int var2, int var3) {
        return id_8587(var0, var1, var2, var3);
    }

    private static boolean id_11535(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String id_11546(String var0, int var1, int var2, int var3) {
        return id_8587(var0, var1, var2, var3);
    }

    private static int id_11531(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }
}
