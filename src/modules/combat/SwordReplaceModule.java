package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.component.DataComponentTypes;

@ModuleInfo(name = "Sword Replace", category = ModuleCategory.COMBAT, desc = "Replaces custom 3D sword models via resourcepack model data")
public class SwordReplaceModule extends ModuleBase {
    public static String[] id_10722 = new String[]{"Katana"};
    private static SwordReplaceModule swordReplaceModule = new SwordReplaceModule();
    private final ModeSetting model = new ModeSetting(this, "Model").computeModeSetting(true);
    private final Map map = new HashMap();
    private static final int id_1476 = -1565204944;
    private static final int id_10724 = -1204735954;

    public SwordReplaceModule() {
        if (id_10722 != null) {
            for (String name : id_10722) {
                ModeOption modeOption = new ModeOption(this.model, name);
                if ("Katana".equalsIgnoreCase(name)) {
                    modeOption.select();
                }

                this.map.put(name, new CustomModelDataComponent(List.of(), List.of(), List.of(name), List.of()));
            }
        }
    }

    public static SwordReplaceModule getInstance() {
        return swordReplaceModule;
    }

    public CustomModelDataComponent getCustomModelDataComponent() {
        if (!this.isEnabled()) {
            return null;
        }

        ModeOption model = this.model.getSelected();
        if (model == null) {
            return null;
        }

        String name = model.getName();
        CustomModelDataComponent customModelDataComponent = (CustomModelDataComponent)this.map.get(name);
        if (customModelDataComponent == null) {
            customModelDataComponent = new CustomModelDataComponent(List.of(), List.of(), List.of(name), List.of());
            this.map.put(name, customModelDataComponent);
        }

        return customModelDataComponent;
    }

    public ItemStack computeStack(ItemStack stack) {
        if (this.isEnabled() && stack != null && !stack.isEmpty() && stack.getItem() instanceof SwordItem) {
            CustomModelDataComponent value = this.getCustomModelDataComponent();
            if (value == null) {
                return stack;
            }

            ItemStack stack2 = stack.copy();
            stack2.set(DataComponentTypes.CUSTOM_MODEL_DATA, value);
            return stack2;
        } else {
            return stack;
        }
    }
}
