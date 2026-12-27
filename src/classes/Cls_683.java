package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class Cls_683 extends Cls_733 {
    private GlUniform Cls_524;
    private GlUniform id_7718;

    public Cls_683(Identifier var1) {
        super(var1, VertexFormats.POSITION_TEXTURE_COLOR);
    }

    public void id_4158(float var1, Cls_349 var2) {
        if (this.Cls_524 != null) {
            this.Cls_524.set(var1);
        }

        if (this.id_7718 != null && var2 != null) {
            this.id_7718.set(var2.id_0349() / 255.0F, var2.id_0325() / 255.0F, var2.id_0352() / 255.0F);
        }
    }

    @Override
    protected void id_3644() {
        this.Cls_524 = this.id_1958("Time");
        this.id_7718 = this.id_1958("Accent");
    }
}
