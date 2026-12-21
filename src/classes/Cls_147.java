package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_147 {
    private final int id_2846;
    private final float id_2847;
    private final float id_2848;
    private final int id_2849;
    private final int id_2850;
    private final float id_2851;
    private final float id_2852;
    private final float id_2853;
    private final float id_2628;
    private final double id_2854;
    private final float Cls_327;
    private final float id_2855;
    private final float id_2433;
    private final float id_1408;
    private final float id_2856;
    private final double id_2857;
    private final float id_2858;
    private final float Cls_777;
    private final float id_2859;
    private final float id_2860;
    private static final int n52xg93yxy9y1 = 895701264;
    private static final int e18tfzaj = -1851663817;

    public static Cls_147 defaultConfig() {
        return new Cls_147(
            3, 0.85F, 1.15F, 4, 12, 0.05F, 0.25F, 0.15F,
            5.0F, 0.35, 0.6F, 0.4F, 0.2F, 0.25F, 0.12F,
            0.1, 0.3F, 1.5F, 6.0F, 0.2F
        );
    }

    private Cls_147(
        int noiseSources,
        float minimumGain,
        float maximumGain,
        int minimumGainDuration,
        int maximumGainDuration,
        float gainAdjustmentPerTick,
        float precisionGainCompression,
        float maximumPrecisionGainDeviation,
        float subMovementThreshold,
        double subMovementProbability,
        float ballisticMinimum,
        float ballisticRange,
        float correctionMinimum,
        float correctionRange,
        float subMovementProgressPerTick,
        double additionalNoiseRefreshChance,
        float wristUpdateChance,
        float wristAngleChange,
        float wristLimit,
        float wristPitchCoupling
    ) {
        this.id_2846 = noiseSources;
        this.id_2847 = minimumGain;
        this.id_2848 = maximumGain;
        this.id_2849 = minimumGainDuration;
        this.id_2850 = maximumGainDuration;
        this.id_2851 = gainAdjustmentPerTick;
        this.id_2852 = precisionGainCompression;
        this.id_2853 = maximumPrecisionGainDeviation;
        this.id_2628 = subMovementThreshold;
        this.id_2854 = subMovementProbability;
        this.Cls_327 = ballisticMinimum;
        this.id_2855 = ballisticRange;
        this.id_2433 = correctionMinimum;
        this.id_1408 = correctionRange;
        this.id_2856 = subMovementProgressPerTick;
        this.id_2857 = additionalNoiseRefreshChance;
        this.id_2858 = wristUpdateChance;
        this.Cls_777 = wristAngleChange;
        this.id_2859 = wristLimit;
        this.id_2860 = wristPitchCoupling;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = Cls_524.id_2861(986986148);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 20);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 24);
        int var3 = var2 ^ 1018746034;
        if ((var3 ^ var2) != 1018746034) {
            int var10000 = (Integer.rotateRight(107799062 ^ var2, 3) - -879951899) * 107799063;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_147 that)) return false;
        return java.util.Objects.equals(this.id_2846, that.id_2846) && java.util.Objects.equals(this.id_2847, that.id_2847) && java.util.Objects.equals(this.id_2848, that.id_2848) && java.util.Objects.equals(this.id_2849, that.id_2849) && java.util.Objects.equals(this.id_2850, that.id_2850) && java.util.Objects.equals(this.id_2851, that.id_2851) && java.util.Objects.equals(this.id_2852, that.id_2852) && java.util.Objects.equals(this.id_2853, that.id_2853) && java.util.Objects.equals(this.id_2628, that.id_2628) && java.util.Objects.equals(this.id_2854, that.id_2854) && java.util.Objects.equals(this.Cls_327, that.Cls_327) && java.util.Objects.equals(this.id_2855, that.id_2855) && java.util.Objects.equals(this.id_2433, that.id_2433) && java.util.Objects.equals(this.id_1408, that.id_1408) && java.util.Objects.equals(this.id_2856, that.id_2856) && java.util.Objects.equals(this.id_2857, that.id_2857) && java.util.Objects.equals(this.id_2858, that.id_2858) && java.util.Objects.equals(this.Cls_777, that.Cls_777) && java.util.Objects.equals(this.id_2859, that.id_2859) && java.util.Objects.equals(this.id_2860, that.id_2860);
    }

    @Override
    public final String toString() {
        int var1 = -1538377511;
        var1 = Integer.rotateLeft(var1 * 1511424095, 22) ^ 505652572;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 2129856798;
        if ((var2 ^ var1) != 2129856798) {
            int var10000 = (-625135161 ^ var1) - 1392539049;
        }

        return "Cls_147[" + "id_2846=" + this.id_2846 + ", " + "id_2847=" + this.id_2847 + ", " + "id_2848=" + this.id_2848 + ", " + "id_2849=" + this.id_2849 + ", " + "id_2850=" + this.id_2850 + ", " + "id_2851=" + this.id_2851 + ", " + "id_2852=" + this.id_2852 + ", " + "id_2853=" + this.id_2853 + ", " + "id_2628=" + this.id_2628 + ", " + "id_2854=" + this.id_2854 + ", " + "Cls_327=" + this.Cls_327 + ", " + "id_2855=" + this.id_2855 + ", " + "id_2433=" + this.id_2433 + ", " + "id_1408=" + this.id_1408 + ", " + "id_2856=" + this.id_2856 + ", " + "id_2857=" + this.id_2857 + ", " + "id_2858=" + this.id_2858 + ", " + "Cls_777=" + this.Cls_777 + ", " + "id_2859=" + this.id_2859 + ", " + "id_2860=" + this.id_2860 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 643404542;
        var1 = Integer.rotateLeft(var1 * 2047376113, 13) ^ -1175298206;
        int var2 = var1 ^ -1024809976;
        if ((var2 ^ var1) != -1024809976) {
            int var10000 = (-458017034 ^ var1) - 169980452;
        }

        return java.util.Objects.hash(this.id_2846, this.id_2847, this.id_2848, this.id_2849, this.id_2850, this.id_2851, this.id_2852, this.id_2853, this.id_2628, this.id_2854, this.Cls_327, this.id_2855, this.id_2433, this.id_1408, this.id_2856, this.id_2857, this.id_2858, this.Cls_777, this.id_2859, this.id_2860);
    }

    public float subMovementThreshold() {
        int var1 = -1997756533;
        var1 = Integer.rotateLeft(var1 * 289297497, 26) ^ -579967306;
        int var2 = var1 ^ -353186857;
        if ((var2 ^ var1) != -353186857) {
            int var10000 = (1646160988 ^ var1) + -913836864;
        }

        return this.id_2628;
    }

    public int maximumGainDuration() {
        int var1 = Cls_524.id_2861(-1655382408);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -1229542041;
        if ((var2 ^ var1) != -1229542041) {
            int var10000 = (Integer.rotateRight(736260895 ^ var1, 8) - 1422495740) * 736260895;
        }

        return this.id_2850;
    }

    public int minimumGainDuration() {
        int var1 = 1981383723;
        var1 = Integer.rotateLeft(var1 * 1571016479, 4) ^ 1800399763;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ -609832122;
        if ((var2 ^ var1) != -609832122) {
            int var10000 = (-1379977363 ^ var1) + -284916659;
        }

        return this.id_2849;
    }

    public float precisionGainCompression() {
        int var1 = -2104152151;
        var1 = Integer.rotateLeft(var1 * -1026170351, 24) ^ -1802910847;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1484631614;
        if ((var2 ^ var1) != 1484631614) {
            int var10000 = (-622296681 ^ var1) - 1222349476;
        }

        return this.id_2852;
    }

    public float subMovementProgressPerTick() {
        return this.id_2856;
    }

    public float gainAdjustmentPerTick() {
        return this.id_2851;
    }

    public double subMovementProbability() {
        int var1 = Cls_524.id_2861(1604006912);
        int var2 = var1 ^ -53206025;
        if ((var2 ^ var1) != -53206025) {
            int var10000 = (Integer.rotateRight(-1555097609 ^ var1, 7) - -890141148) * -1555097609;
        }

        return this.id_2854;
    }

    public double additionalNoiseRefreshChance() {
        int var1 = -1749853979;
        var1 = Integer.rotateLeft(var1 * -2073691015, 9) ^ 1611336404;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -705287554;
        if ((var2 ^ var1) != -705287554) {
            int var10000 = (1111847579 ^ var1) - -631197895;
        }

        return this.id_2857;
    }

    public float maximumPrecisionGainDeviation() {
        int var1 = Cls_524.id_2861(-1340736773);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ -146850238;
        if ((var2 ^ var1) != -146850238) {
            int var10000 = (Integer.rotateLeft(1193985209 ^ var1, 11) + -1567919710) * 1193985209;
            var10000 = (int)(-8820182754368623793L ^ var1 ^ 2916224907181860577L);
        }

        return this.id_2853;
    }

    public float wristLimit() {
        int var1 = Cls_524.id_2861(-117443688);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ 1211307038;
        if ((var2 ^ var1) != 1211307038) {
            int var10000 = Integer.rotateRight(-1328748666 ^ var1, 9) - 1831708789;
        }

        return this.id_2859;
    }

    private static String[] u7h3lkau2o(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite p1r2mo6ho9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ n52xg93yxy9y1 ^ var1.hashCode() ^ var5 + e18tfzaj ^ var8 * 348172731 ^ n52xg93yxy9y1, 24) ^ e18tfzaj
                );
            }

            String[] var9 = u7h3lkau2o(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public float maximumGain() {
        int var1 = -33308678;
        var1 = Integer.rotateLeft(var1 * -418801749, 16) ^ 208823866;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 1850052463;
        if ((var2 ^ var1) != 1850052463) {
            int var10000 = (-1874448235 ^ var1) + 876688815;
        }

        return this.id_2848;
    }

    public float ballisticMinimum() {
        int var1 = 474028831;
        var1 = Integer.rotateLeft(var1 * 521259465, 24) ^ -1770475563;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ 895898344;
        if ((var2 ^ var1) != 895898344) {
            int var10000 = (690440695 ^ var1) + 1713707554;
        }

        return this.Cls_327;
    }

    public float ballisticRange() {
        int var1 = -1866796966;
        var1 = Integer.rotateLeft(var1 * 1563295197, 23) ^ -689432209;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -260684046;
        if ((var2 ^ var1) != -260684046) {
            int var10000 = (1624028840 ^ var1) - -1403224307;
        }

        return this.id_2855;
    }

    public float correctionMinimum() {
        int var1 = -863825199;
        var1 = Integer.rotateLeft(var1 * -632398023, 4) ^ 595427057;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 10005490;
        if ((var2 ^ var1) != 10005490) {
            int var10000 = (-870598365 ^ var1) + -1086793241;
        }

        return this.id_2433;
    }

    public int noiseSources() {
        int var1 = -586656326;
        var1 = Integer.rotateLeft(var1 * 1400765045, 19) ^ -1404267431;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ 1119652391;
        if ((var2 ^ var1) != 1119652391) {
            int var10000 = (-1615536227 ^ var1) + 537557551;
        }

        return this.id_2846;
    }

    public float minimumGain() {
        int var1 = 417469721;
        var1 = Integer.rotateLeft(var1 * -1399397159, 25) ^ -1977555662;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 1325942142;
        if ((var2 ^ var1) != 1325942142) {
            int var10000 = (1474973799 ^ var1) - -1230981797;
        }

        return this.id_2847;
    }

    public float wristPitchCoupling() {
        int var1 = Cls_524.id_2861(1321660797);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ -1606069346;
        if ((var2 ^ var1) != -1606069346) {
            int var10000 = Integer.rotateRight(-293362973 ^ var1, 16) + -431073096;
        }

        return this.id_2860;
    }

    public float correctionRange() {
        int var1 = 1894177931;
        var1 = Integer.rotateLeft(var1 * 167111751, 26) ^ 664149210;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ 572043462;
        if ((var2 ^ var1) != 572043462) {
            int var10000 = (1392405581 ^ var1) - 905152850;
        }

        return this.id_1408;
    }

    public float wristAngleChange() {
        int var1 = -1761013340;
        var1 = Integer.rotateLeft(var1 * -639906751, 25) ^ -733148464;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -202594028;
        if ((var2 ^ var1) != -202594028) {
            int var10000 = (1692776624 ^ var1) + -2051007351;
        }

        return this.Cls_777;
    }

    public float wristUpdateChance() {
        return this.id_2858;
    }
}
