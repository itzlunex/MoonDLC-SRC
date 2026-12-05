package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_638;

public class Cls_577 {
    private double id_4132;
    private double id_9212;
    private double id_9213;
    private double id_9214;
    private double id_9215;
    private double id_6570;
    private final int id_9216;
    private final String id_9217;
    private final long id_4619;
    private float id_0335 = Float.intBitsToFloat(-60017299 + 1192413843);
    private static final int id_1154 = 641139730;
    private static final int id_9137 = -2000185143;
    private static final int sukea16w7c = 1231689033;
    private static final int s6g1q6d = 1354418545;

    public Cls_577(double var1, double var3, double var5, int var7, String var8) {
        this.id_4132 = var1;
        this.id_9212 = var3;
        this.id_9213 = var5;
        this.id_9214 = Cls_478.id_0264(
            Double.longBitsToDouble(-47691119685556040L ^ 4621515431987756227L), Double.longBitsToDouble(3297196602377560951L ^ 1348129032691578636L)
        );
        this.id_9215 = Cls_478.id_0264(0.0, Double.longBitsToDouble(3962847112871014463L ^ 687545042251146308L));
        this.id_6570 = Cls_478.id_0264(
            Double.longBitsToDouble(1161792755992464518L ^ -5806267217932478211L), Double.longBitsToDouble(8665821127504508959L ^ 5131663241899224164L)
        );
        this.id_9216 = var7;
        this.id_9217 = var8;
        this.id_4619 = System.currentTimeMillis();
    }

    public Cls_577(class_243 var1, int var2, String var3) {
        this(var1.field_1352, var1.field_1351, var1.field_1350, var2, var3);
    }



    public class_243 id_9218() {
        int var1 = -1310182716;
        var1 = Integer.rotateLeft(var1 * -218156141, 9) ^ -577301201;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ -1668107421;
        if ((var2 ^ var1) != -1668107421) {
            int var10000 = (763003303 ^ var1) - 446126068;
        }

        return new class_243(this.id_4132, this.id_9212, this.id_9213);
    }

    private static class_2680 id_9219(class_638 var0, class_2338 var1) {
        int var2 = -1915212052;
        var2 = Integer.rotateLeft(var2 * 1802233711, 18) ^ 1265745813;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -648101974;
        if ((var3 ^ var2) != -648101974) {
            int var10000 = (1418105158 ^ var2) - -1159068728;
        }

        return var0.method_8320(var1);
    }

    private boolean id_8142(double var1, double var3, double var5) {
        int var9 = id_4037.id_9220(1961629300);
        var9 = System.identityHashCode(this) ^ var9;
        var9 = (int)Double.doubleToLongBits(var1) ^ var9;
        int var10 = var9 ^ -1250096616;
        if ((var10 ^ var9) != -1250096616) {
            int var10000 = Integer.rotateLeft(-1047454612 ^ var9, 11) - 1961889871;
        }

        if (id_3001()) {
            throw null;
        }

        if (Cls_412.mc.field_1687 == null) {
            return false;
        }

        class_2338 var7 = class_2338.method_49637(var1, var3, var5);
        class_2680 var8 = id_9219(Cls_412.mc.field_1687, var7);
        return !Cls_569(id_3664(var8, Cls_412.mc.field_1687, var7));
    }

    public void id_0675(boolean var1, float var2) {
        if (var1) {
            this.id_9221(Math.max(0.055F, var2 + 0.018F));
        } else {
            this.id_9222();
        }
    }

    public void id_0676(int var1, int var2) {
        try {
            int var6 = 1638749321;
            var6 = Integer.rotateLeft(var6 * -1590932841, 13) ^ -1551424096;
            var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 16);
            var6 = Integer.rotateRight(var2 ^ var6, 25);
            int var7 = var6 ^ -555243078;
            if ((var7 ^ var6) != -555243078) {
                int var10000 = (-1085604557 ^ var6) - -2096460011;
            }

            if ((529 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!id_9223()) {
            Cls_834.id_0022();
        }

        long var3 = System.currentTimeMillis() - this.id_4619;
        if (var3 < var1) {
            this.id_0335 = Float.intBitsToFloat(Integer.reverse(-1490358617) ^ -1509403419) * ((float)var3 / var1);
        } else if (var3 > var2 - var1) {
            float var5 = (float)(var3 - (var2 - var1)) / var1;
            this.id_0335 = id_9224(Integer.rotateLeft(-1306303491 ^ -1306320766, 16)) * (1.0F - class_3532.method_15363(var5, 0.0F, 1.0F));
        } else {
            this.id_0335 = Float.intBitsToFloat(Integer.rotateLeft(1996639306 ^ 2005185098, 7));
        }
    }

    public String id_0677() {
        int var1 = id_4037.id_9220(1422547396);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ 1378758181;
        if ((var2 ^ var1) != 1378758181) {
            int var10000 = Integer.rotateLeft(115636193 ^ var1, 3) + -637000838;
            var10000 = (int)(-4299009254694261937L ^ var1 ^ 5676931478759941500L);
        }

        return this.id_9217;
    }

    public int id_0685() {
        int var1 = -1215051200;
        var1 = Integer.rotateLeft(var1 * 1984251453, 21) ^ 770508620;
        int var2 = var1 ^ 7960196;
        if ((var2 ^ var1) != 7960196) {
            int var10000 = (-1209353020 ^ var1) - 1618947539;
        }

        return this.id_9216;
    }

    public double id_0681() {
        int var1 = 1710790277;
        var1 = Integer.rotateLeft(var1 * -59699609, 17) ^ -1315273195;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 175642686;
        if ((var2 ^ var1) != 175642686) {
            int var10000 = (1870696123 ^ var1) - 278501360;
        }

        return this.id_9212;
    }

    public double id_0680() {
        int var1 = -1567657809;
        var1 = Integer.rotateLeft(var1 * 549339319, 26) ^ -949013397;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -795425215;
        if ((var2 ^ var1) != -795425215) {
            int var10000 = (1914287854 ^ var1) - -785630693;
        }

        return this.id_4132;
    }

    public double id_0682() {
        int var1 = id_4037.id_9220(-1668229558);
        int var2 = var1 ^ 2049706740;
        if ((var2 ^ var1) != 2049706740) {
            int var10000 = (Integer.rotateRight(-423830338 ^ var1, 15) - -180594115) * -423830337;
        }

        return this.id_9213;
    }

    public float id_0678() {
        int var1 = id_4037.id_9220(496085529);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 545250109;
        if ((var2 ^ var1) != 545250109) {
            int var10000 = Integer.rotateLeft(1039036708 ^ var1, 10) - -2076355945;
        }

        return this.id_0335;
    }

    public boolean id_0674(int var1) {
        try {
            int var9 = 1486553283;
            var9 = Integer.rotateLeft(var9 * -728501841, 7) ^ -643726844;
            var9 = System.identityHashCode(this) ^ var9;
            int var10 = var9 ^ -1548178647;
            if ((var10 ^ var9) != -1548178647) {
                int var10000 = (-81548310 ^ var9) - 896091160;
            }

            if ((755 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var11) {
            throw null;
        }

        boolean var2 = System.currentTimeMillis() - this.id_4619 >= var1 && this.id_0335 <= 0.0F;
        if (Cls_412.mc.field_1724 == null) {
            return true;
        }

        double var3 = this.id_4132 - Cls_412.mc.field_1724.method_23317();
        double var5 = this.id_9212 - Cls_412.mc.field_1724.method_23318();
        double var7 = this.id_9213 - Cls_412.mc.field_1724.method_23321();
        return var3 * var3 + var5 * var5 + var7 * var7 >= Double.longBitsToDouble(-1979992174281613622L ^ -6612225866008879414L) || var2;
    }

    private static class_265 id_3664(class_2680 var0, class_1922 var1, class_2338 var2) {
        int var3 = -2085073456;
        var3 = Integer.rotateLeft(var3 * -1181445001, 19) ^ -1669114292;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 2);
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 23);
        int var4 = var3 ^ -1503738554;
        if ((var4 ^ var3) != -1503738554) {
            int var10000 = (635865238 ^ var3) + -566714791;
        }

        return var0.method_26220(var1, var2);
    }

    private static boolean id_6615() {
        int var0 = -156478458;
        var0 = Integer.rotateLeft(var0 * 1158882059, 22) ^ 1749770857;
        int var1 = var0 ^ -54969536;
        if ((var1 ^ var0) != -54969536) {
            int var10000 = (169176902 ^ var0) + 2073584024;
        }

        return Cls_834.id_0021();
    }

    private static CallSite l4f0vf5z(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ sukea16w7c ^ var1.hashCode() ^ var5 + s6g1q6d ^ var8 * 192221803 ^ sukea16w7c, 23) ^ s6g1q6d
                );
            }

            String[] var9 = oidcea6er5(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite id_9225(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -757688628;
            var15 = Integer.rotateLeft(var15 * 2060761073, 7) ^ 544942369;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 22);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 475868239;
            if ((var16 ^ var15) != 475868239) {
                int var10000 = (-829703549 ^ var15) - 480563825;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_1154 ^ var1.hashCode() ^ var5 + id_9137 + var8 * 852662569) + id_1154) ^ id_9137);
            }

            String[] var9 = id_9226(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static boolean id_3001() {
        int var0 = -760101968;
        var0 = Integer.rotateLeft(var0 * -235255657, 28) ^ 490402884;
        int var1 = var0 ^ 1964777017;
        if ((var1 ^ var0) != 1964777017) {
            int var10000 = (-1481777783 ^ var0) + -158504334;
        }

        return Cls_834.id_0025();
    }

    private static boolean Cls_569(class_265 var0) {
        int var1 = id_4037.id_9220(-1880388469);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -796137425;
        if ((var2 ^ var1) != -796137425) {
            int var10000 = Integer.rotateLeft(1600152740 ^ var1, 14) - -1861628137;
        }

        return var0.method_1110();
    }

    private static boolean id_9223() {
        int var0 = 1074702816;
        var0 = Integer.rotateLeft(var0 * 1381390745, 9) ^ -2103611177;
        int var1 = var0 ^ -1832350943;
        if ((var1 ^ var0) != -1832350943) {
            int var10000 = (-758766911 ^ var0) - -829603470;
        }

        return Cls_834.id_0021();
    }

    private static double id_9227(long var0) {
        int var2 = -855014741;
        var2 = Integer.rotateLeft(var2 * 1217979191, 14) ^ -585167903;
        int var3 = var2 ^ 1673528498;
        if ((var3 ^ var2) != 1673528498) {
            int var10000 = (-1362524647 ^ var2) - -525711109;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] id_9226(String var0) {
        int var1 = -1546218150;
        var1 = Integer.rotateLeft(var1 * -1772715873, 7) ^ 454293194;
        int var2 = var1 ^ -1562664761;
        if ((var2 ^ var1) != -1562664761) {
            int var10000 = (17642909 ^ var1) - 2059879773;
        }

        return var0.split("\u0007\u001f", -1);
    }

    private double id_9228(double var1, double var3, double var5) {
        int var7 = 155600351;
        var7 = Integer.rotateLeft(var7 * 1127795055, 22) ^ 460484247;
        var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 29);
        var7 = Integer.rotateLeft((int)Double.doubleToLongBits(var1) ^ var7, 15);
        int var8 = var7 ^ 787532239;
        if ((var8 ^ var7) != 787532239) {
            int var10000 = (666274832 ^ var7) - 778338137;
        }

        return TrailsModule.id_0671(var1, var3, var5, 5);
    }

    private void id_9221(float var1) {
        try {
            int var10 = -274451940;
            var10 = Integer.rotateLeft(var10 * 1868713091, 11) ^ -1508595027;
            var10 = Float.floatToIntBits(var1) ^ var10;
            int var11 = var10 ^ 1986517399;
            if ((var11 ^ var10) != 1986517399) {
                int var10000 = (-1715213429 ^ var10) + 1939974853;
            }

            if ((928 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var12) {
            throw null;
        }

        if (!id_6615()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_9215 = id_9229(Double.longBitsToDouble(-605292586558642625L ^ 5210673568742326181L), this.id_9215 - id_9227(7250812669327877924L ^ 6611405169240379096L));
        double var2 = this.id_4132 + this.id_9214;
        double var4 = this.id_9212 + this.id_9215;
        double var6 = this.id_9213 + this.id_6570;
        if (this.id_8142(var2, this.id_9212, this.id_9213)) {
            this.id_9214 = -this.id_9214 * Double.longBitsToDouble(6754728925947682235L ^ 7085296575126389793L);
        }

        if (this.id_8142(this.id_4132, this.id_9212, var6)) {
            this.id_6570 = -this.id_6570 * Double.longBitsToDouble(-7008313293497657540L ^ -6821579417782514010L);
        }

        double var8 = this.id_9228(this.id_4132, var4 - var1, this.id_9213);
        if (!Double.isNaN(var8) && this.id_9215 < 0.0 && var4 - var1 <= var8) {
            this.id_9212 = var8 + var1 + Double.longBitsToDouble(3761332649716920187L ^ 820378954539271815L);
            this.id_9214 = this.id_9214 * Double.longBitsToDouble(7600969387819239163L ^ 6240431095221051549L);
            this.id_9215 = 0.0;
            this.id_6570 = this.id_6570 * Double.longBitsToDouble(4811222497117668041L ^ 9016913683216295087L);
        } else if (this.id_9215 > 0.0 && this.id_8142(this.id_4132, var4 + var1, this.id_9213)) {
            this.id_9215 = -this.id_9215 * Double.longBitsToDouble(768371693912839175L ^ 3850234365330064141L);
            this.id_9212 = this.id_9212 + this.id_9215;
        } else {
            this.id_9212 = this.id_9212 + this.id_9215;
        }

        this.id_4132 = this.id_4132 + this.id_9214;
        this.id_9213 = this.id_9213 + this.id_6570;
        this.id_9214 = this.id_9214 * Double.longBitsToDouble(4509831760433947781L ^ 106267815862985515L);
        this.id_9215 = this.id_9215 * Double.longBitsToDouble(8035443000296046355L ^ 5795023045687654589L);
        this.id_6570 = this.id_6570 * Double.longBitsToDouble(-9076424239090733098L ^ -4763191942527768456L);
    }

    private static float id_9224(int var0) {
        int var1 = id_4037.id_9220(-523853598);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -907498705;
        if ((var2 ^ var1) != -907498705) {
            int var10000 = Integer.rotateLeft(690883533 ^ var1, 8) - 15797518;
            var10000 = (int)(-1469116927550624945L ^ var1 ^ -5291585413700879640L);
        }

        return Float.intBitsToFloat(var0);
    }

    private static double id_9229(double var0, double var2) {
        int var4 = 2066346412;
        var4 = Integer.rotateLeft(var4 * 1857945415, 9) ^ 1965542057;
        var4 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var4, 19);
        var4 = (int)Double.doubleToLongBits(var2) ^ var4;
        int var5 = var4 ^ -1406449950;
        if ((var5 ^ var4) != -1406449950) {
            int var10000 = (-687687858 ^ var4) + 1780719324;
        }

        return Math.max(var0, var2);
    }

    private void id_9222() {
        this.id_4132 = this.id_4132 + this.id_9214;
        this.id_9212 = this.id_9212 + this.id_9215;
        this.id_9213 = this.id_9213 + this.id_6570;
        this.id_9214 *= 0.999;
        this.id_9215 *= 0.999;
        this.id_6570 *= 0.999;
    }

    private static String[] oidcea6er5(String var0) {
        return var0.split("\u0005\u001e", -1);
    }
}
