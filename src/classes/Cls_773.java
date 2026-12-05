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
import net.minecraft.class_10142;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public class Cls_773 extends Cls_493 {
    public final String id_9392;
    private float id_11174 = 1.0F;
    private float id_9679 = 0.0F;
    private float Cls_149 = 1.0F;
    private boolean id_11175 = false;
    private static final int id_6020 = -147277341;
    private static final int id_11176 = -187667546;
    private static final int id_11177 = -699286053;
    private static final int id_11134 = 315304397;
    private static final int q4g8eduql1 = 959395686;
    private static final int j2y5u7kmh = 1843878796;

    public Cls_773() {
        this("target/rounded_target_esp");
    }

    public Cls_773(String var1) {
        this.id_9392 = var1;
    }



    private static String id_9242(String var0, int var1, int var2, int var3) {
        int var6 = Cls_778.id_8827(-1410468080);
        var6 = Integer.rotateLeft(var2 ^ var6, 16);
        int var7 = var6 ^ -317428566;
        if ((var7 ^ var6) != -317428566) {
            int var10000 = (Integer.rotateRight(1190763450 ^ var6, 11) + -1667794239) * 1190763451;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -972543803) + var5 ^ id_6020, 11) ^ var2 + id_11176);
        }

        return new String(var4);
    }

    @Override
    public void id_0448() {
        if (id_4035 != null && this.id_4034()) {
            float var1 = TargetEspModule.Cls_479().id_5035().id_0175();
            this.id_9679 = this.id_11174;
            if (id_4042.id_1127() > 0.8) {
                this.id_11174 = this.id_11174 + this.Cls_149 * var1;
                if (this.Cls_149 > 25.0F * Math.max(var1, 0.1F)) {
                    this.id_11175 = true;
                }

                if (this.Cls_149 < -25.0F * Math.max(var1, 0.1F)) {
                    this.id_11175 = false;
                }
            }

            this.Cls_149 = (float)((this.id_11175 ? this.Cls_149 - 0.5F * var1 : this.Cls_149 + 0.5F * var1) * id_4042.id_1127());
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (id_4035 != null && this.id_4034()) {
            class_4184 var2 = mc.field_1773.method_19418();
            double var3 = Cls_493.id_4036() - var2.method_19326().field_1352;
            double var5 = Cls_493.id_4040() - var2.method_19326().field_1351;
            double var7 = Cls_493.id_4037() - var2.method_19326().field_1350;
            double var9 = Cls_798.id_7414(this.id_8360, id_8358.id_1127()) * TargetEspModule.Cls_479().id_5333().id_0175() * this.id_1501(var1.id_0333());
            class_4587 var11 = new class_4587();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            var11.method_22907(class_7833.field_40714.rotationDegrees(var2.method_19329()));
            var11.method_22907(class_7833.field_40716.rotationDegrees(var2.method_19330() + 180.0F));
            var11.method_22904(var3, var5 + id_4035.method_17682() / 2.0F, var7);
            var11.method_22907(class_7833.field_40716.rotationDegrees(-var2.method_19330()));
            var11.method_22907(class_7833.field_40714.rotationDegrees(var2.method_19329()));
            var11.method_22907(class_7833.field_40718.rotationDegrees(Cls_798.id_7414(this.id_9679, this.id_11174)));
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.setShaderTexture(0, Cls_713.id_3822(this.id_9392));
            var11.method_22904(-var9 / 2.0, -var9 / 2.0, -0.01);
            Matrix4f var12 = var11.method_23760().method_23761();
            RenderSystem.setShader(class_10142.field_53880);
            int var13 = (int)(id_4042.id_1127() * TargetEspModule.Cls_479().Cls_167().id_0175() * 255.0);
            int var14 = TargetEspModule.Cls_479().id_4041(var13).getRGB();
            int var15 = TargetEspModule.Cls_479().id_8182(var13).getRGB();
            class_287 var16 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var16.method_22918(var12, 0.0F, (float)var9, 0.0F).method_22913(0.0F, 1.0F).method_39415(var14);
            var16.method_22918(var12, (float)var9, (float)var9, 0.0F).method_22913(1.0F, 1.0F).method_39415(var15);
            var16.method_22918(var12, (float)var9, 0.0F, 0.0F).method_22913(1.0F, 0.0F).method_39415(var14);
            var16.method_22918(var12, 0.0F, 0.0F, 0.0F).method_22913(0.0F, 0.0F).method_39415(var15);
            class_286.method_43433(var16.method_60800());
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA);
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    @Override
    public boolean id_5399() {
        int var1 = -1209659823;
        var1 = Integer.rotateLeft(var1 * -762566325, 15) ^ -1087705858;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ 30130540;
        if ((var2 ^ var1) != 30130540) {
            int var10000 = (-1238511811 ^ var1) + -357191892;
        }

        return true;
    }

    private static String[] tp5ar3ydixm(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite n67hjb0gr8c3v(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ q4g8eduql1 ^ var1.hashCode() ^ var5 + j2y5u7kmh ^ var8 * 1873245445 ^ q4g8eduql1, 28) ^ j2y5u7kmh
                );
            }

            String[] var9 = tp5ar3ydixm(new String(var7));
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

    private static CallSite id_3992(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2052068513;
            var15 = Integer.rotateLeft(var15 * 1405523491, 19) ^ 1454540322;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 2);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 16);
            int var16 = var15 ^ 593860852;
            if ((var16 ^ var15) != 593860852) {
                int var10000 = (-1496681557 ^ var15) + -1415400219;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_11177 ^ var1.hashCode() ^ var5 + id_11134 ^ var8 * -1576207591 ^ id_11177, 25) ^ id_11134);
            }

            String[] var9 = id_11178(new String(var7));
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

    private static String[] id_11178(String var0) {
        int var1 = -1191654405;
        var1 = Integer.rotateLeft(var1 * 931085809, 13) ^ 1656792606;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 19);
        int var2 = var1 ^ -76663118;
        if ((var2 ^ var1) != -76663118) {
            int var10000 = (1133968713 ^ var1) + 2073693844;
        }

        return var0.split("\u0002\u0018", -1);
    }
}
