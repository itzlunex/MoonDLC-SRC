package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.text.MutableText;
import net.minecraft.client.network.ClientPlayerInteractionManager;

@ModuleInfo(name = "Inventory Sorter", category = ModuleCategory.PLAYER, desc = "Restores your inventory layout from a saved layout")
public class InventorySorterModule extends ModuleBase {
    private static Gson gson = new com.google.gson.GsonBuilder().setPrettyPrinting().create();
    private final Path path = Path.of(ClientPaths.FRIENDS_PATH, "inventory_sorter_layout.json");
    private final KeyBindSetting saveLayoutKey = new KeyBindSetting(this, "Save Layout Key");
    private final KeyBindSetting loadLayoutKey = new KeyBindSetting(this, "Load Layout Key");
    private final ButtonSetting saveLayout = new ButtonSetting(this, "Save Layout").withAction(this::loadLayout);
    private final ButtonSetting loadLayout = new ButtonSetting(this, "Load Layout").withAction(this::startRestore);
    private final ModeSetting speedMode = new ModeSetting(this, "Speed Mode");
    private final ModeOption instant = new ModeOption(this.speedMode, "Instant").select();
    private final ModeOption delayed = new ModeOption(this.speedMode, "Delayed");
    private final SliderSetting instantActions = new SliderSetting(this, "Instant Actions", this::id_9623)
        .min(1.0F)
        .max(120.0F)
        .step(1.0F)
        .defaultValue(60.0F);
    private final SliderSetting actionsPerTick = new SliderSetting(this, "Actions Per Tick", this::id_10191)
        .min(1.0F)
        .max(10.0F)
        .step(1.0F)
        .defaultValue(1.0F);
    private final SliderSetting delayTicks = new SliderSetting(this, "Delay Ticks", this::id_10192).min(0.0F).max(20.0F).step(1.0F).defaultValue(2.0F);
    private final ModeSetting extraItems = new ModeSetting(this, "Extra Items");
    private final ModeOption keep = new ModeOption(this.extraItems, "Keep").select();
    private final ModeOption moveToEmpty = new ModeOption(this.extraItems, "Move To Empty");
    private final ModeOption drop = new ModeOption(this.extraItems, "Drop");
    private final BooleanSetting restoreEmptySlots = new BooleanSetting(this, "Restore Empty Slots").defaultValue(true);
    private final BooleanSetting includeArmor = new BooleanSetting(this, "Include Armor").defaultValue(true);
    private final BooleanSetting includeOffhand = new BooleanSetting(this, "Include Offhand").defaultValue(true);
    private final BooleanSetting exactItemData = new BooleanSetting(this, "Exact Item Data").defaultValue(false);
    private final BooleanSetting allowInventoryScreen = new BooleanSetting(this, "Allow Inventory Screen").defaultValue(true);
    private final BooleanSetting stopOnContainer = new BooleanSetting(this, "Stop On Container").defaultValue(true);
    private final Map<Object, SavedSlot> savedSlotMap = new LinkedHashMap<>();
    private boolean id_6721;
    private boolean id_9699;
    private boolean restoring;
    private int delayTicks2;
    private int operations;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_6939 = -1475863182;
    private static final int id_10199 = -1262665887;

    public InventorySorterModule() {
        this.loadLayout(false);
    }

    @Override
    public void onDisable() {
        this.restoring = false;
        this.delayTicks2 = 0;
        this.operations = 0;
    }

    private ItemStack computeStack(int index) {
        ItemStack empty = null;

        if (LauncherSession.isVerified()) {
            block1: {
                if (mc.player != null) {
                    if (mc.player.playerScreenHandler != null) {
                        if (index >= 0) {
                            if (!(index >= mc.player.playerScreenHandler.slots.size())) {
                                empty = mc.player.playerScreenHandler.getSlot(index).getStack();
                                break block1;
                            }
                        }

                        empty = ItemStack.EMPTY;
                        break block1;
                    }
                }

                empty = ItemStack.EMPTY;
            }

            return empty;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private boolean id_10202(boolean var1) {
        boolean var2 = false;

        block1: {
            if (mc.player != null) {
                if (mc.world != null) {
                    if (mc.interactionManager != null) {
                        if (mc.currentScreen instanceof CreativeInventoryScreen) {
                            if (var1) {
                                ChatUtil.sendWarning(Text.literal("Inventory Sorter does not support creative inventory."));
                            }

                            var2 = false;
                            break block1;
                        }

                        block3: {
                            block2: {
                                if (mc.currentScreen != null) {
                                    if (this.allowInventoryScreen.isEnabled()) {
                                        if (mc.currentScreen instanceof InventoryScreen) {
                                            if (mc.player.currentScreenHandler == mc.player.playerScreenHandler) {
                                                break block2;
                                            }

                                            break block3;
                                        }
                                    }

                                    if (var1) {
                                        ChatUtil.sendWarning(
                                            Text.literal("Open only normal inventory or close the screen.")
                                        );
                                    }

                                    var2 = false;
                                    break block1;
                                }

                                if (mc.player.currentScreenHandler != mc.player.playerScreenHandler) {
                                    break block3;
                                }
                            }

                            var2 = true;
                            break block1;
                        }

                        if (var1) {
                            ChatUtil.sendWarning(
                                Text.literal(
                                    "Close chests and containers before sorting."
                                )
                            );
                        }

                        var2 = false;
                        break block1;
                    }
                }
            }

            if (var1) {
                ChatUtil.sendWarning(Text.literal("Player/world is not ready."));
            }

            var2 = false;
        }

        return var2;
    }

    private List<Integer> getSlotIds() {
        ArrayList list = new ArrayList();
        if (this.includeArmor.isEnabled()) {
            list.add(5);
            list.add(6);
            list.add((Integer)7);
            list.add(8);
        }

        for (int i = 9; i <= 35; i++) {
            list.add(i);
        }

        for (int i = 36; i <= 44; i++) {
            list.add(i);
        }

        if (this.includeOffhand.isEnabled()) {
            list.add(45);
        }

        return list;
    }

    private void loadLayout(boolean var1) {
        if (Files.exists(this.path)) {
            try {
                JsonObject json = (JsonObject)gson.fromJson(Files.readString(this.path), JsonObject.class);
                if (json == null || !json.has("slots")) {
                    return;
                }

                this.savedSlotMap.clear();
                JsonArray slots = json.getAsJsonArray("slots");

                for (int i = 0; i < slots.size(); i++) {
                    SavedSlot savedSlot = SavedSlot.create(slots.get(i).getAsJsonObject());
                    if (savedSlot != null) {
                        this.savedSlotMap.put(savedSlot.index, savedSlot);
                    }
                }

                if (var1) {
                    ChatUtil.sendMessage(Text.literal("Inventory layout loaded from file."));
                }
            } catch (Exception exception) {
                if (var1) {
                    ChatUtil.addMessage(Text.literal("Failed to load inventory layout file."));
                }

                exception.printStackTrace();
            }
        }
    }

    private void save() {
        JsonObject json = new JsonObject();
        json.addProperty("version", (Number)1);
        json.addProperty("savedAt", System.currentTimeMillis());
        JsonArray jsonArray = new JsonArray();

        for (SavedSlot savedSlot : this.savedSlotMap.values()) {
            jsonArray.add(savedSlot.getJson());
        }

        json.add("slots", jsonArray);

        try {
            Files.createDirectories(this.path.getParent());
            Files.writeString(this.path, gson.toJson(json));
        } catch (IOException exception) {
            ChatUtil.addMessage(Text.literal("Failed to save inventory layout file."));
            exception.printStackTrace();
        }
    }

    private static List<Integer> getSlotIds(InventorySorterModule inventorySorterModule) {
        return inventorySorterModule.getSlotIds();
    }

    private void loadLayout() {
        if (this.id_10202(true)) {
            this.savedSlotMap.clear();
            Iterator iterator = this.getSlotIds().iterator();

            while (iterator.hasNext()) {
                int index = (int)((Integer)iterator.next());
                ItemStack stack = this.computeStack(index);
                SavedSlot savedSlot = SavedSlot.create(index, stack);
                this.savedSlotMap.put(index, savedSlot);
            }

            this.save();
            ChatUtil.sendMessage(Text.literal("Inventory layout saved: " + this.savedSlotMap.size() + " slots."));
        }
    }

    private boolean id_10191() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.delayed.isSelected();
        }
    }

    private void startRestore() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.savedSlotMap.isEmpty()) {
            this.loadLayout(true);
        }

        if (this.savedSlotMap.isEmpty()) {
            ChatUtil.sendWarning(Text.literal("No saved inventory layout."));
        } else if (this.id_10202(true)) {
            this.restoring = true;
            this.delayTicks2 = 0;
            this.operations = 0;
            ChatUtil.sendMessage(
                Text.literal(
                    "Inventory restore started."
                )
            );
        }
    }

    private boolean id_9623() {
        return !this.instant.isSelected();
    }

    private void onTick(TickEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null) {
            boolean var2 = this.saveLayoutKey.getKey() != -1 && KeyNameUtil.isPressed(this.saveLayoutKey.getKey());
            if (var2 && !this.id_6721) {
                this.loadLayout();
            }

            this.id_6721 = var2;
            boolean var3 = this.loadLayoutKey.getKey() != -1 && KeyNameUtil.isPressed(this.loadLayoutKey.getKey());
            if (var3 && !this.id_9699) {
                this.startRestore();
            }

            this.id_9699 = var3;
            if (this.restoring) {
                this.id_2922();
            }
        }
    }

    private void id_2922() {
        if (!this.id_10202(false)) {
            if (this.stopOnContainer.isEnabled()) {
                this.restoring = false;
                ChatUtil.sendWarning(Text.literal("Inventory restore stopped: wrong screen/container."));
            }
        } else if (this.instant.isSelected()) {
            int instantActions = (int)this.instantActions.getCurrentValue();

            for (int i = 0; i < instantActions; i++) {
                if (!this.exceededSafetyLimit()) {
                    this.finishRestore();
                    return;
                }
            }
        } else if (this.delayTicks2 > 0) {
            this.delayTicks2--;
        } else {
            int actionsPerTick = (int)this.actionsPerTick.getCurrentValue();

            for (int i = 0; i < actionsPerTick; i++) {
                if (!this.exceededSafetyLimit()) {
                    this.finishRestore();
                    return;
                }
            }

            this.delayTicks2 = (int)this.delayTicks.getCurrentValue();
        }
    }

    private boolean belongsToLayout(ItemStack otherStack) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        for (SavedSlot savedSlot : this.savedSlotMap.values()) {
            if (!savedSlot.isEmptySlot() && savedSlot.matches(otherStack, this.exactItemData.isEnabled())) {
                return true;
            }
        }

        return false;
    }

    private boolean isEmptySlot(int index) {
        SavedSlot savedSlotMap = (SavedSlot)this.savedSlotMap.get(index);
        if (savedSlotMap == null) {
            return false;
        }

        ItemStack otherStack = this.computeStack(index);
        return savedSlotMap.isEmptySlot() ? otherStack.isEmpty() : savedSlotMap.matches(otherStack, this.exactItemData.isEnabled());
    }

    private int computeIndex(SavedSlot savedSlotMap, int index2) {
        for (int index : this.getSlotIds()) {
            if (index != index2) {
                ItemStack otherStack = this.computeStack(index);
                if (!otherStack.isEmpty() && !this.isEmptySlot(index) && savedSlotMap.matches(otherStack, this.exactItemData.isEnabled())) {
                    return index;
                }
            }
        }

        return -1;
    }

    private boolean exceededSafetyLimit() {
        if (this.operations++ > 400) {
            this.restoring = false;
            ChatUtil.sendWarning(Text.literal("Inventory restore stopped: safety limit."));
            int var13 = 0;
            if (LauncherSession.getStateCode() == 0) {
                var13 = 0 ^ 32722;
            }

            return var13 != 0;
        } else {
            for (int index : getSlotIds(this)) {
                SavedSlot savedSlotMap = (SavedSlot)this.savedSlotMap.get(index);
                if (savedSlotMap != null) {
                    ItemStack otherStack = this.computeStack(index);
                    if (savedSlotMap.isEmptySlot()) {
                        if (this.restoreEmptySlots.isEnabled() && !otherStack.isEmpty() && !this.belongsToLayout(otherStack) && this.clearSlot(index)) {
                            return true;
                        }
                    } else if (!savedSlotMap.matches(otherStack, this.exactItemData.isEnabled())) {
                        int slotId = this.computeIndex(savedSlotMap, index);
                        if (slotId != -1) {
                            this.swapSlots(slotId, index);
                            return true;
                        }

                        if (!otherStack.isEmpty() && !this.belongsToLayout(otherStack) && this.clearSlot(index)) {
                            return true;
                        }
                    }
                }
            }

            for (int index : this.getSlotIds()) {
                ItemStack otherStack = this.computeStack(index);
                if (!otherStack.isEmpty() && !this.belongsToLayout(otherStack) && this.clearSlot(index)) {
                    return true;
                }
            }

            return false;
        }
    }

    private void finishRestore() {
        this.restoring = false;
        this.delayTicks2 = 0;
        this.operations = 0;
        ChatUtil.sendMessage(Text.literal("Inventory restore finished."));
    }

    private void swapSlots(int slotId, int slotId2) {
        int syncId = 0;

        if (mc.player == null) {
            return;
        }

        if (mc.interactionManager == null) {
            return;
        }

        if (slotId == slotId2) {
            return;
        }

        syncId = mc.player.currentScreenHandler.syncId;
        mc.interactionManager.clickSlot(syncId, slotId, 0, SlotActionType.PICKUP, mc.player);
        mc.interactionManager.clickSlot(syncId, slotId2, 0, SlotActionType.PICKUP, mc.player);
        mc.interactionManager.clickSlot(syncId, slotId, 0, SlotActionType.PICKUP, mc.player);
    }

    private boolean clearSlot(int slotId) {
        if (this.keep.isSelected()) {
            return false;
        }

        if (this.drop.isSelected()) {
            this.swapSlots(slotId);
            return true;
        }

        if (this.moveToEmpty.isSelected()) {
            int slotId2 = this.computeIndex(slotId);
            if (slotId2 != -1) {
                this.swapSlots(slotId, slotId2);
                return true;
            }
        }

        return false;
    }

    private int computeIndex(int slotId) {
        for (int index : this.getSlotIds()) {
            if (index != slotId) {
                SavedSlot savedSlotMap = (SavedSlot)this.savedSlotMap.get((Integer)index);
                if (savedSlotMap != null && savedSlotMap.isEmptySlot() && this.computeStack(index).isEmpty()) {
                    return index;
                }
            }
        }

        return -1;
    }

    private void swapSlots(int slotId) {
        int syncId = 0;

        if (mc.player != null) {
            if (mc.interactionManager != null) {
                syncId = mc.player.currentScreenHandler.syncId;
                mc.interactionManager.clickSlot(syncId, slotId, 1, SlotActionType.THROW, mc.player);
                return;
            }
        }
    }

    private boolean id_10192() {
        return !this.delayed.isSelected();
    }
}
