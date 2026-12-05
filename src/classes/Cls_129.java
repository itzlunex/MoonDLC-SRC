package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;
import us.movy.moondlc.Moondlc;

public class Cls_129 extends class_1109 {
    private static final float id_2667 = 1.0F;
    private final String id_2668;
    private static final int huavn4l = 1616192962;
    private static final int nji6d6sf = 369536546;

    public Cls_129(String var1, float var2) {
        super(
            class_2960.method_60654(Moondlc.id_2669 + ":" + var1),
            class_3419.field_15250,
            var2,
            1.0F,
            class_1113.method_43221(),
            false,
            0,
            class_1114.field_5478,
            0.0,
            0.0,
            0.0,
            true
        );
        this.id_2668 = var1;
    }

    public Cls_129(String var1, float var2, float var3) {
        super(
            class_2960.method_60654(Moondlc.id_2669 + ":" + var1),
            class_3419.field_15250,
            var2,
            var3,
            class_1113.method_43221(),
            false,
            0,
            class_1114.field_5478,
            0.0,
            0.0,
            0.0,
            true
        );
        this.id_2668 = var1;
    }



    public String getFileName() {
        int var1 = -135814886;
        var1 = Integer.rotateLeft(var1 * 1976376503, 10) ^ -1446351074;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 957716429;
        if ((var2 ^ var1) != 957716429) {
            int var10000 = (-822987049 ^ var1) + -369398611;
        }

        return this.id_2668;
    }

    public void play(float var1) {
        int var4 = 0;
        int var2 = -1018635606;
        var2 = Integer.rotateLeft(var2 * 227388965, 12) ^ 1676727186;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 9);
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 29);
        int var3 = Integer.reverse(Integer.reverse(var2 ^ 856602237));

        while (true) {
            switch (var3 ^ var2) {
                case 856602236:
                    int var50 = (Integer.rotateRight(534943062 ^ var2, 6) - -523389787) * 534943063;
                    lk4zqrh1oeqe().method_1483().method_4873(new Cls_129(this.id_2668, var1));
                    return;
                case 856602237:
                    int var48 = (Integer.rotateLeft(-1757346859 ^ var2, 5) - 1430066694) * -1757346859;
                    var48 = (int)(6193485125176847183L ^ var2 ^ -6440003318680320458L);
                    if (!Cls_834.id_0021()) {
                        try {
                            var4 += 4;
                            if ((-8539382787949018165L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = var2 ^ 856602238;
                        } catch (IllegalStateException var13) {
                            var3 = (var2 ^ 856602238) + -679502792 - -679502792;
                        }

                        var4 -= 4;
                    } else {
                        try {
                            var4 += 5;
                            var3 = var2 ^ 856602236;
                        } catch (IllegalArgumentException var12) {
                            var3 = (var2 ^ 856602236) + 428766721 - 428766721;
                        }

                        var4 -= 2;
                    }
                    break;
                case 856602238:
                    int var47 = Integer.rotateRight(840663938 ^ var2, 9) + 364022777;
                    Cls_834.id_0022();
                    throw null;
                case 856602239:
                    int var46 = Integer.rotateRight(-1514980921 ^ var2, 7) - 353476180;

                    try {
                        var4 -= 2;
                        if ((-4641086406569976611L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (int)(var2 ^ 856602237 ^ 4176365351309364845L ^ 4176365351309364845L);
                    } catch (UnsupportedOperationException var11) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 856602237));
                    }

                    var4 += 3;
                    break;
                case 856602240:
                    int var45 = Integer.rotateRight(-619218585 ^ var2, 14) - -1942662476;

                    try {
                        var4 += 2;
                        var3 = var2 ^ 856602237 ^ -996260956 ^ -996260956;
                    } catch (UnsupportedOperationException var10) {
                        var3 = var2 ^ 856602237 ^ 2094121331 ^ 2094121331;
                    }

                    var4++;
                    break;
                case 856602241:
                    int var41 = (Integer.rotateLeft(2067764945 ^ var2, 18) + -250551670) * 2067764945;
                    var41 = (int)(-5076338618044978353L ^ var2 ^ -8311248963852771637L);
                    var3 = var2 ^ 856602237 ^ 329415126 ^ 329415126;
                    var41 = Integer.rotateLeft(508940161 ^ var2, 6) + -1329479718;
                    var41 = (int)(-2528945204995232945L ^ var2 ^ 4469966778624644127L);
                    var4++;
                    break;
                case 856602242:
                    int var39 = (Integer.rotateRight(-236889666 ^ var2, 17) - 1319599421) * -236889665;
                    var3 = (var2 ^ -1593835994) + -1188119468 - -1188119468;
                    var39 = Integer.rotateRight(1023113579 ^ var2, 10) + 1724994352;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 856602237));
                    var4++;
                    break;
                case 856602243:
                    int var38 = (Integer.rotateRight(-1679457442 ^ var2, 6) - -450328675) * -1679457441;

                    try {
                        var3 = (var2 ^ 856602237) + 1754284093 - 1754284093;
                    } catch (NoSuchElementException var9) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 856602237));
                    }

                    var4--;
                    break;
                case 856602244:
                    int var37 = (Integer.rotateLeft(-652230668 ^ var2, 14) - 1328930247) * -652230667;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 856602237));
                    var4 += 5;
                    break;
                case 856602245:
                    int var32 = (Integer.rotateRight(-1728679178 ^ var2, 6) - -1976202491) * -1728679177;
                    var3 = (int)(var2 ^ -251749766 ^ -8363395909374363236L ^ -8363395909374363236L);
                    var32 = Integer.rotateLeft(-1233629147 ^ var2, 9) - 485446582;
                    var32 = (int)(8415818233396128591L ^ var2 ^ 90216141006914628L);
                    var32 = (int)(-7205152907096348785L ^ var2 ^ -5600572484069321259L);
                    var3 = var2 ^ -918053436 ^ 370605149 ^ 370605149;
                    var32 = (int)(5648554327212743027L ^ var2 ^ -7419754369962135274L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 856602237));
                    break;
                case 856602246:
                    int var30 = (Integer.rotateRight(-1577891718 ^ var2, 7) + -1596758527) * -1577891717;
                    var3 = var2 ^ 1989751716;
                    var30 = (Integer.rotateRight(98236058 ^ var2, 3) + -1176405023) * 98236059;

                    try {
                        var4 += 4;
                        var3 = var2 ^ 856602237;
                    } catch (UnsupportedOperationException var8) {
                        var3 = var2 ^ 856602237;
                    }

                    var4++;
                    break;
                case 856602247:
                    int var28 = Integer.rotateRight(-1642920857 ^ var2, 6) - 682305460;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 192304362));
                    var28 = Integer.rotateLeft(1701087048 ^ var2, 15) + 1267335411;

                    try {
                        var4 += 5;
                        if ((-6975020538689741181L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = var2 ^ 856602237;
                    } catch (IllegalArgumentException var7) {
                        var3 = var2 ^ 856602237 ^ -911952316 ^ -911952316;
                    }

                    var4 -= 2;
                    break;
                case 856602248:
                    int var27 = Integer.rotateLeft(-2137869440 ^ var2, 3) + -1776198725;

                    try {
                        var4 += 5;
                        if ((1060104134148022673L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = (var2 ^ 856602237) + 1014295176 - 1014295176;
                    } catch (IllegalArgumentException var6) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 856602237));
                    }

                    var4 += 3;
                    break;
                case 856602249:
                    int var24 = Integer.rotateLeft(362524172 ^ var2, 5) - -1573408081;
                    var3 = (int)(var2 ^ 1836747610 ^ -2479761464220822905L ^ -2479761464220822905L);
                    var24 = Integer.rotateLeft(-1270649691 ^ var2, 9) - -662190282;
                    var24 = (int)(8570845524621847375L ^ var2 ^ 8665069831520337970L);

                    try {
                        var4 -= 5;
                        if ((-8469363482091134773L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = (var2 ^ 856602237) + 1679667820 - 1679667820;
                    } catch (ArithmeticException var5) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 856602237));
                    }

                    var4++;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-1818939171 ^ var2, 5) - -479294978) * -1818939171;
                    var10000 = (int)(5847817326742006607L ^ var2 ^ -4562002274066821218L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 856602237));
            }
        }
    }

    public void play(float var1, float var2) {
        int var3 = Cls_592.id_2670(-1552641466);
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 18);
        int var4 = var3 ^ -958148260;
        if ((var4 ^ var3) != -958148260) {
            int var10000 = (Integer.rotateRight(1704411930 ^ var3, 15) + 1370406753) * 1704411931;
        }

        wxgca9dgt4().method_1483().method_4873(new Cls_129(this.id_2668, var1, var2));
    }

    private static class_310 lk4zqrh1oeqe() {
        int var0 = Cls_592.id_2670(-1236572442);
        int var1 = var0 ^ 876851842;
        if ((var1 ^ var0) != 876851842) {
            int var10000 = Integer.rotateLeft(-2113350556 ^ var0, 3) - -1016113321;
        }

        return class_310.method_1551();
    }

    private static CallSite kz50q0pv9t(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ huavn4l ^ var1.hashCode()) + var5 + nji6d6sf + var8 ^ huavn4l, 12) + nji6d6sf);
            }

            String[] var9 = rchky5vd(new String(var7));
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

    private static class_310 wxgca9dgt4() {
        int var0 = 2094890166;
        var0 = Integer.rotateLeft(var0 * -893145639, 19) ^ -1046730951;
        int var1 = var0 ^ -490222237;
        if ((var1 ^ var0) != -490222237) {
            int var10000 = (-1642417707 ^ var0) + 1410602833;
        }

        return class_310.method_1551();
    }

    private static String[] rchky5vd(String var0) {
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
