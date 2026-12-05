package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_4587;
import org.joml.Matrix4f;

public final class id_1594 {
    private id_1594() {}

    public static void id_2175(class_4587 ms, Object a, class_238 box, Object b) {
        if (!(a instanceof class_287 buf) || !(b instanceof Cls_349 color) || box == null) {
            return;
        }
        Matrix4f mat = ms.method_23760().method_23761();
        int r = (int) color.id_0349();
        int g = (int) color.id_0325();
        int bl = (int) color.id_0352();
        int al = (int) color.id_0326();

        float x1 = (float) box.field_1323;
        float y1 = (float) box.field_1322;
        float z1 = (float) box.field_1321;
        float x2 = (float) box.field_1320;
        float y2 = (float) box.field_1325;
        float z2 = (float) box.field_1324;

        // Bottom
        buf.method_22918(mat, x1, y1, z1).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y1, z1).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y1, z2).method_1336(r, g, bl, al);
        buf.method_22918(mat, x1, y1, z2).method_1336(r, g, bl, al);
        // Top
        buf.method_22918(mat, x1, y2, z1).method_1336(r, g, bl, al);
        buf.method_22918(mat, x1, y2, z2).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y2, z2).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y2, z1).method_1336(r, g, bl, al);
        // North
        buf.method_22918(mat, x1, y1, z1).method_1336(r, g, bl, al);
        buf.method_22918(mat, x1, y2, z1).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y2, z1).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y1, z1).method_1336(r, g, bl, al);
        // South
        buf.method_22918(mat, x1, y1, z2).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y1, z2).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y2, z2).method_1336(r, g, bl, al);
        buf.method_22918(mat, x1, y2, z2).method_1336(r, g, bl, al);
        // West
        buf.method_22918(mat, x1, y1, z1).method_1336(r, g, bl, al);
        buf.method_22918(mat, x1, y1, z2).method_1336(r, g, bl, al);
        buf.method_22918(mat, x1, y2, z2).method_1336(r, g, bl, al);
        buf.method_22918(mat, x1, y2, z1).method_1336(r, g, bl, al);
        // East
        buf.method_22918(mat, x2, y1, z1).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y2, z1).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y2, z2).method_1336(r, g, bl, al);
        buf.method_22918(mat, x2, y1, z2).method_1336(r, g, bl, al);
    }

    public static void id_2177(class_4587 ms, Object a, class_238 box, Object b) {
        if (!(a instanceof class_287 buf) || !(b instanceof Cls_349 color) || box == null) {
            return;
        }
        Matrix4f mat = ms.method_23760().method_23761();
        int r = (int) color.id_0349();
        int g = (int) color.id_0325();
        int bl = (int) color.id_0352();
        int al = (int) color.id_0326();

        float x1 = (float) box.field_1323;
        float y1 = (float) box.field_1322;
        float z1 = (float) box.field_1321;
        float x2 = (float) box.field_1320;
        float y2 = (float) box.field_1325;
        float z2 = (float) box.field_1324;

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

    public static void id_4624(class_4587 ms, Object bufObj, Object pos1Obj, Object pos2Obj, Cls_349 color) {
        if (!(bufObj instanceof class_287 buf) || !(pos1Obj instanceof class_243 p1) || !(pos2Obj instanceof class_243 p2) || color == null) {
            return;
        }
        Matrix4f mat = ms.method_23760().method_23761();
        int r = (int) color.id_0349();
        int g = (int) color.id_0325();
        int bl = (int) color.id_0352();
        int al = (int) color.id_0326();

        float dx = (float) (p2.field_1352 - p1.field_1352);
        float dy = (float) (p2.field_1351 - p1.field_1351);
        float dz = (float) (p2.field_1350 - p1.field_1350);
        float len = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        float nx = len > 1.0E-4F ? dx / len : 0.0F;
        float ny = len > 1.0E-4F ? dy / len : 1.0F;
        float nz = len > 1.0E-4F ? dz / len : 0.0F;

        buf.method_22918(mat, (float) p1.field_1352, (float) p1.field_1351, (float) p1.field_1350)
            .method_1336(r, g, bl, al)
            .method_22914(nx, ny, nz);
        buf.method_22918(mat, (float) p2.field_1352, (float) p2.field_1351, (float) p2.field_1350)
            .method_1336(r, g, bl, al)
            .method_22914(nx, ny, nz);
    }

    private static void line(class_287 buf, Matrix4f mat, float x1, float y1, float z1, float x2, float y2, float z2, int r, int g, int b, int a) {
        buf.method_22918(mat, x1, y1, z1).method_1336(r, g, b, a);
        buf.method_22918(mat, x2, y2, z2).method_1336(r, g, b, a);
    }
}
