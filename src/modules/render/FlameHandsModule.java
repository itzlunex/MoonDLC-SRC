package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1306;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5498;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "FlameHands", category = ModuleCategory.Cls_213, desc = "Spawns dynamic glowing flames wrapping your hands/items")
public class FlameHandsModule extends ModuleBase {
    private static FlameHandsModule id_7983;
    private final Cls_575 id_4693 = new Cls_575(this, "Hands");
    private final Cls_743 id_7984 = new Cls_743(this.id_4693, "Both");
    private final Cls_743 Cls_507 = new Cls_743(this.id_4693, "Main Only");
    private final Cls_743 id_7985 = new Cls_743(this.id_4693, "Off Only");
    private final Cls_575 id_7986 = new Cls_575(this, "Render Mode");
    private final Cls_743 id_7987 = new Cls_743(this.id_7986, "Bloom");
    private final Cls_743 id_1480 = new Cls_743(this.id_7986, "Glow");
    private final Cls_575 id_5373 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_0834 = new Cls_743(this.id_5373, "Static");
    private final Cls_743 VehicleBoostModule = new Cls_743(this.id_5373, "Gradient");
    private final Cls_743 Cls_391 = new Cls_743(this.id_5373, "Rainbow");
    private final Cls_208 id_7988 = new Cls_208(this, "Primary Color")
        .id_0303(
            new Cls_349(
                255.0F,
                80.0F,
                20.0F,
                255.0F
            )
        );
    private final Cls_208 Cls_809 = new Cls_208(this, "Secondary Color")
        .id_0303(
            new Cls_349(
                255.0F,
                200.0F,
                0.0F,
                255.0F
            )
        );
    private final Cls_366 id_7989 = new Cls_366(this, "Size")
        .id_0154(0.05F)
        .id_0155(0.8F)
        .id_0156(0.01F)
        .id_0157(0.25F);
    private final Cls_366 id_7990 = new Cls_366(this, "Density")
        .id_0154(10.0F)
        .id_0155(300.0F)
        .id_0156(5.0F)
        .id_0157(100.0F);
    private final Cls_366 id_7991 = new Cls_366(this, "Lifetime")
        .id_0154(0.1F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.35F);
    private final Cls_366 id_7992 = new Cls_366(this, "Buoyancy")
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.5F);
    private final Cls_366 id_7993 = new Cls_366(this, "Turbulence")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.3F);
    private final Cls_366 id_5779 = new Cls_366(this, "Inertia/Lag")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.5F);
    private final Cls_214 id_4721 = new Cls_214(this, "Only When Holding").id_0305(false);
    private final CopyOnWriteArrayList id_7994 = new CopyOnWriteArrayList();
    private final CopyOnWriteArrayList id_7148 = new CopyOnWriteArrayList();
    private final Map id_1895 = new HashMap();
    private final Map<Object, Float> id_6653 = new HashMap<>();
    private final Map<Object, Float> id_7995 = new HashMap<>();
    private final Map<Object, Float> id_6425 = new HashMap<>();
    private static final int Cls_407 = 750305347;
    private static final int Cls_084 = 1758675520;

    public FlameHandsModule() {
        id_7983 = this;
    }

    @Override
    public void nc() {
        this.id_7994.clear();
        id_5158(this.id_7148);
        this.id_1895.clear();
        this.id_6653.clear();
        this.id_7995.clear();
        this.id_6425.clear();
    }

    private static Cls_349 id_4994(Cls_208 var0) {
        return var0.id_0337();
    }

    public static FlameHandsModule id_2617() {
        return id_7983;
    }

    public void id_8000(class_1306 var1, class_4587 var2, class_4597 var3, int var4, boolean var5) {
        if (this.id_0007() && mc.field_1724 != null && mc.field_1773 != null && mc.field_1773.method_19418() != null) {
            if (mc.field_1690.method_31044() == class_5498.field_26664) {
                boolean var6 = var1 == mc.field_1724.method_6068();
                if (!var6 || this.id_4693.id_0343() != this.id_7985) {
                    if (var6 || this.id_4693.id_0343() != this.Cls_507) {
                        if (!this.id_4721.id_0179() || var5) {
                            long var7 = System.currentTimeMillis();
                            if (!this.id_1895.containsKey(var1)) {
                                this.id_1895.put(var1, var7);
                                this.id_7995.put(var1, mc.field_1773.method_19418().method_19330());
                                this.id_6425.put(var1, mc.field_1773.method_19418().method_19329());
                            } else {
                                long var9 = (Long)this.id_1895.get(var1);
                                float var11 = (float)(var7 - var9) / 1000.0F;
                                this.id_1895.put(var1, var7);
                                if (var11 > 0.05F) {
                                    var11 = 0.05F;
                                }

                                if (var11 <= 0.0F) {
                                    var11 = 0.001F;
                                }

                                float var12 = mc.field_1773.method_19418().method_19330();
                                float var13 = mc.field_1773.method_19418().method_19329();
                                float var14 = this.id_7995.getOrDefault(var1, var12);
                                float var15 = this.id_6425.getOrDefault(var1, var13);
                                float var16 = var12 - var14;
                                float var17 = var13 - var15;
                                if (var16 > 180.0F) {
                                    var16 -= 360.0F;
                                }

                                if (var16 < -180.0F) {
                                    var16 += 360.0F;
                                }

                                this.id_7995.put(var1, var12);
                                this.id_6425.put(var1, var13);
                                float var18 = this.id_5779.id_0175() * 0.008F;
                                float var19 = -var16 * var18;
                                float var20 = var17 * var18;
                                float var21 = 0.0F;
                                float var22 = 0.0F;
                                float var23 = 0.0F;
                                float var24 = 0.0F;
                                if (mc.field_1724 != null) {
                                    class_243 var25 = mc.field_1724.method_18798();
                                    Vector3f var26 = new Vector3f((float)var25.field_1352, (float)var25.field_1351, (float)var25.field_1350);
                                    Quaternionf var27 = new Quaternionf(mc.field_1773.method_19418().method_23767()).conjugate();
                                    var26.rotate(var27);
                                    float var28 = this.id_5779.id_0175() * 0.15F;
                                    var22 = -var26.x * var28;
                                    var23 = -var26.y * var28;
                                    var24 = -var26.z * var28;
                                }

                                float var51 = var19 + var22;
                                float var52 = var20 + var23;
                                float var53 = var21 + var24;
                                float var54 = this.id_7992.id_0175() * 0.012F;
                                float var29 = this.id_7993.id_0175() * 0.008F;
                                float var30 = 0.86F;
                                CopyOnWriteArrayList<id_1592> var31 = var1 == class_1306.field_6183 ? this.id_7994 : this.id_7148;

                                for (id_1592 var33 : var31) {
                                    if (var33.id_8001(var11, var51, var52 + var54, var53, var30, var29)) {
                                        var31.remove(var33);
                                    }
                                }

                                float var55 = this.id_7990.id_0175();
                                float var34 = 1.0F / var55;
                                float var35 = this.id_6653.getOrDefault(var1, 0.0F);
                                var35 += var11;
                                float var36 = var5 ? 0.45F : 0.15F;
                                float var37 = var5 ? 0.06F : 0.04F;
                                ThreadLocalRandom var38 = ThreadLocalRandom.current();

                                while (var35 >= var34) {
                                    var35 -= var34;
                                    float var39 = var38.nextFloat();
                                    float var40 = var38.nextFloat(-var37, var37);
                                    float var41 = var39 * var36 + var38.nextFloat(-0.015F, 0.015F);
                                    float var42 = -var39 * var36 * 0.35F + var38.nextFloat(-0.015F, 0.015F);
                                    float var43 = var38.nextFloat(-0.001F, 0.001F);
                                    float var44 = var38.nextFloat(0.003F, 0.008F);
                                    float var45 = var38.nextFloat(-0.001F, 0.001F);
                                    float var46 = this.id_7989.id_0175() * var38.nextFloat(0.7F, 1.3F);
                                    var46 *= 1.0F - var39 * 0.4F;
                                    float var47 = this.id_7991.id_0175() * var38.nextFloat(0.8F, 1.2F);
                                    if (var47 < 0.1F) {
                                        var47 = 0.1F;
                                    }

                                    float var48 = var38.nextFloat() * 360.0F;
                                    float var49 = var38.nextFloat(-90.0F, 90.0F);
                                    Cls_349 var50 = this.id_8002(var7);
                                    var31.add(new id_1592(var40, var41, var42, var43, var44, var45, var46, var47, var50, var48, var49));
                                }

                                this.id_6653.put(var1, var35);
                                if (!var31.isEmpty()) {
                                    class_2960 var57 = this.id_7986.id_0343() == this.id_7987
                                        ? Moondlc.id("images/particles/bloom.png")
                                        : Moondlc.id("images/particles/glow.png");
                                    class_4588 var58 = var3.getBuffer(class_1921.method_23580(var57));
                                    Matrix4f var59 = var2.method_23760().method_23761();

                                    for (id_1592 var61 : var31) {
                                        Vector4f var62 = new Vector4f(var61.Cls_628, var61.id_8003, var61.id_6581, 1.0F);
                                        var59.transform(var62);
                                        var2.method_22903();
                                        var2.method_34426();
                                        var2.method_46416(var62.x, var62.y, var62.z);
                                        var2.method_22907(class_7833.field_40718.rotationDegrees(var61.id_8004));
                                        Matrix4f var63 = var2.method_23760().method_23761();
                                        Cls_349 var65 = this.id_8005(var61.id_8006(), var61.id_8007);
                                        float var66 = var61.id_4479 / 2.0F;
                                        var58.method_22918(var63, -var66, var66, 0.0F)
                                            .method_1336((int)var65.id_0349(), (int)var65.id_0325(), (int)var65.id_0352(), (int)var65.id_0326())
                                            .method_22913(0.0F, 1.0F)
                                            .method_22922(class_4608.field_21444)
                                            .method_60803(var4)
                                            .method_22914(0.0F, 1.0F, 0.0F);
                                        var58.method_22918(var63, var66, var66, 0.0F)
                                            .method_1336((int)var65.id_0349(), (int)var65.id_0325(), (int)var65.id_0352(), (int)var65.id_0326())
                                            .method_22913(1.0F, 1.0F)
                                            .method_22922(class_4608.field_21444)
                                            .method_60803(var4)
                                            .method_22914(0.0F, 1.0F, 0.0F);
                                        var58.method_22918(var63, var66, -var66, 0.0F)
                                            .method_1336((int)var65.id_0349(), (int)var65.id_0325(), (int)var65.id_0352(), (int)var65.id_0326())
                                            .method_22913(1.0F, 0.0F)
                                            .method_22922(class_4608.field_21444)
                                            .method_60803(var4)
                                            .method_22914(0.0F, 1.0F, 0.0F);
                                        var58.method_22918(var63, -var66, -var66, 0.0F)
                                            .method_1336((int)var65.id_0349(), (int)var65.id_0325(), (int)var65.id_0352(), (int)var65.id_0326())
                                            .method_22913(0.0F, 0.0F)
                                            .method_22922(class_4608.field_21444)
                                            .method_60803(var4)
                                            .method_22914(0.0F, 1.0F, 0.0F);
                                        var2.method_22909();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private Cls_349 id_8005(float var1, Cls_349 var2) {
        if (!Cls_834.id_0021()) {
            id_8008();
        }

        Cls_349 var3 = var2;
        Cls_349 var4 = id_8009(this.id_5373) == this.VehicleBoostModule ? id_4994(this.Cls_809) : var2;
        Cls_349 var5 = id_8010(var3, var4, var1);
        float var6 = 1.0F - var1;
        return var5.id_0251(var6);
    }

    private Cls_349 id_8002(long var1) {
        if (id_8011()) {
            throw null;
        } else if (this.id_5373.id_0343() == this.id_0834) {
            return this.id_7988.id_0337();
        } else if (this.id_5373.id_0343() == this.VehicleBoostModule) {
            float var7 = (float)(
                Math.sin(var1 * 0.003) * 0.5
                    + 0.5
            );
            return this.id_7988.id_0337().id_0248(this.Cls_809.id_0337(), var7);
        } else {
            float var3 = (float)(var1 % (4000L)) / 4000.0F;
            return Cls_349.id_0686(var3, 1.0F, 1.0F);
        }
    }

    private static boolean id_8011() {
        return Cls_834.id_0025();
    }

    private static String id_8013(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1291280977) + var2 ^ var5 * -876727663) ^ Cls_407) + Cls_084);
        }

        return new String(var4);
    }

    private static String[] id_7999(String var0) {
        return var0.split("\u0007\u0013", -1);
    }

    private static void id_8008() {
        Cls_834.id_0022();
    }

    private static String[] xgw13diz(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_5158(CopyOnWriteArrayList var0) {
        var0.clear();
    }

    private static Cls_743 id_8009(Cls_575 var0) {
        return var0.id_0343();
    }

    private static Cls_349 id_8010(Cls_349 var0, Cls_349 var1, float var2) {
        return var0.id_0248(var1, var2);
    }
}
