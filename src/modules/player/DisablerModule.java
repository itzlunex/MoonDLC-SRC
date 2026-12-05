package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import net.minecraft.class_1304;
import net.minecraft.class_1656;
import net.minecraft.class_1802;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_2879;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_6373;
import net.minecraft.class_6374;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2829;
import net.minecraft.class_2828.class_2830;
import net.minecraft.class_2828.class_2831;
import net.minecraft.class_2848.class_2849;

@ModuleInfo(name = "Disabler", category = ModuleCategory.id_2774, desc = "Packet and movement spoofs for specific anticheats")
public class DisablerModule extends ModuleBase {
    private final Cls_214 Cls_695 = new Cls_214(this, "FunSky").id_0305(false);
    private final Cls_214 Cls_050 = new Cls_214(this, "CancelHandSwing").id_0305(false);
    private final Cls_214 id_8713 = new Cls_214(this, "CancelPlaye".concat("rAction")).id_0305(false);
    private final Cls_214 id_8714 = new Cls_214(this, "NoSprint").id_0305(false);
    private final Cls_214 id_8715 = new Cls_214(this, "PingSpoof").id_0305(false);
    private final Cls_366 id_8716 = new Cls_366(this, "Delay", this::id_7253)
        .id_0154(Float.intBitsToFloat(884658157 - -235745299))
        .id_0155(Float.intBitsToFloat(1034374729 + 131248567))
        .id_0156(Float.intBitsToFloat(-1511142419 + -1671810029))
        .id_0157(Float.intBitsToFloat(1544289772 - 395443692));
    private final Cls_214 id_8717 = new Cls_214(this, "RoyalPixels").id_0305(false);
    private final Cls_214 id_4089 = new Cls_214(this, "NoRotat".concat("ionDisabler")).id_0305(false);
    private final Cls_575 id_0736 = new Cls_575(this, "RotMode", this::id_7026);
    private final Cls_743 id_8718 = new Cls_743(this.id_0736, "Zero");
    private final Cls_743 id_8719 = new Cls_743(this.id_0736, "OffsetYaw");
    private final Cls_366 id_0090 = new Cls_366(this, "OffsetAmount", this::id_8720)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-718060038 ^ -726323718, 7)))
        .id_0155(Float.intBitsToFloat(-563403623 ^ -1654709095))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(762663417 - -323661319));
    private final Cls_214 id_8721 = new Cls_214(this, "MatrixElyt".concat("raSpoofs")).id_0305(false);
    private final Cls_214 id_8722 = new Cls_214(this, "HAC").id_0305(false);
    private final Cls_214 id_8723 = new Cls_214(this, "AAC5").id_0305(false);
    private final List<id_0672> id_3833 = new ArrayList<>();
    private long id_0786;
    private long id_8709;
    private long id_3165;
    private boolean id_6374;
    private boolean id_8724;
    private final Cls_255<Cls_261> id_1116 = this::id_8725;
    private final Cls_255<Cls_729> id_8726 = this::Cls_070;
    private final Cls_255<Cls_024> id_8727 = this::id_8728;
    private static final int id_8729 = 1193948338;
    private static final int id_8730 = 430810823;
    private static final int id_8731 = 642830624;
    private static final int id_5560 = -1735465832;
    private static final int osrvv7l4 = -1408846576;
    private static final int ugiq848hecot = -2008772141;



    @Override
    public void nt() {
        try {
            int var1 = 1943343451;
            var1 = Integer.rotateLeft(var1 * 1624134249, 14) ^ -114813939;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 14);
            int var2 = var1 ^ -2134507703;
            if ((var2 ^ var1) != -2134507703) {
                int var10000 = (-216994286 ^ var1) + -179679844;
            }

            if ((330 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!id_8596()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_3833.clear();
        this.id_0786 = 0L;
        this.id_8709 = 0L;
        this.id_3165 = 0L;
        if (mc.field_1724 != null) {
            this.id_6374 = id_8732(mc.field_1724).field_7478;
            this.id_8724 = mc.field_1724.method_31549().field_7479;
        }
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = -200999222;
        var1 = Integer.rotateLeft(var1 * -1241788213, 25) ^ -2062855030;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 21);
        int var2 = 252566768 + var1;

        while (true) {
            var3 = var2 - var1;
            switch (var3 & 7) {
                case 0:
                    if (var3 == 252566768) {
                        int var80 = (Integer.rotateRight(-633608170 ^ var1, 14) - 1906227685) * -633608169;
                        if (Cls_834.id_0025()) {
                            try {
                                var3++;
                                var2 = 2022307681 + var1 + -911558313 - -911558313;
                            } catch (IllegalStateException var9) {
                                var2 = 2022307681 + var1 + 1538341427 - 1538341427;
                            }

                            var3 -= 2;
                        } else {
                            try {
                                var3--;
                                var2 = 1531017827 + var1 ^ -1373025772 ^ -1373025772;
                            } catch (NoSuchElementException var8) {
                                var2 = 1531017827 + var1 ^ 298970212 ^ 298970212;
                            }
                        }
                        continue;
                    }
                    break;
                case 1:
                    if (var3 == 2022307681) {
                        int var76 = Integer.rotateLeft(1453592713 ^ var1, 13) + -2110021678;
                        var76 = (int)(-7775818025636926641L ^ var1 ^ -9216472488954264068L);
                        throw null;
                    }

                    if (var3 == 963737617) {
                        int var71 = (Integer.rotateRight(1113214362 ^ var1, 11) + 223151329) * 1113214363;
                        var2 = -1930333314 + var1 ^ -993958348 ^ -993958348;
                        var71 = Integer.rotateLeft(1826269057 ^ var1, 16) + 853010394;
                        var71 = (int)(-5879438609805415601L ^ var1 ^ -1294640744409534207L);
                        var71 = (int)(4395033946717478006L ^ var1 ^ 7304187075963376685L);
                        var2 = (int)(-1483801467 + var1 ^ 4403351798477814870L ^ 4403351798477814870L);
                        var71 = (int)(-5294647512150238593L ^ var1 ^ -5100491015922859814L);
                        var2 = 252566768 + var1 + 1350873996 - 1350873996;
                        var3 -= 2;
                        continue;
                    }

                    int var68 = (Integer.rotateLeft(1630400596 ^ var1, 15) - -923944601) * 1630400597;
                    if (var3 == -812696551) {
                        var68 = Integer.rotateRight(173015203 ^ var1, 4) + 1141748472;
                        var2 = 340110702 + var1 + 2143006064 - 2143006064;
                        var68 = (Integer.rotateLeft(-1784315944 ^ var1, 5) + 594025059) * -1784315943;

                        try {
                            var3 += 5;
                            if ((-5295891114142304903L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (int)(252566768 + var1 ^ 1263648836373672759L ^ 1263648836373672759L);
                        } catch (NoSuchElementException var6) {
                            var2 = Integer.reverse(Integer.reverse(252566768 + var1));
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var3 == 424914338) {
                        int var66 = (Integer.rotateLeft(892957392 ^ var1, 9) + 1985119851) * 892957393;
                        var2 = (int)(364849626 + var1 ^ 1425322726488217741L ^ 1425322726488217741L);
                        var66 = (Integer.rotateRight(-2067042625 ^ var1, 3) - 419432540) * -2067042625;

                        try {
                            if ((6048531771883680729L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = (int)(252566768 + var1 ^ 518086990778369977L ^ 518086990778369977L);
                        } catch (NoSuchElementException var4) {
                            var2 = 252566768 + var1 + 563524727 - 563524727;
                        }

                        var3--;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == -1361493181) {
                        int var64 = Integer.rotateLeft(-631652415 ^ var1, 14) + 1966856090;
                        var64 = (int)(1795548651134970703L ^ var1 ^ -2411533451997373433L);

                        try {
                            var3 -= 2;
                            if ((7359766228919981517L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = 252566768 + var1;
                        } catch (IllegalArgumentException var5) {
                            var2 = 252566768 + var1 + 1566719898 - 1566719898;
                        }

                        var3 -= 2;
                        continue;
                    }

                    if (var3 == 1531017827) {
                        int var61 = Integer.rotateLeft(-514659159 ^ var1, 15) + 1298679730;
                        var61 = (int)(2585139390201523023L ^ var1 ^ 8671825230961437201L);
                        id_8733(this);
                        if (mc.field_1724 == null) {
                            var2 = -942012052 + var1 ^ -1035297375 ^ -1035297375;
                        } else {
                            var2 = 846844694 + var1;
                            var61 = (Integer.rotateRight(-1488097870 ^ var1, 7) + 1186850761) * -1488097869;
                            var3 += 3;
                        }
                        continue;
                    }

                    int var59 = (Integer.rotateLeft(371192592 ^ var1, 5) + -1304687061) * 371192593;
                    if (var3 == -1871791853) {
                        var59 = (Integer.rotateRight(-1928888033 ^ var1, 4) - 407257596) * -1928888033;
                        var2 = 252566768 + var1;
                        var3 -= 2;
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == -942012052) {
                        int var58 = (Integer.rotateLeft(-839284944 ^ var1, 12) + -174785013) * -839284943;
                        return;
                    }

                    if (var3 == -234350948) {
                        int var55 = Integer.rotateRight(775315591 ^ var1, 8) - -1661775980;
                        var2 = -494568832 + var1 ^ -1999965463 ^ -1999965463;
                        var55 = Integer.rotateLeft(467421256 ^ var1, 6) + 1678401523;
                        var2 = 252566768 + var1 + 920822574 - 920822574;
                        var55 = (Integer.rotateRight(1556632094 ^ var1, 14) - 1084199133) * 1556632095;
                        var3 -= 2;
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == 992411925) {
                        int var52 = Integer.rotateRight(-78998910 ^ var1, 18) + 1919245561;
                        var52 = (int)(8191006466019839872L ^ var1 ^ 7243930768402501257L);
                        var2 = -255265354 + var1;
                        var52 = (int)(920881722705076384L ^ var1 ^ -4654259885064080290L);
                        var2 = Integer.reverse(Integer.reverse(252566768 + var1));
                        var3 += 5;
                        continue;
                    }

                    if (var3 == 614181197) {
                        int var49 = (Integer.rotateRight(-606744653 ^ var1, 14) + -1555970584) * -606744653;
                        var49 = (int)(7307497821267384115L ^ var1 ^ 1759429269722851075L);
                        var2 = Integer.reverse(Integer.reverse(98119261 + var1));
                        var49 = (int)(-828335170196381569L ^ var1 ^ -5878712343384800045L);
                        var2 = (int)(252566768 + var1 ^ -664461412028169869L ^ -664461412028169869L);
                        var3++;
                        continue;
                    }

                    if (var3 == 1769611541) {
                        int var47 = (Integer.rotateRight(1591131515 ^ var1, 14) + -2141286112) * 1591131515;
                        var2 = -1943569627 + var1 ^ -889574501 ^ -889574501;
                        var47 = (Integer.rotateLeft(522853916 ^ var1, 6) - -898153313) * 522853917;
                        var2 = 252566768 + var1 + 589119257 - 589119257;
                        var3 -= 5;
                        continue;
                    }

                    if (var3 == 634569869) {
                        int var46 = Integer.rotateRight(1601531274 ^ var1, 14) + -1818893583;

                        try {
                            var3 -= 5;
                            if ((8366846031094777297L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = 252566768 + var1 ^ -1373116266 ^ -1373116266;
                        } catch (NoSuchElementException var7) {
                            var2 = 252566768 + var1 ^ -949527580 ^ -949527580;
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == -1763237154) {
                        int var42 = (Integer.rotateLeft(-1498093607 ^ var1, 7) + 876982914) * -1498093607;
                        var42 = (int)(7207529497922693967L ^ var1 ^ 7978270888346346973L);
                        var2 = 1996621036 + var1 + -1767564785 - -1767564785;
                        var42 = (Integer.rotateRight(915831702 ^ var1, 9) - -1600743835) * 915831703;
                        var2 = 1550782454 + var1 ^ -1203232622 ^ -1203232622;
                        var42 = (Integer.rotateRight(-1144285634 ^ var1, 10) - -1039871811) * -1144285633;
                        var2 = 252566768 + var1;
                        continue;
                    }

                    if (var3 == -1903298642) {
                        int var40 = (Integer.rotateRight(186939995 ^ var1, 4) + 1573417024) * 186939995;
                        var40 = (int)(511534160701326863L ^ var1 ^ 6216949471297250275L);
                        var2 = 252566768 + var1;
                        continue;
                    }

                    int var10000 = Integer.rotateLeft(-740553459 ^ var1, 13) - -1409076274;
                    var10000 = (int)(1256120773304970063L ^ var1 ^ -4967326240530133236L);
                    if (var3 == 846844694) {
                        var10000 = Integer.rotateLeft(-2035668600 ^ var1, 3) + 1392027315;
                        id_8734(mc.field_1724).field_7478 = this.id_6374;
                        Cls_703(mc.field_1724).field_7479 = this.id_8724;
                        var10000 = (int)(-1893383543585900409L ^ var1 ^ 5626532261737817763L);
                        var2 = Integer.reverse(Integer.reverse(-942012052 + var1));
                        var3++;
                        continue;
                    }
                case 7:
            }

            int var78 = Integer.rotateLeft(1226900517 ^ var1, 12) - -547545162;
            var78 = (int)(-8389174660136899761L ^ var1 ^ -6250852134330778890L);
            var2 = (int)(252566768 + var1 ^ 4127783836985054373L ^ 4127783836985054373L);
        }
    }

    private static void id_8733(DisablerModule var0) {
        int var1 = id_0750.id_5590(-1479856624);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ -351096559;
        if ((var2 ^ var1) != -351096559) {
            int var10000 = Integer.rotateLeft(1289330433 ^ var1, 12) + 1387782234;
            var10000 = (int)(-8184393763379680433L ^ var1 ^ -6987190673405857529L);
        }

        var0.id_3289();
    }

    private boolean id_8720() {
        int var1 = 1351237260;
        var1 = Integer.rotateLeft(var1 * 85903767, 11) ^ 235406757;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 19462480;
        if ((var2 ^ var1) != 19462480) {
            int var10000 = (1369622492 ^ var1) + -713572270;
        }

        int var5 = this.id_4089.id_0179() && this.id_8719.id_0328() ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 12397;
        }

        return var5 != 0;
    }

    private boolean id_7026() {
        int var1 = 363625151;
        var1 = Integer.rotateLeft(var1 * 323328951, 17) ^ 699850899;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ 643516507;
        if ((var2 ^ var1) != 643516507) {
            int var10000 = (871838436 ^ var1) - 806949079;
        }

        return !this.id_4089.id_0179();
    }

    private class_2596 id_8735(class_2828 var1) {
        float var2 = this.id_8719.id_0328() ? var1.method_12271(mc.field_1724.method_36454()) + this.id_0090.id_0175() : 0.0F;
        float var3 = this.id_8719.id_0328() ? var1.method_12270(mc.field_1724.method_36455()) : 0.0F;
        return (class_2596)(var1.method_36171()
            ? new class_2830(
                var1.method_12269(mc.field_1724.method_23317()),
                var1.method_12268(mc.field_1724.method_23318()),
                var1.method_12274(mc.field_1724.method_23321()),
                var2,
                var3,
                var1.method_12273(),
                mc.field_1724.field_5976
            )
            : new class_2831(var2, var3, var1.method_12273(), mc.field_1724.field_5976));
    }

    private static class_1656 Cls_703(class_746 var0) {
        int var1 = 1897575684;
        var1 = Integer.rotateLeft(var1 * -1458619447, 14) ^ 356833751;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 420428018;
        if ((var2 ^ var1) != 420428018) {
            int var10000 = (1746243062 ^ var1) - -493815105;
        }

        return var0.method_31549();
    }

    private void id_8736() {
        try {
            int var5 = -1395978546;
            var5 = Integer.rotateLeft(var5 * -1996084247, 14) ^ 885163553;
            var5 = System.identityHashCode(this) ^ var5;
            int var6 = var5 ^ 140540532;
            if ((var6 ^ var5) != 140540532) {
                int var10000 = (-1532267334 ^ var5) - 1260478153;
            }

            if ((197 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!id_5623()) {
            Cls_834.id_0022();
            throw null;
        }

        if (!id_0467(this.id_8715)) {
            id_8737(this);
        } else {
            long var1 = id_7589();
            Iterator var3 = this.id_3833.iterator();

            while (var3.hasNext()) {
                id_0672 var4 = (id_0672)var3.next();
                if (var1 >= var4.id_8738) {
                    if (id_3747(mc) != null) {
                        id_8739(id_8740(mc), new class_6374(var4.id_8741));
                    }

                    var3.remove();
                }
            }
        }
    }

    private boolean id_7253() {
        try {
            int var1 = -256530680;
            var1 = Integer.rotateLeft(var1 * 1392806619, 17) ^ -988192510;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1989196644;
            if ((var2 ^ var1) != 1989196644) {
                int var10000 = (-2044388244 ^ var1) + 97088783;
            }

            if ((801 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_8715.id_0179();
    }

    private static CallSite Cls_743(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -592899017;
            var15 = Integer.rotateLeft(var15 * -1059857547, 18) ^ -1303377475;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 23);
            var15 = Integer.rotateRight(var4 ^ var15, 9);
            int var16 = var15 ^ 1650438657;
            if ((var16 ^ var15) != 1650438657) {
                int var10000 = (-1091131850 ^ var15) + 1686761425;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8731 ^ var1.hashCode() ^ var5 + id_5560 ^ var8 * 364257991 ^ id_8731, 9) ^ id_5560);
            }

            String[] var9 = id_8742(new String(var7));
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

    private static CallSite r9c2v6xu(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ osrvv7l4 ^ var1.hashCode()) + var5 + ugiq848hecot + var8 ^ osrvv7l4, 12) + ugiq848hecot
                );
            }

            String[] var9 = ju0jg2er(new String(var7));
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

    private void id_8728(Cls_024 var1) {
        try {
            int var6 = 1928212242;
            var6 = Integer.rotateLeft(var6 * -1846081271, 11) ^ 154666174;
            var6 = System.identityHashCode(this) ^ var6;
            int var7 = var6 ^ -1894050267;
            if ((var7 ^ var6) != -1894050267) {
                int var10000 = (-34260681 ^ var6) + -1685155506;
            }

            if ((311 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (this.Cls_695.id_0179() && mc.field_1724.method_24828()) {
                double var2 = Math.floor(mc.field_1724.method_23317()) + Double.longBitsToDouble(-9018626790994350844L ^ -4812264739030307580L);
                double var4 = Math.floor(mc.field_1724.method_23321()) + Double.longBitsToDouble(-547687293746916092L ^ -4069502202350643964L);
                mc.field_1724.method_5814(var2, mc.field_1724.method_23318(), var4);
            }

            if (this.id_8717.id_0179()) {
                mc.field_1724.method_31549().field_7478 = true;
            }

            if (this.id_8721.id_0179()
                && mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
                && !mc.field_1724.method_24828()
                && System.currentTimeMillis() - this.id_0786 >= (-4585034256735700968L ^ -4585034256735700766L)) {
                if (mc.method_1562() != null) {
                    mc.method_1562().method_52787(new class_2848(mc.field_1724, class_2849.field_12982));
                }

                this.id_0786 = System.currentTimeMillis();
            }

            if (this.id_8722.id_0179() && System.currentTimeMillis() - this.id_8709 >= (4112237545334954870L ^ 4112237545334954942L)) {
                if (mc.method_1562() != null) {
                    mc.method_1562()
                        .method_52787(
                            new class_2829(
                                mc.field_1724.method_23317(),
                                mc.field_1724.method_23318() - Double.longBitsToDouble(-124876519039757944L ^ -4472706725798967278L),
                                mc.field_1724.method_23321(),
                                false,
                                mc.field_1724.field_5976
                            )
                        );
                }

                this.id_8709 = System.currentTimeMillis();
            }

            if (this.id_8723.id_0179() && System.currentTimeMillis() - this.id_3165 >= (2920080126687172882L ^ 2920080126687172816L)) {
                if (mc.method_1562() != null) {
                    mc.method_1562()
                        .method_52787(
                            new class_2829(
                                mc.field_1724.method_23317(),
                                mc.field_1724.method_23318() + Double.longBitsToDouble(6007878081330694364L ^ 7853993085072004708L),
                                mc.field_1724.method_23321(),
                                false,
                                mc.field_1724.field_5976
                            )
                        );
                    mc.method_1562()
                        .method_52787(
                            new class_2829(
                                mc.field_1724.method_23317(), mc.field_1724.method_23318(), mc.field_1724.method_23321(), false, mc.field_1724.field_5976
                            )
                        );
                }

                this.id_3165 = System.currentTimeMillis();
            }

            this.id_8736();
        } else {
            this.id_3833.clear();
        }
    }

    private void id_8725(Cls_261 var1) {
        try {
            int var5 = 1987788817;
            var5 = Integer.rotateLeft(var5 * -1961455387, 3) ^ -1150123941;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
            int var6 = var5 ^ -1069132174;
            if ((var6 ^ var5) != -1069132174) {
                int var10000 = (-1237510557 ^ var5) + 750989256;
            }

            if ((777 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!var1.id_4319() && mc.field_1724 != null) {
            if (this.id_8715.id_0179() && var1.id_1704() instanceof class_6373 var3) {
                BacktrackModule var4 = BacktrackModule.id_4392();
                if (var4.id_0007() && (var4.id_4372() || var4.id_4332())) {
                    return;
                }

                this.id_3833.add(new id_0672(var3.method_36950(), System.currentTimeMillis() + (long)this.id_8716.id_0175()));
                var1.id_4322();
            }
        }
    }

    private void Cls_070(Cls_729 var1) {
        int var4 = 1589426978;
        var4 = Integer.rotateLeft(var4 * -544063213, 18) ^ -2021932337;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ 1871477585;
        if ((var5 ^ var4) != 1871477585) {
            int var10000 = (825278579 ^ var4) + -3010488;
        }

        if (mc.field_1724 != null) {
            class_2596 var2 = var1.id_2280();
            if (this.Cls_050.id_0179() && var2 instanceof class_2879) {
                var1.id_4322();
            } else if (this.id_8713.id_0179() && var2 instanceof class_2846) {
                var1.id_4322();
            } else if (this.id_8714.id_0179() && var2 instanceof class_2848 var3 && var3.method_12365() == class_2849.field_12981) {
                var1.id_4322();
            } else {
                if (this.id_4089.id_0179() && var2 instanceof class_2828 var6 && var6.method_36172()) {
                    var1.id_4322();
                    if (mc.method_1562() != null) {
                        mc.method_1562().method_52787(this.id_8735(var6));
                    }
                }
            }
        }
    }

    private static boolean id_0467(Cls_214 var0) {
        int var1 = 1047965463;
        var1 = Integer.rotateLeft(var1 * -1161973071, 8) ^ -440016939;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ 175257306;
        if ((var2 ^ var1) != 175257306) {
            int var10000 = (872716749 ^ var1) - -294753550;
        }

        return var0.id_0179();
    }

    private static long id_7589() {
        int var0 = id_0750.id_5590(-1628491753);
        int var1 = var0 ^ -122801628;
        if ((var1 ^ var0) != -122801628) {
            int var10000 = (Integer.rotateRight(1715536435 ^ var0, 15) + 1715266408) * 1715536435;
        }

        return System.currentTimeMillis();
    }

    private static class_634 id_3747(class_310 var0) {
        int var1 = -1611462558;
        var1 = Integer.rotateLeft(var1 * 1828094855, 9) ^ 1181794504;
        int var2 = var1 ^ 246627170;
        if ((var2 ^ var1) != 246627170) {
            int var10000 = (-1858063616 ^ var1) + -1383534537;
        }

        return var0.method_1562();
    }

    private static class_1656 id_8734(class_746 var0) {
        int var1 = -1944378348;
        var1 = Integer.rotateLeft(var1 * -891580077, 3) ^ 388154903;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ 225472827;
        if ((var2 ^ var1) != 225472827) {
            int var10000 = (-2123672273 ^ var1) + 451979492;
        }

        return var0.method_31549();
    }

    private static String[] ju0jg2er(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_3289() {
        try {
            int var3 = -1207326726;
            var3 = Integer.rotateLeft(var3 * 778479007, 6) ^ -1758351581;
            var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 14);
            int var4 = var3 ^ -306248322;
            if ((var4 ^ var3) != -306248322) {
                int var10000 = (1438032516 ^ var3) + 791007896;
            }

            if ((612 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        for (id_0672 var2 : this.id_3833) {
            if (mc.method_1562() != null) {
                id_3612(mc).method_52787(new class_6374(var2.id_8741));
            }
        }

        this.id_3833.clear();
    }

    private static class_634 id_3612(class_310 var0) {
        int var1 = -1573485497;
        var1 = Integer.rotateLeft(var1 * -1287870797, 20) ^ 934592922;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 256702666;
        if ((var2 ^ var1) != 256702666) {
            int var10000 = (-1384481651 ^ var1) + 1121612970;
        }

        return var0.method_1562();
    }

    private static String id_8743(String var0, int var1, int var2, int var3) {
        int var6 = -195506694;
        var6 = Integer.rotateLeft(var6 * 450073665, 16) ^ -386655199;
        var6 = Integer.rotateRight(var1 ^ var6, 25);
        var6 = Integer.rotateLeft(var2 ^ var6, 7);
        int var7 = var6 ^ -1553385080;
        if ((var7 ^ var6) != -1553385080) {
            int var10000 = (1462891634 ^ var6) + -2017629377;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1479123347) + id_8729 ^ Integer.reverse(var2 + var5 * -2037864099), 16) - id_8730);
        }

        return new String(var4);
    }

    private static class_634 id_8740(class_310 var0) {
        int var1 = -1016553820;
        var1 = Integer.rotateLeft(var1 * 1896786415, 18) ^ -529467280;
        int var2 = var1 ^ -2093784604;
        if ((var2 ^ var1) != -2093784604) {
            int var10000 = (1079770944 ^ var1) - 1057478656;
        }

        return var0.method_1562();
    }

    private static void id_8737(DisablerModule var0) {
        int var1 = 404441994;
        var1 = Integer.rotateLeft(var1 * -461280959, 17) ^ 1574327639;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 591986317;
        if ((var2 ^ var1) != 591986317) {
            int var10000 = (995341575 ^ var1) + 766975610;
        }

        var0.id_3289();
    }

    private static String[] id_8742(String var0) {
        int var5 = -1883001818;
        var5 = Integer.rotateLeft(var5 * 86004809, 8) ^ 1291867164;
        int var6 = var5 ^ 471554608;
        if ((var6 ^ var5) != 471554608) {
            int var10000 = (-1814497770 ^ var5) + 225242648;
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

    private static class_1656 id_8732(class_746 var0) {
        int var1 = -1947807095;
        var1 = Integer.rotateLeft(var1 * -2102529587, 12) ^ 1514337956;
        int var2 = var1 ^ 1333072098;
        if ((var2 ^ var1) != 1333072098) {
            int var10000 = (-996949397 ^ var1) - 87166364;
        }

        return var0.method_31549();
    }

    private static boolean id_5623() {
        int var0 = 1570923014;
        var0 = Integer.rotateLeft(var0 * 1195909913, 16) ^ 2054353712;
        int var1 = var0 ^ -1198632138;
        if ((var1 ^ var0) != -1198632138) {
            int var10000 = (-450088656 ^ var0) + -1502230510;
        }

        return Cls_834.id_0021();
    }

    private static boolean id_8596() {
        int var0 = id_0750.id_5590(1102901064);
        int var1 = var0 ^ -700707410;
        if ((var1 ^ var0) != -700707410) {
            int var10000 = Integer.rotateRight(-1753160986 ^ var0, 5) - 1559828757;
        }

        return Cls_834.id_0021();
    }

    private static void id_8739(class_634 var0, class_2596 var1) {
        int var2 = id_0750.id_5590(-1557832846);
        int var3 = var2 ^ 1724367904;
        if ((var3 ^ var2) != 1724367904) {
            int var10000 = (Integer.rotateRight(-975003822 ^ var2, 11) + -87102935) * -975003821;
        }

        var0.method_52787(var1);
    }
}
