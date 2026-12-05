package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Random;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public class Cls_105 implements Cls_288 {
    private final float[] id_2205 = new float[Integer.rotateLeft(-293749765 ^ 511556603, 5)];
    private int id_2206 = 0;
    private int id_2207 = 0;
    private int id_2208 = 0;
    private final Random id_2209 = new Random();
    private static final int id_0992 = -800397525;
    private static final int id_2210 = 1668557835;
    private static final int zocigugtri = -120518120;
    private static final int mwodk2oboo7 = -554499736;

    public Cls_105() {
        this.id_0401();
    }



    private float id_2211(float var1, float var2, float var3) {
        int var9 = -556481366;
        var9 = Integer.rotateLeft(var9 * 1017831573, 23) ^ 19928703;
        var9 = Float.floatToIntBits(var1) ^ var9;
        var9 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var9, 13);
        int var10 = var9 ^ -1670295751;
        if ((var10 ^ var9) != -1670295751) {
            int var10000 = (1118145427 ^ var9) - 914171589;
        }

        float var4 = class_3532.method_15363(var3, 0.0F, 1.0F);
        float var5 = id_0406.id_1475(var1, var2);
        if (id_2212(var5) < Float.intBitsToFloat(-25486159 ^ -1048896335)) {
            return var2;
        }

        float var6 = var1 + var5 * var4;
        float var7 = this.id_2213(var1, var6);
        float var8 = id_2214(var7, var2);
        return Math.abs(var8) < Float.intBitsToFloat(Integer.rotateLeft(2047543984 ^ -2113205583, 29)) ? var2 : var7;
    }

    @Override
    public void Cls_787(class_1309 var1) {
        int var3 = Cls_386.id_1255(-1196870204);
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ 715005257;
        if ((var4 ^ var3) != 715005257) {
            int var10000 = Integer.rotateLeft(-1841878899 ^ var3, 5) - -1190426546;
            var10000 = (int)(5802191786077383503L ^ var3 ^ -1148273756519985958L);
        }

        float var2 = mc.field_1724 != null ? mc.field_1724.method_36455() : 0.0F;
        Arrays.fill(this.id_2205, var2);
        this.id_2206 = 0;
    }

    @Override
    public void id_0401() {
        int var2 = Cls_386.id_1255(-544216129);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 9);
        int var3 = var2 ^ 872545216;
        if ((var3 ^ var2) != 872545216) {
            int var10000 = (Integer.rotateRight(-343011201 ^ var2, 16) - -1970168164) * -343011201;
        }

        float var1 = mc.field_1724 != null ? mc.field_1724.method_36455() : 0.0F;
        Arrays.fill(this.id_2205, var1);
        this.id_2206 = 0;
        this.id_2207 = 0;
        this.id_2208 = 0;
    }

    @Override
    public int id_2215(Cls_772 var1, Cls_772 var2) {
        if (var1 != null && var2 != null) {
            float var3 = Math.abs(id_0406.id_1475(var1.id_0036(), var2.id_0036()));
            float var4 = Math.abs(var2.id_0029() - var1.id_0029());
            int var5 = (int)Math.ceil(Math.max(var3 / 45.0F, var4 / 25.0F));
            return class_3532.method_15340(var5, 0, 8);
        } else {
            return 0;
        }
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null) {
            System.arraycopy(this.id_2205, 0, this.id_2205, 1, 29);
            this.id_2205[0] = var2.id_0029();
            this.id_2206++;
            if (var4) {
                this.id_2208 = 2;
            } else if (this.id_2208 > 0) {
                this.id_2208--;
            }

            float var6 = (mc.field_1724 != null ? mc.field_1724.field_6012 : 0) + (mc.method_61966() != null ? mc.method_61966().method_60637(false) : 0.0F);
            float var7 = (float)(Math.sin(var6 * 0.4000000008323731) * 3.0 + Math.sin(var6 * 0.9500002390239708 + 1.4000004888461306) * 2.0);
            float var8 = (float)(Math.cos(var6 * 0.5 + 0.7000001555309916) * 0.5 + Math.cos(var6 * 0.7800000620494261 + 3.10000031689524) * 1.5);
            int var9 = class_3532.method_15340(10 - this.id_2206, 0, 29);
            float var10 = this.id_2205[var9] + var8 * 1.5F;
            float var11 = this.id_2211(var1.id_0029(), var10, this.id_2216(0.1F, 0.5F));
            float var12 = this.id_2211(var1.id_0036(), var2.id_0036() + var7, this.id_2216(0.1F, 0.4F));
            boolean var13 = var4 || this.id_2208 > 0;
            if (var13) {
                if (!var5) {
                    var12 = var2.id_0036();
                    var11 = var2.id_0029();
                }

                var7 = class_3532.method_15363(var7, -0.05F, 0.05F);
                var8 = class_3532.method_15363(var8, -0.05F, 0.05F);
            }

            if (this.id_2206 <= 4 && this.id_2207 % 2 == 0 && mc.field_1724 != null && !var4) {
                var12 = mc.field_1724.method_36454();
            }

            if (var4) {
                this.id_2207++;
                this.id_2206 = 0;
            }

            float var14 = var12 + var7;
            float var15 = class_3532.method_15363(var11 + var8, -90.0F, 90.0F);
            return new Cls_772(var14, var15);
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    private static String[] qs4oq01qe6xms(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite p3y9cvsn0xb(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ zocigugtri ^ var1.hashCode()) + var5 + mwodk2oboo7 + var8 ^ zocigugtri, 28) + mwodk2oboo7
                );
            }

            String[] var9 = qs4oq01qe6xms(new String(var7));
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

    @Override
    public float id_0417() {
        int var1 = Cls_386.id_1255(-2046830526);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 901924240;
        if ((var2 ^ var1) != 901924240) {
            int var10000 = (Integer.rotateRight(-1338139182 ^ var1, 9) + 1540602793) * -1338139181;
        }

        return id_2217(-800179036 ^ -1853473628);
    }

    @Override
    public float id_0418() {
        int var1 = 160578600;
        var1 = Integer.rotateLeft(var1 * 541635639, 8) ^ -1979925628;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1943607769;
        if ((var2 ^ var1) != 1943607769) {
            int var10000 = (2051745265 ^ var1) - 1998094467;
        }

        return id_2218(-787525772 + 1898229900);
    }

    private static CallSite id_2219(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1220605577;
            var15 = Integer.rotateLeft(var15 * -2069931833, 27) ^ 674513743;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 23);
            int var16 = var15 ^ -817464778;
            if ((var16 ^ var15) != -817464778) {
                int var10000 = (-2021225281 ^ var15) + 550363453;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0992 ^ var1.hashCode()) + var5 + id_2210 + var8 ^ id_0992, 12) + id_2210);
            }

            String[] var9 = id_2220(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private float id_2213(float var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        int var5 = 0;
        float var6 = 0.0F;
        int var9 = 0;
        int var7 = -813564551;
        var7 = Integer.rotateLeft(var7 * -1756110373, 9) ^ -1887627089;
        int var8 = (var7 ^ 1026989995) + 1523230956 - 1523230956;

        while (true) {
            var9 = var8 ^ var7;
            switch (var9 & 7) {
                case 0:
                    if (var9 == 858274192) {
                        return var6;
                    }
                    break;
                case 1:
                    if (var9 == 111212177) {
                        int var80 = (Integer.rotateRight(1082924474 ^ var7, 11) + -715835199) * 1082924475;
                        var6 = var2;
                        var8 = var7 ^ 2112408057;
                        var80 = (Integer.rotateLeft(-1924937264 ^ var7, 4) + 529731435) * -1924937263;
                        var8 = Integer.reverse(Integer.reverse(var7 ^ 858274192));
                        var9 -= 5;
                        continue;
                    }
                    break;
                case 2:
                    if (var9 == 570357530) {
                        int var77 = (Integer.rotateLeft(-223029323 ^ var7, 17) - 1749270054) * -223029323;
                        var77 = (int)(3460586989371583311L ^ var7 ^ 1035972062754754013L);
                        var8 = Integer.reverse(Integer.reverse(var7 ^ 1401344031));
                        var77 = (Integer.rotateRight(-1925615010 ^ var7, 4) - 508721309) * -1925615009;

                        try {
                            var9 -= 3;
                            if ((8685543587479766373L ^ var7 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var8 = (int)(var7 ^ 1026989995 ^ 5502297577728641447L ^ 5502297577728641447L);
                        } catch (UnsupportedOperationException var14) {
                            var8 = var7 ^ 1026989995 ^ 2069773226 ^ 2069773226;
                        }
                        continue;
                    }

                    if (var9 == 548014362) {
                        int var76 = (Integer.rotateLeft(1466605048 ^ var7, 13) + -1706639293) * 1466605049;

                        try {
                            var9--;
                            var8 = (int)(var7 ^ 1026989995 ^ 5577989306428232065L ^ 5577989306428232065L);
                        } catch (ArithmeticException var11) {
                            var8 = (int)(var7 ^ 1026989995 ^ 7268809237409275297L ^ 7268809237409275297L);
                        }

                        var9 -= 3;
                        continue;
                    }
                    break;
                case 3:
                    if (var9 == 1012475699) {
                        int var74 = Integer.rotateRight(-1516773725 ^ var7, 7) + 297899256;
                        var8 = var7 ^ -713894348;
                        var74 = (Integer.rotateRight(1380842811 ^ var7, 13) + -70301344) * 1380842811;
                        var8 = (var7 ^ 1026989995) + -231915892 - -231915892;
                        var9 -= 3;
                        continue;
                    }

                    if (var9 == 1487815419) {
                        int var68 = (Integer.rotateLeft(1886045749 ^ var7, 17) - -1588879450) * 1886045749;
                        var68 = (int)(-5559579355751584945L ^ var7 ^ 3269757477930453089L);
                        if (!Float.isFinite(var3)) {
                            var68 = (int)(-4568248764670062779L ^ var7 ^ 6816000954566716645L);
                            var8 = var7 ^ -810257419;
                            var68 = (int)(718515701221654084L ^ var7 ^ -6844718246534332896L);
                            var8 = Integer.reverse(Integer.reverse(var7 ^ 111212177));
                            var9 -= 3;
                        } else {
                            var68 = (int)(-5085704056967036849L ^ var7 ^ 1965042632719130374L);
                            var8 = var7 ^ -1697414641;
                            var68 = (int)(-1705959505922084083L ^ var7 ^ -8012840436756611721L);
                            var8 = var7 ^ 1186019191 ^ -564274448 ^ -564274448;
                        }
                        continue;
                    }

                    if (var9 == 306507987) {
                        int var67 = (Integer.rotateLeft(1280506332 ^ var7, 12) - 1114235103) * 1280506333;

                        try {
                            var9 -= 4;
                            if ((-4641512124703027263L ^ var7 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var8 = (int)(var7 ^ 1026989995 ^ -2476496696964811948L ^ -2476496696964811948L);
                        } catch (ArithmeticException var13) {
                            var8 = (var7 ^ 1026989995) + -1265530722 - -1265530722;
                        }

                        var9 += 4;
                        continue;
                    }

                    if (var9 == 1026989995) {
                        int var64 = (Integer.rotateRight(630683799 ^ var7, 7) - -1850394236) * 630683799;
                        var3 = id_0406.id_2221();
                        if (var3 <= Float.intBitsToFloat(-2049135677 - 1347843078)) {
                            var8 = (var7 ^ 53397869) + -1034014123 - -1034014123;
                            var64 = Integer.rotateLeft(-1992677215 ^ var7, 4) + -1570207046;
                            var64 = (int)(5442748154918529871L ^ var7 ^ -1132511157824177472L);
                            var8 = (int)(var7 ^ 111212177 ^ -9067369739621054779L ^ -9067369739621054779L);
                            var9 += 5;
                        } else {
                            try {
                                var9--;
                                if ((1629581005189895433L ^ var7 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var8 = (var7 ^ 1487815419) + 2045522816 - 2045522816;
                            } catch (NoSuchElementException var15) {
                                var8 = (int)(var7 ^ 1487815419 ^ 769666405637934812L ^ 769666405637934812L);
                            }

                            var9 += 5;
                        }
                        continue;
                    }

                    if (var9 == -946016477) {
                        int var62 = Integer.rotateRight(-1599896186 ^ var7, 7) - 2016070261;
                        var8 = var7 ^ 232240027 ^ 434849213 ^ 434849213;
                        var62 = Integer.rotateRight(253079279 ^ var7, 4) - -671232468;

                        try {
                            var9 += 3;
                            if ((-5361746087830231773L ^ var7 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var8 = var7 ^ 1026989995;
                        } catch (ArithmeticException var12) {
                            var8 = (var7 ^ 1026989995) + 66211245 - 66211245;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var9 == 1371240908) {
                        int var61 = Integer.rotateLeft(466149856 ^ var7, 6) + 1638988123;
                        var8 = (var7 ^ 1026989995) + 531559847 - 531559847;
                        continue;
                    }
                    break;
                case 5:
                    if (var9 == 321528317) {
                        int var58 = (Integer.rotateRight(-1852394410 ^ var7, 5) - -1516407387) * -1852394409;
                        var8 = (int)(var7 ^ -93479698 ^ 4102983794106315249L ^ 4102983794106315249L);
                        var58 = Integer.rotateLeft(-269174647 ^ var7, 16) + 318765010;
                        var58 = (int)(3262319943094692687L ^ var7 ^ -3451864965919934627L);

                        try {
                            var9++;
                            if ((8319680791694653095L ^ var7 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var8 = var7 ^ 1026989995 ^ 109868703 ^ 109868703;
                        } catch (IllegalArgumentException var10) {
                            var8 = var7 ^ 1026989995;
                        }

                        var9 += 3;
                        continue;
                    }
                    break;
                case 6:
                    if (var9 == 1689335998) {
                        int var55 = (Integer.rotateLeft(470466097 ^ var7, 6) + 1772791594) * 470466097;
                        var55 = (int)(-2398149157180871857L ^ var7 ^ -2492598245290143583L);
                        var55 = (int)(-6660833362289278765L ^ var7 ^ 1423478234124708558L);
                        var8 = var7 ^ 1026989995;
                        var9 += 4;
                        continue;
                    }

                    if (var9 == -1039055338) {
                        int var52 = Integer.rotateRight(-891544666 ^ var7, 12) - -1794836395;
                        var52 = (int)(-4190762726972316017L ^ var7 ^ 3058239983094081151L);
                        var8 = Integer.reverse(Integer.reverse(var7 ^ 115466929));
                        var52 = (int)(-711557199169418805L ^ var7 ^ -1617239806504320623L);
                        var8 = var7 ^ 1026989995 ^ -1446863639 ^ -1446863639;
                        var9--;
                        continue;
                    }
                    break;
                case 7:
                    if (var9 == 1991559575) {
                        int var49 = (Integer.rotateLeft(-1157162819 ^ var7, 10) - -1439064546) * -1157162819;
                        var49 = (int)(8770116510914243407L ^ var7 ^ -8038781186396823878L);
                        var8 = var7 ^ -1509395086;
                        var49 = Integer.rotateRight(938570055 ^ var7, 9) - -895854892;
                        var8 = var7 ^ 1026989995;
                        var9 -= 4;
                        continue;
                    }

                    if (var9 == 1186019191) {
                        int var47 = Integer.rotateLeft(-72112147 ^ var7, 18) - 2132735214;
                        var47 = (int)(4107575124764715855L ^ var7 ^ -1238345749067341869L);
                        var4 = var2 - var1;
                        var5 = Math.round(var4 / var3);
                        var6 = var1 + var5 * var3;

                        try {
                            if ((586348983113237697L ^ var7 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var8 = (int)(var7 ^ 858274192 ^ 2492769312297815570L ^ 2492769312297815570L);
                        } catch (IllegalStateException var16) {
                            var8 = (int)(var7 ^ 858274192 ^ -1285880577280744354L ^ -1285880577280744354L);
                        }
                        continue;
                    }

                    if (var9 == 1122588679) {
                        int var10000 = Integer.rotateLeft(-1633131131 ^ var7, 6) - 985786966;
                        var10000 = (int)(6636840992686533455L ^ var7 ^ 7638249116479854052L);
                        var8 = (var7 ^ 1026989995) + 1462605295 - 1462605295;
                        var10000 = (Integer.rotateRight(-752348997 ^ var7, 13) + -1774737952) * -752348997;
                        var9 += 4;
                        continue;
                    }
            }

            int var82 = (Integer.rotateRight(-2083769958 ^ var7, 3) + -99114783) * -2083769957;
            var8 = (int)(var7 ^ 1026989995 ^ 8668803319928202040L ^ 8668803319928202040L);
        }
    }

    private float id_2216(float var1, float var2) {
        int var3 = 1567630409;
        var3 = Integer.rotateLeft(var3 * -911870435, 16) ^ -1953676088;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 20);
        int var4 = var3 ^ -602994387;
        if ((var4 ^ var3) != -602994387) {
            int var10000 = (-2122371740 ^ var3) - -1194789598;
        }

        return var1 + this.id_2209.nextFloat() * (var2 - var1);
    }

    private static float id_2217(int var0) {
        int var1 = -753608030;
        var1 = Integer.rotateLeft(var1 * 732392413, 6) ^ 959339298;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 676605380;
        if ((var2 ^ var1) != 676605380) {
            int var10000 = (-79628442 ^ var1) - 1674210040;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_2214(float var0, float var1) {
        int var2 = 980323314;
        var2 = Integer.rotateLeft(var2 * -580287811, 22) ^ -867911187;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var2, 20);
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 217996085;
        if ((var3 ^ var2) != 217996085) {
            int var10000 = (915460295 ^ var2) + -1812012105;
        }

        return id_0406.id_1475(var0, var1);
    }

    private static float id_2212(float var0) {
        int var1 = 1984657154;
        var1 = Integer.rotateLeft(var1 * -1701459485, 9) ^ 1622804952;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ 2014803713;
        if ((var2 ^ var1) != 2014803713) {
            int var10000 = (240910339 ^ var1) - -1917776145;
        }

        return Math.abs(var0);
    }

    private static String[] id_2220(String var0) {
        int var5 = -1540310464;
        var5 = Integer.rotateLeft(var5 * 2023936163, 19) ^ -1426770036;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -199177141;
        if ((var6 ^ var5) != -199177141) {
            int var10000 = (1343256075 ^ var5) + -1768646460;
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

    private static float id_2218(int var0) {
        int var1 = -1030922870;
        var1 = Integer.rotateLeft(var1 * -704119211, 7) ^ -2071191179;
        int var2 = var1 ^ -1053209992;
        if ((var2 ^ var1) != -1053209992) {
            int var10000 = (62134258 ^ var1) + 202671810;
        }

        return Float.intBitsToFloat(var0);
    }
}
