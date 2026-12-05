package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1313;
import net.minecraft.class_1890;
import net.minecraft.class_243;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;

@ModuleInfo(name = "TridentBoost", category = ModuleCategory.id_2773, desc = "Boosts riptide trident movement")
public class TridentBoostModule extends ModuleBase {
    private final Cls_575 id_9726 = new Cls_575(this, "Mode");
    private final Cls_743 id_2440 = new Cls_743(this.id_9726, "Motion");
    private final Cls_743 id_10329 = new Cls_743(this.id_9726, "Factor");
    private final Cls_743 id_10653 = new Cls_743(this.id_9726, "None");
    private final Cls_366 id_10654 = new Cls_366(this, "Factor")
        .id_0154(Float.intBitsToFloat(-282325666 - -1319157615))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1843294752 ^ -2109108768, 2)))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-240280923) ^ -1735034558))
        .id_0157(1.0F);
    private final Cls_366 Cls_806 = new Cls_366(this, "Cooldown")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(428305573) ^ -459873896))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-44520115 ^ -44528163, 17)));
    private final Cls_214 id_0395 = new Cls_214(this, "AnyWeather").id_0305(true);
    private static TridentBoostModule id_7819;
    private final Cls_255<Cls_791> id_10655 = this::id_7835;
    private static final int id_10656 = -1181118838;
    private static final int id_10657 = 393582519;
    private static final int id_5914 = 1946174683;
    private static final int id_10658 = -273545820;
    private static final int uavfp24pgsx = 1762084256;
    private static final int mhu8uogri2h = 415912872;

    public TridentBoostModule() {
        id_7819 = this;
    }



    private static String[] id_3795(String var0) {
        int var5 = Cls_056.id_1183(1300766264);
        int var6 = var5 ^ 1561653447;
        if ((var6 ^ var5) != 1561653447) {
            int var10000 = (Integer.rotateRight(278720255 ^ var5, 5) - 123637788) * 278720255;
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

    private static String[] zstg01ref(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_10659(String var0, int var1, int var2, int var3) {
        int var6 = 2097397452;
        var6 = Integer.rotateLeft(var6 * 1398576657, 26) ^ 1353378430;
        var6 = var2 ^ var6;
        int var7 = var6 ^ -365401157;
        if ((var7 ^ var6) != -365401157) {
            int var10000 = (-1757686409 ^ var6) + 2009480526;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1214346571) + id_10656 ^ Integer.reverse(var2 + var5 * -812519569), 28) - id_10657);
        }

        return new String(var4);
    }

    private static CallSite iwwjd5v5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ uavfp24pgsx ^ var1.hashCode()) + var5 + mhu8uogri2h + var8 ^ uavfp24pgsx, 11) + mhu8uogri2h
                );
            }

            String[] var9 = zstg01ref(new String(var7));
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

    private static CallSite id_7000(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1996562723;
            var15 = Integer.rotateLeft(var15 * 125551873, 5) ^ 373674646;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 26);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -1554867918;
            if ((var16 ^ var15) != -1554867918) {
                int var10000 = (-732710895 ^ var15) + -557976567;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_5914 ^ var1.hashCode() ^ var5 + id_10658 ^ var8 * -908439951 ^ id_5914, 16) ^ id_10658);
            }

            String[] var9 = id_3795(new String(var7));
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

    public static TridentBoostModule id_10660() {
        int var0 = -2088097293;
        var0 = Integer.rotateLeft(var0 * 1839148981, 18) ^ -1377991226;
        int var1 = var0 ^ -1967587951;
        if ((var1 ^ var0) != -1967587951) {
            int var10000 = (154326114 ^ var0) - 199398570;
        }

        return id_7819;
    }

    private void id_7835(Cls_791 var1) {
        int var11 = 1709881189;
        var11 = Integer.rotateLeft(var11 * 570346079, 5) ^ -1627123417;
        var11 = Integer.rotateLeft(System.identityHashCode(this) ^ var11, 14);
        var11 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var11;
        int var12 = var11 ^ -1987551024;
        if ((var12 ^ var11) != -1987551024) {
            int var10000 = (-329066571 ^ var11) + 2090797825;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (mc.field_1724.method_6048() >= this.Cls_806.id_0175()) {
                float var2 = class_1890.method_60123(mc.field_1724.method_6030(), mc.field_1724);
                boolean var3 = this.id_0395.id_0179() || mc.field_1724.method_5721() || this.id_10653.id_0328();
                if (var3 && var2 > 0.0F) {
                    float var4 = mc.field_1724.method_36454();
                    float var5 = mc.field_1724.method_36455();
                    float var6 = -class_3532.method_15374(var4 * Float.intBitsToFloat(Integer.rotateLeft(-1039016781 ^ 184451040, 28)))
                        * class_3532.method_15362(var5 * Float.intBitsToFloat(-1480746967 - 1798217204));
                    float var7 = -class_3532.method_15374(var5 * Float.intBitsToFloat(1980375123 ^ 1250220646));
                    float var8 = class_3532.method_15362(var4 * Float.intBitsToFloat(-587406613 + 1603409738))
                        * class_3532.method_15362(var5 * Float.intBitsToFloat(-1562071688 + -1716892483));
                    float var9 = class_3532.method_15355(var6 * var6 + var7 * var7 + var8 * var8);
                    float var10;
                    if (this.id_10329.id_0328()) {
                        var10 = this.id_10654.id_0175()
                            * Float.intBitsToFloat(1266963201 - 189027073)
                            * ((1.0F + var2) / Float.intBitsToFloat(-1395152260 ^ -329799044));
                    } else if (this.id_2440.id_0328()) {
                        var10 = this.id_10654.id_0175();
                    } else {
                        var10 = Float.intBitsToFloat(-1024802716 - -2102738844);
                    }

                    var6 *= var10 / var9;
                    var7 *= var10 / var9;
                    var8 *= var10 / var9;
                    mc.field_1724.method_5762(var6, var7, var8);
                    mc.field_1724
                        .method_40126(Integer.rotateLeft(1583984492 ^ 1583984588, 29), Float.intBitsToFloat(1001852285 + 88666755), mc.field_1724.method_6030());
                    if (mc.field_1724.method_24828()) {
                        mc.field_1724
                            .method_5784(class_1313.field_6308, new class_243(0.0, Double.longBitsToDouble(3563011923194829295L ^ 1045238927658736111L), 0.0));
                    }

                    mc.field_1687.method_43129(null, mc.field_1724, (class_3414)class_3417.field_14606.comp_349(), class_3419.field_15248, 1.0F, 1.0F);
                }
            }

            var1.id_4322();
        }
    }

    public boolean id_5723() {
        int var1 = Cls_056.id_1183(-36546519);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1767831068;
        if ((var2 ^ var1) != 1767831068) {
            int var10000 = (Integer.rotateLeft(-1802719691 ^ var1, 5) - 23508902) * -1802719691;
            var10000 = (int)(6214404570845866831L ^ var1 ^ -189007035890073171L);
        }

        return this.id_0395.id_0179();
    }
}
