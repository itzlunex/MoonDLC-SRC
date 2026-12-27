package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public class TargetEspGhosts extends TargetEspRenderer {
    private final List<GhostTrail> ghostTrails = new ArrayList<>();
    private float rot = 0.0F;
    private long lastTime = 0L;
    private Entity entity = null;
    private LivingEntity entity2 = null;

    @Override
    public void updateTarget() {
        this.rememberTarget();
        if (this.getEntity3() == null) {
            this.ghostTrails.clear();
            this.entity2 = null;
        } else {
            if (this.getEntity3() != this.entity2) {
                this.entity2 = this.getEntity3();
                this.rebuildTrails();
                this.entity = this.entity2;
            } else if (this.ghostTrails.size() != (int)TargetEspModule.getInstance().getCrystalV2Count().getValue()) {
                this.rebuildTrails();
            }
        }
    }

    @Override
    public void render(Render3DEvent event) {
        if (this.getEntity3() != null && !(this.getTimedAnimation() <= 0.0F)) {
            LivingEntity target = this.getEntity3();
            if (this.ghostTrails.isEmpty() || target != this.entity2) {
                this.rebuildTrails();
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
            this.rot = (this.rot + 0.7F * targetEspModule.getCrystalSpeed().getValue()) % 360.0F;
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

            for (int i = 0; i < this.ghostTrails.size(); i++) {
                GhostTrail ghostTrails = (GhostTrail)this.ghostTrails.get(i);
                float y = (float)Math.sin(System.currentTimeMillis() / 350.0 + i * 0.7) * 0.06F;
                float x2 = (float)Math.cos(System.currentTimeMillis() / 500.0 + i * 0.5) * 0.03F;
                matrices.push();
                matrices.translate(x2, y, x2 * 0.5F);
                ghostTrails.drawCamera(matrices, a, color, alpha, camera, this.rot, scale);
                matrices.pop();
            }

            matrices.pop();
            RenderSystem.enableDepthTest();
        }
    }

    private void rebuildTrails() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.ghostTrails.clear();
        Random random = new Random();
        int crystalV2Count = (int)TargetEspModule.getInstance().getCrystalV2Count().getValue();

        for (int index = 0; index < crystalV2Count; index++) {
            float var4 = random.nextFloat() * 360.0F;
            float y = 0.4F + random.nextFloat() * 1.6F;
            float var6 = 0.4F + random.nextFloat() * 0.35F;
            float x = (float)Math.cos(Math.toRadians(var4)) * var6;
            float z = (float)Math.sin(Math.toRadians(var4)) * var6;
            x += (random.nextFloat() - 0.5F) * 0.15F;
            z += (random.nextFloat() - 0.5F) * 0.15F;
            this.ghostTrails.add(new GhostTrail(new Vec3d(x, y, z), index));
        }

        this.lastTime = System.currentTimeMillis();
    }

    private Color computeColor(LivingEntity target) {
        Color color2 = TargetEspModule.getInstance().getPrimaryColor();
        if (target.hurtTime > 0) {
            Color color = new Color(
                255, 50, 50, 255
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
