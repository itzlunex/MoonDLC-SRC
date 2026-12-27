package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.item.Item;

public class InventorySlots {
    protected final List<InventorySlot> inventorySlots;

    public InventorySlots(List<InventorySlot> list) {
        this.inventorySlots = list;
    }

    public InventorySlot computeInventorySlot(Item item) {
        InventorySlot first = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        first = this.inventorySlots.stream().filter(x -> InventorySlots.id_3368(item, x)).findFirst().orElse(null);
        return first;
    }

    private static int getCount(InventorySlot inventorySlot) {
        return inventorySlot.getStack().getCount();
    }

    private static boolean holds(Item item, InventorySlot x) {
        return x.holds(item);
    }

    public List computeInventorySlots(Item item) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.inventorySlots.stream().filter(x -> InventorySlots.id_3375(item, x)).toList();
        }
    }

    public List getInventorySlots() {
        return this.inventorySlots;
    }

    public InventorySlots computeInventorySlots(InventorySlots inventorySlots) {
        ArrayList list = new ArrayList(this.inventorySlots.size() + inventorySlots.inventorySlots.size());
        list.addAll(this.inventorySlots);
        list.addAll(inventorySlots.inventorySlots);
        return new InventorySlots(list);
    }

    private static boolean id_3378(Predicate filter, InventorySlot x) {
        return x.matches(filter);
    }

    private static boolean id_3368(Item item, InventorySlot x) {
        return x.holds(item);
    }

    public InventorySlot orElse() {
        return (InventorySlot)this.inventorySlots.stream().filter(InventorySlot::id_3381).findFirst().orElse(null);
    }

    private static boolean CometsModule(Predicate filter, InventorySlot x) {
        return x.matches(filter);
    }

    public InventorySlot orElse(Predicate filter) {
        return (InventorySlot)this.inventorySlots.stream().filter(x -> InventorySlots.CometsModule(filter, x)).findFirst().orElse(null);
    }

    private static boolean id_3375(Item item, InventorySlot x) {
        return x.holds(item);
    }

    public List computeInventorySlots(Predicate filter) {
        return this.inventorySlots.stream().filter(x -> InventorySlots.id_3378(filter, x)).toList();
    }

    private static boolean id_3386(Item item, InventorySlot x) {
        return x.holds(item);
    }

    public int id_3387(Item item) {
        return this.inventorySlots.stream().filter(x -> InventorySlots.id_3386(item, x)).mapToInt(InventorySlots::getCount).sum();
    }

    public boolean id_3388(Item item) {
        return this.inventorySlots.stream().anyMatch(x -> InventorySlots.holds(item, x));
    }

    public InventorySlots computeInventorySlots(InventorySlot inventorySlot) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        ArrayList list = new ArrayList(this.inventorySlots);
        list.add(inventorySlot);
        return new InventorySlots(list);
    }
}
