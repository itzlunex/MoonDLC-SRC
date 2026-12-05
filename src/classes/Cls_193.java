package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;

public class Cls_193 extends Cls_493 {
    private final List<id_3807> Cls_446 = new ArrayList<>();
    private float id_3800 = 0.0F;
    private long Cls_180 = 0L;
    private class_1297 id_3801 = null;
    private class_1309 id_3802 = null;
    private static final int id_1234 = -914483394;
    private static final int Cls_130 = 213730683;
    private static final int zm6ogb7v = 367279603;
    private static final int yercpyg1ym4v = -1679042861;



    private static float id_3803(int var0) {
        int var1 = -332172686;
        var1 = Integer.rotateLeft(var1 * 596675105, 22) ^ -1728360918;
        var1 = Integer.rotateLeft(var0 ^ var1, 10);
        int var2 = var1 ^ 39984759;
        if ((var2 ^ var1) != 39984759) {
            int var10000 = (-296653819 ^ var1) - 519419226;
        }

        return Float.intBitsToFloat(var0);
    }

    @Override
    public void id_0448() {
        this.id_3804();
        if (this.id_1493() == null) {
            this.Cls_446.clear();
            this.id_3802 = null;
        } else {
            if (this.id_1493() != this.id_3802) {
                this.id_3802 = this.id_1493();
                this.id_3805();
                this.id_3801 = this.id_3802;
            } else if (this.Cls_446.size() != (int)TargetEspModule.Cls_479().id_3806().id_0175()) {
                this.id_3805();
            }
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_1493() != null && !(this.id_1494() <= 0.0F)) {
            class_1309 var2 = this.id_1493();
            if (this.Cls_446.isEmpty() || var2 != this.id_3802) {
                this.id_3805();
                this.id_3802 = var2;
            }

            class_4587 var3 = var1.id_0335();
            float var4 = this.id_1494();
            float var5 = mc.method_61966().method_60637(false);
            float var6 = class_3532.method_15363((var2.field_6235 - var5) / 20.0F, 0.0F, 1.0F);
            RenderSystem.enableDepthTest();
            class_243 var7 = this.id_1500(var2);
            var7 = var7.method_1020(mc.field_1773.method_19418().method_19326());
            TargetEspModule var8 = TargetEspModule.Cls_479();
            this.id_3800 = (this.id_3800 + 0.7F * var8.id_2508().id_0175()) % 360.0F;
            float var9 = class_3532.method_15363(var6, 0.0F, 1.0F);
            var9 *= var9;
            long var10 = System.currentTimeMillis() - this.Cls_180;
            var3.method_22903();
            var3.method_22904(var7.field_1352, var7.field_1351, var7.field_1350);
            float var12 = this.id_1501(var1.id_0333());
            float var13 = var8.id_1940().id_0175() * var12;
            var3.method_22905(var13, var13, var13);
            var3.method_22907(class_7833.field_40716.rotationDegrees(this.id_3800));
            class_4184 var14 = mc.field_1773.method_19418();
            int var15 = this.id_3640(var2).getRGB();

            for (int var16 = 0; var16 < this.Cls_446.size(); var16++) {
                id_3807 var17 = (id_3807)this.Cls_446.get(var16);
                float var18 = (float)Math.sin(System.currentTimeMillis() / 350.0 + var16 * 0.7) * 0.06F;
                float var19 = (float)Math.cos(System.currentTimeMillis() / 500.0 + var16 * 0.5) * 0.03F;
                var3.method_22903();
                var3.method_46416(var19, var18, var19 * 0.5F);
                var17.id_3808(var3, var4, var15, var9, var14, this.id_3800, var10);
                var3.method_22909();
            }

            var3.method_22909();
            RenderSystem.enableDepthTest();
        }
    }

    private static String[] mcd5s6jaldua(String var0) {
        return var0.split("\b\u0010", -1);
    }

    private void id_3805() {
        try {
            int var9 = -727682847;
            var9 = Integer.rotateLeft(var9 * -954606951, 16) ^ 800614116;
            var9 = System.identityHashCode(this) ^ var9;
            int var10 = var9 ^ -153404264;
            if ((var10 ^ var9) != -153404264) {
                int var10000 = (578505849 ^ var9) - -5747502;
            }

            if ((143 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var11) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        this.Cls_446.clear();
        Random var1 = new Random();
        int var2 = (int)id_3809(TargetEspModule.Cls_479()).id_0175();

        for (int var3 = 0; var3 < var2; var3++) {
            float var4 = var1.nextFloat() * Float.intBitsToFloat(-2137372638 + -1021724706);
            float var5 = Float.intBitsToFloat(-441607848 - -1495217013) + id_0199(var1) * Float.intBitsToFloat(714673852 + 355712529);
            float var6 = id_3810(Integer.reverse(-2113199123) ^ -1995957108) + var1.nextFloat() * Float.intBitsToFloat(952987314 + 98944129);
            float var7 = (float)Math.cos(Math.toRadians(var4)) * var6;
            float var8 = (float)Math.sin(Math.toRadians(var4)) * var6;
            var7 += (id_3811(var1) - Float.intBitsToFloat(104945783 + 952018825)) * id_3812(Integer.reverse(1273363454) ^ 1103511112);
            var8 += (var1.nextFloat() - Float.intBitsToFloat(id_3813(-1993061581 ^ -1993051085, 16))) * id_3803(-549260994 ^ -514103132);
            this.Cls_446.add(new id_3807(new class_243(var7, var5, var8), var3));
        }

        this.Cls_180 = System.currentTimeMillis();
    }

    private static CallSite sh9mug9u(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ zm6ogb7v ^ var1.hashCode()) + var5 + yercpyg1ym4v + var8 ^ zm6ogb7v, 13) + yercpyg1ym4v
                );
            }

            String[] var9 = mcd5s6jaldua(new String(var7));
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

    private static CallSite id_3814(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1675295996;
            var15 = Integer.rotateLeft(var15 * 929255669, 20) ^ -757368542;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 23);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1739125707;
            if ((var16 ^ var15) != -1739125707) {
                int var10000 = (-74583863 ^ var15) - -179254612;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1234 ^ var1.hashCode() ^ var5 + Cls_130 ^ var8 * -1523541011 ^ id_1234, 27) ^ Cls_130);
            }

            String[] var9 = Cls_647(new String(var7));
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

    private static float id_3810(int var0) {
        int var1 = 1136474531;
        var1 = Integer.rotateLeft(var1 * 941099657, 20) ^ -1953781027;
        int var2 = var1 ^ -1623826814;
        if ((var2 ^ var1) != -1623826814) {
            int var10000 = (-594843871 ^ var1) - 1327345894;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_3811(Random var0) {
        int var1 = id_2187.id_3815(1539704226);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2069468282;
        if ((var2 ^ var1) != -2069468282) {
            int var10000 = Integer.rotateLeft(-547328476 ^ var1, 14) - 285930903;
        }

        return var0.nextFloat();
    }

    private Color id_3640(class_1309 var1) {
        int var8 = id_2187.id_3815(-1939816631);
        var8 = System.identityHashCode(this) ^ var8;
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        int var9 = var8 ^ -1598788553;
        if ((var9 ^ var8) != -1598788553) {
            int var10000 = (Integer.rotateRight(752145278 ^ var8, 8) - 1914911613) * 752145279;
        }

        Color var2 = id_3816().id_1505();
        if (var1.field_6235 > 0) {
            Color var3 = new Color(
                Integer.reverse(124928686) ^ 1967279647, 883743764 ^ 883743782, 1037836637 - 1037836587, Integer.rotateLeft(1982494536 ^ 1982564680, 23)
            );
            float var4 = var1.field_6235 / Float.intBitsToFloat(173796732 + 918819460);
            int var5 = (int)(var3.getRed() * var4 + var2.getRed() * (1.0F - var4));
            int var6 = (int)(var3.getGreen() * var4 + var2.getGreen() * (1.0F - var4));
            int var7 = (int)(var3.getBlue() * var4 + var2.getBlue() * (1.0F - var4));
            return new Color(var5, var6, var7, Integer.reverse(1512349728) ^ 67445925);
        } else {
            return var2;
        }
    }

    private static Cls_366 id_3809(TargetEspModule var0) {
        int var1 = id_2187.id_3815(-487594199);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 851403730;
        if ((var2 ^ var1) != 851403730) {
            int var10000 = (Integer.rotateRight(-800029445 ^ var1, 13) + 1042135456) * -800029445;
        }

        return var0.id_3806();
    }

    private static float id_0199(Random var0) {
        int var1 = id_2187.id_3815(1529527093);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -51235580;
        if ((var2 ^ var1) != -51235580) {
            int var10000 = (Integer.rotateLeft(-1478980047 ^ var1, 7) + 1469503274) * -1478980047;
            var10000 = (int)(7307688581942012751L ^ var1 ^ -4798441254503749883L);
        }

        return var0.nextFloat();
    }

    private static int id_3813(int var0, int var1) {
        int var2 = id_2187.id_3815(1806276264);
        var2 = var0 ^ var2;
        int var3 = var2 ^ 1075446309;
        if ((var3 ^ var2) != 1075446309) {
            int var10000 = Integer.rotateLeft(733189261 ^ var2, 8) - 1327275086;
            var10000 = (int)(-1656978659638711473L ^ var2 ^ -8642263536464527405L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] Cls_647(String var0) {
        int var1 = -372829841;
        var1 = Integer.rotateLeft(var1 * 681130751, 15) ^ -244487217;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -761030716;
        if ((var2 ^ var1) != -761030716) {
            int var10000 = (996443819 ^ var1) - 56171361;
        }

        return var0.split("\u0005\u0012", -1);
    }

    private static float id_3812(int var0) {
        int var1 = 1005477364;
        var1 = Integer.rotateLeft(var1 * 1275477649, 11) ^ -2047225998;
        int var2 = var1 ^ -1718258825;
        if ((var2 ^ var1) != -1718258825) {
            int var10000 = (-1568985469 ^ var1) - 1725032074;
        }

        return Float.intBitsToFloat(var0);
    }

    private static TargetEspModule id_3816() {
        int var0 = 1665578893;
        var0 = Integer.rotateLeft(var0 * -221366233, 18) ^ -775254777;
        int var1 = var0 ^ -409193306;
        if ((var1 ^ var0) != -409193306) {
            int var10000 = (-2066054357 ^ var0) - -1358948292;
        }

        return TargetEspModule.Cls_479();
    }
}
