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

public class ShaderHandle {
    private static final List<Runnable> ACTIONS = new ArrayList<>();
    protected net.minecraft.client.gl.ShaderProgram programToLoad;
    protected ShaderProgramKey programKey;

    public ShaderHandle(Identifier identifier, VertexFormat positionTextureColor) {
        this.programKey = new ShaderProgramKey(identifier.getPath().startsWith("core/") ? identifier : identifier.withPrefixedPath("core/"), positionTextureColor, Defines.EMPTY);
        ACTIONS.add(this::updateProgramToLoad);
    }

    public static void id_9382() {
        ACTIONS.forEach(Runnable::run);
    }

    public net.minecraft.client.gl.ShaderProgram getShaderProgram() {
        return RenderSystem.setShader(this.programKey);
    }

    public net.minecraft.client.render.RenderPhase.ShaderProgram createShaderProgram() {
        return new net.minecraft.client.render.RenderPhase.ShaderProgram(this.programKey);
    }

    protected void onLoaded() {
    }

    public GlUniform getUniform(String name) {
        if (this.programToLoad == null) {
            try {
                this.programToLoad = MinecraftClient.getInstance().getShaderLoader().getProgramToLoad(this.programKey);
                if (this.programToLoad != null) {
                    this.onLoaded();
                }
            } catch (Exception exception) {
            }
        }

        if (this.programToLoad == null) {
            return null;
        }

        Map uniformsByName = ((ShaderProgramAccessor)this.programToLoad).getUniformsByName();
        return uniformsByName != null ? (GlUniform)uniformsByName.get(name) : null;
    }

    private void updateProgramToLoad() {
        try {
            this.programToLoad = MinecraftClient.getInstance().getShaderLoader().getProgramToLoad(this.programKey);
            this.onLoaded();
        } catch (LoadException exception) {
            throw new RuntimeException("Failed to initialize shader program", exception);
        }
    }
}
