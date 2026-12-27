package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.model.ModelPart;

public class id_6359 {
    private final ModelPart part;
    private final float x;
    private final float y;
    private final float z;

    public id_6359(ModelPart part, float x, float y, float z) {
        this.part = part;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void restore() {
        this.part.xScale = this.x;
        this.part.yScale = this.y;
        this.part.zScale = this.z;
    }
}
