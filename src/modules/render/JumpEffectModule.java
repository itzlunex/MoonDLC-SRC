package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import net.minecraft.class_2338;
import net.minecraft.class_3532;

@ModuleInfo(name = "Jump Effect", category = ModuleCategory.Cls_213, desc = "Wave highlight on blocks when you jump")
public class JumpEffectModule extends ModuleBase {
    private final Cls_366 id_11087 = new Cls_366(this, "Radius")
        .id_0154(2.0F)
        .id_0155(Float.intBitsToFloat(-1421704169 ^ -364739561))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1468031400 ^ -1468031908, 21)));
    private final Cls_366 id_4591 = new Cls_366(this, "Speed")
        .id_0154(Float.intBitsToFloat(-1576004771 ^ -511306915))
        .id_0155(Float.intBitsToFloat(Integer.reverse(813706603) ^ -1840381684))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1712947651) ^ -29988967))
        .id_0157(Float.intBitsToFloat(Integer.reverse(93734606) ^ 925526432));
    private final Cls_214 id_11698 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 Cls_237 = new Cls_208(this, "Color 1", this::id_6497)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-881374268 ^ -1983951932),
                Float.intBitsToFloat(Integer.reverse(64940085) ^ -278955072),
                Float.intBitsToFloat(Integer.reverse(-276407397) ^ -1700437513),
                Float.intBitsToFloat(-1162716491 ^ -103982411)
            )
        );
    private final Cls_208 id_11699 = new Cls_208(this, "Color 2", this::id_11700)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(-564146713 ^ 1046463880, 19)),
                Float.intBitsToFloat(Integer.reverse(304015669) ^ -295733176),
                Float.intBitsToFloat(Integer.reverse(-446236393) ^ -1411946841),
                Float.intBitsToFloat(Integer.rotateLeft(1138671237 ^ 1392606853, 2))
            )
        );
    private final List<id_3023> Cls_623 = new ArrayList<>();
    private boolean id_1706 = true;
    private final Cls_255<Cls_024> id_11076 = this::id_10586;
    private final Cls_255<Cls_657> id_11701 = this::id_11702;
    private static final int Cls_246 = 201255710;
    private static final int id_10171 = -510084701;
    private static final int id_5037 = -1435552148;
    private static final int id_10370 = -129924666;
    private static final int fjdn7kkf = 693330385;
    private static final int addt4c26ay4w = -1932443956;



    @Override
    public void nc() {
        try {
            int var1 = 1016204869;
            var1 = Integer.rotateLeft(var1 * 1862011285, 14) ^ -1426936369;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 25);
            int var2 = var1 ^ -164749691;
            if ((var2 ^ var1) != -164749691) {
                int var10000 = (-893644608 ^ var1) - 1989600982;
            }

            if ((952 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.Cls_623.clear();
        this.id_1706 = true;
    }

    private int id_1579(int var1) {
        try {
            int var9 = -811072701;
            var9 = Integer.rotateLeft(var9 * -1029786083, 23) ^ 1727721316;
            int var10 = var9 ^ 1644542274;
            if ((var10 ^ var9) != 1644542274) {
                int var10000 = (-1381123583 ^ var9) + 421515078;
            }

            if ((197 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var11) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else if (id_11703(this.id_11698)) {
            Cls_349 var12 = Cls_312.AutoToolModule();
            return id_8623(var12);
        } else {
            float var2 = (float)(
                (
                        Math.sin(
                                var1 * Double.longBitsToDouble(-1950315140726447570L ^ -2631390435490056619L)
                                    + System.currentTimeMillis() * Double.longBitsToDouble(5508474788135934848L ^ 8291807441557402236L)
                            )
                            + 1.0
                    )
                    / Double.longBitsToDouble(-4873217403657755116L ^ -261531385230367212L)
            );
            Cls_349 var3 = id_2005(this.Cls_237);
            Cls_349 var4 = this.id_11699.id_0337();
            float var5 = class_3532.method_16439(var2, var3.id_0349(), id_10533(var4));
            float var6 = Cls_160(var2, var3.id_0325(), id_11704(var4));
            float var7 = class_3532.method_16439(var2, var3.id_0352(), var4.id_0352());
            float var8 = class_3532.method_16439(var2, id_11705(var3), var4.id_0326());
            return new Cls_349(var5, var6, var7, var8).Cls_623();
        }
    }

    private boolean id_6497() {
        int var1 = 1233539692;
        var1 = Integer.rotateLeft(var1 * 238286813, 17) ^ 2007368859;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -1216525432;
        if ((var2 ^ var1) != -1216525432) {
            int var10000 = (-17098268 ^ var1) - 1062256466;
        }

        return this.id_11698.id_0179();
    }

    private static String[] npy8bytetc9rns(String var0) {
        return var0.split("\u0007\u0017", -1);
    }

    private static CallSite wxn5i1kj2029u(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ fjdn7kkf ^ var1.hashCode() ^ var5 + addt4c26ay4w ^ var8 * 1499483673 ^ fjdn7kkf, 8) ^ addt4c26ay4w
                );
            }

            String[] var9 = npy8bytetc9rns(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private boolean id_11700() {
        int var1 = 2090381816;
        var1 = Integer.rotateLeft(var1 * 308721821, 25) ^ 2072600926;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ -1786914798;
        if ((var2 ^ var1) != -1786914798) {
            int var10000 = (-370841110 ^ var1) - -1465640641;
        }

        return this.id_11698.id_0179();
    }

    private static CallSite id_10173(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -245797752;
            var15 = Integer.rotateLeft(var15 * 914534333, 3) ^ 815965538;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 13);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 23);
            int var16 = var15 ^ 691690284;
            if ((var16 ^ var15) != 691690284) {
                int var10000 = (-664586332 ^ var15) + -1244932725;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_5037 ^ var1.hashCode()) + var5 + id_10370 + var8 ^ id_5037, 19) + id_10370);
            }

            String[] var9 = id_2349(new String(var7));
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

    private void id_10586(Cls_024 var1) {
        boolean var2 = false;
        int var6 = 0;
        int var4 = 938184092;
        var4 = Integer.rotateLeft(var4 * 590822093, 18) ^ 851878628;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = 1713021009 + var4;

        while (true) {
            var6 = var5 - var4;
            switch (var6 & 15) {
                case 0:
                    if (var6 == -2143692480) {
                        int var105 = Integer.rotateRight(-1142417245 ^ var4, 10) + -981951752;
                        if (var2) {
                            try {
                                var6 -= 3;
                                if ((5609744208858229355L ^ var4 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var5 = -1798050499 + var4 + -603723178 - -603723178;
                            } catch (IllegalArgumentException var14) {
                                var5 = (int)(-1798050499 + var4 ^ -2490876702363096831L ^ -2490876702363096831L);
                            }

                            var6 += 3;
                        } else {
                            try {
                                var6++;
                                if ((2236297627762618725L ^ var4 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var5 = 2138270867 + var4 + -640655361 - -640655361;
                            } catch (UnsupportedOperationException var13) {
                                var5 = 2138270867 + var4;
                            }

                            var6++;
                        }
                        continue;
                    }

                    if (var6 == 1595786816) {
                        int var104 = Integer.rotateRight(641707023 ^ var4, 7) - -1508674292;
                        return;
                    }

                    int var102 = Integer.rotateRight(-1864484409 ^ var4, 5) - -1891197356;
                    break;
                case 1:
                    if (var6 == -2063955183) {
                        int var100 = (Integer.rotateRight(-41903205 ^ var4, 18) + -1225754880) * -41903205;
                        var5 = (int)(1444336263 + var4 ^ 398838360954410143L ^ 398838360954410143L);
                        var100 = (Integer.rotateLeft(925187352 ^ var4, 9) + -1310718685) * 925187353;

                        try {
                            var6 -= 3;
                            var5 = 1713021009 + var4 ^ -544334593 ^ -544334593;
                        } catch (IllegalArgumentException var10) {
                            var5 = 1713021009 + var4 + 1942314672 - 1942314672;
                        }
                        continue;
                    }

                    if (var6 == 1439562945) {
                        int var98 = (Integer.rotateLeft(-1382150788 ^ var4, 8) - 176243007) * -1382150787;
                        var2 = mc.field_1724.method_24828();
                        if (!this.id_1706) {
                            try {
                                if ((-8997123132544490457L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = -1798050499 + var4 ^ -669267544 ^ -669267544;
                            } catch (IllegalStateException var12) {
                                var5 = -1798050499 + var4 ^ -1633433091 ^ -1633433091;
                            }

                            var6 += 3;
                        } else {
                            if (id_1229.id_5570(var4, 131057556)) {
                                var98 = (Integer.rotateLeft(-2013913388 ^ var4, 3) - 2066438887) * -2013913387;
                            }

                            var5 = -2143692480 + var4 + -1255259973 - -1255259973;
                            var6 += 5;
                        }
                        continue;
                    }

                    if (var6 == 1713021009) {
                        int var96 = Integer.rotateRight(-1976183326 ^ var4, 4) + -1058896487;
                        if (Cls_834.id_0025()) {
                            var96 = (int)(6855409120877755343L ^ var4 ^ 7060786027777561495L);
                            var5 = 2132571529 + var4 + 1306543760 - 1306543760;
                        } else {
                            try {
                                var6 += 2;
                                if ((3705566101595820159L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = -493003113 + var4;
                            } catch (NoSuchElementException var17) {
                                var5 = (int)(-493003113 + var4 ^ 5590111861695285840L ^ 5590111861695285840L);
                            }

                            var6 += 4;
                        }
                        continue;
                    }

                    if (var6 == -10880911) {
                        int var93 = Integer.rotateLeft(1648897093 ^ var4, 15) - -350553194;
                        var93 = (int)(-6847016830887466161L ^ var4 ^ -468230212787049436L);
                        if (!id_1229.id_5570(var4, -49571899)) {
                            var93 = (Integer.rotateLeft(-1693370476 ^ var4, 6) - -881632729) * -1693370475;
                        }

                        var5 = Integer.reverse(Integer.reverse(1713021009 + var4));
                        var6 += 4;
                        continue;
                    }
                    break;
                case 3:
                    if (var6 == 2138270867) {
                        int var89 = Integer.rotateLeft(1526690273 ^ var4, 14) + 156002682;
                        var89 = (int)(-7472070070083720369L ^ var4 ^ 4812240350304836938L);
                        class_2338 var3 = mc.field_1724.method_24515().method_10074();
                        this.Cls_623.add(new id_3023(this, var3, System.currentTimeMillis()));
                        if (!id_1229.id_5570(var4, -1968336068)) {
                            var89 = Integer.rotateLeft(511606273 ^ var4, 6) + -1246830246;
                            var89 = (int)(-2536423533331551409L ^ var4 ^ 6703752193800410184L);
                        }

                        var5 = Integer.reverse(Integer.reverse(-1798050499 + var4));
                        var6 -= 4;
                        continue;
                    }
                    break;
                case 4:
                    if (var6 == -1604051628) {
                        int var86 = Integer.rotateRight(755508966 ^ var4, 8) - 2019185941;
                        var5 = -183058924 + var4 + -790108587 - -790108587;
                        var86 = Integer.rotateRight(-807012561 ^ var4, 12) - 825658860;
                        if (!id_1229.id_5570(var4, -1848971045)) {
                            var86 = Integer.rotateRight(-137342838 ^ var4, 17) + 110583793;
                        }

                        var5 = 1713021009 + var4 ^ 1637165348 ^ 1637165348;
                        var6 += 2;
                        continue;
                    }
                    break;
                case 5:
                    if (var6 == 1492489125) {
                        int var84 = (Integer.rotateLeft(944222297 ^ var4, 10) + -720635390) * 944222297;
                        var84 = (int)(-363350779419628721L ^ var4 ^ -4487692880215254981L);
                        return;
                    }

                    if (var6 == -270471643) {
                        int var82 = Integer.rotateLeft(-683221719 ^ var4, 13) + 368207666;
                        var82 = (int)(1582015899518692175L ^ var4 ^ 1970468985434113593L);

                        try {
                            if ((-364732207150730739L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = Integer.reverse(Integer.reverse(1713021009 + var4));
                        } catch (NoSuchElementException var11) {
                            var5 = 1713021009 + var4 ^ -1603021940 ^ -1603021940;
                        }
                        continue;
                    }

                    int var80 = Integer.rotateLeft(961051173 ^ var4, 10) - -198940234;
                    var80 = (int)(-289686025799406769L ^ var4 ^ 6143054040192801316L);
                    break;
                case 6:
                    if (var6 == 1763545622) {
                        int var77 = Integer.rotateLeft(-2001050996 ^ var4, 4) - -1829794257;
                        var5 = (int)(843291506 + var4 ^ 3503769390953624447L ^ 3503769390953624447L);
                        var77 = Integer.rotateRight(2098860387 ^ var4, 18) + 713407032;
                        var5 = (int)(1946141674 + var4 ^ -4368635882428786877L ^ -4368635882428786877L);
                        var77 = Integer.rotateRight(1267958570 ^ var4, 12) + 725254481;
                        var5 = (int)(1713021009 + var4 ^ -3843576201472617988L ^ -3843576201472617988L);
                        var6 += 4;
                        continue;
                    }

                    if (var6 == 94092070) {
                        int var74 = (Integer.rotateLeft(-780243819 ^ var4, 13) - 1655489862) * -780243819;
                        var74 = (int)(1426729209448164175L ^ var4 ^ 8656062632265615944L);
                        var5 = -1557151979 + var4;
                        var74 = (Integer.rotateLeft(-675976076 ^ var4, 13) - 592822599) * -675976075;

                        try {
                            var5 = 1713021009 + var4 ^ -1400862244 ^ -1400862244;
                        } catch (NoSuchElementException var8) {
                            var5 = 1713021009 + var4 ^ 264728084 ^ 264728084;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var6 == -493003113) {
                        int var72 = (Integer.rotateLeft(-1058649379 ^ var4, 11) - 1614852094) * -1058649379;
                        var72 = (int)(168010737511623503L ^ var4 ^ 3796678634332858744L);
                        if (mc.field_1724 == null) {
                            try {
                                var5 = Integer.reverse(Integer.reverse(1595786816 + var4));
                            } catch (UnsupportedOperationException var16) {
                                var5 = 1595786816 + var4;
                            }
                        } else {
                            try {
                                var5 = (int)(1439562945 + var4 ^ 5433351408255069681L ^ 5433351408255069681L);
                            } catch (IllegalStateException var15) {
                                var5 = Integer.reverse(Integer.reverse(1439562945 + var4));
                            }

                            var6--;
                        }
                        continue;
                    }
                    break;
                case 9:
                    if (var6 == 2132571529) {
                        int var71 = (Integer.rotateLeft(-526370152 ^ var4, 15) + 935638947) * -526370151;
                        throw null;
                    }
                    break;
                case 12:
                    if (var6 == -1000576468) {
                        int var69 = (Integer.rotateRight(1300688894 ^ var4, 12) - 1739894525) * 1300688895;
                        var69 = (int)(1098036133291462517L ^ var4 ^ -475241425981819989L);
                        var5 = (int)(1713021009 + var4 ^ 1779736313414584639L ^ 1779736313414584639L);
                        var6 += 5;
                        continue;
                    }

                    if (var6 == 93729020) {
                        int var66 = (Integer.rotateLeft(1165037108 ^ var4, 11) - 1829656455) * 1165037109;
                        var5 = (int)(-652165509 + var4 ^ -8923255418055978253L ^ -8923255418055978253L);
                        var66 = (Integer.rotateLeft(1679104761 ^ var4, 15) + 585884514) * 1679104761;
                        var66 = (int)(-6437978387727979697L ^ var4 ^ -7712270213412495202L);

                        try {
                            var6 -= 4;
                            if ((-3625749389683637553L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = 1713021009 + var4;
                        } catch (IllegalArgumentException var9) {
                            var5 = 1713021009 + var4 ^ 560349672 ^ 560349672;
                        }

                        var6 -= 4;
                        continue;
                    }

                    int var62 = (Integer.rotateLeft(469059572 ^ var4, 6) - 1729189319) * 469059573;
                    if (var6 == -987639972) {
                        var62 = Integer.rotateRight(-781272442 ^ var4, 13) - 1623602549;
                        var5 = Integer.reverse(Integer.reverse(-1699666371 + var4));
                        var62 = (Integer.rotateRight(-261352134 ^ var4, 17) + 561262913) * -261352133;
                        if (!id_1229.id_5570(var4, -1693625041)) {
                            var62 = (Integer.rotateRight(-48761474 ^ var4, 18) - -1438361219) * -48761473;
                        }

                        var5 = 1713021009 + var4;
                        var6 -= 4;
                        continue;
                    }
                    break;
                case 13:
                    if (var6 == -23535843) {
                        int var58 = (Integer.rotateRight(-489064269 ^ var4, 15) + 2092121320) * -489064269;
                        var5 = 306289228 + var4 ^ -1885143319 ^ -1885143319;
                        var58 = Integer.rotateLeft(-800392159 ^ var4, 13) + 1030891322;
                        var58 = (int)(1366932767787772751L ^ var4 ^ 6433536216158275617L);
                        var5 = (int)(-586372198 + var4 ^ 2580640507604014236L ^ 2580640507604014236L);
                        var58 = Integer.rotateRight(936221098 ^ var4, 9) + -968672559;
                        var5 = (int)(1713021009 + var4 ^ 4382199223143610557L ^ 4382199223143610557L);
                        var6 += 5;
                        continue;
                    }

                    if (var6 == -2098592851) {
                        int var54 = Integer.rotateRight(-482040477 ^ var4, 15) + -1985108424;
                        var5 = -201495114 + var4 ^ -374777191 ^ -374777191;
                        var54 = Integer.rotateLeft(49751905 ^ var4, 3) + 1615553530;
                        var54 = (int)(-4592113216136090801L ^ var4 ^ -1168539954843210406L);
                        if (id_1229.id_5570(var4, -1576922854)) {
                            var54 = Integer.rotateRight(-1005014709 ^ var4, 11) + -1017440432;
                        }

                        var5 = 1713021009 + var4 + 279369103 - 279369103;
                        var6 += 4;
                        continue;
                    }

                    int var52 = Integer.rotateRight(-1632592093 ^ var4, 6) + 1002497144;
                    if (var6 == -1798050499) {
                        var52 = (Integer.rotateRight(1045934131 ^ var4, 10) + -1862535832) * 1045934131;
                        this.id_1706 = var2;
                        this.Cls_623.removeIf(id_3023::id_11706);
                        return;
                    }
                    break;
                case 15:
                    if (var6 == -517052065) {
                        int var10000 = (Integer.rotateLeft(-2067669251 ^ var4, 3) - 400007134) * -2067669251;
                        var10000 = (int)(5076525175580977999L ^ var4 ^ 2085310775932035383L);
                        var5 = -1946465446 + var4;
                        var10000 = Integer.rotateRight(1078549799 ^ var4, 11) - -851450124;

                        try {
                            var6++;
                            if ((8810567126256257791L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = 1713021009 + var4;
                        } catch (ArithmeticException var7) {
                            var5 = 1713021009 + var4 + -1642784851 - -1642784851;
                        }
                        continue;
                    }
            }

            int var103 = Integer.rotateLeft(-2097782780 ^ var4, 3) - -533512265;
            var5 = (int)(1713021009 + var4 ^ 8497883342538883946L ^ 8497883342538883946L);
        }
    }

    private void id_11702(Cls_657 var1) {
        int var4 = 86301742;
        var4 = Integer.rotateLeft(var4 * 355420369, 5) ^ -1279789140;
        int var5 = var4 ^ -307630;
        if ((var5 ^ var4) != -307630) {
            int var10000 = (-86011268 ^ var4) - 365241840;
        }

        if (!this.Cls_623.isEmpty()) {
            for (id_3023 var3 : this.Cls_623) {
                var3.id_11707(var1);
            }
        }
    }

    private static float id_11704(Cls_349 var0) {
        int var1 = 1793980322;
        var1 = Integer.rotateLeft(var1 * -170828085, 11) ^ 1588932413;
        int var2 = var1 ^ -847216849;
        if ((var2 ^ var1) != -847216849) {
            int var10000 = (-1485993843 ^ var1) + -275845813;
        }

        return var0.id_0325();
    }

    private static float id_11705(Cls_349 var0) {
        int var1 = -562309089;
        var1 = Integer.rotateLeft(var1 * 271647857, 7) ^ -1733019012;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -319474552;
        if ((var2 ^ var1) != -319474552) {
            int var10000 = (848227479 ^ var1) + 1732670480;
        }

        return var0.id_0326();
    }

    private static float id_10533(Cls_349 var0) {
        int var1 = -1648082649;
        var1 = Integer.rotateLeft(var1 * 1396795485, 4) ^ 1115613847;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ -1504933175;
        if ((var2 ^ var1) != -1504933175) {
            int var10000 = (998820846 ^ var1) + -895033794;
        }

        return var0.id_0349();
    }

    private static float Cls_160(float var0, float var1, float var2) {
        int var3 = -526044587;
        var3 = Integer.rotateLeft(var3 * -1314154851, 16) ^ 1067054955;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var3, 19);
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ 1561507020;
        if ((var4 ^ var3) != 1561507020) {
            int var10000 = (-1112045927 ^ var3) - 1136619851;
        }

        return class_3532.method_16439(var0, var1, var2);
    }

    private static boolean id_11703(Cls_214 var0) {
        int var1 = 128324288;
        var1 = Integer.rotateLeft(var1 * -1553052967, 14) ^ 556166311;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1263064289;
        if ((var2 ^ var1) != -1263064289) {
            int var10000 = (-1290716705 ^ var1) + -687404890;
        }

        return var0.id_0179();
    }

    private static int id_8623(Cls_349 var0) {
        int var1 = -1538881232;
        var1 = Integer.rotateLeft(var1 * 1192579813, 6) ^ 96497310;
        int var2 = var1 ^ 1896828063;
        if ((var2 ^ var1) != 1896828063) {
            int var10000 = (-716585553 ^ var1) + 1574078805;
        }

        return var0.Cls_623();
    }

    private static Cls_349 id_2005(Cls_208 var0) {
        int var1 = 1780831822;
        var1 = Integer.rotateLeft(var1 * 1367236521, 5) ^ -317594844;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1527334515;
        if ((var2 ^ var1) != -1527334515) {
            int var10000 = (-824971325 ^ var1) - 1611131072;
        }

        return var0.id_0337();
    }

    private static String[] id_2349(String var0) {
        int var5 = 1782051745;
        var5 = Integer.rotateLeft(var5 * 394978103, 3) ^ -1484402163;
        int var6 = var5 ^ -917775808;
        if ((var6 ^ var5) != -917775808) {
            int var10000 = (-1552143903 ^ var5) - -291787074;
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

    private static String id_11708(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1139689317;
            var6 = Integer.rotateLeft(var6 * -572899701, 18) ^ 1986845992;
            var6 = Integer.rotateLeft(var2 ^ var6, 5);
            int var7 = var6 ^ 1352856684;
            if ((var7 ^ var6) != 1352856684) {
                int var10000 = (-323793673 ^ var6) - 370545387;
            }

            if ((812 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1663849665 ^ var2 - var5) + id_10171, 6) ^ Cls_246 + var5 * -437079533);
        }

        return new String(var4);
    }
}
