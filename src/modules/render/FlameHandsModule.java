package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.Arm;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "FlameHands", category = ModuleCategory.RENDER, desc = "Spawns dynamic glowing flames wrapping your hands/items")
public class FlameHandsModule extends ModuleBase {
    private static FlameHandsModule instance;
    private final ModeSetting hands = new ModeSetting(this, "Hands");
    private final ModeOption both = new ModeOption(this.hands, "Both");
    private final ModeOption mainOnly = new ModeOption(this.hands, "Main Only");
    private final ModeOption offOnly = new ModeOption(this.hands, "Off Only");
    private final ModeSetting renderMode = new ModeSetting(this, "Render Mode");
    private final ModeOption bloom = new ModeOption(this.renderMode, "Bloom");
    private final ModeOption glow = new ModeOption(this.renderMode, "Glow");
    private final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    private final ModeOption staticValue = new ModeOption(this.colorMode, "Static");
    private final ModeOption gradient = new ModeOption(this.colorMode, "Gradient");
    private final ModeOption rainbow = new ModeOption(this.colorMode, "Rainbow");
    private final ColorSetting primaryColor = new ColorSetting(this, "Primary Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                80.0F,
                20.0F,
                255.0F
            )
        );
    private final ColorSetting secondaryColor = new ColorSetting(this, "Secondary Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                200.0F,
                0.0F,
                255.0F
            )
        );
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.05F)
        .max(0.8F)
        .step(0.01F)
        .defaultValue(0.25F);
    private final SliderSetting density = new SliderSetting(this, "Density")
        .min(10.0F)
        .max(300.0F)
        .step(5.0F)
        .defaultValue(100.0F);
    private final SliderSetting lifetime = new SliderSetting(this, "Lifetime")
        .min(0.1F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.35F);
    private final SliderSetting buoyancy = new SliderSetting(this, "Buoyancy")
        .min(0.0F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.5F);
    private final SliderSetting turbulence = new SliderSetting(this, "Turbulence")
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.3F);
    private final SliderSetting inertiaLag = new SliderSetting(this, "Inertia/Lag")
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.5F);
    private final BooleanSetting onlyWhenHolding = new BooleanSetting(this, "Only When Holding").defaultValue(false);
    private final CopyOnWriteArrayList list = new CopyOnWriteArrayList();
    private final CopyOnWriteArrayList list2 = new CopyOnWriteArrayList();
    private final Map map = new HashMap();
    private final Map<Object, Float> map2 = new HashMap<>();
    private final Map<Object, Float> map3 = new HashMap<>();
    private final Map<Object, Float> map4 = new HashMap<>();
    private static final int Cls_407 = 750305347;
    private static final int Cls_084 = 1758675520;

    public FlameHandsModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        this.list.clear();
        this.list2.clear();
        this.map.clear();
        this.map2.clear();
        this.map3.clear();
        this.map4.clear();
    }

    public static FlameHandsModule getInstance() {
        return instance;
    }

    public void drawVertexConsumerProvider(Arm arm, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int uv, boolean isMain) {
        if (this.isEnabled() && mc.player != null && mc.gameRenderer != null && mc.gameRenderer.getCamera() != null) {
            if (mc.options.getPerspective() == Perspective.FIRST_PERSON) {
                boolean var6 = arm == mc.player.getMainArm();
                if (!var6 || this.hands.getSelected() != this.offOnly) {
                    if (var6 || this.hands.getSelected() != this.mainOnly) {
                        if (!this.onlyWhenHolding.isEnabled() || isMain) {
                            long now = System.currentTimeMillis();
                            if (!this.map.containsKey(arm)) {
                                this.map.put(arm, now);
                                this.map3.put(arm, mc.gameRenderer.getCamera().getYaw());
                                this.map4.put(arm, mc.gameRenderer.getCamera().getPitch());
                            } else {
                                long map = (Long)this.map.get(arm);
                                float dt = (float)(now - map) / 1000.0F;
                                this.map.put(arm, now);
                                if (dt > 0.05F) {
                                    dt = 0.05F;
                                }

                                if (dt <= 0.0F) {
                                    dt = 0.001F;
                                }

                                float yaw = mc.gameRenderer.getCamera().getYaw();
                                float pitch = mc.gameRenderer.getCamera().getPitch();
                                float var14 = this.map3.getOrDefault(arm, yaw);
                                float var15 = this.map4.getOrDefault(arm, pitch);
                                float var16 = yaw - var14;
                                float var17 = pitch - var15;
                                if (var16 > 180.0F) {
                                    var16 -= 360.0F;
                                }

                                if (var16 < -180.0F) {
                                    var16 += 360.0F;
                                }

                                this.map3.put(arm, yaw);
                                this.map4.put(arm, pitch);
                                float var18 = this.inertiaLag.getValue() * 0.008F;
                                float var19 = -var16 * var18;
                                float var20 = var17 * var18;
                                float var21 = 0.0F;
                                float var22 = 0.0F;
                                float var23 = 0.0F;
                                float var24 = 0.0F;
                                if (mc.player != null) {
                                    Vec3d velocity = mc.player.getVelocity();
                                    Vector3f vector3f = new Vector3f((float)velocity.x, (float)velocity.y, (float)velocity.z);
                                    Quaternionf conjugate = new Quaternionf(mc.gameRenderer.getCamera().getRotation()).conjugate();
                                    vector3f.rotate(conjugate);
                                    float var28 = this.inertiaLag.getValue() * 0.15F;
                                    var22 = -vector3f.x * var28;
                                    var23 = -vector3f.y * var28;
                                    var24 = -vector3f.z * var28;
                                }

                                float tx = var19 + var22;
                                float var52 = var20 + var23;
                                float tz = var21 + var24;
                                float var54 = this.buoyancy.getValue() * 0.012F;
                                float grav = this.turbulence.getValue() * 0.008F;
                                float damp = 0.86F;
                                CopyOnWriteArrayList<FlameHandParticle> flameHandParticles = arm == Arm.RIGHT ? this.list : this.list2;

                                for (FlameHandParticle flameHandParticle : flameHandParticles) {
                                    if (flameHandParticle.id_8001(dt, tx, var52 + var54, tz, damp, grav)) {
                                        flameHandParticles.remove(flameHandParticle);
                                    }
                                }

                                float density = this.density.getValue();
                                float var34 = 1.0F / density;
                                float var35 = this.map2.getOrDefault(arm, 0.0F);
                                var35 += dt;
                                float var36 = isMain ? 0.45F : 0.15F;
                                float var37 = isMain ? 0.06F : 0.04F;
                                ThreadLocalRandom current = ThreadLocalRandom.current();

                                while (var35 >= var34) {
                                    var35 -= var34;
                                    float var39 = current.nextFloat();
                                    float x = current.nextFloat(-var37, var37);
                                    float y = var39 * var36 + current.nextFloat(-0.015F, 0.015F);
                                    float z = -var39 * var36 * 0.35F + current.nextFloat(-0.015F, 0.015F);
                                    float vx = current.nextFloat(-0.001F, 0.001F);
                                    float vy = current.nextFloat(0.003F, 0.008F);
                                    float vz = current.nextFloat(-0.001F, 0.001F);
                                    float size = this.size.getValue() * current.nextFloat(0.7F, 1.3F);
                                    size *= 1.0F - var39 * 0.4F;
                                    float lifetime = this.lifetime.getValue() * current.nextFloat(0.8F, 1.2F);
                                    if (lifetime < 0.1F) {
                                        lifetime = 0.1F;
                                    }

                                    float rot = current.nextFloat() * 360.0F;
                                    float rotSpeed = current.nextFloat(-90.0F, 90.0F);
                                    ClientColor color = this.computeColor(now);
                                    flameHandParticles.add(new FlameHandParticle(x, y, z, vx, vy, vz, size, lifetime, color, rot, rotSpeed));
                                }

                                this.map2.put(arm, var35);
                                if (!flameHandParticles.isEmpty()) {
                                    Identifier texture = this.renderMode.getSelected() == this.bloom
                                        ? Moondlc.id("images/particles/bloom.png")
                                        : Moondlc.id("images/particles/glow.png");
                                    VertexConsumer buffer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(texture));
                                    Matrix4f positionMatrix = matrices.peek().getPositionMatrix();

                                    for (FlameHandParticle flameHandParticle : flameHandParticles) {
                                        Vector4f vector4f = new Vector4f(flameHandParticle.x, flameHandParticle.y, flameHandParticle.z, 1.0F);
                                        positionMatrix.transform(vector4f);
                                        matrices.push();
                                        matrices.loadIdentity();
                                        matrices.translate(vector4f.x, vector4f.y, vector4f.z);
                                        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(flameHandParticle.rot));
                                        Matrix4f matrix = matrices.peek().getPositionMatrix();
                                        ClientColor color = this.computeColor(flameHandParticle.id_8006(), flameHandParticle.color);
                                        float y = flameHandParticle.size / 2.0F;
                                        buffer.vertex(matrix, -y, y, 0.0F)
                                            .color((int)color.getRed(), (int)color.getGreen(), (int)color.getBlue(), (int)color.getAlpha())
                                            .texture(0.0F, 1.0F)
                                            .overlay(OverlayTexture.DEFAULT_UV)
                                            .light(uv)
                                            .normal(0.0F, 1.0F, 0.0F);
                                        buffer.vertex(matrix, y, y, 0.0F)
                                            .color((int)color.getRed(), (int)color.getGreen(), (int)color.getBlue(), (int)color.getAlpha())
                                            .texture(1.0F, 1.0F)
                                            .overlay(OverlayTexture.DEFAULT_UV)
                                            .light(uv)
                                            .normal(0.0F, 1.0F, 0.0F);
                                        buffer.vertex(matrix, y, -y, 0.0F)
                                            .color((int)color.getRed(), (int)color.getGreen(), (int)color.getBlue(), (int)color.getAlpha())
                                            .texture(1.0F, 0.0F)
                                            .overlay(OverlayTexture.DEFAULT_UV)
                                            .light(uv)
                                            .normal(0.0F, 1.0F, 0.0F);
                                        buffer.vertex(matrix, -y, -y, 0.0F)
                                            .color((int)color.getRed(), (int)color.getGreen(), (int)color.getBlue(), (int)color.getAlpha())
                                            .texture(0.0F, 0.0F)
                                            .overlay(OverlayTexture.DEFAULT_UV)
                                            .light(uv)
                                            .normal(0.0F, 1.0F, 0.0F);
                                        matrices.pop();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private ClientColor computeColor(float progress, ClientColor color) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ClientColor color2 = color;
        ClientColor other = this.colorMode.getSelected() == this.gradient ? this.secondaryColor.getColor() : color;
        ClientColor color3 = color2.interpolate(other, progress);
        float factor = 1.0F - progress;
        return color3.multiplyAlpha(factor);
    }

    private ClientColor computeColor(long now) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else if (this.colorMode.getSelected() == this.staticValue) {
            return this.primaryColor.getColor();
        } else if (this.colorMode.getSelected() == this.gradient) {
            float progress = (float)(
                Math.sin(now * 0.003) * 0.5
                    + 0.5
            );
            return this.primaryColor.getColor().interpolate(this.secondaryColor.getColor(), progress);
        } else {
            float progress = (float)(now % 4000L) / 4000.0F;
            return ClientColor.create(progress, 1.0F, 1.0F);
        }
    }
}
