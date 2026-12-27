package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public class Cls_795 extends Cls_493 {
    private final List<id_1090> id_10250 = new ArrayList<>();
    private float id_7650 = 0.0F;
    private long id_11318 = 0L;
    private Entity id_4955 = null;
    private LivingEntity id_11319 = null;

    private static boolean OutlinesModule() {
        return Cls_834.id_0021();
    }

    private Color id_0913(LivingEntity var1) {
        Color var2 = TargetEspModule.Cls_479().id_1505();
        if (var1.hurtTime > 0) {
            Color var3 = new Color(255, 50, 50, 255);
            float var4 = var1.hurtTime / 10.0F;
            int var5 = (int)(var3.getRed() * var4 + var2.getRed() * (1.0F - var4));
            int var6 = (int)(var3.getGreen() * var4 + var2.getGreen() * (1.0F - var4));
            int var7 = (int)(var3.getBlue() * var4 + var2.getBlue() * (1.0F - var4));
            return new Color(var5, var6, var7, 255);
        } else {
            return var2;
        }
    }

    @Override
    public void id_0448() {
        this.id_3804();
        if (this.id_1493() == null) {
            this.id_10250.clear();
            this.id_11319 = null;
        } else {
            if (this.id_1493() != this.id_11319) {
                this.id_11319 = this.id_1493();
                this.id_11321(this.id_11319);
                this.id_4955 = this.id_11319;
            }
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_1493() != null && !(this.id_1494() <= 0.0F)) {
            LivingEntity var2 = this.id_1493();
            if (this.id_10250.isEmpty() || var2 != this.id_11319) {
                this.id_11321(var2);
                this.id_11319 = var2;
            }

            MatrixStack var3 = var1.id_0335();
            float var4 = this.id_1494();
            float var5 = mc.getRenderTickCounter().getTickDelta(false);
            float var6 = MathHelper.clamp((var2.hurtTime - var5) / 20.0F, 0.0F, 1.0F);
            RenderSystem.enableDepthTest();
            Vec3d var7 = this.id_1500(var2);
            var7 = var7.subtract(mc.gameRenderer.getCamera().getPos());
            TargetEspModule var8 = TargetEspModule.Cls_479();
            this.id_7650 = (this.id_7650 + 0.5F * var8.id_2508().id_0175()) % 360.0F;
            float var9 = MathHelper.clamp(var6, 0.0F, 1.0F);
            var9 *= var9;
            long var10 = System.currentTimeMillis() - this.id_11318;
            var3.push();
            var3.translate(var7.x, var7.y, var7.z);
            float var12 = this.id_1501(var1.id_0333());
            float var13 = var8.id_1940().id_0175() * var12;
            var3.scale(var13, var13, var13);
            var3.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(this.id_7650));
            Camera var14 = mc.gameRenderer.getCamera();
            int var15 = this.id_0913(var2).getRGB();

            for (id_1090 var17 : this.id_10250) {
                var17.id_11322(var3, var4, var15, var9, var14, this.id_7650, var10);
            }

            var3.pop();
            RenderSystem.enableDepthTest();
        }
    }

    private void id_11321(Entity var1) {
        if (!OutlinesModule()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_10250.clear();
        int var2 = 0;
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        0.6,
                        1.2,
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        -0.6,
                        1.2,
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        0.0,
                        1.2,
                        0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        0.0,
                        1.2,
                        -0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        0.68, 1.75, 0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        -0.68,
                        1.75,
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        0.2,
                        1.75,
                        0.68
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        -0.2,
                        1.75,
                        0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        0.0,
                        1.75,
                        -0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        0.68,
                        0.65,
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        -0.68,
                        0.65,
                        -0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        0.2,
                        0.65,
                        -0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        -0.2,
                        0.65,
                        -0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new Vec3d(
                        0.0,
                        0.65,
                        0.72
                    ),
                    var2++
                )
            );
        this.id_11318 = System.currentTimeMillis();
    }

    private static String[] id_11325(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
