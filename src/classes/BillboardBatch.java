package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class BillboardBatch {
    public final Identifier identifier;
    public float[] values = new float[4096];
    public int vertexIndex = 0;

    public BillboardBatch(Identifier bloomTexture) {
        this.identifier = bloomTexture;
    }

    public void reset() {
        this.vertexIndex = 0;
    }

    public void updateValues(float var1, float var2, float var3, float var4, int var5, float var6) {
        int var7 = 0;
        int var8 = 0;

        var7 = (this.vertexIndex + 1) * 6;
        if (!(var7 <= this.values.length)) {
            float[] values = new float[Math.max(this.values.length * 2, var7)];
            System.arraycopy(this.values, 0, values, 0, this.vertexIndex * 6);
            this.values = values;
        }

        var8 = this.vertexIndex * 6;
        this.values[var8] = var1;
        this.values[var8 + 1] = var2;
        this.values[var8 + 2] = var3;
        this.values[var8 + 3] = var4;
        this.values[var8 + 4] = Float.intBitsToFloat(var5);
        this.values[var8 + 5] = var6;
        this.vertexIndex++;
    }

    public void flush(Matrix4f matrix, Vector3f vector3f, Vector3f vector3f2) {
        if (this.vertexIndex != 0) {
            RenderSystem.setShaderTexture(0, this.identifier);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            float x = vector3f.x;
            float y = vector3f.y;
            float z = vector3f.z;
            float x2 = vector3f2.x;
            float y2 = vector3f2.y;
            float z2 = vector3f2.z;

            for (int i = 0; i < this.vertexIndex; i++) {
                int var12 = i * 6;
                float value2 = this.values[var12];
                float value3 = this.values[var12 + 1];
                float value4 = this.values[var12 + 2];
                float value5 = this.values[var12 + 3];
                int argb = Float.floatToRawIntBits(this.values[var12 + 4]);
                float value = this.values[var12 + 5];
                float var19;
                float var20;
                float var21;
                float var22;
                float var23;
                float var24;
                if (value != 0.0F) {
                    float var25 = MathHelper.cos(value);
                    float var26 = MathHelper.sin(value);
                    var19 = (x * var25 - x2 * var26) * value5;
                    var20 = (y * var25 - y2 * var26) * value5;
                    var21 = (z * var25 - z2 * var26) * value5;
                    var22 = (x * var26 + x2 * var25) * value5;
                    var23 = (y * var26 + y2 * var25) * value5;
                    var24 = (z * var26 + z2 * var25) * value5;
                } else {
                    var19 = x * value5;
                    var20 = y * value5;
                    var21 = z * value5;
                    var22 = x2 * value5;
                    var23 = y2 * value5;
                    var24 = z2 * value5;
                }

                buffer.vertex(matrix, value2 - var19 + var22, value3 - var20 + var23, value4 - var21 + var24).texture(0.0F, 1.0F).color(argb);
                buffer.vertex(matrix, value2 + var19 + var22, value3 + var20 + var23, value4 + var21 + var24).texture(1.0F, 1.0F).color(argb);
                buffer.vertex(matrix, value2 + var19 - var22, value3 + var20 - var23, value4 + var21 - var24).texture(1.0F, 0.0F).color(argb);
                buffer.vertex(matrix, value2 - var19 - var22, value3 - var20 - var23, value4 - var21 - var24).texture(0.0F, 0.0F).color(argb);
            }

            BuiltBuffer endNullable = buffer.endNullable();
            if (endNullable != null) {
                BufferRenderer.drawWithGlobalProgram(endNullable);
            }
        }
    }
}
