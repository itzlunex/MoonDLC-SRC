package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ShaderLoader.LoadException;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public class Cls_603 {
    private static final List<Runnable> id_9380 = new ArrayList<>();
    protected net.minecraft.client.gl.ShaderProgram id_4357;
    protected ShaderProgramKey id_9381;

    public Cls_603(Identifier var1, VertexFormat var2) {
        this.id_9381 = new ShaderProgramKey(var1.getPath().startsWith("core/") ? var1 : var1.withPrefixedPath("core/"), var2, Defines.EMPTY);
        id_9380.add(this::id_4975);
    }

    public static void id_9382() {
        id_9380.forEach(Runnable::run);
    }

    public net.minecraft.client.gl.ShaderProgram id_2890() {
        return RenderSystem.setShader(this.id_9381);
    }

    public net.minecraft.client.render.RenderPhase.ShaderProgram id_9383() {
        return new net.minecraft.client.render.RenderPhase.ShaderProgram(this.id_9381);
    }

    protected void id_9384() {
    }

    public GlUniform id_2891(String var1) {
        if (this.id_4357 == null) {
            try {
                this.id_4357 = MinecraftClient.getInstance().getShaderLoader().getProgramToLoad(this.id_9381);
                if (this.id_4357 != null) {
                    this.id_9384();
                }
            } catch (Exception var3) {
            }
        }

        if (this.id_4357 == null) {
            return null;
        }

        Map var2 = ((ShaderProgramAccessor)this.id_4357).getUniformsByName();
        return var2 != null ? (GlUniform)var2.get(var1) : null;
    }

    private void id_4975() {
        try {
            this.id_4357 = MinecraftClient.getInstance().getShaderLoader().getProgramToLoad(this.id_9381);
            this.id_9384();
        } catch (LoadException var2) {
            throw new RuntimeException("Failed to initialize shader program", var2);
        }
    }
}
