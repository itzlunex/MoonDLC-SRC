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

public class GuiShader implements GuiClientAccess {
    private static List<Runnable> actions = new java.util.concurrent.CopyOnWriteArrayList<>();
    protected net.minecraft.client.gl.ShaderProgram programToLoad;
    protected ShaderProgramKey coreShader;

    public GuiShader(Identifier identifier, VertexFormat positionColor) {
        this.coreShader = new ShaderProgramKey(identifier.withPrefixedPath("core/"), positionColor, Defines.EMPTY);
        actions.add(this::updateProgramToLoad);
    }

    public RenderPhase createRenderPhase() {
        return new net.minecraft.client.render.RenderPhase.ShaderProgram(this.coreShader);
    }

    public GlUniform getUniform(String name) {
        if (this.programToLoad == null) {
            System.err.println("[MoonDLC] Warning: Shader program not loaded, cannot find uniform: " + name);
            return null;
        } else {
            return ((ShaderProgramAccessor)this.programToLoad).getUniformsByName().get(name);
        }
    }

    protected void id_3630() {
    }

    public static void id_2661() {
        actions.forEach(Runnable::run);
    }

    private void updateProgramToLoad() {
        try {
            this.programToLoad = mc.getShaderLoader().getProgramToLoad(this.coreShader);
            this.id_3630();
        } catch (LoadException exception) {
        }
    }

    public net.minecraft.client.gl.ShaderProgram getShaderProgram() {
        if (this.programToLoad == null) {
            System.err.println("[MoonDLC] Warning: Shader program not loaded, cannot use: " + this.coreShader);
            return null;
        } else {
            return RenderSystem.setShader(this.coreShader);
        }
    }
}
