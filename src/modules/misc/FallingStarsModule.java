package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "FallingStars", category = ModuleCategory.id_2775, desc = "Falling stars with ground physics")
public class FallingStarsModule extends ModuleBase {
    private static FallingStarsModule id_1804;
    private final Cls_366 id_1805 = new Cls_366(this, "Amount")
        .id_0154(Float.intBitsToFloat(544752744 - -539474840))
        .id_0155(Float.intBitsToFloat(-2058733737 ^ -947767465))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-151519768 + 1257767448));
    private final Cls_366 id_1806 = new Cls_366(this, "Speed")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(2115929861 + -1023313669))
        .id_0156(Float.intBitsToFloat(Integer.reverse(1478446704) ^ 829618202))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-608733176 ^ -608994296, 12)));
    private final Cls_366 id_1807 = new Cls_366(this, "Size")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(42115571) ^ -1903869632))
        .id_0156(Float.intBitsToFloat(Integer.reverse(1410479675) ^ -479442902))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-1462668673) ^ -1106343147));
    private final Cls_366 id_1808 = new Cls_366(this, "Trail")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(148082032 ^ 1235455344))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(-2062598296) ^ 1446834337));
    private final Cls_366 id_1809 = new Cls_366(this, "Opacity")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(103377915 ^ 241200123, 3)))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(210425982 ^ 393402492, 29)))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(2042260806 ^ 1771203910, 2)))
        .id_0157(Float.intBitsToFloat(696898674 + 431893390));
    private final Cls_366 id_1810 = new Cls_366(this, "Radius")
        .id_0154(Float.intBitsToFloat(-1561332252 ^ -498076188))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(774123383 ^ 237252222, 22)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-678439873 ^ -1775250369));
    private final Cls_366 id_1811 = new Cls_366(this, "Height")
        .id_0154(Float.intBitsToFloat(306285972 + 777941612))
        .id_0155(Float.intBitsToFloat(484383802 - -625009606))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1834857959 + -736998887));
    private final Cls_214 id_1812 = new Cls_214(this, "Physics").id_0305(true);
    private final Cls_366 id_1813 = new Cls_366(this, "Bounciness", this::id_1814)
        .id_0154(Float.intBitsToFloat(1344428980 - 307597031))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-803468936 ^ -1233487970, 15)))
        .id_0156(Float.intBitsToFloat(669266981 + 359176360))
        .id_0157(Float.intBitsToFloat(-735492250 + 1794134580));
    private final Cls_366 id_1815 = new Cls_366(this, "Friction", this::id_1816)
        .id_0154(Float.intBitsToFloat(2127719244 + -1070754636))
        .id_0155(Float.intBitsToFloat(-1827218526 ^ -1402230010))
        .id_0156(Float.intBitsToFloat(-769205659 ^ -278260056))
        .id_0157(Float.intBitsToFloat(Integer.reverse(4474211) ^ -100942950));
    private final Cls_214 ArrowsModule = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_1817 = new Cls_208(this, "Color", this::id_1818)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(540679969 + 591716575),
                Float.intBitsToFloat(Integer.rotateLeft(951806845 ^ 949678461, 9)),
                Float.intBitsToFloat(1609208824 - 476812280),
                Float.intBitsToFloat(-1681057152 - 1481513600)
            )
        );
    private final Cls_214 id_1819 = new Cls_214(this, "Glow").id_0305(true);
    private final CopyOnWriteArrayList<id_1832> id_0283 = new CopyOnWriteArrayList<>();
    private long id_1820 = 0L;
    private static class_2960 id_1821 = Moondlc.id("images/particles/glow.png");
    private static class_2960 id_1822 = Moondlc.id("images/particles/star.png");
    private final Cls_255<Cls_024> id_1823 = this::id_1824;
    private final Cls_255<Cls_657> id_1825 = this::id_1826;
    private static final int id_1827 = -545131431;
    private static final int id_1828 = 1071413969;
    private static final int id_1829 = -814344012;
    private static final int id_1830 = -314543375;
    private static final int q5v6xfg = -1357175357;
    private static final int qyv5qi4e8j = 1124063861;

    public FallingStarsModule() {
        id_1804 = this;
    }



    @Override
    public void nc() {
        int var1 = -155936431;
        var1 = Integer.rotateLeft(var1 * -892083015, 9) ^ -1419282874;
        int var2 = var1 ^ -708946891;
        if ((var2 ^ var1) != -708946891) {
            int var10000 = (587910500 ^ var1) - 1812151653;
        }

        this.id_0283.clear();
    }

    private static Cls_349 Cls_432(Cls_208 var0) {
        int var1 = 730761593;
        var1 = Integer.rotateLeft(var1 * 1414502645, 16) ^ -1303645618;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ 1511551999;
        if ((var2 ^ var1) != 1511551999) {
            int var10000 = (1905719942 ^ var1) - -1945741124;
        }

        return var0.id_0337();
    }

    private void id_1826(Cls_657 var1) {
        int var9 = -1631835966;
        var9 = Integer.rotateLeft(var9 * 1855742235, 22) ^ -1743550173;
        var9 = System.identityHashCode(this) ^ var9;
        var9 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var9, 5);
        int var10 = var9 ^ -784210507;
        if ((var10 ^ var9) != -784210507) {
            int var10000 = (1342033271 ^ var9) - 1040701519;
        }

        if (!this.id_0283.isEmpty() && mc.method_1561() != null && mc.method_1561().field_4686 != null) {
            try {
                class_4587 var2 = var1.id_0335();
                float var3 = var1.id_0333();
                var2.method_22903();
                this.id_1831(var2, var3);
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShaderTexture(0, id_1821);
                RenderSystem.setShader(class_10142.field_53880);
                class_287 var4 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                for (id_1832 var6 : this.id_0283) {
                    this.id_1833(var2, var4, var6, var3);
                }

                class_9801 var12 = var4.method_60794();
                if (var12 != null) {
                    class_286.method_43433(var12);
                }

                if (this.id_1819.id_0179()) {
                    RenderSystem.setShaderTexture(0, id_1822);
                    RenderSystem.setShader(class_10142.field_53880);
                    class_287 var13 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                    for (id_1832 var8 : this.id_0283) {
                        this.id_1834(var2, var13, var8, var3);
                    }

                    class_9801 var14 = var13.method_60794();
                    if (var14 != null) {
                        class_286.method_43433(var14);
                    }
                }

                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
                var2.method_22909();
            } catch (Exception var11) {
                Moondlc.id_0872.error("Error rendering FallingStars", var11);
            }
        }
    }

    private boolean id_1818() {
        int var1 = 207527619;
        var1 = Integer.rotateLeft(var1 * -1515705667, 4) ^ -1540581672;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -1866747487;
        if ((var2 ^ var1) != -1866747487) {
            int var10000 = (-1662701726 ^ var1) + 620810313;
        }

        return this.ArrowsModule.id_0179();
    }

    private static double id_1835(class_746 var0) {
        int var1 = Cls_291.id_1836(1666123424);
        int var2 = var1 ^ -869863362;
        if ((var2 ^ var1) != -869863362) {
            int var10000 = (Integer.rotateRight(-1352010082 ^ var1, 8) - 1110604893) * -1352010081;
        }

        return var0.method_23321();
    }

    private static CallSite u9k085owfm072u(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ q5v6xfg ^ var1.hashCode() ^ var5 + qyv5qi4e8j ^ var8 * 1721394617 ^ q5v6xfg, 7) ^ qyv5qi4e8j
                );
            }

            String[] var9 = bv59r9ri6(new String(var7));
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

    private static CallSite id_1837(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1299376730;
            var15 = Integer.rotateLeft(var15 * -1518739723, 26) ^ -1229024590;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 7);
            int var16 = var15 ^ 1021206985;
            if ((var16 ^ var15) != 1021206985) {
                int var10000 = (-1907133329 ^ var15) - 242389398;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1829 ^ var1.hashCode() ^ var5 + id_1830 ^ var8 * -665453903 ^ id_1829, 24) ^ id_1830);
            }

            String[] var9 = id_1838(new String(var7));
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

    private boolean id_1816() {
        int var1 = 2143049133;
        var1 = Integer.rotateLeft(var1 * 475096097, 5) ^ 1335181845;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 1633625443;
        if ((var2 ^ var1) != 1633625443) {
            int var10000 = (518222030 ^ var1) - -19844214;
        }

        return !this.id_1812.id_0179();
    }

    private void id_1824(Cls_024 var1) {
        int var7 = 1892919907;
        var7 = Integer.rotateLeft(var7 * 549125031, 20) ^ 981007277;
        var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 6);
        var7 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 20);
        int var8 = var7 ^ -15926724;
        if ((var8 ^ var7) != -15926724) {
            int var10000 = (-1881190305 ^ var7) - 1410385342;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            try {
                this.id_0283.removeIf(id_1832::id_1839);
                long var2 = System.currentTimeMillis();
                if (var2 - this.id_1820 > (-3454207380643231659L ^ -3454207380643231695L)) {
                    this.id_1820 = var2;
                    int var4 = (int)this.id_1805.id_1840();
                    int var5 = Math.min(var4 - this.id_0283.size(), 3);

                    for (int var6 = 0; var6 < var5; var6++) {
                        this.id_1841();
                    }
                }

                for (id_1832 var11 : this.id_0283) {
                    var11.id_1842();
                }
            } catch (Exception var9) {
                Moondlc.id_0872.error("Error in FallingStars tick listener", var9);
            }
        }
    }

    private void id_1841() {
        int var18 = -989706561;
        var18 = Integer.rotateLeft(var18 * 1480010831, 4) ^ -37772634;
        var18 = Integer.rotateRight(System.identityHashCode(this) ^ var18, 29);
        int var19 = var18 ^ 637395067;
        if ((var19 ^ var18) != 637395067) {
            int var10000 = (-520116540 ^ var18) - -304570206;
        }

        if (mc.field_1724 != null) {
            ThreadLocalRandom var1 = ThreadLocalRandom.current();
            float var2 = id_1843(this.id_1810);
            float var3 = this.id_1811.id_1840();
            double var4 = mc.field_1724.method_23317() + var1.nextDouble(-var2, var2);
            double var6 = mc.field_1724.method_23318() + var1.nextDouble(var3 * Double.longBitsToDouble(4568235264320476858L ^ 37614039185757882L), var3);
            double var8 = id_1835(mc.field_1724) + var1.nextDouble(-var2, var2);
            float var10 = this.id_1806.id_1840();
            float var11 = var1.nextFloat(Float.intBitsToFloat(-392727910 + -737385360), Float.intBitsToFloat(Integer.rotateLeft(2013233099 ^ -1594539160, 16)))
                * var10;
            float var12 = -id_1844(var1, Float.intBitsToFloat(288761575 ^ 746252842), Float.intBitsToFloat(Integer.rotateLeft(-196721574 ^ 127473778, 4))) * var10;
            float var13 = var1.nextFloat(id_1845(Integer.rotateLeft(-1799942266 ^ -1136472791, 26)), Float.intBitsToFloat(-249102901 ^ -846910783)) * var10;
            Cls_349 var14 = this.id_1846(var1.nextInt(-227907758 - -227908118));
            float var15 = var1.nextFloat(0.0F, id_1847(Integer.reverse(1079354344) ^ 1416735234));
            float var16 = var1.nextFloat(Float.intBitsToFloat(2122525478 - 1016277798), id_1848(Integer.reverse(-168534991) ^ -822988881))
                * (var1.nextBoolean() ? 1 : -1);
            float var17 = var1.nextFloat(id_1849(id_1850(-2065543748) ^ 2113029921), Float.intBitsToFloat(948305758 ^ 2019950430));
            this.id_0283.add(new id_1832(this, (float)var4, (float)var6, (float)var8, var11, var12, var13, var14, var15, var16, var17));
        }
    }

    private boolean id_1814() {
        int var1 = 1412231046;
        var1 = Integer.rotateLeft(var1 * -162073727, 10) ^ 1650495822;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -57606894;
        if ((var2 ^ var1) != -57606894) {
            int var10000 = (-1464069484 ^ var1) - 348599695;
        }

        return !this.id_1812.id_0179();
    }

    private Cls_349 id_1846(int var1) {
        Cls_349 var2 = null;
        int var5 = 0;
        int var3 = 1403473080;
        var3 = Integer.rotateLeft(var3 * 30722615, 20) ^ -357372619;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = 380223135 + var3 + -267442877 - -267442877;

        while (true) {
            var5 = var4 - var3;
            if (var5 > -416073230) {
                if (var5 > 380223135) {
                    if (var5 > 882563609) {
                        if (var5 == 988903315) {
                            int var40 = Integer.rotateRight(1088596802 ^ var3, 11) + -539993031;
                            var4 = (int)(-355429222 + var3 ^ 6555829069926414538L ^ 6555829069926414538L);
                            var40 = (Integer.rotateLeft(-1621137603 ^ var3, 6) - 1357586334) * -1621137603;
                            var40 = (int)(6768286817513171791L ^ var3 ^ 8030062284061087242L);

                            try {
                                var4 = 380223135 + var3 ^ 357626580 ^ 357626580;
                            } catch (NoSuchElementException var9) {
                                var4 = 380223135 + var3 + -448135405 - -448135405;
                            }

                            var5++;
                            continue;
                        }

                        if (var5 == 1827163642) {
                            int var37 = (Integer.rotateLeft(-1746412395 ^ var3, 5) - 1769035078) * -1746412395;
                            var37 = (int)(6148946932792617807L ^ var3 ^ 1738533604624500603L);
                            var4 = 380223135 + var3;
                            var37 = (Integer.rotateRight(-787059077 ^ var3, 13) + 1444216864) * -787059077;
                            var5 -= 2;
                            continue;
                        }

                        int var10000 = (Integer.rotateLeft(840686993 ^ var3, 9) + 364737482) * 840686993;
                        var10000 = (int)(-1105225050302911665L ^ var3 ^ 1884900592513993859L);
                    } else {
                        if (var5 == 750462508) {
                            int var48 = (Integer.rotateRight(1346825658 ^ var3, 13) + -1124833087) * 1346825659;
                            var4 = -2056789714 + var3 + -2064126875 - -2064126875;
                            var48 = Integer.rotateRight(-2052023289 ^ var3, 3) - 885031956;
                            var4 = 380223135 + var3;
                            continue;
                        }

                        if (var5 == 882563609) {
                            int var43 = (Integer.rotateRight(1020727031 ^ var3, 10) - 1651011364) * 1020727031;
                            var4 = 197268145 + var3 + -2012839664 - -2012839664;
                            var43 = (Integer.rotateLeft(-559374603 ^ var3, 14) - -87499034) * -559374603;
                            var43 = (int)(2024984618676317007L ^ var3 ^ -7142564860550081051L);
                            var4 = Integer.reverse(Integer.reverse(-1331709788 + var3));
                            var43 = (Integer.rotateLeft(-1286323619 ^ var3, 9) - -1148082050) * -1286323619;
                            var43 = (int)(8207507268658588495L ^ var3 ^ 2715814723763916316L);
                            var4 = (int)(380223135 + var3 ^ -4173682286328293638L ^ -4173682286328293638L);
                            var5++;
                            continue;
                        }
                    }
                } else if (var5 > 208213876) {
                    if (var5 == 313324162) {
                        int var54 = Integer.rotateRight(-2002648501 ^ var3, 4) + -1879316912;

                        try {
                            var5 += 5;
                            var4 = (int)(380223135 + var3 ^ -444732056179708942L ^ -444732056179708942L);
                        } catch (IllegalArgumentException var8) {
                            var4 = 380223135 + var3;
                        }

                        var5 -= 4;
                        continue;
                    }

                    if (var5 == 380223135) {
                        int var50 = Integer.rotateLeft(1384425477 ^ var3, 13) - 40761302;
                        var50 = (int)(-8055244045249352881L ^ var3 ^ -1080719762109461059L);
                        if (id_1851(this.ArrowsModule)) {
                            var50 = (int)(3496174199121783173L ^ var3 ^ 3648755345623207128L);
                            var4 = Integer.reverse(Integer.reverse(-1737645247 + var3));
                            var50 = (int)(1352697387270513956L ^ var3 ^ -8987358547261028262L);
                            var4 = Integer.reverse(Integer.reverse(-2141764101 + var3));
                            var5 += 5;
                        } else {
                            try {
                                var4 = (int)(-1468419744 + var3 ^ -8581452486243234916L ^ -8581452486243234916L);
                            } catch (ArithmeticException var12) {
                                var4 = (int)(-1468419744 + var3 ^ -3785049441684072199L ^ -3785049441684072199L);
                            }

                            var5 += 4;
                        }
                        continue;
                    }
                } else {
                    if (var5 == 193549734) {
                        int var58 = Integer.rotateRight(-1456974258 ^ var3, 8) - -2143284563;

                        try {
                            var5 += 4;
                            if ((-3970055692033346471L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = 380223135 + var3;
                        } catch (ArithmeticException var10) {
                            var4 = Integer.reverse(Integer.reverse(380223135 + var3));
                        }

                        var5 -= 3;
                        continue;
                    }

                    if (var5 == 208213876) {
                        int var55 = Integer.rotateRight(240041062 ^ var3, 4) - -1075417195;
                        var55 = (int)(-5955520383436381859L ^ var3 ^ -8721390098863818910L);
                        var4 = 454307410 + var3 ^ -61519650 ^ -61519650;
                        var55 = (int)(-1588517329663495866L ^ var3 ^ 1927425217994063417L);
                        var4 = Integer.reverse(Integer.reverse(380223135 + var3));
                        var5 -= 3;
                        continue;
                    }
                }
            } else if (var5 > -1587592421) {
                if (var5 > -761681076) {
                    if (var5 == -724772371) {
                        int var61 = (Integer.rotateRight(1640291027 ^ var3, 15) + -617341240) * 1640291027;
                        var4 = Integer.reverse(Integer.reverse(380223135 + var3));
                        continue;
                    }

                    if (var5 == -416073230) {
                        int var59 = Integer.rotateRight(-569434490 ^ var3, 14) - -399355531;
                        var4 = 818909203 + var3 ^ -430616108 ^ -430616108;
                        var59 = Integer.rotateRight(-167818525 ^ var3, 17) + -834162504;

                        try {
                            var5 -= 5;
                            var4 = 380223135 + var3;
                        } catch (IllegalArgumentException var6) {
                            var4 = 380223135 + var3 + 1823627452 - 1823627452;
                        }

                        var5 += 4;
                        continue;
                    }
                } else {
                    if (var5 == -1468419744) {
                        int var64 = Integer.rotateRight(162924395 ^ var3, 4) + 828933424;
                        var2 = Cls_432(this.id_1817);
                        var64 = (int)(3817330219057275466L ^ var3 ^ 4487606372819780642L);
                        var4 = Integer.reverse(Integer.reverse(-1587592421 + var3));
                        var5 += 3;
                        continue;
                    }

                    if (var5 == -761681076) {
                        int var63 = Integer.rotateLeft(-1672875988 ^ var3, 6) - -246303601;

                        try {
                            var5 += 3;
                            var4 = 380223135 + var3 ^ 435763425 ^ 435763425;
                        } catch (IllegalStateException var7) {
                            var4 = 380223135 + var3;
                        }
                        continue;
                    }

                    int var62 = Integer.rotateRight(-1048305242 ^ var3, 11) - 1935520341;
                }
            } else {
                if (var5 == -2141764101) {
                    int var71 = Integer.rotateRight(-165259326 ^ var3, 17) + -754827335;
                    var2 = id_1852(id_1853(var1).getRGB());

                    try {
                        var5 -= 2;
                        if ((8407325033522876121L ^ var3 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var4 = -1587592421 + var3 + -756515975 - -756515975;
                    } catch (IllegalStateException var11) {
                        var4 = (int)(-1587592421 + var3 ^ 79926133717230926L ^ 79926133717230926L);
                    }

                    var5 -= 5;
                    continue;
                }

                if (var5 == -1760335143) {
                    int var68 = Integer.rotateRight(-337128282 ^ var3, 16) - -1787797675;
                    var4 = 76016316 + var3 + -2051281703 - -2051281703;
                    var68 = (Integer.rotateRight(-182005001 ^ var3, 17) - -1273943260) * -182005001;
                    var68 = (int)(2415352242595334832L ^ var3 ^ -2210605378192281893L);
                    var4 = Integer.reverse(Integer.reverse(380223135 + var3));
                    continue;
                }

                int var66 = (Integer.rotateRight(-391699118 ^ var3, 16) + 815473705) * -391699117;
                if (var5 == -1587592421) {
                    return var2;
                }
            }

            int var67 = Integer.rotateRight(1594558407 ^ var3, 14) - -2035052460;
            var4 = 380223135 + var3 + 909540464 - 909540464;
        }
    }

    private void id_1833(class_4587 var1, class_287 var2, id_1832 var3, float var4) {
        float var5 = this.id_1807.id_1840();
        float var6 = 0.07F;
        double var7 = id_1854(var3.id_1855, var3.id_1856, var4) - mc.method_1561().field_4686.method_19326().method_10216();
        double var9 = id_1854(var3.Cls_241, var3.Cls_696, var4) - mc.method_1561().field_4686.method_19326().method_10214();
        double var11 = id_1854(var3.Cls_737, var3.id_0836, var4) - mc.method_1561().field_4686.method_19326().method_10215();
        float var13 = (float)(System.currentTimeMillis() - var3.id_1857) / (var3.id_1858 * 1000.0F);
        float var14;
        if (var13 < 0.1F) {
            var14 = var13 / 0.1F;
        } else if (var13 > 0.7F) {
            var14 = Math.max(0.0F, (1.0F - var13) / 0.3F);
        } else {
            var14 = 1.0F;
        }

        var14 *= this.id_1809.id_1840() / 255.0F;
        int var15 = var3.Cls_468.Cls_623();
        int var16 = var15 >> 16 & 0xFF;
        int var17 = var15 >> 8 & 0xFF;
        int var18 = var15 & 0xFF;
        int var19 = (int)(var14 * 255.0F);
        int var20 = var19 << 24 | var16 << 16 | var17 << 8 | var18;
        var1.method_22903();
        var1.method_22904(var7, var9, var11);
        var1.method_22905(var6, var6, var6);
        var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
        var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
        var1.method_22907(class_7833.field_40718.rotationDegrees(var3.id_1859));
        Matrix4f var21 = var1.method_23760().method_23761();
        float var22 = var5 / 2.0F;
        var2.method_22918(var21, -var22, var22, 0.0F).method_22913(0.0F, 1.0F).method_39415(var20);
        var2.method_22918(var21, var22, var22, 0.0F).method_22913(1.0F, 1.0F).method_39415(var20);
        var2.method_22918(var21, var22, -var22, 0.0F).method_22913(1.0F, 0.0F).method_39415(var20);
        var2.method_22918(var21, -var22, -var22, 0.0F).method_22913(0.0F, 0.0F).method_39415(var20);
        var1.method_22909();
    }

    private static double id_1854(double var0, double var2, double var4) {
        int var6 = -1063835763;
        var6 = Integer.rotateLeft(var6 * 883718667, 8) ^ 50634626;
        int var7 = var6 ^ 1210240066;
        if ((var7 ^ var6) != 1210240066) {
            int var10000 = (-2001343537 ^ var6) + 65005542;
        }

        return var0 + (var2 - var0) * var4;
    }

    private static float id_1844(ThreadLocalRandom var0, float var1, float var2) {
        int var3 = 2050069093;
        var3 = Integer.rotateLeft(var3 * 941644183, 13) ^ 968758589;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 24);
        int var4 = var3 ^ 1357025215;
        if ((var4 ^ var3) != 1357025215) {
            int var10000 = (718478810 ^ var3) - -383334375;
        }

        return var0.nextFloat(var1, var2);
    }

    private void id_1834(class_4587 var1, class_287 var2, id_1832 var3, float var4) {
        float var5 = this.id_1807.id_1840() * 2.5F;
        float var6 = 0.07F;
        double var7 = id_1854(var3.id_1855, var3.id_1856, var4) - mc.method_1561().field_4686.method_19326().method_10216();
        double var9 = id_1854(var3.Cls_241, var3.Cls_696, var4) - mc.method_1561().field_4686.method_19326().method_10214();
        double var11 = id_1854(var3.Cls_737, var3.id_0836, var4) - mc.method_1561().field_4686.method_19326().method_10215();
        float var13 = (float)(System.currentTimeMillis() - var3.id_1857) / (var3.id_1858 * 1000.0F);
        float var14;
        if (var13 < 0.1F) {
            var14 = var13 / 0.1F;
        } else if (var13 > 0.7F) {
            var14 = Math.max(0.0F, (1.0F - var13) / 0.3F);
        } else {
            var14 = 1.0F;
        }

        var14 *= this.id_1809.id_1840() / 255.0F * 0.3F;
        int var15 = var3.Cls_468.Cls_623();
        int var16 = var15 >> 16 & 0xFF;
        int var17 = var15 >> 8 & 0xFF;
        int var18 = var15 & 0xFF;
        int var19 = (int)(var14 * 255.0F);
        int var20 = var19 << 24 | var16 << 16 | var17 << 8 | var18;
        var1.method_22903();
        var1.method_22904(var7, var9, var11);
        var1.method_22905(var6, var6, var6);
        var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
        var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
        Matrix4f var21 = var1.method_23760().method_23761();
        float var22 = var5 / 2.0F;
        var2.method_22918(var21, -var22, var22, 0.0F).method_22913(0.0F, 1.0F).method_39415(var20);
        var2.method_22918(var21, var22, var22, 0.0F).method_22913(1.0F, 1.0F).method_39415(var20);
        var2.method_22918(var21, var22, -var22, 0.0F).method_22913(1.0F, 0.0F).method_39415(var20);
        var2.method_22918(var21, -var22, -var22, 0.0F).method_22913(0.0F, 0.0F).method_39415(var20);
        var1.method_22909();
    }

    private static Color id_1853(int var0) {
        int var1 = -1302361293;
        var1 = Integer.rotateLeft(var1 * 308052291, 18) ^ -1557101815;
        int var2 = var1 ^ 1195419637;
        if ((var2 ^ var1) != 1195419637) {
            int var10000 = (-182506298 ^ var1) - -1641835894;
        }

        return Cls_217.id_1860(var0);
    }

    private static Cls_349 id_1852(int var0) {
        int var1 = 1703921104;
        var1 = Integer.rotateLeft(var1 * -940368075, 11) ^ -1279737810;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -179943538;
        if ((var2 ^ var1) != -179943538) {
            int var10000 = (-1865842082 ^ var1) - 1493580342;
        }

        return Cls_349.id_1261(var0);
    }

    private static int id_1850(int var0) {
        int var1 = 1063972427;
        var1 = Integer.rotateLeft(var1 * 1965595179, 24) ^ -236993008;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1897104561;
        if ((var2 ^ var1) != -1897104561) {
            int var10000 = (-1316580092 ^ var1) - 1881743509;
        }

        return Integer.reverse(var0);
    }

    private void id_1831(class_4587 var1, float var2) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);

        for (id_1832 var4 : this.id_0283) {
            if (!var4.id_1861.isEmpty()) {
                float var5 = (float)(System.currentTimeMillis() - var4.id_1857) / (var4.id_1858 * 1000.0F);
                float var6;
                if (var5 < 0.1F) {
                    var6 = var5 / 0.1F;
                } else if (var5 > 0.7F) {
                    var6 = Math.max(0.0F, (1.0F - var5) / 0.3F);
                } else {
                    var6 = 1.0F;
                }

                var6 *= this.id_1809.id_1840() / 255.0F;
                class_287 var7 = class_289.method_1348().method_60827(class_5596.field_29345, class_290.field_1576);

                for (int var8 = 0; var8 < var4.id_1861.size(); var8++) {
                    float[] var9 = (float[])var4.id_1861.get(var8);
                    double var10 = var9[0] - mc.method_1561().field_4686.method_19326().method_10216();
                    double var12 = var9[1] - mc.method_1561().field_4686.method_19326().method_10214();
                    double var14 = var9[2] - mc.method_1561().field_4686.method_19326().method_10215();
                    float var16 = var6 * ((float)(var8 + 1) / var4.id_1861.size()) * 0.7F;
                    int var17 = var4.Cls_468.Cls_623();
                    int var18 = var17 >> 16 & 0xFF;
                    int var19 = var17 >> 8 & 0xFF;
                    int var20 = var17 & 0xFF;
                    int var21 = (int)(var16 * 255.0F);
                    int var22 = var21 << 24 | var18 << 16 | var19 << 8 | var20;
                    Matrix4f var23 = var1.method_23760().method_23761();
                    var7.method_22918(var23, (float)var10, (float)var12, (float)var14).method_39415(var22);
                }

                double var25 = id_1854(var4.id_1855, var4.id_1856, var2) - mc.method_1561().field_4686.method_19326().method_10216();
                double var26 = id_1854(var4.Cls_241, var4.Cls_696, var2) - mc.method_1561().field_4686.method_19326().method_10214();
                double var27 = id_1854(var4.Cls_737, var4.id_0836, var2) - mc.method_1561().field_4686.method_19326().method_10215();
                int var28 = var4.Cls_468.Cls_623();
                int var15 = var28 >> 16 & 0xFF;
                int var29 = var28 >> 8 & 0xFF;
                int var30 = var28 & 0xFF;
                int var31 = (int)(var6 * 255.0F);
                int var32 = var31 << 24 | var15 << 16 | var29 << 8 | var30;
                var7.method_22918(var1.method_23760().method_23761(), (float)var25, (float)var26, (float)var27).method_39415(var32);
                class_9801 var33 = var7.method_60794();
                if (var33 != null) {
                    class_286.method_43433(var33);
                }
            }
        }

        RenderSystem.defaultBlendFunc();
    }

    private static float id_1843(Cls_366 var0) {
        int var1 = -1950973961;
        var1 = Integer.rotateLeft(var1 * 1243250885, 28) ^ -312576660;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 33182795;
        if ((var2 ^ var1) != 33182795) {
            int var10000 = (-1974719556 ^ var1) - -1799489857;
        }

        return var0.id_1840();
    }

    private static String[] id_1838(String var0) {
        int var1 = -193844734;
        var1 = Integer.rotateLeft(var1 * -999186259, 24) ^ -1597670357;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ -1504400610;
        if ((var2 ^ var1) != -1504400610) {
            int var10000 = (1378255132 ^ var1) - -2136491508;
        }

        return var0.split("\u0004\u001f", -1);
    }

    private static float id_1848(int var0) {
        int var1 = -1196843048;
        var1 = Integer.rotateLeft(var1 * 78472211, 18) ^ -1474830088;
        int var2 = var1 ^ 1586761539;
        if ((var2 ^ var1) != 1586761539) {
            int var10000 = (-432172901 ^ var1) + 527171850;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_1849(int var0) {
        int var1 = 451167895;
        var1 = Integer.rotateLeft(var1 * -413381079, 8) ^ 756382658;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1395477785;
        if ((var2 ^ var1) != -1395477785) {
            int var10000 = (-1237912464 ^ var1) - 1331900268;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String[] bv59r9ri6(String var0) {
        return var0.split("\b\u0015", -1);
    }

    public static FallingStarsModule id_0995() {
        int var0 = -1459420038;
        var0 = Integer.rotateLeft(var0 * -1247077091, 7) ^ 59197208;
        int var1 = var0 ^ -299282157;
        if ((var1 ^ var0) != -299282157) {
            int var10000 = (1193956713 ^ var0) + 242492506;
        }

        return id_1804;
    }

    private static String id_1862(String var0, int var1, int var2, int var3) {
        int var6 = Cls_291.id_1836(1508461599);
        var6 = Integer.rotateRight(var1 ^ var6, 10);
        var6 = Integer.rotateLeft(var2 ^ var6, 27);
        int var7 = var6 ^ -2007031732;
        if ((var7 ^ var6) != -2007031732) {
            int var10000 = (Integer.rotateRight(-776573869 ^ var6, 13) + 1769258312) * -776573869;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -198116870) + var2 ^ var5 * 79424647) ^ id_1827) + id_1828);
        }

        return new String(var4);
    }

    private static float id_1847(int var0) {
        int var1 = 603794019;
        var1 = Integer.rotateLeft(var1 * -1647746233, 13) ^ 1778472350;
        var1 = Integer.rotateLeft(var0 ^ var1, 2);
        int var2 = var1 ^ -864670086;
        if ((var2 ^ var1) != -864670086) {
            int var10000 = (-276102119 ^ var1) - -1928121293;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_1845(int var0) {
        int var1 = Cls_291.id_1836(-255950482);
        int var2 = var1 ^ 257739286;
        if ((var2 ^ var1) != 257739286) {
            int var10000 = (Integer.rotateLeft(-1946760 ^ var1, 18) + 12894915) * -1946759;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_1851(Cls_214 var0) {
        int var1 = 740232406;
        var1 = Integer.rotateLeft(var1 * 1618362047, 15) ^ 221331148;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1974756973;
        if ((var2 ^ var1) != 1974756973) {
            int var10000 = (1504406203 ^ var1) + -1155660841;
        }

        return var0.id_0179();
    }
}
