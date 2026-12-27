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
        id_9724(this, false);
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
            if (id_7163() == 0) {
                var10 = ~10896;
            }

            return var10;
        } else {
            if (!id_9727(mc.player, EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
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
                if (!id_9734(mc.player).getStack(var2).isOf(var1)) {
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
        if (this.id_9718 >= 0 && this.id_9718 < id_2654(9216, 24) && mc.player != null && mc.interactionManager != null) {
            int var1 = this.id_9718 < id_9735(1073741826, 2) ? 36 + this.id_9718 : this.id_9718;
            int var2 = mc.player.currentScreenHandler.syncId;
            mc.interactionManager.clickSlot(var2, var1, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(var2, 6, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(var2, var1, 0, SlotActionType.PICKUP, mc.player);
        }
    }

    private void id_9731() {
        id_9736(this);
        if (this.id_9719 != null) {
            for (KeyBinding var4 : this.id_9719) {
                Cls_546(var4, false);
            }
        }
    }

    private void id_9733() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_9726();
        if (this.id_9719 != null && id_9474(mc) != null) {
            long var1 = Cls_162(mc).getHandle();

            for (KeyBinding var6 : this.id_9719) {
                id_9737(var6, id_9738(var1, id_9739(var6.getDefaultKey())));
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

    private static ItemStack id_9727(ClientPlayerEntity var0, EquipmentSlot var1) {
        return var0.getEquippedStack(var1);
    }

    private static String id_9740(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 431507820 ^ var2 ^ var5 * -364421819 ^ id_9421, 23) ^ id_9722);
        }

        return new String(var4);
    }

    private static int id_9739(Key var0) {
        return var0.getCode();
    }

    private static void Cls_546(KeyBinding var0, boolean var1) {
        var0.setPressed((boolean)var1);
    }

    private static Window Cls_162(MinecraftClient var0) {
        return var0.getWindow();
    }

    private static int id_2654(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_7163() {
        return Cls_834.id_0661();
    }

    private static int id_9735(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void id_9736(ElytraSwapModule var0) {
        var0.id_9726();
    }

    private static boolean id_9738(long var0, int var2) {
        return InputUtil.isKeyPressed(var0, var2);
    }

    private static String[] id_7214(String var0) {
        return var0.split("\u0004\u001d", -1);
    }

    private static void id_9724(ElytraSwapModule var0, boolean var1) {
        var0.id_9725((boolean)var1);
    }

    private static Window id_9474(MinecraftClient var0) {
        return var0.getWindow();
    }

    private static PlayerInventory id_9734(ClientPlayerEntity var0) {
        return var0.getInventory();
    }

    private static void id_9737(KeyBinding var0, boolean var1) {
        var0.setPressed((boolean)var1);
    }

    private static String[] zps0orj4p3w6(String var0) {
        return var0.split("\u0007\u0011", -1);
    }
}
