package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

@ModuleInfo(name = "Totem Particle", category = ModuleCategory.COMBAT, desc = "Custom burst when a totem pops")
public class TotemParticleModule extends ModuleBase {
    private final SliderSetting count = new SliderSetting(this, "Count")
        .min(3.0F)
        .max(50.0F)
        .step(1.0F)
        .defaultValue(20.0F);
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.05F)
        .max(0.6F)
        .step(0.01F)
        .defaultValue(0.24F);
    private final SliderSetting lifetime = new SliderSetting(this, "Lifetime")
        .min(0.4F)
        .max(3.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final SliderSetting spread = new SliderSetting(this, "Spread")
        .min(0.05F)
        .max(0.5F)
        .step(0.01F)
        .defaultValue(0.18F);
    private final SliderSetting gravity = new SliderSetting(this, "Gravity")
        .min(0.0F)
        .max(0.03F)
        .step(0.001F)
        .defaultValue(0.008F);
    private final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    private final ModeOption random = new ModeOption(this.colorMode, "Random");
    private final ModeOption theme = new ModeOption(this.colorMode, "Theme");
    private final ModeOption custom = new ModeOption(this.colorMode, "Custom");
    private final ColorSetting customColor = new ColorSetting(this, "Custom Color", this::id_1661)
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final MultiSelectSetting particleTypes = new MultiSelectSetting(this, "Particle Types").id_0528(true);
    private final MultiSelectOption glow = new MultiSelectOption(this.particleTypes, "Glow").select();
    private final MultiSelectOption star = new MultiSelectOption(this.particleTypes, "Star");
    private final MultiSelectOption spark = new MultiSelectOption(this.particleTypes, "Spark");
    private final MultiSelectOption bloom = new MultiSelectOption(this.particleTypes, "Bloom");
    private final MultiSelectOption snowflake = new MultiSelectOption(this.particleTypes, "Snowflake");
    private final MultiSelectOption heart = new MultiSelectOption(this.particleTypes, "Heart");
    private final MultiSelectOption rhombus = new MultiSelectOption(this.particleTypes, "Rhombus");
    private final Identifier glowTexture = Identifier.of("moondlc", "images/particles/glow.png");
    private final Identifier starTexture = Identifier.of("moondlc", "images/particles/star.png");
    private final Identifier sparkTexture = Identifier.of("moondlc", "images/particles/spark.png");
    private final Identifier bloomTexture = Identifier.of("moondlc", "images/particles/bloom.png");
    private final Identifier snowflakeTexture = Identifier.of("moondlc", "images/particles/snowflake.png");
    private final Identifier heartTexture = Identifier.of("moondlc", "images/particles/heart.png");
    private final Identifier rhombusTexture = Identifier.of("moondlc", "images/particles/rhombus.png");
    private final List list = Collections.synchronizedList(new ArrayList());
    private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int Cls_487 = 447858285;
    private static final int id_1680 = -2088322284;

    @Override
    public void onEnable() {
        this.list.clear();
    }

    @Override
    public void onDisable() {
        this.list.clear();
    }

    private void drawTotemParticle(BufferBuilder buffer, MatrixStack matrices, TotemParticle totemParticle, Vec3d vec, float deg, float deg2, float tickDelta, long var8) {
        float var10 = totemParticle.Cls_289(var8);
        if (!(var10 <= 0.01F)) {
            Vec3d position = totemParticle.createPosition(tickDelta).subtract(vec);
            float var12 = 0.75F + totemParticle.getProgress(var8) * 0.45F;
            float var13 = this.size.getValue() * var12;
            int var14 = this.Cls_086(totemParticle);
            this.addQuad(buffer, matrices, position, deg, deg2, var13 * 0.92F, this.withAlpha(var14, var10 * 0.08F));
            this.addQuad(buffer, matrices, position, deg, deg2, var13 * 0.62F, this.withAlpha(var14, var10 * 0.88F));
            this.addQuad(buffer, matrices, position, deg, deg2, var13 * 0.18F, this.withAlpha(16777215, var10 * 0.18F));
        }
    }

    private void addQuad(BufferBuilder buffer, MatrixStack matrices, Vec3d position, float deg, float deg2, float y, int var7) {
        float red = (var7 >> 16 & 0xFF) / 255.0F;
        float green = (var7 >> 8 & 0xFF) / 255.0F;
        float blue = (var7 & 0xFF) / 255.0F;
        float alpha = (var7 >> 24 & 0xFF) / 255.0F;
        matrices.push();
        matrices.translate(position.x, position.y, position.z);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(deg));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(deg2));
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        buffer.vertex(matrix, -y, y, 0.0F).texture(0.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, y, y, 0.0F).texture(1.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, y, -y, 0.0F).texture(1.0F, 0.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, -y, -y, 0.0F).texture(0.0F, 0.0F).color(red, green, blue, alpha);
        matrices.pop();
    }

    private Color getColor() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        return Color.getHSBColor(
            current.nextFloat(),
            (float)current.nextDouble(
                0.6, 0.95
            ),
            1.0F
        );
    }

    private boolean id_1661() {
        return !this.custom.isSelected();
    }

    private void id_1692() {
        if (mc.world != null && mc.player != null) {
            long var1 = Math.max(1L, Math.round(this.lifetime.getValue() * 1000.0F));
            Vec3d pos = mc.player.getPos();
            synchronized (this.list) {
                Iterator iterator = this.list.iterator();

                while (iterator.hasNext()) {
                    TotemParticle totemParticle = (TotemParticle)iterator.next();
                    if (totemParticle.id_1693(this.gravity.getValue(), var1, pos)) {
                        iterator.remove();
                    }
                }
            }
        } else {
            this.list.clear();
        }
    }

    public void id_1694(Entity entity) {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        float spread = this.spread.getValue();
        List list = this.Cls_481();
        synchronized (this.list) {
            for (int i = 0; i < (int)this.count.getValue(); i++) {
                this.list
                    .add(
                        new TotemParticle(
                            new Vec3d(entity.getX(), entity.getY() + current.nextDouble(0.0, entity.getHeight()), entity.getZ()),
                            new Vec3d(
                                current.nextDouble(-spread, spread),
                                current.nextDouble(-spread * 0.75, spread * 0.1),
                                current.nextDouble(-spread, spread)
                            ),
                            this.list.size(),
                            this.getColor().getRGB(),
                            this.computeIdentifier((String)list.get(current.nextInt(list.size())))
                        )
                    );
            }
        }
    }

    private void onTick(TickEvent event) {
        this.id_1692();
    }

    private static List<TotemParticle> createTotemParticles(Identifier identifier) {
        return new ArrayList();
    }

    private int Cls_086(TotemParticle totemParticle) {
        int color = 0;

        if (this.theme.isSelected()) {
            color = ThemeColorSetting.AutoToolModule().toArgb();
        } else if (this.custom.isSelected()) {
            color = this.customColor.getColor().toArgb();
        } else {
            color = totemParticle.rgb;
        }

        return color;
    }

    private void onPacketReceive(PacketReceiveEvent event) {
        if (event.getPacket() instanceof EntityStatusS2CPacket packet) {
            if (packet.getStatus() == 35) {
                mc.execute(() -> this.id_1705(packet));
            }
        }
    }

    private void onRender3D(Render3DEvent event) {
        this.drawTotemParticle(event.getMatrices(), event.getTickDelta());
    }

    private void drawTotemParticle(MatrixStack matrices, float tickDelta) {
        if (mc.gameRenderer != null) {
            ArrayList<TotemParticle> totemParticles;
            synchronized (this.list) {
                if (this.list.isEmpty()) {
                    return;
                }

                totemParticles = new ArrayList<TotemParticle>(this.list);
            }

            Camera camera = mc.gameRenderer.getCamera();
            Vec3d pos = camera.getPos();
            float deg = -camera.getYaw();
            float pitch = camera.getPitch();
            long var8 = Math.max(1L, Math.round(this.lifetime.getValue() * 1000.0F));
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            LinkedHashMap<Identifier, List<TotemParticle>> totemParticlesMap = new LinkedHashMap<>();

            for (TotemParticle totemParticle : totemParticles) {
                totemParticlesMap.computeIfAbsent(totemParticle.identifier, TotemParticleModule::createTotemParticles).add(totemParticle);
            }

            for (Entry<Identifier, List<TotemParticle>> entry : totemParticlesMap.entrySet()) {
                RenderSystem.setShaderTexture(0, entry.getKey());
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

                for (TotemParticle totemParticle : entry.getValue()) {
                    this.drawTotemParticle(buffer, matrices, totemParticle, pos, deg, pitch, tickDelta, var8);
                }

                BuiltBuffer endNullable = buffer.endNullable();
                if (endNullable != null) {
                    BufferRenderer.drawWithGlobalProgram(endNullable);
                }
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private int withAlpha(int var1, float var2) {
        int var3 = MathHelper.clamp(Math.round(var2 * 255.0F), 0, 255);
        return var3 << 24 | var1 & 16777215;
    }

    private Identifier computeIdentifier(String text) {
        String text2 = text;
        byte var3 = -1;
        switch (text2.hashCode()) {
            case -1450821812:
                if (text2.equals("Rhombus")) {
                    var3 = 5;
                }
                break;
            case 2587250:
                if (text2.equals("Star")) {
                    var3 = 0;
                }
                break;
            case 64280035:
                if (text2.equals("Bloom")) {
                    var3 = 2;
                }
                break;
            case 69599270:
                if (text2.equals("Heart")) {
                    var3 = 4;
                }
                break;
            case 80085693:
                if (text2.equals("Spark")) {
                    var3 = 1;
                }
                break;
            case 1973786418:
                if (text2.equals("Snowflake")) {
                    var3 = 3;
                }
        }
        return switch (var3) {
            case 0 -> this.starTexture;
            case 1 -> this.sparkTexture;
            case 2 -> this.bloomTexture;
            case 3 -> this.snowflakeTexture;
            case 4 -> this.heartTexture;
            case 5 -> this.rhombusTexture;
            default -> this.glowTexture;
        };
    }

    private List Cls_481() {
        ArrayList list = new ArrayList();
        if (this.glow.isSelected()) {
            list.add("Glow");
        }

        if (this.star.isSelected()) {
            list.add(
                "Star"
            );
        }

        if (this.spark.isSelected()) {
            list.add("Spark");
        }

        if (this.bloom.isSelected()) {
            list.add("Bloom");
        }

        if (this.snowflake.isSelected()) {
            list.add("Snowflake");
        }

        if (this.heart.isSelected()) {
            list.add("Heart");
        }

        if (this.rhombus.isSelected()) {
            list.add("Rhombus");
        }

        return list.isEmpty() ? List.of("Glow") : list;
    }

    private void id_1705(EntityStatusS2CPacket packet) {
        if (mc.world != null) {
            Entity entity = packet.getEntity(mc.world);
            if (entity != null) {
                this.id_1694(entity);
            }
        }
    }
}
