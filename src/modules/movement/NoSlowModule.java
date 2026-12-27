package us.m0vy.moondlc.m0vyguard;

import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.UseAction;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "NoSlow", category = ModuleCategory.id_2773, desc = "Controls item-use slowdown without packet spam")
public class NoSlowModule extends ModuleBase {
    private final Cls_575 id_9989 = new Cls_575(this, "Profile");
    private final Cls_743 id_9990 = new Cls_743(this.id_9989, "Grim Pulse").id_1416();
    private final Cls_743 id_9868 = new Cls_743(this.id_9989, "Full Speed");
    private final Cls_743 id_8054 = new Cls_743(this.id_9989, "Vanilla");
    private final Cls_214 id_2603 = new Cls_214(this, "Consumables").id_0305(true);
    private final Cls_214 id_4074 = new Cls_214(this, "Shields").id_0305(true);
    private final Cls_214 id_0738 = new Cls_214(this, "Ranged Items").id_0305(true);
    private int Cls_659;
    private boolean id_0329;
    private static NoSlowModule id_9991;
    private final Cls_255<Cls_024> id_1332 = this::id_7844;
    private final Cls_255<Cls_569> id_9992 = this::id_9993;
    private static final int id_4401 = 1567498674;
    private static final int id_9994 = -1406406044;

    public NoSlowModule() {
        id_9991 = this;
    }

    @Override
    public void nt() {
        this.id_4722();
    }

    @Override
    public void nc() {
        this.id_4722();
    }

    public static NoSlowModule id_6926() {
        return id_9991;
    }

    public boolean id_9996() {
        int var5 = this.id_0007() && !this.id_8054.id_0328() && mc.player != null && mc.player.isUsingItem() && this.Cls_650() && this.id_0329 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 56495;
        }

        return var5 != 0;
    }

    public boolean Cls_729() {
        int var5 = this.id_0007() && !this.id_8054.id_0328() && mc.player != null && mc.player.isUsingItem() && !mc.player.isTouchingWater() && this.Cls_650() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 31700;
        }

        return var5 != 0;
    }

    private void id_7844(Cls_024 var1) {
        if (mc.player != null && mc.player.isUsingItem() && this.Cls_650()) {
            this.Cls_659++;
            this.id_0329 = this.id_9868.id_0328() || this.id_9990.id_0328() && (this.Cls_659 & 1) == 1;
        } else {
            this.id_4722();
        }
    }

    private void id_9993(Cls_569 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_9996()) {
            var1.id_4322();
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private boolean Cls_650() {
        if (mc.player != null && mc.player.isUsingItem()) {
            UseAction var1 = mc.player.getActiveItem().getUseAction();

            return switch (var1.ordinal()) {
                case 1, 2 -> this.id_2603.id_0179();
                case 3 -> this.id_4074.id_0179();
                case 4, 5, 6, 7, 8, 9 -> this.id_0738.id_0179();
                default -> false;
            };
        } else {
            return false;
        }
    }

    private void id_4722() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.Cls_659 = 0;
        this.id_0329 = false;
    }
}
