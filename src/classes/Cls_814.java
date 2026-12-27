package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_2879;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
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

    public List id_5354(class_310 var1, class_2596 var2, String var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        ArrayList var4 = new ArrayList();
        class_746 var5 = var1.field_1724;
        if (var5 != null && var1.field_1687 != null) {
            if (var2 instanceof class_2828) {
                this.id_10925 = true;
            } else if (var2 instanceof class_2879) {
                this.Cls_555 = false;
            } else if (var2 instanceof class_2824) {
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
                            float var17 = class_3532.method_15363(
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

    public void id_5348(class_746 var1) {
        this.id_10925 = false;
        this.id_3596 = 0;
        if (var1.method_7261(0.5F) >= 1.0F) {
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

    private void Cls_760(class_310 var1, class_746 var2, String var3, List var4) {
        float var5 = var2.method_36454();
        float var6 = var2.method_36455();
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

        class_243 var35 = var2.method_33571();
        float var8 = var6 * 0.017453292F;
        float var9 = -var5 * 0.017453292F;
        float var10 = class_3532.method_15362(var8);
        class_243 var11 = new class_243(class_3532.method_15374(var9) * var10, -class_3532.method_15374(var8), class_3532.method_15362(var9) * var10);
        class_243 var12 = var35.method_1019(var11.method_1021(6.0));
        class_1309 var13 = null;
        AuraModule var14 = AuraModule.id_4217();
        if (var14 != null && var14.id_0007() && var14.id_4673() != null) {
            var13 = var14.id_4673();
        }

        if (var13 == null) {
            var13 = this.id_11538(var2, var35, var12);
        }

        if (var13 != null) {
            class_238 var15 = var13.method_5829();
            double var16 = this.id_11539(var35, var15);
            this.id_7068 = var16;

            double var18 = switch (var3) {
                case "Polar Enterprise" -> 3.01;
                case "Strict" -> 3.08;
                case "Lenient" -> 3.35;
                default -> 3.15;
            };
            if (var16 > var18) {
                float var36 = class_3532.method_15363((float)(var16 / var18) - 0.2F, 0.7F, 0.99F);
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

            boolean var37 = var15.method_992(var35, var12).isPresent();
            if (!var37 && var16 > 0.4) {
                class_243 var38 = var15.method_1005();
                class_243 var22 = var38.method_1020(var35).method_1029();
                double var23 = class_3532.method_15350(var11.method_1026(var22), -1.0, 1.0);
                double var25 = Math.toDegrees(Math.acos(var23));
                double var27 = Math.toDegrees(Math.atan2(Math.max(var15.method_17939(), var15.method_17941()) * 0.5, var16));
                double var29 = Math.max(0.0, var25 - var27);
                this.id_6270 = var29;

                double var31 = switch (var3) {
                    case "Polar Enterprise" -> 0.0;
                    case "Strict" -> 2.5;
                    case "Lenient" -> 12.0;
                    default -> 5.0;
                };
                if (var29 > var31) {
                    float var43 = class_3532.method_15363((float)(var29 / 15.0) + 0.6F, 0.75F, 0.99F);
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

            class_3965 var39 = var1.field_1687.method_17742(new class_3959(var35, var15.method_1005(), class_3960.field_17558, class_242.field_1348, var2));
            if (var39.method_17783() == class_240.field_1332 && var39.method_17784().method_1022(var35) < var16 - 0.1) {
                var4.add(
                    new Cls_640(
                        id_1775.id_9481,
                        "POLAR-COMBAT-E",
                        "Wall / Obstacle Occlusion Penetration",
                        0.95F,
                        String.format(
                            "Line of sight blocked by block: %s", var1.field_1687.method_8320(var39.method_17777()).method_26204().method_9518().getString()
                        ),
                        1.0,
                        0.0,
                        "Enable 'Require Line Of Sight' and disable 'Through Walls' in Aura."
                    )
                );
            }

            if (var2.field_3913 != null) {
                float var40 = var2.field_3913.field_3905;
                float var41 = var2.field_3913.field_3907;
                if (Math.abs(var40) > 0.01F || Math.abs(var41) > 0.01F) {
                    float var24 = var2.method_36454();
                    float var42 = Math.abs(class_3532.method_15393(var5 - var24));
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
        return class_3532.method_15350(var0, var2, var4);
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

    private class_1309 id_11538(class_746 var1, class_243 var2, class_243 var3) {
        if (!id_6792()) {
            Cls_834.id_0022();
            throw null;
        }

        class_1309 var4 = null;
        double var5 = 1.7976931348623157E308;
        if (var1.field_17892 == null) {
            return null;
        }

        for (class_1297 var8 : var1.field_17892.method_18112()) {
            if (var8 != var1 && var8 instanceof class_1309 var9 && var9.method_5805()) {
                class_238 var10 = var9.method_5829();
                if (var10.method_992(var2, var3).isPresent() || this.id_11539(var2, var10) <= 3.8) {
                    double var11 = var1.method_5858(var8);
                    if (var11 < var5) {
                        var5 = var11;
                        var4 = var9;
                    }
                }
            }
        }

        return var4;
    }

    private double id_11539(class_243 var1, class_238 var2) {
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;

        if (id_0611()) {
            var3 = id_5292(var1.field_1352, var2.field_1323, var2.field_1320);
            var5 = class_3532.method_15350(var1.field_1351, var2.field_1322, var2.field_1325);
            var7 = class_3532.method_15350(var1.field_1350, var2.field_1321, var2.field_1324);
            return var1.method_1022(new class_243(var3, var5, var7));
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
