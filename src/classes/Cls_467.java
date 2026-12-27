package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;

public class Cls_467 {
    private final Deque id_7597 = new ArrayDeque();
    private final Deque id_7942 = new ArrayDeque();
    private final Deque<Float> id_4848 = new ArrayDeque<>();
    private final Deque id_6770 = new ArrayDeque();
    private final Deque id_7149 = new ArrayDeque();
    private float id_7943 = 0.0F;
    private float id_7944 = 0.0F;
    private float id_7945 = 0.0F;
    private int id_7946 = 0;
    private float id_4261 = 0.0F;
    private float Cls_204 = 0.0F;
    private float id_7947 = 0.0F;
    private boolean id_5306 = false;
    private float id_6025 = 0.0F;
    private float id_7948 = 0.0F;
    private int id_6035 = 0;
    private float Cls_746 = 0.0F;
    public float id_5355 = 0.0F;
    public float id_4380 = 0.0F;
    public float id_3314 = 1.0F;
    public float id_7949 = 0.0F;
    private static final int id_7950 = 105074050;
    private static final int id_7951 = -347162668;

    private static boolean id_7953(String var0, Object var1) {
        return var0.equals(var1);
    }

    public void id_5357() {
        if (!Cls_834.id_0021()) {
            id_7954();
        }

        this.id_7597.clear();
        this.id_7942.clear();
        this.id_4848.clear();
        this.id_6770.clear();
        this.id_7149.clear();
        this.id_7943 = 0.0F;
        this.id_7944 = 0.0F;
        this.id_7945 = 0.0F;
        this.id_7946 = 0;
        this.id_4261 = 0.0F;
        this.id_5306 = false;
        this.id_7948 = 0.0F;
        this.id_6035 = 0;
        this.Cls_746 = 0.0F;
        this.id_5355 = 0.0F;
        this.id_4380 = 0.0F;
        this.id_3314 = 1.0F;
        this.id_7949 = 0.0F;
    }

    private static Float id_5036(float var0) {
        return var0;
    }

    private static int id_4923(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int Cls_065(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_7955(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    public List id_5350(ClientPlayerEntity var1, float var2, float var3, String var4, boolean var5) {
        ArrayList var6 = new ArrayList();
        float var7 = Math.abs(var2);
        float var8 = Math.abs(var3);
        float var9 = (float)Math.hypot(var2, var3);
        this.id_7597.add(id_7956(var2));
        if (this.id_7597.size() > (24)) {
            this.id_7597.removeFirst();
        }

        this.id_7942.add(var3);
        if (this.id_7942.size() > (24)) {
            this.id_7942.removeFirst();
        }

        this.id_4848.add(var9);
        if (this.id_4848.size() > (24)) {
            this.id_4848.removeFirst();
        }

        float var10 = id_7957(var9 - (this.id_4848.size() > 1 ? this.Cls_805() : 0.0F));
        float var11 = id_5159(var10 - this.id_7945);
        this.id_5355 = var11;
        this.id_6770.add(var10);
        if (this.id_6770.size() > id_7507(1572864, 16)) {
            this.id_6770.removeFirst();
        }

        this.id_7149.add(var11);
        if (this.id_7149.size() > 24) {
            this.id_7149.removeFirst();
        }

        String var14 = var4;
        byte var15 = -1;
        switch (var14.hashCode()) {
            case -1808119063:
                if (id_7958(var14, "Strict")) {
                    var15 = 1;
                }
                break;
            case 1727163223:
                if (id_6016(var14, "Lenient")) {
                    var15 = 2;
                }
                break;
            case 1838807491:
                if (var14.equals(
                    id_3285("긩篆ִ\uef69륉䍊ⳟ\uf6a3", id_2532(-569899575) ^ -1959385734, id_7959(-1549755395, 21), 354634614)
                        .concat("terprise")
                )) {
                    var15 = 0;
                }
        }
        double var12 = switch (var15) {
            case 0 -> 110.0;
            case 1 -> 135.0;
            case 2 -> 180.0;
            default -> 150.0;
        };
        if (var11 > var12 && var9 > 30.0F) {
            float var22 = Math.min(1.0F, (float)(var11 / (var12 * 1.3)));
            var6.add(
                new Cls_640(
                    id_1775.id_4147,
                    "POLAR-AIM-A",
                    "Snap & Angula".concat(id_3285("笲꺰킫㩔汰阸旅⎧喴뽼\ue10dᓓ", id_7961(-2103549044) ^ 544864824, 578526120, 354634614)),
                    var22,
                    String.format(
                        id_7962(id_7963("Extreme 3rd deriv", "ative jerk (j: %"), ".1f°/t² > limit: %.1").concat("f°/t², Δθ: %.1f°)"), id_5036(var11), var12, var9
                    ),
                    var11,
                    var12,
                    "Add deceleration smoothing / Fitts's law sub-movement damping to reduce abrupt angular acceleration spikes."
                )
            );
        }

        if (this.id_7597.size() >= (8)) {
            float var23 = id_7964(this, this.id_7597);
            this.id_4380 = var23;

            double var27;
            if ("Polar E".concat(id_5552("늈杂ᤢ\uf3e5ꗔ徇ぬ\uea21鰇", id_4923(2061215573, 17), 1542865169, 354634614)).equals(var4)) {
                var27 = 0.985;
            } else if (id_3285("䍕隢\ue8d5Ȟ吧깡", -1119842901, 1872667738, id_1067(-1003130225) ^ -462559403).equals(var4)) {
                var27 = 0.99;
            } else {
                var27 = 0.995;
            }
            if (var23 > var27 && this.FallingStarsModule(this.id_7597)) {
                var6.add(
                    new Cls_640(
                        id_1775.id_4147,
                        "POLAR-AIM-B",
                        "Bézier / Polynomial Curve Linearity",
                        0.92F,
                        String.format("Unnaturally smooth mathematical trajectory (R²: %.4f > limit: %.3f, 0 tremor)", var23, var27),
                        var23,
                        var27,
                        "Inject 1/f neuromuscular pink noise or subtle motor tremor into rotation interpolation curves."
                    )
                );
            }
        }

        if (this.id_7946 > 0) {
            this.id_7946--;
            if (this.id_4261 > 3.0F) {
                float var24 = (var9 + 0.001F)
                    / (this.id_4261 + 0.001F);
                this.id_3314 = var24;
                String var30 = var4;
                byte var33 = -1;
                switch (var30.hashCode()) {
                    case -1808119063:
                        if (id_7953(
                            var30, id_7955("蠁巶⎁쥊齳攵", 2110319373, Cls_065(572267969, 25), 354634614)
                        )) {
                            var33 = 1;
                        }
                        break;
                    case 1727163223:
                        if (var30.equals("Lenient")) {
                            var33 = 2;
                        }
                        break;
                    case 1838807491:
                        if (var30.equals("Polar Enterprise")) {
                            var33 = 0;
                        }
                }
                double var28 = switch (var33) {
                    case 0 -> 0.22;
                    case 1 -> 0.16;
                    case 2 -> 0.06;
                    default -> 0.12;
                };
                if (var24 < var28) {
                    float var31 = MathHelper.clamp(
                        1.0F - (float)(var24 / var28), 0.7F, 0.98F
                    );
                    var6.add(
                        new Cls_640(
                            id_1775.Cls_480,
                            "POLAR-AIM-C",
                            "Post-Attack Kinematic Freeze [post(default)]",
                            var31,
                            String.format(
                                "Angular speed collapsed instantly on t+1 (Ratio: %.3f < min: %.3f, from %.2f° to %.2f°)", var24, var28, this.id_4261, var9
                            ),
                            var24,
                            var28,
                            "Retain residual rotation momentum for 1-2 ticks after attack packet instead of freezing instantly on target."
                        )
                    );
                }

                float var32 = Math.abs(var2 - this.Cls_204);
                if (Math.signum(var2) != Math.signum(this.Cls_204)
                    && Math.abs(var2) > 18.0F
                    && this.id_4261 > 15.0F) {
                    var6.add(
                        new Cls_640(
                            id_1775.Cls_480,
                            "POLAR-AIM-C-SNAPOFF",
                            "Post-Attack Snap-Off / Reverse Flick",
                            0.88F,
                            String.format("Crosshair snapped away from target on t+1 (Reverse ΔYaw: %.1f°)", var2),
                            Math.abs(var2),
                            18.0,
                            "Smooth out post-attack orientation transitions and avoid snap-resetting view angles."
                        )
                    );
                }
            }
        }

        if (this.id_7597.size() >= (10)) {
            float var25 = this.id_7480(this.id_7597, this.id_7942);
            this.id_7949 = var25;
            if (Math.abs(var25) > 0.992F && this.FallingStarsModule(this.id_7597) && this.FallingStarsModule(this.id_7942)) {
                var6.add(
                    new Cls_640(
                        id_1775.id_4147,
                        "POLAR-AIM-G",
                        "Linear Diagonal Aim / Axis Symmetry",
                        0.85F,
                        String.format("Constant yaw/pitch ratio without biological wrist asymmetry (Pearson r: %.4f)", var25),
                        Math.abs(var25),
                        0.992,
                        "Decouple yaw and pitch acceleration curves to simulate independent wrist/arm biomechanical axes."
                    )
                );
            }
        }

        if (!this.id_5306 && var9 > 22.0F) {
            this.id_5306 = true;
            this.id_6025 = var9;
            this.id_7948 = var9;
            this.id_6035 = 1;
            this.Cls_746 = var9;
        } else if (this.id_5306) {
            this.id_6035++;
            this.id_7948 += var9;
            if (var9 > this.Cls_746) {
                this.Cls_746 = var9;
            }

            if (var9 < 1.0F || this.id_6035 > (8)) {
                boolean var26 = var4.equals("Polar Enterprise") || var4.equals("Strict");
                if (var26 && this.id_6025 > 30.0F && this.id_6035 <= 6) {
                    boolean var29 = this.id_7966(this.id_7597, this.id_6035);
                    if (!var29) {
                        var6.add(
                            new Cls_640(
                                id_1775.id_4147,
                                "POLAR-AIM-I",
                                "Missing Ballistic Overshoot / Algorithmic Damping",
                                0.78F,
                                String.format("Fast snap of %.1f° settled asymptotically with 0 biological overshoot", this.id_6025),
                                this.id_6025,
                                30.0,
                                "Enable micro-overshoot and corrective sub-movements for flicks > 25 degrees."
                            )
                        );
                    }
                }

                this.id_5306 = false;
            }
        }

        this.id_7943 = var2;
        this.id_7944 = var3;
        this.id_7945 = var10;
        return var6;
    }

    public void id_5353(float var1, float var2) {
        this.id_7946 = 2;
        this.id_4261 = (float)Math.hypot(this.id_7943, this.id_7944);
        this.Cls_204 = this.id_7943;
        this.id_7947 = this.id_7944;
    }

    private static int id_1067(int var0) {
        return Integer.reverse(var0);
    }

    private static float id_7957(float var0) {
        return Math.abs(var0);
    }

    private float Cls_805() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_4848.size() < 2) {
            return 0.0F;
        }

        int var1 = 0;
        int var2 = this.id_4848.size() - 2;

        for (float var4 : this.id_4848) {
            if (var1 == var2) {
                return var4;
            }

            var1++;
        }

        return 0.0F;
    }

    private static int id_2532(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_7967(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static String id_7210(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static String id_1721(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static String id_3285(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 318035102 ^ var2 ^ var5 * 1463970043 ^ id_7950, 14) ^ id_7951);
        }

        return new String(var4);
    }

    private float id_7970(Deque<Float> var1) {
        int var2 = var1.size();
        if (var2 < 6) {
            return 0.0F;
        }

        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        int var17 = 0;
        double var18 = 0.0;

        for (float var21 : var1) {
            double var22 = var17;
            double var24 = var21;
            var18 += var24;
            var3 += var22;
            var5 += var24;
            var7 += var22 * var22;
            var9 += var22 * var22 * var22;
            var11 += var22 * var22 * var22 * var22;
            var13 += var22 * var24;
            var15 += var22 * var22 * var24;
            var17++;
        }

        var18 /= var2;
        double var40 = var2 * (var7 * var11 - var9 * var9) - var3 * (var3 * var11 - var9 * var7) + var7 * (var3 * var9 - var7 * var7);
        if (Math.abs(var40) < 1.0E-9) {
            return 0.0F;
        }

        double var41 = (var5 * (var7 * var11 - var9 * var9) - var3 * (var13 * var11 - var9 * var15) + var7 * (var13 * var9 - var7 * var15)) / var40;
        double var42 = (var2 * (var13 * var11 - var9 * var15) - var5 * (var3 * var11 - var9 * var7) + var7 * (var3 * var15 - var13 * var7)) / var40;
        double var26 = (var2 * (var7 * var15 - var13 * var9) - var3 * (var3 * var15 - var13 * var7) + var5 * (var3 * var9 - var7 * var7)) / var40;
        double var28 = 0.0;
        double var30 = 0.0;
        var17 = 0;

        for (float var33 : var1) {
            double var34 = var17;
            double var36 = var41 + var42 * var34 + var26 * var34 * var34;
            var28 += (var33 - var18) * (var33 - var18);
            var30 += (var33 - var36) * (var33 - var36);
            var17++;
        }

        if (var28 < 1.0E-6) {
            return 0.0F;
        }

        double var43 = 1.0 - var30 / var28;
        return (float)MathHelper.clamp(var43, 0.0, 1.0);
    }

    private float id_7480(Deque<Float> var1, Deque<Float> var2) {
        int var3 = Math.min(var1.size(), var2.size());
        if (var3 < 5) {
            return 0.0F;
        }

        double var4 = 0.0;
        double var6 = 0.0;

        for (float var9 : var1) {
            var4 += var9;
        }

        for (float var25 : var2) {
            var6 += var25;
        }

        var4 /= var3;
        var6 /= var3;
        double var24 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        ArrayList var14 = new ArrayList(var1);
        ArrayList var15 = new ArrayList(var2);

        for (int var16 = 0; var16 < var3; var16++) {
            double var17 = ((Float)var14.get(var16)).floatValue() - var4;
            double var19 = ((Float)var15.get(var16)).floatValue() - var6;
            var24 += var17 * var19;
            var10 += var17 * var17;
            var12 += var19 * var19;
        }

        return !(var10 < 1.0E-6) && !(var12 < 1.0E-6) ? (float)(var24 / (Math.sqrt(var10) * Math.sqrt(var12))) : 0.0F;
    }

    private boolean FallingStarsModule(Deque<Float> var1) {
        float var2 = 0.0F;

        for (float var4 : var1) {
            var2 += Math.abs(var4);
        }

        return var2 / var1.size() > 1.2F;
    }

    private boolean id_7966(Deque var1, int var2) {
        if (var1.size() < 3) {
            return true;
        }

        ArrayList var3 = new ArrayList(var1);
        int var4 = Math.max(0, var3.size() - var2);

        for (int var5 = var4 + 1; var5 < var3.size(); var5++) {
            if (Math.signum((Float)var3.get(var5)) != Math.signum((Float)var3.get(var5 - 1)) && Math.abs((Float)var3.get(var5)) > 0.4F) {
                return true;
            }
        }

        return false;
    }

    private static String id_7971(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static int id_7959(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String[] id_7969(String var0) {
        return var0.split("\u0007\u000e", -1);
    }

    private static String id_7972(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static float id_7964(Cls_467 var0, Deque var1) {
        return var0.id_7970(var1);
    }

    private static String id_5552(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static boolean id_7958(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String id_7963(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_7973(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static float id_5159(float var0) {
        return Math.abs(var0);
    }

    private static String id_7974(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static String[] ghlbb8p9(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Float id_7956(float var0) {
        return var0;
    }

    private static int id_7961(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_7954() {
        Cls_834.id_0022();
    }

    private static boolean id_6016(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String id_7975(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static String id_7962(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_5923(String var0, int var1, int var2, int var3) {
        return id_3285(var0, var1, var2, var3);
    }

    private static int id_7507(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }
}
