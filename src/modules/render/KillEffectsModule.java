package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@ModuleInfo(name = "Kill Effects", category = ModuleCategory.RENDER, desc = "Displays lightning, particle bursts, or a 3D voxel Soul assembling from particles when targets die")
public class KillEffectsModule extends ModuleBase {
    private static Random random = new Random();
    private static Identifier bloomTexture = us.movy.moondlc.Moondlc.id("images/bloom.png");
    private static Identifier starTexture = us.movy.moondlc.Moondlc.id("images/star.png");
    private static Identifier lightningTexture = us.movy.moondlc.Moondlc.id("textures/images/particles/lightning.png");
    public final ModeSetting mode = new ModeSetting(this, "Mode");
    public final ModeOption particles = new ModeOption(this.mode, "Particles");
    public final ModeOption lightning = new ModeOption(this.mode, "Lightning");
    public final ModeOption soul = new ModeOption(this.mode, "Soul").select();
    public final BooleanSetting triggerOnHit = new BooleanSetting(this, "Trigger on Hit").defaultValue(false);
    public final ColorSetting color1 = new ColorSetting(this, "Color 1")
        .defaultColor(
            new ClientColor(
                120.0F,
                180.0F,
                255.0F,
                255.0F
            )
        );
    public final ColorSetting color2 = new ColorSetting(this, "Color 2", this::id_7082)
        .defaultColor(
            new ClientColor(
                220.0F,
                130.0F,
                255.0F,
                255.0F
            )
        );
    public final SliderSetting particleSize = new SliderSetting(this, "Particle Size", this::isMode)
        .min(0.01F)
        .max(0.25F)
        .step(0.005F)
        .defaultValue(0.06F);
    public final SliderSetting count = new SliderSetting(this, "Count", this::id_6014)
        .min(40.0F)
        .max(800.0F)
        .step(20.0F)
        .defaultValue(280.0F);
    public final SliderSetting lifetime = new SliderSetting(this, "Lifetime", this::id_7085)
        .min(800.0F)
        .max(6000.0F)
        .step(100.0F)
        .defaultValue(2600.0F);
    public final SliderSetting flightDuration = new SliderSetting(this, "Flight Duration", this::id_7087)
        .min(0.15F)
        .max(0.65F)
        .step(0.05F)
        .defaultValue(0.3F);
    public final SliderSetting spreadBurst = new SliderSetting(this, "Spread / Burst", this::id_7089)
        .min(0.02F)
        .max(0.25F)
        .step(0.01F)
        .defaultValue(0.08F);
    public final SliderSetting soulFloatSpeed = new SliderSetting(this, "Soul Float Speed", this::id_2058)
        .min(0.0F)
        .max(2.5F)
        .step(0.05F)
        .defaultValue(0.45F);
    public final SliderSetting glowIntensity = new SliderSetting(this, "Glow Intensity", this::id_6999)
        .min(0.1F)
        .max(2.0F)
        .step(0.1F)
        .defaultValue(0.6F);
    public final BooleanSetting gravity = new BooleanSetting(this, "Gravity", this::id_7091).defaultValue(true);
    private final List<KillParticle> killParticles = new CopyOnWriteArrayList<>();
    private final List<KillShockwave> killShockwaves = new CopyOnWriteArrayList<>();
    private final List<KillShard> killShards = new CopyOnWriteArrayList<>();
    private final BillboardBatch r;
    private final BillboardBatch r2;
    private final BillboardBatch billboardBatch;
    private final Int2LongOpenHashMap map;
    private final EventListener<AttackEntityEvent> attackEntityListener;
    private final EventListener<EntityDeathEvent> entityDeathListener;
    private final EventListener<PacketReceiveEvent> packetReceiveListener;
    private final EventListener<TickEvent> tickListener;
    private final EventListener<Render3DEvent> render3DListener;
    private static final int Cls_190 = 345006385;
    private static final int id_7098 = 1378776290;

    public KillEffectsModule() {
        this.r = new BillboardBatch(bloomTexture);
        this.r2 = new BillboardBatch(starTexture);
        this.billboardBatch = new BillboardBatch(lightningTexture);
        this.map = new Int2LongOpenHashMap();
        this.attackEntityListener = this::onAttackEntity;
        this.entityDeathListener = this::onEntityDeath;
        this.packetReceiveListener = this::onPacketReceive;
        this.tickListener = this::onTick;
        this.render3DListener = this::onRender3D;
    }

    @Override
    public void onDisable() {
        this.killParticles.clear();
        this.killShockwaves.clear();
        this.killShards.clear();
        this.map.clear();
    }

    private void spawnRing(Vec3d pos, float var2, int var3, ClientColor color, long lifetime, boolean b, boolean var8) {
        for (int i = 0; i < var3; i++) {
            double var10 = random.nextDouble()
                * 3.141592653589793
                * 2.0;
            double var12 = Math.acos(2.0 * random.nextDouble() - 1.0);
            double var14 = var2 * Math.cbrt(random.nextDouble());
            double x = var14 * Math.sin(var12) * Math.cos(var10);
            double y = var14 * Math.cos(var12);
            double z = var14 * Math.sin(var12) * Math.sin(var10);
            double var22 = var8
                ? 0.032
                : (
                    b
                        ? 0.046
                        : 0.024
                );
            double vx = (random.nextDouble() - 0.5) * var22;
            double vy = var8
                ? 0.012
                    + random.nextDouble() * 0.018
                : (
                    b
                        ? 0.026
                            + random.nextDouble() * 0.04
                        : (random.nextDouble() - 0.5)
                            * 0.02
                );
            double vz = (random.nextDouble() - 0.5) * var22;
            this.spawnParticle(pos, x, y, z, vx, vy, vz, color, lifetime, b, var8);
        }
    }

    private void onPacketReceive(PacketReceiveEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null && mc.world != null) {
            if (event.getPacket() instanceof EntityStatusS2CPacket packet
                && packet.getStatus() == 3
                && packet.getEntity(mc.world) instanceof LivingEntity entity
                && entity != mc.player) {
                this.onEntityDeath(entity);
            }
        }
    }

    private boolean isMode() {
        return this.mode.isSelected(this.lightning);
    }

    private void onAttackEntity(AttackEntityEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.triggerOnHit.isEnabled()) {
            if (event.getTarget() instanceof LivingEntity entity && entity != mc.player) {
                this.onEntityDeath(entity);
            }
        }
    }

    private void id_1728(LivingEntity entity, ClientColor color) {
        Vec3d pos = entity.getPos();
        float var4 = entity instanceof PlayerEntity ? 0.6F : entity.getWidth();
        float var5 = entity instanceof PlayerEntity ? 1.8F : entity.getHeight();
        int count = Math.max(12, Math.round(this.count.getValue()));
        long lifetime = Math.max(200L, Math.round(this.lifetime.getValue()));
        boolean gravity = this.gravity.isEnabled();
        this.spawnRing(
            pos.add(0.0, var5 - 0.18F, 0.0),
            var4 * 0.36F,
            count / 7,
            color,
            lifetime,
            gravity,
            false
        );
        this.id_7109(
            pos,
            var4 * 0.48F,
            var5 * 0.9F,
            count / 2,
            color,
            lifetime,
            gravity
        );
        this.spawnBeam(
            pos,
            new Vec3d(var4 * 0.44F, var5 * 0.75F, 0.0),
            var4 * 0.18F,
            var5 * 0.32F,
            count / 8,
            color,
            lifetime,
            gravity
        );
        this.spawnBeam(
            pos,
            new Vec3d(
                -var4 * 0.44F,
                var5 * 0.75F,
                0.0
            ),
            var4 * 0.18F,
            var5 * 0.32F,
            count / 8,
            color,
            lifetime,
            gravity
        );
        this.spawnBeam(
            pos,
            new Vec3d(
                var4 * 0.16F,
                var5 * 0.42F,
                0.0
            ),
            var4 * 0.16F,
            var5 * 0.42F,
            count / 7,
            color,
            lifetime,
            gravity
        );
        this.spawnBeam(
            pos,
            new Vec3d(-var4 * 0.16F, var5 * 0.42F, 0.0),
            var4 * 0.16F,
            var5 * 0.42F,
            count / 7,
            color,
            lifetime,
            gravity
        );
        this.spawnRing(
            pos.add(0.0, var5 * 0.58F, 0.0),
            var4 * 0.42F,
            count / 6,
            color,
            Math.round((float)lifetime * 0.8F),
            false,
            true
        );
    }

    private void id_6996(LivingEntity entity, ClientColor c, ClientColor c2) {
        Vec3d center = entity.getPos();
        float var5 = entity instanceof PlayerEntity ? 0.6F : entity.getWidth();
        float var6 = entity instanceof PlayerEntity ? 1.8F : entity.getHeight();
        float var7 = entity.bodyYaw != 0.0F ? entity.bodyYaw : entity.getYaw();
        int count = Math.max(30, Math.round(this.count.getValue()));
        long lifetime = Math.max(800L, Math.round(this.lifetime.getValue()));
        float size = this.particleSize.getValue();
        float spreadBurst = this.spreadBurst.getValue();
        boolean b = this.gravity.isEnabled();
        List<WeightedModelBox> weightedModelBoxes = computeWeightedModelBoxes(entity);
        float var15 = 0.0F;

        for (WeightedModelBox weightedModelBox : weightedModelBoxes) {
            var15 += weightedModelBox.weight;
        }

        float value = (float)Math.toRadians(var7);
        float var48 = MathHelper.sin(value);
        float var18 = MathHelper.cos(value);

        for (int i = 0; i < count; i++) {
            float t = (float)i / count;
            float var21 = random.nextFloat() * var15;
            WeightedModelBox weightedModelBox = (WeightedModelBox)weightedModelBoxes.get(0);
            float var23 = 0.0F;

            for (WeightedModelBox weightedModelBox2 : weightedModelBoxes) {
                var23 += weightedModelBox2.weight;
                if (var21 <= var23) {
                    weightedModelBox = weightedModelBox2;
                    break;
                }
            }

            Vec3d position = weightedModelBox.createPosition();
            float dx = (float)(position.x * var18 - position.z * var48);
            float dy = (float)position.y;
            float dz = (float)(position.x * var48 + position.z * var18);
            double var28 = spreadBurst
                * (
                    0.6000000238418579
                        + random.nextDouble() * 0.800000011920929
                );
            double vx = (random.nextDouble() - 0.5)
                * var28
                * 2.0;
            double vy = b
                ? 0.035
                    + random.nextDouble() * 0.055
                : (random.nextDouble() - 0.5)
                    * var28
                    * 1.5;
            double vz = (random.nextDouble() - 0.5)
                * var28
                * 2.0;
            double x = center.x
                + (random.nextDouble() - 0.5)
                    * var5
                    * 0.7;
            double y = center.y + random.nextDouble() * var6;
            double z = center.z
                + (random.nextDouble() - 0.5)
                    * var5
                    * 0.7;
            Identifier tex = i % 3 == 0 ? bloomTexture : starTexture;
            long life = lifetime + random.nextInt(300);
            this.killShards.add(new KillShard(this, center, x, y, z, dx, dy, dz, vx, vy, vz, c, c2, t, b, life, size, tex));
        }
    }

    private void id_7109(Vec3d pos, float var2, float var3, int var4, ClientColor color, long lifetime, boolean b) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        for (int i = 0; i < var4; i++) {
            double x = (random.nextDouble() - 0.5)
                * var2
                * 2.0;
            double y = random.nextDouble() * var3;
            double z = (random.nextDouble() - 0.5)
                * var2
                * 1.4;
            double vx = (random.nextDouble() - 0.5)
                * (
                    b
                        ? 0.04
                        : 0.022
                );
            double vy = b
                ? 0.024
                    + random.nextDouble() * 0.036
                : (random.nextDouble() - 0.5)
                    * 0.02;
            double vz = (random.nextDouble() - 0.5)
                * (
                    b
                        ? 0.04
                        : 0.022
                );
            this.spawnParticle(pos, x, y, z, vx, vy, vz, color, lifetime, b, false);
        }
    }

    private void spawnBeam(Vec3d pos, Vec3d vec, float var3, float var4, int var5, ClientColor color, long lifetime, boolean b) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        Vec3d pos2 = pos.add(vec);

        for (int i = 0; i < var5; i++) {
            double x = (random.nextDouble() - 0.5)
                * var3
                * 2.0;
            double y = -random.nextDouble() * var4;
            double z = (random.nextDouble() - 0.5)
                * var3
                * 2.0;
            double vx = (random.nextDouble() - 0.5)
                * (
                    b
                        ? 0.032
                        : 0.018
                );
            double vy = b
                ? 0.018
                    + random.nextDouble() * 0.028
                : (random.nextDouble() - 0.5)
                    * 0.016;
            double vz = (random.nextDouble() - 0.5)
                * (
                    b
                        ? 0.032
                        : 0.018
                );
            this.spawnParticle(pos2, x, y, z, vx, vy, vz, color, lifetime, b, false);
        }
    }

    private void spawnParticle(
        Vec3d pos, double x, double y, double z, double vx, double vy, double vz, ClientColor color, long lifetime, boolean b, boolean var18
    ) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        Identifier tex = !var18 && !random.nextBoolean() ? starTexture : bloomTexture;
        float particleSize = this.particleSize.getValue();
        float size = (var18 ? 1.15F : 0.95F)
            * particleSize
            * (0.85F + random.nextFloat() * 0.3F);
        this.killParticles
            .add(
                new KillParticle(
                    this,
                    pos.add(x, y, z),
                    vx,
                    vy,
                    vz,
                    color.withAlpha(var18 ? 180.0F : 255.0F),
                    b,
                    lifetime + random.nextInt(350),
                    size,
                    tex
                )
            );
    }

    private boolean id_7082() {
        return this.mode.isSelected(this.lightning);
    }

    private void Cls_253(LivingEntity entity, ClientColor color) {
        Vec3d pos = entity.getPos().add(0.0, 0.1, 0.0);
        float height = entity instanceof PlayerEntity ? 1.8F : entity.getHeight();
        float var5 = entity instanceof PlayerEntity ? 0.6F : entity.getWidth();
        this.killShockwaves.add(new KillShockwave(this, pos, height, color));
        int var6 = Math.max(18, Math.round(this.count.getValue() * 0.3F));
        this.spawnRing(
            pos.add(0.0, height * 0.7F, 0.0),
            var5 * 0.5F,
            var6,
            color,
            Math.round(this.lifetime.getValue() * 0.55F),
            false,
            true
        );
    }

    private boolean id_6014() {
        return this.mode.isSelected(this.lightning);
    }

    private boolean id_7085() {
        return this.mode.isSelected(this.lightning);
    }

    private boolean id_7087() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.mode.isSelected(this.soul);
        }
    }

    private boolean id_7089() {
        return !this.mode.isSelected(this.soul);
    }

    private boolean id_2058() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.mode.isSelected(this.soul);
        }
    }

    private void onRender3D(Render3DEvent event) {
        if (!this.killParticles.isEmpty() || !this.killShockwaves.isEmpty() || !this.killShards.isEmpty()) {
            MatrixStack matrices = event.getMatrices();
            Camera cam = mc.gameRenderer.getCamera();
            float tickDelta = event.getTickDelta();
            float a = this.soulFloatSpeed.getValue();
            float b = this.flightDuration.getValue();
            float c = this.glowIntensity.getValue();
            this.r.reset();
            this.r2.reset();
            this.billboardBatch.reset();

            for (KillShockwave killShockwave : this.killShockwaves) {
                killShockwave.id_2801(cam, tickDelta, this.r, this.r2, this.billboardBatch);
            }

            this.killShockwaves.removeIf(KillShockwave::id_7143);

            for (KillParticle killParticle : this.killParticles) {
                killParticle.id_7144();
                killParticle.id_7145(cam, tickDelta, this.r, this.r2);
            }

            this.killParticles.removeIf(KillParticle::id_7146);

            for (KillShard killShard : this.killShards) {
                killShard.id_7147(a, b);
                killShard.id_5712(cam, tickDelta, a, b, c, this.r, this.r2);
            }

            this.killShards.removeIf(KillShard::id_7148);
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            Quaternionf rotation = cam.getRotation();
            Vector3f vector3f = new Vector3f(1.0F, 0.0F, 0.0F).rotate(rotation);
            Vector3f vector3f2 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(rotation);
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
            this.r.flush(positionMatrix, vector3f, vector3f2);
            this.r2.flush(positionMatrix, vector3f, vector3f2);
            this.billboardBatch.flush(positionMatrix, vector3f, vector3f2);
            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    private static List<WeightedModelBox> computeWeightedModelBoxes(LivingEntity entity) {
        ArrayList list = new ArrayList();
        String type = entity.getType().toString().toLowerCase();
        float maxY = entity.getHeight();
        float width = entity.getWidth();
        if (!(entity instanceof PlayerEntity) && !type.contains("player")) {
            float var18 = Math.max(0.35F, maxY / 1.95F);
            if (type.contains("zombie") || type.contains("drowned") || type.contains("husk")) {
                float var25 = 0.5F * var18;
                float var31 = 0.5F * var18;
                float var37 = 0.75F * var18;
                float var42 = 0.25F * var18;
                float var47 = 0.22F * var18;
                float maxZ = 0.55F * var18;
                float maxY42 = 0.75F * var18;
                float maxY4 = maxY42;
                float maxY2 = maxY4 + var37;
                float maxY3 = maxY2 + var25;
                list.add(
                    new WeightedModelBox(
                        -var25 / 2.0F, maxY2, -var25 / 2.0F, var25 / 2.0F, maxY3, var25 / 2.0F, 25.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -var31 / 2.0F,
                        maxY4,
                        -var42 / 2.0F,
                        var31 / 2.0F,
                        maxY2,
                        var42 / 2.0F,
                        30.0F
                    )
                );
                list.add(
                    new WeightedModelBox(var31 / 2.0F, maxY2 - var47, -var42 / 2.0F, var31 / 2.0F + var47, maxY2, maxZ, 18.0F)
                );
                list.add(
                    new WeightedModelBox(-var31 / 2.0F - var47, maxY2 - var47, -var42 / 2.0F, -var31 / 2.0F, maxY2, maxZ, 18.0F)
                );
                list.add(
                    new WeightedModelBox(
                        0.005F,
                        0.0F,
                        -var42 / 2.0F,
                        var31 / 2.0F,
                        maxY4,
                        var42 / 2.0F,
                        14.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -var31 / 2.0F, 0.0F, -var42 / 2.0F, -0.005F, maxY4, var42 / 2.0F, 14.0F
                    )
                );
            } else if (type.contains("enderman")) {
                float var19 = 0.5F;
                float maxY2 = 1.45F;
                float var32 = 0.95F;
                list.add(
                    new WeightedModelBox(
                        -var19 / 2.0F,
                        maxY - var19,
                        -var19 / 2.0F,
                        var19 / 2.0F,
                        maxY,
                        var19 / 2.0F,
                        20.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -0.25F,
                        maxY2,
                        -0.125F,
                        0.25F,
                        maxY2 + var32,
                        0.125F,
                        25.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        0.25F,
                        0.35F,
                        -0.1F,
                        0.38F,
                        maxY2 + var32,
                        0.1F,
                        18.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -0.38F,
                        0.35F,
                        -0.1F,
                        -0.25F,
                        maxY2 + var32,
                        0.1F,
                        18.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        0.04F,
                        0.0F,
                        -0.1F,
                        0.2F,
                        maxY2,
                        0.1F,
                        15.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -0.2F,
                        0.0F,
                        -0.1F,
                        -0.04F,
                        maxY2,
                        0.1F,
                        15.0F
                    )
                );
            } else if (type.contains("creeper")) {
                float var20 = 0.5F * var18;
                float var27 = 0.5F * var18;
                float var33 = 0.75F * var18;
                float var38 = 0.25F * var18;
                float maxY3 = 0.38F * var18;
                float var48 = 0.25F * var18;
                float minY = maxY3 + var33;
                float maxY2 = minY + var20;
                list.add(new WeightedModelBox(-var20 / 2.0F, minY, -var20 / 2.0F, var20 / 2.0F, maxY2, var20 / 2.0F, 30.0F));
                list.add(new WeightedModelBox(-var27 / 2.0F, maxY3, -var38 / 2.0F, var27 / 2.0F, minY, var38 / 2.0F, 35.0F));
                list.add(
                    new WeightedModelBox(
                        0.05F * var18,
                        0.0F,
                        0.125F * var18,
                        0.05F * var18 + var48,
                        maxY3,
                        0.125F * var18 + var48,
                        10.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -0.05F * var18 - var48,
                        0.0F,
                        0.125F * var18,
                        -0.05F * var18,
                        maxY3,
                        0.125F * var18 + var48,
                        10.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        0.05F * var18,
                        0.0F,
                        -0.125F * var18 - var48,
                        0.05F * var18 + var48,
                        maxY3,
                        -0.125F * var18,
                        10.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -0.05F * var18 - var48,
                        0.0F,
                        -0.125F * var18 - var48,
                        -0.05F * var18,
                        maxY3,
                        -0.125F * var18,
                        10.0F
                    )
                );
            } else if (type.contains("spider") || type.contains("silverfish") || type.contains("endermite")) {
                float var24 = Math.max(0.4F, width / 1.4F);
                float minY = 0.38F * var24;
                float var36 = 0.5F * var24;
                float var41 = 0.38F * var24;
                float var46 = 0.75F * var24;
                float var51 = 0.5F * var24;
                float var56 = 0.75F * var24;
                list.add(
                    new WeightedModelBox(
                        -var36 / 2.0F,
                        minY,
                        0.18F * var24,
                        var36 / 2.0F,
                        minY + var36,
                        0.18F * var24 + var36,
                        20.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -var41 / 2.0F,
                        minY,
                        -0.18F * var24,
                        var41 / 2.0F,
                        minY + var41,
                        0.18F * var24,
                        15.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -var46 / 2.0F,
                        minY,
                        -0.18F * var24 - var56,
                        var46 / 2.0F,
                        minY + var51,
                        -0.18F * var24,
                        35.0F
                    )
                );

                for (int i = 0; i < 4; i++) {
                    float var62 = (0.2F - i * 0.15F) * var24;
                    list.add(
                        new WeightedModelBox(
                            var41 / 2.0F,
                            0.0F,
                            var62 - 0.05F,
                            var41 / 2.0F + 0.55F * var24,
                            minY + 0.15F * var24,
                            var62 + 0.05F,
                            8.0F
                        )
                    );
                    list.add(
                        new WeightedModelBox(
                            -var41 / 2.0F - 0.55F * var24,
                            0.0F,
                            var62 - 0.05F,
                            -var41 / 2.0F,
                            minY + 0.15F * var24,
                            var62 + 0.05F,
                            8.0F
                        )
                    );
                }
            } else if (type.contains("iron_golem") || type.contains("warden") || type.contains("ravager")) {
                list.add(
                    new WeightedModelBox(
                        -0.25F,
                        2.1F,
                        -0.25F,
                        0.25F,
                        2.65F,
                        0.25F,
                        20.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -0.5625F,
                        1.35F,
                        -0.3125F,
                        0.5625F,
                        2.1F,
                        0.3125F,
                        40.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        0.5625F,
                        0.2F,
                        -0.2F,
                        0.85F,
                        2.1F,
                        0.2F,
                        22.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -0.85F,
                        0.2F,
                        -0.2F,
                        -0.5625F,
                        2.1F,
                        0.2F,
                        22.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        0.06F,
                        0.0F,
                        -0.2F,
                        0.38F,
                        1.35F,
                        0.2F,
                        15.0F
                    )
                );
                list.add(
                    new WeightedModelBox(
                        -0.38F,
                        0.0F,
                        -0.2F,
                        -0.06F,
                        1.35F,
                        0.2F,
                        15.0F
                    )
                );
            } else if (!type.contains("slime") && !type.contains("magma_cube")) {
                if (!type.contains("cow")
                    && !type.contains("pig")
                    && !type.contains("sheep")
                    && !type.contains("horse")
                    && !type.contains("wolf")
                    && !type.contains("cat")
                    && !type.contains("fox")
                    && !type.contains("llama")
                    && !type.contains("hoglin")
                    && !type.contains("camel")
                    && !type.contains("sniffer")
                    && !type.contains("panda")
                    && !type.contains("polar_bear")
                    && !type.contains("goat")
                    && !type.contains("rabbit")
                    && !type.contains("donkey")
                    && !type.contains("mule")
                    && !type.contains("strider")
                    && (!(maxY < width * 1.3F) || type.contains("player"))) {
                    if (!type.contains("bat")
                        && !type.contains("phantom")
                        && !type.contains("ghast")
                        && !type.contains("blaze")
                        && !type.contains("bee")
                        && !type.contains("dragon")
                        && !type.contains("allay")
                        && !type.contains("vex")
                        && !type.contains("parrot")) {
                        float var23 = 0.5F * var18;
                        float var29 = 0.5F * var18;
                        float var35 = 0.75F * var18;
                        float var40 = 0.25F * var18;
                        float var45 = 0.25F * var18;
                        float minY2 = 0.75F * var18;
                        float minY = minY2;
                        float maxY2 = minY + var35;
                        float maxY3 = maxY2 + var23;
                        list.add(
                            new WeightedModelBox(
                                -var23 / 2.0F,
                                maxY2,
                                -var23 / 2.0F,
                                var23 / 2.0F,
                                maxY3,
                                var23 / 2.0F,
                                25.0F
                            )
                        );
                        list.add(new WeightedModelBox(-var29 / 2.0F, minY, -var40 / 2.0F, var29 / 2.0F, maxY2, var40 / 2.0F, 30.0F));
                        list.add(
                            new WeightedModelBox(
                                var29 / 2.0F,
                                minY,
                                -var40 / 2.0F,
                                var29 / 2.0F + var45,
                                maxY2,
                                var40 / 2.0F,
                                16.0F
                            )
                        );
                        list.add(
                            new WeightedModelBox(
                                -var29 / 2.0F - var45, minY, -var40 / 2.0F, -var29 / 2.0F, maxY2, var40 / 2.0F, 16.0F
                            )
                        );
                        list.add(
                            new WeightedModelBox(
                                0.005F,
                                0.0F,
                                -var40 / 2.0F,
                                var29 / 2.0F,
                                minY,
                                var40 / 2.0F,
                                14.0F
                            )
                        );
                        list.add(
                            new WeightedModelBox(
                                -var29 / 2.0F,
                                0.0F,
                                -var40 / 2.0F,
                                -0.005F,
                                minY,
                                var40 / 2.0F,
                                14.0F
                            )
                        );
                    } else {
                        list.add(
                            new WeightedModelBox(
                                -width * 0.25F,
                                maxY * 0.25F,
                                -width * 0.25F,
                                width * 0.25F,
                                maxY * 0.75F,
                                width * 0.25F,
                                35.0F
                            )
                        );
                        list.add(
                            new WeightedModelBox(
                                width * 0.25F,
                                maxY * 0.4F,
                                -width * 0.2F,
                                width * 0.75F,
                                maxY * 0.65F,
                                width * 0.2F,
                                30.0F
                            )
                        );
                        list.add(
                            new WeightedModelBox(
                                -width * 0.75F,
                                maxY * 0.4F,
                                -width * 0.2F,
                                -width * 0.25F,
                                maxY * 0.65F,
                                width * 0.2F,
                                30.0F
                            )
                        );
                    }
                } else {
                    float var22 = Math.max(0.4F, maxY / 1.4F);
                    float var28 = 0.625F * var22;
                    float var34 = 0.625F * var22;
                    float var39 = 1.0F * var22;
                    float maxY2 = 0.625F * var22;
                    float var49 = 0.5F * var22;
                    float var54 = 0.25F * var22;
                    list.add(
                        new WeightedModelBox(
                            -var28 / 2.0F,
                            maxY2,
                            -var39 / 2.0F,
                            var28 / 2.0F,
                            maxY2 + var34,
                            var39 / 2.0F,
                            40.0F
                        )
                    );
                    list.add(
                        new WeightedModelBox(
                            -var49 / 2.0F,
                            maxY2 + var34 * 0.5F,
                            var39 / 2.0F - 0.1F * var22,
                            var49 / 2.0F,
                            maxY2 + var34 * 0.5F + var49,
                            var39 / 2.0F - 0.1F * var22 + var49,
                            25.0F
                        )
                    );
                    list.add(
                        new WeightedModelBox(
                            var28 / 2.0F - var54,
                            0.0F,
                            var39 / 2.0F - var54,
                            var28 / 2.0F,
                            maxY2,
                            var39 / 2.0F,
                            12.0F
                        )
                    );
                    list.add(
                        new WeightedModelBox(
                            -var28 / 2.0F,
                            0.0F,
                            var39 / 2.0F - var54,
                            -var28 / 2.0F + var54,
                            maxY2,
                            var39 / 2.0F,
                            12.0F
                        )
                    );
                    list.add(
                        new WeightedModelBox(
                            var28 / 2.0F - var54,
                            0.0F,
                            -var39 / 2.0F,
                            var28 / 2.0F,
                            maxY2,
                            -var39 / 2.0F + var54,
                            12.0F
                        )
                    );
                    list.add(
                        new WeightedModelBox(
                            -var28 / 2.0F,
                            0.0F,
                            -var39 / 2.0F,
                            -var28 / 2.0F + var54,
                            maxY2,
                            -var39 / 2.0F + var54,
                            12.0F
                        )
                    );
                }
            } else {
                float maxX = width * 0.5F;
                list.add(new WeightedModelBox(-maxX, 0.0F, -maxX, maxX, maxY, maxX, 70.0F));
                list.add(
                    new WeightedModelBox(
                        -maxX * 0.5F,
                        maxY * 0.25F,
                        -maxX * 0.5F,
                        maxX * 0.5F,
                        maxY * 0.75F,
                        maxX * 0.5F,
                        30.0F
                    )
                );
            }

            return list;
        } else {
            float var5 = 0.5F;
            float var6 = 0.5F;
            float var7 = 0.75F;
            float var8 = 0.25F;
            float var9 = 0.25F;
            float minY2 = 0.75F;
            float minY = minY2;
            float maxY2 = minY + var7;
            float maxY3 = maxY2 + var5;
            list.add(
                new WeightedModelBox(
                    -var5 / 2.0F, maxY2, -var5 / 2.0F, var5 / 2.0F, maxY3, var5 / 2.0F, 25.0F
                )
            );
            list.add(
                new WeightedModelBox(-var6 / 2.0F, minY, -var8 / 2.0F, var6 / 2.0F, maxY2, var8 / 2.0F, 30.0F)
            );
            list.add(new WeightedModelBox(var6 / 2.0F, minY, -var8 / 2.0F, var6 / 2.0F + var9, maxY2, var8 / 2.0F, 16.0F));
            list.add(new WeightedModelBox(-var6 / 2.0F - var9, minY, -var8 / 2.0F, -var6 / 2.0F, maxY2, var8 / 2.0F, 16.0F));
            list.add(
                new WeightedModelBox(
                    0.005F,
                    0.0F,
                    -var8 / 2.0F,
                    var6 / 2.0F,
                    minY,
                    var8 / 2.0F,
                    14.0F
                )
            );
            list.add(
                new WeightedModelBox(
                    -var6 / 2.0F,
                    0.0F,
                    -var8 / 2.0F,
                    -0.005F,
                    minY,
                    var8 / 2.0F,
                    14.0F
                )
            );
            return list;
        }
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            for (Entity entity : mc.world.getEntities()) {
                if (entity instanceof LivingEntity entity2 && entity2 != mc.player && (entity2.getHealth() <= 0.0F || entity2.deathTime > 0)) {
                    this.onEntityDeath(entity2);
                }
            }
        }
    }

    private void onEntityDeath(LivingEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (entity != null && entity != mc.player) {
            long now = System.currentTimeMillis();
            int id = entity.getId();
            if (now - this.map.getOrDefault(id, 0L) >= 2000L) {
                this.map.put(id, now);
                ClientColor color = this.color1.getColor();
                ClientColor color2 = this.color2.getColor();
                if (this.mode.isSelected(this.soul)) {
                    this.id_6996(entity, color, color2);
                } else if (this.mode.isSelected(this.particles)) {
                    this.id_1728(entity, color);
                } else if (this.mode.isSelected(this.lightning)) {
                    this.Cls_253(entity, color);
                }
            }
        }
    }

    private boolean id_6999() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.mode.isSelected(this.soul);
        }
    }

    private boolean id_7091() {
        return this.mode.isSelected(this.lightning);
    }

    private void onEntityDeath(EntityDeathEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity != null && entity != mc.player) {
            this.onEntityDeath(entity);
        }
    }
}
