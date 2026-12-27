package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class Cls_755 extends Cls_733 {
    private GlUniform Cls_268;
    private GlUniform id_10926;

    public Cls_755(Identifier var1) {
        super(var1, VertexFormats.POSITION_COLOR);
    }

    @Override
    protected void id_3644() {
        this.Cls_268 = this.id_1958("Size");
        this.id_10926 = this.id_1958("Progress");
    }

    public void id_10927(float var1, float var2, float var3) {
        if (this.Cls_268 == null) {
            this.Cls_268 = this.id_1958("Size");
        }

        if (this.id_10926 == null) {
            this.id_10926 = this.id_1958("Progress");
        }

        if (this.Cls_268 != null) {
            this.Cls_268.set(var1, var2);
        }

        if (this.id_10926 != null) {
            this.id_10926.set(var3);
        }
    }
}
