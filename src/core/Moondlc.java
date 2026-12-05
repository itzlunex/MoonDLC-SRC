package us.movy.moondlc;

import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.URL;
import java.util.NoSuchElementException;
import javax.imageio.ImageIO;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_1060;
import net.minecraft.class_2960;
import net.minecraft.class_3264;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import us.m0vy.moondlc.m0vyguard.Cls_002;
import us.m0vy.moondlc.m0vyguard.Cls_003;
import us.m0vy.moondlc.m0vyguard.Cls_026;
import us.m0vy.moondlc.m0vyguard.Cls_058;
import us.m0vy.moondlc.m0vyguard.Cls_067;
import us.m0vy.moondlc.m0vyguard.Cls_097;
import us.m0vy.moondlc.m0vyguard.Cls_120;
import us.m0vy.moondlc.m0vyguard.Cls_121;
import us.m0vy.moondlc.m0vyguard.Cls_133;
import us.m0vy.moondlc.m0vyguard.Cls_171;
import us.m0vy.moondlc.m0vyguard.Cls_209;
import us.m0vy.moondlc.m0vyguard.Cls_236;
import us.m0vy.moondlc.m0vyguard.Cls_250;
import us.m0vy.moondlc.m0vyguard.Cls_283;
import us.m0vy.moondlc.m0vyguard.Cls_311;
import us.m0vy.moondlc.m0vyguard.Cls_353;
import us.m0vy.moondlc.m0vyguard.Cls_411;
import us.m0vy.moondlc.m0vyguard.Cls_412;
import us.m0vy.moondlc.m0vyguard.Cls_432;
import us.m0vy.moondlc.m0vyguard.Cls_446;
import us.m0vy.moondlc.m0vyguard.Cls_448;
import us.m0vy.moondlc.m0vyguard.Cls_476;
import us.m0vy.moondlc.m0vyguard.Cls_496;
import us.m0vy.moondlc.m0vyguard.Cls_504;
import us.m0vy.moondlc.m0vyguard.Cls_530;
import us.m0vy.moondlc.m0vyguard.Cls_540;
import us.m0vy.moondlc.m0vyguard.Cls_584;
import us.m0vy.moondlc.m0vyguard.Cls_586;
import us.m0vy.moondlc.m0vyguard.Cls_599;
import us.m0vy.moondlc.m0vyguard.Cls_606;
import us.m0vy.moondlc.m0vyguard.id_8727;
import us.m0vy.moondlc.m0vyguard.Cls_681;
import us.m0vy.moondlc.m0vyguard.Cls_696;
import us.m0vy.moondlc.m0vyguard.Cls_712;
import us.m0vy.moondlc.m0vyguard.Cls_734;
import us.m0vy.moondlc.m0vyguard.Cls_751;
import us.m0vy.moondlc.m0vyguard.Cls_767;
import us.m0vy.moondlc.m0vyguard.Cls_769;
import us.m0vy.moondlc.m0vyguard.id_6524;
import us.m0vy.moondlc.m0vyguard.Cls_802;
import us.m0vy.moondlc.m0vyguard.Cls_812;
import us.m0vy.moondlc.m0vyguard.Cls_817;
import us.m0vy.moondlc.m0vyguard.Cls_821;

public enum Moondlc implements Cls_412 {
    INSTANCE;

    public static final String id_2924 = "Moondlc";
    public static final String id_8745 = "Beta";
    public static final String id_1189 = "2.0";
    public static final String id_2669 = "Moondlc".toLowerCase();
    public static final Logger id_0872 = LoggerFactory.getLogger(id_2669);
    private Cls_606 id_6002;
    private Cls_476 id_11065;
    private Cls_250 id_2537;
    private Cls_812 id_11709;
    private Cls_769 id_11710;
    private Cls_584 id_7369;
    private Cls_802 id_11711;
    private Cls_504 id_9866;
    private Cls_751 id_0630;
    private Cls_586 id_0061;
    private Cls_311 id_3903;
    private Cls_067 Cls_597;
    private id_6524 id_2808;
    private id_8727 id_8882;
    private Cls_002 id_7452;
    private Cls_599 id_9475;
    private boolean Cls_188;
    private Cls_821 id_3670;
    private Cls_496 id_9319;
    private Cls_696 id_9055;
    private static final Moondlc[] id_11712 = $values();
    private static final int id_11713 = -910938920;
    private static final int id_11714 = -1047975070;
    private static final int id_11715 = 1584914686;
    private static final int id_4597 = -1892679397;
    private static final int xd0pvsue9z2 = -2034209173;
    private static final int qybeavxk = 1247719103;

    static {
        System.setProperty("java.awt.headless", "false");
    }

    public void shutdown() {
        int var3 = 0;
        int var1 = -1980442474;
        var1 = Integer.rotateLeft(var1 * 1139801205, 28) ^ 1502382658;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = (int)((var1 ^ 680801825 ^ 489287793) + 489287793 ^ -1505415007167336709L ^ -1505415007167336709L);

        while (true) {
            var3 = var2 - 489287793 ^ 489287793 ^ var1;
            if (var3 > -571535348) {
                if (var3 > 544203596) {
                    if (var3 > 1698645806) {
                        if (var3 == 1968092042) {
                            int var43 = (Integer.rotateLeft(795825977 ^ var1, 8) + -1025954014) * 795825977;
                            var43 = (int)(-1306614520624125105L ^ var1 ^ 1114785056233649770L);
                            var2 = (var1 ^ 2071757542 ^ 489287793) + 489287793;
                            var43 = (Integer.rotateLeft(-2078878659 ^ var1, 3) - 52515486) * -2078878659;
                            var43 = (int)(5090327619922357071L ^ var1 ^ 680187692192440473L);
                            var2 = Integer.reverse(Integer.reverse((var1 ^ 680801825 ^ 489287793) + 489287793));
                            var3 -= 3;
                            continue;
                        }

                        if (var3 == 2002567512) {
                            int var40 = (Integer.rotateLeft(820829269 ^ var1, 9) - -250851962) * 820829269;
                            var40 = (int)(-982221877049758897L ^ var1 ^ 1846619995681343853L);
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1705101033 ^ 489287793) + 489287793));
                            var40 = (Integer.rotateRight(-704796738 ^ var1, 13) - -300617923) * -704796737;

                            try {
                                var2 = (var1 ^ 680801825 ^ 489287793) + 489287793 ^ 1503219145 ^ 1503219145;
                            } catch (NoSuchElementException var8) {
                                var2 = (var1 ^ 680801825 ^ 489287793) + 489287793;
                            }

                            var3++;
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(-780342571 ^ var1, 13) - 1652428550) * -780342571;
                        var10000 = (int)(1427153895814392655L ^ var1 ^ 8403861053132868173L);
                    } else {
                        if (var3 == 680801825) {
                            int var49 = (Integer.rotateRight(2120799611 ^ var1, 18) + 1393522976) * 2120799611;
                            id_0872.info(
                                lzg60jbzzqnxn(
                                        "䒽䓦䓛䔺䔚䕧䕀䖩䗎", 1364604549 + 1047054062, Integer.reverse(-1586148171) ^ 402677615, hxz55weltpd07(-734648991) ^ -1357963040
                                    )
                                    .concat("down...")
                            );
                            Cls_209.id_4223().id_4193();
                            this.id_0061.id_9316();
                            if (!this.isPanic()) {
                                var2 = Integer.reverse(Integer.reverse((var1 ^ -215087363 ^ 489287793) + 489287793));
                                var49 = (Integer.rotateLeft(-946526992 ^ var1, 11) + 795678795) * -946526991;
                                var3++;
                            } else {
                                var49 = (int)(418491514829287312L ^ var1 ^ 8273474699938735692L);
                                var2 = Integer.reverse(Integer.reverse((var1 ^ -2118312983 ^ 489287793) + 489287793));
                                var49 = (int)(6444530738556917745L ^ var1 ^ -2851056494332010738L);
                                var2 = (var1 ^ 544203596 ^ 489287793) + 489287793 ^ 1347940071 ^ 1347940071;
                                var3++;
                            }
                            continue;
                        }

                        if (var3 == 1698645806) {
                            int var47 = (Integer.rotateLeft(2137298716 ^ var1, 18) - 1904995231) * 2137298717;
                            var47 = (int)(7392023761879705012L ^ var1 ^ -9109646664312856326L);
                            var2 = (int)((var1 ^ 680801825 ^ 489287793) + 489287793 ^ 68559589340314515L ^ 68559589340314515L);
                            var3--;
                            continue;
                        }
                    }
                } else if (var3 > -215087363) {
                    if (var3 == -116312630) {
                        int var57 = Integer.rotateRight(1833772578 ^ var1, 16) + 1085619545;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -1969960365 ^ 489287793) + 489287793));
                        var57 = Integer.rotateLeft(-1250628064 ^ var1, 9) + -41519845;

                        try {
                            var3 -= 2;
                            if ((5512436757530884109L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (var1 ^ 680801825 ^ 489287793) + 489287793 ^ 42055999 ^ 42055999;
                        } catch (IllegalStateException var6) {
                            var2 = (var1 ^ 680801825 ^ 489287793) + 489287793;
                        }

                        var3 -= 3;
                        continue;
                    }

                    if (var3 == 544203596) {
                        int var54 = Integer.rotateRight(-1944044022 ^ var1, 4) + -62578063;
                        if (!this.isPanic()) {
                            try {
                                if ((759289132302856091L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = (var1 ^ -2112465544 ^ 489287793) + 489287793;
                            } catch (IllegalArgumentException var9) {
                                var2 = (var1 ^ -2112465544 ^ 489287793) + 489287793;
                            }
                        } else {
                            var54 = (int)(157681329360749462L ^ var1 ^ -7360539616353736271L);
                            var2 = (var1 ^ -2042724294 ^ 489287793) + 489287793 ^ 1340424313 ^ 1340424313;
                            var54 = (int)(4290344845095266277L ^ var1 ^ 5097867083042904773L);
                            var2 = (var1 ^ -2112465544 ^ 489287793) + 489287793 ^ -61594515 ^ -61594515;
                            var3 += 4;
                        }
                        continue;
                    }

                    int var53 = Integer.rotateRight(-1830907794 ^ var1, 5) - -850322291;
                } else {
                    if (var3 == -274069550) {
                        int var60 = Integer.rotateRight(-482019125 ^ var1, 15) + -1984446512;
                        var2 = (var1 ^ 1606214564 ^ 489287793) + 489287793 ^ 32361622 ^ 32361622;
                        var60 = Integer.rotateLeft(-1607189852 ^ var1, 7) - 1789966615;
                        var2 = (var1 ^ 680801825 ^ 489287793) + 489287793 + -1460352620 - -1460352620;
                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -215087363) {
                        int var59 = (Integer.rotateRight(-2077716545 ^ var1, 3) - 88541020) * -2077716545;
                        this.Cls_597.id_1240(this.Cls_597.id_1378());
                        Cls_133.id_1797().id_1798();

                        try {
                            var3 -= 2;
                            if ((-7129988170796217453L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (var1 ^ 544203596 ^ 489287793) + 489287793 ^ -1397077424 ^ -1397077424;
                        } catch (NoSuchElementException var10) {
                            var2 = Integer.reverse(Integer.reverse((var1 ^ 544203596 ^ 489287793) + 489287793));
                        }

                        var3 -= 3;
                        continue;
                    }
                }
            } else if (var3 > -1261563271) {
                if (var3 > -814238285) {
                    if (var3 == -736297304) {
                        int var66 = (Integer.rotateRight(-1963830925 ^ var1, 4) + -675972056) * -1963830925;

                        try {
                            if ((181396259592959903L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (var1 ^ 680801825 ^ 489287793) + 489287793;
                        } catch (NoSuchElementException var4) {
                            var2 = (var1 ^ 680801825 ^ 489287793) + 489287793;
                        }

                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -571535348) {
                        int var63 = Integer.rotateLeft(-1332109908 ^ var1, 9) - 1727510287;
                        var63 = (int)(-4512723518953836331L ^ var1 ^ -2968950935959883922L);
                        var2 = (var1 ^ -1896370473 ^ 489287793) + 489287793 + 88300790 - 88300790;
                        var63 = (int)(-2515072380659084081L ^ var1 ^ -6301309499697784864L);
                        var2 = (var1 ^ 680801825 ^ 489287793) + 489287793 ^ 50511152 ^ 50511152;
                        var3 -= 4;
                        continue;
                    }

                    int var62 = (Integer.rotateRight(-1265157737 ^ var1, 9) - -491939708) * -1265157737;
                } else {
                    if (var3 == -1167850843) {
                        int var68 = Integer.rotateRight(309885611 ^ var1, 5) + 1089763824;
                        var2 = (int)((var1 ^ 680801825 ^ 489287793) + 489287793 ^ 5650807408491707532L ^ 5650807408491707532L);
                        var3 += 4;
                        continue;
                    }

                    if (var3 == -814238285) {
                        int var67 = Integer.rotateLeft(1191044136 ^ var1, 11) + -1659092973;

                        try {
                            var3 += 2;
                            var2 = (var1 ^ 680801825 ^ 489287793) + 489287793;
                        } catch (IllegalArgumentException var7) {
                            var2 = Integer.reverse(Integer.reverse((var1 ^ 680801825 ^ 489287793) + 489287793));
                        }

                        var3++;
                        continue;
                    }
                }
            } else {
                if (var3 == -2112465544) {
                    int var78 = (Integer.rotateRight(1388474971 ^ var1, 13) + 166295616) * 1388474971;
                    this.setPanic(false);
                    return;
                }

                if (var3 == -1998835554) {
                    int var74 = (Integer.rotateRight(1121858422 ^ var1, 11) - 491117189) * 1121858423;
                    var2 = (var1 ^ 550724545 ^ 489287793) + 489287793 + -582524996 - -582524996;
                    var74 = Integer.rotateRight(-1179293873 ^ var1, 10) - -2125127220;
                    var74 = (int)(208426555799490274L ^ var1 ^ 631213048658634777L);
                    var2 = (int)((var1 ^ -1653066788 ^ 489287793) + 489287793 ^ 871287572610634587L ^ 871287572610634587L);
                    var74 = (int)(6900793424933020013L ^ var1 ^ -1482389870839262632L);
                    var2 = (var1 ^ 680801825 ^ 489287793) + 489287793 + -1479496061 - -1479496061;
                    var3 += 4;
                    continue;
                }

                int var69 = Integer.rotateRight(847512174 ^ var1, 9) - 576318093;
                if (var3 == -1261563271) {
                    var69 = Integer.rotateLeft(819821057 ^ var1, 9) + -282106534;
                    var69 = (int)(-977329239284716721L ^ var1 ^ 6127291441497000206L);
                    var2 = (var1 ^ -1606971012 ^ 489287793) + 489287793;
                    var69 = Integer.rotateRight(-1854894714 ^ var1, 5) - -1593916811;

                    try {
                        var3 -= 4;
                        if ((5101372271672964661L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = (var1 ^ 680801825 ^ 489287793) + 489287793 ^ -1195248318 ^ -1195248318;
                    } catch (UnsupportedOperationException var5) {
                        var2 = (var1 ^ 680801825 ^ 489287793) + 489287793 ^ 1377552451 ^ 1377552451;
                    }
                    continue;
                }
            }

            int var70 = (Integer.rotateRight(-345803201 ^ var1, 16) - -2056720164) * -345803201;
            var2 = (var1 ^ 680801825 ^ 489287793) + 489287793;
        }
    }

    public static Moondlc getInstance() {
        int var0 = Cls_283.id_5477(-958207165);
        int var1 = var0 ^ 600834319;
        if ((var1 ^ var0) != 600834319) {
            int var10000 = Integer.rotateLeft(-449648052 ^ var0, 15) - -980943249;
        }

        return INSTANCE;
    }

    public void initialize() {
        int var3 = 1682292495;
        var3 = Integer.rotateLeft(var3 * 227407891, 23) ^ 1740440692;
        int var4 = var3 ^ -140036988;
        if ((var4 ^ var3) != -140036988) {
            int var10000 = (-1813869685 ^ var3) - -1974133923;
        }

        id_0872.info(
            "Initializing {}...",
            lzg60jbzzqnxn("\uf3ad\uf3ef\uf3cf\uf32e\uf304\uf36c\uf343", -1696831855 ^ -274626636, p92110fnn(-1825016165) ^ -277207902, 1563032890 - -1324757399)
        );
        this.id_0630 = new Cls_751();
        this.id_9055 = new Cls_696();
        this.id_6002 = new Cls_606();
        this.id_11710 = new Cls_769();
        this.id_3903 = new Cls_311();
        this.id_11065 = new Cls_476();
        this.id_7369 = new Cls_584();
        this.id_11711 = new Cls_802(new Cls_236());
        this.id_9866 = new Cls_504();
        this.id_0061 = new Cls_586();
        this.id_2537 = new Cls_250(new Cls_171(), new Cls_003());
        hx4htp5k3z(this.id_2537);
        tuu0cp3faymaa(this.id_2537);
        this.Cls_597 = Cls_067.id_0873();
        this.Cls_597.id_0874(r9ewyspnpqwlmpz(this.Cls_597));
        this.id_11709 = new Cls_812();
        pz1144c2hl(this.id_11709);
        ohvs0nos(Cls_353.id_6251());
        uhn0jkjzhr2a(Cls_767.id_6267());
        this.id_0061.id_9314();

        try {
            y8h0dfwe919().id_1621();
        } catch (Exception var6) {
            id_0872.error("Failed to l".concat("oad themes"), var6);
        }

        Cls_097.id_1993();
        nhlt324aan7();

        try {
            Class.forName(Cls_058.class.getName());
            Class.forName(Cls_121.class.getName());
        } catch (ClassNotFoundException var5) {
            throw new RuntimeException("Failed to force load render classes", var5);
        }

        Cls_817.id_2913();
        ResourceManagerHelper.get(class_3264.field_14188).registerReloadListener(new Cls_712(this));
        rfqhi3724qb58q8();
        this.id_9475 = new Cls_599();
        this.id_3670 = new Cls_821();
        this.id_9319 = new Cls_496();
        String var1 = System.getProperty("os.name");
        String var2 = dtgr37moy("user.name");
        if (var1.toLowerCase().contains("windows") && !var2.equals("sheluvparis")) {
            this.id_7369.id_9296();
        }

        q2xl0066g539();
        Cls_432.id_6257();
        Cls_540.id_8759("/assets/moondlc/sounds/welcome-sound.wav");
        e4du49rkbu();
        new Cls_734();
        new Cls_448();
        id_0872.info("{} initialized", "Moondlc");
    }

    public static class_2960 id(String var0) {
        int var1 = Cls_283.id_5477(-2087153728);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 1967823801;
        if ((var2 ^ var1) != 1967823801) {
            int var10000 = (Integer.rotateLeft(-154004359 ^ var1, 17) + -405923358) * -154004359;
            var10000 = (int)(3774221289625283407L ^ var1 ^ -8504903747829644016L);
        }

        return class_2960.method_60655(id_2669, var0);
    }

    private static Moondlc[] $values() {
        int var0 = -952309385;
        var0 = Integer.rotateLeft(var0 * -773548425, 23) ^ -1923092350;
        int var1 = var0 ^ 1886125638;
        if ((var1 ^ var0) != 1886125638) {
            int var10000 = (-1219029199 ^ var0) - -486162335;
        }

        return new Moondlc[]{INSTANCE};
    }

    private static CallSite pnuhg2rf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1554816558;
            var15 = Integer.rotateLeft(var15 * -1905275239, 26) ^ 2083239145;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 26);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 13);
            int var16 = var15 ^ -1026842568;
            if ((var16 ^ var15) != -1026842568) {
                int var10000 = (1637401066 ^ var15) - -1779740135;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_11715 ^ var1.hashCode() ^ var5 + id_4597 ^ var8 * -2002823839 ^ id_11715, 9) ^ id_4597);
            }

            String[] var9 = kf6uzq7i0nw3ly(new String(var7));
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

    private static void hx4htp5k3z(Cls_250 var0) {
        int var1 = -231499465;
        var1 = Integer.rotateLeft(var1 * 194512797, 6) ^ 162034573;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1219761565;
        if ((var2 ^ var1) != 1219761565) {
            int var10000 = (-1165521750 ^ var1) - 743991738;
        }

        var0.Cls_222();
    }

    private static int p92110fnn(int var0) {
        int var1 = -1282213233;
        var1 = Integer.rotateLeft(var1 * 939278671, 8) ^ 416502424;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 988396959;
        if ((var2 ^ var1) != 988396959) {
            int var10000 = (-1988409584 ^ var1) - -2009402311;
        }

        return Integer.reverse(var0);
    }

    private static String dtgr37moy(String var0) {
        int var1 = Cls_283.id_5477(-1363727336);
        int var2 = var1 ^ 389713242;
        if ((var2 ^ var1) != 389713242) {
            int var10000 = Integer.rotateRight(-1181900478 ^ var1, 10) + 2089035321;
        }

        return System.getProperty(var0);
    }

    private static void pz1144c2hl(Cls_812 var0) {
        int var1 = -508682413;
        var1 = Integer.rotateLeft(var1 * -685827283, 18) ^ 1034988619;
        int var2 = var1 ^ 867587440;
        if ((var2 ^ var1) != 867587440) {
            int var10000 = (-770160093 ^ var1) - -283548959;
        }

        var0.id_11483();
    }

    public void setPanic(boolean var1) {
        this.Cls_188 = var1;
    }

    private static void ohvs0nos(Cls_353 var0) {
        int var1 = 209926483;
        var1 = Integer.rotateLeft(var1 * 1524876687, 13) ^ 1874992400;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2147399008;
        if ((var2 ^ var1) != 2147399008) {
            int var10000 = (1937607731 ^ var1) + 308448353;
        }

        var0.id_6241();
    }

    public id_8727 getAi() {
        int var1 = -1696793824;
        var1 = Integer.rotateLeft(var1 * 981098691, 28) ^ -1156855183;
        int var2 = var1 ^ -1417661760;
        if ((var2 ^ var1) != -1417661760) {
            int var10000 = (828164576 ^ var1) + 1945259473;
        }

        return this.id_8882;
    }

    public boolean isPanic() {
        int var1 = Cls_283.id_5477(-495256168);
        int var2 = var1 ^ 42708859;
        if ((var2 ^ var1) != 42708859) {
            int var10000 = Integer.rotateRight(-521055517 ^ var1, 15) + 1100392632;
        }

        return this.Cls_188;
    }

    private static void e4du49rkbu() {
        int var0 = Cls_283.id_5477(-2000863264);
        int var1 = var0 ^ -1614782296;
        if ((var1 ^ var0) != -1614782296) {
            int var10000 = Integer.rotateLeft(394092360 ^ var0, 5) + -594794253;
        }

        Cls_530.id_7652();
    }

    public Cls_586 getFileManager() {
        int var1 = 450475900;
        var1 = Integer.rotateLeft(var1 * -665849869, 9) ^ -2099541712;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1437850051;
        if ((var2 ^ var1) != -1437850051) {
            int var10000 = (-1332375231 ^ var1) - -473842347;
        }

        return this.id_0061;
    }

    public Cls_311 getNotificationManager() {
        int var1 = -846091810;
        var1 = Integer.rotateLeft(var1 * -2137742681, 19) ^ 1297972573;
        int var2 = var1 ^ 43658879;
        if ((var2 ^ var1) != 43658879) {
            int var10000 = (-821327967 ^ var1) - 883778685;
        }

        return this.id_3903;
    }

    public Cls_696 getWayPointsManager() {
        int var1 = -1962366758;
        var1 = Integer.rotateLeft(var1 * -1738944927, 17) ^ -164722488;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1586302158;
        if ((var2 ^ var1) != -1586302158) {
            int var10000 = (712661992 ^ var1) + 710077539;
        }

        return this.id_9055;
    }

    public Cls_821 getServerConnectionHandler() {
        int var1 = -648437198;
        var1 = Integer.rotateLeft(var1 * 491365181, 16) ^ -1638805112;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -767109731;
        if ((var2 ^ var1) != -767109731) {
            int var10000 = (186611631 ^ var1) - 1606001889;
        }

        return this.id_3670;
    }

    private static String[] kf6uzq7i0nw3ly(String var0) {
        int var5 = 1295161289;
        var5 = Integer.rotateLeft(var5 * -2094267363, 3) ^ 663869697;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 66005086;
        if ((var6 ^ var5) != 66005086) {
            int var10000 = (1323155351 ^ var5) - -520667794;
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

    private static CallSite kf6uzq7i0nw3ly(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ xd0pvsue9z2 ^ var1.hashCode()) + var5 + qybeavxk + var8 ^ xd0pvsue9z2, 4) + qybeavxk
                );
            }

            String[] var9 = maemkbccs5h(new String(var7));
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

    private void createAvatar() {
        try {
            int var3 = -924790610;
            var3 = Integer.rotateLeft(var3 * 1390547609, 26) ^ 839511804;
            var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 13);
            int var4 = var3 ^ -1851623713;
            if ((var4 ^ var3) != -1851623713) {
                int var10000 = (1497540209 ^ var3) + 583121081;
            }

            BufferedImage var1 = ImageIO.read(new URL("https://moondlc.com/api/avat".concat("ars/ConeTin.jpg?t=1754613855632")));
            if (var1 == null) {
                return;
            }

            class_2960 var2 = id("temp/avatar");
            p7e1heqd610w3l(mc.method_1531(), var2, new class_1043(Cls_120.id_1230(var1, true)));
        } catch (Exception var5) {
        }
    }

    public Cls_476 getThemeManager() {
        int var1 = 875062962;
        var1 = Integer.rotateLeft(var1 * -10293635, 23) ^ 119537568;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -1444997761;
        if ((var2 ^ var1) != -1444997761) {
            int var10000 = (-1644727347 ^ var1) + 969659600;
        }

        return this.id_11065;
    }

    public Cls_812 getCommandManager() {
        int var1 = 200249781;
        var1 = Integer.rotateLeft(var1 * -671929239, 4) ^ -1105653937;
        int var2 = var1 ^ -877646821;
        if ((var2 ^ var1) != -877646821) {
            int var10000 = (-1067467346 ^ var1) + 651268753;
        }

        return this.id_11709;
    }

    public Cls_769 getFriendManager() {
        int var1 = 855163155;
        var1 = Integer.rotateLeft(var1 * 1829742833, 21) ^ -13065442;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1084539436;
        if ((var2 ^ var1) != -1084539436) {
            int var10000 = (-1918632761 ^ var1) - -220844181;
        }

        return this.id_11710;
    }

    public Cls_584 getDiscordManager() {
        int var1 = Cls_283.id_5477(-1956306297);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ -409901640;
        if ((var2 ^ var1) != -409901640) {
            int var10000 = (Integer.rotateRight(1827948351 ^ var1, 16) - 905068508) * 1827948351;
        }

        return this.id_7369;
    }

    public Cls_002 getMenuScreen() {
        int var1 = 2004198916;
        var1 = Integer.rotateLeft(var1 * 1721466859, 25) ^ -2079477349;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -169033740;
        if ((var2 ^ var1) != -169033740) {
            int var10000 = (-2103895568 ^ var1) + 364065052;
        }

        return this.id_7452;
    }

    private static String lzg60jbzzqnxn(String var0, int var1, int var2, int var3) {
        int var6 = Cls_283.id_5477(-1732959457);
        var6 = Integer.rotateLeft(var2 ^ var6, 8);
        int var7 = var6 ^ -997105737;
        if ((var7 ^ var6) != -997105737) {
            int var10000 = Integer.rotateLeft(1545895080 ^ var6, 14) + 751351699;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 2075408301) + var5 ^ id_11713, 27) ^ var2 + id_11714);
        }

        return new String(var4);
    }

    public Cls_496 getPoshalkoHandler() {
        int var1 = -885138000;
        var1 = Integer.rotateLeft(var1 * -161299177, 27) ^ -1948953967;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ 1243144553;
        if ((var2 ^ var1) != 1243144553) {
            int var10000 = (-2128266023 ^ var1) - -835200091;
        }

        return this.id_9319;
    }

    private static Cls_411 y8h0dfwe919() {
        int var0 = -922361140;
        var0 = Integer.rotateLeft(var0 * 1851422343, 16) ^ -1861764458;
        int var1 = var0 ^ 627059930;
        if ((var1 ^ var0) != 627059930) {
            int var10000 = (-328872426 ^ var0) + 2103102486;
        }

        return Cls_411.id_1619();
    }

    private static String pm6ozimm9iy(String var0, int var1, int var2, int var3) {
        int var4 = Cls_283.id_5477(-473291720);
        var4 = var1 ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 10);
        int var5 = var4 ^ 1808305230;
        if ((var5 ^ var4) != 1808305230) {
            int var10000 = (Integer.rotateRight(-2013091722 ^ var4, 4) - 2091910533) * -2013091721;
        }

        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    private static void tuu0cp3faymaa(Cls_250 var0) {
        int var1 = 1100301903;
        var1 = Integer.rotateLeft(var1 * -1368555425, 12) ^ 488463954;
        int var2 = var1 ^ -945161980;
        if ((var2 ^ var1) != -945161980) {
            int var10000 = (-2042839221 ^ var1) - -742014163;
        }

        var0.id_5074();
    }

    private static void uhn0jkjzhr2a(Cls_767 var0) {
        int var1 = 945923761;
        var1 = Integer.rotateLeft(var1 * -228050259, 6) ^ 977386781;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 19);
        int var2 = var1 ^ 1147316109;
        if ((var2 ^ var1) != 1147316109) {
            int var10000 = (2080571708 ^ var1) - -1045123470;
        }

        var0.id_3898();
    }

    private static String r9ewyspnpqwlmpz(Cls_067 var0) {
        int var1 = Cls_283.id_5477(1535596794);
        int var2 = var1 ^ 523766542;
        if ((var2 ^ var1) != 523766542) {
            int var10000 = (Integer.rotateLeft(1153389556 ^ var1, 11) - 1468582343) * 1153389557;
        }

        return var0.id_1374();
    }

    private static void nhlt324aan7() {
        int var0 = Cls_283.id_5477(-169303823);
        int var1 = var0 ^ -1342090387;
        if ((var1 ^ var0) != -1342090387) {
            int var10000 = (Integer.rotateLeft(1172960156 ^ var0, 11) - 2075270943) * 1172960157;
        }

        Cls_446.id_7509();
    }

    private static String o3w2icl9rui(String var0, int var1, int var2, int var3) {
        int var4 = -1210116795;
        var4 = Integer.rotateLeft(var4 * -614559151, 11) ^ -436166490;
        var4 = Integer.rotateLeft(var2 ^ var4, 15);
        int var5 = var4 ^ -1169856464;
        if ((var5 ^ var4) != -1169856464) {
            int var10000 = (228228469 ^ var4) + -304826246;
        }

        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    public id_6524 getTpsHandler() {
        int var1 = 1995029183;
        var1 = Integer.rotateLeft(var1 * 1810118505, 27) ^ -652032109;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -990662721;
        if ((var2 ^ var1) != -990662721) {
            int var10000 = (-1306913536 ^ var1) + -1348730298;
        }

        return this.id_2808;
    }

    public Cls_751 getMusicTracker() {
        int var1 = 1456707737;
        var1 = Integer.rotateLeft(var1 * -717474119, 19) ^ 1090955028;
        int var2 = var1 ^ -1194312111;
        if ((var2 ^ var1) != -1194312111) {
            int var10000 = (-301750584 ^ var1) - -985578628;
        }

        return this.id_0630;
    }

    public Cls_067 getConfigManager() {
        int var1 = -1051059455;
        var1 = Integer.rotateLeft(var1 * -1072185931, 17) ^ -569343963;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ 901427007;
        if ((var2 ^ var1) != 901427007) {
            int var10000 = (-186600386 ^ var1) + 1882102562;
        }

        return this.Cls_597;
    }

    private static String jm4972kju44(String var0, int var1, int var2, int var3) {
        int var4 = -1136002086;
        var4 = Integer.rotateLeft(var4 * 154691819, 21) ^ -442372661;
        var4 = var1 ^ var4;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1256816738;
        if ((var5 ^ var4) != -1256816738) {
            int var10000 = (157254724 ^ var4) - -102934523;
        }

        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    private static String ak8q8m2d2gja(String var0, int var1, int var2, int var3) {
        int var4 = -624429890;
        var4 = Integer.rotateLeft(var4 * 2043021555, 12) ^ 1799891031;
        var4 = var1 ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 8);
        int var5 = var4 ^ -697151197;
        if ((var5 ^ var4) != -697151197) {
            int var10000 = (213231005 ^ var4) + 1727308704;
        }

        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    private static void q2xl0066g539() {
        int var0 = -1472197351;
        var0 = Integer.rotateLeft(var0 * 1512765683, 9) ^ -805213507;
        int var1 = var0 ^ -724744606;
        if ((var1 ^ var0) != -724744606) {
            int var10000 = (2089634683 ^ var0) - 541527258;
        }

        Cls_026.Cls_695();
    }

    private static int hxz55weltpd07(int var0) {
        int var1 = Cls_283.id_5477(1018650078);
        int var2 = var1 ^ 492453180;
        if ((var2 ^ var1) != 492453180) {
            int var10000 = Integer.rotateRight(569204962 ^ var1, 7) + 538729113;
        }

        return Integer.reverse(var0);
    }

    public Cls_599 getChatListener() {
        int var1 = -306467322;
        var1 = Integer.rotateLeft(var1 * -687673109, 20) ^ 219006492;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ 4101610;
        if ((var2 ^ var1) != 4101610) {
            int var10000 = (-310035476 ^ var1) + -493475356;
        }

        return this.id_9475;
    }

    public void setMenuScreen(Cls_002 var1) {
        int var2 = 572971458;
        var2 = Integer.rotateLeft(var2 * 705896753, 27) ^ 1897542185;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 21);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1024802557;
        if ((var3 ^ var2) != 1024802557) {
            int var10000 = (523495231 ^ var2) - -1317870976;
        }

        this.id_7452 = var1;
    }

    private static void rfqhi3724qb58q8() {
        int var0 = -179121172;
        var0 = Integer.rotateLeft(var0 * -237856523, 16) ^ -172433150;
        int var1 = var0 ^ -886287252;
        if ((var1 ^ var0) != -886287252) {
            int var10000 = (1048479616 ^ var0) + 483375034;
        }

        Cls_681.id_5994();
    }

    private static String sdpvvf9rxac8(String var0, int var1, int var2, int var3) {
        int var4 = -182331041;
        var4 = Integer.rotateLeft(var4 * -1717309995, 10) ^ 1340828843;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 28);
        int var5 = var4 ^ -863299183;
        if ((var5 ^ var4) != -863299183) {
            int var10000 = (967491790 ^ var4) + -1188062690;
        }

        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    private static String k96g9a75yg4w6b(String var0, int var1, int var2, int var3) {
        int var4 = Cls_283.id_5477(-965294970);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 17);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -933721508;
        if ((var5 ^ var4) != -933721508) {
            int var10000 = (Integer.rotateRight(237915866 ^ var4, 4) + -1141298271) * 237915867;
        }

        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    public Cls_504 getTargetManager() {
        return this.id_9866;
    }

    private static String[] maemkbccs5h(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void p7e1heqd610w3l(class_1060 var0, class_2960 var1, class_1044 var2) {
        int var3 = -2063391762;
        var3 = Integer.rotateLeft(var3 * 1239223767, 15) ^ -2139264398;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 14);
        int var4 = var3 ^ -1720488050;
        if ((var4 ^ var3) != -1720488050) {
            int var10000 = (477121632 ^ var3) + 1937928199;
        }

        var0.method_4616(var1, var2);
    }

    private static String kin9ybjknuv(String var0, int var1, int var2, int var3) {
        int var4 = -971719939;
        var4 = Integer.rotateLeft(var4 * 1561484553, 15) ^ 301512280;
        var4 = Integer.rotateLeft(var1 ^ var4, 17);
        var4 = Integer.rotateLeft(var3 ^ var4, 14);
        int var5 = var4 ^ 28147294;
        if ((var5 ^ var4) != 28147294) {
            int var10000 = (-944126813 ^ var4) - -392381645;
        }

        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    public Cls_802 getRotationHandler() {
        int var1 = Cls_283.id_5477(267117054);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 984952384;
        if ((var2 ^ var1) != 984952384) {
            int var10000 = (Integer.rotateRight(895406014 ^ var1, 9) - 2061027133) * 895406015;
        }

        return this.id_11711;
    }

    public Cls_250 getModuleManager() {
        int var1 = Cls_283.id_5477(-245123200);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1595818560;
        if ((var2 ^ var1) != -1595818560) {
            int var10000 = Integer.rotateLeft(1367476800 ^ var1, 13) + -484647685;
        }

        return this.id_2537;
    }

    public Cls_606 getEventManager() {
        int var1 = -781567955;
        var1 = Integer.rotateLeft(var1 * -1274158171, 7) ^ 1673674730;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ -888777101;
        if ((var2 ^ var1) != -888777101) {
            int var10000 = (443313758 ^ var1) - -565232037;
        }

        return this.id_6002;
    }
}
