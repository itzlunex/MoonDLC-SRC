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
import net.minecraft.class_4668.class_5942;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public class Cls_603 {
    private static final List<Runnable> id_9380 = new ArrayList<>();
    protected class_5944 id_4357;
    protected class_10156 id_9381;

    public Cls_603(class_2960 var1, class_293 var2) {
        this.id_9381 = new class_10156(var1.method_12832().startsWith("core/") ? var1 : var1.method_45138("core/"), var2, class_10149.field_53930);
        id_9380.add(this::id_4975);
    }

    public static void id_9382() {
        id_9380.forEach(Runnable::run);
    }

    public class_5944 id_2890() {
        return RenderSystem.setShader(this.id_9381);
    }

    public class_5942 id_9383() {
        return new class_5942(this.id_9381);
    }

    protected void id_9384() {
    }

    public class_284 id_2891(String var1) {
        if (this.id_4357 == null) {
            try {
                this.id_4357 = class_310.method_1551().method_62887().method_64062(this.id_9381);
                if (this.id_4357 != null) {
                    this.id_9384();
                }
            } catch (Exception var3) {
            }
        }

        if (this.id_4357 == null) {
            return null;
        }

        Map var2 = ((ShaderProgramAccessor)this.id_4357).getUniformsByName();
        return var2 != null ? (class_284)var2.get(var1) : null;
    }

    private void id_4975() {
        try {
            this.id_4357 = class_310.method_1551().method_62887().method_64062(this.id_9381);
            this.id_9384();
        } catch (class_10152 var2) {
            throw new RuntimeException("Failed to initialize shader program", var2);
        }
    }
}
