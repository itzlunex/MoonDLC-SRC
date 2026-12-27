package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class Cls_390 extends Cls_248 {
    private final List id_6738 = new ArrayList();
    private final List id_6739 = new ArrayList();
    private float id_0499 = 1.0F;
    private float Cls_033 = 1.0F;
    private boolean id_6740 = false;
    private int Cls_836 = -1;
    private ItemStack id_1638 = ItemStack.EMPTY;
    private final Cls_619 id_6741 = new Cls_619("Show Header", List.of("Enabled", "Disabled"), "Enabled");
    private final Cls_619 id_4690 = new Cls_619("Emotka", List.of("Right", "Left"), "Right");
    private final Cls_619 id_6742 = new Cls_619("Interactive", List.of("Enabled", "Disabled"), "Enabled");
    private final Cls_454 id_1312 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Inventory";
    }

    public Cls_390() {
        super(35.0F, 175.0F);
        this.id_1312.id_1769(v -> this.id_6743((Float)v));
        this.id_1771(this.id_6741);
        this.id_1771(this.id_4690);
        this.id_1771(this.id_6742);
        this.id_1771(this.id_1312);
        Cls_092.id_1921().id_2266(new Cls_775(v -> this.id_6744((Cls_190)v)));
    }

    private void id_3448(int var1) {
        if (this.id_6742.id_1782("Enabled") && this.Cls_412() && mc.player != null && mc.interactionManager != null) {
            double var2 = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
            double var4 = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
            float var6 = this.id_1768().getScale();
            double var7 = var2;
            double var9 = var4;
            if (var6 != 0.0F) {
                var7 = this.id_1768().getX() + (var2 - this.id_1768().getX()) / var6;
                var9 = this.id_1768().getY() + (var4 - this.id_1768().getY()) / var6;
            }

            float var11 = this.id_1778(this.id_1768().getX());
            float var12 = this.id_1778(this.id_1768().getY());
            float var13 = (var12 + 4.0F) * (1.0F - this.id_0499) + (var12 + 18.5F) * this.id_0499;

            for (int var14 = 0; var14 < 27; var14++) {
                int var15 = var14 % 9;
                int var16 = var14 / 9;
                float var17 = var11 + 4.0F + var15 * 13.0F;
                float var18 = var13 + var16 * 13.0F;
                if (Cls_009.id_0290((float)var7, (float)var9, var17, var18, 13.0F, 13.0F)) {
                    ItemStack var19 = mc.player.getInventory().getStack(9 + var14);
                    if (var1 == 0 && !var19.isEmpty()) {
                        this.id_6740 = true;
                        this.Cls_836 = var14;
                        this.id_1638 = var19.copy();
                    } else if (var1 == 1) {
                        int var20 = 9 + var14;
                        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, var20, 1, SlotActionType.PICKUP, mc.player);
                    }

                    return;
                }
            }
        }
    }

    private void id_6744(Cls_190 var1) {
        if (var1.mouse() && (var1.key() == 0 || var1.key() == 1)) {
            if (var1.action() == 1) {
                this.id_3448(var1.key());
            } else if (var1.action() == 0) {
                this.id_6745(var1.key());
            }
        }
    }

    private void id_2013() {
        this.id_6738.clear();
        if (mc.player != null) {
            for (int var1 = 9; var1 < 36; var1++) {
                this.id_6738.add(mc.player.getInventory().getStack(var1));
            }
        }
    }

    @Override
    public void id_1772(Cls_822 var1) {
        this.id_5473(var1.matrixStack(), () -> this.Cls_682(var1));
    }

    @Override
    public void id_1772(MatrixStack var1) {
    }

    private boolean id_2227(List<ItemStack> var1) {
        if (this.Cls_412()) {
            return true;
        }

        for (ItemStack var3 : var1) {
            if (!var3.isEmpty()) {
                return true;
            }
        }

        return false;
    }

    private void id_6746(Cls_822 var1) {
        this.id_2013();
        float var2 = this.id_1773();
        boolean var3 = this.id_2227(this.id_6738);
        float var4 = this.id_1775(var3, var2);
        if (var3) {
            this.id_6747(this.id_6738, this.id_6739);
        } else if (!this.id_0232()) {
            this.id_6739.clear();
            return;
        }

        List var5 = var3 ? this.id_6738 : this.id_6739;
        if (!var5.isEmpty() || this.Cls_412()) {
            this.id_0499 = this.id_1776(this.id_0499, this.id_6741.id_1782("Enabled") ? 1.0F : 0.0F, var2, 12.0F);
            this.Cls_033 = this.id_1776(this.Cls_033, this.id_4690.id_1782("Right") ? 1.0F : 0.0F, var2, 12.0F);
            MatrixStack var6 = var1.matrixStack();
            DrawContext var7 = var1.context();
            float var8 = this.id_1778(this.id_1768().getX());
            float var9 = this.id_1778(this.id_1768().getY());
            float var10 = 39.0F;
            float var11 = (4.0F + var10 + 4.0F) * (1.0F - this.id_0499) + 60.0F * this.id_0499;
            float var12 = (var9 + 4.0F) * (1.0F - this.id_0499) + (var9 + 18.5F) * this.id_0499;
            double var13 = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
            double var15 = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
            float var17 = this.id_1768().getScale();
            double var18 = var13;
            double var20 = var15;
            if (var17 != 0.0F) {
                var18 = this.id_1768().getX() + (var13 - this.id_1768().getX()) / var17;
                var20 = this.id_1768().getY() + (var15 - this.id_1768().getY()) / var17;
            }

            boolean var22 = this.id_6742.id_1782("Enabled") && this.Cls_412();
            boolean var23 = var22 && Cls_009.id_0290((float)var18, (float)var20, var8 + 4.0F, var12, 117.0F, var10);
            Cls_369.dragBlocked = var23 || this.id_6740;
            var6.push();
            float var24 = 0.92F + 0.08F * var4;
            var6.translate(var8 + 62.5F, var9 + var11 / 2.0F, 0.0F);
            var6.scale(var24, var24, 1.0F);
            var6.translate(-(var8 + 62.5F), -(var9 + var11 / 2.0F), 0.0F);
            Cls_373.id_4282(var6, var8, var9, 125.0F, var11, var4, 6.0F);
            if (this.id_0499 > 0.02F) {
                float var25 = var4 * this.id_0499;
                Cls_373.id_0044(var6, var8, var9, 125.0F, 16.0F, Cls_373.id_1780, 0.36F, var25);
                Cls_373.id_1781(var6, var8 + 1.0F, var9 + 16.0F, 123.0F, var25);
                Cls_373.id_1783(var6, var8, var9, 125.0F, "Inventory", "g", Cls_121.id_2593, var25, this.Cls_033);
            }

            float var34 = 117.0F;
            Cls_058.id_1192.id_1790(var6, var8 + 4.0F, var12, var34, var10, 2.5F, new Color(0, 0, 0, Math.round(75.0F * var4)));
            Color var26 = new Color(0, 0, 0, Math.round(45.0F * var4));

            for (int var27 = 1; var27 < 9; var27++) {
                float var28 = var8 + 4.0F + var27 * 13.0F;
                Cls_058.id_1192.id_1790(var6, var28, var12, 0.75F, var10, 0.0F, var26);
            }

            for (int var35 = 1; var35 < 3; var35++) {
                float var37 = var12 + var35 * 13.0F;
                Cls_058.id_1192.id_1790(var6, var8 + 4.0F, var37, var34, 0.75F, 0.0F, var26);
            }

            for (int var36 = 0; var36 < 27; var36++) {
                ItemStack var38 = var36 < var5.size() ? (ItemStack)var5.get(var36) : ItemStack.EMPTY;
                int var29 = var36 % 9;
                int var30 = var36 / 9;
                float var31 = var8 + 4.0F + var29 * 13.0F;
                float var32 = var12 + var30 * 13.0F;
                boolean var33 = var22 && Cls_009.id_0290((float)var18, (float)var20, var31, var32, 13.0F, 13.0F);
                if (var33) {
                    Cls_058.id_1192.id_1790(var6, var31, var32, 13.0F, 13.0F, 1.5F, Cls_217.id_1787(Math.round(55.0F * var4)));
                }

                if (this.id_6740 && this.Cls_836 == var36) {
                    Cls_058.id_1192.id_1790(var6, var31, var32, 13.0F, 13.0F, 1.5F, new Color(0, 0, 0, Math.round(110.0F * var4)));
                    this.id_6748(var7, var38, var31 + 2.5F, var32 + 2.5F, var4 * 0.35F);
                } else {
                    this.id_6748(var7, var38, var31 + 2.5F, var32 + 2.5F, var4);
                }
            }

            if (this.id_6740 && !this.id_1638.isEmpty()) {
                this.id_6749(var7, this.id_1638, (float)var18 - 4.0F, (float)var20 - 4.0F);
            }

            var6.pop();
            this.id_1768().setWidth(125.0F);
            this.id_1768().setHeight(var11);
        }
    }

    private void Cls_682(Cls_822 var1) {
        this.id_6746(var1);
    }

    private void id_6743(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private void id_6748(DrawContext var1, ItemStack var2, float var3, float var4, float var5) {
        if (!var2.isEmpty()) {
            MatrixStack var6 = var1.getMatrices();
            var6.push();
            var6.translate(var3, var4, 0.0F);
            var6.scale(0.5F, 0.5F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var5);
            var1.drawItem(var2, 0, 0);
            var1.drawStackOverlay(mc.textRenderer, var2, 0, 0);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var6.pop();
        }
    }

    private static String[] e1s5afufnx(String var0) {
        return var0.split("\b\u0015", -1);
    }

    private void id_6745(int var1) {
        if (var1 != 0 || !this.id_6740) {
            this.id_6740 = false;
            this.Cls_836 = -1;
            this.id_1638 = ItemStack.EMPTY;
        } else if (mc.player != null && mc.interactionManager != null) {
            double var2 = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
            double var4 = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
            float var6 = this.id_1768().getScale();
            double var7 = var2;
            double var9 = var4;
            if (var6 != 0.0F) {
                var7 = this.id_1768().getX() + (var2 - this.id_1768().getX()) / var6;
                var9 = this.id_1768().getY() + (var4 - this.id_1768().getY()) / var6;
            }

            float var11 = this.id_1778(this.id_1768().getX());
            float var12 = this.id_1778(this.id_1768().getY());
            float var13 = (var12 + 4.0F) * (1.0F - this.id_0499) + (var12 + 18.5F) * this.id_0499;
            int var14 = -1;

            for (int var15 = 0; var15 < 27; var15++) {
                int var16 = var15 % 9;
                int var17 = var15 / 9;
                float var18 = var11 + 4.0F + var16 * 13.0F;
                float var19 = var13 + var17 * 13.0F;
                if (Cls_009.id_0290((float)var7, (float)var9, var18, var19, 13.0F, 13.0F)) {
                    var14 = var15;
                    break;
                }
            }

            if (var14 != -1 && var14 != this.Cls_836) {
                int var20 = 9 + this.Cls_836;
                int var21 = 9 + var14;
                mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, var20, 0, SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, var21, 0, SlotActionType.PICKUP, mc.player);
                if (!mc.player.playerScreenHandler.getCursorStack().isEmpty()) {
                    mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, var20, 0, SlotActionType.PICKUP, mc.player);
                }
            }

            this.id_6740 = false;
            this.Cls_836 = -1;
            this.id_1638 = ItemStack.EMPTY;
        } else {
            this.id_6740 = false;
            this.Cls_836 = -1;
            this.id_1638 = ItemStack.EMPTY;
        }
    }

    private void id_6747(List<ItemStack> var1, List<ItemStack> var2) {
        var2.clear();

        for (ItemStack var4 : var1) {
            var2.add(var4.copy());
        }
    }

    private void id_6749(DrawContext var1, ItemStack var2, float var3, float var4) {
        if (!var2.isEmpty()) {
            MatrixStack var5 = var1.getMatrices();
            var5.push();
            var5.translate(var3, var4, 500.0F);
            var5.scale(0.575F, 0.575F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var1.drawItem(var2, 0, 0);
            var1.drawStackOverlay(mc.textRenderer, var2, 0, 0);
            var5.pop();
        }
    }
}
