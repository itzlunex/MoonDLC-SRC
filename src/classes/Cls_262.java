package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Cls_262 {
    private final Deque<Long> Cls_365 = new ArrayDeque<>();
    private long id_0402 = 0L;
    public double id_5202 = 0.0;
    public double id_2070 = 0.0;
    public double id_5203 = 0.0;
    public double id_5204 = 0.0;
    private static final int id_5205 = 703858063;
    private static final int id_5206 = 68913623;

    public void id_5211() {
        this.Cls_365.clear();
        this.id_0402 = 0L;
        this.id_5202 = 0.0;
        this.id_2070 = 0.0;
        this.id_5203 = 0.0;
        this.id_5204 = 0.0;
    }

    public List id_5214(String var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        ArrayList var2 = new ArrayList();
        long var3 = System.currentTimeMillis();
        if (this.id_0402 > 0L) {
            long var5 = var3 - this.id_0402;
            this.id_0402 = var3;
            if (var5 < 30L && var5 > 0L) {
                var2.add(
                    new Cls_640(
                        id_1775.Cls_501,
                        "POLAR-CLICK-D",
                        "Impossible Micro-Interval / Double-Click",
                        0.96F,
                        String.format("Click interval %dms is below physical switch debounce threshold", new Object[]{var5}),
                        var5,
                        30.0,
                        "Enforce minimum delay between clicks"
                    )
                );
            }

            this.Cls_365.add(var5);
            if (this.Cls_365.size() > 35) {
                this.Cls_365.removeFirst();
            }

            if (this.Cls_365.size() >= 14) {
                this.SeeInvisiblesModule(var1, var2);
            }
        } else {
            this.id_0402 = var3;
        }

        return var2;
    }

    private void SeeInvisiblesModule(String var1, List var2) {
        int var3 = this.Cls_365.size();
        double var4 = 0.0;

        for (long var7 : this.Cls_365) {
            var4 += var7;
        }

        double var28 = var4 / var3;
        this.id_5204 = var28;
        double var8 = 0.0;

        for (long var11 : this.Cls_365) {
            double var13 = var11 - var28;
            var8 += var13 * var13;
        }

        double var29 = var8 / var3;
        double var12 = Math.sqrt(var29);
        this.id_5203 = var12;
        String var16 = var1;
        byte var17 = -1;
        switch (var16.hashCode()) {
            case -1808119063:
                if (var16.equals("Strict")) {
                    var17 = 1;
                }
                break;
            case 1727163223:
                if (var16.equals("Lenient")) {
                    var17 = 2;
                }
                break;
            case 1838807491:
                if (var16.equals("Polar Enterprise")) {
                    var17 = 0;
                }
        }
        double var14 = switch (var17) {
            case 0 -> 6.5;
            case 1 -> 4.5;
            case 2 -> 1.5;
            default -> 3.0;
        };
        if (var12 < var14 && var3 >= 16) {
            var2.add(
                new Cls_640(
                    id_1775.Cls_501,
                    "POLAR-CLICK-C",
                    "Zero-Variance Click Pacing (Constant CPS)",
                    0.92F,
                    String.format("Standard deviation of click intervals collapsed (σ: %.2fms < Min: %.2fms)", (Double)var12, var14),
                    var12,
                    var14,
                    "Add human motor variance to click intervals"
                )
            );
        }

        if (var12 > 0.001 && var3 >= 20) {
            double var30 = 0.0;
            double var18 = 0.0;

            for (long var21 : this.Cls_365) {
                double var23 = (var21 - var28) / var12;
                var30 += var23 * var23 * var23;
                var18 += var23 * var23 * var23 * var23;
            }

            double var31 = var30 / var3;
            double var22 = var18 / var3;
            double var24 = var22 - 3.0;
            this.id_2070 = var31;
            this.id_5202 = var24;
            if (var22 < 1.65) {
                var2.add(
                    new Cls_640(
                        id_1775.Cls_501,
                        "POLAR-CLICK-A",
                        "Artificial Clamped Distribution (Uniform RNG Kurtosis)",
                        0.88F,
                        String.format("Click interval distribution is artificially flat (Kurtosis: %.2f < Min: 1.65)", new Object[]{var22}),
                        var22,
                        1.65,
                        "Switch from uniform random(min, max) to right-skewed Log-Normal or Weibull distribution."
                    )
                );
            }

            if (Math.abs(var31) < 0.12 && var1.equals("Polar Enterprise")) {
                var2.add(
                    new Cls_640(
                        id_1775.Cls_501,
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
