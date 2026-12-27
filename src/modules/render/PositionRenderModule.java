package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Position Render", category = ModuleCategory.RENDER, desc = "Periodically renders static player models at their past positions")
public class PositionRenderModule extends ModuleBase {
    private static PositionRenderModule instance;
    private static ThreadLocal threadLocal = new ThreadLocal();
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
    public final BooleanSetting friends = new BooleanSetting(this, "Friends").defaultValue(false);
    public final BooleanSetting others = new BooleanSetting(this, "Others").defaultValue(false);
    public final BooleanSetting selfFirstPerson = new BooleanSetting(this, "Self First Person", this::id_10064).defaultValue(false);
    public final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    public final ModeOption target = new ModeOption(this.colorMode, "Target");
    public final ModeOption theme = new ModeOption(this.colorMode, "Theme");
    public final ModeOption custom = new ModeOption(this.colorMode, "Custom");
    public final ColorSetting customColor = new ColorSetting(this, "Custom Color", this::id_2909)
        .defaultColor(
            new ClientColor(
                110.0F,
                185.0F,
                255.0F,
                210.0F
            )
        );
    public final ColorSetting selfColor = new ColorSetting(this, "Self Color", this::id_5824)
        .defaultColor(
            new ClientColor(
                135.0F,
                190.0F,
                255.0F,
                220.0F
            )
        );
    public final ColorSetting friendColor = new ColorSetting(this, "Friend Color", this::id_10071)
        .defaultColor(
            new ClientColor(
                85.0F,
                235.0F,
                120.0F,
                220.0F
            )
        );
    public final ColorSetting otherColor = new ColorSetting(this, "Other Color", this::id_1649)
        .defaultColor(
            new ClientColor(
                255.0F,
                95.0F,
                110.0F,
                220.0F
            )
        );
    public final SliderSetting intervalMs = new SliderSetting(this, "Interval (ms)")
        .min(50.0F)
        .max(5000.0F)
        .step(50.0F)
        .defaultValue(500.0F);
    public final SliderSetting durationS = new SliderSetting(this, "Duration (s)")
        .min(0.5F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    public final SliderSetting alpha = new SliderSetting(this, "Alpha")
        .min(10.0F)
        .max(255.0F)
        .step(5.0F)
        .defaultValue(155.0F);
    public final SliderSetting scale = new SliderSetting(this, "Scale")
        .min(0.5F)
        .max(1.5F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting fadeTimeMs = new SliderSetting(this, "Fade Time (ms)")
        .min(0.0F)
        .max(2000.0F)
        .step(50.0F)
        .defaultValue(400.0F);
    public final SliderSetting maxDistance = new SliderSetting(this, "Max Distance")
        .min(16.0F)
        .max(160.0F)
        .step(4.0F)
        .defaultValue(72.0F);
    public final SliderSetting maxGhosts = new SliderSetting(this, "Max Ghosts")
        .min(1.0F)
        .max(100.0F)
        .step(1.0F)
        .defaultValue(30.0F);
    public final BooleanSetting throughWalls = new BooleanSetting(this, "Through Walls").defaultValue(true);
    public final BooleanSetting fullBright = new BooleanSetting(this, "Full Bright").defaultValue(true);
    public final BooleanSetting equipment = new BooleanSetting(this, "Equipment").defaultValue(false);
    public final BooleanSetting onlyWhenMoving = new BooleanSetting(this, "Only When Moving").defaultValue(true);
    public final SliderSetting fillAlpha = new SliderSetting(this, "Fill Alpha", this::id_10076)
        .min(5.0F)
        .max(200.0F)
        .step(5.0F)
        .defaultValue(45.0F);
    public final SliderSetting lineWidth = new SliderSetting(this, "Line Width", this::id_6018)
        .min(0.0F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(1.4F);
    public final SliderSetting layers = new SliderSetting(this, "Layers", this::id_1288)
        .min(1.0F)
        .max(3.0F)
        .step(1.0F)
        .defaultValue(1.0F);
    public final SliderSetting tintStrength = new SliderSetting(this, "Tint Strength", this::id_10080)
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.34F);
    public final SliderSetting colorOpacity = new SliderSetting(this, "Color Opacity", this::id_10082)
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.75F);
    public final SliderSetting liquidDistortion = new SliderSetting(this, "Liquid Distortion", this::Cls_776)
        .min(0.0F)
        .max(0.08F)
        .step(0.002F)
        .defaultValue(0.024F);
    public final SliderSetting liquidSpeed = new SliderSetting(this, "Liquid Speed", this::id_9497)
        .min(0.05F)
        .max(1.0F)
        .step(0.01F)
        .defaultValue(0.16F);
    public final ColorSetting solidColor = new ColorSetting(this, "Solid Color", this::id_9079)
        .defaultColor(
            new ClientColor(
                95.0F,
                185.0F,
                255.0F,
                220.0F
            )
        );
    public final SliderSetting glassBlur = new SliderSetting(this, "Glass Blur", this::id_7077)
        .min(4.0F)
        .max(120.0F)
        .step(2.0F)
        .defaultValue(36.0F);
    public final SliderSetting glassRefraction = new SliderSetting(this, "Glass Refraction", this::id_10085)
        .min(0.0F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.65F);
    public final SliderSetting glassBrightness = new SliderSetting(this, "Glass Brightness", this::id_3857)
        .min(0.5F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(1.12F);
    public final BooleanSetting glassChromatic = new BooleanSetting(this, "Glass Chromatic", this::id_5249).defaultValue(true);
    public final ColorSetting smokeColor = new ColorSetting(this, "Smoke Color", this::id_3993)
        .defaultColor(
            new ClientColor(
                155.0F,
                170.0F,
                180.0F,
                210.0F
            )
        );
    public final SliderSetting smokeIntensity = new SliderSetting(this, "Smoke Intensity", this::id_10089)
        .min(0.1F)
        .max(3.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting smokeSpeed = new SliderSetting(this, "Smoke Speed", this::id_10090)
        .min(0.05F)
        .max(2.0F)
        .step(0.01F)
        .defaultValue(0.45F);
    public final List<PositionGhost> positionGhosts = new ArrayList<>();
    public final Map<Object, Long> map = new WeakHashMap<>();
    public final Map map2 = new WeakHashMap();
    public final ChamsRenderer chamsRenderer = new ChamsRenderer();
    public final EventListener<TickEvent> tickListener = this::onTick;
    public final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_10097 = 1523495626;
    private static final int id_5617 = -1229467275;

    public PositionRenderModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        this.positionGhosts.clear();
        this.map.clear();
        this.map2.clear();
    }

    @Override
    public void onDisable() {
        this.positionGhosts.clear();
        this.map.clear();
        this.map2.clear();
        this.chamsRenderer.updateSimpleFramebuffer();
        threadLocal.remove();
    }

    public PositionTargetKind computePositionTargetKind(AbstractClientPlayerEntity player) {
        if (player == mc.player) {
            return PositionTargetKind.SELF;
        }

        boolean friend = Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString());
        return friend ? PositionTargetKind.FRIEND : PositionTargetKind.OTHER;
    }

    public boolean id_2909() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return this.colorMode.getSelected() != this.custom;
        }
    }

    public boolean id_9079() {
        return !this.isSolid();
    }

    public boolean id_9497() {
        return !this.isLiquid();
    }

    public void trimGhosts() {
        int maxGhosts = 0;

        maxGhosts = Math.max(1, Math.round(this.maxGhosts.getValue()));
        if (this.positionGhosts.size() <= maxGhosts) {
            return;
        }

        this.positionGhosts.sort(Comparator.comparingLong(PositionGhost::spawnTime));
        while (this.positionGhosts.size() > maxGhosts) {
            this.positionGhosts.removeFirst();
        }
    }

    public static PositionChamsStyle getThreadLocal() {
        return (PositionChamsStyle)threadLocal.get();
    }

    public static boolean id_8074() {
        PositionChamsStyle threadLocal2 = (PositionChamsStyle)threadLocal.get();
        return threadLocal2 != null && threadLocal2.id_10112();
    }

    public boolean id_1649() {
        return this.colorMode.getSelected() != this.target;
    }

    public boolean isGlass() {
        return this.style.getSelected() == this.glass;
    }

    public void id_10114() {
        threadLocal.remove();
    }

    public boolean isShaderStyle() {
        int var5 = !this.isMirror() && !this.isLiquid() && !this.isGlass() && !this.isSmoke() ? 0 : 1;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 34525;
        }

        return var5 != 0;
    }

    public boolean id_10064() {
        return !this.self.isEnabled();
    }

    public boolean id_5824() {
        return this.colorMode.getSelected() != this.target;
    }

    public static PositionRenderModule getInstance() {
        return instance;
    }

    public boolean id_10071() {
        return this.colorMode.getSelected() != this.target;
    }

    public boolean id_10076() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.isDetailed();
        }
    }

    public boolean id_6018() {
        return !this.isDetailed();
    }

    public boolean id_7077() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.isGlass();
    }

    public boolean id_1288() {
        return !this.id_10118();
    }

    public boolean id_10080() {
        return !this.isShaderStyle();
    }

    public boolean id_10082() {
        return !this.isShaderStyle();
    }

    public boolean Cls_776() {
        return !this.isLiquid();
    }

    public void onTick(TickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null) {
            long now = System.currentTimeMillis();
            long durationMillis = this.getDurationMillis();
            double var6 = this.maxDistance.getValue() * this.maxDistance.getValue();
            Vec3d pos = mc.player.getPos();
            Iterator iterator = this.positionGhosts.iterator();

            while (iterator.hasNext()) {
                PositionGhost positionGhost = (PositionGhost)iterator.next();
                if (now - positionGhost.spawnTime() >= durationMillis || positionGhost.position().squaredDistanceTo(pos) > var6) {
                    iterator.remove();
                }
            }

            long intervalMs = this.getIntervalMs();

            for (AbstractClientPlayerEntity player : mc.world.getPlayers()) {
                PositionTargetKind target = this.computePositionTargetKind(player);
                if (target != null
                    && (target != PositionTargetKind.SELF || this.self.isEnabled())
                    && (target != PositionTargetKind.FRIEND || this.friends.isEnabled())
                    && (target != PositionTargetKind.OTHER || this.others.isEnabled())
                    && !player.isInvisible()
                    && player.isAlive()) {
                    long var15 = this.map.getOrDefault(player, 0L);
                    if (now - var15 >= intervalMs) {
                        Vec3d pos2 = player.getPos();
                        Vec3d vec = (Vec3d)this.map2.get(player);
                        if (!this.onlyWhenMoving.isEnabled()
                            || vec == null
                            || !(pos2.squaredDistanceTo(vec) < 0.01)) {
                            this.id_5665(player, target, now);
                            this.map.put(player, now);
                            this.map2.put(player, pos2);
                        }
                    }
                }
            }

            this.trimGhosts();
        } else {
            this.positionGhosts.clear();
            this.map.clear();
            this.map2.clear();
        }
    }

    public void onRender3D(Render3DEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (!this.positionGhosts.isEmpty() && mc.gameRenderer != null) {
            Vec3d pos = mc.gameRenderer.getCamera().getPos();
            Immediate entityVertexConsumers = mc.getBufferBuilders().getEntityVertexConsumers();
            long now = System.currentTimeMillis();
            long durationMillis = this.getDurationMillis();

            for (PositionGhost positionGhost : List.copyOf(this.positionGhosts)) {
                float var10 = positionGhost.alphaFactor(now, durationMillis, this.fadeTimeMs.getValue());
                if (!(var10 <= 0.01F)) {
                    int var11 = this.fullBright.isEnabled() ? 15728880 : mc.getEntityRenderDispatcher().getLight(positionGhost.player(), event.getTickDelta());
                    event.getMatrices().push();
                    event.getMatrices()
                        .translate(
                            positionGhost.position().x - pos.x,
                            positionGhost.position().y - pos.y,
                            positionGhost.position().z - pos.z
                        );
                    float scale = this.scale.getValue();
                    if (scale != 1.0F) {
                        event.getMatrices().scale(scale, scale, scale);
                    }

                    this.setThreadLocal(positionGhost, var10);

                    try {
                        positionGhost.renderer().render(positionGhost.state(), event.getMatrices(), entityVertexConsumers, var11);
                    } finally {
                        this.id_10114();
                        event.getMatrices().pop();
                    }
                }
            }

            entityVertexConsumers.draw();
        }
    }

    public boolean id_10085() {
        return !this.isGlass();
    }

    public boolean id_3993() {
        return !this.isSmoke();
    }

    public boolean id_3857() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.isGlass();
        }
    }

    public boolean id_10090() {
        return !this.isSmoke();
    }

    public boolean id_5249() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.isGlass();
        }
    }

    public boolean id_10089() {
        return !this.isSmoke();
    }

    public void id_2038(PlayerEntityRenderState state) {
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

    public void id_5665(AbstractClientPlayerEntity player, PositionTargetKind target, long spawnTime) {
        if (target != PositionTargetKind.SELF || this.selfFirstPerson.isEnabled() || mc.options.getPerspective() != Perspective.FIRST_PERSON) {
            if (mc.getEntityRenderDispatcher().getRenderer(player) instanceof PlayerEntityRenderer renderer) {
                PlayerEntityRenderState state = renderer.createRenderState();
                renderer.updateRenderState(player, state, 1.0F);
                Vec3d position = new Vec3d(state.x, state.y, state.z);
                this.id_2038(state);
                this.positionGhosts.add(new PositionGhost(player, renderer, state, position, target, player.getName().getString(), spawnTime));
                this.trimGhosts();
            }
        }
    }

    public static boolean id_10124() {
        return threadLocal.get() != null;
    }

    public ClientColor computeColor(PositionGhost positionGhost) {
        if (this.colorMode.getSelected() == this.theme) {
            return ThemeColorSetting.AutoToolModule();
        }

        if (this.colorMode.getSelected() == this.custom) {
            return this.customColor.getColor();
        }

        return switch (positionGhost.target().ordinal()) {
            case 0 -> this.selfColor.getColor();
            case 1 -> this.friendColor.getColor();
            case 2 -> this.otherColor.getColor();
            default -> throw new MatchException(null, null);
        };
    }

    public int getIntervalMs() {
        return Math.max(1, Math.round(this.intervalMs.getValue()));
    }

    public static RenderLayer computeRenderLayer(Identifier id, RenderLayer renderLayer) {
        PositionChamsStyle threadLocal2 = (PositionChamsStyle)threadLocal.get();
        return threadLocal2 == null ? renderLayer : threadLocal2.computeRenderLayer(id, renderLayer);
    }

    public boolean isDetailed() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return this.style.getSelected() == this.detailed;
    }

    public int getDurationMillis() {
        return Math.max(1, Math.round(this.durationS.getValue() * 1000.0F));
    }

    public void setThreadLocal(PositionGhost positionGhost, float var2) {
        threadLocal.set(new PositionChamsStyle(this, positionGhost, var2));
    }

    public boolean isMirror() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return this.style.getSelected() == this.mirror;
        }
    }

    public static int id_10131(int var0) {
        PositionChamsStyle threadLocal2 = (PositionChamsStyle)threadLocal.get();
        return threadLocal2 == null ? var0 : threadLocal2.id_10132(var0);
    }

    public void drawPlayerEntityModel(MatrixStack matrices, PlayerEntityModel playerEntityModel, PlayerEntityRenderState playerEntityRenderState) {
        PositionChamsStyle threadLocal2 = (PositionChamsStyle)threadLocal.get();
        if (threadLocal2 != null && threadLocal2.id_9234()) {
            this.chamsRenderer.drawPlayerEntityModel(matrices, playerEntityModel, threadLocal2);
        }
    }

    public boolean isSolid() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return this.style.getSelected() == this.solid;
        }
    }

    public static float id_10134(float value) {
        float value2 = MathHelper.clamp(value, 0.0F, 1.0F);
        return 1.0F - (float)Math.pow(1.0F - value2, 3.0);
    }

    public boolean isLiquid() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.style.getSelected() == this.liquid;
        }
    }

    public boolean id_10118() {
        return this.isDetailed() || this.isShaderStyle() || this.isSolid();
    }

    public boolean isSmoke() {
        return this.style.getSelected() == this.smoke;
    }
}
