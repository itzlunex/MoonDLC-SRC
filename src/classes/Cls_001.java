package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_5944;
import net.minecraft.class_4668.class_5942;

public class Cls_001 extends class_5942 {
    private final Cls_733 id_0001;
    private final float id_0002;

    public Cls_001(Cls_733 var1, float var2) {
        super(var1.id_0003());
        this.id_0001 = var1;
        this.id_0002 = var2;
    }

    public boolean equals(Object var1) {
        return !(var1 instanceof Cls_001 var2) ? false : this.id_0001.equals(var2.id_0001) && this.id_0002 == var2.id_0002;
    }

    public int hashCode() {
        return this.id_0001.hashCode() ^ Float.hashCode(this.id_0002);
    }

    private static String[] iqiw3eu6ijw(String var0) {
        return var0.split("\u0005\u0018", -1);
    }

    public void method_23516() {
        super.method_23516();
        class_5944 var1 = RenderSystem.getShader();
        if (var1 != null) {
            this.id_0001.Cls_756(var1);
            if (var1.method_34582("OutlineStrength") != null) {
                var1.method_34582("OutlineStrength").method_1251(this.id_0002);
            }
        }
    }
}
