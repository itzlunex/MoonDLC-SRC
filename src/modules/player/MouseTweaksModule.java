package us.m0vy.moondlc.m0vyguard;

import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;

@ModuleInfo(name = "Mouse Tweaks", category = ModuleCategory.id_2774, desc = "Enhances inventory management")
public class MouseTweaksModule extends ModuleBase {
    private static MouseTweaksModule id_0152;
    public final Cls_366 id_0153 = new Cls_366(this, "Delay")
        .id_0154(0.0F)
        .id_0155(200.0F)
        .id_0156(5.0F)
        .id_0157(0.0F);
    private boolean Cls_701 = false;
    private final Cls_255<Cls_249> id_0158 = this::id_0159;
    private static final int id_0160 = -1347482378;
    private static final int id_0161 = -1300347165;

    public MouseTweaksModule() {
        id_0152 = this;
    }

    public static MouseTweaksModule id_0163() {
        return id_0152;
    }

    private static String[] smgjslj64ob(String var0) {
        return var0.split("\u0007\u0018", -1);
    }

    private void id_0159(Cls_249 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if ((Cls_119.id_0080(340) || Cls_119.id_0080(344))
            && (Cls_119.id_0080(341) || Cls_119.id_0080(345))
            && var1.Cls_279() == SlotActionType.THROW
            && !this.Cls_701) {
            if (mc.player == null || mc.player.currentScreenHandler == null || mc.interactionManager == null) {
                return;
            }

            Item var2 = ((Slot)mc.player.currentScreenHandler.slots.get(var1.id_0165())).getStack().getItem();
            this.Cls_701 = true;

            for (int var3 = 0; var3 < mc.player.currentScreenHandler.slots.size(); var3++) {
                if (((Slot)mc.player.currentScreenHandler.slots.get(var3)).getStack().getItem() == var2) {
                    mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, var3, 1, SlotActionType.THROW, mc.player);
                }
            }

            this.Cls_701 = false;
        }
    }

    private static String MultiTaskModule(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1311702601) + var2 ^ var5 * -243656375) ^ id_0160) + id_0161);
        }

        return new String(var4);
    }

    private static String[] id_0167(String var0) {
        return var0.split("\u0001\u0015", -1);
    }
}
