package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_3532;

@ModuleInfo(name = "Dash", category = ModuleCategory.id_2773, desc = "Charges a short timer dash while sneaking")
public final class DashModule extends ModuleBase {
    private static Cls_349 id_1378 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3408 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static volatile float id_3135;
    private int id_6760;
    private int id_6761;
    private int id_3308;
    private int id_0827;
    private int id_6762;
    private final Cls_255<Cls_024> id_6763 = this::id_6764;
    private final Cls_255<Cls_021> id_6765 = this::id_6766;

    @Override
    public void nt() {
        this.id_6767();
    }

    @Override
    public void nc() {
        this.id_6767();
    }

    private void id_6766(Cls_021 var1) {
        this.id_5331(var1);
    }

    private void id_6768() {
        this.id_6761 = this.id_6760;
        this.id_0827 = this.id_3308;
        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (mc.field_1724.method_5715()) {
                if (this.id_6760 == 0) {
                    this.id_6762 = 3;
                }

                if (this.id_6760 < 20) {
                    this.id_6760++;
                }
            } else if (this.id_6760 > 0) {
                if (this.id_6760 < 20) {
                    float var1 = 1.0F - this.id_6762 / 3.0F;
                    this.id_3308 = Math.max(1, Math.round(20.0F * var1));
                }

                this.id_6760 = 0;
            }

            boolean var2 = this.id_6762 > 0 && mc.field_1724.method_5715();
            if (this.id_6762 > 0) {
                this.id_6762--;
            }

            if (this.id_3308 > 0) {
                this.id_3308--;
            }

            id_3135 = var2 ? 0.22222222F : (this.id_3308 > 0 ? 4.5F : 1.0F);
        } else {
            this.id_6767();
        }
    }

    private static void id_0728() {
        Cls_834.id_0022();
    }

    private void id_5331(Cls_021 var1) {
        if (mc.field_1724 != null && !mc.field_1690.field_1842) {
            float var2 = class_3532.method_15363(var1.Cls_077(), 0.0F, 1.0F);
            float var3 = class_3532.method_48781(var2, this.id_6761, this.id_6760);
            float var4 = class_3532.method_48781(var2, this.id_0827, this.id_3308);
            if (!(var3 <= 0.001F) || !(var4 <= 0.001F)) {
                Cls_721 var5 = var1.id_0821();
                float var6 = 70.0F;
                float var7 = 10.0F;
                float var8 = (mc.method_22683().method_4486() - var6) * 0.5F;
                float var9 = mc.method_22683().method_4502() * 0.25F - var7 * 0.5F;
                float var10 = class_3532.method_15363(var3 / 20.0F, 0.0F, 1.0F);
                float var11 = class_3532.method_15363(var4 / 20.0F, 0.0F, 1.0F);
                var5.drawRect(var8, var9, var6 * var10, var7 * 0.5F, id_1378);
                var5.drawRect(var8, var9 + var7 * 0.5F, var6 * var11, var7 * 0.5F, id_1378);
                var5.drawRect(var8 - 1.0F, var9 - 1.0F, var6 + 2.0F, 1.0F, id_3408);
                var5.drawRect(var8 - 1.0F, var9 + var7, var6 + 2.0F, 1.0F, id_3408);
                var5.drawRect(var8 - 1.0F, var9, 1.0F, var7, id_3408);
                var5.drawRect(var8 + var6, var9, 1.0F, var7, id_3408);
                var5.drawRect(var8, var9 + var7 * 0.5F - 0.5F, var6, 1.0F, id_3408);
            }
        }
    }

    private static boolean id_6770() {
        return Cls_834.id_0021();
    }

    private void id_6767() {
        if (!id_6770()) {
            id_0728();
        }

        this.id_6760 = 0;
        this.id_6761 = 0;
        this.id_3308 = 0;
        this.id_0827 = 0;
        this.id_6762 = 0;
        id_3135 = 1.0F;
    }

    private void id_6764(Cls_024 var1) {
        this.id_6768();
    }

    private static String[] ow8y1ehn8kvp(String var0) {
        return var0.split("\u0005\u0015", -1);
    }

    public static float id_6771() {
        return id_3135;
    }
}
