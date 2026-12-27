package us.movy.moondlc.mixin.accessors;

import java.util.Optional;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.RenderPhase.Texture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Texture.class)
public interface TextureAccessor {
    @Accessor("id")
    Optional<Identifier> getId();
}
