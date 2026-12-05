package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

@ModuleInfo(name = "FragEffects", category = ModuleCategory.id_2775, desc = "Vega frag strike effect")
public class FragEffectsModule extends ModuleBase {
    private static FragEffectsModule id_8021;
    private static class_2960 id_9892 = us.movy.moondlc.Moondlc.id("images/bloom.png");
    private static final long id_7268 = 1000L;
    private static final long id_3554 = 300L;
    private static final long id_9893 = 260L;
    private static final long id_9894 = 620L;
    private static final float id_7181 = 0.5F;
    private final Cls_214 id_8103 = new Cls_214(this, "NoMobsDetect").id_0305(true);
    private final List<Cls_359> id_9620 = new ArrayList<>();
    private final List<id_6954> id_8398 = new ArrayList<>();
    private class_1309 id_9895;
    private long id_4112;
    private boolean id_4705;
    private boolean id_4826;
    private final Cls_255<Cls_048> id_9662 = this::id_5284;
    private final Cls_255<Cls_235> id_9896 = this::id_8811;
    private final Cls_255<Cls_024> id_2569 = this::id_9897;
    private final Cls_255<Cls_021> id_9898 = this::id_8340;
    private final Cls_255<Cls_657> id_9602 = this::id_9899;
    private static final int id_6481 = -705986888;
    private static final int id_9900 = -1043774718;
    private static final int id_5648 = 354051403;
    private static final int id_9667 = -454563632;
    private static final int b8tg80cqmo0 = 362236525;
    private static final int frftzs0j = 561263800;

    public FragEffectsModule() {
        id_8021 = this;
    }



    @Override
    public void nc() {
        try {
            int var1 = -468510025;
            var1 = Integer.rotateLeft(var1 * 1103118033, 12) ^ -2087087123;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1673381119;
            if ((var2 ^ var1) != 1673381119) {
                int var10000 = (-2018582968 ^ var1) + 252871331;
            }

            if ((832 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_3729();
        }

        this.id_9620.clear();
        this.id_8398.clear();
        this.id_9895 = null;
        this.id_4112 = 0L;
        this.id_4705 = false;
        this.id_4826 = false;
    }

    private void id_9901(class_287 var1, class_4587 var2, class_4184 var3, class_243 var4, float var5, int var6) {
        var2.method_22903();
        var2.method_22904(var4.field_1352, var4.field_1351, var4.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var3.method_19330()));
        var2.method_22907(class_7833.field_40714.rotationDegrees(-var3.method_19329()));
        Matrix4f var7 = var2.method_23760().method_23761();
        var1.method_22918(var7, -var5, -var5, 0.0F).method_39415(var6);
        var1.method_22918(var7, -var5, var5, 0.0F).method_39415(var6);
        var1.method_22918(var7, var5, var5, 0.0F).method_39415(var6);
        var1.method_22918(var7, var5, -var5, 0.0F).method_39415(var6);
        var2.method_22909();
    }

    private void id_9115(class_287 var1, boolean var2) {
        class_9801 var3 = var1.method_60794();
        if (var2 && var3 != null) {
            class_286.method_43433(var3);
        }
    }

    private void id_3042(Cls_657 var1) {
        float var2 = this.id_0007() ? 1.0F : 0.0F;
        if (var2 != 0.0F && !this.id_8398.isEmpty() && mc.field_1773 != null) {
            class_4587 var3 = var1.id_0335();
            class_4184 var4 = mc.field_1773.method_19418();
            class_243 var5 = var4.method_19326();
            boolean var6 = this.id_4705 && System.currentTimeMillis() - this.id_4112 < 260L;
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShader(class_10142.field_53876);
            class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
            boolean var8 = false;

            for (id_6954 var10 : this.id_8398) {
                float var11 = class_3532.method_15363(Math.min(var10.id_8916() * 3.0F, 1.0F) * var10.id_1323(), 0.0F, 1.0F) * var2;
                if (!(var11 <= 0.0F)) {
                    int var12 = this.id_0899(var11, var10.Cls_145);
                    class_243 var13 = var10.id_9902().method_1020(var5);
                    float var14 = var6 ? 0.022F : 0.014F + 0.018F * var10.id_1323();
                    this.id_9901(var7, var3, var4, var13, var14, var12);
                    var8 = true;
                }
            }

            this.id_9115(var7, var8);
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
        }
    }

    private void id_4561() {
        try {
            int var1 = -73387458;
            var1 = Integer.rotateLeft(var1 * -1646816867, 10) ^ 155097957;
            int var2 = var1 ^ -48465120;
            if ((var2 ^ var1) != -48465120) {
                int var10000 = (113002782 ^ var1) + 1727912020;
            }

            if ((122 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!this.id_8398.isEmpty()) {
            this.id_8398.removeIf(id_6954::id_6957);
        }
    }

    private void id_9903(class_1309 var1) {
        int var4 = 2140650330;
        var4 = Integer.rotateLeft(var4 * 532300243, 11) ^ -1556198830;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 12);
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ -542267844;
        if ((var5 ^ var4) != -542267844) {
            int var10000 = (-1606804122 ^ var4) - 130689221;
        }

        if (this.id_9904(var1) && var1.field_6012 >= 2 && !(var1.method_6032() <= 0.0F)) {
            for (Cls_359 var3 : this.id_9620) {
                if (id_3578(var3) && id_9905(var3, var1)) {
                    var3.id_6320(var1, 2047293715006619827L ^ 2047293715006620507L);
                    return;
                }
            }

            if (this.id_9620.isEmpty()) {
                this.id_9620.add(new Cls_359(this, var1, 514163469188496209L ^ 514163469188495545L, () -> this.id_9906(var1)));
            }
        }
    }

    private static String id_9907(String var0, int var1, int var2, int var3) {
        int var6 = -688272924;
        var6 = Integer.rotateLeft(var6 * -1815153481, 4) ^ 1697471863;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight(var1 ^ var6, 2);
        int var7 = var6 ^ -698260036;
        if ((var7 ^ var6) != -698260036) {
            int var10000 = (10005592 ^ var6) - 453361061;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 856872656) + var2 ^ var5 * -2042368929) ^ id_6481) + id_9900);
        }

        return new String(var4);
    }

    private static void Cls_694(FragEffectsModule var0, class_1309 var1, int var2, float var3) {
        int var4 = 1525303907;
        var4 = Integer.rotateLeft(var4 * -1268056831, 25) ^ -1759604071;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 9);
        int var5 = var4 ^ 1622496516;
        if ((var5 ^ var4) != 1622496516) {
            int var10000 = (979312487 ^ var4) + -661663005;
        }

        var0.id_9908(var1, var2, var3);
    }

    private void id_9908(class_1309 var1, int var2, float var3) {
        int var12 = 622738467;
        var12 = Integer.rotateLeft(var12 * 1111621967, 7) ^ 1530044555;
        var12 = System.identityHashCode(this) ^ var12;
        var12 = var2 ^ var12;
        int var13 = var12 ^ 1547565758;
        if ((var13 ^ var12) != 1547565758) {
            int var10000 = (2032387741 ^ var12) - -858883853;
        }

        if (var1 != null) {
            float var4 = Float.intBitsToFloat(1325011880 - 288179931);
            float var5 = var4 / 2.0F;
            class_243 var6 = id_9909(var1.method_19538(), 0.0, var1.method_17682() * Float.intBitsToFloat(955732778 + 99554108), 0.0);

            for (int var7 = 0; var7 < var2; var7++) {
                float var8 = (float)var7 / var2;
                float var9 = -var5 / 2.0F + (float)Math.random() * var5;
                float var10 = Float.intBitsToFloat(Integer.reverse(-132852029) ^ -34920417)
                    + (
                        Float.intBitsToFloat(1833457875 - -1325691898)
                            + (float)Math.random() * Float.intBitsToFloat(-1774113981 + -1463888707) / id_8141(Integer.reverse(-1294021958) ^ 485718861)
                    );
                float var11 = var4 * (float)Math.random();
                this.id_8398
                    .add(
                        new id_6954(
                            var6.method_1031(0.0, var9, 0.0),
                            var8 * Float.intBitsToFloat(1185330382 + -49460430),
                            Float.intBitsToFloat(id_9910(2099158707 ^ 2099151155, 17)),
                            Float.intBitsToFloat(-826168839 - -1883133447) + var10,
                            id_9911(-1700455556 ^ -659219588) * (float)Math.random(),
                            var11,
                            var3
                        )
                    );
            }
        }
    }

    private boolean id_9904(class_1309 var1) {
        int var2 = 1178005132;
        var2 = Integer.rotateLeft(var2 * -762686793, 28) ^ -443782203;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 6);
        int var3 = var2 ^ -839628777;
        if ((var3 ^ var2) != -839628777) {
            int var10000 = (-1950177637 ^ var2) + 1938093843;
        }

        return var1 != null && var1 != mc.field_1724 ? !this.id_8103.id_0179() || var1 instanceof class_1657 : false;
    }

    private static float id_8141(int var0) {
        int var1 = -1171837724;
        var1 = Integer.rotateLeft(var1 * 624040469, 14) ^ 819579726;
        var1 = Integer.rotateRight(var0 ^ var1, 21);
        int var2 = var1 ^ 1620477661;
        if ((var2 ^ var1) != 1620477661) {
            int var10000 = (-625890759 ^ var1) + 2114129199;
        }

        return Float.intBitsToFloat(var0);
    }

    private void id_0547() {
        int var1 = -734108001;
        var1 = Integer.rotateLeft(var1 * -312887883, 18) ^ -1013958263;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -979352053;
        if ((var2 ^ var1) != -979352053) {
            int var10000 = (295575700 ^ var1) - -1464341601;
        }

        id_7638.id_9265("strike".concat("sf-2.wav"), -2045606281 - -2045606311);
    }

    private void id_8811(Cls_235 var1) {
        int var6 = id_3705.id_6276(-443626430);
        var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 5);
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = var6 ^ 893315975;
        if ((var7 ^ var6) != 893315975) {
            int var10000 = Integer.rotateLeft(-793761851 ^ var6, 13) - 1236430870;
            var10000 = (int)(1297751341549284175L ^ var6 ^ -1260863747204216364L);
        }

        class_1309 var2 = var1.id_4797();
        if (this.id_9904(var2)) {
            boolean var3 = this.id_9912(var2);
            class_1297 var4 = var1.id_4148() != null ? var1.id_4148().method_5529() : null;
            boolean var5 = var4 == mc.field_1724;
            if (var3 || var5) {
                this.id_6364(var2);
                this.Cls_774(var2);
            }
        }
    }

    private static float id_8904(class_1297 var0) {
        int var1 = -1636370836;
        var1 = Integer.rotateLeft(var1 * -12126637, 8) ^ 1861129878;
        int var2 = var1 ^ -803294463;
        if ((var2 ^ var1) != -803294463) {
            int var10000 = (1315456365 ^ var1) + -464965589;
        }

        return var0.method_17682();
    }

    private static CallSite vtmdkcdikjm(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ b8tg80cqmo0 ^ var1.hashCode() ^ var5 + frftzs0j ^ var8 * -155183489 ^ b8tg80cqmo0, 5) ^ frftzs0j
                );
            }

            String[] var9 = fzwa75r9(new String(var7));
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

    private void id_5284(Cls_048 var1) {
        int var4 = 1521878608;
        var4 = Integer.rotateLeft(var4 * 689816761, 3) ^ 1621256647;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 25);
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 15);
        int var5 = var4 ^ -976682352;
        if ((var5 ^ var4) != -976682352) {
            int var10000 = (-1619065664 ^ var4) - -7833682;
        }

        if (var1.id_0453() instanceof class_1309 var2) {
            this.id_9903(var2);
        }
    }

    private void id_8340(Cls_021 var1) {
        int var2 = id_3705.id_6276(-1015157112);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 851656610;
        if ((var3 ^ var2) != 851656610) {
            int var10000 = Integer.rotateRight(-239152854 ^ var2, 17) + 1249440593;
        }

        this.id_9913(var1);
    }

    private void Cls_774(class_1309 var1) {
        int var2 = -1732544614;
        var2 = Integer.rotateLeft(var2 * -774505803, 12) ^ 1855808347;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 280423933;
        if ((var3 ^ var2) != 280423933) {
            int var10000 = (-2012374425 ^ var2) + -1626765460;
        }

        this.id_9620.removeIf(x -> FragEffectsModule.id_9914(var1, x));
    }

    private void id_9899(Cls_657 var1) {
        int var2 = -637868328;
        var2 = Integer.rotateLeft(var2 * -550766395, 15) ^ -1754210799;
        int var3 = var2 ^ -199502553;
        if ((var3 ^ var2) != -199502553) {
            int var10000 = (769733631 ^ var2) - 1706150658;
        }

        this.id_3042(var1);
    }

    private void id_9906(class_1309 var1) {
        int var2 = id_3705.id_6276(-1888871597);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 27);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ -1360403187;
        if ((var3 ^ var2) != -1360403187) {
            int var10000 = (Integer.rotateRight(562298462 ^ var2, 7) - 324627613) * 562298463;
        }

        this.id_6364(var1);
    }

    private static boolean id_9914(class_1309 var0, Cls_359 var1) {
        int var2 = 997028493;
        var2 = Integer.rotateLeft(var2 * -698276119, 25) ^ -794133565;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 855929241;
        if ((var3 ^ var2) != 855929241) {
            int var10000 = (141099796 ^ var2) + -591036077;
        }

        return var1.id_6318(var0);
    }

    private void id_9915() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_1309 var1 = Cls_052.id_1118();
            if (var1 != null) {
                this.id_9903(var1);
            }

            if (mc.field_1765 instanceof class_3966 var2 && var2.method_17782() instanceof class_1309 var3) {
                this.id_9903(var3);
            }

            Iterator var5 = this.id_9620.iterator();

            while (var5.hasNext()) {
                Cls_359 var6 = (Cls_359)var5.next();
                var6.id_6319();
                if (var6.id_6321()) {
                    var5.remove();
                }
            }
        } else {
            this.id_9620.clear();
        }
    }

    private void id_9897(Cls_024 var1) {
        int var2 = 1110620318;
        var2 = Integer.rotateLeft(var2 * 1847876279, 13) ^ 1952212629;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 957136370;
        if ((var3 ^ var2) != 957136370) {
            int var10000 = (2067662188 ^ var2) - -1728442038;
        }

        this.id_9915();
        this.id_4561();
    }

    private static CallSite id_9916(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 326135359;
            var15 = Integer.rotateLeft(var15 * -422477081, 20) ^ 1986489451;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 23);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 1526124616;
            if ((var16 ^ var15) != 1526124616) {
                int var10000 = (1233567351 ^ var15) - 397488319;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5648 ^ var1.hashCode() ^ var5 + id_9667 + var8 * -636650815) + id_5648) ^ id_9667);
            }

            String[] var9 = id_9917(new String(var7));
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

    private boolean id_9912(class_1309 var1) {
        int var4 = -1461041224;
        var4 = Integer.rotateLeft(var4 * 2101227029, 4) ^ 167690494;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 11);
        int var5 = var4 ^ 1983874150;
        if ((var5 ^ var4) != 1983874150) {
            int var10000 = (-556416034 ^ var4) - -679711996;
        }

        if (!id_9918()) {
            Cls_834.id_0022();
            throw null;
        }

        for (Cls_359 var3 : this.id_9620) {
            if (id_9919(var3) && var3.id_6318(var1)) {
                return true;
            }
        }

        return false;
    }

    private void id_9920() {
        try {
            int var1 = 482383028;
            var1 = Integer.rotateLeft(var1 * -114654337, 27) ^ -677458527;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
            int var2 = var1 ^ 604656698;
            if ((var2 ^ var1) != 604656698) {
                int var10000 = (952811662 ^ var1) - 1597807898;
            }

            if ((273 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        this.id_4112 = System.currentTimeMillis();
        this.id_4705 = true;
        this.id_4826 = false;
    }

    private float id_8592() {
        long var1 = 0L;
        long var3 = 0L;
        float var5 = 0.0F;
        int var8 = 0;
        int var6 = -1102799007;
        var6 = Integer.rotateLeft(var6 * 1349597097, 11) ^ 928583224;
        var6 = System.identityHashCode(this) ^ var6;
        int var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) + 682176532 - 682176532;

        while (true) {
            var8 = Integer.rotateRight(var7, 15) ^ var6;
            switch (var8 & 15) {
                case 0:
                    if (var8 == 1137698864) {
                        int var116 = (Integer.rotateLeft(1489913529 ^ var6, 14) + -984076382) * 1489913529;
                        var116 = (int)(-7314716040454935729L ^ var6 ^ 3204455283333568808L);

                        try {
                            var8 -= 2;
                            if ((8808004237379091999L ^ var6 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) ^ 956642687 ^ 956642687;
                        } catch (NoSuchElementException var15) {
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1955666845, 15)));
                        }

                        var8 += 2;
                        continue;
                    }

                    if (var8 == -1715429200) {
                        int var114 = Integer.rotateRight(911802027 ^ var6, 9) + -1725663760;
                        var7 = Integer.rotateLeft(var6 ^ -877098542, 15);
                        var114 = (Integer.rotateRight(714542355 ^ var6, 8) + 749221000) * 714542355;
                        var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) + 1361542313 - 1361542313;
                        var8 += 4;
                        continue;
                    }

                    int var112 = (Integer.rotateRight(-162918626 ^ var6, 17) - -682265635) * -162918625;
                case 1:
                case 9:
                case 12:
                case 13:
                default:
                    break;
                case 2:
                    if (var8 > -1443370190) {
                        if (var8 == -522398382) {
                            int var106 = (Integer.rotateRight(-874761473 ^ var6, 12) - -1274557412) * -874761473;
                            var106 = (int)(8600476547550426802L ^ var6 ^ -953537064232336537L);
                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) ^ 589745344 ^ 589745344;
                            var8 += 2;
                            continue;
                        }

                        if (var8 == -125439774) {
                            int var104 = Integer.rotateRight(-1920415673 ^ var6, 4) - 669900756;
                            var7 = Integer.rotateLeft(var6 ^ -1031923195, 15) + 1089268596 - 1089268596;
                            var104 = (Integer.rotateLeft(249014032 ^ var6, 4) + -797255125) * 249014033;

                            try {
                                var8 += 4;
                                if ((7672265990716214185L ^ var6 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1955666845, 15)));
                            } catch (UnsupportedOperationException var16) {
                                var7 = (int)(Integer.rotateLeft(var6 ^ -1955666845, 15) ^ 218476056184486731L ^ 218476056184486731L);
                            }

                            var8++;
                            continue;
                        }

                        if (var8 == 1677930962) {
                            int var102 = Integer.rotateLeft(-1309297088 ^ var6, 9) + -1860259589;
                            var5 = 1.0F - this.id_9921((float)var3 / Float.intBitsToFloat(-1307735972 + -1844611164));
                            var102 = (int)(711229914177781253L ^ var6 ^ 7700492179171294828L);
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1817422041, 15)));
                            continue;
                        }
                    } else {
                        if (var8 == -1643246078) {
                            int var110 = (Integer.rotateLeft(2057375928 ^ var6, 18) + -572611197) * 2057375929;
                            var7 = Integer.rotateLeft(var6 ^ 805138224, 15) ^ 865054395 ^ 865054395;
                            var110 = Integer.rotateLeft(1090384292 ^ var6, 11) - -484580841;
                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15);
                            var8 -= 5;
                            continue;
                        }

                        if (var8 == -1443370190) {
                            int var108 = Integer.rotateRight(-926165726 ^ var6, 12) + 1426878041;
                            var108 = (int)(5876715979442273777L ^ var6 ^ 7595582156840439501L);
                            var7 = (int)(Integer.rotateLeft(var6 ^ -1955666845, 15) ^ -3565933188373542285L ^ -3565933188373542285L);
                            var8 += 5;
                            continue;
                        }
                    }
                    break;
                case 3:
                    if (var8 == -1918775885) {
                        int var99 = (Integer.rotateLeft(1427724888 ^ var6, 13) + 1383043043) * 1427724889;
                        var7 = Integer.rotateLeft(var6 ^ -1634245145, 15) ^ 678720689 ^ 678720689;
                        var99 = Integer.rotateLeft(488445161 ^ var6, 6) + -1964824718;
                        var99 = (int)(-2328437061963158705L ^ var6 ^ -8585968541122424178L);
                        var7 = (int)(Integer.rotateLeft(var6 ^ -1955666845, 15) ^ 8780616972738900729L ^ 8780616972738900729L);
                        var8 -= 2;
                        continue;
                    }

                    if (var8 == 1349962787) {
                        int var96 = Integer.rotateLeft(1962774765 ^ var6, 17) - 789720046;
                        var96 = (int)(-5309956371904140465L ^ var6 ^ -9164681093239488177L);
                        var7 = Integer.rotateLeft(var6 ^ 544295603, 15) + -570638807 - -570638807;
                        var96 = Integer.rotateRight(1209253863 ^ var6, 12) - -1094591436;

                        try {
                            var8 += 4;
                            if ((5393533800261615949L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) + -1844328911 - -1844328911;
                        } catch (IllegalStateException var12) {
                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15);
                        }

                        var8 += 2;
                        continue;
                    }

                    int var90 = Integer.rotateRight(1377059907 ^ var6, 13) + -187571368;
                    if (var8 == -1955666845) {
                        var90 = Integer.rotateLeft(-1469495127 ^ var6, 8) + 1763535794;
                        var90 = (int)(7700001511917808463L ^ var6 ^ 3483678460230596710L);
                        if (!Cls_433()) {
                            var90 = (int)(-2107284831156231487L ^ var6 ^ 3046685189769291859L);
                            var7 = Integer.rotateLeft(var6 ^ -1886776056, 15) + -1456812571 - -1456812571;
                            var8 -= 4;
                        } else {
                            var90 = (int)(8666767866998703430L ^ var6 ^ -1470017602428641956L);
                            var7 = Integer.rotateLeft(var6 ^ -105909709, 15) + 1279218310 - 1279218310;
                            var8 += 5;
                        }
                        continue;
                    }

                    if (var8 == -105909709) {
                        var90 = Integer.rotateLeft(-2065219616 ^ var6, 3) + 475945819;
                        throw null;
                    }
                    break;
                case 4:
                    if (var8 == 808554708) {
                        int var87 = Integer.rotateLeft(-1948277244 ^ var6, 4) - -193807945;
                        var5 = 0.0F;
                        var7 = (int)(Integer.rotateLeft(var6 ^ -1112108783, 15) ^ -4345548341821614258L ^ -4345548341821614258L);
                        var87 = Integer.rotateLeft(-1142105695 ^ var6, 10) + -972293702;
                        var87 = (int)(8745559038966950735L ^ var6 ^ 1317447039465381741L);
                        var7 = Integer.rotateLeft(var6 ^ -1817422041, 15) ^ -2128234579 ^ -2128234579;
                        continue;
                    }
                    break;
                case 5:
                    if (var8 == -697773851) {
                        int var83 = Integer.rotateLeft(2025973864 ^ var6, 18) + -1546075181;
                        var1 = System.currentTimeMillis() - this.id_4112;
                        if (var1 >= (8223131882788258686L ^ 8223131882788258426L)) {
                            var83 = (int)(-5677178238200493667L ^ var6 ^ -4214913755305422916L);
                            var7 = Integer.rotateLeft(var6 ^ 742608677, 15);
                            var8 += 2;
                        } else {
                            var7 = Integer.rotateLeft(var6 ^ 543375182, 15);
                            var83 = Integer.rotateLeft(553903301 ^ var6, 7) - 64377622;
                            var83 = (int)(-2039766726541513905L ^ var6 ^ 7530162725422918323L);
                            var8 += 3;
                        }
                        continue;
                    }

                    if (var8 == 742608677) {
                        int var80 = Integer.rotateRight(1496694147 ^ var6, 14) + -773877224;
                        var3 = var1 - (2775125458597213731L ^ 2775125458597213991L);
                        if (var3 < (-8473510404864610318L ^ -8473510404864610914L)) {
                            var7 = Integer.rotateLeft(var6 ^ 2079438510, 15) ^ -548596615 ^ -548596615;
                            var80 = (Integer.rotateLeft(-2074201891 ^ var6, 3) - 197495294) * -2074201891;
                            var80 = (int)(5110634362736798543L ^ var6 ^ -4562002274066817016L);
                            var7 = Integer.rotateLeft(var6 ^ 1677930962, 15) ^ -809325710 ^ -809325710;
                            var8 -= 5;
                        } else {
                            try {
                                var8 -= 4;
                                if ((877051152226874595L ^ var6 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1374996677, 15)));
                            } catch (NoSuchElementException var17) {
                                var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1374996677, 15)));
                            }

                            var8++;
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var8 == 351500070) {
                        int var78 = Integer.rotateLeft(-1919514071 ^ var6, 4) + 697850418;
                        var78 = (int)(5702722697144101711L ^ var6 ^ -5379405606434557031L);

                        try {
                            var8 += 3;
                            var7 = (int)(Integer.rotateLeft(var6 ^ -1955666845, 15) ^ -813280472034912301L ^ -813280472034912301L);
                        } catch (IllegalStateException var14) {
                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) + -84875240 - -84875240;
                        }

                        var8 -= 4;
                        continue;
                    }

                    if (var8 == 201201206) {
                        int var76 = Integer.rotateLeft(-1561490871 ^ var6, 7) + -1088332270;
                        var76 = (int)(6944309231731665743L ^ var6 ^ -5361391207925060241L);

                        try {
                            var8 += 5;
                            if ((-4028464021465613011L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15);
                        } catch (IllegalStateException var11) {
                            var7 = (int)(Integer.rotateLeft(var6 ^ -1955666845, 15) ^ -6512005614329553530L ^ -6512005614329553530L);
                        }

                        var8 += 2;
                        continue;
                    }

                    if (var8 == 61158118) {
                        int var74 = Integer.rotateRight(421313443 ^ var6, 6) + 249059320;
                        var5 = 0.0F;
                        var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ 643548637, 15)));
                        var74 = (Integer.rotateLeft(1164463920 ^ var6, 11) + 1811887627) * 1164463921;
                        var7 = Integer.rotateLeft(var6 ^ -1817422041, 15) ^ -135998844 ^ -135998844;
                        var8 += 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var8 == -1817422041) {
                        return var5;
                    }

                    if (var8 == 203877143) {
                        int var73 = Integer.rotateRight(-689760062 ^ var6, 13) + 165519033;

                        try {
                            var8 -= 5;
                            var7 = (int)(Integer.rotateLeft(var6 ^ -1955666845, 15) ^ 1533766660036492722L ^ 1533766660036492722L);
                        } catch (IllegalArgumentException var13) {
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1955666845, 15)));
                        }

                        var8 += 5;
                        continue;
                    }

                    if (var8 == 1961573175) {
                        int var71 = Integer.rotateRight(-640378738 ^ var6, 14) - 1696340077;
                        var7 = Integer.rotateLeft(var6 ^ 1683612633, 15) + -1697957923 - -1697957923;
                        var71 = Integer.rotateLeft(-424450104 ^ var6, 15) + -199806861;

                        try {
                            var8 += 2;
                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) + 383395454 - 383395454;
                        } catch (IllegalStateException var10) {
                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15);
                        }
                        continue;
                    }
                    break;
                case 8:
                    if (var8 == -1886776056) {
                        int var66 = (Integer.rotateLeft(911478972 ^ var6, 9) - -1735678465) * 911478973;
                        if (!this.id_4705) {
                            var7 = Integer.rotateLeft(var6 ^ -1491098834, 15) ^ -1953202331 ^ -1953202331;
                            var66 = Integer.rotateLeft(-1801488031 ^ var6, 5) + 61690362;
                            var66 = (int)(6209856252019010383L ^ var6 ^ 6037219448949637514L);
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ 61158118, 15)));
                            var8 += 4;
                        } else {
                            var66 = (int)(-5848577237122240788L ^ var6 ^ -6446309703025758086L);
                            var7 = Integer.rotateLeft(var6 ^ 545700940, 15) ^ -1884395897 ^ -1884395897;
                            var66 = (int)(4267527665632726217L ^ var6 ^ 7415927556994882467L);
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -697773851, 15)));
                            var8 -= 5;
                        }
                        continue;
                    }
                    break;
                case 10:
                    if (var8 == 294348554) {
                        int var63 = Integer.rotateLeft(-1715789919 ^ var6, 6) + -1576635462;
                        var63 = (int)(6559969616483117903L ^ var6 ^ -7041233868934276158L);
                        var7 = Integer.rotateLeft(var6 ^ 978939376, 15);
                        var63 = Integer.rotateRight(1821617219 ^ var6, 16) + 708803416;

                        try {
                            var8 -= 4;
                            if ((-7740401973199095655L ^ var6 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) ^ -2057389237 ^ -2057389237;
                        } catch (NoSuchElementException var9) {
                            var7 = (int)(Integer.rotateLeft(var6 ^ -1955666845, 15) ^ -1849058259069472245L ^ -1849058259069472245L);
                        }

                        var8 += 2;
                        continue;
                    }
                    break;
                case 11:
                    if (var8 == -1374996677) {
                        int var62 = (Integer.rotateRight(-1692414338 ^ var6, 6) - -851992451) * -1692414337;
                        var5 = 0.0F;
                        var7 = Integer.rotateLeft(var6 ^ -1817422041, 15);
                        continue;
                    }
                    break;
                case 14:
                    if (var8 == 543375182) {
                        int var59 = Integer.rotateLeft(1902622413 ^ var6, 17) - -1075002866;
                        var59 = (int)(-5488453151141598385L ^ var6 ^ -3706318344866444677L);
                        var5 = Float.intBitsToFloat(1490424893 + -433460285)
                            + Float.intBitsToFloat(1429833044 + -372868436) * id_6994(this, (float)var1 / Float.intBitsToFloat(409882347 - -722710805));
                        var7 = Integer.rotateLeft(var6 ^ -1817422041, 15) ^ -1314361386 ^ -1314361386;
                        var59 = (Integer.rotateLeft(-1515099724 ^ var6, 7) - 349793287) * -1515099723;
                        var8 -= 3;
                        continue;
                    }
                    break;
                case 15:
                    if (var8 == 721754415) {
                        int var10000 = Integer.rotateRight(-1454129233 ^ var6, 8) - -2055088788;
                        var7 = (int)(Integer.rotateLeft(var6 ^ -297432662, 15) ^ 8959540403355498821L ^ 8959540403355498821L);
                        var10000 = (Integer.rotateLeft(-1703486340 ^ var6, 6) - -1195224513) * -1703486339;
                        var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) + -1868718836 - -1868718836;
                        var8++;
                        continue;
                    }
            }

            int var113 = (Integer.rotateLeft(-1841758916 ^ var6, 5) - -1186707073) * -1841758915;
            var7 = Integer.rotateLeft(var6 ^ -1955666845, 15) ^ 1176381206 ^ 1176381206;
        }
    }

    private float id_9922() {
        if (!this.id_4705) {
            return 0.0F;
        }

        long var1 = System.currentTimeMillis() - this.id_4112;
        if (var1 < 260L) {
            return 0.5F + 0.5F * this.id_9921((float)var1 / 260.0F);
        }

        if (!this.id_4826) {
            this.id_4826 = true;
            if (this.id_9895 != null) {
                this.id_9908(this.id_9895, 360, 2400.0F);
                this.id_9908(this.id_9895, 1200, 300.0F);
            }
        }

        long var3 = var1 - 260L;
        if (var3 >= 620L) {
            this.id_4705 = false;
            return 0.0F;
        } else {
            return 1.0F - this.id_9921((float)var3 / 620.0F);
        }
    }

    private void id_6364(class_1309 var1) {
        try {
            int var2 = -1221732619;
            var2 = Integer.rotateLeft(var2 * 1753151031, 20) ^ -1495188596;
            int var3 = var2 ^ 1422787577;
            if ((var3 ^ var2) != 1422787577) {
                int var10000 = (-471608052 ^ var2) + -1458283387;
            }

            if ((517 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (var1 != null) {
            this.id_9920();
            this.id_0547();
            this.id_3744(var1);
            Cls_694(this, var1, Integer.rotateLeft(-1290963461 ^ -1167231493, 16), id_9923(-335822401 ^ -1460813377));
            this.id_9908(var1, 1193603884 + -1193600284, Float.intBitsToFloat(-1989956649 + -1166191575));
            this.id_9895 = var1;
        }
    }

    private float id_4162(boolean var1) {
        int var3 = 218787473;
        var3 = Integer.rotateLeft(var3 * -1245800711, 5) ^ 1611768981;
        var3 = Integer.rotateLeft((var1 ? 1 : 0) ^ var3, 10);
        int var4 = var3 ^ 1789497405;
        if ((var4 ^ var3) != 1789497405) {
            int var10000 = (1738800812 ^ var3) - -1530639130;
        }

        float var2 = var1 ? id_9924(this) : this.id_8592();
        if (var2 < Float.intBitsToFloat(-277147739 ^ -723986257)) {
            return 0.0F;
        } else {
            return var2 > Float.intBitsToFloat(1274128900 ^ 1955533398) ? 1.0F : var2;
        }
    }

    private void id_3744(class_1297 var1) {
        int var9 = -122185443;
        var9 = Integer.rotateLeft(var9 * 915057171, 14) ^ 362387111;
        var9 = System.identityHashCode(this) ^ var9;
        int var10 = var9 ^ -215291113;
        if ((var10 ^ var9) != -215291113) {
            int var10000 = (194867722 ^ var9) - -1014740178;
        }

        if (mc.field_1724 != null && var1 != null) {
            class_243 var2 = mc.field_1724.method_33571();
            class_243 var3 = var1.method_19538().method_1031(0.0, id_8904(var1) * Double.longBitsToDouble(-1685668534156340179L ^ -2919654832055856083L), 0.0);
            class_243 var4 = id_5808(var3, var2);
            double var5 = Math.sqrt(var4.field_1352 * var4.field_1352 + var4.field_1350 * var4.field_1350);
            float var7 = (float)class_3532.method_15338(
                Math.toDegrees(Math.atan2(var4.field_1350, var4.field_1352)) - Double.longBitsToDouble(4285760982788628107L ^ 8875632690520940171L)
            );
            float var8 = (float)(-Math.toDegrees(Math.atan2(var4.field_1351, var5)));
            if (Math.abs(class_3532.method_15393(id_9925(mc.field_1724) - var7)) > Float.intBitsToFloat(id_9926(59227700 ^ 1267187236, 26))
                || Math.abs(class_3532.method_15393(mc.field_1724.method_36455() - var8)) > Float.intBitsToFloat(20983874 - -1063243710)) {
                mc.field_1724.method_36456(var7);
                mc.field_1724.method_36457(var8);
            }
        }
    }

    private int id_0899(float var1, float var2) {
        int var6 = 582820239;
        var6 = Integer.rotateLeft(var6 * -1330128599, 14) ^ -297023977;
        var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 28);
        var6 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var6, 21);
        int var7 = var6 ^ -574026612;
        if ((var7 ^ var6) != -574026612) {
            int var10000 = (-9163517 ^ var6) + -1326812683;
        }

        int var3 = class_3532.method_15340(
            (int)(Float.intBitsToFloat(Integer.rotateLeft(-1125434815 ^ -1491912125, 29)) * var1), 0, Integer.reverse(-898997633) ^ -28944724
        );
        int var4 = class_3532.method_15340((int)(Float.intBitsToFloat(-1730167726 + -1432403026) * var2), 0, Integer.rotateLeft(525399478 ^ 525276598, 19));
        int var5 = class_3532.method_15340((int)(Float.intBitsToFloat(1948689666 - 816293122) * var1 * var2), 0, id_9927(-1437975410 ^ -1447674738, 14));
        return var3 << (Integer.reverse(894485370) ^ 1589840564) | var4 << -1354345105 - -1354345121 | var5 << (1696771220 ^ 1696771228) | var5;
    }

    private void id_9913(Cls_021 var1) {
        float var2 = this.id_4162(true);
        if (var2 != 0.0F) {
            int var3 = mc.method_22683().method_4486();
            int var4 = mc.method_22683().method_4502();
            float var5 = var3 / 2.0F * (1.0F - var2) * (1.0F - var2);
            float var6 = var4 / 2.0F * (1.0F - var2) * (1.0F - var2);
            int var7 = class_3532.method_15340((int)(255.0F * (1.0F - var2 / 1.25F)), 0, 255);
            int var8 = class_3532.method_15340((int)(190.0F * var2), 0, 255);
            int var9 = var8 << 24 | 0xFF0000 | var7 << 8 | var7;
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA, class_4535.ONE, class_4534.ZERO);
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShaderTexture(0, id_9892);
            RenderSystem.setShader(class_10142.field_53880);
            class_4587 var10 = var1.id_0821().method_51448();
            Matrix4f var11 = var10.method_23760().method_23761();
            float var12 = -var5;
            float var13 = -var6;
            float var14 = var3 + var5;
            float var15 = var4 + var6;
            class_287 var16 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var16.method_22918(var11, var12, var13, 0.0F).method_22913(0.0F, 0.0F).method_39415(var9);
            var16.method_22918(var11, var12, var15, 0.0F).method_22913(0.0F, 1.0F).method_39415(var9);
            var16.method_22918(var11, var14, var15, 0.0F).method_22913(1.0F, 1.0F).method_39415(var9);
            var16.method_22918(var11, var14, var13, 0.0F).method_22913(1.0F, 0.0F).method_39415(var9);
            class_9801 var17 = var16.method_60794();
            if (var17 != null) {
                class_286.method_43433(var17);
            }

            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
        }
    }

    private float id_9921(float var1) {
        int var2 = id_3705.id_6276(-501520616);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 26);
        int var3 = var2 ^ -1995010455;
        if ((var3 ^ var2) != -1995010455) {
            int var10000 = (Integer.rotateLeft(1796073841 ^ var2, 16) + -83041302) * 1796073841;
            var10000 = (int)(-6215170568336643249L ^ var2 ^ 8352069657418071727L);
        }

        var1 = class_3532.method_15363(var1, 0.0F, 1.0F);
        return 1.0F - (float)Math.pow(1.0F - var1, Double.longBitsToDouble(8054729084838515985L ^ 3440791266597442833L));
    }

    private static int id_9910(int var0, int var1) {
        int var2 = -1563719953;
        var2 = Integer.rotateLeft(var2 * 105660121, 9) ^ 1962423215;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 225860731;
        if ((var3 ^ var2) != 225860731) {
            int var10000 = (-1346512236 ^ var2) + -363434793;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static void id_3729() {
        int var0 = -1788064072;
        var0 = Integer.rotateLeft(var0 * 1641008071, 26) ^ -821233837;
        int var1 = var0 ^ -216586616;
        if ((var1 ^ var0) != -216586616) {
            int var10000 = (1719363632 ^ var0) + -1847035067;
        }

        Cls_834.id_0022();
    }

    private static boolean id_9905(Cls_359 var0, class_1309 var1) {
        int var2 = -201090642;
        var2 = Integer.rotateLeft(var2 * -25043147, 25) ^ 615987771;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 4);
        int var3 = var2 ^ -1434343906;
        if ((var3 ^ var2) != -1434343906) {
            int var10000 = (1585594288 ^ var2) - 2019482654;
        }

        return var0.id_6318(var1);
    }

    private static String[] id_9917(String var0) {
        int var5 = 1408604017;
        var5 = Integer.rotateLeft(var5 * 1692696505, 17) ^ 2068769270;
        int var6 = var5 ^ 373970470;
        if ((var6 ^ var5) != 373970470) {
            int var10000 = (1170194775 ^ var5) + 332288203;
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

    private static boolean Cls_433() {
        int var0 = 1814082881;
        var0 = Integer.rotateLeft(var0 * 1552934519, 6) ^ -7050730;
        int var1 = var0 ^ -382126000;
        if ((var1 ^ var0) != -382126000) {
            int var10000 = (-2061923055 ^ var0) + 144782179;
        }

        return Cls_834.id_0025();
    }

    private static class_243 id_9909(class_243 var0, double var1, double var3, double var5) {
        int var7 = id_3705.id_6276(-276223630);
        var7 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var7;
        var7 = (int)Double.doubleToLongBits(var5) ^ var7;
        int var8 = var7 ^ 1399957249;
        if ((var8 ^ var7) != 1399957249) {
            int var10000 = (Integer.rotateRight(-1124561293 ^ var7, 10) + -428417240) * -1124561293;
        }

        return var0.method_1031(var1, var3, var5);
    }

    private static float id_6994(FragEffectsModule var0, float var1) {
        int var2 = id_3705.id_6276(-1007560274);
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 2);
        int var3 = var2 ^ -1275054273;
        if ((var3 ^ var2) != -1275054273) {
            int var10000 = (Integer.rotateLeft(2012343953 ^ var2, 17) + -1968602422) * 2012343953;
            var10000 = (int)(-5385389621258163377L ^ var2 ^ 8946544808230963031L);
        }

        return var0.id_9921(var1);
    }

    private static float id_9925(class_746 var0) {
        int var1 = 181513279;
        var1 = Integer.rotateLeft(var1 * 1542350347, 16) ^ 1614069258;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ -1350566105;
        if ((var2 ^ var1) != -1350566105) {
            int var10000 = (-1515302120 ^ var1) - -1225332541;
        }

        return var0.method_36454();
    }

    private static float id_9923(int var0) {
        int var1 = 1861557209;
        var1 = Integer.rotateLeft(var1 * -558791565, 18) ^ -1161228137;
        int var2 = var1 ^ -136737748;
        if ((var2 ^ var1) != -136737748) {
            int var10000 = (-1725130763 ^ var1) + 1374347456;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_9918() {
        int var0 = id_3705.id_6276(-388607725);
        int var1 = var0 ^ 1668149590;
        if ((var1 ^ var0) != 1668149590) {
            int var10000 = Integer.rotateLeft(-1950638011 ^ var0, 4) - -266991722;
            var10000 = (int)(5262753548786264911L ^ var0 ^ -2197612469697298493L);
        }

        return Cls_834.id_0021();
    }

    private static boolean id_3578(Cls_359 var0) {
        int var1 = -1374787340;
        var1 = Integer.rotateLeft(var1 * 1852282611, 26) ^ -798058014;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1127466140;
        if ((var2 ^ var1) != 1127466140) {
            int var10000 = (-314725272 ^ var1) - 1753144089;
        }

        return var0.id_6315();
    }

    private static class_243 id_5808(class_243 var0, class_243 var1) {
        int var2 = 1704386954;
        var2 = Integer.rotateLeft(var2 * 1388608117, 27) ^ -1563387413;
        int var3 = var2 ^ 1094467480;
        if ((var3 ^ var2) != 1094467480) {
            int var10000 = (615177746 ^ var2) - 1160615646;
        }

        return var0.method_1020(var1);
    }

    private static String[] fzwa75r9(String var0) {
        return var0.split("\u0007\u0012", -1);
    }

    public static FragEffectsModule id_9928() {
        int var0 = id_3705.id_6276(-160723443);
        int var1 = var0 ^ -680033683;
        if ((var1 ^ var0) != -680033683) {
            id_3705.id_9929(555486304, var0);
            int var10000 = (int)(-4671510611462816747L ^ var0 ^ 1639928357452567431L);
        }

        return id_8021;
    }

    private static boolean id_9919(Cls_359 var0) {
        int var1 = 301175774;
        var1 = Integer.rotateLeft(var1 * -224988047, 26) ^ -1863360922;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1756919944;
        if ((var2 ^ var1) != 1756919944) {
            int var10000 = (2035018582 ^ var1) - 1876528058;
        }

        return var0.id_6315();
    }

    private static int id_9926(int var0, int var1) {
        int var2 = id_3705.id_6276(1110257532);
        var2 = Integer.rotateRight(var1 ^ var2, 28);
        int var3 = var2 ^ 1251361753;
        if ((var3 ^ var2) != 1251361753) {
            int var10000 = Integer.rotateLeft(146500773 ^ var2, 4) - 319801142;
            var10000 = (int)(-3888362844498629809L ^ var2 ^ 8665069831520270786L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_9927(int var0, int var1) {
        int var2 = 226118375;
        var2 = Integer.rotateLeft(var2 * -1020667809, 6) ^ -1967417577;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 868181957;
        if ((var3 ^ var2) != 868181957) {
            int var10000 = (1053109538 ^ var2) - -1188677905;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_9911(int var0) {
        int var1 = id_3705.id_6276(1389510630);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1431615969;
        if ((var2 ^ var1) != 1431615969) {
            int var10000 = Integer.rotateRight(126256647 ^ var1, 3) - -307766764;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_9924(FragEffectsModule var0) {
        int var1 = -273503944;
        var1 = Integer.rotateLeft(var1 * -1158589349, 9) ^ -371253233;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 900282857;
        if ((var2 ^ var1) != 900282857) {
            int var10000 = (-635727663 ^ var1) + -350234446;
        }

        return var0.id_9922();
    }
}
