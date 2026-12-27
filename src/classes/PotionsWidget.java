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

public class PotionsWidget extends AbstractWidget {
    private final Map<String, Float> map = new HashMap<>();
    private float current2 = -1.0F;
    private float current3 = -1.0F;
    private float current4 = 1.0F;
    private final ModeWidgetSetting emotka = new ModeWidgetSetting("Emotka", List.of("Right", "Left"), "Right");
    private final ModeWidgetSetting sortBy = new ModeWidgetSetting("Sort By", List.of("Time", "Level", "Name"), "Time");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Potions";
    }

    public PotionsWidget() {
        super(370.0F, 32.0F);
        this.widgetSize.onChange(varF -> this.id_8136((Float)varF));
        this.addSetting(this.emotka);
        this.addSetting(this.sortBy);
        this.addSetting(this.widgetSize);
    }

    private void addQuad(MatrixStack matrices, Identifier id, float x, float y, float var5, float var6, Color color) {
        if (id != null) {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, id);
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            int argb = color.getRGB();
            buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(argb);
            buffer.vertex(matrix, x, y + var6, 0.0F).texture(0.0F, 1.0F).color(argb);
            buffer.vertex(matrix, x + var5, y + var6, 0.0F).texture(1.0F, 1.0F).color(argb);
            buffer.vertex(matrix, x + var5, y, 0.0F).texture(1.0F, 0.0F).color(argb);
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.disableBlend();
        }
    }

    private boolean id_1423(List<StatusEffectInstance> statusEffectInstances, float deltaTime, Entry<String, Float> varE2) {
        return statusEffectInstances.stream().noneMatch(varE -> id_10827(varE2, varE)) && this.smoothTo(varE2.getValue(), 0.0F, deltaTime, 10.0F) < 0.02F;
    }

    @Override
    public void render(MatrixStack matrices) {
        if (mc.player != null) {
            float deltaTime = this.getDeltaTime();
            List<StatusEffectInstance> statusEffectInstances = this.findStatusEffectInstances(deltaTime);
            boolean var4 = statusEffectInstances.isEmpty() && !this.isChatOpen();
            float scale = this.computeCurrent(!var4, deltaTime);
            if (!var4 || this.isShown()) {
                if (this.current2 < 0.0F) {
                    this.current2 = 84.0F;
                }

                this.current2 = this.smoothTo(this.current2, this.id_9861(statusEffectInstances), deltaTime, 12.0F);
                float width2 = this.roundToHalf(this.current2);
                float x4 = this.roundToHalf(this.getDraggable().getX());
                float y = this.roundToHalf(this.getDraggable().getY());
                float var9 = 0.0F;

                for (StatusEffectInstance statusEffectInstance : statusEffectInstances) {
                    var9 += 11.5F * this.map.getOrDefault(statusEffectInstance.getTranslationKey(), 0.0F);
                }

                float target = 17.0F + var9 + 10.0F - 3.0F;
                if (this.current3 < 0.0F) {
                    this.current3 = target;
                }

                this.current3 = this.smoothTo(this.current3, target, deltaTime, 24.0F);
                matrices.push();
                float x = scale;
                matrices.translate(x4 + width2 / 2.0F, y + this.current3 / 2.0F, 0.0F);
                matrices.scale(x, x, 1.0F);
                matrices.translate(-(x4 + width2 / 2.0F), -(y + this.current3 / 2.0F), 0.0F);
                MaskStack.drawGlass(matrices, x4, y, width2, this.current3, scale);
                MaskStack.drawRoundedRect(matrices, x4, y, width2, 16.0F, MaskStack.vector4f, 0.35F, scale);
                MaskStack.drawRoundedRect(matrices, x4 + 1.0F, y + 16.0F, width2 - 2.0F, scale);
                this.current4 = this.smoothTo(this.current4, this.emotka.isSelected("Right") ? 1.0F : 0.0F, deltaTime, 12.0F);
                MaskStack.render(matrices, x4, y, width2, "PotionsList", "P", Fonts.ICOMOON, scale, this.current4);
                float var12 = 0.0F;

                for (StatusEffectInstance statusEffectInstance : statusEffectInstances) {
                    float alpha = this.map.getOrDefault(statusEffectInstance.getTranslationKey(), 0.0F) * scale;
                    if (!(alpha < 0.05F)) {
                        float var16 = y + 19.6F + var12;
                        float var17 = 8.0F;
                        float x5 = x4 + 6.0F;
                        float y2 = var16 + (11.5F - var17) / 2.0F - 0.5F;
                        String text3 = statusEffectInstance.getEffectType().getKey().map(PotionsWidget::getPath).orElse("");
                        if (!text3.isEmpty()) {
                            Identifier texturesMobEffectTexture = Identifier.of("minecraft", "textures/mob_effect/" + text3 + ".png");
                            this.addQuad(matrices, texturesMobEffectTexture, x5, y2, var17, var17, new Color(255, 255, 255, Math.round(255.0F * alpha)));
                        }

                        float x2 = x5 + var17 + 3.5F;
                        String text = statusEffectInstance.isInfinite() ? "**:**" : this.formatTicks(statusEffectInstance.getDuration());
                        float width = this.getSfSemiboldFont().getWidth(text, 6.4F);
                        float x3 = x4 + width2 - 6.0F - width;
                        float var25 = x3 - x2 - 4.0F;
                        String text2 = this.trimToWidth(this.getSfSemiboldFont(), this.getEffectName(statusEffectInstance), 6.4F, var25);
                        this.getSfSemiboldFont().draw(matrices, text2, x2, var16 + 5.75F - 3.8400002F, 6.4F, MaskStack.whiteWithAlpha(alpha), 0.0F);
                        this.getSfSemiboldFont().draw(matrices, text, x3, var16 + 5.75F - 3.8400002F, 6.4F, MaskStack.getThemeColor(alpha), 0.0F);
                        var12 += 11.5F * this.map.getOrDefault(statusEffectInstance.getTranslationKey(), 0.0F);
                    }
                }

                matrices.pop();
                this.getDraggable().setWidth(width2);
                this.getDraggable().setHeight(this.current3);
            }
        }
    }

    private void id_8136(Float varF) {
        this.getDraggable().setScale(varF);
        DraggableManager.getInstance().save();
    }

    private static boolean id_10431(Entry entry, StatusEffectInstance varE) {
        return varE.getTranslationKey().equals(entry.getKey());
    }

    private float id_9861(List<StatusEffectInstance> statusEffectInstances) {
        float labelWidth = Math.max(84.0F, MaskStack.getLabelWidth("PotionsList", "P"));

        for (StatusEffectInstance statusEffectInstance : statusEffectInstances) {
            String text = statusEffectInstance.isInfinite() ? "**:**" : this.formatTicks(statusEffectInstance.getDuration());
            float var6 = 17.5F + this.getSfSemiboldFont().getWidth(this.getEffectName(statusEffectInstance), 6.4F) + 7.0F + this.getSfSemiboldFont().getWidth(text, 6.4F) + 6.0F;
            labelWidth = Math.max(labelWidth, var6);
        }

        return Math.min(labelWidth, this.id_10829());
    }

    private static String getPath(RegistryKey registryKey) {
        return registryKey.getValue().getPath();
    }

    @Override
    protected String formatTicks(int duration) {
        int var2 = duration / 20;
        int var3 = var2 / 60;
        int var4 = var2 % 60;
        return String.format("%d:%02d", var3, var4);
    }

    private List<StatusEffectInstance> findStatusEffectInstances(float deltaTime) {
        ArrayList<StatusEffectInstance> statusEffectInstances = new ArrayList<>(mc.player.getActiveStatusEffects().values());

        for (StatusEffectInstance statusEffectInstance : statusEffectInstances) {
            String translationKey = statusEffectInstance.getTranslationKey();
            this.map.put(translationKey, this.smoothTo(this.map.getOrDefault(translationKey, 0.0F), 1.0F, deltaTime, 18.0F));
        }

        this.map.entrySet().removeIf(varE -> this.id_1423(statusEffectInstances, deltaTime, varE));

        for (Entry<String, Float> entry : new ArrayList<>(this.map.entrySet())) {
            boolean var8 = statusEffectInstances.stream().anyMatch(varE -> id_10431(entry, varE));
            if (!var8) {
                this.map.put(entry.getKey(), this.smoothTo(entry.getValue(), 0.0F, deltaTime, 10.0F));
            }
        }

        if (this.sortBy.isSelected("Level")) {
            statusEffectInstances.sort(PotionsWidget::id_10830);
        } else if (this.sortBy.isSelected("Name")) {
            statusEffectInstances.sort(Comparator.comparing(this::getEffectName, String.CASE_INSENSITIVE_ORDER));
        } else {
            statusEffectInstances.sort(Comparator.comparingInt(StatusEffectInstance::getDuration));
        }

        return statusEffectInstances;
    }

    private static int id_10830(StatusEffectInstance statusEffectInstance, StatusEffectInstance statusEffectInstance2) {
        return Integer.compare(statusEffectInstance2.getAmplifier(), statusEffectInstance.getAmplifier());
    }

    private String getEffectName(StatusEffectInstance statusEffectInstance) {
        RegistryEntry effectType = statusEffectInstance.getEffectType();
        String text = Text.translatable(((StatusEffect)effectType.value()).getTranslationKey()).getString();
        int amplifier = statusEffectInstance.getAmplifier();
        return amplifier <= 0 ? text : text + " " + (amplifier + 1);
    }

    private static boolean id_10827(Entry varE2, StatusEffectInstance varE) {
        return varE.getTranslationKey().equals(varE2.getKey());
    }

    private float id_10829() {
        return mc.getWindow() == null ? 180.0F : Math.max(84.0F, mc.getWindow().getScaledWidth() - this.getDraggable().getX() - 8.0F);
    }
}
