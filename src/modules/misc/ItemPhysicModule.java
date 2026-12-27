package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Item Physic", category = ModuleCategory.MISC, desc = "Items lie on the ground with physics")
public class ItemPhysicModule extends ModuleBase {
    private static ItemPhysicModule instance;
    public final ModeSetting physics = new ModeSetting(this, "Physics");
    private final ModeOption normal = new ModeOption(this.physics, "Normal");
    private final ModeOption option2d = new ModeOption(this.physics, "2D");
    private static final int id_4925 = 633859156;
    private static final int id_4926 = -1453446277;

    public ItemPhysicModule() {
        instance = this;
    }

    public boolean isOption2d() {
        return this.option2d.isSelected();
    }

    public static ItemPhysicModule getInstance() {
        return instance;
    }
}
