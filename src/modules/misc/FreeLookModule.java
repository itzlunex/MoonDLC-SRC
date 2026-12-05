package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import net.minecraft.class_746;

@ModuleInfo(name = "FreeLook", category = ModuleCategory.id_2775, desc = "Look around freely without changing player rotation")
public class FreeLookModule extends ModuleBase {
    private static FreeLookModule id_5183;
    private final Cls_575 id_4944 = new Cls_575(this, "Perspective");
    private final Cls_743 id_5184 = new Cls_743(this.id_4944, "Back");
    private final Cls_743 id_5185 = new Cls_743(this.id_4944, "Front");
    private final Cls_366 id_5186 = new Cls_366(this, "SenseBoost")
        .id_0154(Float.intBitsToFloat(-1101659061 - -2138491010))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1629151872 ^ -1378361524, 16)))
        .id_0157(1.0F);
    private final Cls_214 id_2472 = new Cls_214(this, "SpeedModule Pi".concat("tch Limit")).id_0305(false);
    private float id_4198 = 0.0F;
    private float Cls_352 = 0.0F;
    private class_5498 id_0643;
    private final Cls_255<Cls_024> id_5187 = this::id_5188;
    private static final int id_5189 = 313103667;
    private static final int id_5190 = 935586335;
    private static final int id_4811 = -856157270;
    private static final int Cls_595 = -1844950171;
    private static final int pwj12uzzbzr2p = 103816572;
    private static final int whrsva9p = -975975801;

    public FreeLookModule() {
        id_5183 = this;
    }



    @Override
    public void nt() {
        try {
            int var1 = 184639175;
            var1 = Integer.rotateLeft(var1 * -1571827757, 7) ^ 391467649;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -591225735;
            if ((var2 ^ var1) != -591225735) {
                int var10000 = (-675036482 ^ var1) + 174491902;
            }

            if ((958 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_5191();
            throw null;
        }

        if (mc.field_1724 != null) {
            this.id_4198 = mc.field_1724.method_36454();
            this.Cls_352 = id_5192(mc.field_1724);
            this.id_0643 = mc.field_1690.method_31044();
            this.id_5193();
        }
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = -306894825;
        var1 = Integer.rotateLeft(var1 * 1158009723, 8) ^ 879396418;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ 840841012 ^ 840841012;

        while (true) {
            switch (var2 - 1075258793 ^ 1075258793 ^ var1) {
                case -2040440878:
                    int var67 = Integer.rotateRight(-1682356757 ^ var1, 6) + -540207440;
                    return;
                case -1941979283:
                    int var64 = Integer.rotateLeft(181030948 ^ var1, 4) - 1390236567;
                    var64 = (int)(5578963920803547810L ^ var1 ^ 1239045002427053833L);
                    var2 = (int)((var1 ^ 705207523 ^ 1075258793) + 1075258793 ^ -1632252528110126246L ^ -1632252528110126246L);
                    var64 = (int)(8081721300857233754L ^ var1 ^ -1722536522603606655L);
                    var2 = (int)((var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ -8249100673588668424L ^ -8249100673588668424L);
                    var3 -= 2;
                    break;
                case -1812552745:
                    int var61 = Integer.rotateLeft(-1675467604 ^ var1, 6) - -326643697;
                    var2 = (var1 ^ 1882551078 ^ 1075258793) + 1075258793 ^ -1975326213 ^ -1975326213;
                    var61 = Integer.rotateLeft(-1479542772 ^ var1, 7) - 1452058799;
                    var2 = (int)((var1 ^ 1386856900 ^ 1075258793) + 1075258793 ^ 897662397618706701L ^ 897662397618706701L);
                    var61 = (Integer.rotateLeft(209883804 ^ var1, 4) - -2010292193) * 209883805;
                    var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ 2042782419 ^ 2042782419;
                    var3--;
                    break;
                case -1771299156:
                    int var60 = Integer.rotateLeft(642821544 ^ var1, 7) + -1474124141;

                    try {
                        var3--;
                        var2 = (int)((var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ -3608528920929272583L ^ -3608528920929272583L);
                    } catch (IllegalStateException var4) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 954054861 ^ 1075258793) + 1075258793));
                    }

                    var3 -= 2;
                    break;
                case -1530940907:
                    int var58 = (Integer.rotateRight(-1886169761 ^ var1, 4) - 1731524028) * -1886169761;
                    var2 = (var1 ^ -1692716659 ^ 1075258793) + 1075258793 ^ -1619902151 ^ -1619902151;
                    var58 = (Integer.rotateRight(-47215654 ^ var1, 18) + -1390440799) * -47215653;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 954054861 ^ 1075258793) + 1075258793));
                    var3 -= 2;
                    break;
                case -788494316:
                    int var57 = Integer.rotateLeft(-86587644 ^ var1, 18) - 1683994807;
                    throw null;
                case -536139641:
                    int var55 = (Integer.rotateLeft(-2088360751 ^ var1, 3) + -241429366) * -2088360751;
                    var55 = (int)(4698533058139450191L ^ var1 ^ -1681950312363380808L);
                    Cls_492(mc.field_1690, this.id_0643);
                    this.id_0643 = null;

                    try {
                        var2 = (var1 ^ -2040440878 ^ 1075258793) + 1075258793 ^ -724707412 ^ -724707412;
                    } catch (ArithmeticException var9) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -2040440878 ^ 1075258793) + 1075258793));
                    }

                    var3 -= 2;
                    break;
                case -464869811:
                    int var54 = (Integer.rotateLeft(-264087240 ^ var1, 17) + 476474627) * -264087239;

                    try {
                        var3 += 5;
                        var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 + 1870501485 - 1870501485;
                    } catch (NoSuchElementException var5) {
                        var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793;
                    }

                    var3 -= 3;
                    break;
                case -265690281:
                    int var53 = (Integer.rotateRight(-27001897 ^ var1, 18) - -763814332) * -27001897;

                    try {
                        var3 += 4;
                        var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ -811611936 ^ -811611936;
                    } catch (IllegalArgumentException var7) {
                        var2 = (int)((var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ 4569441074283759440L ^ 4569441074283759440L);
                    }

                    var3 += 5;
                    break;
                case -131258186:
                    int var51 = (Integer.rotateRight(408087218 ^ var1, 6) + -160953655) * 408087219;
                    var51 = (int)(-1975225267933083537L ^ var1 ^ -3216750726298966788L);
                    var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793;
                    var3++;
                    break;
                case 23913669:
                    int var47 = (Integer.rotateLeft(1580461812 ^ var1, 14) - 1822920391) * 1580461813;
                    if (this.id_0643 != null) {
                        var47 = (int)(-6282952347796396499L ^ var1 ^ 950661344413940813L);
                        var2 = (var1 ^ -744358025 ^ 1075258793) + 1075258793 ^ 929919671 ^ 929919671;
                        var47 = (int)(-4161309493633283941L ^ var1 ^ -2067007377264074415L);
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -536139641 ^ 1075258793) + 1075258793));
                    } else {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -2040440878 ^ 1075258793) + 1075258793));
                        var47 = (Integer.rotateRight(994206166 ^ var1, 10) - 828864549) * 994206167;
                        var3 += 4;
                    }
                    break;
                case 218245089:
                    int var46 = Integer.rotateLeft(-434008760 ^ var1, 15) + -496125197;

                    try {
                        if ((-2176077807341079033L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = (int)((var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ -8844630272335164047L ^ -8844630272335164047L);
                    } catch (UnsupportedOperationException var8) {
                        var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ -2121437416 ^ -2121437416;
                    }

                    var3 -= 5;
                    break;
                case 459013948:
                    int var43 = Integer.rotateRight(-1968505842 ^ var1, 4) - -820894483;
                    var2 = (var1 ^ 2039574621 ^ 1075258793) + 1075258793;
                    var43 = Integer.rotateRight(614850562 ^ var1, 7) + 1953742713;
                    var43 = (int)(-6437935075321871157L ^ var1 ^ 4981531360074195102L);
                    var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 + -1365525068 - -1365525068;
                    var3 += 5;
                    break;
                case 817992611:
                    int var40 = Integer.rotateLeft(1502938060 ^ var1, 14) - -580315921;
                    var2 = (var1 ^ 103422604 ^ 1075258793) + 1075258793 + -747347432 - -747347432;
                    var40 = Integer.rotateLeft(-1895827452 ^ var1, 4) - 1432135607;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 829937616 ^ 1075258793) + 1075258793));
                    var40 = Integer.rotateLeft(-40117752 ^ var1, 18) + -1170405837;
                    var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ -637527977 ^ -637527977;
                    var3 -= 2;
                    break;
                case 954054861:
                    int var36 = (Integer.rotateRight(-360564749 ^ var1, 16) + 1780639144) * -360564749;
                    if (id_5194()) {
                        var36 = (int)(-6365792705570398002L ^ var1 ^ -5767648927977643391L);
                        var2 = (var1 ^ 2116763312 ^ 1075258793) + 1075258793;
                        var36 = (int)(7348502889484927332L ^ var1 ^ -4786339113421806041L);
                        var2 = (var1 ^ -788494316 ^ 1075258793) + 1075258793 + 1064600813 - 1064600813;
                    } else {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 17530551 ^ 1075258793) + 1075258793));
                        var36 = Integer.rotateLeft(-1268120956 ^ var1, 9) - -583799497;
                        var2 = (var1 ^ 23913669 ^ 1075258793) + 1075258793 + -1928304283 - -1928304283;
                        var3 -= 2;
                    }
                    break;
                case 1387938682:
                    int var34 = (Integer.rotateLeft(-342132875 ^ var1, 16) - -1942940058) * -342132875;
                    var34 = (int)(2966140733529320271L ^ var1 ^ 5755744472239046530L);

                    try {
                        if ((-2811329600035715121L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 + -822801116 - -822801116;
                    } catch (UnsupportedOperationException var6) {
                        var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793;
                    }

                    var3 -= 2;
                    break;
                case 1682212412:
                    int var30 = (Integer.rotateRight(2004945590 ^ var1, 17) - 2097015621) * 2004945591;
                    var2 = (var1 ^ -1731885872 ^ 1075258793) + 1075258793 ^ -2128661222 ^ -2128661222;
                    var30 = Integer.rotateRight(586180770 ^ var1, 7) + 1064979161;
                    var2 = (int)((var1 ^ -376919243 ^ 1075258793) + 1075258793 ^ 5289872571455135593L ^ 5289872571455135593L);
                    var30 = Integer.rotateLeft(-264295931 ^ var1, 17) - 470005206;
                    var30 = (int)(3642713050333899599L ^ var1 ^ -792489385957668662L);
                    var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 ^ -1868812688 ^ -1868812688;
                    var3 += 3;
                    break;
                case 2012966496:
                    int var26 = (Integer.rotateLeft(-1276195555 ^ var1, 9) - -834112066) * -1276195555;
                    var26 = (int)(8168512813901605711L ^ var1 ^ 4265052995579367273L);
                    var2 = (var1 ^ -112072496 ^ 1075258793) + 1075258793 + 1629890607 - 1629890607;
                    var26 = Integer.rotateRight(1160135726 ^ var1, 11) - 1677713613;
                    var2 = (int)((var1 ^ 85787812 ^ 1075258793) + 1075258793 ^ -2366668395881700227L ^ -2366668395881700227L);
                    var26 = (Integer.rotateRight(664139739 ^ var1, 7) + -813260096) * 664139739;
                    var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(-761178240 ^ var1, 13) + -2048444485;
                    var2 = (var1 ^ 954054861 ^ 1075258793) + 1075258793 + -709159497 - -709159497;
            }
        }
    }

    public float id_5195() {
        int var1 = -569619180;
        var1 = Integer.rotateLeft(var1 * 1175490499, 21) ^ -1391701399;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 888668923;
        if ((var2 ^ var1) != 888668923) {
            int var10000 = (-353087505 ^ var1) - 1601966377;
        }

        return this.id_4198;
    }

    public void id_2106(double var1, double var3) {
        float var5 = this.id_5186.id_0175();
        this.id_4198 += (float)var1 * 0.15F * var5;
        this.Cls_352 += (float)var3 * 0.15F * var5;
        this.id_5196();
    }

    public static FreeLookModule id_5197() {
        int var0 = Cls_573.id_5198(1654094160);
        int var1 = var0 ^ -2061590554;
        if ((var1 ^ var0) != -2061590554) {
            int var10000 = (Integer.rotateRight(-410392906 ^ var0, 15) - 235966277) * -410392905;
        }

        return id_5183;
    }

    private static String[] x4y1aneqdao(String var0) {
        return var0.split("\b\u0016", -1);
    }

    private void id_5188(Cls_024 var1) {
        int var4 = 0;
        int var2 = -224129916;
        var2 = Integer.rotateLeft(var2 * 794462317, 8) ^ -1466839473;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 13);
        int var3 = Integer.reverse(Integer.reverse((var2 ^ 458326875 ^ -463191489) + -463191489));

        while (true) {
            var4 = var3 - -463191489 ^ -463191489 ^ var2;
            if (var4 > -72890845) {
                if (var4 > 462601509) {
                    if (var4 > 1536152762) {
                        if (var4 == 1940090851) {
                            int var46 = (Integer.rotateLeft(-110455816 ^ var2, 18) + 944081475) * -110455815;
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 577846688 ^ -463191489) + -463191489));
                            var46 = Integer.rotateRight(-819562429 ^ var2, 12) + 436612952;
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1700849159 ^ -463191489) + -463191489));
                            var46 = (Integer.rotateLeft(-1385034031 ^ var2, 8) + 86862474) * -1385034031;
                            var46 = (int)(8052613069879438159L ^ var2 ^ -4852484450032192944L);
                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489;
                            var4 -= 4;
                            continue;
                        }

                        if (var4 == 1979398309) {
                            int var42 = Integer.rotateLeft(-1276531479 ^ var2, 9) + -844525710;
                            var42 = (int)(8168125459391114063L ^ var2 ^ -515518008874414233L);
                            var3 = (var2 ^ 629161206 ^ -463191489) + -463191489 ^ -1677893251 ^ -1677893251;
                            var42 = Integer.rotateLeft(215270057 ^ var2, 4) + -1843318350;
                            var42 = (int)(-3574049870692684977L ^ var2 ^ 2618987331775377693L);
                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489;
                            continue;
                        }

                        int var10000 = Integer.rotateRight(-1715832574 ^ var2, 6) + -1577957767;
                        if (var4 == 2076581891) {
                            var10000 = Integer.rotateRight(-1784025270 ^ var2, 5) + 603035953;
                            var10000 = (int)(-4835087113640670738L ^ var2 ^ 6824825293496833053L);
                            var3 = (var2 ^ -1272245381 ^ -463191489) + -463191489 + 1883353575 - 1883353575;
                            var10000 = (int)(8791551118873134698L ^ var2 ^ 5126150317837343186L);
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 458326875 ^ -463191489) + -463191489));
                            var4++;
                            continue;
                        }
                    } else {
                        if (var4 == 931862825) {
                            int var51 = Integer.rotateLeft(1214547241 ^ var2, 12) + -930496718;
                            var51 = (int)(-8442513085891810481L ^ var2 ^ -6099981546813867907L);
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1707029101 ^ -463191489) + -463191489));
                            var51 = (Integer.rotateRight(-1360608174 ^ var2, 8) + 844064041) * -1360608173;
                            var51 = (int)(7639062810197445726L ^ var2 ^ 3692610697186474455L);
                            var3 = (var2 ^ -795345278 ^ -463191489) + -463191489 + -320175652 - -320175652;
                            var51 = (int)(-4755039065590689473L ^ var2 ^ -7556116538364210732L);
                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489;
                            var4 -= 2;
                            continue;
                        }

                        if (var4 == 1536152762) {
                            int var50 = Integer.rotateRight(1983065543 ^ var2, 17) - 1418734164;
                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 + 2067619825 - 2067619825;
                            var4 += 5;
                            continue;
                        }
                    }
                } else if (var4 > 148823835) {
                    if (var4 == 163773346) {
                        int var61 = Integer.rotateRight(-104342514 ^ var2, 18) - 1133593837;
                        var3 = (var2 ^ -396988680 ^ -463191489) + -463191489 ^ 177899679 ^ 177899679;
                        var61 = (Integer.rotateLeft(1309541500 ^ var2, 12) - 2014325311) * 1309541501;
                        var3 = (int)((var2 ^ 458326875 ^ -463191489) + -463191489 ^ -5863660420931634030L ^ -5863660420931634030L);
                        var4 += 3;
                        continue;
                    }

                    if (var4 == 458326875) {
                        int var57 = (Integer.rotateLeft(1768889689 ^ var2, 16) + -925750014) * 1768889689;
                        var57 = (int)(-6062492280624452785L ^ var2 ^ -7225881453656475030L);
                        if (Cls_834.id_0021()) {
                            try {
                                if ((-3630851749349772529L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = (var2 ^ 135199575 ^ -463191489) + -463191489 ^ 1404647465 ^ 1404647465;
                            } catch (NoSuchElementException var9) {
                                var3 = (var2 ^ 135199575 ^ -463191489) + -463191489 + -329048439 - -329048439;
                            }

                            var4 += 2;
                        } else {
                            var57 = (int)(-9134678551851538185L ^ var2 ^ -3894861924536897625L);
                            var3 = (var2 ^ 1073627055 ^ -463191489) + -463191489;
                            var57 = (int)(7743180268065970786L ^ var2 ^ 7470266125698431803L);
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 462601509 ^ -463191489) + -463191489));
                        }
                        continue;
                    }

                    if (var4 == 462601509) {
                        int var56 = (Integer.rotateRight(204366547 ^ var2, 4) + 2113640136) * 204366547;
                        Cls_834.id_0022();
                        throw null;
                    }
                } else {
                    if (var4 == 135199575) {
                        int var68 = Integer.rotateRight(1894537734 ^ var2, 17) - -1325627915;
                        if (mc.field_1724 != null) {
                            var68 = (int)(-1513175924867005938L ^ var2 ^ -4578423652806394927L);
                            var3 = (var2 ^ -1993309799 ^ -463191489) + -463191489;
                            var4 += 4;
                        } else {
                            try {
                                var4 += 5;
                                var3 = Integer.reverse(Integer.reverse((var2 ^ -1238851333 ^ -463191489) + -463191489));
                            } catch (NoSuchElementException var10) {
                                var3 = (int)((var2 ^ -1238851333 ^ -463191489) + -463191489 ^ -618639072263930666L ^ -618639072263930666L);
                            }

                            var4--;
                        }
                        continue;
                    }

                    if (var4 == 148823835) {
                        int var64 = Integer.rotateLeft(1488706893 ^ var2, 14) - -1021482098;
                        var64 = (int)(-7347214391536456881L ^ var2 ^ 1986231584129849795L);
                        var3 = (var2 ^ -151878630 ^ -463191489) + -463191489 ^ -2042672583 ^ -2042672583;
                        var64 = (Integer.rotateLeft(2021618073 ^ var2, 18) + -1681104702) * 2021618073;
                        var64 = (int)(-4986083316293375153L ^ var2 ^ 4771707953658517578L);
                        var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 ^ 203250904 ^ 203250904;
                        var4 -= 3;
                        continue;
                    }

                    int var63 = (Integer.rotateRight(451848534 ^ var2, 6) - 1195647141) * 451848535;
                }
            } else if (var4 > -1749512259) {
                if (var4 > -881688659) {
                    if (var4 == -737989544) {
                        int var75 = (Integer.rotateLeft(-1393839920 ^ var2, 8) + -186120085) * -1393839919;

                        try {
                            if ((-2966610530689810943L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 ^ 320168130 ^ 320168130;
                        } catch (ArithmeticException var6) {
                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 + 1357373673 - 1357373673;
                        }

                        var4 -= 2;
                        continue;
                    }

                    if (var4 == -358660533) {
                        int var73 = Integer.rotateRight(-150257745 ^ var2, 17) - -289778324;
                        var73 = (int)(-8122065794322066629L ^ var2 ^ -4822701430163852480L);
                        var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 + 794403973 - 794403973;
                        continue;
                    }

                    int var70 = Integer.rotateLeft(-1958148536 ^ var2, 4) + -499817997;
                    if (var4 == -72890845) {
                        var70 = (Integer.rotateRight(158121078 ^ var2, 4) - 680030597) * 158121079;
                        var3 = (int)((var2 ^ 297060438 ^ -463191489) + -463191489 ^ -7408848051738151730L ^ -7408848051738151730L);
                        var70 = (Integer.rotateLeft(-553093124 ^ var2, 14) - 107226815) * -553093123;

                        try {
                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 + -1737565139 - -1737565139;
                        } catch (ArithmeticException var8) {
                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 + 597709296 - 597709296;
                        }

                        var4 += 3;
                        continue;
                    }
                } else {
                    if (var4 == -1238851333) {
                        int var77 = Integer.rotateLeft(-613652159 ^ var2, 14) + -1770103270;
                        var77 = (int)(1864146631836101455L ^ var2 ^ 8325048059653889644L);
                        return;
                    }

                    if (var4 == -881688659) {
                        int var76 = Integer.rotateRight(700876487 ^ var2, 8) - 325579092;

                        try {
                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 + -956032552 - -956032552;
                        } catch (ArithmeticException var5) {
                            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 ^ 571500239 ^ 571500239;
                        }

                        var4 += 4;
                        continue;
                    }
                }
            } else if (var4 > -1960340251) {
                if (var4 == -1882379873) {
                    int var82 = Integer.rotateRight(742355247 ^ var2, 8) - 1611420652;
                    var3 = Integer.reverse(Integer.reverse((var2 ^ 458326875 ^ -463191489) + -463191489));
                    continue;
                }

                if (var4 == -1749512259) {
                    int var80 = Integer.rotateRight(-132457718 ^ var2, 18) + 262022513;
                    var80 = (int)(1925587754141105606L ^ var2 ^ -2105249845145266013L);
                    var3 = (var2 ^ 458326875 ^ -463191489) + -463191489;
                    var4 -= 5;
                    continue;
                }

                int var79 = (Integer.rotateLeft(-877100164 ^ var2, 12) - -1347056833) * -877100163;
            } else {
                if (var4 == -1993309799) {
                    int var86 = (Integer.rotateLeft(1841860344 ^ var2, 16) + 1336340291) * 1841860345;
                    this.id_5193();
                    this.id_5196();
                    return;
                }

                if (var4 == -1960340251) {
                    int var84 = (Integer.rotateRight(1848907027 ^ var2, 16) + 1554787464) * 1848907027;
                    var3 = (int)((var2 ^ 1514038267 ^ -463191489) + -463191489 ^ -7368520881540867342L ^ -7368520881540867342L);
                    var84 = (Integer.rotateLeft(-770829900 ^ var2, 13) - 1947321351) * -770829899;

                    try {
                        if ((-5007582855007475831L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (var2 ^ 458326875 ^ -463191489) + -463191489;
                    } catch (UnsupportedOperationException var7) {
                        var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 ^ 1623467804 ^ 1623467804;
                    }

                    var4 -= 4;
                    continue;
                }
            }

            int var83 = Integer.rotateRight(-938046686 ^ var2, 12) + 1058568281;
            var3 = (var2 ^ 458326875 ^ -463191489) + -463191489 ^ 831066192 ^ 831066192;
        }
    }

    private static CallSite id_3540(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1877377791;
            var15 = Integer.rotateLeft(var15 * -786304491, 24) ^ 1074082711;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 2);
            var15 = var4 ^ var15;
            int var16 = var15 ^ -1321503492;
            if ((var16 ^ var15) != -1321503492) {
                int var10000 = (-555878909 ^ var15) - -1521486749;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_4811 ^ var1.hashCode() ^ var5 + Cls_595 ^ var8 * -1640124263 ^ id_4811, 15) ^ Cls_595);
            }

            String[] var9 = id_5199(new String(var7));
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

    private static CallSite jup4oclj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ pwj12uzzbzr2p ^ var1.hashCode() ^ var5 + whrsva9p + var8 * -2048052921) + pwj12uzzbzr2p) ^ whrsva9p
                );
            }

            String[] var9 = x4y1aneqdao(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static void Cls_492(class_315 var0, class_5498 var1) {
        int var2 = Cls_573.id_5198(1424127047);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 16);
        int var3 = var2 ^ -1841267256;
        if ((var3 ^ var2) != -1841267256) {
            int var10000 = Integer.rotateRight(-962459249 ^ var2, 11) - 301778828;
        }

        var0.method_31043(var1);
    }

    private static String id_5200(String var0, int var1, int var2, int var3) {
        int var6 = 469783921;
        var6 = Integer.rotateLeft(var6 * -1788320811, 23) ^ -107103884;
        var6 = var2 ^ var6;
        var6 = Integer.rotateRight(var3 ^ var6, 25);
        int var7 = var6 ^ 171999583;
        if ((var7 ^ var6) != 171999583) {
            int var10000 = (373347374 ^ var6) - 613741074;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1991450379 ^ var2 ^ var5 * -1140547667 ^ id_5189, 11) ^ id_5190);
        }

        return new String(var4);
    }

    public boolean id_2277() {
        int var1 = 882851646;
        var1 = Integer.rotateLeft(var1 * 2059822591, 5) ^ 1124216640;
        int var2 = var1 ^ 1984672511;
        if ((var2 ^ var1) != 1984672511) {
            int var10000 = (1121226177 ^ var1) + -257551404;
        }

        return this.id_5185.id_0328();
    }

    private void id_5196() {
        try {
            int var1 = -1046316111;
            var1 = Integer.rotateLeft(var1 * -223444689, 7) ^ 1608065210;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 19);
            int var2 = var1 ^ 2105285449;
            if ((var2 ^ var1) != 2105285449) {
                int var10000 = (-1126276872 ^ var1) - -2073206306;
            }

            if ((974 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!this.id_2472.id_0179()) {
            this.Cls_352 = class_3532.method_15363(
                this.Cls_352, Float.intBitsToFloat(-62220369 ^ 1056872367), Float.intBitsToFloat(Integer.rotateLeft(756325516 ^ 756342328, 16))
            );
        }
    }

    private void id_5193() {
        int var1 = -1751506711;
        var1 = Integer.rotateLeft(var1 * -1789428467, 15) ^ -1950460148;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ -1962805419;
        if ((var2 ^ var1) != -1962805419) {
            int var10000 = (479975356 ^ var1) - -473480914;
        }

        if (mc.field_1690 != null) {
            mc.field_1690.method_31043(this.id_5185.id_0328() ? class_5498.field_26666 : class_5498.field_26665);
        }
    }

    public float id_5201() {
        int var1 = Cls_573.id_5198(1074389534);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 517674907;
        if ((var2 ^ var1) != 517674907) {
            int var10000 = Integer.rotateLeft(1590883717 ^ var1, 14) - 2145999446;
            var10000 = (int)(-7178636959528195249L ^ var1 ^ 5332406107266127121L);
        }

        return this.Cls_352;
    }

    private static boolean id_5194() {
        int var0 = 191222454;
        var0 = Integer.rotateLeft(var0 * 18788077, 10) ^ 804780786;
        int var1 = var0 ^ -1045409150;
        if ((var1 ^ var0) != -1045409150) {
            int var10000 = (-891977676 ^ var0) - 1232396040;
        }

        return Cls_834.id_0025();
    }

    private static float id_5192(class_746 var0) {
        int var1 = -37873310;
        var1 = Integer.rotateLeft(var1 * -1785922109, 25) ^ 1237097710;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ -514977038;
        if ((var2 ^ var1) != -514977038) {
            int var10000 = (485493648 ^ var1) - -935314690;
        }

        return var0.method_36455();
    }

    private static String[] id_5199(String var0) {
        int var5 = 1545899419;
        var5 = Integer.rotateLeft(var5 * -2107476509, 11) ^ 1144794881;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 23);
        int var6 = var5 ^ -1402912428;
        if ((var6 ^ var5) != -1402912428) {
            int var10000 = (-263861041 ^ var5) - 1650933603;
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

    private static void id_5191() {
        int var0 = -1192525437;
        var0 = Integer.rotateLeft(var0 * -752922281, 14) ^ 943476287;
        int var1 = var0 ^ -1421572822;
        if ((var1 ^ var0) != -1421572822) {
            int var10000 = (330237097 ^ var0) + 1784869975;
        }

        Cls_834.id_0022();
    }
}
