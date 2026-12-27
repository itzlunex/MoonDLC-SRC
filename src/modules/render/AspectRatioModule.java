package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Aspect Ratio", category = ModuleCategory.Cls_213, desc = "Allows changing screen aspect ratio")
public class AspectRatioModule extends ModuleBase {
    private static AspectRatioModule id_2404;
    public final Cls_575 id_2965 = new Cls_575(this, "Mode");
    public final Cls_575 id_2966 = this.id_2965;
    private final Cls_743 id_2173 = new Cls_743(this.id_2965, "16:9");
    private final Cls_743 Cls_271 = new Cls_743(this.id_2965, "4:3");
    private final Cls_743 id_2967 = new Cls_743(this.id_2965, "1:1");
    private final Cls_743 id_2968 = new Cls_743(this.id_2965, "16:10");
    private final Cls_743 id_2969 = new Cls_743(this.id_2965, "Custom");
    public final Cls_366 id_2970 = new Cls_366(this, "AspectRatio", this::id_2971)
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(1.8F);
    private static final int id_2972 = 2074016275;
    private static final int id_2973 = -803750217;

    public AspectRatioModule() {
        id_2404 = this;
    }

    public static AspectRatioModule id_2979() {
        return id_2404;
    }

    private boolean id_2971() {
        return !this.id_2969.id_0328();
    }

    public float id_2980() {
        float var1 = 0.0F;

        if (!this.id_0007()) {
            var1 = (float)mc.getWindow().getFramebufferWidth() / mc.getWindow().getFramebufferHeight();
        } else if (!this.id_2969.id_0328()) {
            if (this.Cls_271.id_0328()) {
                var1 = 1.3333334F;
            } else if (this.id_2967.id_0328()) {
                var1 = 1.0F;
            } else if (this.id_2968.id_0328()) {
                var1 = 1.6F;
            } else {
                var1 = 1.7777778F;
            }
        } else {
            var1 = this.id_2970.id_0175();
        }

        return var1;
    }
}
