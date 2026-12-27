package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;

@ModuleInfo(name = "ElytraMotion", category = ModuleCategory.COMBAT, desc = "Freezes player when flying on elytra and close to Aura target")
public class ElytraMotionModule extends ModuleBase {
    private final SliderSetting distance = new SliderSetting(this, "Distance")
        .min(0.1F)
        .max(6.0F)
        .step(0.1F)
        .defaultValue(3.0F);
    private final BooleanSetting swapChestplate = new BooleanSetting(this, "Swap Chestplate").defaultValue(true);
    private final BooleanSetting useFirework = new BooleanSetting(this, "Use Firework", this::id_8436).defaultValue(true);
    private final BooleanSetting legit = new BooleanSetting(this, "Legit", this::Cls_827).defaultValue(false);
    private boolean id_6793 = false;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_8437 = 735873918;
    private static final int id_8438 = -1210306737;

    @Override
    public void onEnable() {
        this.id_6793 = false;
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.id_6793) {
            this.equipElytra();
            this.id_6793 = false;
        }
    }

    private boolean id_8436() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.swapChestplate.isEnabled();
        }
    }

    private void equipChestplate() {
        int slotId = 0;

        if (mc.player == null) {
            return;
        }

        if (mc.interactionManager != null) {
            Item[] items = new Item[6];
            items[0] = Items.NETHERITE_CHESTPLATE;
            items[1] = Items.DIAMOND_CHESTPLATE;
            items[2] = Items.IRON_CHESTPLATE;
            items[3] = Items.GOLDEN_CHESTPLATE;
            items[4] = Items.CHAINMAIL_CHESTPLATE;
            items[5] = Items.LEATHER_CHESTPLATE;
            slotId = this.computeIndex(items);
            if (slotId != -1) {
                mc.interactionManager
                    .clickSlot(
                        mc.player.currentScreenHandler.syncId, slotId, 6, SlotActionType.SWAP, mc.player
                    );
            }

            return;
        }
    }

    private void equipElytra() {
        int slotId = 0;

        if (mc.player != null) {
            if (mc.interactionManager != null) {
                slotId = this.computeIndex(Items.ELYTRA);
                if (slotId != -1) {
                    mc.interactionManager
                        .clickSlot(mc.player.currentScreenHandler.syncId, slotId, 6, SlotActionType.SWAP, mc.player);
                    if (!mc.player.isGliding()) {
                        mc.player.startGliding();
                        mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_FALL_FLYING));
                        if (this.useFirework.isEnabled()) {
                            this.useFireworkRocket();
                        }
                    }
                }

                return;
            }
        }
    }

    private boolean Cls_827() {
        return !this.swapChestplate.isEnabled() || !this.useFirework.isEnabled();
    }

    private void useFireworkRocket() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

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

    private int computeIndex(Item... items) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player == null) {
            return -1;
        }

        for (Item item : items) {
            for (int index = 0; index < mc.player.currentScreenHandler.slots.size(); index++) {
                ItemStack stack = mc.player.currentScreenHandler.getSlot(index).getStack();
                if (!stack.isEmpty() && stack.getItem() == item) {
                    return index;
                }
            }
        }

        return -1;
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            LivingEntity target = AuraModule.getInstance().getTarget();
            if (target == null) {
                if (this.id_6793) {
                    this.equipElytra();
                    this.id_6793 = false;
                }
            } else {
                Vec3d pos = target.getPos();
                float var4 = (float)pos.distanceTo(mc.player.getEyePos());
                boolean var5 = mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
                if (var4 < this.distance.getValue() && (this.id_6793 || mc.player.isGliding())) {
                    if (var5 && this.swapChestplate.isEnabled()) {
                        this.equipChestplate();
                        this.id_6793 = true;
                    }

                    mc.player.setVelocity(Vec3d.ZERO);
                } else if (this.id_6793) {
                    this.equipElytra();
                    this.id_6793 = false;
                }
            }
        }
    }
}
