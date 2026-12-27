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

@ModuleInfo(name = "Elytra Swap", category = ModuleCategory.id_2773, desc = "Safely swaps an elytra and chestplate")
public class ElytraSwapModule extends ModuleBase {
    private static Item[] id_1284 = new Item[0];
    private final Cls_095 id_9716 = new Cls_095(this, "Swap Key");
    private Cls_221 id_8047 = Cls_221.id_4533;
    private boolean id_9717;
    private int id_9718 = -1;
    private KeyBinding[] id_9719;
    private final Cls_255<Cls_024> id_9720 = this::id_9721;
    private static final int id_9421 = 49124344;
    private static final int id_9722 = -509968119;

    @Override
    public void nt() {
        this.id_9717 = false;
        this.id_9725((boolean)false);
    }

    @Override
    public void nc() {
        this.id_9725(true);
        this.id_9717 = false;
    }

    private void id_9726() {
        if (this.id_9719 == null && mc.options != null) {
            KeyBinding[] var10001 = new KeyBinding[6];
            var10001[0] = mc.options.forwardKey;
            var10001[1] = mc.options.backKey;
            var10001[2] = mc.options.leftKey;
            var10001[3] = mc.options.rightKey;
            var10001[4] = mc.options.jumpKey;
            var10001[5] = mc.options.sprintKey;
            this.id_9719 = var10001;
        }
    }

    private int id_9414() {
        if (mc.player == null) {
            int var10 = -1;
            if (Cls_834.id_0661() == 0) {
                var10 = ~10896;
            }

            return var10;
        } else {
            if (!mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
                return this.id_9728(Items.ELYTRA);
            }

            for (Item var4 : id_1284) {
                int var5 = this.id_9728(var4);
                if (var5 != -1) {
                    return var5;
                }
            }

            return -1;
        }
    }

    private void id_9730() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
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
                    this.id_8047 = Cls_221.id_4534;
                    return;
                }
            }
        }
    }

    public void id_1819() {
        if (this.id_8047 == Cls_221.id_4533) {
            this.id_9730();
        }
    }

    private void id_9721(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            if (this.id_8047 == Cls_221.id_4534) {
                this.id_7226();
                this.id_9733();
                this.id_8047 = Cls_221.id_4533;
                this.id_9718 = -1;
            }

            boolean var2 = this.id_9716.id_1934() != -1 && Cls_119.id_0080(this.id_9716.id_1934());
            if (var2 && !this.id_9717 && this.id_8047 == Cls_221.id_4533 && mc.currentScreen == null) {
                this.id_9730();
            }

            this.id_9717 = var2;
        } else {
            this.id_9725(false);
        }
    }

    private int id_9728(Item var1) {
        int var2 = 0;
        int var3 = 0;

        var2 = 0;
        loop1:
        while (true) {
            if (var2 < (36)) {
                if (!mc.player.getInventory().getStack(var2).isOf(var1)) {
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

    private void id_7226() {
        if (this.id_9718 >= 0 && this.id_9718 < Integer.rotateLeft(9216, 24) && mc.player != null && mc.interactionManager != null) {
            int var1 = this.id_9718 < Integer.rotateLeft(1073741826, 2) ? 36 + this.id_9718 : this.id_9718;
            int var2 = mc.player.currentScreenHandler.syncId;
            mc.interactionManager.clickSlot(var2, var1, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(var2, 6, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(var2, var1, 0, SlotActionType.PICKUP, mc.player);
        }
    }

    private void id_9731() {
        this.id_9726();
        if (this.id_9719 != null) {
            for (KeyBinding var4 : this.id_9719) {
                var4.setPressed((boolean)false);
            }
        }
    }

    private void id_9733() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_9726();
        if (this.id_9719 != null && mc.getWindow() != null) {
            long var1 = mc.getWindow().getHandle();

            for (KeyBinding var6 : this.id_9719) {
                var6.setPressed((boolean)InputUtil.isKeyPressed(var1, var6.getDefaultKey().getCode()));
            }
        }
    }

    private void id_9725(boolean var1) {
        this.id_8047 = Cls_221.id_4533;
        this.id_9718 = -1;
        if (var1) {
            if (mc.player != null) {
                this.id_9733();
            }
        }
    }
}
