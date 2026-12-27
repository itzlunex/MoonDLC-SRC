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

    private static String[] k810x5hfct(String var0) {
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
