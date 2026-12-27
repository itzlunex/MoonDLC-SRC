package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SwordItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "Upward Pearl", category = ModuleCategory.COMBAT, desc = "Throws a pearl and wind charge upward in sequence")
public class UpwardPearlModule extends ModuleBase {
    private final KeyBindSetting executeKey = new KeyBindSetting(this, "Execute Key");
    private final KeyBindSetting jumpExecuteKey = new KeyBindSetting(this, "Jump Execute Key");
    private final SliderSetting windDelay = new SliderSetting(this, "Wind Delay").min(1.0F).max(8.0F).step(1.0F).defaultValue(2.0F);
    private final SliderSetting hopHeight = new SliderSetting(this, "Hop Height")
        .min(0.4F)
        .max(2.5F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final SliderSetting hopTimeout = new SliderSetting(this, "Hop Timeout")
        .min(2.0F)
        .max(20.0F)
        .step(1.0F)
        .defaultValue(8.0F);
    private UpwardPearlState selectPearl = UpwardPearlState.IDLE;
    private PearlSlotPlan pearlSlotPlan;
    private PearlSlotPlan pearlSlotPlan2;
    private boolean id_4885;
    private boolean id_0757;
    private boolean id_5937;
    private boolean id_5938;
    private boolean id_5939;
    private boolean id_5940;
    private int slot = -1;
    private int windDelay2;
    private int id_2642;
    private double y;
    private float yaw;
    private float pitch;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<PreTickEvent> preTickListener = this::onPreTick;
    private static final int id_5947 = 95327083;
    private static final int id_5948 = -725968595;

    @Override
    public void onEnable() {
        if (LauncherSession.isVerified()) {
            this.id_5939 = false;
            this.id_5940 = false;
            this.reset();
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isVerified()) {
            this.cancel();
            this.id_5939 = false;
            this.id_5940 = false;
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private static void id_5954(int inventorySlot, int hotbarSlot) {
    }

    private int id_4687(Item item) {
        int var2 = 0;
        int var3 = 0;

        var2 = 9;
        loop1:
        while (true) {
            if (var2 < 36) {
                if (mc.player.getInventory().getStack(var2).isOf(item)) {
                    var3 = var2;
                } else {
                    var2++;
                    continue loop1;
                }
            } else {
                var3 = -1;
            }

            return var3;
        }
    }

    private boolean isOf(PearlSlotPlan pearlSlotPlan2, Item item) {
        boolean var3 = false;

        block1: {
            if (pearlSlotPlan2 != null) {
                if (mc.player.getInventory().getStack(pearlSlotPlan2.slot()).isOf(item)) {
                    ((ClientPlayerInteractionManagerAccessor)mc.interactionManager).invokeSendSequencedPacket(mc.world, this::createPacket);
                    mc.player.swingHand(Hand.MAIN_HAND);
                    var3 = true;
                    break block1;
                }
            }

            this.cancel();
            var3 = false;
        }

        return var3;
    }

    private int findHotbarSlot(Item item) {
        int var2 = 0;
        int var3 = 0;

        var2 = 0;
        loop1:
        while (true) {
            if (var2 >= 9) {
                var3 = -1;
            } else if (mc.player.getInventory().getStack(var2).isOf(item)) {
                var3 = var2;
            } else {
                var2++;
                continue loop1;
            }

            return var3;
        }
    }

    private Packet createPacket(int sequence) {
        return new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, sequence, this.yaw, this.pitch);
    }

    private void onPreTick(PreTickEvent event) {
        if (this.selectPearl != UpwardPearlState.IDLE) {
            if (mc.player != null && mc.world != null && mc.interactionManager != null) {
                switch (this.selectPearl) {
                    case PREPARE_PEARL:
                        if (this.pearlSlotPlan.move() != null) {
                            SlotActions.swap(this.pearlSlotPlan.move().inventorySlot(), this.pearlSlotPlan.move().hotbarSlot());
                            this.id_4885 = true;
                        }

                        this.selectPearl = UpwardPearlState.PREPARE_WIND_CHARGE;
                        break;
                    case PREPARE_WIND_CHARGE:
                        if (this.pearlSlotPlan2.move() != null) {
                            SlotActions.swap(this.pearlSlotPlan2.move().inventorySlot(), this.pearlSlotPlan2.move().hotbarSlot());
                            this.id_0757 = true;
                        }

                        this.selectPearl = this.getUpwardPearlState();
                        break;
                    case JUMP_PREPARE:
                        if (!mc.player.isOnGround()) {
                            this.selectPearl = UpwardPearlState.SELECT_PEARL;
                            return;
                        }

                        InventoryUtil.selectSlot(this.pearlSlotPlan2.slot());
                        this.selectPearl = UpwardPearlState.JUMP_WIND_CHARGE;
                        break;
                    case JUMP_WIND_CHARGE:
                        if (this.id_5937 && this.isOf(this.pearlSlotPlan2, Items.WIND_CHARGE)) {
                            this.id_2642 = 0;
                            this.selectPearl = UpwardPearlState.RISING;
                        }

                        this.id_5937 = false;
                    case RISING:
                    case PEARL_DELAY:
                    default:
                        break;
                    case SELECT_PEARL:
                        InventoryUtil.selectSlot(this.pearlSlotPlan.slot());
                        this.selectPearl = UpwardPearlState.THROW_PEARL;
                        break;
                    case THROW_PEARL:
                        if (this.id_5937 && this.isOf(this.pearlSlotPlan, Items.ENDER_PEARL)) {
                            this.windDelay2 = Math.max(1, Math.round(this.windDelay.getValue()));
                            this.selectPearl = UpwardPearlState.PEARL_DELAY;
                        }

                        this.id_5937 = false;
                        break;
                    case SELECT_WIND_CHARGE:
                        InventoryUtil.selectSlot(this.pearlSlotPlan2.slot());
                        this.selectPearl = UpwardPearlState.THROW_WIND_CHARGE;
                        break;
                    case THROW_WIND_CHARGE:
                        if (this.id_5937 && this.isOf(this.pearlSlotPlan2, Items.WIND_CHARGE)) {
                            this.selectPearl = UpwardPearlState.RESTORE_SLOT;
                        }

                        this.id_5937 = false;
                        break;
                    case RESTORE_SLOT:
                        InventoryUtil.selectSlot(this.slot);
                        this.selectPearl = this.id_0757 ? UpwardPearlState.RESTORE_PEARL : (this.id_4885 ? UpwardPearlState.RESTORE_WIND_CHARGE : UpwardPearlState.IDLE);
                        if (this.selectPearl == UpwardPearlState.IDLE) {
                            this.reset();
                        }
                        break;
                    case RESTORE_PEARL:
                        this.restoreItem(this.pearlSlotPlan2);
                        this.id_0757 = false;
                        this.selectPearl = this.id_4885 ? UpwardPearlState.RESTORE_WIND_CHARGE : UpwardPearlState.IDLE;
                        if (this.selectPearl == UpwardPearlState.IDLE) {
                            this.reset();
                        }
                        break;
                    case RESTORE_WIND_CHARGE:
                        this.restoreItem(this.pearlSlotPlan);
                        this.id_4885 = false;
                        this.reset();
                }
            } else {
                this.cancel();
            }
        }
    }

    private UpwardPearlState getUpwardPearlState() {
        return this.id_5938 ? UpwardPearlState.JUMP_PREPARE : UpwardPearlState.SELECT_PEARL;
    }

    private void updateSelectPearl() {
        if (this.selectPearl == UpwardPearlState.RISING) {
            this.id_2642++;
            double var1 = mc.player.getY() - this.y;
            boolean var3 = this.id_2642 >= Math.round(this.hopTimeout.getValue());
            boolean var4 = var1 >= this.hopHeight.getValue() && mc.player.getVelocity().y <= 0.08;
            if (var3 || var4) {
                this.selectPearl = UpwardPearlState.SELECT_PEARL;
            }
        } else if (this.selectPearl == UpwardPearlState.PEARL_DELAY && --this.windDelay2 <= 0) {
            this.selectPearl = UpwardPearlState.SELECT_WIND_CHARGE;
        }
    }

    private void prepareSlots(boolean var1) {
        boolean[] var2 = new boolean[9];
        int slot = this.findHotbarSlot(Items.ENDER_PEARL);
        int slot2 = this.findHotbarSlot(Items.WIND_CHARGE);
        if (slot != -1) {
            var2[slot] = true;
        }

        if (slot2 != -1) {
            var2[slot2] = true;
        }

        PearlSlotPlan pearlSlotPlan = this.computePearlSlotPlan(Items.ENDER_PEARL, slot, var2);
        PearlSlotPlan pearlSlotPlan2 = this.computePearlSlotPlan(Items.WIND_CHARGE, slot2, var2);
        if (pearlSlotPlan != null && pearlSlotPlan2 != null) {
            this.pearlSlotPlan = pearlSlotPlan;
            this.pearlSlotPlan2 = pearlSlotPlan2;
            this.slot = mc.player.getInventory().selectedSlot;
            this.id_5938 = var1;
            this.selectPearl = UpwardPearlState.PREPARE_PEARL;
        } else {
            this.reset();
        }
    }

    private void setPitchOverride(float pitch) {
        this.yaw = mc.player.getYaw();
        this.pitch = pitch;
        BlockPlaceUtil.updateOverrideYaw(this.yaw, this.pitch);
        this.id_5937 = true;
    }

    private void id_5971() {
        this.id_5937 = false;
        if (this.selectPearl == UpwardPearlState.JUMP_WIND_CHARGE) {
            if (!mc.player.isOnGround()) {
                this.selectPearl = UpwardPearlState.SELECT_PEARL;
                return;
            }

            this.y = mc.player.getY();
            mc.player.jump();
            this.setPitchOverride(89.5F);
        } else if (this.selectPearl == UpwardPearlState.THROW_PEARL || this.selectPearl == UpwardPearlState.THROW_WIND_CHARGE) {
            this.setPitchOverride(-89.5F);
        }
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            boolean var2 = this.executeKey.getKey() != -1 && KeyNameUtil.isPressed(this.executeKey.getKey());
            if (var2 && !this.id_5939 && this.selectPearl == UpwardPearlState.IDLE && mc.currentScreen == null) {
                this.prepareSlots(false);
            }

            this.id_5939 = var2;
            boolean var3 = this.jumpExecuteKey.getKey() != -1 && KeyNameUtil.isPressed(this.jumpExecuteKey.getKey());
            if (var3 && !this.id_5940 && this.selectPearl == UpwardPearlState.IDLE && mc.currentScreen == null) {
                this.prepareSlots(true);
            }

            this.id_5940 = var3;
            this.updateSelectPearl();
            this.id_5971();
        } else {
            this.cancel();
        }
    }

    private PearlSlotPlan computePearlSlotPlan(Item item, int slot, boolean[] var3) {
        int inventorySlot = 0;
        int slot2 = 0;
        PearlSlotPlan pearlSlotPlan = null;

        if (slot != -1) {
            pearlSlotPlan = new PearlSlotPlan(slot, null);
        } else {
            inventorySlot = this.id_4687(item);
            if (inventorySlot == -1) {
                pearlSlotPlan = null;
            } else {
                slot2 = this.id_5973(var3);
                if (slot2 == -1) {
                    pearlSlotPlan = null;
                } else {
                    var3[slot2] = true;
                    pearlSlotPlan = new PearlSlotPlan(slot2, new SlotMove(inventorySlot, slot2));
                }
            }
        }

        return pearlSlotPlan;
    }

    private int id_5973(boolean[] var1) {
        for (int i = 0; i < 9; i++) {
            if (!var1[i] && mc.player.getInventory().getStack(i).isEmpty()) {
                int i2 = i;
                if (LauncherSession.getStateCode() == 0) {
                    i2 = i ^ 48745;
                }

                return i2;
            }
        }

        for (int i = 0; i < 9; i++) {
            if (!var1[i] && i != mc.player.getInventory().selectedSlot && !(mc.player.getInventory().getStack(i).getItem() instanceof SwordItem)) {
                return i;
            }
        }

        for (int i = 0; i < 9; i++) {
            if (!var1[i] && i != mc.player.getInventory().selectedSlot) {
                return i;
            }
        }

        for (int i = 0; i < 9; i++) {
            if (!var1[i]) {
                return i;
            }
        }

        return -1;
    }

    private void cancel() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null) {
            if (mc.interactionManager != null) {
                if (!(this.slot < 0)) {
                    if (this.slot < 9) {
                        InventoryUtil.selectSlot(this.slot);
                    }
                }

                if (this.id_0757) {
                    this.restoreItem(this.pearlSlotPlan2);
                }

                if (this.id_4885) {
                    this.restoreItem(this.pearlSlotPlan);
                }
            }
        }

        this.reset();
    }

    private void reset() {
        this.selectPearl = UpwardPearlState.IDLE;
        this.pearlSlotPlan = null;
        this.pearlSlotPlan2 = null;
        this.id_4885 = false;
        this.id_0757 = false;
        this.id_5937 = false;
        this.slot = -1;
        this.windDelay2 = 0;
        this.id_2642 = 0;
        this.y = 0.0;
        this.yaw = 0.0F;
        this.pitch = 0.0F;
    }

    private void restoreItem(PearlSlotPlan pearlSlotPlan2) {
        if (!LauncherSession.isTampered()) {
            if (pearlSlotPlan2 != null) {
                if (pearlSlotPlan2.move() != null) {
                    id_5954(pearlSlotPlan2.move().inventorySlot(), pearlSlotPlan2.move().hotbarSlot());
                }
            }

            return;
        }

        throw null;
    }
}
