package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.client.util.InputUtil.Key;

@ModuleInfo(name = "ElytraHelper", category = ModuleCategory.MOVEMENT, desc = "Provides helper utilities for safer elytra flight")
public class ElytraHelperModule extends ModuleBase {
    private final KeyBindSetting fireworkKey = new KeyBindSetting(this, "Firework Key").withKey(-1);
    private final BooleanSetting autoStart = new BooleanSetting(this, "Auto Start").defaultValue(true);
    private final BooleanSetting fastStart = new BooleanSetting(this, "Fast Start", this::id_7846).defaultValue(true);
    private final BooleanSetting combatRelaunch = new BooleanSetting(this, "Combat Relaunch").defaultValue(true);
    private final SliderSetting relaunchDelay = new SliderSetting(this, "Relaunch Delay", this::id_11020)
        .min(0.0F)
        .max(1000.0F)
        .step(25.0F)
        .defaultValue(175.0F);
    private final BooleanSetting relaunchFirework = new BooleanSetting(this, "Relaunch Firework", this::id_6413).defaultValue(true);
    private final BooleanSetting autoFirework = new BooleanSetting(this, "Auto Firework").defaultValue(false);
    private final SliderSetting delay = new SliderSetting(this, "Delay", this::Cls_233)
        .min(100.0F)
        .max(2000.0F)
        .step(25.0F)
        .defaultValue(650.0F);
    private final BooleanSetting onlyWithTarget = new BooleanSetting(this, "Only With Target", this::id_5484).defaultValue(false);
    private final BooleanSetting onlyWhileGliding = new BooleanSetting(this, "Only While Gliding", this::id_11022).defaultValue(true);
    private final Timer timer = new Timer();
    private final Timer timer2 = new Timer();
    private boolean id_11023 = false;
    private boolean id_0915 = false;
    private boolean relaunchFirework2 = false;
    private ElytraHelperState idle = ElytraHelperState.IDLE;
    private boolean relaunchFirework22;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_5755 = -869962450;
    private static final int Cls_148 = 1413921618;

    @Override
    public void onEnable() {
        this.id_11023 = false;
        this.id_0915 = false;
        this.relaunchFirework2 = false;
        this.idle = ElytraHelperState.IDLE;
        this.relaunchFirework22 = false;
        this.timer.reset();
        this.timer2.reset();
    }

    @Override
    public void onDisable() {
        this.id_11023 = false;
        this.id_0915 = false;
        this.relaunchFirework2 = false;
        this.restoreJumpKey();
        this.idle = ElytraHelperState.IDLE;
        this.relaunchFirework22 = false;
    }

    private boolean id_11020() {
        return !this.combatRelaunch.isEnabled();
    }

    private void onTick(TickEvent event) {
        boolean var2 = false;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player == null) {
            return;
        }

        if (mc.world != null) {
            if (!this.id_11028()) {
                var2 = this.id_11029();
                if (!var2) {
                    this.id_8968();
                }

                this.id_11030();
                this.id_11031();
                return;
            }

            return;
        }
    }

    private boolean id_6413() {
        return !this.combatRelaunch.isEnabled();
    }

    private boolean id_11022() {
        return !this.autoFirework.isEnabled();
    }

    private boolean Cls_233() {
        return !this.autoFirework.isEnabled();
    }

    private boolean id_11029() {
        boolean var1 = false;
        boolean var2 = false;

        block1: {
            if (this.combatRelaunch.isEnabled()) {
                var1 = mc.player
                    .getEquippedStack(
                        EquipmentSlot.CHEST
                    )
                    .isOf(
                        Items.ELYTRA
                    );
                if (var1) {
                    if (!mc.player.isTouchingWater()) {
                        if (!mc.player.isSubmergedInWater()) {
                            if (!mc.player.isInLava()) {
                                if (!mc.player.isGliding()) {
                                    if (this.id_0915) {
                                        if (mc.player.isOnGround()) {
                                            var2 = true;
                                            break block1;
                                        }

                                        this.startTakeoff(
                                            this.relaunchFirework2
                                        );
                                        this.id_11023 = true;
                                        this.id_0915 = false;
                                        this.relaunchFirework2 = false;
                                        this.timer2.reset();
                                        var2 = true;
                                        break block1;
                                    }

                                    if (!mc.player.isOnGround()) {
                                        var2 = false;
                                        break block1;
                                    }

                                    if (this.timer2.hasElapsed((long)this.relaunchDelay.getValue())) {
                                        mc.player.jump();
                                        this.id_0915 = true;
                                        this.relaunchFirework2 = this.relaunchFirework.isEnabled();
                                        this.id_11023 = true;
                                        this.timer2.reset();
                                        var2 = true;
                                        break block1;
                                    }

                                    var2 = true;
                                    break block1;
                                }

                                this.id_0915 = false;
                                this.relaunchFirework2 = false;
                                var2 = false;
                                break block1;
                            }
                        }
                    }
                }

                this.id_0915 = false;
                this.relaunchFirework2 = false;
                var2 = false;
            } else {
                this.id_0915 = false;
                this.relaunchFirework2 = false;
                var2 = false;
            }
        }

        return var2;
    }

    private void startTakeoff(boolean relaunchFirework2) {
        if (this.idle == ElytraHelperState.IDLE) {
            if (mc.player != null) {
                if (!mc.player.isOnGround()) {
                    this.relaunchFirework22 = relaunchFirework2;
                    mc.options.jumpKey.setPressed(false);
                    this.idle = ElytraHelperState.JUMPING;
                    return;
                }
            }
        }
    }

    private void id_8968() {
        boolean var1 = mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
        if (!var1) {
            this.id_11023 = false;
        } else if (mc.player.isOnGround() || mc.player.isTouchingWater() || mc.player.isSubmergedInWater() || mc.player.isInLava()) {
            this.id_11023 = false;
        } else if (this.autoStart.isEnabled() && !mc.player.isGliding() && !(mc.player.fallDistance <= 0.0F)) {
            this.startTakeoff(this.fastStart.isEnabled() && !this.id_11023);
            this.id_11023 = true;
        }
    }

    private boolean id_11028() {
        boolean var1 = false;

        block1: {
            if (this.idle != ElytraHelperState.IDLE) {
                if (mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
                    if (!mc.player.isOnGround()) {
                        if (!mc.player.isTouchingWater()) {
                            if (!mc.player.isSubmergedInWater()) {
                                if (!mc.player.isInLava()) {
                                    if (this.idle != ElytraHelperState.JUMPING) {
                                        this.restoreJumpKey();
                                        this.idle = ElytraHelperState.IDLE;
                                        var1 = true;
                                        break block1;
                                    }

                                    mc.player.startGliding();
                                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_FALL_FLYING));
                                    mc.options.jumpKey.setPressed(true);
                                    if (this.relaunchFirework22) {
                                        this.useFireworkRocket();
                                        this.timer.reset();
                                    }

                                    this.relaunchFirework22 = false;
                                    this.idle = ElytraHelperState.STARTING_GLIDE;
                                    var1 = true;
                                    break block1;
                                }
                            }
                        }
                    }
                }

                this.restoreJumpKey();
                this.idle = ElytraHelperState.IDLE;
                this.relaunchFirework22 = false;
                var1 = true;
            } else {
                var1 = false;
            }
        }

        return var1;
    }

    private void restoreJumpKey() {
        if (mc.options != null) {
            if (mc.getWindow() != null) {
                mc.options.jumpKey.setPressed(InputUtil.isKeyPressed(mc.getWindow().getHandle(), mc.options.jumpKey.getDefaultKey().getCode()));
                return;
            }
        }
    }

    private void id_11030() {
        if (!mc.player.isGliding()) {
            return;
        }

        if (this.fireworkKey.getKey() != -1) {
            if (KeyNameUtil.isPressed(this.fireworkKey.getKey())) {
                if (this.timer.hasElapsed(500L)) {
                    this.useFireworkRocket();
                    this.timer.reset();
                }
            }
        }
    }

    private void id_11031() {
        if (this.autoFirework.isEnabled()) {
            if (!this.onlyWhileGliding.isEnabled() || mc.player.isGliding()) {
                LivingEntity target = AuraModule.getInstance().getTarget();
                boolean var2 = target != null;
                if (!this.onlyWithTarget.isEnabled() || var2) {
                    if (this.timer.hasElapsed((long)this.delay.getValue())) {
                        double var3 = Math.hypot(mc.player.getVelocity().x, mc.player.getVelocity().z)
                            * 20.0;
                        if (var2) {
                            double var5 = mc.player.getPos().distanceTo(target.getPos());
                            double var7 = Math.hypot(target.getVelocity().x, target.getVelocity().z)
                                * 20.0;
                            if (var5 < 5.0
                                && var3 > var7 * 0.9) {
                                return;
                            }
                        } else if (var3 > 22.0) {
                            return;
                        }

                        this.useFireworkRocket();
                        this.timer.reset();
                    }
                }
            }
        }
    }

    private void useFireworkRocket() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.player != null && mc.interactionManager != null) {
            int selectedSlot2 = -1;

            for (int selectedSlot = 0; selectedSlot < 9; selectedSlot++) {
                ItemStack stack = mc.player.getInventory().getStack(selectedSlot);
                if (!stack.isEmpty() && stack.getItem() == Items.FIREWORK_ROCKET) {
                    selectedSlot2 = selectedSlot;
                    break;
                }
            }

            if (selectedSlot2 != -1) {
                int selectedSlot = mc.player.getInventory().selectedSlot;
                mc.player.getInventory().selectedSlot = selectedSlot2;
                mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                mc.player.swingHand(Hand.MAIN_HAND);
                mc.player.getInventory().selectedSlot = selectedSlot;
            }
        }
    }

    private boolean id_7846() {
        return !this.autoStart.isEnabled();
    }

    private boolean id_5484() {
        return !this.autoFirework.isEnabled();
    }
}
