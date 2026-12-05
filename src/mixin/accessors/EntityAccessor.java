package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_243;
import net.minecraft.class_3532;

public interface EntityAccessor {
    static class_243 callMovementInputToVelocity(class_243 movementInput, float speed, float yaw) {
        double d = movementInput.method_1027();
        if (d < 1.0E-7) {
            return class_243.field_1353;
        }
        class_243 vec3d = (d > 1.0 ? movementInput.method_1029() : movementInput).method_1021(speed);
        float f = class_3532.method_15374(yaw * ((float)Math.PI / 180));
        float g = class_3532.method_15362(yaw * ((float)Math.PI / 180));
        return new class_243(vec3d.field_1352 * g - vec3d.field_1350 * f, vec3d.field_1351, vec3d.field_1350 * g + vec3d.field_1352 * f);
    }
}
