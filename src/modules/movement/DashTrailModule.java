package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack.Entry;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "DashTrail", category = ModuleCategory.MOVEMENT, desc = "Vega dash cubic trail")
public class DashTrailModule extends ModuleBase {
    private static int[] id_0068 = new int[0];
    private static DashTrailModule instance;
    public final BooleanSetting self = new BooleanSetting(this, "Self").defaultValue(true);
    public final BooleanSetting players = new BooleanSetting(this, "Players").defaultValue(false);
    public final BooleanSetting friends = new BooleanSetting(this, "Friends").defaultValue(true);
    public final ModeSetting colorMode = new ModeSetting(this, "ColorMode");
    private final ModeOption randomPalette = new ModeOption(this.colorMode, "RandomPalette");
    private final ModeOption custom = new ModeOption(this.colorMode, "Custom");
    private final ModeOption client = new ModeOption(this.colorMode, "Client");
    private final ModeOption rainbow = new ModeOption(this.colorMode, "Rainbow");
    public final ColorSetting pickColor = new ColorSetting(this, "PickColor")
        .defaultColor(
            new ClientColor(
                170.0F,
                40.0F,
                255.0F,
                255.0F
            )
        );
    public final SliderSetting maxDistToEntity = new SliderSetting(this, "MaxDistToEntity")
        .min(15.0F)
        .max(100.0F)
        .step(1.0F)
        .defaultValue(25.0F);
    public final BooleanSetting motionsSmoothing = new BooleanSetting(this, "MotionsSmoothing").defaultValue(false);
    public final BooleanSetting dashSegments = new BooleanSetting(this, "DashSegments").defaultValue(false);
    public final BooleanSetting dashDots = new BooleanSetting(this, "DashDots").defaultValue(true);
    public final BooleanSetting lighting = new BooleanSetting(this, "Lighting").defaultValue(true);
    public final SliderSetting dashLength = new SliderSetting(this, "DashLength")
        .min(0.5F)
        .max(1.5F)
        .step(0.05F)
        .defaultValue(0.75F);
    public final ModeSetting textureMode = new ModeSetting(this, "Texture Mode");
    private final ModeOption mixed = new ModeOption(this.textureMode, "Mixed");
    private final ModeOption animated = new ModeOption(this.textureMode, "Animated");
    private final ModeOption staticValue = new ModeOption(this.textureMode, "Static");
    public final BooleanSetting firstPersonSelf = new BooleanSetting(this, "First Person Self").defaultValue(true);
    public final BooleanSetting throughWalls = new BooleanSetting(this, "Through Walls").defaultValue(false);
    public final SliderSetting dashSize = new SliderSetting(this, "Dash Size")
        .min(0.25F)
        .max(2.5F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting bloomSize = new SliderSetting(this, "Bloom Size")
        .min(0.25F)
        .max(3.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting alpha = new SliderSetting(this, "Alpha")
        .min(0.1F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting sparkAmount = new SliderSetting(this, "Spark Amount")
        .min(0.25F)
        .max(4.0F)
        .step(0.25F)
        .defaultValue(1.0F);
    public final SliderSetting dotSize = new SliderSetting(this, "Dot Size")
        .min(0.01F)
        .max(0.12F)
        .step(0.005F)
        .defaultValue(0.035F);
    public final SliderSetting segmentWidth = new SliderSetting(this, "Segment Width")
        .min(0.5F)
        .max(4.0F)
        .step(0.25F)
        .defaultValue(1.0F);
    public final SliderSetting spawnMultiplier = new SliderSetting(this, "Spawn Multiplier")
        .min(0.25F)
        .max(3.0F)
        .step(0.25F)
        .defaultValue(1.0F);
    public final SliderSetting minSpeed = new SliderSetting(this, "Min Speed")
        .min(0.03F)
        .max(0.22F)
        .step(0.01F)
        .defaultValue(0.08F);
    public final SliderSetting maxCubics = new SliderSetting(this, "Max Cubics")
        .min(60.0F)
        .max(900.0F)
        .step(20.0F)
        .defaultValue(420.0F);
    public final List<DashTrailTexture> dashTrailTextures = new ArrayList<>();
    private final List<List<DashTrailTexture>> dashTrailTextureses = new ArrayList<>();
    private final List<DashTrailEmitter> dashTrailEmitters = new ArrayList<>(900);
    private final List list = new ArrayList(900);
    private final Map<Integer, Object> map = new HashMap<>();
    private final Set set = new HashSet();
    public final Random random = new Random(1234567891L);
    private final DashTrailTexture dashbloomsampleTexture = new DashTrailTexture(Identifier.of("minecraft", "vegaline/modules/dashtrail/dashbloomsample.png"));
    private final EventListener<WorldChangeEvent> worldChangeListener = this::onWorldChange;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_6360 = 1750852176;
    private static final int id_1771 = -1495538739;

    public DashTrailModule() {
        instance = this;
        this.id_11285();
    }

    @Override
    public void onEnable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.dashTrailEmitters.clear();
        this.list.clear();
        this.map.clear();
        this.set.clear();
    }

    @Override
    public void onDisable() {
        this.dashTrailEmitters.clear();
        this.list.clear();
        this.map.clear();
        this.set.clear();
    }

    private int id_2931() {
        return (int)((550 + this.random.nextInt(300)) * this.dashLength.getValue());
    }

    private void render(MatrixStack matrices, float tickDelta) {
        if (!this.dashTrailEmitters.isEmpty() && mc.gameRenderer != null) {
            List list = this.getVisibleEmitters();
            if (!list.isEmpty()) {
                Camera camera = mc.gameRenderer.getCamera();
                Vec3d pos = camera.getPos();
                this.beginRendering(false);
                if (this.dashDots.isEnabled()) {
                    this.id_6784(matrices, camera, pos, list, tickDelta);
                }

                if (this.dashSegments.isEnabled()) {
                    this.drawDashTrailEmitters(matrices, pos, list, tickDelta);
                }

                this.endRendering();
                this.beginRendering(true);
                this.id_11288(matrices, camera, pos, list, tickDelta);
                this.drawCamera(matrices, camera, pos, list, tickDelta);
                this.endRendering();
            }
        }
    }

    private void onWorldChange(WorldChangeEvent event) {
        this.id_11290();
    }

    private void render(BufferBuilder buffer, boolean var2) {
        BuiltBuffer endNullable = buffer.endNullable();
        if (var2 && endNullable != null) {
            BufferRenderer.drawWithGlobalProgram(endNullable);
        }
    }

    private void trimEmitters() {
        int maxCubics = 0;
        int var2 = 0;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        maxCubics = Math.max(1, Math.round(this.maxCubics.getValue()));
        var2 = this.dashTrailEmitters.size() - maxCubics;
        if (var2 > 0) {
            this.dashTrailEmitters.subList(0, var2).clear();
        }
    }

    public int id_5729() {
        String name = this.colorMode.getSelected().getName();
        byte var2 = -1;
        switch (name.hashCode()) {
            case -1656737386:
                if (name.equals("Rainbow")) {
                    var2 = 2;
                }
                break;
            case 2021122027:
                if (name.equals("Client")) {
                    var2 = 0;
                }
                break;
            case 2029746065:
                if (name.equals("Custom")) {
                    var2 = 1;
                }
        }

        switch (var2) {
            case 0:
                return ThemeColorUtil.getCycledColor(this.random.nextInt(360)).getRGB();
            case 1:
                return this.pickColor.getColor().toArgb();
            case 2:
                return Color.getHSBColor(
                        (float)(System.currentTimeMillis() % 1000L) / 1000.0F,
                        0.8F,
                        1.0F
                    )
                    .getRGB();
            default:
                return Color.getHSBColor(this.random.nextInt(255) / 255.0F, 1.0F, 1.0F).getRGB();
        }
    }

    private void beginRendering(boolean var1) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, var1 ? DstFactor.ONE : DstFactor.ONE_MINUS_SRC_ALPHA);
        RenderSystem.disableCull();
        if (this.throughWalls.isEnabled()) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.depthMask(false);
    }

    private void id_0595(PlayerEntity p, Vec3d a, Vec3d b) {
        double var4 = b.x - a.x;
        double var6 = b.y - a.y;
        double var8 = b.z - a.z;
        double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
        double var12 = Math.sqrt(var4 * var4 + var8 * var8);
        double minSpeed = Math.max(0.001, this.minSpeed.getValue());
        if (!(var12 < minSpeed)) {
            boolean var16 = this.dashSegments.isEnabled() || this.dashDots.isEnabled();
            int var17 = MathHelper.clamp((int)(var10 / 0.08 * this.spawnMultiplier.getValue()), 1, 16);

            for (int i = 0; i < var17; i++) {
                DashTrailParticle dashTrailParticle = new DashTrailParticle(
                    this, p, a, b, 0.04F, new DashTrailState(this), (float)i / var17, this.id_2931()
                );
                this.dashTrailEmitters.add(new DashTrailEmitter(this, dashTrailParticle, var16));
            }

            this.trimEmitters();
        }
    }

    private float easeInOutQuad(float value) {
        value = MathHelper.clamp(value, 0.0F, 1.0F);
        return value < 0.5F ? 2.0F * value * value : 1.0F - (float)Math.pow(-2.0F * value + 2.0F, 2.0) / 2.0F;
    }

    private void onRender3D(Render3DEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.render(event.getMatrices(), event.getTickDelta());
    }

    private void id_11285() {
        this.dashTrailTextures.clear();
        this.dashTrailTextureses.clear();

        for (int i = 1; i <= 21; i++) {
            this.dashTrailTextures.add(new DashTrailTexture(Identifier.of("minecraft", "vegaline/modules/dashtrail/dashcubics/dashcubic" + i + ".png")));
        }

        for (int i = 1; i <= id_0068.length; i++) {
            ArrayList list = new ArrayList();

            for (int j = 1; j <= id_0068[i - 1]; j++) {
                list.add(new DashTrailTexture(Identifier.of("minecraft", "vegaline/modules/dashtrail/dashcubics/group_dashs/group" + i + "/dashcubic" + j + ".png")));
            }

            this.dashTrailTextureses.add(list);
        }
    }

    private void id_11290() {
        if (mc.world != null && mc.player != null) {
            if (!this.id_11298()) {
                this.dashTrailEmitters.clear();
                this.list.clear();
                this.map.clear();
                this.set.clear();
            } else {
                this.set.clear();

                for (PlayerEntity entity : mc.world.getPlayers()) {
                    if (this.id_11299(entity)) {
                        int id = entity.getId();
                        Vec3d pos = entity.getPos();
                        Vec3d position = (Vec3d)this.map.get(id);
                        if (position == null) {
                            position = new Vec3d(entity.prevX, entity.prevY, entity.prevZ);
                        }

                        this.id_0595(entity, position, pos);
                        this.map.put(id, pos);
                        this.set.add(id);
                    }
                }

                this.map.keySet().removeIf(this::id_11300);
                this.id_11301();
            }
        } else {
            this.dashTrailEmitters.clear();
            this.list.clear();
            this.map.clear();
            this.set.clear();
        }
    }

    private boolean id_11300(Integer var1) {
        return !this.set.contains(var1);
    }

    private void id_11301() {
        for (DashTrailEmitter dashTrailEmitter : this.dashTrailEmitters) {
            if (dashTrailEmitter.getProgress() >= 1.0F) {
                dashTrailEmitter.id_3959 = 0.0F;
            }

            dashTrailEmitter.id_5738();
        }

        this.dashTrailEmitters.removeIf(DashTrailModule::id_11302);
        List list = this.getVisibleEmitters();
        int var6 = this.motionsSmoothing.isEnabled() ? list.size() : -1;

        for (int i = 0; i < list.size(); i++) {
            DashTrailEmitter dashTrailEmitter = i + 1 < var6 ? (DashTrailEmitter)list.get(i + 1) : null;
            ((DashTrailEmitter)list.get(i)).id_5739(dashTrailEmitter);
        }

        this.trimEmitters();
    }

    private static boolean id_11302(DashTrailEmitter dashTrailEmitter) {
        return dashTrailEmitter.getProgress() >= 1.0F && dashTrailEmitter.id_3959 == 0.0F && dashTrailEmitter.id_5726 < 0.02F;
    }

    private boolean Cls_281(BufferBuilder buffer, MatrixStack matrices, Camera camera, Vec3d vec, DashTrailEmitter dashTrailEmitter, DashTrailTexture texture, float delta) {
        float value = dashTrailEmitter.id_5726 * this.alpha.getValue();
        if (value <= 0.01F) {
            return false;
        }

        float var9 = 0.033F * value * this.dashSize.getValue();
        float var10 = texture.getWidth() * var9;
        float var11 = texture.getHeight() * var9;
        int var12 = this.withAlpha(this.scaleBrightness(this.interpolateColor(dashTrailEmitter.id_5723, -1, 0.4F), 0.55F + 0.45F * value), value);
        matrices.push();
        Vec3d position = dashTrailEmitter.createPosition(delta).subtract(vec);
        matrices.translate(position.x, position.y, position.z);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-dashTrailEmitter.id_3378));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(dashTrailEmitter.id_1691));
        matrices.scale(-0.1F, -0.1F, 0.1F);
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        this.addQuad(buffer, positionMatrix, -var10 / 2.0F, -var11 / 2.0F, var10 / 2.0F, var11 / 2.0F, var12);
        matrices.pop();
        return true;
    }

    private Vector3f computeVector3f(Vec3d position, Vec3d position2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            float var3 = (float)(position2.x - position.x);
            float var4 = (float)(position2.y - position.y);
            float var5 = (float)(position2.z - position.z);
            float var6 = MathHelper.sqrt(var3 * var3 + var4 * var4 + var5 * var5);
            return var6 <= 1.0E-4F ? new Vector3f(0.0F, 1.0F, 0.0F) : new Vector3f(var3 / var6, var4 / var6, var5 / var6);
        }
    }

    private void drawDashTrailEmitters(MatrixStack matrices, Vec3d vec, List<DashTrailEmitter> dashTrailEmitters, float tickDelta) {
        RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
        RenderSystem.lineWidth(this.segmentWidth.getValue());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.LINES, VertexFormats.LINES);
        boolean var6 = false;

        for (DashTrailEmitter dashTrailEmitter : dashTrailEmitters) {
            Vec3d position = dashTrailEmitter.createPosition(tickDelta);

            for (DashSpark dashSpark : dashTrailEmitter.list) {
                Vec3d vec2 = dashSpark.createPosition(tickDelta);
                float var13 = this.easeInOutQuad((float)(dashSpark.getRemainingLife() * dashTrailEmitter.id_5726)) * this.alpha.getValue();
                int var14 = this.withAlpha(this.interpolateColor(dashTrailEmitter.id_5723, -1, 1.0F - var13), var13 / 3.0F);
                this.addLine(matrices, buffer, position.add(vec2).subtract(vec), position.subtract(vec2).subtract(vec), var14);
                var6 = true;
            }
        }

        this.render(buffer, var6);
        RenderSystem.lineWidth(1.0F);
    }

    private int withAlpha(int var1, float value) {
        int var3 = MathHelper.clamp(Math.round(MathHelper.clamp(value, 0.0F, 1.0F) * 255.0F), 0, 255);
        return var3 << 24 | var1 & 16777215;
    }

    private void addQuad(BufferBuilder buffer, Matrix4f matrix, float x, float y, float x2, float y2, int var7) {
        int red = var7 >> 16 & 0xFF;
        int green = var7 >> 8 & 0xFF;
        int blue = var7 & 0xFF;
        int alpha = var7 >> 24 & 0xFF;
        buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y2, 0.0F).texture(0.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, 0.0F).texture(1.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y, 0.0F).texture(1.0F, 0.0F).color(red, green, blue, alpha);
    }

    private void drawCamera(MatrixStack matrices, Camera camera, Vec3d vec, List<DashTrailEmitter> dashTrailEmitters, float delta) {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, this.dashbloomsampleTexture.getIdentifier());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        boolean var7 = false;

        for (DashTrailEmitter dashTrailEmitter : dashTrailEmitters) {
            var7 |= this.ChestStealerModule(buffer, matrices, camera, vec, dashTrailEmitter, delta);
        }

        this.render(buffer, var7);
    }

    private void drawCamera(BufferBuilder buffer, MatrixStack matrices, Vec3d position, Camera camera, float y, int var6) {
        matrices.push();
        matrices.translate(position.x, position.y, position.z);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - camera.getYaw()));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-camera.getPitch()));
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        int red = var6 >> 16 & 0xFF;
        int green = var6 >> 8 & 0xFF;
        int blue = var6 & 0xFF;
        int alpha = var6 >> 24 & 0xFF;
        buffer.vertex(matrix, -y, -y, 0.0F).texture(0.0F, 0.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, -y, y, 0.0F).texture(0.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, y, y, 0.0F).texture(1.0F, 1.0F).color(red, green, blue, alpha);
        buffer.vertex(matrix, y, -y, 0.0F).texture(1.0F, 0.0F).color(red, green, blue, alpha);
        matrices.pop();
    }

    private void id_11288(MatrixStack matrices, Camera camera, Vec3d vec, List<DashTrailEmitter> dashTrailEmitters, float delta) {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        Identifier id = null;
        BufferBuilder buffer = null;
        boolean var8 = false;

        for (DashTrailEmitter dashTrailEmitter : dashTrailEmitters) {
            DashTrailTexture texture = dashTrailEmitter.dashTrailParticle.holder.getTexture();
            if (texture != null) {
                if (!texture.getIdentifier().equals(id)) {
                    if (var8 && buffer != null) {
                        this.render(buffer, var8);
                    }

                    id = texture.getIdentifier();
                    RenderSystem.setShaderTexture(0, id);
                    buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                    var8 = false;
                }

                var8 |= this.Cls_281(buffer, matrices, camera, vec, dashTrailEmitter, texture, delta);
            }
        }

        if (buffer != null) {
            this.render(buffer, var8);
        }
    }

    private List getVisibleEmitters() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.list.clear();

        for (DashTrailEmitter dashTrailEmitter : this.dashTrailEmitters) {
            if (dashTrailEmitter != null && dashTrailEmitter.id_5726 > 0.05F) {
                this.list.add(dashTrailEmitter);
            }
        }

        return this.list;
    }

    private boolean ChestStealerModule(BufferBuilder buffer, MatrixStack matrices, Camera camera, Vec3d vec, DashTrailEmitter dashTrailEmitter, float delta) {
        DashTrailTexture texture = dashTrailEmitter.dashTrailParticle.holder.getTexture();
        if (texture == null) {
            return false;
        }

        float var8 = dashTrailEmitter.id_5726 * this.alpha.getValue();
        if (var8 <= 0.01F) {
            return false;
        }

        float var9 = 0.033F * var8 * this.dashSize.getValue();
        float var10 = texture.getWidth() * var9;
        float var11 = texture.getHeight() * var9;
        float var12 = (float)Math.sqrt(var10 * var10 + var11 * var11) * this.bloomSize.getValue();
        float var13 = MathHelper.clamp(1.0F - dashTrailEmitter.getProgress(), 0.0F, 1.0F);
        int var14 = this.interpolateColor(dashTrailEmitter.id_5723, -1, 0.15F);
        matrices.push();
        Vec3d position = dashTrailEmitter.createPosition(delta).subtract(vec);
        matrices.translate(position.x, position.y, position.z);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-camera.getYaw()));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
        matrices.scale(-0.1F, -0.1F, 0.1F);
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        float x = var12 / 1.75F;
        this.addQuad(buffer, positionMatrix, -x, -x, x, x, this.withAlpha(var14, 0.21568628F * var8));
        if (this.lighting.isEnabled()) {
            float var18 = var8;
            float var19 = var12 * (1.0F + 6.0F * var13 * var18);
            int var20 = this.withAlpha(this.scaleBrightness(var14, var18 / 4.0F), 0.3529412F * var18);
            this.addQuad(buffer, positionMatrix, -var19 / 2.0F, -var19 / 2.0F, var19 / 2.0F, var19 / 2.0F, var20);
        }

        matrices.pop();
        return true;
    }

    private void id_6784(MatrixStack matrices, Camera camera, Vec3d vec, List<DashTrailEmitter> dashTrailEmitters, float tickDelta) {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, this.dashbloomsampleTexture.getIdentifier());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        boolean var7 = false;

        for (DashTrailEmitter dashTrailEmitter : dashTrailEmitters) {
            Vec3d position = dashTrailEmitter.createPosition(tickDelta);

            for (DashSpark dashSpark : dashTrailEmitter.list) {
                Vec3d vec2 = dashSpark.createPosition(tickDelta);
                float value = this.easeInOutQuad((float)(dashSpark.getRemainingLife() * dashTrailEmitter.id_5726)) * this.alpha.getValue();
                int var15 = this.withAlpha(this.interpolateColor(dashTrailEmitter.id_5723, -1, value), value / 1.33333F);
                this.drawCamera(buffer, matrices, position.add(vec2).subtract(vec), camera, this.dotSize.getValue(), var15);
                this.drawCamera(buffer, matrices, position.subtract(vec2).subtract(vec), camera, this.dotSize.getValue(), var15);
                var7 = true;
            }
        }

        this.render(buffer, var7);
    }

    private int interpolateColor(int var1, int var2, float value) {
        value = MathHelper.clamp(value, 0.0F, 1.0F);
        float var4 = 1.0F - value;
        int var5 = MathHelper.clamp(
            Math.round(
                (var1 >> 16 & 255) * var4 + (var2 >> 16 & 255) * value
            ),
            0,
            255
        );
        int var6 = MathHelper.clamp(Math.round(
                (var1 >> 8 & 255) * var4 + (var2 >> 8 & 255) * value
            ), 0, 255);
        int var7 = MathHelper.clamp(
            Math.round((var1 & 255) * var4 + (var2 & 255) * value), 0, 255
        );
        int var8 = MathHelper.clamp(Math.round(
                (var1 >> 24 & 255) * var4
                    + (var2 >> 24 & 255) * value
            ), 0, 255);
        return var8 << 24 | var5 << 16 | var6 << 8 | var7;
    }

    private void addLine(MatrixStack matrices, VertexConsumer consumer, Vec3d position, Vec3d position2, int var5) {
        Entry matrix2 = matrices.peek();
        Matrix4f matrix = matrix2.getPositionMatrix();
        Vector3f vector3f = this.computeVector3f(position, position2);
        int red = var5 >> 16 & 0xFF;
        int green = var5 >> 8 & 0xFF;
        int blue = var5 & 0xFF;
        int alpha = var5 >> 24 & 0xFF;
        consumer.vertex(matrix, (float)position.x, (float)position.y, (float)position.z)
            .color(red, green, blue, alpha)
            .normal(matrix2, vector3f.x(), vector3f.y(), vector3f.z());
        consumer.vertex(matrix, (float)position2.x, (float)position2.y, (float)position2.z)
            .color(red, green, blue, alpha)
            .normal(matrix2, vector3f.x(), vector3f.y(), vector3f.z());
    }

    private int scaleBrightness(int var1, float value) {
        value = MathHelper.clamp(value, 0.0F, 1.0F);
        int var3 = MathHelper.clamp(
            Math.round((var1 >> 16 & 255) * value), 0, 255
        );
        int var4 = MathHelper.clamp(
            Math.round((var1 >> 8 & 255) * value), 0, 255
        );
        int var5 = MathHelper.clamp(
            Math.round((var1 & 255) * value), 0, 255
        );
        int var12 = var1 & (-16777216) | var3 << 16 | var4 << 8 | var5;
        if (LauncherSession.getStateCode() == 0) {
            var12 ^= 47640;
        }

        return var12;
    }

    private void endRendering() {
        RenderSystem.depthMask(true);
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.lineWidth(1.0F);
    }

    private boolean id_11299(PlayerEntity entity) {
        if (entity == null || !entity.isAlive() || entity.isInvisible()) {
            return false;
        } else if (entity == mc.player) {
            return this.self.isEnabled() && (this.firstPersonSelf.isEnabled() || mc.options.getPerspective() != Perspective.FIRST_PERSON);
        } else if (mc.player != null && !(mc.player.distanceTo(entity) > this.maxDistToEntity.getValue())) {
            boolean friend = Moondlc.getInstance().getFriendManager().isFriend(entity.getName().getString());
            return friend && this.friends.isEnabled() || !friend && this.players.isEnabled();
        } else {
            return false;
        }
    }

    private boolean id_11298() {
        return this.self.isEnabled() || this.players.isEnabled() || this.friends.isEnabled();
    }

    private DashTrailTexture getDashTrailTexture() {
        DashTrailTexture dashTrailTextures = null;

        if (this.dashTrailTextures.isEmpty()) {
            dashTrailTextures = null;
        } else {
            dashTrailTextures = (DashTrailTexture)this.dashTrailTextures.get(this.random.nextInt(this.dashTrailTextures.size()));
        }

        return dashTrailTextures;
    }

    private List getDashTrailTextureses() {
        List dashTrailTextureses = null;

        if (this.dashTrailTextureses.isEmpty()) {
            dashTrailTextureses = List.of();
        } else {
            dashTrailTextureses = (List)this.dashTrailTextureses.get(this.random.nextInt(this.dashTrailTextureses.size()));
        }

        return dashTrailTextureses;
    }

    private boolean id_2636() {
        String name = this.textureMode.getSelected().getName();
        byte var2 = -1;
        switch (name.hashCode()) {
            case -1808614770:
                if (name.equals("Static")) {
                    var2 = 1;
                }
                break;
            case -730559037:
                if (name.equals("Animated")) {
                    var2 = 0;
                }
        }

        switch (var2) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return this.random.nextInt(100) > 40;
        }
    }

    public static DashTrailModule getInstance() {
        return instance;
    }

    private double randomBetween(double var1, double var3) {
        return var1 + this.random.nextDouble() * (var3 - var1);
    }

    public float id_5751(float var1, float var2) {
        return Math.abs(MathHelper.wrapDegrees(var1 - var2));
    }

    public float id_5749(double var1, double var3) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        float var5 = (float)Math.toDegrees(Math.atan2(var3, var1) - 90.0);
        return var5 < 0.0F ? var5 + 360.0F : var5;
    }
}
