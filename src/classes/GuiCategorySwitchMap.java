package us.m0vy.moondlc.m0vyguard;

public class GuiCategorySwitchMap {
    public static int[] id_1416 = new int[Math.max(ModuleCategory.values().length, ModuleCategory.OTHER.ordinal() + 1)];

    static {
        id_1416[ModuleCategory.COMBAT.ordinal()] = 1;
        id_1416[ModuleCategory.MOVEMENT.ordinal()] = 2;
        id_1416[ModuleCategory.PLAYER.ordinal()] = 3;
        id_1416[ModuleCategory.RENDER.ordinal()] = 4;
        id_1416[ModuleCategory.MISC.ordinal()] = 5;
        id_1416[ModuleCategory.OTHER.ordinal()] = 5;
    }
}
