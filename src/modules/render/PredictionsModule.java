package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Predictions", category = ModuleCategory.RENDER, desc = "Predicts projectile trajectories")
public class PredictionsModule extends ModuleBase {
    private final BooleanSetting enderPearl = new BooleanSetting(this, "Ender Pearl").defaultValue(true);
    private final BooleanSetting trident = new BooleanSetting(this, "Trident").defaultValue(false);
    private final BooleanSetting arrow = new BooleanSetting(this, "Arrow").defaultValue(false);
    private final BooleanSetting throughWalls = new BooleanSetting(this, "Through walls").defaultValue(true);
    private final BooleanSetting friendlyIndicator = new BooleanSetting(this, "Friendly indicator").defaultValue(false);
    private final ColorSetting friendColor = new ColorSetting(this, "Friend Color", this::id_11692)
        .defaultColor(new ClientColor(0.0F, 255.0F, 0.0F, 255.0F));
    private final BooleanSetting showThrower = new BooleanSetting(this, "Show Thrower").defaultValue(true);
    private final ColorSetting panelColor = new ColorSetting(this, "Panel Color")
        .defaultColor(
            new ClientColor(
                18.0F,
                19.0F,
                24.0F,
                142.0F
            )
        );
    private final BooleanSetting liquid = new BooleanSetting(this, "Liquid").defaultValue(false);
    private final List<PredictedImpact> predictedImpacts = new ArrayList<>();
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int id_6185 = -510387573;
    private static final int Cls_031 = -1398970839;

    private void onRender2D(Render2DEvent event) {
        this.render(event);
    }

    private Vec3d computePosition(Entity entity, Vec3d velocity) {
        Vec3d velocity2 = velocity;
        velocity2 = entity.isTouchingWater()
            ? velocity2.multiply(0.8)
            : velocity2.multiply(0.99);
        if (!entity.hasNoGravity()) {
            velocity2 = velocity2.subtract(0.0, 0.03, 0.0);
        }

        return velocity2;
    }

    private void drawStack(Render3DEvent event) {
        MatrixStack matrices = event.getMatrices();
        this.predictedImpacts.clear();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA, SrcFactor.ONE, DstFactor.ZERO);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);

        for (Entity entity : mc.world.getEntities()) {
            boolean var5 = entity instanceof EnderPearlEntity;
            boolean var6 = entity instanceof TridentEntity tridentEntity && !tridentEntity.isNoClip() && !tridentEntity.groundCollision;
            boolean var14 = entity instanceof ArrowEntity;
            if ((var5 && this.enderPearl.isEnabled() || var6 && this.trident.isEnabled() || var14 && this.arrow.isEnabled())
                && (!var14 && !var6 || !(entity.getVelocity().lengthSquared() < 0.001))) {
                UUID uuid = ((ProjectileEntity)entity).getOwner() != null ? ((ProjectileEntity)entity).getOwner().getUuid() : null;
                PlayerEntity player = uuid != null ? mc.world.getPlayerByUuid(uuid) : null;
                boolean isFriend = false;
                String thrower = "Unknown";
                if (player != null) {
                    String name = player.getName().getString();
                    isFriend = Moondlc.getInstance().getFriendManager().isFriend(name) || name.equals(mc.getSession().getUsername());
                    thrower = mc.getSession().getUsername().equals(name) ? "You" : name;
                }

                ItemStack stack;
                if (entity instanceof ThrownItemEntity thrownItemEntity) {
                    stack = thrownItemEntity.getStack();
                } else if (entity instanceof TridentEntity) {
                    stack = new ItemStack(Items.TRIDENT);
                } else if (entity instanceof ArrowEntity) {
                    stack = new ItemStack(Items.ARROW);
                } else {
                    stack = new ItemStack(Items.ENDER_PEARL);
                }

                this.drawStack(entity, isFriend, stack, thrower, matrices);
            }
        }

        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }

    private void render(Render2DEvent event) {
        ClientDrawContext context = event.getContext();
        MatrixStack matrices = context.getMatrices();
        SizedFont font = MsdfFonts.SEMIBOLD.withSize(7.0F);

        for (PredictedImpact predictedImpact : this.predictedImpacts) {
            Vec2f vec2f = ProjectionUtil.computeVec2f(new Vec3d(predictedImpact.pos.x, predictedImpact.pos.y, predictedImpact.pos.z));
            if (vec2f != null) {
                float var8 = 4.0F;
                float var9 = 4.0F;
                float x3 = 1.0F;
                float var11 = 16.0F * x3;
                String text = String.format("%.1fs", predictedImpact.ticks * 50 / 1000.0);
                float width = font.getWidth(text);
                float width3 = Math.max(var11, width) + var8 * 2.0F;
                float height = var9 * 2.0F + var11 + 2.0F + font.getSize();
                float x = vec2f.x - width3 / 2.0F;
                float y = vec2f.y;
                if (this.liquid.isEnabled()) {
                    context.drawLiquidGlass(x, y, width3, height, 1.0F, BorderRadius.all(2.0F), this.panelColor.getColor(), true);
                } else {
                    context.drawRoundedRect(x, y, width3, height, BorderRadius.all(2.0F), this.panelColor.getColor());
                }

                float x2 = x + (width3 - var11) / 2.0F;
                float y2 = y + var9;
                context.drawItem(predictedImpact.stack, x2, y2, x3);
                float x4 = x + (width3 - width) / 2.0F;
                float y3 = y + var9 + var11 + 2.0F;
                context.drawText(font, text, x4, y3, ThemeColorSetting.computeColor());
                if (this.showThrower.isEnabled() && !predictedImpact.thrower.contains("Unknown")) {
                    float width2 = font.getWidth(predictedImpact.thrower);
                    float x5 = vec2f.x - width2 / 2.0F;
                    float y4 = y + height + 2.0F;
                    ClientColor black = predictedImpact.isFriend && this.friendlyIndicator.isEnabled() ? this.friendColor.getColor() : ThemeColorSetting.computeColor();
                    context.drawText(font, predictedImpact.thrower, x5, y4, black);
                }
            }
        }
    }

    private void onRender3D(Render3DEvent event) {
        this.drawStack(event);
    }

    private boolean id_11692() {
        return !this.friendlyIndicator.isEnabled();
    }

    private void drawStack(Entity entity, boolean isFriend, ItemStack stack, String thrower, MatrixStack matrices) {
        ClientColor color = isFriend && this.friendlyIndicator.isEnabled() ? this.friendColor.getColor() : ThemeColorSetting.AutoToolModule();
        Vec3d velocity = entity.getVelocity();
        Vec3d pos = entity.getPos();
        int ticks = 0;
        float red = color.getRed() / 255.0F;
        float green = color.getGreen() / 255.0F;
        float blue = color.getBlue() / 255.0F;
        float alpha = color.getAlpha() / 255.0F;

        for (int i = 0; i <= 149; i++) {
            Vec3d start = pos;
            pos = pos.add(velocity);
            velocity = this.computePosition(entity, velocity);
            boolean throughWalls = this.throughWalls.isEnabled();
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
            if (throughWalls) {
                buffer.vertex(matrix, (float)start.x, (float)start.y, (float)start.z).color(red, green, blue, alpha);
            }

            BlockHitResult blockHitResult = mc.world.raycast(new RaycastContext(start, pos, ShapeType.COLLIDER, FluidHandling.NONE, entity));
            if (blockHitResult.getType() == Type.BLOCK) {
                pos = blockHitResult.getPos();
            }

            if (throughWalls) {
                buffer.vertex(matrix, (float)pos.x, (float)pos.y, (float)pos.z).color(red, green, blue, alpha);
                BufferRenderer.drawWithGlobalProgram(buffer.end());
            } else {
                buffer.end();
            }

            if (blockHitResult.getType() == Type.BLOCK || pos.y < -128.0) {
                this.predictedImpacts.add(new PredictedImpact(pos, ticks, isFriend, stack, thrower));
                break;
            }

            ticks++;
        }
    }
}
