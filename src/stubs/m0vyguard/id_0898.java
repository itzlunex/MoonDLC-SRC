package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1799;

public final class id_0898 {
    private final String name;
    private final class_1799 stack;
    private final float time;

    public id_0898(String name, class_1799 stack, float time) {
        this.name = name;
        this.stack = stack;
        this.time = time;
    }

    public String name() {
        return this.name;
    }

    public class_1799 stack() {
        return this.stack;
    }

    public float time() {
        return this.time;
    }

    public float remainingSeconds() {
        return this.time;
    }
}
