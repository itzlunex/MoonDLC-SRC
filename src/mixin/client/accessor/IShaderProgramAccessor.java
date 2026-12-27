package us.movy.moondlc.mixin.client.accessor;

import java.util.Map;
import net.minecraft.client.gl.GlUniform;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface IShaderProgramAccessor {
    @Accessor("uniformsByName")
    Map<String, GlUniform> getUniformsByName();
}
