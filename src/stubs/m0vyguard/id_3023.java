package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_9801;
import org.joml.Matrix4f;

public class id_3023 {
    public final JumpEffectModule owner;
    public final class_2338 pos;
    public final long time;

    public id_3023(JumpEffectModule owner, class_2338 pos, long time) {
        this.owner = owner;
        this.pos = pos;
        this.time = time;
    }

    public boolean id_11706() {
        return System.currentTimeMillis() - this.time > 2000L;
    }

    public void id_11707(Cls_657 event) {
        if (event == null || this.pos == null) {
            return;
        }
        float progress = (System.currentTimeMillis() - this.time) / 2000.0F;
        if (progress < 0.0F || progress >= 1.0F) {
            return;
        }

        class_310 mc = class_310.method_1551();
        if (mc == null || mc.field_1773 == null || mc.field_1773.method_19418() == null) {
            return;
        }

        class_243 cam = mc.field_1773.method_19418().method_19326();
        float ease = 1.0F - (1.0F - progress) * (1.0F - progress);
        float alpha = (1.0F - progress) * 0.75F;
        float expand = ease * 0.45F;

        Cls_349 themeColor = Cls_312.AutoToolModule();
        int r = themeColor != null ? (int) themeColor.id_0349() : 140;
        int g = themeColor != null ? (int) themeColor.id_0325() : 200;
        int b = themeColor != null ? (int) themeColor.id_0352() : 255;
        int fillA = Math.max(0, Math.min(255, (int) (alpha * 90.0F)));
        int lineA = Math.max(0, Math.min(255, (int) (alpha * 255.0F)));

        double x1 = this.pos.method_10263() - expand - cam.field_1352;
        double y = this.pos.method_10264() + 1.01 + ease * 0.15 - cam.field_1351;
        double z1 = this.pos.method_10260() - expand - cam.field_1350;
        double x2 = this.pos.method_10263() + 1.0 + expand - cam.field_1352;
        double z2 = this.pos.method_10260() + 1.0 + expand - cam.field_1350;

        class_4587 matrices = event.id_0335();
        Matrix4f mat = matrices.method_23760().method_23761();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53876);

        class_287 fill = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        fill.method_22918(mat, (float) x1, (float) y, (float) z1).method_1336(r, g, b, fillA);
        fill.method_22918(mat, (float) x2, (float) y, (float) z1).method_1336(r, g, b, fillA);
        fill.method_22918(mat, (float) x2, (float) y, (float) z2).method_1336(r, g, b, fillA);
        fill.method_22918(mat, (float) x1, (float) y, (float) z2).method_1336(r, g, b, fillA);
        class_9801 builtFill = fill.method_60794();
        if (builtFill != null) {
            class_286.method_43433(builtFill);
        }

        RenderSystem.lineWidth(2.0F);
        class_287 lines = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
        lines.method_22918(mat, (float) x1, (float) y, (float) z1).method_1336(r, g, b, lineA);
        lines.method_22918(mat, (float) x2, (float) y, (float) z1).method_1336(r, g, b, lineA);
        lines.method_22918(mat, (float) x2, (float) y, (float) z1).method_1336(r, g, b, lineA);
        lines.method_22918(mat, (float) x2, (float) y, (float) z2).method_1336(r, g, b, lineA);
        lines.method_22918(mat, (float) x2, (float) y, (float) z2).method_1336(r, g, b, lineA);
        lines.method_22918(mat, (float) x1, (float) y, (float) z2).method_1336(r, g, b, lineA);
        lines.method_22918(mat, (float) x1, (float) y, (float) z2).method_1336(r, g, b, lineA);
        lines.method_22918(mat, (float) x1, (float) y, (float) z1).method_1336(r, g, b, lineA);
        class_9801 builtLines = lines.method_60794();
        if (builtLines != null) {
            class_286.method_43433(builtLines);
        }

        RenderSystem.lineWidth(1.0F);
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
}
