package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_5944;
import net.minecraft.class_4668.class_5942;

public class Cls_668 extends class_5942 {
    private final Cls_733 id_9618;

    public Cls_668(Cls_733 var1) {
        super(var1.id_10025);
        this.id_9618 = var1;
    }

    public void method_23516() {
        super.method_23516();
        class_5944 var1 = RenderSystem.getShader();
        if (var1 != null) {
            this.id_9618.Cls_756(var1);
        }
    }
}
