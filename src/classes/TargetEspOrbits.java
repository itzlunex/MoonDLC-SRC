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

public class TargetEspOrbits extends TargetEspRenderer {
    private final List<OrbitTrail> orbitTrails = new ArrayList<>();
    private float id_3818 = 0.0F;
    private LivingEntity target = null;
    private static final Identifier GLOW_TEXTURE = Identifier.of("moondlc", "textures/images/particles/glow.png");

    @Override
    public void updateTarget() {
        this.rememberTarget();
        if (this.getEntity3() == null) {
            this.orbitTrails.clear();
            this.target = null;
        } else {
            if (this.getEntity3() != this.target) {
                this.target = this.getEntity3();
                this.rebuildTrails(this.target);
            }
        }
    }

    @Override
    public void render(Render3DEvent event) {
        if (this.getEntity3() != null && !(this.getTimedAnimation() <= 0.0F)) {
            LivingEntity target = this.getEntity3();
            if (this.orbitTrails.isEmpty() || target != this.target) {
                this.rebuildTrails(target);
                this.target = target;
            }

            MatrixStack matrices = event.getMatrices();
            float a = this.getTimedAnimation();
            TargetEspModule targetEspModule = TargetEspModule.getInstance();
            float b = targetEspModule.getCrystalSpeed().getValue();
            RenderSystem.disableDepthTest();
            Vec3d position = this.computePosition(target);
            position = position.subtract(mc.gameRenderer.getCamera().getPos());
            this.id_3818 = (this.id_3818 + 0.5F * b) % 360.0F;
            matrices.push();
            matrices.translate(position.x, position.y, position.z);
            float angle = this.getAngle(event.getTickDelta());
            float x = targetEspModule.getCrystalScale().getValue() * angle;
            matrices.scale(x, x, x);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(this.id_3818));
            Camera camera = mc.gameRenderer.getCamera();
            int color = this.computeColor(target).getRGB();

            for (OrbitTrail orbitTrail : this.orbitTrails) {
                orbitTrail.drawCamera(matrices, a, color, camera, b);
            }

            matrices.pop();
            RenderSystem.enableDepthTest();
        }
    }

    private void rebuildTrails(LivingEntity target) {
        this.orbitTrails.clear();
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        0.0,
                        0.85,
                        0.8
                    ),
                    new Vec3d(-49.0, 0.0, 40.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        0.2,
                        0.85,
                        -0.675
                    ),
                    new Vec3d(35.0, 0.0, -30.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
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
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        -0.74,
                        1.05,
                        0.4
                    ),
                    new Vec3d(-25.0, 0.0, -30.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        0.74,
                        0.95,
                        -0.4
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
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
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        0.0,
                        1.35,
                        -0.6
                    ),
                    new Vec3d(45.0, 0.0, 0.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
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
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        -0.7,
                        1.35,
                        -0.3
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        -0.3,
                        1.35,
                        0.55
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        -0.5,
                        0.7,
                        0.7
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        0.5,
                        0.7,
                        0.7
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        -0.7, 0.75, 0.0
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
        this.orbitTrails
            .add(
                new OrbitTrail(
                    this,
                    target,
                    new Vec3d(
                        -0.2,
                        0.65,
                        -0.7
                    ),
                    new Vec3d(0.0, 0.0, 0.0)
                )
            );
    }

    private Color computeColor(LivingEntity target) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            Color color2 = TargetEspModule.getInstance().getPrimaryColor();
            if (target.hurtTime > 0) {
                Color color = new Color(
                    255,
                    50,
                    50,
                    255
                );
                float var4 = target.hurtTime / 10.0F;
                int var5 = (int)(color.getRed() * var4 + color2.getRed() * (1.0F - var4));
                int var6 = (int)(color.getGreen() * var4 + color2.getGreen() * (1.0F - var4));
                int var7 = (int)(color.getBlue() * var4 + color2.getBlue() * (1.0F - var4));
                return new Color(var5, var6, var7, 255);
            } else {
                return color2;
            }
        }
    }

    private int id_3842(int var1, int var2) {
        return Math.max(0, Math.min(255, var2)) << 24 | var1 & 16777215;
    }
}
