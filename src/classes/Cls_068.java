package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.security.SecureRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public class Cls_068 implements Cls_288 {
    private final SecureRandom id_1464 = new SecureRandom();
    private int id_1465;
    private int id_1466;
    private float id_1467;
    private float id_1468;
    private static final int id_1469 = 141595760;
    private static final int id_1470 = 123540519;
    private static final int ocp0wat = -367005271;
    private static final int bvuvpj7jx7pav = 1495893570;



    private static CallSite id_1471(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1207146946;
            var15 = Integer.rotateLeft(var15 * -1399091327, 13) ^ -250642239;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 2101650495;
            if ((var16 ^ var15) != 2101650495) {
                int var10000 = (985087485 ^ var15) + 1142527951;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1469 ^ var1.hashCode() ^ var5 + id_1470 ^ var8 * -91640455 ^ id_1469, 15) ^ id_1470);
            }

            String[] var9 = id_1472(new String(var7));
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

    @Override
    public void Cls_787(class_1309 var1) {
        int var2 = 2039848903;
        var2 = Integer.rotateLeft(var2 * 1204167763, 3) ^ 1344599194;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 7);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 16);
        int var3 = var2 ^ -1687198690;
        if ((var3 ^ var2) != -1687198690) {
            int var10000 = (-486868007 ^ var2) - -121945236;
        }

        this.id_1466 = 0;
    }

    @Override
    public void id_0401() {
        int var1 = id_1473.id_1474(706324595);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 219807691;
        if ((var2 ^ var1) != 219807691) {
            int var10000 = (Integer.rotateLeft(654333880 ^ var1, 7) + -1117241725) * 654333881;
        }

        this.id_1465 = 0;
        this.id_1466 = 0;
        this.id_1467 = 0.0F;
        this.id_1468 = 0.0F;
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        this.id_1465++;
        this.id_1466++;
        float var6 = id_0406.id_1475(var1.id_0036(), var2.id_0036());
        float var7 = var2.id_0029() - var1.id_0029();
        if (this.id_1465 % 5 == 0) {
            float var8 = var5 ? this.id_1476(-1.0F, 1.0F) : this.id_1476(-3.0F, 3.0F);
            float var9 = var5 ? this.id_1476(-0.5F, 0.5F) : this.id_1476(-1.5F, 1.5F);
            if (Math.abs(var6) < 8.0F && Math.abs(var7) < 6.0F) {
                var8 *= 0.2F;
                var9 *= 0.2F;
            }

            float var10 = this.id_1466 > 20 ? 0.45F : 0.25F;
            this.id_1467 = class_3532.method_16439(var10, this.id_1467, var8);
            this.id_1468 = class_3532.method_16439(var10, this.id_1468, var9);
        }

        float var14 = var4 ? this.id_1476(80.0F, 130.0F) : this.id_1476(50.0F, 80.0F);
        float var15 = var4 ? this.id_1476(50.0F, 80.0F) : this.id_1476(30.0F, 50.0F);
        float var16 = class_3532.method_15363(var6 + this.id_1467, -var14, var14);
        float var11 = class_3532.method_15363(var7 + this.id_1468, -var15, var15);
        float var12 = var1.id_0036() + var16;
        float var13 = class_3532.method_15363(var1.id_0029() + var11, -90.0F, 90.0F);
        return new Cls_772(var12, var13);
    }

    private static String[] ii80o1klqxc3cn(String var0) {
        return var0.split("\u0005\u0018", -1);
    }

    private float id_1476(float var1, float var2) {
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = 83185424;
        var4 = Integer.rotateLeft(var4 * -546761895, 5) ^ -1015085498;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 28);
        var4 = Float.floatToIntBits(var1) ^ var4;
        int var5 = (int)(Integer.rotateLeft(var4 ^ 1969661674, 20) ^ 8999919674401306697L ^ 8999919674401306697L);

        while (true) {
            switch (Integer.rotateRight(var5, 20) ^ var4) {
                case -2101323089:
                    int var46 = (Integer.rotateLeft(1214627737 ^ var4, 12) + -928001342) * 1214627737;
                    var46 = (int)(-8442259579742131377L ^ var4 ^ -2434051450134284161L);
                    var5 = Integer.rotateLeft(var4 ^ 1924914005, 20) + -1362758148 - -1362758148;
                    var46 = Integer.rotateLeft(-253367415 ^ var4, 17) + 808789202;
                    var46 = (int)(3627444664934918991L ^ var4 ^ 8509695644376091007L);
                    var5 = Integer.rotateLeft(var4 ^ 1969661674, 20) ^ 1229547306 ^ 1229547306;
                    var6 += 4;
                    break;
                case -1654153290:
                    int var44 = (Integer.rotateLeft(358874109 ^ var4, 5) - -1686560034) * 358874109;
                    var44 = (int)(-2895438801632171185L ^ var4 ^ 6264651230131782259L);

                    try {
                        var6 += 4;
                        if ((-1267408893916270959L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = Integer.rotateLeft(var4 ^ 1969661674, 20);
                    } catch (IllegalStateException var11) {
                        var5 = Integer.rotateLeft(var4 ^ 1969661674, 20);
                    }

                    var6 -= 3;
                    break;
                case -1312314892:
                    int var42 = (Integer.rotateRight(-858383114 ^ var4, 12) - -766828283) * -858383113;
                    var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 549215510, 20)));
                    var42 = Integer.rotateRight(-1164751997 ^ var4, 10) + -1674329064;

                    try {
                        var6 -= 4;
                        if ((3078362288862982715L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = (int)(Integer.rotateLeft(var4 ^ 1969661674, 20) ^ -8840809133649524260L ^ -8840809133649524260L);
                    } catch (ArithmeticException var9) {
                        var5 = Integer.rotateLeft(var4 ^ 1969661674, 20) + -1165528264 - -1165528264;
                    }
                    break;
                case -206276127:
                    int var40 = (Integer.rotateLeft(-892637831 ^ var4, 12) + -1828724510) * -892637831;
                    var40 = (int)(610733921978870607L ^ var4 ^ 8933034009348914466L);

                    try {
                        var6 += 4;
                        if ((8665629316775402015L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = Integer.rotateLeft(var4 ^ 1969661674, 20) ^ -789390103 ^ -789390103;
                    } catch (IllegalStateException var8) {
                        var5 = Integer.rotateLeft(var4 ^ 1969661674, 20);
                    }

                    var6 -= 4;
                    break;
                case 152235945:
                    return var3;
                case 200750902:
                    int var39 = Integer.rotateRight(2042586767 ^ var4, 18) - -1031075188;

                    try {
                        var6 += 5;
                        if ((1317836282419688255L ^ var4 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var5 = Integer.rotateLeft(var4 ^ 1969661674, 20) + 1210889988 - 1210889988;
                    } catch (IllegalArgumentException var10) {
                        var5 = Integer.rotateLeft(var4 ^ 1969661674, 20) + 282426855 - 282426855;
                    }

                    var6 -= 2;
                    break;
                case 204636202:
                    int var37 = (Integer.rotateLeft(-159760427 ^ var4, 17) - -584361466) * -159760427;
                    var37 = (int)(3803450311601089359L ^ var4 ^ -2404778052556307392L);
                    var5 = Integer.rotateLeft(var4 ^ 1969661674, 20) + -1223061327 - -1223061327;
                    var6--;
                    break;
                case 262973211:
                    int var34 = Integer.rotateLeft(51008161 ^ var4, 3) + 1654497466;
                    var34 = (int)(-4487559281061336241L ^ var4 ^ 308640722934312608L);
                    var5 = Integer.rotateLeft(var4 ^ 1615393902, 20) ^ 1578719576 ^ 1578719576;
                    var34 = Integer.rotateRight(695178887 ^ var4, 8) - 148953492;
                    var5 = (int)(Integer.rotateLeft(var4 ^ 1969661674, 20) ^ 1308246794302270839L ^ 1308246794302270839L);
                    var6 -= 2;
                    break;
                case 576672788:
                    int var33 = (Integer.rotateRight(-50110313 ^ var4, 18) - -1480175228) * -50110313;
                    throw null;
                case 811530652:
                    int var31 = (Integer.rotateLeft(1414531060 ^ var4, 13) - 974034375) * 1414531061;
                    var3 = var1 + this.id_1464.nextFloat() * (var2 - var1);
                    var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1485765928, 20)));
                    var31 = Integer.rotateRight(893436687 ^ var4, 9) - 1999977996;
                    var5 = Integer.rotateLeft(var4 ^ 152235945, 20) ^ -2012333283 ^ -2012333283;
                    break;
                case 1332551016:
                    int var29 = (Integer.rotateRight(1949622514 ^ var4, 17) + 382000265) * 1949622515;
                    var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1969661674, 20)));
                    var29 = Integer.rotateRight(393081543 ^ var4, 5) - -626129580;
                    break;
                case 1463551119:
                    int var27 = (Integer.rotateRight(957591871 ^ var4, 10) - -306178596) * 957591871;
                    var5 = (int)(Integer.rotateLeft(var4 ^ -1830845465, 20) ^ 5042893480581332755L ^ 5042893480581332755L);
                    var27 = Integer.rotateLeft(-1689146100 ^ var4, 6) - -750677073;
                    var5 = Integer.rotateLeft(var4 ^ 1969661674, 20);
                    var6 -= 3;
                    break;
                case 1883973501:
                    int var26 = (Integer.rotateRight(379056027 ^ var4, 5) + -1060920576) * 379056027;

                    try {
                        var6--;
                        if ((-1401680187325923299L ^ var4 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1969661674, 20)));
                    } catch (IllegalArgumentException var7) {
                        var5 = (int)(Integer.rotateLeft(var4 ^ 1969661674, 20) ^ -825724068372891819L ^ -825724068372891819L);
                    }
                    break;
                case 1969661674:
                    int var23 = Integer.rotateRight(1021587270 ^ var4, 10) - 1677678773;
                    if (Cls_834.id_0025()) {
                        var5 = Integer.rotateLeft(var4 ^ 576672788, 20) ^ 341745313 ^ 341745313;
                        var23 = Integer.rotateRight(-415044497 ^ var4, 15) - 91766956;
                        var6 += 2;
                    } else {
                        var5 = Integer.rotateLeft(var4 ^ 811530652, 20) ^ 1365837535 ^ 1365837535;
                        var23 = Integer.rotateLeft(1349721388 ^ var4, 13) - -1035065457;
                        var6 += 2;
                    }
                    break;
                case 2056233083:
                    int var22 = (Integer.rotateLeft(1260390620 ^ var4, 12) - 490648031) * 1260390621;

                    try {
                        var6 -= 3;
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1969661674, 20)));
                    } catch (IllegalStateException var12) {
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 1969661674, 20)));
                    }

                    var6 -= 2;
                    break;
                default:
                    int var10000 = Integer.rotateLeft(-1391588215 ^ var4, 8) + -116317230;
                    var10000 = (int)(8051489128477682511L ^ var4 ^ -5181247222830239064L);
                    var5 = Integer.rotateLeft(var4 ^ 1969661674, 20) + 1448148997 - 1448148997;
            }
        }
    }

    private static CallSite vn3xvg8pz(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ocp0wat ^ var1.hashCode()) + var5 + bvuvpj7jx7pav + var8 ^ ocp0wat, 16) + bvuvpj7jx7pav
                );
            }

            String[] var9 = ii80o1klqxc3cn(new String(var7));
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

    private static String[] id_1472(String var0) {
        int var5 = 709693443;
        var5 = Integer.rotateLeft(var5 * 698483165, 11) ^ -96133380;
        int var6 = var5 ^ 832333271;
        if ((var6 ^ var5) != 832333271) {
            int var10000 = (466712020 ^ var5) + -2036947784;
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
}
