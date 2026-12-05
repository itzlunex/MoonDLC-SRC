package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1531;
import net.minecraft.class_1533;
import net.minecraft.class_1534;
import net.minecraft.class_1661;
import net.minecraft.class_1688;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1829;
import net.minecraft.class_2185;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2354;
import net.minecraft.class_238;
import net.minecraft.class_2401;
import net.minecraft.class_243;
import net.minecraft.class_2478;
import net.minecraft.class_2533;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

@ModuleInfo(name = "Trap Escaper", category = ModuleCategory.id_2772, desc = "Automatically breaks trap materials to escape easily")
public class TrapEscaperModule extends ModuleBase {
    private final Cls_366 id_8664 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(1451169957 - 364845221))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-135568155 ^ 992368937, 16)))
        .id_0157(Float.intBitsToFloat(Integer.reverse(942260952) ^ 1540592668));
    private final Cls_214 id_8665 = new Cls_214(this, "Through Walls").id_0305(false);
    private final Cls_214 FlameHandsModule = new Cls_214(this, "Return T".concat("o Slot")).id_0305(true);
    private final Cls_214 id_8666 = new Cls_214(this, "Break ".concat("Minecarts")).id_0305(true);
    private final Cls_214 Cls_592 = new Cls_214(this, "Break ".concat("ArmorStands")).id_0305(true);
    private final Cls_214 id_3487 = new Cls_214(this, "Sword For Minecart").id_0305(true);
    private final Cls_214 id_8667 = new Cls_214(this, "Auto Obsidian").id_0305(false);
    private final Cls_366 id_8668 = new Cls_366(this, "Delay")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1696058616) ^ 1396053849))
        .id_0156(Float.intBitsToFloat(1612879652 + -520263460))
        .id_0157(0.0F);
    private final Cls_214 id_8669 = new Cls_214(this, "Water Lever").id_0305(true);
    private static final int id_5178 = 10;
    private int id_8670 = -1;
    private class_2338 id_1158 = null;
    private class_1297 id_6407 = null;
    private long id_8671 = 0L;
    private Cls_561 id_0937 = Cls_561.id_8672;
    private class_2338 id_5020 = null;
    private int id_7011 = -1;
    private final Cls_255<Cls_024> id_8673 = this::id_8674;
    private static final int id_8675 = 1424177554;
    private static final int id_7830 = 1904725346;
    private static final int id_8676 = -463795398;
    private static final int id_8677 = 2063997010;
    private static final int by69h1ae1ji = 1304467216;
    private static final int i3m9a4e2j28 = 1108251815;



    @Override
    public void nc() {
        int var1 = 501571987;
        var1 = Integer.rotateLeft(var1 * -1851282951, 13) ^ 1701016484;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 1999725727;
        if ((var2 ^ var1) != 1999725727) {
            int var10000 = (1792279820 ^ var1) + 1856519521;
        }

        this.id_8678();
        id_8679(this);
    }

    private static int id_3451(Cls_408 var0, Cls_408 var1) {
        int var2 = 0;
        int var5 = 0;
        int var3 = 1064999417;
        var3 = Integer.rotateLeft(var3 * -1492876911, 22) ^ 881263567;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = (int)(var3 ^ -13881265 ^ 708712575862671293L ^ 708712575862671293L);

        while (true) {
            switch (var4 ^ var3) {
                case -2115962196:
                    int var68 = Integer.rotateLeft(-567262556 ^ var3, 14) - -332025577;
                    var4 = (int)(var3 ^ -2044000889 ^ 274705766066666457L ^ 274705766066666457L);
                    var68 = Integer.rotateRight(-1068934266 ^ var3, 11) - 1296020597;

                    try {
                        var5 -= 2;
                        if ((-6669184212384421211L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = (var3 ^ -13881265) + 1695773508 - 1695773508;
                    } catch (IllegalArgumentException var10) {
                        var4 = (int)(var3 ^ -13881265 ^ -6860733935617239513L ^ -6860733935617239513L);
                    }

                    var5 += 3;
                    break;
                case -1807480910:
                    int var67 = Integer.rotateRight(1487478887 ^ var3, 14) - -1059550284;
                    throw null;
                case -1221668670:
                    int var65 = (Integer.rotateRight(-416383426 ^ var3, 15) - 50260157) * -416383425;
                    var2 = Double.compare(var0.id_0285, var1.id_0285);
                    var4 = (int)(var3 ^ 1441627628 ^ -8686921042699162774L ^ -8686921042699162774L);
                    var65 = (Integer.rotateLeft(-55798060 ^ var3, 18) - -1656495385) * -55798059;
                    var4 = var3 ^ -664320766 ^ 578484465 ^ 578484465;
                    var5 -= 3;
                    break;
                case -1203033969:
                    int var63 = (Integer.rotateRight(-582151910 ^ var3, 14) + -793595551) * -582151909;
                    var2 = Integer.compare(var0.id_7014, var1.id_7014);
                    var63 = (int)(7957066660408682087L ^ var3 ^ -6449001605706977013L);
                    var4 = Integer.reverse(Integer.reverse(var3 ^ -664320766));
                    break;
                case -664320766:
                    return var2;
                case -639484521:
                    int var58 = (Integer.rotateLeft(1517483485 ^ var3, 14) - -129407746) * 1517483485;
                    var58 = (int)(-7439845566116992177L ^ var3 ^ 5381945703167204433L);
                    var4 = (var3 ^ 957971544) + 1107263680 - 1107263680;
                    var58 = (Integer.rotateLeft(1827224852 ^ var3, 16) - 882640039) * 1827224853;
                    var58 = (int)(8484862621947780601L ^ var3 ^ 7945448069986076241L);
                    var4 = var3 ^ 1670465377 ^ 1558999010 ^ 1558999010;
                    var58 = (int)(7447540166720976938L ^ var3 ^ 708616574070907748L);
                    var4 = var3 ^ -13881265 ^ 26173527 ^ 26173527;
                    var5++;
                    break;
                case -423547057:
                    int var57 = (Integer.rotateLeft(9104668 ^ var3, 3) - 355489183) * 9104669;

                    try {
                        if ((1239579344315314453L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = (var3 ^ -13881265) + -1538338743 - -1538338743;
                    } catch (IllegalArgumentException var7) {
                        var4 = var3 ^ -13881265;
                    }
                    break;
                case -282279024:
                    int var55 = Integer.rotateLeft(76270436 ^ var3, 3) - -1857339305;
                    var4 = (var3 ^ -1116867065) + -1745523379 - -1745523379;
                    var55 = Integer.rotateLeft(-711802332 ^ var3, 13) - -517791337;

                    try {
                        var5 -= 3;
                        if ((-1831126702824760785L ^ var3 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var4 = Integer.reverse(Integer.reverse(var3 ^ -13881265));
                    } catch (ArithmeticException var8) {
                        var4 = var3 ^ -13881265;
                    }

                    var5 += 4;
                    break;
                case -245080795:
                    int var52 = (Integer.rotateLeft(-1895478596 ^ var3, 4) - 1442950143) * -1895478595;
                    var4 = (int)(var3 ^ 1964757537 ^ -4922386732354166684L ^ -4922386732354166684L);
                    var52 = (Integer.rotateRight(810390071 ^ var3, 9) - -574467100) * 810390071;
                    var4 = Integer.reverse(Integer.reverse(var3 ^ -13881265));
                    var52 = (Integer.rotateLeft(-288062308 ^ var3, 16) - -266752481) * -288062307;
                    var5 += 3;
                    break;
                case -13881265:
                    int var48 = Integer.rotateLeft(-539543319 ^ var3, 14) + 527270770;
                    var48 = (int)(2118265037693184847L ^ var3 ^ -3397821770391513318L);
                    if (!Cls_834.id_0025()) {
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 1297646256));
                        var48 = (Integer.rotateRight(1071280474 ^ var3, 10) + -1076799199) * 1071280475;
                        var5 -= 4;
                    } else {
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -1807480910));
                        var48 = (Integer.rotateRight(874287707 ^ var3, 9) + 1406359616) * 874287707;
                        var5++;
                    }
                    break;
                case 623366759:
                    int var46 = (Integer.rotateRight(-2073968997 ^ var3, 3) + 204715008) * -2073968997;
                    var4 = (int)(var3 ^ -1857486222 ^ -3928812459284538561L ^ -3928812459284538561L);
                    var46 = (Integer.rotateRight(-24774733 ^ var3, 18) + -694772248) * -24774733;

                    try {
                        var5 += 4;
                        if ((766243467360269897L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = var3 ^ -13881265;
                    } catch (IllegalArgumentException var11) {
                        var4 = (var3 ^ -13881265) + 21877342 - 21877342;
                    }

                    var5++;
                    break;
                case 1011537787:
                    int var43 = Integer.rotateLeft(-594618075 ^ var3, 14) - -1180046666;
                    var43 = (int)(2178747265371663183L ^ var3 ^ 1387252833689637289L);
                    var4 = Integer.reverse(Integer.reverse(var3 ^ -13881265));
                    var43 = Integer.rotateRight(260654531 ^ var3, 4) + -436399656;
                    var5++;
                    break;
                case 1110397301:
                    int var42 = Integer.rotateRight(-583363669 ^ var3, 14) + -831160080;

                    try {
                        if ((1210564902820849539L ^ var3 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var4 = (var3 ^ -13881265) + -2080962152 - -2080962152;
                    } catch (IllegalStateException var9) {
                        var4 = var3 ^ -13881265;
                    }

                    var5 += 4;
                    break;
                case 1123929766:
                    int var39 = Integer.rotateLeft(1819154664 ^ var3, 16) + 632464211;
                    var4 = var3 ^ -1395083869;
                    var39 = (Integer.rotateLeft(-2021818447 ^ var3, 3) + 1821382058) * -2021818447;
                    var39 = (int)(5030469708690025295L ^ var3 ^ 6802831385602631246L);

                    try {
                        var5++;
                        if ((-8204217190883596343L ^ var3 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var4 = (var3 ^ -13881265) + -876566501 - -876566501;
                    } catch (NoSuchElementException var6) {
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -13881265));
                    }

                    var5 -= 5;
                    break;
                case 1297646256:
                    int var36 = (Integer.rotateRight(-354383493 ^ var3, 16) + 1972258080) * -354383493;
                    if (var0.id_7014 == var1.id_7014) {
                        var36 = (int)(175742570422571394L ^ var3 ^ 4949279333511571761L);
                        var4 = var3 ^ -1221668670;
                    } else {
                        var4 = (var3 ^ 1252116559) + -1677142297 - -1677142297;
                        var36 = (Integer.rotateRight(-1900081454 ^ var3, 4) + 1300261545) * -1900081453;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -1203033969));
                        var5 += 5;
                    }
                    break;
                case 1515583045:
                    int var34 = (Integer.rotateRight(1462564502 ^ var3, 13) - -1831896219) * 1462564503;
                    var4 = var3 ^ -13881265;
                    var34 = Integer.rotateRight(-1029253629 ^ var3, 11) + -1768846952;
                    var5 -= 3;
                    break;
                case 1803075681:
                    int var30 = (Integer.rotateLeft(-1465902159 ^ var3, 8) + 1874917802) * -1465902159;
                    var30 = (int)(7643371131169467215L ^ var3 ^ -7608687421982934540L);
                    var4 = var3 ^ -491905613 ^ 1660919266 ^ 1660919266;
                    var30 = (Integer.rotateLeft(1776340348 ^ var3, 16) - -694779585) * 1776340349;
                    var4 = Integer.reverse(Integer.reverse(var3 ^ -259527487));
                    var30 = Integer.rotateLeft(2068155300 ^ var3, 18) - -238450665;
                    var4 = var3 ^ -13881265 ^ -412923182 ^ -412923182;
                    var5 -= 5;
                    break;
                case 1864900200:
                    int var28 = (Integer.rotateLeft(176512189 ^ var3, 4) - 1250155038) * 176512189;
                    var28 = (int)(-4019477510166877361L ^ var3 ^ 1761051602761301438L);
                    var4 = var3 ^ -13881265;
                    var5 += 3;
                    break;
                case 2138736393:
                    int var26 = (Integer.rotateRight(-1580817802 ^ var3, 7) - -1687467131) * -1580817801;
                    var4 = (var3 ^ -320447169) + 416805957 - 416805957;
                    var26 = (Integer.rotateLeft(-1445116300 ^ var3, 8) - -1775687865) * -1445116299;
                    var4 = var3 ^ -13881265 ^ 1018459857 ^ 1018459857;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(831681900 ^ var3, 9) - 85579599;
                    var4 = var3 ^ -13881265 ^ 1729217677 ^ 1729217677;
            }
        }
    }

    private static class_238 id_6758(class_1297 var0) {
        int var1 = 823941919;
        var1 = Integer.rotateLeft(var1 * -54933239, 11) ^ 2096878575;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ 1433827609;
        if ((var2 ^ var1) != 1433827609) {
            int var10000 = (1684677126 ^ var1) + 394256400;
        }

        return var0.method_5829();
    }

    private boolean id_8680(class_1297 var1) {
        int var12 = 221926985;
        var12 = Integer.rotateLeft(var12 * -1047910091, 28) ^ -1411350034;
        var12 = System.identityHashCode(this) ^ var12;
        var12 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var12, 27);
        int var13 = var12 ^ -1505645819;
        if ((var13 ^ var12) != -1505645819) {
            int var10000 = (-1417937588 ^ var12) + 1547684087;
        }

        if (mc.field_1724 == null) {
            return false;
        }

        class_243 var2 = mc.field_1724.method_33571();
        class_243 var3 = var1.method_5829().method_1005();
        double var4 = var3.field_1352 - var2.field_1352;
        double var6 = var3.field_1351 - var2.field_1351;
        double var8 = var3.field_1350 - var2.field_1350;
        double var10 = Math.sqrt(var4 * var4 + var8 * var8);
        return var10 <= this.id_8664.id_0175() && Math.abs(var6) <= Double.longBitsToDouble(8879633972364306377L ^ 4267947953936918473L);
    }

    private void id_3069() {
        if (mc.field_1724 == null || mc.field_1687 == null || mc.field_1761 == null) {
            this.id_8678();
            this.id_8681();
        } else if (this.id_0937 == Cls_561.id_0662) {
            long var13 = System.currentTimeMillis();
            long var14 = Math.round(this.id_8668.id_0175());
            if (var13 - this.id_7252() >= var14) {
                int var15 = this.id_3593();
                if (var15 == -1) {
                    var15 = this.id_8682();
                }

                if (var15 != -1) {
                    mc.field_1724.method_31548().field_7545 = var15;
                    mc.field_1761.method_2919(mc.field_1724, class_1268.field_5808);
                    mc.field_1724.method_6104(class_1268.field_5808);
                }

                this.id_8681();
            }
        } else {
            long var1 = Math.round(this.id_8668.id_0175());
            if (var1 <= 0L || System.currentTimeMillis() - this.id_8671 >= var1) {
                Cls_408 var3 = this.Cls_520();
                if (var3 == null) {
                    if (this.id_8667.id_0179()) {
                        this.id_0055();
                    }

                    this.id_8678();
                } else {
                    Cls_356 var4;
                    if (var3.id_7015()) {
                        var4 = Cls_449.id_7805(var3.id_7013.method_46558());
                    } else {
                        var4 = Cls_449.id_7805(var3.id_0505.method_5829().method_1005());
                    }

                    Cls_767.id_6267().id_7489(var4, Cls_642.id_1846, Cls_084.id_1721, this);
                    Cls_767.id_6267().id_8683();
                    Cls_356 var5 = Cls_767.id_6267().id_8041();
                    float var6 = Math.abs(class_3532.method_15393(var5.id_4529() - var4.id_4529()));
                    float var7 = Math.abs(class_3532.method_15393(var5.id_6263() - var4.id_6263()));
                    boolean var8 = var6 < 3.0F && var7 < 3.0F;
                    if (var8) {
                        if (var3.id_7015()) {
                            this.id_6407 = null;
                            class_2680 var9 = mc.field_1687.method_8320(var3.id_7013);
                            if (var9.method_26204() instanceof class_2401 && this.id_8669.id_0179()) {
                                int var10 = this.id_8682();
                                if (var10 == -1) {
                                    int var11 = this.id_8684();
                                    if (var11 != -1) {
                                        int var12 = id_0432.id_4471();
                                        if (var12 != -1 && var12 != mc.field_1724.method_31548().field_7545) {
                                            id_0432.id_4472(var11, var12);
                                            var10 = var12;
                                        }
                                    }
                                }

                                if (var10 != -1) {
                                    if (this.id_8670 == -1) {
                                        this.id_8670 = mc.field_1724.method_31548().field_7545;
                                    }

                                    mc.field_1724.method_31548().field_7545 = var10;
                                    class_3965 var21 = new class_3965(var3.id_7013.method_46558(), class_2350.field_11036, var3.id_7013, false);
                                    mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, var21);
                                    mc.field_1724.method_6104(class_1268.field_5808);
                                    this.id_8671 = System.currentTimeMillis();
                                    if (var1 == 0L) {
                                        int var24 = this.id_3593();
                                        if (var24 == -1) {
                                            var24 = var10;
                                        }

                                        mc.field_1724.method_31548().field_7545 = var24;
                                        mc.field_1761.method_2919(mc.field_1724, class_1268.field_5808);
                                        mc.field_1724.method_6104(class_1268.field_5808);
                                        if (this.FlameHandsModule.id_0179() && this.id_8670 != -1) {
                                            mc.field_1724.method_31548().field_7545 = this.id_8670;
                                            this.id_8670 = -1;
                                        }
                                    } else {
                                        this.id_0937 = Cls_561.id_0662;
                                        this.id_5020 = var3.id_7013;
                                        this.id_7011 = this.id_8670;
                                        this.id_8670 = -1;
                                    }

                                    return;
                                }
                            }

                            int var17 = this.id_8685(var9);
                            if (mc.field_1724.method_31548().field_7545 != var17) {
                                if (this.id_8670 == -1) {
                                    this.id_8670 = mc.field_1724.method_31548().field_7545;
                                }

                                mc.field_1724.method_31548().field_7545 = var17;
                            }

                            if (!var3.id_7013.equals(this.id_1158)) {
                                if (this.id_1158 != null) {
                                    mc.field_1761.method_2925();
                                }

                                this.id_1158 = var3.id_7013.method_10062();
                                class_2350 var19 = this.id_8686(this.id_1158);
                                mc.field_1761.method_2910(this.id_1158, var19);
                                mc.field_1724.method_6104(class_1268.field_5808);
                            } else {
                                class_2350 var20 = this.id_8686(this.id_1158);
                                mc.field_1761.method_2902(this.id_1158, var20);
                                mc.field_1724.method_6104(class_1268.field_5808);
                            }

                            this.id_8671 = System.currentTimeMillis();
                        } else {
                            if (this.id_1158 != null) {
                                mc.field_1761.method_2925();
                                this.id_1158 = null;
                            }

                            this.id_6407 = var3.id_0505;
                            boolean var16 = var3.id_0505 instanceof class_1688;
                            boolean var18 = var3.id_0505 instanceof class_1531;
                            if ((var16 || var18) && this.id_3487.id_0179()) {
                                int var22 = this.id_8687();
                                if (var22 != -1 && mc.field_1724.method_31548().field_7545 != var22) {
                                    if (this.id_8670 == -1) {
                                        this.id_8670 = mc.field_1724.method_31548().field_7545;
                                    }

                                    mc.field_1724.method_31548().field_7545 = var22;
                                }
                            }

                            if (this.id_8668.id_0175() == 0.0F) {
                                for (int var23 = 0; var23 < 4; var23++) {
                                    mc.field_1761.method_2918(mc.field_1724, this.id_6407);
                                }
                            } else {
                                mc.field_1761.method_2918(mc.field_1724, this.id_6407);
                            }

                            mc.field_1724.method_6104(class_1268.field_5808);
                            this.id_8671 = System.currentTimeMillis();
                        }
                    }
                }
            }
        }
    }

    private int id_8685(class_2680 var1) {
        int var2 = 0;
        float var3 = 0.0F;
        int var4 = 0;
        float var5 = 0.0F;
        int var6 = 0;
        int var9 = 0;
        int var7 = 1423232501;
        var7 = Integer.rotateLeft(var7 * -1255041113, 10) ^ 407920833;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 19);
        int var8 = var7 ^ 530514894;

        while (true) {
            var9 = var8 ^ var7;
            if (var9 > 157096035) {
                if (var9 > 698287016) {
                    if (var9 > 1522888148) {
                        if (var9 == 1710361910) {
                            int var62 = Integer.rotateRight(2084417187 ^ var7, 18) + 265667832;
                            var4++;

                            try {
                                var9 += 3;
                                var8 = (var7 ^ 1473435728) + -1275821892 - -1275821892;
                            } catch (IllegalStateException var17) {
                                var8 = Integer.reverse(Integer.reverse(var7 ^ 1473435728));
                            }

                            var9 -= 3;
                            continue;
                        }

                        if (var9 == 2045891101) {
                            int var59 = (Integer.rotateLeft(1931586353 ^ var7, 17) + -177120726) * 1931586353;
                            var59 = (int)(-5651167557653828785L ^ var7 ^ -619100800303968521L);
                            var8 = (int)(var7 ^ 1775758094 ^ -4423956158950188505L ^ -4423956158950188505L);
                            var59 = Integer.rotateLeft(225566212 ^ var7, 4) - -1524137545;

                            try {
                                var9 += 4;
                                var8 = var7 ^ 530514894;
                            } catch (IllegalArgumentException var13) {
                                var8 = (int)(var7 ^ 530514894 ^ -7784501393191326855L ^ -7784501393191326855L);
                            }

                            var9 += 4;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-1312988897 ^ var7, 9) - -1974705668) * -1312988897;
                        if (var9 == 2133282709) {
                            var10000 = (Integer.rotateRight(-1750279597 ^ var7, 5) + 1649151816) * -1750279597;
                            var8 = var7 ^ 1934166125;
                            var10000 = (Integer.rotateRight(279682942 ^ var7, 5) - 153481085) * 279682943;
                            var10000 = (int)(8336132152434073905L ^ var7 ^ 3854388196674980494L);
                            var8 = (var7 ^ 530514894) + -359491206 - -359491206;
                            var9 += 2;
                            continue;
                        }
                    } else {
                        if (var9 == 1358357541) {
                            int var68 = (Integer.rotateRight(-975896813 ^ var7, 11) + -114785656) * -975896813;
                            var8 = var7 ^ -383778458;
                            var68 = (Integer.rotateLeft(-289154024 ^ var7, 16) + -300595677) * -289154023;

                            try {
                                var9 -= 5;
                                var8 = var7 ^ 530514894 ^ -906490799 ^ -906490799;
                            } catch (NoSuchElementException var12) {
                                var8 = (var7 ^ 530514894) + -1525893332 - -1525893332;
                            }

                            var9--;
                            continue;
                        }

                        if (var9 == 1473435728) {
                            int var66 = (Integer.rotateRight(-956543841 ^ var7, 11) - 485156476) * -956543841;
                            if (var4 < (1140417215 ^ 1140417206)) {
                                var8 = (var7 ^ -1238713947) + -1822544201 - -1822544201;
                                var66 = (Integer.rotateRight(-1980755394 ^ var7, 4) - -1200630595) * -1980755393;
                                var8 = var7 ^ -702236908;
                                var9 -= 5;
                            } else {
                                try {
                                    var9 -= 3;
                                    if ((5336245155823063277L ^ var7 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var8 = (int)(var7 ^ -1890919275 ^ -6721393791692773600L ^ -6721393791692773600L);
                                } catch (ArithmeticException var18) {
                                    var8 = Integer.reverse(Integer.reverse(var7 ^ -1890919275));
                                }

                                var9 -= 5;
                            }
                            continue;
                        }

                        int var63 = Integer.rotateLeft(-32884443 ^ var7, 18) - -946173258;
                        var63 = (int)(4375413167993711439L ^ var7 ^ -3224433184737733472L);
                        if (var9 == 1522888148) {
                            var63 = Integer.rotateRight(1636496654 ^ var7, 15) - -734966803;

                            try {
                                var9 -= 2;
                                if ((-8251559915282045295L ^ var7 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var8 = Integer.reverse(Integer.reverse(var7 ^ 530514894));
                            } catch (ArithmeticException var11) {
                                var8 = Integer.reverse(Integer.reverse(var7 ^ 530514894));
                            }

                            var9 -= 5;
                            continue;
                        }
                    }
                } else if (var9 > 346388596) {
                    if (var9 == 353767430) {
                        return var6;
                    }

                    if (var9 == 530514894) {
                        int var73 = Integer.rotateLeft(-1322363675 ^ var7, 9) - 2029643510;
                        var73 = (int)(8330809217016720207L ^ var7 ^ 630648096291375848L);
                        var2 = mc.field_1724.method_31548().field_7545;
                        var3 = 1.0F;
                        var4 = 0;

                        try {
                            var8 = var7 ^ 1473435728 ^ 545807616 ^ 545807616;
                        } catch (NoSuchElementException var16) {
                            var8 = Integer.reverse(Integer.reverse(var7 ^ 1473435728));
                        }
                        continue;
                    }

                    if (var9 == 698287016) {
                        int var70 = (Integer.rotateLeft(-250518979 ^ var7, 17) - 897090718) * -250518979;
                        var70 = (int)(3721042018178493263L ^ var7 ^ 7309486343681854102L);
                        var3 = var5;
                        var2 = var4;
                        var8 = (int)(var7 ^ -1886418610 ^ -8385358372554215355L ^ -8385358372554215355L);
                        var70 = (Integer.rotateRight(1017423347 ^ var7, 10) + 1548597160) * 1017423347;
                        var8 = (var7 ^ 1710361910) + 400553106 - 400553106;
                        var9 += 2;
                        continue;
                    }
                } else {
                    if (var9 == 277102257) {
                        int var76 = (Integer.rotateRight(-739016033 ^ var7, 13) - -1361416068) * -739016033;
                        var8 = var7 ^ 681201293;
                        var76 = (Integer.rotateRight(-446052866 ^ var7, 15) - -869492483) * -446052865;
                        var76 = (int)(3465679318368089001L ^ var7 ^ -2556912309935682080L);
                        var8 = var7 ^ 530514894 ^ -887121087 ^ -887121087;
                        var9 += 2;
                        continue;
                    }

                    if (var9 == 346388596) {
                        int var75 = Integer.rotateLeft(-890350996 ^ var7, 12) - -1757832625;

                        try {
                            var9--;
                            if ((-2389100750781874897L ^ var7 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var8 = Integer.reverse(Integer.reverse(var7 ^ 530514894));
                        } catch (ArithmeticException var15) {
                            var8 = var7 ^ 530514894 ^ -1729367519 ^ -1729367519;
                        }
                        continue;
                    }
                }
            } else if (var9 > -1707822133) {
                if (var9 > -1066180937) {
                    if (var9 == -959218725) {
                        int var85 = (Integer.rotateRight(-1091544813 ^ var7, 10) + 595093640) * -1091544813;
                        var8 = var7 ^ 918823146 ^ -1851666019 ^ -1851666019;
                        var85 = Integer.rotateLeft(-7575320 ^ var7, 18) + -161590445;
                        var8 = (var7 ^ 530514894) + 1481996694 - 1481996694;
                        var9 += 4;
                        continue;
                    }

                    if (var9 == -702236908) {
                        int var83 = Integer.rotateRight(67886438 ^ var7, 3) - -2117243243;
                        var5 = mc.field_1724.method_31548().method_5438(var4).method_7924(var1);
                        if (var5 > var3) {
                            var83 = (int)(-2006315915750369931L ^ var7 ^ -5049907051446377087L);
                            var8 = var7 ^ 698287016 ^ -892465447 ^ -892465447;
                        } else {
                            try {
                                var9++;
                                if ((5857331338342912217L ^ var7 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var8 = Integer.reverse(Integer.reverse(var7 ^ 1710361910));
                            } catch (ArithmeticException var19) {
                                var8 = (int)(var7 ^ 1710361910 ^ -8519518649947230495L ^ -8519518649947230495L);
                            }
                        }
                        continue;
                    }

                    int var79 = Integer.rotateRight(575958503 ^ var7, 7) - 748088884;
                    if (var9 == 157096035) {
                        var79 = (Integer.rotateLeft(-1441721544 ^ var7, 8) + -1670450429) * -1441721543;
                        var8 = (int)(var7 ^ -803856319 ^ 1343146450989764968L ^ 1343146450989764968L);
                        var79 = Integer.rotateLeft(-972816668 ^ var7, 11) - -19301161;
                        var79 = (int)(332181767939498603L ^ var7 ^ -5301474010805984023L);
                        var8 = var7 ^ 530514894 ^ 1187031080 ^ 1187031080;
                        var9--;
                        continue;
                    }
                } else {
                    if (var9 == -1542952207) {
                        int var92 = (Integer.rotateRight(1024435314 ^ var7, 10) + 1765968137) * 1024435315;
                        var8 = (var7 ^ 2078383224) + 1480756237 - 1480756237;
                        var92 = Integer.rotateLeft(1021258604 ^ var7, 10) - 1667490127;
                        var8 = (int)(var7 ^ 530514894 ^ 4288218224602648306L ^ 4288218224602648306L);
                        var9++;
                        continue;
                    }

                    if (var9 == -1414898580) {
                        int var89 = Integer.rotateRight(1554525095 ^ var7, 14) - 1018882164;
                        var8 = (var7 ^ -1813457894) + -681196932 - -681196932;
                        var89 = (Integer.rotateLeft(-37490599 ^ var7, 18) + -1088964094) * -37490599;
                        var89 = (int)(4571538881015769935L ^ var7 ^ 4735679156639617843L);

                        try {
                            if ((3565810079601060853L ^ var7 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var8 = var7 ^ 530514894;
                        } catch (ArithmeticException var14) {
                            var8 = var7 ^ 530514894;
                        }

                        var9 += 4;
                        continue;
                    }

                    if (var9 == -1066180937) {
                        int var87 = Integer.rotateRight(-1854104734 ^ var7, 5) + -1569427431;
                        var8 = (var7 ^ 26209410) + 567780983 - 567780983;
                        var87 = (Integer.rotateRight(1240069363 ^ var7, 12) + -139310936) * 1240069363;
                        var8 = (var7 ^ 530514894) + 705681781 - 705681781;
                        var9 -= 5;
                        continue;
                    }
                }
            } else if (var9 > -1890919275) {
                if (var9 == -1783867713) {
                    int var102 = (Integer.rotateRight(1717127231 ^ var7, 15) - 1764581084) * 1717127231;
                    var102 = (int)(6215527219515190412L ^ var7 ^ 528778511289090386L);
                    var8 = (var7 ^ -314588538) + 878018258 - 878018258;
                    var102 = (int)(-658019854197938391L ^ var7 ^ -9103091569175281555L);
                    var8 = (var7 ^ 530514894) + 1511716760 - 1511716760;
                    var9 -= 5;
                    continue;
                }

                if (var9 == -1736691605) {
                    int var99 = (Integer.rotateLeft(-2110854895 ^ var7, 3) + -938747830) * -2110854895;
                    var99 = (int)(4655674369766648655L ^ var7 ^ 8298026461889637609L);
                    var8 = var7 ^ 1695272706 ^ -522694575 ^ -522694575;
                    var99 = (Integer.rotateRight(1248195827 ^ var7, 12) + 112609448) * 1248195827;

                    try {
                        if ((9058523126394301L ^ var7 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var8 = Integer.reverse(Integer.reverse(var7 ^ 530514894));
                    } catch (IllegalStateException var10) {
                        var8 = var7 ^ 530514894 ^ 86277545 ^ 86277545;
                    }
                    continue;
                }

                int var94 = Integer.rotateLeft(1955980205 ^ var7, 17) - 579088686;
                var94 = (int)(-5321199153176057009L ^ var7 ^ 7372536738464973215L);
                if (var9 == -1707822133) {
                    var94 = Integer.rotateLeft(-289607155 ^ var7, 16) - -314642738;
                    var94 = (int)(3174576149239229263L ^ var7 ^ 4976621736703948237L);
                    var94 = (int)(-1762605635405267623L ^ var7 ^ 1330252464390431426L);
                    var8 = Integer.reverse(Integer.reverse(var7 ^ 530514894));
                    var9 += 2;
                    continue;
                }
            } else {
                if (var9 == -2029228311) {
                    int var110 = (Integer.rotateLeft(491248213 ^ var7, 6) - -1877930106) * 491248213;
                    var110 = (int)(-2308811243263825073L ^ var7 ^ 1558389619529617979L);
                    var2 = mc.field_1724.method_31548().field_7545;
                    var3 = 1.0F;
                    var4 = 0;
                    var110 = (int)(-1884367098926382293L ^ var7 ^ 4127048426316654179L);
                    var8 = var7 ^ 1473435728 ^ -2105959586 ^ -2105959586;
                    var9 += 2;
                    continue;
                }

                if (var9 == -1890919275) {
                    int var107 = Integer.rotateRight(791128394 ^ var7, 8) + -1171579087;
                    var6 = var2;
                    var107 = (int)(-6718845703319333809L ^ var7 ^ 5164605437910771794L);
                    var8 = (var7 ^ -1348949013) + 1109065200 - 1109065200;
                    var107 = (int)(1106125636049809626L ^ var7 ^ -8953340963551202462L);
                    var8 = Integer.reverse(Integer.reverse(var7 ^ 353767430));
                    continue;
                }

                int var105 = Integer.rotateLeft(1571610764 ^ var7, 14) - 1548537903;
            }

            int var106 = (Integer.rotateRight(-1903116993 ^ var7, 4) - 1206159836) * -1903116993;
            var8 = var7 ^ 530514894 ^ 1399291983 ^ 1399291983;
        }
    }

    private static boolean id_8688(Cls_214 var0) {
        int var1 = -929407283;
        var1 = Integer.rotateLeft(var1 * 1442940873, 7) ^ -1569256441;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -475037689;
        if ((var2 ^ var1) != -475037689) {
            int var10000 = (724950730 ^ var1) - 734887636;
        }

        return var0.id_0179();
    }

    private void id_0055() {
        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            class_2338 var1 = mc.field_1724.method_24515().method_10086(2);
            boolean var2 = false;

            for (int var3 = 0; var3 <= 10; var3++) {
                class_2680 var4 = mc.field_1687.method_8320(var1.method_10086(var3));
                if (var4.method_26204() instanceof class_2533) {
                    var2 = true;
                    break;
                }
            }

            if (!var2 && this.id_8689()) {
                var2 = true;
            }

            if (var2) {
                class_2338 var14 = null;

                for (int var15 = 0; var15 <= 10; var15++) {
                    class_2338 var5 = var1.method_10086(var15);
                    if (mc.field_1687.method_8320(var5).method_26215()) {
                        var14 = var5;
                        break;
                    }
                }

                if (var14 != null) {
                    int var16 = -1;

                    for (int var17 = 0; var17 < 9; var17++) {
                        if (mc.field_1724.method_31548().method_5438(var17).method_31574(class_1802.field_8281)) {
                            var16 = var17;
                            break;
                        }
                    }

                    if (var16 != -1) {
                        id_2777 var18 = id_0306.id_3494(var14, var16, Cls_130.id_2672, id_3493.id_8690, 4.5F, 4.5F, new ArrayList(), this.id_8665.id_0179());
                        if (var18 != null) {
                            Cls_356 var6 = new Cls_356(var18.yaw(), var18.pitch());
                            Cls_767.id_6267().id_7489(var6, Cls_642.id_1846, Cls_084.id_1721, this);
                            Cls_767.id_6267().id_8683();
                            Cls_356 var7 = Cls_767.id_6267().id_8041();
                            float var8 = Math.abs(class_3532.method_15393(var7.id_4529() - var6.id_4529()));
                            float var9 = Math.abs(class_3532.method_15393(var7.id_6263() - var6.id_6263()));
                            boolean var10 = var8 < 3.0F && var9 < 3.0F;
                            if (var10) {
                                int var11 = mc.field_1724.method_31548().field_7545;
                                mc.field_1724.method_31548().field_7545 = var16;

                                try {
                                    mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, var18.hitResult());
                                    mc.field_1724.method_6104(class_1268.field_5808);
                                } catch (Exception var13) {
                                }

                                if (this.FlameHandsModule.id_0179()) {
                                    mc.field_1724.method_31548().field_7545 = var11;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static class_2248 id_2104(class_2680 var0) {
        int var1 = Cls_820.id_8691(-1644358552);
        int var2 = var1 ^ -918346901;
        if ((var2 ^ var1) != -918346901) {
            int var10000 = Integer.rotateRight(1421752067 ^ var1, 13) + 1197885592;
        }

        return var0.method_26204();
    }

    private static CallSite id_0866(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1617897587;
            var15 = Integer.rotateLeft(var15 * -810990287, 21) ^ -585401975;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 5);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 6);
            int var16 = var15 ^ -315231927;
            if ((var16 ^ var15) != -315231927) {
                int var10000 = (-1923425990 ^ var15) - 821388864;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_8676 ^ var1.hashCode() ^ var5 + id_8677 + var8 * 1010955761) + id_8676) ^ id_8677);
            }

            String[] var9 = id_8692(new String(var7));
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

    private static boolean id_6683(Cls_214 var0) {
        int var1 = Cls_820.id_8691(564959563);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1157612628;
        if ((var2 ^ var1) != -1157612628) {
            int var10000 = Integer.rotateRight(-1699962137 ^ var1, 6) - -1085974220;
        }

        return var0.id_0179();
    }

    private static CallSite korvumpx88n2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ by69h1ae1ji ^ var1.hashCode()) + var5 + i3m9a4e2j28 + var8 ^ by69h1ae1ji, 10) + i3m9a4e2j28
                );
            }

            String[] var9 = tsp5682lvmw(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] tsp5682lvmw(String var0) {
        return var0.split("\b\u0012", -1);
    }

    private long id_7252() {
        int var1 = 1994717789;
        var1 = Integer.rotateLeft(var1 * 2133738687, 19) ^ 1662732740;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ -490770963;
        if ((var2 ^ var1) != -490770963) {
            int var10000 = (-1805936720 ^ var1) - 1657440886;
        }

        return this.id_8671;
    }

    private void id_8674(Cls_024 var1) {
        int var2 = Cls_820.id_8691(-504916303);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 13);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1770989383;
        if ((var3 ^ var2) != 1770989383) {
            int var10000 = (Integer.rotateRight(-2006404618 ^ var2, 4) - -1995756539) * -2006404617;
        }

        this.id_3069();
    }

    private Cls_408 Cls_520() {
        int var19 = Cls_820.id_8691(-504363995);
        var19 = System.identityHashCode(this) ^ var19;
        int var20 = var19 ^ -7328623;
        if ((var20 ^ var19) != -7328623) {
            int var10000 = (Integer.rotateLeft(509618356 ^ var19, 6) - -1308455673) * 509618357;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            ArrayList<Cls_408> var1 = new ArrayList<>();
            class_2338 var2 = mc.field_1724.method_24515();
            int var3 = (int)id_5794(this.id_8664.id_0175());
            class_243 var4 = mc.field_1724.method_33571();
            double var5 = Cls_249(this.id_8664);
            double var7 = var5 * var5;

            for (int var9 = -var3; var9 <= var3; var9++) {
                for (int var10 = -var3; var10 <= var3; var10++) {
                    for (int var11 = -var3; var11 <= var3; var11++) {
                        class_2338 var12 = var2.method_10069(var9, var10, var11);
                        class_2680 var13 = mc.field_1687.method_8320(var12);
                        if (!var13.method_26215()) {
                            class_2248 var14 = id_2104(var13);
                            byte var15 = -1;
                            if (var14 instanceof class_2185) {
                                var15 = 0;
                            } else if (var14 instanceof class_2478) {
                                var15 = 1;
                            } else if (var14 instanceof class_2401) {
                                var15 = 2;
                            } else if (var14 instanceof class_2354) {
                                var15 = 3;
                            }

                            if (var15 != -1) {
                                class_243 var16 = id_8693(var12);
                                double var17 = var4.method_1025(var16);
                                if (var17 <= var7 && (this.id_8665.id_0179() || id_8694(this, var12))) {
                                    var1.add(new Cls_408(var12, var15, var17));
                                }
                            }
                        }
                    }
                }
            }

            for (class_1297 var22 : mc.field_1687.method_18112()) {
                if (var22 != null && id_8695(var22)) {
                    byte var23 = -1;
                    boolean var24 = var22 instanceof class_1688;
                    boolean var25 = var22 instanceof class_1531;
                    if (var24 && this.id_8666.id_0179() || var25 && this.Cls_592.id_0179()) {
                        if (this.id_8680(var22)) {
                            var23 = -1;
                        }
                    } else if (var22 instanceof class_1534) {
                        var23 = 4;
                    } else if (var22 instanceof class_1533) {
                        var23 = 5;
                    }

                    if (var23 != 653022803 - -1494460845 && var23 != -1) {
                        class_243 var27 = var22.method_5829().method_1005();
                        double var29 = var4.method_1025(var27);
                        if (var29 <= var7 && (id_8688(this.id_8665) || this.id_8696(var22))) {
                            var1.add(new Cls_408(var22, var23, var29));
                        }
                    } else if ((var24 && id_6683(this.id_8666) || var25 && id_3144(this.Cls_592)) && this.id_8680(var22)) {
                        class_243 var26 = id_8697(var22.method_5829());
                        double var28 = var4.method_1025(var26);
                        if (var28 <= var7) {
                            var1.add(new Cls_408(var22, -1, var28));
                        }
                    }
                }
            }

            if (var1.isEmpty()) {
                return null;
            }

            var1.sort(TrapEscaperModule::id_3451);
            return (Cls_408)var1.get(0);
        } else {
            return null;
        }
    }

    private int id_8687() {
        int var6 = 1169785790;
        var6 = Integer.rotateLeft(var6 * -1580898877, 21) ^ -796375639;
        var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 13);
        int var7 = var6 ^ 1081094702;
        if ((var7 ^ var6) != 1081094702) {
            int var10000 = (97104272 ^ var6) - -1766306855;
        }

        if (mc.field_1724 == null) {
            return -1;
        }

        int var1 = -1;
        int var2 = -1;

        for (int var3 = 0; var3 < 934429756 - 934429747; var3++) {
            class_1799 var4 = id_8698(mc.field_1724).method_5438(var3);
            if (var4.method_7909() instanceof class_1829) {
                int var5 = Cls_350(id_8699(var4));
                if (var5 > var2) {
                    var2 = var5;
                    var1 = var3;
                }
            }
        }

        return var1;
    }

    private static int Cls_350(class_1792 var0) {
        byte var1 = 0;
        int var4 = 0;
        int var2 = -2036203657;
        var2 = Integer.rotateLeft(var2 * 1322117111, 17) ^ -1827944707;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 18);
        int var3 = Integer.rotateLeft(var2 ^ -1454229690, 26) + -496185270 - -496185270;

        while (true) {
            var4 = Integer.rotateRight(var3, 26) ^ var2;
            if (var4 > -473332990) {
                if (var4 > 414681341) {
                    if (var4 > 772427319) {
                        if (var4 > 1974421429) {
                            if (var4 == 1991862707) {
                                int var60 = Integer.rotateRight(-1839561114 ^ var2, 5) - -1118575211;
                                var1 = 4;

                                try {
                                    var4 -= 4;
                                    if ((158985405458889761L ^ var2 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var3 = Integer.rotateLeft(var2 ^ 1020381950, 26) + -383948167 - -383948167;
                                } catch (IllegalStateException var13) {
                                    var3 = Integer.rotateLeft(var2 ^ 1020381950, 26) + 995468418 - 995468418;
                                }

                                var4 += 2;
                                continue;
                            }

                            if (var4 == 2037225604) {
                                int var56 = Integer.rotateLeft(1352167177 ^ var2, 13) + -959245998;
                                var56 = (int)(-7914300965399499953L ^ var2 ^ 9158213990717360516L);
                                var56 = (int)(4620902611043088436L ^ var2 ^ -9110028365119672944L);
                                var3 = (int)(Integer.rotateLeft(var2 ^ 478827270, 26) ^ -7564058473975033958L ^ -7564058473975033958L);
                                var56 = (int)(1881689154801877948L ^ var2 ^ -3903794162358576661L);
                                var3 = Integer.rotateLeft(var2 ^ -1454229690, 26) + 234851192 - 234851192;
                                var4 -= 4;
                                continue;
                            }

                            int var10000 = (Integer.rotateRight(286486079 ^ var2, 5) - 364378332) * 286486079;
                        } else {
                            if (var4 == 1020381950) {
                                return var1;
                            }

                            if (var4 == 1974421429) {
                                int var61 = (Integer.rotateLeft(1369472916 ^ var2, 13) - -422768089) * 1369472917;

                                try {
                                    var4 -= 2;
                                    var3 = (int)(Integer.rotateLeft(var2 ^ -1454229690, 26) ^ -6888085874662026573L ^ -6888085874662026573L);
                                } catch (UnsupportedOperationException var6) {
                                    var3 = Integer.rotateLeft(var2 ^ -1454229690, 26) ^ 1498689631 ^ 1498689631;
                                }
                                continue;
                            }
                        }
                    } else {
                        if (var4 == 418706104) {
                            int var68 = Integer.rotateRight(-248764818 ^ var2, 17) - 951469709;
                            var1 = 3;
                            var68 = (int)(4911800078573495143L ^ var2 ^ -8269916766714911355L);
                            var3 = Integer.rotateLeft(var2 ^ 1020381950, 26);
                            var4 -= 3;
                            continue;
                        }

                        if (var4 == 453501051) {
                            int var66 = (Integer.rotateRight(-1614350702 ^ var2, 6) + 1567980265) * -1614350701;
                            var3 = (int)(Integer.rotateLeft(var2 ^ 65580686, 26) ^ 6775765647001504397L ^ 6775765647001504397L);
                            var66 = (Integer.rotateLeft(1159614872 ^ var2, 11) + 1661567139) * 1159614873;

                            try {
                                var4 -= 2;
                                if ((-7194540306755704577L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ -1454229690, 26);
                            } catch (UnsupportedOperationException var8) {
                                var3 = Integer.rotateLeft(var2 ^ -1454229690, 26);
                            }

                            var4 -= 4;
                            continue;
                        }

                        int var62 = (Integer.rotateLeft(-1040773252 ^ var2, 11) - -2125955265) * -1040773251;
                        if (var4 == 772427319) {
                            var62 = (Integer.rotateRight(-16135881 ^ var2, 18) - -426967836) * -16135881;
                            var62 = (int)(6311653465415328032L ^ var2 ^ 267245443931898623L);
                            var3 = Integer.rotateLeft(var2 ^ 2121561681, 26) ^ -15414034 ^ -15414034;
                            var62 = (int)(-1988641458529330171L ^ var2 ^ 2824497825724523804L);
                            var3 = Integer.rotateLeft(var2 ^ -1454229690, 26);
                            continue;
                        }
                    }
                } else if (var4 > -179655635) {
                    if (var4 == -143513828) {
                        int var76 = Integer.rotateRight(-295857430 ^ var2, 16) + -508401263;
                        var76 = (int)(-2941037679395899406L ^ var2 ^ 6255778681977963407L);
                        var3 = Integer.rotateLeft(var2 ^ -1454229690, 26) ^ 2049328475 ^ 2049328475;
                        continue;
                    }

                    if (var4 == -11063959) {
                        int var74 = (Integer.rotateLeft(-1845649828 ^ var2, 5) - -1307325345) * -1845649827;
                        if (var0 != class_1802.field_8528) {
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1836911639, 26)));
                            var4++;
                        } else {
                            var74 = (int)(4539102435573635753L ^ var2 ^ -4734529746145783763L);
                            var3 = Integer.rotateLeft(var2 ^ -179655635, 26) + -1146137366 - -1146137366;
                            var4++;
                        }
                        continue;
                    }

                    int var70 = Integer.rotateLeft(-1496221652 ^ var2, 7) - 935013519;
                    if (var4 == 414681341) {
                        var70 = Integer.rotateRight(-92053182 ^ var2, 18) + 1514563129;
                        if (var0 != class_1802.field_8802) {
                            var70 = (int)(-7498402996860278908L ^ var2 ^ 6419729973026652721L);
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1452532153, 26) ^ -3300973927536158038L ^ -3300973927536158038L);
                            var70 = (int)(-2327585741974697285L ^ var2 ^ 9170417464915268276L);
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1376000647, 26) ^ 3411948181432546937L ^ 3411948181432546937L);
                            var4++;
                        } else {
                            var3 = Integer.rotateLeft(var2 ^ 1991862707, 26) + 161810776 - 161810776;
                            var4 += 5;
                        }
                        continue;
                    }
                } else {
                    if (var4 == -433596765) {
                        int var83 = (Integer.rotateLeft(861888444 ^ var2, 9) - 1021982463) * 861888445;

                        try {
                            var4 += 5;
                            if ((2330721264343851963L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -1454229690, 26) ^ -503044361 ^ -503044361;
                        } catch (NoSuchElementException var7) {
                            var3 = Integer.rotateLeft(var2 ^ -1454229690, 26) + 751042370 - 751042370;
                        }

                        var4 += 2;
                        continue;
                    }

                    if (var4 == -249517038) {
                        int var79 = (Integer.rotateRight(1388214450 ^ var2, 13) + 158219465) * 1388214451;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 667027243, 26)));
                        var79 = (Integer.rotateLeft(146055612 ^ var2, 4) - 306001151) * 146055613;
                        var79 = (int)(-5863830188122861573L ^ var2 ^ 465779242765971695L);
                        var3 = Integer.rotateLeft(var2 ^ 499293434, 26) ^ -1028860276 ^ -1028860276;
                        var79 = (int)(-8909393502033033671L ^ var2 ^ 1067488319259321703L);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1454229690, 26)));
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == -179655635) {
                        int var78 = (Integer.rotateLeft(-736021384 ^ var2, 13) + -1268581949) * -736021383;
                        var1 = 2;

                        try {
                            if ((-924961321999959651L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ 1020381950, 26) ^ -318844209 ^ -318844209;
                        } catch (ArithmeticException var11) {
                            var3 = Integer.rotateLeft(var2 ^ 1020381950, 26) ^ 119686886 ^ 119686886;
                        }

                        var4--;
                        continue;
                    }
                }
            } else if (var4 > -1376000647) {
                if (var4 > -1068811792) {
                    if (var4 == -932668434) {
                        int var89 = Integer.rotateLeft(-1598630139 ^ var2, 7) - 2055317718;
                        var89 = (int)(7062903397717175119L ^ var2 ^ 1081008059028433369L);
                        if (var0 != class_1802.field_8528) {
                            try {
                                var3 = Integer.rotateLeft(var2 ^ -1836911639, 26) + -865055508 - -865055508;
                            } catch (ArithmeticException var15) {
                                var3 = (int)(Integer.rotateLeft(var2 ^ -1836911639, 26) ^ -1584071423554744835L ^ -1584071423554744835L);
                            }

                            var4 -= 4;
                        } else {
                            var89 = (int)(-1876831294920127276L ^ var2 ^ -5569851759044696519L);
                            var3 = Integer.rotateLeft(var2 ^ -179655635, 26);
                            var4 += 5;
                        }
                        continue;
                    }

                    if (var4 == -812449507) {
                        int var85 = Integer.rotateLeft(-1513173427 ^ var2, 7) - 409508494;
                        var85 = (int)(7456941117839567695L ^ var2 ^ 4436189781419451177L);
                        var85 = (int)(-6094286887061511730L ^ var2 ^ -9094387835074839800L);
                        var3 = Integer.rotateLeft(var2 ^ -675775764, 26) + 356295267 - 356295267;
                        var85 = (int)(7712656788066568754L ^ var2 ^ 5010451256016337856L);
                        var3 = Integer.rotateLeft(var2 ^ -1454229690, 26);
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == -473332990) {
                        int var84 = (Integer.rotateRight(-1574715010 ^ var2, 7) - -1498280579) * -1574715009;
                        var3 = Integer.rotateLeft(var2 ^ -1454229690, 26) + -680588645 - -680588645;
                        continue;
                    }
                } else {
                    if (var4 == -1256611383) {
                        int var95 = Integer.rotateRight(-722749554 ^ var2, 13) - -857155219;
                        var1 = 0;

                        try {
                            var4 -= 5;
                            if ((5789359608511455995L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ 1020381950, 26) + 1987225322 - 1987225322;
                        } catch (UnsupportedOperationException var14) {
                            var3 = Integer.rotateLeft(var2 ^ 1020381950, 26);
                        }

                        var4 += 5;
                        continue;
                    }

                    if (var4 == -1155024667) {
                        int var93 = (Integer.rotateRight(1237299186 ^ var2, 12) + -225186423) * 1237299187;
                        var1 = 5;
                        var3 = Integer.rotateLeft(var2 ^ 1020381950, 26) + 1419902133 - 1419902133;
                        var93 = (Integer.rotateRight(-714522637 ^ var2, 13) + -602120792) * -714522637;
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == -1068811792) {
                        int var92 = Integer.rotateLeft(-442410972 ^ var2, 15) - -756593769;

                        try {
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1454229690, 26) ^ 1022450137473641476L ^ 1022450137473641476L);
                        } catch (UnsupportedOperationException var5) {
                            var3 = Integer.rotateLeft(var2 ^ -1454229690, 26);
                        }

                        var4 -= 5;
                        continue;
                    }
                }
            } else if (var4 > -1695946288) {
                if (var4 == -1454229690) {
                    int var103 = (Integer.rotateRight(-1860940417 ^ var2, 5) - -1781333604) * -1860940417;
                    if (var0 == class_1802.field_22022) {
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1983250816, 26)));
                        var103 = Integer.rotateRight(282123051 ^ var2, 5) + 229124464;
                        var3 = Integer.rotateLeft(var2 ^ -1155024667, 26);
                        var4 += 4;
                    } else {
                        var3 = Integer.rotateLeft(var2 ^ -148625497, 26) + -942549746 - -942549746;
                        var103 = (Integer.rotateRight(-991738658 ^ var2, 11) - -605882851) * -991738657;
                        var3 = Integer.rotateLeft(var2 ^ 414681341, 26) ^ 1372372020 ^ 1372372020;
                    }
                    continue;
                }

                if (var4 == -1438405287) {
                    int var101 = Integer.rotateRight(1342512911 ^ var2, 13) - -1258528244;
                    var3 = Integer.rotateLeft(var2 ^ -708295559, 26) + -1248146478 - -1248146478;
                    var101 = (Integer.rotateRight(-908051201 ^ var2, 12) - 1988428316) * -908051201;
                    var3 = Integer.rotateLeft(var2 ^ -1454229690, 26);
                    var4 -= 2;
                    continue;
                }

                int var96 = Integer.rotateRight(-807452025 ^ var2, 12) - 812035476;
                if (var4 == -1376000647) {
                    var96 = (Integer.rotateLeft(-37278219 ^ var2, 18) - -1082380314) * -37278219;
                    var96 = (int)(4572705892349569871L ^ var2 ^ -369151020984839366L);
                    if (var0 == class_1802.field_8371) {
                        var3 = Integer.rotateLeft(var2 ^ -1760546055, 26) + 1760214780 - 1760214780;
                        var96 = (Integer.rotateLeft(-1529842987 ^ var2, 7) - -107247866) * -1529842987;
                        var96 = (int)(7377702029245082447L ^ var2 ^ 4945096539312316692L);
                        var3 = Integer.rotateLeft(var2 ^ 418706104, 26);
                        var4 -= 2;
                    } else {
                        try {
                            var4 += 2;
                            if ((-2462185833351903141L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -932668434, 26) ^ -117159724 ^ -117159724;
                        } catch (UnsupportedOperationException var9) {
                            var3 = Integer.rotateLeft(var2 ^ -932668434, 26) + -48732548 - -48732548;
                        }

                        var4--;
                    }
                    continue;
                }
            } else {
                if (var4 == -1941090768) {
                    int var112 = (Integer.rotateRight(-439072614 ^ var2, 15) + -653104671) * -439072613;
                    var1 = 1;

                    try {
                        var4 -= 2;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1020381950, 26)));
                    } catch (UnsupportedOperationException var12) {
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1020381950, 26)));
                    }

                    var4 -= 3;
                    continue;
                }

                if (var4 == -1836911639) {
                    int var110 = Integer.rotateRight(1364078694 ^ var2, 13) - -589988971;
                    if (var0 == class_1802.field_8845) {
                        try {
                            var4 -= 2;
                            if ((-7529760807709739099L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -1941090768, 26) ^ 1695572114 ^ 1695572114;
                        } catch (IllegalArgumentException var10) {
                            var3 = Integer.rotateLeft(var2 ^ -1941090768, 26);
                        }

                        var4 += 5;
                    } else {
                        var3 = Integer.rotateLeft(var2 ^ -1256611383, 26) ^ -1748883787 ^ -1748883787;
                        var110 = (Integer.rotateLeft(-1517887372 ^ var2, 7) - 263376199) * -1517887371;
                    }
                    continue;
                }

                if (var4 == -1695946288) {
                    int var107 = Integer.rotateLeft(-1319414548 ^ var2, 9) - 2121066447;
                    var3 = Integer.rotateLeft(var2 ^ -210436460, 26);
                    var107 = Integer.rotateRight(824964079 ^ var2, 9) - -122672852;
                    var3 = Integer.rotateLeft(var2 ^ 355509311, 26) + 1874953793 - 1874953793;
                    var107 = (Integer.rotateLeft(-1220218540 ^ var2, 9) - 901175399) * -1220218539;
                    var3 = Integer.rotateLeft(var2 ^ -1454229690, 26) ^ -1306055469 ^ -1306055469;
                    continue;
                }
            }

            int var106 = Integer.rotateLeft(1272620836 ^ var2, 12) - 869784727;
            var3 = Integer.rotateLeft(var2 ^ -1454229690, 26) ^ -1066176283 ^ -1066176283;
        }
    }

    private boolean id_8696(class_1297 var1) {
        int var4 = 1085822597;
        var4 = Integer.rotateLeft(var4 * 612062517, 6) ^ -420534426;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 29);
        int var5 = var4 ^ -266372146;
        if ((var5 ^ var4) != -266372146) {
            int var10000 = (-1331221173 ^ var4) - 690069286;
        }

        if (mc.field_1687 != null && mc.field_1724 != null) {
            class_243 var2 = id_8700(id_6758(var1));
            class_3965 var3 = id_8701(mc.field_1687, new class_3959(id_5561(mc.field_1724), var2, class_3960.field_17558, class_242.field_1348, mc.field_1724));
            return var3 == null || var3.method_17783() == class_240.field_1333;
        } else {
            return false;
        }
    }

    private int id_8682() {
        int var1 = 0;
        int var2 = 0;
        int var5 = 0;
        int var3 = -574343322;
        var3 = Integer.rotateLeft(var3 * -1398394551, 16) ^ 1876836290;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 7);
        int var4 = (int)(30592043 * -361613761 + -2058911982 ^ var3 ^ -7869103456351286379L ^ -7869103456351286379L);

        while (true) {
            var5 = ((var4 ^ var3) - -2058911982) * -1964328513;
            if (var5 > 90739634) {
                if (var5 > 1005455820) {
                    if (var5 > 1737788585) {
                        if (var5 == 1942767251) {
                            int var55 = Integer.rotateLeft(-1973324440 ^ var3, 4) + -970271021;
                            if (var1 >= (-1590566562 ^ -1590566569)) {
                                var4 = 1737788585 * -361613761 + -2058911982 ^ var3 ^ 1934541688 ^ 1934541688;
                                var5 += 2;
                            } else {
                                var55 = (int)(3161951871411080746L ^ var3 ^ -467789290475881966L);
                                var4 = (int)(-1364359177 * -361613761 + -2058911982 ^ var3 ^ 8411232133315892923L ^ 8411232133315892923L);
                            }
                            continue;
                        }

                        if (var5 == 2021115985) {
                            int var52 = (Integer.rotateLeft(454098289 ^ var3, 6) + 1265389546) * 454098289;
                            var52 = (int)(-2764555634701178033L ^ var3 ^ 6622687400507743893L);
                            var4 = (int)(246354077 * -361613761 + -2058911982 ^ var3 ^ 7079367259829974316L ^ 7079367259829974316L);
                            var52 = Integer.rotateRight(-2039670866 ^ var3, 3) - 1267957069;

                            try {
                                var5 -= 2;
                                if ((86313903202436499L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ -1766018333 ^ -1766018333;
                            } catch (UnsupportedOperationException var10) {
                                var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ 42119805 ^ 42119805;
                            }

                            var5 -= 5;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-235204334 ^ var3, 17) + 1371844713) * -235204333;
                        if (var5 == 2118853161) {
                            var10000 = (Integer.rotateRight(-295903109 ^ var3, 16) + -509817312) * -295903109;
                            var4 = -903048387 * -361613761 + -2058911982 ^ var3;
                            var10000 = (Integer.rotateRight(1815589367 ^ var3, 16) - 521940004) * 1815589367;
                            var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ 1241129187 ^ 1241129187;
                            var5 += 5;
                            continue;
                        }
                    } else {
                        if (var5 == 1707722130) {
                            int var61 = Integer.rotateLeft(-999563007 ^ var3, 11) + -848437670;
                            var61 = (int)(493512753958677327L ^ var3 ^ 7136097758028079203L);

                            try {
                                var5 -= 2;
                                var4 = Integer.reverse(Integer.reverse(30592043 * -361613761 + -2058911982 ^ var3));
                            } catch (UnsupportedOperationException var13) {
                                var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ -1177863756 ^ -1177863756;
                            }

                            var5 -= 5;
                            continue;
                        }

                        if (var5 == 1737788585) {
                            int var57 = Integer.rotateLeft(715822089 ^ var3, 8) + 788892754;
                            var57 = (int)(-1722562861788239025L ^ var3 ^ -8567954142612914719L);
                            var2 = -1;
                            var57 = (int)(-8730936530701982487L ^ var3 ^ 830767613590413435L);
                            var4 = 2118734250 * -361613761 + -2058911982 ^ var3 ^ -744852381 ^ -744852381;
                            var57 = (int)(-2058743346388246485L ^ var3 ^ 4817682937387445002L);
                            var4 = 90739634 * -361613761 + -2058911982 ^ var3 ^ 10348765 ^ 10348765;
                            var5++;
                            continue;
                        }
                    }
                } else if (var5 > 515818804) {
                    if (var5 == 607186983) {
                        int var71 = (Integer.rotateLeft(1655120145 ^ var3, 15) + -157638582) * 1655120145;
                        var71 = (int)(-6911460633320559793L ^ var3 ^ -2078267079572001286L);
                        var4 = Integer.reverse(Integer.reverse(-1952327116 * -361613761 + -2058911982 ^ var3));
                        var71 = Integer.rotateRight(1983902755 ^ var3, 17) + 1444687736;

                        try {
                            if ((-841405309332490929L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(Integer.reverse(30592043 * -361613761 + -2058911982 ^ var3));
                        } catch (ArithmeticException var8) {
                            var4 = (30592043 * -361613761 + -2058911982 ^ var3) + 721667129 - 721667129;
                        }

                        var5 -= 2;
                        continue;
                    }

                    if (var5 == 973616288) {
                        int var67 = (Integer.rotateRight(-1767897870 ^ var3, 5) + 1102985353) * -1767897869;
                        if (var1 < (-1590566562 ^ -1590566569)) {
                            var67 = (int)(4099644890268101456L ^ var3 ^ 5183036146959506456L);
                            var4 = (int)(-1364359177 * -361613761 + -2058911982 ^ var3 ^ -3367810126607445167L ^ -3367810126607445167L);
                            var5 -= 3;
                        } else {
                            var67 = (int)(5327110561091084306L ^ var3 ^ -7432823320036033014L);
                            var4 = -649275482 * -361613761 + -2058911982 ^ var3 ^ -532729729 ^ -532729729;
                            var67 = (int)(1420534626284507813L ^ var3 ^ 8943710270219193020L);
                            var4 = Integer.reverse(Integer.reverse(1737788585 * -361613761 + -2058911982 ^ var3));
                            var5 += 3;
                        }
                        continue;
                    }

                    int var63 = (Integer.rotateLeft(-1561321551 ^ var3, 7) + -1083083350) * -1561321551;
                    var63 = (int)(6936301591625788239L ^ var3 ^ -7032226669679514284L);
                    if (var5 == 1005455820) {
                        var63 = (Integer.rotateRight(801998043 ^ var3, 8) + -834619968) * 801998043;
                        var4 = (int)(685884183 * -361613761 + -2058911982 ^ var3 ^ 1264516659143769065L ^ 1264516659143769065L);
                        var63 = Integer.rotateLeft(-1394463264 ^ var3, 8) + -205443749;

                        try {
                            if ((-3625429732522764943L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ -232631246 ^ -232631246;
                        } catch (IllegalArgumentException var12) {
                            var4 = (int)(30592043 * -361613761 + -2058911982 ^ var3 ^ -8346981940659111087L ^ -8346981940659111087L);
                        }

                        var5 -= 3;
                        continue;
                    }
                } else {
                    if (var5 == 120057652) {
                        int var78 = (Integer.rotateRight(1199316342 ^ var3, 11) - -1402654587) * 1199316343;
                        var4 = (-1623194001 * -361613761 + -2058911982 ^ var3) + -530089003 - -530089003;
                        var78 = Integer.rotateLeft(2134213452 ^ var3, 18) - 1809352047;
                        var4 = (int)(30592043 * -361613761 + -2058911982 ^ var3 ^ 1556771647988707809L ^ 1556771647988707809L);
                        var5 -= 3;
                        continue;
                    }

                    if (var5 == 515818804) {
                        int var75 = Integer.rotateRight(-1420659417 ^ var3, 8) - -1017524492;
                        var1++;
                        var4 = (-1733182896 * -361613761 + -2058911982 ^ var3) + 538197812 - 538197812;
                        var75 = Integer.rotateLeft(422970313 ^ var3, 6) + 300422290;
                        var75 = (int)(-2628785018325636273L ^ var3 ^ -6442255118494065960L);
                        var4 = 1942767251 * -361613761 + -2058911982 ^ var3 ^ 1926153584 ^ 1926153584;
                        continue;
                    }

                    int var74 = (Integer.rotateRight(843204055 ^ var3, 9) - 442766404) * 843204055;
                }
            } else if (var5 > -723178798) {
                if (var5 > -604860247) {
                    if (var5 == -557588724) {
                        int var82 = (Integer.rotateLeft(2029847088 ^ var3, 18) + -1426005237) * 2029847089;

                        try {
                            if ((8207466466386442639L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = (30592043 * -361613761 + -2058911982 ^ var3) + 772417196 - 772417196;
                        } catch (NoSuchElementException var7) {
                            var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ -1931402661 ^ -1931402661;
                        }

                        var5 += 4;
                        continue;
                    }

                    if (var5 == 30592043) {
                        int var81 = (Integer.rotateRight(-1709030566 ^ var3, 6) + -1367095519) * -1709030565;
                        var1 = 0;

                        try {
                            var4 = Integer.reverse(Integer.reverse(1942767251 * -361613761 + -2058911982 ^ var3));
                        } catch (IllegalStateException var15) {
                            var4 = 1942767251 * -361613761 + -2058911982 ^ var3 ^ 1285668195 ^ 1285668195;
                        }

                        var5--;
                        continue;
                    }

                    int var80 = (Integer.rotateLeft(-478022188 ^ var3, 15) - -1860541465) * -478022187;
                    if (var5 == 90739634) {
                        return var2;
                    }
                } else {
                    if (var5 == -707881489) {
                        int var85 = (Integer.rotateLeft(1580514684 ^ var3, 14) - 1824559423) * 1580514685;
                        var4 = (int)(758688915 * -361613761 + -2058911982 ^ var3 ^ -3436825127383903374L ^ -3436825127383903374L);
                        var85 = (Integer.rotateRight(-1990202506 ^ var3, 4) - -1493491067) * -1990202505;
                        var85 = (int)(-7332797682607309430L ^ var3 ^ -6068811090862368344L);
                        var4 = (30592043 * -361613761 + -2058911982 ^ var3) + -324891723 - -324891723;
                        var5++;
                        continue;
                    }

                    if (var5 == -604860247) {
                        int var84 = (Integer.rotateRight(1643188923 ^ var3, 15) + -527506464) * 1643188923;
                        var2 = var1;
                        var4 = 90739634 * -361613761 + -2058911982 ^ var3;
                        var5 += 2;
                        continue;
                    }

                    int var83 = (Integer.rotateRight(1631537946 ^ var3, 15) + -888686751) * 1631537947;
                }
            } else if (var5 > -1788634511) {
                if (var5 == -1364359177) {
                    int var93 = Integer.rotateLeft(-1059393628 ^ var3, 11) - 1591780375;
                    if (!id_7569(mc.field_1724.method_31548(), var1).method_31574(class_1802.field_8705)) {
                        var4 = 515818804 * -361613761 + -2058911982 ^ var3;
                        var93 = (Integer.rotateLeft(1114502777 ^ var3, 11) + 263092194) * 1114502777;
                        var93 = (int)(-9160506067299013809L ^ var3 ^ 5618384683604159599L);
                        var5 -= 5;
                    } else {
                        try {
                            var5 -= 4;
                            if ((-1970975631327775737L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(Integer.reverse(-604860247 * -361613761 + -2058911982 ^ var3));
                        } catch (ArithmeticException var14) {
                            var4 = Integer.reverse(Integer.reverse(-604860247 * -361613761 + -2058911982 ^ var3));
                        }

                        var5 -= 3;
                    }
                    continue;
                }

                if (var5 == -742682115) {
                    int var91 = Integer.rotateLeft(-1884195380 ^ var3, 4) - 1792729839;
                    var4 = -1479190273 * -361613761 + -2058911982 ^ var3 ^ -1993408197 ^ -1993408197;
                    var91 = Integer.rotateRight(-52366097 ^ var3, 18) - -1550104532;

                    try {
                        var5 -= 3;
                        if ((8274468833379383305L ^ var3 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var4 = (30592043 * -361613761 + -2058911982 ^ var3) + -784594921 - -784594921;
                    } catch (ArithmeticException var11) {
                        var4 = 30592043 * -361613761 + -2058911982 ^ var3;
                    }

                    var5--;
                    continue;
                }

                if (var5 == -723178798) {
                    int var88 = Integer.rotateRight(-112616530 ^ var3, 18) - 877099341;
                    var4 = Integer.reverse(Integer.reverse(-1900288856 * -361613761 + -2058911982 ^ var3));
                    var88 = Integer.rotateLeft(868232581 ^ var3, 9) - 1218650710;
                    var88 = (int)(-1048630936258417841L ^ var3 ^ -432201415768125644L);

                    try {
                        var5 += 4;
                        if ((-3720886405656709543L ^ var3 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var4 = 30592043 * -361613761 + -2058911982 ^ var3;
                    } catch (NoSuchElementException var9) {
                        var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ -1170821077 ^ -1170821077;
                    }

                    var5 += 3;
                    continue;
                }
            } else {
                if (var5 == -1905003846) {
                    int var100 = (Integer.rotateLeft(1127425844 ^ var3, 11) - 663707271) * 1127425845;

                    try {
                        var5 -= 2;
                        var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ -1975256875 ^ -1975256875;
                    } catch (ArithmeticException var6) {
                        var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ 794435484 ^ 794435484;
                    }

                    var5 += 2;
                    continue;
                }

                if (var5 == -1788634511) {
                    int var97 = Integer.rotateLeft(889341217 ^ var3, 9) + 1873018426;
                    var97 = (int)(-598720244280399025L ^ var3 ^ 3118886890413507248L);
                    var4 = (int)(1681622321 * -361613761 + -2058911982 ^ var3 ^ -4219333049907430212L ^ -4219333049907430212L);
                    var97 = (Integer.rotateRight(281463063 ^ var3, 5) - 208664836) * 281463063;
                    var4 = 30592043 * -361613761 + -2058911982 ^ var3;
                    continue;
                }
            }

            int var96 = (Integer.rotateLeft(-1616732324 ^ var3, 6) - 1494149983) * -1616732323;
            var4 = 30592043 * -361613761 + -2058911982 ^ var3 ^ -1332401308 ^ -1332401308;
        }
    }

    private boolean id_7063(class_2338 var1) {
        int var3 = -33991259;
        var3 = Integer.rotateLeft(var3 * 981867685, 18) ^ -2124357221;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 6);
        int var4 = var3 ^ 670623404;
        if ((var4 ^ var3) != 670623404) {
            int var10000 = (-637422839 ^ var3) + 738603901;
        }

        if (mc.field_1687 != null && mc.field_1724 != null) {
            class_3965 var2 = mc.field_1687
                .method_17742(new class_3959(mc.field_1724.method_33571(), var1.method_46558(), class_3960.field_17558, class_242.field_1348, mc.field_1724));
            return var2 == null || var2.method_17783() == class_240.field_1333 || var2.method_17777().equals(var1);
        } else {
            return false;
        }
    }

    private class_2350 id_8686(class_2338 var1) {
        class_243 var2 = var1.method_46558().method_1020(mc.field_1724.method_33571());
        return class_2350.method_10142(var2.field_1352, var2.field_1351, var2.field_1350).method_10153();
    }

    private int id_8684() {
        int var1 = 0;
        int var2 = 0;
        int var5 = 0;
        int var3 = 1670941117;
        var3 = Integer.rotateLeft(var3 * 1215236623, 5) ^ -1361518166;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = (int)(var3 ^ -1218312076 ^ 4345756252068426419L ^ 4345756252068426419L);

        while (true) {
            var5 = var4 ^ var3;
            if (var5 > -605952956) {
                if (var5 > 296107692) {
                    if (var5 > 961644585) {
                        if (var5 == 1963635370) {
                            int var63 = (Integer.rotateLeft(2108262961 ^ var3, 18) + 1004886826) * 2108262961;
                            var63 = (int)(-4676104153467655345L ^ var3 ^ -5374902006807211033L);
                            var2 = -1;

                            try {
                                var5 -= 4;
                                if ((1275179693928490097L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = Integer.reverse(Integer.reverse(var3 ^ -1453917596));
                            } catch (IllegalArgumentException var12) {
                                var4 = var3 ^ -1453917596;
                            }

                            var5--;
                            continue;
                        }

                        if (var5 == 1994802696) {
                            int var58 = Integer.rotateRight(-333722513 ^ var3, 16) - -1682218836;
                            if (var1 < (-968793922 ^ -968793958)) {
                                var58 = (int)(-4184954036927699562L ^ var3 ^ -2196881822706948599L);
                                var4 = (var3 ^ 1540454205) + 1275966378 - 1275966378;
                                var58 = (int)(3626213543465603051L ^ var3 ^ 3563050199816456564L);
                                var4 = Integer.reverse(Integer.reverse(var3 ^ -1062334491));
                            } else {
                                var58 = (int)(-7619088739310909993L ^ var3 ^ -2080303691813322410L);
                                var4 = var3 ^ 486895629;
                                var58 = (int)(5378083251476432875L ^ var3 ^ 7566871758409644180L);
                                var4 = Integer.reverse(Integer.reverse(var3 ^ -143458001));
                                var5 -= 4;
                            }
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(-692229352 ^ var3, 13) + 88971043) * -692229351;
                        if (var5 == 2018395399) {
                            var10000 = Integer.rotateLeft(-187197463 ^ var3, 17) + -1434909582;
                            var10000 = (int)(3919602634060000079L ^ var3 ^ -8153622976894746341L);
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 1513788807));
                            var10000 = Integer.rotateRight(-1386779093 ^ var3, 8) + 32765552;

                            try {
                                var5++;
                                if ((-5790902897493349813L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = (int)(var3 ^ -1218312076 ^ 4169533857346202455L ^ 4169533857346202455L);
                            } catch (NoSuchElementException var6) {
                                var4 = var3 ^ -1218312076;
                            }
                            continue;
                        }
                    } else {
                        if (var5 == 692453673) {
                            int var69 = Integer.rotateLeft(-947672280 ^ var3, 11) + 760174867;
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 1549688674));
                            var69 = Integer.rotateRight(-109962514 ^ var3, 18) - 959373837;

                            try {
                                var5--;
                                if ((-1929673712513202297L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = var3 ^ -1218312076;
                            } catch (NoSuchElementException var11) {
                                var4 = var3 ^ -1218312076;
                            }

                            var5 -= 4;
                            continue;
                        }

                        if (var5 == 929874182) {
                            int var68 = Integer.rotateLeft(1663416288 ^ var3, 15) + 99541851;

                            try {
                                var5++;
                                if ((-5465043035892808367L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = var3 ^ -1218312076;
                            } catch (UnsupportedOperationException var10) {
                                var4 = (var3 ^ -1218312076) + -1100890986 - -1100890986;
                            }

                            var5 -= 2;
                            continue;
                        }

                        if (var5 == 961644585) {
                            int var65 = (Integer.rotateRight(-744008417 ^ var3, 13) - -1516179972) * -744008417;
                            var4 = (int)(var3 ^ -111260942 ^ -5883390168080678909L ^ -5883390168080678909L);
                            var65 = (Integer.rotateLeft(1175768636 ^ var3, 11) - -2132633473) * 1175768637;
                            var65 = (int)(3090097749508664446L ^ var3 ^ -8466980782351845355L);
                            var4 = (var3 ^ -1218312076) + -474231005 - -474231005;
                            continue;
                        }
                    }
                } else if (var5 > -244182301) {
                    if (var5 == -143458001) {
                        int var79 = Integer.rotateLeft(-764742651 ^ var3, 13) - 2136026070;
                        var79 = (int)(1213819296809282383L ^ var3 ^ 5260348513228262497L);
                        var2 = -1;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -1453917596));
                        var5 += 4;
                        continue;
                    }

                    if (var5 == 67193398) {
                        int var75 = (Integer.rotateLeft(436511861 ^ var3, 6) - 720210278) * 436511861;
                        var75 = (int)(-2831064010733589681L ^ var3 ^ -1594130119629726531L);
                        var4 = var3 ^ -1419015794 ^ -444809082 ^ -444809082;
                        var75 = (Integer.rotateLeft(618629456 ^ var3, 7) + 2070888427) * 618629457;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 850109472));
                        var75 = Integer.rotateRight(-751986449 ^ var3, 13) - -1763498964;
                        var4 = var3 ^ -1218312076 ^ -98230071 ^ -98230071;
                        continue;
                    }

                    if (var5 == 296107692) {
                        int var71 = (Integer.rotateLeft(470814609 ^ var3, 6) + 1783595466) * 470814609;
                        var71 = (int)(-2404181490287711409L ^ var3 ^ -4744398058975391596L);
                        var4 = var3 ^ 1484284940 ^ 861636326 ^ 861636326;
                        var71 = Integer.rotateLeft(-135124832 ^ var3, 17) + 179341979;
                        var4 = (int)(var3 ^ -327142517 ^ -5369553379457960503L ^ -5369553379457960503L);
                        var71 = (Integer.rotateRight(-1582822573 ^ var3, 7) + -1749615032) * -1582822573;
                        var4 = var3 ^ -1218312076 ^ -1219555490 ^ -1219555490;
                        var5 -= 3;
                        continue;
                    }
                } else {
                    if (var5 == -553027751) {
                        int var86 = (Integer.rotateRight(-1230804202 ^ var3, 9) - 573019877) * -1230804201;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 1663554169));
                        var86 = Integer.rotateLeft(-458304275 ^ var3, 15) - -1249286162;
                        var86 = (int)(2746204907229211471L ^ var3 ^ 635151695918785001L);
                        var4 = var3 ^ -1218312076;
                        var5++;
                        continue;
                    }

                    if (var5 == -549401082) {
                        int var84 = (Integer.rotateRight(-1396480581 ^ var3, 8) + -267980576) * -1396480581;
                        var4 = var3 ^ 891917375;
                        var84 = (Integer.rotateRight(1680501915 ^ var3, 15) + 629196288) * 1680501915;

                        try {
                            var5 += 2;
                            if ((-5622240581945018519L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(Integer.reverse(var3 ^ -1218312076));
                        } catch (ArithmeticException var8) {
                            var4 = var3 ^ -1218312076 ^ -315884763 ^ -315884763;
                        }

                        var5++;
                        continue;
                    }

                    if (var5 == -244182301) {
                        int var81 = Integer.rotateRight(-889881010 ^ var3, 12) - -1743263059;
                        var1++;
                        var4 = var3 ^ -1367623372;
                        var81 = (Integer.rotateLeft(-800773607 ^ var3, 13) + 1019066434) * -800773607;
                        var81 = (int)(1366706302752189263L ^ var3 ^ -776726787261888450L);
                        var4 = var3 ^ 1994802696 ^ 258566229 ^ 258566229;
                        continue;
                    }
                }
            } else if (var5 > -1453917596) {
                if (var5 > -1124152969) {
                    if (var5 == -1062334491) {
                        int var96 = Integer.rotateRight(-2034881618 ^ var3, 3) - 1416423757;
                        if (!mc.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8705)) {
                            var4 = var3 ^ 399543535 ^ 1699948718 ^ 1699948718;
                            var96 = Integer.rotateRight(470870222 ^ var3, 6) - 1785319469;
                            var4 = var3 ^ -244182301;
                            var5 += 5;
                        } else {
                            var96 = (int)(7881751058724782098L ^ var3 ^ -3974160585129232622L);
                            var4 = Integer.reverse(Integer.reverse(var3 ^ -1333236723));
                            var96 = (int)(-7096927118058558287L ^ var3 ^ -5641169599731558700L);
                            var4 = var3 ^ -1587520781;
                        }
                        continue;
                    }

                    if (var5 == -606146263) {
                        int var91 = (Integer.rotateLeft(-517254055 ^ var3, 15) + 1218237954) * -517254055;
                        var91 = (int)(2565356770836147023L ^ var3 ^ 700453890515659490L);
                        var4 = (int)(var3 ^ -1180678167 ^ 6155485761689650760L ^ 6155485761689650760L);
                        var91 = (Integer.rotateLeft(-1864446251 ^ var3, 5) - -1890014458) * -1864446251;
                        var91 = (int)(5939228558811786063L ^ var3 ^ 4368635787008870665L);
                        var4 = var3 ^ 810899563;
                        var91 = (Integer.rotateRight(-1333146598 ^ var3, 9) + 1695372897) * -1333146597;
                        var4 = (var3 ^ -1218312076) + -1938104052 - -1938104052;
                        var5 -= 4;
                        continue;
                    }

                    if (var5 == -605952956) {
                        int var89 = Integer.rotateLeft(-813819516 ^ var3, 12) - 614643255;
                        var4 = var3 ^ -1218312076;
                        var89 = Integer.rotateRight(457301095 ^ var3, 6) - 1364676532;
                        var5 += 5;
                        continue;
                    }
                } else {
                    if (var5 == -1276053700) {
                        int var106 = (Integer.rotateRight(-1218545710 ^ var3, 9) + 953033129) * -1218545709;
                        var1 = Integer.rotateLeft(1714066254 ^ 1714295630, 17);
                        var106 = (int)(-3510355477772999540L ^ var3 ^ -7933790792374668480L);
                        var4 = var3 ^ 1994802696;
                        continue;
                    }

                    if (var5 == -1218312076) {
                        int var103 = (Integer.rotateRight(-292105666 ^ var3, 16) - -392096579) * -292105665;
                        if (!Cls_834.id_0021()) {
                            var103 = (int)(5776282412735274688L ^ var3 ^ 716325691320634755L);
                            var4 = var3 ^ -1949711494;
                            var103 = (int)(9084926293741246690L ^ var3 ^ -5343021054637682183L);
                            var4 = var3 ^ -1871800068 ^ 2089960254 ^ 2089960254;
                            var5 -= 5;
                        } else {
                            try {
                                if ((8079368178502777187L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = (int)(var3 ^ -1276053700 ^ 3291257067167821714L ^ 3291257067167821714L);
                            } catch (UnsupportedOperationException var13) {
                                var4 = var3 ^ -1276053700;
                            }

                            var5 += 4;
                        }
                        continue;
                    }

                    int var100 = Integer.rotateLeft(-1762849751 ^ var3, 5) + 1259477042;
                    var100 = (int)(6079756229424769871L ^ var3 ^ -5091175230282857106L);
                    if (var5 == -1124152969) {
                        var100 = (Integer.rotateRight(-81227558 ^ var3, 18) + 1850157473) * -81227557;

                        try {
                            var4 = var3 ^ -1218312076 ^ -1471301906 ^ -1471301906;
                        } catch (IllegalArgumentException var9) {
                            var4 = (int)(var3 ^ -1218312076 ^ 358795413257486800L ^ 358795413257486800L);
                        }

                        var5 -= 3;
                        continue;
                    }
                }
            } else if (var5 > -1668342323) {
                if (var5 == -1587520781) {
                    int var114 = (Integer.rotateRight(2003612215 ^ var3, 17) - 2055680996) * 2003612215;
                    var2 = var1;

                    try {
                        var5 -= 3;
                        if ((1175420256114807451L ^ var3 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var4 = var3 ^ -1453917596;
                    } catch (ArithmeticException var14) {
                        var4 = (int)(var3 ^ -1453917596 ^ -1243864575461259978L ^ -1243864575461259978L);
                    }

                    var5 -= 3;
                    continue;
                }

                if (var5 == -1479793247) {
                    int var110 = (Integer.rotateLeft(150957717 ^ var3, 4) - 457966406) * 150957717;
                    var110 = (int)(-3869224676386084017L ^ var3 ^ 8944293008417241418L);
                    var4 = var3 ^ 1762578837;
                    var110 = (Integer.rotateLeft(-637433123 ^ var3, 14) - 1787654142) * -637433123;
                    var110 = (int)(1779806822901017423L ^ var3 ^ -5426693402521920329L);

                    try {
                        var4 = var3 ^ -1218312076;
                    } catch (IllegalStateException var7) {
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -1218312076));
                    }

                    var5 -= 3;
                    continue;
                }

                int var108 = (Integer.rotateLeft(1849924189 ^ var3, 16) - 1586319486) * 1849924189;
                var108 = (int)(-5984944842208908465L ^ var3 ^ -7660478817697729485L);
                if (var5 == -1453917596) {
                    return var2;
                }
            } else {
                if (var5 == -1871800068) {
                    int var119 = (Integer.rotateRight(-241287013 ^ var3, 17) + 1183281664) * -241287013;
                    Cls_834.id_0022();
                    var119 = (int)(1026944793610670570L ^ var3 ^ 2072318285838528849L);
                    var4 = (int)(var3 ^ -1276053700 ^ -7700706461354664863L ^ -7700706461354664863L);
                    var5 -= 2;
                    continue;
                }

                if (var5 == -1668342323) {
                    int var117 = Integer.rotateRight(-806025110 ^ var3, 12) + 856269841;
                    var4 = Integer.reverse(Integer.reverse(var3 ^ 432883265));
                    var117 = (Integer.rotateLeft(-900509636 ^ var3, 12) - -2072750465) * -900509635;
                    var4 = (var3 ^ -1218312076) + 1649117750 - 1649117750;
                    continue;
                }

                int var115 = (Integer.rotateRight(-1360094766 ^ var3, 8) + 859979689) * -1360094765;
            }

            int var116 = Integer.rotateLeft(75665732 ^ var3, 3) - -1876085129;
            var4 = (var3 ^ -1218312076) + 1246361424 - 1246361424;
        }
    }

    private int id_3593() {
        int var1 = 0;
        int var2 = 0;
        int var5 = 0;
        int var3 = -405921399;
        var3 = Integer.rotateLeft(var3 * -885181003, 27) ^ 1245312523;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 3);
        int var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759) + -1456340855 - -1456340855;

        while (true) {
            var5 = Integer.reverse(var4) ^ var3 ^ -800020759;
            switch (var5 & 15) {
                case 0:
                    if (var5 == -1248886688) {
                        int var99 = (Integer.rotateLeft(-198934124 ^ var3, 17) - -1798746073) * -198934123;
                        var4 = Integer.reverse(var3 ^ -498397892 ^ -800020759) + -1707194741 - -1707194741;
                        var99 = (Integer.rotateLeft(1061034513 ^ var3, 10) + -1394423990) * 1061034513;
                        var99 = (int)(-176568183634465969L ^ var3 ^ -7698759414530419000L);
                        var4 = Integer.reverse(var3 ^ -1038970435 ^ -800020759) + 452266600 - 452266600;
                        var99 = Integer.rotateRight(-2044931225 ^ var3, 3) - 1104885940;
                        var4 = (int)(Integer.reverse(var3 ^ -246317950 ^ -800020759) ^ 8529114035059172847L ^ 8529114035059172847L);
                        continue;
                    }

                    if (var5 == 1143408832) {
                        int var98 = Integer.rotateRight(-1016968857 ^ var3, 11) - -1388019020;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -246317950 ^ -800020759)));
                        var5 -= 4;
                        continue;
                    }
                    break;
                case 1:
                    if (var5 == 1942163857) {
                        int var95 = Integer.rotateLeft(1274272101 ^ var3, 12) - 920973942;
                        var95 = (int)(-8556426596518139057L ^ var3 ^ 1423281630708547411L);

                        try {
                            var5++;
                            if ((5232666507985988011L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759) ^ -566861233 ^ -566861233;
                        } catch (ArithmeticException var9) {
                            var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759);
                        }

                        var5 += 3;
                        continue;
                    }

                    if (var5 == 995849937) {
                        int var91 = Integer.rotateRight(1488738318 ^ var3, 14) - -1020507923;
                        if (id_8702(mc.field_1724).method_5438(var1).method_31574(class_1802.field_8550)) {
                            var91 = (int)(-4692109669494993519L ^ var3 ^ 8307964377106272277L);
                            var4 = Integer.reverse(var3 ^ -203213227 ^ -800020759) + -775288496 - -775288496;
                            var91 = (int)(-821186225366446992L ^ var3 ^ -2051985984802372380L);
                            var4 = Integer.reverse(var3 ^ 766004925 ^ -800020759);
                            var5 -= 4;
                        } else {
                            var4 = Integer.reverse(var3 ^ 880059856 ^ -800020759) + -1187690933 - -1187690933;
                            var91 = Integer.rotateRight(77561070 ^ var3, 3) - -1817329651;
                            var4 = Integer.reverse(var3 ^ 1133107334 ^ -800020759) ^ -2028544664 ^ -2028544664;
                            var5 -= 4;
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == -246317950) {
                        int var89 = Integer.rotateRight(-2097329745 ^ var3, 3) - -519468180;
                        var1 = 0;
                        var4 = Integer.reverse(var3 ^ 511578750 ^ -800020759) ^ -53185732 ^ -53185732;
                        var89 = (Integer.rotateRight(-992589346 ^ var3, 11) - -632254179) * -992589345;
                        var4 = (int)(Integer.reverse(var3 ^ 1110308132 ^ -800020759) ^ -9156170291527139009L ^ -9156170291527139009L);
                        var5++;
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == 1110308132) {
                        int var87 = (Integer.rotateRight(1176945555 ^ var3, 11) + -2096148984) * 1176945555;
                        if (var1 < (Integer.reverse(1124853154) ^ 1168625867)) {
                            var4 = (int)(Integer.reverse(var3 ^ 140072626 ^ -800020759) ^ -2354177618162985552L ^ -2354177618162985552L);
                            var87 = (Integer.rotateRight(-1432237581 ^ var3, 8) + -1376447576) * -1432237581;
                            var4 = Integer.reverse(var3 ^ -1616362058 ^ -800020759) + -865038793 - -865038793;
                            var5 += 5;
                        } else {
                            try {
                                var5 += 3;
                                if ((-2661453274268627341L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = Integer.reverse(var3 ^ 1781059151 ^ -800020759) ^ 1557253125 ^ 1557253125;
                            } catch (IllegalArgumentException var12) {
                                var4 = (int)(Integer.reverse(var3 ^ 1781059151 ^ -800020759) ^ 5191462200347265365L ^ 5191462200347265365L);
                            }
                        }
                        continue;
                    }

                    if (var5 == 946137940) {
                        int var85 = Integer.rotateRight(-1475706901 ^ var3, 8) + 1570970800;
                        var4 = Integer.reverse(var3 ^ 1786717109 ^ -800020759) ^ -1689131099 ^ -1689131099;
                        var85 = Integer.rotateRight(-192667005 ^ var3, 17) + -1604465384;
                        var4 = (int)(Integer.reverse(var3 ^ -246317950 ^ -800020759) ^ -7288223158309560913L ^ -7288223158309560913L);
                        var5 += 2;
                        continue;
                    }

                    int var84 = Integer.rotateRight(-948488537 ^ var3, 11) - 734870900;
                    break;
                case 5:
                    if (var5 == 1489662629) {
                        return var2;
                    }
                    break;
                case 6:
                    if (var5 == -1616362058) {
                        int var81 = (Integer.rotateLeft(1696782704 ^ var3, 15) + 1133900747) * 1696782705;
                        if (!id_8702(mc.field_1724).method_5438(var1).method_31574(class_1802.field_8550)) {
                            try {
                                var5 -= 3;
                                if ((-8138739170138556641L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1133107334 ^ -800020759)));
                            } catch (NoSuchElementException var11) {
                                var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1133107334 ^ -800020759)));
                            }

                            var5 += 3;
                        } else {
                            var81 = (int)(-8389466586224769119L ^ var3 ^ -4873617642153002252L);
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -97667567 ^ -800020759)));
                            var81 = (int)(8283385226879206504L ^ var3 ^ 37382325695629369L);
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 766004925 ^ -800020759)));
                            var5 -= 3;
                        }
                        continue;
                    }

                    if (var5 == -532500474) {
                        int var79 = (Integer.rotateLeft(-1790841059 ^ var3, 5) - 391746494) * -1790841059;
                        var79 = (int)(6337480707003444047L ^ var3 ^ 9164969390158447159L);

                        try {
                            var5 += 3;
                            var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759);
                        } catch (NoSuchElementException var10) {
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -246317950 ^ -800020759)));
                        }
                        continue;
                    }

                    int var73 = (Integer.rotateLeft(845911036 ^ var3, 9) - 526682815) * 845911037;
                    if (var5 == 1545883606) {
                        var73 = (Integer.rotateLeft(-919352300 ^ var3, 12) - 1638094247) * -919352299;
                        var4 = Integer.reverse(var3 ^ -359159607 ^ -800020759) + -12585801 - -12585801;
                        var73 = Integer.rotateRight(-40290038 ^ var3, 18) + -1175746703;

                        try {
                            var5 += 2;
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -246317950 ^ -800020759)));
                        } catch (NoSuchElementException var7) {
                            var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759) + 858250453 - 858250453;
                        }
                        continue;
                    }

                    if (var5 == 1133107334) {
                        var73 = Integer.rotateLeft(1192999429 ^ var3, 11) - -1598478890;
                        var73 = (int)(-8815492564182045873L ^ var3 ^ -3098332395171436925L);
                        var1++;
                        var4 = Integer.reverse(var3 ^ 940754060 ^ -800020759);
                        var73 = (Integer.rotateLeft(-1645893648 ^ var3, 6) + 590148939) * -1645893647;
                        var4 = (int)(Integer.reverse(var3 ^ 1110308132 ^ -800020759) ^ -7494371043145066744L ^ -7494371043145066744L);
                        var5 += 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == 830845223) {
                        int var71 = Integer.rotateLeft(766872108 ^ var3, 8) - -1923523953;
                        var4 = Integer.reverse(var3 ^ 2071769588 ^ -800020759) + -1029091073 - -1029091073;
                        var71 = Integer.rotateRight(1604223435 ^ var3, 14) + -1735436592;
                        var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759) + -60622561 - -60622561;
                        var5 += 5;
                        continue;
                    }
                    break;
                case 9:
                    if (var5 == -2061352199) {
                        int var68 = (Integer.rotateRight(-1021287621 ^ var3, 11) + -1521900704) * -1021287621;
                        var4 = Integer.reverse(var3 ^ 701213192 ^ -800020759) + -1821500718 - -1821500718;
                        var68 = Integer.rotateLeft(-691448852 ^ var3, 13) - 113166543;
                        var68 = (int)(-8342721000043207068L ^ var3 ^ -7235115519354948192L);
                        var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759) ^ -1590758525 ^ -1590758525;
                        var5--;
                        continue;
                    }
                    break;
                case 11:
                    if (var5 == 417979739) {
                        int var66 = Integer.rotateRight(445139151 ^ var3, 6) - 987656268;
                        var4 = Integer.reverse(var3 ^ -1887574702 ^ -800020759);
                        var66 = (Integer.rotateLeft(1237525816 ^ var3, 12) + -218160893) * 1237525817;
                        var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759);
                        var5 -= 2;
                        continue;
                    }
                    break;
                case 13:
                    if (var5 == 409641213) {
                        int var63 = Integer.rotateLeft(1888729349 ^ var3, 17) - -1505687850;
                        var63 = (int)(-5611178130773054641L ^ var3 ^ -3242447583247283821L);
                        var63 = (int)(4348652426644818712L ^ var3 ^ -729645605955578526L);
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -246317950 ^ -800020759)));
                        continue;
                    }

                    if (var5 == 1381710173) {
                        int var61 = Integer.rotateLeft(1399195948 ^ var3, 13) - 498645903;
                        var4 = Integer.reverse(var3 ^ 1299287436 ^ -800020759) ^ -1045361521 ^ -1045361521;
                        var61 = (Integer.rotateRight(-506693674 ^ var3, 15) - 1545609765) * -506693673;
                        var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759);
                        var5 -= 3;
                        continue;
                    }

                    if (var5 == 766004925) {
                        int var60 = (Integer.rotateLeft(1985189500 ^ var3, 17) - 1484576831) * 1985189501;
                        var2 = var1;

                        try {
                            var5 -= 4;
                            if ((-7185386301468266131L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1489662629 ^ -800020759)));
                        } catch (ArithmeticException var13) {
                            var4 = Integer.reverse(var3 ^ 1489662629 ^ -800020759) + 1745999536 - 1745999536;
                        }

                        var5 -= 5;
                        continue;
                    }
                    break;
                case 14:
                    if (var5 == -1756754194) {
                        int var58 = (Integer.rotateRight(-2126909634 ^ var3, 3) - -1436444739) * -2126909633;
                        var4 = Integer.reverse(var3 ^ 790793475 ^ -800020759) ^ 1501213147 ^ 1501213147;
                        var58 = Integer.rotateRight(1538985742 ^ var3, 14) - 537162221;

                        try {
                            var5 -= 4;
                            if ((2668897364592146939L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759) + -4958868 - -4958868;
                        } catch (IllegalStateException var8) {
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -246317950 ^ -800020759)));
                        }
                        continue;
                    }

                    if (var5 == -281830626) {
                        int var55 = Integer.rotateLeft(-1941487288 ^ var3, 4) + 16680691;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 2026659549 ^ -800020759)));
                        var55 = Integer.rotateLeft(1311261153 ^ var3, 12) + 2067634554;
                        var55 = (int)(-8315070033146090673L ^ var3 ^ 2506397341091149028L);

                        try {
                            var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759) + -308320051 - -308320051;
                        } catch (IllegalStateException var6) {
                            var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759);
                        }
                        continue;
                    }
                    break;
                case 15:
                    if (var5 == 1781059151) {
                        int var10000 = (Integer.rotateLeft(-1061495179 ^ var3, 11) - 1526632294) * -1061495179;
                        var10000 = (int)(146490443097762639L ^ var3 ^ 2152864770342627777L);
                        var2 = -1;
                        var4 = Integer.reverse(var3 ^ 1489662629 ^ -800020759) + 1869850716 - 1869850716;
                        var10000 = Integer.rotateRight(339826283 ^ var3, 5) + 2017924656;
                        var5 += 2;
                        continue;
                    }
            }

            int var97 = (Integer.rotateRight(-1166522658 ^ var3, 10) - -1729219555) * -1166522657;
            var4 = Integer.reverse(var3 ^ -246317950 ^ -800020759);
        }
    }

    private void id_8678() {
        try {
            int var1 = -901944005;
            var1 = Integer.rotateLeft(var1 * 851320595, 21) ^ -1037429899;
            int var2 = var1 ^ 90427505;
            if ((var2 ^ var1) != 90427505) {
                int var10000 = (-815874742 ^ var1) + -2031786148;
            }

            if ((492 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (this.id_1158 != null && mc.field_1761 != null) {
            mc.field_1761.method_2925();
        }

        this.id_1158 = null;
        this.id_6407 = null;
        if (this.FlameHandsModule.id_0179() && this.id_8670 != -1 && mc.field_1724 != null) {
            mc.field_1724.method_31548().field_7545 = this.id_8670;
        }

        this.id_8670 = -1;
        Cls_767.id_6267().id_8703(this);
    }

    private void id_8681() {
        int var3 = 0;
        int var1 = -1429363709;
        var1 = Integer.rotateLeft(var1 * 1000013369, 27) ^ 14878646;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = -1219953895 + var1 ^ -1420796899 ^ -1420796899;

        while (true) {
            var3 = var2 - var1;
            if (var3 > -37870552) {
                if (var3 > 885952287) {
                    if (var3 > 1423189182) {
                        if (var3 == 1627322417) {
                            int var46 = Integer.rotateLeft(1317692228 ^ var1, 12) - -2027969417;
                            var46 = (int)(7622479499936569425L ^ var1 ^ 288413336583110209L);
                            var2 = Integer.reverse(Integer.reverse(1899053644 + var1));
                            var46 = (int)(5553324323816716354L ^ var1 ^ 4857620314905065459L);
                            var2 = -1219953895 + var1 ^ 344457996 ^ 344457996;
                            var3 -= 5;
                            continue;
                        }

                        if (var3 == 1811356989) {
                            int var45 = (Integer.rotateRight(-800348430 ^ var1, 13) + 1032246921) * -800348429;

                            try {
                                var2 = -1219953895 + var1 ^ -329557507 ^ -329557507;
                            } catch (ArithmeticException var6) {
                                var2 = Integer.reverse(Integer.reverse(-1219953895 + var1));
                            }

                            var3 -= 5;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-1761881221 ^ var1, 5) + 1289501472) * -1761881221;
                        if (var3 == 2062957464) {
                            var10000 = (Integer.rotateLeft(1173848632 ^ var1, 11) + 2102813699) * 1173848633;

                            try {
                                var3 -= 5;
                                var2 = -1219953895 + var1 + -871600496 - -871600496;
                            } catch (UnsupportedOperationException var4) {
                                var2 = -1219953895 + var1 ^ 2130104748 ^ 2130104748;
                            }

                            var3 += 5;
                            continue;
                        }
                    } else {
                        if (var3 == 1414974936) {
                            int var55 = (Integer.rotateLeft(1231515133 ^ var1, 12) - -404492066) * 1231515133;
                            var55 = (int)(-8370569102328796337L ^ var1 ^ 8858724615497235066L);
                            this.id_0937 = Cls_561.id_8672;
                            this.id_5020 = null;
                            this.id_7011 = -1;
                            return;
                        }

                        if (var3 == 1423189182) {
                            int var51 = (Integer.rotateLeft(-1822301836 ^ var1, 5) - -583537593) * -1822301835;
                            var2 = (int)(-1113024851 + var1 ^ 7807338632220858626L ^ 7807338632220858626L);
                            var51 = Integer.rotateLeft(-1055771956 ^ var1, 11) - 1704052207;
                            var51 = (int)(-6120168818769277694L ^ var1 ^ 7545080891461270512L);
                            var2 = 1554750235 + var1 + -1134684204 - -1134684204;
                            var51 = (int)(6652686445870390078L ^ var1 ^ -3218177205710678665L);
                            var2 = -1219953895 + var1;
                            continue;
                        }

                        int var49 = Integer.rotateLeft(-922197951 ^ var1, 12) + 1549879066;
                        var49 = (int)(845214912724921167L ^ var1 ^ 7028011366971194020L);
                    }
                } else if (var3 > 108889278) {
                    if (var3 == 399044056) {
                        int var64 = (Integer.rotateLeft(1335069972 ^ var1, 12) - -1489259353) * 1335069973;
                        if (this.FlameHandsModule.id_0179()) {
                            var2 = -1727096598 + var1 ^ -1431361560 ^ -1431361560;
                        } else {
                            var2 = 132459595 + var1 ^ -59201277 ^ -59201277;
                            var64 = Integer.rotateRight(-549464021 ^ var1, 14) + 219729008;
                            var2 = 1414974936 + var1 ^ 211023480 ^ 211023480;
                            var3--;
                        }
                        continue;
                    }

                    if (var3 == 764300145) {
                        int var61 = (Integer.rotateLeft(1513604024 ^ var1, 14) + -249671037) * 1513604025;
                        var2 = Integer.reverse(Integer.reverse(-1219953895 + var1));
                        var61 = (Integer.rotateLeft(-422453391 ^ var1, 15) + -137908758) * -422453391;
                        var61 = (int)(2622063979959479119L ^ var1 ^ 2299231758232184087L);
                        var3 -= 2;
                        continue;
                    }

                    int var57 = Integer.rotateRight(-1890969658 ^ var1, 4) - 1582727221;
                    if (var3 == 885952287) {
                        var57 = (Integer.rotateLeft(-1385253859 ^ var1, 8) - 80047806) * -1385253859;
                        var57 = (int)(8060346158495886159L ^ var1 ^ -3949512724744408471L);
                        var57 = (int)(-1988692299995759058L ^ var1 ^ -9171779830860323556L);
                        var2 = (int)(-1219953895 + var1 ^ 2103277380161563072L ^ 2103277380161563072L);
                        continue;
                    }
                } else {
                    if (var3 == 41567221) {
                        int var67 = (Integer.rotateLeft(-240215819 ^ var1, 17) - 1216488678) * -240215819;
                        var67 = (int)(3682878828571847503L ^ var1 ^ -8007255989005202455L);
                        mc.field_1724.method_31548().field_7545 = this.id_7011;

                        try {
                            var3 -= 4;
                            if ((7234359055197039463L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = Integer.reverse(Integer.reverse(1414974936 + var1));
                        } catch (ArithmeticException var11) {
                            var2 = 1414974936 + var1 + -1313225297 - -1313225297;
                        }

                        var3 += 4;
                        continue;
                    }

                    if (var3 == 108889278) {
                        int var66 = (Integer.rotateRight(-1301805677 ^ var1, 9) + -1628025848) * -1301805677;
                        var2 = (int)(-1219953895 + var1 ^ -3859784260920252706L ^ -3859784260920252706L);
                        continue;
                    }
                }
            } else if (var3 > -1219953895) {
                if (var3 > -986644730) {
                    if (var3 == -679065467) {
                        int var76 = (Integer.rotateLeft(1357762292 ^ var1, 13) - -785797433) * 1357762293;
                        if (mc.field_1724 == null) {
                            var2 = 1414974936 + var1;
                            var3 -= 3;
                        } else {
                            var2 = Integer.reverse(Integer.reverse(1255350103 + var1));
                            var76 = Integer.rotateRight(617612238 ^ var1, 7) - 2039354669;
                            var2 = Integer.reverse(Integer.reverse(41567221 + var1));
                            var3 += 2;
                        }
                        continue;
                    }

                    if (var3 == -261290359) {
                        int var73 = (Integer.rotateRight(-1114414317 ^ var1, 10) + -113860984) * -1114414317;
                        var2 = -361542148 + var1 + -1087960063 - -1087960063;
                        var73 = (Integer.rotateLeft(-378154379 ^ var1, 16) - 1235360614) * -378154379;
                        var73 = (int)(3154626713344076623L ^ var1 ^ 423482513432377951L);
                        var2 = Integer.reverse(Integer.reverse(-1219953895 + var1));
                        continue;
                    }

                    int var69 = Integer.rotateRight(2025748646 ^ var1, 18) - -1553056939;
                    if (var3 == -37870552) {
                        var69 = Integer.rotateLeft(168263973 ^ var1, 4) - 994460342;
                        var69 = (int)(-3984226514545349809L ^ var1 ^ -6683197698558378821L);
                        var2 = (int)(-2004166769 + var1 ^ -3983886696738712526L ^ -3983886696738712526L);
                        var69 = (Integer.rotateRight(-2103583270 ^ var1, 3) + -713327455) * -2103583269;

                        try {
                            if ((5328001802562571115L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(-1219953895 + var1));
                        } catch (NoSuchElementException var8) {
                            var2 = (int)(-1219953895 + var1 ^ -1038193675178683758L ^ -1038193675178683758L);
                        }

                        var3 -= 5;
                        continue;
                    }
                } else {
                    if (var3 == -1115268710) {
                        int var79 = (Integer.rotateLeft(-833090819 ^ var1, 12) - 17232862) * -833090819;
                        var79 = (int)(930737418214370127L ^ var1 ^ -5408679004012432380L);
                        var2 = 718544916 + var1 ^ 435033337 ^ 435033337;
                        var79 = Integer.rotateLeft(-2001952212 ^ var1, 4) - -1857731953;
                        var2 = -1219953895 + var1 + 1398669044 - 1398669044;
                        var3 += 3;
                        continue;
                    }

                    if (var3 == -986644730) {
                        int var78 = Integer.rotateLeft(1800702368 ^ var1, 16) + 60443035;

                        try {
                            var3 -= 4;
                            var2 = Integer.reverse(Integer.reverse(-1219953895 + var1));
                        } catch (ArithmeticException var5) {
                            var2 = -1219953895 + var1 + 388996295 - 388996295;
                        }

                        var3 += 4;
                        continue;
                    }
                }
            } else if (var3 > -1727096598) {
                if (var3 == -1296625317) {
                    int var87 = Integer.rotateLeft(-1344936031 ^ var1, 8) + 1329900474;
                    var87 = (int)(7883350607767333711L ^ var1 ^ 7946745690954757919L);

                    try {
                        var3 -= 3;
                        var2 = (int)(-1219953895 + var1 ^ -5475278043694080872L ^ -5475278043694080872L);
                    } catch (IllegalStateException var7) {
                        var2 = -1219953895 + var1 + -38661798 - -38661798;
                    }

                    var3 -= 3;
                    continue;
                }

                if (var3 == -1274530774) {
                    int var84 = Integer.rotateRight(1948894722 ^ var1, 17) + 359438713;
                    var2 = -1693484918 + var1 + 1783417513 - 1783417513;
                    var84 = (Integer.rotateLeft(-1178982607 ^ var1, 10) + -2115477974) * -1178982607;
                    var84 = (int)(8865486551779699535L ^ var1 ^ -1195561552607355968L);
                    var2 = -1219953895 + var1 ^ 191733860 ^ 191733860;
                    var3 -= 4;
                    continue;
                }

                if (var3 == -1219953895) {
                    int var82 = Integer.rotateLeft(905784232 ^ var1, 9) + -1912215405;
                    if (this.id_0937 == Cls_561.id_8672) {
                        var82 = (int)(5123423905131636113L ^ var1 ^ -2252966907965266971L);
                        var2 = 1414974936 + var1;
                        var3 -= 5;
                    } else {
                        try {
                            if ((-4404848670230521719L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = -1819091677 + var1 + -1387633252 - -1387633252;
                        } catch (IllegalArgumentException var9) {
                            var2 = -1819091677 + var1;
                        }

                        var3 -= 5;
                    }
                    continue;
                }
            } else {
                if (var3 == -1819091677) {
                    int var94 = Integer.rotateRight(-308562934 ^ var1, 16) + -902271887;
                    if (this.FlameHandsModule.id_0179()) {
                        try {
                            var3 -= 5;
                            if ((7066711122209588009L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(-1727096598 + var1));
                        } catch (NoSuchElementException var10) {
                            var2 = Integer.reverse(Integer.reverse(-1727096598 + var1));
                        }

                        var3 += 4;
                    } else {
                        var94 = (int)(3498179382733053384L ^ var1 ^ -987884260583551799L);
                        var2 = (int)(495247501 + var1 ^ -4142207539238594364L ^ -4142207539238594364L);
                        var94 = (int)(-8929724330728181202L ^ var1 ^ -8980154418528082441L);
                        var2 = Integer.reverse(Integer.reverse(1414974936 + var1));
                        var3 += 2;
                    }
                    continue;
                }

                if (var3 == -1727096598) {
                    int var91 = (Integer.rotateRight(-1435605409 ^ var1, 8) - -1480850244) * -1435605409;
                    if (this.id_7011 == -1) {
                        var2 = Integer.reverse(Integer.reverse(1858209333 + var1));
                        var91 = Integer.rotateLeft(1985099365 ^ var1, 17) - 1481782646;
                        var91 = (int)(-5413159247706526897L ^ var1 ^ -3620749951946406896L);
                        var2 = 1414974936 + var1 + -1109787124 - -1109787124;
                        var3 += 3;
                    } else {
                        var2 = (int)(-679065467 + var1 ^ -5561932748809197911L ^ -5561932748809197911L);
                    }
                    continue;
                }

                int var89 = (Integer.rotateRight(1359603158 ^ var1, 13) - -728730587) * 1359603159;
            }

            int var90 = (Integer.rotateRight(1443911858 ^ var1, 13) + 1884839113) * 1443911859;
            var2 = (int)(-1219953895 + var1 ^ 5977014787820463126L ^ 5977014787820463126L);
        }
    }

    private boolean id_8689() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_2338 var1 = mc.field_1724.method_24515();

            for (int var2 = 0; var2 < 6; var2++) {
                class_2338 var3 = var1.method_10086(var2);
                class_2680 var4 = mc.field_1687.method_8320(var3);
                if (!var4.method_26215() && var4.method_26204() != class_2246.field_10382 && var4.method_26204() != class_2246.field_10164) {
                    return false;
                }

                for (class_2350 var6 : class_2353.field_11062) {
                    class_2680 var7 = mc.field_1687.method_8320(var3.method_10093(var6));
                    if (var7.method_26215() || var7.method_45474()) {
                        return false;
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }

    private static String id_7549(String var0, int var1, int var2, int var3) {
        int var6 = Cls_820.id_8691(-1577334640);
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 11);
        int var7 = var6 ^ 1425489260;
        if ((var7 ^ var6) != 1425489260) {
            int var10000 = (Integer.rotateLeft(-183699972 ^ var6, 17) - -1326487361) * -183699971;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 122905953) + id_8675 ^ Integer.reverse(var2 + var5 * -1688228727), 23) - id_7830);
        }

        return new String(var4);
    }

    private static class_243 id_8693(class_2338 var0) {
        int var1 = 2123493164;
        var1 = Integer.rotateLeft(var1 * 499320219, 7) ^ -656569671;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -1073621469;
        if ((var2 ^ var1) != -1073621469) {
            int var10000 = (-1097844465 ^ var1) - -96260026;
        }

        return var0.method_46558();
    }

    private static boolean id_8694(TrapEscaperModule var0, class_2338 var1) {
        int var2 = 1056528927;
        var2 = Integer.rotateLeft(var2 * -836022135, 7) ^ -1301956520;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 12);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1004247640;
        if ((var3 ^ var2) != 1004247640) {
            int var10000 = (86163527 ^ var2) - 1505408874;
        }

        return var0.id_7063(var1);
    }

    private static boolean id_8695(class_1297 var0) {
        int var1 = Cls_820.id_8691(2093055083);
        int var2 = var1 ^ -425329397;
        if ((var2 ^ var1) != -425329397) {
            int var10000 = Integer.rotateLeft(-1704689312 ^ var1, 6) + -1232516645;
        }

        return var0.method_5805();
    }

    private static class_243 id_8697(class_238 var0) {
        int var1 = 270653538;
        var1 = Integer.rotateLeft(var1 * -549965061, 9) ^ 815337908;
        int var2 = var1 ^ -1776949071;
        if ((var2 ^ var1) != -1776949071) {
            int var10000 = (-2043399981 ^ var1) + 460548534;
        }

        return var0.method_1005();
    }

    private static class_1661 id_8698(class_746 var0) {
        int var1 = -923392080;
        var1 = Integer.rotateLeft(var1 * -709729873, 18) ^ -1582370743;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ 212980675;
        if ((var2 ^ var1) != 212980675) {
            int var10000 = (-1001917325 ^ var1) - 573752033;
        }

        return var0.method_31548();
    }

    private static class_1792 id_8699(class_1799 var0) {
        int var1 = -300976175;
        var1 = Integer.rotateLeft(var1 * -1047932951, 13) ^ -1905546472;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ -733467620;
        if ((var2 ^ var1) != -733467620) {
            int var10000 = (977755085 ^ var1) + 276469946;
        }

        return var0.method_7909();
    }

    private static class_243 id_8700(class_238 var0) {
        int var1 = -1179197085;
        var1 = Integer.rotateLeft(var1 * -1054818067, 20) ^ 1593786828;
        int var2 = var1 ^ -24135382;
        if ((var2 ^ var1) != -24135382) {
            int var10000 = (1194940489 ^ var1) + -1870659394;
        }

        return var0.method_1005();
    }

    private static void id_8679(TrapEscaperModule var0) {
        int var1 = -1022679975;
        var1 = Integer.rotateLeft(var1 * 89416993, 17) ^ 610884962;
        int var2 = var1 ^ 1418136585;
        if ((var2 ^ var1) != 1418136585) {
            int var10000 = (-1752422320 ^ var1) - 1195653979;
        }

        var0.id_8681();
    }

    private static double id_5794(double var0) {
        int var2 = -465560465;
        var2 = Integer.rotateLeft(var2 * 1889959445, 16) ^ 2116797838;
        int var3 = var2 ^ -738717146;
        if ((var3 ^ var2) != -738717146) {
            int var10000 = (934809161 ^ var2) + 1942799053;
        }

        return Math.ceil(var0);
    }

    private static class_243 id_5561(class_746 var0) {
        int var1 = Cls_820.id_8691(-2043176524);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 155542034;
        if ((var2 ^ var1) != 155542034) {
            int var10000 = Integer.rotateRight(-1888289882 ^ var1, 4) - 1665800277;
        }

        return var0.method_33571();
    }

    private static class_3965 id_8701(class_638 var0, class_3959 var1) {
        int var2 = Cls_820.id_8691(-185588019);
        int var3 = var2 ^ 1655944581;
        if ((var3 ^ var2) != 1655944581) {
            int var10000 = Integer.rotateLeft(-1773956280 ^ var2, 5) + 915174643;
        }

        return var0.method_17742(var1);
    }

    private static float Cls_249(Cls_366 var0) {
        int var1 = -103768526;
        var1 = Integer.rotateLeft(var1 * 1304420975, 28) ^ -1154817414;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ -1972925183;
        if ((var2 ^ var1) != -1972925183) {
            int var10000 = (1941377843 ^ var1) + 501213635;
        }

        return var0.id_0175();
    }

    private static class_1799 id_7569(class_1661 var0, int var1) {
        int var2 = 1983984639;
        var2 = Integer.rotateLeft(var2 * -1174657899, 18) ^ 1589205596;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -1142802757;
        if ((var3 ^ var2) != -1142802757) {
            int var10000 = (-844954300 ^ var2) + 2054793528;
        }

        return var0.method_5438(var1);
    }

    private static class_1661 id_8702(class_746 var0) {
        int var1 = Cls_820.id_8691(1822107284);
        int var2 = var1 ^ 18937100;
        if ((var2 ^ var1) != 18937100) {
            int var10000 = (Integer.rotateLeft(1841025944 ^ var1, 16) + 1310473891) * 1841025945;
        }

        return var0.method_31548();
    }

    private static String[] id_8692(String var0) {
        int var1 = 2082951655;
        var1 = Integer.rotateLeft(var1 * -20487217, 5) ^ -2018653245;
        int var2 = var1 ^ -481376987;
        if ((var2 ^ var1) != -481376987) {
            int var10000 = (-1620470590 ^ var1) - 1671201568;
        }

        return var0.split("\u0002\u0010", -1);
    }

    private static boolean id_3144(Cls_214 var0) {
        int var1 = 149027549;
        var1 = Integer.rotateLeft(var1 * -456908281, 3) ^ 1452221767;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -187139865;
        if ((var2 ^ var1) != -187139865) {
            int var10000 = (-63339974 ^ var1) - 1854741842;
        }

        return var0.id_0179();
    }
}
