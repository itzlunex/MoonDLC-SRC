package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

public class Cls_655 {
    private final Deque<Float> id_4050 = new ArrayDeque<>();
    private final Deque id_8296 = new ArrayDeque();
    public float id_2068 = 0.0F;
    public float id_1448 = 0.0F;
    public float id_1400 = 0.0F;
    private static final int Cls_651 = -360956533;
    private static final int id_2941 = -1075476423;

    private static Float id_9935(float var0) {
        return var0;
    }

    private static String id_2783(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    private static String id_9937(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    public List id_0009(MinecraftClient var1, float var2, float var3, String var4) {
        ArrayList var5 = new ArrayList();
        float var6 = Math.abs(var2);
        float var7 = Math.abs(var3);
        if (var6 < 0.05F && var7 < 0.05F) {
            return var5;
        }

        if (var6 >= 0.05F) {
            this.id_4050.add(id_9939(var6));
            if (this.id_4050.size() > 30) {
                this.id_4050.removeFirst();
            }
        }

        if (var7 >= 0.05F) {
            this.id_8296.add(id_9935(var7));
            if (this.id_8296.size() > 30) {
                this.id_8296.removeFirst();
            }
        }

        double var8 = (Double)var1.options.getMouseSensitivity().getValue();
        if (var8 <= 0.0) {
            return var5;
        }

        float var10 = (float)var8 * 0.6F + 0.2F;
        float var11 = var10 * var10 * var10 * Float.intBitsToFloat(id_7623(858993791, 23)) * 0.15F;
        this.id_1400 = var11;
        float var12 = var6 % var11;
        float var13 = var7 % var11;
        float var14 = Math.min(var12, var11 - var12) / var11;
        float var15 = Math.min(var13, var11 - var13) / var11;
        float var16 = id_5775(
            var6 >= 0.05F ? var14 : 0.0F, var7 >= 0.05F ? var15 : 0.0F
        );
        this.id_2068 = var16;
        String var19 = var4;
        byte var20 = -1;
        switch (var19.hashCode()) {
            case -1808119063:
                if (var19.equals("Strict")) {
                    var20 = 1;
                }
                break;
            case 1727163223:
                if (var19.equals("Lenient")) {
                    var20 = 2;
                }
                break;
            case 1838807491:
                if (id_9940(var19, "Polar Enterprise")) {
                    var20 = 0;
                }
        }
        double var17 = switch (var20) {
            case 0 -> 0.06;
            case 1 -> 0.1;
            case 2 -> 0.25;
            default -> 0.15;
        };
        if (var16 > var17 && (var6 > Float.intBitsToFloat(id_0016(-1871320991) ^ -1197171398) || var7 > 0.35F)) {
            float var26 = MathHelper.clamp(
                (float)(var16 / (var17 * 2.0)),
                0.6F,
                0.99F
            );
            var5.add(
                new Cls_640(
                    id_1775.Cls_512,
                    "POLAR-AIM-D",
                    "Non-GCD Quantization Residual",
                    var26,
                    String.format(
                        "Angle deltas violate mouse"
                            .concat(
                                id_9231(
                                    "룩駡\ud968褘࢛䧆⥘椊肬쇈ꅪ\ue1fc惗ᆧ光ㄥ\uf0b7綪봹鴫ᲇ巕ൟ䴩곞\uedb9蔇",
                                    id_0651(-641154807) ^ -390578502,
                                    -697035006,
                                    -1133420503
                                )
                            )
                            .concat(".1f%% > Max: %.1f%%, GCD: %.6f)"),
                        id_9942(var16 * 100.0F),
                        var17 * 100.0,
                        var11
                    ),
                    var16,
                    var17,
                    id_9943(
                        "Quantize rotation deltas to exa"
                            .concat(
                                id_9936(
                                    "\udb87ᰮ䱡್池\uec16걼쓥莧搠⑄哄ᎂ鐞\uf438듲목\ufb0f孍᮫䪍쯪譢\uebe3ꫫ䌡͙揘⊀ꌒ팆鏐\uf2a3㌟㼂",
                                    id_0046(-1992630960, 26),
                                    -1477760892,
                                    -1133420503
                                )
                            ),
                        "ixer / MouseSensitivityQuantizer."
                    )
                )
            );
        }

        if (this.id_4050.size() >= 15) {
            int var27 = 0;

            for (float var21 : this.id_4050) {
                float var22 = var21 % var11;
                float var23 = Math.min(var22, var11 - var22) / var11;
                if (var23 > 0.12F) {
                    var27++;
                }
            }

            double var30 = (double)var27 / this.id_4050.size();
            if (var30 > 0.1
                && var30 < 0.45
                && id_9945(var4, "Polar Enterprise")) {
                var5.add(
                    new Cls_640(
                        id_1775.Cls_512,
                        id_9936("糔玴㒍呻ᐷ鏳\ue4deꑑ쐾ρ", id_9946(288030992) ^ 198853317, -1552123812, -1133420503)
                            .concat("D-BREAK"),
                        "Synthetic GCD Break Noise Pattern",
                        0.84F,
                        String.format(
                            "Detected periodic GCD disruption noise (Break ratio: %.1f%%)",
                            var30 * 100.0
                        ),
                        var30,
                        0.1,
                        "Disable synthetic GCD-break noise injection; Polar flags artificial grid deviations."
                    )
                );
            }
        }

        if (this.id_4050.size() >= 12) {
            float var28 = this.id_9947(this.id_4050);
            this.id_1448 = var28;
            if (var28 > 1.0E-4F && Math.abs(var28 - var11) > var11 * 0.35F) {
                var5.add(
                    new Cls_640(
                        id_1775.Cls_512,
                        id_9936("럖\uf777音횝✱朷ߠ", 901924663, 1743818429, id_9948(932064261, 3)).concat("IM-D-DERIV"),
                        "Derived Sensitivity Mismatch",
                        0.76F,
                        id_5208(
                            "Empirical GCD (%.6f) does no"
                                .concat(
                                    id_9936("\ue52c蔆װ䒓㔝畗闃퓰鴤\udd79巧id_9949㷬ⵍ\uede4貨촅ꈣ", -1632509561, -271117501, id_8892(-490712200, 23))
                                )
                                .concat("tings GCD (%.6f)"),
                            new Object[]{var28, var11}
                        ),
                        var28,
                        var11,
                        "Synchronize rotation step math with Minecraft client mouse sensitivity settings."
                    )
                );
            }
        }

        return var5;
    }

    public void id_5371() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_4050.clear();
        this.id_8296.clear();
        this.id_2068 = 0.0F;
        this.id_1448 = 0.0F;
        this.id_1400 = 0.0F;
    }

    private static String id_9950(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    private static String[] id_6862(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_0651(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_8892(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_9948(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_7623(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static float id_5775(float var0, float var1) {
        return Math.max(var0, var1);
    }

    private float id_9947(Deque var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ArrayList var2 = new ArrayList(var1);
        if (var2.isEmpty()) {
            return 0.0F;
        }

        float var3 = (Float)var2.get(0);

        for (int var4 = 1; var4 < var2.size(); var4++) {
            var3 = this.id_7951(var3, (Float)var2.get(var4));
            if (var3 < 1.0E-4F) {
                break;
            }
        }

        return var3;
    }

    private static boolean id_9940(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static Float id_9939(float var0) {
        return var0;
    }

    private static String id_9952(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    private static String Cls_093(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    private static String id_9231(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    private float id_7951(float var1, float var2) {
        if (var1 < var2) {
            float var3 = var1;
            var1 = var2;
            var2 = var3;
        }

        int var7 = 0;

        while (Math.abs(var2) > 1.0E-4F && var7++ < (10)) {
            float var4 = var1 % var2;
            var1 = var2;
            var2 = var4;
        }

        return var1;
    }

    private static String id_9936(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -2033607276) + Cls_651 ^ Integer.reverse(var2 + var5 * 1148718593), 27) - id_2941);
        }

        return new String(var4);
    }

    private static String[] rcmnpo0d2gn8qf(String var0) {
        return var0.split("\u0006\u0019", -1);
    }

    private static int id_0016(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_9943(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String Cls_688(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    private static boolean id_9945(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String id_5208(String var0, Object[] var1) {
        return String.format(var0, var1);
    }

    private static String id_9953(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    private static int id_9946(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_9954(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    private static int id_0046(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_5785(String var0, int var1, int var2, int var3) {
        return id_9936(var0, var1, var2, var3);
    }

    private static Float id_9942(float var0) {
        return var0;
    }
}
