package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;

public final class MenuFontGlyph {
    private final int unicode;
    private final float id_9297;
    private final float id_9298;
    private final float id_4328;
    private final float id_9299;
    private final float advance;
    private final float top;
    private final float id_4263;
    private final float id_4602;

    public MenuFontGlyph(MenuGlyphData g, float width, float height) {
        this.unicode = g.unicode();
        this.advance = g.advance();
        MenuGlyphBounds atlasBounds = g.atlasBounds();
        if (atlasBounds != null) {
            this.id_9297 = atlasBounds.left() / width;
            this.id_9298 = atlasBounds.right() / width;
            this.id_4328 = 1.0F - atlasBounds.top() / height;
            this.id_9299 = 1.0F - atlasBounds.bottom() / height;
        } else {
            this.id_9297 = this.id_9298 = this.id_4328 = this.id_9299 = 0.0F;
        }

        MenuGlyphBounds planeBounds = g.planeBounds();
        if (planeBounds != null) {
            this.id_4263 = planeBounds.right() - planeBounds.left();
            this.id_4602 = planeBounds.top() - planeBounds.bottom();
            this.top = planeBounds.top();
        } else {
            this.id_4263 = this.id_4602 = this.top = 0.0F;
        }
    }

    public int getUnicode() {
        return this.unicode;
    }

    public float id_9302(float size) {
        return this.advance * size;
    }

    public float id_9303(Matrix4f matrix, VertexConsumer consumer, float size, float x, float y, float z, int argb) {
        y -= this.top * size;
        float var8 = this.id_4263 * size;
        float var9 = this.id_4602 * size;
        consumer.vertex(matrix, x, y, z).texture(this.id_9297, this.id_4328).color(argb);
        consumer.vertex(matrix, x, y + var9, z).texture(this.id_9297, this.id_9299).color(argb);
        consumer.vertex(matrix, x + var8, y + var9, z).texture(this.id_9298, this.id_9299).color(argb);
        consumer.vertex(matrix, x + var8, y, z).texture(this.id_9298, this.id_4328).color(argb);
        return this.advance * size;
    }
}
