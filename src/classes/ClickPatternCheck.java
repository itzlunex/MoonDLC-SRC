package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class ClickPatternCheck {
    private final Deque<Long> queue = new ArrayDeque<>();
    private long lastTime = 0L;
    public double id_5202 = 0.0;
    public double id_2070 = 0.0;
    public double y = 0.0;
    public double id_5204 = 0.0;
    private static final int id_5205 = 703858063;
    private static final int id_5206 = 68913623;

    public void reset() {
        this.queue.clear();
        this.lastTime = 0L;
        this.id_5202 = 0.0;
        this.id_2070 = 0.0;
        this.y = 0.0;
        this.id_5204 = 0.0;
    }

    public List id_5214(String text) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        ArrayList list = new ArrayList();
        long now = System.currentTimeMillis();
        if (this.lastTime > 0L) {
            long y = now - this.lastTime;
            this.lastTime = now;
            if (y < 30L && y > 0L) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY2,
                        "POLAR-CLICK-D",
                        "Impossible Micro-Interval / Double-Click",
                        0.96F,
                        String.format("Click interval %dms is below physical switch debounce threshold", new Object[]{y}),
                        y,
                        30.0,
                        "Enforce minimum delay between clicks"
                    )
                );
            }

            this.queue.add(y);
            if (this.queue.size() > 35) {
                this.queue.removeFirst();
            }

            if (this.queue.size() >= 14) {
                this.SeeInvisiblesModule(text, list);
            }
        } else {
            this.lastTime = now;
        }

        return list;
    }

    private void SeeInvisiblesModule(String text, List list) {
        int queueCount = this.queue.size();
        double var4 = 0.0;

        for (long var7 : this.queue) {
            var4 += var7;
        }

        double var28 = var4 / queueCount;
        this.id_5204 = var28;
        double var8 = 0.0;

        for (long var11 : this.queue) {
            double var13 = var11 - var28;
            var8 += var13 * var13;
        }

        double var29 = var8 / queueCount;
        double y = Math.sqrt(var29);
        this.y = y;
        String text2 = text;
        byte var17 = -1;
        switch (text2.hashCode()) {
            case -1808119063:
                if (text2.equals("Strict")) {
                    var17 = 1;
                }
                break;
            case 1727163223:
                if (text2.equals("Lenient")) {
                    var17 = 2;
                }
                break;
            case 1838807491:
                if (text2.equals("Polar Enterprise")) {
                    var17 = 0;
                }
        }
        double var14 = switch (var17) {
            case 0 -> 6.5;
            case 1 -> 4.5;
            case 2 -> 1.5;
            default -> 3.0;
        };
        if (y < var14 && queueCount >= 16) {
            list.add(
                new AuditorViolation(
                    ViolationSeverity.VIOLATION_SEVERITY2,
                    "POLAR-CLICK-C",
                    "Zero-Variance Click Pacing (Constant CPS)",
                    0.92F,
                    String.format("Standard deviation of click intervals collapsed (σ: %.2fms < Min: %.2fms)", (Double)y, var14),
                    y,
                    var14,
                    "Add human motor variance to click intervals"
                )
            );
        }

        if (y > 0.001 && queueCount >= 20) {
            double var30 = 0.0;
            double var18 = 0.0;

            for (long var21 : this.queue) {
                double var23 = (var21 - var28) / y;
                var30 += var23 * var23 * var23;
                var18 += var23 * var23 * var23 * var23;
            }

            double var31 = var30 / queueCount;
            double y2 = var18 / queueCount;
            double var24 = y2 - 3.0;
            this.id_2070 = var31;
            this.id_5202 = var24;
            if (y2 < 1.65) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY2,
                        "POLAR-CLICK-A",
                        "Artificial Clamped Distribution (Uniform RNG Kurtosis)",
                        0.88F,
                        String.format("Click interval distribution is artificially flat (Kurtosis: %.2f < Min: 1.65)", new Object[]{y2}),
                        y2,
                        1.65,
                        "Switch from uniform random(min, max) to right-skewed Log-Normal or Weibull distribution."
                    )
                );
            }

            if (Math.abs(var31) < 0.12 && text.equals("Polar Enterprise")) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY2,
                        "POLAR-CLICK-B",
                        "Symmetric Randomizer Signature (Skewness Flaw)",
                        0.75F,
                        String.format("Distribution lacks biological positive right-skew (Skewness: %.3f near 0)", var31),
                        Math.abs(var31),
                        0.12,
                        "Model neuromuscular fatigue with positive skewness (Ex-Gaussian / Log-Normal)."
                    )
                );
            }
        }
    }
}
