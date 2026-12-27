package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.gl.ShaderLoader.LoadException;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public class Cls_461 implements Cls_466 {
    private static List<Runnable> id_7903 = new java.util.concurrent.CopyOnWriteArrayList<>();
    protected net.minecraft.client.gl.ShaderProgram id_6295;
    protected ShaderProgramKey id_4487;

    public Cls_461(Identifier var1, VertexFormat var2) {
        this.id_4487 = new ShaderProgramKey(var1.withPrefixedPath("core/"), var2, Defines.EMPTY);
        id_7903.add(this::id_0247);
    }

    public RenderPhase id_7904() {
        return new net.minecraft.client.render.RenderPhase.ShaderProgram(this.id_4487);
    }

    public GlUniform id_6284(String var1) {
        if (this.id_6295 == null) {
            System.err.println("[MoonDLC] Warning: Shader program not loaded, cannot find uniform: " + var1);
            return null;
        } else {
            return ((ShaderProgramAccessor)this.id_6295).getUniformsByName().get(var1);
        }
    }

    protected void id_3630() {
    }

    public static void id_2661() {
        id_7903.forEach(Runnable::run);
    }

    private void id_0247() {
        try {
            this.id_6295 = mc.getShaderLoader().getProgramToLoad(this.id_4487);
            this.id_3630();
        } catch (LoadException var2) {
        }
    }

    public net.minecraft.client.gl.ShaderProgram id_3867() {
        if (this.id_6295 == null) {
            System.err.println("[MoonDLC] Warning: Shader program not loaded, cannot use: " + this.id_4487);
            return null;
        } else {
            return RenderSystem.setShader(this.id_4487);
        }
    }
}
