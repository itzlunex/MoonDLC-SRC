package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.class_10149;
import net.minecraft.class_10156;
import net.minecraft.class_284;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4668;
import net.minecraft.class_5944;
import net.minecraft.class_10151.class_10152;
import net.minecraft.class_4668.class_5942;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public class Cls_461 implements Cls_466 {
    private static List<Runnable> id_7903 = new java.util.concurrent.CopyOnWriteArrayList<>();
    protected class_5944 id_6295;
    protected class_10156 id_4487;

    public Cls_461(class_2960 var1, class_293 var2) {
        this.id_4487 = new class_10156(var1.method_45138("core/"), var2, class_10149.field_53930);
        id_7903.add(this::id_0247);
    }

    public class_4668 id_7904() {
        return new class_5942(this.id_4487);
    }

    public class_284 id_6284(String var1) {
        if (this.id_6295 == null) {
            System.err.println("[MoonDLC] Warning: Shader program not loaded, cannot find uniform: " + var1);
            return null;
        } else {
            return ((ShaderProgramAccessor)this.id_6295).getUniformsByName().get(var1);
        }
    }

    protected void id_3630() {
    }

    public static void id_2661() {
        id_7903.forEach(Runnable::run);
    }

    private void id_0247() {
        try {
            this.id_6295 = mc.method_62887().method_64062(this.id_4487);
            this.id_3630();
        } catch (class_10152 var2) {
        }
    }

    public class_5944 id_3867() {
        if (this.id_6295 == null) {
            System.err.println("[MoonDLC] Warning: Shader program not loaded, cannot use: " + this.id_4487);
            return null;
        } else {
            return RenderSystem.setShader(this.id_4487);
        }
    }
}
