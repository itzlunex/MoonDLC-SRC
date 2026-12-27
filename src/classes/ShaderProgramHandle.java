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
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderLoader.LoadException;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public class ShaderProgramHandle {
    private static final List<Runnable> ACTIONS = new java.util.ArrayList<>();
    protected ShaderProgram programToLoad;
    protected ShaderProgramKey programKey;

    public ShaderProgramHandle(Identifier identifier, VertexFormat positionTextureColor) {
        this.programKey = new ShaderProgramKey(identifier.withPrefixedPath("core/"), positionTextureColor, Defines.EMPTY);
        ACTIONS.add(this::updateProgramToLoad);
    }

    public static void id_7020() {
        ACTIONS.forEach(Runnable::run);
    }

    public void Cls_756(ShaderProgram shader) {
    }

    public ShaderProgramKey getProgramKey() {
        return this.programKey;
    }

    protected void onLoaded() {
    }

    public ShaderHandlePhase createShaderHandlePhase() {
        return new ShaderHandlePhase(this);
    }

    private void updateProgramToLoad() {
        try {
            this.programToLoad = MinecraftClient.getInstance().getShaderLoader().getProgramToLoad(this.programKey);
            this.onLoaded();
        } catch (LoadException exception) {
            throw new RuntimeException("Failed to initialize shader program", exception);
        }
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

    public ShaderProgram use() {
        ShaderProgram program = RenderSystem.setShader(this.programKey);
        // Look the uniforms up on first use and again after a resource reload creates a new program;
        // without this every uniform stays null and the shader runs with its JSON defaults.
        if (program != null && program != this.programToLoad) {
            this.programToLoad = program;
            this.onLoaded();
        }
        return program;
    }
}
