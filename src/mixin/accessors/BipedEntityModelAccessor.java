package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_630;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface BipedEntityModelAccessor {
    @Accessor("rightArm")
    class_630 moondlc$getRightArm();

    @Accessor("rightLeg")
    class_630 moondlc$getRightLeg();

    @Accessor("head")
    class_630 moondlc$getHead();

    @Accessor("hat")
    class_630 moondlc$getHat();

    @Accessor("body")
    class_630 moondlc$getBody();

    @Accessor("leftArm")
    class_630 moondlc$getLeftArm();

    @Accessor("leftLeg")
    class_630 moondlc$getLeftLeg();
}
