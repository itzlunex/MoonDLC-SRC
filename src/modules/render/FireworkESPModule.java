package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gui.DrawContext;
import org.joml.Vector2f;

@ModuleInfo(name = "Firework ESP", category = ModuleCategory.RENDER, desc = "Shows indicators where fireworks were launched")
public class FireworkESPModule extends ModuleBase {
    private static FireworkESPModule instance;
    private final SliderSetting fadeTimeMs = new SliderSetting(this, "Fade Time (ms)")
        .min(500.0F)
        .max(5000.0F)
        .step(100.0F)
        .defaultValue(1400.0F);
    private final Map<Integer, FireworkEntry> fireworkEntryMap = new ConcurrentHashMap<>();
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int id_0007 = -560385190;
    private static final int id_5094 = -348033659;

    public FireworkESPModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        this.fireworkEntryMap.clear();
    }

    @Override
    public void onDisable() {
        this.fireworkEntryMap.clear();
    }

    private void drawItem(DrawContext context, ItemStack item, float x, float y, float x2, float var6) {
        context.getMatrices().push();
        context.getMatrices().translate(x, y, 0.0F);
        context.getMatrices().scale(x2, x2, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, Math.max(0.0F, Math.min(1.0F, var6)));

        try {
            context.drawItem(item, 0, 0);
        } catch (Exception exception) {
        }

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
        context.getMatrices().pop();
    }

    private int scaleToRange(float var1, int var2) {
        return Math.max(0, Math.min(var2, Math.round(var2 * var1)));
    }

    private void onRender3D(Render3DEvent event) {
        if (mc.player != null) {
            if (mc.world != null) {
                this.id_3871();
                return;
            }
        }
    }

    private void onRender2D(Render2DEvent event) {
        if (mc.player != null && mc.world != null) {
            this.drawFireworkEntry(event.getContext(), event.getTickDelta());
        }
    }

    private void drawFireworkEntry(DrawContext context, FireworkEntry fireworkEntry, float x3, float y3, float var5) {
        int var6 = this.scaleToRange(var5, 255);
        float width = Fonts.PRODUCT_SANS_BOLD.getWidth("Firework", 7.1F);
        float width2 = 19.3F + width;
        float x = x3 - width2 / 2.0F;
        float y = y3 - 12.0F - 6.0F;
        Color color = new Color(0, 0, 0, this.scaleToRange(var5, 100));
        Color color2 = this.computeColor(ThemeColorUtil.getSecondaryColor(), var6);
        RenderUtil.drawRoundedRect(context.getMatrices(), x, y, width2, 12.0F, BorderRadius.all(1.7F), ClientColor.fromArgb(color.getRGB()));
        float x2 = x + 4.0F;
        float y2 = y + 1.5999999F;
        this.drawItem(context, this.computeStack(fireworkEntry), x2, y2, 0.55F, var5);
        Fonts.PRODUCT_SANS_BOLD.draw(context.getMatrices(), "Firework", x2 + 8.8F + 2.5F, y + 2.1F, 7.1F, color2, 0.0F);
    }

    private static boolean id_5102(long now, long fadeTimeMs, Entry<Integer, FireworkEntry> entry) {
        return now - ((FireworkEntry)entry.getValue()).lastTime > fadeTimeMs;
    }

    private void drawFireworkEntry(DrawContext context, float tickDelta) {
        long now = System.currentTimeMillis();
        long fadeTimeMs = (long)this.fadeTimeMs.getCurrentValue();
        int var7 = 0;

        for (Entry<Integer, FireworkEntry> entry : this.fireworkEntryMap.entrySet()) {
            if (var7 >= 15) {
                break;
            }

            FireworkEntry fireworkEntry = (FireworkEntry)entry.getValue();
            long var11 = now - fireworkEntry.lastTime;
            if (var11 <= fadeTimeMs) {
                Vector2f vector2f = WorldToScreen.computeVector2f(new Vec3d(fireworkEntry.x, fireworkEntry.y, fireworkEntry.z));
                if (vector2f.x != 3.4028235E38F && vector2f.y != 3.4028235E38F) {
                    float var14 = 1.0F - (float)var11 / (float)fadeTimeMs;
                    this.drawFireworkEntry(context, fireworkEntry, vector2f.x, vector2f.y, var14);
                    var7++;
                }
            }
        }
    }

    private void id_3871() {
        long now = System.currentTimeMillis();
        long fadeTimeMs = (long)this.fadeTimeMs.getCurrentValue();
        this.fireworkEntryMap.entrySet().removeIf(entry -> id_5102(now, fadeTimeMs, entry));
        if (this.fireworkEntryMap.size() < 15) {
            for (Entity entity : mc.world.getEntities()) {
                if (entity instanceof FireworkRocketEntity fireworkRocketEntity && !this.fireworkEntryMap.containsKey(fireworkRocketEntity.getId())) {
                    this.fireworkEntryMap.put(fireworkRocketEntity.getId(), new FireworkEntry(fireworkRocketEntity.getX(), fireworkRocketEntity.getY(), fireworkRocketEntity.getZ(), now, fireworkRocketEntity.getStack()));
                    if (this.fireworkEntryMap.size() >= 15) {
                        break;
                    }
                }
            }
        }
    }

    private Color computeColor(Color secondaryColor, int var2) {
        Color color = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        color = new Color(secondaryColor.getRed(), secondaryColor.getGreen(), secondaryColor.getBlue(), Math.max(0, Math.min(255, var2)));
        return color;
    }

    private ItemStack computeStack(FireworkEntry fireworkEntry) {
        ItemStack stack = null;

        block1: {
            if (fireworkEntry.stack != null) {
                if (!fireworkEntry.stack.isEmpty()) {
                    stack = fireworkEntry.stack;
                    break block1;
                }
            }

            stack = new ItemStack(Items.FIREWORK_ROCKET);
        }

        return stack;
    }

    public static FireworkESPModule getInstance() {
        return instance;
    }
}
