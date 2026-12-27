package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;

public final class FontGlyph {
    private final int unicode;
    private final float id_0887;
    private final float id_0888;
    private final float id_0889;
    private final float id_0890;
    private final float advance;
    private final float top;
    private final float id_0893;
    private final float id_0894;

    public FontGlyph(MsdfGlyphData g, float width, float height) {
        this.unicode = g.unicode();
        this.advance = g.advance();
        MsdfGlyphBounds atlasBounds = g.atlasBounds();
        if (atlasBounds != null) {
            this.id_0887 = atlasBounds.left() / width;
            this.id_0888 = atlasBounds.right() / width;
            this.id_0889 = 1.0F - atlasBounds.top() / height;
            this.id_0890 = 1.0F - atlasBounds.bottom() / height;
        } else {
            this.id_0887 = this.id_0888 = this.id_0889 = this.id_0890 = 0.0F;
        }

        MsdfGlyphBounds planeBounds = g.planeBounds();
        if (planeBounds != null) {
            this.id_0893 = planeBounds.right() - planeBounds.left();
            this.id_0894 = planeBounds.top() - planeBounds.bottom();
            this.top = planeBounds.top();
        } else {
            this.id_0893 = this.id_0894 = this.top = 0.0F;
        }
    }

    public int getUnicode() {
        return this.unicode;
    }

    public float id_0897(float size) {
        return this.advance * size;
    }

    public float id_0898(Matrix4f matrix, VertexConsumer consumer, float size, float x, float y, float z, int argb) {
        y -= this.top * size;
        float var8 = this.id_0893 * size;
        float var9 = this.id_0894 * size;
        consumer.vertex(matrix, x, y, z).texture(this.id_0887, this.id_0889).color(argb);
        consumer.vertex(matrix, x, y + var9, z).texture(this.id_0887, this.id_0890).color(argb);
        consumer.vertex(matrix, x + var8, y + var9, z).texture(this.id_0888, this.id_0890).color(argb);
        consumer.vertex(matrix, x + var8, y, z).texture(this.id_0888, this.id_0889).color(argb);
        return this.advance * size;
    }
}
