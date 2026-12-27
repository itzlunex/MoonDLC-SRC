package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.lwjgl.opengl.GL30;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Trails", category = ModuleCategory.RENDER, desc = "Draws particle and ribbon trails")
public class TrailsModule extends ModuleBase {
    private static final List<String> STRINGS = List.of();
    private static List list = new java.util.concurrent.CopyOnWriteArrayList<>();
    public static ShaderProgramHandle blurShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("ribbon/blur"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey programKey = blurShader.programKey;
    public static ShaderProgramHandle chromaShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("ribbon/chroma"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey programKey2 = chromaShader.programKey;
    public static ShaderProgramHandle mirrorShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("ribbon/mirror"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey programKey3 = mirrorShader.programKey;
    private static TrailsModule instance;
    private final BooleanSetting particles = new BooleanSetting(this, "Particles").defaultValue(true);
    private final BooleanSetting ribbon = new BooleanSetting(this, "Ribbon").defaultValue(false);
    private final BooleanSetting targetSelf = new BooleanSetting(this, "Target Self", this::Cls_084).defaultValue(true);
    private final BooleanSetting targetFriends = new BooleanSetting(this, "Target Friends", this::id_0562).defaultValue(true);
    private final BooleanSetting targetPlayers = new BooleanSetting(this, "Target Players", this::id_0564).defaultValue(false);
    private final BooleanSetting onlySelf = new BooleanSetting(this, "Only Self", this::id_0566).defaultValue(false);
    private final BooleanSetting inFirstPerson = new BooleanSetting(this, "In First Person", this::id_0568).defaultValue(true);
    private final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    private final ModeOption client = new ModeOption(this.colorMode, "Client");
    private final ModeOption rainbow = new ModeOption(this.colorMode, "Rainbow");
    private final ModeOption custom = new ModeOption(this.colorMode, "Custom");
    private final ColorSetting customColor = new ColorSetting(this, "Custom Color", this::id_0574)
        .defaultColor(
            new ClientColor(
                151.0F,
                71.0F,
                255.0F
            )
        );
    private final MultiSelectSetting particleTypes = new MultiSelectSetting(this, "Particle Types", this::id_0575).id_0528(true);
    private final MultiSelectOption glow = new MultiSelectOption(this.particleTypes, "Glow").select();
    private final MultiSelectOption star = new MultiSelectOption(this.particleTypes, "Star");
    private final MultiSelectOption spark = new MultiSelectOption(this.particleTypes, "Spark");
    private final MultiSelectOption bloom = new MultiSelectOption(this.particleTypes, "Bloom");
    private final MultiSelectOption snowflake = new MultiSelectOption(this.particleTypes, "Snowflake");
    private final MultiSelectOption heart = new MultiSelectOption(this.particleTypes, "Heart");
    private final MultiSelectOption rhombus = new MultiSelectOption(this.particleTypes, "Rhombus");
    private final BooleanSetting physics = new BooleanSetting(this, "Physics", this::id_0585).defaultValue(true);
    private final SliderSetting length = new SliderSetting(this, "Length", this::id_0587)
        .min(500.0F)
        .max(3000.0F)
        .step(100.0F)
        .defaultValue(1500.0F);
    private final SliderSetting size = new SliderSetting(this, "Size", this::id_0589)
        .min(0.05F)
        .max(0.5F)
        .step(0.01F)
        .defaultValue(0.2F);
    private final SliderSetting fadeTime = new SliderSetting(this, "Fade Time", this::id_0591)
        .min(100.0F)
        .max(1000.0F)
        .step(50.0F)
        .defaultValue(250.0F);
    private final SliderSetting amount = new SliderSetting(this, "Amount", this::id_0593)
        .min(1.0F)
        .max(5.0F)
        .step(1.0F)
        .defaultValue(1.0F);
    private final ModeSetting ribbonStyle = new ModeSetting(this, "Ribbon Style", this::id_0594);
    private final ModeOption classic = new ModeOption(this.ribbonStyle, "Classic");
    private final ModeOption blur = new ModeOption(this.ribbonStyle, "Blur");
    private final ModeOption chroma = new ModeOption(this.ribbonStyle, "Chroma");
    private final ModeOption pulse = new ModeOption(this.ribbonStyle, "Pulse");
    private final ModeOption mirror = new ModeOption(this.ribbonStyle, "Mirror");
    private final SliderSetting ribbonLength = new SliderSetting(this, "Ribbon Length", this::id_0601)
        .min(0.5F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(2.5F);
    private final SliderSetting ribbonFadeIn = new SliderSetting(this, "Ribbon Fade In", this::Cls_400)
        .min(0.0F)
        .max(500.0F)
        .step(10.0F)
        .defaultValue(180.0F);
    private final SliderSetting ribbonSoftness = new SliderSetting(this, "Ribbon Softness", this::id_0604)
        .min(0.1F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.65F);
    private final ModeSetting colorStyle = new ModeSetting(this, "Color Style", this::id_0606);
    private final ModeOption classicOption = new ModeOption(this.colorStyle, "Classic");
    private final ModeOption down = new ModeOption(this.colorStyle, "Down");
    private final SliderSetting colorOpacity = new SliderSetting(this, "Color Opacity", this::id_0610)
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.5F);
    private final Identifier glowTexture = Identifier.of("moondlc", "images/particles/glow.png");
    private final Identifier starTexture = Identifier.of("moondlc", "images/particles/star.png");
    private final Identifier sparkTexture = Identifier.of("moondlc", "images/particles/spark.png");
    private final Identifier bloomTexture = Identifier.of("moondlc", "images/particles/bloom.png");
    private final Identifier snowflakeTexture = Identifier.of("moondlc", "images/particles/snowflake.png");
    private final Identifier heartTexture = Identifier.of("moondlc", "images/particles/heart.png");
    private final Identifier rhombusTexture = Identifier.of("moondlc", "images/particles/rhombus.png");
    private final List<WorldTextParticle> worldTextParticles = new ArrayList<>(360);
    private final Map<Integer, List<TrailPoint>> trailPointsMap = new HashMap<>();
    private final Map map = new HashMap();
    private final List list2;
    private final Matrix4f matrix;
    private final Quaternionf quaternionf;
    private final Quaternionf quaternionf2;
    private final Random random;
    private Framebuffer simpleFramebuffer;
    private int id_0622;
    private final EventListener<TickEvent> tickListener;
    private final EventListener<Render3DEvent> render3DListener;
    private static final int id_0624 = -549360843;
    private static final int id_0625 = 1104185596;

    public TrailsModule() {
        this.list2 = new ArrayList(STRINGS.size());
        this.matrix = new Matrix4f();
        this.quaternionf = new Quaternionf();
        this.quaternionf2 = new Quaternionf();
        this.random = new Random();
        this.id_0622 = 0;
        this.tickListener = this::onTick;
        this.render3DListener = this::onRender3D;
        instance = this;
    }

    @Override
    public void onEnable() {
        this.worldTextParticles.clear();
        this.trailPointsMap.clear();
        this.map.clear();
        this.id_0622 = 0;
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.worldTextParticles.clear();
        this.trailPointsMap.clear();
        this.map.clear();
        if (this.simpleFramebuffer != null) {
            this.simpleFramebuffer.delete();
            this.simpleFramebuffer = null;
        }
    }

    private static boolean id_0630(long now, long var2, TrailPoint trailPoint) {
        return now - trailPoint.lastTime > var2;
    }

    private double id_0632(TrailPoint map2, int id, long now, float var5) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return Math.abs(var5) <= 1.0E-4F
                ? 0.0
                : Math.sin(
                        (now + map2.lastTime * 2L + id * 97L)
                            / 145.0
                    )
                    * var5;
        }
    }

    private boolean shouldTrail(Entity entity) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else if (!(entity instanceof PlayerEntity player && entity.isAlive() && !entity.isInvisible())) {
            return false;
        } else {
            if (entity == mc.player) {
                return this.targetSelf.isEnabled();
            }

            boolean friend = Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString());
            return friend ? this.targetFriends.isEnabled() : this.targetPlayers.isEnabled();
        }
    }

    private boolean id_0610() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.ribbon.isEnabled() || this.ribbonStyle.getSelected() != this.blur && this.ribbonStyle.getSelected() != this.mirror;
        }
    }

    private void updateSimpleFramebuffer() {
        int width = 0;
        int height = 0;

        block1: {
            width = mc.getWindow().getFramebufferWidth();
            height = mc.getWindow().getFramebufferHeight();
            if (this.simpleFramebuffer == null) {
                this.simpleFramebuffer = new SimpleFramebuffer(width, height, false);
            } else {
                if (this.simpleFramebuffer.textureWidth == width) {
                    if (this.simpleFramebuffer.textureHeight == height) {
                        break block1;
                    }
                }

                this.simpleFramebuffer.resize(width, height);
            }
        }
    }

    private boolean Cls_400() {
        return !this.ribbon.isEnabled();
    }

    private void id_0647(MatrixStack matrices, float delta) {
        if (!this.trailPointsMap.isEmpty()) {
            WorldToScreen.begin();

            try {
                this.id_0649(delta);
                Vec3d pos = mc.getEntityRenderDispatcher().camera.getPos();
                Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
                long now = System.currentTimeMillis();
                long var7 = Math.round(this.ribbonLength.getValue() * 1000.0F);
                float ribbonSoftness = this.ribbonSoftness.getValue();
                RenderSystem.enableBlend();
                RenderSystem.disableCull();
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.defaultBlendFunc();
                RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
                if (this.ribbonStyle.getSelected() == this.blur) {
                    RenderSystem.disableDepthTest();
                    this.Cls_545();
                    this.id_0650(positionMatrix, pos, now, var7, 0.0F, 1.0F, 0.0F, -0.06F * ribbonSoftness, 0.0F, 0.6F, TrailSlashStyle.id_0651);
                    this.id_0650(positionMatrix, pos, now, var7, 0.0F, 1.0F, 0.0F, 0.06F * ribbonSoftness, 0.0F, 0.6F, TrailSlashStyle.id_0651);
                    this.id_0650(positionMatrix, pos, now, var7, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.95F, TrailSlashStyle.id_0651);
                    RenderSystem.enableDepthTest();
                } else if (this.ribbonStyle.getSelected() == this.chroma) {
                    this.Cls_545();
                    this.id_0650(positionMatrix, pos, now, var7, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.88F, TrailSlashStyle.id_0652);
                } else if (this.ribbonStyle.getSelected() == this.mirror) {
                    this.Cls_545();
                    this.id_0650(positionMatrix, pos, now, var7, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.92F, TrailSlashStyle.id_0653);
                } else if (this.ribbonStyle.getSelected() == this.pulse) {
                    this.id_0654(positionMatrix, pos, now, var7, -0.1F, 1.2F, 0.0F, 0.18F * ribbonSoftness, 0.14F * ribbonSoftness, false, false, true, 0.0F, 0.115F * ribbonSoftness, TrailRibbonStyle.id_0655);
                    this.id_0654(positionMatrix, pos, now, var7, 0.02F, 0.96F, 0.0F, 0.62F, 0.48F, false, false, true, -0.065F * ribbonSoftness, 0.085F * ribbonSoftness, TrailRibbonStyle.id_0655);
                    this.id_0654(positionMatrix, pos, now, var7, 0.02F, 0.96F, 0.0F, 0.62F, 0.48F, false, false, true, 0.065F * ribbonSoftness, -0.085F * ribbonSoftness, TrailRibbonStyle.id_0655);
                } else {
                    this.id_0654(positionMatrix, pos, now, var7, 0.0F, 1.0F, 0.0F, 0.76F, 0.62F, false, false, false, 0.0F, 0.0F, TrailRibbonStyle.id_0656);
                }

                RenderSystem.depthMask(true);
                RenderSystem.disableBlend();
                RenderSystem.enableCull();
            } finally {
                WorldToScreen.end();
            }
        }
    }

    private Vec3d computePosition(TrailPoint map2, TrailPoint map3) {
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        Vec3d position = null;

        var3 = map3.x - map2.x;
        var5 = map3.z - map2.z;
        var7 = Math.sqrt(var3 * var3 + var5 * var5);
        if (var7 <= 1.0E-4) {
            position = new Vec3d(0.0, 0.0, 0.0);
        } else {
            position = new Vec3d(-var5 / var7, 0.0, var3 / var7);
        }

        return position;
    }

    private boolean id_0566() {
        int var4 = !this.particles.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 15864;
        }

        return var4 != 0;
    }

    private boolean id_0564() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.ribbon.isEnabled();
    }

    private boolean id_0587() {
        int var4 = !this.particles.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 65455;
        }

        return var4 != 0;
    }

    private boolean id_0589() {
        return !this.particles.isEnabled();
    }

    private boolean id_0574() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.colorMode.getSelected() != this.custom;
        }
    }

    private boolean id_0585() {
        return !this.particles.isEnabled();
    }

    private boolean id_0568() {
        return !this.particles.isEnabled() && !this.ribbon.isEnabled();
    }

    private boolean id_0575() {
        return !this.particles.isEnabled();
    }

    private boolean id_0591() {
        return !this.particles.isEnabled();
    }

    private boolean id_0593() {
        int var6 = !this.particles.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 45529;
        }

        return var6 != 0;
    }

    private boolean id_0601() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.ribbon.isEnabled();
    }

    private boolean id_0594() {
        return !this.ribbon.isEnabled();
    }

    private boolean id_0604() {
        int var6 = this.ribbon.isEnabled() && this.ribbonStyle.getSelected() != this.classic ? 0 : 1;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 56273;
        }

        return var6 != 0;
    }

    private boolean id_0606() {
        return !this.ribbon.isEnabled();
    }

    private void onTick(TickEvent event) {
        if (mc.world != null) {
            this.id_0622++;
            if (!this.particles.isEnabled()) {
                this.worldTextParticles.clear();
            } else {
                this.id_0665();
            }

            if (this.ribbon.isEnabled()) {
                this.id_0664();
            } else {
                this.trailPointsMap.clear();
                this.map.clear();
            }

            return;
        }

        this.worldTextParticles.clear();
        this.trailPointsMap.clear();
        this.map.clear();
    }

    private void onRender3D(Render3DEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.particles.isEnabled()) {
            this.addQuad(event.getMatrices());
        }

        if (this.ribbon.isEnabled()) {
            this.id_0647(event.getMatrices(), event.getTickDelta());
        }
    }

    private void id_0665() {
        if (mc.player == null) {
            this.worldTextParticles.clear();
        } else {
            this.worldTextParticles.removeIf(this::Cls_052);
            List list = this.id_0667();

            for (PlayerEntity player : mc.world.getPlayers()) {
                if (player == mc.player || !this.onlySelf.isEnabled()) {
                    double var4 = player.getX() - player.prevX;
                    double var6 = player.getZ() - player.prevZ;
                    boolean var8 = player.getVelocity().horizontalLengthSquared() > 1.0E-5 || var4 * var4 + var6 * var6 > 1.0E-5;
                    if (var8 && isOnGround(player)) {
                        this.id_0669(player, list);
                    }
                }
            }
        }
    }

    private void id_0669(PlayerEntity player, List list) {
        int amount = 0;
        float size = 0.0F;
        float var5 = 0.0F;
        int var6 = 0;
        double x = 0.0;
        double z = 0.0;
        double minY = 0.0;
        double var13 = 0.0;
        double y = 0.0;

        amount = (int)this.amount.getValue();
        size = this.size.getValue();
        var5 = size + 0.02F;
        var6 = 0;
        while (!(var6 >= amount)) {
            x = player.getX()
                + this.randomBetween(-0.4F, 0.4F);
            z = player.getZ() + this.randomBetween(-0.4F, 0.4F);
            minY = id_0671(x, player.getBoundingBox().minY + 0.2, z, 5);
            if (Double.isNaN(minY)) {
                minY = player.getBoundingBox().minY;
            }

            var13 = minY - player.getY() + var5;
            y = player.getY() + var13 + this.randomBetween(0.0F, 0.05F);
            String text = (String)list.get(this.random.nextInt(list.size()));
            this.worldTextParticles.add(new WorldTextParticle(x, y, z, this.worldTextParticles.size(), text));
            var6++;
        }
    }

    private boolean Cls_052(WorldTextParticle worldTextParticle) {
        return worldTextParticle.id_0674((int)this.length.getValue());
    }

    private void addQuad(MatrixStack matrices) {
        if (!this.worldTextParticles.isEmpty()) {
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            Camera camera = mc.gameRenderer.getCamera();
            Vec3d pos = camera.getPos();
            float y = this.size.getValue();
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
            this.quaternionf.rotationY((float)Math.toRadians(180.0F - camera.getYaw()));
            this.quaternionf2.rotationX((float)Math.toRadians(-camera.getPitch()));

            for (WorldTextParticle worldTextParticle : this.worldTextParticles) {
                worldTextParticle.id_0675(this.physics.isEnabled(), y);
                worldTextParticle.id_0676((int)this.fadeTime.getValue(), (int)this.length.getValue());
            }

            int var14 = 0;

            for (String text : STRINGS) {
                BufferBuilder buffer = null;

                for (WorldTextParticle worldTextParticle : this.worldTextParticles) {
                    if (text.equals(worldTextParticle.getText())) {
                        if (var14 >= 360) {
                            break;
                        }

                        float value = worldTextParticle.id_0678();
                        if (!(value <= 0.0F)) {
                            if (buffer == null) {
                                RenderSystem.setShaderTexture(0, this.computeIdentifier(text));
                                buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                            }

                            this.matrix
                                .set(positionMatrix)
                                .translate(
                                    (float)(worldTextParticle.getX() - pos.x), (float)(worldTextParticle.getY() - pos.y), (float)(worldTextParticle.getZ() - pos.z)
                                )
                                .rotate(this.quaternionf)
                                .rotate(this.quaternionf2);
                            int argb = id_0683(this.computeColor(worldTextParticle.getWorldTextParticleCount()).toArgb(), value);
                            buffer.vertex(this.matrix, -y, -y, 0.0F).texture(0.0F, 0.0F).color(argb);
                            buffer.vertex(this.matrix, -y, y, 0.0F).texture(0.0F, 1.0F).color(argb);
                            buffer.vertex(this.matrix, y, y, 0.0F).texture(1.0F, 1.0F).color(argb);
                            buffer.vertex(this.matrix, y, -y, 0.0F).texture(1.0F, 0.0F).color(argb);
                            var14++;
                        }
                    }
                }

                if (buffer != null) {
                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                }

                if (var14 >= 360) {
                    break;
                }
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    private ClientColor computeColor(int worldTextParticleCount) {
        float progress = 0.0F;
        ClientColor color = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.colorMode.getSelected() != this.rainbow) {
            if (this.colorMode.getSelected() == this.custom) {
                color = this.customColor.getColor();
            } else {
                ClientColor color2 = ThemeColorSetting.AutoToolModule();
                color = color2;
            }
        } else {
            progress = ((float)System.currentTimeMillis() / 18.0F + worldTextParticleCount)
                % 360.0F
                / 360.0F;
            color = ClientColor.create(progress, 0.8F, 1.0F);
        }

        return color;
    }

    private void id_0649(float delta) {
        this.map.clear();
        long now = System.currentTimeMillis();

        for (Entry entry : this.trailPointsMap.entrySet()) {
            if ((mc.world != null ? mc.world.getEntityById((Integer)entry.getKey()) : null) instanceof LivingEntity entity && this.shouldTrail(entity)) {
                List list3 = (List)entry.getValue();
                if (!list3.isEmpty()) {
                    ArrayList list = new ArrayList(list3.size() + 2);
                    list.addAll(list3);
                    double x = MathHelper.lerp(delta, entity.prevX, entity.getX());
                    double y = MathHelper.lerp(delta, entity.prevY, entity.getY()) + 0.06 - (entity.isGliding() ? 0.15 : 0.0);
                    double z = MathHelper.lerp(delta, entity.prevZ, entity.getZ());
                    float height = entity.getHeight() * (entity.isInSneakingPose() ? 0.8F : 1.0F);
                    TrailPoint list2 = (TrailPoint)list.get(list.size() - 1);
                    double var18 = list2.distanceTo(x, y, z);
                    if (var18 > 0.005 && var18 < 4.0) {
                        list.add(new TrailPoint(x, y, z, height, now));
                    }

                    this.map.put((Integer)entry.getKey(), this.id_0690(list));
                }
            }
        }
    }

    private static int id_0683(int color, float value) {
        int value2 = Math.round(MathHelper.clamp(value, 0.0F, 255.0F));
        return color & 16777215 | value2 << 24;
    }

    private static List<TrailPoint> createTrailPoints(Integer var0) {
        return new ArrayList();
    }

    private Identifier computeIdentifier(String text) {
        if ("Star".equals(text)) return this.starTexture;
        if ("Spark".equals(text)) return this.sparkTexture;
        if ("Bloom".equals(text)) return this.bloomTexture;
        if ("Snowflake".equals(text)) return this.snowflakeTexture;
        if ("Heart".equals(text)) return this.heartTexture;
        if ("Rhombus".equals(text)) return this.rhombusTexture;
        return this.glowTexture;
    }

    private void id_0664() {
        long now = System.currentTimeMillis();
        long var3 = Math.round(this.ribbonLength.getValue() * 1000.0F);
        ArrayList<Entity> entities = new ArrayList<>(mc.world.getPlayers());
        if (!entities.contains(mc.player)) {
            entities.add(mc.player);
        }

        for (Entity entity : entities) {
            if (this.shouldTrail(entity) && (entity != mc.player || !mc.options.getPerspective().isFirstPerson() || this.inFirstPerson.isEnabled()) && entity instanceof LivingEntity entity2) {
                List<TrailPoint> trailPoints = this.trailPointsMap.computeIfAbsent(entity2.getId(), TrailsModule::createTrailPoints);
                double x = entity2.getX();
                double y = entity2.getY() + 0.06 - (entity2.isGliding() ? 0.15 : 0.0);
                double z = entity2.getZ();
                float height = entity2.getHeight() * (entity2.isInSneakingPose() ? 0.8F : 1.0F);
                if (trailPoints.isEmpty()) {
                    trailPoints.add(new TrailPoint(x, y, z, height, now));
                } else {
                    TrailPoint trailPoint = (TrailPoint)trailPoints.get(trailPoints.size() - 1);
                    double var18 = trailPoint.distanceTo(x, y, z);
                    if (var18 > 4.0) {
                        trailPoints.clear();
                        trailPoints.add(new TrailPoint(x, y, z, height, now));
                    } else if (var18 > 0.02) {
                        trailPoints.add(new TrailPoint(x, y, z, height, now));
                    }
                }

                trailPoints.removeIf(var -> id_0630(now, var3, var));
            }
        }

        this.trailPointsMap.entrySet().removeIf(this::shouldTrail);
    }

    private void Cls_545() {
        this.updateSimpleFramebuffer();
        this.id_0696();
    }

    private boolean id_0654(
        Matrix4f matrix,
        Vec3d pos,
        long now,
        long var5,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        boolean var12,
        boolean var13,
        boolean var14,
        float var15,
        float var16,
        TrailRibbonStyle trailRibbonStyle
    ) {
        BufferBuilder buffer = null;
        boolean var19 = false;

        for (Entry entry : this.trailPointsMap.entrySet()) {
            Entity entityById = mc.world.getEntityById((Integer)entry.getKey());
            if (entityById instanceof LivingEntity entity
                && this.shouldTrail(entity)
                && (entityById != mc.player || !mc.options.getPerspective().isFirstPerson() || this.inFirstPerson.isEnabled())) {
                List map = (List)this.map.get(entry.getKey());
                if (map != null) {
                    for (int i = 1; i < map.size(); i++) {
                        TrailPoint map2 = (TrailPoint)map.get(i - 1);
                        TrailPoint map3 = (TrailPoint)map.get(i);
                        if (now - map2.lastTime <= var5 || now - map3.lastTime <= var5) {
                            float var28 = this.id_0697(map2, now, var5);
                            float var29 = this.id_0697(map3, now, var5);
                            if (!(var28 <= 0.001F) || !(var29 <= 0.001F)) {
                                if (buffer == null) {
                                    buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                                }

                                int argb = this.id_0698(entity, map2, now, var28, var10, var13, var14, trailRibbonStyle);
                                int argb5 = this.id_0698(entity, map2, now, var28, var11, var13, var14, trailRibbonStyle);
                                int argb4 = this.id_0698(entity, map3, now, var29, var10, var13, var14, trailRibbonStyle);
                                int argb6 = this.id_0698(entity, map3, now, var29, var11, var13, var14, trailRibbonStyle);
                                double var34 = this.id_0699(map2, var7, var8, var9, var12, now);
                                double var36 = this.Cls_282(map2, var7, var8, var9, var12, now);
                                double var38 = this.id_0699(map3, var7, var8, var9, var12, now);
                                double var40 = this.Cls_282(map3, var7, var8, var9, var12, now);
                                Vec3d position = this.computePosition(map2, map3);
                                double var43 = var15 + this.id_0632(map2, entity.getId(), now, var16);
                                double var45 = var15 + this.id_0632(map3, entity.getId(), now, var16);
                                double var47 = map2.x + position.x * var43;
                                double var49 = map2.z + position.z * var43;
                                double var51 = map3.x + position.x * var45;
                                double var53 = map3.z + position.z * var45;
                                if (this.colorStyle.getSelected() == this.down) {
                                    double var55 = (var34 + var36) * 0.5;
                                    double var57 = (var38 + var40) * 0.5;
                                    int argb2 = this.id_0698(entity, map2, now, var28, 0.0F, var13, var14, trailRibbonStyle);
                                    int argb3 = this.id_0698(entity, map3, now, var29, 0.0F, var13, var14, trailRibbonStyle);
                                    buffer.vertex(
                                            matrix, (float)(var47 - pos.x), (float)(var34 - pos.y), (float)(var49 - pos.z)
                                        )
                                        .color(argb);
                                    buffer.vertex(
                                            matrix, (float)(var47 - pos.x), (float)(var55 - pos.y), (float)(var49 - pos.z)
                                        )
                                        .color(argb2);
                                    buffer.vertex(
                                            matrix, (float)(var51 - pos.x), (float)(var57 - pos.y), (float)(var53 - pos.z)
                                        )
                                        .color(argb3);
                                    buffer.vertex(
                                            matrix, (float)(var51 - pos.x), (float)(var38 - pos.y), (float)(var53 - pos.z)
                                        )
                                        .color(argb4);
                                    buffer.vertex(
                                            matrix, (float)(var47 - pos.x), (float)(var55 - pos.y), (float)(var49 - pos.z)
                                        )
                                        .color(argb2);
                                    buffer.vertex(
                                            matrix, (float)(var47 - pos.x), (float)(var36 - pos.y), (float)(var49 - pos.z)
                                        )
                                        .color(argb5);
                                    buffer.vertex(
                                            matrix, (float)(var51 - pos.x), (float)(var40 - pos.y), (float)(var53 - pos.z)
                                        )
                                        .color(argb6);
                                    buffer.vertex(
                                            matrix, (float)(var51 - pos.x), (float)(var57 - pos.y), (float)(var53 - pos.z)
                                        )
                                        .color(argb3);
                                } else {
                                    buffer.vertex(
                                            matrix, (float)(var47 - pos.x), (float)(var34 - pos.y), (float)(var49 - pos.z)
                                        )
                                        .color(argb);
                                    buffer.vertex(
                                            matrix, (float)(var47 - pos.x), (float)(var36 - pos.y), (float)(var49 - pos.z)
                                        )
                                        .color(argb5);
                                    buffer.vertex(
                                            matrix, (float)(var51 - pos.x), (float)(var40 - pos.y), (float)(var53 - pos.z)
                                        )
                                        .color(argb6);
                                    buffer.vertex(
                                            matrix, (float)(var51 - pos.x), (float)(var38 - pos.y), (float)(var53 - pos.z)
                                        )
                                        .color(argb4);
                                }

                                var19 = true;
                            }
                        }
                    }
                }
            }
        }

        if (var19 && buffer != null) {
            BufferRenderer.drawWithGlobalProgram(buffer.end());
        }

        return var19;
    }

    private boolean id_0650(
        Matrix4f matrix, Vec3d pos, long now, long var5, float var7, float var8, float var9, float var10, float var11, float var12, TrailSlashStyle trailSlashStyle
    ) {
        if (this.simpleFramebuffer == null) {
            return false;
        }

        RenderSystem.setShaderTexture(0, this.simpleFramebuffer.getColorAttachment());
        this.id_0700(trailSlashStyle);
        BufferBuilder buffer = null;
        boolean var15 = false;

        for (Entry entry : this.trailPointsMap.entrySet()) {
            Entity entityById = mc.world.getEntityById((Integer)entry.getKey());
            if (entityById instanceof LivingEntity entity
                && this.shouldTrail(entity)
                && (entityById != mc.player || !mc.options.getPerspective().isFirstPerson() || this.inFirstPerson.isEnabled())) {
                List map = (List)this.map.get(entry.getKey());
                if (map != null) {
                    for (int i = 1; i < map.size(); i++) {
                        TrailPoint map2 = (TrailPoint)map.get(i - 1);
                        TrailPoint map3 = (TrailPoint)map.get(i);
                        if (now - map2.lastTime <= var5 || now - map3.lastTime <= var5) {
                            float var24 = this.id_0697(map2, now, var5);
                            float var25 = this.id_0697(map3, now, var5);
                            if (!(var24 <= 0.001F) || !(var25 <= 0.001F)) {
                                ClientColor color = this.computeColor(entity.getId() + (int)Math.max(0L, now - map2.lastTime));
                                ClientColor color2 = this.computeColor(entity.getId() + (int)Math.max(0L, now - map3.lastTime));
                                int argb = color.withAlpha(var24 * var12 * 255.0F).toArgb();
                                int argb4 = color2.withAlpha(var25 * var12 * 255.0F).toArgb();
                                int argb5 = argb;
                                int argb6 = argb4;
                                double y = this.id_0699(map2, var7, var8, var9, false, now);
                                double y2 = this.Cls_282(map2, var7, var8, var9, false, now);
                                double y4 = this.id_0699(map3, var7, var8, var9, false, now);
                                double y3 = this.Cls_282(map3, var7, var8, var9, false, now);
                                Vec3d position = this.computePosition(map2, map3);
                                double var41 = var10 + this.id_0632(map2, entity.getId(), now, var11);
                                double var43 = var10 + this.id_0632(map3, entity.getId(), now, var11);
                                double x = map2.x + position.x * var41;
                                double z = map2.z + position.z * var41;
                                double x2 = map3.x + position.x * var43;
                                double z2 = map3.z + position.z * var43;
                                boolean var53 = this.colorStyle.getSelected() == this.down;
                                double y5 = (y + y2) * 0.5;
                                double y6 = (y4 + y3) * 0.5;
                                Vector2f vector2f = WorldToScreen.computeVector2f(x, y, z);
                                Vector2f vector2f2 = WorldToScreen.computeVector2f(x, y2, z);
                                Vector2f vector2f3 = WorldToScreen.computeVector2f(x2, y3, z2);
                                Vector2f vector2f4 = WorldToScreen.computeVector2f(x2, y4, z2);
                                Vector2f vector2f5 = var53 ? WorldToScreen.computeVector2f(x, y5, z) : null;
                                Vector2f vector2f6 = var53 ? WorldToScreen.computeVector2f(x2, y6, z2) : null;
                                if (this.isOnScreen(vector2f) && this.isOnScreen(vector2f2) && this.isOnScreen(vector2f3) && this.isOnScreen(vector2f4) && (!var53 || this.isOnScreen(vector2f5) && this.isOnScreen(vector2f6))) {
                                    if (buffer == null) {
                                        buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                                    }

                                    if (var53) {
                                        int argb2 = color.withAlpha(0.0F).toArgb();
                                        int argb3 = color2.withAlpha(0.0F).toArgb();
                                        buffer.vertex(
                                                matrix, (float)(x - pos.x), (float)(y - pos.y), (float)(z - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f), this.toTextureV(vector2f))
                                            .color(argb);
                                        buffer.vertex(
                                                matrix, (float)(x - pos.x), (float)(y5 - pos.y), (float)(z - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f5), this.toTextureV(vector2f5))
                                            .color(argb2);
                                        buffer.vertex(
                                                matrix, (float)(x2 - pos.x), (float)(y6 - pos.y), (float)(z2 - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f6), this.toTextureV(vector2f6))
                                            .color(argb3);
                                        buffer.vertex(
                                                matrix, (float)(x2 - pos.x), (float)(y4 - pos.y), (float)(z2 - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f4), this.toTextureV(vector2f4))
                                            .color(argb4);
                                        buffer.vertex(
                                                matrix, (float)(x - pos.x), (float)(y5 - pos.y), (float)(z - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f5), this.toTextureV(vector2f5))
                                            .color(argb2);
                                        buffer.vertex(
                                                matrix, (float)(x - pos.x), (float)(y2 - pos.y), (float)(z - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f2), this.toTextureV(vector2f2))
                                            .color(argb5);
                                        buffer.vertex(
                                                matrix, (float)(x2 - pos.x), (float)(y3 - pos.y), (float)(z2 - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f3), this.toTextureV(vector2f3))
                                            .color(argb6);
                                        buffer.vertex(
                                                matrix, (float)(x2 - pos.x), (float)(y6 - pos.y), (float)(z2 - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f6), this.toTextureV(vector2f6))
                                            .color(argb3);
                                    } else {
                                        buffer.vertex(
                                                matrix, (float)(x - pos.x), (float)(y - pos.y), (float)(z - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f), this.toTextureV(vector2f))
                                            .color(argb);
                                        buffer.vertex(
                                                matrix, (float)(x - pos.x), (float)(y2 - pos.y), (float)(z - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f2), this.toTextureV(vector2f2))
                                            .color(argb5);
                                        buffer.vertex(
                                                matrix, (float)(x2 - pos.x), (float)(y3 - pos.y), (float)(z2 - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f3), this.toTextureV(vector2f3))
                                            .color(argb6);
                                        buffer.vertex(
                                                matrix, (float)(x2 - pos.x), (float)(y4 - pos.y), (float)(z2 - pos.z)
                                            )
                                            .texture(this.toTextureU(vector2f4), this.toTextureV(vector2f4))
                                            .color(argb4);
                                    }

                                    var15 = true;
                                }
                            }
                        }
                    }
                }
            }
        }

        if (var15 && buffer != null) {
            BufferRenderer.drawWithGlobalProgram(buffer.end());
        }

        return var15;
    }

    private boolean shouldTrail(Entry entry) {
        return !(!((List)entry.getValue()).isEmpty() && mc.world.getEntityById((Integer)entry.getKey()) instanceof LivingEntity entity) || !this.shouldTrail(entity);
    }

    private void id_0696() {
        Framebuffer framebuffer = mc.getFramebuffer();
        this.simpleFramebuffer.beginWrite(false);
        GL30.glBindFramebuffer(36008, framebuffer.fbo);
        GL30.glBlitFramebuffer(
            0, 0, framebuffer.textureWidth, framebuffer.textureHeight, 0, 0, this.simpleFramebuffer.textureWidth, this.simpleFramebuffer.textureHeight, 16384, 9729
        );
        framebuffer.beginWrite(false);
    }

    private List id_0667() {
        this.list2.clear();
        if (this.glow.isSelected()) {
            this.list2.add("Glow");
        }

        if (this.star.isSelected()) {
            this.list2.add("Star");
        }

        if (this.spark.isSelected()) {
            this.list2.add("Spark");
        }

        if (this.bloom.isSelected()) {
            this.list2.add("Bloom");
        }

        if (this.snowflake.isSelected()) {
            this.list2.add("Snowflake");
        }

        if (this.heart.isSelected()) {
            this.list2.add("Heart");
        }

        if (this.rhombus.isSelected()) {
            this.list2.add("Rhombus");
        }

        return this.list2.isEmpty() ? list : this.list2;
    }

    private void id_0700(TrailSlashStyle trailSlashStyle) {
        switch (trailSlashStyle.ordinal()) {
            case 0:
                RenderSystem.setShader(programKey);
                break;
            case 1:
                RenderSystem.setShader(programKey2);
                break;
            case 2:
                RenderSystem.setShader(programKey3);
        }

        if (trailSlashStyle == TrailSlashStyle.id_0651 || trailSlashStyle == TrailSlashStyle.id_0653) {
            ShaderProgram shader = RenderSystem.getShader();
            if (shader != null
                && shader.getUniform("ColorOpacity")
                    != null) {
                shader.getUniform("ColorOpacity").set(this.colorOpacity.getValue());
            }
        }
    }

    private TrailPoint computeTrailPoint(TrailPoint list22, TrailPoint list23, TrailPoint list24, TrailPoint list25, float delta) {
        double var6 = delta * delta;
        double var8 = var6 * delta;
        long now = list23.lastTime + Math.round((float)(list24.lastTime - list23.lastTime) * delta);
        float height = MathHelper.lerp(delta, list23.height, list24.height);
        return new TrailPoint(
            this.catmullRom(list22.x, list23.x, list24.x, list25.x, delta, var6, var8),
            this.catmullRom(list22.y, list23.y, list24.y, list25.y, delta, var6, var8),
            this.catmullRom(list22.z, list23.z, list24.z, list25.z, delta, var6, var8),
            height,
            now
        );
    }

    private List id_0690(List list2) {
        if (list2.size() < 3) {
            return list2;
        }

        ArrayList list = new ArrayList(list2.size() * 3);
        list.add((TrailPoint)list2.get(0));

        for (int i = 0; i < list2.size() - 1; i++) {
            TrailPoint list22 = (TrailPoint)list2.get(Math.max(0, i - 1));
            TrailPoint list23 = (TrailPoint)list2.get(i);
            TrailPoint list24 = (TrailPoint)list2.get(i + 1);
            TrailPoint list25 = (TrailPoint)list2.get(Math.min(list2.size() - 1, i + 2));
            int var8 = MathHelper.clamp((int)Math.ceil(list23.distanceTo(list24.x, list24.y, list24.z) / 0.075), 2, 5);

            for (int j = 1; j <= var8; j++) {
                list.add(this.computeTrailPoint(list22, list23, list24, list25, (float)j / var8));
            }
        }

        return list;
    }

    private double catmullRom(double x, double x2, double x3, double x4, float delta, double var10, double var12) {
        return 0.5
            * (
                2.0 * x2
                    + (-x + x3) * delta
                    + (
                            2.0 * x
                                - 5.0 * x2
                                + 4.0 * x3
                                - x4
                        )
                        * var10
                    + (
                            -x
                                + 3.0 * x2
                                - 3.0 * x3
                                + x4
                        )
                        * var12
            );
    }

    private int id_0698(LivingEntity entity, TrailPoint map2, long now, float var5, float var6, boolean var7, boolean var8, TrailRibbonStyle trailRibbonStyle) {
        long var10 = Math.max(0L, now - map2.lastTime);
        ClientColor color = this.computeColor(entity.getId() + (int)var10);
        color = this.computeColor(color, trailRibbonStyle, entity.getId(), map2, now);
        if (var7) {
            color = color.interpolate(ClientColor.BLACK, 0.58F);
        }

        float var13 = var5 * var6;
        if (var8) {
            var13 *= 0.74F
                + 0.26F
                    * (float)Math.sin(
                        (now + entity.getId() * 73L + map2.lastTime)
                            / 130.0
                    );
        }

        return color.withAlpha(
                MathHelper.clamp(
                    var13 * 255.0F, 0.0F, 255.0F
                )
            )
            .toArgb();
    }

    private float id_0697(TrailPoint map2, long now, long var4) {
        long var6 = 0L;
        float var8 = 0.0F;
        float ribbonFadeIn = 0.0F;
        float var10 = 0.0F;
        float var11 = 0.0F;
        float var12 = 0.0F;

        if (var4 <= 0L) {
            var12 = 0.0F;
        } else {
            var6 = Math.max(0L, now - map2.lastTime);
            var8 = 1.0F - MathHelper.clamp((float)var6 / (float)var4, 0.0F, 1.0F);
            var8 *= var8;
            ribbonFadeIn = Math.max(120.0F, this.ribbonFadeIn.getValue());
            var10 = MathHelper.clamp((float)var6 / ribbonFadeIn, 0.0F, 1.0F);
            var11 = var10 * var10 * (3.0F - 2.0F * var10);
            var12 = var8 * var11;
        }

        return var12;
    }

    private double id_0699(TrailPoint map2, float var2, float var3, float var4, boolean var5, long now) {
        double var8 = 0.0;

        if (var5) {
            var8 = map2.y + map2.height * (1.08F - var2 - var3) + var4;
        } else {
            var8 = map2.y + map2.height * var2 + var4;
        }

        return var8;
    }

    private double Cls_282(TrailPoint map2, float var2, float var3, float var4, boolean var5, long now) {
        double var8 = 0.0;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (var5) {
            var8 = map2.y + map2.height * (1.08F - var2) + var4;
        } else {
            var8 = map2.y + map2.height * (var2 + var3) + var4;
        }

        return var8;
    }

    private boolean id_0562() {
        return !this.ribbon.isEnabled();
    }

    private float toTextureU(Vector2f vector2f) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            float scaledWidth = Math.max(1.0F, mc.getWindow().getScaledWidth());
            return MathHelper.clamp(vector2f.x / scaledWidth, 0.0F, 1.0F);
        }
    }

    private boolean Cls_084() {
        return !this.ribbon.isEnabled();
    }

    private ClientColor computeColor(ClientColor color, TrailRibbonStyle trailRibbonStyle, int id, TrailPoint map2, long now) {
        return switch (trailRibbonStyle.ordinal()) {
            case 1 -> {
                float var7 = 0.5F
                    + 0.5F
                        * (float)Math.sin(
                            (now + map2.lastTime + id * 31L)
                                / 95.0
                        );
                yield color.interpolate(
                    ClientColor.BLACK, 0.18F + var7 * 0.32F
                );
            }
            case 2 -> ClientColor.BLACK.withAlpha(color.getAlpha());
            default -> color;
        };
    }

    private float toTextureV(Vector2f vector2f) {
        float scaledHeight = Math.max(1.0F, mc.getWindow().getScaledHeight());
        return MathHelper.clamp(1.0F - vector2f.y / scaledHeight, 0.0F, 1.0F);
    }

    private boolean isOnScreen(Vector2f vector2f) {
        return vector2f.x != 3.4028235E38F
            && vector2f.y != 3.4028235E38F
            && !Float.isNaN(vector2f.x)
            && !Float.isNaN(vector2f.y);
    }

    public static TrailsModule getInstance() {
        return instance;
    }

    private float randomBetween(float var1, float var2) {
        return var1 + this.random.nextFloat() * (var2 - var1);
    }

    public static double id_0671(double x, double value, double z, int var6) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.world == null) {
            return Double.longBitsToDouble(9221120237041090560L);
        }

        int y2 = MathHelper.floor(value);
        int var8 = y2 - Math.max(0, var6);

        for (int y = y2; y >= var8; y--) {
            BlockPos pos = BlockPos.ofFloored(x, y, z);
            BlockState blockState = mc.world.getBlockState(pos);
            VoxelShape collisionShape = blockState.getCollisionShape(mc.world, pos);
            if (!collisionShape.isEmpty()) {
                return pos.getY() + collisionShape.getMax(Axis.Y);
            }
        }

        return Double.longBitsToDouble(9221120237041090560L);
    }

    private static boolean isOnGround(PlayerEntity player) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (player.isOnGround()) {
            return true;
        }

        double var1 = id_0671(
            player.getX(), player.getBoundingBox().minY + 0.25, player.getZ(), 2
        );
        return !Double.isNaN(var1) && Math.abs(player.getBoundingBox().minY - var1) <= 0.35;
    }
}
