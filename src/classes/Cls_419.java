package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_293;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;

public abstract class Cls_419 {
    protected static Cls_419 id_1191;
    protected class_287 id_7162;

    public Cls_419(class_293 var1) {
        this.id_7162 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, var1);
        id_1191 = this;
    }



    public static Cls_419 id_0538() {
        return id_1191;
    }

    public abstract void id_0253();

    protected void id_1190() {
        class_9801 var1 = this.id_7162.method_60794();
        if (var1 != null) {
            class_286.method_43433(var1);
        }
    }

    public class_287 id_1961() {
        return this.id_7162;
    }
}
