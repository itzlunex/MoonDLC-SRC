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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2663;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

@ModuleInfo(name = "Totem Particle", category = ModuleCategory.id_2772, desc = "Custom burst when a totem pops")
public class TotemParticleModule extends ModuleBase {
    private static final String id_1649 = "Glow";
    private static final String RemovalsModule = "Star";
    private static final String id_1650 = "Spark";
    private static final String id_1651 = "Bloom";
    private static final String id_1652 = "Snowflake";
    private static final String id_1653 = "Heart";
    private static final String id_0078 = "Rhombus";
    private final Cls_366 id_1654 = new Cls_366(this, "Count")
        .id_0154(Float.intBitsToFloat(-1036986107 - -2114922235))
        .id_0155(Float.intBitsToFloat(Integer.reverse(2096303992) ^ 1555615550))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-1550690974 - 1643271522));
    private final Cls_366 id_1655 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(452771142 ^ 1930877728, 5)))
        .id_0155(Float.intBitsToFloat(1305725641 - 247083311))
        .id_0156(Float.intBitsToFloat(Integer.reverse(2018084776) ^ 700597524))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1349185686 ^ 1547377427, 29)));
    private final Cls_366 id_1656 = new Cls_366(this, "Lifetime")
        .id_0154(Float.intBitsToFloat(-1008220413 - -2061829578))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-390856777) ^ -1379939049))
        .id_0156(Float.intBitsToFloat(-1927965876 - 1330169471))
        .id_0157(1.0F);
    private final Cls_366 Cls_008 = new Cls_366(this, "Spread")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(888309785 ^ -560664976, 29)))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-242076878 ^ 160576307, 29)))
        .id_0156(Float.intBitsToFloat(-1391536205 ^ -1859321671))
        .id_0157(Float.intBitsToFloat(Integer.reverse(1622766287) ^ -847852310));
    private final Cls_366 id_1657 = new Cls_366(this, "Gravity")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(1853218597 + -830479510))
        .id_0156(Float.intBitsToFloat(-1878380952 + -1434917881))
        .id_0157(Float.intBitsToFloat(-1893175165 + -1394957844));
    private final Cls_575 Cls_617 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_1658 = new Cls_743(this.Cls_617, "Random");
    private final Cls_743 id_1659 = new Cls_743(this.Cls_617, "Theme");
    private final Cls_743 Cls_400 = new Cls_743(this.Cls_617, "Custom");
    private final Cls_208 id_1660 = new Cls_208(this, "Custom Color", this::id_1661)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(-539362981 ^ -1666778789),
                Float.intBitsToFloat(Integer.reverse(-864581507) ^ -43061709),
                Float.intBitsToFloat(Integer.reverse(-524048494) ^ 177914631),
                Float.intBitsToFloat(-1244960962 + -1917609790)
            )
        );
    private final Cls_019 id_1662 = new Cls_019(this, "Partic".concat("le Types")).id_0528(true);
    private final Cls_658 id_1663 = new Cls_658(this.id_1662, "Glow").id_0577();
    private final Cls_658 id_1664 = new Cls_658(this.id_1662, "Star");
    private final Cls_658 id_1665 = new Cls_658(this.id_1662, "Spark");
    private final Cls_658 id_1666 = new Cls_658(this.id_1662, "Bloom");
    private final Cls_658 id_1667 = new Cls_658(this.id_1662, "Snowflake");
    private final Cls_658 Cls_800 = new Cls_658(this.id_1662, "Heart");
    private final Cls_658 id_1668 = new Cls_658(this.id_1662, "Rhombus");
    private final class_2960 id_1669 = class_2960.method_60655("moondlc", "images/particles/glow.png");
    private final class_2960 id_1670 = class_2960.method_60655("moondlc", "images/particles/star.png");
    private final class_2960 id_1593 = class_2960.method_60655("moondlc", "images/particles/spark.png");
    private final class_2960 id_1304 = class_2960.method_60655("moondlc", "images/particles/bloom.png");
    private final class_2960 id_1671 = class_2960.method_60655("moondlc", "images/particle".concat("s/snowflake.png"));
    private final class_2960 id_1672 = class_2960.method_60655("moondlc", "images/particles/heart.png");
    private final class_2960 id_1673 = class_2960.method_60655("moondlc", "images/particles/rhombus.png");
    private final List id_1674 = Collections.synchronizedList(new ArrayList());
    private final Cls_255<Cls_261> id_1675 = this::id_0735;
    private final Cls_255<Cls_024> id_1676 = this::id_1677;
    private final Cls_255<Cls_657> id_1678 = this::id_1679;
    private static final int Cls_487 = 447858285;
    private static final int id_1680 = -2088322284;
    private static final int id_1681 = 410060358;
    private static final int id_1682 = -900759832;
    private static final int v0bsoam = -809419578;
    private static final int rqtqf9ubc = -1363923089;



    @Override
    public void nt() {
        int var1 = 914038260;
        var1 = Integer.rotateLeft(var1 * -112207629, 14) ^ 5303918;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -487672099;
        if ((var2 ^ var1) != -487672099) {
            int var10000 = (-728388823 ^ var1) - -890679564;
        }

        this.id_1674.clear();
    }

    @Override
    public void nc() {
        int var1 = Cls_272.id_0540(-273351402);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 2028858097;
        if ((var2 ^ var1) != 2028858097) {
            int var10000 = Integer.rotateRight(-1755768857 ^ var1, 5) - 1478984756;
        }

        this.id_1674.clear();
    }

    private static int id_1683(int var0, int var1) {
        int var2 = Cls_272.id_0540(1735177932);
        var2 = Integer.rotateRight(var0 ^ var2, 23);
        int var3 = var2 ^ -1822038562;
        if ((var3 ^ var2) != -1822038562) {
            int var10000 = (Integer.rotateRight(-200715502 ^ var2, 17) + -1853968791) * -200715501;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_1684(String var0, Object var1) {
        int var2 = Cls_272.id_0540(1292141859);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 23);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1479293903;
        if ((var3 ^ var2) != 1479293903) {
            int var10000 = Integer.rotateLeft(354991852 ^ var2, 5) - -1806910001;
        }

        return var0.equals(var1);
    }

    private void id_1685(class_287 var1, class_4587 var2, Cls_497 var3, class_243 var4, float var5, float var6, float var7, long var8) {
        float var10 = var3.Cls_289(var8);
        if (!(var10 <= 0.01F)) {
            class_243 var11 = var3.id_0891(var7).method_1020(var4);
            float var12 = 0.75F + var3.id_1686(var8) * 0.45F;
            float var13 = this.id_1655.id_0175() * var12;
            int var14 = this.Cls_086(var3);
            this.id_1687(var1, var2, var11, var5, var6, var13 * 0.92F, this.id_1083(var14, var10 * 0.08F));
            this.id_1687(var1, var2, var11, var5, var6, var13 * 0.62F, this.id_1083(var14, var10 * 0.88F));
            this.id_1687(var1, var2, var11, var5, var6, var13 * 0.18F, this.id_1083(16777215, var10 * 0.18F));
        }
    }

    private void id_1687(class_287 var1, class_4587 var2, class_243 var3, float var4, float var5, float var6, int var7) {
        float var8 = (var7 >> 16 & 0xFF) / 255.0F;
        float var9 = (var7 >> 8 & 0xFF) / 255.0F;
        float var10 = (var7 & 0xFF) / 255.0F;
        float var11 = (var7 >> 24 & 0xFF) / 255.0F;
        var2.method_22903();
        var2.method_22904(var3.field_1352, var3.field_1351, var3.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(var4));
        var2.method_22907(class_7833.field_40714.rotationDegrees(var5));
        Matrix4f var12 = var2.method_23760().method_23761();
        var1.method_22918(var12, -var6, var6, 0.0F).method_22913(0.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var1.method_22918(var12, var6, var6, 0.0F).method_22913(1.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var1.method_22918(var12, var6, -var6, 0.0F).method_22913(1.0F, 0.0F).method_22915(var8, var9, var10, var11);
        var1.method_22918(var12, -var6, -var6, 0.0F).method_22913(0.0F, 0.0F).method_22915(var8, var9, var10, var11);
        var2.method_22909();
    }

    private Color NoSlowModule() {
        int var2 = -524172402;
        var2 = Integer.rotateLeft(var2 * 1918534599, 26) ^ -1824321275;
        int var3 = var2 ^ -689819951;
        if ((var3 ^ var2) != -689819951) {
            int var10000 = (908324191 ^ var2) + 657428912;
        }

        ThreadLocalRandom var1 = ThreadLocalRandom.current();
        return Color.getHSBColor(
            var1.nextFloat(),
            (float)var1.nextDouble(
                Double.longBitsToDouble(-5680730199483934820L ^ -8157480416473897809L), Double.longBitsToDouble(-6842250479490569045L ^ -6997161059709515059L)
            ),
            1.0F
        );
    }

    private static double id_1688(ThreadLocalRandom var0, double var1, double var3) {
        int var5 = Cls_272.id_0540(1637118402);
        var5 = (int)Double.doubleToLongBits(var3) ^ var5;
        int var6 = var5 ^ 1058905017;
        if ((var6 ^ var5) != 1058905017) {
            int var10000 = (Integer.rotateRight(1586096763 ^ var5, 14) + 1997603872) * 1586096763;
        }

        return var0.nextDouble(var1, var3);
    }

    private static boolean id_1689(Cls_658 var0) {
        int var1 = Cls_272.id_0540(-993056373);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -190478360;
        if ((var2 ^ var1) != -190478360) {
            int var10000 = Integer.rotateRight(812297827 ^ var1, 9) + -515326664;
        }

        return var0.id_0525();
    }

    private static CallSite id_1690(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1403043285;
            var15 = Integer.rotateLeft(var15 * 823470337, 18) ^ -335306675;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ 1652013118;
            if ((var16 ^ var15) != 1652013118) {
                int var10000 = (-836175339 ^ var15) + -1187752410;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1681 ^ var1.hashCode() ^ var5 + id_1682 ^ var8 * 524917929 ^ id_1681, 5) ^ id_1682);
            }

            String[] var9 = id_1691(new String(var7));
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

    private boolean id_1661() {
        int var1 = 1139908897;
        var1 = Integer.rotateLeft(var1 * -524205153, 27) ^ 1009548576;
        int var2 = var1 ^ 226333844;
        if ((var2 ^ var1) != 226333844) {
            int var10000 = (1317811637 ^ var1) + -326295627;
        }

        return !this.Cls_400.id_0328();
    }

    private void id_1692() {
        if (mc.field_1687 != null && mc.field_1724 != null) {
            long var1 = Math.max(1L, Math.round(this.id_1656.id_0175() * 1000.0F));
            class_243 var3 = mc.field_1724.method_19538();
            synchronized (this.id_1674) {
                Iterator var5 = this.id_1674.iterator();

                while (var5.hasNext()) {
                    Cls_497 var6 = (Cls_497)var5.next();
                    if (var6.id_1693(this.id_1657.id_0175(), var1, var3)) {
                        var5.remove();
                    }
                }
            }
        } else {
            this.id_1674.clear();
        }
    }

    public void id_1694(class_1297 var1) {
        int var8 = -847907289;
        var8 = Integer.rotateLeft(var8 * -1057187375, 10) ^ 26933476;
        var8 = System.identityHashCode(this) ^ var8;
        int var9 = var8 ^ 877687419;
        if ((var9 ^ var8) != 877687419) {
            int var10000 = (-114981796 ^ var8) + 1006434168;
        }

        ThreadLocalRandom var2 = ThreadLocalRandom.current();
        float var3 = this.Cls_008.id_0175();
        List var4 = id_1695(this);
        synchronized (this.id_1674) {
            for (int var6 = 0; var6 < (int)this.id_1654.id_0175(); var6++) {
                this.id_1674
                    .add(
                        new Cls_497(
                            new class_243(var1.method_23317(), var1.method_23318() + var2.nextDouble(0.0, var1.method_17682()), var1.method_23321()),
                            new class_243(
                                var2.nextDouble(-var3, var3),
                                id_1688(
                                    var2,
                                    -var3 * Double.longBitsToDouble(600576308685452984L ^ 4016556626045974200L),
                                    var3 * id_1696(7893809318576435557L ^ 5923896354361518335L)
                                ),
                                var2.nextDouble(-var3, var3)
                            ),
                            this.id_1674.size(),
                            this.NoSlowModule().getRGB(),
                            id_1697(this, (String)var4.get(var2.nextInt(var4.size())))
                        )
                    );
            }
        }
    }

    private void id_1677(Cls_024 var1) {
        int var2 = -1192782513;
        var2 = Integer.rotateLeft(var2 * 1404962523, 5) ^ -591789779;
        int var3 = var2 ^ 98461281;
        if ((var3 ^ var2) != 98461281) {
            int var10000 = (-1120275666 ^ var2) - 701201060;
        }

        this.id_1692();
    }

    private static List<Cls_497> id_1698(class_2960 var0) {
        return new ArrayList();
    }

    private int Cls_086(Cls_497 var1) {
        int var2 = 0;
        int var5 = 0;
        int var3 = 659344226;
        var3 = Integer.rotateLeft(var3 * 443337063, 12) ^ -1504219159;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082) + -1213805991 - -1213805991;

        while (true) {
            var5 = Integer.reverse(var4) ^ var3 ^ -2019319082;
            switch (var5 & 7) {
                case 0:
                default:
                    break;
                case 1:
                    if (var5 == 502357897) {
                        int var87 = (Integer.rotateLeft(661462292 ^ var3, 7) - -896260953) * 661462293;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -104835786 ^ -2019319082)));
                        var87 = Integer.rotateRight(-655712606 ^ var3, 14) + 1220990169;
                        var87 = (int)(5521191459855709063L ^ var3 ^ -7948176530152540945L);
                        var4 = (int)(Integer.reverse(var3 ^ -149844780 ^ -2019319082) ^ -3975372305792881875L ^ -3975372305792881875L);
                        var5--;
                        continue;
                    }

                    if (var5 == 331910793) {
                        return var2;
                    }

                    int var83 = Integer.rotateRight(1662927630 ^ var3, 15) - 84393453;
                    if (var5 == 1608130497) {
                        var83 = (Integer.rotateLeft(1516450013 ^ var3, 14) - -161445378) * 1516450013;
                        var83 = (int)(-7434986824233850033L ^ var3 ^ -4562002274066850702L);
                        var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082);
                        var83 = Integer.rotateRight(1822574082 ^ var3, 16) + 738466169;
                        var5++;
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == -868372390) {
                        int var81 = (Integer.rotateLeft(-1445976619 ^ var3, 8) - -1802357754) * -1445976619;
                        var81 = (int)(7737900938992872271L ^ var3 ^ -1540086924101190892L);
                        if (this.Cls_400.id_0328()) {
                            try {
                                var5 += 2;
                                if ((3815356060226489641L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = Integer.reverse(var3 ^ -1170281764 ^ -2019319082) ^ -1949979555 ^ -1949979555;
                            } catch (IllegalStateException var10) {
                                var4 = Integer.reverse(var3 ^ -1170281764 ^ -2019319082);
                            }

                            var5 += 4;
                        } else {
                            try {
                                var5 -= 3;
                                if ((-4395625226665060881L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = Integer.reverse(var3 ^ -1761217131 ^ -2019319082) + -1308702317 - -1308702317;
                            } catch (UnsupportedOperationException var9) {
                                var4 = Integer.reverse(var3 ^ -1761217131 ^ -2019319082) ^ 1431156823 ^ 1431156823;
                            }
                        }
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == 1883163075) {
                        int var78 = Integer.rotateRight(-285944886 ^ var3, 16) + -201112399;
                        var4 = (int)(Integer.reverse(var3 ^ 34157604 ^ -2019319082) ^ -5320508137314549922L ^ -5320508137314549922L);
                        var78 = Integer.rotateLeft(-1999166935 ^ var3, 4) + -1771388366;
                        var78 = (int)(5360844949649943375L ^ var3 ^ -1920641092614014694L);
                        var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082) ^ 2085126168 ^ 2085126168;
                        var5 += 2;
                        continue;
                    }

                    if (var5 == -887873285) {
                        int var76 = (Integer.rotateRight(-210555630 ^ var3, 17) + 2135954537) * -210555629;
                        var4 = (int)(Integer.reverse(var3 ^ -2097024268 ^ -2019319082) ^ -8260923502400440279L ^ -8260923502400440279L);
                        var76 = Integer.rotateRight(-1884795485 ^ var3, 4) + 1774126584;

                        try {
                            if ((7064282977949758735L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (int)(Integer.reverse(var3 ^ -149844780 ^ -2019319082) ^ -4477585031539350245L ^ -4477585031539350245L);
                        } catch (IllegalStateException var8) {
                            var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082);
                        }

                        var5++;
                        continue;
                    }

                    int var70 = Integer.rotateRight(-63809722 ^ var3, 18) - -1904856907;
                    if (var5 == -857763469) {
                        var70 = (Integer.rotateLeft(1719232764 ^ var3, 15) - 1829852607) * 1719232765;

                        try {
                            var5 -= 2;
                            if ((-2729888843188854439L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082) ^ 401519077 ^ 401519077;
                        } catch (IllegalArgumentException var7) {
                            var4 = (int)(Integer.reverse(var3 ^ -149844780 ^ -2019319082) ^ 4884979130533510890L ^ 4884979130533510890L);
                        }
                        continue;
                    }

                    if (var5 == 1121018891) {
                        var70 = Integer.rotateLeft(-1853922903 ^ var3, 5) + -1563790670;
                        var70 = (int)(6038710910604077903L ^ var3 ^ 7086558162126965322L);
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1291971898 ^ -2019319082)));
                        var70 = Integer.rotateLeft(-471832344 ^ var3, 15) + -1668656301;
                        var4 = Integer.reverse(var3 ^ 319289554 ^ -2019319082);
                        var70 = Integer.rotateRight(-2048217341 ^ var3, 3) + 1003016344;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -149844780 ^ -2019319082)));
                        var5 += 2;
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == -1170281764) {
                        int var67 = (Integer.rotateLeft(533397073 ^ var3, 6) + -571315446) * 533397073;
                        var67 = (int)(-2488150368667243697L ^ var3 ^ 6748788190074115873L);
                        var2 = id_1699(this.id_1660).Cls_623();
                        var67 = (int)(5410054805609029078L ^ var3 ^ 4408430035859094521L);
                        var4 = Integer.reverse(var3 ^ 331910793 ^ -2019319082) ^ -222143201 ^ -222143201;
                        var5 += 3;
                        continue;
                    }

                    if (var5 == -149844780) {
                        int var64 = Integer.rotateLeft(-138575347 ^ var3, 17) - 72376014;
                        var64 = (int)(3823323193999158095L ^ var3 ^ -6552593309364533297L);
                        if (id_1700(this.id_1659)) {
                            try {
                                var5 += 4;
                                if ((-593529607169779415L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = Integer.reverse(var3 ^ -1149887290 ^ -2019319082) ^ -46462392 ^ -46462392;
                            } catch (ArithmeticException var11) {
                                var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -1149887290 ^ -2019319082)));
                            }
                        } else {
                            var4 = Integer.reverse(var3 ^ 1435852023 ^ -2019319082) ^ 639614495 ^ 639614495;
                            var64 = (Integer.rotateRight(586752570 ^ var3, 7) + 1082704961) * 586752571;
                            var4 = Integer.reverse(var3 ^ -868372390 ^ -2019319082);
                            var5 -= 3;
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == -1761217131) {
                        int var62 = Integer.rotateLeft(576738208 ^ var3, 7) + 772259739;
                        var2 = var1.id_1701;
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 331910793 ^ -2019319082)));
                        var62 = (Integer.rotateRight(-47721741 ^ var3, 18) + -1406129496) * -47721741;
                        continue;
                    }

                    if (var5 == 1867314525) {
                        int var59 = Integer.rotateLeft(-755737812 ^ var3, 13) - -1879791217;
                        var59 = (int)(-587371938274648295L ^ var3 ^ -8801207377910807965L);
                        var4 = Integer.reverse(var3 ^ -1463154925 ^ -2019319082) ^ -243862725 ^ -243862725;
                        var59 = (int)(6241558665765226227L ^ var3 ^ 892794469412307181L);
                        var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082);
                        var5--;
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == -1664117274) {
                        int var56 = (Integer.rotateRight(-212735050 ^ var3, 17) - 2068392517) * -212735049;
                        var4 = Integer.reverse(var3 ^ 637297870 ^ -2019319082) ^ -633023987 ^ -633023987;
                        var56 = Integer.rotateLeft(-975193043 ^ var3, 11) - -92968786;
                        var56 = (int)(535103791323999055L ^ var3 ^ -2787584020882808053L);

                        try {
                            var5 += 2;
                            if ((-4499770770527802177L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082) ^ 245692598 ^ 245692598;
                        } catch (IllegalStateException var6) {
                            var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082) + 1861886597 - 1861886597;
                        }

                        var5 -= 2;
                        continue;
                    }

                    if (var5 == -1149887290) {
                        int var53 = (Integer.rotateLeft(-1171431695 ^ var3, 10) + -1881399702) * -1171431695;
                        var53 = (int)(8691930565480606543L ^ var3 ^ 2083058976118365422L);
                        var2 = id_1702(id_1703());
                        var4 = (int)(Integer.reverse(var3 ^ 331910793 ^ -2019319082) ^ 607583806832772799L ^ 607583806832772799L);
                        var53 = Integer.rotateRight(-389519509 ^ var3, 16) + 883041584;
                        var5 -= 5;
                        continue;
                    }

                    int var50 = (Integer.rotateRight(1884336574 ^ var3, 17) - -1641863875) * 1884336575;
                    if (var5 == 285327806) {
                        var50 = (Integer.rotateLeft(1306970973 ^ var3, 12) - 1934638974) * 1306970973;
                        var50 = (int)(-8118752764582630577L ^ var3 ^ 4012851416446579577L);
                        var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082) + -1819967517 - -1819967517;
                        var5 -= 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == 614305847) {
                        int var46 = (Integer.rotateLeft(1109894037 ^ var3, 11) - 120221254) * 1109894037;
                        var46 = (int)(-9181417249450955953L ^ var3 ^ -1864346097271919365L);
                        var4 = Integer.reverse(var3 ^ 1799521152 ^ -2019319082) + -1830870784 - -1830870784;
                        var46 = (Integer.rotateLeft(-765011875 ^ var3, 13) - 2127680126) * -765011875;
                        var46 = (int)(1212724355026709327L ^ var3 ^ 1274662843005373561L);
                        var4 = (int)(Integer.reverse(var3 ^ -149844780 ^ -2019319082) ^ 5600001224389568730L ^ 5600001224389568730L);
                        var5 += 2;
                        continue;
                    }

                    if (var5 == -1433917161) {
                        int var44 = Integer.rotateLeft(1613954857 ^ var3, 15) + -1433762510;
                        var44 = (int)(-6737295895536800945L ^ var3 ^ 6870385380013172945L);
                        var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082) ^ 1770476481 ^ 1770476481;
                        continue;
                    }

                    if (var5 == -260424489) {
                        int var10000 = (Integer.rotateLeft(1096236829 ^ var3, 11) - -303152194) * 1096236829;
                        var10000 = (int)(-8942581917781005489L ^ var3 ^ -2364245655910045158L);
                        var10000 = (int)(-7580771616651333201L ^ var3 ^ -7083325521601724346L);
                        var4 = Integer.reverse(var3 ^ -149844780 ^ -2019319082) + -447587385 - -447587385;
                        var5 += 3;
                        continue;
                    }
            }

            int var90 = (Integer.rotateLeft(-2048750083 ^ var3, 3) - 986501342) * -2048750083;
            var90 = (int)(5138646483038694223L ^ var3 ^ -4976333439784901775L);
            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -149844780 ^ -2019319082)));
        }
    }

    private void id_0735(Cls_261 var1) {
        int var4 = -1804036844;
        var4 = Integer.rotateLeft(var4 * 1547263403, 5) ^ -1588965448;
        int var5 = var4 ^ 1207333068;
        if ((var5 ^ var4) != 1207333068) {
            int var10000 = (-745609768 ^ var4) + 513308683;
        }

        if (var1.id_1704() instanceof class_2663 var2) {
            if (var2.method_11470() == (Integer.reverse(-1422442506) ^ 1878846710)) {
                mc.execute(() -> this.id_1705(var2));
            }
        }
    }

    private void id_1679(Cls_657 var1) {
        int var2 = 1002576983;
        var2 = Integer.rotateLeft(var2 * 1441752261, 5) ^ -1948944842;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -73490262;
        if ((var3 ^ var2) != -73490262) {
            int var10000 = (-1067664131 ^ var2) + -64728824;
        }

        this.id_1706(var1.id_0335(), var1.id_0333());
    }

    private void id_1706(class_4587 var1, float var2) {
        if (mc.field_1773 != null) {
            ArrayList<Cls_497> var3;
            synchronized (this.id_1674) {
                if (this.id_1674.isEmpty()) {
                    return;
                }

                var3 = new ArrayList<Cls_497>(this.id_1674);
            }

            class_4184 var17 = mc.field_1773.method_19418();
            class_243 var5 = var17.method_19326();
            float var6 = -var17.method_19330();
            float var7 = var17.method_19329();
            long var8 = Math.max(1L, Math.round(this.id_1656.id_0175() * 1000.0F));
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(class_10142.field_53880);
            LinkedHashMap<class_2960, List<Cls_497>> var10 = new LinkedHashMap<>();

            for (Cls_497 var12 : var3) {
                var10.computeIfAbsent(var12.id_1707, TotemParticleModule::id_1698).add(var12);
            }

            for (Entry<class_2960, List<Cls_497>> var19 : var10.entrySet()) {
                RenderSystem.setShaderTexture(0, var19.getKey());
                class_287 var13 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                for (Cls_497 var15 : var19.getValue()) {
                    this.id_1685(var13, var1, var15, var5, var6, var7, var2, var8);
                }

                class_9801 var20 = var13.method_60794();
                if (var20 != null) {
                    class_286.method_43433(var20);
                }
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private int id_1083(int var1, float var2) {
        int var4 = -396009736;
        var4 = Integer.rotateLeft(var4 * 220311963, 12) ^ 1320909559;
        var4 = Float.floatToIntBits(var2) ^ var4;
        int var5 = var4 ^ -362706463;
        if ((var5 ^ var4) != -362706463) {
            int var10000 = (33871641 ^ var4) - 439488318;
        }

        int var3 = class_3532.method_15340(Math.round(var2 * Float.intBitsToFloat(1518076778 ^ 419627882)), 0, Integer.rotateLeft(10008649 ^ 10012617, 25));
        return var3 << -336088792 + 336088816 | var1 & 951353980 - 934576765;
    }

    private class_2960 id_1708(String var1) {
        int var4 = -1963116847;
        var4 = Integer.rotateLeft(var4 * -1039304539, 6) ^ -1319598862;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 7);
        int var5 = var4 ^ -1318144523;
        if ((var5 ^ var4) != -1318144523) {
            int var10000 = (999523108 ^ var4) + -1025875073;
        }

        String var2 = var1;
        byte var3 = -1;
        switch (var2.hashCode()) {
            case -1450821812:
                if (var2.equals("Rhombus")) {
                    var3 = 5;
                }
                break;
            case 2587250:
                if (var2.equals("Star")) {
                    var3 = 0;
                }
                break;
            case 64280035:
                if (id_1684(var2, "Bloom")) {
                    var3 = 2;
                }
                break;
            case 69599270:
                if (var2.equals("Heart")) {
                    var3 = 4;
                }
                break;
            case 80085693:
                if (var2.equals("Spark")) {
                    var3 = 1;
                }
                break;
            case 1973786418:
                if (var2.equals("Snowflake")) {
                    var3 = 3;
                }
        }
        return switch (var3) {
            case 0 -> this.id_1670;
            case 1 -> this.id_1593;
            case 2 -> this.id_1304;
            case 3 -> this.id_1671;
            case 4 -> this.id_1672;
            case 5 -> this.id_1673;
            default -> this.id_1669;
        };
    }

    private List Cls_481() {
        int var2 = Cls_272.id_0540(-764566999);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1797692352;
        if ((var3 ^ var2) != -1797692352) {
            int var10000 = Integer.rotateLeft(1186252393 ^ var2, 11) + -1807637006;
            var10000 = (int)(-8933338100187993265L ^ var2 ^ 3303534475135722973L);
        }

        ArrayList var1 = new ArrayList();
        if (this.id_1663.id_0525()) {
            var1.add("Glow");
        }

        if (this.id_1664.id_0525()) {
            var1.add(
                id_1709(
                    "ë´»\uf40dâ¼«æ˜©",
                    Integer.rotateLeft(-546618761 ^ 1456799187, 19),
                    id_1683(1196507878 ^ -2041993346, 14),
                    Integer.rotateLeft(-1483797316 ^ 1383161253, 19)
                )
            );
        }

        if (id_1689(this.id_1665)) {
            var1.add("Spark");
        }

        if (id_1710(this.id_1666)) {
            var1.add("Bloom");
        }

        if (this.id_1667.id_0525()) {
            var1.add("Snowflake");
        }

        if (id_1711(this.Cls_800)) {
            var1.add("Heart");
        }

        if (this.id_1668.id_0525()) {
            var1.add("Rhombus");
        }

        return var1.isEmpty() ? List.of("Glow") : var1;
    }

    private static double id_1696(long var0) {
        int var2 = 2143729111;
        var2 = Integer.rotateLeft(var2 * 2021250991, 26) ^ 1075284012;
        var2 = Integer.rotateLeft((int)var0 ^ var2, 14);
        int var3 = var2 ^ -1150819396;
        if ((var3 ^ var2) != -1150819396) {
            int var10000 = (-996059541 ^ var2) - -830120002;
        }

        return Double.longBitsToDouble(var0);
    }

    private static boolean id_1700(Cls_743 var0) {
        int var1 = 855657549;
        var1 = Integer.rotateLeft(var1 * 8114801, 3) ^ 1764072246;
        int var2 = var1 ^ -1486055503;
        if ((var2 ^ var1) != -1486055503) {
            int var10000 = (-1804805124 ^ var1) - 1753074867;
        }

        return var0.id_0328();
    }

    private static String id_1709(String var0, int var1, int var2, int var3) {
        int var6 = Cls_272.id_0540(343794750);
        var6 = var1 ^ var6;
        var6 = var2 ^ var6;
        int var7 = var6 ^ 1597017602;
        if ((var7 ^ var6) != 1597017602) {
            int var10000 = (Integer.rotateLeft(1263364668 ^ var6, 12) - 582843519) * 1263364669;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 505800071 ^ var2 ^ var5 * -316390215 ^ Cls_487, 22) ^ id_1680);
        }

        return new String(var4);
    }

    private static Cls_349 id_1699(Cls_208 var0) {
        int var1 = Cls_272.id_0540(-853836801);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1535957034;
        if ((var2 ^ var1) != -1535957034) {
            int var10000 = Integer.rotateLeft(1768447017 ^ var1, 16) + -939472846;
            var10000 = (int)(-6063267779919418545L ^ var1 ^ 1826353797358221924L);
        }

        return var0.id_0337();
    }

    private static String id_1712(String var0, int var1, int var2, int var3) {
        int var4 = 319804222;
        var4 = Integer.rotateLeft(var4 * -1769968581, 9) ^ 1518247936;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 780409255;
        if ((var5 ^ var4) != 780409255) {
            int var10000 = (1032571545 ^ var4) - -1708634366;
        }

        return id_1709(var0, var1, var2, var3);
    }

    private static String[] id_1691(String var0) {
        int var5 = -1560518403;
        var5 = Integer.rotateLeft(var5 * 1489949345, 11) ^ -803449274;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -690498926;
        if ((var6 ^ var5) != -690498926) {
            int var10000 = (1949020783 ^ var5) + -1785728091;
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

    private static Cls_349 id_1703() {
        int var0 = -1863533145;
        var0 = Integer.rotateLeft(var0 * -1818629505, 6) ^ 63225533;
        int var1 = var0 ^ -1480280125;
        if ((var1 ^ var0) != -1480280125) {
            int var10000 = (925370980 ^ var0) + 2031811764;
        }

        return Cls_312.AutoToolModule();
    }

    private static boolean id_1711(Cls_658 var0) {
        int var1 = 558612964;
        var1 = Integer.rotateLeft(var1 * 1791991641, 20) ^ -51769919;
        int var2 = var1 ^ 478725959;
        if ((var2 ^ var1) != 478725959) {
            int var10000 = (1036191395 ^ var1) - 570251674;
        }

        return var0.id_0525();
    }

    private static String id_1713(String var0, int var1, int var2, int var3) {
        int var4 = -1206663745;
        var4 = Integer.rotateLeft(var4 * 105743133, 19) ^ -175633908;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 20);
        int var5 = var4 ^ 1969832423;
        if ((var5 ^ var4) != 1969832423) {
            int var10000 = (-847608744 ^ var4) + 402119266;
        }

        return id_1709(var0, var1, var2, var3);
    }

    private static class_2960 id_1697(TotemParticleModule var0, String var1) {
        int var2 = Cls_272.id_0540(-233178294);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -2004030320;
        if ((var3 ^ var2) != -2004030320) {
            int var10000 = (Integer.rotateRight(2056591322 ^ var2, 18) + -596933983) * 2056591323;
        }

        return var0.id_1708(var1);
    }

    private static boolean id_1710(Cls_658 var0) {
        int var1 = 770845878;
        var1 = Integer.rotateLeft(var1 * -2146564783, 9) ^ 1899047719;
        int var2 = var1 ^ 772676522;
        if ((var2 ^ var1) != 772676522) {
            int var10000 = (66860828 ^ var1) - -2143947429;
        }

        return var0.id_0525();
    }

    private static int id_1702(Cls_349 var0) {
        int var1 = 1561203650;
        var1 = Integer.rotateLeft(var1 * 1950276121, 10) ^ 1855671816;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 289593139;
        if ((var2 ^ var1) != 289593139) {
            int var10000 = (1280099569 ^ var1) - 997946113;
        }

        return var0.Cls_623();
    }

    private static String id_1714(String var0, int var1, int var2, int var3) {
        int var4 = Cls_272.id_0540(-336391035);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 27);
        int var5 = var4 ^ 2062993824;
        if ((var5 ^ var4) != 2062993824) {
            int var10000 = Integer.rotateLeft(-1861886683 ^ var4, 5) - -1810667850;
            var10000 = (int)(6032416773470743375L ^ var4 ^ 1963713585993026239L);
        }

        return id_1709(var0, var1, var2, var3);
    }

    private static List id_1695(TotemParticleModule var0) {
        int var1 = Cls_272.id_0540(672673128);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ -1805603853;
        if ((var2 ^ var1) != -1805603853) {
            int var10000 = (Integer.rotateRight(-1132951909 ^ var1, 10) + -688526336) * -1132951909;
        }

        return var0.Cls_481();
    }

    private void id_1705(class_2663 var1) {
        int var3 = 531027945;
        var3 = Integer.rotateLeft(var3 * 702051441, 26) ^ 1314020463;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 7);
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 2);
        int var4 = var3 ^ -997731743;
        if ((var4 ^ var3) != -997731743) {
            int var10000 = (-618592888 ^ var3) + -1324833532;
        }

        if (mc.field_1687 != null) {
            class_1297 var2 = var1.method_11469(mc.field_1687);
            if (var2 != null) {
                this.id_1694(var2);
            }
        }
    }

    private static CallSite ksjsthwebwtr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ v0bsoam ^ var1.hashCode() ^ var5 + rqtqf9ubc ^ var8 * -1885556653 ^ v0bsoam, 14) ^ rqtqf9ubc
                );
            }

            String[] var9 = mvr6rflof1uu(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] mvr6rflof1uu(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
