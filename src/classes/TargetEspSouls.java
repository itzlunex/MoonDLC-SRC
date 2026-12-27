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

public class TargetEspSouls extends TargetEspRenderer {
    private final List<SoulTrail> soulTrails = new ArrayList<>();
    private float rot = 0.0F;
    private long lastTime = 0L;
    private Entity entity = null;
    private LivingEntity entity2 = null;

    private Color computeColor(LivingEntity target) {
        Color color2 = TargetEspModule.getInstance().getPrimaryColor();
        if (target.hurtTime > 0) {
            Color color = new Color(255, 50, 50, 255);
            float var4 = target.hurtTime / 10.0F;
            int var5 = (int)(color.getRed() * var4 + color2.getRed() * (1.0F - var4));
            int var6 = (int)(color.getGreen() * var4 + color2.getGreen() * (1.0F - var4));
            int var7 = (int)(color.getBlue() * var4 + color2.getBlue() * (1.0F - var4));
            return new Color(var5, var6, var7, 255);
        } else {
            return color2;
        }
    }

    @Override
    public void updateTarget() {
        this.rememberTarget();
        if (this.getEntity3() == null) {
            this.soulTrails.clear();
            this.entity2 = null;
        } else {
            if (this.getEntity3() != this.entity2) {
                this.entity2 = this.getEntity3();
                this.rebuildTrails(this.entity2);
                this.entity = this.entity2;
            }
        }
    }

    @Override
    public void render(Render3DEvent event) {
        if (this.getEntity3() != null && !(this.getTimedAnimation() <= 0.0F)) {
            LivingEntity target = this.getEntity3();
            if (this.soulTrails.isEmpty() || target != this.entity2) {
                this.rebuildTrails(target);
                this.entity2 = target;
            }

            MatrixStack matrices = event.getMatrices();
            float a = this.getTimedAnimation();
            float tickDelta = mc.getRenderTickCounter().getTickDelta(false);
            float value = MathHelper.clamp((target.hurtTime - tickDelta) / 20.0F, 0.0F, 1.0F);
            RenderSystem.enableDepthTest();
            Vec3d position = this.computePosition(target);
            position = position.subtract(mc.gameRenderer.getCamera().getPos());
            TargetEspModule targetEspModule = TargetEspModule.getInstance();
            this.rot = (this.rot + 0.5F * targetEspModule.getCrystalSpeed().getValue()) % 360.0F;
            float alpha = MathHelper.clamp(value, 0.0F, 1.0F);
            alpha *= alpha;
            long scale = System.currentTimeMillis() - this.lastTime;
            matrices.push();
            matrices.translate(position.x, position.y, position.z);
            float angle = this.getAngle(event.getTickDelta());
            float x = targetEspModule.getCrystalScale().getValue() * angle;
            matrices.scale(x, x, x);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(this.rot));
            Camera camera = mc.gameRenderer.getCamera();
            int color = this.computeColor(target).getRGB();

            for (SoulTrail soulTrail : this.soulTrails) {
                soulTrail.drawCamera(matrices, a, color, alpha, camera, this.rot, scale);
            }

            matrices.pop();
            RenderSystem.enableDepthTest();
        }
    }

    private void rebuildTrails(Entity entity2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.soulTrails.clear();
        int var2 = 0;
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        0.6,
                        1.2,
                        0.0
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        -0.6,
                        1.2,
                        0.0
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        0.0,
                        1.2,
                        0.6
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        0.0,
                        1.2,
                        -0.6
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        0.68, 1.75, 0.0
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        -0.68,
                        1.75,
                        0.0
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        0.2,
                        1.75,
                        0.68
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        -0.2,
                        1.75,
                        0.6
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        0.0,
                        1.75,
                        -0.6
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        0.68,
                        0.65,
                        0.0
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        -0.68,
                        0.65,
                        -0.0
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        0.2,
                        0.65,
                        -0.6
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        -0.2,
                        0.65,
                        -0.6
                    ),
                    var2++
                )
            );
        this.soulTrails
            .add(
                new SoulTrail(
                    new Vec3d(
                        0.0,
                        0.65,
                        0.72
                    ),
                    var2++
                )
            );
        this.lastTime = System.currentTimeMillis();
    }
}
