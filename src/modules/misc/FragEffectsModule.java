package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

@ModuleInfo(name = "FragEffects", category = ModuleCategory.MISC, desc = "Vega frag strike effect")
public class FragEffectsModule extends ModuleBase {
    private static FragEffectsModule instance;
    private static Identifier bloomTexture = us.movy.moondlc.Moondlc.id("images/bloom.png");
    private final BooleanSetting noMobsDetect = new BooleanSetting(this, "NoMobsDetect").defaultValue(true);
    private final List<DeathWatch> deathWatches = new ArrayList<>();
    private final List<ScreenRipple> screenRipples = new ArrayList<>();
    private LivingEntity entity;
    private long lastTime;
    private boolean id_4705;
    private boolean id_4826;
    private final EventListener<AttackEntityEvent> attackEntityListener = this::onAttackEntity;
    private final EventListener<EntityDeathEvent> entityDeathListener = this::onEntityDeath;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_6481 = -705986888;
    private static final int id_9900 = -1043774718;

    public FragEffectsModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.deathWatches.clear();
        this.screenRipples.clear();
        this.entity = null;
        this.lastTime = 0L;
        this.id_4705 = false;
        this.id_4826 = false;
    }

    private void drawCamera(BufferBuilder buffer, MatrixStack matrices, Camera camera, Vec3d position, float y, int argb) {
        matrices.push();
        matrices.translate(position.x, position.y, position.z);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - camera.getYaw()));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-camera.getPitch()));
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        buffer.vertex(matrix, -y, -y, 0.0F).color(argb);
        buffer.vertex(matrix, -y, y, 0.0F).color(argb);
        buffer.vertex(matrix, y, y, 0.0F).color(argb);
        buffer.vertex(matrix, y, -y, 0.0F).color(argb);
        matrices.pop();
    }

    private void render(BufferBuilder buffer, boolean var2) {
        BuiltBuffer endNullable = buffer.endNullable();
        if (var2 && endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }
    }

    private void drawCamera(Render3DEvent event) {
        float var2 = this.isEnabled() ? 1.0F : 0.0F;
        if (var2 != 0.0F && !this.screenRipples.isEmpty() && mc.gameRenderer != null) {
            MatrixStack matrices = event.getMatrices();
            Camera camera = mc.gameRenderer.getCamera();
            Vec3d pos = camera.getPos();
            boolean var6 = this.id_4705 && System.currentTimeMillis() - this.lastTime < 260L;
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            boolean var8 = false;

            for (ScreenRipple screenRipple : this.screenRipples) {
                float var11 = MathHelper.clamp(Math.min(screenRipple.id_8916() * 3.0F, 1.0F) * screenRipple.id_1323(), 0.0F, 1.0F) * var2;
                if (!(var11 <= 0.0F)) {
                    int argb = this.id_0899(var11, screenRipple.f);
                    Vec3d position = screenRipple.getPos().subtract(pos);
                    float y = var6 ? 0.022F : 0.014F + 0.018F * screenRipple.id_1323();
                    this.drawCamera(buffer, matrices, camera, position, y, argb);
                    var8 = true;
                }
            }

            this.render(buffer, var8);
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
        }
    }

    private void id_4561() {
        if (!this.screenRipples.isEmpty()) {
            this.screenRipples.removeIf(ScreenRipple::id_6957);
        }
    }

    private void checkDeath(LivingEntity entity) {
        if (this.isValidTarget(entity) && entity.age >= 2 && !(entity.getHealth() <= 0.0F)) {
            for (DeathWatch deathWatch : this.deathWatches) {
                if (deathWatch.isActive() && deathWatch.isWatching(entity)) {
                    deathWatch.id_6320(entity, 1000L);
                    return;
                }
            }

            if (this.deathWatches.isEmpty()) {
                this.deathWatches.add(new DeathWatch(this, entity, 1000L, () -> this.id_9906(entity)));
            }
        }
    }

    private void spawnEffect(LivingEntity entity, int var2, float f) {
        if (entity != null) {
            float var4 = 0.1F;
            float var5 = var4 / 2.0F;
            Vec3d position = entity.getPos().add(0.0, (double)(entity.getHeight() * 0.45F), 0.0);

            for (int i = 0; i < var2; i++) {
                float var8 = (float)i / var2;
                float y = -var5 / 2.0F + (float)Math.random() * var5;
                float var10 = 0.25F
                    + (
                        -0.0125F
                            + (float)Math.random() * 0.5F / 20.0F
                    );
                float e = var4 * (float)Math.random();
                this.screenRipples
                    .add(
                        new ScreenRipple(
                            position.add(0.0, y, 0.0),
                            var8 * 360.0F,
                            0.5F,
                            0.5F + var10,
                            36.0F * (float)Math.random(),
                            e,
                            f
                        )
                    );
            }
        }
    }

    private boolean isValidTarget(LivingEntity entity) {
        return entity != null && entity != mc.player ? !this.noMobsDetect.isEnabled() || entity instanceof PlayerEntity : false;
    }

    private void id_0547() {
    }

    private void onEntityDeath(EntityDeathEvent event) {
        LivingEntity entity = event.getEntity();
        if (this.isValidTarget(entity)) {
            boolean var3 = this.id_9912(entity);
            Entity entity2 = event.getDamageSource() != null ? event.getDamageSource().getAttacker() : null;
            boolean var5 = entity2 == mc.player;
            if (var3 || var5) {
                this.updateEntity(entity);
                this.Cls_774(entity);
            }
        }
    }

    private void onAttackEntity(AttackEntityEvent event) {
        if (event.getTarget() instanceof LivingEntity entity) {
            this.checkDeath(entity);
        }
    }

    private void onRender2D(Render2DEvent event) {
        this.addQuad(event);
    }

    private void Cls_774(LivingEntity entity) {
        this.deathWatches.removeIf(x -> FragEffectsModule.isWatching(entity, x));
    }

    private void onRender3D(Render3DEvent event) {
        this.drawCamera(event);
    }

    private void id_9906(LivingEntity entity) {
        this.updateEntity(entity);
    }

    private static boolean isWatching(LivingEntity entity, DeathWatch x) {
        return x.isWatching(entity);
    }

    private void id_9915() {
        if (mc.player != null && mc.world != null) {
            LivingEntity entity = TargetUtil.getEntity();
            if (entity != null) {
                this.checkDeath(entity);
            }

            if (mc.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() instanceof LivingEntity entity2) {
                this.checkDeath(entity2);
            }

            Iterator iterator = this.deathWatches.iterator();

            while (iterator.hasNext()) {
                DeathWatch deathWatch = (DeathWatch)iterator.next();
                deathWatch.id_6319();
                if (deathWatch.id_6321()) {
                    iterator.remove();
                }
            }
        } else {
            this.deathWatches.clear();
        }
    }

    private void onTick(TickEvent event) {
        this.id_9915();
        this.id_4561();
    }

    private boolean id_9912(LivingEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        for (DeathWatch deathWatch : this.deathWatches) {
            if (deathWatch.isActive() && deathWatch.isWatching(entity)) {
                return true;
            }
        }

        return false;
    }

    private void id_9920() {
        this.lastTime = System.currentTimeMillis();
        this.id_4705 = true;
        this.id_4826 = false;
    }

    private float id_8592() {
        long var1 = 0L;
        long var3 = 0L;
        float var5 = 0.0F;

        if (!LauncherSession.isTampered()) {
            if (!this.id_4705) {
                var5 = 0.0F;
            } else {
                var1 = System.currentTimeMillis() - this.lastTime;
                if (var1 >= 260L) {
                    var3 = var1 - 260L;
                    if (var3 < 620L) {
                        var5 = 1.0F - this.easeOutCubic((float)var3 / 620.0F);
                    } else {
                        var5 = 0.0F;
                    }
                } else {
                    var5 = 0.5F
                        + 0.5F * this.easeOutCubic((float)var1 / 260.0F);
                }
            }

            return var5;
        }

        throw null;
    }

    private float id_9922() {
        if (!this.id_4705) {
            return 0.0F;
        }

        long var1 = System.currentTimeMillis() - this.lastTime;
        if (var1 < 260L) {
            return 0.5F + 0.5F * this.easeOutCubic((float)var1 / 260.0F);
        }

        if (!this.id_4826) {
            this.id_4826 = true;
            if (this.entity != null) {
                this.spawnEffect(this.entity, 360, 2400.0F);
                this.spawnEffect(this.entity, 1200, 300.0F);
            }
        }

        long var3 = var1 - 260L;
        if (var3 >= 620L) {
            this.id_4705 = false;
            return 0.0F;
        } else {
            return 1.0F - this.easeOutCubic((float)var3 / 620.0F);
        }
    }

    private void updateEntity(LivingEntity entity) {
        if (entity != null) {
            this.id_9920();
            this.id_0547();
            this.id_3744(entity);
            this.spawnEffect(entity, 2400, 150.0F);
            this.spawnEffect(entity, 3600, 450.0F);
            this.entity = entity;
        }
    }

    private float id_4162(boolean var1) {
        float var2 = var1 ? this.id_9922() : this.id_8592();
        if (var2 < 0.005F) {
            return 0.0F;
        } else {
            return var2 > 0.995F ? 1.0F : var2;
        }
    }

    private void id_3744(Entity entity) {
        if (mc.player != null && entity != null) {
            Vec3d eyePos = mc.player.getEyePos();
            Vec3d position = entity.getPos().add(0.0, entity.getHeight() * 0.5, 0.0);
            Vec3d position2 = position.subtract(eyePos);
            double var5 = Math.sqrt(position2.x * position2.x + position2.z * position2.z);
            float yaw = (float)MathHelper.wrapDegrees(
                Math.toDegrees(Math.atan2(position2.z, position2.x)) - 90.0
            );
            float pitch = (float)(-Math.toDegrees(Math.atan2(position2.y, var5)));
            if (Math.abs(MathHelper.wrapDegrees(mc.player.getYaw() - yaw)) > 10.0F
                || Math.abs(MathHelper.wrapDegrees(mc.player.getPitch() - pitch)) > 5.0F) {
                mc.player.setYaw(yaw);
                mc.player.setPitch(pitch);
            }
        }
    }

    private int id_0899(float var1, float f) {
        int var3 = MathHelper.clamp(
            (int)(255.0F * var1), 0, 255
        );
        int var4 = MathHelper.clamp((int)(255.0F * f), 0, 255);
        int var5 = MathHelper.clamp((int)(255.0F * var1 * f), 0, 255);
        return var3 << 24 | var4 << 16 | var5 << 8 | var5;
    }

    private void addQuad(Render2DEvent event) {
        float var2 = this.id_4162(true);
        if (var2 != 0.0F) {
            int scaledWidth = mc.getWindow().getScaledWidth();
            int scaledHeight = mc.getWindow().getScaledHeight();
            float var5 = scaledWidth / 2.0F * (1.0F - var2) * (1.0F - var2);
            float var6 = scaledHeight / 2.0F * (1.0F - var2) * (1.0F - var2);
            int var7 = MathHelper.clamp((int)(255.0F * (1.0F - var2 / 1.25F)), 0, 255);
            int var8 = MathHelper.clamp((int)(190.0F * var2), 0, 255);
            int argb = var8 << 24 | 0xFF0000 | var7 << 8 | var7;
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA, SrcFactor.ONE, DstFactor.ZERO);
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShaderTexture(0, bloomTexture);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            MatrixStack matrices = event.getContext().getMatrices();
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            float x = -var5;
            float y = -var6;
            float x2 = scaledWidth + var5;
            float y2 = scaledHeight + var6;
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(argb);
            buffer.vertex(matrix, x, y2, 0.0F).texture(0.0F, 1.0F).color(argb);
            buffer.vertex(matrix, x2, y2, 0.0F).texture(1.0F, 1.0F).color(argb);
            buffer.vertex(matrix, x2, y, 0.0F).texture(1.0F, 0.0F).color(argb);
            BuiltBuffer endNullable = buffer.endNullable();
            if (endNullable != null) {
                BufferRenderer.drawWithGlobalProgram(endNullable);
            }

            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
        }
    }

    private float easeOutCubic(float value) {
        value = MathHelper.clamp(value, 0.0F, 1.0F);
        return 1.0F - (float)Math.pow(1.0F - value, 3.0);
    }

    public static FragEffectsModule getInstance() {
        return instance;
    }
}
