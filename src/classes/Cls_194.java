package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public class Cls_194 extends Cls_493 {
    private final List<id_3831> id_3817 = new ArrayList<>();
    private float id_3818 = 0.0F;
    private LivingEntity id_3819 = null;
    private static final Identifier id_3820 = Identifier.of("moondlc", "textures/images/particles/glow.png");

    private static int id_3823(int var0, int var1) {
        return Math.min(var0, var1);
    }

    private static int id_1145(int var0, int var1) {
        return Math.max(var0, var1);
    }

    @Override
    public void id_0448() {
        this.id_3804();
        if (this.id_1493() == null) {
            this.id_3817.clear();
            this.id_3819 = null;
        } else {
            if (this.id_1493() != this.id_3819) {
                this.id_3819 = this.id_1493();
                this.id_3829(this.id_3819);
            }
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_1493() != null && !(this.id_1494() <= 0.0F)) {
            LivingEntity var2 = this.id_1493();
            if (this.id_3817.isEmpty() || var2 != this.id_3819) {
                this.id_3829(var2);
                this.id_3819 = var2;
            }

            MatrixStack var3 = var1.id_0335();
            float var4 = this.id_1494();
            TargetEspModule var5 = TargetEspModule.Cls_479();
            float var6 = var5.id_2508().id_0175();
            RenderSystem.disableDepthTest();
            Vec3d var7 = this.id_1500(var2);
            var7 = var7.subtract(mc.gameRenderer.getCamera().getPos());
            this.id_3818 = (this.id_3818 + 0.5F * var6) % 360.0F;
            var3.push();
            var3.translate(var7.x, var7.y, var7.z);
            float var8 = this.id_1501(var1.id_0333());
            float var9 = var5.id_1940().id_0175() * var8;
            var3.scale(var9, var9, var9);
            var3.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(this.id_3818));
            Camera var10 = mc.gameRenderer.getCamera();
            int var11 = this.id_3830(var2).getRGB();

            for (id_3831 var13 : this.id_3817) {
                var13.id_3832(var3, var4, var11, var10, var6);
            }

            var3.pop();
            RenderSystem.enableDepthTest();
        }
    }

    private static int id_3833(Color var0) {
        return var0.getGreen();
    }

    private void id_3829(LivingEntity var1) {
        this.id_3817.clear();
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        0.0,
                        0.85,
                        0.8
                    ),
                    new Vec3d(-49.0, 0.0, 40.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        0.2,
                        0.85,
                        -0.675
                    ),
                    new Vec3d(35.0, 0.0, -30.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        0.6,
                        1.35,
                        0.6
                    ),
                    new Vec3d(
                        -30.0,
                        0.0,
                        35.0
                    )
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        -0.74,
                        1.05,
                        0.4
                    ),
                    new Vec3d(-25.0, 0.0, -30.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        0.74,
                        0.95,
                        -0.4
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        -0.475,
                        0.85,
                        -0.375
                    ),
                    new Vec3d(
                        30.0,
                        0.0,
                        -25.0
                    )
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        0.0,
                        1.35,
                        -0.6
                    ),
                    new Vec3d(45.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        0.85,
                        0.7,
                        0.1
                    ),
                    new Vec3d(
                        -30.0,
                        0.0,
                        30.0
                    )
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        -0.7,
                        1.35,
                        -0.3
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        -0.3,
                        1.35,
                        0.55
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        -0.5,
                        0.7,
                        0.7
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        0.5,
                        0.7,
                        0.7
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        -0.7, 0.75, 0.0
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.id_3817
            .add(
                new id_3831(
                    this,
                    var1,
                    new Vec3d(
                        -0.2,
                        0.65,
                        -0.7
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
    }

    private Color id_3830(LivingEntity var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            Color var2 = TargetEspModule.Cls_479().id_1505();
            if (var1.hurtTime > 0) {
                Color var3 = new Color(
                    255,
                    50,
                    id_3838(-1514695075) ^ -1167463017,
                    255
                );
                float var4 = var1.hurtTime / 10.0F;
                int var5 = (int)(var3.getRed() * var4 + id_3839(var2) * (1.0F - var4));
                int var6 = (int)(id_3840(var3) * var4 + id_3833(var2) * (1.0F - var4));
                int var7 = (int)(id_3841(var3) * var4 + var2.getBlue() * (1.0F - var4));
                return new Color(var5, var6, var7, 255);
            } else {
                return var2;
            }
        }
    }

    private int id_3842(int var1, int var2) {
        return id_1145(0, id_3823(255, var2)) << (24) | var1 & 16777215;
    }

    private static int id_3838(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_3839(Color var0) {
        return var0.getRed();
    }

    private static int id_3840(Color var0) {
        return var0.getGreen();
    }

    private static int id_3841(Color var0) {
        return var0.getBlue();
    }

    private static String[] id_3825(String var0) {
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
