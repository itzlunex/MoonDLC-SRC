package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "CustomFog", category = ModuleCategory.Cls_213, desc = "Customizes game fog distances and colors")
public class CustomFogModule extends ModuleBase {
    private final Cls_528 id_7436 = new Cls_528(this, "Distance")
        .id_1019(-10.0F)
        .id_4258(500.0F)
        .id_4259(1.0F)
        .id_4260(10.0F)
        .id_4261(50.0F);
    private final Cls_214 id_5729 = new Cls_214(this, "Custom Color").id_0305(false);
    private final Cls_208 id_5645 = new Cls_208(this, "Color", this::id_4309)
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_366 Cls_234 = new Cls_366(this, "Blur Strength")
        .id_0154(0.0F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_366 id_7437 = new Cls_366(this, "Blur Offset")
        .id_0154(-100.0F)
        .id_0155(100.0F)
        .id_0156(1.0F)
        .id_0157(0.0F);
    private final Cls_214 Cls_003 = new Cls_214(this, "SpeedModule Sky Blur").id_0305(false);
    private static CustomFogModule instance;
    private static final int id_7438 = -1321751108;
    private static final int id_7439 = -308587178;

    public CustomFogModule() {
        instance = this;
        this.id_1612(false);
    }

    public static CustomFogModule getInstance() {
        return instance;
    }

    public boolean id_2784(Object var1) {
        return this.id_0007();
    }

    private boolean id_4309() {
        return !this.id_5729.id_0179();
    }

    public Cls_349 id_7442() {
        return this.id_5645.id_0337();
    }

    public Cls_366 id_7444() {
        return this.id_7437;
    }

    public boolean id_6101(Object var1) {
        return this.id_0007();
    }

    public Cls_214 Cls_761() {
        return this.Cls_003;
    }

    public Cls_214 id_7445() {
        return this.id_5729;
    }

    public Cls_366 id_7446() {
        return this.Cls_234;
    }

    public Cls_528 id_7447() {
        return this.id_7436;
    }
}
