package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class Cls_749 extends Cls_248 {
    private final Map<String, Float> id_2293 = new HashMap<>();
    private float id_5904 = -1.0F;
    private float id_4527 = -1.0F;
    private float id_10824 = 1.0F;
    private final Cls_619 id_10825 = new Cls_619("Emotka", List.of("Right", "Left"), "Right");
    private final Cls_619 id_10826 = new Cls_619("Sort By", List.of("Time", "Level", "Name"), "Time");
    private final Cls_454 id_5442 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Potions";
    }

    public Cls_749() {
        super(370.0F, 32.0F);
        this.id_5442.id_1769(varF -> this.id_8136((Float)varF));
        this.id_1771(this.id_10825);
        this.id_1771(this.id_10826);
        this.id_1771(this.id_5442);
    }

    private void id_4793(MatrixStack var1, Identifier var2, float var3, float var4, float var5, float var6, Color var7) {
        if (var2 != null) {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, var2);
            Matrix4f var8 = var1.peek().getPositionMatrix();
            BufferBuilder var9 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            int var10 = var7.getRGB();
            var9.vertex(var8, var3, var4, 0.0F).texture(0.0F, 0.0F).color(var10);
            var9.vertex(var8, var3, var4 + var6, 0.0F).texture(0.0F, 1.0F).color(var10);
            var9.vertex(var8, var3 + var5, var4 + var6, 0.0F).texture(1.0F, 1.0F).color(var10);
            var9.vertex(var8, var3 + var5, var4, 0.0F).texture(1.0F, 0.0F).color(var10);
            BufferRenderer.drawWithGlobalProgram(var9.end());
            RenderSystem.disableBlend();
        }
    }

    private boolean id_1423(List<StatusEffectInstance> var1, float var2, Entry<String, Float> var3) {
        return var1.stream().noneMatch(varE -> id_10827(var3, varE)) && this.id_1776(var3.getValue(), 0.0F, var2, 10.0F) < 0.02F;
    }

    @Override
    public void id_1772(MatrixStack var1) {
        if (mc.player != null) {
            float var2 = this.id_1773();
            List<StatusEffectInstance> var3 = this.id_2588(var2);
            boolean var4 = var3.isEmpty() && !this.Cls_412();
            float var5 = this.id_1775(!var4, var2);
            if (!var4 || this.id_0232()) {
                if (this.id_5904 < 0.0F) {
                    this.id_5904 = 84.0F;
                }

                this.id_5904 = this.id_1776(this.id_5904, this.id_9861(var3), var2, 12.0F);
                float var6 = this.id_1778(this.id_5904);
                float var7 = this.id_1778(this.id_1768().getX());
                float var8 = this.id_1778(this.id_1768().getY());
                float var9 = 0.0F;

                for (StatusEffectInstance var11 : var3) {
                    var9 += 11.5F * this.id_2293.getOrDefault(var11.getTranslationKey(), 0.0F);
                }

                float var27 = 17.0F + var9 + 10.0F - 3.0F;
                if (this.id_4527 < 0.0F) {
                    this.id_4527 = var27;
                }

                this.id_4527 = this.id_1776(this.id_4527, var27, var2, 24.0F);
                var1.push();
                float var28 = var5;
                var1.translate(var7 + var6 / 2.0F, var8 + this.id_4527 / 2.0F, 0.0F);
                var1.scale(var28, var28, 1.0F);
                var1.translate(-(var7 + var6 / 2.0F), -(var8 + this.id_4527 / 2.0F), 0.0F);
                Cls_373.id_1779(var1, var7, var8, var6, this.id_4527, var5);
                Cls_373.id_0044(var1, var7, var8, var6, 16.0F, Cls_373.id_1780, 0.35F, var5);
                Cls_373.id_1781(var1, var7 + 1.0F, var8 + 16.0F, var6 - 2.0F, var5);
                this.id_10824 = this.id_1776(this.id_10824, this.id_10825.id_1782("Right") ? 1.0F : 0.0F, var2, 12.0F);
                Cls_373.id_1783(var1, var7, var8, var6, "PotionsList", "P", Cls_121.Cls_517, var5, this.id_10824);
                float var12 = 0.0F;

                for (StatusEffectInstance var14 : var3) {
                    float var15 = this.id_2293.getOrDefault(var14.getTranslationKey(), 0.0F) * var5;
                    if (!(var15 < 0.05F)) {
                        float var16 = var8 + 19.6F + var12;
                        float var17 = 8.0F;
                        float var18 = var7 + 6.0F;
                        float var19 = var16 + (11.5F - var17) / 2.0F - 0.5F;
                        String var20 = var14.getEffectType().getKey().map(Cls_749::id_5474).orElse("");
                        if (!var20.isEmpty()) {
                            Identifier var21 = Identifier.of("minecraft", "textures/mob_effect/" + var20 + ".png");
                            this.id_4793(var1, var21, var18, var19, var17, var17, new Color(255, 255, 255, Math.round(255.0F * var15)));
                        }

                        float var29 = var18 + var17 + 3.5F;
                        String var22 = var14.isInfinite() ? "**:**" : this.id_4987(var14.getDuration());
                        float var23 = this.id_1786().id_1795(var22, 6.4F);
                        float var24 = var7 + var6 - 6.0F - var23;
                        float var25 = var24 - var29 - 4.0F;
                        String var26 = this.id_1785(this.id_1786(), this.id_10828(var14), 6.4F, var25);
                        this.id_1786().id_1789(var1, var26, var29, var16 + 5.75F - 3.8400002F, 6.4F, Cls_373.id_1788(var15), 0.0F);
                        this.id_1786().id_1789(var1, var22, var24, var16 + 5.75F - 3.8400002F, 6.4F, Cls_373.id_1793(var15), 0.0F);
                        var12 += 11.5F * this.id_2293.getOrDefault(var14.getTranslationKey(), 0.0F);
                    }
                }

                var1.pop();
                this.id_1768().setWidth(var6);
                this.id_1768().setHeight(this.id_4527);
            }
        }
    }

    private void id_8136(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private static boolean id_10431(Entry var0, StatusEffectInstance var1) {
        return var1.getTranslationKey().equals(var0.getKey());
    }

    private float id_9861(List<StatusEffectInstance> var1) {
        float var2 = Math.max(84.0F, Cls_373.id_1794("PotionsList", "P"));

        for (StatusEffectInstance var4 : var1) {
            String var5 = var4.isInfinite() ? "**:**" : this.id_4987(var4.getDuration());
            float var6 = 17.5F + this.id_1786().id_1795(this.id_10828(var4), 6.4F) + 7.0F + this.id_1786().id_1795(var5, 6.4F) + 6.0F;
            var2 = Math.max(var2, var6);
        }

        return Math.min(var2, this.id_10829());
    }

    private static String id_5474(RegistryKey var0) {
        return var0.getValue().getPath();
    }

    @Override
    protected String id_4987(int var1) {
        int var2 = var1 / 20;
        int var3 = var2 / 60;
        int var4 = var2 % 60;
        return String.format("%d:%02d", var3, var4);
    }

    private List<StatusEffectInstance> id_2588(float var1) {
        ArrayList<StatusEffectInstance> var2 = new ArrayList<>(mc.player.getActiveStatusEffects().values());

        for (StatusEffectInstance var4 : var2) {
            String var5 = var4.getTranslationKey();
            this.id_2293.put(var5, this.id_1776(this.id_2293.getOrDefault(var5, 0.0F), 1.0F, var1, 18.0F));
        }

        this.id_2293.entrySet().removeIf(varE -> this.id_1423(var2, var1, varE));

        for (Entry<String, Float> var7 : new ArrayList<>(this.id_2293.entrySet())) {
            boolean var8 = var2.stream().anyMatch(varE -> id_10431(var7, varE));
            if (!var8) {
                this.id_2293.put(var7.getKey(), this.id_1776(var7.getValue(), 0.0F, var1, 10.0F));
            }
        }

        if (this.id_10826.id_1782("Level")) {
            var2.sort(Cls_749::id_10830);
        } else if (this.id_10826.id_1782("Name")) {
            var2.sort(Comparator.comparing(this::id_10828, String.CASE_INSENSITIVE_ORDER));
        } else {
            var2.sort(Comparator.comparingInt(StatusEffectInstance::getDuration));
        }

        return var2;
    }

    private static int id_10830(StatusEffectInstance var0, StatusEffectInstance var1) {
        return Integer.compare(var1.getAmplifier(), var0.getAmplifier());
    }

    private String id_10828(StatusEffectInstance var1) {
        RegistryEntry var2 = var1.getEffectType();
        String var3 = Text.translatable(((StatusEffect)var2.value()).getTranslationKey()).getString();
        int var4 = var1.getAmplifier();
        return var4 <= 0 ? var3 : var3 + " " + (var4 + 1);
    }

    private static boolean id_10827(Entry var0, StatusEffectInstance var1) {
        return var1.getTranslationKey().equals(var0.getKey());
    }

    private float id_10829() {
        return mc.getWindow() == null ? 180.0F : Math.max(84.0F, mc.getWindow().getScaledWidth() - this.id_1768().getX() - 8.0F);
    }

    private static String[] e3jb7ta78muayi(String var0) {
        return var0.split("\b\u001f", -1);
    }
}
