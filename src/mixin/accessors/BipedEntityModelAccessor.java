package us.movy.moondlc.mixin.accessors;

import net.minecraft.client.model.ModelPart;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface BipedEntityModelAccessor {
    @Accessor("rightArm")
    ModelPart moondlc$getRightArm();

    @Accessor("rightLeg")
    ModelPart moondlc$getRightLeg();

    @Accessor("head")
    ModelPart moondlc$getHead();

    @Accessor("hat")
    ModelPart moondlc$getHat();

    @Accessor("body")
    ModelPart moondlc$getBody();

    @Accessor("leftArm")
    ModelPart moondlc$getLeftArm();

    @Accessor("leftLeg")
    ModelPart moondlc$getLeftLeg();
}
