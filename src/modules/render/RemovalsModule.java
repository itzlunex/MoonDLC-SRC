package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Removals", category = ModuleCategory.Cls_213, desc = "Removes bad visual and sound effects")
public class RemovalsModule extends ModuleBase {
    private static RemovalsModule id_9770;
    private final Cls_019 id_3957 = new Cls_019(this, "effects");
    private final Cls_658 id_0081 = new Cls_658(this.id_3957, "hurtCam").id_0577();
    private final Cls_658 id_0779 = new Cls_658(this.id_3957, "scoreboard");
    private final Cls_658 Cls_355 = new Cls_658(this.id_3957, "bossBar");
    private final Cls_658 id_2564 = new Cls_658(this.id_3957, "portal");
    private final Cls_658 Cls_278 = new Cls_658(this.id_3957, "fire");
    private final Cls_658 Cls_054 = new Cls_658(this.id_3957, "clip");
    private final Cls_658 id_5978 = new Cls_658(this.id_3957, "water");
    private final Cls_658 Cls_754 = new Cls_658(this.id_3957, "nausea");
    private final Cls_658 id_9771 = new Cls_658(this.id_3957, "blindness");
    private final Cls_658 id_6668 = new Cls_658(this.id_3957, "darkness");
    private final Cls_658 id_9772 = new Cls_658(this.id_3957, "pumpkin");
    private final Cls_658 id_4918 = new Cls_658(this.id_3957, "fov");
    private final Cls_658 id_7602 = new Cls_658(this.id_3957, "breakParticles");
    private final Cls_658 id_9773 = new Cls_658(this.id_3957, "weather");
    private final Cls_658 id_4888 = new Cls_658(this.id_3957, "glowing");
    private final Cls_658 id_7738 = new Cls_658(this.id_3957, "lava");
    private final Cls_019 id_9774 = new Cls_019(this, "sounds");
    private final Cls_658 id_2315 = new Cls_658(this.id_9774, "beacon");
    private final Cls_658 id_4115 = new Cls_658(this.id_9774, "weatherSound");
    private final Cls_658 id_1098 = new Cls_658(this.id_9774, "phantoms");
    private final Cls_658 id_0701 = new Cls_658(this.id_9774, "waterSound");
    private final Cls_658 id_1228 = new Cls_658(this.id_9774, "lavaSound");
    private static final int id_6723 = -231942159;
    private static final int id_9775 = -85023323;

    public RemovalsModule() {
        id_9770 = this;
        this.id_1612(false);
    }

    public Cls_658 id_2932() {
        return this.id_0081;
    }

    public static RemovalsModule id_9776() {
        return id_9770;
    }

    public boolean id_9777() {
        return id_9778(this) && this.id_4888.id_0525();
    }

    private static boolean id_9779(Cls_658 var0) {
        return var0.id_0525();
    }

    public Cls_658 id_1096() {
        return this.id_9772;
    }

    public boolean id_9780() {
        if (id_0274()) {
            throw null;
        } else {
            return this.id_0007() && id_9779(this.id_0779);
        }
    }

    public Cls_658 id_9781() {
        return this.id_2564;
    }

    public boolean Cls_239() {
        return this.id_0007() && this.id_5978.id_0525();
    }

    public Cls_658 id_9453() {
        return this.id_1098;
    }

    public Cls_658 id_8597() {
        return this.id_2315;
    }

    public Cls_658 id_9783() {
        return this.id_0701;
    }

    public Cls_658 id_9784() {
        return this.id_9771;
    }

    public Cls_658 id_9785() {
        return this.id_1228;
    }

    public Cls_658 id_9786() {
        return this.id_5978;
    }

    public Cls_658 id_9787() {
        return this.id_9773;
    }

    public Cls_658 id_9788() {
        return this.id_0779;
    }

    public Cls_658 id_9789() {
        return this.Cls_054;
    }

    public Cls_658 id_9790() {
        return this.id_4115;
    }

    public Cls_658 id_9791() {
        return this.id_7602;
    }

    public Cls_658 id_9792() {
        return this.id_9773;
    }

    public Cls_658 id_2633() {
        return this.id_0081;
    }

    public Cls_658 id_9793() {
        return this.Cls_355;
    }

    public Cls_658 id_9181() {
        return this.Cls_754;
    }

    public Cls_658 CameraClipModule() {
        return this.id_4918;
    }

    public Cls_658 id_9794() {
        return this.Cls_054;
    }

    public boolean id_0713() {
        if (id_9795()) {
            throw null;
        } else {
            return id_9796(this) && this.id_0081.id_0525();
        }
    }

    public boolean id_9797() {
        int var6 = this.id_0007() && this.Cls_054.id_0525() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 24827;
        }

        return var6 != 0;
    }

    public boolean id_9798() {
        return this.id_0007() && id_3198(this.Cls_278);
    }

    public Cls_658 id_9799() {
        return this.id_9773;
    }

    public Cls_658 id_7213() {
        return this.id_7602;
    }

    public Cls_658 id_6537() {
        return this.Cls_278;
    }

    private static boolean id_9800(Cls_658 var0) {
        return var0.id_0525();
    }

    private static boolean id_9795() {
        return Cls_834.id_0025();
    }

    public boolean id_9801() {
        return this.id_0007() && (id_9802(this.Cls_754) || this.id_9771.id_0525() || id_9800(this.id_6668));
    }

    private static String id_9632(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1277769241 ^ var2 - var5) + id_9775, 17) ^ id_6723 + var5 * -340158625);
        }

        return new String(var4);
    }

    private static boolean id_9802(Cls_658 var0) {
        return var0.id_0525();
    }

    private static boolean id_3198(Cls_658 var0) {
        return var0.id_0525();
    }

    public boolean id_9803() {
        return this.id_0007() && this.Cls_355.id_0525();
    }

    private static String[] id_9782(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_9778(RemovalsModule var0) {
        return var0.id_0007();
    }

    private static boolean id_9796(RemovalsModule var0) {
        return var0.id_0007();
    }

    private static boolean id_0274() {
        return Cls_834.id_0025();
    }
}
