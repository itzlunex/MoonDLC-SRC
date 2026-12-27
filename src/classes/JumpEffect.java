package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import org.joml.Matrix4f;

/** A wave of highlighted blocks that spreads outwards from the block that was jumped off. */
public class JumpEffect {
    /** How many blocks behind the front of the wave stay visible. */
    private static final float TRAIL = 3.5F;
    private static final float FILL_ALPHA = 0.3F;
    private static final float LINE_ALPHA = 0.85F;

    private final JumpEffectModule owner;
    private final long startTime;
    private final float radius;
    private final float duration;
    private final List<Surface> surfaces;

    private record Surface(int x, double y, int z, float distance) {
    }

    public JumpEffect(JumpEffectModule owner, World world, BlockPos ground, float radius, float duration) {
        this.owner = owner;
        this.startTime = System.currentTimeMillis();
        this.radius = radius;
        this.duration = duration;
        this.surfaces = findSurfaces(world, ground, radius);
    }

    public boolean isExpired() {
        return System.currentTimeMillis() - this.startTime >= this.duration;
    }

    private static List<Surface> findSurfaces(World world, BlockPos ground, float radius) {
        int range = MathHelper.ceil(radius);
        List<Surface> surfaces = new ArrayList<>();
        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int x = ground.getX() - range; x <= ground.getX() + range; x++) {
            for (int z = ground.getZ() - range; z <= ground.getZ() + range; z++) {
                float distance = MathHelper.sqrt(MathHelper.square(x - ground.getX()) + MathHelper.square(z - ground.getZ()));
                if (distance > radius + 0.5F) {
                    continue;
                }

                // Skip columns that keep going up, those are walls.
                if (!shapeAt(world, pos.set(x, ground.getY() + 2, z)).isEmpty()) {
                    continue;
                }

                for (int y = ground.getY() + 1; y >= ground.getY() - 2; y--) {
                    VoxelShape shape = shapeAt(world, pos.set(x, y, z));
                    if (!shape.isEmpty()) {
                        surfaces.add(new Surface(x, y + shape.getMax(Axis.Y), z, distance));
                        break;
                    }
                }
            }
        }

        return surfaces;
    }

    private static VoxelShape shapeAt(World world, BlockPos pos) {
        return world.getBlockState(pos).getCollisionShape(world, pos);
    }

    public void render(Render3DEvent event) {
        float progress = (System.currentTimeMillis() - this.startTime) / this.duration;
        if (progress < 0.0F || progress >= 1.0F) {
            return;
        }

        // Runs past the radius so the outermost blocks fade out as well.
        float front = progress * (this.radius + 0.5F + TRAIL);
        Vec3d camera = MinecraftClient.getInstance().gameRenderer.getCamera().getPos();
        Matrix4f matrix = event.getMatrices().peek().getPositionMatrix();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        this.draw(matrix, camera, front, DrawMode.QUADS, FILL_ALPHA);
        this.draw(matrix, camera, front, DrawMode.DEBUG_LINES, LINE_ALPHA);
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void draw(Matrix4f matrix, Vec3d camera, float front, DrawMode mode, float opacity) {
        BufferBuilder buffer = Tessellator.getInstance().begin(mode, VertexFormats.POSITION_COLOR);
        for (Surface surface : this.surfaces) {
            float behind = front - surface.distance;
            if (behind <= 0.0F || behind >= TRAIL) {
                continue;
            }

            // Quick fade in when the wave arrives, slow fade out after it has passed.
            float strength = Math.min(behind / 0.3F, 1.0F) * (1.0F - behind / TRAIL);
            int color = this.owner.getColorAt(Math.round(surface.distance * 40.0F));
            int argb = Math.round((color >>> 24) * opacity * strength) << 24 | color & 0xFFFFFF;
            float x1 = (float)(surface.x - camera.x);
            float y = (float)(surface.y + 0.01 - camera.y);
            float z1 = (float)(surface.z - camera.z);
            float x2 = x1 + 1.0F;
            float z2 = z1 + 1.0F;
            if (mode == DrawMode.QUADS) {
                buffer.vertex(matrix, x1, y, z1).color(argb);
                buffer.vertex(matrix, x1, y, z2).color(argb);
                buffer.vertex(matrix, x2, y, z2).color(argb);
                buffer.vertex(matrix, x2, y, z1).color(argb);
            } else {
                line(buffer, matrix, x1, y, z1, x1, z2, argb);
                line(buffer, matrix, x1, y, z2, x2, z2, argb);
                line(buffer, matrix, x2, y, z2, x2, z1, argb);
                line(buffer, matrix, x2, y, z1, x1, z1, argb);
            }
        }

        BuiltBuffer built = buffer.endNullable();
        if (built != null) {
            BufferRenderer.drawWithGlobalProgram(built);
        }
    }

    private static void line(BufferBuilder buffer, Matrix4f matrix, float x1, float y, float z1, float x2, float z2, int argb) {
        buffer.vertex(matrix, x1, y, z1).color(argb);
        buffer.vertex(matrix, x2, y, z2).color(argb);
    }
}
