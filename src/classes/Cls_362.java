package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.model.ModelPart;

public final class Cls_362 {
    public final List Cls_808 = new ArrayList(10);
    public MatrixStack id_6357;
    public boolean id_3921;

    public void id_2610(MatrixStack var1) {
        this.id_6357 = var1;
        this.id_3921 = true;
        var1.push();
    }

    public void NoDesyncModule(ModelPart var1, float var2) {
        if (var1 != null) {
            this.Cls_808.add(new id_6359(var1, var1.xScale, var1.yScale, var1.zScale));
            var1.xScale *= var2;
            var1.yScale *= var2;
            var1.zScale *= var2;
            return;
        }
    }

    public static Cls_362 id_6360() {
        return new Cls_362();
    }

    public void id_6363() {
        int var1 = 0;

        var1 = this.Cls_808.size() - 1;
        while (!(var1 < 0)) {
            ((id_6359)this.Cls_808.get(var1)).restore();
            var1--;
        }
        this.Cls_808.clear();
        if (this.id_3921) {
            if (this.id_6357 != null) {
                this.id_6357.pop();
            }
        }

        this.id_6357 = null;
        this.id_3921 = false;
    }

    private static String[] id_6362(String var0) {
        return var0.split("\u0001\u001d", -1);
    }
}
