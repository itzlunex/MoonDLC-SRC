package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_630;

public class id_6359 {
    private final class_630 part;
    private final float x;
    private final float y;
    private final float z;

    public id_6359(class_630 part, float x, float y, float z) {
        this.part = part;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void restore() {
        this.part.field_37938 = this.x;
        this.part.field_37939 = this.y;
        this.part.field_37940 = this.z;
    }
}
