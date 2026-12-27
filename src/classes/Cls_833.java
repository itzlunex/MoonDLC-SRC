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

    public boolean id_10273() {
        return this.id_11649.id_8582();
    }

    public float id_9088() {
        return this.id_11649.id_1171.id_0175();
    }

    public float Cls_211() {
        return this.id_11649.id_10084.id_0175();
    }

    public boolean id_9234() {
        return this.id_11649.id_10118();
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

    public Cls_349 Cls_251() {
        return this.id_11649.id_0264.id_0337();
    }

    public int id_11422() {
        return MathHelper.clamp(Math.round(this.id_11649.id_10072.id_0175() * this.id_6393), 0, 255);
    }

    public boolean id_11413() {
        return this.id_11649.id_9361();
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
        if (Cls_834.id_0661() == 0) {
            var5 ^= 31450;
        }

        return var5;
    }

    public boolean id_11420() {
        return this.id_11649.id_10074.id_0179();
    }

    public boolean id_11409() {
        return this.id_11649.id_1701();
    }

    public boolean id_11411() {
        return this.id_11649.id_10117();
    }

    public boolean id_7934() {
        return this.id_11649.id_10107();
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

        Cls_349 var3 = this.id_11649.id_10107() ? this.id_11649.id_0264.id_0337() : this.id_11649.id_10125(this.InventorySorterModule);
        return new Cls_349(var3.id_0349(), var3.id_0325(), var3.id_0352(), var2).Cls_623();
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

    public Cls_349 id_9600() {
        return this.id_11649.id_10087.id_0337();
    }

    public float id_11430() {
        return this.id_11649.id_10081.id_0175();
    }

    public float id_11433() {
        return this.id_11649.id_0935.id_0175();
    }

    public float id_11428() {
        return this.id_11649.id_10079.id_0175();
    }
}
