package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_3532;

public final class Cls_770 {
    private static final float id_6307 = 1.0E-5F;
    private float id_2810;
    private float id_4636;
    private float id_11152 = Float.intBitsToFloat(-1330692024 - 820985928);
    private static final int id_6905 = -1563604375;
    private static final int id_9093 = -970340021;
    private static final int q3puoii7ml = -557802719;
    private static final int ls34mj01ydqlg = 252114161;



    private static float id_8437(int var0) {
        int var1 = -1698224930;
        var1 = Integer.rotateLeft(var1 * 1230505311, 14) ^ 320806705;
        int var2 = var1 ^ 1396580977;
        if ((var2 ^ var1) != 1396580977) {
            int var10000 = (-906426705 ^ var1) - 1466377020;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_4137(float var0, float var1, float var2) {
        int var3 = 684289099;
        var3 = Integer.rotateLeft(var3 * -1983138333, 23) ^ 831142321;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var3, 16);
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 12);
        int var4 = var3 ^ 597510848;
        if ((var4 ^ var3) != 597510848) {
            int var10000 = (190064267 ^ var3) + 1946470870;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static String[] id_7223(String var0) {
        int var5 = Cls_069.id_1479(1741273976);
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1797987390;
        if ((var6 ^ var5) != 1797987390) {
            int var10000 = Integer.rotateRight(216180550 ^ var5, 4) - -1815093067;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_11153() {
        int var0 = -1935825904;
        var0 = Integer.rotateLeft(var0 * -1843409141, 9) ^ -976726416;
        int var1 = var0 ^ -353193188;
        if ((var1 ^ var0) != -353193188) {
            int var10000 = (1718556428 ^ var0) - -1023037154;
        }

        Cls_834.id_0022();
    }

    private static CallSite gfl5tgvuw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ q3puoii7ml ^ var1.hashCode() ^ var5 + ls34mj01ydqlg ^ var8 * -1015599407 ^ q3puoii7ml, 18)
                        ^ ls34mj01ydqlg
                );
            }

            String[] var9 = wg7899oh163k0(new String(var7));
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

    private void id_11154(float var1) {
        int var4 = 0;
        int var2 = -1047380727;
        var2 = Integer.rotateLeft(var2 * 113819215, 26) ^ -288495742;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 23);
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = Integer.reverse(Integer.reverse((var2 ^ 1088827009 ^ 1860677592) + 1860677592));

        while (true) {
            var4 = var3 - 1860677592 ^ 1860677592 ^ var2;
            if (var4 > 89447663) {
                if (var4 > 1088827009) {
                    if (var4 > 1342122733) {
                        if (var4 == 1549945385) {
                            int var46 = (Integer.rotateRight(73657399 ^ var2, 3) - -1938343452) * 73657399;
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -290030558 ^ 1860677592) + 1860677592));
                            var46 = (Integer.rotateRight(-362587854 ^ var2, 16) + 1717922889) * -362587853;
                            var3 = (var2 ^ 147316493 ^ 1860677592) + 1860677592 + 2041130673 - 2041130673;
                            var46 = (Integer.rotateRight(1477800447 ^ var2, 14) - -1359581924) * 1477800447;
                            var3 = (int)((var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ -7327996560096144554L ^ -7327996560096144554L);
                            var4 += 2;
                            continue;
                        }

                        if (var4 == 1563585887) {
                            int var40 = Integer.rotateLeft(1059290249 ^ var2, 10) + -1448496174;
                            var40 = (int)(-175127239286527153L ^ var2 ^ 6347967823238158066L);
                            var3 = (int)((var2 ^ 1376115407 ^ 1860677592) + 1860677592 ^ -4454257646443789044L ^ -4454257646443789044L);
                            var40 = (Integer.rotateLeft(2144624761 ^ var2, 18) + 2132102626) * 2144624761;
                            var40 = (int)(-4798921560795321521L ^ var2 ^ 7059536564362729244L);
                            var40 = (int)(-7872863675593184449L ^ var2 ^ 943164173885933738L);
                            var3 = (var2 ^ -1627192458 ^ 1860677592) + 1860677592 + 125315470 - 125315470;
                            var40 = (int)(-5229213239697021213L ^ var2 ^ -3893363397359516915L);
                            var3 = (int)((var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ 2198173627653434092L ^ 2198173627653434092L);
                            var4 += 2;
                            continue;
                        }

                        int var10000 = (Integer.rotateRight(-2043219370 ^ var2, 3) - 1157953445) * -2043219369;
                    } else {
                        if (var4 == 1209665033) {
                            int var51 = Integer.rotateRight(1447430695 ^ var2, 13) - 1993923060;
                            this.id_2810 = 0.0F;
                            this.id_4636 = 0.0F;
                            this.id_11152 = var1;

                            try {
                                var4++;
                                if ((5577128626360546631L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = (var2 ^ 189926076 ^ 1860677592) + 1860677592 + 818787140 - 818787140;
                            } catch (UnsupportedOperationException var9) {
                                var3 = (var2 ^ 189926076 ^ 1860677592) + 1860677592 ^ 1402981921 ^ 1402981921;
                            }

                            var4 += 3;
                            continue;
                        }

                        if (var4 == 1342122733) {
                            int var50 = Integer.rotateRight(1358267118 ^ var2, 13) - -770147827;

                            try {
                                if ((-9030504353588495077L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = (int)((var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ -3042005346971464419L ^ -3042005346971464419L);
                            } catch (IllegalStateException var8) {
                                var3 = (var2 ^ 1088827009 ^ 1860677592) + 1860677592 + -1011274348 - -1011274348;
                            }

                            var4 -= 5;
                            continue;
                        }

                        int var49 = (Integer.rotateRight(1255450943 ^ var2, 12) - 337518044) * 1255450943;
                    }
                } else if (var4 > 597623376) {
                    if (var4 == 1039784772) {
                        int var55 = (Integer.rotateRight(468798290 ^ var2, 6) + 1721089577) * 468798291;
                        var3 = (int)((var2 ^ 692494980 ^ 1860677592) + 1860677592 ^ 599063758664321407L ^ 599063758664321407L);
                        var55 = Integer.rotateRight(-285927901 ^ var2, 16) + -200585864;
                        var55 = (int)(-3358688289249428296L ^ var2 ^ -1664259591907176682L);
                        var3 = (int)((var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ 8243111525496526127L ^ 8243111525496526127L);
                        continue;
                    }

                    if (var4 == 1088827009) {
                        int var54 = Integer.rotateRight(164591563 ^ var2, 4) + 880615632;
                        if (id_11155(this.id_11152)) {
                            try {
                                var4 -= 2;
                                var3 = (var2 ^ 89447663 ^ 1860677592) + 1860677592;
                            } catch (IllegalArgumentException var10) {
                                var3 = (var2 ^ 89447663 ^ 1860677592) + 1860677592 ^ 113579243 ^ 113579243;
                            }

                            var4 -= 2;
                        } else {
                            var3 = (int)((var2 ^ 1209665033 ^ 1860677592) + 1860677592 ^ -6396511234480793268L ^ -6396511234480793268L);
                            var4 -= 4;
                        }
                        continue;
                    }

                    int var52 = (Integer.rotateLeft(2116021365 ^ var2, 18) - 1245397350) * 2116021365;
                    var52 = (int)(-4851148345934812337L ^ var2 ^ 8782163421831943307L);
                } else {
                    if (var4 == 189926076) {
                        int var59 = (Integer.rotateRight(261503283 ^ var2, 4) + -410088344) * 261503283;
                        return;
                    }

                    if (var4 == 597623376) {
                        int var58 = Integer.rotateLeft(1720804676 ^ var2, 15) - 1878581879;

                        try {
                            var4 -= 2;
                            if ((-5337990733964488447L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ 2028920516 ^ 2028920516;
                        } catch (UnsupportedOperationException var7) {
                            var3 = (var2 ^ 1088827009 ^ 1860677592) + 1860677592 + -1155758622 - -1155758622;
                        }

                        var4--;
                        continue;
                    }
                }
            } else if (var4 > -204639841) {
                if (var4 > -45835466) {
                    if (var4 == 76504462) {
                        int var65 = (Integer.rotateRight(2126296823 ^ var2, 18) - 1563936548) * 2126296823;
                        var3 = (var2 ^ 754625270 ^ 1860677592) + 1860677592 ^ 1947323193 ^ 1947323193;
                        var65 = Integer.rotateRight(-1903973530 ^ var2, 4) - 1179607189;

                        try {
                            var4 += 5;
                            if ((-8513448671095649231L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (var2 ^ 1088827009 ^ 1860677592) + 1860677592;
                        } catch (UnsupportedOperationException var5) {
                            var3 = (var2 ^ 1088827009 ^ 1860677592) + 1860677592 + -2080906542 - -2080906542;
                        }

                        var4 += 3;
                        continue;
                    }

                    if (var4 == 89447663) {
                        int var61 = Integer.rotateRight(461475599 ^ var2, 6) - 1494086156;
                        if (Math.abs(this.id_11152 - var1) > Float.intBitsToFloat(-1744252745 - 1625361163)) {
                            var61 = (int)(-3395263978965383659L ^ var2 ^ -3477901932611498990L);
                            var3 = (var2 ^ 512908762 ^ 1860677592) + 1860677592 + 1774541200 - 1774541200;
                            var61 = (int)(2500919789703638181L ^ var2 ^ -1736007103800284997L);
                            var3 = (var2 ^ 1209665033 ^ 1860677592) + 1860677592 + 1781717642 - 1781717642;
                        } else {
                            var3 = (var2 ^ -905011722 ^ 1860677592) + 1860677592;
                            var61 = (Integer.rotateRight(1522371635 ^ var2, 14) + 22124904) * 1522371635;
                            var3 = (int)((var2 ^ 189926076 ^ 1860677592) + 1860677592 ^ 5361656806531432579L ^ 5361656806531432579L);
                        }
                        continue;
                    }

                    int var60 = (Integer.rotateLeft(-732488076 ^ var2, 13) - -1159049401) * -732488075;
                } else {
                    if (var4 == -190942241) {
                        int var72 = (Integer.rotateLeft(967744881 ^ var2, 10) + 8564714) * 967744881;
                        var72 = (int)(-352350268662944945L ^ var2 ^ -7212370654774404119L);
                        var3 = (int)((var2 ^ 564229530 ^ 1860677592) + 1860677592 ^ 7047651052461966733L ^ 7047651052461966733L);
                        var72 = Integer.rotateLeft(-1327609600 ^ var2, 9) + 1867019835;
                        var3 = (var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ 1033051527 ^ 1033051527;
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -45835466) {
                        int var67 = Integer.rotateLeft(933832809 ^ var2, 9) + -1042709518;
                        var67 = (int)(-784886014042379441L ^ var2 ^ -1019921167139977242L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 716831927 ^ 1860677592) + 1860677592));
                        var67 = Integer.rotateLeft(1198568328 ^ var2, 11) + -1425843021;
                        var67 = (int)(4812165998245036002L ^ var2 ^ -8969561303045429183L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1116809726 ^ 1860677592) + 1860677592));
                        var67 = (int)(-5148007332478518817L ^ var2 ^ -4015326622367818548L);
                        var3 = (int)((var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ 7493285056551908130L ^ 7493285056551908130L);
                        var4 -= 3;
                        continue;
                    }
                }
            } else {
                if (var4 == -1774566459) {
                    int var83 = (Integer.rotateLeft(1609192788 ^ var2, 14) - -1581386649) * 1609192789;

                    try {
                        var4 += 4;
                        if ((1292928386404560387L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1088827009 ^ 1860677592) + 1860677592));
                    } catch (NoSuchElementException var6) {
                        var3 = (int)((var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ 5489146130924308761L ^ 5489146130924308761L);
                    }

                    var4 -= 5;
                    continue;
                }

                if (var4 == -1390669133) {
                    int var80 = Integer.rotateRight(-1948073462 ^ var2, 4) + -187490703;
                    var3 = (int)((var2 ^ 1251685598 ^ 1860677592) + 1860677592 ^ -3831460582304842141L ^ -3831460582304842141L);
                    var80 = (Integer.rotateRight(-814905773 ^ var2, 12) + 580969288) * -814905773;
                    var3 = (var2 ^ 1088827009 ^ 1860677592) + 1860677592 + -761855571 - -761855571;
                    var80 = (Integer.rotateRight(-1336241257 ^ var2, 9) - 1599438468) * -1336241257;
                    continue;
                }

                if (var4 == -204639841) {
                    int var76 = Integer.rotateLeft(-711832179 ^ var2, 13) - -518716594;
                    var76 = (int)(1666582207849098063L ^ var2 ^ 4183988202286711696L);
                    var3 = (var2 ^ 542727920 ^ 1860677592) + 1860677592 ^ 1827303116 ^ 1827303116;
                    var76 = Integer.rotateRight(1992932742 ^ var2, 17) - 1724617333;
                    var3 = (var2 ^ -1712381576 ^ 1860677592) + 1860677592 ^ 429783806 ^ 429783806;
                    var76 = Integer.rotateRight(-1739198326 ^ var2, 6) + 1992671217;
                    var3 = (var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ -673620843 ^ -673620843;
                    continue;
                }
            }

            int var75 = (Integer.rotateLeft(1089726388 ^ var2, 11) - -504975865) * 1089726389;
            var3 = (int)((var2 ^ 1088827009 ^ 1860677592) + 1860677592 ^ 4798544251622895940L ^ 4798544251622895940L);
        }
    }

    public Cls_772 id_0400(Cls_772 var1, Cls_772 var2) {
        try {
            int var11 = 1291736745;
            var11 = Integer.rotateLeft(var11 * -2118236217, 13) ^ -1049673479;
            var11 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var11, 15);
            var11 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var11;
            int var12 = var11 ^ -1630440769;
            if ((var12 ^ var11) != -1630440769) {
                int var10000 = (-768662506 ^ var11) + 1580133290;
            }

            if ((406 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var13) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_11153();
        }

        if (var1 != null && var2 != null) {
            float var3 = id_11156(var1.id_0036(), var2.id_0036());
            float var4 = var3 - id_5727(var1);
            float var5 = var2.id_0029() - var1.id_0029();
            float var6 = id_0406.id_2221();
            if (Float.isFinite(var6) && !(var6 <= id_5630(Integer.rotateLeft(2081181837 ^ -145473854, 15)))) {
                this.id_11154(var6);
                float var7 = this.id_5988(var4, var6);
                float var8 = this.id_11157(var5, var6);
                float var9 = id_11158(var1) + var8;
                float var10 = class_3532.method_15363(var9, id_8437(Integer.reverse(1610813752) ^ -566444026), Float.intBitsToFloat(424286834 + 694805902));
                if (var10 != var9) {
                    this.id_4636 = 0.0F;
                }

                return new Cls_772(var1.id_0036() + var7, var10);
            } else {
                this.id_0403();
                return new Cls_772(
                    var1.id_0036() + this.id_3657(var4),
                    id_4137(var1.id_0029() + id_2006(this, var5), Float.intBitsToFloat(383437906 ^ -730936238), Float.intBitsToFloat(1605653542 - 486560806))
                );
            }
        } else {
            return var2 != null ? var2 : var1;
        }
    }

    private static CallSite id_11159(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1843492945;
            var15 = Integer.rotateLeft(var15 * -1530294987, 16) ^ -2086415584;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -850442823;
            if ((var16 ^ var15) != -850442823) {
                int var10000 = (1599193622 ^ var15) - 525947228;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6905 ^ var1.hashCode() ^ var5 + id_9093 + var8 * -620626947) + id_6905) ^ id_9093);
            }

            String[] var9 = id_7223(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private float id_5988(float var1, float var2) {
        float var3 = 0.0F;
        int var4 = 0;
        float var5 = 0.0F;
        float var6 = 0.0F;
        int var9 = 0;
        int var7 = 1226030756;
        var7 = Integer.rotateLeft(var7 * 268592475, 16) ^ 422895614;
        var7 = System.identityHashCode(this) ^ var7;
        var7 = Float.floatToIntBits(var2) ^ var7;
        int var8 = -354036013 + var7 ^ 1650021807 ^ 1650021807;

        while (true) {
            var9 = var8 - var7;
            if (var9 > -986281753) {
                if (var9 > -354036013) {
                    if (var9 > 539654991) {
                        if (var9 == 988036932) {
                            int var60 = (Integer.rotateRight(-423342497 ^ var7, 15) - -165471044) * -423342497;

                            try {
                                if ((-940790878971952675L ^ var7 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var8 = -354036013 + var7;
                            } catch (NoSuchElementException var15) {
                                var8 = (int)(-354036013 + var7 ^ 1447685729989853934L ^ 1447685729989853934L);
                            }
                            continue;
                        }

                        if (var9 == 1163077076) {
                            int var56 = Integer.rotateRight(-437066461 ^ var7, 15) + -590913928;
                            var8 = 1962150288 + var7 ^ 1976728923 ^ 1976728923;
                            var56 = Integer.rotateRight(-1111042522 ^ var7, 10) - -9335339;
                            var56 = (int)(2078639241250793728L ^ var7 ^ 7183278042417435744L);
                            var8 = Integer.reverse(Integer.reverse(1803329865 + var7));
                            var56 = (int)(5406359480757744780L ^ var7 ^ -8940848190169596961L);
                            var8 = -354036013 + var7;
                            var9 += 3;
                            continue;
                        }

                        if (var9 == 1952377156) {
                            int var10000 = (Integer.rotateLeft(-800517135 ^ var7, 13) + 1027017066) * -800517135;
                            var10000 = (int)(1367895596376320847L ^ var7 ^ -8725580129570813914L);
                            var8 = Integer.reverse(Integer.reverse(-87516008 + var7));
                            var10000 = Integer.rotateRight(1374994255 ^ var7, 13) - -251606580;

                            try {
                                var9 += 4;
                                if ((-3971696040093304807L ^ var7 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var8 = -354036013 + var7 + 259819213 - 259819213;
                            } catch (IllegalStateException var10) {
                                var8 = -354036013 + var7 ^ 1012487448 ^ 1012487448;
                            }
                            continue;
                        }
                    } else {
                        if (var9 == 527338580) {
                            int var64 = (Integer.rotateRight(86483615 ^ var7, 3) - -1540730756) * 86483615;

                            try {
                                var9 -= 3;
                                var8 = (int)(-354036013 + var7 ^ 570957698611295871L ^ 570957698611295871L);
                            } catch (IllegalStateException var13) {
                                var8 = -354036013 + var7 + -339630988 - -339630988;
                            }

                            var9 += 3;
                            continue;
                        }

                        if (var9 == 539654991) {
                            int var62 = (Integer.rotateRight(-1299369634 ^ var7, 9) - -1552508515) * -1299369633;
                            var8 = 96064383 + var7;
                            var62 = Integer.rotateRight(1550230283 ^ var7, 14) + 885742992;

                            try {
                                var9 -= 5;
                                if ((-4465092828758832497L ^ var7 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var8 = -354036013 + var7 + 1135613167 - 1135613167;
                            } catch (UnsupportedOperationException var16) {
                                var8 = Integer.reverse(Integer.reverse(-354036013 + var7));
                            }

                            var9 -= 3;
                            continue;
                        }

                        int var61 = Integer.rotateLeft(-138452596 ^ var7, 17) - 76181295;
                    }
                } else if (var9 > -869849248) {
                    if (var9 == -787375538) {
                        int var70 = Integer.rotateLeft(1934678860 ^ var7, 17) - -81253009;
                        var70 = (int)(3670026854335435542L ^ var7 ^ -1835853266256410612L);
                        var8 = -354036013 + var7 ^ -1082974920 ^ -1082974920;
                        continue;
                    }

                    if (var9 == -520610090) {
                        int var69 = Integer.rotateLeft(-1005570268 ^ var7, 11) - -1034662761;
                        throw null;
                    }

                    int var65 = Integer.rotateLeft(1407348737 ^ var7, 13) + 751382362;
                    var65 = (int)(-7975630590125479089L ^ var7 ^ 4686139560738459504L);
                    if (var9 == -354036013) {
                        var65 = (Integer.rotateRight(823222879 ^ var7, 9) - -176650052) * 823222879;
                        if (Cls_834.id_0025()) {
                            var8 = -486589065 + var7 + 452067869 - 452067869;
                            var65 = Integer.rotateRight(-613318513 ^ var7, 14) - -1759760244;
                            var8 = (int)(-520610090 + var7 ^ -4653941720287539093L ^ -4653941720287539093L);
                        } else {
                            try {
                                var9++;
                                if ((-1115293473990001769L ^ var7 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var8 = -1089112194 + var7;
                            } catch (UnsupportedOperationException var20) {
                                var8 = -1089112194 + var7;
                            }

                            var9 += 5;
                        }
                        continue;
                    }
                } else {
                    if (var9 == -886968293) {
                        int var75 = Integer.rotateLeft(-1175572851 ^ var7, 10) - -2009775538;
                        var75 = (int)(8889121258593381199L ^ var7 ^ -283582628064830616L);

                        try {
                            var8 = -354036013 + var7;
                        } catch (IllegalStateException var12) {
                            var8 = -354036013 + var7 ^ 1210602070 ^ 1210602070;
                        }
                        continue;
                    }

                    if (var9 == -869849248) {
                        int var72 = Integer.rotateLeft(-1859773824 ^ var7, 5) + -1745169221;
                        var8 = 49306314 + var7;
                        var72 = Integer.rotateRight(346414087 ^ var7, 5) - -2072820716;
                        var72 = (int)(1496441935527835900L ^ var7 ^ 2411353206054421593L);
                        var8 = (int)(-354036013 + var7 ^ -4439628948841897294L ^ -4439628948841897294L);
                        var9 += 5;
                        continue;
                    }
                }
            } else if (var9 > -1922233183) {
                if (var9 > -1811303855) {
                    if (var9 == -1599823792) {
                        int var83 = (Integer.rotateRight(1921856511 ^ var7, 17) - -478745828) * 1921856511;

                        try {
                            var9 -= 3;
                            var8 = -354036013 + var7;
                        } catch (ArithmeticException var14) {
                            var8 = -354036013 + var7 + -518847041 - -518847041;
                        }

                        var9++;
                        continue;
                    }

                    if (var9 == -1089112194) {
                        int var78 = Integer.rotateLeft(-98446964 ^ var7, 18) - 1316355887;
                        if (!Float.isFinite(var1)) {
                            var8 = 946043728 + var7 + 1155978256 - 1155978256;
                            var78 = Integer.rotateLeft(-623120699 ^ var7, 14) - -2063628010;
                            var78 = (int)(1759008564029221711L ^ var7 ^ 8971314606181555459L);
                            var8 = Integer.reverse(Integer.reverse(-1922233183 + var7));
                            var9 -= 5;
                        } else {
                            var8 = -349453020 + var7 ^ -1935785493 ^ -1935785493;
                            var78 = Integer.rotateLeft(-1005790235 ^ var7, 11) - -1041481738;
                            var78 = (int)(485955381044243279L ^ var7 ^ 1639454412822388909L);
                            var8 = -2138954443 + var7 ^ 913123304 ^ 913123304;
                            var9 -= 3;
                        }
                        continue;
                    }

                    if (var9 == -986281753) {
                        int var77 = (Integer.rotateLeft(-1494156780 ^ var7, 7) - 999024551) * -1494156779;

                        try {
                            var9 += 3;
                            if ((344306060447479961L ^ var7 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var8 = -354036013 + var7 + -275767089 - -275767089;
                        } catch (NoSuchElementException var11) {
                            var8 = -354036013 + var7 + -1594104370 - -1594104370;
                        }

                        var9--;
                        continue;
                    }
                } else {
                    if (var9 == -1880164913) {
                        int var84 = (Integer.rotateLeft(1756761489 ^ var7, 16) + -1301724214) * 1756761489;
                        var84 = (int)(-6195647227556992177L ^ var7 ^ -5032628435127043624L);

                        try {
                            var9--;
                            if ((-192113285765484213L ^ var7 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var8 = -354036013 + var7;
                        } catch (IllegalArgumentException var18) {
                            var8 = (int)(-354036013 + var7 ^ -8575575371746614557L ^ -8575575371746614557L);
                        }
                        continue;
                    }

                    if (var9 == -1811303855) {
                        return var6;
                    }
                }
            } else if (var9 > -2063035040) {
                if (var9 == -1997072755) {
                    int var87 = Integer.rotateRight(-870639510 ^ var7, 12) + -1146776559;
                    var8 = 1999625396 + var7 ^ 78119183 ^ 78119183;
                    var87 = (Integer.rotateRight(-2116769217 ^ var7, 3) - -1122091812) * -2116769217;

                    try {
                        var9 -= 3;
                        if ((7543788310154397563L ^ var7 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var8 = Integer.reverse(Integer.reverse(-354036013 + var7));
                    } catch (UnsupportedOperationException var17) {
                        var8 = -354036013 + var7 ^ 948797271 ^ 948797271;
                    }

                    var9 += 2;
                    continue;
                }

                if (var9 == -1922233183) {
                    int var86 = (Integer.rotateLeft(-1897014024 ^ var7, 4) + 1395351875) * -1897014023;
                    this.id_2810 = 0.0F;
                    var6 = 0.0F;

                    try {
                        var9 += 5;
                        var8 = (int)(-1811303855 + var7 ^ -2683440578261126049L ^ -2683440578261126049L);
                    } catch (IllegalArgumentException var21) {
                        var8 = -1811303855 + var7;
                    }
                    continue;
                }
            } else {
                if (var9 == -2138954443) {
                    int var93 = Integer.rotateLeft(-587839167 ^ var7, 14) + -969900518;
                    var93 = (int)(2181122639984388943L ^ var7 ^ 3713362041226498392L);
                    var3 = var1 + this.id_2810;
                    var4 = Math.round(var3 / var2);
                    var5 = var4 * var2;
                    this.id_2810 = var3 - var5;
                    var6 = var5;

                    try {
                        if ((-5025761274842510247L ^ var7 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var8 = -1811303855 + var7 ^ 659177807 ^ 659177807;
                    } catch (UnsupportedOperationException var19) {
                        var8 = -1811303855 + var7 + 2014634583 - 2014634583;
                    }

                    var9 -= 5;
                    continue;
                }

                if (var9 == -2063035040) {
                    int var90 = (Integer.rotateLeft(-1761762892 ^ var7, 5) - 1293169671) * -1761762891;
                    var8 = -1708218708 + var7 + -28239938 - -28239938;
                    var90 = Integer.rotateLeft(2125058856 ^ var7, 18) + 1525559571;
                    var8 = -354036013 + var7 ^ -1942353306 ^ -1942353306;
                    var90 = Integer.rotateRight(-1250437881 ^ var7, 9) - -35624172;
                    var9 += 4;
                    continue;
                }
            }

            int var89 = (Integer.rotateRight(-436909801 ^ var7, 15) - -586057468) * -436909801;
            var8 = -354036013 + var7 ^ -1543201098 ^ -1543201098;
        }
    }

    private static float id_11158(Cls_772 var0) {
        int var1 = Cls_069.id_1479(-1584692845);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ -1257304288;
        if ((var2 ^ var1) != -1257304288) {
            int var10000 = (Integer.rotateRight(344231603 ^ var1, 5) + -2140477720) * 344231603;
        }

        return var0.id_0029();
    }

    private static float id_5727(Cls_772 var0) {
        int var1 = -1522059702;
        var1 = Integer.rotateLeft(var1 * -73809291, 17) ^ -351207690;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ 1798099551;
        if ((var2 ^ var1) != 1798099551) {
            int var10000 = (-831790059 ^ var1) - -1928420962;
        }

        return var0.id_0036();
    }

    private float id_11157(float var1, float var2) {
        try {
            int var6 = -1612823081;
            var6 = Integer.rotateLeft(var6 * 390073769, 16) ^ 269306319;
            var6 = Float.floatToIntBits(var1) ^ var6;
            int var7 = var6 ^ 1249528446;
            if ((var7 ^ var6) != 1249528446) {
                int var10000 = (-710668375 ^ var6) - -1768777890;
            }

            if ((710 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Float.isFinite(var1)) {
            this.id_4636 = 0.0F;
            return 0.0F;
        } else {
            float var3 = var1 + this.id_4636;
            int var4 = Math.round(var3 / var2);
            float var5 = var4 * var2;
            this.id_4636 = var3 - var5;
            return var5;
        }
    }

    private static float id_2006(Cls_770 var0, float var1) {
        int var2 = 272368561;
        var2 = Integer.rotateLeft(var2 * -639035779, 22) ^ 1551992480;
        int var3 = var2 ^ -1569099759;
        if ((var3 ^ var2) != -1569099759) {
            int var10000 = (-1304071264 ^ var2) + 1144669775;
        }

        return var0.id_3657(var1);
    }

    private static float id_5630(int var0) {
        int var1 = Cls_069.id_1479(-1082347923);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 77407008;
        if ((var2 ^ var1) != 77407008) {
            int var10000 = Integer.rotateLeft(-1142846131 ^ var1, 10) - -995247218;
            var10000 = (int)(8742370266267839311L ^ var1 ^ -4931297443511181449L);
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_11155(float var0) {
        int var1 = 81206725;
        var1 = Integer.rotateLeft(var1 * -596032817, 17) ^ 169827234;
        var1 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var1, 26);
        int var2 = var1 ^ -1519429201;
        if ((var2 ^ var1) != -1519429201) {
            int var10000 = (-1581759382 ^ var1) - 312647727;
        }

        return Float.isFinite(var0);
    }

    private static float id_11156(float var0, float var1) {
        int var2 = 561392124;
        var2 = Integer.rotateLeft(var2 * -911110449, 14) ^ 433291017;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 27);
        int var3 = var2 ^ 402517754;
        if ((var3 ^ var2) != 402517754) {
            int var10000 = (915130118 ^ var2) - 1110424145;
        }

        return id_0406.id_0407(var0, var1);
    }

    private static String[] wg7899oh163k0(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private float id_3657(float var1) {
        int var2 = 292353964;
        var2 = Integer.rotateLeft(var2 * -943316049, 25) ^ -371337347;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 8);
        int var3 = var2 ^ -441906197;
        if ((var3 ^ var2) != -441906197) {
            int var10000 = (-188351417 ^ var2) + 621526469;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return Float.isFinite(var1) ? var1 : 0.0F;
        }
    }

    public void id_0403() {
        int var1 = 1086460390;
        var1 = Integer.rotateLeft(var1 * -1697268331, 4) ^ 241888131;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 757912199;
        if ((var2 ^ var1) != 757912199) {
            int var10000 = (1844364129 ^ var1) - 1558916681;
        }

        this.id_2810 = 0.0F;
        this.id_4636 = 0.0F;
        this.id_11152 = Float.intBitsToFloat(-1544687323 - 606990629);
    }
}
