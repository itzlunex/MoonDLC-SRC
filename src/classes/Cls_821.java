package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.fabricmc.loader.api.FabricLoader;
import us.movy.moondlc.Moondlc;

public class Cls_821 implements Cls_412 {
    private boolean id_7300 = false;
    private boolean id_8646;
    private final Cls_255<Cls_063> id_4857 = this::id_11605;
    private final Cls_255<Cls_024> id_11606 = this::id_3029;
    private static final int id_11607 = -692693910;
    private static final int id_9941 = -1803773389;
    private static final int gkbd16tk = -1750404378;
    private static final int bn8i6r7fn1a22 = 1392288955;

    public Cls_821() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }



    private static String id_3456(String var0, int var1, int var2, int var3) {
        int var6 = id_5728.id_11277(659309898);
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 2);
        var6 = Integer.rotateRight(var1 ^ var6, 25);
        int var7 = var6 ^ 847106313;
        if ((var7 ^ var6) != 847106313) {
            int var10000 = Integer.rotateRight(355570755 ^ var6, 5) + -1788964008;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 461725135 ^ var2 - var5) + id_9941, 15) ^ id_11607 + var5 * -1953464359);
        }

        return new String(var4);
    }

    private void id_3029(Cls_024 var1) {
        int var4 = 0;
        int var2 = -1864471189;
        var2 = Integer.rotateLeft(var2 * 950504591, 17) ^ -1956816637;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 18);
        int var3 = Integer.reverse(Integer.reverse(var2 ^ -1969074282));

        while (true) {
            switch (var3 ^ var2) {
                case -1999663307:
                    int var80 = Integer.rotateLeft(1034064421 ^ var2, 10) - 2064470454;
                    var80 = (int)(-67487919965410481L ^ var2 ^ -8844925519696210959L);
                    if (mc.method_1558() != null) {
                        var80 = (int)(-904581097727386793L ^ var2 ^ 7917682642081303349L);
                        var3 = (int)(var2 ^ -924225379 ^ 7564246731726035274L ^ 7564246731726035274L);
                    } else {
                        var80 = (int)(-6711666219052012652L ^ var2 ^ 4842698252590442599L);
                        var3 = var2 ^ 106155416;
                        var4 += 4;
                    }
                    break;
                case -1969074282:
                    int var78 = (Integer.rotateLeft(458514101 ^ var2, 6) - 1402279718) * 458514101;
                    var78 = (int)(-2745242455261254833L ^ var2 ^ 2044778379285634588L);
                    if (this.id_8646) {
                        try {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1428715393));
                        } catch (NoSuchElementException var15) {
                            var3 = var2 ^ 1428715393 ^ -1628965115 ^ -1628965115;
                        }

                        var4 += 5;
                    } else {
                        try {
                            var3 = (int)(var2 ^ 106155416 ^ 3379166820158683361L ^ 3379166820158683361L);
                        } catch (IllegalStateException var14) {
                            var3 = (var2 ^ 106155416) + -1495385044 - -1495385044;
                        }
                    }
                    break;
                case -1763836227:
                    int var75 = (Integer.rotateLeft(-276753251 ^ var2, 16) - 83828286) * -276753251;
                    var75 = (int)(3257152152544799567L ^ var2 ^ -8633256337209690186L);
                    var3 = var2 ^ 2138154523 ^ -1485189294 ^ -1485189294;
                    var75 = Integer.rotateRight(-636080089 ^ var2, 14) - 1829598196;

                    try {
                        var4 += 2;
                        if ((1500500254830694465L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = (var2 ^ -1969074282) + 2105342648 - 2105342648;
                    } catch (ArithmeticException var11) {
                        var3 = var2 ^ -1969074282;
                    }

                    var4++;
                    break;
                case -1154170992:
                    int var74 = Integer.rotateLeft(-344707284 ^ var2, 16) - -2022746737;
                    if (mc.field_1724 != null) {
                        var3 = (var2 ^ 1222170194) + -1316586357 - -1316586357;
                    } else {
                        try {
                            var4 += 3;
                            if ((7505833633189920281L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 ^ 106155416));
                        } catch (IllegalStateException var20) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 106155416));
                        }

                        var4--;
                    }
                    break;
                case -969968466:
                    int var72 = Integer.rotateLeft(1694861197 ^ var2, 15) - 1074334030;
                    var72 = (int)(-6361570112078288049L ^ var2 ^ -5904074963023240513L);

                    try {
                        var4 += 3;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1969074282));
                    } catch (NoSuchElementException var12) {
                        var3 = var2 ^ -1969074282 ^ -2034127620 ^ -2034127620;
                    }

                    var4 += 3;
                    break;
                case -924225379:
                    int var71 = Integer.rotateRight(-1399445789 ^ var2, 8) + -359902024;
                    if (!FabricLoader.getInstance().isModLoaded("viafab".concat("ricplus"))) {
                        try {
                            var4 += 3;
                            if ((8487334045727327253L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (int)(var2 ^ 106155416 ^ 3003006201645004831L ^ 3003006201645004831L);
                        } catch (IllegalArgumentException var19) {
                            var3 = var2 ^ 106155416;
                        }
                    } else {
                        try {
                            var4 += 4;
                            var3 = (int)(var2 ^ 106155416 ^ 9067772382988037661L ^ 9067772382988037661L);
                        } catch (IllegalArgumentException var18) {
                            var3 = (var2 ^ 106155416) + -420191349 - -420191349;
                        }

                        var4 -= 3;
                    }
                    break;
                case -654105164:
                    int var69 = Integer.rotateLeft(-1540801472 ^ var2, 7) + -446960901;
                    var3 = var2 ^ -1100513976;
                    var69 = Integer.rotateLeft(110826220 ^ var2, 3) - -786110001;

                    try {
                        var4 += 2;
                        if ((5453743035936266575L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = var2 ^ -1969074282;
                    } catch (UnsupportedOperationException var9) {
                        var3 = var2 ^ -1969074282 ^ -30587662 ^ -30587662;
                    }

                    var4--;
                    break;
                case -393222991:
                    int var66 = Integer.rotateRight(1102035823 ^ var2, 11) - -123383380;
                    var3 = var2 ^ 1574534635;
                    var66 = (Integer.rotateLeft(-1833240423 ^ var2, 5) + -922633790) * -1833240423;
                    var66 = (int)(5766954585890810703L ^ var2 ^ 5780514270189522369L);

                    try {
                        var4 += 5;
                        if ((-369363078409052639L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (var2 ^ -1969074282) + 250120933 - 250120933;
                    } catch (NoSuchElementException var7) {
                        var3 = var2 ^ -1969074282;
                    }
                    break;
                case -261000459:
                    int var65 = (Integer.rotateRight(-275190309 ^ var2, 16) + 132279488) * -275190309;
                    var3 = var2 ^ -1969074282 ^ -645761901 ^ -645761901;
                    var4++;
                    break;
                case -244522919:
                    int var64 = (Integer.rotateLeft(-1494575816 ^ var2, 7) + 986034435) * -1494575815;

                    try {
                        var4 -= 2;
                        if ((-6251156004559663595L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = var2 ^ -1969074282 ^ -1334202871 ^ -1334202871;
                    } catch (ArithmeticException var10) {
                        var3 = (int)(var2 ^ -1969074282 ^ -3566167287055080332L ^ -3566167287055080332L);
                    }
                    break;
                case -230016157:
                    int var62 = (Integer.rotateRight(2042310231 ^ var2, 18) - -1039647804) * 2042310231;
                    var3 = var2 ^ -1710503299 ^ -281406000 ^ -281406000;
                    var62 = Integer.rotateRight(-1194102206 ^ var2, 10) + 1710781753;

                    try {
                        var4 -= 5;
                        var3 = (var2 ^ -1969074282) + -1454218072 - -1454218072;
                    } catch (NoSuchElementException var5) {
                        var3 = (var2 ^ -1969074282) + -881243932 - -881243932;
                    }

                    var4 -= 3;
                    break;
                case 62774089:
                    int var60 = Integer.rotateLeft(1861396705 ^ var2, 16) + 1941967482;
                    var60 = (int)(-6034815958045627569L ^ var2 ^ -1096482360805231279L);
                    return;
                case 106155416:
                    int var59 = (Integer.rotateRight(-1067970694 ^ var2, 11) + 1325891329) * -1067970693;
                    return;
                case 548647653:
                    int var58 = (Integer.rotateLeft(187226040 ^ var2, 4) + 1582284419) * 187226041;

                    try {
                        if ((58478945785292177L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1969074282));
                    } catch (IllegalArgumentException var8) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1969074282));
                    }

                    var4 += 5;
                    break;
                case 717291725:
                    int var55 = (Integer.rotateLeft(-1908051592 ^ var2, 4) + 1053187267) * -1908051591;
                    var55 = (int)(-3781601567232698222L ^ var2 ^ -1755609310252877093L);
                    var3 = (var2 ^ -1885149816) + 704681322 - 704681322;
                    var55 = (int)(-3470001795086787856L ^ var2 ^ -2670089808352234911L);
                    var3 = var2 ^ -1969074282 ^ -199964269 ^ -199964269;
                    break;
                case 825555934:
                    int var54 = Integer.rotateLeft(1686066784 ^ var2, 15) + 801707227;

                    try {
                        var4 += 4;
                        if ((-7865950419959098919L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = var2 ^ -1969074282;
                    } catch (NoSuchElementException var13) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1969074282));
                    }

                    var4 -= 5;
                    break;
                case 899094455:
                    int var51 = Integer.rotateLeft(866805697 ^ var2, 9) + 1174417306;
                    var51 = (int)(-1073886426290656433L ^ var2 ^ 7964760089464164320L);
                    var3 = var2 ^ 1381322143 ^ 1376228302 ^ 1376228302;
                    var51 = (Integer.rotateRight(-941230785 ^ var2, 11) - 959861212) * -941230785;

                    try {
                        var4++;
                        if ((3930232738851179073L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = var2 ^ -1969074282;
                    } catch (IllegalStateException var6) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1969074282));
                    }

                    var4++;
                    break;
                case 1031093217:
                    int var48 = (Integer.rotateRight(-820864005 ^ var2, 12) + 396264096) * -820864005;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1966912150));
                    var48 = Integer.rotateLeft(315381697 ^ var2, 5) + 1260142490;
                    var48 = (int)(-3423023805359658161L ^ var2 ^ 1047231061823065388L);
                    var3 = (int)(var2 ^ -1969074282 ^ 2058822488104682685L ^ 2058822488104682685L);
                    break;
                case 1222170194:
                    int var46 = (Integer.rotateRight(1920462647 ^ var2, 17) - -521955612) * 1920462647;
                    if (mc.field_1724.field_6012 > (-761673820 ^ -761673792)) {
                        try {
                            var4 -= 3;
                            if ((6966673238183844181L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = var2 ^ -1999663307;
                        } catch (IllegalStateException var17) {
                            var3 = var2 ^ -1999663307 ^ 419549122 ^ 419549122;
                        }
                    } else {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -276038228));
                        var46 = Integer.rotateLeft(-301291388 ^ var2, 16) - -676853961;
                        var3 = (int)(var2 ^ 106155416 ^ -8951579005005647440L ^ -8951579005005647440L);
                    }
                    break;
                case 1428715393:
                    int var42 = Integer.rotateLeft(-1581428855 ^ var2, 7) + -1706409774;
                    var42 = (int)(7138172098284153679L ^ var2 ^ 4474470378252102606L);
                    if (!this.id_7300) {
                        var42 = (int)(-4978667041909572595L ^ var2 ^ -8351647736189364223L);
                        var3 = var2 ^ 1540180635;
                        var42 = (int)(-8870898235594746321L ^ var2 ^ -8688352103967972327L);
                        var3 = var2 ^ -1154170992;
                        var4 += 4;
                    } else {
                        try {
                            var4 += 2;
                            var3 = (int)(var2 ^ 62774089 ^ -4664297476557498269L ^ -4664297476557498269L);
                        } catch (UnsupportedOperationException var16) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 62774089));
                        }
                    }
                    break;
                case 1551367785:
                    int var38 = (Integer.rotateLeft(-340690159 ^ var2, 16) + -1898215862) * -340690159;
                    var38 = (int)(2955440166108719951L ^ var2 ^ 6280413828827709398L);
                    var3 = var2 ^ -1969074282 ^ 722638281 ^ 722638281;
                    var38 = (Integer.rotateLeft(240760913 ^ var2, 4) + -1053101814) * 240760913;
                    var38 = (int)(-3680823616664704177L ^ var2 ^ -3339274975235787769L);
                    var4 -= 3;
                    break;
                case 2092530643:
                    int var34 = (Integer.rotateRight(2137359926 ^ var2, 18) - 1906892741) * 2137359927;
                    var3 = (int)(var2 ^ 1487399338 ^ 4143835806849154061L ^ 4143835806849154061L);
                    var34 = Integer.rotateRight(1795512970 ^ var2, 16) + -100428303;
                    var3 = (var2 ^ -1969074282) + 1014725081 - 1014725081;
                    var34 = (Integer.rotateLeft(-2122282991 ^ var2, 3) + -1293018806) * -2122282991;
                    var34 = (int)(4841974520465386319L ^ var2 ^ -5681146781468382283L);
                    break;
                default:
                    int var10000 = (Integer.rotateRight(1873123475 ^ var2, 16) + -1989469944) * 1873123475;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1969074282));
            }
        }
    }

    private static CallSite muwkvewg34g1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ gkbd16tk ^ var1.hashCode() ^ var5 + bn8i6r7fn1a22 ^ var8 * -637847 ^ gkbd16tk, 14) ^ bn8i6r7fn1a22
                );
            }

            String[] var9 = q3phssney(new String(var7));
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

    private void id_11605(Cls_063 var1) {
        int var2 = 1728512837;
        var2 = Integer.rotateLeft(var2 * -1871096815, 11) ^ 1583231441;
        int var3 = var2 ^ 1460596704;
        if ((var3 ^ var2) != 1460596704) {
            int var10000 = (805956773 ^ var2) - -1909125469;
        }

        this.id_8646 = true;
        this.id_7300 = false;
    }

    private static String[] q3phssney(String var0) {
        return var0.split("\u0003\u001a", -1);
    }
}
