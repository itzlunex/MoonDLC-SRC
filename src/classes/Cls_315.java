package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class Cls_315 {
    public final id_5722 id_3269;
    public final int id_5723;
    public final List<id_5363> id_4210;
    public final long id_5724;
    public final boolean id_5725;
    public float id_5726;
    public float id_3959;
    public float id_3378;
    public float id_1691;
    public final DashTrailModule id_5727;
    private static final int id_0154 = -2134112777;
    private static final int id_5728 = 679804603;
    private static final int y1lfbsxtieam = -1963012258;
    private static final int b7gnesu0hvqpn = 1355021405;

    public Cls_315(DashTrailModule var1, id_5722 var2, boolean var3) {
        this.id_5727 = var1;
        this.id_5723 = this.id_5727.id_5729();
        this.id_4210 = new ArrayList();
        this.id_5724 = System.currentTimeMillis();
        this.id_5726 = 0.0F;
        this.id_3959 = 1.0F;
        this.id_3269 = var2;
        this.id_5725 = var3;
        this.id_5730();
    }



    private static int id_1432(int var0) {
        int var1 = 411785669;
        var1 = Integer.rotateLeft(var1 * -1042157771, 11) ^ 931110303;
        int var2 = var1 ^ 2026866435;
        if ((var2 ^ var1) != 2026866435) {
            int var10000 = (1615126214 ^ var1) + -1399753336;
        }

        return Integer.reverse(var0);
    }

    public float id_5731() {
        int var1 = 765048086;
        var1 = Integer.rotateLeft(var1 * -618246533, 4) ^ 85048;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ -1762242150;
        if ((var2 ^ var1) != -1762242150) {
            int var10000 = (-1150294900 ^ var1) + -1731488953;
        }

        return (float)(System.currentTimeMillis() - this.id_5724) / this.id_3269.id_5732;
    }

    public class_243 id_5733(float var1) {
        return new class_243(
            class_3532.method_16436(var1, this.id_3269.id_5734, this.id_3269.id_5735),
            class_3532.method_16436(var1, this.id_3269.Cls_547, this.id_3269.id_5736),
            class_3532.method_16436(var1, this.id_3269.Cls_039, this.id_3269.id_5737)
        );
    }

    private static String[] srx6lc8l0n8(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_5738() {
        this.id_5726 = this.id_5726 + (this.id_3959 - this.id_5726) * 0.18F;
    }

    public void id_5739(Cls_315 var1) {
        int var4 = id_5740.id_5741(138991330);
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 29);
        int var5 = var4 ^ -1771774867;
        if ((var5 ^ var4) != -1771774867) {
            int var10000 = Integer.rotateRight(-1641280881 ^ var4, 6) - 733144716;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1 != null && var1.id_3269.id_5742 != this.id_3269.id_5742) {
            var1 = null;
        }

        this.id_3269.id_5734 = this.id_3269.id_5735;
        this.id_3269.Cls_547 = this.id_3269.id_5736;
        this.id_3269.Cls_039 = this.id_3269.id_5737;
        this.id_3269.id_4125 = (var1 != null ? var1.id_3269.id_4125 : this.id_3269.id_4125) / Double.longBitsToDouble(6978782328373631191L ^ 6857101250009699354L);
        this.id_3269.id_5735 = this.id_3269.id_5735 + Double.longBitsToDouble(-5002041883075081326L ^ -395985364181906542L) * this.id_3269.id_4125;
        this.id_3269.id_5743 = (var1 != null ? var1.id_3269.id_5743 : this.id_3269.id_5743) / Double.longBitsToDouble(-8336163834182904353L ^ -5494615965236913902L);
        this.id_3269.id_5736 = this.id_3269.id_5736
            + Double.longBitsToDouble(-2527811194880243632L ^ -7133867713773418416L)
                * this.id_3269.id_5743
                / (this.id_3269.id_5743 < 0.0 ? 1.0 : Double.longBitsToDouble(-9110959983516471948L ^ -4502651664809611916L));
        this.id_3269.Cls_440 = (var1 != null ? var1.id_3269.Cls_440 : this.id_3269.Cls_440) / Double.longBitsToDouble(-3598879456709852341L ^ -1009093291656409210L);
        this.id_3269.id_5737 = this.id_3269.id_5737 + Double.longBitsToDouble(1213465837552565405L ^ 5819522356445740189L) * this.id_3269.Cls_440;
        this.id_5730();
        if (this.id_5725) {
            if (this.id_5731() < Cls_439(-1177613393 ^ -2024369611) && ClickPearlModule(this.id_5727.id_0089, id_1432(1422766802) ^ 1263383334) > 5) {
                int var2 = Math.max(1, Math.round((this.id_5727.id_4822.id_0179() ? 1.0F : 2.0F) * this.id_5727.id_5744.id_0175()));

                for (int var3 = 0; var3 < var2; var3++) {
                    this.id_4210.add(new id_5363(this.id_5727));
                }
            }

            this.id_4210.forEach(id_5363::id_5745);
        }

        if (!this.id_5725) {
            this.id_4210.clear();
        } else {
            this.id_4210.removeIf(id_5363::id_5746);
        }
    }

    private static CallSite id_5747(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1164040652;
            var15 = Integer.rotateLeft(var15 * -1294589081, 25) ^ -54240887;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 28);
            var15 = var4 ^ var15;
            int var16 = var15 ^ 1131226837;
            if ((var16 ^ var15) != 1131226837) {
                int var10000 = (-101515039 ^ var15) - -784072492;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0154 ^ var1.hashCode()) + var5 + id_5728 + var8 ^ id_0154, 10) + id_5728);
            }

            String[] var9 = id_5748(new String(var7));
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

    private static CallSite jjwnwokf9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ y1lfbsxtieam ^ var1.hashCode() ^ var5 + b7gnesu0hvqpn + var8 * -193335577) + y1lfbsxtieam)
                        ^ b7gnesu0hvqpn
                );
            }

            String[] var9 = srx6lc8l0n8(new String(var7));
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

    private void id_5730() {
        double var1 = Math.sqrt(this.id_3269.id_4125 * this.id_3269.id_4125 + this.id_3269.Cls_440 * this.id_3269.Cls_440);
        if (var1 < 5.0E-4) {
            this.id_3378 = this.id_5727.id_0089.nextFloat() * 360.0F;
            this.id_1691 = Cls_412.mc.field_1773 != null ? Cls_412.mc.field_1773.method_19418().method_19329() : 0.0F;
        } else {
            float var3 = this.id_5727.id_5749(this.id_3269.id_4125, this.id_3269.Cls_440);
            this.id_3378 = var3 - 45.0F - 15.0F - (this.id_3269.id_1176 - this.id_3269.id_5750) * 3.0F;
            float var4 = this.id_5727.id_5751(var3 + 26.3F, this.id_3269.id_5750);
            this.id_1691 = !(var4 < 10.0F) && !(var4 > 160.0F) ? (Cls_412.mc.field_1773 != null ? Cls_412.mc.field_1773.method_19418().method_19329() : 0.0F) : -90.0F;
        }
    }

    private static int ClickPearlModule(Random var0, int var1) {
        int var2 = -442303464;
        var2 = Integer.rotateLeft(var2 * -169949761, 15) ^ 442034245;
        int var3 = var2 ^ 81923599;
        if ((var3 ^ var2) != 81923599) {
            int var10000 = (-515837417 ^ var2) - 812956677;
        }

        return var0.nextInt(var1);
    }

    private static String[] id_5748(String var0) {
        int var1 = -400571546;
        var1 = Integer.rotateLeft(var1 * 163616211, 28) ^ -1217284296;
        int var2 = var1 ^ -22239948;
        if ((var2 ^ var1) != -22239948) {
            int var10000 = (380855890 ^ var1) + -1096117128;
        }

        return var0.split("\u0007\u000e", -1);
    }

    private static float Cls_439(int var0) {
        int var1 = -1124768556;
        var1 = Integer.rotateLeft(var1 * 1273898075, 21) ^ 1481236024;
        int var2 = var1 ^ 254348896;
        if ((var2 ^ var1) != 254348896) {
            int var10000 = (-1277400396 ^ var1) - 1674842439;
        }

        return Float.intBitsToFloat(var0);
    }
}
