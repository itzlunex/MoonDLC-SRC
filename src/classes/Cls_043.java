package us.m0vy.moondlc.m0vyguard;

public enum Cls_043 {
    id_1001("icons/batched/menu.png", 96.0F, 16.0F, 16.0F),
    id_1002("icons/batched/bigmenu.png", 120.0F, 20.0F, 20.0F);

    private final String Cls_356;
    private final float id_1003;
    private final float id_1004;
    private final float id_1005;
    public float id_1006;
    private static final Cls_043[] id_0696 = $values();

    Cls_043(String var3, float var4, float var5, float var6) {
        this.Cls_356 = var3;
        this.id_1003 = var4;
        this.id_1004 = var5;
        this.id_1005 = var6;
    }

    private static Cls_043[] $values() {
        return new Cls_043[]{id_1001, id_1002};
    }

    public float getStep() {
        return this.id_1005;
    }

    public String getTexture() {
        return this.Cls_356;
    }

    public float getX() {
        return this.id_1006;
    }

    public float getWidth() {
        return this.id_1003;
    }

    public float getHeight() {
        return this.id_1004;
    }

    private static String[] zweuhe7qsk5(String var0) {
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
