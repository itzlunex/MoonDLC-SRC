package us.m0vy.moondlc.m0vyguard;

import net.minecraft.screen.slot.SlotActionType;

public class SlotClickEvent extends CancellableEvent {
    private final SlotActionType slotActionType;
    private final int slot;
    private final int button;
    private final int syncId;

    public SlotClickEvent(SlotActionType action, int slot, int button, int syncId) {
        this.slotActionType = action;
        this.slot = slot;
        this.button = button;
        this.syncId = syncId;
    }

    public int getSyncId() {
        return this.syncId;
    }

    public int getSlot() {
        return this.slot;
    }

    public SlotActionType getSlotActionType() {
        return this.slotActionType;
    }

    public int getButton() {
        return this.button;
    }
}
