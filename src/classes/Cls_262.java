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

    private static int id_5209(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_5210(int var0) {
        return Integer.reverse(var0);
    }

    public void id_5211() {
        this.Cls_365.clear();
        this.id_0402 = 0L;
        this.id_5202 = 0.0;
        this.id_2070 = 0.0;
        this.id_5203 = 0.0;
        this.id_5204 = 0.0;
    }

    public List id_5214(String var1) {
        if (id_2046()) {
            throw null;
        }

        ArrayList var2 = new ArrayList();
        long var3 = id_5215();
        if (this.id_0402 > 0L) {
            long var5 = var3 - this.id_0402;
            this.id_0402 = var3;
            if (var5 < (30L) && var5 > 0L) {
                var2.add(
                    new Cls_640(
                        id_1775.Cls_501,
                        "POLAR-CLICK-D",
                        "Impossible Micro-Interval / Double-Click",
                        0.96F,
                        id_5216("Click interval %dms is below physical switch debounce threshold", new Object[]{var5}),
                        var5,
                        30.0,
                        id_2760(
                            "㐑ᛄꫀꔐ끣鬿梭庮犞\uda70\ued3b\ue3d9\uf0cfid_5218Ž閧矦讟葜人㩌䧌뾛퍟뢸쳼㌰\u19ccⴆꏷ끞鴑꘧慅痱",
                            -1128692743,
                            -2055653554,
                            id_5210(-863411302) ^ -1982409416
                        )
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

    private static int id_1016(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_5219(String var0, Object[] var1) {
        return String.format(var0, var1);
    }

    private static boolean id_2046() {
        return Cls_834.id_0025();
    }

    private static String[] p44s4mnl90gz(String var0) {
        return var0.split("\u0001\u000e", -1);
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
                if (id_5220(var16, "Polar Enterprise")) {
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
                    id_5221(
                        "類덋ꆥ⛔\u1a8cウ쐧쮨뤚홬㽦䡏㲷轟葦败瘭ኽ\u001cࠫ\uf331\ue1d1\ue6b5\uda13煍搪毨馴떱齠ꠋ᳚\u2fe0⎟쵙똿틡䃣䞦㭩凊",
                        1589661283,
                        id_1016(-692845715, 26),
                        id_5222(287856533, 6)
                    ),
                    0.92F,
                    String.format("Standard deviation of click intervals collapsed (σ: %.2fms < Min: %.2fms)", id_5223(var12), var14),
                    var12,
                    var14,
                    id_5221(
                        "殎坒疞\ue1b4\ue605\udc92\uf056⎓ⷎ᧥늤鹜ꢊ号㿞䥁㩉캗쓨쮭\uf72cᙉĘid_5224粐逑葦浓妽犤帥\ue942\udb14\ueff6╃⨊\u1779㐒ꂩꜴ鶑䇉䘊㳳倆쑏췭맄ኬ︵ࢃid_5225迓蕷訄圢瓕惍杴\ude54\uf10f\ue2ddⳏᠢ㑶鿧ꦤ骔긷䥾㬟侖씥쨧뜰풭",
                        -1190891475,
                        id_5209(-1076288901, 20),
                        1242948932
                    )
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
                        id_5226("Artificial Clamped Distribution (U", "niform RNG Kurtosis)"),
                        0.88F,
                        id_5219("Click interval distribution is artificially flat (Kurtosis: %.2f < Min: 1.65)", new Object[]{var22}),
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

    private static long id_5215() {
        return System.currentTimeMillis();
    }

    private static boolean id_5220(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static int id_5222(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_3801(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }

    private static String id_5230(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }

    private static String id_5231(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }

    private static String id_3535(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }

    private static String Cls_106(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }

    private static String id_5232(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }

    private static String Cls_229(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }

    private static String id_5221(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -262301626) + id_5205 ^ Integer.reverse(var2 + var5 * 1299931677), 4) - id_5206);
        }

        return new String(var4);
    }

    private static String id_5226(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_5233(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }

    private static String id_2760(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }

    private static String id_5216(String var0, Object[] var1) {
        return String.format(var0, var1);
    }

    private static Double id_5223(double var0) {
        return var0;
    }

    private static String id_5234(String var0, int var1, int var2, int var3) {
        return id_5221(var0, var1, var2, var3);
    }
}
