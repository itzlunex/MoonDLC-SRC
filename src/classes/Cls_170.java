package us.m0vy.moondlc.m0vyguard;

public class Cls_170 {
    private static Cls_546 id_3285 = Cls_546.id_2327;
    private final long id_3286;
    private final Cls_740 id_3287;
    private final Cls_740 id_3288;
    private final Cls_740 id_3289;
    private final Cls_740 id_3290;

    public Cls_170(long var1, Cls_349 var3) {
        this(var1, var3, id_3285);
    }

    public Cls_170(long var1, Cls_349 var3, Cls_546 var4) {
        this.id_3286 = var1;
        this.id_3287 = new Cls_740(var1, var3.id_0349(), var4);
        this.id_3288 = new Cls_740(var1, var3.id_0325(), var4);
        this.id_3289 = new Cls_740(var1, var3.id_0352(), var4);
        this.id_3290 = new Cls_740(var1, var3.id_0326(), var4);
    }

    public Cls_170(long var1) {
        this(var1, id_3285);
    }

    public Cls_170(long var1, Cls_546 var3) {
        this.id_3286 = var1;
        this.id_3287 = new Cls_740(var1, var3);
        this.id_3288 = new Cls_740(var1, var3);
        this.id_3289 = new Cls_740(var1, var3);
        this.id_3290 = new Cls_740(var1, var3);
    }

    public void id_0868(Cls_546 var1) {
        this.id_3287.id_0254(var1);
        this.id_3288.id_0254(var1);
        this.id_3289.id_0254(var1);
        this.id_3290.id_0254(var1);
    }

    public void id_3292(long var1) {
        this.id_3287.id_0252(var1);
        this.id_3288.id_0252(var1);
        this.id_3289.id_0252(var1);
        this.id_3290.id_0252(var1);
    }

    public Cls_349 id_2375() {
        return new Cls_349((int)this.id_3287.id_0228(), (int)this.id_3288.id_0228(), (int)this.id_3289.id_0228(), (int)this.id_3290.id_0228());
    }

    public void id_2356(Cls_349 var1) {
        if (var1 == null) {
            throw new NullPointerException("targetColor is marked non-null but is null");
        }

        this.id_3287.id_0255(var1.id_0349());
        this.id_3288.id_0255(var1.id_0325());
        this.id_3289.id_0255(var1.id_0352());
        this.id_3290.id_0255(var1.id_0326());
    }

    public void id_2352(Cls_349 var1) {
        if (var1 == null) {
            throw new NullPointerException("color is marked non-null but is null");
        }

        this.id_3287.id_3293(var1.id_0349());
        this.id_3288.id_3293(var1.id_0325());
        this.id_3289.id_3293(var1.id_0352());
        this.id_3290.id_3293(var1.id_0326());
    }

    private static String[] vasel6xs1nfcrc(String var0) {
        return var0.split("\u0002\u0011", -1);
    }
}
