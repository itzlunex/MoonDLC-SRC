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

public class Cls_733 {
    private static final List<Runnable> id_9785 = new java.util.ArrayList<>();
    protected ShaderProgram id_8250;
    protected ShaderProgramKey id_10025;

    public Cls_733(Identifier var1, VertexFormat var2) {
        this.id_10025 = new ShaderProgramKey(var1.withPrefixedPath("core/"), var2, Defines.EMPTY);
        id_9785.add(this::id_10711);
    }

    public static void id_7020() {
        id_9785.forEach(Runnable::run);
    }

    public void Cls_756(ShaderProgram var1) {
    }

    public ShaderProgramKey id_0003() {
        return this.id_10025;
    }

    private static String[] hdk90386rs(String var0) {
        return var0.split("\u0006\u001d", -1);
    }

    protected void id_3644() {
    }

    public Cls_668 id_10712() {
        return new Cls_668(this);
    }

    private void id_10711() {
        try {
            this.id_8250 = MinecraftClient.getInstance().getShaderLoader().getProgramToLoad(this.id_10025);
            this.id_3644();
        } catch (LoadException var2) {
            throw new RuntimeException("Failed to initialize shader program", var2);
        }
    }

    public GlUniform id_1958(String var1) {
        if (this.id_8250 == null) {
            try {
                this.id_8250 = MinecraftClient.getInstance().getShaderLoader().getProgramToLoad(this.id_10025);
                if (this.id_8250 != null) {
                    this.id_3644();
                }
            } catch (Exception var3) {
            }
        }

        if (this.id_8250 == null) {
            return null;
        }

        Map var2 = ((ShaderProgramAccessor)this.id_8250).getUniformsByName();
        return var2 != null ? (GlUniform)var2.get(var1) : null;
    }

    public ShaderProgram id_0986() {
        ShaderProgram program = RenderSystem.setShader(this.id_10025);
        // Look the uniforms up on first use and again after a resource reload creates a new program;
        // without this every uniform stays null and the shader runs with its JSON defaults.
        if (program != null && program != this.id_8250) {
            this.id_8250 = program;
            this.id_3644();
        }
        return program;
    }
}
