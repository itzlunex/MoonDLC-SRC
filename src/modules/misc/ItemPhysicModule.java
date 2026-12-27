package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Item Physic", category = ModuleCategory.id_2775, desc = "Items lie on the ground with physics")
public class ItemPhysicModule extends ModuleBase {
    private static ItemPhysicModule id_4922;
    public final Cls_575 id_4923 = new Cls_575(this, "Physics");
    private final Cls_743 id_4924 = new Cls_743(this.id_4923, "Normal");
    private final Cls_743 Cls_590 = new Cls_743(this.id_4923, "2D");
    private static final int id_4925 = 633859156;
    private static final int id_4926 = -1453446277;

    public ItemPhysicModule() {
        id_4922 = this;
    }

    public boolean id_3796() {
        return this.Cls_590.id_0328();
    }

    public static ItemPhysicModule id_4931() {
        return id_4922;
    }
}
