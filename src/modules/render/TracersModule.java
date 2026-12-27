package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack.Entry;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Tracers", category = ModuleCategory.RENDER, desc = "Draws lines to tracked entities")
public class TracersModule extends ModuleBase {
    private final BooleanSetting players = new BooleanSetting(this, "Players").defaultValue(true);
    private final BooleanSetting mobs = new BooleanSetting(this, "Mobs").defaultValue(false);
    private final BooleanSetting showFriends = new BooleanSetting(this, "Show Friends").defaultValue(true);
    private final SliderSetting maxDistance = new SliderSetting(this, "Max Distance")
        .min(8.0F)
        .max(256.0F)
        .step(4.0F)
        .defaultValue(64.0F);
    private final SliderSetting lineWidth = new SliderSetting(this, "Line Width")
        .min(0.0F)
        .max(6.0F)
        .step(0.1F)
        .defaultValue(1.5F);
    private final ModeSetting targetPoint = new ModeSetting(this, "Target Point");
    private final ModeOption head = new ModeOption(this.targetPoint, "Head");
    private final ModeOption body = new ModeOption(this.targetPoint, "Body").select();
    private final ModeOption legs = new ModeOption(this.targetPoint, "Legs");
    private final ColorSetting playerColor = new ColorSetting(this, "Player Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final ColorSetting friendColor = new ColorSetting(this, "Friend Color")
        .defaultColor(
            new ClientColor(
                0.0F,
                195.0F,
                255.0F,
                255.0F
            )
        );
    private final ColorSetting mobColor = new ColorSetting(this, "Mob Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                181.0F,
                71.0F,
                255.0F
            )
        );
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_6441 = -576449624;
    private static final int id_6442 = 712854276;

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    private boolean id_6449(LivingEntity entity) {
        if (entity instanceof PlayerEntity player) {
            if (!this.players.isEnabled()) {
                return false;
            } else {
                return Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString()) && !this.showFriends.isEnabled() ? false : !player.isSpectator();
            }
        } else {
            return this.mobs.isEnabled() && entity instanceof MobEntity;
        }
    }

    private void render(MatrixStack matrices, float delta) {
        if (!mc.options.hudHidden && mc.player != null && mc.world != null) {
            if (!(this.lineWidth.getValue() <= 0.0F)) {
                Vec3d pos = mc.gameRenderer.getCamera().getPos();
                Vec3d position = Vec3d.fromPolar(mc.player.getPitch(delta), mc.player.getYaw(delta));
                Vec3d position2 = position.multiply(0.1);
                Entry matrix = matrices.peek();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                GL11.glEnable(2848);
                GL11.glHint(3154, 4354);
                RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
                RenderSystem.lineWidth(this.lineWidth.getValue());
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.LINES, VertexFormats.LINES);
                boolean var8 = false;

                for (Entity entity2 : mc.world.getEntities()) {
                    if (entity2 instanceof LivingEntity entity && entity != mc.player && entity.isAlive() && this.id_6449(entity)) {
                        double var12 = mc.player.distanceTo(entity);
                        if (!(var12 > this.maxDistance.getValue())) {
                            Vec3d lerpedPos;
                            if (this.targetPoint.isSelected("Head")) {
                                lerpedPos = entity.getLerpedPos(delta).add(0.0, entity.getEyeHeight(entity.getPose()), 0.0);
                            } else if (this.targetPoint.isSelected("Body")) {
                                lerpedPos = entity.getLerpedPos(delta).add(0.0, entity.getHeight() / 2.0, 0.0);
                            } else {
                                lerpedPos = entity.getLerpedPos(delta);
                            }

                            Color color = this.computeColor(entity);
                            this.addLine(buffer, matrix, position2, lerpedPos.subtract(pos), color);
                            var8 = true;
                        }
                    }
                }

                if (var8) {
                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                }

                GL11.glDisable(2848);
                RenderSystem.lineWidth(1.0F);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private void addLine(BufferBuilder buffer, Entry matrix, Vec3d position, Vec3d position2, Color color) {
        Vector3f vector3f = this.computeVector3f(
            (float)(position2.x - position.x), (float)(position2.y - position.y), (float)(position2.z - position.z)
        );
        buffer.vertex(matrix.getPositionMatrix(), (float)position.x, (float)position.y, (float)position.z)
            .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha())
            .normal(matrix, vector3f.x, vector3f.y, vector3f.z);
        buffer.vertex(matrix.getPositionMatrix(), (float)position2.x, (float)position2.y, (float)position2.z)
            .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha())
            .normal(matrix, vector3f.x, vector3f.y, vector3f.z);
    }

    private Color computeColor(LivingEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return entity instanceof PlayerEntity player
                ? new Color((Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString()) ? this.friendColor.getColor() : this.playerColor.getColor()).toArgb(), true)
                : new Color(this.mobColor.getColor().toArgb(), true);
        }
    }

    private void onRender3D(Render3DEvent event) {
        this.render(event.getMatrices(), event.getTickDelta());
    }

    private Vector3f computeVector3f(float var1, float var2, float var3) {
        float var4 = 0.0F;
        Vector3f vector3f = null;

        var4 = MathHelper.sqrt(var1 * var1 + var2 * var2 + var3 * var3);
        if (var4 <= 1.0E-4F) {
            vector3f = new Vector3f(0.0F, 1.0F, 0.0F);
        } else {
            vector3f = new Vector3f(var1 / var4, var2 / var4, var3 / var4);
        }

        return vector3f;
    }
}
