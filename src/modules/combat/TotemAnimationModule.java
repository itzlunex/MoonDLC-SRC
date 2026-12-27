package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToLongFunction;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "TotemAnimation", category = ModuleCategory.COMBAT, desc = "Renders a soul model when a player pops a totem")
public class TotemAnimationModule extends ModuleBase {
    private static TotemAnimationModule instance;
    private static final ThreadLocal THREAD_LOCAL = new ThreadLocal();
    public final ModeSetting style = new ModeSetting(this, "Style");
    public final ModeOption texture = new ModeOption(this.style, "Texture");
    public final ModeOption classic = new ModeOption(this.style, "Classic");
    public final ModeOption detailed = new ModeOption(this.style, "Detailed");
    public final ModeOption mirror = new ModeOption(this.style, "Mirror");
    public final ModeOption liquid = new ModeOption(this.style, "Liquid");
    public final ModeOption glass = new ModeOption(this.style, "Glass");
    public final ModeOption smoke = new ModeOption(this.style, "Smoke");
    public final ModeOption solid = new ModeOption(this.style, "Solid");
    public final BooleanSetting self = new BooleanSetting(this, "Self").defaultValue(true);
    public final BooleanSetting friends = new BooleanSetting(this, "Friends").defaultValue(true);
    public final BooleanSetting others = new BooleanSetting(this, "Others").defaultValue(true);
    public final BooleanSetting selfFirstPerson = new BooleanSetting(this, "Self First Person", this::id_10573).defaultValue(false);
    public final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    public final ModeOption target = new ModeOption(this.colorMode, "Target");
    public final ModeOption theme = new ModeOption(this.colorMode, "Theme");
    public final ModeOption custom = new ModeOption(this.colorMode, "Custom");
    public final ColorSetting customColor = new ColorSetting(this, "Custom Color", this::id_11573)
        .defaultColor(
            new ClientColor(
                110.0F,
                185.0F,
                255.0F,
                210.0F
            )
        );
    public final ColorSetting selfColor = new ColorSetting(this, "Self Color", this::id_9241)
        .defaultColor(
            new ClientColor(
                135.0F,
                190.0F,
                255.0F,
                220.0F
            )
        );
    public final ColorSetting friendColor = new ColorSetting(this, "Friend Color", this::id_11574)
        .defaultColor(
            new ClientColor(
                85.0F,
                235.0F,
                120.0F,
                220.0F
            )
        );
    public final ColorSetting otherColor = new ColorSetting(this, "Other Color", this::id_7837)
        .defaultColor(
            new ClientColor(
                255.0F,
                95.0F,
                110.0F,
                220.0F
            )
        );
    public final SliderSetting alpha = new SliderSetting(this, "Alpha")
        .min(10.0F)
        .max(255.0F)
        .step(5.0F)
        .defaultValue(155.0F);
    public final SliderSetting duration = new SliderSetting(this, "Duration")
        .min(0.5F)
        .max(7.0F)
        .step(0.1F)
        .defaultValue(2.4F);
    public final SliderSetting riseSpeed = new SliderSetting(this, "Rise Speed")
        .min(0.0F)
        .max(2.4F)
        .step(0.02F)
        .defaultValue(0.72F);
    public final SliderSetting scale = new SliderSetting(this, "Scale")
        .min(0.45F)
        .max(1.8F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting fadeTime = new SliderSetting(this, "Fade Time")
        .min(0.0F)
        .max(1600.0F)
        .step(20.0F)
        .defaultValue(420.0F);
    public final SliderSetting bobbing = new SliderSetting(this, "Bobbing")
        .min(0.0F)
        .max(0.25F)
        .step(0.005F)
        .defaultValue(0.035F);
    public final SliderSetting spin = new SliderSetting(this, "Spin")
        .min(-180.0F)
        .max(180.0F)
        .step(5.0F)
        .defaultValue(0.0F);
    public final SliderSetting maxDistance = new SliderSetting(this, "Max Distance")
        .min(16.0F)
        .max(160.0F)
        .step(4.0F)
        .defaultValue(72.0F);
    public final SliderSetting maxSouls = new SliderSetting(this, "Max Souls")
        .min(1.0F)
        .max(32.0F)
        .step(1.0F)
        .defaultValue(12.0F);
    public final BooleanSetting throughWalls = new BooleanSetting(this, "Through Walls").defaultValue(true);
    public final BooleanSetting fullBright = new BooleanSetting(this, "Full Bright").defaultValue(true);
    public final BooleanSetting equipment = new BooleanSetting(this, "Equipment").defaultValue(false);
    public final SliderSetting fillAlpha = new SliderSetting(this, "Fill Alpha", this::id_9690)
        .min(5.0F)
        .max(200.0F)
        .step(5.0F)
        .defaultValue(45.0F);
    public final SliderSetting lineWidth = new SliderSetting(this, "Line Width", this::id_11577)
        .min(0.0F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(1.4F);
    public final SliderSetting layers = new SliderSetting(this, "Layers", this::id_7591).min(1.0F).max(3.0F).step(1.0F).defaultValue(1.0F);
    public final SliderSetting tintStrength = new SliderSetting(this, "Tint Strength", this::Cls_403)
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.34F);
    public final SliderSetting colorOpacity = new SliderSetting(this, "Color Opacity", this::id_2989)
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.75F);
    public final SliderSetting liquidDistortion = new SliderSetting(this, "Liquid Distortion", this::id_4096)
        .min(0.0F)
        .max(0.08F)
        .step(0.002F)
        .defaultValue(0.024F);
    public final SliderSetting liquidSpeed = new SliderSetting(this, "Liquid Speed", this::id_6506)
        .min(0.05F)
        .max(1.0F)
        .step(0.01F)
        .defaultValue(0.16F);
    public final ColorSetting solidColor = new ColorSetting(this, "Solid Color", this::id_11578)
        .defaultColor(
            new ClientColor(
                95.0F,
                185.0F,
                255.0F,
                220.0F
            )
        );
    public final SliderSetting glassBlur = new SliderSetting(this, "Glass Blur", this::id_11579)
        .min(4.0F)
        .max(120.0F)
        .step(2.0F)
        .defaultValue(36.0F);
    public final SliderSetting glassRefraction = new SliderSetting(this, "Glass Refraction", this::id_5922)
        .min(0.0F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.65F);
    public final SliderSetting glassBrightness = new SliderSetting(this, "Glass Brightness", this::id_10325)
        .min(0.5F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(1.12F);
    public final BooleanSetting glassChromatic = new BooleanSetting(this, "Glass Chromatic", this::id_11580).defaultValue(true);
    public final ColorSetting smokeColor = new ColorSetting(this, "Smoke Color", this::id_4385)
        .defaultColor(
            new ClientColor(
                155.0F,
                170.0F,
                180.0F,
                210.0F
            )
        );
    public final SliderSetting smokeIntensity = new SliderSetting(this, "Smoke Intensity", this::id_11581)
        .min(0.1F)
        .max(3.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting smokeSpeed = new SliderSetting(this, "Smoke Speed", this::id_8071)
        .min(0.05F)
        .max(2.0F)
        .step(0.01F)
        .defaultValue(0.45F);
    public final List<TotemGhost> totemGhosts = new ArrayList<>();
    public final TotemChamsRenderer totemChamsRenderer = new TotemChamsRenderer();
    public final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    public final EventListener<TickEvent> tickListener = this::onTick;
    public final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_0781 = -1644194780;
    private static final int id_0678 = -1255328870;

    public TotemAnimationModule() {
        instance = this;
        instance = this;
    }

    @Override
    public void onEnable() {
        this.totemGhosts.clear();
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.totemGhosts.clear();
        this.totemChamsRenderer.updateSimpleFramebuffer();
        THREAD_LOCAL.remove();
    }

    public boolean id_9241() {
        int var6 = this.colorMode.getSelected() != this.target ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 63621;
        }

        return var6 != 0;
    }

    public boolean id_10325() {
        return !this.isGlass();
    }

    public void onPacketReceive(PacketReceiveEvent event) {
        if (event.getPacket() instanceof EntityStatusS2CPacket packet && packet.getStatus() == 35) {
            mc.execute(() -> this.id_6884(packet));
        }
    }

    public boolean id_7837() {
        return this.colorMode.getSelected() != this.target;
    }

    public void trimGhosts() {
        int maxSouls = 0;

        if (LauncherSession.isTampered()) {
            throw null;
        }

        maxSouls = Math.max(1, Math.round(this.maxSouls.getValue()));
        if (this.totemGhosts.size() <= maxSouls) {
            return;
        }

        this.totemGhosts.sort(java.util.Comparator.comparingLong(TotemGhost::spawnTime));
        while (this.totemGhosts.size() > maxSouls) {
            this.totemGhosts.removeFirst();
        }
    }

    public TotemTargetKind computeTotemTargetKind(AbstractClientPlayerEntity player) {
        if (player == mc.player) {
            return TotemTargetKind.SELF;
        }

        boolean friend = Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString());
        return friend ? TotemTargetKind.FRIEND : TotemTargetKind.OTHER;
    }

    public void setThreadLocal(TotemGhost totemGhost, float var2) {
        THREAD_LOCAL.set(new TotemChamsStyle(this, totemGhost, var2));
    }

    public boolean Cls_403() {
        return !this.isShaderStyle();
    }

    public boolean id_4385() {
        int var4 = !this.isSmoke() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 26989;
        }

        return var4 != 0;
    }

    public void Cls_072(Entity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (entity instanceof AbstractClientPlayerEntity player && mc.world != null && mc.player != null) {
            TotemTargetKind target = this.computeTotemTargetKind(player);
            if (target != TotemTargetKind.SELF || this.self.isEnabled() && (this.selfFirstPerson.isEnabled() || mc.options.getPerspective() != Perspective.FIRST_PERSON)) {
                if (target != TotemTargetKind.FRIEND || this.friends.isEnabled()) {
                    if (target != TotemTargetKind.OTHER || this.others.isEnabled()) {
                        if (mc.getEntityRenderDispatcher().getRenderer(player) instanceof PlayerEntityRenderer renderer) {
                            PlayerEntityRenderState state = renderer.createRenderState();
                            renderer.updateRenderState(player, state, 1.0F);
                            Vec3d position = new Vec3d(state.x, state.y, state.z);
                            this.id_11588(state);
                            this.totemGhosts.add(new TotemGhost(player, renderer, state, position, target, player.getName().getString(), System.currentTimeMillis(), this.totemGhosts.size()));
                            this.trimGhosts();
                        }
                    }
                }
            }
        }
    }

    public void onTick(TickEvent event) {
        if (mc.player == null) {
            this.totemGhosts.clear();
        } else {
            long now = System.currentTimeMillis();
            long durationMillis = this.getDurationMillis();
            double var6 = this.maxDistance.getValue() * this.maxDistance.getValue();
            Vec3d pos = mc.player.getPos();
            Iterator iterator = this.totemGhosts.iterator();

            while (iterator.hasNext()) {
                TotemGhost totemGhost = (TotemGhost)iterator.next();
                if (now - totemGhost.spawnTime() >= durationMillis || totemGhost.position().squaredDistanceTo(pos) > var6) {
                    iterator.remove();
                }
            }

            this.trimGhosts();
        }
    }

    public boolean id_8071() {
        return !this.isSmoke();
    }

    public boolean id_9690() {
        return !this.isDetailed();
    }

    public boolean id_6506() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.isLiquid();
        }
    }

    public boolean id_10573() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.self.isEnabled();
    }

    public static TotemAnimationModule getInstance() {
        return instance;
    }

    public boolean id_11574() {
        return this.colorMode.getSelected() != this.target;
    }

    public boolean id_11573() {
        return this.colorMode.getSelected() != this.custom;
    }

    public boolean id_2989() {
        int var5 = !this.isShaderStyle() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 35205;
        }

        return var5 != 0;
    }

    public boolean id_11577() {
        return !this.isDetailed();
    }

    public boolean id_7591() {
        return !this.id_8306();
    }

    public boolean id_5922() {
        return !this.isGlass();
    }

    public boolean id_11579() {
        int var5 = !this.isGlass() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 22800;
        }

        return var5 != 0;
    }

    public boolean id_11580() {
        int var5 = !this.isGlass() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 30419;
        }

        return var5 != 0;
    }

    public boolean id_11578() {
        return !this.isSolid();
    }

    public boolean id_4096() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.isLiquid();
        }
    }

    public boolean id_11581() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.isSmoke();
        }
    }

    public void onRender3D(Render3DEvent event) {
        if (!this.totemGhosts.isEmpty() && mc.gameRenderer != null) {
            Vec3d pos = mc.gameRenderer.getCamera().getPos();
            Immediate entityVertexConsumers = mc.getBufferBuilders().getEntityVertexConsumers();
            long now = System.currentTimeMillis();
            long durationMillis = this.getDurationMillis();

            for (TotemGhost totemGhost : List.copyOf(this.totemGhosts)) {
                float var10 = totemGhost.alphaFactor(now, durationMillis, this.fadeTime.getValue());
                if (!(var10 <= 0.01F)) {
                    float var11 = (float)(now - totemGhost.spawnTime()) / 1000.0F;
                    float value = MathHelper.clamp((float)(now - totemGhost.spawnTime()) / (float)durationMillis, 0.0F, 1.0F);
                    double var13 = this.riseSpeed.getValue() * var11;
                    double var15 = Math.sin(
                            value
                                * 3.141592653589793
                                * 2.0
                        )
                        * this.bobbing.getValue();
                    float x = this.scale.getValue()
                        * (0.96F + easeOutCubic(value) * 0.04F);
                    int var18 = this.fullBright.isEnabled() ? 15728880 : mc.getEntityRenderDispatcher().getLight(totemGhost.player(), event.getTickDelta());
                    event.getMatrices().push();
                    event.getMatrices()
                        .translate(
                            totemGhost.position().x - pos.x,
                            totemGhost.position().y + var13 + var15 - pos.y,
                            totemGhost.position().z - pos.z
                        );
                    if (this.spin.getValue() != 0.0F) {
                        event.getMatrices().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var11 * this.spin.getValue()));
                    }

                    if (x != 1.0F) {
                        event.getMatrices().scale(x, x, x);
                    }

                    this.setThreadLocal(totemGhost, var10);

                    try {
                        totemGhost.renderer().render(totemGhost.state(), event.getMatrices(), entityVertexConsumers, var18);
                    } finally {
                        this.id_10530();
                        event.getMatrices().pop();
                    }
                }
            }

            entityVertexConsumers.draw();
        }
    }

    public void id_11588(PlayerEntityRenderState state) {
        state.displayName = null;
        state.customName = null;
        state.nameLabelPos = null;
        state.leashData = null;
        state.onFire = false;
        state.hurt = false;
        state.hasOutline = false;
        state.invisible = false;
        state.invisibleToPlayer = false;
        state.positionOffset = Vec3d.ZERO;
        state.stuckArrowCount = 0;
        state.stingerCount = 0;
        state.handSwinging = false;
        state.capeVisible = false;
        if (!this.equipment.isEnabled()) {
            state.equippedHeadStack = ItemStack.EMPTY;
            state.equippedChestStack = ItemStack.EMPTY;
            state.equippedLegsStack = ItemStack.EMPTY;
            state.equippedFeetStack = ItemStack.EMPTY;
            state.rightHandItemState.clear();
            state.leftHandItemState.clear();
            state.headItemRenderState.clear();
            state.spyglassState.clear();
        }
    }

    public static TotemChamsStyle getThreadLocal() {
        return (TotemChamsStyle)THREAD_LOCAL.get();
    }

    public void id_10530() {
        THREAD_LOCAL.remove();
    }

    public static int id_11593(int var0) {
        TotemChamsStyle threadLocal = (TotemChamsStyle)THREAD_LOCAL.get();
        return threadLocal == null ? var0 : threadLocal.id_8307(var0);
    }

    public static boolean id_7748() {
        TotemChamsStyle threadLocal = (TotemChamsStyle)THREAD_LOCAL.get();
        return threadLocal != null && threadLocal.id_8320();
    }

    public ClientColor computeColor(TotemGhost totemGhost) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.colorMode.getSelected() == this.theme) {
            return ThemeColorSetting.AutoToolModule();
        }

        if (this.colorMode.getSelected() == this.custom) {
            return this.customColor.getColor();
        }

        return switch (totemGhost.target().ordinal()) {
            case 0 -> this.selfColor.getColor();
            case 1 -> this.friendColor.getColor();
            case 2 -> this.otherColor.getColor();
            default -> throw new MatchException(null, null);
        };
    }

    public static boolean id_8386() {
        return THREAD_LOCAL.get() != null;
    }

    public void drawPlayerEntityModel(MatrixStack matrices, PlayerEntityModel playerEntityModel, PlayerEntityRenderState playerEntityRenderState) {
        TotemChamsStyle threadLocal = (TotemChamsStyle)THREAD_LOCAL.get();
        if (threadLocal != null && threadLocal.id_8305()) {
            this.totemChamsRenderer.drawPlayerEntityModel(matrices, playerEntityModel, threadLocal);
        }
    }

    public static RenderLayer computeRenderLayer(Identifier id, RenderLayer renderLayer) {
        TotemChamsStyle threadLocal = (TotemChamsStyle)THREAD_LOCAL.get();
        return threadLocal == null ? renderLayer : threadLocal.computeRenderLayer(id, renderLayer);
    }

    public boolean isDetailed() {
        return this.style.getSelected() == this.detailed;
    }

    public boolean isMirror() {
        return this.style.getSelected() == this.mirror;
    }

    public boolean isLiquid() {
        return this.style.getSelected() == this.liquid;
    }

    public boolean isSmoke() {
        return this.style.getSelected() == this.smoke;
    }

    public boolean isShaderStyle() {
        return this.isMirror() || this.isLiquid() || this.isGlass() || this.isSmoke();
    }

    public int getDurationMillis() {
        return Math.max(1, Math.round(this.duration.getValue() * 1000.0F));
    }

    public static float easeOutCubic(float value) {
        float value2 = MathHelper.clamp(value, 0.0F, 1.0F);
        return 1.0F - (float)Math.pow(1.0F - value2, 3.0);
    }

    public void id_6884(EntityStatusS2CPacket packet) {
        if (mc.world != null) {
            Entity entity = packet.getEntity(mc.world);
            if (entity != null) {
                this.Cls_072(entity);
            }
        }
    }

    public boolean isSolid() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.style.getSelected() == this.solid;
        }
    }

    public boolean id_8306() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return this.isDetailed() || this.isShaderStyle() || this.isSolid();
        }
    }

    public boolean isGlass() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.style.getSelected() == this.glass;
        }
    }
}
