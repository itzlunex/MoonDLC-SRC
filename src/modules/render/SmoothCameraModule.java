package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Smooth Camera", category = ModuleCategory.Cls_213, desc = "Makes your camera movement smoother")
public class SmoothCameraModule extends ModuleBase {
    private final Cls_575 id_5253 = new Cls_575(this, "Mode");
    private final Cls_743 id_5254 = new Cls_743(this.id_5253, "Default");
    private final Cls_743 id_1094 = new Cls_743(this.id_5253, "Smooth");
    private final Cls_214 id_5255 = new Cls_214(this, "Enable First POV").id_0305(false);
    private final Cls_214 id_5256 = new Cls_214(this, "Reset On Perspective").id_0305(true);
    private final Cls_366 id_5257 = new Cls_366(this, "Horizontal Factor", this::id_2344)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.01F)
        .id_0157(0.9F);
    private final Cls_366 id_5258 = new Cls_366(this, "Vertical Factor", this::id_4305)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.01F)
        .id_0157(0.93F);
    private final Cls_366 id_5259 = new Cls_366(this, "Smooth Horizontal Speed", this::id_4298)
        .id_0154(0.1F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(2.2F);
    private final Cls_366 id_5260 = new Cls_366(this, "Smooth Vertical Speed", this::id_5261)
        .id_0154(0.1F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(1.4F);
    private double id_5262;
    private double id_5263;
    private double id_5264;
    private double id_1624;
    private boolean id_5265 = false;
    private long id_1964 = 0L;
    private boolean id_5266;
    private boolean id_0749;
    private static SmoothCameraModule id_5268;
    private static final int id_5269 = 1815392170;
    private static final int id_2542 = 618599858;

    public SmoothCameraModule() {
        id_5268 = this;
    }

    @Override
    public void nc() {
        this.id_3885();
        this.id_5266 = false;
    }

    public static SmoothCameraModule id_5272() {
        return id_5268;
    }

    private boolean id_2344() {
        return !this.id_5254.id_0328();
    }

    public void Cls_740(double var1, double var3, double var5, boolean var7) {
        if (!this.id_0007()) {
            this.id_5275(var1, var3, var5);
            this.id_0749 = var7;
            this.id_5266 = true;
        } else if (this.id_5256.id_0179() && this.id_5266 && this.id_0749 != var7) {
            this.id_5275(var1, var3, var5);
            this.id_0749 = var7;
        } else {
            this.id_0749 = var7;
            this.id_5266 = true;
            if (!this.id_5255.id_0179() && !var7) {
                this.id_5275(var1, var3, var5);
            } else if (!this.id_5265) {
                this.id_5275(var1, var3, var5);
            } else {
                if (this.id_1094.id_0328()) {
                    this.id_1491(var1, var3, var5);
                } else {
                    this.id_0211(var1, var3, var5);
                }
            }
        }
    }

    private boolean id_5261() {
        return !this.id_1094.id_0328();
    }

    public double id_5276() {
        return this.id_5263;
    }

    public double id_5277() {
        return this.id_5262;
    }

    public double id_5278() {
        return this.id_5264;
    }

    private void id_5275(double var1, double var3, double var5) {
        this.id_5262 = var1;
        this.id_5263 = var3;
        this.id_5264 = var5;
        this.id_1624 = 0.0;
        this.id_5265 = true;
        this.id_1964 = System.nanoTime();
    }

    private static String id_5279(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -382493101) + var2 ^ var5 * -1794690149) ^ id_5269) + id_2542);
        }

        return new String(var4);
    }

    private void id_0211(double var1, double var3, double var5) {
        float var7 = this.id_5257.id_0175();
        float var8 = this.id_5258.id_0175();
        this.id_5262 = this.id_5262 * var7 + var1 * (1.0 - var7);
        this.id_5263 = this.id_5263 * var8 + var3 * (1.0 - var8);
        this.id_5264 = this.id_5264 * var7 + var5 * (1.0 - var7);
    }

    private static void id_5280() {
        Cls_834.id_0022();
    }

    private void id_1491(double var1, double var3, double var5) {
        double var7 = this.id_5281();
        double var9 = Math.max(0.0, this.id_5259.id_0175()) * var7;
        double var11 = Math.max(0.0, this.id_5260.id_0175()) * var7;
        double var13 = var1 - this.id_5262;
        double var15 = var5 - this.id_5264;
        double var17 = Math.sqrt(var13 * var13 + var15 * var15);
        if (!(var17 <= var9) && !(var17 < 1.0E-5)) {
            double var19 = var9 / var17;
            this.id_5262 += var13 * var19;
            this.id_5264 += var15 * var19;
        } else {
            this.id_5262 = var1;
            this.id_5264 = var5;
        }

        this.id_5282(var3, var11, var7);
    }

    private static String[] uaefxn8l(String var0) {
        return var0.split("\u0002\u0018", -1);
    }

    private void id_5282(double var1, double var3, double var5) {
        if (!(var5 <= 0.0)) {
            double var7 = var1 - this.id_5263;
            if (Math.abs(var7) > 6.0) {
                this.id_5263 = this.id_5283(this.id_5263, var1, var3 * 4.0);
                this.id_1624 = 0.0;
            } else {
                double var9 = Math.max(0.1, this.id_5260.id_0175());
                double var11 = Math.max(0.06, 0.42 / var9);
                double var13 = 2.0 / var11;
                double var15 = var13 * var5;
                double var17 = 1.0 / (1.0 + var15 + 0.48 * var15 * var15 + 0.235 * var15 * var15 * var15);
                double var19 = this.id_5263 - var1;
                double var21 = (this.id_1624 + var13 * var19) * var5;
                this.id_1624 = (this.id_1624 - var13 * var21) * var17;
                double var23 = var1 + (var19 + var21) * var17;
                if (var1 - this.id_5263 > 0.0 == var23 > var1) {
                    var23 = var1;
                    this.id_1624 = 0.0;
                }

                this.id_5263 = var23;
            }
        }
    }

    private double id_5283(double var1, double var3, double var5) {
        if (!Cls_834.id_0021()) {
            id_5280();
            throw null;
        } else {
            double var7 = var3 - var1;
            return Math.abs(var7) <= var5 ? var3 : var1 + Math.signum(var7) * var5;
        }
    }

    private double id_5281() {
        long var1 = System.nanoTime();
        if (this.id_1964 == 0L) {
            this.id_1964 = var1;
            return 0.0;
        } else {
            double var3 = (var1 - this.id_1964) / 1.0E9;
            this.id_1964 = var1;
            return var3 <= 0.0 ? 0.0 : Math.min(var3, 0.05);
        }
    }

    private static String[] id_5274(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_3885() {
        this.id_5262 = 0.0;
        this.id_5263 = 0.0;
        this.id_5264 = 0.0;
        this.id_1624 = 0.0;
        this.id_5265 = false;
        this.id_1964 = 0L;
    }

    private boolean id_4298() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_1094.id_0328();
        }
    }

    private boolean id_4305() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_5254.id_0328();
    }
}
