package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PotionItem;
import net.minecraft.item.SwordItem;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;

@ModuleInfo(name = "Chest Stealer", category = ModuleCategory.PLAYER, desc = "Automatically takes selected items from containers")
public class ChestStealerModule extends ModuleBase {
    private final SliderSetting startDelay = new SliderSetting(this, "Start Delay")
        .min(0.0F)
        .max(1000.0F)
        .step(25.0F)
        .defaultValue(150.0F);
    private final SliderSetting itemDelay = new SliderSetting(this, "Item Delay")
        .min(0.0F)
        .max(500.0F)
        .step(5.0F)
        .defaultValue(90.0F);
    private final SliderSetting delayRandomness = new SliderSetting(this, "Delay Randomness")
        .min(0.0F)
        .max(200.0F)
        .step(5.0F)
        .defaultValue(25.0F);
    private final SliderSetting itemsPerCycle = new SliderSetting(this, "Items Per Cycle").min(1.0F).max(9.0F).step(1.0F).defaultValue(1.0F);
    private final ModeSetting order = new ModeSetting(this, "Order");
    private final ModeOption sequential = new ModeOption(this.order, "Sequential").select();
    private final ModeOption reverse = new ModeOption(this.order, "Reverse");
    private final ModeOption random = new ModeOption(this.order, "Random");
    private final ModeSetting filter = new ModeSetting(this, "Filter");
    private final ModeOption all = new ModeOption(this.filter, "All").select();
    private final ModeOption selected = new ModeOption(this.filter, "Selected");
    private final MultiSelectSetting itemCategories = new MultiSelectSetting(this, "Item Categories", this::id_8874).id_0528(true);
    private final MultiSelectOption weapons = new MultiSelectOption(this.itemCategories, "Weapons").select();
    private final MultiSelectOption armor = new MultiSelectOption(this.itemCategories, "Armor").select();
    private final MultiSelectOption tools = new MultiSelectOption(this.itemCategories, "Tools").select();
    private final MultiSelectOption food = new MultiSelectOption(this.itemCategories, "Food").select();
    private final MultiSelectOption blocks = new MultiSelectOption(this.itemCategories, "Blocks").select();
    private final MultiSelectOption potions = new MultiSelectOption(this.itemCategories, "Potions").select();
    private final MultiSelectOption utilities = new MultiSelectOption(this.itemCategories, "Utilities").select();
    private final MultiSelectOption other = new MultiSelectOption(this.itemCategories, "Other");
    private final BooleanSetting autoClose = new BooleanSetting(this, "Auto Close").defaultValue(true);
    private final SliderSetting closeDelay = new SliderSetting(this, "Close Delay", this::id_7669)
        .min(0.0F)
        .max(1000.0F)
        .step(25.0F)
        .defaultValue(150.0F);
    private final BooleanSetting stopWhenFull = new BooleanSetting(this, "Stop When Full").defaultValue(true);
    private int syncId = -2147483648;
    private long lastTime;
    private long id_9156;
    private long lastTime2;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_9160 = -2071056097;
    private static final int id_6212 = 953665365;

    @Override
    public void onEnable() {
        this.reset();
    }

    @Override
    public void onDisable() {
        this.reset();
    }

    private boolean id_7669() {
        int var5 = !this.autoClose.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 39868;
        }

        return var5 != 0;
    }

    private boolean id_8874() {
        int var4 = !this.filter.isSelected("Selected") ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 49034;
        }

        return var4 != 0;
    }

    private boolean id_0299(GenericContainerScreenHandler genericContainerScreenHandler, ItemStack otherStack) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        int index2 = genericContainerScreenHandler.getRows() * 9;

        for (int index = index2; index < genericContainerScreenHandler.slots.size(); index++) {
            ItemStack stack = genericContainerScreenHandler.getSlot(index).getStack();
            if (stack.isEmpty() || ItemStack.areItemsAndComponentsEqual(stack, otherStack) && stack.getCount() < stack.getMaxCount()) {
                return true;
            }
        }

        return false;
    }

    private void id_9166(GenericContainerScreenHandler genericContainerScreenHandler, long now) {
        if (this.autoClose.isEnabled()) {
            if (this.lastTime2 == 0L) {
                this.lastTime2 = now;
            }

            if (now - this.lastTime2 >= Math.round(this.closeDelay.getCurrentValue())) {
                mc.player.closeHandledScreen();
                this.reset();
            }
        }
    }

    private boolean id_7568(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        } else if (this.all.isSelected()) {
            return true;
        } else {
            Item item = stack.getItem();
            if (item instanceof SwordItem) {
                return this.weapons.isSelected();
            } else if (item instanceof ArmorItem) {
                return this.armor.isSelected();
            } else if (item instanceof MiningToolItem) {
                return this.tools.isSelected();
            } else if (stack.getComponents().contains(DataComponentTypes.FOOD)) {
                return this.food.isSelected();
            } else if (item instanceof BlockItem) {
                return this.blocks.isSelected();
            } else if (item instanceof PotionItem) {
                return this.potions.isSelected();
            } else {
                return item != Items.ENDER_PEARL
                        && item != Items.TOTEM_OF_UNDYING
                        && item != Items.FIREWORK_ROCKET
                        && item != Items.GOLDEN_APPLE
                        && item != Items.ENCHANTED_GOLDEN_APPLE
                    ? this.other.isSelected()
                    : this.utilities.isSelected();
            }
        }
    }

    private void reset() {
        this.syncId = -2147483648;
        this.lastTime = 0L;
        this.id_9156 = 0L;
        this.lastTime2 = 0L;
    }

    private void onTick(TickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.interactionManager != null && mc.currentScreen instanceof GenericContainerScreen && mc.player.currentScreenHandler instanceof GenericContainerScreenHandler genericContainerScreenHandler) {
            long now = System.currentTimeMillis();
            if (genericContainerScreenHandler.syncId != this.syncId) {
                this.syncId = genericContainerScreenHandler.syncId;
                this.lastTime = now;
                this.id_9156 = now + Math.round(this.startDelay.getCurrentValue());
                this.lastTime2 = 0L;
            }

            if (now >= this.lastTime + Math.round(this.startDelay.getCurrentValue()) && now >= this.id_9156) {
                int var5 = 0;
                int itemsPerCycle = Math.round(this.itemsPerCycle.getCurrentValue());

                while (var5 < itemsPerCycle) {
                    int slotId = this.computeIndex(genericContainerScreenHandler);
                    if (slotId == -1) {
                        this.id_9166(genericContainerScreenHandler, now);
                        return;
                    }

                    mc.interactionManager.clickSlot(genericContainerScreenHandler.syncId, slotId, 0, SlotActionType.QUICK_MOVE, mc.player);
                    var5++;
                    if (this.itemDelay.getCurrentValue() > 0.0F) {
                        break;
                    }
                }

                this.lastTime2 = 0L;
                long delayRandomness = Math.round(this.delayRandomness.getCurrentValue());
                long var9 = delayRandomness == 0L ? 0L : ThreadLocalRandom.current().nextLong(-delayRandomness, delayRandomness + 1L);
                this.id_9156 = now + Math.max(0L, Math.round(this.itemDelay.getCurrentValue()) + var9);
            }
        } else {
            this.reset();
        }
    }

    private int computeIndex(GenericContainerScreenHandler genericContainerScreenHandler) {
        int var2 = genericContainerScreenHandler.getRows() * 9;
        if (this.random.isSelected()) {
            int var8 = ThreadLocalRandom.current().nextInt(var2);

            for (int i = 0; i < var2; i++) {
                int index = (var8 + i) % var2;
                if (this.shouldTake(genericContainerScreenHandler, index)) {
                    return index;
                }
            }

            return -1;
        } else {
            for (int i = 0; i < var2; i++) {
                int index = this.reverse.isSelected() ? var2 - 1 - i : i;
                if (this.shouldTake(genericContainerScreenHandler, index)) {
                    return index;
                }
            }

            return -1;
        }
    }

    private boolean shouldTake(GenericContainerScreenHandler genericContainerScreenHandler, int index) {
        ItemStack stack = genericContainerScreenHandler.getSlot(index).getStack();
        return this.id_7568(stack) && (!this.stopWhenFull.isEnabled() || this.id_0299(genericContainerScreenHandler, stack));
    }
}
