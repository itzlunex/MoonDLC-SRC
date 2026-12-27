package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10149;
import net.minecraft.class_10156;
import net.minecraft.class_284;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5944;
import net.minecraft.class_10151.class_10152;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public class Cls_733 {
    private static final List<Runnable> id_9785 = new java.util.ArrayList<>();
    protected class_5944 id_8250;
    protected class_10156 id_10025;

    public Cls_733(class_2960 var1, class_293 var2) {
        this.id_10025 = new class_10156(var1.method_45138("core/"), var2, class_10149.field_53930);
        id_9785.add(this::id_10711);
    }

    public static void id_7020() {
        id_9785.forEach(Runnable::run);
    }

    public void Cls_756(class_5944 var1) {
    }

    public class_10156 id_0003() {
        return this.id_10025;
    }

    private static String[] hdk90386rs(String var0) {
        return var0.split("\u0006\u001d", -1);
    }

    protected void id_3644() {
    }

    public Cls_668 id_10712() {
        return new Cls_668(this);
    }

    private void id_10711() {
        try {
            this.id_8250 = class_310.method_1551().method_62887().method_64062(this.id_10025);
            this.id_3644();
        } catch (class_10152 var2) {
            throw new RuntimeException("Failed to initialize shader program", var2);
        }
    }

    public class_284 id_1958(String var1) {
        if (this.id_8250 == null) {
            try {
                this.id_8250 = class_310.method_1551().method_62887().method_64062(this.id_10025);
                if (this.id_8250 != null) {
                    this.id_3644();
                }
            } catch (Exception var3) {
            }
        }

        if (this.id_8250 == null) {
            return null;
        }

        Map var2 = ((ShaderProgramAccessor)this.id_8250).getUniformsByName();
        return var2 != null ? (class_284)var2.get(var1) : null;
    }

    public class_5944 id_0986() {
        class_5944 program = RenderSystem.setShader(this.id_10025);
        // Look the uniforms up on first use and again after a resource reload creates a new program;
        // without this every uniform stays null and the shader runs with its JSON defaults.
        if (program != null && program != this.id_8250) {
            this.id_8250 = program;
            this.id_3644();
        }
        return program;
    }
}
