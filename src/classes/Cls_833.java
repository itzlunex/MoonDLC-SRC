package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public final class Cls_833 {
    public final PositionRenderModule id_11649;
    public final Cls_761 InventorySorterModule;
    public final float id_6393;

    public Cls_833(PositionRenderModule var1, Cls_761 var2, float var3) {
        this.id_11649 = var1;
        this.InventorySorterModule = var2;
        this.id_6393 = var3;
    }

    private static int id_3426(int var0, int var1, int var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    public boolean id_10273() {
        return id_2122(this.id_11649);
    }

    public float id_9088() {
        return this.id_11649.id_1171.id_0175();
    }

    public float Cls_211() {
        return id_4550(this.id_11649.id_10084);
    }

    public boolean id_9234() {
        return id_7588(this.id_11649);
    }

    private static boolean id_2122(PositionRenderModule var0) {
        return var0.id_8582();
    }

    public RenderLayer id_5285(Identifier var1, RenderLayer var2) {
        if (var1 == null) {
            return var2;
        } else {
            return this.id_11649.id_10074.id_0179() ? id_0315.getChamsThroughWalls(var1) : id_0315.getChamsNormal(var1);
        }
    }

    public int id_0368() {
        return Math.max(1, Math.round(this.id_11649.id_10078.id_0175()));
    }

    private static boolean Cls_606(PositionRenderModule var0) {
        return var0.id_9361();
    }

    private static boolean id_7588(PositionRenderModule var0) {
        return var0.id_10118();
    }

    public Cls_349 Cls_251() {
        return this.id_11649.id_0264.id_0337();
    }

    public int id_11422() {
        return id_3426(Math.round(this.id_11649.id_10072.id_0175() * this.id_6393), 0, 255);
    }

    public boolean id_11413() {
        return Cls_606(this.id_11649);
    }

    public float id_11427() {
        return this.id_11649.id_10077.id_0175();
    }

    public Cls_349 id_11421() {
        return this.id_11649.id_10125(this.InventorySorterModule);
    }

    public boolean id_11408() {
        return this.id_11649.id_9214();
    }

    public int id_11426() {
        int var5 = MathHelper.clamp(Math.round(this.id_11649.id_10075.id_0175() * this.id_6393), 0, 255);
        if (id_11651() == 0) {
            var5 ^= 31450;
        }

        return var5;
    }

    public boolean id_11420() {
        return id_11652(this.id_11649.id_10074);
    }

    public boolean id_11409() {
        return id_11653(this.id_11649);
    }

    public boolean id_11411() {
        return this.id_11649.id_10117();
    }

    public boolean id_7934() {
        return this.id_11649.id_10107();
    }

    private static String[] m040e4vj1cvte(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_10112() {
        return this.id_11649.id_10078() || this.id_11649.id_10107();
    }

    public float id_11447() {
        return this.id_11649.id_10083.id_0175();
    }

    public boolean id_11449() {
        return this.id_11649.id_10086.id_0179();
    }

    public int id_10132(int var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        int var2 = MathHelper.clamp(Math.round(this.id_11649.id_10072.id_0175() * this.id_6393), 0, 255);
        if (this.id_11649.id_2380.id_0343() == this.id_11649.id_9402) {
            return var2 << 24 | var1 & (16777215);
        }

        Cls_349 var3 = id_7910(this.id_11649) ? this.id_11649.id_0264.id_0337() : this.id_11649.id_10125(this.InventorySorterModule);
        return new Cls_349(var3.id_0349(), id_11211(var3), var3.id_0352(), var2).Cls_623();
    }

    public float id_11440() {
        return this.id_11649.BoatTpModule.id_0175();
    }

    public float id_11442() {
        return this.id_11649.id_10088.id_0175();
    }

    public float id_11443() {
        return this.id_11649.id_3244.id_0175();
    }

    private static boolean id_11653(PositionRenderModule var0) {
        return var0.id_1701();
    }

    private static boolean id_11652(Cls_214 var0) {
        return var0.id_0179();
    }

    private static float id_11508(Cls_366 var0) {
        return var0.id_0175();
    }

    public Cls_349 id_9600() {
        return id_11655(this.id_11649.id_10087);
    }

    private static float id_11211(Cls_349 var0) {
        return var0.id_0325();
    }

    private static Cls_349 id_11655(Cls_208 var0) {
        return var0.id_0337();
    }

    private static int id_11651() {
        return Cls_834.id_0661();
    }

    private static float id_4550(Cls_366 var0) {
        return var0.id_0175();
    }

    public float id_11430() {
        return this.id_11649.id_10081.id_0175();
    }

    private static boolean id_7910(PositionRenderModule var0) {
        return var0.id_10107();
    }

    public float id_11433() {
        return id_11508(this.id_11649.id_0935);
    }

    public float id_11428() {
        return this.id_11649.id_10079.id_0175();
    }
}
