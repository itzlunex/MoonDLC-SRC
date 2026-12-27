package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.Window;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil.Key;

@ModuleInfo(name = "Elytra Swap", category = ModuleCategory.MOVEMENT, desc = "Safely swaps an elytra and chestplate")
public class ElytraSwapModule extends ModuleBase {
    private static Item[] items = new Item[0];
    private final KeyBindSetting swapKey = new KeyBindSetting(this, "Swap Key");
    private ElytraSwapState idle = ElytraSwapState.IDLE;
    private boolean id_9717;
    private int id_9718 = -1;
    private KeyBinding[] keyBindings;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_9421 = 49124344;
    private static final int id_9722 = -509968119;

    @Override
    public void onEnable() {
        this.id_9717 = false;
        this.updateIdle(false);
    }

    @Override
    public void onDisable() {
        this.updateIdle(true);
        this.id_9717 = false;
    }

    private void updateKeyBindings() {
        if (this.keyBindings == null && mc.options != null) {
            KeyBinding[] keyBindings = new KeyBinding[6];
            keyBindings[0] = mc.options.forwardKey;
            keyBindings[1] = mc.options.backKey;
            keyBindings[2] = mc.options.leftKey;
            keyBindings[3] = mc.options.rightKey;
            keyBindings[4] = mc.options.jumpKey;
            keyBindings[5] = mc.options.sprintKey;
            this.keyBindings = keyBindings;
        }
    }

    private int id_9414() {
        if (mc.player == null) {
            int var10 = -1;
            if (LauncherSession.getStateCode() == 0) {
                var10 = ~10896;
            }

            return var10;
        } else {
            if (!mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
                return this.findItemSlot(Items.ELYTRA);
            }

            for (Item item : items) {
                int itemSlot = this.findItemSlot(item);
                if (itemSlot != -1) {
                    return itemSlot;
                }
            }

            return -1;
        }
    }

    private void updateIdle() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null) {
            if (mc.interactionManager != null) {
                if (mc.getNetworkHandler() != null) {
                    this.id_9718 = this.id_9414();
                    if (this.id_9718 == -1) {
                        return;
                    }

                    mc.player.setSprinting(false);
                    this.id_9731();
                    this.idle = ElytraSwapState.SWAPPING;
                    return;
                }
            }
        }
    }

    public void id_1819() {
        if (this.idle == ElytraSwapState.IDLE) {
            this.updateIdle();
        }
    }

    private void onTick(TickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            if (this.idle == ElytraSwapState.SWAPPING) {
                this.clickSlot();
                this.restoreMovementKeys();
                this.idle = ElytraSwapState.IDLE;
                this.id_9718 = -1;
            }

            boolean var2 = this.swapKey.getKey() != -1 && KeyNameUtil.isPressed(this.swapKey.getKey());
            if (var2 && !this.id_9717 && this.idle == ElytraSwapState.IDLE && mc.currentScreen == null) {
                this.updateIdle();
            }

            this.id_9717 = var2;
        } else {
            this.updateIdle(false);
        }
    }

    private int findItemSlot(Item item) {
        int var2 = 0;
        int var3 = 0;

        var2 = 0;
        loop1:
        while (true) {
            if (var2 < 36) {
                if (!mc.player.getInventory().getStack(var2).isOf(item)) {
                    var2++;
                    continue loop1;
                }

                var3 = var2;
            } else {
                var3 = -1;
            }

            return var3;
        }
    }

    private void clickSlot() {
        if (this.id_9718 >= 0 && this.id_9718 < 36 && mc.player != null && mc.interactionManager != null) {
            int slotId = this.id_9718 < 9 ? 36 + this.id_9718 : this.id_9718;
            int syncId = mc.player.currentScreenHandler.syncId;
            mc.interactionManager.clickSlot(syncId, slotId, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(syncId, 6, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(syncId, slotId, 0, SlotActionType.PICKUP, mc.player);
        }
    }

    private void id_9731() {
        this.updateKeyBindings();
        if (this.keyBindings != null) {
            for (KeyBinding keyBinding : this.keyBindings) {
                keyBinding.setPressed(false);
            }
        }
    }

    private void restoreMovementKeys() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.updateKeyBindings();
        if (this.keyBindings != null && mc.getWindow() != null) {
            long handle = mc.getWindow().getHandle();

            for (KeyBinding keyBinding : this.keyBindings) {
                keyBinding.setPressed(InputUtil.isKeyPressed(handle, keyBinding.getDefaultKey().getCode()));
            }
        }
    }

    private void updateIdle(boolean var1) {
        this.idle = ElytraSwapState.IDLE;
        this.id_9718 = -1;
        if (var1) {
            if (mc.player != null) {
                this.restoreMovementKeys();
            }
        }
    }
}
