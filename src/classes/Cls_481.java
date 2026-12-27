package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;

public class Cls_481 {
    private Cls_258 id_8275;
    private float id_7895;

    public Cls_481(Cls_258 var1, float var2) {
        this.id_8275 = var1;
        this.id_7895 = var2;
    }

    public float id_0239() {
        float var1 = 0.0F;

        if (!Cls_834.id_0025()) {
            var1 = this.id_7895 * 0.7F;
            return var1;
        }

        throw null;
    }

    public float id_0234(String var1) {
        return this.id_8275.id_4633(var1, this.id_7895);
    }

    public float id_8276() {
        return this.id_7895;
    }

    public Cls_258 id_0250() {
        return this.id_8275;
    }

    public float id_8277(Text var1) {
        return this.id_8275.id_5150(var1, this.id_7895);
    }
}
