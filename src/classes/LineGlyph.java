package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.Vec3d;

public final class LineGlyph {
    public final List list;
    private final Animation animation;
    private int[] values;
    private int id_6423;
    private int id_8555;
    private int id_7898;
    private boolean id_5466;
    public final LineGlyphsModule lineGlyphsModule;

    public LineGlyph(LineGlyphsModule lineGlyphsModule, int[] values, int var3) {
        this.lineGlyphsModule = lineGlyphsModule;
        this.list = new ArrayList();
        this.animation = new Animation(600L, 0.0F, Easing.SINE_OUT);
        this.list.add(values);
        this.values = lineGlyphsModule.id_7771();
        this.id_6423 = var3;
        this.animation.setValue(0.0F);
    }

    public boolean isFinished() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return this.id_6423 == 0 && this.animation.getValue() < 0.01 && this.animation.isFinished();
    }

    public List id_7788(float tickDelta) {
        ArrayList list = new ArrayList();

        for (int i = 0; i < this.list.size(); i++) {
            int[] list2 = (int[])this.list.get(i);
            double x = list2[0];
            double y = list2[1];
            double z = list2[2];
            if (i == this.list.size() - 1 && this.list.size() >= 2) {
                int[] list3 = (int[])this.list.get(i - 1);
                float var12 = this.id_7898 > 0 ? Math.max(0.0F, Math.min(1.0F, 1.0F - (float)this.id_8555 / this.id_7898)) : 1.0F;
                var12 = Math.max(var12, tickDelta);
                x = this.lerp((double)list3[0], x, var12);
                y = this.lerp(list3[1], y, var12);
                z = this.lerp(list3[2], z, var12);
            }

            list.add(new Vec3d(x, y, z));
        }

        return list;
    }

    public float getAnimation() {
        return this.animation.getValue();
    }

    public void Cls_073() {
        this.animation.animateTo(this.id_5466 ? 0.0F : 1.0F);
        if (this.id_6423 == 0) {
            if (!this.id_5466) {
                this.id_5466 = true;
                this.animation.setDuration(400L);
                this.animation.setEasing(Easing.SINE_IN);
            }
        } else if (this.id_8555 > 0) {
            this.id_8555 = this.id_8555 - (this.lineGlyphsModule.slowSpeed.isEnabled() ? 1 : 2);
            if (this.id_8555 < 0) {
                this.id_8555 = 0;
            }
        } else {
            this.values = this.lineGlyphsModule.id_7791(this.values);
            this.id_7898 = this.id_8555 = this.lineGlyphsModule.random.nextInt(0, 3);
            this.list.add(this.lineGlyphsModule.id_1664((int[])this.list.getLast(), this.values, Math.max(1, this.id_8555)));
            this.id_6423--;
        }
    }

    private double lerp(double var1, double x, float var5) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return var1 + (x - var1) * var5;
        }
    }
}
