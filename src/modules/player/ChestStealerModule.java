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

@ModuleInfo(name = "Chest Stealer", category = ModuleCategory.id_2774, desc = "Automatically takes selected items from containers")
public class ChestStealerModule extends ModuleBase {
    private final Cls_366 id_9147 = new Cls_366(this, "Start Delay")
        .id_0154(0.0F)
        .id_0155(1000.0F)
        .id_0156(25.0F)
        .id_0157(150.0F);
    private final Cls_366 id_2071 = new Cls_366(this, "Item Delay")
        .id_0154(0.0F)
        .id_0155(500.0F)
        .id_0156(5.0F)
        .id_0157(90.0F);
    private final Cls_366 id_5363 = new Cls_366(this, "Delay Randomness")
        .id_0154(0.0F)
        .id_0155(200.0F)
        .id_0156(5.0F)
        .id_0157(25.0F);
    private final Cls_366 TrapEscaperModule = new Cls_366(this, "Items Per Cycle").id_0154(1.0F).id_0155(9.0F).id_0156(1.0F).id_0157(1.0F);
    private final Cls_575 id_9148 = new Cls_575(this, "Order");
    private final Cls_743 id_8402 = new Cls_743(this.id_9148, "Sequential").id_1416();
    private final Cls_743 id_5067 = new Cls_743(this.id_9148, "Reverse");
    private final Cls_743 id_9149 = new Cls_743(this.id_9148, "Random");
    private final Cls_575 id_2786 = new Cls_575(this, "Filter");
    private final Cls_743 id_9150 = new Cls_743(this.id_2786, "All").id_1416();
    private final Cls_743 id_2069 = new Cls_743(this.id_2786, "Selected");
    private final Cls_019 id_3515 = new Cls_019(this, "Item Categories", this::id_8874).id_0528(true);
    private final Cls_658 id_9151 = new Cls_658(this.id_3515, "Weapons").id_0577();
    private final Cls_658 id_9152 = new Cls_658(this.id_3515, "Armor").id_0577();
    private final Cls_658 id_6640 = new Cls_658(this.id_3515, "Tools").id_0577();
    private final Cls_658 id_7297 = new Cls_658(this.id_3515, "Food").id_0577();
    private final Cls_658 Cls_081 = new Cls_658(this.id_3515, "Blocks").id_0577();
    private final Cls_658 id_9153 = new Cls_658(this.id_3515, "Potions").id_0577();
    private final Cls_658 id_7874 = new Cls_658(this.id_3515, "Utilities").id_0577();
    private final Cls_658 id_9154 = new Cls_658(this.id_3515, "Other");
    private final Cls_214 id_9155 = new Cls_214(this, "Auto Close").id_0305(true);
    private final Cls_366 id_8129 = new Cls_366(this, "Close Delay", this::id_7669)
        .id_0154(0.0F)
        .id_0155(1000.0F)
        .id_0156(25.0F)
        .id_0157(150.0F);
    private final Cls_214 id_8302 = new Cls_214(this, "Stop When Full").id_0305(true);
    private int id_9091 = -2147483648;
    private long id_0229;
    private long id_9156;
    private long id_9157;
    private final Cls_255<Cls_024> id_9158 = this::id_9159;
    private static final int id_9160 = -2071056097;
    private static final int id_6212 = 953665365;

    @Override
    public void nt() {
        this.id_9164();
    }

    @Override
    public void nc() {
        this.id_9164();
    }

    private boolean id_7669() {
        int var5 = !this.id_9155.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 39868;
        }

        return var5 != 0;
    }

    private boolean id_8874() {
        int var4 = !this.id_2786.id_1907("Selected") ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 49034;
        }

        return var4 != 0;
    }

    private boolean id_0299(GenericContainerScreenHandler var1, ItemStack var2) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        int var3 = var1.getRows() * (9);

        for (int var4 = var3; var4 < var1.slots.size(); var4++) {
            ItemStack var5 = var1.getSlot(var4).getStack();
            if (var5.isEmpty() || ItemStack.areItemsAndComponentsEqual(var5, var2) && var5.getCount() < var5.getMaxCount()) {
                return true;
            }
        }

        return false;
    }

    private void id_9166(GenericContainerScreenHandler var1, long var2) {
        if (this.id_9155.id_0179()) {
            if (this.id_9157 == 0L) {
                this.id_9157 = var2;
            }

            if (var2 - this.id_9157 >= Math.round(this.id_8129.id_1840())) {
                mc.player.closeHandledScreen();
                this.id_9164();
            }
        }
    }

    private boolean id_7568(ItemStack var1) {
        if (var1.isEmpty()) {
            return false;
        } else if (this.id_9150.id_0328()) {
            return true;
        } else {
            Item var2 = var1.getItem();
            if (var2 instanceof SwordItem) {
                return this.id_9151.id_0525();
            } else if (var2 instanceof ArmorItem) {
                return this.id_9152.id_0525();
            } else if (var2 instanceof MiningToolItem) {
                return this.id_6640.id_0525();
            } else if (var1.getComponents().contains(DataComponentTypes.FOOD)) {
                return this.id_7297.id_0525();
            } else if (var2 instanceof BlockItem) {
                return this.Cls_081.id_0525();
            } else if (var2 instanceof PotionItem) {
                return this.id_9153.id_0525();
            } else {
                return var2 != Items.ENDER_PEARL
                        && var2 != Items.TOTEM_OF_UNDYING
                        && var2 != Items.FIREWORK_ROCKET
                        && var2 != Items.GOLDEN_APPLE
                        && var2 != Items.ENCHANTED_GOLDEN_APPLE
                    ? this.id_9154.id_0525()
                    : this.id_7874.id_0525();
            }
        }
    }

    private void id_9164() {
        this.id_9091 = -2147483648;
        this.id_0229 = 0L;
        this.id_9156 = 0L;
        this.id_9157 = 0L;
    }

    private void id_9159(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null && mc.interactionManager != null && mc.currentScreen instanceof GenericContainerScreen && mc.player.currentScreenHandler instanceof GenericContainerScreenHandler var2) {
            long var14 = System.currentTimeMillis();
            if (var2.syncId != this.id_9091) {
                this.id_9091 = var2.syncId;
                this.id_0229 = var14;
                this.id_9156 = var14 + Math.round(this.id_9147.id_1840());
                this.id_9157 = 0L;
            }

            if (var14 >= this.id_0229 + Math.round(this.id_9147.id_1840()) && var14 >= this.id_9156) {
                int var5 = 0;
                int var6 = Math.round(this.TrapEscaperModule.id_1840());

                while (var5 < var6) {
                    int var7 = this.id_3663(var2);
                    if (var7 == -1) {
                        this.id_9166(var2, var14);
                        return;
                    }

                    mc.interactionManager.clickSlot(var2.syncId, var7, 0, SlotActionType.QUICK_MOVE, mc.player);
                    var5++;
                    if (this.id_2071.id_1840() > 0.0F) {
                        break;
                    }
                }

                this.id_9157 = 0L;
                long var15 = Math.round(this.id_5363.id_1840());
                long var9 = var15 == 0L ? 0L : ThreadLocalRandom.current().nextLong(-var15, var15 + 1L);
                this.id_9156 = var14 + Math.max(0L, Math.round(this.id_2071.id_1840()) + var9);
            }
        } else {
            this.id_9164();
        }
    }

    private int id_3663(GenericContainerScreenHandler var1) {
        int var2 = var1.getRows() * (9);
        if (this.id_9149.id_0328()) {
            int var8 = ThreadLocalRandom.current().nextInt(var2);

            for (int var9 = 0; var9 < var2; var9++) {
                int var5 = (var8 + var9) % var2;
                if (this.id_9177(var1, var5)) {
                    return var5;
                }
            }

            return -1;
        } else {
            for (int var3 = 0; var3 < var2; var3++) {
                int var4 = this.id_5067.id_0328() ? var2 - 1 - var3 : var3;
                if (this.id_9177(var1, var4)) {
                    return var4;
                }
            }

            return -1;
        }
    }

    private boolean id_9177(GenericContainerScreenHandler var1, int var2) {
        ItemStack var3 = var1.getSlot(var2).getStack();
        return this.id_7568(var3) && (!this.id_8302.id_0179() || this.id_0299(var1, var3));
    }
}
