package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "NoPush", category = ModuleCategory.id_2775, desc = "Prevents player from being pushed by blocks, entities, or fluids")
public class NoPushModule extends ModuleBase {
    private final Cls_019 id_11631 = new Cls_019(this, "Types");
    private final Cls_658 id_6330 = new Cls_658(this.id_11631, "Blocks").id_0577();
    private final Cls_658 id_3462 = new Cls_658(this.id_11631, "Entities").id_0577();
    private final Cls_658 id_9218 = new Cls_658(this.id_11631, "Fluids").id_0577();
    private static NoPushModule id_5614;
    private static final int id_11632 = 959337907;
    private static final int Cls_403 = -303901723;

    public NoPushModule() {
        id_5614 = this;
        this.id_1612(false);
    }

    public Cls_658 id_9962() {
        return this.id_6330;
    }

    public Cls_658 id_1254() {
        return this.id_9218;
    }

    public static NoPushModule id_11634() {
        return id_5614;
    }

    public Cls_658 id_11635() {
        return this.id_3462;
    }
}
