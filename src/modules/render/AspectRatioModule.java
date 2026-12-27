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

    private static String id_2975(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1760055987 ^ var2 - var5) + id_2973, 14) ^ id_2972 + var5 * -835353551);
        }

        return new String(var4);
    }

    private static String[] m8168ccodfzlo(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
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
            } else if (Cls_256(this.id_2968)) {
                var1 = 1.6F;
            } else {
                var1 = 1.7777778F;
            }
        } else {
            var1 = this.id_2970.id_0175();
        }

        return var1;
    }

    private static boolean Cls_256(Cls_743 var0) {
        return var0.id_0328();
    }

    private static String[] id_2978(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
