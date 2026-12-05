package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;

public class Cls_795 extends Cls_493 {
    private final List<id_1090> id_10250 = new ArrayList<>();
    private float id_7650 = 0.0F;
    private long id_11318 = 0L;
    private class_1297 id_4955 = null;
    private class_1309 id_11319 = null;
    private static final int id_7227 = -549102488;
    private static final int id_11320 = -781413465;
    private static final int cr2ylme11e60k = -972560645;
    private static final int c0rhzggai = -376271254;



    private static boolean OutlinesModule() {
        int var0 = id_1115.id_8334(1772740177);
        int var1 = var0 ^ 820642024;
        if ((var1 ^ var0) != 820642024) {
            int var10000 = (Integer.rotateLeft(1497620153 ^ var0, 14) + -745171038) * 1497620153;
            var10000 = (int)(-7209857815537194161L ^ var0 ^ 2051533778726722099L);
        }

        return Cls_834.id_0021();
    }

    private Color id_0913(class_1309 var1) {
        int var8 = -35498043;
        var8 = Integer.rotateLeft(var8 * -178055039, 11) ^ -1974132233;
        var8 = System.identityHashCode(this) ^ var8;
        int var9 = var8 ^ 1290577333;
        if ((var9 ^ var8) != 1290577333) {
            int var10000 = (-1324420496 ^ var8) + -1295109535;
        }

        Color var2 = TargetEspModule.Cls_479().id_1505();
        if (var1.field_6235 > 0) {
            Color var3 = new Color(Integer.rotateLeft(1599475130 ^ 1604914618, 16), -2093895547 + 2093895597, 851423572 - 851423522, -2106565358 - -2106565613);
            float var4 = var1.field_6235 / Float.intBitsToFloat(Integer.reverse(320681625) ^ -666060600);
            int var5 = (int)(var3.getRed() * var4 + var2.getRed() * (1.0F - var4));
            int var6 = (int)(var3.getGreen() * var4 + var2.getGreen() * (1.0F - var4));
            int var7 = (int)(var3.getBlue() * var4 + var2.getBlue() * (1.0F - var4));
            return new Color(var5, var6, var7, -1272285559 + 1272285814);
        } else {
            return var2;
        }
    }

    @Override
    public void id_0448() {
        this.id_3804();
        if (this.id_1493() == null) {
            this.id_10250.clear();
            this.id_11319 = null;
        } else {
            if (this.id_1493() != this.id_11319) {
                this.id_11319 = this.id_1493();
                this.id_11321(this.id_11319);
                this.id_4955 = this.id_11319;
            }
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_1493() != null && !(this.id_1494() <= 0.0F)) {
            class_1309 var2 = this.id_1493();
            if (this.id_10250.isEmpty() || var2 != this.id_11319) {
                this.id_11321(var2);
                this.id_11319 = var2;
            }

            class_4587 var3 = var1.id_0335();
            float var4 = this.id_1494();
            float var5 = mc.method_61966().method_60637(false);
            float var6 = class_3532.method_15363((var2.field_6235 - var5) / 20.0F, 0.0F, 1.0F);
            RenderSystem.enableDepthTest();
            class_243 var7 = this.id_1500(var2);
            var7 = var7.method_1020(mc.field_1773.method_19418().method_19326());
            TargetEspModule var8 = TargetEspModule.Cls_479();
            this.id_7650 = (this.id_7650 + 0.5F * var8.id_2508().id_0175()) % 360.0F;
            float var9 = class_3532.method_15363(var6, 0.0F, 1.0F);
            var9 *= var9;
            long var10 = System.currentTimeMillis() - this.id_11318;
            var3.method_22903();
            var3.method_22904(var7.field_1352, var7.field_1351, var7.field_1350);
            float var12 = this.id_1501(var1.id_0333());
            float var13 = var8.id_1940().id_0175() * var12;
            var3.method_22905(var13, var13, var13);
            var3.method_22907(class_7833.field_40716.rotationDegrees(this.id_7650));
            class_4184 var14 = mc.field_1773.method_19418();
            int var15 = this.id_0913(var2).getRGB();

            for (id_1090 var17 : this.id_10250) {
                var17.id_11322(var3, var4, var15, var9, var14, this.id_7650, var10);
            }

            var3.method_22909();
            RenderSystem.enableDepthTest();
        }
    }

    private static double ToggleSoundsModule(long var0) {
        int var2 = -1218686272;
        var2 = Integer.rotateLeft(var2 * 282905585, 25) ^ -1055877701;
        int var3 = var2 ^ 344048491;
        if ((var3 ^ var2) != 344048491) {
            int var10000 = (-1545760341 ^ var2) + -1567547787;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] jetsi8jngvduy(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_11321(class_1297 var1) {
        try {
            int var3 = 1787889451;
            var3 = Integer.rotateLeft(var3 * -174443055, 9) ^ -1881868149;
            var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 6);
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            int var4 = var3 ^ -913153258;
            if ((var4 ^ var3) != -913153258) {
                int var10000 = (-1560058819 ^ var3) - -1375065822;
            }

            if ((207 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!OutlinesModule()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_10250.clear();
        int var2 = 0;
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        Double.longBitsToDouble(-1401176900012238967L ^ -3211851330931219270L),
                        Double.longBitsToDouble(7634104231481020512L ^ 6197791374088643411L),
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        Double.longBitsToDouble(328384817452848483L ^ -4941122296407677360L),
                        Double.longBitsToDouble(6886129951896179465L ^ 6945467101779861562L),
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.0,
                        Double.longBitsToDouble(-4141741091809103862L ^ -471005112263294151L),
                        Double.longBitsToDouble(-5606238099481531576L ^ -8227628924002674565L)
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.0,
                        Double.longBitsToDouble(1972926632592359899L ^ 2635183448882442984L),
                        Double.longBitsToDouble(6593779643711790320L ^ -1989750365283176509L)
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        Cls_446(-8791043564995742291L ^ -5036657179586133906L), Double.longBitsToDouble(-6019852827482107133L ^ -7815663178896092413L), 0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        Double.longBitsToDouble(8895705748701035513L ^ -4281190757197328838L),
                        Double.longBitsToDouble(7531443025149453843L ^ 6303086226784151059L),
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        Double.longBitsToDouble(8986199410339726532L ^ 4863040257144544606L),
                        ToggleSoundsModule(7625398900998914505L ^ 6210142718097736137L),
                        Double.longBitsToDouble(-393232058662200347L ^ -4220093809984524762L)
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        Double.longBitsToDouble(-5098688481900426665L ^ 501104964537062349L),
                        Double.longBitsToDouble(8700819846620548209L ^ 5135094841649958001L),
                        Double.longBitsToDouble(-598744196029082776L ^ -4011609541867265957L)
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.0,
                        Double.longBitsToDouble(3569689017946445393L ^ 1042043727084754513L),
                        Double.longBitsToDouble(1570441572662486372L ^ -6185580318330808745L)
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        Double.longBitsToDouble(-2175947979888342429L ^ -2438496509769138272L),
                        Double.longBitsToDouble(-2244457608893854819L ^ -2360210017212610736L),
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        Double.longBitsToDouble(-3362832425209982058L ^ 7976177540586366549L),
                        Double.longBitsToDouble(3511725699563110483L ^ 1105892257965083806L),
                        Double.longBitsToDouble(5045132363682848884L ^ -4178239673171926924L)
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        id_11323(-5894290027539992267L ^ -7927777995354249041L),
                        Double.longBitsToDouble(2048353804117075244L ^ 2560852888825571809L),
                        Double.longBitsToDouble(3883574751575595818L ^ -8501096688958183399L)
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        Double.longBitsToDouble(-1761976538348921295L ^ 6360677197110986667L),
                        Double.longBitsToDouble(7121174089233359570L ^ 6717034001585188383L),
                        Double.longBitsToDouble(-505198562839711272L ^ 5124568224957301483L)
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.0,
                        Double.longBitsToDouble(2210270236544791485L ^ 2398371160918212464L),
                        Double.longBitsToDouble(-936807920325698314L ^ -3667970697405854724L)
                    ),
                    var2++
                )
            );
        this.id_11318 = System.currentTimeMillis();
    }

    private static CallSite akdn7n4h(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ cr2ylme11e60k ^ var1.hashCode() ^ var5 + c0rhzggai + var8 * -250192333) + cr2ylme11e60k) ^ c0rhzggai
                );
            }

            String[] var9 = jetsi8jngvduy(new String(var7));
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

    private static CallSite id_11324(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1339007731;
            var15 = Integer.rotateLeft(var15 * -694735785, 9) ^ 2028622296;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 9);
            var15 = Integer.rotateLeft(var5 ^ var15, 3);
            int var16 = var15 ^ 26921159;
            if ((var16 ^ var15) != 26921159) {
                int var10000 = (-1314220598 ^ var15) - -255551275;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_7227 ^ var1.hashCode()) + var5 + id_11320 + var8 ^ id_7227, 26) + id_11320);
            }

            String[] var9 = id_11325(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static double id_11323(long var0) {
        int var2 = 1670840635;
        var2 = Integer.rotateLeft(var2 * 2033192527, 19) ^ 759012;
        int var3 = var2 ^ 365221957;
        if ((var3 ^ var2) != 365221957) {
            int var10000 = (1985206654 ^ var2) + 646020036;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double Cls_446(long var0) {
        int var2 = id_1115.id_8334(-488099665);
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ 2135322751;
        if ((var3 ^ var2) != 2135322751) {
            int var10000 = (Integer.rotateLeft(-1649524528 ^ var2, 6) + 477591659) * -1649524527;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] id_11325(String var0) {
        int var5 = -822500420;
        var5 = Integer.rotateLeft(var5 * -789592281, 23) ^ 1362259332;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -1611912841;
        if ((var6 ^ var5) != -1611912841) {
            int var10000 = (1360366283 ^ var5) - -2111346406;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
