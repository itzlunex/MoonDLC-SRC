package us.m0vy.moondlc.m0vyguard;

import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.UseAction;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "NoSlow", category = ModuleCategory.MOVEMENT, desc = "Controls item-use slowdown without packet spam")
public class NoSlowModule extends ModuleBase {
    private final ModeSetting profile = new ModeSetting(this, "Profile");
    private final ModeOption grimPulse = new ModeOption(this.profile, "Grim Pulse").select();
    private final ModeOption fullSpeed = new ModeOption(this.profile, "Full Speed");
    private final ModeOption vanilla = new ModeOption(this.profile, "Vanilla");
    private final BooleanSetting consumables = new BooleanSetting(this, "Consumables").defaultValue(true);
    private final BooleanSetting shields = new BooleanSetting(this, "Shields").defaultValue(true);
    private final BooleanSetting rangedItems = new BooleanSetting(this, "Ranged Items").defaultValue(true);
    private int Cls_659;
    private boolean id_0329;
    private static NoSlowModule instance;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<ItemUseSlowdownEvent> itemUseSlowdownListener = this::onItemUseSlowdown;
    private static final int id_4401 = 1567498674;
    private static final int id_9994 = -1406406044;

    public NoSlowModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        this.reset();
    }

    @Override
    public void onDisable() {
        this.reset();
    }

    public static NoSlowModule getInstance() {
        return instance;
    }

    public boolean id_9996() {
        int var5 = this.isEnabled() && !this.vanilla.isSelected() && mc.player != null && mc.player.isUsingItem() && this.isAllowedItem() && this.id_0329 ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 56495;
        }

        return var5 != 0;
    }

    public boolean Cls_729() {
        int var5 = this.isEnabled() && !this.vanilla.isSelected() && mc.player != null && mc.player.isUsingItem() && !mc.player.isTouchingWater() && this.isAllowedItem() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 31700;
        }

        return var5 != 0;
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.player.isUsingItem() && this.isAllowedItem()) {
            this.Cls_659++;
            this.id_0329 = this.fullSpeed.isSelected() || this.grimPulse.isSelected() && (this.Cls_659 & 1) == 1;
        } else {
            this.reset();
        }
    }

    private void onItemUseSlowdown(ItemUseSlowdownEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.id_9996()) {
            event.cancel();
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private boolean isAllowedItem() {
        if (mc.player != null && mc.player.isUsingItem()) {
            UseAction useAction = mc.player.getActiveItem().getUseAction();

            return switch (useAction.ordinal()) {
                case 1, 2 -> this.consumables.isEnabled();
                case 3 -> this.shields.isEnabled();
                case 4, 5, 6, 7, 8, 9 -> this.rangedItems.isEnabled();
                default -> false;
            };
        } else {
            return false;
        }
    }

    private void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.Cls_659 = 0;
        this.id_0329 = false;
    }
}
