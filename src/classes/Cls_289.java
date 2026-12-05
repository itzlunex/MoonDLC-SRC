package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_293;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;

public abstract class Cls_289 {
    protected static Cls_289 id_4361;
    protected class_287 id_5497;

    public Cls_289(class_293 var1) {
        this.id_5497 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, var1);
        id_4361 = this;
    }



    public abstract void Cls_668();

    protected void Cls_782() {
        class_9801 var1 = this.id_5497.method_60794();
        if (var1 != null) {
            class_286.method_43433(var1);
        }
    }

    public static Cls_289 id_5498() {
        return id_4361;
    }

    public class_287 Cls_392() {
        return this.id_5497;
    }
}
