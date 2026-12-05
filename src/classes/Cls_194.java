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
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;

public class Cls_194 extends Cls_493 {
    private final List<id_3831> id_3817 = new ArrayList<>();
    private float id_3818 = 0.0F;
    private class_1309 id_3819 = null;
    private static final class_2960 id_3820 = class_2960.method_60655("moondlc", "textures/images/particles/glow.png");
    private static final int Cls_154 = -452350252;
    private static final int id_3821 = -1500463510;
    private static final int a76ragy = 1483889984;
    private static final int u2fkc0fruv = -748766219;



    private static int id_3823(int var0, int var1) {
        int var2 = 344103113;
        var2 = Integer.rotateLeft(var2 * 595057275, 23) ^ -674829013;
        var2 = Integer.rotateLeft(var0 ^ var2, 25);
        int var3 = var2 ^ -852241591;
        if ((var3 ^ var2) != -852241591) {
            int var10000 = (-642692224 ^ var2) + -1701154643;
        }

        return Math.min(var0, var1);
    }

    private static CallSite id_3824(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -964955913;
            var15 = Integer.rotateLeft(var15 * -1833159251, 22) ^ -192893531;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 18);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -303296000;
            if ((var16 ^ var15) != -303296000) {
                int var10000 = (731374327 ^ var15) - 1380236618;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_154 ^ var1.hashCode()) + var5 + id_3821 + var8 ^ Cls_154, 28) + id_3821);
            }

            String[] var9 = id_3825(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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

    private static int id_1145(int var0, int var1) {
        int var2 = id_3826.id_3827(-1212373339);
        var2 = Integer.rotateRight(var1 ^ var2, 18);
        int var3 = var2 ^ 145774049;
        if ((var3 ^ var2) != 145774049) {
            int var10000 = Integer.rotateLeft(-1089670332 ^ var2, 10) - 653202551;
        }

        return Math.max(var0, var1);
    }

    private static double id_3828(long var0) {
        int var2 = -1056647425;
        var2 = Integer.rotateLeft(var2 * -953456965, 17) ^ -923159949;
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -1407124087;
        if ((var3 ^ var2) != -1407124087) {
            int var10000 = (1831086966 ^ var2) - -866838413;
        }

        return Double.longBitsToDouble(var0);
    }

    @Override
    public void id_0448() {
        this.id_3804();
        if (this.id_1493() == null) {
            this.id_3817.clear();
            this.id_3819 = null;
        } else {
            if (this.id_1493() != this.id_3819) {
                this.id_3819 = this.id_1493();
                this.id_3829(this.id_3819);
            }
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_1493() != null && !(this.id_1494() <= 0.0F)) {
            class_1309 var2 = this.id_1493();
            if (this.id_3817.isEmpty() || var2 != this.id_3819) {
                this.id_3829(var2);
                this.id_3819 = var2;
            }

            class_4587 var3 = var1.id_0335();
            float var4 = this.id_1494();
            TargetEspModule var5 = TargetEspModule.Cls_479();
            float var6 = var5.id_2508().id_0175();
            RenderSystem.disableDepthTest();
            class_243 var7 = this.id_1500(var2);
            var7 = var7.method_1020(mc.field_1773.method_19418().method_19326());
            this.id_3818 = (this.id_3818 + 0.5F * var6) % 360.0F;
            var3.method_22903();
            var3.method_22904(var7.field_1352, var7.field_1351, var7.field_1350);
            float var8 = this.id_1501(var1.id_0333());
            float var9 = var5.id_1940().id_0175() * var8;
            var3.method_22905(var9, var9, var9);
            var3.method_22907(class_7833.field_40716.rotationDegrees(this.id_3818));
            class_4184 var10 = mc.field_1773.method_19418();
            int var11 = this.id_3830(var2).getRGB();

            for (id_3831 var13 : this.id_3817) {
                var13.id_3832(var3, var4, var11, var10, var6);
            }

            var3.method_22909();
            RenderSystem.enableDepthTest();
        }
    }

    private static double id_0550(long var0) {
        int var2 = id_3826.id_3827(1441192086);
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -37490426;
        if ((var3 ^ var2) != -37490426) {
            int var10000 = (Integer.rotateLeft(-1473959536 ^ var2, 8) + 1625139115) * -1473959535;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_3762(long var0) {
        int var2 = id_3826.id_3827(-679223467);
        int var3 = var2 ^ 1984673424;
        if ((var3 ^ var2) != 1984673424) {
            int var10000 = Integer.rotateLeft(-1580701243 ^ var2, 7) - -1683853802;
            var10000 = (int)(7168261625547647823L ^ var2 ^ 8250738665802263332L);
        }

        return Double.longBitsToDouble(var0);
    }

    private static int id_3833(Color var0) {
        int var1 = id_3826.id_3827(-545808132);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 595962452;
        if ((var2 ^ var1) != 595962452) {
            int var10000 = Integer.rotateLeft(-51246424 ^ var1, 18) + -1515394669;
        }

        return var0.getGreen();
    }

    private static String[] jwfciofkhicnye(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static double id_1470(long var0) {
        int var2 = -999426423;
        var2 = Integer.rotateLeft(var2 * -1032365727, 15) ^ -1168127063;
        var2 = Integer.rotateRight((int)var0 ^ var2, 10);
        int var3 = var2 ^ 1317870338;
        if ((var3 ^ var2) != 1317870338) {
            int var10000 = (-1964970613 ^ var2) - 180970953;
        }

        return Double.longBitsToDouble(var0);
    }

    private void id_3829(class_1309 var1) {
        int var2 = id_3826.id_3827(-245675035);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 7);
        int var3 = var2 ^ 1169035799;
        if ((var3 ^ var2) != 1169035799) {
            int var10000 = (Integer.rotateRight(-1258989070 ^ var2, 9) + -300711031) * -1258989069;
        }

        this.id_3817.clear();
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        0.0,
                        Double.longBitsToDouble(1862571810010264478L ^ 2752293118591254701L),
                        Double.longBitsToDouble(4236588154706154035L ^ 370135073610714025L)
                    ),
                    new class_243(Double.longBitsToDouble(6465160889560765633L ^ -7354275304513956671L), 0.0, id_0550(5991424145416505894L ^ 1396626625591757350L))
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        id_1470(-711548862124135014L ^ -3897430560890915840L),
                        Double.longBitsToDouble(-2964985755319006578L ^ -1643406936891377219L),
                        Double.longBitsToDouble(2618795882928413266L ^ -7227629366045473848L)
                    ),
                    new class_243(Double.longBitsToDouble(1304971713142616713L ^ 5935094342544552585L), 0.0, id_3834(-5608597764663664712L ^ 8220267841130864568L))
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        Double.longBitsToDouble(-5735849322529231997L ^ -8105045164956198736L),
                        Double.longBitsToDouble(63187999254456620L ^ 4545790908162420918L),
                        Double.longBitsToDouble(-861963039247662752L ^ -3753044274248961453L)
                    ),
                    new class_243(
                        Double.longBitsToDouble(6912201861013610468L ^ -6930174543663030300L),
                        0.0,
                        Double.longBitsToDouble(4843272843423743591L ^ 249741960994192999L)
                    )
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        Double.longBitsToDouble(-7377559872665903568L ^ 2772540023503051166L),
                        id_3835(7910502807482070403L ^ 5924217752779635022L),
                        Double.longBitsToDouble(2551107073449759666L ^ 2071308126986701352L)
                    ),
                    new class_243(id_3836(5761672204082916051L ^ -8084926325244384557L), 0.0, Double.longBitsToDouble(3575406084927616016L ^ -1035716983546350576L))
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        Double.longBitsToDouble(1208120801901212330L ^ 3396757983222674692L),
                        Double.longBitsToDouble(-254704722218990484L ^ -4352310117536652790L),
                        Double.longBitsToDouble(-8950289663934087748L ^ 4329005294907696166L)
                    ),
                    new class_243(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        id_3762(836289652293046037L ^ -5456815304402966157L),
                        Double.longBitsToDouble(-2399687227297770214L ^ -2208547098571512279L),
                        Double.longBitsToDouble(-1330804671431114164L ^ 5931249727703810636L)
                    ),
                    new class_243(
                        Double.longBitsToDouble(6499906751405227357L ^ 1876398783955991901L),
                        0.0,
                        Double.longBitsToDouble(6286461018089066114L ^ -7564641110865604990L)
                    )
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        0.0,
                        Double.longBitsToDouble(2940739272983296287L ^ 1673653854302642309L),
                        Double.longBitsToDouble(-2392675452932286832L ^ 7001040685514073507L)
                    ),
                    new class_243(Double.longBitsToDouble(-7909605199624833758L ^ -3279201095246187230L), 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        id_3837(6820260140259246726L ^ 7011362747511976373L),
                        Double.longBitsToDouble(5669132477293932674L ^ 8163525934286788324L),
                        Double.longBitsToDouble(6823605452673720795L ^ 6992903401844553793L)
                    ),
                    new class_243(
                        Double.longBitsToDouble(5327897656836535582L ^ -8516730547653790434L),
                        0.0,
                        Double.longBitsToDouble(-5651404864892682181L ^ -1032400497070817221L)
                    )
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        Double.longBitsToDouble(1195974039595144013L ^ -5801038281599732437L),
                        Double.longBitsToDouble(-3505380913992283771L ^ -1103387165433802721L),
                        Double.longBitsToDouble(-8611610810568710031L ^ 4012244009174981442L)
                    ),
                    new class_243(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        Double.longBitsToDouble(-1774732757800067486L ^ 6380987997099191633L),
                        Double.longBitsToDouble(-7206047266717685781L ^ -6626092848556556687L),
                        Double.longBitsToDouble(7303842691312577975L ^ 6538645719226348589L)
                    ),
                    new class_243(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        Double.longBitsToDouble(6002587116861356424L ^ -1392323471280998008L),
                        Double.longBitsToDouble(-7060843269447703465L ^ -6781086151379074511L),
                        Double.longBitsToDouble(-7667503640547920819L ^ -6164890820294602197L)
                    ),
                    new class_243(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        Double.longBitsToDouble(6385302392153669974L ^ 7457159103467848022L),
                        Double.longBitsToDouble(3110210061309661893L ^ 1499639251272414371L),
                        Double.longBitsToDouble(3655992842187337137L ^ 962315085573000151L)
                    ),
                    new class_243(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        Double.longBitsToDouble(7920117557559250472L ^ -3310270439690786738L), id_3828(-1771223057491366501L ^ -2845331568619229797L), 0.0
                    ),
                    new class_243(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new class_243(
                        Double.longBitsToDouble(-882994088793259957L ^ 5509978309991913937L),
                        Double.longBitsToDouble(3873371781013359933L ^ 730770406815695344L),
                        Double.longBitsToDouble(-519795076976339925L ^ 5129379282148291149L)
                    ),
                    new class_243(0.0, 0.0, 0.0)
                )
            );
    }

    private static CallSite n8518vyk(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ a76ragy ^ var1.hashCode() ^ var5 + u2fkc0fruv + var8 * -1224048349) + a76ragy) ^ u2fkc0fruv
                );
            }

            String[] var9 = jwfciofkhicnye(new String(var7));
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

    private Color id_3830(class_1309 var1) {
        try {
            int var8 = -242929041;
            var8 = Integer.rotateLeft(var8 * 471827407, 8) ^ 1393586862;
            var8 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 11);
            int var9 = var8 ^ 568604652;
            if ((var9 ^ var8) != 568604652) {
                int var10000 = (-798947965 ^ var8) - 1014084904;
            }

            if ((656 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            Color var2 = TargetEspModule.Cls_479().id_1505();
            if (var1.field_6235 > 0) {
                Color var3 = new Color(
                    Integer.rotateLeft(-1350469464 ^ -1348560728, 19),
                    347558434 ^ 347558416,
                    id_3838(-1514695075) ^ -1167463017,
                    Integer.reverse(472333996) ^ 897377479
                );
                float var4 = var1.field_6235 / Float.intBitsToFloat(-916289815 ^ -2008906007);
                int var5 = (int)(var3.getRed() * var4 + id_3839(var2) * (1.0F - var4));
                int var6 = (int)(id_3840(var3) * var4 + id_3833(var2) * (1.0F - var4));
                int var7 = (int)(id_3841(var3) * var4 + var2.getBlue() * (1.0F - var4));
                return new Color(var5, var6, var7, Integer.reverse(1329387692) ^ 890977293);
            } else {
                return var2;
            }
        }
    }

    private static double id_3834(long var0) {
        int var2 = 463358293;
        var2 = Integer.rotateLeft(var2 * 413151279, 18) ^ 1070438192;
        var2 = Integer.rotateRight((int)var0 ^ var2, 18);
        int var3 = var2 ^ -372676185;
        if ((var3 ^ var2) != -372676185) {
            int var10000 = (-229170958 ^ var2) - 28702397;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_3836(long var0) {
        int var2 = 1987331347;
        var2 = Integer.rotateLeft(var2 * -1668504723, 9) ^ -1844624400;
        var2 = Integer.rotateLeft((int)var0 ^ var2, 15);
        int var3 = var2 ^ 847386721;
        if ((var3 ^ var2) != 847386721) {
            int var10000 = (1156996466 ^ var2) + 2057183790;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_3835(long var0) {
        int var2 = id_3826.id_3827(-1174977917);
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ 1724799807;
        if ((var3 ^ var2) != 1724799807) {
            int var10000 = (Integer.rotateLeft(-549905988 ^ var2, 14) - 206028031) * -549905987;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_3837(long var0) {
        int var2 = 1005554485;
        var2 = Integer.rotateLeft(var2 * 1558315233, 15) ^ -1507797956;
        int var3 = var2 ^ 776354442;
        if ((var3 ^ var2) != 776354442) {
            int var10000 = (363442623 ^ var2) - 376618997;
        }

        return Double.longBitsToDouble(var0);
    }

    private int id_3842(int var1, int var2) {
        int var3 = 909095356;
        var3 = Integer.rotateLeft(var3 * 1110728385, 11) ^ -537589021;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 20);
        var3 = var2 ^ var3;
        int var4 = var3 ^ 2136345317;
        if ((var4 ^ var3) != 2136345317) {
            int var10000 = (1232714585 ^ var3) - 2066306546;
        }

        return id_1145(0, id_3823(1520342926 - 1520342671, var2)) << (1952469335 ^ 1952469327) | var1 & 1736368535 + -1719591320;
    }

    private static int id_3838(int var0) {
        int var1 = id_3826.id_3827(-1172819591);
        var1 = Integer.rotateRight(var0 ^ var1, 27);
        int var2 = var1 ^ 1442971153;
        if ((var2 ^ var1) != 1442971153) {
            int var10000 = Integer.rotateLeft(-333852824 ^ var1, 16) + -1686258477;
        }

        return Integer.reverse(var0);
    }

    private static int id_3839(Color var0) {
        int var1 = -1458735948;
        var1 = Integer.rotateLeft(var1 * 523666713, 16) ^ 1605125098;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1076727730;
        if ((var2 ^ var1) != -1076727730) {
            int var10000 = (383714554 ^ var1) + -2020664982;
        }

        return var0.getRed();
    }

    private static int id_3840(Color var0) {
        int var1 = -1683307695;
        var1 = Integer.rotateLeft(var1 * -1651517395, 22) ^ -52225146;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1266957144;
        if ((var2 ^ var1) != -1266957144) {
            int var10000 = (802228217 ^ var1) - -1632471079;
        }

        return var0.getGreen();
    }

    private static int id_3841(Color var0) {
        int var1 = -473629950;
        var1 = Integer.rotateLeft(var1 * 126531671, 4) ^ 392895350;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -200133239;
        if ((var2 ^ var1) != -200133239) {
            int var10000 = (399953547 ^ var1) - -937123478;
        }

        return var0.getBlue();
    }

    private static String[] id_3825(String var0) {
        int var5 = 635748706;
        var5 = Integer.rotateLeft(var5 * -979269829, 18) ^ -1090405408;
        int var6 = var5 ^ 1009667670;
        if ((var6 ^ var5) != 1009667670) {
            int var10000 = (432705332 ^ var5) - -1360630167;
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
