package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;

public class Cls_174 {
    private final Deque id_3297 = new ArrayDeque();
    private final Deque id_3298 = new ArrayDeque();
    private final Deque id_3299 = new ArrayDeque();
    private final Deque<Float> id_3300 = new ArrayDeque<>();
    private float id_3301 = 0.0F;
    public float Cls_340 = 0.0F;
    public float id_3302 = 0.0F;
    public float id_3303 = 1.0F;
    public float id_3202 = 0.0F;
    private static final int id_3304 = -2144758323;
    private static final int id_3305 = 942124177;

    private static String id_3307(String var0, String var1) {
        return var0.concat(var1);
    }

    private static int id_3308(int var0) {
        return Integer.reverse(var0);
    }

    private static String Cls_406(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_3311(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static String id_1441(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3313(String var0, String var1) {
        return var0.concat(var1);
    }

    public void id_3314(float var1) {
        this.id_3298.add(Math.abs(var1));
        if (this.id_3298.size() > 15) {
            this.id_3298.removeFirst();
        }
    }

    public List id_3315(ClientPlayerEntity var1, LivingEntity var2, float var3, float var4, float var5, float var6, String var7) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ArrayList var8 = new ArrayList();
        float var9 = Math.abs(var5);
        this.id_3297.add(var9);
        if (this.id_3297.size() > 30) {
            this.id_3297.removeFirst();
        }

        if (this.id_3301 != 0.0F && var9 > 0.05F) {
            boolean var10 = var5 * this.id_3301 < 0.0F;
            this.id_3300.add(var10 ? 1.0F : 0.0F);
            if (this.id_3300.size() > 20) {
                this.id_3300.removeFirst();
            }
        }

        if (this.id_3300.size() >= (16)) {
            float var22 = 0.0F;

            for (float var12 : this.id_3300) {
                var22 += var12;
            }

            float var26 = var22 / this.id_3300.size();
            this.id_3302 = var26;
            if (var26 > 0.72F && var9 > 0.35F) {
                var8.add(
                    new Cls_640(
                        id_1775.id_3316,
                        "POLAR-ML-A-JITTER",
                        "High-Frequency Alternating Jitter (Spectral Noise Flaw)",
                        Float.intBitsToFloat(id_0731(-42949672, 30)),
                        String.format(
                            id_3307(
                                id_1441(
                                    "薦薝薝薒薇薆薁薒薟藓藁藃薻薉藓薀薚薔薝藓薜薀薐薚薟薟薒薇薚薜薝藓藛薠",
                                    id_3308(1084076769) ^ 1835465951,
                                    593517849,
                                    903367823
                                ),
                                "ign-flip rate: %.1f%% > Max: 72.0%%)"
                            ),
                            var26 * 100.0F
                        ),
                        var26,
                        0.72,
                        "Use low-frequency (8-12Hz) smooth tremor instead of alternating 1-tick direction flips."
                    )
                );
            }
        }

        if (this.id_3297.size() >= (20)) {
            float var23 = id_3317(this, this.id_3297, id_3318(2061603681) ^ -2033612970);
            this.Cls_340 = var23;
            if (var23 > 2.82F && var7.equals("Polar Enterprise")) {
                var8.add(
                    new Cls_640(
                        id_1775.id_3316,
                        "POLAR-ML-A-ENTROPY",
                        id_3319(
                            id_3320(
                                "Synthetic High Entropy (",
                                id_3312("ꉀꉻꉼꉳꉺꉧꉸꈵꉛꉺꉼꉦꉰ", 2002993725, id_3321(-1119354505, 4), 903367823)
                            ),
                            id_3322(
                                "\uefbe\uefcd\ueff7\ueff9\ueff0\uefff\uefea\uefeb\uefec\ueffb\uefb7",
                                id_3323(-1338670424, 29),
                                1735513623,
                                903367823
                            )
                        ),
                        0.8F,
                        String.format("Crosshair noise distribution matches uniform RNG (Shannon Entropy: %.2f > Max: 2.82)", var23),
                        var23,
                        2.82,
                        id_3313(
                            id_3312(
                                    "Ⳇ⳱ⳤ\u2cf8\u2cf5\u2cf7⳱Ⲵⳡ⳺⳽Ⳳ⳻⳦⳹Ⲵⳙ\u2cf5Ⳡ⳼Ⲻ⳦\u2cf5⳺⳰⳻⳹Ⲽⲽ",
                                    1228125789,
                                    -404092039,
                                    id_3324(1692344452) ^ 350009257
                                )
                                .concat(" jitter with 1/f Pink Nois"),
                            "e or BiomechanicalAimModel."
                        )
                    )
                );
            }
        }

        if (var2 != null && var2.isAlive()) {
            float var24 = id_3325(id_0406.id_3326(var2.getBoundingBox().getCenter()));
            float var27 = id_0406.id_3326(var2.getBoundingBox().getCenter()).id_0029();
            float var29 = (float)Math.hypot(id_0406.id_1475(var3, var24), var4 - var27);
            this.id_3299.add(var29);
            if (this.id_3299.size() > 20) {
                this.id_3299.removeFirst();
            }

            if (this.id_3299.size() >= 15) {
                float var13 = this.id_2584(this.id_3299);
                this.id_3303 = var13;
                boolean var14 = var1.getVelocity().lengthSquared() > 0.005
                    || var2.getVelocity().lengthSquared() > 0.005;

                double var15;
                if (id_3312(
                    "ꘗ꘨ꘫ꘦\ua635ꙧꘂ꘩\ua633꘢\ua635\ua637\ua635\ua62e\ua634꘢",
                    -971623867,
                    2008457060,
                    id_2762(495656247) ^ -647979721
                ).equals(var7)) {
                    var15 = 0.04;
                } else if ("Strict".equals(var7)) {
                    var15 = 0.025;
                } else {
                    var15 = 0.012;
                }
                if (var14 && var13 < var15) {
                    var8.add(
                        new Cls_640(
                            id_1775.id_3316,
                            "POLAR-ML-B-LOCK",
                            "Static Crosshair Lock (Target-Relative Offset Invariance)",
                            0.9F,
                            String.format("Crosshair rigidly pinned to entity center during movement (Var: %.4f < Min: %.4f)", var13, var15),
                            var13,
                            var15,
                            "Enable orbit drift, deliberate multipoint targeting, or dynamic aim points across the hitbox."
                        )
                    );
                }
            }
        }

        if (this.id_3297.size() >= 15 && this.id_3298.size() >= (id_3327(1028286711) ^ -283749702)) {
            float var25 = this.id_2584(this.id_3297);
            float var28 = id_3328(this, this.id_3298);
            if (var25 > 1.5F && var28 < 0.25F) {
                float var30 = (1.0F - var28 / var25) * 100.0F;
                this.id_3202 = var30;
                var8.add(
                    new Cls_640(
                        id_1775.id_3316,
                        "POLAR-ML-C-RNN",
                        Cls_406("Recurrent Seque", "nce Feature Co").concat("llapse [m3-rnn]"),
                        0.94F,
                        String.format("Crosshair noise collapsed by %.1f%% on attack ticks (Tracking Var: %.2f vs Attack Var: %.2f)", var30, var25, var28),
                        var30,
                        85.0,
                        "Ensure rotational noise & smoothing continue seamlessly through attack ticks without suppression."
                    )
                );
            }
        }

        this.id_3301 = var5;
        return var8;
    }

    private static String id_3331(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3332(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private float id_2855(Deque<Float> var1, int var2) {
        if (var1.isEmpty()) {
            return 0.0F;
        }

        float var3 = 3.4028235E38F;
        float var4 = -3.4028235E38F;

        for (float var6 : var1) {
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

        int[] var13 = new int[var2];

        for (float var7 : var1) {
            int var8 = (int)((var7 - var3) / (var4 - var3) * (var2 - 1));
            var8 = MathHelper.clamp(var8, 0, var2 - 1);
            var13[var8]++;
        }

        int var15 = var1.size();
        float var16 = 0.0F;

        for (int var11 : var13) {
            if (var11 > 0) {
                float var12 = (float)var11 / var15;
                var16 = (float)(var16 - var12 * (Math.log(var12) / Math.log(2.0)));
            }
        }

        return var16;
    }

    private static int id_3321(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public void id_3333() {
        this.id_3297.clear();
        this.id_3298.clear();
        this.id_3299.clear();
        this.id_3300.clear();
        this.id_3301 = 0.0F;
        this.Cls_340 = 0.0F;
        this.id_3302 = 0.0F;
        this.id_3303 = 1.0F;
        this.id_3202 = 0.0F;
    }

    private static String id_3336(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3322(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static int id_3324(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_3337(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3338(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3339(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3320(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_3340(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static int id_3327(int var0) {
        return Integer.reverse(var0);
    }

    private static float id_3328(Cls_174 var0, Deque var1) {
        return var0.id_2584(var1);
    }

    private float id_2584(Deque<Float> var1) {
        if (var1.isEmpty()) {
            return 0.0F;
        }

        float var2 = 0.0F;

        for (float var4 : var1) {
            var2 += var4;
        }

        float var8 = var2 / var1.size();
        float var9 = 0.0F;

        for (float var6 : var1) {
            float var7 = var6 - var8;
            var9 += var7 * var7;
        }

        return var9 / var1.size();
    }

    private static int id_3323(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_2762(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_3318(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_3319(String var0, String var1) {
        return var0.concat(var1);
    }

    private static float id_3325(Cls_772 var0) {
        return var0.id_0036();
    }

    private static String[] id_3335(String var0) {
        return var0.split("\u0004\u0017", -1);
    }

    private static String id_3341(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static int id_0731(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static float id_3317(Cls_174 var0, Deque var1, int var2) {
        return var0.id_2855(var1, var2);
    }

    private static String id_3312(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1370374240) + var5 ^ id_3304, 13) ^ var2 + id_3305);
        }

        return new String(var4);
    }

    private static String id_3342(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }

    private static String id_3343(String var0, int var1, int var2, int var3) {
        return id_3312(var0, var1, var2, var3);
    }
}
