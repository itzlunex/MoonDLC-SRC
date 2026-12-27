package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;

public class Cls_571 extends Cls_248 {
    private final List Cls_315 = new ArrayList();
    private final Cls_619 id_9183 = new Cls_619("Orientation", List.of("Horizontal", "Vertical"), "Horizontal");
    private final Cls_619 id_9184 = new Cls_619("Durability", List.of("Percent", "Bar", "None"), "Percent");
    private final Cls_619 id_9185 = new Cls_619("Show Offhand", List.of("Enabled", "Disabled"), "Disabled");
    private final Cls_454 id_9186 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Armor";
    }

    public Cls_571() {
        super(260.0F, 210.0F);
        this.id_9186.id_1769(v -> this.id_2858((Float)v));
        this.id_1771(this.id_9183);
        this.id_1771(this.id_9184);
        this.id_1771(this.id_9185);
        this.id_1771(this.id_9186);
    }

    private float id_9187(ItemStack var1) {
        if (!var1.isEmpty() && var1.isDamageable() && var1.getMaxDamage() > 0) {
            return Math.max(0.0F, Math.min(1.0F, (float)(var1.getMaxDamage() - var1.getDamage()) / var1.getMaxDamage()));
        } else {
            return var1.isEmpty() ? 0.0F : 1.0F;
        }
    }

    private void id_8450(Cls_822 var1) {
        if (mc.player != null) {
            float var2 = this.id_1773();
            boolean var3 = mc.currentScreen instanceof ChatScreen;
            List var4 = this.id_2028(var3);
            boolean var5 = !var4.isEmpty();
            float var6 = this.id_1775(var5, var2);
            if (var5) {
                this.id_1326(var4, this.Cls_315);
            } else if (!this.id_0232()) {
                this.Cls_315.clear();
                return;
            }

            List var7 = var5 ? var4 : this.Cls_315;
            int var8 = Math.max(1, var7.size());
            MatrixStack var9 = var1.matrixStack();
            DrawContext var10 = var1.context();
            float var11 = this.id_1778(this.id_1768().getX());
            float var12 = this.id_1778(this.id_1768().getY());
            boolean var13 = this.id_9183.id_1782("Vertical");
            float var14 = var13 ? 24.0F : 8.0F + var8 * 16.0F + (var8 - 1.0F) * 4.0F;
            float var15 = var13 ? 8.0F + var8 * 16.0F + (var8 - 1.0F) * 4.0F : 24.0F;
            var9.push();
            float var16 = 0.88F + 0.12F * var6;
            var9.translate(var11 + var14 / 2.0F, var12 + var15 / 2.0F, 0.0F);
            var9.scale(var16, var16, 1.0F);
            var9.translate(-(var11 + var14 / 2.0F), -(var12 + var15 / 2.0F), 0.0F);
            Cls_373.id_4282(var9, var11, var12, var14, var15, var6, 7.0F);
            Cls_373.Cls_550(var9, var11, var12, var14, var15, 7.0F, 0.3F, var6);

            for (int var17 = 0; var17 < var8; var17++) {
                ItemStack var18 = var17 < var7.size() ? (ItemStack)var7.get(var17) : ItemStack.EMPTY;
                float var19 = var13 ? var11 + 4.0F : var11 + 4.0F + var17 * 20.0F;
                float var20 = var13 ? var12 + 4.0F + var17 * 20.0F : var12 + 4.0F;
                float var21 = var19 + 8.0F;
                float var22 = var20 + 8.0F - 0.55F;
                this.id_9128(var9, var19, var20, var6);
                this.id_9188(var10, var18, var21 - 6.5F, var22 - 6.5F, 13.0F, var6);
                if (!var18.isEmpty() && var18.isDamageable() && var18.getMaxDamage() > 0) {
                    float var23 = this.id_9187(var18);
                    if (this.id_9184.id_1782("Percent")) {
                        int var24 = Math.round(var23 * 100.0F);
                        String var25 = var24 + "%";
                        float var26 = 5.0F;
                        float var27 = var22 - var26 / 2.0F;
                        Cls_121.Cls_028.id_2495(var9, var25, var21 + 0.5F, var27 + 0.5F, var26, new Color(0, 0, 0, Math.round(200.0F * var6)));
                        Cls_121.Cls_028.id_2495(var9, var25, var21, var27, var26, Cls_373.id_1788(var6));
                    } else if (this.id_9184.id_1782("Bar")) {
                        float var29 = 14.0F;
                        float var30 = 1.5F;
                        float var31 = var19 + 1.0F;
                        float var32 = var20 + 16.0F - 2.5F;
                        Cls_058.id_1192.id_1790(var9, var31, var32, var29, var30, 0.5F, new Color(15, 15, 15, Math.round(180.0F * var6)));
                        int var28 = MathHelper.hsvToRgb(var23 / 3.0F, 1.0F, 1.0F);
                        Cls_058.id_1192
                            .id_1790(
                                var9,
                                var31,
                                var32,
                                var29 * var23,
                                var30,
                                0.5F,
                                new Color(var28 >> 16 & 0xFF, var28 >> 8 & 0xFF, var28 & 0xFF, Math.round(255.0F * var6))
                            );
                    }
                }
            }

            var9.pop();
            this.id_1768().setWidth(var14);
            this.id_1768().setHeight(var15);
        }
    }

    private void id_9188(DrawContext var1, ItemStack var2, float var3, float var4, float var5, float var6) {
        if (!var2.isEmpty()) {
            MatrixStack var7 = var1.getMatrices();
            var7.push();
            var7.translate(var3, var4, 0.0F);
            var7.scale(var5 / 16.0F, var5 / 16.0F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var6);
            var1.drawItem(var2, 0, 0);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var7.pop();
        }
    }

    @Override
    public void id_1772(MatrixStack var1) {
    }

    @Override
    public void id_1772(Cls_822 var1) {
        this.id_5473(var1.matrixStack(), () -> this.id_5474(var1));
    }

    private void id_2858(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private List id_2028(boolean var1) {
        ArrayList var2 = new ArrayList();
        DefaultedList var3 = mc.player.getInventory().armor;
        boolean var4 = false;

        for (int var5 = var3.size() - 1; var5 >= 0; var5--) {
            ItemStack var6 = (ItemStack)var3.get(var5);
            var2.add(var6);
            if (!var6.isEmpty()) {
                var4 = true;
            }
        }

        if (this.id_9185.id_1782("Enabled")) {
            ItemStack var7 = mc.player.getOffHandStack();
            var2.add(var7);
            if (!var7.isEmpty()) {
                var4 = true;
            }
        }

        int var8 = this.id_9185.id_1782("Enabled") ? 5 : 4;

        while (var1 && var2.size() < var8) {
            var2.add(ItemStack.EMPTY);
        }

        return !var4 && !var1 ? List.of() : var2;
    }

    private void id_5474(Cls_822 var1) {
        this.id_8450(var1);
    }

    private void id_9128(MatrixStack var1, float var2, float var3, float var4) {
        Color var5 = Cls_217.id_1905();
        Cls_058.id_1192.id_1790(var1, var2, var3, 16.0F, 16.0F, 5.0F, new Color(var5.getRed(), var5.getGreen(), var5.getBlue(), Math.round(34.0F * var4)));
        Cls_058.id_1192.id_1790(var1, var2, var3, 16.0F, 16.0F, 4.5F, new Color(0, 0, 0, Math.round(32.0F * var4)));
    }

    private void id_1326(List<ItemStack> var1, List<ItemStack> var2) {
        var2.clear();

        for (ItemStack var4 : var1) {
            var2.add(var4.copy());
        }
    }
}
