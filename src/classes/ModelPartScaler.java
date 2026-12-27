package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.model.ModelPart;

public final class ModelPartScaler {
    public final List list = new ArrayList(10);
    public MatrixStack matrices;
    public boolean id_3921;

    public void updateMatrices(MatrixStack matrices) {
        this.matrices = matrices;
        this.id_3921 = true;
        matrices.push();
    }

    public void scale(ModelPart part, float armScale) {
        if (part != null) {
            this.list.add(new ModelPartState(part, part.xScale, part.yScale, part.zScale));
            part.xScale *= armScale;
            part.yScale *= armScale;
            part.zScale *= armScale;
            return;
        }
    }

    public static ModelPartScaler createModelPartScaler() {
        return new ModelPartScaler();
    }

    public void updateMatrices() {
        int var1 = 0;

        var1 = this.list.size() - 1;
        while (!(var1 < 0)) {
            ((ModelPartState)this.list.get(var1)).restore();
            var1--;
        }
        this.list.clear();
        if (this.id_3921) {
            if (this.matrices != null) {
                this.matrices.pop();
            }
        }

        this.matrices = null;
        this.id_3921 = false;
    }
}
