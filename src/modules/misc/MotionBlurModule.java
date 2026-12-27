package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Motion Blur", category = ModuleCategory.id_2775, desc = "Smooth natural depth-reprojected motion blur")
public class MotionBlurModule extends ModuleBase {
    private static MotionBlurModule id_5292;
    private final Cls_366 id_5293 = new Cls_366(this, "Strength")
        .id_0154(0.1F)
        .id_0155(4.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_214 id_5294 = new Cls_214(this, "Render in F5").id_0305(true);
    private final Cls_214 id_5295 = new Cls_214(this, "Refresh Rate Scaling").id_0305(true);
    private final Cls_214 id_4767 = new Cls_214(this, "Depth Blur").id_0305(true);
    private final Cls_575 id_3332 = new Cls_575(this, "Algorithm");
    private final Cls_743 id_5296 = new Cls_743(this.id_3332, "Centered");
    private final Cls_743 id_5297 = new Cls_743(this.id_3332, "Backwards");
    private final Cls_366 id_2789 = new Cls_366(this, "Max Samples")
        .id_0154(4.0F)
        .id_0155(96.0F)
        .id_0156(4.0F)
        .id_0157(32.0F);
    private static final int id_5298 = 614538058;
    private static final int id_1633 = 2086065115;

    public MotionBlurModule() {
        id_5292 = this;
        this.id_1612(false);
    }

    @Override
    public void nc() {
        Cls_535.id_5300().id_5301();
    }

    public Cls_214 id_5302() {
        return this.id_5294;
    }

    public Cls_366 id_0311() {
        return this.id_2789;
    }

    public static MotionBlurModule id_5303() {
        return id_5292;
    }

    public Cls_366 id_5305() {
        return this.id_5293;
    }

    public Cls_214 id_5306() {
        return this.id_5295;
    }

    public Cls_214 id_5307() {
        return this.id_4767;
    }

    public Cls_575 id_5309() {
        return this.id_3332;
    }

    public boolean id_5310() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_5296.id_5311(this.id_3332.id_0343());
        }
    }

    public int id_5314() {
        return this.id_5310() ? 1 : 0;
    }
}
