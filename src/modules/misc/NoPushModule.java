package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "NoPush", category = ModuleCategory.MISC, desc = "Prevents player from being pushed by blocks, entities, or fluids")
public class NoPushModule extends ModuleBase {
    private final MultiSelectSetting types = new MultiSelectSetting(this, "Types");
    private final MultiSelectOption blocks = new MultiSelectOption(this.types, "Blocks").select();
    private final MultiSelectOption entities = new MultiSelectOption(this.types, "Entities").select();
    private final MultiSelectOption fluids = new MultiSelectOption(this.types, "Fluids").select();
    private static NoPushModule instance;
    private static final int id_11632 = 959337907;
    private static final int Cls_403 = -303901723;

    public NoPushModule() {
        instance = this;
        this.id_1612(false);
    }

    public MultiSelectOption getBlocks() {
        return this.blocks;
    }

    public MultiSelectOption getFluids() {
        return this.fluids;
    }

    public static NoPushModule getInstance() {
        return instance;
    }

    public MultiSelectOption getEntities() {
        return this.entities;
    }
}
