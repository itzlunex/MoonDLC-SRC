package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_720 {
    public final double id_4590;
    public final boolean id_9573;
    public final boolean Cls_620;
    public final boolean id_4967;
    public final boolean id_3160;
    public final boolean id_5749;
    public final boolean id_9563;
    public final boolean id_9566;
    public final String Cls_639;
    public final double id_9565;
    private static final int to7swomfq9mq1 = 1698035130;
    private static final int k7iutyg36 = 1753320501;

    public Cls_720(
        double searchRange,
        boolean targetPlayers,
        boolean targetMobs,
        boolean targetAnimals,
        boolean targetInvisibles,
        boolean targetNaked,
        boolean focusTarget,
        boolean ignoreWalls,
        String sortMode,
        double maxFov
    ) {
        this.id_4590 = searchRange;
        this.id_9573 = targetPlayers;
        this.Cls_620 = targetMobs;
        this.id_4967 = targetAnimals;
        this.id_3160 = targetInvisibles;
        this.id_5749 = targetNaked;
        this.id_9563 = focusTarget;
        this.id_9566 = ignoreWalls;
        this.Cls_639 = sortMode;
        this.id_9565 = maxFov;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = 2040800926;
        var2 = Integer.rotateLeft(var2 * 16288917, 13) ^ -662407091;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 20);
        int var3 = var2 ^ 113070446;
        if ((var3 ^ var2) != 113070446) {
            int var10000 = (2132375536 ^ var2) + -1442513458;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_720 that)) return false;
        return java.util.Objects.equals(this.id_4590, that.id_4590) && java.util.Objects.equals(this.id_9573, that.id_9573) && java.util.Objects.equals(this.Cls_620, that.Cls_620) && java.util.Objects.equals(this.id_4967, that.id_4967) && java.util.Objects.equals(this.id_3160, that.id_3160) && java.util.Objects.equals(this.id_5749, that.id_5749) && java.util.Objects.equals(this.id_9563, that.id_9563) && java.util.Objects.equals(this.id_9566, that.id_9566) && java.util.Objects.equals(this.Cls_639, that.Cls_639) && java.util.Objects.equals(this.id_9565, that.id_9565);
    }

    @Override
    public final String toString() {
        int var1 = id_10624.id_1659(973248084);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -112027292;
        if ((var2 ^ var1) != -112027292) {
            int var10000 = (Integer.rotateLeft(-1018163408 ^ var1, 11) + -1425050101) * -1018163407;
        }

        return "Cls_720[" + "id_4590=" + this.id_4590 + ", " + "id_9573=" + this.id_9573 + ", " + "Cls_620=" + this.Cls_620 + ", " + "id_4967=" + this.id_4967 + ", " + "id_3160=" + this.id_3160 + ", " + "id_5749=" + this.id_5749 + ", " + "id_9563=" + this.id_9563 + ", " + "id_9566=" + this.id_9566 + ", " + "Cls_639=" + this.Cls_639 + ", " + "id_9565=" + this.id_9565 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = id_10624.id_1659(-40049691);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1058286937;
        if ((var2 ^ var1) != 1058286937) {
            int var10000 = (Integer.rotateLeft(-1031221572 ^ var1, 11) - -1829853185) * -1031221571;
        }

        return java.util.Objects.hash(this.id_4590, this.id_9573, this.Cls_620, this.id_4967, this.id_3160, this.id_5749, this.id_9563, this.id_9566, this.Cls_639, this.id_9565);
    }

    public double searchRange() {
        int var1 = -2017848337;
        var1 = Integer.rotateLeft(var1 * -1244337989, 26) ^ -1261637731;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 902985521;
        if ((var2 ^ var1) != 902985521) {
            int var10000 = (-1301781282 ^ var1) + -1438242804;
        }

        return this.id_4590;
    }

    private static CallSite lne5cy6q0sy5me(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ to7swomfq9mq1 ^ var1.hashCode() ^ var5 + k7iutyg36 ^ var8 * -1571245067 ^ to7swomfq9mq1, 19)
                        ^ k7iutyg36
                );
            }

            String[] var9 = tbjzlpge6u92xe(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public boolean targetNaked() {
        int var1 = id_10624.id_1659(559209102);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1669795307;
        if ((var2 ^ var1) != -1669795307) {
            int var10000 = (Integer.rotateRight(-1121179493 ^ var1, 10) + -323581440) * -1121179493;
        }

        return this.id_5749;
    }

    public boolean targetAnimals() {
        int var1 = 289965570;
        var1 = Integer.rotateLeft(var1 * -1934362073, 26) ^ -267950670;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ -240495470;
        if ((var2 ^ var1) != -240495470) {
            int var10000 = (-522005872 ^ var1) + -844144812;
        }

        return this.id_4967;
    }

    public boolean targetInvisibles() {
        return this.id_3160;
    }

    public boolean focusTarget() {
        int var1 = id_10624.id_1659(1064111066);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 1786996103;
        if ((var2 ^ var1) != 1786996103) {
            int var10000 = (Integer.rotateLeft(1441689181 ^ var1, 13) - 1815936126) * 1441689181;
            var10000 = (int)(-7539940156907394225L ^ var1 ^ 9056882999101522792L);
        }

        return this.id_9563;
    }

    public boolean targetPlayers() {
        int var1 = 1105006373;
        var1 = Integer.rotateLeft(var1 * -740840665, 22) ^ -1543356830;
        int var2 = var1 ^ 1673325043;
        if ((var2 ^ var1) != 1673325043) {
            int var10000 = (576841430 ^ var1) - 689687662;
        }

        return this.id_9573;
    }

    private static String[] tbjzlpge6u92xe(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean ignoreWalls() {
        int var1 = id_10624.id_1659(-1144863595);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ 2044207452;
        if ((var2 ^ var1) != 2044207452) {
            int var10000 = Integer.rotateLeft(-1038424631 ^ var1, 11) + -2053148014;
            var10000 = (int)(47371308099758927L ^ var1 ^ 7681033312939912321L);
        }

        return this.id_9566;
    }

    public String sortMode() {
        int var1 = id_10624.id_1659(-1456126311);
        int var2 = var1 ^ -1080719950;
        if ((var2 ^ var1) != -1080719950) {
            int var10000 = Integer.rotateRight(379634475 ^ var1, 5) + -1042988688;
        }

        return this.Cls_639;
    }

    public double maxFov() {
        int var1 = 1065059885;
        var1 = Integer.rotateLeft(var1 * -383299269, 6) ^ -795575942;
        int var2 = var1 ^ 1224929635;
        if ((var2 ^ var1) != 1224929635) {
            int var10000 = (1987671886 ^ var1) - 1929222356;
        }

        return this.id_9565;
    }

    public boolean targetMobs() {
        int var1 = id_10624.id_1659(-1697609220);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -94707346;
        if ((var2 ^ var1) != -94707346) {
            int var10000 = (Integer.rotateRight(1619683474 ^ var1, 15) + -1256175383) * 1619683475;
        }

        return this.Cls_620;
    }
}
