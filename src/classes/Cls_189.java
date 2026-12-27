package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public class Cls_189 extends Cls_733 {
    private GlUniform id_3640;
    private GlUniform id_3641;
    private GlUniform id_3642;
    private GlUniform id_3643;

    public Cls_189(Identifier var1) {
        super(var1, VertexFormats.POSITION_TEXTURE_COLOR);
    }

    @Override
    protected void id_3644() {
        this.id_3640 = this.id_1958("FogParams");
        this.id_3641 = this.id_1958("BlurStrength");
        this.id_3642 = this.id_1958("BlurFloor");
        this.id_3643 = this.id_1958("SkipSky");
        super.id_3644();
    }

    public void id_3645(float var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
        if (this.id_3640 != null) {
            this.id_3640.set(var1, var2, var3, var4);
        }

        if (this.id_3641 != null) {
            this.id_3641.set(var5);
        }

        if (this.id_3642 != null) {
            this.id_3642.set(var6);
        }

        if (this.id_3643 != null) {
            this.id_3643.set(var7 ? 1.0F : 0.0F);
        }
    }
}
