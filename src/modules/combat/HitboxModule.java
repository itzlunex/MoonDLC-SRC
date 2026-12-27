package us.m0vy.moondlc.m0vyguard;

import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.TridentItem;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.MaceItem;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hitbox", category = ModuleCategory.COMBAT, desc = "Expands targeting bounds with reach-safe aim correction")
public final class HitboxModule extends ModuleBase {
    private static HitboxModule instance;
    private final ModeSetting targetScope = new ModeSetting(this, "Target Scope");
    private final ModeOption players = new ModeOption(this.targetScope, "Players").select();
    private final ModeOption creatures = new ModeOption(this.targetScope, "Creatures");
    private final ModeOption anyLiving = new ModeOption(this.targetScope, "Any Living");
    private final BooleanSetting combatItemCheck = new BooleanSetting(this, "Combat Item Check").defaultValue(false);
    private final BooleanSetting protectedPlayersOnly = new BooleanSetting(this, "Protected Players Only", this::isCreatures).defaultValue(false);
    private final BooleanSetting rememberStruckTarget = new BooleanSetting(this, "Remember Struck Target").defaultValue(false);
    private final SliderSetting targetMemory = new SliderSetting(this, "Target Memory", this::id_3034)
        .min(1.0F)
        .max(7.0F)
        .step(0.5F)
        .defaultValue(3.0F);
    private final BooleanSetting concealedDebugBox = new BooleanSetting(this, "Concealed Debug Box").defaultValue(false);
    private final BooleanSetting suppressExtendedIndicator = new BooleanSetting(this, "Suppress Extended Indicator").defaultValue(true);
    private final BooleanSetting presetExpansion = new BooleanSetting(this, "Preset Expansion").defaultValue(true);
    private final SliderSetting presetAmount = new SliderSetting(this, "Preset Amount", this::id_3038)
        .min(0.0F)
        .max(0.9F)
        .step(0.05F)
        .defaultValue(0.4F);
    private final SliderSetting adjustableAmount = new SliderSetting(this, "Adjustable Amount", this.presetExpansion::isEnabled)
        .min(0.0F)
        .max(4.7F)
        .step(0.05F)
        .defaultValue(0.4F);
    private final SliderSetting adjustmentFloor = new SliderSetting(this, "Adjustment Floor", this.presetExpansion::isEnabled)
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.0F);
    private final SliderSetting adjustmentCeiling = new SliderSetting(this, "Adjustment Ceiling", this.presetExpansion::isEnabled)
        .min(0.5F)
        .max(4.7F)
        .step(0.1F)
        .defaultValue(1.7F);
    private final SliderSetting adjustmentIncrement = new SliderSetting(this, "Adjustment Increment", this.presetExpansion::isEnabled)
        .min(0.05F)
        .max(0.5F)
        .step(0.05F)
        .defaultValue(0.1F);
    private final BooleanSetting debugBoxTransition = new BooleanSetting(this, "Debug Box Transition").defaultValue(true);
    private final SliderSetting transitionResponsiveness = new SliderSetting(this, "Transition Responsiveness", this::id_0135)
        .min(1.0F)
        .max(15.0F)
        .step(0.5F)
        .defaultValue(6.0F);
    private final KeyBindSetting growKey = new KeyBindSetting(this, "Grow Key");
    private final KeyBindSetting shrinkKey = new KeyBindSetting(this, "Shrink Key");
    private final KeyBindSetting restoreKey = new KeyBindSetting(this, "Restore Key");
    private final BooleanSetting resetWhileUsing = new BooleanSetting(this, "Reset While Using").defaultValue(true);
    private final BooleanSetting serverBoxCorrection = new BooleanSetting(this, "Server Box Correction").defaultValue(true);
    private final ModeSetting correctionProfile = new ModeSetting(this, "Correction Profile", this::id_3049);
    private final ModeOption smoothPull = new ModeOption(this.correctionProfile, "Smooth Pull").select();
    private final ModeOption humanizedPull = new ModeOption(this.correctionProfile, "Humanized Pull");
    private final SliderSetting correctionScanRange = new SliderSetting(this, "Correction Scan Range", this::id_3053)
        .min(3.0F)
        .max(10.0F)
        .step(0.5F)
        .defaultValue(5.0F);
    private final SliderSetting correctionPull = new SliderSetting(this, "Correction Pull", this::id_3055)
        .min(0.1F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.85F);
    private final SliderSetting correctionTracking = new SliderSetting(this, "Correction Tracking", this::id_3057)
        .min(0.1F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(0.85F);
    private final BooleanSetting serverReachGuard = new BooleanSetting(this, "Server Reach Guard").defaultValue(true);
    private final SliderSetting acceptedServerReach = new SliderSetting(this, "Accepted Server Reach", this::id_3060)
        .min(1.0F)
        .max(3.0F)
        .step(0.01F)
        .defaultValue(2.85F);
    private final BooleanSetting animateRejectedHit = new BooleanSetting(this, "Animate Rejected Hit", this::Cls_702).defaultValue(true);
    private LivingEntity entity;
    private long id_3063;
    private boolean id_3064;
    private float expansionFor;
    private long lastTime;
    private boolean shouldRenderHitboxes;
    private LivingEntity entity2;
    private long lastTime2;
    private float yaw;
    private float pitch;
    private boolean id_3070;
    private boolean pressed;
    private boolean pressed2;
    private boolean pressed3;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<PreTickEvent> preTickListener = this::onPreTick;
    private static final int id_3076 = 1174262794;
    private static final int id_3077 = -1455799186;

    public HitboxModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        this.updateEntity();
        this.forgetTarget();
        this.resetPreview();
        this.reset();
        this.updateState();
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.updateEntity();
        this.forgetTarget();
        this.resetPreview();
        this.reset();
        this.id_3064 = false;
    }

    private boolean shouldExpand(LivingEntity entity) {
        if (this.isValidTarget(entity) && (!this.combatItemCheck.isEnabled() || this.isWeapon())) {
            return this.rememberStruckTarget.isEnabled() && entity != this.entity ? false : !(entity instanceof PlayerEntity player && this.protectedPlayersOnly.isEnabled() && !this.id_3090(player));
        } else {
            return false;
        }
    }

    private void id_3091() {
        boolean pressed = false;
        boolean pressed2 = false;
        boolean pressed3 = false;
        float var4 = 0.0F;
        float var5 = 0.0F;

        pressed = this.isPressed(this.growKey);
        pressed2 = this.isPressed(this.shrinkKey);
        pressed3 = this.isPressed(this.restoreKey);
        if (!this.presetExpansion.isEnabled()) {
            var4 = Math.min(this.adjustmentFloor.getValue(), this.adjustmentCeiling.getValue());
            var5 = Math.max(this.adjustmentFloor.getValue(), this.adjustmentCeiling.getValue());
            if (pressed) {
                if (!this.pressed) {
                    this.adjustableAmount.setValue(Math.min(var5, this.adjustableAmount.getValue() + this.adjustmentIncrement.getValue()));
                }
            }

            if (pressed2) {
                if (!this.pressed2) {
                    this.adjustableAmount.setValue(Math.max(var4, this.adjustableAmount.getValue() - this.adjustmentIncrement.getValue()));
                }
            }

            if (pressed3) {
                if (!this.pressed3) {
                    this.adjustableAmount.setValue(0.4F);
                }
            }
        }

        this.pressed = pressed;
        this.pressed2 = pressed2;
        this.pressed3 = pressed3;
    }

    private boolean isCreatures() {
        return this.creatures.isSelected();
    }

    private boolean id_3038() {
        return !this.presetExpansion.isEnabled();
    }

    private boolean id_3034() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.rememberStruckTarget.isEnabled();
        }
    }

    public float getExpansionFor(Entity entity) {
        return this.isEnabled() && !this.id_3064 && entity instanceof LivingEntity entity2 && this.shouldExpand(entity2) ? this.getExpansion() : 0.0F;
    }

    public static HitboxModule getInstance() {
        return instance;
    }

    private boolean id_0135() {
        return !this.debugBoxTransition.isEnabled();
    }

    private boolean id_3060() {
        return !this.serverReachGuard.isEnabled();
    }

    private boolean id_3057() {
        return !this.serverBoxCorrection.isEnabled();
    }

    private boolean id_3053() {
        return !this.serverBoxCorrection.isEnabled();
    }

    private boolean id_3049() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.serverBoxCorrection.isEnabled();
    }

    private boolean id_3055() {
        return !this.serverBoxCorrection.isEnabled();
    }

    private void onPreTick(PreTickEvent event) {
        this.id_3103();
    }

    public void updateEntity(Entity entity2) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.isEnabled() && this.rememberStruckTarget.isEnabled() && entity2 instanceof LivingEntity entity && this.isValidTarget(entity)) {
            this.entity = entity;
            this.id_3063 = System.currentTimeMillis() + Math.round(this.targetMemory.getValue() * 1000.0F);
        }
    }

    private boolean Cls_702() {
        return !this.serverReachGuard.isEnabled() && !this.serverBoxCorrection.isEnabled();
    }

    public Box computeBox(Entity entity2, Box boundingBox, float var3) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (boundingBox != null && this.isEnabled() && !this.concealedDebugBox.isEnabled() && entity2 instanceof LivingEntity entity && this.shouldExpand(entity)) {
            if (!this.shouldRenderHitboxes) {
                this.shouldRenderHitboxes = true;
                this.expansionFor = 0.0F;
                this.lastTime = System.nanoTime();
            }

            float expansionFor = this.id_3064 ? 0.0F : this.getExpansion();
            this.updateExpansionFor(expansionFor);
            return this.expansionFor <= 1.0E-4F ? boundingBox : createBox(boundingBox, this.expansionFor);
        } else {
            return boundingBox;
        }
    }

    private void onTick(TickEvent event) {
        if (mc.player != null) {
            if (mc.world != null) {
                this.id_3112();
                this.updateState();
                this.id_1760();
                this.id_3091();
                return;
            }
        }

        this.updateEntity();
        this.forgetTarget();
        this.resetPreview();
        this.reset();
        this.id_3064 = false;
    }

    public boolean id_3114(Entity entity2) {
        if (!this.isEnabled() || !(mc.player != null && entity2 instanceof LivingEntity entity) || this.getExpansionFor(entity) <= 0.0F) {
            return false;
        } else if (this.serverReachGuard.isEnabled() && id_3115(mc.player.getEyePos(), entity.getBoundingBox()) > MathHelper.square(this.acceptedServerReach.getValue())) {
            return true;
        } else {
            return this.serverBoxCorrection.isEnabled() && this.id_3102(entity)
                ? this.entity2 != entity || !this.id_3070 || !this.rayHitsBox(entity.getBoundingBox(), mc.player.getEyePos(), computePosition(this.yaw, this.pitch), this.correctionScanRange.getValue())
                : false;
        }
    }

    private void id_1760() {
        boolean shouldRenderHitboxes = mc.getEntityRenderDispatcher().shouldRenderHitboxes();
        if (shouldRenderHitboxes && !this.shouldRenderHitboxes) {
            this.expansionFor = 0.0F;
            this.lastTime = System.nanoTime();
        } else if (!shouldRenderHitboxes) {
            this.expansionFor = 0.0F;
            this.lastTime = 0L;
        }

        this.shouldRenderHitboxes = shouldRenderHitboxes;
    }

    private void updateExpansionFor(float expansionFor) {
        if (!this.debugBoxTransition.isEnabled()) {
            this.expansionFor = expansionFor;
            this.lastTime = System.nanoTime();
        } else {
            long now = System.nanoTime();
            if (this.lastTime == 0L) {
                this.lastTime = now;
                this.expansionFor = 0.0F;
            } else {
                double var4 = Math.min(0.1, (now - this.lastTime) / 1.0E9);
                if (!(var4 < 0.001)) {
                    this.lastTime = now;
                    float var6 = 1.0F - (float)Math.exp(-this.transitionResponsiveness.getValue() * var4);
                    this.expansionFor = this.expansionFor + (expansionFor - this.expansionFor) * var6;
                    if (Math.abs(expansionFor - this.expansionFor) < 1.0E-4F) {
                        this.expansionFor = expansionFor;
                    }
                }
            }
        }
    }

    public void id_3121() {
        if (this.animateRejectedHit.isEnabled()) {
            if (mc.player != null) {
                mc.player.swingHand(Hand.MAIN_HAND);
                mc.player.resetLastAttackedTicks();
            }
        }
    }

    private void id_3103() {
        if (!this.serverBoxCorrection.isEnabled() || this.id_3064 || mc.player == null || mc.world == null) {
            this.forgetTarget();
        } else if (BlockPlaceUtil.id_3123 != null) {
            this.forgetTarget();
        } else {
            LivingEntity entity = this.getEntity();
            if (entity == null) {
                this.forgetTarget();
            } else {
                long now = System.currentTimeMillis();
                if (entity != this.entity2) {
                    this.entity2 = entity;
                    this.lastTime2 = now;
                    this.yaw = mc.player.getYaw();
                    this.pitch = mc.player.getPitch();
                    this.id_3070 = true;
                }

                Vec3d position = this.computePosition(entity);
                float[] values = this.id_3126(position);
                float var6 = MathHelper.wrapDegrees(values[0] - this.yaw);
                float var7 = values[1] - this.pitch;
                double var8 = Math.hypot(var6, var7);
                float value = var8 > 2.0 ? this.correctionPull.getValue() : this.correctionTracking.getValue();
                double value2 = MathHelper.clamp(value, 0.05F, 1.0F);
                if (this.humanizedPull.isSelected()) {
                    double var13 = MathHelper.clamp((now - this.lastTime2) / 200.0, 0.0, 1.0);
                    double var15 = var13 * var13 * (3.0 - 2.0 * var13);
                    double var17 = MathHelper.clamp(var8 / 15.0, 0.15, 1.0);
                    value2 = MathHelper.clamp(value * var15 * var17 * ThreadLocalRandom.current().nextDouble(0.9, 1.1), 0.01, 1.0);
                }

                float gcd = Math.max(MouseSensitivityUtil.getGcd(), 1.0E-4F);
                float var14 = roundToStep((float)(var6 * value2), gcd);
                float var20 = roundToStep((float)(var7 * value2), gcd);
                if (var14 == 0.0F && Math.abs(var6) > gcd) {
                    var14 = Math.copySign(gcd, var6);
                }

                if (var20 == 0.0F && Math.abs(var7) > gcd) {
                    var20 = Math.copySign(gcd, var7);
                }

                this.yaw = this.yaw + Math.copySign(Math.min(Math.abs(var14), Math.abs(var6)), var6);
                this.pitch = MathHelper.clamp(this.pitch + Math.copySign(Math.min(Math.abs(var20), Math.abs(var7)), var7), -90.0F, 90.0F);
                BlockPlaceUtil.updateOverrideYaw(this.yaw, this.pitch);
            }
        }
    }

    private void updateState() {
        if (mc.player != null && mc.options != null) {
            this.id_3064 = this.resetWhileUsing.isEnabled() && (mc.player.isUsingItem() || mc.options.useKey != null && mc.options.useKey.isPressed());
            if (this.id_3064) {
                this.forgetTarget();
            }
        } else {
            this.id_3064 = false;
        }
    }

    private float[] id_3126(Vec3d position) {
        Vec3d eyePos = mc.player.getEyePos();
        double var3 = position.x - eyePos.x;
        double var5 = position.y - eyePos.y;
        double var7 = position.z - eyePos.z;
        double var9 = Math.sqrt(var3 * var3 + var7 * var7);
        return new float[]{(float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var5, var9)))};
    }

    private LivingEntity getEntity() {
        Vec3d eyePos = mc.player.getEyePos();
        Vec3d rotationVec = mc.player.getRotationVec(1.0F);
        double correctionScanRange = this.correctionScanRange.getValue();
        LivingEntity entity2 = null;
        double var6 = correctionScanRange * correctionScanRange;

        for (Entity entity3 : mc.world.getEntities()) {
            if (entity3 instanceof LivingEntity entity && this.shouldExpand(entity)) {
                float expansionFor = this.getExpansionFor(entity);
                if (!(expansionFor <= 0.0F)) {
                    Box boundingBox = entity.getBoundingBox();
                    if (!this.rayHitsBox(boundingBox, eyePos, rotationVec, correctionScanRange) && this.rayHitsBox(createBox(boundingBox, (double)expansionFor), eyePos, rotationVec, correctionScanRange)) {
                        double var13 = mc.player.squaredDistanceTo(entity);
                        if (var13 < var6) {
                            var6 = var13;
                            entity2 = entity;
                        }
                    }
                }
            }
        }

        return entity2;
    }

    private Vec3d computePosition(LivingEntity entity) {
        Box boundingBox = entity.getBoundingBox();
        float expansionFor = this.getExpansionFor(entity);
        Vec3d eyePos = mc.player.getEyePos();
        Vec3d rotationVec = mc.player.getRotationVec(1.0F);
        Vec3d to = eyePos.add(rotationVec.multiply((double)this.correctionScanRange.getValue()));
        Vec3d position = createBox(boundingBox, (double)expansionFor).raycast(eyePos, to).orElse(boundingBox.getCenter());
        double var8 = Math.min(0.2, Math.min(boundingBox.getLengthX(), boundingBox.getLengthZ()) * 0.25);
        Vec3d position2 = position.add(entity.getVelocity().multiply(0.1));
        return new Vec3d(
            MathHelper.clamp(position2.x, boundingBox.minX + var8, boundingBox.maxX - var8),
            MathHelper.clamp(
                position2.y,
                boundingBox.minY + 0.05,
                boundingBox.maxY - 0.05
            ),
            MathHelper.clamp(position2.z, boundingBox.minZ + var8, boundingBox.maxZ - var8)
        );
    }

    private boolean id_3102(LivingEntity entity) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            float expansionFor = this.getExpansionFor(entity);
            if (!(expansionFor <= 0.0F) && mc.player != null) {
                Vec3d eyePos = mc.player.getEyePos();
                Vec3d rotationVec = mc.player.getRotationVec(1.0F);
                double correctionScanRange = this.correctionScanRange.getValue();
                Box boundingBox = entity.getBoundingBox();
                return !this.rayHitsBox(boundingBox, eyePos, rotationVec, correctionScanRange) && this.rayHitsBox(createBox(boundingBox, expansionFor), eyePos, rotationVec, correctionScanRange);
            } else {
                return false;
            }
        }
    }

    private boolean isValidTarget(LivingEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.player != null && entity != mc.player && entity.isAlive() && !entity.isRemoved()) {
            if (entity instanceof PlayerEntity entity2
                && (entity2.isSpectator() || AntiBotModule.isBot(entity2) || Moondlc.getInstance().getFriendManager().isFriend(entity2.getGameProfile().getName()))) {
                return false;
            } else if (this.anyLiving.isSelected()) {
                return true;
            } else {
                return this.players.isSelected() ? entity instanceof PlayerEntity : this.creatures.isSelected() && entity instanceof MobEntity;
            }
        } else {
            return false;
        }
    }

    private boolean id_3090(PlayerEntity player) {
        int index = 0;
        boolean var3 = false;

        index = 0;
        loop1:
        while (true) {
            if (index >= player.getInventory().armor.size()) {
                var3 = false;
            } else {
                if (((ItemStack)player.getInventory().armor.get(index)).isEmpty()) {
                    index++;
                    continue loop1;
                }

                var3 = true;
            }

            return var3;
        }
    }

    private boolean isWeapon(ItemStack mainHandStack) {
        return !mainHandStack.isEmpty()
            && (
                mainHandStack.getItem() instanceof SwordItem
                    || mainHandStack.getItem() instanceof AxeItem
                    || mainHandStack.getItem() instanceof TridentItem
                    || mainHandStack.getItem() instanceof MaceItem
            );
    }

    private boolean isWeapon() {
        return this.isWeapon(mc.player.getMainHandStack()) || this.isWeapon(mc.player.getOffHandStack());
    }

    private float getExpansion() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return Math.max(0.0F, this.presetExpansion.isEnabled() ? this.presetAmount.getValue() : this.adjustableAmount.getValue());
        }
    }

    private void id_3112() {
        if (!this.rememberStruckTarget.isEnabled()) {
            this.updateEntity();
        } else {
            if (this.entity != null && (!this.entity.isAlive() || this.entity.isRemoved() || System.currentTimeMillis() >= this.id_3063)) {
                this.updateEntity();
            }
        }
    }

    private boolean rayHitsBox(Box boundingBox, Vec3d pos, Vec3d rotationVec, double value) {
        return boundingBox.contains(pos) || boundingBox.raycast(pos, pos.add(rotationVec.multiply(value))).isPresent();
    }

    private static Box createBox(Box boundingBox, double expansionFor) {
        return new Box(boundingBox.minX - expansionFor, boundingBox.minY, boundingBox.minZ - expansionFor, boundingBox.maxX + expansionFor, boundingBox.maxY, boundingBox.maxZ + expansionFor);
    }

    private static Vec3d computePosition(float yaw, float pitch) {
        float value = pitch * 0.017453292F;
        float value2 = -yaw * 0.017453292F;
        float var4 = MathHelper.cos(value);
        return new Vec3d(MathHelper.sin(value2) * var4, -MathHelper.sin(value), MathHelper.cos(value2) * var4);
    }

    private void reset() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.pressed = false;
        this.pressed2 = false;
        this.pressed3 = false;
    }

    private boolean isPressed(KeyBindSetting growKey) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return growKey.getKey() != -1 && KeyNameUtil.isPressed(growKey.getKey()) && mc.currentScreen == null;
        }
    }

    private void forgetTarget() {
        this.entity2 = null;
        this.lastTime2 = 0L;
        this.yaw = 0.0F;
        this.pitch = 0.0F;
        this.id_3070 = false;
    }

    private static double id_3115(Vec3d eyePos, Box boundingBox) {
        double var2 = eyePos.x - MathHelper.clamp(eyePos.x, boundingBox.minX, boundingBox.maxX);
        double var4 = eyePos.y - MathHelper.clamp(eyePos.y, boundingBox.minY, boundingBox.maxY);
        double var6 = eyePos.z - MathHelper.clamp(eyePos.z, boundingBox.minZ, boundingBox.maxZ);
        return var2 * var2 + var4 * var4 + var6 * var6;
    }

    private static float roundToStep(float var0, float gcd) {
        return Math.round(var0 / gcd) * gcd;
    }

    private void updateEntity() {
        this.entity = null;
        this.id_3063 = 0L;
    }

    private void resetPreview() {
        this.expansionFor = 0.0F;
        this.lastTime = 0L;
        this.shouldRenderHitboxes = false;
    }

    public boolean shouldExpand() {
        return this.isEnabled() && this.suppressExtendedIndicator.isEnabled() && mc.targetedEntity instanceof LivingEntity entity && this.shouldExpand(entity) && this.id_3102(entity);
    }
}
