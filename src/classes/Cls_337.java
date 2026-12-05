package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;

public final class Cls_337 extends Cls_375 {
    private final Cls_019 id_6049;
    private final Cls_658 id_0776;
    private static final int k5uronb = 1230279368;
    private static final int mp1b84yn = -1705542494;

    public Cls_337(Cls_019 var1, Cls_658 var2) {
        super(var2.getName(), var2.id_0525());
        this.id_6049 = var1;
        this.id_0776 = var2;
    }



    private static CallSite cey2exchf0bac(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ k5uronb ^ var1.hashCode()) + var5 + mp1b84yn + var8 ^ k5uronb, 7) + mp1b84yn);
            }

            String[] var9 = preeop7o9j4(new String(var7));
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

    private static String[] preeop7o9j4(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public void id_5896(boolean var1) {
        int var4 = 0;
        int var2 = -576322394;
        var2 = Integer.rotateLeft(var2 * 1293100231, 7) ^ -312661763;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) + -817369450 - -817369450;

        while (true) {
            switch (Integer.reverse(var3) ^ var2 ^ -398464945) {
                case -1837572305:
                    int var59 = Integer.rotateRight(-1259072825 ^ var2, 9) - -303307436;

                    try {
                        var4 -= 5;
                        if ((-3034144129262501303L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945);
                    } catch (IllegalStateException var11) {
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -593434107 ^ -398464945)));
                    }

                    var4 -= 3;
                    break;
                case -1727255799:
                    int var58 = Integer.rotateLeft(-519582204 ^ var2, 15) - 1146065335;
                    throw null;
                case -1533163397:
                    int var56 = Integer.rotateLeft(1493268645 ^ var2, 14) - -880067786;
                    var56 = (int)(-7227197028007875761L ^ var2 ^ 5782766070003178166L);

                    try {
                        if ((-1034972759544441589L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945);
                    } catch (IllegalArgumentException var10) {
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -593434107 ^ -398464945)));
                    }
                    break;
                case -1399910547:
                    int var55 = (Integer.rotateLeft(-1579608100 ^ var2, 7) - -1649966369) * -1579608099;

                    try {
                        if ((6231933933967672823L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) + -1396125661 - -1396125661;
                    } catch (NoSuchElementException var7) {
                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) + 948617243 - 948617243;
                    }
                    break;
                case -593434107:
                    int var54 = (Integer.rotateLeft(-1052445604 ^ var2, 11) - 1807169119) * -1052445603;
                    if (Cls_834.id_0025()) {
                        var3 = Integer.reverse(var2 ^ -1727255799 ^ -398464945);
                        var4 += 3;
                    } else {
                        try {
                            if ((-4376546094298640495L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (int)(Integer.reverse(var2 ^ 1710756742 ^ -398464945) ^ 999900529550022478L ^ 999900529550022478L);
                        } catch (NoSuchElementException var13) {
                            var3 = Integer.reverse(var2 ^ 1710756742 ^ -398464945) ^ -1202259233 ^ -1202259233;
                        }

                        var4 -= 5;
                    }
                    break;
                case -530345392:
                    int var52 = Integer.rotateRight(-944295102 ^ var2, 11) + 864867385;
                    var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945);
                    var52 = Integer.rotateRight(-1570579253 ^ var2, 7) + -1370072112;
                    var4 -= 4;
                    break;
                case -470754733:
                    int var51 = Integer.rotateLeft(254066752 ^ var2, 4) + -640620805;
                    super.id_5896(var1);
                    return;
                case 465896562:
                    int var49 = Integer.rotateRight(-1662878838 ^ var2, 6) + 63608049;
                    var3 = Integer.reverse(var2 ^ 1981248550 ^ -398464945) + -533320420 - -533320420;
                    var49 = Integer.rotateRight(-1050559262 ^ var2, 11) + 1865645721;

                    try {
                        var4 += 3;
                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ 734716738 ^ 734716738;
                    } catch (ArithmeticException var5) {
                        var3 = (int)(Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ -2215943980345035210L ^ -2215943980345035210L);
                    }

                    var4 += 3;
                    break;
                case 543875702:
                    int var45 = (Integer.rotateLeft(1671205557 ^ var2, 15) - 341009190) * 1671205557;
                    var45 = (int)(-6832457029192979633L ^ var2 ^ -8907975914479358067L);
                    var3 = Integer.reverse(var2 ^ -358037013 ^ -398464945);
                    var45 = (Integer.rotateLeft(-387474799 ^ var2, 16) + 946427594) * -387474799;
                    var45 = (int)(3050402236620663631L ^ var2 ^ -7770817008568239749L);

                    try {
                        var4 -= 4;
                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) + -1303581957 - -1303581957;
                    } catch (NoSuchElementException var6) {
                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ 182847037 ^ 182847037;
                    }

                    var4 += 3;
                    break;
                case 640461380:
                    int var42 = (Integer.rotateLeft(2068007833 ^ var2, 18) + -243022142) * 2068007833;
                    var42 = (int)(-5048001214099952817L ^ var2 ^ 3907016825203383858L);
                    var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 246089808 ^ -398464945)));
                    var42 = Integer.rotateLeft(533908256 ^ var2, 6) + -555468773;

                    try {
                        var4 += 2;
                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) + 1654279155 - 1654279155;
                    } catch (IllegalStateException var9) {
                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945);
                    }

                    var4 -= 2;
                    break;
                case 997436973:
                    int var41 = Integer.rotateRight(-76160081 ^ var2, 18) - 2007249260;

                    try {
                        if ((1953367036397621117L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (int)(Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ -8549561501848982133L ^ -8549561501848982133L);
                    } catch (UnsupportedOperationException var8) {
                        var3 = (int)(Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ -3372931068682530081L ^ -3372931068682530081L);
                    }

                    var4 += 3;
                    break;
                case 1063404631:
                    int var38 = Integer.rotateLeft(-461238451 ^ var2, 15) - -1340245618;
                    var38 = (int)(2751876875400047439L ^ var2 ^ -4643067067359436368L);
                    var3 = Integer.reverse(var2 ^ 475406821 ^ -398464945);
                    var38 = (Integer.rotateRight(1405978007 ^ var2, 13) - 708889732) * 1405978007;
                    var3 = (int)(Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ 5751440654916184011L ^ 5751440654916184011L);
                    var4 += 3;
                    break;
                case 1363514994:
                    int var36 = Integer.rotateRight(-1681645778 ^ var2, 6) - -518167091;
                    var36 = (int)(2644375866390214561L ^ var2 ^ -7575374358979943244L);
                    var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ 374595879 ^ 374595879;
                    var4 += 4;
                    break;
                case 1425267580:
                    int var34 = Integer.rotateLeft(85476553 ^ var2, 3) + -1571949678;
                    var34 = (int)(-4059173779759895729L ^ var2 ^ 2925232106436567684L);

                    try {
                        if ((-5416065266191662897L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -593434107 ^ -398464945)));
                    } catch (IllegalArgumentException var12) {
                        var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ -1481834657 ^ -1481834657;
                    }
                    break;
                case 1710756742:
                    int var29 = Integer.rotateRight(-470163697 ^ var2, 15) - -1616928244;
                    if (var1 == this.id_0776.id_0525()) {
                        var3 = Integer.reverse(var2 ^ -1018491639 ^ -398464945) ^ 172688375 ^ 172688375;
                        var29 = (Integer.rotateLeft(-787541379 ^ var2, 13) - 1429265502) * -787541379;
                        var29 = (int)(1422500041051138895L ^ var2 ^ -8795385923795055958L);
                        var3 = (int)(Integer.reverse(var2 ^ -470754733 ^ -398464945) ^ 6643176770556610134L ^ 6643176770556610134L);
                        var4 += 3;
                    } else {
                        var3 = Integer.reverse(var2 ^ 2077367333 ^ -398464945);
                        var29 = Integer.rotateLeft(-970997971 ^ var2, 11) - 37078446;
                        var29 = (int)(336944308208069455L ^ var2 ^ -2355238456655240053L);
                    }
                    break;
                case 2050254382:
                    int var26 = Integer.rotateRight(550246767 ^ var2, 7) - -48974932;
                    var3 = Integer.reverse(var2 ^ 688833360 ^ -398464945) + 896864005 - 896864005;
                    var26 = (Integer.rotateRight(450530751 ^ var2, 6) - 1154795868) * 450530751;
                    var3 = Integer.reverse(var2 ^ -197615675 ^ -398464945);
                    var26 = (Integer.rotateRight(-880237610 ^ var2, 12) - -1444317659) * -880237609;
                    var3 = (int)(Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ -8167564128436543550L ^ -8167564128436543550L);
                    var4++;
                    break;
                case 2077367333:
                    int var24 = Integer.rotateLeft(-803929883 ^ var2, 13) - 921221878;
                    var24 = (int)(1344235257197816655L ^ var2 ^ -6863341683653113698L);
                    this.id_0776.id_6050();

                    try {
                        var3 = Integer.reverse(var2 ^ -470754733 ^ -398464945) ^ -155763401 ^ -155763401;
                    } catch (IllegalArgumentException var14) {
                        var3 = Integer.reverse(var2 ^ -470754733 ^ -398464945) + 1615775777 - 1615775777;
                    }

                    var4 -= 4;
                    break;
                default:
                    int var10000 = Integer.rotateRight(1698891598 ^ var2, 15) - 1199276461;
                    var3 = Integer.reverse(var2 ^ -593434107 ^ -398464945) ^ 1406437436 ^ 1406437436;
            }
        }
    }

    public void id_6051() {
        int var1 = Cls_576.id_6052(1059813521);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1368977200;
        if ((var2 ^ var1) != 1368977200) {
            int var10000 = Integer.rotateLeft(1857263521 ^ var1, 16) + 1813838778;
            var10000 = (int)(-6052493081363289265L ^ var1 ^ -8194155373541132845L);
        }

        super.id_5896(this.id_0776.id_0525());
    }

    @Override
    public boolean Cls_128() {
        int var1 = 1316530953;
        var1 = Integer.rotateLeft(var1 * -288084073, 24) ^ -1790932173;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1969804057;
        if ((var2 ^ var1) != -1969804057) {
            int var10000 = (-990935058 ^ var1) + 1201682054;
        }

        return this.id_0776.id_0525();
    }

    @Override
    public void id_6053() {
        int var1 = Cls_576.id_6052(-1899717405);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -1770029724;
        if ((var2 ^ var1) != -1770029724) {
            int var10000 = Integer.rotateRight(414966151 ^ var1, 6) - 52293268;
        }

        this.id_0776.id_6050();
        this.id_6051();
    }
}
