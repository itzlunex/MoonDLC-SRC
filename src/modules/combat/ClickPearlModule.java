package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "Click Pearl", category = ModuleCategory.COMBAT, desc = "Throws an ender pearl instantly from a bind")
public class ClickPearlModule extends ModuleBase {
    private final KeyBindSetting throwKey = new KeyBindSetting(this, "Throw Key");
    private final BooleanSetting legit = new BooleanSetting(this, "Legit").defaultValue(false);
    private ClickPearlState idle = ClickPearlState.IDLE;
    private boolean Cls_406;
    private boolean id_6121;
    private int selectedSlot = -1;
    private int slot = -1;
    private int slot2 = -1;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<PreTickEvent> preTickListener = this::onPreTick;
    private static final int id_4360 = -1395775532;
    private static final int id_9935 = 1777760156;

    @Override
    public void onEnable() {
        this.Cls_406 = false;
        this.reset();
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.cancel();
        this.Cls_406 = false;
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            boolean var2 = this.throwKey.getKey() != -1 && KeyNameUtil.isPressed(this.throwKey.getKey());
            if (var2 && !this.Cls_406 && this.idle == ClickPearlState.IDLE && mc.currentScreen == null) {
                this.id_10230();
            }

            this.Cls_406 = var2;
        } else {
            this.cancel();
        }
    }

    private void onPreTick(PreTickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.idle != ClickPearlState.IDLE) {
            if (mc.player != null && mc.world != null && mc.interactionManager != null) {
                switch (this.idle) {
                    case SWAP_ITEM:
                        SlotActions.swap(this.slot2, this.slot);
                        this.id_6121 = true;
                        this.idle = ClickPearlState.SELECT_SLOT;
                        break;
                    case SELECT_SLOT:
                        this.id_9147();
                        if (this.legit.isEnabled()) {
                            this.idle = ClickPearlState.THROW;
                        } else {
                            this.updateIdle();
                        }
                        break;
                    case THROW:
                        this.updateIdle();
                        break;
                    case RESTORE_SLOT:
                        this.restoreSlot();
                        this.idle = this.id_6121 ? ClickPearlState.RESTORE_ITEM : ClickPearlState.IDLE;
                        if (this.idle == ClickPearlState.IDLE) {
                            this.reset();
                        }
                        break;
                    case RESTORE_ITEM:
                        SlotActions.swap(this.slot2, this.slot);
                        this.reset();
                        break;
                    default:
                        this.reset();
                }
            } else {
                this.cancel();
            }
        }
    }

    private void id_10230() {
        int slot = this.id_0380();
        if (slot != -1) {
            this.selectedSlot = mc.player.getInventory().selectedSlot;
            if (slot == 45) {
                this.slot = 45;
                this.idle = ClickPearlState.THROW;
            } else if (slot < 9) {
                this.slot = slot;
                this.idle = slot == this.selectedSlot ? ClickPearlState.THROW : ClickPearlState.SELECT_SLOT;
            } else {
                int slot2 = this.id_11209();
                if (slot2 == -1) {
                    this.reset();
                } else {
                    this.slot2 = slot;
                    this.slot = slot2;
                    this.idle = ClickPearlState.SWAP_ITEM;
                }
            }
        }
    }

    private void id_9147() {
        if (this.slot >= 0) {
            if (this.slot <= 8) {
                if (this.slot != this.selectedSlot) {
                    if (this.legit.isEnabled()) {
                        InventoryUtil.selectSlot(this.slot);
                    } else {
                        id_11204(this.slot);
                    }

                    return;
                }
            }
        }
    }

    private void updateIdle() {
        Hand hand = this.slot == 45 ? Hand.OFF_HAND : Hand.MAIN_HAND;
        if (!this.isOf(hand)) {
            this.cancel();
        } else {
            RotationAngles zero = Moondlc.getInstance().getRotationHandler().getZero();
            float yaw = zero.getYaw();
            float pitch = zero.getPitch();
            boolean var5 = ModuleFlags.id_4385;
            ModuleFlags.id_4385 = true;

            try {
                ((ClientPlayerInteractionManagerAccessor)mc.interactionManager).invokeSendSequencedPacket(mc.world, varSeq -> ClickPearlModule.createPacket(hand, yaw, pitch, varSeq));
                mc.player.swingHand(hand);
            } finally {
                ModuleFlags.id_4385 = var5;
            }

            if (this.slot != 45 && this.slot != this.selectedSlot) {
                this.idle = ClickPearlState.RESTORE_SLOT;
            } else if (this.id_6121) {
                this.idle = ClickPearlState.RESTORE_ITEM;
            } else {
                this.reset();
            }
        }
    }

    private boolean isOf(Hand hand) {
        if (hand == Hand.OFF_HAND) {
            int var6 = mc.player.getOffHandStack().isOf(Items.ENDER_PEARL) ? 1 : 0;
            if (LauncherSession.getStateCode() == 0) {
                var6 ^= 3492;
            }

            return var6 != 0;
        } else {
            return this.slot >= 0
                && this.slot < 9
                && mc.player.getInventory().getStack(this.slot).isOf(Items.ENDER_PEARL);
        }
    }

    private static Packet createPacket(Hand hand, float yaw, float pitch, int sequence) {
        return new PlayerInteractItemC2SPacket(hand, sequence, yaw, pitch);
    }

    private int id_0380() {
        int var1 = 0;
        int var2 = 0;

        block1: {
            if (mc.player.getOffHandStack().isOf(Items.ENDER_PEARL)) {
                var2 = 45;
            } else {
                var1 = 0;
                while (var1 < 36) {
                    if (!mc.player.getInventory().getStack(var1).isOf(Items.ENDER_PEARL)) {
                        var1++;
                    } else {
                        var2 = var1;
                        break block1;
                    }
                }
                var2 = -1;
            }
        }

        return var2;
    }

    private int id_11209() {
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isEmpty()) {
                return i;
            }
        }

        for (int i = 0; i < 9; i++) {
            if (i != this.selectedSlot) {
                return i;
            }
        }

        return this.selectedSlot;
    }

    private void restoreSlot() {
        if (this.selectedSlot >= 0 && this.selectedSlot <= 8 && mc.player != null) {
            if (this.legit.isEnabled()) {
                id_7496(this.selectedSlot);
            } else {
                id_7766(this.selectedSlot);
            }
        }
    }

    private void cancel() {
        if (this.idle == ClickPearlState.IDLE) {
            this.reset();
            return;
        }

        if (mc.player != null) {
            if (mc.interactionManager != null) {
                this.restoreSlot();
                if (this.id_6121) {
                    if (this.slot2 >= 9) {
                        if (this.slot2 < 36) {
                            if (this.slot >= 0) {
                                if (!(this.slot >= 9)) {
                                    SlotActions.swap(this.slot2, this.slot);
                                }
                            }
                        }
                    }
                }
            }
        }

        this.reset();
    }

    private static void id_7496(int selectedSlot) {
    }

    private static void id_7766(int selectedSlot) {
    }

    private void reset() {
        this.idle = ClickPearlState.IDLE;
        this.id_6121 = false;
        this.selectedSlot = -1;
        this.slot = -1;
        this.slot2 = -1;
    }

    private static void id_11204(int slot) {
    }
}
