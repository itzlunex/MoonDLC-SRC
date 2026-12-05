package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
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
    private static final int id_1119 = 1838917800;
    private static final int id_11527 = -552266863;
    private static final int gy9hkvxitwx = 1536442339;
    private static final int b8vnfs8oftvf = -1358500263;



    private static boolean id_6057(String var0, Object var1) {
        int var2 = 1349597546;
        var2 = Integer.rotateLeft(var2 * 1496752859, 7) ^ 667003241;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 27);
        int var3 = var2 ^ -684473493;
        if ((var3 ^ var2) != -684473493) {
            int var10000 = (-2025653759 ^ var2) - 147650129;
        }

        return var0.equals(var1);
    }

    private static String id_4935(String var0, int var1, int var2, int var3) {
        int var4 = id_7593.id_11528(-798650917);
        var4 = Integer.rotateRight(var1 ^ var4, 28);
        int var5 = var4 ^ -1064315188;
        if ((var5 ^ var4) != -1064315188) {
            int var10000 = (Integer.rotateRight(283794199 ^ var4, 5) - 280930052) * 283794199;
        }

        return id_8587(var0, var1, var2, var3);
    }

    private static String id_4566(String var0, int var1, int var2, int var3) {
        int var4 = 1556744147;
        var4 = Integer.rotateLeft(var4 * -570052357, 4) ^ 1274077471;
        var4 = Integer.rotateRight(var2 ^ var4, 14);
        int var5 = var4 ^ 491118039;
        if ((var5 ^ var4) != 491118039) {
            int var10000 = (1099946500 ^ var4) - -1750734178;
        }

        return id_8587(var0, var1, var2, var3);
    }

    public List id_5354(class_310 var1, class_2596 var2, String var3) {
        try {
            int var14 = 1337269158;
            var14 = Integer.rotateLeft(var14 * 1708570365, 25) ^ 1719445483;
            var14 = System.identityHashCode(this) ^ var14;
            var14 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var14, 29);
            int var15 = var14 ^ 1306538350;
            if ((var15 ^ var14) != 1306538350) {
                int var10000 = (39135944 ^ var14) - -706115069;
            }

            if ((363 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var16) {
            throw null;
        }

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
                                    id_8587("坫漩id_11529\u0e6c㘒ⷊ앿", Integer.rotateLeft(1234309398 ^ -1426171431, 26), HitSoundModule(1043214937) ^ 554772678, 1310132503 + 1509413575)
                                ),
                            id_8587("ᲱⓌ䴲ׁ㷗♍캏웱\udf5dꞯ述졚㣭ᤫॷবᨐ㩭쫌ଡ଼㭅寓", -1882050610 + -1413542949, MenuModule(2139475524) ^ -1404058628, -969313778 ^ 1849141712)
                                .concat(
                                    id_8587(
                                        "郃ꂔ텳쇙\uf1e4\ue22c㋈ʵግ揵叾䰣듥鵄\uf52e跸附븦嚉体",
                                        -344263834 + -1152644165,
                                        Integer.rotateLeft(-1634915868 ^ -1507252867, 14),
                                        id_11530(661336923) ^ 1925319994
                                    )
                                ),
                            Float.intBitsToFloat(id_11531(1428244599 ^ -1980922696, 26)),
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
                            id_11532("Duplicate Att".concat("ack Packets in"), " Single Tick"),
                            Float.intBitsToFloat(Integer.reverse(800883348) ^ 373050704),
                            String.format(
                                id_7067(
                                    "囎ẹ睔濲垛ᰭ\uf4f5쳚핦鷈뗕ꈷ勉ꍴ댌쏀큺\u0007\uf0b9\ue136턏憹繂䛡꺶蝈뿶꟎챞꓾볙䔣涋և稴嫈䭨\ueb04id_11533\ud83aꠄ袭른夛䧧깔웠\udeb1\ue750",
                                    1384628583 ^ 163741570,
                                    id_11534(495688714 ^ 643376104, 29),
                                    -986766824 + -488654394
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
                        case 0 -> -5022010261336218916L ^ -5022010261336218895L;
                        case 1 -> 2831892601247756209L ^ 2831892601247756207L;
                        case 2 -> -693901883108532117L ^ -693901883108532127L;
                        default -> -7858956616571528352L ^ -7858956616571528332L;
                    };
                    if (var8 < var10) {
                        this.id_9631++;
                        if (this.id_9631 >= 2) {
                            float var17 = class_3532.method_15363(
                                1.0F - (float)var8 / (float)(var10 + 1L), Cls_236(Integer.rotateLeft(-581003022 ^ -581001446, 19)), id_11536(362230998 - -702954446)
                            );
                            var4.add(
                                new Cls_640(
                                    id_1775.id_9481,
                                    "POLAR-COMBAT-A",
                                    "Bot Pattern ".concat("8 (0ms Cooldown ").concat("Reaction Delay)"),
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
        int var1 = id_7593.id_11528(-791936635);
        int var2 = var1 ^ 17981530;
        if ((var2 ^ var1) != 17981530) {
            int var10000 = (Integer.rotateRight(-773955105 ^ var1, 13) - 1850439996) * -773955105;
        }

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
        int var6 = -1074557760;
        var6 = Integer.rotateLeft(var6 * -1147676267, 9) ^ -1898100696;
        var6 = (int)Double.doubleToLongBits(var0) ^ var6;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var2) ^ var6, 8);
        int var7 = var6 ^ -2122936865;
        if ((var7 ^ var6) != -2122936865) {
            int var10000 = (1048903967 ^ var6) - -1908480345;
        }

        return class_3532.method_15350(var0, var2, var4);
    }

    private static boolean id_2523(String var0, Object var1) {
        int var2 = id_7593.id_11528(1531114170);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 19);
        int var3 = var2 ^ 1384881800;
        if ((var3 ^ var2) != 1384881800) {
            int var10000 = (Integer.rotateRight(164195378 ^ var2, 4) + 868333897) * 164195379;
        }

        return var0.equals(var1);
    }

    private static boolean id_0611() {
        int var0 = 238080662;
        var0 = Integer.rotateLeft(var0 * -1062954823, 4) ^ -201955127;
        int var1 = var0 ^ -435311722;
        if ((var1 ^ var0) != -435311722) {
            int var10000 = (-398624512 ^ var0) + 1795343377;
        }

        return Cls_834.id_0021();
    }

    private static String id_10390(String var0, int var1, int var2, int var3) {
        int var4 = 1306214255;
        var4 = Integer.rotateLeft(var4 * 334022477, 6) ^ -1047050687;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -130894412;
        if ((var5 ^ var4) != -130894412) {
            int var10000 = (-1242985765 ^ var4) + -15714220;
        }

        return id_8587(var0, var1, var2, var3);
    }

    private static CallSite v12mj7f92em8zq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ gy9hkvxitwx ^ var1.hashCode() ^ var5 + b8vnfs8oftvf ^ var8 * 340169879 ^ gy9hkvxitwx, 18)
                        ^ b8vnfs8oftvf
                );
            }

            String[] var9 = glxre117(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite id_11540(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1301408305;
            var15 = Integer.rotateLeft(var15 * -1486679707, 14) ^ -1372815460;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 29);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 14);
            int var16 = var15 ^ 1977980596;
            if ((var16 ^ var15) != 1977980596) {
                int var10000 = (-947158149 ^ var15) + -1880383435;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1119 ^ var1.hashCode() ^ var5 + id_11527 ^ var8 * -1006103087 ^ id_1119, 6) ^ id_11527);
            }

            String[] var9 = FriendRenderModule(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private class_1309 id_11538(class_746 var1, class_243 var2, class_243 var3) {
        try {
            int var13 = -1955851486;
            var13 = Integer.rotateLeft(var13 * -656241017, 23) ^ 1829645816;
            var13 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var13;
            int var14 = var13 ^ -2030831229;
            if ((var14 ^ var13) != -2030831229) {
                int var10000 = (228584097 ^ var13) - -2039478723;
            }

            if ((729 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var15) {
            throw null;
        }

        if (!id_6792()) {
            Cls_834.id_0022();
            throw null;
        }

        class_1309 var4 = null;
        double var5 = id_11541(7586901521576287857L ^ 1631966915651117454L);
        if (var1.field_17892 == null) {
            return null;
        }

        for (class_1297 var8 : var1.field_17892.method_18112()) {
            if (var8 != var1 && var8 instanceof class_1309 var9 && var9.method_5805()) {
                class_238 var10 = var9.method_5829();
                if (var10.method_992(var2, var3).isPresent() || this.id_11539(var2, var10) <= Double.longBitsToDouble(7470168077077379395L ^ 2856751317191139109L)) {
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
        int var11 = 0;
        int var9 = 787976259;
        var9 = Integer.rotateLeft(var9 * 1996806949, 3) ^ -2066678397;
        var9 = Integer.rotateLeft(System.identityHashCode(this) ^ var9, 15);
        var9 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var9;
        int var10 = (int)(1389914501 * -2022996079 + 1538399901 ^ var9 ^ 5457650568787704178L ^ 5457650568787704178L);

        while (true) {
            var11 = ((var10 ^ var9) - 1538399901) * 915151217;
            if (var11 > 168729541) {
                if (var11 > 1109231880) {
                    if (var11 > 1703806953) {
                        if (var11 == 1800566447) {
                            int var50 = (Integer.rotateRight(772391835 ^ var9, 8) + -1752412416) * 772391835;
                            var10 = (int)(1389914501 * -2022996079 + 1538399901 ^ var9 ^ -6892518410551712687L ^ -6892518410551712687L);
                            var50 = (Integer.rotateLeft(-775435528 ^ var9, 13) + 1804546883) * -775435527;
                            var11--;
                            continue;
                        }

                        if (var11 == 1965736386) {
                            int var10000 = (Integer.rotateLeft(114609976 ^ var9, 3) + -668813565) * 114609977;
                            var10 = (-611278545 * -2022996079 + 1538399901 ^ var9) + 1567600685 - 1567600685;
                            var10000 = (Integer.rotateRight(-410909826 ^ var9, 15) - 219941757) * -410909825;
                            var10 = -2104798013 * -2022996079 + 1538399901 ^ var9 ^ 515828755 ^ 515828755;
                            var10000 = (Integer.rotateRight(1276045946 ^ var9, 12) + 975963137) * 1276045947;
                            var10 = Integer.reverse(Integer.reverse(1389914501 * -2022996079 + 1538399901 ^ var9));
                            var11++;
                            continue;
                        }
                    } else {
                        if (var11 == 1389914501) {
                            int var54 = Integer.rotateRight(1761013126 ^ var9, 16) - -1169923467;
                            if (id_0611()) {
                                var54 = (int)(-5960872303109667393L ^ var9 ^ -8574545904829663396L);
                                var10 = 312668363 * -2022996079 + 1538399901 ^ var9;
                                var54 = (int)(-2480727138995595585L ^ var9 ^ -6706367485218121996L);
                                var10 = (-1845887559 * -2022996079 + 1538399901 ^ var9) + -1738248857 - -1738248857;
                                var11 += 4;
                            } else {
                                try {
                                    var11 += 2;
                                    if ((4789781804948446271L ^ var9 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var10 = -91978278 * -2022996079 + 1538399901 ^ var9;
                                } catch (IllegalStateException var14) {
                                    var10 = (-91978278 * -2022996079 + 1538399901 ^ var9) + 65276257 - 65276257;
                                }

                                var11--;
                            }
                            continue;
                        }

                        if (var11 == 1703806953) {
                            int var52 = (Integer.rotateRight(-1263470145 ^ var9, 9) - -439624356) * -1263470145;
                            var10 = (-543682223 * -2022996079 + 1538399901 ^ var9) + -471225088 - -471225088;
                            var52 = Integer.rotateRight(-248654322 ^ var9, 17) - 954895085;
                            var10 = Integer.reverse(Integer.reverse(1389914501 * -2022996079 + 1538399901 ^ var9));
                            continue;
                        }
                    }
                } else {
                    if (var11 == 187132118) {
                        int var63 = Integer.rotateRight(616401415 ^ var9, 7) - 2001819156;
                        var10 = 1439102721 * -2022996079 + 1538399901 ^ var9;
                        var63 = Integer.rotateRight(-1040104378 ^ var9, 11) - -2105220171;
                        var10 = (int)(756770679 * -2022996079 + 1538399901 ^ var9 ^ 2993157332996837783L ^ 2993157332996837783L);
                        var63 = (Integer.rotateLeft(-571229380 ^ var9, 14) - -454997121) * -571229379;
                        var10 = 1389914501 * -2022996079 + 1538399901 ^ var9;
                        continue;
                    }

                    if (var11 == 908335050) {
                        int var61 = (Integer.rotateLeft(-448080744 ^ var9, 15) + -932356701) * -448080743;
                        var10 = (int)(-927289539 * -2022996079 + 1538399901 ^ var9 ^ 6987332296090230706L ^ 6987332296090230706L);
                        var61 = (Integer.rotateRight(1448181118 ^ var9, 13) - 2017186173) * 1448181119;

                        try {
                            var10 = 1389914501 * -2022996079 + 1538399901 ^ var9;
                        } catch (ArithmeticException var12) {
                            var10 = (1389914501 * -2022996079 + 1538399901 ^ var9) + -315734738 - -315734738;
                        }
                        continue;
                    }

                    if (var11 == 1109231880) {
                        int var57 = Integer.rotateLeft(770420493 ^ var9, 8) - -1813524018;
                        var57 = (int)(-1199926519379203249L ^ var9 ^ -67409845951106205L);
                        var10 = 913668719 * -2022996079 + 1538399901 ^ var9 ^ -1952588870 ^ -1952588870;
                        var57 = (Integer.rotateLeft(163649365 ^ var9, 4) - 851407494) * 163649365;
                        var57 = (int)(-3786479004692452529L ^ var9 ^ -8097327981552714954L);

                        try {
                            var11 -= 3;
                            if ((-3393913413136431713L ^ var9 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var10 = 1389914501 * -2022996079 + 1538399901 ^ var9;
                        } catch (UnsupportedOperationException var13) {
                            var10 = (1389914501 * -2022996079 + 1538399901 ^ var9) + 137746138 - 137746138;
                        }

                        var11 += 3;
                        continue;
                    }
                }
            } else if (var11 > -486669414) {
                if (var11 > -91978278) {
                    if (var11 == -23051118) {
                        int var71 = Integer.rotateRight(1157731466 ^ var9, 11) + 1603181553;
                        var10 = Integer.reverse(Integer.reverse(-1596001255 * -2022996079 + 1538399901 ^ var9));
                        var71 = (Integer.rotateRight(247498302 ^ var9, 4) - -844242755) * 247498303;
                        var10 = (1389914501 * -2022996079 + 1538399901 ^ var9) + -1563697184 - -1563697184;
                        var71 = Integer.rotateRight(-425723602 ^ var9, 15) - -239285299;
                        var11 += 4;
                        continue;
                    }

                    if (var11 == 168729541) {
                        int var67 = Integer.rotateLeft(-96035380 ^ var9, 18) - 1391114991;
                        var10 = 920330380 * -2022996079 + 1538399901 ^ var9 ^ -1527575254 ^ -1527575254;
                        var67 = (Integer.rotateLeft(1022696241 ^ var9, 10) + 1712056874) * 1022696241;
                        var67 = (int)(-123931400916898993L ^ var9 ^ -7536629827945082530L);
                        var10 = Integer.reverse(Integer.reverse(1816502670 * -2022996079 + 1538399901 ^ var9));
                        var67 = Integer.rotateRight(532418542 ^ var9, 6) - -601649907;
                        var10 = (int)(1389914501 * -2022996079 + 1538399901 ^ var9 ^ -8651399596370039748L ^ -8651399596370039748L);
                        var11 -= 3;
                        continue;
                    }

                    int var66 = Integer.rotateRight(1677021282 ^ var9, 15) + 521296665;
                } else {
                    if (var11 == -414842151) {
                        int var75 = (Integer.rotateLeft(-1875326628 ^ var9, 5) - 2067661151) * -1875326627;
                        var10 = 1730928006 * -2022996079 + 1538399901 ^ var9;
                        var75 = Integer.rotateRight(-142851006 ^ var9, 17) + -60169415;
                        var10 = (1389914501 * -2022996079 + 1538399901 ^ var9) + -150450783 - -150450783;
                        var11 += 4;
                        continue;
                    }

                    if (var11 == -91978278) {
                        int var74 = (Integer.rotateRight(-277227558 ^ var9, 16) + 69124769) * -277227557;
                        Cls_834.id_0022();
                        throw null;
                    }
                }
            } else {
                if (var11 == -2057194321) {
                    int var87 = (Integer.rotateLeft(-1426657348 ^ var9, 8) - -1203460353) * -1426657347;
                    var10 = (-1105176928 * -2022996079 + 1538399901 ^ var9) + -1278782729 - -1278782729;
                    var87 = Integer.rotateRight(-2098699098 ^ var9, 3) - -561918123;
                    var87 = (int)(1782678490660095620L ^ var9 ^ 5492172453737110699L);
                    var10 = 688279277 * -2022996079 + 1538399901 ^ var9 ^ 1588781472 ^ 1588781472;
                    var87 = (int)(8954409528411338462L ^ var9 ^ 1548349980616119641L);
                    var10 = 1389914501 * -2022996079 + 1538399901 ^ var9;
                    var11 -= 5;
                    continue;
                }

                if (var11 == -1845887559) {
                    int var86 = (Integer.rotateLeft(1216068656 ^ var9, 12) + -883332853) * 1216068657;
                    var3 = id_5292(var1.field_1352, var2.field_1323, var2.field_1320);
                    var5 = class_3532.method_15350(var1.field_1351, var2.field_1322, var2.field_1325);
                    var7 = class_3532.method_15350(var1.field_1350, var2.field_1321, var2.field_1324);
                    return var1.method_1022(new class_243(var3, var5, var7));
                }

                int var77 = Integer.rotateLeft(-1603972187 ^ var9, 7) - 1889714230;
                var77 = (int)(7122440165654850383L ^ var9 ^ 450504111196563582L);
                if (var11 == -486669414) {
                    var77 = Integer.rotateLeft(791005669 ^ var9, 8) - -1175383562;
                    var77 = (int)(-1326477387158459569L ^ var9 ^ 3657067045884294911L);
                    var10 = -1331429121 * -2022996079 + 1538399901 ^ var9 ^ 229021162 ^ 229021162;
                    var77 = (Integer.rotateRight(-1134005386 ^ var9, 10) - -721184123) * -1134005385;
                    var77 = (int)(-2839648519630251245L ^ var9 ^ -1720915739059151618L);
                    var10 = (-229268962 * -2022996079 + 1538399901 ^ var9) + -930653844 - -930653844;
                    var77 = (int)(3573475199873866276L ^ var9 ^ -1372066269612749058L);
                    var10 = (1389914501 * -2022996079 + 1538399901 ^ var9) + 776158336 - 776158336;
                    var11 -= 5;
                    continue;
                }
            }

            int var79 = (Integer.rotateLeft(-381244931 ^ var9, 16) - 1139553502) * -381244931;
            var79 = (int)(3167164959831681871L ^ var9 ^ -941108173660882375L);
            var10 = (1389914501 * -2022996079 + 1538399901 ^ var9) + 1200624392 - 1200624392;
        }
    }

    private static String id_11532(String var0, String var1) {
        int var2 = id_7593.id_11528(399100197);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 15);
        int var3 = var2 ^ 74003069;
        if ((var3 ^ var2) != 74003069) {
            int var10000 = (Integer.rotateLeft(329317208 ^ var2, 5) + 1692143331) * 329317209;
        }

        return var0.concat(var1);
    }

    private static String id_7067(String var0, int var1, int var2, int var3) {
        int var4 = -556428466;
        var4 = Integer.rotateLeft(var4 * -1281965049, 12) ^ 720839229;
        var4 = var2 ^ var4;
        var4 = Integer.rotateRight(var3 ^ var4, 21);
        int var5 = var4 ^ -1694827580;
        if ((var5 ^ var4) != -1694827580) {
            int var10000 = (1143957642 ^ var4) - -1972004367;
        }

        return id_8587(var0, var1, var2, var3);
    }

    private static String id_11542(String var0, int var1, int var2, int var3) {
        int var4 = -886965799;
        var4 = Integer.rotateLeft(var4 * -1306346677, 24) ^ -1637834838;
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1072256988;
        if ((var5 ^ var4) != -1072256988) {
            int var10000 = (188174845 ^ var4) - 877479992;
        }

        return id_8587(var0, var1, var2, var3);
    }

    private static float id_11536(int var0) {
        int var1 = id_7593.id_11528(1614534749);
        int var2 = var1 ^ 592203304;
        if ((var2 ^ var1) != 592203304) {
            int var10000 = (Integer.rotateLeft(1131910773 ^ var1, 11) - 802740070) * 1131910773;
            var10000 = (int)(-9095801989847782577L ^ var1 ^ -8223428771119059365L);
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_6792() {
        int var0 = 1197887312;
        var0 = Integer.rotateLeft(var0 * 374493485, 24) ^ 605698327;
        int var1 = var0 ^ 95128265;
        if ((var1 ^ var0) != 95128265) {
            int var10000 = (1120781721 ^ var0) + -490018532;
        }

        return Cls_834.id_0021();
    }

    private static String[] FriendRenderModule(String var0) {
        int var1 = 145747414;
        var1 = Integer.rotateLeft(var1 * -1449377567, 10) ^ 477785341;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ 1084043624;
        if ((var2 ^ var1) != 1084043624) {
            int var10000 = (1211292862 ^ var1) + -2009504402;
        }

        return var0.split("\u0005\u0016", -1);
    }

    private static double id_11541(long var0) {
        int var2 = id_7593.id_11528(-1764821846);
        int var3 = var2 ^ -1813370;
        if ((var3 ^ var2) != -1813370) {
            int var10000 = Integer.rotateLeft(1764401196 ^ var2, 16) - -1064893297;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] glxre117(String var0) {
        return var0.split("\u0002\u000e", -1);
    }

    private static String id_11543(String var0, int var1, int var2, int var3) {
        int var4 = id_7593.id_11528(-385790027);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1315364619;
        if ((var5 ^ var4) != -1315364619) {
            int var10000 = Integer.rotateLeft(1486384960 ^ var4, 14) + -1093462021;
        }

        return id_8587(var0, var1, var2, var3);
    }

    private static Long id_11537(long var0) {
        int var2 = -1719195718;
        var2 = Integer.rotateLeft(var2 * -2007592575, 19) ^ 2117950352;
        int var3 = var2 ^ 1509733302;
        if ((var3 ^ var2) != 1509733302) {
            int var10000 = (-1065642996 ^ var2) + 1104705007;
        }

        return var0;
    }

    private static String id_11544(String var0, int var1, int var2, int var3) {
        int var4 = 1008222957;
        var4 = Integer.rotateLeft(var4 * 2025554017, 24) ^ -1469867838;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 24);
        int var5 = var4 ^ -1597126052;
        if ((var5 ^ var4) != -1597126052) {
            int var10000 = (-1663727439 ^ var4) + -1926454759;
        }

        return id_8587(var0, var1, var2, var3);
    }

    private static int HitSoundModule(int var0) {
        int var1 = -956818332;
        var1 = Integer.rotateLeft(var1 * -1907804275, 4) ^ -302354424;
        int var2 = var1 ^ 591220034;
        if ((var2 ^ var1) != 591220034) {
            int var10000 = (-440053466 ^ var1) + -1956325916;
        }

        return Integer.reverse(var0);
    }

    private static int MenuModule(int var0) {
        int var1 = 311414517;
        var1 = Integer.rotateLeft(var1 * -1715076861, 7) ^ -286295827;
        int var2 = var1 ^ 578562101;
        if ((var2 ^ var1) != 578562101) {
            int var10000 = (821290688 ^ var1) + -1446031462;
        }

        return Integer.reverse(var0);
    }

    private static int id_11530(int var0) {
        int var1 = -858998035;
        var1 = Integer.rotateLeft(var1 * 549650557, 12) ^ 722677179;
        var1 = Integer.rotateRight(var0 ^ var1, 28);
        int var2 = var1 ^ -184984233;
        if ((var2 ^ var1) != -184984233) {
            int var10000 = (943056826 ^ var1) - -548148247;
        }

        return Integer.reverse(var0);
    }

    private static String id_8587(String var0, int var1, int var2, int var3) {
        int var6 = id_7593.id_11528(1703844674);
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight(var1 ^ var6, 20);
        int var7 = var6 ^ -1864740185;
        if ((var7 ^ var6) != -1864740185) {
            int var10000 = Integer.rotateLeft(-178992667 ^ var6, 17) - -1180560906;
            var10000 = (int)(4028021094808349519L ^ var6 ^ 3657067045884379677L);
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1382665407 ^ var2 - var5) + id_11526, 22) ^ id_6008 + var5 * -89330777);
        }

        return new String(var4);
    }

    private static int id_11534(int var0, int var1) {
        int var2 = 1935210114;
        var2 = Integer.rotateLeft(var2 * -1607587365, 24) ^ 1548557801;
        var2 = Integer.rotateLeft(var1 ^ var2, 29);
        int var3 = var2 ^ 1842879209;
        if ((var3 ^ var2) != 1842879209) {
            int var10000 = (511765611 ^ var2) + -997390324;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11545(String var0, int var1, int var2, int var3) {
        int var4 = 847216609;
        var4 = Integer.rotateLeft(var4 * -51406973, 11) ^ -2099622486;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 5);
        int var5 = var4 ^ 1346814281;
        if ((var5 ^ var4) != 1346814281) {
            int var10000 = (1647951528 ^ var4) - -313372020;
        }

        return id_8587(var0, var1, var2, var3);
    }

    private static boolean id_11535(String var0, Object var1) {
        int var2 = -1386109015;
        var2 = Integer.rotateLeft(var2 * 835244091, 25) ^ -978923159;
        int var3 = var2 ^ -853391807;
        if ((var3 ^ var2) != -853391807) {
            int var10000 = (1615061480 ^ var2) + -1004895997;
        }

        return var0.equals(var1);
    }

    private static float Cls_236(int var0) {
        int var1 = id_7593.id_11528(-1270056134);
        var1 = Integer.rotateLeft(var0 ^ var1, 9);
        int var2 = var1 ^ -105520275;
        if ((var2 ^ var1) != -105520275) {
            int var10000 = (Integer.rotateRight(1308203095 ^ var1, 12) - 1972834756) * 1308203095;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String id_11546(String var0, int var1, int var2, int var3) {
        int var4 = 1387568534;
        var4 = Integer.rotateLeft(var4 * 1419579585, 26) ^ 1333563311;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 25);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1479634556;
        if ((var5 ^ var4) != -1479634556) {
            int var10000 = (-176550894 ^ var4) + 2018533294;
        }

        return id_8587(var0, var1, var2, var3);
    }

    private static int id_11531(int var0, int var1) {
        int var2 = id_7593.id_11528(634701470);
        int var3 = var2 ^ 1748147253;
        if ((var3 ^ var2) != 1748147253) {
            int var10000 = Integer.rotateRight(1306942123 ^ var2, 12) + 1933744624;
        }

        return Integer.rotateLeft(var0, var1);
    }
}
