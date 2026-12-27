package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Slot Locker", category = ModuleCategory.PLAYER, desc = "Prevents dropping items from protected hotbar slots")
public class SlotLockerModule extends ModuleBase {
    private final MultiSelectSetting protectedHotbarSlots = new MultiSelectSetting(this, "Protected Hotbar Slots").id_0528(true);
    private final MultiSelectOption slot1 = new MultiSelectOption(this.protectedHotbarSlots, "Slot 1");
    private final MultiSelectOption slot2 = new MultiSelectOption(this.protectedHotbarSlots, "Slot 2");
    private final MultiSelectOption slot3 = new MultiSelectOption(this.protectedHotbarSlots, "Slot 3");
    private final MultiSelectOption slot4 = new MultiSelectOption(this.protectedHotbarSlots, "Slot 4");
    private final MultiSelectOption slot5 = new MultiSelectOption(this.protectedHotbarSlots, "Slot 5");
    private final MultiSelectOption slot6 = new MultiSelectOption(this.protectedHotbarSlots, "Slot 6");
    private final MultiSelectOption slot7 = new MultiSelectOption(this.protectedHotbarSlots, "Slot 7");
    private final MultiSelectOption slot8 = new MultiSelectOption(this.protectedHotbarSlots, "Slot 8");
    private final MultiSelectOption slot9 = new MultiSelectOption(this.protectedHotbarSlots, "Slot 9");
    private final MultiSelectOption[] multiSelectOptions;
    private static SlotLockerModule instance;
    private static final int id_7424 = 2022779027;
    private static final int id_1007 = -1475679206;

    public SlotLockerModule() {
        MultiSelectOption[] multiSelectOptions = new MultiSelectOption[9];
        multiSelectOptions[0] = this.slot1;
        multiSelectOptions[1] = this.slot2;
        multiSelectOptions[2] = this.slot3;
        multiSelectOptions[3] = this.slot4;
        multiSelectOptions[4] = this.slot5;
        multiSelectOptions[5] = this.slot6;
        multiSelectOptions[6] = this.slot7;
        multiSelectOptions[7] = this.slot8;
        multiSelectOptions[8] = this.slot9;
        this.multiSelectOptions = multiSelectOptions;
        instance = this;
    }

    public boolean id_7425(int var1) {
        return this.isEnabled() && var1 >= 0 && var1 < this.multiSelectOptions.length && this.multiSelectOptions[var1].isSelected();
    }

    public static SlotLockerModule getInstance() {
        return instance;
    }
}
