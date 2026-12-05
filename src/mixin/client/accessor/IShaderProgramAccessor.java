package us.movy.moondlc.mixin.client.accessor;

import java.util.Map;
import net.minecraft.class_284;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface IShaderProgramAccessor {
    @Accessor("uniformsByName")
    Map<String, class_284> getUniformsByName();
}
