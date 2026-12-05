package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public abstract class Cls_330 {
    private List id_0751 = new ArrayList();
    private static final Gson id_0634 = new com.google.gson.GsonBuilder().setPrettyPrinting().create();
    private static final int id_4186 = 526880083;
    private static final int id_1257 = 730724521;
    private static final int hcwrw16q = -817478070;
    private static final int djvxm2uuzx7b3 = -2140910186;



    public boolean id_5898(String var1) {
        boolean var2 = false;
        boolean var3 = false;
        int var6 = 0;
        int var4 = 546153662;
        var4 = Integer.rotateLeft(var4 * 641095865, 20) ^ 225789441;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = 491258107 * 311687305 + 1580895175 ^ var4;

        while (true) {
            var6 = ((var5 ^ var4) - 1580895175) * 576912825;
            if (var6 > 310403786) {
                if (var6 > 544551225) {
                    if (var6 > 1389802292) {
                        if (var6 == 1616908562) {
                            int var36 = Integer.rotateLeft(604940872 ^ var4, 7) + 1646542323;
                            this.id_5899();
                            var36 = (int)(-523794871968770762L ^ var4 ^ -3756724531427124057L);
                            var5 = 990205690 * 311687305 + 1580895175 ^ var4;
                            var6--;
                            continue;
                        }

                        if (var6 == 1891300041) {
                            return var3;
                        }

                        int var10000 = Integer.rotateRight(1934002087 ^ var4, 17) - -102232972;
                    } else {
                        if (var6 == 990205690) {
                            int var39 = Integer.rotateRight(281747175 ^ var4, 5) - 217472308;
                            var3 = var2;
                            var5 = (-1148211497 * 311687305 + 1580895175 ^ var4) + -986425736 - -986425736;
                            var39 = Integer.rotateLeft(1804957892 ^ var4, 16) - 192364279;
                            var5 = (int)(1891300041 * 311687305 + 1580895175 ^ var4 ^ -8101667433622188508L ^ -8101667433622188508L);
                            continue;
                        }

                        if (var6 == 1389802292) {
                            int var38 = Integer.rotateRight(-203292498 ^ var4, 17) - -1933855667;

                            try {
                                var6 -= 5;
                                if ((-2441077626279909573L ^ var4 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var5 = 491258107 * 311687305 + 1580895175 ^ var4;
                            } catch (UnsupportedOperationException var8) {
                                var5 = 491258107 * 311687305 + 1580895175 ^ var4 ^ 1739492687 ^ 1739492687;
                            }

                            var6 += 5;
                            continue;
                        }
                    }
                } else {
                    if (var6 == 348263558) {
                        int var46 = Integer.rotateRight(1340834222 ^ var4, 12) - -1310567603;

                        try {
                            var6 += 5;
                            if ((-1092814777213044235L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = 491258107 * 311687305 + 1580895175 ^ var4 ^ -2126886357 ^ -2126886357;
                        } catch (NoSuchElementException var9) {
                            var5 = 491258107 * 311687305 + 1580895175 ^ var4;
                        }
                        continue;
                    }

                    if (var6 == 491258107) {
                        int var44 = Integer.rotateRight(-274841589 ^ var4, 16) + 143089808;
                        var2 = this.id_0751.remove(var1);
                        if (var2) {
                            try {
                                var6 += 4;
                                if ((8700832883854911763L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = (int)(1616908562 * 311687305 + 1580895175 ^ var4 ^ 8485327405989135406L ^ 8485327405989135406L);
                            } catch (IllegalStateException var14) {
                                var5 = (1616908562 * 311687305 + 1580895175 ^ var4) + 878310744 - 878310744;
                            }

                            var6 += 2;
                        } else {
                            var5 = Integer.reverse(Integer.reverse(1033158269 * 311687305 + 1580895175 ^ var4));
                            var44 = (Integer.rotateRight(1460290847 ^ var4, 13) - -1902379524) * 1460290847;
                            var5 = (int)(990205690 * 311687305 + 1580895175 ^ var4 ^ 6389172224374483898L ^ 6389172224374483898L);
                        }
                        continue;
                    }

                    if (var6 == 544551225) {
                        int var41 = (Integer.rotateRight(486552022 ^ var4, 6) - -2023512027) * 486552023;
                        var41 = (int)(-7873409881648344996L ^ var4 ^ -888389820154476375L);
                        var5 = -1451538696 * 311687305 + 1580895175 ^ var4 ^ 1736237621 ^ 1736237621;
                        var41 = (int)(-2013572696601163019L ^ var4 ^ 5326298074305029581L);
                        var5 = Integer.reverse(Integer.reverse(491258107 * 311687305 + 1580895175 ^ var4));
                        continue;
                    }
                }
            } else if (var6 > -635137807) {
                if (var6 > -510276390) {
                    if (var6 == -396426679) {
                        int var49 = Integer.rotateRight(-324287006 ^ var4, 16) + -1389718119;
                        var5 = (188960826 * 311687305 + 1580895175 ^ var4) + -64316827 - -64316827;
                        var49 = (Integer.rotateLeft(944463281 ^ var4, 10) + -713164886) * 944463281;
                        var49 = (int)(-361990511737377969L ^ var4 ^ 1902914991023478818L);
                        var5 = Integer.reverse(Integer.reverse(491258107 * 311687305 + 1580895175 ^ var4));
                        var49 = (Integer.rotateRight(-1137101129 ^ var4, 10) - -817152156) * -1137101129;
                        continue;
                    }

                    if (var6 == 310403786) {
                        int var47 = Integer.rotateRight(-2118664822 ^ var4, 3) + -1180855567;
                        var5 = -777922134 * 311687305 + 1580895175 ^ var4;
                        var47 = (Integer.rotateLeft(1474334288 ^ var4, 13) + -1467032853) * 1474334289;

                        try {
                            var6 += 4;
                            if ((-1308736622273281273L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = (int)(491258107 * 311687305 + 1580895175 ^ var4 ^ -7885372707338162653L ^ -7885372707338162653L);
                        } catch (IllegalArgumentException var13) {
                            var5 = Integer.reverse(Integer.reverse(491258107 * 311687305 + 1580895175 ^ var4));
                        }

                        var6 -= 5;
                        continue;
                    }
                } else {
                    if (var6 == -512764186) {
                        int var54 = Integer.rotateLeft(1687225448 ^ var4, 15) + 837625811;

                        try {
                            var6--;
                            if ((-3348714348888680383L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = 491258107 * 311687305 + 1580895175 ^ var4 ^ 1296003521 ^ 1296003521;
                        } catch (IllegalArgumentException var12) {
                            var5 = (491258107 * 311687305 + 1580895175 ^ var4) + 1819536588 - 1819536588;
                        }
                        continue;
                    }

                    if (var6 == -510276390) {
                        int var53 = Integer.rotateLeft(-1475738496 ^ var4, 8) + 1569991355;

                        try {
                            var6 -= 4;
                            var5 = 491258107 * 311687305 + 1580895175 ^ var4;
                        } catch (ArithmeticException var10) {
                            var5 = 491258107 * 311687305 + 1580895175 ^ var4 ^ -1105088381 ^ -1105088381;
                        }
                        continue;
                    }
                }
            } else {
                if (var6 == -2095341950) {
                    int var64 = (Integer.rotateLeft(899254900 ^ var4, 9) - -2114624697) * 899254901;
                    var5 = (692485354 * 311687305 + 1580895175 ^ var4) + 362355673 - 362355673;
                    var64 = (Integer.rotateLeft(1617534460 ^ var4, 15) - -1322794817) * 1617534461;

                    try {
                        var6 -= 5;
                        if ((-4984487308500185821L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = (int)(491258107 * 311687305 + 1580895175 ^ var4 ^ 6011372460101158665L ^ 6011372460101158665L);
                    } catch (NoSuchElementException var11) {
                        var5 = (int)(491258107 * 311687305 + 1580895175 ^ var4 ^ 5262563952439112775L ^ 5262563952439112775L);
                    }

                    var6 -= 4;
                    continue;
                }

                if (var6 == -1317846290) {
                    int var62 = Integer.rotateRight(1112962819 ^ var4, 11) + 215353496;
                    var5 = -1804275782 * 311687305 + 1580895175 ^ var4;
                    var62 = (Integer.rotateRight(1842363218 ^ var4, 16) + 1351929385) * 1842363219;

                    try {
                        var6 -= 5;
                        if ((6970158542354086125L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = (int)(491258107 * 311687305 + 1580895175 ^ var4 ^ -9038812474259294227L ^ -9038812474259294227L);
                    } catch (ArithmeticException var7) {
                        var5 = (int)(491258107 * 311687305 + 1580895175 ^ var4 ^ 5706712778649538867L ^ 5706712778649538867L);
                    }

                    var6--;
                    continue;
                }

                int var55 = (Integer.rotateLeft(-140681419 ^ var4, 17) - 7087782) * -140681419;
                var55 = (int)(3832546825245879119L ^ var4 ^ 2260951161399527310L);
                if (var6 == -635137807) {
                    var55 = Integer.rotateLeft(-351928863 ^ var4, 16) + 2048351610;
                    var55 = (int)(3005963481319271247L ^ var4 ^ 6541622607215197887L);
                    var5 = (-479433472 * 311687305 + 1580895175 ^ var4) + 1609205281 - 1609205281;
                    var55 = Integer.rotateRight(-1398000090 ^ var4, 8) - -315085355;
                    var55 = (int)(-8750333284410649646L ^ var4 ^ -2807250643134013200L);
                    var5 = Integer.reverse(Integer.reverse(491258107 * 311687305 + 1580895175 ^ var4));
                    var6 -= 3;
                    continue;
                }
            }

            int var57 = (Integer.rotateRight(904541182 ^ var4, 9) - -1950749955) * 904541183;
            var5 = 491258107 * 311687305 + 1580895175 ^ var4 ^ -449252160 ^ -449252160;
        }
    }

    public abstract String Cls_223();

    public void id_3367(String var1) {
        int var4 = 0;
        int var2 = 344789547;
        var2 = Integer.rotateLeft(var2 * 588651073, 22) ^ -1245969357;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 15);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 27);
        int var3 = Integer.rotateLeft(var2 ^ 1222958291, 13) + 1184280782 - 1184280782;

        while (true) {
            var4 = Integer.rotateRight(var3, 13) ^ var2;
            if (var4 > -518660077) {
                if (var4 > 535699143) {
                    if (var4 > 1671910102) {
                        if (var4 == 1823327159) {
                            int var43 = (Integer.rotateLeft(-2100947623 ^ var2, 3) + -631622398) * -2100947623;
                            var43 = (int)(4644543154565213007L ^ var2 ^ -8378802958263309000L);
                            var3 = Integer.rotateLeft(var2 ^ 969816027, 13);
                            var43 = (Integer.rotateLeft(-424457067 ^ var2, 15) - -200022714) * -424457067;
                            var43 = (int)(2594604072192764751L ^ var2 ^ 4044376613838251474L);

                            try {
                                if ((-8257045024349285289L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ 1222958291, 13) + 662626708 - 662626708;
                            } catch (ArithmeticException var6) {
                                var3 = Integer.rotateLeft(var2 ^ 1222958291, 13) + 1642113876 - 1642113876;
                            }

                            var4 -= 4;
                            continue;
                        }

                        if (var4 == 1871701070) {
                            int var40 = (Integer.rotateLeft(-1229196655 ^ var2, 9) + 622853834) * -1229196655;
                            var40 = (int)(8361316077662432079L ^ var2 ^ 4911319542107030979L);
                            if (var1.trim().isEmpty()) {
                                var40 = (int)(5919334450671980507L ^ var2 ^ -7218000670932006502L);
                                var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 535699143, 13)));
                                var4 += 4;
                            } else {
                                var3 = Integer.rotateLeft(var2 ^ -2033288373, 13) + -691871751 - -691871751;
                                var4 -= 4;
                            }
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(-524944612 ^ var2, 15) - 979830687) * -524944611;
                        if (var4 == 1916011050) {
                            var10000 = (Integer.rotateLeft(1117847384 ^ var2, 11) + 366775011) * 1117847385;
                            var10000 = (int)(2654640700005668224L ^ var2 ^ -6467880516301888385L);
                            var3 = Integer.rotateLeft(var2 ^ 1222958291, 13);
                            continue;
                        }
                    } else {
                        if (var4 == 1222958291) {
                            int var49 = Integer.rotateRight(-1411085073 ^ var2, 8) - -720719828;
                            if (var1 != null) {
                                var49 = (int)(-489436326986538482L ^ var2 ^ -6489362549283594309L);
                                var3 = Integer.rotateLeft(var2 ^ 699654929, 13) ^ -1603835885 ^ -1603835885;
                                var49 = (int)(-2249811054092905239L ^ var2 ^ -2524101956483126177L);
                                var3 = Integer.rotateLeft(var2 ^ 1871701070, 13) ^ -20245990 ^ -20245990;
                            } else {
                                try {
                                    var3 = Integer.rotateLeft(var2 ^ 535699143, 13);
                                } catch (IllegalStateException var8) {
                                    var3 = Integer.rotateLeft(var2 ^ 535699143, 13) + 2300256 - 2300256;
                                }

                                var4 -= 5;
                            }
                            continue;
                        }

                        if (var4 == 1671910102) {
                            int var47 = (Integer.rotateRight(-79888394 ^ var2, 18) - 1891671557) * -79888393;
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1720538550, 13) ^ 1282652607656033384L ^ 1282652607656033384L);
                            var47 = Integer.rotateRight(-1261728017 ^ var2, 9) - -385618388;

                            try {
                                var4 -= 5;
                                var3 = (int)(Integer.rotateLeft(var2 ^ 1222958291, 13) ^ -5422888235991917090L ^ -5422888235991917090L);
                            } catch (ArithmeticException var5) {
                                var3 = Integer.rotateLeft(var2 ^ 1222958291, 13) ^ -27397193 ^ -27397193;
                            }

                            var4 -= 4;
                            continue;
                        }
                    }
                } else if (var4 > -80303595) {
                    if (var4 == 31003172) {
                        int var55 = Integer.rotateLeft(760851104 ^ var2, 8) + -2110175077;
                        var3 = Integer.rotateLeft(var2 ^ 1222958291, 13);
                        continue;
                    }

                    if (var4 == 535699143) {
                        int var53 = Integer.rotateLeft(1658228161 ^ var2, 15) + -61290086;
                        var53 = (int)(-6889341964063020209L ^ var2 ^ -5005606837362823911L);
                        return;
                    }

                    int var52 = Integer.rotateRight(-1264815806 ^ var2, 9) + -481339847;
                } else {
                    if (var4 == -177331227) {
                        int var58 = (Integer.rotateLeft(416540764 ^ var2, 6) - 101106271) * 416540765;
                        var3 = Integer.rotateLeft(var2 ^ -1243812763, 13);
                        var58 = (Integer.rotateRight(-1214430945 ^ var2, 9) - 1080590844) * -1214430945;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1222958291, 13)));
                        var4 -= 2;
                        continue;
                    }

                    if (var4 == -80303595) {
                        int var56 = (Integer.rotateLeft(1313578293 ^ var2, 12) - 2139465894) * 1313578293;
                        var56 = (int)(-8288537529077666993L ^ var2 ^ -7250651251607030749L);

                        try {
                            var4++;
                            if ((-5601625174926338697L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = (int)(Integer.rotateLeft(var2 ^ 1222958291, 13) ^ -4329700305992021430L ^ -4329700305992021430L);
                        } catch (ArithmeticException var7) {
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1222958291, 13)));
                        }

                        var4 -= 4;
                        continue;
                    }
                }
            } else if (var4 > -1901262689) {
                if (var4 > -1818703842) {
                    if (var4 == -1806769381) {
                        int var67 = Integer.rotateRight(1119503074 ^ var2, 11) + 418101401;
                        var3 = Integer.rotateLeft(var2 ^ 612734368, 13) + -1909861220 - -1909861220;
                        var67 = Integer.rotateLeft(1178001412 ^ var2, 11) - -2063417417;
                        var3 = Integer.rotateLeft(var2 ^ 1222958291, 13) + -1477334498 - -1477334498;
                        var4--;
                        continue;
                    }

                    if (var4 == -1710511128) {
                        int var64 = Integer.rotateLeft(-237220919 ^ var2, 17) + 1309330578;
                        var64 = (int)(3706152380175543119L ^ var2 ^ 3934038422967667468L);
                        var64 = (int)(-3374268318923585021L ^ var2 ^ -7143219341601796215L);
                        var3 = Integer.rotateLeft(var2 ^ 1222958291, 13) ^ -394654909 ^ -394654909;
                        continue;
                    }

                    int var60 = (Integer.rotateLeft(-1459073584 ^ var2, 8) + 2086603627) * -1459073583;
                    if (var4 == -518660077) {
                        var60 = (Integer.rotateRight(-198477549 ^ var2, 17) + -1784592248) * -198477549;
                        var60 = (int)(483534494361559076L ^ var2 ^ 5003453628140200122L);
                        var3 = Integer.rotateLeft(var2 ^ -577108326, 13) + 1599567436 - 1599567436;
                        var60 = (int)(-351302907299611815L ^ var2 ^ 3083627654357998574L);
                        var3 = Integer.rotateLeft(var2 ^ 1222958291, 13);
                        var4 -= 4;
                        continue;
                    }
                } else {
                    if (var4 == -1887142882) {
                        int var71 = Integer.rotateRight(-535638898 ^ var2, 15) - 648307821;
                        var3 = Integer.rotateLeft(var2 ^ 1325977408, 13) ^ -1068521967 ^ -1068521967;
                        var71 = Integer.rotateRight(-1949847098 ^ var2, 4) - -242473419;
                        var3 = (int)(Integer.rotateLeft(var2 ^ 1222958291, 13) ^ -1968408352471539485L ^ -1968408352471539485L);
                        continue;
                    }

                    if (var4 == -1818703842) {
                        int var69 = Integer.rotateRight(-1426012889 ^ var2, 8) - -1183482124;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1222958291, 13)));
                        var69 = (Integer.rotateLeft(-142061028 ^ var2, 17) - -35680097) * -142061027;
                        var4 -= 2;
                        continue;
                    }
                }
            } else if (var4 > -2033288373) {
                if (var4 == -2023780583) {
                    int var77 = Integer.rotateRight(-1920109593 ^ var2, 4) - 679389236;
                    var3 = (int)(Integer.rotateLeft(var2 ^ 1222958291, 13) ^ 5126899031338333590L ^ 5126899031338333590L);
                    var77 = (Integer.rotateLeft(-1616232071 ^ var2, 6) + 1509657826) * -1616232071;
                    var77 = (int)(6708374720973433679L ^ var2 ^ 2591965734011213792L);
                    continue;
                }

                if (var4 == -1901262689) {
                    int var74 = (Integer.rotateLeft(-712068292 ^ var2, 13) - -526036097) * -712068291;
                    var74 = (int)(6646219305788094768L ^ var2 ^ -4103512512228026967L);
                    var3 = Integer.rotateLeft(var2 ^ 1453845332, 13) + -2085421633 - -2085421633;
                    var74 = (int)(-8246192161950738244L ^ var2 ^ -4997106546847598898L);
                    var3 = (int)(Integer.rotateLeft(var2 ^ 1222958291, 13) ^ -3595813939501343646L ^ -3595813939501343646L);
                    var4 += 5;
                    continue;
                }

                int var73 = Integer.rotateRight(1399394082 ^ var2, 13) + 504788057;
            } else {
                if (var4 == -2124380922) {
                    int var85 = Integer.rotateRight(509657035 ^ var2, 6) + -1307256624;
                    this.id_0751.add(var1);
                    this.id_5899();
                    var3 = (int)(Integer.rotateLeft(var2 ^ -218573810, 13) ^ -2491759442063354440L ^ -2491759442063354440L);
                    var85 = (Integer.rotateRight(1819372663 ^ var2, 16) - 639222180) * 1819372663;
                    var3 = Integer.rotateLeft(var2 ^ 535699143, 13) ^ 1424968391 ^ 1424968391;
                    var4 += 3;
                    continue;
                }

                if (var4 == -2033288373) {
                    int var83 = (Integer.rotateRight(822331327 ^ var2, 9) - -204288164) * 822331327;
                    if (!this.id_0751.contains(var1)) {
                        try {
                            var4 += 2;
                            if ((5874789785088618463L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -2124380922, 13);
                        } catch (IllegalArgumentException var9) {
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -2124380922, 13)));
                        }

                        var4 -= 4;
                    } else {
                        var3 = (int)(Integer.rotateLeft(var2 ^ 424408038, 13) ^ 5647070130324954100L ^ 5647070130324954100L);
                        var83 = Integer.rotateRight(602838955 ^ var2, 7) + 1581382896;
                        var3 = Integer.rotateLeft(var2 ^ 535699143, 13);
                        var4 -= 4;
                    }
                    continue;
                }

                int var80 = (Integer.rotateLeft(1688298365 ^ var2, 15) - 870886238) * 1688298365;
                var80 = (int)(-6479609763426145457L ^ var2 ^ 7489630328776614390L);
            }

            int var82 = (Integer.rotateRight(166417118 ^ var2, 4) - 937207837) * 166417119;
            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ 1222958291, 13)));
        }
    }

    public void id_5899() {
        try {
            int var4 = -474734477;
            var4 = Integer.rotateLeft(var4 * -48237411, 10) ^ -1861918463;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 25);
            int var5 = var4 ^ -1274451762;
            if ((var5 ^ var4) != -1274451762) {
                int var10000 = (1472022717 ^ var4) - 1229034372;
            }

            if (!Cls_834.id_0021()) {
                Cls_834.id_0022();
            }

            Files.createDirectories(Path.of(Cls_096.id_0913));

            try (FileWriter var1 = new FileWriter(this.id_5900().toFile())) {
                id_0634.toJson(this.id_0751, var1);
            }
        } catch (IOException var8) {
            throw new RuntimeException("Failed to save: " + this.id_5900(), var8);
        }
    }

    public void id_5901() {
        try {
            try {
                int var5 = 2079026363;
                var5 = Integer.rotateLeft(var5 * 1582054503, 14) ^ -1067040237;
                var5 = System.identityHashCode(this) ^ var5;
                int var6 = var5 ^ -1504783433;
                if ((var6 ^ var5) != -1504783433) {
                    int var10000 = (-576340212 ^ var5) + -1693486885;
                }

                if ((496 & 0) != 0) {
                    throw new RuntimeException();
                }
            } catch (RuntimeException var9) {
                throw null;
            }

            Files.createDirectories(Path.of(Cls_096.id_0913));
            File var1 = this.id_5900().toFile();
            if (!var1.exists()) {
                var1.createNewFile();
                this.id_5899();
                return;
            }

            FileReader var2 = new FileReader(var1);

            try {
                Type var3 = new Cls_794(this).getType();
                this.id_0751 = (List)id_0634.fromJson(var2, var3);
                if (this.id_0751 == null) {
                    this.id_0751 = new ArrayList();
                }
            } catch (Throwable var8) {
                try {
                    id_5902(var2);
                } catch (Throwable var7) {
                    id_5903(var8, var7);
                }

                throw var8;
            }

            var2.close();
        } catch (IOException var10) {
            this.id_0751 = new ArrayList();
        }
    }

    private Path id_5900() {
        int var1 = 2042889361;
        var1 = Integer.rotateLeft(var1 * -898950271, 3) ^ 600438671;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ -1021682155;
        if ((var2 ^ var1) != -1021682155) {
            int var10000 = (-1159832956 ^ var1) + 1112174602;
        }

        return id_5904(Cls_096.id_0913, new String[]{this.Cls_223() + ".json"});
    }

    private static CallSite kia1z178(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ hcwrw16q ^ var1.hashCode() ^ var5 + djvxm2uuzx7b3 + var8 * 407243169) + hcwrw16q) ^ djvxm2uuzx7b3
                );
            }

            String[] var9 = ehmdu53yn8dxf(new String(var7));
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

    private static CallSite id_5905(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2122430492;
            var15 = Integer.rotateLeft(var15 * 1049944507, 16) ^ 1667867606;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 18);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1382845483;
            if ((var16 ^ var15) != 1382845483) {
                int var10000 = (-753742897 ^ var15) - 600729346;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_4186 ^ var1.hashCode()) + var5 + id_1257 + var8 ^ id_4186, 24) + id_1257);
            }

            String[] var9 = id_5906(new String(var7));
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

    public List id_4068() {
        int var1 = Cls_829.id_2363(-1323187503);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 751856688;
        if ((var2 ^ var1) != 751856688) {
            int var10000 = Integer.rotateLeft(-1645105439 ^ var1, 6) + 614583418;
            var10000 = (int)(6864331202603838287L ^ var1 ^ -231791232350088361L);
        }

        return new ArrayList(this.id_0751);
    }

    public void Cls_534() {
        int var3 = 0;
        int var1 = 362087532;
        var1 = Integer.rotateLeft(var1 * 1311713723, 26) ^ 1227929981;
        int var2 = Integer.reverse(var1 ^ -355343541 ^ -1366065716) ^ 1894246593 ^ 1894246593;

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ -1366065716;
            if (var3 > -845546157) {
                if (var3 > 756651284) {
                    if (var3 > 1164423538) {
                        if (var3 == 1519484976) {
                            int var28 = (Integer.rotateLeft(-1914614863 ^ var1, 4) + 849725866) * -1914614863;
                            var28 = (int)(5716164742189738831L ^ var1 ^ 3920527624085517174L);
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1490074377 ^ -1366065716)));
                            var28 = Integer.rotateRight(-1435961013 ^ var1, 8) + -1491873968;
                            var2 = Integer.reverse(var1 ^ -355343541 ^ -1366065716) + -2076311610 - -2076311610;
                            var28 = (Integer.rotateLeft(1017378096 ^ var1, 10) + 1547194379) * 1017378097;
                            var3 += 3;
                            continue;
                        }

                        if (var3 == 1689954439) {
                            int var10000 = (Integer.rotateRight(2001649046 ^ var1, 17) - 1994822757) * 2001649047;

                            try {
                                var3--;
                                var2 = Integer.reverse(var1 ^ -355343541 ^ -1366065716);
                            } catch (IllegalStateException var4) {
                                var2 = Integer.reverse(var1 ^ -355343541 ^ -1366065716) + 1419589643 - 1419589643;
                            }

                            var3++;
                            continue;
                        }
                    } else {
                        if (var3 == 1082682982) {
                            int var37 = (Integer.rotateLeft(1122940049 ^ var1, 11) + 524647626) * 1122940049;
                            var37 = (int)(-9197447012292433073L ^ var1 ^ -4023822118596072087L);
                            var2 = Integer.reverse(var1 ^ -451851608 ^ -1366065716);
                            var37 = Integer.rotateLeft(1577907589 ^ var1, 14) - 1743739478;
                            var37 = (int)(-7152178311717393585L ^ var1 ^ 5332406107266127021L);

                            try {
                                var3 -= 3;
                                if ((-7146921632961585257L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = Integer.reverse(var1 ^ -355343541 ^ -1366065716) ^ -1623858985 ^ -1623858985;
                            } catch (IllegalArgumentException var5) {
                                var2 = Integer.reverse(var1 ^ -355343541 ^ -1366065716);
                            }

                            var3--;
                            continue;
                        }

                        if (var3 == 1164423538) {
                            int var32 = (Integer.rotateRight(1796473591 ^ var1, 16) - -70649052) * 1796473591;
                            var2 = Integer.reverse(var1 ^ -2101910737 ^ -1366065716);
                            var32 = (Integer.rotateLeft(-2142323107 ^ var1, 3) - -1914262402) * -2142323107;
                            var32 = (int)(4826750905805499215L ^ var1 ^ -2472332046966904791L);
                            var32 = (int)(-7105357675644133707L ^ var1 ^ -7431723378722171112L);
                            var2 = Integer.reverse(var1 ^ 1291045732 ^ -1366065716);
                            var32 = (int)(-8260764387049520329L ^ var1 ^ 4642557957690144614L);
                            var2 = Integer.reverse(var1 ^ -355343541 ^ -1366065716) ^ -713527381 ^ -713527381;
                            var3 += 5;
                            continue;
                        }
                    }
                } else {
                    if (var3 == -414006261) {
                        int var45 = Integer.rotateLeft(514571592 ^ var1, 6) + -1154905357;
                        var2 = Integer.reverse(var1 ^ 182879308 ^ -1366065716) + -809308610 - -809308610;
                        var45 = (Integer.rotateRight(447159603 ^ var1, 6) + 1050290280) * 447159603;
                        var2 = (int)(Integer.reverse(var1 ^ -355343541 ^ -1366065716) ^ 6520129182968323360L ^ 6520129182968323360L);
                        var45 = (Integer.rotateRight(2084407382 ^ var1, 18) - 265363877) * 2084407383;
                        var3 -= 4;
                        continue;
                    }

                    if (var3 == -355343541) {
                        int var42 = (Integer.rotateRight(1447118270 ^ var1, 13) - 1984237885) * 1447118271;
                        if (Cls_834.id_0021()) {
                            try {
                                var3--;
                                if ((-8961560903260957061L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = Integer.reverse(var1 ^ -1407455877 ^ -1366065716) ^ -1571603393 ^ -1571603393;
                            } catch (IllegalArgumentException var7) {
                                var2 = Integer.reverse(var1 ^ -1407455877 ^ -1366065716) ^ 1515147794 ^ 1515147794;
                            }
                        } else {
                            var2 = Integer.reverse(var1 ^ 603079229 ^ -1366065716) ^ 1787578791 ^ 1787578791;
                            var42 = Integer.rotateLeft(229960173 ^ var1, 4) - -1387924754;
                            var42 = (int)(-3529054298651169969L ^ var1 ^ 8273256663939036125L);
                            var2 = (int)(Integer.reverse(var1 ^ 756651284 ^ -1366065716) ^ -1832933901182973177L ^ -1832933901182973177L);
                            var3 += 3;
                        }
                        continue;
                    }

                    if (var3 == 756651284) {
                        int var41 = Integer.rotateRight(1938807662 ^ var1, 17) - 46739853;
                        Cls_834.id_0022();
                        throw null;
                    }
                }
            } else if (var3 > -1387103420) {
                if (var3 == -1213938645) {
                    int var54 = (Integer.rotateRight(-875064933 ^ var1, 12) + -1283964672) * -875064933;
                    var2 = Integer.reverse(var1 ^ -1994523541 ^ -1366065716) + 1821711429 - 1821711429;
                    var54 = (Integer.rotateLeft(-1575455852 ^ var1, 7) - -1521246681) * -1575455851;
                    var2 = Integer.reverse(var1 ^ 550100523 ^ -1366065716);
                    var54 = Integer.rotateRight(-346244914 ^ var1, 16) - -2070413267;
                    var2 = Integer.reverse(var1 ^ -355343541 ^ -1366065716);
                    continue;
                }

                if (var3 == -1206167751) {
                    int var53 = (Integer.rotateLeft(-2114418792 ^ var1, 3) + -1049228637) * -2114418791;

                    try {
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -355343541 ^ -1366065716)));
                    } catch (IllegalArgumentException var6) {
                        var2 = Integer.reverse(var1 ^ -355343541 ^ -1366065716) ^ 229846420 ^ 229846420;
                    }
                    continue;
                }

                int var48 = Integer.rotateRight(2055413474 ^ var1, 18) + -633447271;
                if (var3 == -845546157) {
                    var48 = Integer.rotateRight(-1079766066 ^ var1, 10) - 960234797;
                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -656779886 ^ -1366065716)));
                    var48 = Integer.rotateRight(987032738 ^ var1, 10) + 606488281;
                    var2 = Integer.reverse(var1 ^ -418179471 ^ -1366065716);
                    var48 = Integer.rotateLeft(-773535423 ^ var1, 13) + 1863450138;
                    var48 = (int)(1393414917659618127L ^ var1 ^ 3713362041226496893L);
                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -355343541 ^ -1366065716)));
                    continue;
                }
            } else {
                if (var3 == -1819750247) {
                    int var62 = (Integer.rotateRight(405412127 ^ var1, 6) - -243881476) * 405412127;
                    var62 = (int)(1036535192532194613L ^ var1 ^ -290248431743684332L);
                    var2 = (int)(Integer.reverse(var1 ^ -355343541 ^ -1366065716) ^ -3984372392170634630L ^ -3984372392170634630L);
                    continue;
                }

                if (var3 == -1407455877) {
                    int var61 = Integer.rotateRight(-2041168986 ^ var1, 3) - 1221515349;
                    this.id_0751.clear();
                    this.id_5899();
                    return;
                }

                int var57 = Integer.rotateLeft(-176811967 ^ var1, 17) + -1112959206;
                var57 = (int)(4018546207974812495L ^ var1 ^ -9112889697524661672L);
                if (var3 == -1387103420) {
                    var57 = (Integer.rotateRight(-1515063982 ^ var1, 7) + 350901289) * -1515063981;
                    var2 = (int)(Integer.reverse(var1 ^ -355343541 ^ -1366065716) ^ -9113926204806209008L ^ -9113926204806209008L);
                    var3 -= 3;
                    continue;
                }
            }

            int var59 = (Integer.rotateRight(2133016479 ^ var1, 18) - 1772245884) * 2133016479;
            var2 = (int)(Integer.reverse(var1 ^ -355343541 ^ -1366065716) ^ -9025267822850744776L ^ -9025267822850744776L);
        }
    }

    public int id_5907() {
        int var1 = Cls_829.id_2363(382840978);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ 238221331;
        if ((var2 ^ var1) != 238221331) {
            int var10000 = Integer.rotateLeft(417548417 ^ var1, 6) + 132343514;
            var10000 = (int)(-2715135404531193009L ^ var1 ^ 3461160462093654386L);
        }

        return this.id_0751.size();
    }

    private static Path id_5904(String var0, String[] var1) {
        int var2 = 528763164;
        var2 = Integer.rotateLeft(var2 * 167970727, 10) ^ -612999083;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1163905193;
        if ((var3 ^ var2) != -1163905193) {
            int var10000 = (-1524335029 ^ var2) + 275922265;
        }

        return Path.of(var0, var1);
    }

    private static void Cls_686(Throwable var0, Throwable var1) {
        int var2 = -677263099;
        var2 = Integer.rotateLeft(var2 * -463588877, 19) ^ -1648421382;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1917272859;
        if ((var3 ^ var2) != 1917272859) {
            int var10000 = (-1511618018 ^ var2) + -1464049595;
        }

        var0.addSuppressed(var1);
    }

    public boolean id_0150(String var1) {
        int var2 = 1144496988;
        var2 = Integer.rotateLeft(var2 * 1183921967, 9) ^ -1250529544;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 21);
        int var3 = var2 ^ 646939151;
        if ((var3 ^ var2) != 646939151) {
            int var10000 = (1656234323 ^ var2) + 548063318;
        }

        return this.id_0751.contains(var1);
    }

    private static void id_5903(Throwable var0, Throwable var1) {
        int var2 = -1628759935;
        var2 = Integer.rotateLeft(var2 * 662815275, 23) ^ 1607688315;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1767863613;
        if ((var3 ^ var2) != 1767863613) {
            int var10000 = (-139170372 ^ var2) + 2015338111;
        }

        var0.addSuppressed(var1);
    }

    private static String[] id_5906(String var0) {
        int var1 = 1595341749;
        var1 = Integer.rotateLeft(var1 * -442213893, 17) ^ -666196591;
        int var2 = var1 ^ 858769512;
        if ((var2 ^ var1) != 858769512) {
            int var10000 = (1815688157 ^ var1) - 1821683444;
        }

        return var0.split("\b\u001b", -1);
    }

    private static void id_5902(FileReader var0) {
        int var1 = 1441712168;
        var1 = Integer.rotateLeft(var1 * -793575219, 16) ^ -1010624351;
        int var2 = var1 ^ 504830141;
        if ((var2 ^ var1) != 504830141) {
            int var10000 = (1274663061 ^ var1) + -1060703481;
        }

        try { var0.close(); } catch (IOException ignored) {}
    }

    private static String[] ehmdu53yn8dxf(String var0) {
        return var0.split("\u0001\u0012", -1);
    }
}
