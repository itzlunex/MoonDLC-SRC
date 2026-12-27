package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;

public final class BasicFontGlyph {
    private final int unicode;
    private final float id_10287;
    private final float id_10288;
    private final float Cls_402;
    private final float id_10289;
    private final float advance;
    private final float top;
    private final float id_10292;
    private final float id_3650;

    public BasicFontGlyph(BasicGlyphData g, float width, float height) {
        this.unicode = g.unicode();
        this.advance = g.advance();
        BasicGlyphBounds atlasBounds = g.atlasBounds();
        if (atlasBounds != null) {
            this.id_10287 = atlasBounds.left() / width;
            this.id_10288 = atlasBounds.right() / width;
            this.Cls_402 = 1.0F - atlasBounds.top() / height;
            this.id_10289 = 1.0F - atlasBounds.bottom() / height;
        } else {
            this.id_10287 = this.id_10288 = this.Cls_402 = this.id_10289 = 0.0F;
        }

        BasicGlyphBounds planeBounds = g.planeBounds();
        if (planeBounds != null) {
            this.id_10292 = planeBounds.right() - planeBounds.left();
            this.id_3650 = planeBounds.top() - planeBounds.bottom();
            this.top = planeBounds.top();
        } else {
            this.id_10292 = this.id_3650 = this.top = 0.0F;
        }
    }

    public float appendTo(Matrix4f matrix, VertexConsumer consumer, float size, float x, float y, float z, int argb) {
        y -= this.top * size;
        float var8 = this.id_10292 * size;
        float var9 = this.id_3650 * size;
        consumer.vertex(matrix, x, y, z).texture(this.id_10287, this.Cls_402).color(argb);
        consumer.vertex(matrix, x, y + var9, z).texture(this.id_10287, this.id_10289).color(argb);
        consumer.vertex(matrix, x + var8, y + var9, z).texture(this.id_10288, this.id_10289).color(argb);
        consumer.vertex(matrix, x + var8, y, z).texture(this.id_10288, this.Cls_402).color(argb);
        return this.advance * size;
    }

    public float getAdvance(float size) {
        return this.advance * size;
    }

    public int getUnicode() {
        return this.unicode;
    }
}
