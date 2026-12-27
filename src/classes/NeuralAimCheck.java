package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;

public class NeuralAimCheck {
    private final Deque queue = new ArrayDeque();
    private final Deque queue2 = new ArrayDeque();
    private final Deque queue3 = new ArrayDeque();
    private final Deque<Float> queue4 = new ArrayDeque<>();
    private float id_3301 = 0.0F;
    public float y2 = 0.0F;
    public float y = 0.0F;
    public float y3 = 1.0F;
    public float y4 = 0.0F;
    private static final int id_3304 = -2144758323;
    private static final int id_3305 = 942124177;

    public void id_3314(float yaw) {
        this.queue2.add(Math.abs(yaw));
        if (this.queue2.size() > 15) {
            this.queue2.removeFirst();
        }
    }

    public List id_3315(ClientPlayerEntity player, LivingEntity entity, float a, float pitch2, float var5, float var6, String text) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ArrayList list = new ArrayList();
        float var9 = Math.abs(var5);
        this.queue.add(var9);
        if (this.queue.size() > 30) {
            this.queue.removeFirst();
        }

        if (this.id_3301 != 0.0F && var9 > 0.05F) {
            boolean var10 = var5 * this.id_3301 < 0.0F;
            this.queue4.add(var10 ? 1.0F : 0.0F);
            if (this.queue4.size() > 20) {
                this.queue4.removeFirst();
            }
        }

        if (this.queue4.size() >= 16) {
            float var22 = 0.0F;

            for (float var12 : this.queue4) {
                var22 += var12;
            }

            float y = var22 / this.queue4.size();
            this.y = y;
            if (y > 0.72F && var9 > 0.35F) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY,
                        "POLAR-ML-A-JITTER",
                        "High-Frequency Alternating Jitter (Spectral Noise Flaw)",
                        0.86F,
                        String.format(
                            "Unnatural 20Hz sign oscillation (Sign-flip rate: %.1f%% > Max: 72.0%%)",
                            y * 100.0F
                        ),
                        y,
                        0.72,
                        "Use low-frequency (8-12Hz) smooth tremor instead of alternating 1-tick direction flips."
                    )
                );
            }
        }

        if (this.queue.size() >= 20) {
            float y = this.id_2855(this.queue, 8);
            this.y2 = y;
            if (y > 2.82F && text.equals("Polar Enterprise")) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY,
                        "POLAR-ML-A-ENTROPY",
                        "Synthetic High Entropy (Uniform Noise Signature)",
                        0.8F,
                        String.format("Crosshair noise distribution matches uniform RNG (Shannon Entropy: %.2f > Max: 2.82)", y),
                        y,
                        2.82,
                        "Replace uniform Math.random() jitter with 1/f Pink Noise or BiomechanicalAimModel."
                    )
                );
            }
        }

        if (entity != null && entity.isAlive()) {
            float b = AngleUtil.rotationTo(entity.getBoundingBox().getCenter()).getYaw();
            float pitch = AngleUtil.rotationTo(entity.getBoundingBox().getCenter()).getPitch();
            float var29 = (float)Math.hypot(AngleUtil.angleDifference(a, b), pitch2 - pitch);
            this.queue3.add(var29);
            if (this.queue3.size() > 20) {
                this.queue3.removeFirst();
            }

            if (this.queue3.size() >= 15) {
                float y = this.getDeviation(this.queue3);
                this.y3 = y;
                boolean var14 = player.getVelocity().lengthSquared() > 0.005
                    || entity.getVelocity().lengthSquared() > 0.005;

                double var15;
                if ("Polar Enterprise".equals(text)) {
                    var15 = 0.04;
                } else if ("Strict".equals(text)) {
                    var15 = 0.025;
                } else {
                    var15 = 0.012;
                }
                if (var14 && y < var15) {
                    list.add(
                        new AuditorViolation(
                            ViolationSeverity.VIOLATION_SEVERITY,
                            "POLAR-ML-B-LOCK",
                            "Static Crosshair Lock (Target-Relative Offset Invariance)",
                            0.9F,
                            String.format("Crosshair rigidly pinned to entity center during movement (Var: %.4f < Min: %.4f)", y, var15),
                            y,
                            var15,
                            "Enable orbit drift, deliberate multipoint targeting, or dynamic aim points across the hitbox."
                        )
                    );
                }
            }
        }

        if (this.queue.size() >= 15 && this.queue2.size() >= (6)) {
            float deviation = this.getDeviation(this.queue);
            float deviation2 = this.getDeviation(this.queue2);
            if (deviation > 1.5F && deviation2 < 0.25F) {
                float y = (1.0F - deviation2 / deviation) * 100.0F;
                this.y4 = y;
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY,
                        "POLAR-ML-C-RNN",
                        "Recurrent Sequence Feature Collapse [m3-rnn]",
                        0.94F,
                        String.format("Crosshair noise collapsed by %.1f%% on attack ticks (Tracking Var: %.2f vs Attack Var: %.2f)", y, deviation, deviation2),
                        y,
                        85.0,
                        "Ensure rotational noise & smoothing continue seamlessly through attack ticks without suppression."
                    )
                );
            }
        }

        this.id_3301 = var5;
        return list;
    }

    private float id_2855(Deque<Float> queue, int var2) {
        if (queue.isEmpty()) {
            return 0.0F;
        }

        float var3 = 3.4028235E38F;
        float var4 = -3.4028235E38F;

        for (float var6 : queue) {
            if (var6 < var3) {
                var3 = var6;
            }

            if (var6 > var4) {
                var4 = var6;
            }
        }

        if (var4 - var3 < 1.0E-5) {
            return 0.0F;
        }

        int[] values = new int[var2];

        for (float var7 : queue) {
            int value = (int)((var7 - var3) / (var4 - var3) * (var2 - 1));
            value = MathHelper.clamp(value, 0, var2 - 1);
            values[value]++;
        }

        int queueCount = queue.size();
        float var16 = 0.0F;

        for (int var11 : values) {
            if (var11 > 0) {
                float var12 = (float)var11 / queueCount;
                var16 = (float)(var16 - var12 * (Math.log(var12) / Math.log(2.0)));
            }
        }

        return var16;
    }

    public void reset() {
        this.queue.clear();
        this.queue2.clear();
        this.queue3.clear();
        this.queue4.clear();
        this.id_3301 = 0.0F;
        this.y2 = 0.0F;
        this.y = 0.0F;
        this.y3 = 1.0F;
        this.y4 = 0.0F;
    }

    private float getDeviation(Deque<Float> queue3) {
        if (queue3.isEmpty()) {
            return 0.0F;
        }

        float var2 = 0.0F;

        for (float var4 : queue3) {
            var2 += var4;
        }

        float var8 = var2 / queue3.size();
        float var9 = 0.0F;

        for (float var6 : queue3) {
            float var7 = var6 - var8;
            var9 += var7 * var7;
        }

        return var9 / queue3.size();
    }
}
