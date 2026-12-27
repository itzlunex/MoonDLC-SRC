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

public class Cls_649 {
    private double id_5977;
    private double id_9860;
    private double id_9861;
    private double id_9862;
    private boolean id_9863;
    private boolean id_9197 = false;
    public double id_8559 = 0.0;
    public double id_5346 = 0.0;
    private static final int id_9864 = 160219190;
    private static final int id_9039 = 1252456317;

    private static boolean id_9865(ClientPlayerEntity var0, RegistryEntry var1) {
        return var0.hasStatusEffect(var1);
    }

    private double id_9866(ClientPlayerEntity var1) {
        double var2 = 0.2863;
        if (var1.isSprinting()) {
            var2 *= 1.35;
        }

        if (var1.hasStatusEffect(StatusEffects.SPEED)) {
            int var4 = var1.getStatusEffect(StatusEffects.SPEED).getAmplifier() + 1;
            var2 *= 1.0 + 0.2 * var4;
        }

        if (!var1.isOnGround()) {
            var2 = Math.max(var2, 0.65);
        }

        return var2;
    }

    private static String id_3441(String var0, int var1, int var2, int var3) {
        return id_8532(var0, var1, var2, var3);
    }

    private static boolean id_9868(ClientPlayerEntity var0) {
        return var0.isGliding();
    }

    public List id_5352(MinecraftClient var1, ClientPlayerEntity var2, PlayerMoveC2SPacket var3, String var4) {
        if (!id_9869()) {
            Cls_834.id_0022();
        }

        ArrayList var5 = new ArrayList();
        boolean var6 = var3.changesPosition();
        double var7 = var6 ? var3.getX(var2.getX()) : var2.getX();
        double var9 = var6 ? var3.getY(var2.getY()) : id_9870(var2);
        double var11 = var6 ? var3.getZ(id_9871(var2)) : var2.getZ();
        boolean var13 = id_6220(var3);
        if (!this.id_9197) {
            this.id_5977 = var7;
            this.id_9860 = var9;
            this.id_9861 = var11;
            this.id_9862 = id_2754(var2).y;
            this.id_9863 = var13;
            this.id_9197 = true;
            return var5;
        }

        if (var6) {
            double var14 = var7 - this.id_5977;
            double var16 = var9 - this.id_9860;
            double var18 = var11 - this.id_9861;
            double var20 = Math.hypot(var14, var18);
            this.id_8559 = var20;
            double var22 = this.id_9866(var2);
            String var26 = var4;
            int var27 = -1;
            switch (var26.hashCode()) {
                case -1808119063:
                    if (var26.equals("Strict")) {
                        var27 = 1;
                    }
                    break;
                case 1727163223:
                    if (var26.equals("Lenient")) {
                        var27 = 2;
                    }
                    break;
                case 1838807491:
                    if (id_9872(var26, "Polar Enterprise")) {
                        var27 = 0;
                    }
            }
            double var24 = switch (var27) {
                case 0 -> 0.02;
                case 1 -> 0.05;
                case 2 -> 0.16;
                default -> 0.08;
            };
            if (var20 > var22 + var24) {
                float var41 = MathHelper.clamp(
                    (float)(var20 / (var22 + var24)) - 0.2F,
                    0.7F,
                    0.99F
                );
                var5.add(
                    new Cls_640(
                        id_1775.id_3248,
                        "POLAR-MOVE-B",
                        "Horizontal Speed / Friction Violation",
                        var41,
                        id_9873(
                            id_8532(
                                    "\ue125뺏帅ﾣ鼢㳀\udc4c緄ᵦ뫶嫉福鮛㬲\ud8a7硆᧘륬囧\uf67c阁㞔휽瓼ំ뗹啮\uf2b0鈹㉉폍獅",
                                    id_9874(-139515857, 15),
                                    -164067241,
                                    783414990
                                )
                                .concat("fm exceeds maximum allowed: %.4fm"),
                            new Object[]{id_9875(var20), var22}
                        ),
                        var20,
                        var22,
                        "Adjust movement speed / strafe modifiers to stay within Minecraft friction limits."
                    )
                );
            }

            if (!var2.getAbilities().flying
                && !var2.isClimbing()
                && !id_6366(var2)
                && !var2.isInLava()
                && !var2.hasVehicle()
                && !id_9868(var2)
                && !var2.hasStatusEffect(StatusEffects.LEVITATION)
                && !var2.hasStatusEffect(StatusEffects.SLOW_FALLING)
                && var2.hurtTime <= 0) {
                boolean var42 = (this.id_9863 || this.id_9876(var1, var2)) && var16 > 0.2;
                var27 = id_9865(var2, StatusEffects.JUMP_BOOST) ? id_8484(var2, StatusEffects.JUMP_BOOST).getAmplifier() + 1 : 0;
                double var28 = 0.42
                    + var27 * 0.1;
                if (var42) {
                    double var30 = Math.abs(var16 - var28);
                    double var32 = Math.abs(var16 - 0.5);
                    double var34 = Math.abs(var16 - 0.6);
                    if (var30 > 0.1
                        && var32 > 0.1
                        && var34 > 0.1
                        && var16 > 0.65) {
                        var5.add(
                            new Cls_640(
                                id_1775.id_3248,
                                "POLAR-MOVE-A-JUMP",
                                "Illegal Jump Impulse",
                                0.92F,
                                String.format(
                                    id_8532(
                                        "ᆣ丝꺝༦澩챔ⳛ资\uedbf䩨ꨄઊ欚쯹⠹裗\ue94d䧸ꙹid_9879暈윛⟱葡\ue4e4䔍ꗊȲ抠싉⍛莌\ue024䂳ꅔǇ繟\udefc㽨齉ￆ山복ᵺ線",
                                        1664030101,
                                        id_6966(-1053000773, 27),
                                        783414990
                                    ),
                                    var16,
                                    var28
                                ),
                                var16,
                                var28,
                                "Ensure jump impulse e"
                                    .concat(
                                        id_8532("掸㰱\udcb2紂ᶏ븫廰ｵ鿍㡗\ud821碷ᤷ맅婃猪鬩㮙푋", id_9880(631920668, 29), -1095731982, 783414990)
                                    )
                                    .concat(
                                        id_8532(
                                            "ვ伄꿀\u0e75滤촘ⶅ谉\ueca1䬭ꭔை樯쪣⤭觍\ue86c䣷ꝺߵ枇완⛰",
                                            749574273,
                                            563843273,
                                            id_9881(-1560728655) ^ -1553634933
                                        )
                                    )
                            )
                        );
                    }
                } else if (!this.id_9863 && !var13 && id_9882(var16) > 0.02) {
                    double var45 = (this.id_9862 - 0.08)
                        * 0.98;
                    double var46 = Math.abs(var16 - var45);
                    this.id_5346 = var46;
                    String var36 = var4;
                    byte var37 = -1;
                    switch (id_9884(var36)) {
                        case -1808119063:
                            if (var36.equals("Strict")) {
                                var37 = 1;
                            }
                            break;
                        case 1727163223:
                            if (id_9885(var36, "Lenient")) {
                                var37 = 2;
                            }
                            break;
                        case 1838807491:
                            if (var36.equals("Polar Enterprise")) {
                                var37 = 0;
                            }
                    }
                    double var47 = switch (var37) {
                        case 0 -> 0.05;
                        case 1 -> 0.08;
                        case 2 -> 0.2;
                        default -> 0.12;
                    };
                    if (var46 > var47) {
                        var5.add(
                            new Cls_640(
                                id_1775.id_3248,
                                "POLAR-MOVE-A-GRAVITY",
                                "1:1 Gravity Simulation Anomaly",
                                0.88F,
                                String.format(
                                    "Vertical acceleration deviated (Expected: %.4f, Actual: %.4f, Diff: %.4f)",
                                    var45,
                                    var16,
                                    var46
                                ),
                                var46,
                                var47,
                                "Simulate vanilla falling curve: vY = (vY_prev - 0.08) * 0.98."
                            )
                        );
                    }
                }
            }

            boolean var43 = var2.isOnGround() || this.id_9876(var1, var2);
            if (var13
                && !var43
                && var16 < -0.1
                && var2.fallDistance > 0.25F) {
                var5.add(
                    new Cls_640(
                        id_1775.id_3248,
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
            this.id_9862 = var16;
        }

        this.id_9863 = var13;
        return var5;
    }

    private static Vec3d id_2754(ClientPlayerEntity var0) {
        return var0.getVelocity();
    }

    private static String id_6517(String var0, int var1, int var2, int var3) {
        return id_8532(var0, var1, var2, var3);
    }

    private static double id_9870(ClientPlayerEntity var0) {
        return var0.getY();
    }

    public void id_5361() {
        this.id_9197 = false;
        this.id_5977 = 0.0;
        this.id_9860 = 0.0;
        this.id_9861 = 0.0;
        this.id_9862 = 0.0;
        this.id_9863 = false;
        this.id_8559 = 0.0;
        this.id_5346 = 0.0;
    }

    private static StatusEffectInstance id_8484(ClientPlayerEntity var0, RegistryEntry var1) {
        return var0.getStatusEffect(var1);
    }

    private static int id_6966(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_9869() {
        return Cls_834.id_0021();
    }

    private boolean id_9876(MinecraftClient var1, ClientPlayerEntity var2) {
        if (var1.world == null) {
            return false;
        }

        Box var3 = var2.getBoundingBox().offset(0.0, -0.06, 0.0);
        return !var1.world.isSpaceEmpty(var2, var3);
    }

    private static int id_9874(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_9887(String var0, int var1, int var2, int var3) {
        return id_8532(var0, var1, var2, var3);
    }

    private static int id_9880(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static double id_9882(double var0) {
        return Math.abs(var0);
    }

    private static Double id_9875(double var0) {
        return var0;
    }

    private static String id_9873(String var0, Object[] var1) {
        return String.format(var0, var1);
    }

    private static boolean id_9885(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String id_8532(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 879969753 ^ var2 ^ var5 * 1442370763 ^ id_9864, 20) ^ id_9039);
        }

        return new String(var4);
    }

    private static double id_9871(ClientPlayerEntity var0) {
        return var0.getZ();
    }

    private static boolean id_6220(PlayerMoveC2SPacket var0) {
        return var0.isOnGround();
    }

    private static String id_7545(String var0, int var1, int var2, int var3) {
        return id_8532(var0, var1, var2, var3);
    }

    private static boolean id_9872(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static boolean id_6366(ClientPlayerEntity var0) {
        return var0.isTouchingWater();
    }

    private static String[] id_9886(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_9884(String var0) {
        return var0.hashCode();
    }

    private static String[] a9zt112p7(String var0) {
        return var0.split("\u0007\u000e", -1);
    }

    private static int id_9881(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_9888(String var0, int var1, int var2, int var3) {
        return id_8532(var0, var1, var2, var3);
    }
}
