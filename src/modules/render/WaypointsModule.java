package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Map.Entry;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Waypoints", category = ModuleCategory.RENDER, desc = "World waypoints by coordinates. Use $wp")
public class WaypointsModule extends ModuleBase {
    private static WaypointsModule instance;
    private final ModeSetting arrowStyle = new ModeSetting(this, "Arrow Style");
    private final ModeOption option2d = new ModeOption(this.arrowStyle, "2D").select();
    private final ModeOption option3d = new ModeOption(this.arrowStyle, "3D");
    private final ColorSetting arrowColor = new ColorSetting(this, "Arrow Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final ColorSetting textColor = new ColorSetting(this, "Text Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private float id_1397 = 25.0F;
    private static Identifier arrowTexture = Moondlc.id("textures/images/waypoints/arrow.png");
    private static Identifier arrow3dTexture = Moondlc.id("textures/images/waypoints/arrow_3d.png");
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int IgnoreEntityModule = -357970345;
    private static final int id_2487 = 803132307;

    public WaypointsModule() {
        instance = this;
    }

    public static WaypointsModule getInstance() {
        return instance;
    }

    private void onRender2D(Render2DEvent event) {
        if (mc.player != null && mc.world != null && !mc.options.hudHidden) {
            WaypointManager wayPointsManager = Moondlc.getInstance().getWayPointsManager();
            if (wayPointsManager != null && !wayPointsManager.getEntries().isEmpty()) {
                double x = mc.player.getX();
                double z = mc.player.getZ();
                float yaw = mc.player.getYaw();
                int var8 = mc.getWindow().getScaledWidth() / 2;
                int var9 = mc.getWindow().getScaledHeight() / 2;
                double var10 = mc.player.getX() - mc.player.prevX;
                double var12 = mc.player.getZ() - mc.player.prevZ;
                float var14 = (float)Math.sqrt(var10 * var10 + var12 * var12) * 20.0F;
                float var15 = MathHelper.lerp(
                    MathHelper.clamp(var14 / 8.0F, 0.0F, 1.0F),
                    25.0F,
                    45.0F
                );
                this.id_1397 = this.id_1397 + (var15 - this.id_1397) * 0.1F;
                ClientDrawContext context = event.getContext();
                MatrixStack matrices = context.getMatrices();

                for (Entry entry : wayPointsManager.getEntries()) {
                    String key = (String)entry.getKey();
                    Vec3d position = (Vec3d)entry.getValue();
                    double var22 = position.x - x;
                    double var24 = position.z - z;
                    double var26 = Math.sqrt(var22 * var22 + var24 * var24);
                    if (!(var26 < 0.1)) {
                        double var28 = Math.toDegrees(Math.atan2(var24, var22));
                        double var30 = MathHelper.wrapDegrees(var28 - yaw + 180.0);
                        float x2 = (float)(var8 + Math.cos(Math.toRadians(var30)) * this.id_1397);
                        float y = (float)(var9 + Math.sin(Math.toRadians(var30)) * this.id_1397);
                        matrices.push();
                        matrices.translate(x2, y, 0.0F);
                        matrices.multiply(
                            RotationAxis.POSITIVE_Z.rotationDegrees((float)var30 + 90.0F)
                        );
                        boolean option3d = this.arrowStyle.isSelected("3D");
                        if (option3d) {
                            this.render(
                                matrices,
                                -5.0F,
                                -5.0F,
                                10.0F,
                                10.0F,
                                this.arrowColor.getColor()
                            );
                        } else {
                            this.addQuad(
                                matrices,
                                -5.0F,
                                -5.0F,
                                10.0F,
                                10.0F,
                                this.arrowColor.getColor()
                            );
                        }

                        matrices.pop();
                        Color color = new Color(this.textColor.getColor().toArgb());
                        float y2 = y + 5.0F;
                        Fonts.PRODUCT_SANS_BOLD.render(matrices, key, x2, y2, 6.4F, color);
                        Fonts.PRODUCT_SANS_BOLD
                            .render(
                                matrices,
                                String.format("%.0fm", var26),
                                x2,
                                y2 + 6.4F + 2.0F,
                                4.4F,
                                color
                            );
                    }
                }
            }
        }
    }

    private void render(MatrixStack matrices, float x, float y, float var4, float var5, ClientColor color) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, arrow3dTexture);
        float red = color.getRed() / 255.0F;
        float green = color.getGreen() / 255.0F;
        float blue = color.getBlue() / 255.0F;
        float alpha = color.getAlpha() / 255.0F;
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x, y, -1.0F).texture(0.0F, 0.0F).color(red * 0.4F, green * 0.4F, blue * 0.4F, alpha);
        buffer.vertex(matrix, x, y + var5, -1.0F).texture(0.0F, 1.0F).color(red * 0.4F, green * 0.4F, blue * 0.4F, alpha);
        buffer.vertex(matrix, x + var4, y + var5, -1.0F).texture(1.0F, 1.0F).color(red * 0.4F, green * 0.4F, blue * 0.4F, alpha);
        buffer.vertex(matrix, x + var4, y, -1.0F).texture(1.0F, 0.0F).color(red * 0.4F, green * 0.4F, blue * 0.4F, alpha);
        BuiltBuffer endNullable = buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }

        buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x, y, -0.5F).texture(0.0F, 0.0F).color(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
        buffer.vertex(matrix, x, y + var5, -0.5F).texture(0.0F, 1.0F).color(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
        buffer.vertex(matrix, x + var4, y + var5, -0.5F).texture(1.0F, 1.0F).color(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
        buffer.vertex(matrix, x + var4, y, -0.5F).texture(1.0F, 0.0F).color(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
        BuiltBuffer endNullable2 = buffer.endNullable();
        if (endNullable2 != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable2);
        }

        buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y + var5, 0.0F).texture(0.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x + var4, y + var5, 0.0F).texture(1.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x + var4, y, 0.0F).texture(1.0F, 0.0F).color(red, green, blue, alpha);
        BuiltBuffer endNullable3 = buffer.endNullable();
        if (endNullable3 != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable3);
        }

        RenderSystem.disableBlend();
        matrices.pop();
    }

    private void addQuad(MatrixStack matrices, float x, float y, float var4, float var5, ClientColor color) {
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, arrowTexture);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        float red = color.getRed() / 255.0F;
        float green = color.getGreen() / 255.0F;
        float blue = color.getBlue() / 255.0F;
        float alpha = color.getAlpha() / 255.0F;
        buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y + var5, 0.0F).texture(0.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x + var4, y + var5, 0.0F).texture(1.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x + var4, y, 0.0F).texture(1.0F, 0.0F).color(red, green, blue, alpha);
        BuiltBuffer endNullable = buffer.endNullable();
        if (endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }

        RenderSystem.disableBlend();
        matrices.pop();
    }
}
