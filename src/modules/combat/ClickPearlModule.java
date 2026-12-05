package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1268;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2596;
import net.minecraft.class_2886;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "Click Pearl", category = ModuleCategory.id_2772, desc = "Throws an ender pearl instantly from a bind")
public class ClickPearlModule extends ModuleBase {
    private static final int id_11191 = 45;
    private final Cls_095 id_10663 = new Cls_095(this, "Throw Key");
    private final Cls_214 id_11192 = new Cls_214(this, "Legit").id_0305(false);
    private Cls_809 id_5926 = Cls_809.id_11193;
    private boolean Cls_406;
    private boolean id_6121;
    private int id_5856 = -1;
    private int id_6446 = -1;
    private int id_1069 = -1;
    private final Cls_255<Cls_024> id_10223 = this::id_9696;
    private final Cls_255<Cls_055> id_11194 = this::id_0656;
    private static final int id_4360 = -1395775532;
    private static final int id_9935 = 1777760156;
    private static final int id_10540 = -1322836731;
    private static final int id_11195 = -1035838588;
    private static final int n9ena4w = 1484098980;
    private static final int yl7upk5 = -949892516;



    @Override
    public void nt() {
        int var1 = 1020872256;
        var1 = Integer.rotateLeft(var1 * -2101627877, 28) ^ 1119751150;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ -810665780;
        if ((var2 ^ var1) != -810665780) {
            int var10000 = (-210272628 ^ var1) - 341659165;
        }

        this.Cls_406 = false;
        this.id_5396();
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = -71626677;
        var1 = Integer.rotateLeft(var1 * -1071149611, 26) ^ 1428597650;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = (-52659862 * 537246921 + -850377973 ^ var1) + 426682334 - 426682334;

        while (true) {
            var3 = ((var2 ^ var1) - -850377973) * 506404217;
            switch (var3 & 7) {
                case 0:
                    if (var3 == 644466648) {
                        int var60 = Integer.rotateLeft(-1873131036 ^ var1, 5) - 2135724503;
                        this.id_11196();
                        this.Cls_406 = false;
                        return;
                    }
                case 1:
                default:
                    break;
                case 2:
                    if (var3 == 178028066) {
                        int var53 = Integer.rotateRight(-240729141 ^ var1, 17) + 1200575696;
                        var2 = 1328222846 * 537246921 + -850377973 ^ var1 ^ -1454808816 ^ -1454808816;
                        var53 = (Integer.rotateLeft(1758007793 ^ var1, 16) + -1263088790) * 1758007793;
                        var53 = (int)(-6162120781563892913L ^ var1 ^ -9013810505722562266L);
                        var53 = (int)(-5346982184585249006L ^ var1 ^ -7683006430801902010L);
                        var2 = -103212971 * 537246921 + -850377973 ^ var1 ^ -1653978720 ^ -1653978720;
                        var53 = (int)(3519109768878138473L ^ var1 ^ 4184384595660491901L);
                        var2 = -52659862 * 537246921 + -850377973 ^ var1;
                        var3 -= 5;
                        continue;
                    }

                    if (var3 == 1229456842) {
                        int var51 = Integer.rotateLeft(-1854867995 ^ var1, 5) - -1593088522;
                        var51 = (int)(6035487434569214799L ^ var1 ^ 5386449302794603093L);
                        var2 = -52659862 * 537246921 + -850377973 ^ var1 ^ 490537907 ^ 490537907;
                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -52659862) {
                        id_6794.id_8798(1998303552, var1);
                        int var50 = (int)(-1644718789989073899L ^ var1 ^ 7818867046204866440L);
                        if (Cls_834.id_0021()) {
                            var2 = (644466648 * 537246921 + -850377973 ^ var1) + 2022253877 - 2022253877;
                            var3 -= 5;
                        } else {
                            try {
                                var3 -= 2;
                                if ((4541021919220553715L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = 178146284 * 537246921 + -850377973 ^ var1 ^ -161895849 ^ -161895849;
                            } catch (NoSuchElementException var8) {
                                var2 = (178146284 * 537246921 + -850377973 ^ var1) + -1404807751 - -1404807751;
                            }
                        }
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == -1752703141) {
                        int var48 = (Integer.rotateRight(538200795 ^ var1, 7) + -422400064) * 538200795;
                        var2 = Integer.reverse(Integer.reverse(-2135758584 * 537246921 + -850377973 ^ var1));
                        var48 = (Integer.rotateRight(2136712531 ^ var1, 18) + 1886823496) * 2136712531;

                        try {
                            if ((960990332818400635L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (-52659862 * 537246921 + -850377973 ^ var1) + 778072855 - 778072855;
                        } catch (IllegalStateException var5) {
                            var2 = (-52659862 * 537246921 + -850377973 ^ var1) + -7559823 - -7559823;
                        }

                        var3 += 2;
                        continue;
                    }

                    if (var3 == -1881174805) {
                        int var47 = Integer.rotateLeft(-2097051796 ^ var1, 3) - -510851761;
                        var2 = -52659862 * 537246921 + -850377973 ^ var1;
                        continue;
                    }

                    int var44 = (Integer.rotateRight(1722715030 ^ var1, 15) - 1937802853) * 1722715031;
                    if (var3 == -2013070021) {
                        var44 = Integer.rotateRight(-1226987794 ^ var1, 9) - 691328525;
                        var2 = (-126858792 * 537246921 + -850377973 ^ var1) + 2061824414 - 2061824414;
                        id_6794.id_8798(1913436992, var1);
                        var44 = (int)(-1424330480294396907L ^ var1 ^ 8683558174659999142L);
                        var2 = (int)(-52659862 * 537246921 + -850377973 ^ var1 ^ 3590564920109765115L ^ 3590564920109765115L);
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == 178146284) {
                        int var43 = Integer.rotateLeft(-1952875992 ^ var1, 4) + -336369133;
                        id_11197();

                        try {
                            var3 -= 2;
                            if ((7315179787962403235L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = 644466648 * 537246921 + -850377973 ^ var1;
                        } catch (ArithmeticException var7) {
                            var2 = (644466648 * 537246921 + -850377973 ^ var1) + 1255400198 - 1255400198;
                        }
                        continue;
                    }

                    if (var3 == -1539234548) {
                        int var40 = (Integer.rotateRight(-787058925 ^ var1, 13) + 1444221576) * -787058925;
                        var40 = (int)(9137225483114409766L ^ var1 ^ 1811625654281261130L);
                        var2 = Integer.reverse(Integer.reverse(-534822086 * 537246921 + -850377973 ^ var1));
                        var40 = (int)(3339882419784179162L ^ var1 ^ -5202852540100382366L);
                        var2 = Integer.reverse(Integer.reverse(-52659862 * 537246921 + -850377973 ^ var1));
                        var3 -= 4;
                        continue;
                    }

                    int var39 = (Integer.rotateRight(25712499 ^ var1, 3) + 870331944) * 25712499;
                    break;
                case 5:
                    if (var3 == 51667781) {
                        int var37 = Integer.rotateRight(-1224523162 ^ var1, 9) - 767732117;
                        var2 = Integer.reverse(Integer.reverse(1509789237 * 537246921 + -850377973 ^ var1));
                        var37 = Integer.rotateRight(2126081743 ^ var1, 18) - 1557269068;

                        try {
                            if ((-714573640497810075L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(-52659862 * 537246921 + -850377973 ^ var1));
                        } catch (NoSuchElementException var6) {
                            var2 = (int)(-52659862 * 537246921 + -850377973 ^ var1 ^ 8150932701153400996L ^ 8150932701153400996L);
                        }

                        var3--;
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == -1111319826) {
                        int var35 = (Integer.rotateLeft(1812199289 ^ var1, 16) + 416847586) * 1812199289;
                        var35 = (int)(-5858803490971391153L ^ var1 ^ 5762499871680032947L);
                        var2 = (int)(-52659862 * 537246921 + -850377973 ^ var1 ^ 4170017231778321277L ^ 4170017231778321277L);
                        var3 += 4;
                        continue;
                    }

                    if (var3 == 1369117782) {
                        int var31 = Integer.rotateLeft(993393572 ^ var1, 10) - 803674135;
                        var2 = -380871428 * 537246921 + -850377973 ^ var1;
                        var31 = (Integer.rotateRight(844651835 ^ var1, 9) + 487647584) * 844651835;
                        var2 = Integer.reverse(Integer.reverse(-52659862 * 537246921 + -850377973 ^ var1));
                        var31 = (Integer.rotateLeft(10912885 ^ var1, 3) - 411543910) * 10912885;
                        var31 = (int)(-4461894841423041713L ^ var1 ^ -6205816138057111047L);
                        var3 += 2;
                        continue;
                    }

                    int var30 = Integer.rotateLeft(-420382068 ^ var1, 15) - -73697745;
                    break;
                case 7:
                    if (var3 == -1370318129) {
                        int var10000 = (Integer.rotateLeft(359081080 ^ var1, 5) + -1680143933) * 359081081;

                        try {
                            var3 -= 5;
                            if ((-8691166147546243817L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(Integer.reverse(-52659862 * 537246921 + -850377973 ^ var1));
                        } catch (IllegalStateException var4) {
                            var2 = Integer.reverse(Integer.reverse(-52659862 * 537246921 + -850377973 ^ var1));
                        }

                        var3 += 3;
                        continue;
                    }
            }

            int var58 = (Integer.rotateLeft(226411381 ^ var1, 4) - -1497937306) * 226411381;
            var58 = (int)(-3473281055936156849L ^ var1 ^ 2873440710721811017L);
            var2 = Integer.reverse(Integer.reverse(-52659862 * 537246921 + -850377973 ^ var1));
        }
    }

    private static CallSite id_9958(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2056822992;
            var15 = Integer.rotateLeft(var15 * -240390123, 24) ^ 369214056;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 7);
            var15 = Integer.rotateLeft((var6 != null ? System.identityHashCode(var6) : 0) ^ var15, 24);
            int var16 = var15 ^ -70169582;
            if ((var16 ^ var15) != -70169582) {
                int var10000 = (2125861666 ^ var15) - -1496232130;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_10540 ^ var1.hashCode()) + var5 + id_11195 + var8 ^ id_10540, 11) + id_11195);
            }

            String[] var9 = id_11198(new String(var7));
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

    private void id_9696(Cls_024 var1) {
        int var3 = id_6794.id_1046(-1379012266);
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 29);
        int var4 = var3 ^ 1944631027;
        if ((var4 ^ var3) != 1944631027) {
            int var10000 = Integer.rotateLeft(-567982171 ^ var3, 14) - -354333642;
            var10000 = (int)(2060372194257857359L ^ var3 ^ 3332807872713692414L);
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            boolean var2 = this.id_10663.id_1934() != -1 && Cls_119.id_0080(this.id_10663.id_1934());
            if (var2 && !this.Cls_406 && this.id_5926 == Cls_809.id_11193 && mc.field_1755 == null) {
                this.id_10230();
            }

            this.Cls_406 = var2;
        } else {
            this.id_11196();
        }
    }

    private void id_0656(Cls_055 var1) {
        int var2 = -207673462;
        var2 = Integer.rotateLeft(var2 * 1153206437, 14) ^ 1332175969;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -13154839;
        if ((var3 ^ var2) != -13154839) {
            int var10000 = (212361827 ^ var2) + -1912279245;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_5926 != Cls_809.id_11193) {
            if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
                switch (this.id_5926) {
                    case id_11199:
                        id_3873.id_5955(this.id_1069, this.id_6446);
                        this.id_6121 = true;
                        this.id_5926 = Cls_809.id_9399;
                        break;
                    case id_9399:
                        this.id_9147();
                        if (this.id_11192.id_0179()) {
                            this.id_5926 = Cls_809.id_11200;
                        } else {
                            this.id_11201();
                        }
                        break;
                    case id_11200:
                        this.id_11201();
                        break;
                    case id_0460:
                        this.id_7090();
                        this.id_5926 = this.id_6121 ? Cls_809.id_8053 : Cls_809.id_11193;
                        if (this.id_5926 == Cls_809.id_11193) {
                            this.id_5396();
                        }
                        break;
                    case id_8053:
                        id_3873.id_5955(this.id_1069, this.id_6446);
                        this.id_5396();
                        break;
                    default:
                        this.id_5396();
                }
            } else {
                this.id_11196();
            }
        }
    }

    private void id_10230() {
        try {
            int var3 = -1664859863;
            var3 = Integer.rotateLeft(var3 * -264950715, 4) ^ -308406900;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ 1166193434;
            if ((var4 ^ var3) != 1166193434) {
                int var10000 = (-649661901 ^ var3) - 1896851653;
            }

            if ((847 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        int var1 = this.id_0380();
        if (var1 != -1) {
            this.id_5856 = id_8913(mc.field_1724).field_7545;
            if (var1 == (1231253045 ^ 1231253016)) {
                this.id_6446 = Integer.reverse(-1465791081) ^ -374110920;
                this.id_5926 = Cls_809.id_11200;
            } else if (var1 < -598497988 + 598497997) {
                this.id_6446 = var1;
                this.id_5926 = var1 == this.id_5856 ? Cls_809.id_11200 : Cls_809.id_9399;
            } else {
                int var2 = id_11202(this);
                if (var2 == -1) {
                    id_11203(this);
                } else {
                    this.id_1069 = var1;
                    this.id_6446 = var2;
                    this.id_5926 = Cls_809.id_11199;
                }
            }
        }
    }

    private void id_9147() {
        int var3 = 0;
        int var1 = -1804966131;
        var1 = Integer.rotateLeft(var1 * -1987215573, 11) ^ -802144838;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = (int)(1341670547 + var1 ^ 1209143458386604087L ^ 1209143458386604087L);

        while (true) {
            var3 = var2 - var1;
            switch (var3 & 15) {
                case 0:
                    if (var3 == -1900946160) {
                        int var103 = (Integer.rotateLeft(1460896537 ^ var1, 13) + -1883603134) * 1460896537;
                        var103 = (int)(-7664795457497535665L ^ var1 ^ -6397219122220333421L);

                        try {
                            var3 -= 2;
                            var2 = 1341670547 + var1;
                        } catch (ArithmeticException var5) {
                            var2 = (int)(1341670547 + var1 ^ 6543117734128363355L ^ 6543117734128363355L);
                        }

                        var3 += 4;
                        continue;
                    }
                case 1:
                case 5:
                case 9:
                case 12:
                default:
                    break;
                case 2:
                    if (var3 == 442445058) {
                        int var100 = Integer.rotateRight(1865006790 ^ var1, 16) - 2053880117;
                        if (this.id_6446 <= (86318055 ^ 86318063)) {
                            var2 = Integer.reverse(Integer.reverse(-774861085 + var1));
                            var100 = Integer.rotateRight(-1016456697 ^ var1, 11) - -1372142060;
                            var2 = (int)(1096426747 + var1 ^ -608632473048844199L ^ -608632473048844199L);
                            var3--;
                        } else {
                            var2 = 1306587655 + var1 + 1571150944 - 1571150944;
                            var3 += 3;
                        }
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == 2108241187) {
                        int var97 = Integer.rotateLeft(1161111853 ^ var1, 11) - 1707973550;
                        var97 = (int)(-8680821253275849905L ^ var1 ^ -914086575896747298L);
                        var2 = 1341670547 + var1 ^ 1821425889 ^ 1821425889;
                        var97 = (Integer.rotateLeft(-740498320 ^ var1, 13) + -1407366965) * -740498319;
                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -237095965) {
                        int var93 = Integer.rotateRight(-813289662 ^ var1, 12) + 631068729;
                        var2 = Integer.reverse(Integer.reverse(281967305 + var1));
                        var93 = Integer.rotateLeft(-1201199355 ^ var1, 10) - 1490770134;
                        var93 = (int)(8851131516946017103L ^ var1 ^ -1224834950185265030L);
                        var2 = (int)(1341670547 + var1 ^ 6276799378347750174L ^ 6276799378347750174L);
                        var93 = (Integer.rotateRight(-1962367682 ^ var1, 4) - -630611523) * -1962367681;
                        continue;
                    }

                    if (var3 == 1341670547) {
                        int var91 = (Integer.rotateRight(1294768958 ^ var1, 12) - 1556376509) * 1294768959;
                        if (this.id_6446 >= 0) {
                            var91 = (int)(-8155271622299817395L ^ var1 ^ -5609568351128080268L);
                            var2 = 442445058 + var1 + -1678348290 - -1678348290;
                            var3 += 2;
                        } else {
                            try {
                                var3 += 5;
                                if ((-4916241418668279415L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = 1306587655 + var1 + 385171366 - 385171366;
                            } catch (NoSuchElementException var11) {
                                var2 = (int)(1306587655 + var1 ^ 1759010679936178717L ^ 1759010679936178717L);
                            }

                            var3 += 2;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == -1077897276) {
                        int var87 = Integer.rotateLeft(1870836964 ^ var1, 16) - -2060351785;
                        if (this.id_11192.id_0179()) {
                            var87 = (int)(-7272762191426427485L ^ var1 ^ 1716826891494661106L);
                            var2 = -1156772113 + var1 + 396285279 - 396285279;
                            var87 = (int)(8526431525559641887L ^ var1 ^ 1002220150429663606L);
                            var2 = 1694514669 + var1 + -1702290766 - -1702290766;
                            var3 -= 2;
                        } else {
                            var87 = (int)(-3797120299113458871L ^ var1 ^ 3105723864428329802L);
                            var2 = 203176744 + var1;
                        }
                        continue;
                    }

                    if (var3 == -957329836) {
                        int var84 = Integer.rotateRight(-156173809 ^ var1, 17) - -473176308;
                        var2 = (int)(-898320706 + var1 ^ -335619964102003002L ^ -335619964102003002L);
                        var84 = (Integer.rotateRight(-1656968769 ^ var1, 6) - 246820188) * -1656968769;
                        var2 = 1341670547 + var1 + -1605168539 - -1605168539;
                        var84 = Integer.rotateLeft(-758271676 ^ var1, 13) - -1958341001;
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == -1621333594) {
                        int var81 = (Integer.rotateLeft(2100100953 ^ var1, 18) + 751864578) * 2100100953;
                        var81 = (int)(-4639181075538187441L ^ var1 ^ 6897406977777390317L);
                        var2 = -1844517267 + var1 + -703072747 - -703072747;
                        var81 = (Integer.rotateRight(-565533418 ^ var1, 14) - -278422299) * -565533417;
                        var2 = 1341670547 + var1;
                        var3 += 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == -224757849) {
                        int var80 = Integer.rotateRight(462761282 ^ var1, 6) + 1533942329;

                        try {
                            var3 += 3;
                            if ((-514320813643779423L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(1341670547 + var1));
                        } catch (NoSuchElementException var9) {
                            var2 = (int)(1341670547 + var1 ^ -3190590891990840595L ^ -3190590891990840595L);
                        }

                        var3 -= 3;
                        continue;
                    }

                    if (var3 == 1306587655) {
                        int var79 = Integer.rotateRight(-674602066 ^ var1, 13) - 635416909;
                        return;
                    }

                    int var76 = Integer.rotateRight(1964005967 ^ var1, 17) - 827887308;
                    if (var3 == 1761539575) {
                        var76 = Integer.rotateRight(-1544125526 ^ var1, 7) + -550006575;
                        var2 = Integer.reverse(Integer.reverse(1572092573 + var1));
                        var76 = Integer.rotateRight(416400267 ^ var1, 6) + 96750864;

                        try {
                            if ((1808407116755194325L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = (int)(1341670547 + var1 ^ 5708282524579876822L ^ 5708282524579876822L);
                        } catch (UnsupportedOperationException var8) {
                            var2 = (int)(1341670547 + var1 ^ 5530106147592038006L ^ 5530106147592038006L);
                        }

                        var3--;
                        continue;
                    }
                    break;
                case 8:
                    if (var3 == 203176744) {
                        int var75 = (Integer.rotateRight(529039707 ^ var1, 6) + -706393792) * 529039707;
                        id_11204(this.id_6446);

                        try {
                            var3 += 2;
                            var2 = (int)(1723044685 + var1 ^ -5046127763630256262L ^ -5046127763630256262L);
                        } catch (IllegalArgumentException var10) {
                            var2 = Integer.reverse(Integer.reverse(1723044685 + var1));
                        }

                        var3 += 3;
                        continue;
                    }

                    if (var3 == 1376073528) {
                        int var73 = (Integer.rotateLeft(530270545 ^ var1, 6) + -668237814) * 530270545;
                        var73 = (int)(-2510220865571591345L ^ var1 ^ 3722369240481142658L);

                        try {
                            var3 -= 2;
                            var2 = 1341670547 + var1 ^ -64801566 ^ -64801566;
                        } catch (IllegalStateException var7) {
                            var2 = (int)(1341670547 + var1 ^ -3717638396042742965L ^ -3717638396042742965L);
                        }
                        continue;
                    }

                    int var72 = Integer.rotateRight(-1687793686 ^ var1, 6) + -708752239;
                    break;
                case 10:
                    if (var3 == -1130709350) {
                        int var70 = (Integer.rotateRight(861203122 ^ var1, 9) + 1000737481) * 861203123;
                        var2 = 1341670547 + var1 ^ -1225189828 ^ -1225189828;
                        var70 = Integer.rotateRight(-377413853 ^ var1, 16) + 1258316920;
                        continue;
                    }
                    break;
                case 11:
                    if (var3 == 1096426747) {
                        int var66 = Integer.rotateLeft(713289989 ^ var1, 8) - 710397654;
                        var66 = (int)(-1715485288260375729L ^ var1 ^ 4828002949000625587L);
                        if (this.id_6446 != this.id_5856) {
                            try {
                                var3 -= 4;
                                var2 = -1077897276 + var1 ^ 1949882425 ^ 1949882425;
                            } catch (NoSuchElementException var12) {
                                var2 = Integer.reverse(Integer.reverse(-1077897276 + var1));
                            }

                            var3 -= 2;
                        } else {
                            var66 = (int)(-121026062564712769L ^ var1 ^ -887450762419351179L);
                            var2 = 1884331186 + var1 ^ 2019397683 ^ 2019397683;
                            var66 = (int)(-2341010863941870912L ^ var1 ^ -2054852646046133545L);
                            var2 = (int)(1306587655 + var1 ^ 4651139776111060824L ^ 4651139776111060824L);
                            var3--;
                        }
                        continue;
                    }
                    break;
                case 13:
                    if (var3 == -137428787) {
                        int var65 = (Integer.rotateLeft(-669389484 ^ var1, 14) - 797006951) * -669389483;

                        try {
                            var3 += 4;
                            var2 = 1341670547 + var1 + -1937684790 - -1937684790;
                        } catch (IllegalArgumentException var6) {
                            var2 = 1341670547 + var1 + -481619594 - -481619594;
                        }

                        var3 += 4;
                        continue;
                    }

                    if (var3 == -1871821203) {
                        int var62 = (Integer.rotateLeft(1606773748 ^ var1, 14) - -1656376889) * 1606773749;
                        id_0432.id_3491(this.id_6446);
                        var62 = (int)(4836359748097195174L ^ var1 ^ -7326545040293286931L);
                        var2 = (int)(-1451381692 + var1 ^ -7334264225022890958L ^ -7334264225022890958L);
                        var62 = (int)(447588253847378774L ^ var1 ^ -5531910351164300867L);
                        var2 = 1723044685 + var1 + -1198443989 - -1198443989;
                        var3 -= 3;
                        continue;
                    }

                    int var56 = (Integer.rotateLeft(1839247357 ^ var1, 16) - 1255337694) * 1839247357;
                    var56 = (int)(-5831596642677757105L ^ var1 ^ -76417045205814283L);
                    if (var3 == 1694514669) {
                        var56 = Integer.rotateLeft(-228081299 ^ var1, 17) - 1592658798;
                        var56 = (int)(3518841073916242767L ^ var1 ^ 2580706734942833787L);
                        id_0432.id_3491(this.id_6446);
                        var56 = (int)(-1911921775209808769L ^ var1 ^ 575370182862071615L);
                        var2 = 1723044685 + var1 ^ -1440569912 ^ -1440569912;
                        continue;
                    }

                    if (var3 == 1723044685) {
                        var56 = (Integer.rotateRight(-1987991238 ^ var1, 4) + -1424941759) * -1987991237;
                        return;
                    }
                    break;
                case 14:
                    if (var3 == -541963490) {
                        int var53 = (Integer.rotateRight(-1613620870 ^ var1, 6) + 1590605057) * -1613620869;
                        var2 = (int)(-341211140 + var1 ^ 2030520653566514909L ^ 2030520653566514909L);
                        var53 = (Integer.rotateRight(-107108998 ^ var1, 18) + 1047832833) * -107108997;
                        var2 = 1868722241 + var1;
                        var53 = (Integer.rotateRight(-1001047938 ^ var1, 11) - -894470531) * -1001047937;
                        var2 = (int)(1341670547 + var1 ^ 2042966326911407510L ^ 2042966326911407510L);
                        var3--;
                        continue;
                    }

                    if (var3 == 1163841726) {
                        int var50 = Integer.rotateRight(197396642 ^ var1, 4) + 1897573081;
                        var2 = -2042078192 + var1;
                        var50 = Integer.rotateLeft(2091901925 ^ var1, 18) - 497694710;
                        var50 = (int)(-4747552841402094769L ^ var1 ^ 7404061935856570859L);

                        try {
                            var3 += 3;
                            if ((-8702220394098976497L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = 1341670547 + var1 ^ -145204328 ^ -145204328;
                        } catch (IllegalStateException var4) {
                            var2 = 1341670547 + var1 + -303663711 - -303663711;
                        }

                        var3 -= 2;
                        continue;
                    }

                    int var49 = Integer.rotateRight(-1329113813 ^ var1, 9) + 1820389232;
                    break;
                case 15:
                    if (var3 == -1277584497) {
                        int var10000 = Integer.rotateRight(2082229454 ^ var1, 18) - 197848109;
                        var2 = -309874914 + var1;
                        var10000 = Integer.rotateLeft(1297379457 ^ var1, 12) + 1637301978;
                        var10000 = (int)(-8077523981938922673L ^ var1 ^ 4614081966700540444L);
                        var2 = 1341670547 + var1 ^ -46042071 ^ -46042071;
                        var3 -= 4;
                        continue;
                    }
            }

            int var102 = (Integer.rotateRight(-463655393 ^ var1, 15) - -1415170820) * -463655393;
            var2 = 1341670547 + var1 + -879519506 - -879519506;
        }
    }

    private void id_11201() {
        int var7 = -1416441730;
        var7 = Integer.rotateLeft(var7 * 401562331, 14) ^ -54686563;
        int var8 = var7 ^ 946963125;
        if ((var8 ^ var7) != 946963125) {
            int var10000 = (-1813818677 ^ var7) + -2119269855;
        }

        class_1268 var1 = this.id_6446 == -1386817025 - -1386817070 ? class_1268.field_5810 : class_1268.field_5808;
        if (!this.id_11205(var1)) {
            id_11206(this);
        } else {
            Cls_772 var2 = id_6367().getRotationHandler().Cls_820();
            float var3 = id_11207(var2);
            float var4 = var2.id_0029();
            boolean var5 = Cls_768.id_4385;
            Cls_768.id_4385 = true;

            try {
                ((ClientPlayerInteractionManagerAccessor)mc.field_1761).invokeSendSequencedPacket(mc.field_1687, varSeq -> ClickPearlModule.id_4103(var1, var3, var4, varSeq));
                mc.field_1724.method_6104(var1);
            } finally {
                Cls_768.id_4385 = var5;
            }

            if (this.id_6446 != (Integer.reverse(722239310) ^ 1929261305) && this.id_6446 != this.id_5856) {
                this.id_5926 = Cls_809.id_0460;
            } else if (this.id_6121) {
                this.id_5926 = Cls_809.id_8053;
            } else {
                this.id_5396();
            }
        }
    }

    private boolean id_11205(class_1268 var1) {
        int var2 = id_6794.id_1046(933674120);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 23);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 26);
        int var3 = var2 ^ -813755112;
        if ((var3 ^ var2) != -813755112) {
            int var10000 = (Integer.rotateLeft(-119953008 ^ var2, 18) + 649668523) * -119953007;
        }

        if (var1 == class_1268.field_5810) {
            int var6 = id_3654(mc.field_1724.method_6079(), class_1802.field_8634) ? 1 : 0;
            if (id_6781() == 0) {
                var6 ^= 3492;
            }

            return var6 != 0;
        } else {
            return this.id_6446 >= 0
                && this.id_6446 < (Integer.reverse(72305112) ^ 462615081)
                && mc.field_1724.method_31548().method_5438(this.id_6446).method_31574(class_1802.field_8634);
        }
    }

    private static class_2596 id_4103(class_1268 var0, float var1, float var2, int var3) {
        int var4 = id_6794.id_1046(1691125235);
        var4 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var4, 28);
        int var5 = var4 ^ -379764822;
        if ((var5 ^ var4) != -379764822) {
            int var10000 = (Integer.rotateLeft(-1919829415 ^ var4, 4) + 688074754) * -1919829415;
            var10000 = (int)(5702423973578730319L ^ var4 ^ -3046540999456640105L);
        }

        return new class_2886(var0, var3, var1, var2);
    }

    private int id_0380() {
        int var1 = 0;
        int var2 = 0;
        int var5 = 0;
        int var3 = 436468369;
        var3 = Integer.rotateLeft(var3 * -1358068409, 16) ^ 689211450;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 11);
        int var4 = -1006344849 * -192162661 + -329631822 ^ var3;

        while (true) {
            var5 = ((var4 ^ var3) - -329631822) * -1055002221;
            if (var5 == -692040132) {
                int var10000 = Integer.rotateRight(319221894 ^ var3, 5) - 1379188597;
                var2 = var1;

                try {
                    var5 += 5;
                    if ((-8853406516366872219L ^ var3 | 1L) == 0L) {
                        throw new IllegalStateException();
                    }

                    var4 = 24216089 * -192162661 + -329631822 ^ var3 ^ -1879536996 ^ -1879536996;
                } catch (IllegalStateException var14) {
                    var4 = (int)(24216089 * -192162661 + -329631822 ^ var3 ^ -6497476846114871126L ^ -6497476846114871126L);
                }

                var5 += 5;
            } else if (var5 != 1045464136) {
                int var52 = (Integer.rotateRight(-249876841 ^ var3, 17) - 916996996) * -249876841;
                if (var5 != 1222478470) {
                    if (var5 != 1045537101) {
                        if (var5 != 943366832) {
                            switch (var5) {
                                case -1861472193:
                                    var52 = (Integer.rotateRight(-1053526310 ^ var3, 11) + 1773667233) * -1053526309;

                                    try {
                                        if ((1994051956085503597L ^ var3 | 1L) == 0L) {
                                            throw new IllegalArgumentException();
                                        }

                                        var4 = (int)(-1006344849 * -192162661 + -329631822 ^ var3 ^ 1104993403475709521L ^ 1104993403475709521L);
                                    } catch (IllegalArgumentException var7) {
                                        var4 = -1006344849 * -192162661 + -329631822 ^ var3 ^ -401291204 ^ -401291204;
                                    }

                                    var5 -= 4;
                                    break;
                                case -1833136926:
                                    var52 = (Integer.rotateRight(-85761570 ^ var3, 18) - 1709603101) * -85761569;
                                    var1++;

                                    try {
                                        var5 -= 3;
                                        var4 = -515459939 * -192162661 + -329631822 ^ var3 ^ -1991632579 ^ -1991632579;
                                    } catch (IllegalArgumentException var13) {
                                        var4 = (int)(-515459939 * -192162661 + -329631822 ^ var3 ^ -2718315513959244298L ^ -2718315513959244298L);
                                    }

                                    var5 += 5;
                                    break;
                                case -1766752614:
                                    var52 = Integer.rotateRight(-1520766037 ^ var3, 7) + 174137584;
                                    var4 = (-398289078 * -192162661 + -329631822 ^ var3) + 6012116 - 6012116;
                                    var52 = Integer.rotateLeft(-188749203 ^ var3, 17) - -1483013522;
                                    var52 = (int)(3894844363801684815L ^ var3 ^ 8489429446052921803L);
                                    var4 = (int)(-1006344849 * -192162661 + -329631822 ^ var3 ^ 12958454060623022L ^ 12958454060623022L);
                                    var52 = Integer.rotateLeft(-410299927 ^ var3, 15) + 238848626;
                                    var52 = (int)(2682456339742255951L ^ var3 ^ 205057931504904098L);
                                    var5 += 5;
                                    break;
                                case -1006344849:
                                    var52 = (Integer.rotateRight(-1755501581 ^ var3, 5) + 1487270312) * -1755501581;
                                    if (mc.field_1724.method_6079().method_31574(class_1802.field_8634)) {
                                        var4 = (int)(-653380988 * -192162661 + -329631822 ^ var3 ^ -207101774206520304L ^ -207101774206520304L);
                                        var52 = (Integer.rotateRight(-300779141 ^ var3, 16) + -660974304) * -300779141;
                                        var4 = Integer.reverse(Integer.reverse(-98613402 * -192162661 + -329631822 ^ var3));
                                    } else {
                                        var52 = (int)(8171662707134151656L ^ var3 ^ -2688813214724567266L);
                                        var4 = -819742662 * -192162661 + -329631822 ^ var3;
                                        var52 = (int)(-9211332713336420616L ^ var3 ^ 8509041290155306372L);
                                        var4 = Integer.reverse(Integer.reverse(1337171371 * -192162661 + -329631822 ^ var3));
                                        var5 -= 4;
                                    }
                                    break;
                                case -865243449:
                                    var52 = Integer.rotateLeft(1337229445 ^ var3, 12) - -1422315690;
                                    var52 = (int)(-8284883096024323249L ^ var3 ^ -6917384879181613091L);
                                    var4 = (-1555447390 * -192162661 + -329631822 ^ var3) + -582068863 - -582068863;
                                    var52 = (Integer.rotateLeft(-1409641827 ^ var3, 8) - -675979202) * -1409641827;
                                    var52 = (int)(7586380230866299727L ^ var3 ^ -8921486713361432767L);

                                    try {
                                        var4 = (-1006344849 * -192162661 + -329631822 ^ var3) + -738164067 - -738164067;
                                    } catch (UnsupportedOperationException var9) {
                                        var4 = -1006344849 * -192162661 + -329631822 ^ var3 ^ -2095787205 ^ -2095787205;
                                    }
                                    break;
                                case -668846166:
                                    var52 = Integer.rotateLeft(719681220 ^ var3, 8) - 908525815;

                                    try {
                                        var5 -= 4;
                                        var4 = -1006344849 * -192162661 + -329631822 ^ var3;
                                    } catch (ArithmeticException var6) {
                                        var4 = Integer.reverse(Integer.reverse(-1006344849 * -192162661 + -329631822 ^ var3));
                                    }
                                    break;
                                case -652727690:
                                    var52 = (Integer.rotateRight(-54859406 ^ var3, 18) + -1627397111) * -54859405;
                                    var2 = -1;
                                    var52 = (int)(-9075293314776679146L ^ var3 ^ -3111824376403940915L);
                                    var4 = (int)(1259323349 * -192162661 + -329631822 ^ var3 ^ 939875134732883681L ^ 939875134732883681L);
                                    var52 = (int)(7015771448110459998L ^ var3 ^ -1109232046555041941L);
                                    var4 = 24216089 * -192162661 + -329631822 ^ var3;
                                    break;
                                case -629797171:
                                    var52 = Integer.rotateRight(1611423715 ^ var3, 15) + -1512227912;
                                    var4 = Integer.reverse(Integer.reverse(-1088576506 * -192162661 + -329631822 ^ var3));
                                    var52 = (Integer.rotateLeft(2129190257 ^ var3, 18) + 1653633002) * 2129190257;
                                    var52 = (int)(-4874456875752166577L ^ var3 ^ 2011001382080402789L);

                                    try {
                                        var5 += 4;
                                        if ((-296955560808591753L ^ var3 | 1L) == 0L) {
                                            throw new UnsupportedOperationException();
                                        }

                                        var4 = Integer.reverse(Integer.reverse(-1006344849 * -192162661 + -329631822 ^ var3));
                                    } catch (UnsupportedOperationException var10) {
                                        var4 = (-1006344849 * -192162661 + -329631822 ^ var3) + -480038430 - -480038430;
                                    }

                                    var5 -= 3;
                                    break;
                                case -515459939:
                                    var52 = Integer.rotateLeft(-115843419 ^ var3, 18) - 777065782;
                                    var52 = (int)(4299513330572520271L ^ var3 ^ 2035771180031007364L);
                                    if (var1 < (Integer.reverse(1688817992) ^ 311072002)) {
                                        var52 = (int)(-652151154665434798L ^ var3 ^ -3277212950476996553L);
                                        var4 = -397800142 * -192162661 + -329631822 ^ var3 ^ -1612519313 ^ -1612519313;
                                        var52 = (int)(-4096526395895206933L ^ var3 ^ -8028735075368557667L);
                                        var4 = (int)(1272414225 * -192162661 + -329631822 ^ var3 ^ -8950921054882517871L ^ -8950921054882517871L);
                                        var5 -= 3;
                                    } else {
                                        var4 = (-1794311678 * -192162661 + -329631822 ^ var3) + 1337497855 - 1337497855;
                                        var52 = (Integer.rotateLeft(1027982424 ^ var3, 10) + 1875928547) * 1027982425;
                                        var4 = (int)(943366832 * -192162661 + -329631822 ^ var3 ^ -6024714477985858640L ^ -6024714477985858640L);
                                        var5 += 2;
                                    }
                                    break;
                                case -436546869:
                                    var52 = Integer.rotateRight(657762027 ^ var3, 7) + -1010969168;
                                    var4 = Integer.reverse(Integer.reverse(415564685 * -192162661 + -329631822 ^ var3));
                                    var52 = Integer.rotateLeft(1803504237 ^ var3, 16) - 147300974;
                                    var52 = (int)(-6211057278157264049L ^ var3 ^ 3877743427625483850L);
                                    var4 = (-1006344849 * -192162661 + -329631822 ^ var3) + 1999162081 - 1999162081;
                                    var5 -= 2;
                                    break;
                                case -98613402:
                                    var52 = Integer.rotateRight(60379915 ^ var3, 3) + 1945021840;
                                    var2 = Cls_345(531503144 ^ 532191272, 17);
                                    var52 = (int)(-8839466697334221071L ^ var3 ^ 3660958435119507318L);
                                    var4 = (24216089 * -192162661 + -329631822 ^ var3) + -1939710569 - -1939710569;
                                    var5 -= 3;
                                    break;
                                case 24216089:
                                    return var2;
                                case 343535704:
                                    var52 = Integer.rotateLeft(1084369736 ^ var3, 11) + -671032077;

                                    try {
                                        var5 += 4;
                                        if ((-3053342997359642677L ^ var3 | 1L) == 0L) {
                                            throw new UnsupportedOperationException();
                                        }

                                        var4 = Integer.reverse(Integer.reverse(-1006344849 * -192162661 + -329631822 ^ var3));
                                    } catch (UnsupportedOperationException var8) {
                                        var4 = -1006344849 * -192162661 + -329631822 ^ var3 ^ -98310365 ^ -98310365;
                                    }

                                    var5 += 5;
                                    break;
                                case 524817748:
                                    var52 = Integer.rotateRight(-1455191165 ^ var3, 8) + -2088008680;

                                    try {
                                        var4 = Integer.reverse(Integer.reverse(-1006344849 * -192162661 + -329631822 ^ var3));
                                    } catch (IllegalStateException var11) {
                                        var4 = Integer.reverse(Integer.reverse(-1006344849 * -192162661 + -329631822 ^ var3));
                                    }

                                    var5--;
                                    break;
                                case 593876498:
                                    var52 = (Integer.rotateRight(969166170 ^ var3, 10) + 52624673) * 969166171;
                                    var4 = (int)(-1060960442 * -192162661 + -329631822 ^ var3 ^ -1268904903497715827L ^ -1268904903497715827L);
                                    var52 = Integer.rotateRight(-2114708541 ^ var3, 3) + -1058210856;
                                    var4 = -1124121086 * -192162661 + -329631822 ^ var3 ^ 1444108040 ^ 1444108040;
                                    var52 = Integer.rotateLeft(1324065353 ^ var3, 12) + -1830402542;
                                    var52 = (int)(-8333615942448387249L ^ var3 ^ -1902626694104566429L);
                                    var4 = (-1006344849 * -192162661 + -329631822 ^ var3) + -1312660065 - -1312660065;
                                    break;
                                case 1272414225:
                                    var52 = Integer.rotateRight(1681776295 ^ var3, 15) - 668702068;
                                    if (!id_0958(id_11208(mc.field_1724), var1).method_31574(class_1802.field_8634)) {
                                        try {
                                            var5 += 4;
                                            if ((5475265384753981381L ^ var3 | 1L) == 0L) {
                                                throw new UnsupportedOperationException();
                                            }

                                            var4 = -1833136926 * -192162661 + -329631822 ^ var3;
                                        } catch (UnsupportedOperationException var12) {
                                            var4 = (-1833136926 * -192162661 + -329631822 ^ var3) + 372067127 - 372067127;
                                        }

                                        var5 += 5;
                                    } else {
                                        var52 = (int)(6880181783938195819L ^ var3 ^ 6679585692931134247L);
                                        var4 = (int)(-1826512134 * -192162661 + -329631822 ^ var3 ^ -6998135192628375464L ^ -6998135192628375464L);
                                        var52 = (int)(-4579993913912346693L ^ var3 ^ -3248534417767912144L);
                                        var4 = -692040132 * -192162661 + -329631822 ^ var3;
                                        var5 -= 3;
                                    }
                                    break;
                                case 1337171371:
                                    var52 = (Integer.rotateLeft(853489172 ^ var3, 9) - 761605031) * 853489173;
                                    var1 = 0;
                                    var4 = (-515459939 * -192162661 + -329631822 ^ var3) + 227719907 - 227719907;
                                    var52 = (Integer.rotateLeft(2099911249 ^ var3, 18) + 745983754) * 2099911249;
                                    var52 = (int)(-4640761039387563185L ^ var3 ^ -7662730617511423264L);
                                    var5 += 3;
                                    break;
                                default:
                                    var52 = (Integer.rotateLeft(-2051326664 ^ var3, 3) + 906627331) * -2051326663;
                                    var4 = -1006344849 * -192162661 + -329631822 ^ var3 ^ -1057543950 ^ -1057543950;
                            }
                        } else {
                            var52 = Integer.rotateRight(1310879458 ^ var3, 12) + 2055802009;
                            var2 = -1;
                            var4 = (int)(1387891029 * -192162661 + -329631822 ^ var3 ^ 8593067444588605134L ^ 8593067444588605134L);
                            var52 = Integer.rotateRight(-1834115002 ^ var3, 5) - -949745739;
                            var4 = (24216089 * -192162661 + -329631822 ^ var3) + 1515738354 - 1515738354;
                        }
                    } else {
                        var52 = (Integer.rotateRight(1914573982 ^ var3, 17) - -704504227) * 1914573983;
                        var52 = (int)(-1079803428081805632L ^ var3 ^ 8390610096163803094L);
                        var4 = -1006344849 * -192162661 + -329631822 ^ var3;
                        var5 -= 2;
                    }
                } else {
                    var52 = (Integer.rotateRight(1510262099 ^ var3, 14) + -353270712) * 1510262099;
                    var4 = (int)(-1218014638 * -192162661 + -329631822 ^ var3 ^ 5840195436029192291L ^ 5840195436029192291L);
                    var52 = Integer.rotateLeft(-361125208 ^ var3, 16) + 1763264915;
                    var4 = -1006344849 * -192162661 + -329631822 ^ var3;
                    var5--;
                }
            } else {
                int var104 = (Integer.rotateRight(2013139583 ^ var3, 17) - -1943937892) * 2013139583;
                var4 = (int)(31514222 * -192162661 + -329631822 ^ var3 ^ -4337616245188141003L ^ -4337616245188141003L);
                var104 = Integer.rotateLeft(2061742085 ^ var3, 18) - -437260330;
                var104 = (int)(-5165314071081981105L ^ var3 ^ -4539484275929981581L);
                var104 = (int)(7296528192514723464L ^ var3 ^ 1011001349329348437L);
                var4 = -1006344849 * -192162661 + -329631822 ^ var3;
                var5 += 3;
            }
        }
    }

    private int id_11209() {
        try {
            int var2 = 1694406706;
            var2 = Integer.rotateLeft(var2 * -311952737, 26) ^ -1701693315;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 14);
            int var3 = var2 ^ -1975109663;
            if ((var3 ^ var2) != -1975109663) {
                int var10000 = (-289886253 ^ var2) - 1607304625;
            }

            if ((975 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        for (int var1 = 0; var1 < -1619011068 + 1619011077; var1++) {
            if (id_0615(id_8448(mc.field_1724), var1).method_7960()) {
                return var1;
            }
        }

        for (int var5 = 0; var5 < 102078265 + -102078256; var5++) {
            if (var5 != this.id_5856) {
                return var5;
            }
        }

        return this.id_5856;
    }

    private void id_7090() {
        try {
            int var1 = -1909681516;
            var1 = Integer.rotateLeft(var1 * 26462231, 8) ^ -4097916;
            int var2 = var1 ^ 1344076155;
            if ((var2 ^ var1) != 1344076155) {
                int var10000 = (-567251985 ^ var1) + -519832830;
            }

            if ((950 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (this.id_5856 >= 0 && this.id_5856 <= Integer.rotateLeft(-2007658179 ^ 139825469, 4) && mc.field_1724 != null) {
            if (this.id_11192.id_0179()) {
                id_7496(this.id_5856);
            } else {
                id_7766(this.id_5856);
            }
        }
    }

    private void id_11196() {
        int var3 = 0;
        int var1 = -499578824;
        var1 = Integer.rotateLeft(var1 * -119852701, 10) ^ -996809771;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) + 131339244 - 131339244;

        while (true) {
            var3 = Integer.reverse(var2) ^ var1 ^ 783150772;
            switch (var3 & 15) {
                case 0:
                case 9:
                case 11:
                case 12:
                default:
                    break;
                case 1:
                    if (var3 == -2089779279) {
                        int var120 = (Integer.rotateLeft(-881804332 ^ var1, 12) - -1492886041) * -881804331;
                        this.id_7090();
                        if (this.id_6121) {
                            var2 = (int)(Integer.reverse(var1 ^ -285404374 ^ 783150772) ^ -2806636869479671712L ^ -2806636869479671712L);
                            var120 = (Integer.rotateRight(-799967469 ^ var1, 13) + 1044056712) * -799967469;
                            var2 = Integer.reverse(var1 ^ 435726897 ^ 783150772);
                        } else {
                            var2 = Integer.reverse(var1 ^ -1287352153 ^ 783150772) + -311488780 - -311488780;
                        }
                        continue;
                    }

                    if (var3 == 435726897) {
                        int var117 = (Integer.rotateRight(1081362295 ^ var1, 11) - -764262748) * 1081362295;
                        if (this.id_1069 >= (-656482757 ^ -656482766)) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 1975336605 ^ 783150772)));
                            var117 = (Integer.rotateRight(-1139090374 ^ var1, 10) + -878818751) * -1139090373;
                            var3 += 5;
                        } else {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1543838438 ^ 783150772)));
                            var117 = (Integer.rotateRight(478558678 ^ var1, 6) - 2023661605) * 478558679;
                            var2 = Integer.reverse(var1 ^ -1287352153 ^ 783150772) ^ -2025599396 ^ -2025599396;
                            var3 -= 3;
                        }
                        continue;
                    }

                    int var114 = Integer.rotateLeft(589611300 ^ var1, 7) - 1171325591;
                    if (var3 == 2002172017) {
                        var114 = Integer.rotateLeft(71253152 ^ var1, 3) + -2012875109;
                        var2 = Integer.reverse(var1 ^ 1848472174 ^ 783150772);
                        var114 = (Integer.rotateRight(-1332181285 ^ var1, 9) + 1725297600) * -1332181285;

                        try {
                            var3 += 4;
                            if ((-2841177971498267L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) + -1736962431 - -1736962431;
                        } catch (NoSuchElementException var6) {
                            var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772);
                        }

                        var3 -= 3;
                        continue;
                    }
                    break;
                case 2:
                    if (var3 == -1310501598) {
                        int var113 = Integer.rotateLeft(883423884 ^ var1, 9) - 1689581103;

                        try {
                            var3 -= 5;
                            var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772);
                        } catch (ArithmeticException var5) {
                            var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) ^ 681312590 ^ 681312590;
                        }

                        var3 += 2;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == 522270723) {
                        int var109 = Integer.rotateLeft(2089605345 ^ var1, 18) + 426500730;
                        var109 = (int)(-4738219070014035121L ^ var1 ^ 1209360648408453549L);
                        var2 = Integer.reverse(var1 ^ -1467278992 ^ 783150772) + -2105048288 - -2105048288;
                        var109 = Integer.rotateLeft(-1119872480 ^ var1, 10) + -283064037;
                        var2 = (int)(Integer.reverse(var1 ^ 719560301 ^ 783150772) ^ -1616505314058390487L ^ -1616505314058390487L);
                        var109 = Integer.rotateRight(1499643042 ^ var1, 14) + -682461479;
                        var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) ^ 1082733560 ^ 1082733560;
                        continue;
                    }

                    if (var3 == -1780194269) {
                        int var104 = Integer.rotateRight(-1999356766 ^ var1, 4) + -1777273127;
                        var2 = Integer.reverse(var1 ^ 1707841353 ^ 783150772);
                        var104 = Integer.rotateLeft(-1107439547 ^ var1, 10) - 102356886;
                        var104 = (int)(9173690020506430287L ^ var1 ^ 108230539516400463L);
                        var2 = Integer.reverse(var1 ^ -1333729859 ^ 783150772) + 1592329024 - 1592329024;
                        var104 = Integer.rotateLeft(166949225 ^ var1, 4) + 953703154;
                        var104 = (int)(-3800511057985475761L ^ var1 ^ 4888801543970110290L);
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -647477832 ^ 783150772)));
                        continue;
                    }

                    int var102 = Integer.rotateLeft(873119145 ^ var1, 9) + 1370134194;
                    var102 = (int)(-668763017620165809L ^ var1 ^ -2713274627031285599L);
                    break;
                case 4:
                    if (var3 == 1615029620) {
                        int var100 = Integer.rotateRight(-1343448189 ^ var1, 8) + 1376023576;
                        var2 = Integer.reverse(var1 ^ 364473208 ^ 783150772);
                        var100 = Integer.rotateLeft(-597536692 ^ var1, 14) - -1270523793;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -647477832 ^ 783150772)));
                        continue;
                    }

                    if (var3 == 899774212) {
                        int var96 = Integer.rotateLeft(-1115122015 ^ var1, 10) + -135799622;
                        var96 = (int)(9167702234800384847L ^ var1 ^ -8338270561616964699L);
                        var96 = (int)(4761389586865069733L ^ var1 ^ 5207471923573631478L);
                        var2 = Integer.reverse(var1 ^ 645834753 ^ 783150772) ^ 1583904291 ^ 1583904291;
                        var96 = (int)(-5888150808398025551L ^ var1 ^ -3358981975451569853L);
                        var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) ^ -1607160392 ^ -1607160392;
                        var3 += 5;
                        continue;
                    }

                    int var95 = (Integer.rotateRight(-2144453602 ^ var1, 3) - -1980307747) * -2144453601;
                    break;
                case 5:
                    if (var3 == -1467250795) {
                        int var93 = Integer.rotateLeft(-836437663 ^ var1, 12) + -86519302;
                        var93 = (int)(907008428278606671L ^ var1 ^ 6037219448949683453L);
                        var2 = (int)(Integer.reverse(var1 ^ -647477832 ^ 783150772) ^ 6287591792336062919L ^ 6287591792336062919L);
                        var3++;
                        continue;
                    }

                    if (var3 == -332647659) {
                        int var90 = Integer.rotateLeft(-1641773884 ^ var1, 6) - 717861623;
                        if (this.id_6446 >= 0) {
                            var2 = Integer.reverse(var1 ^ -1671740889 ^ 783150772) + 622382211 - 622382211;
                        } else {
                            var2 = Integer.reverse(var1 ^ -1452843052 ^ 783150772) ^ -1104475145 ^ -1104475145;
                            var90 = Integer.rotateLeft(-222438971 ^ var1, 17) - 1767570966;
                            var90 = (int)(3463118546175060815L ^ var1 ^ 1333209638161206735L);
                            var2 = Integer.reverse(var1 ^ -1287352153 ^ 783150772);
                            var3++;
                        }
                        continue;
                    }

                    int var86 = (Integer.rotateLeft(218074705 ^ var1, 4) + -1756374262) * 218074705;
                    var86 = (int)(-3581170479792854193L ^ var1 ^ -4780426855994347189L);
                    if (var3 == -20397259) {
                        var86 = (Integer.rotateRight(7413459 ^ var1, 3) + 303061704) * 7413459;
                        if (mc.field_1761 == null) {
                            var86 = (int)(2615772719592605446L ^ var1 ^ -3194419649279433397L);
                            var2 = (int)(Integer.reverse(var1 ^ -1287352153 ^ 783150772) ^ 4533648238020955434L ^ 4533648238020955434L);
                            var3 -= 5;
                        } else {
                            var2 = Integer.reverse(var1 ^ -2089779279 ^ 783150772) + 1526953397 - 1526953397;
                            var3--;
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == -156388554) {
                        int var83 = Integer.rotateLeft(-213051027 ^ var1, 17) - 2058597230;
                        var83 = (int)(3602799781813218127L ^ var1 ^ -7795586806518788562L);
                        var2 = Integer.reverse(var1 ^ -1223412456 ^ 783150772);
                        var83 = (Integer.rotateLeft(-1537990992 ^ var1, 7) + -359836021) * -1537990991;

                        try {
                            var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) + 1773744756 - 1773744756;
                        } catch (NoSuchElementException var7) {
                            var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) + 584267827 - 584267827;
                        }

                        var3 += 2;
                        continue;
                    }

                    if (var3 == 1295118486) {
                        int var82 = (Integer.rotateLeft(-1599152968 ^ var1, 7) + 2039110019) * -1599152967;

                        try {
                            var3 += 4;
                            if ((266858436209956463L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -647477832 ^ 783150772)));
                        } catch (UnsupportedOperationException var8) {
                            var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772);
                        }

                        var3 += 2;
                        continue;
                    }

                    int var80 = Integer.rotateLeft(188333353 ^ var1, 4) + 1616611122;
                    var80 = (int)(-3924021673034716337L ^ var1 ^ -2641217032993358137L);
                    break;
                case 7:
                    if (var3 == 291772359) {
                        int var77 = (Integer.rotateRight(432198586 ^ var1, 6) + 586498753) * 432198587;
                        if (mc.field_1724 != null) {
                            var2 = Integer.reverse(var1 ^ -20397259 ^ 783150772) ^ -2135876953 ^ -2135876953;
                            var77 = Integer.rotateRight(1219314534 ^ var1, 12) - -782710635;
                        } else {
                            var2 = Integer.reverse(var1 ^ -643924016 ^ 783150772);
                            var77 = (Integer.rotateRight(-1314991397 ^ var1, 9) + -2036783168) * -1314991397;
                            var2 = (int)(Integer.reverse(var1 ^ -1287352153 ^ 783150772) ^ 1318070696426070192L ^ 1318070696426070192L);
                            var3 -= 2;
                        }
                        continue;
                    }

                    if (var3 == -1671740889) {
                        int var76 = (Integer.rotateRight(-2001417985 ^ var1, 4) - -1841170916) * -2001417985;
                        if (this.id_6446 >= -724605093 - -724605102) {
                            try {
                                if ((3841288924029962769L ^ var1 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var2 = Integer.reverse(var1 ^ -1287352153 ^ 783150772);
                            } catch (UnsupportedOperationException var11) {
                                var2 = (int)(Integer.reverse(var1 ^ -1287352153 ^ 783150772) ^ -5163119127724783525L ^ -5163119127724783525L);
                            }

                            var3 += 2;
                        } else {
                            try {
                                var3 += 5;
                                var2 = (int)(Integer.reverse(var1 ^ -1010029506 ^ 783150772) ^ -6890936668438755745L ^ -6890936668438755745L);
                            } catch (UnsupportedOperationException var10) {
                                var2 = (int)(Integer.reverse(var1 ^ -1010029506 ^ 783150772) ^ 7500438039317260815L ^ 7500438039317260815L);
                            }

                            var3 -= 4;
                        }
                        continue;
                    }

                    if (var3 == -808455785) {
                        int var75 = (Integer.rotateLeft(-1942849772 ^ var1, 4) - -25556313) * -1942849771;
                        this.id_5396();
                        return;
                    }

                    if (var3 == -1287352153) {
                        int var74 = Integer.rotateRight(455721903 ^ var1, 6) - 1315721580;
                        id_9216(this);
                        return;
                    }
                    break;
                case 8:
                    if (var3 == -1703532568) {
                        int var72 = Integer.rotateLeft(-1737446232 ^ var1, 6) + 2046986131;
                        var72 = (int)(8648509440342980166L ^ var1 ^ -6451542594799575590L);
                        var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) ^ 395529362 ^ 395529362;
                        continue;
                    }

                    if (var3 == -647477832) {
                        int var70 = Integer.rotateRight(-920967062 ^ var1, 12) + 1588036625;
                        if (this.id_5926 == Cls_809.id_11193) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -808455785 ^ 783150772)));
                            var70 = (Integer.rotateRight(739943282 ^ var1, 8) + 1536649737) * 739943283;
                            var3 -= 4;
                        } else {
                            try {
                                var3 += 2;
                                var2 = Integer.reverse(var1 ^ 291772359 ^ 783150772) ^ -2074656908 ^ -2074656908;
                            } catch (NoSuchElementException var12) {
                                var2 = Integer.reverse(var1 ^ 291772359 ^ 783150772) ^ 1771498990 ^ 1771498990;
                            }

                            var3 -= 5;
                        }
                        continue;
                    }

                    int var68 = (Integer.rotateLeft(344777049 ^ var1, 5) + -2123568894) * 344777049;
                    var68 = (int)(-3008880209453323441L ^ var1 ^ 7185637353929048493L);
                    break;
                case 10:
                    if (var3 == -967982438) {
                        int var67 = (Integer.rotateRight(1167885399 ^ var1, 11) - 1917953476) * 1167885399;

                        try {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -647477832 ^ 783150772)));
                        } catch (NoSuchElementException var9) {
                            var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -647477832 ^ 783150772)));
                        }

                        var3 -= 5;
                        continue;
                    }

                    if (var3 == -1786994198) {
                        int var65 = Integer.rotateLeft(141159977 ^ var1, 4) + 154236466;
                        var65 = (int)(-3829396602836686001L ^ var1 ^ 9032113201150965863L);
                        var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) ^ -1315956257 ^ -1315956257;
                        var3--;
                        continue;
                    }
                    break;
                case 13:
                    if (var3 == 1975336605) {
                        int var63 = Integer.rotateLeft(-556424443 ^ var1, 14) - 3955926;
                        var63 = (int)(2046619090500774735L ^ var1 ^ -1801295702488672993L);
                        if (this.id_1069 < (-1396345570 ^ -1396345542)) {
                            try {
                                var3++;
                                var2 = Integer.reverse(var1 ^ -332647659 ^ 783150772);
                            } catch (NoSuchElementException var13) {
                                var2 = (int)(Integer.reverse(var1 ^ -332647659 ^ 783150772) ^ -481409309769754355L ^ -481409309769754355L);
                            }
                        } else {
                            var2 = Integer.reverse(var1 ^ -1287352153 ^ 783150772) ^ -1963782135 ^ -1963782135;
                            var3 -= 5;
                        }
                        continue;
                    }
                    break;
                case 14:
                    if (var3 == -1010029506) {
                        int var61 = Integer.rotateLeft(-665951928 ^ var1, 14) + 903571187;
                        id_3873.id_5955(this.id_1069, this.id_6446);
                        var2 = Integer.reverse(var1 ^ -1287352153 ^ 783150772);
                        var61 = Integer.rotateRight(-364303349 ^ var1, 16) + 1664742544;
                        continue;
                    }

                    if (var3 == 310731790) {
                        int var59 = Integer.rotateLeft(150536776 ^ var1, 4) + 444917235;
                        if (this.id_1069 >= (-656482757 ^ -656482766)) {
                            var2 = Integer.reverse(var1 ^ 1975336605 ^ 783150772) ^ 571503098 ^ 571503098;
                            var59 = (Integer.rotateRight(-90602637 ^ var1, 18) + 1559530024) * -90602637;
                            var3 += 3;
                        } else {
                            var2 = Integer.reverse(var1 ^ -1287352153 ^ 783150772) ^ -83075425 ^ -83075425;
                            var3 -= 5;
                        }
                        continue;
                    }

                    if (var3 == 841105566) {
                        int var56 = Integer.rotateLeft(-155671507 ^ var1, 17) - -457604946;
                        var56 = (int)(3749820704243379023L ^ var1 ^ -1634662516275952187L);
                        var2 = Integer.reverse(var1 ^ -335434376 ^ 783150772) + 766984531 - 766984531;
                        var56 = (Integer.rotateRight(125373107 ^ var1, 3) + -335156504) * 125373107;
                        var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772) + 136073083 - 136073083;
                        var3--;
                        continue;
                    }
                    break;
                case 15:
                    if (var3 == -2116311473) {
                        int var10000 = Integer.rotateRight(-400835058 ^ var1, 16) - 532259565;
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 495964885 ^ 783150772)));
                        var10000 = (Integer.rotateRight(-1015374022 ^ var1, 11) + -1338579135) * -1015374021;

                        try {
                            var2 = (int)(Integer.reverse(var1 ^ -647477832 ^ 783150772) ^ -2637049906611069926L ^ -2637049906611069926L);
                        } catch (NoSuchElementException var4) {
                            var2 = (int)(Integer.reverse(var1 ^ -647477832 ^ 783150772) ^ 7454108371942786013L ^ 7454108371942786013L);
                        }

                        var3 -= 3;
                        continue;
                    }
            }

            int var122 = Integer.rotateLeft(-525316979 ^ var1, 15) - 968287310;
            var122 = (int)(2450770393453357903L ^ var1 ^ 4039873014210882004L);
            var2 = Integer.reverse(var1 ^ -647477832 ^ 783150772);
        }
    }

    private static void id_7496(int var0) {
        int var1 = 1018771997;
        var1 = Integer.rotateLeft(var1 * 1418980957, 25) ^ -847809703;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -877210051;
        if ((var2 ^ var1) != -877210051) {
            int var10000 = (-149951456 ^ var1) + 1323425375;
        }

        id_0432.id_3491(var0);
    }

    private static void id_9216(ClickPearlModule var0) {
        int var1 = 742472527;
        var1 = Integer.rotateLeft(var1 * 715697701, 9) ^ 1149111061;
        int var2 = var1 ^ 882296629;
        if ((var2 ^ var1) != 882296629) {
            int var10000 = (416808058 ^ var1) + -325017640;
        }

        var0.id_5396();
    }

    private static void id_7766(int var0) {
        int var1 = id_6794.id_1046(52563516);
        var1 = Integer.rotateRight(var0 ^ var1, 27);
        int var2 = var1 ^ -84454900;
        if ((var2 ^ var1) != -84454900) {
            int var10000 = (Integer.rotateLeft(-103457744 ^ var1, 18) + 1161021707) * -103457743;
        }

        id_0432.id_3490(var0);
    }

    private static void id_11203(ClickPearlModule var0) {
        int var1 = -1744791178;
        var1 = Integer.rotateLeft(var1 * 1336365665, 18) ^ 1293210018;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -717639435;
        if ((var2 ^ var1) != -717639435) {
            int var10000 = (1295591811 ^ var1) - -698033320;
        }

        var0.id_5396();
    }

    private static int id_6781() {
        int var0 = 912550628;
        var0 = Integer.rotateLeft(var0 * 1898879273, 23) ^ -1886161112;
        int var1 = var0 ^ 624027425;
        if ((var1 ^ var0) != 624027425) {
            int var10000 = (324373957 ^ var0) + -1208047754;
        }

        return Cls_834.id_0661();
    }

    private static class_1799 id_0615(class_1661 var0, int var1) {
        int var2 = 744932596;
        var2 = Integer.rotateLeft(var2 * -1050092781, 4) ^ -406185485;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight(var1 ^ var2, 24);
        int var3 = var2 ^ -1607298677;
        if ((var3 ^ var2) != -1607298677) {
            int var10000 = (-1940630145 ^ var2) - -10671363;
        }

        return var0.method_5438(var1);
    }

    private static String[] id_11198(String var0) {
        int var1 = id_6794.id_1046(463500577);
        int var2 = var1 ^ 625854587;
        if ((var2 ^ var1) != 625854587) {
            int var10000 = (Integer.rotateRight(1055767898 ^ var1, 10) + -1557689055) * 1055767899;
        }

        return var0.split("\u0004\u0010", -1);
    }

    private static Moondlc id_6367() {
        int var0 = id_6794.id_1046(-774302861);
        int var1 = var0 ^ 167010515;
        if ((var1 ^ var0) != 167010515) {
            int var10000 = Integer.rotateLeft(-668109920 ^ var0, 14) + 836673435;
        }

        return Moondlc.getInstance();
    }

    private static boolean id_3654(class_1799 var0, class_1792 var1) {
        int var2 = -245549702;
        var2 = Integer.rotateLeft(var2 * -361711367, 22) ^ -990129215;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 22);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2041605720;
        if ((var3 ^ var2) != 2041605720) {
            int var10000 = (-1997710558 ^ var2) + 1481010062;
        }

        return var0.method_31574(var1);
    }

    private static String id_11210(String var0, int var1, int var2, int var3) {
        int var6 = 804206976;
        var6 = Integer.rotateLeft(var6 * 2026027893, 26) ^ -209145804;
        var6 = var3 ^ var6;
        int var7 = var6 ^ -1747112477;
        if ((var7 ^ var6) != -1747112477) {
            int var10000 = (-1204677533 ^ var6) + 2116912329;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 586091558) + var2 ^ var5 * -664031525) ^ id_4360) + id_9935);
        }

        return new String(var4);
    }

    private static class_1661 id_8913(class_746 var0) {
        int var1 = id_6794.id_1046(-380047526);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ 1621406585;
        if ((var2 ^ var1) != 1621406585) {
            int var10000 = Integer.rotateRight(-1979950045 ^ var1, 4) + -1175664776;
        }

        return var0.method_31548();
    }

    private static void id_11197() {
        int var0 = 2098359380;
        var0 = Integer.rotateLeft(var0 * -968310039, 7) ^ -2065041458;
        int var1 = var0 ^ -457763327;
        if ((var1 ^ var0) != -457763327) {
            int var10000 = (-1717208491 ^ var0) - 27687649;
        }

        Cls_834.id_0022();
    }

    private static void id_11206(ClickPearlModule var0) {
        int var1 = 1575649107;
        var1 = Integer.rotateLeft(var1 * -2115337095, 21) ^ 1298211221;
        int var2 = var1 ^ 1904496157;
        if ((var2 ^ var1) != 1904496157) {
            int var10000 = (745419086 ^ var1) - -1995427544;
        }

        var0.id_11196();
    }

    private static int Cls_345(int var0, int var1) {
        int var2 = 875680457;
        var2 = Integer.rotateLeft(var2 * -25307603, 3) ^ -2036088554;
        var2 = Integer.rotateRight(var0 ^ var2, 14);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 977507529;
        if ((var3 ^ var2) != 977507529) {
            int var10000 = (242370048 ^ var2) - 1807287632;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static class_1799 id_0958(class_1661 var0, int var1) {
        int var2 = id_6794.id_1046(-527287921);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 27);
        var2 = Integer.rotateLeft(var1 ^ var2, 29);
        int var3 = var2 ^ 692958900;
        if ((var3 ^ var2) != 692958900) {
            int var10000 = (Integer.rotateRight(-908095685 ^ var2, 12) + 1987049312) * -908095685;
        }

        return var0.method_5438(var1);
    }

    private void id_5396() {
        int var1 = -281054066;
        var1 = Integer.rotateLeft(var1 * 14061189, 26) ^ -1945696990;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1965230094;
        if ((var2 ^ var1) != -1965230094) {
            int var10000 = (1709409148 ^ var1) - 501866511;
        }

        this.id_5926 = Cls_809.id_11193;
        this.id_6121 = false;
        this.id_5856 = -1;
        this.id_6446 = -1;
        this.id_1069 = -1;
    }

    private static int id_11202(ClickPearlModule var0) {
        int var1 = 433056308;
        var1 = Integer.rotateLeft(var1 * 663575851, 18) ^ 875327453;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -923315732;
        if ((var2 ^ var1) != -923315732) {
            int var10000 = (-784811048 ^ var1) + 1941964958;
        }

        return var0.id_11209();
    }

    private static void id_11204(int var0) {
        int var1 = id_6794.id_1046(1964356261);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 117618029;
        if ((var2 ^ var1) != 117618029) {
            int var10000 = Integer.rotateLeft(1914111944 ^ var1, 17) + -718827405;
        }

        id_0432.id_3490(var0);
    }

    private static float id_11207(Cls_772 var0) {
        int var1 = -1476933339;
        var1 = Integer.rotateLeft(var1 * -346885843, 7) ^ 730262257;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1366170641;
        if ((var2 ^ var1) != 1366170641) {
            int var10000 = (-157690572 ^ var1) + 1036921335;
        }

        return var0.id_0036();
    }

    private static class_1661 id_11208(class_746 var0) {
        int var1 = -1753223329;
        var1 = Integer.rotateLeft(var1 * -2017218063, 8) ^ 2085317909;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -553678042;
        if ((var2 ^ var1) != -553678042) {
            int var10000 = (1233151097 ^ var1) - 73465435;
        }

        return var0.method_31548();
    }

    private static CallSite coxr0z1col4kl(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ n9ena4w ^ var1.hashCode() ^ var5 + yl7upk5 + var8 * 42205093) + n9ena4w) ^ yl7upk5);
            }

            String[] var9 = f5r880rwo1k(new String(var7));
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

    private static String[] f5r880rwo1k(String var0) {
        return var0.split("\u0001\u001a", -1);
    }

    private static class_1661 id_8448(class_746 var0) {
        int var1 = -1903586058;
        var1 = Integer.rotateLeft(var1 * -786117929, 21) ^ 649871415;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ -1948879554;
        if ((var2 ^ var1) != -1948879554) {
            int var10000 = (90169800 ^ var1) - 57666070;
        }

        return var0.method_31548();
    }
}
