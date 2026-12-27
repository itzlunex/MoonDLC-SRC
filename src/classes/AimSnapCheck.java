package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;

public class AimSnapCheck {
    private final Deque queue = new ArrayDeque();
    private final Deque queue2 = new ArrayDeque();
    private final Deque<Float> queue3 = new ArrayDeque<>();
    private final Deque queue4 = new ArrayDeque();
    private final Deque queue5 = new ArrayDeque();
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
    public float y = 0.0F;
    public float y2 = 0.0F;
    public float y22 = 1.0F;
    public float id_7949 = 0.0F;
    private static final int id_7950 = 105074050;
    private static final int id_7951 = -347162668;

    public void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.queue.clear();
        this.queue2.clear();
        this.queue3.clear();
        this.queue4.clear();
        this.queue5.clear();
        this.id_7943 = 0.0F;
        this.id_7944 = 0.0F;
        this.id_7945 = 0.0F;
        this.id_7946 = 0;
        this.id_4261 = 0.0F;
        this.id_5306 = false;
        this.id_7948 = 0.0F;
        this.id_6035 = 0;
        this.Cls_746 = 0.0F;
        this.y = 0.0F;
        this.y2 = 0.0F;
        this.y22 = 1.0F;
        this.id_7949 = 0.0F;
    }

    public List id_5350(ClientPlayerEntity player, float var2, float var3, String text, boolean var5) {
        ArrayList list = new ArrayList();
        float var7 = Math.abs(var2);
        float var8 = Math.abs(var3);
        float var9 = (float)Math.hypot(var2, var3);
        this.queue.add((Float)var2);
        if (this.queue.size() > 24) {
            this.queue.removeFirst();
        }

        this.queue2.add(var3);
        if (this.queue2.size() > 24) {
            this.queue2.removeFirst();
        }

        this.queue3.add(var9);
        if (this.queue3.size() > 24) {
            this.queue3.removeFirst();
        }

        float var10 = Math.abs(var9 - (this.queue3.size() > 1 ? this.Cls_805() : 0.0F));
        float y = Math.abs(var10 - this.id_7945);
        this.y = y;
        this.queue4.add(var10);
        if (this.queue4.size() > 24) {
            this.queue4.removeFirst();
        }

        this.queue5.add(y);
        if (this.queue5.size() > 24) {
            this.queue5.removeFirst();
        }

        String text2 = text;
        byte var15 = -1;
        switch (text2.hashCode()) {
            case -1808119063:
                if (text2.equals("Strict")) {
                    var15 = 1;
                }
                break;
            case 1727163223:
                if (text2.equals("Lenient")) {
                    var15 = 2;
                }
                break;
            case 1838807491:
                if (text2.equals(
                    "Polar Enterprise"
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
        if (y > var12 && var9 > 30.0F) {
            float var22 = Math.min(1.0F, (float)(y / (var12 * 1.3)));
            list.add(
                new AuditorViolation(
                    ViolationSeverity.VIOLATION_SEVERITY3,
                    "POLAR-AIM-A",
                    "Snap & Angular Jerk Spike",
                    var22,
                    String.format(
                        "Extreme 3rd derivative jerk (j: %.1f°/t² > limit: %.1f°/t², Δθ: %.1f°)", (Float)y, var12, var9
                    ),
                    y,
                    var12,
                    "Add deceleration smoothing / Fitts's law sub-movement damping to reduce abrupt angular acceleration spikes."
                )
            );
        }

        if (this.queue.size() >= 8) {
            float y2 = this.id_7970(this.queue);
            this.y2 = y2;

            double var27;
            if ("Polar Enterprise".equals(text)) {
                var27 = 0.985;
            } else if ("Strict".equals(text)) {
                var27 = 0.99;
            } else {
                var27 = 0.995;
            }
            if (y2 > var27 && this.FallingStarsModule(this.queue)) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY3,
                        "POLAR-AIM-B",
                        "Bézier / Polynomial Curve Linearity",
                        0.92F,
                        String.format("Unnaturally smooth mathematical trajectory (R²: %.4f > limit: %.3f, 0 tremor)", y2, var27),
                        y2,
                        var27,
                        "Inject 1/f neuromuscular pink noise or subtle motor tremor into rotation interpolation curves."
                    )
                );
            }
        }

        if (this.id_7946 > 0) {
            this.id_7946--;
            if (this.id_4261 > 3.0F) {
                float y2 = (var9 + 0.001F)
                    / (this.id_4261 + 0.001F);
                this.y22 = y2;
                String text3 = text;
                byte var33 = -1;
                switch (text3.hashCode()) {
                    case -1808119063:
                        if (text3.equals("Strict")) {
                            var33 = 1;
                        }
                        break;
                    case 1727163223:
                        if (text3.equals("Lenient")) {
                            var33 = 2;
                        }
                        break;
                    case 1838807491:
                        if (text3.equals("Polar Enterprise")) {
                            var33 = 0;
                        }
                }
                double var28 = switch (var33) {
                    case 0 -> 0.22;
                    case 1 -> 0.16;
                    case 2 -> 0.06;
                    default -> 0.12;
                };
                if (y2 < var28) {
                    float var31 = MathHelper.clamp(
                        1.0F - (float)(y2 / var28), 0.7F, 0.98F
                    );
                    list.add(
                        new AuditorViolation(
                            ViolationSeverity.VIOLATION_SEVERITY4,
                            "POLAR-AIM-C",
                            "Post-Attack Kinematic Freeze [post(default)]",
                            var31,
                            String.format(
                                "Angular speed collapsed instantly on t+1 (Ratio: %.3f < min: %.3f, from %.2f° to %.2f°)", y2, var28, this.id_4261, var9
                            ),
                            y2,
                            var28,
                            "Retain residual rotation momentum for 1-2 ticks after attack packet instead of freezing instantly on target."
                        )
                    );
                }

                float var32 = Math.abs(var2 - this.Cls_204);
                if (Math.signum(var2) != Math.signum(this.Cls_204)
                    && Math.abs(var2) > 18.0F
                    && this.id_4261 > 15.0F) {
                    list.add(
                        new AuditorViolation(
                            ViolationSeverity.VIOLATION_SEVERITY4,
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

        if (this.queue.size() >= 10) {
            float var25 = this.id_7480(this.queue, this.queue2);
            this.id_7949 = var25;
            if (Math.abs(var25) > 0.992F && this.FallingStarsModule(this.queue) && this.FallingStarsModule(this.queue2)) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY3,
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

            if (var9 < 1.0F || this.id_6035 > 8) {
                boolean var26 = text.equals("Polar Enterprise") || text.equals("Strict");
                if (var26 && this.id_6025 > 30.0F && this.id_6035 <= 6) {
                    boolean var29 = this.id_7966(this.queue, this.id_6035);
                    if (!var29) {
                        list.add(
                            new AuditorViolation(
                                ViolationSeverity.VIOLATION_SEVERITY3,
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
        return list;
    }

    public void id_5353(float yaw, float pitch) {
        this.id_7946 = 2;
        this.id_4261 = (float)Math.hypot(this.id_7943, this.id_7944);
        this.Cls_204 = this.id_7943;
        this.id_7947 = this.id_7944;
    }

    private float Cls_805() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.queue3.size() < 2) {
            return 0.0F;
        }

        int var1 = 0;
        int var2 = this.queue3.size() - 2;

        for (float var4 : this.queue3) {
            if (var1 == var2) {
                return var4;
            }

            var1++;
        }

        return 0.0F;
    }

    private float id_7970(Deque<Float> queue) {
        int queueCount = queue.size();
        if (queueCount < 6) {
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

        for (float var21 : queue) {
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

        var18 /= queueCount;
        double var40 = queueCount * (var7 * var11 - var9 * var9) - var3 * (var3 * var11 - var9 * var7) + var7 * (var3 * var9 - var7 * var7);
        if (Math.abs(var40) < 1.0E-9) {
            return 0.0F;
        }

        double var41 = (var5 * (var7 * var11 - var9 * var9) - var3 * (var13 * var11 - var9 * var15) + var7 * (var13 * var9 - var7 * var15)) / var40;
        double var42 = (queueCount * (var13 * var11 - var9 * var15) - var5 * (var3 * var11 - var9 * var7) + var7 * (var3 * var15 - var13 * var7)) / var40;
        double var26 = (queueCount * (var7 * var15 - var13 * var9) - var3 * (var3 * var15 - var13 * var7) + var5 * (var3 * var9 - var7 * var7)) / var40;
        double var28 = 0.0;
        double var30 = 0.0;
        var17 = 0;

        for (float var33 : queue) {
            double var34 = var17;
            double var36 = var41 + var42 * var34 + var26 * var34 * var34;
            var28 += (var33 - var18) * (var33 - var18);
            var30 += (var33 - var36) * (var33 - var36);
            var17++;
        }

        if (var28 < 1.0E-6) {
            return 0.0F;
        }

        double value = 1.0 - var30 / var28;
        return (float)MathHelper.clamp(value, 0.0, 1.0);
    }

    private float id_7480(Deque<Float> queue, Deque<Float> queue2) {
        int var3 = Math.min(queue.size(), queue2.size());
        if (var3 < 5) {
            return 0.0F;
        }

        double var4 = 0.0;
        double var6 = 0.0;

        for (float var9 : queue) {
            var4 += var9;
        }

        for (float var25 : queue2) {
            var6 += var25;
        }

        var4 /= var3;
        var6 /= var3;
        double var24 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        ArrayList list = new ArrayList(queue);
        ArrayList list2 = new ArrayList(queue2);

        for (int i = 0; i < var3; i++) {
            double var17 = ((Float)list.get(i)).floatValue() - var4;
            double var19 = ((Float)list2.get(i)).floatValue() - var6;
            var24 += var17 * var19;
            var10 += var17 * var17;
            var12 += var19 * var19;
        }

        return !(var10 < 1.0E-6) && !(var12 < 1.0E-6) ? (float)(var24 / (Math.sqrt(var10) * Math.sqrt(var12))) : 0.0F;
    }

    private boolean FallingStarsModule(Deque<Float> queue) {
        float var2 = 0.0F;

        for (float var4 : queue) {
            var2 += Math.abs(var4);
        }

        return var2 / queue.size() > 1.2F;
    }

    private boolean id_7966(Deque queue, int var2) {
        if (queue.size() < 3) {
            return true;
        }

        ArrayList list = new ArrayList(queue);
        int var4 = Math.max(0, list.size() - var2);

        for (int i = var4 + 1; i < list.size(); i++) {
            if (Math.signum((Float)list.get(i)) != Math.signum((Float)list.get(i - 1)) && Math.abs((Float)list.get(i)) > 0.4F) {
                return true;
            }
        }

        return false;
    }
}
