package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import net.minecraft.class_332;
import net.minecraft.class_4587;

public final class Cls_822 {
    private final class_332 id_11608;
    private final class_4587 id_0988;
    private final float id_2619;

    public Cls_822(class_332 context, class_4587 matrixStack, float partialTicks) {
        this.id_11608 = context;
        this.id_0988 = matrixStack;
        this.id_2619 = partialTicks;
    }



    public class_332 context() {
        return this.id_11608;
    }

    public float partialTicks() {
        return this.id_2619;
    }

    public class_4587 matrixStack() {
        return this.id_0988;
    }
}
