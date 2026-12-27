package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.Moondlc;

public class AuraAttackTiming implements ClientAccess {
    private int id_4429;
    private float Cls_585 = 0.94F;
    private boolean sprintStopped;
    private long id_4431;
    private long id_4432;
    private long lastTime = 0L;
    private long id_3687 = 0L;
    private boolean id_4434 = true;

    public boolean id_4438(ClientPlayerEntity p, boolean combatVersion, boolean tpsSync, boolean randomizeTiming, boolean auraMode) {
        if (p == null) {
            return false;
        }

        if (combatVersion) {
            return System.nanoTime() >= this.id_4431;
        }

        boolean var6 = AttackConditions.id_4439();
        boolean var7 = AuraRaycastUtil.canCritical(p) || var6 && !p.isOnGround() || CriticalsModule.nfI() != null && CriticalsModule.nfI().isEnabled() && CriticalsModule.nfI().nU();
        float var8 = !auraMode && !var7 ? this.getRequiredCooldown(tpsSync, randomizeTiming, auraMode) : 0.9F;
        if (p.getAttackCooldownProgress(0.5F) < var8) {
            this.lastTime = 0L;
            return false;
        }

        if (!auraMode && !this.id_4434 && !var7) {
            if (this.lastTime == 0L) {
                this.lastTime = System.nanoTime();
                this.id_3687 = (long)(
                    (
                            5.0
                                + Math.random() * 15.0
                        )
                        * 1000000.0
                );
            }

            return System.nanoTime() - this.lastTime >= this.id_3687;
        } else {
            this.lastTime = 0L;
            return true;
        }
    }

    public float getTicksUntilAttack(ClientPlayerEntity player, boolean combatVersion, boolean tpsSync, boolean randomizeTiming, boolean auraMode) {
        if (combatVersion) {
            return Math.max(0.0F, (float)(this.id_4431 - System.nanoTime()) / 5.0E7F);
        }

        if (player == null) {
            return 1.0F / 0.0F;
        }

        double attributeValue = player.getAttributeValue(EntityAttributes.ATTACK_SPEED);
        if (attributeValue <= 0.0) {
            return 1.0F / 0.0F;
        }

        float var8 = (float)(20.0 / attributeValue);
        float attackCooldownProgress = player.getAttackCooldownProgress(0.5F);
        float requiredCooldown = this.getRequiredCooldown(tpsSync, randomizeTiming, auraMode);
        return Math.max(0.0F, (requiredCooldown - attackCooldownProgress) * var8);
    }

    public void restoreSprint(ClientPlayerEntity player) {
        if (player != null) {
            if (this.sprintStopped) {
                player.setSprinting(true);
            }
        }

        this.sprintStopped = false;
        this.id_4432 = 0L;
        AuraModule.blockingSprint = false;
    }

    public boolean id_4447(
        ClientPlayerEntity player,
        LivingEntity target,
        Box box3,
        float yaw,
        float pitch,
        double range,
        boolean var8,
        AttackDecision attackDecision,
        SprintResetDecision sprintResetDecision,
        boolean shieldBreaker,
        boolean eating,
        boolean var13,
        boolean var14,
        boolean autoJump,
        boolean predictCriticals,
        Runnable action,
        boolean combatVersion,
        boolean tpsSync,
        boolean randomizeTiming,
        boolean auraMode,
        float minCps,
        float maxCps
    ) {
        if (player != null && target != null && target.isAlive()) {
            this.id_2993(player, attackDecision, sprintResetDecision);
            if (eating && AttackConditions.isEating()) {
                this.restoreSprint(player);
                return false;
            }

            Box box = box3 != null ? box3.expand(target.getTargetingMargin()) : target.getBoundingBox().expand(target.getTargetingMargin());
            if (AuraRaycastUtil.getDistanceToBox(player, box) > range) {
                this.restoreSprint(player);
                return false;
            }

            boolean var25 = this.id_4450(player, attackDecision, predictCriticals, auraMode);
            if (sprintResetDecision != SprintResetDecision.NONE && var25 && !this.isOnGround(player)) {
                boolean var26 = player.isSprinting() || this.isPressed();
                this.id_4453(player, var26);
                if (var26 && sprintResetDecision == SprintResetDecision.PACKET) {
                    return false;
                }
            }

            if (!this.id_4438(player, combatVersion, tpsSync, randomizeTiming, auraMode)) {
                if (!var25 && !this.isOnGround(player)) {
                    this.restoreSprint(player);
                }

                return false;
            } else if (!var14) {
                if (!var25 && !this.isOnGround(player)) {
                    this.restoreSprint(player);
                }

                return false;
            } else {
                boolean b = var8 && !var13;
                if (!AuraRaycastUtil.raycastHitsBox(player, box, yaw, pitch, range, b)) {
                    if (!var25 && !this.isOnGround(player)) {
                        this.restoreSprint(player);
                    }

                    return false;
                } else {
                    boolean var27 = autoJump && attackDecision != AttackDecision.ALWAYS && this.id_4457(player);
                    if (var27) {
                        player.jump();
                        return false;
                    }

                    if (!this.id_1091(player, target, range, attackDecision, auraMode)) {
                        if (!var25 && !this.isOnGround(player)) {
                            this.restoreSprint(player);
                        }

                        return false;
                    } else {
                        if (action != null) {
                            action.run();
                        }

                        this.attackEntity(player, target, shieldBreaker);
                        this.lastTime = 0L;
                        if (combatVersion) {
                            this.id_4459(minCps, maxCps, tpsSync, auraMode);
                        } else {
                            this.Cls_585 = this.id_4460();
                        }

                        AuraModule.blockingSprint = false;
                        this.id_4432 = 0L;
                        if (this.sprintStopped) {
                            this.sprintStopped = false;
                        }

                        return true;
                    }
                }
            }
        } else {
            this.restoreSprint(player);
            return false;
        }
    }

    public void reset() {
        this.id_4434 = true;
        this.lastTime = 0L;
    }

    private boolean isOnGround(ClientPlayerEntity player) {
        boolean var2 = false;

        block1: {
            if (AuraModule.blockingSprint) {
                if (player != null) {
                    if (!player.isOnGround()) {
                        if (System.currentTimeMillis() <= this.id_4432) {
                            var2 = true;
                            break block1;
                        }

                        this.restoreSprint(player);
                        var2 = false;
                        break block1;
                    }
                }

                this.restoreSprint(player);
                var2 = false;
            } else {
                var2 = false;
            }
        }

        return var2;
    }

    private float id_4462() {
        float var1 = 0.0F;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        var1 = this.id_4494();
        return MathHelper.clamp(20.0F / var1, 1.0F, 3.0F);
    }

    private int id_4467(ClientPlayerEntity p) {
        if (AuraRaycastUtil.canCritical(p)) {
            return 0;
        }

        boolean var2 = !p.isOnGround();
        double y = p.getVelocity().y;
        if (!var2) {
            boolean var5 = mc.options != null && mc.options.jumpKey.isPressed();
            if (!var5) {
                return -1;
            }

            y = 0.42;
        }

        float fallDistance = p.fallDistance;

        for (int i = 1; i <= 8; i++) {
            y = (y - 0.08) * 0.98;
            if (y < 0.0) {
                fallDistance += (float)(-y);
                if (fallDistance > 0.0F) {
                    return i;
                }
            }
        }

        return -1;
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void attackEntity(ClientPlayerEntity player, LivingEntity target, boolean shieldBreaker) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        int selectedSlot = player.getInventory().selectedSlot;
        int selectedSlot2 = -1;
        int var6 = -1;
        int selectedSlot3 = -1;
        if (shieldBreaker && this.id_4490(target)) {
            selectedSlot2 = this.id_1900(player);
            if (selectedSlot2 == -1) {
                var6 = this.id_3287(player);
                if (var6 != -1) {
                    selectedSlot3 = InventoryUtil.id_4471();
                    if (selectedSlot3 != -1) {
                        selectedSlot2 = selectedSlot3;
                    }
                }
            }
        }

        boolean var8 = selectedSlot2 != -1 && selectedSlot2 != selectedSlot;
        if (var8) {
            player.getInventory().selectedSlot = selectedSlot2;
        }

        boolean var14 = false /* VF: Semaphore variable */;

        try {
            var14 = true;
            mc.interactionManager.attackEntity(player, target);
            player.swingHand(Hand.MAIN_HAND);
            var14 = false;
        } finally {
            if (var14) {
                if (var8) {
                    player.getInventory().selectedSlot = selectedSlot;
                }
            }
        }

        if (var8) {
            player.getInventory().selectedSlot = selectedSlot;
        }

        this.id_4434 = false;
        this.id_4429++;
    }

    private boolean id_0571(ClientPlayerEntity p, LivingEntity entity, double var3) {
        if (p != null && entity != null) {
            double distanceToBox = AuraRaycastUtil.getDistanceToBox(p, entity.getBoundingBox().expand(entity.getTargetingMargin()));
            if (distanceToBox >= var3 - 0.15000000596046448) {
                Vec3d velocity = p.getVelocity();
                Vec3d velocity2 = entity.getVelocity();
                double var9 = entity.getX() - p.getX();
                double var11 = entity.getZ() - p.getZ();
                double var13 = Math.hypot(var9, var11);
                if (var13 > 1.0E-4) {
                    double var15 = velocity2.x - velocity.x;
                    double var17 = velocity2.z - velocity.z;
                    double var19 = (var15 * var9 + var17 * var11) / var13;
                    return var19 > 0.05;
                }
            }

            return false;
        } else {
            int var25 = 0;
            if (LauncherSession.getStateCode() == 0) {
                var25 = 0 ^ 14092;
            }

            return var25 != 0;
        }
    }

    private void stopSprinting(ClientPlayerEntity player) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (player != null) {
            player.setSprinting(false);
            if (mc.options != null) {
                if (mc.options.sprintKey != null) {
                    mc.options.sprintKey.setPressed(false);
                }

                return;
            }
        }
    }

    private boolean id_1091(ClientPlayerEntity p, LivingEntity target, double range, AttackDecision attackDecision, boolean auraMode) {
        if (p.getMainHandStack().isOf(Items.MACE)) {
            return true;
        }

        if (attackDecision == AttackDecision.ALWAYS) {
            return true;
        }

        CriticalsModule nfI = CriticalsModule.nfI();
        if (nfI != null && nfI.isEnabled() && nfI.nU()) {
            return true;
        }

        if (!AuraRaycastUtil.id_4484(p)) {
            return true;
        }

        boolean canCritical = AuraRaycastUtil.canCritical(p);
        if (attackDecision == AttackDecision.CRITICALS_ONLY) {
            return canCritical;
        }

        if (attackDecision != AttackDecision.SMART) {
            return true;
        }

        if (canCritical) {
            return true;
        }

        if (!p.isOnGround()) {
            return false;
        }

        boolean var9 = mc.options != null && mc.options.jumpKey.isPressed();
        return !var9;
    }

    public boolean isOnGround() {
        return this.isOnGround(mc.player);
    }

    private boolean id_4490(LivingEntity target) {
        if (!(target instanceof PlayerEntity player)) {
            int var12 = 0;
            if (LauncherSession.getStateCode() == 0) {
                var12 = 0 ^ '\uf8fd';
            }

            return var12 != 0;
        } else {
            ItemStack offHandStack = player.getOffHandStack();
            ItemStack mainHandStack = player.getMainHandStack();
            boolean var5 = offHandStack.getItem() instanceof ShieldItem || mainHandStack.getItem() instanceof ShieldItem;
            if (!var5) {
                return false;
            }

            if (player.isBlocking()) {
                return true;
            }

            if (!player.isUsingItem()) {
                return false;
            }

            ItemStack activeItem = player.getActiveItem();
            return activeItem.getItem() instanceof ShieldItem || activeItem.isEmpty() && (offHandStack.getItem() instanceof ShieldItem || mainHandStack.getItem() instanceof ShieldItem);
        }
    }

    private void id_4453(ClientPlayerEntity player, boolean var2) {
        this.sprintStopped |= var2;
        this.id_4432 = System.currentTimeMillis() + 1200L;
        AuraModule.blockingSprint = true;
        this.stopSprinting(player);
    }

    private void id_2993(ClientPlayerEntity player, AttackDecision attackDecision, SprintResetDecision sprintResetDecision) {
        if (sprintResetDecision != SprintResetDecision.NONE) {
            if (attackDecision != AttackDecision.ALWAYS) {
                if (!player.getMainHandStack().isOf(Items.MACE)) {
                    if (!this.isOnGround(player)) {
                        return;
                    }

                    this.stopSprinting(player);
                    return;
                }
            }
        }

        this.restoreSprint(player);
    }

    private boolean isPressed() {
        return mc.options != null && mc.options.sprintKey.isPressed();
    }

    private float getRequiredCooldown(boolean tpsSync, boolean randomizeTiming, boolean auraMode) {
        if (auraMode) {
            return 1.0F;
        }

        float var4 = 1.0F;
        if (randomizeTiming) {
            var4 = 0.97F
                + (float)(Math.random() * 0.029999999329447746);
        }

        return Math.min(var4, 1.0F);
    }

    private float id_4460() {
        return 1.0F;
    }

    private float id_4494() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        float tps = 20.0F;
        if (Moondlc.getInstance().getTpsHandler() != null) {
            tps = Moondlc.getInstance().getTpsHandler().getTps();
        }

        return Float.isFinite(tps) && tps > 0.0F ? tps : 20.0F;
    }

    private void id_4459(float minCps, float maxCps, boolean tpsSync, boolean auraMode) {
        float var5 = Math.max(1.0F, Math.min(minCps, maxCps));
        float var6 = Math.max(var5, Math.max(minCps, maxCps));
        float var7 = auraMode ? var6 : var5 + (float)(Math.random() * (var6 - var5));
        long var8 = (long)(1.0E9F / var7);
        if (tpsSync) {
            var8 = Math.max(50000000L, (long)((float)var8 * this.id_4462()));
        }

        this.id_4431 = System.nanoTime() + var8;
    }

    private boolean id_4450(ClientPlayerEntity p, AttackDecision attackDecision, boolean predictCriticals, boolean auraMode) {
        if (attackDecision == AttackDecision.ALWAYS || p.getMainHandStack().isOf(Items.MACE)) {
            return false;
        }

        if (this.id_4499(p)) {
            return false;
        }

        if (AuraModule.blockingSprint && !p.isOnGround()) {
            return true;
        }

        if (!p.isOnGround() && p.fallDistance > 0.0F) {
            return true;
        }

        if (!predictCriticals) {
            return !p.isOnGround() && p.getVelocity().y < 0.0;
        }

        int var5 = this.id_4467(p);
        int var6 = auraMode ? 1 : 2;
        return var5 >= 0 && var5 <= var6;
    }

    private boolean id_4457(ClientPlayerEntity player) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return player.isOnGround()
                && !player.isClimbing()
                && !player.isTouchingWater()
                && !player.isInLava()
                && !player.hasVehicle()
                && !player.getAbilities().flying;
        }
    }

    private int id_3287(ClientPlayerEntity player) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        int i2 = -1;
        int axePriority2 = -1;

        for (int i = 9; i < 36; i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.getItem() instanceof AxeItem) {
                int axePriority = this.getAxePriority(stack);
                if (axePriority > axePriority2) {
                    axePriority2 = axePriority;
                    i2 = i;
                }
            }
        }

        return i2;
    }

    private int getAxePriority(ItemStack stack) {
        int var2 = 0;

        if (stack == null) {
            var2 = -1;
        } else if (!(stack.getItem() instanceof AxeItem)) {
            var2 = -1;
        } else if (stack.isOf(Items.NETHERITE_AXE)) {
            var2 = 6;
        } else if (stack.isOf(Items.DIAMOND_AXE)) {
            var2 = 5;
        } else if (stack.isOf(Items.IRON_AXE)) {
            var2 = 4;
        } else if (!stack.isOf(Items.STONE_AXE)) {
            if (!stack.isOf(Items.GOLDEN_AXE)) {
                if (stack.isOf(Items.WOODEN_AXE)) {
                    var2 = 1;
                } else {
                    var2 = 0;
                }
            } else {
                var2 = 2;
            }
        } else {
            var2 = 3;
        }

        return var2;
    }

    private int id_1900(ClientPlayerEntity player) {
        int i2 = -1;
        int axePriority2 = -1;

        for (int i = 0; i < 9; i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.getItem() instanceof AxeItem) {
                int axePriority = this.getAxePriority(stack);
                if (axePriority > axePriority2) {
                    axePriority2 = axePriority;
                    i2 = i;
                }
            }
        }

        return i2;
    }

    private boolean id_4499(ClientPlayerEntity p) {
        return p.isClimbing()
            || p.isTouchingWater()
            || p.isInLava()
            || p.hasVehicle()
            || p.getAbilities().flying
            || p.isGliding()
            || p.hasStatusEffect(StatusEffects.BLINDNESS)
            || p.hasStatusEffect(StatusEffects.LEVITATION)
            || p.hasStatusEffect(StatusEffects.SLOW_FALLING);
    }

    public void id_4501() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_4429 = 0;
        this.id_4434 = true;
        this.id_4431 = 0L;
        this.Cls_585 = 0.94F;
        this.sprintStopped = false;
        this.id_4432 = 0L;
        AuraModule.blockingSprint = false;
    }

    public void id_4502() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_4429 = 0;
        this.id_4434 = true;
        this.id_4431 = 0L;
        this.Cls_585 = this.id_4460();
        this.sprintStopped = false;
        this.id_4432 = 0L;
        AuraModule.blockingSprint = false;
    }

    public float id_4503() {
        return this.Cls_585;
    }

    public int id_2379() {
        return this.id_4429;
    }
}
