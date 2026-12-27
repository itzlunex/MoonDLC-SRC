package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1764;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import net.minecraft.class_811;

@ModuleInfo(name = "SwingAnimation", category = ModuleCategory.Cls_213, desc = "Changes first-person item swing animations")
public class SwingAnimationModule extends ModuleBase {
    private static SwingAnimationModule id_2008;
    public final Cls_575 id_10637 = new Cls_575(this, "Mode");
    public final Cls_743 id_10962 = new Cls_743(this.id_10637, "Mode 1");
    public final Cls_743 id_8514 = new Cls_743(this.id_10637, "Mode 2");
    public final Cls_743 id_0305 = new Cls_743(this.id_10637, "Mode 3");
    public final Cls_743 id_4458 = new Cls_743(this.id_10637, "Mode 4");
    public final Cls_743 id_10963 = new Cls_743(this.id_10637, "Mode 5");
    public final Cls_743 id_2082 = new Cls_743(this.id_10637, "Module 1");
    public final Cls_743 id_4205 = new Cls_743(this.id_10637, "Module 2");
    public final Cls_743 id_10964 = new Cls_743(this.id_10637, "Module 3");
    public final Cls_743 id_10513 = new Cls_743(this.id_10637, "Module 4");
    public final Cls_743 id_1462 = new Cls_743(this.id_10637, "Module 5");
    public final Cls_743 id_4110 = new Cls_743(this.id_10637, "Module 6");
    public final Cls_743 id_9883 = new Cls_743(this.id_10637, "Module 7");
    public final Cls_743 id_10965 = new Cls_743(this.id_10637, "Module 8");
    public final Cls_743 id_10966 = new Cls_743(this.id_10637, "360");
    public final Cls_743 id_2233 = new Cls_743(this.id_10637, "Slant");
    public final Cls_743 id_6104 = new Cls_743(this.id_10637, "Triangle");
    public final Cls_743 id_10967 = new Cls_743(this.id_10637, "Shift");
    public final Cls_743 id_10968 = new Cls_743(this.id_10637, "Break");
    public final Cls_743 id_7395 = new Cls_743(this.id_10637, "Lunge");
    public final Cls_743 id_10969 = new Cls_743(this.id_10637, "Spear");
    public final Cls_743 id_10970 = new Cls_743(this.id_10637, "Down");
    public final Cls_743 id_1132 = new Cls_743(this.id_10637, "Jelly");
    public final Cls_743 Cls_698 = new Cls_743(this.id_10637, "Shake");
    public final Cls_214 id_3948 = new Cls_214(this, "Only with aura").id_0305(false);
    public final Cls_366 id_10971 = new Cls_366(this, "Legacy Strength", this::id_10972)
        .id_0154(20.0F)
        .id_0155(75.0F)
        .id_0156(0.1F)
        .id_0157(20.0F);
    private final Cls_366 id_10973 = new Cls_366(this, "Swing Strength")
        .id_0154(1.0F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(8.0F);
    private final Cls_366 id_10974 = new Cls_366(this, "Angle", this::id_10975)
        .id_0154(0.0F)
        .id_0155(360.0F)
        .id_0156(1.0F)
        .id_0157(100.0F);
    private final Cls_366 id_6153 = new Cls_366(this, "Turn", this::id_10976)
        .id_0154(-90.0F)
        .id_0155(90.0F)
        .id_0156(0.5F)
        .id_0157(0.0F);
    private final Cls_366 id_10977 = new Cls_366(this, "Down Strength")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.0F);
    private final Cls_366 id_10978 = new Cls_366(this, "Distance")
        .id_0154(0.0F)
        .id_0155(0.8F)
        .id_0156(0.01F)
        .id_0157(0.25F);
    private final Cls_214 id_5647 = new Cls_214(this, "Smooth Motion").id_0305(true);
    private final Cls_366 id_7705 = new Cls_366(this, "Smooth Amount", this::id_10979)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.65F);
    private final Cls_366 id_4804 = new Cls_366(this, "Motion Curve")
        .id_0154(0.45F)
        .id_0155(2.5F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_214 id_10980 = new Cls_214(this, "Custom Position").id_0305(false);
    private final Cls_214 id_10786 = new Cls_214(this, "Offsets only with aura", this::id_10981).id_0305(false);
    private final Cls_366 id_7788 = new Cls_366(this, "Right X", this::id_9499)
        .id_0154(-2.5F)
        .id_0155(2.5F)
        .id_0156(0.05F)
        .id_0157(0.0F);
    private final Cls_366 id_10409 = new Cls_366(this, "Right Y", this::id_10982)
        .id_0154(-2.0F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.0F);
    private final Cls_366 id_9727 = new Cls_366(this, "Right Z", this::id_10983)
        .id_0154(-2.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.0F);
    private final Cls_366 id_8979 = new Cls_366(this, "Left X", this::id_10984)
        .id_0154(-2.5F)
        .id_0155(2.5F)
        .id_0156(0.05F)
        .id_0157(0.0F);
    private final Cls_366 id_10985 = new Cls_366(this, "Left Y", this::id_4294)
        .id_0154(-2.0F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.0F);
    private final Cls_366 id_9447 = new Cls_366(this, "Left Z", this::id_8799)
        .id_0154(-2.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.0F);
    private final Cls_214 id_0647 = new Cls_214(this, "Item 360").id_0305(false);
    private final Cls_575 id_1000 = new Cls_575(this, "Spin Axis", this::id_10986);
    private final Cls_743 id_3080 = new Cls_743(this.id_1000, "X");
    private final Cls_743 id_10987 = new Cls_743(this.id_1000, "Y");
    private final Cls_743 id_0082 = new Cls_743(this.id_1000, "Z");
    private final Cls_366 id_10414 = new Cls_366(this, "Spin Speed", this::id_7092)
        .id_0154(0.2F)
        .id_0155(12.0F)
        .id_0156(0.1F)
        .id_0157(3.6F);
    public final Cls_214 id_1289 = new Cls_214(this, "Slow").id_0305(false);
    public final Cls_366 id_10988 = new Cls_366(this, "Speed", this::id_9750)
        .id_0154(1.0F)
        .id_0155(50.0F)
        .id_0156(1.0F)
        .id_0157(12.0F);
    private boolean id_8598 = true;
    private int id_0465 = 0;
    private int id_10989 = 0;
    private static final int id_9377 = 789934498;
    private static final int Cls_175 = 2095122996;

    public SwingAnimationModule() {
        id_2008 = this;
    }

    private float id_6949(float var1) {
        return var1 < 0.5F
            ? 4.0F * var1 * var1 * var1
            : 1.0F
                - (float)Math.pow(
                        -2.0F * var1 + 2.0F, 3.0
                    )
                    / 2.0F;
    }

    private void id_2773(class_4587 var1, class_1306 var2, float var3) {
        int var4 = var2 == class_1306.field_6183 ? 1 : -1;
        var1.method_46416(var4 * 0.56F, -0.52F + var3 * -0.6F, -0.72F);
    }

    private static class_1309 Cls_806() {
        return Cls_052.id_1118();
    }

    private void id_10991(class_4587 var1, float var2, class_1306 var3, class_1799 var4) {
        float var5 = mc.field_1724.method_6014() - var2 + 1.0F;
        float var6 = var5 / var4.method_7935(mc.field_1724);
        if (var6 < 0.8F) {
            float var7 = class_3532.method_15379(class_3532.method_15362(var5 / 4.0F * 3.1415927F) * 0.1F);
            var1.method_46416(0.0F, var7, 0.0F);
        }

        float var9 = 1.0F - (float)Math.pow(var6, 27.0);
        int var8 = var3 == class_1306.field_6183 ? 1 : -1;
        var1.method_46416(var9 * 0.6F * var8, var9 * -0.5F, var9 * 0.0F);
        var1.method_22907(class_7833.field_40716.rotationDegrees(var8 * var9 * 90.0F));
        var1.method_22907(class_7833.field_40714.rotationDegrees(var9 * 10.0F));
        var1.method_22907(class_7833.field_40718.rotationDegrees(var8 * var9 * 30.0F));
    }

    private static boolean id_7404(Cls_214 var0) {
        return var0.id_0179();
    }

    private static Cls_743 id_1553(Cls_575 var0) {
        return var0.id_0343();
    }

    private boolean id_4725() {
        return id_1553(this.id_10637) == this.id_4205 || this.id_10637.id_0343() == this.id_10513;
    }

    private boolean id_8799() {
        return !this.id_10980.id_0179();
    }

    public static SwingAnimationModule id_10992() {
        return id_2008;
    }

    private static Cls_743 id_7891(Cls_575 var0) {
        return var0.id_0343();
    }

    private static float id_1422(float var0) {
        return Math.abs(var0);
    }

    public void id_3895(class_1309 var1, class_1799 var2, class_811 var3, boolean var4, class_4587 var5, class_4597 var6, int var7) {
        if (!var2.method_7960()) {
            mc.method_1480()
                .method_23177(var1, var2, var3, var4, var5, var6, var1.method_37908(), var7, class_4608.field_21444, var1.method_5628() + var3.ordinal());
        }
    }

    private boolean id_9499() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_10980.id_0179();
        }
    }

    private boolean id_4294() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_10980.id_0179();
        }
    }

    private boolean id_7092() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0647.id_0179();
        }
    }

    private boolean id_10984() {
        return !this.id_10980.id_0179();
    }

    private boolean id_10986() {
        return !this.id_0647.id_0179();
    }

    private boolean id_9750() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_1289.id_0179();
        }
    }

    private float id_10993(float var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        float var2 = id_2389(var1, 0.0F, 1.0F);
        float var3 = this.id_4804.id_0175();
        if (id_1422(var3 - 1.0F) > 0.001F) {
            var2 = (float)Math.pow(var2, var3);
        }

        if (!this.id_5647.id_0179()) {
            return var2;
        }

        float var4 = this.id_6949(var2);
        float var5 = class_3532.method_15363(this.id_7705.id_0175(), 0.0F, 1.0F);
        return var2 + (var4 - var2) * var5;
    }

    public void id_10994(
        class_742 var1, float var2, float var3, class_1268 var4, float var5, class_1799 var6, float var7, class_4587 var8, class_4597 var9, int var10
    ) {
        if (!var1.method_31550()) {
            boolean var11 = var4 == class_1268.field_5808;
            class_1306 var12 = var11 ? var1.method_6068() : var1.method_6068().method_5928();
            var8.method_22903();
            if (var6.method_31574(class_1802.field_8399)) {
                this.id_9605(var1, var2, var4, var5, var6, var7, var8, var9, var10, var12, var11);
            } else {
                this.id_10995(var1, var2, var4, var5, var6, var7, var8, var9, var10, var12);
            }

            var8.method_22909();
        }
    }

    private void id_10996(class_4587 var1, class_1306 var2, float var3) {
        int var4 = var2 == class_1306.field_6183 ? 1 : -1;
        float var5 = class_3532.method_15374(var3 * var3 * 3.1415927F);
        float var6 = class_3532.method_15374(class_3532.method_15355(var3) * 3.1415927F);
        var1.method_22907(class_7833.field_40716.rotationDegrees(var4 * (45.0F + var5 * -20.0F)));
        var1.method_22907(class_7833.field_40718.rotationDegrees(var4 * var6 * -20.0F));
        var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -80.0F));
        var1.method_22907(class_7833.field_40716.rotationDegrees(var4 * -45.0F));
    }

    private void id_10995(
        class_742 var1, float var2, class_1268 var3, float var4, class_1799 var5, float var6, class_4587 var7, class_4597 var8, int var9, class_1306 var10
    ) {
        boolean var11 = var10 == class_1306.field_6183;
        this.id_10997(var7, var11);
        this.id_10998(var7, var10);
        if (var1.method_6115() && var1.method_6014() > 0 && var1.method_6058() == var3) {
            this.id_10999(var1, var2, var10, var5, var6, var7);
        } else if (var1.method_6123()) {
            this.id_2773(var7, var10, var6);
            int var12 = var11 ? 1 : -1;
            var7.method_46416(var12 * -0.4F, 0.8F, 0.3F);
            var7.method_22907(class_7833.field_40716.rotationDegrees(var12 * 65.0F));
            var7.method_22907(class_7833.field_40718.rotationDegrees(var12 * -85.0F));
        } else if (var10 == mc.field_1690.method_42552().method_41753() && this.id_11000()) {
            this.id_11001(var7, var4, var10);
        } else {
            this.id_11002(var7, var10, var4);
            this.id_2773(var7, var10, var6);
            this.id_10996(var7, var10, var4);
        }

        this.id_11003(var7);
        this.id_3895(var1, var5, var11 ? class_811.field_4322 : class_811.field_4321, !var11, var7, var8, var9);
    }

    private void id_10998(class_4587 var1, class_1306 var2) {
        if (this.id_10980.id_0179() && this.id_11004()) {
            if (var2 == class_1306.field_6183) {
                var1.method_46416(this.id_7788.id_0175(), this.id_10409.id_0175(), this.id_9727.id_0175());
            } else {
                var1.method_46416(-this.id_8979.id_0175(), this.id_10985.id_0175(), this.id_9447.id_0175());
            }
        }
    }

    private void id_11003(class_4587 var1) {
        if (this.id_0647.id_0179()) {
            float var2 = (float)System.nanoTime() / 1.0E9F * this.id_10414.id_0175() * 90.0F;
            if (this.id_1000.id_0343() == this.id_10987) {
                var1.method_22907(class_7833.field_40716.rotationDegrees(var2));
            } else if (this.id_1000.id_0343() == this.id_0082) {
                var1.method_22907(class_7833.field_40718.rotationDegrees(var2));
            } else {
                var1.method_22907(class_7833.field_40714.rotationDegrees(var2));
            }
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void id_10999(class_742 var1, float var2, class_1306 var3, class_1799 var4, float var5, class_4587 var6) {
        int var7 = var3 == class_1306.field_6183 ? 1 : -1;
        switch (var4.method_7976().ordinal()) {
            case 1:
            case 2:
                this.id_2773(var6, var3, var5);
                break;
            case 3:
            case 4:
                this.id_10991(var6, var2, var3, var4);
                this.id_2773(var6, var3, var5);
                break;
            case 5:
                this.id_2773(var6, var3, var5);
                var6.method_46416(var7 * -0.2785682F, 0.18344387F, 0.15731531F);
                var6.method_22907(class_7833.field_40714.rotationDegrees(-13.935F));
                var6.method_22907(class_7833.field_40716.rotationDegrees(var7 * 35.3F));
                var6.method_22907(class_7833.field_40718.rotationDegrees(var7 * -9.785F));
                float var8 = var4.method_7935(mc.field_1724) - (mc.field_1724.method_6014() - var2 + 1.0F);
                float var9 = var8 / 20.0F;
                var9 = (var9 * var9 + var9 * 2.0F) / 3.0F;
                var9 = Math.min(var9, 1.0F);
                if (var9 > 0.1F) {
                    float var16 = class_3532.method_15374((var8 - 0.1F) * 1.3F);
                    float var17 = var9 - 0.1F;
                    var6.method_46416(0.0F, var16 * var17 * 0.004F, 0.0F);
                }

                var6.method_46416(0.0F, 0.0F, var9 * 0.04F);
                var6.method_22905(1.0F, 1.0F, 1.0F + var9 * 0.2F);
                var6.method_22907(class_7833.field_40715.rotationDegrees(var7 * 45.0F));
                break;
            case 6:
                this.id_2773(var6, var3, var5);
                var6.method_46416(var7 * -0.5F, 0.7F, 0.1F);
                var6.method_22907(class_7833.field_40714.rotationDegrees(-55.0F));
                var6.method_22907(class_7833.field_40716.rotationDegrees(var7 * 35.3F));
                var6.method_22907(class_7833.field_40718.rotationDegrees(var7 * -9.785F));
                float var10 = var4.method_7935(mc.field_1724) - (mc.field_1724.method_6014() - var2 + 1.0F);
                float var11 = Math.min(var10 / 10.0F, 1.0F);
                if (var11 > 0.1F) {
                    float var12 = class_3532.method_15374((var10 - 0.1F) * 1.3F);
                    float var13 = var11 - 0.1F;
                    var6.method_46416(0.0F, var12 * var13 * 0.004F, 0.0F);
                }

                var6.method_46416(0.0F, 0.0F, var11 * 0.2F);
                var6.method_22905(1.0F, 1.0F, 1.0F + var11 * 0.2F);
                var6.method_22907(class_7833.field_40715.rotationDegrees(var7 * 45.0F));
                break;
            case 7:
                this.id_11006(var6, var2, var3, var4, var5);
                break;
            default:
                this.id_2773(var6, var3, var5);
        }
    }

    public boolean id_11000() {
        if (id_7491()) {
            throw null;
        } else {
            return !id_7404(this.id_3948) || Cls_806() != null;
        }
    }

    private float id_11007(float var1, float var2) {
        float var3 = 0.0F;

        if (!(var1 < 0.03F)) {
            if (this.id_8598) {
                if (var1 > 0.08F) {
                    this.id_10989 = this.id_0465;
                    this.id_0465 = (this.id_0465 + 1) % 3;
                    this.id_8598 = false;
                }
            }

            var3 = this.id_10989 * 120.0F
                + var2 * 120.0F;
        } else {
            this.id_8598 = true;
            var3 = this.id_0465 * 120.0F;
        }

        return var3;
    }

    private void id_11001(class_4587 var1, float var2, class_1306 var3) {
        float var4 = this.id_10993(var2);
        float var5 = class_3532.method_15374(class_3532.method_15355(var4) * 3.1415927F);
        float var6 = (float)Math.sin(var4 * 3.141592653589793);
        float var7 = var3 == class_1306.field_6182 ? -1.0F : 1.0F;
        float var8 = this.id_10973.id_0175() * 10.0F;
        if (this.id_10637.id_0343() == this.id_10962) {
            this.id_2773(var1, var3, 0.0F);
            this.id_10996(var1, var3, var4);
        } else if (this.id_10637.id_0343() == this.id_8514) {
            this.id_2773(var1, var3, 0.0F);
            var1.method_22907(class_7833.field_40714.rotationDegrees(50.0F));
            var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * -60.0F));
            var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * (110.0F + this.id_10971.id_0175() * var5)));
        } else if (this.id_10637.id_0343() == this.id_0305) {
            this.id_2773(var1, var3, 0.0F);
            var1.method_22907(class_7833.field_40714.rotationDegrees(50.0F));
            var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (-30.0F * (1.0F - var5) - 30.0F + (this.id_10971.id_0175() - 20.0F) * var5)));
            var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * 110.0F));
        } else if (this.id_10637.id_0343() == this.id_4458) {
            this.id_2773(var1, var3, 0.0F);
            var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 90.0F));
            var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -30.0F));
            var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F - this.id_10971.id_0175() * var6 + 10.0F));
        } else if (this.id_10637.id_0343() == this.id_10963) {
            this.id_2773(var1, var3, 0.0F);
            var1.method_22907(class_7833.field_40714.rotationDegrees(var4 * -360.0F));
        } else if (this.id_10637.id_0343() == this.id_10965) {
            this.id_11002(var1, var3, var4);
            this.id_2773(var1, var3, 0.0F);
            this.id_10996(var1, var3, var4);
        } else {
            this.id_2773(var1, var3, 0.0F);
            if (this.id_10977.id_0175() > 0.0F) {
                var1.method_46416(0.0F, -this.id_10977.id_0175() * 0.18F * var6, 0.0F);
            }

            if (this.id_10637.id_0343() == this.id_2082) {
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (-45.0F + var5 * -20.0F)));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * var5 * -20.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var5 * -80.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 45.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_4205) {
                var1.method_46416(0.0F, 0.15F, -0.3F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 90.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -60.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-this.id_10974.id_0175() - var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_10964) {
                var1.method_22907(class_7833.field_40714.rotationDegrees(var4 * 3.1415927F - var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_10513) {
                var1.method_46416(0.0F, 0.15F, -0.3F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 70.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -30.0F));
                var1.method_22905(0.9F, 0.9F, 0.9F);
                var1.method_22907(class_7833.field_40714.rotationDegrees(-this.id_10974.id_0175() - var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_1462) {
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 45.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -20.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * var6 * -20.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -80.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * -45.0F));
            } else if (this.id_10637.id_0343() == this.id_4110) {
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (45.0F + var6 * -20.0F)));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * var6 * -20.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -80.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * -45.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_9883) {
                var1.method_46416(0.0F, 0.0F, this.id_10973.id_0175() * -0.1F * var6);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 75.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * (-37.5F * var6 - 60.0F)));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-75.0F));
            } else if (this.id_10637.id_0343() == this.id_10966) {
                var1.method_22907(class_7833.field_40714.rotationDegrees(-360.0F * var4));
            } else if (this.id_10637.id_0343() == this.id_2233) {
                var1.method_46416(0.0F, 0.0F, -0.3F * var6 - this.id_10978.id_0175() * var6);
                var1.method_22907(class_7833.field_40714.rotationDegrees(-35.0F * var6));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * 35.0F * var6));
            } else if (this.id_10637.id_0343() == this.id_6104) {
                float var9 = this.id_11007(var2, var4);
                var1.method_46416(0.0F, 0.02F * var6, -this.id_10978.id_0175() * 0.35F * var6);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 45.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-var9));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * 10.0F * var6));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * -45.0F));
            } else if (this.id_10637.id_0343() == this.id_10967) {
                var1.method_46416(var7 * 0.18F, 0.17F, -0.35F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 90.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -60.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F - var8 * var6 + this.id_6153.id_0175()));
            } else if (this.id_10637.id_0343() == this.id_10968) {
                var1.method_46416(var7 * 0.18F, 0.17F, -0.35F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 90.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -30.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F - var8 * var6 + this.id_6153.id_0175()));
            } else if (this.id_10637.id_0343() == this.id_7395) {
                float var10 = this.id_10973.id_0175() * 10.0F;
                var1.method_46416(var7 * (0.22F + 0.2F * var6), -0.04F + 0.1F * var6, -0.35F - this.id_10978.id_0175() - 0.28F * var6);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (45.0F - var6 * var10 * 0.35F)));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * var6 * -var10 * 0.3F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -var10));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 30.0F));
            } else if (this.id_10637.id_0343() == this.id_10969) {
                var1.method_46416(0.0F, 0.07F, -0.18F - this.id_10978.id_0175() - var6 * 0.22F);
                var1.method_22905(1.0F, 1.0F, 1.0F + var6 * this.id_10973.id_0175() * 0.03F);
                var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 20.0F));
            } else if (this.id_10637.id_0343() == this.id_10970) {
                var1.method_46416(var7 * (-0.18F * var6), 0.05F + var6 * 0.18F, -0.22F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 65.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * 5.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-110.0F - 80.0F * var6));
            } else if (this.id_10637.id_0343() == this.id_1132) {
                var1.method_46416(0.0F, 0.04F, -0.2F - this.id_10978.id_0175() - var6 * 0.2F);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 35.0F));
                var1.method_22905(1.0F, 1.0F, 1.0F + var6 * var4 * this.id_10973.id_0175() * 0.06F);
                var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F));
            } else if (this.id_10637.id_0343() == this.Cls_698) {
                float var11 = (float)Math.sin(var4 * 3.141592653589793 * 8.0) * this.id_10973.id_0175();
                var1.method_46416(0.0F, 0.04F * var6, -0.2F - this.id_10978.id_0175() * 0.5F);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (110.0F + var11)));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-110.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 75.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(35.0F + var11));
            }
        }
    }

    private void id_10997(class_4587 var1, boolean var2) {
        ViewModelModule var3 = ViewModelModule.id_3174();
        if (var3 != null) {
            var3.id_10901(var1, var2 ? class_1306.field_6183 : class_1306.field_6182);
        }
    }

    private void id_11002(class_4587 var1, class_1306 var2, float var3) {
        int var4 = var2 == class_1306.field_6183 ? 1 : -1;
        float var5 = -0.4F * class_3532.method_15374(class_3532.method_15355(var3) * 3.1415927F);
        float var6 = 0.2F * class_3532.method_15374(class_3532.method_15355(var3) * 6.2831855F);
        float var7 = -0.2F * class_3532.method_15374(var3 * 3.1415927F);
        var1.method_46416(var4 * var5, var6, var7);
    }

    private void id_9605(
        class_742 var1,
        float var2,
        class_1268 var3,
        float var4,
        class_1799 var5,
        float var6,
        class_4587 var7,
        class_4597 var8,
        int var9,
        class_1306 var10,
        boolean var11
    ) {
        boolean var12 = class_1764.method_7781(var5);
        boolean var13 = var10 == class_1306.field_6183;
        int var14 = var13 ? 1 : -1;
        this.id_10998(var7, var10);
        if (var1.method_6115() && var1.method_6014() > 0 && var1.method_6058() == var3) {
            this.id_2773(var7, var10, var6);
            var7.method_46416(var14 * -0.4785682F, -0.094387F, 0.05731531F);
            var7.method_22907(class_7833.field_40714.rotationDegrees(-11.935F));
            var7.method_22907(class_7833.field_40716.rotationDegrees(var14 * 65.3F));
            var7.method_22907(class_7833.field_40718.rotationDegrees(var14 * -9.785F));
            float var15 = var5.method_7935(mc.field_1724) - (mc.field_1724.method_6014() - var2 + 1.0F);
            float var16 = var15 / class_1764.method_7775(var5, mc.field_1724);
            var16 = class_3532.method_15363(var16, 0.0F, 1.0F);
            if (var16 > 0.1F) {
                float var17 = class_3532.method_15374((var15 - 0.1F) * 1.3F);
                float var18 = var16 - 0.1F;
                var7.method_46416(0.0F, var17 * var18 * 0.004F, 0.0F);
            }

            var7.method_46416(0.0F, 0.0F, var16 * 0.04F);
            var7.method_22905(1.0F, 1.0F, 1.0F + var16 * 0.2F);
            var7.method_22907(class_7833.field_40715.rotationDegrees(var14 * 45.0F));
        } else {
            this.id_11002(var7, var10, var4);
            this.id_2773(var7, var10, var6);
            this.id_10996(var7, var10, var4);
            if (var12 && var4 < 0.001F && var11) {
                var7.method_46416(var14 * -0.641864F, 0.0F, 0.0F);
                var7.method_22907(class_7833.field_40716.rotationDegrees(var14 * 10.0F));
            }
        }

        this.id_11003(var7);
        this.id_3895(var1, var5, var13 ? class_811.field_4322 : class_811.field_4321, !var13, var7, var8, var9);
    }

    private void id_11006(class_4587 var1, float var2, class_1306 var3, class_1799 var4, float var5) {
        this.id_2773(var1, var3, var5);
        float var6 = mc.field_1724.method_6014() % 10;
        float var7 = var6 - var2 + 1.0F;
        float var8 = 1.0F - var7 / 10.0F;
        float var9 = -15.0F + 75.0F * class_3532.method_15362(var8 * 2.0F * 3.1415927F);
        if (var3 != class_1306.field_6183) {
            var1.method_22904(0.1, 0.83, 0.35);
            var1.method_22907(class_7833.field_40714.rotationDegrees(-80.0F));
            var1.method_22907(class_7833.field_40716.rotationDegrees(-90.0F));
            var1.method_22907(class_7833.field_40714.rotationDegrees(var9));
            var1.method_22904(-0.3, 0.22, 0.35);
        } else {
            var1.method_22904(-0.25, 0.22, 0.35);
            var1.method_22907(class_7833.field_40714.rotationDegrees(-80.0F));
            var1.method_22907(class_7833.field_40716.rotationDegrees(90.0F));
            var1.method_22907(class_7833.field_40714.rotationDegrees(var9));
        }
    }

    private static Cls_743 id_10565(Cls_575 var0) {
        return var0.id_0343();
    }

    private static String[] id_11008(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static String id_11009(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 343569926 ^ var2 ^ var5 * -1634554049 ^ id_9377, 7) ^ Cls_175);
        }

        return new String(var4);
    }

    private boolean id_11004() {
        return !this.id_10786.id_0179() || Cls_052.id_1118() != null;
    }

    private boolean id_11010() {
        return id_7891(this.id_10637) == this.id_10967 || id_10565(this.id_10637) == this.id_10968;
    }

    private static float id_2389(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private boolean id_11011() {
        return this.id_10637.id_0343() == this.id_8514 || this.id_10637.id_0343() == this.id_0305 || this.id_10637.id_0343() == this.id_4458;
    }

    private static boolean id_7491() {
        return Cls_834.id_0025();
    }

    private boolean id_10972() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_11011();
        }
    }

    private boolean id_10976() {
        return !this.id_11010();
    }

    private boolean id_10975() {
        return !this.id_4725();
    }

    private boolean id_10979() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_5647.id_0179();
    }

    private boolean id_10982() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_10980.id_0179();
        }
    }

    private boolean id_10983() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_10980.id_0179();
        }
    }

    private boolean id_10981() {
        return !this.id_10980.id_0179();
    }
}
