package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;

public final class BoxOutlineRenderer {
    private BoxOutlineRenderer() {}

    public static void drawBox(MatrixStack ms, Object a, Box box, Object b) {
        if (!(a instanceof BufferBuilder buf) || !(b instanceof ClientColor color) || box == null) {
            return;
        }
        Matrix4f mat = ms.peek().getPositionMatrix();
        int r = (int) color.getRed();
        int g = (int) color.getGreen();
        int bl = (int) color.getBlue();
        int al = (int) color.getAlpha();

        float x1 = (float) box.minX;
        float y1 = (float) box.minY;
        float z1 = (float) box.minZ;
        float x2 = (float) box.maxX;
        float y2 = (float) box.maxY;
        float z2 = (float) box.maxZ;

        // Bottom
        buf.vertex(mat, x1, y1, z1).color(r, g, bl, al);
        buf.vertex(mat, x2, y1, z1).color(r, g, bl, al);
        buf.vertex(mat, x2, y1, z2).color(r, g, bl, al);
        buf.vertex(mat, x1, y1, z2).color(r, g, bl, al);
        // Top
        buf.vertex(mat, x1, y2, z1).color(r, g, bl, al);
        buf.vertex(mat, x1, y2, z2).color(r, g, bl, al);
        buf.vertex(mat, x2, y2, z2).color(r, g, bl, al);
        buf.vertex(mat, x2, y2, z1).color(r, g, bl, al);
        // North
        buf.vertex(mat, x1, y1, z1).color(r, g, bl, al);
        buf.vertex(mat, x1, y2, z1).color(r, g, bl, al);
        buf.vertex(mat, x2, y2, z1).color(r, g, bl, al);
        buf.vertex(mat, x2, y1, z1).color(r, g, bl, al);
        // South
        buf.vertex(mat, x1, y1, z2).color(r, g, bl, al);
        buf.vertex(mat, x2, y1, z2).color(r, g, bl, al);
        buf.vertex(mat, x2, y2, z2).color(r, g, bl, al);
        buf.vertex(mat, x1, y2, z2).color(r, g, bl, al);
        // West
        buf.vertex(mat, x1, y1, z1).color(r, g, bl, al);
        buf.vertex(mat, x1, y1, z2).color(r, g, bl, al);
        buf.vertex(mat, x1, y2, z2).color(r, g, bl, al);
        buf.vertex(mat, x1, y2, z1).color(r, g, bl, al);
        // East
        buf.vertex(mat, x2, y1, z1).color(r, g, bl, al);
        buf.vertex(mat, x2, y2, z1).color(r, g, bl, al);
        buf.vertex(mat, x2, y2, z2).color(r, g, bl, al);
        buf.vertex(mat, x2, y1, z2).color(r, g, bl, al);
    }

    public static void drawOutline(MatrixStack ms, Object a, Box box, Object b) {
        if (!(a instanceof BufferBuilder buf) || !(b instanceof ClientColor color) || box == null) {
            return;
        }
        Matrix4f mat = ms.peek().getPositionMatrix();
        int r = (int) color.getRed();
        int g = (int) color.getGreen();
        int bl = (int) color.getBlue();
        int al = (int) color.getAlpha();

        float x1 = (float) box.minX;
        float y1 = (float) box.minY;
        float z1 = (float) box.minZ;
        float x2 = (float) box.maxX;
        float y2 = (float) box.maxY;
        float z2 = (float) box.maxZ;

        // Bottom 4 edges
        line(buf, mat, x1, y1, z1, x2, y1, z1, r, g, bl, al);
        line(buf, mat, x2, y1, z1, x2, y1, z2, r, g, bl, al);
        line(buf, mat, x2, y1, z2, x1, y1, z2, r, g, bl, al);
        line(buf, mat, x1, y1, z2, x1, y1, z1, r, g, bl, al);
        // Top 4 edges
        line(buf, mat, x1, y2, z1, x2, y2, z1, r, g, bl, al);
        line(buf, mat, x2, y2, z1, x2, y2, z2, r, g, bl, al);
        line(buf, mat, x2, y2, z2, x1, y2, z2, r, g, bl, al);
        line(buf, mat, x1, y2, z2, x1, y2, z1, r, g, bl, al);
        // Vertical 4 edges
        line(buf, mat, x1, y1, z1, x1, y2, z1, r, g, bl, al);
        line(buf, mat, x2, y1, z1, x2, y2, z1, r, g, bl, al);
        line(buf, mat, x2, y1, z2, x2, y2, z2, r, g, bl, al);
        line(buf, mat, x1, y1, z2, x1, y2, z2, r, g, bl, al);
    }

    public static void addLine(MatrixStack ms, Object bufObj, Object pos1Obj, Object pos2Obj, ClientColor color) {
        if (!(bufObj instanceof BufferBuilder buf) || !(pos1Obj instanceof Vec3d p1) || !(pos2Obj instanceof Vec3d p2) || color == null) {
            return;
        }
        Matrix4f mat = ms.peek().getPositionMatrix();
        int r = (int) color.getRed();
        int g = (int) color.getGreen();
        int bl = (int) color.getBlue();
        int al = (int) color.getAlpha();

        float dx = (float) (p2.x - p1.x);
        float dy = (float) (p2.y - p1.y);
        float dz = (float) (p2.z - p1.z);
        float len = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        float nx = len > 1.0E-4F ? dx / len : 0.0F;
        float ny = len > 1.0E-4F ? dy / len : 1.0F;
        float nz = len > 1.0E-4F ? dz / len : 0.0F;

        buf.vertex(mat, (float) p1.x, (float) p1.y, (float) p1.z)
            .color(r, g, bl, al)
            .normal(nx, ny, nz);
        buf.vertex(mat, (float) p2.x, (float) p2.y, (float) p2.z)
            .color(r, g, bl, al)
            .normal(nx, ny, nz);
    }

    private static void line(BufferBuilder buf, Matrix4f mat, float x1, float y1, float z1, float x2, float y2, float z2, int r, int g, int b, int a) {
        buf.vertex(mat, x1, y1, z1).color(r, g, b, a);
        buf.vertex(mat, x2, y2, z2).color(r, g, b, a);
    }
}
