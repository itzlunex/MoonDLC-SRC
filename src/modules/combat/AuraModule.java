package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.Window;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import org.lwjgl.glfw.GLFW;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Aura", category = ModuleCategory.COMBAT, desc = "Automatically attacks nearby entities")
public class AuraModule extends ModuleBase {
    private static AuraModule instance;
    private long moondlc$lastDebugLog;

    public AuraModule() {
        instance = this;
    }
    public final ModeSetting rotation = new AuraTestModeSetting(this, this, "Rotation");
    public final ModeOption holyWorld = new ModeOption(this.rotation, "HolyWorld").select();
    public final ModeOption sloth = new ModeOption(this.rotation, "Sloth");
    public final ModeOption funTime = new ModeOption(this.rotation, "FunTime");
    public final ModeOption polar = new ModeOption(this.rotation, "Polar");
    public final ModeOption matrix = new ModeOption(this.rotation, "Matrix");
    public final ModeOption neuro = new ModeOption(this.rotation, "Neuro");
    public final ModeOption legit = new ModeOption(this.rotation, "Legit");
    public final ModeOption smooth = new ModeOption(this.rotation, "Smooth");
    public final ModeSetting auraMode = new AuraPresetSetting(this, this, "Aura Mode");
    public final ModeOption blatant = new ModeOption(this.auraMode, "Blatant").select();
    public final ModeOption normal = new ModeOption(this.auraMode, "Normal");
    public final ModeSetting combatVersion = new ModeSetting(this, "Combat Version");
    public final ModeOption modeOption = new ModeOption(this.combatVersion, "1.9+").select();
    public final ModeOption option = new ModeOption(this.combatVersion, "1.8");
    public final SliderSetting attackRange = new SliderSetting(this, "Attack Range")
        .min(2.0F)
        .max(6.0F)
        .step(0.1F)
        .defaultValue(3.0F);
    public final SliderSetting aimRange = new SliderSetting(this, "Aim Range")
        .min(0.0F)
        .max(9.0F)
        .step(0.1F)
        .defaultValue(1.5F);
    public final SliderSetting fov = new SliderSetting(this, "FOV")
        .min(30.0F)
        .max(360.0F)
        .step(5.0F)
        .defaultValue(360.0F);
    public final MultiSelectSetting targets = new MultiSelectSetting(this, "Targets");
    public final MultiSelectOption players = new MultiSelectOption(this.targets, "Players").select();
    public final MultiSelectOption mobs = new MultiSelectOption(this.targets, "Mobs");
    public final MultiSelectOption animals = new MultiSelectOption(this.targets, "Animals");
    public final MultiSelectOption invisibles = new MultiSelectOption(this.targets, "Invisibles").select();
    public final MultiSelectOption nakedPlayers = new MultiSelectOption(this.targets, "Naked Players").select();
    public final ModeSetting criticals = new ModeSetting(this, "Criticals");
    public final ModeOption adaptive = new ModeOption(this.criticals, "Adaptive").select();
    public final ModeOption always = new ModeOption(this.criticals, "Always");
    public final ModeOption none = new ModeOption(this.criticals, "None");
    public final ModeSetting aimPoint = new ModeSetting(this, "Aim Point");
    public final ModeOption nearest = new ModeOption(this.aimPoint, "Nearest").select();
    public final ModeOption center = new ModeOption(this.aimPoint, "Center");
    public final ModeOption multipoint = new ModeOption(this.aimPoint, "Multipoint");
    public final ModeOption head = new ModeOption(this.aimPoint, "Head");
    public final ModeOption body = new ModeOption(this.aimPoint, "Body");
    public final BooleanSetting predict = new BooleanSetting(this, "Predict").defaultValue(true);
    public final SliderSetting predictValue = new SliderSetting(this, "Predict Value", this::id_7650)
        .min(0.0F)
        .max(4.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    public final SliderSetting reachBuffer = new SliderSetting(this, "Reach Buffer")
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.2F);
    public final BooleanSetting rotationEta = new BooleanSetting(this, "Rotation ETA").defaultValue(true);
    public final BooleanSetting entityRaycast = new BooleanSetting(this, "Entity Raycast").defaultValue(true);
    public final BooleanSetting dynamicSafeReach = new BooleanSetting(this, "Dynamic Safe Reach").defaultValue(true);
    public final BooleanSetting predictCriticals = new BooleanSetting(this, "Predict Criticals", this::isCriticals).defaultValue(true);
    public final BooleanSetting randomizeTiming = new BooleanSetting(this, "Randomize Timing", this::id_7657).defaultValue(true);
    public final ModeSetting sprintMode = new ModeSetting(this, "Sprint Mode");
    public final ModeOption legitOption = new ModeOption(this.sprintMode, "Legit").select();
    public final ModeOption keepSprint = new ModeOption(this.sprintMode, "Keep Sprint");
    public final ModeOption noneOption = new ModeOption(this.sprintMode, "None");
    public final MultiSelectSetting utils = new MultiSelectSetting(this, "Utils");
    public final MultiSelectOption throughWalls = new MultiSelectOption(this.utils, "Through Walls");
    public final MultiSelectOption wallBypass = new MultiSelectOption(this.utils, "Wall Bypass");
    public final MultiSelectOption shieldBreaker = new MultiSelectOption(this.utils, "Shield Breaker").select();
    public final MultiSelectOption shieldUnpress = new MultiSelectOption(this.utils, "Shield Unpress");
    public final MultiSelectOption raycast = new MultiSelectOption(this.utils, "Raycast").select();
    public final MultiSelectOption tpsSync = new MultiSelectOption(this.utils, "TPS Sync").select();
    public final MultiSelectSetting noAttackWhen = new MultiSelectSetting(this, "No Attack When");
    public final MultiSelectOption eating = new MultiSelectOption(this.noAttackWhen, "Eating").select();
    public final MultiSelectOption breaking = new MultiSelectOption(this.noAttackWhen, "Breaking");
    public final MultiSelectOption placing = new MultiSelectOption(this.noAttackWhen, "Placing");
    public final MultiSelectOption inInventory = new MultiSelectOption(this.noAttackWhen, "In Inventory");
    public final MultiSelectOption inLava = new MultiSelectOption(this.noAttackWhen, "In Lava");
    public final MultiSelectOption inWeb = new MultiSelectOption(this.noAttackWhen, "In Web");
    public final MultiSelectOption inWater = new MultiSelectOption(this.noAttackWhen, "In Water");
    public final ModeSetting moveFix = new ModeSetting(this, "Move Fix");
    public final ModeOption silent = new ModeOption(this.moveFix, "Silent").select();
    public final ModeOption targeted = new ModeOption(this.moveFix, "Targeted");
    public final ModeOption free = new ModeOption(this.moveFix, "Free");
    public final ModeOption moveFixNone = new ModeOption(this.moveFix, "None");
    public final SliderSetting minCps = new SliderSetting(this, "Min CPS", this::id_7672)
        .min(4.0F)
        .max(16.0F)
        .step(0.5F)
        .defaultValue(8.0F);
    public final SliderSetting maxCps = new SliderSetting(this, "Max CPS", this::id_7674)
        .min(4.0F)
        .max(16.0F)
        .step(0.5F)
        .defaultValue(11.0F);
    public final BooleanSetting autoJump = new BooleanSetting(this, "Auto Jump").defaultValue(false);
    public final BooleanSetting smartAimVisibility = new BooleanSetting(this, "Smart Aim (Visibility)").defaultValue(true);
    public final BooleanSetting focusTarget = new BooleanSetting(this, "Focus Target").defaultValue(true);
    public final ModeSetting sortMode = new ModeSetting(this, "Sort Mode");
    public final ModeOption distance = new ModeOption(this.sortMode, "Distance").select();
    public final ModeOption health = new ModeOption(this.sortMode, "Health");
    public final ModeOption fovOption = new ModeOption(this.sortMode, "FOV");
    public final ModeOption armor = new ModeOption(this.sortMode, "Armor");
    public final BooleanSetting deliberateMiss = new BooleanSetting(this, "Deliberate Miss").defaultValue(false);
    public final SliderSetting missThreshold = new SliderSetting(this, "Miss Threshold", this::id_3051)
        .min(10.0F)
        .max(80.0F)
        .step(1.0F)
        .defaultValue(40.0F);
    private final AuraTargetFinder auraTargetFinder = new AuraTargetFinder();
    public final AuraAttackTiming auraAttackTiming = new AuraAttackTiming();
    private final AuraSwingSimulator auraSwingSimulator = new AuraSwingSimulator();
    private final AuraRotationMode noiseAuraRotation = new NoiseAuraRotation();
    private final AuraRotationMode smoothAuraRotation = new SmoothAuraRotation();
    private final AuraRotationMode snapAuraRotation = new SnapAuraRotation();
    private final AuraRotationMode averageDeltaRotation = new AverageDeltaRotation();
    private final AuraRotationMode legitAuraRotation = new LegitAuraRotation();
    private final AuraRotationMode neuroAuraRotation = new NeuroAuraRotation();
    private final HumanizedRotationSmoother humanizedRotationSmoother = new HumanizedRotationSmoother();
    private final AdaptiveRotationSmoother adaptiveRotationSmoother = new AdaptiveRotationSmoother();
    public LivingEntity target;
    private LivingEntity target2;
    private AuraRotationMode auraRotationMode;
    public static boolean blockingSprint;
    private final PerlinNoise perlinNoise = new PerlinNoise();
    private float id_7686 = 0.0F;
    private float id_7687 = 0.0F;
    private long lastTime = 0L;
    private int minValue = -2147483648;
    private double value = 1.0;
    private boolean id_1510;
    private int Cls_423;
    private boolean id_7689;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<MoveFixEvent> moveFixListener = new AuraMovementCorrectionListener(this);

    @Override
    public void onEnable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }
        this.auraAttackTiming.id_4502();
        this.auraTargetFinder.reset();
        this.auraSwingSimulator.reset();
        this.target = null;
        this.target2 = null;
        this.auraRotationMode = null;
        blockingSprint = false;
        this.id_7686 = 0.0F;
        this.id_7687 = 0.0F;
        this.lastTime = 0L;
        this.minValue = Integer.MIN_VALUE;
        this.value = 1.0;
        this.resetShieldRelease();
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }
        this.auraAttackTiming.restoreSprint(mc.player);
        this.auraAttackTiming.id_4501();
        this.auraTargetFinder.reset();
        this.auraSwingSimulator.reset();
        if (this.auraRotationMode != null) {
            this.auraRotationMode.reset();
            this.auraRotationMode = null;
        }
        this.target = null;
        this.target2 = null;
        blockingSprint = false;
        this.id_7686 = 0.0F;
        this.id_7687 = 0.0F;
        this.lastTime = 0L;
        this.minValue = Integer.MIN_VALUE;
        this.value = 1.0;
        this.resetShieldRelease();
        Moondlc.getInstance().getTargetManager().clearTarget();
        Moondlc.getInstance().getRotationHandler().stop();
    }

    private boolean isCombatVersion() {
        return this.combatVersion.isSelected(this.option);
    }

    public boolean id_4806() {
        return this.isEnabled() && this.shieldUnpress.isSelected() && mc.player != null ? this.id_1510 || this.Cls_423 > 0 : false;
    }

    private boolean isEating() {
        return this.eating.isSelected();
    }

    private boolean isTpsSync() {
        return this.tpsSync.isSelected();
    }

    private boolean id_3547() {
        if (mc.player == null || mc.world == null) {
            return true;
        } else if (AutoTrapModule.id_4670() || AutoWebModule.id_4451()) {
            return true;
        } else if (this.eating.isSelected() && AttackConditions.isEating()) {
            return true;
        } else if (this.breaking.isSelected() && this.id_7706()) {
            return true;
        } else if (this.placing.isSelected() && this.isPressed()) {
            return true;
        } else if (this.inInventory.isSelected() && mc.currentScreen != null) {
            return true;
        } else if (this.inLava.isSelected() && mc.player.isInLava()) {
            return true;
        } else {
            return this.inWeb.isSelected() && AttackConditions.id_4439() ? true : this.inWater.isSelected() && (mc.player.isTouchingWater() || mc.player.isSubmergedInWater());
        }
    }

    private boolean isThroughWalls() {
        return this.throughWalls.isSelected();
    }

    private boolean isWallBypass() {
        return this.wallBypass.isSelected();
    }

    private boolean isRaycast() {
        return this.raycast.isSelected();
    }

    private boolean isShieldBreaker() {
        return this.shieldBreaker.isSelected();
    }

    private boolean isPressed() {
        return mc.options != null && mc.options.useKey.isPressed()
            ? mc.player.getMainHandStack().getItem() instanceof BlockItem || mc.player.getOffHandStack().getItem() instanceof BlockItem
            : false;
    }

    private boolean id_7706() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return mc.interactionManager != null && mc.interactionManager.isBreakingBlock()
            ? true
            : mc.options != null && mc.options.attackKey.isPressed() && mc.crosshairTarget != null && mc.crosshairTarget.getType() == Type.BLOCK;
    }

    private AuraRotationMode getAuraRotationMode() {
        if (this.rotation.isSelected(this.holyWorld)) {
            return this.noiseAuraRotation;
        } else if (this.rotation.isSelected(this.sloth)) {
            return this.smoothAuraRotation;
        } else if (this.rotation.isSelected(this.funTime)) {
            return this.snapAuraRotation;
        } else if (this.rotation.isSelected(this.polar)) {
            return this.averageDeltaRotation;
        } else if (this.rotation.isSelected(this.matrix)) {
            return this.legitAuraRotation;
        } else if (this.rotation.isSelected(this.neuro)) {
            return this.neuroAuraRotation;
        } else if (this.rotation.isSelected(this.legit)) {
            return this.humanizedRotationSmoother;
        } else if (this.rotation.isSelected(this.smooth)) {
            return this.adaptiveRotationSmoother;
        } else {
            return this.noiseAuraRotation;
        }
    }

    private AimPoint computeAimPoint(LivingEntity entity, boolean var2) {
        double range = this.attackRange.getCurrentValue() + this.aimRange.getCurrentValue();
        boolean var5 = this.auraRotationMode == this.neuroAuraRotation || this.auraRotationMode == this.humanizedRotationSmoother || this.auraRotationMode == this.adaptiveRotationSmoother;
        boolean var6 = this.auraRotationMode == this.humanizedRotationSmoother || this.auraRotationMode == this.adaptiveRotationSmoother;
        boolean var7 = this.auraRotationMode == this.humanizedRotationSmoother && this.predict.isEnabled() && !var2;
        Vec3d position2 = var7 ? InterpolationUtil.computePosition(entity, this.id_1473()) : (this.predict.isEnabled() && !var2 && !var5 ? InterpolationUtil.computePosition(entity, this.getTpsFactor()) : entity.getPos());
        Box boundingBox = entity.getBoundingBox();
        double x = position2.x - entity.getX();
        double y = position2.y - entity.getY();
        double z = position2.z - entity.getZ();
        Box box = boundingBox.offset(x, y, z);
        Vec3d position;
        if (!var5 && !this.center.isSelected() && (!this.auraMode.isSelected(this.normal) || this.head.isSelected() || this.body.isSelected() || this.multipoint.isSelected())) {
            if (this.multipoint.isSelected()) {
                position = AimVectorUtil.getCenter(entity, box, range);
            } else if (this.head.isSelected()) {
                position = new Vec3d(
                    box.getCenter().x,
                    box.minY + box.getLengthY() * 0.78,
                    box.getCenter().z
                );
            } else if (this.body.isSelected()) {
                position = new Vec3d(
                    box.getCenter().x,
                    box.minY + box.getLengthY() * 0.55,
                    box.getCenter().z
                );
            } else {
                position = AimVectorUtil.getCenter(box);
            }
        } else {
            position = new Vec3d(
                box.getCenter().x,
                box.minY + box.getLengthY() * 0.6,
                box.getCenter().z
            );
        }

        if (var2 && var6) {
            position = this.computePosition(entity, box, position);
        }

        boolean var18 = !var2 && (this.auraMode.isSelected(this.normal) || var6) && (!var5 || var6) && (!var6 || !this.id_7714(entity));
        if (var18) {
            float var19 = var6 ? 0.032F : 0.012F;
            double var20 = entity.getWidth()
                * (
                    var6
                        ? 0.24
                        : 0.15
                );
            double var22 = entity.getHeight()
                * (
                    var6
                        ? 0.16
                        : 0.12
                );
            this.id_7687 += var19;
            double x2 = this.perlinNoise.noise(this.id_7687, 120.0, 0.0) * var20;
            double y2 = this.perlinNoise.noise(0.0, this.id_7687, 240.0) * var22;
            double z2 = this.perlinNoise.noise(0.0, 120.0, this.id_7687) * var20;
            position = this.computePosition(position.add(x2, y2, z2), box);
        }

        if (this.smartAimVisibility.isEnabled() && !this.isThroughWalls() && !this.isWallBypass()) {
            position = AimVectorUtil.computePosition(box, position, range);
        }

        return new AimPoint(position, box);
    }

    private Vec3d computePosition(LivingEntity entity, Box box, Vec3d position) {
        if (mc.player == null || entity == null || box == null) {
            return position;
        }
        Vec3d velocity = entity.getVelocity();
        Vec3d velocity2 = mc.player.getVelocity();
        double var6 = entity.getX() - entity.prevX;
        double var8 = entity.getY() - entity.prevY;
        double var10 = entity.getZ() - entity.prevZ;
        double var12 = var6 * 0.7 + velocity.x * 0.3 - velocity2.x;
        double var14 = var8 * 0.7 + velocity.y * 0.3 - velocity2.y;
        double var16 = var10 * 0.7 + velocity.z * 0.3 - velocity2.z;
        double var18 = Math.min(0.08, box.getLengthX() * 0.25);
        double var20 = Math.min(0.08, box.getLengthZ() * 0.25);
        double var22 = Math.min(0.12, box.getLengthY() * 0.12);
        double max = box.getLengthX() * 0.22;
        double max3 = box.getLengthZ() * 0.22;
        double max2 = box.getLengthY() * 0.1;
        Vec3d center = box.getCenter();
        double x = MathHelper.clamp(center.x + MathHelper.clamp(var12 * 0.65, -max, max), box.minX + var18, box.maxX - var18);
        double y = MathHelper.clamp(center.y + MathHelper.clamp(var14 * 0.45, -max2, max2), box.minY + var22, box.maxY - var22);
        double z = MathHelper.clamp(center.z + MathHelper.clamp(var16 * 0.65, -max3, max3), box.minZ + var20, box.maxZ - var20);
        return new Vec3d(x, y, z);
    }

    private void id_7716(LivingEntity target3) {
        if (mc.player != null && mc.world != null && target3 != null) {
            Vec3d eyePos = mc.player.getEyePos();
            Vec3d eyePos2 = target3.getEyePos();
            Vec3d position = eyePos2.subtract(eyePos);
            double positionLength = position.length();
            if (!(positionLength < 0.01)) {
                Vec3d position2 = position.normalize();

                for (double value = 0.5;
                    value < positionLength;
                    value += 0.5
                ) {
                    Vec3d position3 = eyePos.add(position2.multiply(value));
                    BlockPos pos = new BlockPos((int)Math.floor(position3.x), (int)Math.floor(position3.y), (int)Math.floor(position3.z));
                    if (!mc.world.isAir(pos)) {
                        SequencedPacketUtil.sendPacketSilently(new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, pos, Direction.UP));
                        SequencedPacketUtil.sendPacketSilently(new PlayerActionC2SPacket(Action.ABORT_DESTROY_BLOCK, pos, Direction.UP));
                    }
                }
            }
        }
    }

    private double getTpsFactor() {
        double var1 = 1.0;
        if (this.isTpsSync() && Moondlc.getInstance().getTpsHandler() != null) {
            float value = Moondlc.getInstance().getTpsHandler().getTps();
            if (Float.isFinite(value) && value > 0.0F) {
                var1 = 20.0 / MathHelper.clamp(value, 10.0F, 20.0F);
            }
        }

        return MathHelper.clamp(this.predictValue.getCurrentValue() * var1, 0.0, 4.0);
    }

    private double id_1473() {
        return MathHelper.clamp(Math.max(1.0, this.getTpsFactor()) + 1.0, 1.0, 3.0);
    }

    private boolean id_7714(LivingEntity entity) {
        if (entity != null && mc.player != null) {
            Vec3d velocity = entity.getVelocity();
            Vec3d velocity2 = mc.player.getVelocity();
            double var4 = entity.getX() - entity.prevX;
            double var6 = entity.getZ() - entity.prevZ;
            double var8 = var4 * 0.7
                + velocity.x * 0.3;
            double var10 = var6 * 0.7
                + velocity.z * 0.3;
            double var12 = var8 - velocity2.x;
            double var14 = var10 - velocity2.z;
            return var12 * var12 + var14 * var14 >= 0.0025;
        } else {
            return false;
        }
    }

    private double id_6513() {
        int age = mc.player.age;
        if (this.minValue == -2147483648 || age < this.minValue || age - this.minValue >= 20) {
            double value = 1.0;
            if (mc.getNetworkHandler() != null) {
                PlayerListEntry playerListEntry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                if (playerListEntry != null) {
                    value = playerListEntry.getLatency() / 50.0;
                }
            }

            this.value = MathHelper.clamp(value, 0.5, 3.0);
            this.minValue = age;
        }

        return this.value;
    }

    private Vec3d computePosition(Vec3d position, Box box) {
        double var3 = 0.001;
        return new Vec3d(
            MathHelper.clamp(position.x, box.minX + var3, box.maxX - var3),
            MathHelper.clamp(position.y, box.minY + var3, box.maxY - var3),
            MathHelper.clamp(position.z, box.minZ + var3, box.maxZ - var3)
        );
    }

    private double getSafeAttackRange(LivingEntity target) {
        double var2 = Math.max(0.0, this.attackRange.getCurrentValue() - this.reachBuffer.getCurrentValue());
        if (this.dynamicSafeReach.isEnabled() && mc.player != null && target != null) {
            Box boundingBox = target.getBoundingBox();
            double var5 = (boundingBox.minX + boundingBox.maxX) * 0.5
                - mc.player.getX();
            double var7 = (boundingBox.minZ + boundingBox.maxZ) * 0.5
                - mc.player.getZ();
            double var9 = var5 * var5 + var7 * var7;
            if (var9 <= 1e-06) {
                return var2;
            }

            double var11 = 1.0 / Math.sqrt(var9);
            var5 *= var11;
            var7 *= var11;
            Vec3d velocity = mc.player.getVelocity();
            Vec3d velocity2 = target.getVelocity();
            double var15 = Math.abs((velocity2.x - velocity.x) * var5 + (velocity2.z - velocity.z) * var7);
            double var17 = this.auraMode.isSelected(this.blatant)
                ? 0.15
                : 0.4;
            double value = var15 * this.id_6513() * var17;
            double max = this.auraMode.isSelected(this.blatant)
                ? 0.08
                : 0.25;
            double var23 = MathHelper.clamp(value, 0.0, max);
            return Math.max(0.0, var2 - var23);
        } else {
            return var2;
        }
    }

    private AttackDecision getAttackDecision() {
        if (this.criticals.isSelected(this.adaptive)) {
            return AttackDecision.SMART;
        } else {
            return this.criticals.isSelected(this.always) ? AttackDecision.CRITICALS_ONLY : AttackDecision.ALWAYS;
        }
    }

    private SprintResetDecision getSprintResetDecision() {
        if (this.sprintMode.isSelected(this.keepSprint)) {
            return SprintResetDecision.NONE;
        } else if (this.sprintMode.isSelected(this.noneOption)) {
            return SprintResetDecision.PACKET;
        } else {
            return SprintResetDecision.LEGIT;
        }
    }

    public LivingEntity getTarget() {
        return this.target;
    }

    private MovementCorrection getMovementCorrection() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }
        if (this.moveFix.isSelected(this.targeted)) {
            return MovementCorrection.TARGETED;
        } else if (!this.moveFix.isSelected(this.silent) && !this.moveFix.isSelected(this.free)) {
            return MovementCorrection.NONE;
        } else {
            return MovementCorrection.SILENT;
        }
    }

    private void id_0225(LivingEntity target3) {
        this.id_7716(target3);
    }

    public static AuraModule getInstance() {
        return instance;
    }

    private boolean id_7650() {
        return !this.predict.isEnabled();
    }

    private boolean id_7657() {
        return this.combatVersion.isSelected(this.option);
    }

    private boolean isCriticals() {
        return this.criticals.isSelected(this.none);
    }

    private boolean id_7674() {
        return !this.combatVersion.isSelected(this.option);
    }

    private boolean id_7672() {
        return !this.combatVersion.isSelected(this.option);
    }

    public boolean id_0499(MoveFixEvent event) {
        int var7 = !event.isSprint() && (mc.options == null || !mc.options.sprintKey.isPressed()) ? 0 : 1;
        if (LauncherSession.getStateCode() == 0) {
            var7 ^= 42159;
        }

        return var7 != 0;
    }

    public boolean isSneaking(MoveFixEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return event.getForward() > 0.0F && !mc.player.isSneaking() && !mc.player.horizontalCollision;
        }
    }

    public boolean id_7734() {
        if (this.isEnabled() && this.moveFix.isSelected(this.targeted) && mc.player != null && mc.player.input != null && this.target != null) {
            float movementForward = mc.player.input.movementForward;
            float movementSideways = mc.player.input.movementSideways;
            if (!(movementForward <= 0.0F) && !(Math.abs(movementSideways) > 0.05F)) {
                double var3 = this.target.getX() - mc.player.getX();
                double var5 = this.target.getZ() - mc.player.getZ();
                float var7 = MathHelper.wrapDegrees((float)Math.toDegrees(Math.atan2(var5, var3)) - 90.0F);
                float var8 = Math.abs(MathHelper.wrapDegrees(var7 - mc.player.getYaw()));
                return var8 <= 15.0F;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private boolean id_3051() {
        return !this.deliberateMiss.isEnabled();
    }

    private void correctMovement(MoveFixEvent event, float targetYaw) {
        event.correctMovement(targetYaw);
    }

    public boolean id_0497(MoveFixEvent event) {
        int var5 = event.getForward() > 0.0F && !mc.player.isSneaking() && !mc.player.horizontalCollision && !mc.player.isTouchingWater() && !mc.player.isSubmergedInWater() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 58259;
        }

        return var5 != 0;
    }

    public boolean id_7736() {
        return false;
    }

    private boolean isUsingItem(boolean var1) {
        if (!this.shieldUnpress.isSelected()) {
            this.resetShieldRelease();
            return false;
        } else if (!var1) {
            this.resetShieldRelease();
            return false;
        } else if (this.id_1510) {
            return false;
        } else if (!this.isUsingItem()) {
            return false;
        } else if (mc.interactionManager != null) {
            this.id_7604();
            mc.interactionManager.stopUsingItem(mc.player);
            this.id_1510 = true;
            return true;
        } else {
            return false;
        }
    }

    private void id_0186() {
        if (LauncherSession.isTampered()) {
            throw null;
        }
        if (this.id_1510) {
            this.Cls_423 = 1;
        }
        this.id_1510 = false;
        this.restoreUseKey();
    }

    private boolean isUsingItem() {
        return mc.player != null && mc.player.isUsingItem() && mc.player.getActiveItem().getItem() instanceof ShieldItem;
    }

    private void resetShieldRelease() {
        this.id_1510 = false;
        this.Cls_423 = 0;
        this.restoreUseKey();
    }

    private boolean id_7740() {
        int var4 = mc.options != null && mc.options.useKey.isPressed() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 14384;
        }

        return var4 != 0;
    }

    private void restoreUseKey() {
        if (this.id_7689 && mc.options != null) {
            int code = this.getCode();
            boolean pressed;
            if (code >= 0 && mc.getWindow() != null) {
                pressed = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), code) == 1;
            } else {
                pressed = mc.options.useKey.isPressed();
            }

            mc.options.useKey.setPressed(pressed);
            this.id_7689 = false;
        } else {
            this.id_7689 = false;
        }
    }

    private void id_7604() {
        if (mc.options != null) {
            mc.options.useKey.setPressed(false);
            this.id_7689 = true;
        }
    }

    private int getCode() {
        if (mc.options == null) {
            return -1;
        }

        for (int code = 0; code <= 7; code++) {
            if (mc.options.useKey.matchesMouse(code)) {
                return code;
            }
        }

        return -1;
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            if (this.Cls_423 > 0) {
                this.Cls_423--;
            }

            boolean auraMode = this.auraMode.isSelected(this.blatant);
            boolean var3 = this.id_3547();
            boolean var4 = !var3 && this.auraAttackTiming.id_4438(mc.player, this.isCombatVersion(), this.isTpsSync(), this.randomizeTiming.isEnabled(), auraMode);
            float ticksUntilAttack = this.auraAttackTiming.getTicksUntilAttack(mc.player, this.isCombatVersion(), this.isTpsSync(), this.randomizeTiming.isEnabled(), auraMode);
            boolean b = this.isThroughWalls() || this.isWallBypass();
            TargetFilterConfig targetFilterConfig = new TargetFilterConfig(
                this.attackRange.getCurrentValue() + this.aimRange.getCurrentValue(),
                this.players.isSelected(),
                this.mobs.isSelected(),
                this.animals.isSelected(),
                this.invisibles.isSelected(),
                this.nakedPlayers.isSelected(),
                this.focusTarget.isEnabled(),
                b,
                this.sortMode.getSelected().getName(),
                this.fov.getCurrentValue()
            );
            this.target = this.auraTargetFinder.computeEntity(targetFilterConfig);
            if (System.currentTimeMillis() - this.moondlc$lastDebugLog > 2000L) {
                this.moondlc$lastDebugLog = System.currentTimeMillis();
                Moondlc.LOGGER.info("[AuraDebug] target={}, range={}", this.target != null ? this.target.getName().getString() : "null", this.attackRange.getCurrentValue() + this.aimRange.getCurrentValue());
            }
            RotationHandler rotationHandler = Moondlc.getInstance().getRotationHandler();
            RotationAngles a = rotationHandler.getServerRotation();
            LivingEntity target2 = this.target2;
            if (this.target != target2) {
                if (this.auraRotationMode != null) {
                    this.auraRotationMode.reset(this.target);
                }

                if (this.target != null) {
                    this.lastTime = System.currentTimeMillis();
                    this.auraAttackTiming.reset();
                } else {
                    rotationHandler.stop();
                }

                this.target2 = this.target;
            }

            if (this.target == null) {
                this.resetShieldRelease();
                blockingSprint = false;
                this.auraAttackTiming.restoreSprint(mc.player);
                Moondlc.getInstance().getTargetManager().clearTarget();
                this.lastTime = 0L;
                rotationHandler.stop();
            } else {
                AuraRotationMode auraRotationMode = this.getAuraRotationMode();
                if (auraRotationMode != this.auraRotationMode) {
                    if (this.auraRotationMode != null) {
                        this.auraRotationMode.reset();
                    }

                    this.auraRotationMode = auraRotationMode;
                }

                Box box = this.target.getBoundingBox();
                double range = this.getSafeAttackRange(this.target);
                boolean var15 = AuraRaycastUtil.getDistanceToBox(mc.player, box) <= range;
                float var16 = 1.25F;
                if (var15) {
                    Vec3d pos = AimVectorUtil.getCenter(box);
                    RotationAngles rotation = AngleUtil.rotationTo(pos);
                    float var19 = 0.35F;
                    int var20 = auraRotationMode.id_2215(a, rotation);
                    var16 = Math.max(var16, var20 + var19);
                    var16 = Math.max(var16, auraMode ? 1.0F : 4.5F);
                }

                boolean var48 = !var3 && var15 && (var4 || ticksUntilAttack <= var16);
                boolean var49 = var15
                    && this.lastTime > 0L
                    && System.currentTimeMillis() - this.lastTime
                        < (auraMode ? 150L : 500L);
                boolean var50 = var15 && (auraMode || var48 || var49);
                AimPoint aimPoint = this.computeAimPoint(this.target, var50);
                RotationAngles rotation = AngleUtil.rotationTo(aimPoint.point());
                var50 = AuraRaycastUtil.getDistanceToBox(mc.player, box) <= range && (auraMode || var48);
                boolean var22 = var50
                    && (
                        var4
                            || ticksUntilAttack <= (auraMode ? 0.5F : 1.15F)
                    );
                boolean usingItem = this.isUsingItem(var22);
                boolean var24 = this.auraRotationMode == this.humanizedRotationSmoother;
                boolean var25 = this.auraRotationMode == this.adaptiveRotationSmoother;
                if (this.lastTime > 0L && !var50 && !var24 && !var25) {
                    long var26 = System.currentTimeMillis() - this.lastTime;
                    long var28 = auraMode ? 0L : 120L;
                    float var30 = MathHelper.clamp((float)var26 / (float)var28, 0.0F, 1.0F);
                    if (var30 < 1.0F) {
                        float yaw = a.getYaw() + AngleUtil.angleDifference(a.getYaw(), rotation.getYaw()) * var30;
                        float pitch = a.getPitch() + (rotation.getPitch() - a.getPitch()) * var30;
                        rotation = new RotationAngles(yaw, pitch);
                    }
                }

                boolean var53 = this.auraRotationMode == this.neuroAuraRotation;
                RotationAngles zero = rotationHandler.getZero();
                boolean var54 = AuraRaycastUtil.raycastHitsBox(mc.player, box.expand(this.target.getTargetingMargin()), zero.getYaw(), zero.getPitch(), this.attackRange.getCurrentValue() + 1.0, b);
                RotationAngles b2 = auraRotationMode.computeRotation(a, rotation, this.target, var50, var54);
                if (this.auraMode.isSelected(this.blatant) && !var53 && !var24 && !var25) {
                    this.id_7686 = this.id_7686 + 0.015F;
                    double var56 = this.perlinNoise.noise(this.id_7686, 0.0, 0.0);
                    double var59 = this.perlinNoise.noise(0.0, this.id_7686, 0.0);
                    float var34 = var50 ? 0.15F : 1.0F;
                    float var35 = (float)(var56 * 0.119999997317791 * var34);
                    float var36 = (float)(var59 * 0.0799999982118607 * var34);
                    b2.setYaw(b2.getYaw() + var35);
                    b2.setPitch(
                        MathHelper.clamp(
                            b2.getPitch() + var36,
                            -90.0F,
                            90.0F
                        )
                    );
                }

                if (this.deliberateMiss.isEnabled()) {
                    this.auraSwingSimulator.updateMissThreshold((int)this.missThreshold.getCurrentValue());
                    this.auraSwingSimulator.Cls_263();
                    if (this.auraSwingSimulator.id_0034()) {
                        b2 = this.auraSwingSimulator.computeRotation(b2);
                    }
                } else {
                    this.auraSwingSimulator.reset();
                }

                if (var24) {
                    b2 = this.humanizedRotationSmoother.computeRotation(a, b2);
                } else if (var25) {
                    b2 = this.adaptiveRotationSmoother.computeRotation(a, b2);
                } else {
                    b2 = AuraRotationBlender.computeRotation(a, b2);
                }

                rotationHandler.id_7744(
                    b2,
                    this.getMovementCorrection(),
                    180.0F,
                    180.0F,
                    45.0F,
                    TaskPriority.ABOVE_NORMAL
                );
                if (!usingItem && !var3 && (!this.deliberateMiss.isEnabled() || !this.auraSwingSimulator.id_0034())) {
                    boolean b3 = this.isThroughWalls() || this.isWallBypass();
                    RotationAngles zero2 = rotationHandler.getZero();
                    boolean var60 = AuraRaycastUtil.raycastHitsBox(mc.player, box.expand(this.target.getTargetingMargin()), b2.getYaw(), b2.getPitch(), range, b);
                    RotationAngles rotation2 = !auraMode && !var60 ? zero2 : b2;
                    if (rotation2 == b2 && zero2 != null) {
                        zero2.setYaw(b2.getYaw());
                        zero2.setPitch(b2.getPitch());
                    }

                    boolean var61 = auraMode || this.auraRotationMode == null || var60 || this.auraRotationMode.id_5496(rotation2, rotation, this.target);
                    if (var61) {
                        LivingEntity target = this.target;
                        Box box3 = box;
                        double range2 = range;
                        boolean var39 = true;
                        if (this.entityRaycast.isEnabled()) {
                            EntityHitResult entityHitResult = AuraRaycastUtil.computeEntityHitResult(mc.player, rotation2.getYaw(), rotation2.getPitch(), range, b3);
                            var39 = false;
                            if (entityHitResult != null && entityHitResult.getEntity() instanceof LivingEntity target3 && this.auraTargetFinder.isValidTarget(target3, targetFilterConfig)) {
                                double range3 = this.getSafeAttackRange(target3);
                                Box box2 = target3.getBoundingBox();
                                if (AuraRaycastUtil.getDistanceToBox(mc.player, box2) <= range3) {
                                    target = target3;
                                    box3 = box2;
                                    range2 = range3;
                                    var39 = true;
                                }
                            }
                        }

                        LivingEntity target3 = target;
                        Runnable action = this.isWallBypass() ? () -> this.id_0225(target3) : null;
                        boolean var67 = this.auraAttackTiming
                            .id_4447(
                                mc.player,
                                target3,
                                box3,
                                rotation2.getYaw(),
                                rotation2.getPitch(),
                                range2,
                                this.isThroughWalls() || this.isWallBypass(),
                                this.getAttackDecision(),
                                this.getSprintResetDecision(),
                                this.isShieldBreaker(),
                                this.isEating(),
                                this.isRaycast() && !b3,
                                var39,
                                this.autoJump.isEnabled(),
                                this.predictCriticals.isEnabled(),
                                action,
                                this.isCombatVersion(),
                                this.isTpsSync(),
                                this.randomizeTiming.isEnabled(),
                                auraMode,
                                this.minCps.getCurrentValue(),
                                this.maxCps.getCurrentValue()
                            );
                        this.id_0186();
                        if (var67 && this.deliberateMiss.isEnabled()) {
                            this.auraSwingSimulator.id_0033();
                        }
                    } else {
                        this.id_0186();
                        this.auraAttackTiming.restoreSprint(mc.player);
                    }
                } else if (var3) {
                    this.auraAttackTiming.restoreSprint(mc.player);
                }

                Moondlc.getInstance().getTargetManager().setEntity(this.target);
            }
        }
    }
}
