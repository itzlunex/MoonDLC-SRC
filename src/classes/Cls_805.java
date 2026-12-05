package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_5944;
import net.minecraft.class_630;
import net.minecraft.class_6367;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class Cls_805 {
    private static class_10156 id_11399 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/mirror"), class_290.field_1575).id_10025;
    private static class_10156 id_9765 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/liquid"), class_290.field_1575).id_10025;
    private static class_10156 id_11400 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/glass"), class_290.field_1575).id_10025;
    private static class_10156 id_6457 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/smoke"), class_290.field_1575).id_10025;
    private static Map id_8473 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Map id_11401 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Field id_11361;
    private static Field id_0519;
    public class_6367 id_11402;
    public long id_8873 = 5171981257507161621L ^ -4051390779347614187L;
    private static final int id_11403 = -1028137353;
    private static final int id_0951 = 260209363;
    private static final int id_3961 = 210116343;
    private static final int id_2954 = -593140532;
    private static final int pg0dbs6lju = -1924043886;
    private static final int b8wx67i4r86h = -241013699;

    public Cls_805() {
    }



    private static int id_10354(int var0, int var1) {
        int var2 = 469757971;
        var2 = Integer.rotateLeft(var2 * 206415173, 16) ^ 707980440;
        int var3 = var2 ^ 1900653486;
        if ((var3 ^ var2) != 1900653486) {
            int var10000 = (1790335933 ^ var2) + -80956575;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static class_284 id_2821(class_5944 var0, String var1) {
        int var2 = -2059176821;
        var2 = Integer.rotateLeft(var2 * -740621845, 17) ^ -442898274;
        int var3 = var2 ^ -1450380535;
        if ((var3 ^ var2) != -1450380535) {
            int var10000 = (751798146 ^ var2) + 574117767;
        }

        return var0.method_34582(var1);
    }

    private static class_284 id_7324(class_5944 var0, String var1) {
        int var2 = 1120566843;
        var2 = Integer.rotateLeft(var2 * 1420167089, 23) ^ -2005169154;
        int var3 = var2 ^ -627666832;
        if ((var3 ^ var2) != -627666832) {
            int var10000 = (-1738740149 ^ var2) + -1898114746;
        }

        return var0.method_34582(var1);
    }

    public void id_8792(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, int var9, Cls_349 var10, Cls_833 var11) {
        if (this.id_11402 != null && var9 > 0) {
            class_310 var12 = class_310.method_1551();
            if (var12.method_1561().field_4686 != null) {
                class_243 var13 = var12.method_1561().field_4686.method_19326();
                Cls_243 var14 = this.Cls_081(var1, var2, var3, var4, var13);
                Cls_243 var15 = this.Cls_081(var1, var2, var3, var7, var13);
                Cls_243 var16 = this.Cls_081(var1, var2, var6, var4, var13);
                Cls_243 var17 = this.Cls_081(var1, var2, var6, var7, var13);
                Cls_243 var18 = this.Cls_081(var1, var5, var3, var4, var13);
                Cls_243 var19 = this.Cls_081(var1, var5, var3, var7, var13);
                Cls_243 var20 = this.Cls_081(var1, var5, var6, var4, var13);
                Cls_243 var21 = this.Cls_081(var1, var5, var6, var7, var13);
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.enableCull();
                if (!var8) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthFunc(515);
                }

                GL11.glEnable(32823);
                GL11.glPolygonOffset(-1.2F, -1.2F);
                RenderSystem.depthMask(false);
                RenderSystem.setShaderTexture(0, this.id_11402.method_30277());
                class_5944 var22 = RenderSystem.setShader(this.id_10305(var11));
                this.id_11404(var22, var10, var11);
                class_287 var23 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                Matrix4f var24 = var1.method_23761();
                boolean var25 = false;
                var25 |= this.id_0466(var23, var24, var14, var18, var19, var15, var9);
                var25 |= this.id_0466(var23, var24, var16, var17, var21, var20, var9);
                var25 |= this.id_0466(var23, var24, var14, var16, var20, var18, var9);
                var25 |= this.id_0466(var23, var24, var15, var19, var21, var17, var9);
                var25 |= this.id_0466(var23, var24, var14, var15, var17, var16, var9);
                var25 |= this.id_0466(var23, var24, var18, var20, var21, var19, var9);
                if (var25) {
                    class_286.method_43433(var23.method_60800());
                } else {
                    class_9801 var26 = var23.method_60794();
                    if (var26 != null) {
                        var26.close();
                    }
                }

                RenderSystem.depthMask(true);
                GL11.glDisable(32823);
                GL11.glPolygonOffset(0.0F, 0.0F);
                if (var8) {
                    RenderSystem.depthFunc(515);
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private static String Cls_078(String var0, int var1, int var2, int var3) {
        int var4 = 448361396;
        var4 = Integer.rotateLeft(var4 * 870240673, 5) ^ -1934594450;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -892166190;
        if ((var5 ^ var4) != -892166190) {
            int var10000 = (-798233498 ^ var4) - -1804096953;
        }

        return Cls_268(var0, var1, var2, var3);
    }

    private static String id_0864(String var0, int var1, int var2, int var3) {
        int var4 = 1886878169;
        var4 = Integer.rotateLeft(var4 * -24460149, 22) ^ -1651538147;
        var4 = Integer.rotateLeft(var1 ^ var4, 17);
        var4 = var3 ^ var4;
        int var5 = var4 ^ -1091785474;
        if ((var5 ^ var4) != -1091785474) {
            int var10000 = (-828648153 ^ var4) - -880844297;
        }

        return Cls_268(var0, var1, var2, var3);
    }

    private static String id_4808(String var0, int var1, int var2, int var3) {
        int var4 = -583658957;
        var4 = Integer.rotateLeft(var4 * -2052666917, 13) ^ 2054406876;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 6);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1603743718;
        if ((var5 ^ var4) != -1603743718) {
            int var10000 = (2103362089 ^ var4) + -1444568002;
        }

        return Cls_268(var0, var1, var2, var3);
    }

    public Cls_243 Cls_081(class_4665 var1, float var2, float var3, float var4, class_243 var5) {
        int var14 = id_5833.id_7034(1218981220);
        var14 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var14, 15);
        var14 = Integer.rotateRight(Float.floatToIntBits(var3) ^ var14, 25);
        int var15 = var14 ^ 1322642032;
        if ((var15 ^ var14) != 1322642032) {
            int var10000 = (Integer.rotateLeft(108906260 ^ var14, 3) - -845628761) * 108906261;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        Vector3f var6 = var1.method_23761().transformPosition(var2, var3, var4, new Vector3f());
        double var7 = var6.x + var5.field_1352;
        double var9 = var6.y + var5.field_1351;
        double var11 = var6.z + var5.field_1350;
        Vector2f var13 = Cls_047.id_0701(var7, var9, var11);
        return !this.id_8003(var13)
            ? new Cls_243(var2, var3, var4, this.id_11405(var2, var4), this.id_11406(var3), true)
            : new Cls_243(var2, var3, var4, this.id_3765(var13), this.Cls_793(var13), true);
    }

    public void id_8118(class_4587 var1, class_630 var2, int var3, int var4, boolean var5, float var6, float var7) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var8 = var1.method_23760();

            for (class_628 var10 : this.id_11407(var2)) {
                float var11 = var10.field_3645 / 16.0F - var7;
                float var12 = var10.field_3644 / 16.0F - var7;
                float var13 = var10.field_3643 / 16.0F - var7;
                float var14 = var10.field_3648 / 16.0F + var7;
                float var15 = var10.field_3647 / 16.0F + var7;
                float var16 = var10.field_3646 / 16.0F + var7;
                this.id_8648(var8, var11, var12, var13, var14, var15, var16, var3, var4, var5, var6);
            }

            for (class_630 var18 : this.Cls_556(var2)) {
                this.id_8118(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.method_22909();
        }
    }

    public class_10156 id_10305(Cls_833 var1) {
        try {
            int var2 = 1398068995;
            var2 = Integer.rotateLeft(var2 * -179023591, 5) ^ -1536789747;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 7);
            var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 11);
            int var3 = var2 ^ -1479044970;
            if ((var3 ^ var2) != -1479044970) {
                int var10000 = (-192723051 ^ var2) - 1503114212;
            }

            if ((721 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var1.id_11408()) {
            return id_9765;
        } else if (var1.id_11409()) {
            return id_11400;
        } else {
            return var1.id_10273() ? id_6457 : id_11399;
        }
    }

    private static float id_7436(Cls_349 var0) {
        int var1 = 1131933298;
        var1 = Integer.rotateLeft(var1 * 1710223201, 10) ^ -1563880656;
        int var2 = var1 ^ 1195470811;
        if ((var2 ^ var1) != 1195470811) {
            int var10000 = (70681001 ^ var1) - 1750174998;
        }

        return var0.id_0352();
    }

    private static String id_0548(String var0, int var1, int var2, int var3) {
        int var4 = 792718702;
        var4 = Integer.rotateLeft(var4 * -771086335, 11) ^ -1286012780;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 26);
        var4 = Integer.rotateLeft(var1 ^ var4, 22);
        int var5 = var4 ^ 1889949879;
        if ((var5 ^ var4) != 1889949879) {
            int var10000 = (1603909081 ^ var4) + 595683547;
        }

        return Cls_268(var0, var1, var2, var3);
    }

    private static class_284 id_0536(class_5944 var0, String var1) {
        int var2 = id_5833.id_7034(1947162374);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 6);
        int var3 = var2 ^ 944646484;
        if ((var3 ^ var2) != 944646484) {
            int var10000 = (Integer.rotateRight(1279360594 ^ var2, 12) + 1078717225) * 1279360595;
        }

        return var0.method_34582(var1);
    }

    private static int id_7992(int var0) {
        int var1 = -249438867;
        var1 = Integer.rotateLeft(var1 * 425456645, 23) ^ 296419819;
        int var2 = var1 ^ 576823113;
        if ((var2 ^ var1) != 576823113) {
            int var10000 = (-750763484 ^ var1) + 553242225;
        }

        return Integer.reverse(var0);
    }

    public boolean id_8003(Vector2f var1) {
        int var2 = -31828984;
        var2 = Integer.rotateLeft(var2 * 1247346013, 8) ^ 1300996605;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 26);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1662912288;
        if ((var3 ^ var2) != -1662912288) {
            int var10000 = (1660660968 ^ var2) - 559519102;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.x != Float.intBitsToFloat(-342297394 - 1813574863)
                && var1.y != Float.intBitsToFloat(Integer.reverse(318651703) ^ -1815904073)
                && !Float.isNaN(var1.x)
                && !Float.isNaN(var1.y);
        }
    }

    private static void id_10069(class_284 var0, int var1) {
        int var2 = id_5833.id_7034(-1079533990);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -281131616;
        if ((var3 ^ var2) != -281131616) {
            int var10000 = (Integer.rotateRight(1352260602 ^ var2, 13) + -956349823) * 1352260603;
        }

        var0.method_35649(var1);
    }

    public void id_8741(class_4587 var1, class_591 var2, Cls_833 var3) {
        if (var3.id_7934()) {
            this.id_11410(var1, var2, var3);
        } else if (var3.id_11411()) {
            this.id_11412(var1, var2, var3);
        } else {
            if (var3.id_11413() || var3.id_11408() || var3.id_11409() || var3.id_10273()) {
                this.id_11414(var1, var2, var3);
            }
        }
    }

    public void id_10106() {
        int var3 = 0;
        int var1 = -698849948;
        var1 = Integer.rotateLeft(var1 * -1239852593, 17) ^ 883162949;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = Integer.rotateLeft(var1 ^ 1304152311, 4) ^ 1748501 ^ 1748501;

        while (true) {
            var3 = Integer.rotateRight(var2, 4) ^ var1;
            switch (var3 & 7) {
                case 1:
                    if (var3 == 45708121) {
                        int var70 = Integer.rotateLeft(1904000961 ^ var1, 17) + -1032267878;
                        var70 = (int)(-5490431121020359857L ^ var1 ^ -2411533451997427123L);
                        var2 = Integer.rotateLeft(var1 ^ 1304152311, 4);
                        var3 += 5;
                        continue;
                    }

                    if (var3 == 2009774937) {
                        int var67 = (Integer.rotateLeft(713037596 ^ var1, 8) - 702573471) * 713037597;
                        var2 = (int)(Integer.rotateLeft(var1 ^ -265013079, 4) ^ 7598300404521817762L ^ 7598300404521817762L);
                        var67 = (Integer.rotateLeft(1367800349 ^ var1, 13) - -474617666) * 1367800349;
                        var67 = (int)(-7839548554261238961L ^ var1 ^ 6138550440565443513L);

                        try {
                            if ((4310999973697961697L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = Integer.rotateLeft(var1 ^ 1304152311, 4) + 1347191993 - 1347191993;
                        } catch (ArithmeticException var5) {
                            var2 = (int)(Integer.rotateLeft(var1 ^ 1304152311, 4) ^ -5825355118470183366L ^ -5825355118470183366L);
                        }

                        var3++;
                        continue;
                    }

                    int var63 = Integer.rotateLeft(1101304357 ^ var1, 11) - -146058826;
                    var63 = (int)(-9000940730808210609L ^ var1 ^ -8844925519696188419L);
                    break;
                case 2:
                    if (var3 == 1804848298) {
                        int var62 = Integer.rotateRight(-503887770 ^ var1, 15) - 1632592789;

                        try {
                            var3 += 4;
                            if ((-3757477252699996973L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = Integer.rotateLeft(var1 ^ 1304152311, 4) + 62196149 - 62196149;
                        } catch (UnsupportedOperationException var8) {
                            var2 = Integer.rotateLeft(var1 ^ 1304152311, 4) ^ 2144087484 ^ 2144087484;
                        }

                        var3 += 4;
                        continue;
                    }

                    if (var3 == -1680541710) {
                        int var61 = Integer.rotateRight(2029861894 ^ var1, 18) - -1425546251;

                        try {
                            var3 += 2;
                            if ((7519835919487145437L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.rotateLeft(var1 ^ 1304152311, 4);
                        } catch (NoSuchElementException var7) {
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1304152311, 4)));
                        }

                        var3 -= 5;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == 1033820819) {
                        int var58 = Integer.rotateRight(517199498 ^ var1, 6) + -1073440271;
                        var2 = Integer.rotateLeft(var1 ^ 1788142403, 4) ^ 1937590314 ^ 1937590314;
                        var58 = (Integer.rotateLeft(-171966763 ^ var1, 17) - -962757882) * -171966763;
                        var58 = (int)(3966915804814175055L ^ var1 ^ 6674478796222612427L);

                        try {
                            var2 = Integer.rotateLeft(var1 ^ 1304152311, 4) ^ 1901605012 ^ 1901605012;
                        } catch (UnsupportedOperationException var6) {
                            var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1304152311, 4)));
                        }

                        var3 -= 3;
                        continue;
                    }

                    if (var3 == 213584971) {
                        int var54 = Integer.rotateLeft(-1355293083 ^ var1, 8) - 1008831862;
                        var54 = (int)(7891837445964360527L ^ var1 ^ 2143857571087873755L);
                        var2 = Integer.rotateLeft(var1 ^ -871454971, 4);
                        var54 = Integer.rotateRight(276099075 ^ var1, 5) + 42381208;
                        var2 = Integer.rotateLeft(var1 ^ 105135212, 4) ^ 786008646 ^ 786008646;
                        var54 = Integer.rotateLeft(-550706100 ^ var1, 14) - 181224559;
                        var2 = Integer.rotateLeft(var1 ^ 1304152311, 4) + 1919460820 - 1919460820;
                        continue;
                    }

                    int var51 = (Integer.rotateRight(873474231 ^ var1, 9) - 1381141860) * 873474231;
                    if (var3 == -1694735421) {
                        var51 = (Integer.rotateRight(398707387 ^ var1, 5) + -451728416) * 398707387;
                        var51 = (int)(-3142778343656187434L ^ var1 ^ -3887158872275024620L);
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1304152311, 4)));
                        var3++;
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == 509482964) {
                        int var46 = (Integer.rotateLeft(-1296905539 ^ var1, 9) - -1476121570) * -1296905539;
                        var46 = (int)(8070561033834785615L ^ var1 ^ 3778664235823353297L);
                        var2 = Integer.rotateLeft(var1 ^ -2106861567, 4) + 1489433360 - 1489433360;
                        var46 = Integer.rotateRight(566013379 ^ var1, 7) + 439790040;
                        var46 = (int)(-7134638653916807994L ^ var1 ^ -6155508392272423896L);
                        var2 = Integer.rotateLeft(var1 ^ 2006445245, 4);
                        var46 = (int)(-4082203639665823224L ^ var1 ^ -3483862648612314269L);
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1304152311, 4)));
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == 626422421) {
                        int var43 = Integer.rotateLeft(-16670591 ^ var1, 18) + -443543846;
                        var43 = (int)(4445913458429717327L ^ var1 ^ -2303447060940466505L);
                        var2 = Integer.rotateLeft(var1 ^ -1508177935, 4) ^ 2018575675 ^ 2018575675;
                        var43 = (Integer.rotateRight(565574742 ^ var1, 7) - 426192293) * 565574743;

                        try {
                            var3++;
                            if ((3487540387800792505L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = Integer.rotateLeft(var1 ^ 1304152311, 4) + -1518231491 - -1518231491;
                        } catch (ArithmeticException var9) {
                            var2 = Integer.rotateLeft(var1 ^ 1304152311, 4) + -1651409714 - -1651409714;
                        }

                        var3 -= 2;
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == -1154188098) {
                        int var41 = (Integer.rotateRight(-599955238 ^ var1, 14) + -1345498719) * -599955237;
                        var41 = (int)(-4535380770825366770L ^ var1 ^ -3233831845842243633L);
                        var2 = Integer.rotateLeft(var1 ^ 1304152311, 4) + 367207225 - 367207225;
                        var3 -= 3;
                        continue;
                    }

                    if (var3 == -1826627090) {
                        int var39 = Integer.rotateRight(-670555574 ^ var1, 14) + 760858161;
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -1361672095, 4)));
                        var39 = (Integer.rotateRight(-2101144301 ^ var1, 3) + -637719416) * -2101144301;
                        var2 = (int)(Integer.rotateLeft(var1 ^ 1304152311, 4) ^ -5697832979453826537L ^ -5697832979453826537L);
                        var3 -= 2;
                        continue;
                    }

                    if (var3 == 285079662) {
                        int var36 = (Integer.rotateLeft(1597259888 ^ var1, 14) + -1951306549) * 1597259889;
                        this.id_11402.method_1238();
                        this.id_11402 = null;
                        var36 = (int)(4943184549149177467L ^ var1 ^ -8277542675061594910L);
                        var2 = Integer.rotateLeft(var1 ^ -1032671711, 4) ^ -1798076437 ^ -1798076437;
                        var36 = (int)(-8631089272625884273L ^ var1 ^ -7970601313539408479L);
                        var2 = Integer.rotateLeft(var1 ^ 1950014198, 4) ^ -1934489726 ^ -1934489726;
                        var3++;
                        continue;
                    }

                    if (var3 == 1950014198) {
                        int var35 = (Integer.rotateLeft(-1076799972 ^ var1, 10) - 1052183711) * -1076799971;
                        this.id_8873 = 3358432403356577739L ^ -5864939633498198069L;
                        return;
                    }
                    break;
                case 7:
                    if (var3 == 1304152311) {
                        int var10000 = (Integer.rotateRight(2123629183 ^ var1, 18) - 1481239708) * 2123629183;
                        if (this.id_11402 == null) {
                            try {
                                var3 += 3;
                                if ((-2803212122586422639L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.rotateLeft(var1 ^ 1950014198, 4) + 1749495633 - 1749495633;
                            } catch (IllegalStateException var4) {
                                var2 = Integer.rotateLeft(var1 ^ 1950014198, 4) + 1156511231 - 1156511231;
                            }

                            var3 += 4;
                        } else {
                            try {
                                if ((-3541422067236791933L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.rotateLeft(var1 ^ 285079662, 4) + 928837349 - 928837349;
                            } catch (IllegalStateException var10) {
                                var2 = Integer.rotateLeft(var1 ^ 285079662, 4) + -1520389019 - -1520389019;
                            }

                            var3 += 4;
                        }
                        continue;
                    }
            }

            int var65 = (Integer.rotateLeft(728097209 ^ var1, 8) + 1169421474) * 728097209;
            var65 = (int)(-1596720113857008817L ^ var1 ^ 7095565361381670527L);
            var2 = (int)(Integer.rotateLeft(var1 ^ 1304152311, 4) ^ 4645399075353755618L ^ 4645399075353755618L);
        }
    }

    public boolean id_11272() {
        int var5 = 1771089706;
        var5 = Integer.rotateLeft(var5 * 189340475, 18) ^ 8489604;
        int var6 = var5 ^ 1250541753;
        if ((var6 ^ var5) != 1250541753) {
            int var10000 = (588869523 ^ var5) - -1892415422;
        }

        class_310 var1 = class_310.method_1551();
        class_276 var2 = var1.method_1522();
        if (var2 == null) {
            return false;
        }

        long var3 = this.id_11415(var1);
        if (this.id_11402 != null && this.id_8873 == var3) {
            return true;
        }

        this.Cls_043(var2.field_1482, var2.field_1481);
        this.id_11402.method_1235(false);
        GL30.glBindFramebuffer(-2084109050 + 2084145058, var2.field_1476);
        GL30.glBlitFramebuffer(
            0, 0, var2.field_1482, var2.field_1481, 0, 0, this.id_11402.field_1482, this.id_11402.field_1481, -1317653246 ^ -1317636862, -1595760644 ^ -1595753987
        );
        var2.method_1235(false);
        this.id_8873 = var3;
        return true;
    }

    public float id_3765(Vector2f var1) {
        float var2 = 0.0F;
        int var5 = 0;
        int var3 = 1329235358;
        var3 = Integer.rotateLeft(var3 * 10842849, 27) ^ -1824077236;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 8);
        int var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072;

        while (true) {
            var5 = var4 - -1719654072 ^ -1719654072 ^ var3;
            switch (var5 & 7) {
                case 0:
                    if (var5 == 901534664) {
                        int var68 = (Integer.rotateRight(-155789581 ^ var3, 17) + -461265240) * -155789581;
                        var4 = (int)((var3 ^ -599360777 ^ -1719654072) + -1719654072 ^ 984567925626605931L ^ 984567925626605931L);
                        var68 = Integer.rotateLeft(1986212460 ^ var3, 17) - 1516288591;
                        var68 = (int)(-7828338834972826296L ^ var3 ^ -5481887166034965655L);
                        var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072 + -1891331388 - -1891331388;
                        continue;
                    }

                    if (var5 == -1294919488) {
                        int var65 = Integer.rotateLeft(5326437 ^ var3, 3) - 238364022;
                        var65 = (int)(-4403420545315181745L ^ var3 ^ 3296779075694635030L);
                        if (!Cls_834.id_0021()) {
                            var4 = (var3 ^ 1007425911 ^ -1719654072) + -1719654072 + -710811552 - -710811552;
                            var65 = (Integer.rotateRight(-1959734606 ^ var3, 4) + -548986167) * -1959734605;
                            var4 = (var3 ^ 954884431 ^ -1719654072) + -1719654072 + -1366606034 - -1366606034;
                            var5--;
                        } else {
                            try {
                                if ((395170150808110191L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = (var3 ^ -633300433 ^ -1719654072) + -1719654072 ^ 695460938 ^ 695460938;
                            } catch (IllegalArgumentException var10) {
                                var4 = (var3 ^ -633300433 ^ -1719654072) + -1719654072;
                            }

                            var5--;
                        }
                        continue;
                    }

                    int var62 = Integer.rotateLeft(447604321 ^ var3, 6) + 1064076538;
                    var62 = (int)(-2873498476596630705L ^ var3 ^ 7910716893935705583L);
                    break;
                case 1:
                    if (var5 == -1537011191) {
                        int var59 = Integer.rotateLeft(-1973827736 ^ var3, 4) + -985873197;
                        var4 = (var3 ^ 1705635462 ^ -1719654072) + -1719654072;
                        var59 = (Integer.rotateRight(2111783159 ^ var3, 18) - 1114012964) * 2111783159;
                        var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072 + 1398268149 - 1398268149;
                        var59 = (Integer.rotateRight(-1624590602 ^ var3, 6) - 1250543365) * -1624590601;
                        var5++;
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == 2031074715) {
                        int var58 = Integer.rotateRight(-1841238449 ^ var3, 5) - -1170572596;

                        try {
                            var5 -= 5;
                            var4 = (int)((var3 ^ -1294919488 ^ -1719654072) + -1719654072 ^ -8930127782719902951L ^ -8930127782719902951L);
                        } catch (ArithmeticException var6) {
                            var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072;
                        }

                        var5++;
                        continue;
                    }

                    if (var5 == 455897043) {
                        int var56 = Integer.rotateRight(573903663 ^ var3, 7) - 684388844;
                        var4 = (var3 ^ 433306235 ^ -1719654072) + -1719654072;
                        var56 = (Integer.rotateRight(-1378886309 ^ var3, 8) + 277441856) * -1378886309;
                        var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072 ^ 696132449 ^ 696132449;
                        var5++;
                        continue;
                    }

                    int var48 = (Integer.rotateRight(-878135498 ^ var3, 12) - -1379152187) * -878135497;
                    if (var5 == -829127421) {
                        var48 = (Integer.rotateRight(1343656630 ^ var3, 13) - -1223072955) * 1343656631;
                        var4 = (var3 ^ 544529718 ^ -1719654072) + -1719654072;
                        var48 = Integer.rotateRight(-2139412665 ^ var3, 3) - -1824038700;
                        var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072;
                        var5--;
                        continue;
                    }

                    if (var5 == -33048149) {
                        var48 = (Integer.rotateLeft(655397561 ^ var3, 7) + -1084267614) * 655397561;
                        var48 = (int)(-1899889554495313073L ^ var3 ^ -8901220515038337387L);
                        var48 = (int)(1292971015911602485L ^ var3 ^ -2169762910223626702L);
                        var4 = (var3 ^ 672742232 ^ -1719654072) + -1719654072 ^ 2130757905 ^ 2130757905;
                        var48 = (int)(618360067800513001L ^ var3 ^ 5411635297491729656L);
                        var4 = (int)((var3 ^ -1294919488 ^ -1719654072) + -1719654072 ^ -5771698013246809004L ^ -5771698013246809004L);
                        continue;
                    }

                    if (var5 == -790200829) {
                        var48 = (Integer.rotateRight(-25969158 ^ var3, 18) + -731799423) * -25969157;

                        try {
                            if ((-8522912638238734873L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072 + 1018504558 - 1018504558;
                        } catch (IllegalStateException var9) {
                            var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072;
                        }

                        var5--;
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == -446589850) {
                        int var47 = Integer.rotateRight(-655391441 ^ var3, 14) - 1230946284;

                        try {
                            var5 -= 2;
                            if ((-7225325940277946371L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.reverse(Integer.reverse((var3 ^ -1294919488 ^ -1719654072) + -1719654072));
                        } catch (IllegalStateException var8) {
                            var4 = (int)((var3 ^ -1294919488 ^ -1719654072) + -1719654072 ^ -2472884843045125424L ^ -2472884843045125424L);
                        }

                        var5 -= 5;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == 954884431) {
                        int var45 = (Integer.rotateLeft(554352857 ^ var3, 7) + 78313858) * 554352857;
                        var45 = (int)(-2037756905185285297L ^ var3 ^ 2357778553387903649L);
                        Cls_834.id_0022();
                        throw null;
                    }

                    if (var5 == -1956649865) {
                        int var40 = Integer.rotateRight(-1081177054 ^ var3, 10) + 916494169;
                        var4 = (var3 ^ 239593203 ^ -1719654072) + -1719654072 + -1551436835 - -1551436835;
                        var40 = Integer.rotateLeft(1964910917 ^ var3, 17) - 855940758;
                        var40 = (int)(-5211641718640415921L ^ var3 ^ -900575777014627704L);
                        var40 = (int)(-920657419723899223L ^ var3 ^ -6298266774346118237L);
                        var4 = (var3 ^ -50298608 ^ -1719654072) + -1719654072;
                        var40 = (int)(6640852882480115437L ^ var3 ^ -1984153370440690301L);
                        var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072;
                        var5--;
                        continue;
                    }

                    if (var5 == -633300433) {
                        int var39 = Integer.rotateRight(1353859567 ^ var3, 13) - -906781908;
                        var2 = Math.max(1.0F, class_310.method_1551().method_22683().method_4486());
                        return class_3532.method_15363(var1.x / var2, 0.0F, 1.0F);
                    }

                    if (var5 == 112356423) {
                        int var38 = (Integer.rotateRight(-1409862570 ^ var3, 8) - -682822235) * -1409862569;
                        var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072;
                        var5++;
                        continue;
                    }

                    if (var5 == 1673942463) {
                        int var36 = Integer.rotateLeft(1192742912 ^ var3, 11) + -1606430917;
                        var4 = (var3 ^ 716377799 ^ -1719654072) + -1719654072;
                        var36 = Integer.rotateRight(-881114361 ^ var3, 12) - -1471496940;

                        try {
                            var5 += 2;
                            if ((7705392164922881667L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072 + 1234542111 - 1234542111;
                        } catch (UnsupportedOperationException var7) {
                            var4 = (var3 ^ -1294919488 ^ -1719654072) + -1719654072 ^ 572433279 ^ 572433279;
                        }

                        var5 -= 2;
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(769744861 ^ var3, 8) - -1834468610) * 769744861;
                    var10000 = (int)(-1201350730534556849L ^ var3 ^ 2211411565498364790L);
            }

            int var64 = Integer.rotateRight(-1625405266 ^ var3, 6) - 1225288781;
            var4 = Integer.reverse(Integer.reverse((var3 ^ -1294919488 ^ -1719654072) + -1719654072));
        }
    }

    public boolean id_0466(class_287 var1, Matrix4f var2, Cls_243 var3, Cls_243 var4, Cls_243 var5, Cls_243 var6, int var7) {
        int var8 = 0;
        boolean var9 = false;
        int var12 = 0;
        int var10 = -545838848;
        var10 = Integer.rotateLeft(var10 * -888908161, 7) ^ -2061028523;
        var10 = System.identityHashCode(this) ^ var10;
        var10 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var10;
        int var11 = Integer.reverse(Integer.reverse((var10 ^ -1836682452 ^ 2138097109) + 2138097109));

        while (true) {
            var12 = var11 - 2138097109 ^ 2138097109 ^ var10;
            if (var12 > -1055409705) {
                if (var12 > 1049887598) {
                    if (var12 > 1415418419) {
                        if (var12 == 1502097565) {
                            int var64 = Integer.rotateLeft(1110254569 ^ var10, 11) + 131397746;
                            var64 = (int)(-9178461573216933041L ^ var10 ^ -1812554701557158674L);
                            if (!var5.valid()) {
                                var64 = (int)(-7533092320882973649L ^ var10 ^ -3056607502906391749L);
                                var11 = (var10 ^ 1415418419 ^ 2138097109) + 2138097109;
                                var12 += 5;
                            } else {
                                var64 = (int)(8078387631418976498L ^ var10 ^ -7489734714324726295L);
                                var11 = Integer.reverse(Integer.reverse((var10 ^ -454108544 ^ 2138097109) + 2138097109));
                                var12 += 2;
                            }
                            continue;
                        }

                        if (var12 == 1541921109) {
                            int var61 = (Integer.rotateRight(2007600859 ^ var10, 17) + -2115638336) * 2007600859;
                            var11 = (var10 ^ 1800830378 ^ 2138097109) + 2138097109;
                            var61 = Integer.rotateLeft(-1875592119 ^ var10, 5) + 2059430930;
                            var61 = (int)(5946460648083090255L ^ var10 ^ -2767317822559680291L);
                            var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109 + 1425276805 - 1425276805;
                            continue;
                        }

                        int var10000 = Integer.rotateRight(988841711 ^ var10, 10) - 662566444;
                        if (var12 == 1578706007) {
                            return var9;
                        }
                    } else {
                        if (var12 == 1205825422) {
                            int var73 = (Integer.rotateLeft(-1470807527 ^ var10, 8) + 1722851394) * -1470807527;
                            var73 = (int)(7703385327671765839L ^ var10 ^ 2682037726558648350L);
                            var11 = (var10 ^ 30302276 ^ 2138097109) + 2138097109;
                            var73 = Integer.rotateLeft(1222038244 ^ var10, 12) - -698275625;

                            try {
                                var12--;
                                if ((2411107852982680901L ^ var10 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var11 = Integer.reverse(Integer.reverse((var10 ^ -1836682452 ^ 2138097109) + 2138097109));
                            } catch (UnsupportedOperationException var14) {
                                var11 = (int)((var10 ^ -1836682452 ^ 2138097109) + 2138097109 ^ -3435047328849925987L ^ -3435047328849925987L);
                            }

                            var12 += 5;
                            continue;
                        }

                        if (var12 == 1214930257) {
                            int var71 = Integer.rotateRight(-644789810 ^ var10, 14) - 1559596845;
                            var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109 ^ 1539238974 ^ 1539238974;
                            var71 = (Integer.rotateRight(1696442423 ^ var10, 15) - 1123352036) * 1696442423;
                            var12 -= 5;
                            continue;
                        }

                        int var68 = (Integer.rotateLeft(1792416120 ^ var10, 16) + -196430653) * 1792416121;
                        if (var12 == 1415418419) {
                            var68 = (Integer.rotateLeft(81025713 ^ var10, 3) + -1709925718) * 81025713;
                            var68 = (int)(-4150361123774469297L ^ var10 ^ 1470569426795897116L);
                            var9 = false;

                            try {
                                if ((907667219835147841L ^ var10 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var11 = (int)((var10 ^ 1578706007 ^ 2138097109) + 2138097109 ^ 3218880806257600904L ^ 3218880806257600904L);
                            } catch (ArithmeticException var20) {
                                var11 = (var10 ^ 1578706007 ^ 2138097109) + 2138097109 ^ 575504800 ^ 575504800;
                            }

                            var12 += 5;
                            continue;
                        }
                    }
                } else if (var12 > -971415113) {
                    if (var12 == -454108544) {
                        int var81 = Integer.rotateLeft(1771153252 ^ var10, 16) - -855579561;
                        if (var6.valid()) {
                            var11 = (var10 ^ -1184208749 ^ 2138097109) + 2138097109 + 153291541 - 153291541;
                            var12 -= 5;
                        } else {
                            try {
                                var12 -= 3;
                                if ((-7421272453598684827L ^ var10 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var11 = (var10 ^ 1415418419 ^ 2138097109) + 2138097109;
                            } catch (IllegalArgumentException var19) {
                                var11 = (var10 ^ 1415418419 ^ 2138097109) + 2138097109 + -1021971732 - -1021971732;
                            }

                            var12 -= 5;
                        }
                        continue;
                    }

                    if (var12 == -314574929) {
                        int var79 = Integer.rotateLeft(-752620411 ^ var10, 13) - -1783151786;
                        var79 = (int)(1265866328977501007L ^ var10 ^ 8647055433010876147L);
                        var11 = Integer.reverse(Integer.reverse((var10 ^ -1836682452 ^ 2138097109) + 2138097109));
                        var12 -= 5;
                        continue;
                    }

                    if (var12 == 1049887598) {
                        int var76 = (Integer.rotateRight(1781234846 ^ var10, 16) - -543050147) * 1781234847;
                        var11 = (var10 ^ -615948030 ^ 2138097109) + 2138097109 ^ 155006262 ^ 155006262;
                        var76 = (Integer.rotateLeft(-2109847428 ^ var10, 3) - -907516353) * -2109847427;
                        var76 = (int)(5677416564371066594L ^ var10 ^ -8799683817152237499L);
                        var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109 ^ -818830218 ^ -818830218;
                        var12 -= 5;
                        continue;
                    }
                } else {
                    if (var12 == -991585393) {
                        int var85 = (Integer.rotateLeft(-1749969548 ^ var10, 5) - 1658763335) * -1749969547;
                        var11 = (int)((var10 ^ 384420631 ^ 2138097109) + 2138097109 ^ -5743416470499032253L ^ -5743416470499032253L);
                        var85 = Integer.rotateLeft(606075433 ^ var10, 7) + 1681713714;
                        var85 = (int)(-1824709828470838449L ^ var10 ^ 6149809439633858699L);
                        var11 = (int)((var10 ^ -1836682452 ^ 2138097109) + 2138097109 ^ -3141643346194489330L ^ -3141643346194489330L);
                        var12++;
                        continue;
                    }

                    if (var12 == -971415113) {
                        int var83 = (Integer.rotateLeft(318229300 ^ var10, 5) - 1348418183) * 318229301;
                        var11 = (var10 ^ 1043616085 ^ 2138097109) + 2138097109 + 1438013453 - 1438013453;
                        var83 = Integer.rotateRight(1335876843 ^ var10, 12) + -1464246352;
                        var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109;
                        continue;
                    }

                    int var82 = Integer.rotateLeft(-1887055804 ^ var10, 4) - 1704056695;
                }
            } else if (var12 > -1645009754) {
                if (var12 > -1175232714) {
                    if (var12 == -1164540530) {
                        int var95 = Integer.rotateRight(-1336117306 ^ var10, 9) - 1603280949;

                        try {
                            var12 -= 3;
                            if ((8040733319198365913L ^ var10 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109 + -893483319 - -893483319;
                        } catch (ArithmeticException var15) {
                            var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109;
                        }
                        continue;
                    }

                    if (var12 == -1157786331) {
                        int var91 = Integer.rotateLeft(-1293855511 ^ var10, 9) + -1381570702;
                        var91 = (int)(8094088744423189327L ^ var10 ^ 637403495732432246L);
                        var11 = (var10 ^ -810781125 ^ 2138097109) + 2138097109 ^ 1807921034 ^ 1807921034;
                        var91 = (Integer.rotateRight(2079533722 ^ var10, 18) + 114280417) * 2079533723;
                        var11 = (var10 ^ -1666554029 ^ 2138097109) + 2138097109 ^ -261678557 ^ -261678557;
                        var91 = (Integer.rotateRight(980342899 ^ var10, 10) + 399103272) * 980342899;
                        var11 = (int)((var10 ^ -1836682452 ^ 2138097109) + 2138097109 ^ 3484752302585402305L ^ 3484752302585402305L);
                        var12 += 2;
                        continue;
                    }

                    if (var12 == -1055409705) {
                        int var88 = Integer.rotateLeft(912570336 ^ var10, 9) + -1701846181;
                        if (var4.valid()) {
                            var11 = (var10 ^ 1502097565 ^ 2138097109) + 2138097109 + 1858697992 - 1858697992;
                            var88 = (Integer.rotateRight(-660130890 ^ var10, 14) - 1084023365) * -660130889;
                            var12++;
                        } else {
                            var11 = (var10 ^ 1415418419 ^ 2138097109) + 2138097109;
                            var88 = (Integer.rotateRight(1186495571 ^ var10, 11) + -1800098488) * 1186495571;
                            var12++;
                        }
                        continue;
                    }
                } else {
                    if (var12 == -1381915622) {
                        int var100 = (Integer.rotateRight(-227592514 ^ var10, 17) - 1607811133) * -227592513;
                        var11 = Integer.reverse(Integer.reverse((var10 ^ -1836682452 ^ 2138097109) + 2138097109));
                        continue;
                    }

                    if (var12 == -1184208749) {
                        int var98 = (Integer.rotateLeft(1756970969 ^ var10, 16) + -1295230334) * 1756970969;
                        var98 = (int)(-6193696453411148977L ^ var10 ^ -2398022653115303482L);
                        var8 = class_3532.method_15340(var7, 0, 1202688803 + -1202688548) << (296477632 ^ 296477656)
                            | Integer.rotateLeft(734736532 ^ -1414213781, 1);
                        var1.method_22918(var2, var3.x(), var3.y(), var3.z()).method_22913(var5.u(), var5.v()).method_39415(var8);
                        var1.method_22918(var2, var4.x(), var4.y(), var4.z()).method_22913(var6.u(), var6.v()).method_39415(var8);
                        var1.method_22918(var2, var5.x(), var5.y(), var5.z()).method_22913(var3.u(), var3.v()).method_39415(var8);
                        var1.method_22918(var2, var6.x(), var6.y(), var6.z()).method_22913(var4.u(), var4.v()).method_39415(var8);
                        var9 = true;

                        try {
                            if ((2525116415305240553L ^ var10 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var11 = (var10 ^ 1578706007 ^ 2138097109) + 2138097109 + -1013876805 - -1013876805;
                        } catch (IllegalStateException var17) {
                            var11 = (var10 ^ 1578706007 ^ 2138097109) + 2138097109 ^ -1245181853 ^ -1245181853;
                        }

                        var12++;
                        continue;
                    }

                    if (var12 == -1175232714) {
                        int var96 = (Integer.rotateRight(1101040403 ^ var10, 11) + -154241400) * 1101040403;
                        var11 = (var10 ^ -1797140189 ^ 2138097109) + 2138097109;
                        var96 = Integer.rotateLeft(-659913436 ^ var10, 14) - 1090764439;

                        try {
                            var12 += 2;
                            if ((-6957614915909177717L ^ var10 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109 ^ -1182719006 ^ -1182719006;
                        } catch (IllegalStateException var13) {
                            var11 = Integer.reverse(Integer.reverse((var10 ^ -1836682452 ^ 2138097109) + 2138097109));
                        }

                        var12 += 2;
                        continue;
                    }
                }
            } else if (var12 > -1993963529) {
                if (var12 == -1836682452) {
                    int var106 = (Integer.rotateLeft(340730104 ^ var10, 5) + 2045943107) * 340730105;
                    if (var3.valid()) {
                        var11 = (var10 ^ -851136182 ^ 2138097109) + 2138097109;
                        var106 = (Integer.rotateRight(-1101147561 ^ var10, 10) - 297408452) * -1101147561;
                        var11 = Integer.reverse(Integer.reverse((var10 ^ -1055409705 ^ 2138097109) + 2138097109));
                        var12 -= 4;
                    } else {
                        var106 = (int)(7586353355670102197L ^ var10 ^ -5391549628400435391L);
                        var11 = Integer.reverse(Integer.reverse((var10 ^ 1415418419 ^ 2138097109) + 2138097109));
                        var12 += 4;
                    }
                    continue;
                }

                if (var12 == -1800928169) {
                    int var103 = Integer.rotateRight(441635495 ^ var10, 6) - 879042932;
                    var11 = (var10 ^ 1102541763 ^ 2138097109) + 2138097109;
                    var103 = Integer.rotateRight(690381126 ^ var10, 8) - 222901;
                    var11 = (var10 ^ -874667281 ^ 2138097109) + 2138097109 + -233864029 - -233864029;
                    var103 = (Integer.rotateLeft(-1564510916 ^ var10, 7) - -1181953665) * -1564510915;
                    var11 = (int)((var10 ^ -1836682452 ^ 2138097109) + 2138097109 ^ 457627791827438458L ^ 457627791827438458L);
                    var12++;
                    continue;
                }

                if (var12 == -1645009754) {
                    int var101 = Integer.rotateLeft(1760871241 ^ var10, 16) + -1174321902;
                    var101 = (int)(-6177129493240157361L ^ var10 ^ 2853174512398694749L);
                    if (!var6.valid()) {
                        var11 = (int)((var10 ^ 1415418419 ^ 2138097109) + 2138097109 ^ 3152195206037709743L ^ 3152195206037709743L);
                        var12++;
                    } else {
                        try {
                            var12++;
                            if ((-2028787368000934127L ^ var10 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var11 = (int)((var10 ^ -1184208749 ^ 2138097109) + 2138097109 ^ 5295194209669899014L ^ 5295194209669899014L);
                        } catch (NoSuchElementException var18) {
                            var11 = (var10 ^ -1184208749 ^ 2138097109) + 2138097109 ^ -755373410 ^ -755373410;
                        }

                        var12--;
                    }
                    continue;
                }
            } else {
                if (var12 == -2132208313) {
                    int var111 = (Integer.rotateLeft(1296485296 ^ var10, 12) + 1609582987) * 1296485297;
                    var11 = (var10 ^ -150932219 ^ 2138097109) + 2138097109 ^ 1695994949 ^ 1695994949;
                    var111 = (Integer.rotateRight(114870110 ^ var10, 3) - -660749411) * 114870111;
                    var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109 + -1773159105 - -1773159105;
                    var12 -= 4;
                    continue;
                }

                if (var12 == -1993963529) {
                    int var110 = (Integer.rotateRight(1521659223 ^ var10, 14) - 40132) * 1521659223;

                    try {
                        if ((-3193348174612801005L ^ var10 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var11 = (int)((var10 ^ -1836682452 ^ 2138097109) + 2138097109 ^ -2907875216002748213L ^ -2907875216002748213L);
                    } catch (UnsupportedOperationException var16) {
                        var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109 + 2092373382 - 2092373382;
                    }

                    var12++;
                    continue;
                }
            }

            int var109 = (Integer.rotateRight(-1154252129 ^ var10, 10) - -1348833156) * -1154252129;
            var11 = (var10 ^ -1836682452 ^ 2138097109) + 2138097109 + 137673096 - 137673096;
        }
    }

    public void id_2208(
        class_287 var1, class_4665 var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12
    ) {
        float var13 = var6 - var3;
        float var14 = var7 - var4;
        float var15 = var8 - var5;
        float var16 = (float)Math.sqrt(var13 * var13 + var14 * var14 + var15 * var15);
        if (var16 != 0.0F) {
            Vector3f var17 = var2.method_56820(var13 / var16, var14 / var16, var15 / var16, new Vector3f());
            Matrix4f var18 = var2.method_23761();
            var1.method_22918(var18, var3, var4, var5).method_1336(var9, var10, var11, var12).method_22914(var17.x, var17.y, var17.z);
            var1.method_22918(var18, var6, var7, var8).method_1336(var9, var10, var11, var12).method_22914(var17.x, var17.y, var17.z);
        }
    }

    public float Cls_793(Vector2f var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = 319418839;
        var4 = Integer.rotateLeft(var4 * 445593403, 27) ^ 490606114;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 26);
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = (int)(-321087935 + var4 ^ -8289528885163146491L ^ -8289528885163146491L);

        while (true) {
            var6 = var5 - var4;
            switch (var6 & 7) {
                case 0:
                    if (var6 == -540990688) {
                        int var69 = (Integer.rotateLeft(588152156 ^ var4, 7) - 1126092127) * 588152157;
                        Cls_834.id_0022();
                        var69 = (int)(8783583841330064868L ^ var4 ^ -2261240091119755750L);
                        var5 = 1765067402 + var4;
                        var6 -= 4;
                        continue;
                    }

                    if (var6 == -1081565592) {
                        int var68 = (Integer.rotateRight(1589145719 ^ var4, 14) - 2092121508) * 1589145719;

                        try {
                            var6 += 4;
                            if ((6026457860054055201L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = -321087935 + var4 + -1957370041 - -1957370041;
                        } catch (UnsupportedOperationException var10) {
                            var5 = -321087935 + var4;
                        }

                        var6 -= 4;
                        continue;
                    }

                    int var65 = Integer.rotateLeft(-296833468 ^ var4, 16) - -538658441;
                    if (var6 == 197190776) {
                        var65 = (Integer.rotateRight(1015418591 ^ var4, 10) - 1486449724) * 1015418591;

                        try {
                            if ((-1838958393613468339L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = -321087935 + var4;
                        } catch (UnsupportedOperationException var11) {
                            var5 = -321087935 + var4 + -548749837 - -548749837;
                        }

                        var6++;
                        continue;
                    }
                    break;
                case 1:
                    if (var6 == -321087935) {
                        int var63 = Integer.rotateRight(-1130546429 ^ var4, 10) + -613956456;
                        if (!Cls_834.id_0021()) {
                            try {
                                var6 -= 3;
                                if ((7226649340969925567L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = (int)(-540990688 + var4 ^ -3205658254408243903L ^ -3205658254408243903L);
                            } catch (NoSuchElementException var12) {
                                var5 = -540990688 + var4 ^ -754321698 ^ -754321698;
                            }
                        } else {
                            var5 = -752898425 + var4;
                            var63 = Integer.rotateRight(-842008573 ^ var4, 12) + -259217512;
                            var5 = 1765067402 + var4 + 750591961 - 750591961;
                            var6 += 3;
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var6 == -10778078) {
                        int var60 = Integer.rotateLeft(-441794264 ^ var4, 15) + -737475821;
                        var5 = 939912608 + var4 + 203946590 - 203946590;
                        var60 = (Integer.rotateLeft(-1802863363 ^ var4, 5) - 19055070) * -1802863363;
                        var60 = (int)(6212947408701418319L ^ var4 ^ 6408766418207703456L);

                        try {
                            var6 += 4;
                            if ((5487183648902859097L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = -321087935 + var4 + -10994672 - -10994672;
                        } catch (ArithmeticException var8) {
                            var5 = -321087935 + var4 ^ 140770100 ^ 140770100;
                        }

                        var6++;
                        continue;
                    }

                    if (var6 == 1765067402) {
                        int var59 = (Integer.rotateRight(-1410318186 ^ var4, 8) - -696946331) * -1410318185;
                        var2 = Math.max(1.0F, class_310.method_1551().method_22683().method_4502());
                        var3 = class_3532.method_15363(1.0F - var1.y / var2, 0.0F, 1.0F);
                        var5 = -132308138 + var4 + 915984868 - 915984868;
                        var6 -= 4;
                        continue;
                    }
                    break;
                case 3:
                    if (var6 == 1617403) {
                        int var57 = (Integer.rotateRight(136670847 ^ var4, 4) - 15073436) * 136670847;
                        var57 = (int)(325736323067068806L ^ var4 ^ -8963490341216082725L);
                        var5 = (int)(-321087935 + var4 ^ 67721542075346790L ^ 67721542075346790L);
                        var6 += 3;
                        continue;
                    }

                    if (var6 == -980172917) {
                        int var56 = (Integer.rotateLeft(1212712824 ^ var4, 12) + -987363645) * 1212712825;
                        var5 = Integer.reverse(Integer.reverse(-321087935 + var4));
                        var6 -= 4;
                        continue;
                    }

                    int var55 = (Integer.rotateRight(927740154 ^ var4, 9) + -1231581823) * 927740155;
                    break;
                case 5:
                    if (var6 == 2127092589) {
                        int var54 = (Integer.rotateRight(-119235205 ^ var4, 18) + 671920416) * -119235205;

                        try {
                            var6 += 4;
                            var5 = -321087935 + var4;
                        } catch (ArithmeticException var7) {
                            var5 = Integer.reverse(Integer.reverse(-321087935 + var4));
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var6 == 1049567302) {
                        int var51 = (Integer.rotateRight(744576927 ^ var4, 8) - 1680292732) * 744576927;
                        var5 = 2111178535 + var4;
                        var51 = Integer.rotateRight(735242627 ^ var4, 8) + 1390929432;
                        var5 = Integer.reverse(Integer.reverse(-321087935 + var4));
                        var51 = Integer.rotateRight(920751847 ^ var4, 9) - -1448219340;
                        continue;
                    }

                    if (var6 == 2017566790) {
                        int var49 = (Integer.rotateLeft(989209592 ^ var4, 10) + 673970755) * 989209593;
                        var5 = Integer.reverse(Integer.reverse(303217659 + var4));
                        var49 = Integer.rotateRight(777003471 ^ var4, 8) - -1609451700;

                        try {
                            var6 += 5;
                            var5 = (int)(-321087935 + var4 ^ -3834974421246700138L ^ -3834974421246700138L);
                        } catch (NoSuchElementException var9) {
                            var5 = -321087935 + var4;
                        }

                        var6 -= 4;
                        continue;
                    }

                    if (var6 == 974701014) {
                        int var44 = Integer.rotateLeft(-1205009367 ^ var4, 10) + 1372659762;
                        var44 = (int)(8835967997468535631L ^ var4 ^ -6244096734889682706L);
                        var5 = Integer.reverse(Integer.reverse(-194337271 + var4));
                        var44 = (Integer.rotateLeft(788147293 ^ var4, 8) - -1263993218) * 788147293;
                        var44 = (int)(-1420742332938654897L ^ var4 ^ -454719413904968384L);
                        var5 = 1460763528 + var4;
                        var44 = Integer.rotateRight(639436011 ^ var4, 7) + -1579075664;
                        var5 = -321087935 + var4;
                        continue;
                    }

                    if (var6 == -132308138) {
                        return var3;
                    }
                    break;
                case 7:
                    if (var6 == 1179149839) {
                        int var40 = Integer.rotateLeft(-1881476927 ^ var4, 4) + 1877001882;
                        var40 = (int)(5577812575591394127L ^ var4 ^ 4650110763719538433L);
                        var5 = -321087935 + var4 ^ 409540951 ^ 409540951;
                        var40 = (Integer.rotateLeft(1857228605 ^ var4, 16) - 1812756382) * 1857228605;
                        var40 = (int)(-6052379402168898737L ^ var4 ^ -4652074266614237742L);
                        var6--;
                        continue;
                    }

                    if (var6 == 1465383007) {
                        int var10000 = (Integer.rotateLeft(176661909 ^ var4, 4) - 1254796358) * 176661909;
                        var10000 = (int)(-4020294275507623089L ^ var4 ^ -1576115721120236101L);
                        var5 = 1245872191 + var4 + 602069038 - 602069038;
                        var10000 = Integer.rotateRight(-2104375834 ^ var4, 3) - -737896939;
                        var5 = -321087935 + var4 + -1946391051 - -1946391051;
                        var10000 = Integer.rotateRight(-1374337405 ^ var4, 8) + 418457880;
                        continue;
                    }
            }

            int var66 = (Integer.rotateRight(-863115362 ^ var4, 12) - -913527971) * -863115361;
            var5 = (int)(-321087935 + var4 ^ 7056839456990368183L ^ 7056839456990368183L);
        }
    }

    private static String[] id_9292(String var0) {
        int var1 = -710235083;
        var1 = Integer.rotateLeft(var1 * 1290939445, 27) ^ -897776992;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1281954651;
        if ((var2 ^ var1) != -1281954651) {
            int var10000 = (1715224720 ^ var1) + 82362670;
        }

        return var0.split("\u0002\u0016", -1);
    }

    private static int id_5489(int var0, int var1) {
        int var2 = -387530396;
        var2 = Integer.rotateLeft(var2 * 1896290409, 3) ^ 499581678;
        var2 = Integer.rotateRight(var1 ^ var2, 19);
        int var3 = var2 ^ -1155691387;
        if ((var3 ^ var2) != -1155691387) {
            int var10000 = (1408978401 ^ var2) + 114382523;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public void id_11416(class_4587 var1, class_630 var2, int var3, boolean var4, float var5) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var6 = var1.method_23760();

            for (class_628 var8 : this.id_11407(var2)) {
                float var9 = var8.field_3645 / 16.0F - var5;
                float var10 = var8.field_3644 / 16.0F - var5;
                float var11 = var8.field_3643 / 16.0F - var5;
                float var12 = var8.field_3648 / 16.0F + var5;
                float var13 = var8.field_3647 / 16.0F + var5;
                float var14 = var8.field_3646 / 16.0F + var5;
                this.id_11417(var6, var9, var10, var11, var12, var13, var14, var3, var4);
            }

            for (class_630 var16 : this.Cls_556(var2)) {
                this.id_11416(var1, var16, var3, var4, var5);
            }

            var1.method_22909();
        }
    }

    private static CallSite id_11418(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1596595463;
            var15 = Integer.rotateLeft(var15 * 1356741259, 16) ^ -978702967;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 23);
            int var16 = var15 ^ 2107598791;
            if ((var16 ^ var15) != 2107598791) {
                int var10000 = (582318784 ^ var15) + 739728312;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_3961 ^ var1.hashCode() ^ var5 + id_2954 + var8 * 1509639225) + id_3961) ^ id_2954);
            }

            String[] var9 = id_9292(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite mrj9i0y83p(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ pg0dbs6lju ^ var1.hashCode() ^ var5 + b8wx67i4r86h + var8 * -498904607) + pg0dbs6lju) ^ b8wx67i4r86h
                );
            }

            String[] var9 = ywsq8y3v(new String(var7));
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

    public void id_11419(class_4587 var1, class_630 var2, boolean var3, float var4, int var5, Cls_349 var6, Cls_833 var7) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var8 = var1.method_23760();

            for (class_628 var10 : this.id_11407(var2)) {
                float var11 = var10.field_3645 / 16.0F - var4;
                float var12 = var10.field_3644 / 16.0F - var4;
                float var13 = var10.field_3643 / 16.0F - var4;
                float var14 = var10.field_3648 / 16.0F + var4;
                float var15 = var10.field_3647 / 16.0F + var4;
                float var16 = var10.field_3646 / 16.0F + var4;
                this.id_8792(var8, var11, var12, var13, var14, var15, var16, var3, var5, var6, var7);
            }

            for (class_630 var18 : this.Cls_556(var2)) {
                this.id_11419(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.method_22909();
        }
    }

    public void id_8648(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, boolean var10, float var11) {
        int var12 = var8 >> 24 & 0xFF;
        int var13 = var8 >> 16 & 0xFF;
        int var14 = var8 >> 8 & 0xFF;
        int var15 = var8 & 0xFF;
        int var16 = var9 >> 24 & 0xFF;
        int var17 = var9 >> 16 & 0xFF;
        int var18 = var9 >> 8 & 0xFF;
        int var19 = var9 & 0xFF;
        Matrix4f var20 = var1.method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableCull();
        if (!var10) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
        }

        GL11.glEnable(32823);
        GL11.glPolygonOffset(-1.0F, -1.0F);
        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var21 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var21.method_22918(var20, var2, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var7).method_1336(var17, var18, var19, var16);
        class_286.method_43433(var21.method_60800());
        RenderSystem.depthMask(true);
        if (var11 > 0.0F) {
            GL11.glPolygonOffset(-2.0F, -2.0F);
            GL11.glEnable(2848);
            GL11.glHint(3154, 4354);
            RenderSystem.setShader(class_10142.field_53864);
            RenderSystem.lineWidth(var11);
            class_287 var22 = class_289.method_1348().method_60827(class_5596.field_27377, class_290.field_29337);
            this.id_2208(var22, var1, var2, var3, var4, var5, var3, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var4, var5, var3, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var7, var2, var3, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var3, var7, var2, var3, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var6, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var6, var4, var5, var6, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var6, var7, var2, var6, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var6, var7, var2, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var3, var4, var2, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var7, var5, var6, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var3, var7, var2, var6, var7, var13, var14, var15, var12);
            class_286.method_43433(var22.method_60800());
            RenderSystem.lineWidth(1.0F);
            GL11.glDisable(2848);
            GL11.glDisable(32823);
            GL11.glPolygonOffset(0.0F, 0.0F);
        }

        if (var10) {
            RenderSystem.depthFunc(515);
        } else {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public void id_11414(class_4587 var1, class_591 var2, Cls_833 var3) {
        if (!this.id_11272()) {
            this.id_11412(var1, var2, var3);
        } else {
            boolean var4 = !var3.id_11420();
            int var5 = var3.id_0368();
            Cls_349 var6 = var3.id_11421();
            RenderSystem.enableCull();
            GL11.glEnable(2960);
            GL11.glClear(1024);
            GL11.glStencilMask(255);
            GL11.glStencilFunc(514, 0, 255);
            GL11.glStencilOp(7680, 7680, 7681);

            for (int var7 = 0; var7 < var5; var7++) {
                float var8 = var7 * 0.011F;
                int var9 = Math.max(18, Math.round(var3.id_11422() / (1.0F + var7 * 0.95F)));
                this.id_11419(var1, var2.field_3398, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_3391, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_3401, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_27433, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_3392, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_3397, var4, var8, var9, var6, var3);
            }

            GL11.glDisable(2960);
        }
    }

    public List<class_628> id_11407(class_630 var1) {
        int var4 = -1306060116;
        var4 = Integer.rotateLeft(var4 * -2056158779, 5) ^ -1904186628;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ -1766316251;
        if ((var5 ^ var4) != -1766316251) {
            int var10000 = (614415753 ^ var4) - -501381784;
        }

        List var2 = (List)id_8473.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_11361 == null) {
            return List.of();
        }

        try {
            List var3 = (List)id_11361.get(var1);
            var2 = var3 != null && !var3.isEmpty() ? List.copyOf(var3) : List.of();
            id_8473.put(var1, var2);
            return var2;
        } catch (Exception var6) {
            return List.of();
        }
    }

    public void id_11417(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, boolean var9) {
        int var10 = var8 >> 24 & 0xFF;
        int var11 = var8 >> 16 & 0xFF;
        int var12 = var8 >> 8 & 0xFF;
        int var13 = var8 & 0xFF;
        Matrix4f var14 = var1.method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableCull();
        if (!var9) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
        }

        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var15 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var15.method_22918(var14, var2, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var7).method_1336(var11, var12, var13, var10);
        class_286.method_43433(var15.method_60800());
        RenderSystem.depthMask(true);
        if (!var9) {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public List<class_630> Cls_556(class_630 var1) {
        int var8 = -7218003;
        var8 = Integer.rotateLeft(var8 * 612902309, 18) ^ 1221011877;
        var8 = System.identityHashCode(this) ^ var8;
        int var9 = var8 ^ -506649124;
        if ((var9 ^ var8) != -506649124) {
            int var10000 = (509409649 ^ var8) + 2063116973;
        }

        List var2 = (List)id_11401.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_0519 == null) {
            return List.of();
        }

        try {
            Map var3 = (Map)id_11424(id_0519, var1);
            if (var3 != null && !var3.isEmpty()) {
                ArrayList var4 = new ArrayList(var3.size());

                for (Object var6 : var3.values()) {
                    if (var6 instanceof class_630 var7) {
                        var4.add(var7);
                    }
                }

                var2 = var4.isEmpty() ? List.of() : id_11425(var4);
            } else {
                var2 = List.of();
            }

            id_11401.put(var1, var2);
            return var2;
        } catch (Exception var10) {
            return List.of();
        }
    }

    public void id_11410(class_4587 var1, class_591 var2, Cls_833 var3) {
        boolean var4 = !var3.id_11420();
        int var5 = var3.id_0368();
        Cls_349 var6 = var3.Cls_251();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var5; var7++) {
            float var8 = var7 * 0.008F;
            int var9 = Math.max(4, Math.round(var3.id_11422() / (1.0F + var7 * 0.85F)));
            int var10 = new Cls_349(var6.id_0349(), var6.id_0325(), var6.id_0352(), var9).Cls_623();
            this.id_11416(var1, var2.field_3398, var10, var4, var8);
            this.id_11416(var1, var2.field_3391, var10, var4, var8);
            this.id_11416(var1, var2.field_3401, var10, var4, var8);
            this.id_11416(var1, var2.field_27433, var10, var4, var8);
            this.id_11416(var1, var2.field_3392, var10, var4, var8);
            this.id_11416(var1, var2.field_3397, var10, var4, var8);
        }

        GL11.glDisable(2960);
    }

    public void id_11412(class_4587 var1, class_591 var2, Cls_833 var3) {
        boolean var4 = !var3.id_11420();
        Cls_349 var5 = var3.id_11421();
        int var6 = var3.id_0368();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var6; var7++) {
            float var8 = var7 * 0.012F;
            int var9 = Math.max(8, Math.round(var3.id_11422() / (1.0F + var7 * 1.5F)));
            int var10 = Math.max(4, Math.round(var3.id_11426() / (1.0F + var7 * 1.5F)));
            int var11 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var9).Cls_623();
            int var12 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var10).Cls_623();
            this.id_8118(var1, var2.field_3398, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_3391, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_3401, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_27433, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_3392, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_3397, var11, var12, var4, var3.id_11427(), var8);
        }

        GL11.glDisable(2960);
    }

    public void id_11404(class_5944 var1, Cls_349 var2, Cls_833 var3) {
        try {
            int var5 = -590235506;
            var5 = Integer.rotateLeft(var5 * 121696031, 27) ^ 926523043;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var5, 4);
            int var6 = var5 ^ -1413479903;
            if ((var6 ^ var5) != -1413479903) {
                int var10000 = (1997650607 ^ var5) - 611621493;
            }

            if ((212 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_2997();
            throw null;
        }

        if (var1 != null) {
            if (var1.method_34582("TintColor") != null) {
                id_7324(var1, "TintColor")
                    .method_1249(
                        Cls_301(var2) / Float.intBitsToFloat(Integer.reverse(944382531) ^ -2126818788),
                        var2.id_0325() / Float.intBitsToFloat(816352480 - -316044064),
                        var2.id_0352() / Float.intBitsToFloat(Integer.rotateLeft(1260060461 ^ 1328353069, 4))
                    );
            }

            if (var1.method_34582("TintStrength") != null) {
                id_0536(var1, id_0864("ኛໍ椗䖪ꇠ鱼", 1712686290 + 801636369, id_10354(952369135 ^ -1248049546, 23), -779006236 - 1041316071).concat("rength"))
                    .method_1251(var3.id_11428());
            }

            if (id_11429(
                    var1,
                    Cls_078(
                        "\ue983\uf5d5鈏뺲嫤杠Δ‹챖\ue890\uf530",
                        id_0185(-1215990628 ^ -1959405276, 22),
                        1559381496 + 687397157,
                        Integer.rotateLeft(-1918247087 ^ -1012299609, 30)
                    )
                )
                != null) {
                var1.method_34582("TintOpacity").method_1251(var3.id_11430());
            }

            if (var3.id_11408()) {
                if (var1.method_34582(
                        Cls_268("岆䃐✉\u0ba6", id_11431(1893306262 ^ 47343697, 4), Integer.reverse(502528644) ^ 850431897, Integer.rotateLeft(231716569 ^ -1848698571, 29))
                    )
                    != null) {
                    id_11432(var1, Cls_268("釿趩\uea70웟", 1947967494 ^ -1278668371, Integer.reverse(-273064307) ^ -130786368, id_11396(-683164554 ^ -1488649276, 27)))
                        .method_1251((float)(System.nanoTime() / Double.longBitsToDouble(8109194962121810648L ^ 3550077578165904088L)) * var3.id_11433());
                }

                if (Cls_040(var1, "Distortion") != null) {
                    id_11434(var1.method_34582("Distortion"), var3.id_9088());
                }
            }

            if (var3.id_11409()) {
                if (var1.method_34582("Time") != null) {
                    id_8653(
                        var1.method_34582(
                            Cls_268("헳즥깼苓", id_11435(-1298117436) ^ 195549672, Integer.reverse(668799353) ^ -289070063, Integer.rotateLeft(-478055052 ^ -1662675599, 10))
                        ),
                        (float)(System.nanoTime() / Double.longBitsToDouble(-6421846723872538946L ^ -1788833912192876866L))
                    );
                }

                if (var1.method_34582("BlurSize") != null) {
                    var1.method_34582("BlurSize").method_1251(id_11436(var3));
                }

                if (var1.method_34582(
                        id_4808(
                            "\u1af3id_11437慱䷂ꦼ鐅\uf0f7퍅㼦᯼",
                            Integer.rotateLeft(1149441523 ^ 459141554, 4),
                            id_5489(179252750 ^ -1786792342, 28),
                            Integer.reverse(1017159414) ^ -50786111
                        )
                    )
                    != null) {
                    var1.method_34582("Refraction").method_1251(var3.Cls_211());
                }

                if (var1.method_34582("Brightness") != null) {
                    var1.method_34582(
                            Cls_268("id_11438᪭絫凂떠蠇\uecf8콜⌮ߴ", Integer.rotateLeft(1242370408 ^ -1685909548, 23), -629662690 - 604537384, id_11439(-1550106924) ^ -1191392200)
                        )
                        .method_1251(var3.id_11440());
                }

                if (var1.method_34582("EnableChr".concat("omatic")) != null) {
                    id_10069(id_2821(var1, "EnableChromatic"), id_11441(var3) ? 1 : 0);
                }
            }

            if (var3.id_10273()) {
                Cls_349 var4 = var3.id_9600();
                if (var1.method_34582("SmokeColor") != null) {
                    var1.method_34582("SmokeColor")
                        .method_1249(
                            var4.id_0349() / Float.intBitsToFloat(Integer.rotateLeft(-973929306 ^ -1044056922, 4)),
                            var4.id_0325() / Float.intBitsToFloat(Integer.reverse(-2032475684) ^ 2029542241),
                            id_7436(var4) / Float.intBitsToFloat(Integer.rotateLeft(2094827594 ^ 2094892470, 14))
                        );
                }

                if (var1.method_34582(
                        Cls_268("㹧∲䗭楎购낺푸", id_7992(631545353) ^ -1686477449, -966998987 ^ 693328549, Integer.reverse(2072529473) ^ 298976291).concat("tensity")
                    )
                    != null) {
                    var1.method_34582("SmokeIn".concat("tensity")).method_1251(var3.id_11442());
                }

                if (var1.method_34582("Time") != null) {
                    var1.method_34582("Time")
                        .method_1251((float)(System.nanoTime() / Double.longBitsToDouble(-7450580328277391847L ^ -2785487572640250343L)) * var3.id_11443());
                }
            }
        }
    }

    public float id_11405(float var1, float var2) {
        int var3 = 2101097735;
        var3 = Integer.rotateLeft(var3 * -1603665647, 13) ^ -1267412455;
        var3 = Float.floatToIntBits(var1) ^ var3;
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ 1701931271;
        if ((var4 ^ var3) != 1701931271) {
            int var10000 = (407723008 ^ var3) + 1947085367;
        }

        return class_3532.method_15363(
            Float.intBitsToFloat(Integer.rotateLeft(770426269 ^ 770427485, 18))
                + var1 * Float.intBitsToFloat(Integer.rotateLeft(-1485244303 ^ 522785871, 24))
                + var2 * Float.intBitsToFloat(-710478218 + 1754356598),
            0.0F,
            1.0F
        );
    }

    public void Cls_043(int var1, int var2) {
        int var5 = 0;
        int var3 = -1870284440;
        var3 = Integer.rotateLeft(var3 * -2096735057, 14) ^ 1909950365;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight(var2 ^ var3, 21);
        int var4 = -1591093675 * -762494043 + 487675481 ^ var3 ^ -1569390025 ^ -1569390025;

        while (true) {
            switch (((var4 ^ var3) - 487675481) * 308538413) {
                case -1591093675:
                    int var74 = (Integer.rotateLeft(-457908751 ^ var3, 15) + -1237024918) * -457908751;
                    var74 = (int)(2740004743980313423L ^ var3 ^ 1938943788042543581L);
                    if (this.id_11402 == null) {
                        var74 = (int)(7766699828663669435L ^ var3 ^ 5026181665795439168L);
                        var4 = (int)(1587213311 * -762494043 + 487675481 ^ var3 ^ -2229058536702840814L ^ -2229058536702840814L);
                        var74 = (int)(4833788335711340231L ^ var3 ^ -2543909595581436933L);
                        var4 = (int)(-138160253 * -762494043 + 487675481 ^ var3 ^ 6063606414932288787L ^ 6063606414932288787L);
                    } else {
                        var4 = 1832283749 * -762494043 + 487675481 ^ var3;
                        var5--;
                    }
                    break;
                case -1565261741:
                    int var72 = (Integer.rotateLeft(-1141055779 ^ var3, 10) - -939746306) * -1141055779;
                    var72 = (int)(8741048034815961935L ^ var3 ^ 2067296377422569293L);
                    return;
                case -1386561431:
                    int var69 = Integer.rotateLeft(123175013 ^ var3, 3) - -403297418;
                    var69 = (int)(-4186889322410742961L ^ var3 ^ -6791284089615276517L);
                    var69 = (int)(5893814228742283454L ^ var3 ^ -1382565414158266809L);
                    var4 = (int)(-1591093675 * -762494043 + 487675481 ^ var3 ^ -4616928866001020390L ^ -4616928866001020390L);
                    var5 -= 5;
                    break;
                case -1271776815:
                    int var67 = (Integer.rotateRight(1290136507 ^ var3, 12) + 1412770528) * 1290136507;
                    if (this.id_11402 != null) {
                        try {
                            var5--;
                            if ((-8026039596578968185L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = (int)(1832283749 * -762494043 + 487675481 ^ var3 ^ 6242226670727573116L ^ 6242226670727573116L);
                        } catch (IllegalArgumentException var13) {
                            var4 = 1832283749 * -762494043 + 487675481 ^ var3 ^ 1024351357 ^ 1024351357;
                        }

                        var5 += 3;
                    } else {
                        var4 = 341167612 * -762494043 + 487675481 ^ var3;
                        var67 = Integer.rotateLeft(250064004 ^ var3, 4) - -764705993;
                        var4 = -138160253 * -762494043 + 487675481 ^ var3;
                        var5 -= 4;
                    }
                    break;
                case -1255691879:
                    int var66 = Integer.rotateRight(1523914570 ^ var3, 14) + 69955889;

                    try {
                        var5 += 3;
                        if ((-4248274965416612605L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = -1591093675 * -762494043 + 487675481 ^ var3 ^ -681995941 ^ -681995941;
                    } catch (UnsupportedOperationException var7) {
                        var4 = Integer.reverse(Integer.reverse(-1591093675 * -762494043 + 487675481 ^ var3));
                    }

                    var5 -= 3;
                    break;
                case -1041292059:
                    int var64 = Integer.rotateRight(-2118320505 ^ var3, 3) - -1170181740;
                    var4 = -1390938847 * -762494043 + 487675481 ^ var3 ^ -792629188 ^ -792629188;
                    var64 = (Integer.rotateLeft(2034736060 ^ var3, 18) - -1274447105) * 2034736061;

                    try {
                        var5++;
                        if ((-5392614025655771653L ^ var3 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var4 = -1591093675 * -762494043 + 487675481 ^ var3;
                    } catch (NoSuchElementException var11) {
                        var4 = Integer.reverse(Integer.reverse(-1591093675 * -762494043 + 487675481 ^ var3));
                    }

                    var5--;
                    break;
                case -788813244:
                    int var63 = (Integer.rotateRight(1786444122 ^ var3, 16) + -381562591) * 1786444123;
                    if (this.id_11402.field_1481 == var2) {
                        try {
                            var5 += 5;
                            if ((-3349165708433851779L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = (-1565261741 * -762494043 + 487675481 ^ var3) + 1253945116 - 1253945116;
                        } catch (IllegalArgumentException var15) {
                            var4 = (int)(-1565261741 * -762494043 + 487675481 ^ var3 ^ -4237932690316442710L ^ -4237932690316442710L);
                        }

                        var5 -= 4;
                    } else {
                        try {
                            var5 += 2;
                            if ((1204545055149919559L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = 1380961065 * -762494043 + 487675481 ^ var3;
                        } catch (UnsupportedOperationException var14) {
                            var4 = (1380961065 * -762494043 + 487675481 ^ var3) + -363463201 - -363463201;
                        }
                    }
                    break;
                case -232600526:
                    int var59 = Integer.rotateRight(1690511787 ^ var3, 15) + 939502320;
                    var4 = 1898883694 * -762494043 + 487675481 ^ var3 ^ 96369403 ^ 96369403;
                    var59 = Integer.rotateLeft(-1796147800 ^ var3, 5) + 227237523;
                    var59 = (int)(2883663478814957809L ^ var3 ^ 6070704564691402200L);
                    var4 = (int)(179629106 * -762494043 + 487675481 ^ var3 ^ 5896396109646656963L ^ 5896396109646656963L);
                    var59 = (int)(-8516657423626712548L ^ var3 ^ 9157017203472514636L);
                    var4 = (-1591093675 * -762494043 + 487675481 ^ var3) + 1984765004 - 1984765004;
                    var5 -= 4;
                    break;
                case -138160253:
                    int var56 = (Integer.rotateLeft(-1685113384 ^ var3, 6) + -625662877) * -1685113383;
                    this.id_11402 = new class_6367(var1, var2, false);
                    var4 = -1565261741 * -762494043 + 487675481 ^ var3 ^ 1710198929 ^ 1710198929;
                    var56 = Integer.rotateLeft(-1014292823 ^ var3, 11) + -1305061966;
                    var56 = (int)(88295818080349007L ^ var3 ^ -7180845457382723678L);
                    var5 -= 2;
                    break;
                case 84981970:
                    int var54 = Integer.rotateRight(973528398 ^ var3, 10) - 187853741;
                    var4 = (-383099332 * -762494043 + 487675481 ^ var3) + 2035949869 - 2035949869;
                    var54 = Integer.rotateLeft(-1747321880 ^ var3, 5) + 1740841043;
                    var4 = Integer.reverse(Integer.reverse(-1591093675 * -762494043 + 487675481 ^ var3));
                    var5 += 4;
                    break;
                case 151942605:
                    int var52 = Integer.rotateLeft(210528140 ^ var3, 4) - -1990317777;
                    var4 = 1664323684 * -762494043 + 487675481 ^ var3;
                    var52 = Integer.rotateRight(-1990937878 ^ var3, 4) + -1516287599;
                    var4 = Integer.reverse(Integer.reverse(-1591093675 * -762494043 + 487675481 ^ var3));
                    break;
                case 490447391:
                    int var49 = Integer.rotateLeft(-883679379 ^ var3, 12) - -1551012498;
                    var49 = (int)(713452548808567631L ^ var3 ^ -6930895678063657444L);
                    var4 = 1498011295 * -762494043 + 487675481 ^ var3 ^ 964582958 ^ 964582958;
                    var49 = (Integer.rotateLeft(1667831676 ^ var3, 15) - 236418879) * 1667831677;

                    try {
                        var5 += 4;
                        var4 = Integer.reverse(Integer.reverse(-1591093675 * -762494043 + 487675481 ^ var3));
                    } catch (ArithmeticException var9) {
                        var4 = -1591093675 * -762494043 + 487675481 ^ var3 ^ -732719591 ^ -732719591;
                    }

                    var5 -= 3;
                    break;
                case 562884887:
                    int var47 = (Integer.rotateLeft(1407141460 ^ var3, 13) - 744956775) * 1407141461;
                    var47 = (int)(6273817743581701032L ^ var3 ^ -2698214976795507725L);
                    var4 = Integer.reverse(Integer.reverse(-1591093675 * -762494043 + 487675481 ^ var3));
                    var5 -= 3;
                    break;
                case 872881664:
                    int var42 = (Integer.rotateLeft(1728470612 ^ var3, 15) - 2116225895) * 1728470613;
                    var4 = Integer.reverse(Integer.reverse(-1649858337 * -762494043 + 487675481 ^ var3));
                    var42 = Integer.rotateLeft(-285369979 ^ var3, 16) - -183290282;
                    var42 = (int)(3192831924910746447L ^ var3 ^ -7926191195712522929L);
                    var42 = (int)(-1738247393317286278L ^ var3 ^ -64766088594693616L);
                    var4 = Integer.reverse(Integer.reverse(1972235306 * -762494043 + 487675481 ^ var3));
                    var42 = (int)(1790915512641401724L ^ var3 ^ -4240174475705869212L);
                    var4 = (-1591093675 * -762494043 + 487675481 ^ var3) + -530434253 - -530434253;
                    var5 -= 5;
                    break;
                case 897309261:
                    int var41 = (Integer.rotateLeft(-137410412 ^ var3, 17) - 108488999) * -137410411;

                    try {
                        if ((-1500957527581483515L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = (-1591093675 * -762494043 + 487675481 ^ var3) + -78043814 - -78043814;
                    } catch (IllegalArgumentException var8) {
                        var4 = -1591093675 * -762494043 + 487675481 ^ var3;
                    }

                    var5 += 2;
                    break;
                case 1283284644:
                    int var37 = (Integer.rotateLeft(51958421 ^ var3, 3) - 1683955526) * 51958421;
                    var37 = (int)(-4491640616684033201L ^ var3 ^ 297381723865886341L);
                    var37 = (int)(8169801794857984621L ^ var3 ^ 1410782288341192464L);
                    var4 = Integer.reverse(Integer.reverse(128137404 * -762494043 + 487675481 ^ var3));
                    var37 = (int)(-6118458554547487565L ^ var3 ^ 4740578251158649852L);
                    var4 = (int)(-1591093675 * -762494043 + 487675481 ^ var3 ^ 2573662570503262086L ^ 2573662570503262086L);
                    var5 += 4;
                    break;
                case 1380961065:
                    int var36 = (Integer.rotateRight(1517066963 ^ var3, 14) + -142319928) * 1517066963;
                    this.id_11402.method_1234(var1, var2);
                    var4 = (int)(-1565261741 * -762494043 + 487675481 ^ var3 ^ -849114921425405130L ^ -849114921425405130L);
                    var5 += 2;
                    break;
                case 1521888073:
                    int var34 = (Integer.rotateLeft(392007676 ^ var3, 5) - -659419457) * 392007677;
                    var4 = (int)(-793032264 * -762494043 + 487675481 ^ var3 ^ 6456363928357217164L ^ 6456363928357217164L);
                    var34 = (Integer.rotateLeft(392144592 ^ var3, 5) + -655175061) * 392144593;

                    try {
                        var4 = (-1591093675 * -762494043 + 487675481 ^ var3) + -2030276795 - -2030276795;
                    } catch (IllegalArgumentException var10) {
                        var4 = (-1591093675 * -762494043 + 487675481 ^ var3) + -801961263 - -801961263;
                    }

                    var5 -= 5;
                    break;
                case 1540272362:
                    int var33 = Integer.rotateRight(1421565126 ^ var3, 13) - 1192090421;

                    try {
                        var5 += 5;
                        if ((7475839182202189111L ^ var3 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var4 = -1591093675 * -762494043 + 487675481 ^ var3 ^ -1973864258 ^ -1973864258;
                    } catch (UnsupportedOperationException var6) {
                        var4 = Integer.reverse(Integer.reverse(-1591093675 * -762494043 + 487675481 ^ var3));
                    }
                    break;
                case 1832283749:
                    int var31 = (Integer.rotateLeft(-2074729324 ^ var3, 3) - 181144871) * -2074729323;
                    if (this.id_11402.field_1482 == var1) {
                        var4 = Integer.reverse(Integer.reverse(-788813244 * -762494043 + 487675481 ^ var3));
                        var31 = (Integer.rotateRight(1050239186 ^ var3, 10) + -1729079127) * 1050239187;
                        var5 -= 2;
                    } else {
                        try {
                            var4 = 1380961065 * -762494043 + 487675481 ^ var3;
                        } catch (IllegalStateException var12) {
                            var4 = 1380961065 * -762494043 + 487675481 ^ var3;
                        }
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateRight(257412947 ^ var3, 4) + -536888760) * 257412947;
                    var4 = -1591093675 * -762494043 + 487675481 ^ var3 ^ -1411400065 ^ -1411400065;
            }
        }
    }

    public float id_11406(float var1) {
        try {
            int var2 = 1229603518;
            var2 = Integer.rotateLeft(var2 * 723255713, 22) ^ 890385199;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 26);
            var2 = Float.floatToIntBits(var1) ^ var2;
            int var3 = var2 ^ 1478705725;
            if ((var3 ^ var2) != 1478705725) {
                int var10000 = (292094083 ^ var2) + -1607866300;
            }

            if ((716 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        return class_3532.method_15363(
            Float.intBitsToFloat(Integer.rotateLeft(1625909505 ^ -1406904819, 16))
                - var1 * Float.intBitsToFloat(Integer.rotateLeft(-1785234033 ^ 1721581822, 29)),
            0.0F,
            1.0F
        );
    }

    public long id_11415(class_310 var1) {
        int var5 = id_5833.id_7034(-835621144);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ 539896340;
        if ((var6 ^ var5) != 539896340) {
            int var10000 = (Integer.rotateLeft(-299940612 ^ var5, 16) - -634979905) * -299940611;
        }

        long var2 = var1.field_1687 != null ? var1.field_1687.method_8510() : 0L;
        int var4 = Math.round(var1.method_61966().method_60637(false) * Float.intBitsToFloat(1814292378 ^ 708814746));
        return var2 << (Integer.reverse(1098482207) ^ -129917294) ^ var4 & (8184117277968135564L ^ 8184117277968140915L);
    }

    private static int id_11396(int var0, int var1) {
        int var2 = 521408479;
        var2 = Integer.rotateLeft(var2 * 1794795593, 8) ^ 1841526330;
        var2 = Integer.rotateLeft(var0 ^ var2, 27);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -545634166;
        if ((var3 ^ var2) != -545634166) {
            int var10000 = (-1066514603 ^ var2) + 1060740139;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static List id_11425(Collection var0) {
        int var1 = -784439427;
        var1 = Integer.rotateLeft(var1 * 105722333, 24) ^ -1824809133;
        int var2 = var1 ^ -570963180;
        if ((var2 ^ var1) != -570963180) {
            int var10000 = (214543465 ^ var1) + -1439862496;
        }

        return List.copyOf(var0);
    }

    private static class_284 Cls_040(class_5944 var0, String var1) {
        int var2 = 1113835088;
        var2 = Integer.rotateLeft(var2 * -1331785137, 5) ^ 497842513;
        int var3 = var2 ^ -1239007757;
        if ((var3 ^ var2) != -1239007757) {
            int var10000 = (-196740189 ^ var2) - -421211955;
        }

        return var0.method_34582(var1);
    }

    private static int id_0185(int var0, int var1) {
        int var2 = id_5833.id_7034(-1987946012);
        var2 = Integer.rotateLeft(var0 ^ var2, 12);
        int var3 = var2 ^ -1063202769;
        if ((var3 ^ var2) != -1063202769) {
            int var10000 = Integer.rotateRight(1227000267 ^ var2, 12) + -544452912;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11444(String var0, int var1, int var2, int var3) {
        int var4 = -558695838;
        var4 = Integer.rotateLeft(var4 * -90794783, 20) ^ -2025453818;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ 426150014;
        if ((var5 ^ var4) != 426150014) {
            int var10000 = (-942378468 ^ var4) - 1881368275;
        }

        return Cls_268(var0, var1, var2, var3);
    }

    private static int id_11435(int var0) {
        int var1 = 1104645192;
        var1 = Integer.rotateLeft(var1 * -16469251, 9) ^ 1588728767;
        int var2 = var1 ^ -1872118816;
        if ((var2 ^ var1) != -1872118816) {
            int var10000 = (-776063064 ^ var1) + 302755086;
        }

        return Integer.reverse(var0);
    }

    private static String id_11445(String var0, int var1, int var2, int var3) {
        int var4 = -256640658;
        var4 = Integer.rotateLeft(var4 * -312742511, 28) ^ -1421632282;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 2);
        int var5 = var4 ^ 1463781405;
        if ((var5 ^ var4) != 1463781405) {
            int var10000 = (-1483968141 ^ var4) + 948449034;
        }

        return Cls_268(var0, var1, var2, var3);
    }

    private static String id_11446(String var0, int var1, int var2, int var3) {
        int var4 = -1121122187;
        var4 = Integer.rotateLeft(var4 * 603717879, 15) ^ -1897707021;
        var4 = Integer.rotateLeft(var1 ^ var4, 21);
        var4 = var2 ^ var4;
        int var5 = var4 ^ -2078183818;
        if ((var5 ^ var4) != -2078183818) {
            int var10000 = (957113859 ^ var4) + -3008251;
        }

        return Cls_268(var0, var1, var2, var3);
    }

    private static float Cls_301(Cls_349 var0) {
        int var1 = id_5833.id_7034(1147313903);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 20);
        int var2 = var1 ^ 326361085;
        if ((var2 ^ var1) != 326361085) {
            int var10000 = (Integer.rotateRight(1460748562 ^ var1, 13) + -1888190359) * 1460748563;
        }

        return var0.id_0349();
    }

    private static int id_11431(int var0, int var1) {
        int var2 = id_5833.id_7034(746730831);
        var2 = Integer.rotateLeft(var1 ^ var2, 3);
        int var3 = var2 ^ -363634349;
        if ((var3 ^ var2) != -363634349) {
            int var10000 = (Integer.rotateLeft(-959359972 ^ var2, 11) - 397856415) * -959359971;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static class_284 id_11432(class_5944 var0, String var1) {
        int var2 = -448878410;
        var2 = Integer.rotateLeft(var2 * -1060506369, 27) ^ -1727957152;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 11);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -409802568;
        if ((var3 ^ var2) != -409802568) {
            int var10000 = (44843022 ^ var2) - -523439160;
        }

        return var0.method_34582(var1);
    }

    private static String Cls_268(String var0, int var1, int var2, int var3) {
        int var6 = id_5833.id_7034(1226785904);
        var6 = var1 ^ var6;
        var6 = var2 ^ var6;
        int var7 = var6 ^ -1050496474;
        if ((var7 ^ var6) != -1050496474) {
            int var10000 = (Integer.rotateRight(-2005010858 ^ var6, 4) - -1952549979) * -2005010857;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1076821200 ^ var2 - var5) + id_0951, 8) ^ id_11403 + var5 * -457776219);
        }

        return new String(var4);
    }

    private static Object id_11424(Field var0, Object var1) {
        int var2 = 579004650;
        var2 = Integer.rotateLeft(var2 * -1112197581, 10) ^ -498537914;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 22);
        int var3 = var2 ^ -1731292537;
        if ((var3 ^ var2) != -1731292537) {
            int var10000 = (-1169393043 ^ var2) + 759205817;
        }

        try {
            return var0.get(var1);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    private static void id_2997() {
        int var0 = 1817771230;
        var0 = Integer.rotateLeft(var0 * -1207102305, 28) ^ 1908120644;
        int var1 = var0 ^ 495043815;
        if ((var1 ^ var0) != 495043815) {
            int var10000 = (1910061113 ^ var0) - 1633680478;
        }

        Cls_834.id_0022();
    }

    private static void id_11434(class_284 var0, float var1) {
        int var2 = id_5833.id_7034(1476447053);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -522672786;
        if ((var3 ^ var2) != -522672786) {
            int var10000 = Integer.rotateRight(-1193775581 ^ var2, 10) + 1720907128;
        }

        var0.method_1251(var1);
    }

    private static void id_8653(class_284 var0, float var1) {
        int var2 = 2013139972;
        var2 = Integer.rotateLeft(var2 * -1483770671, 21) ^ 608509681;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 12);
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 17);
        int var3 = var2 ^ 232288146;
        if ((var3 ^ var2) != 232288146) {
            int var10000 = (2049342358 ^ var2) - 1372700660;
        }

        var0.method_1251(var1);
    }

    private static float id_11436(Cls_833 var0) {
        int var1 = 364639873;
        var1 = Integer.rotateLeft(var1 * -1868412307, 9) ^ -1126913447;
        int var2 = var1 ^ 548025079;
        if ((var2 ^ var1) != 548025079) {
            int var10000 = (890356854 ^ var1) - 1083849115;
        }

        return var0.id_11447();
    }

    private static class_284 id_11429(class_5944 var0, String var1) {
        int var2 = id_5833.id_7034(763281183);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 11);
        int var3 = var2 ^ -1347615033;
        if ((var3 ^ var2) != -1347615033) {
            int var10000 = (Integer.rotateLeft(-2100053544 ^ var2, 3) + -603905949) * -2100053543;
        }

        return var0.method_34582(var1);
    }

    private static String[] ywsq8y3v(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_11448(String var0, int var1, int var2, int var3) {
        int var4 = -70673925;
        var4 = Integer.rotateLeft(var4 * -914117651, 11) ^ 362642314;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 6);
        var4 = var1 ^ var4;
        int var5 = var4 ^ 2072423450;
        if ((var5 ^ var4) != 2072423450) {
            int var10000 = (-2142292511 ^ var4) - -810179452;
        }

        return Cls_268(var0, var1, var2, var3);
    }

    private static boolean id_11441(Cls_833 var0) {
        int var1 = 143091004;
        var1 = Integer.rotateLeft(var1 * -887282519, 11) ^ 304664435;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -967916894;
        if ((var2 ^ var1) != -967916894) {
            int var10000 = (-825645154 ^ var1) + 563610152;
        }

        return var0.id_11449();
    }

    private static int id_11439(int var0) {
        int var1 = 746184032;
        var1 = Integer.rotateLeft(var1 * 291570549, 10) ^ -125776997;
        var1 = Integer.rotateRight(var0 ^ var1, 9);
        int var2 = var1 ^ 203535427;
        if ((var2 ^ var1) != 203535427) {
            int var10000 = (542664995 ^ var1) + -269355692;
        }

        return Integer.reverse(var0);
    }
}
