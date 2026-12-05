package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_4588;
import net.minecraft.class_4597;

public class id_4169 implements class_4597, class_4588 {
    private boolean vertices = false;

    public id_4169(ChamsModule mod, class_287 buf, class_243 pos, java.awt.Color color, float c) {
    }

    public boolean hasVertices() {
        return this.vertices;
    }

    @Override
    public class_4588 getBuffer(class_1921 layer) {
        return this;
    }

    @Override
    public class_4588 method_22912(float x, float y, float z) {
        this.vertices = true;
        return this;
    }

    @Override
    public class_4588 method_1336(int red, int green, int blue, int alpha) {
        return this;
    }

    @Override
    public class_4588 method_22913(float u, float v) {
        return this;
    }

    @Override
    public class_4588 method_60796(int u, int v) {
        return this;
    }

    @Override
    public class_4588 method_22921(int u, int v) {
        return this;
    }

    public class_4588 method_22922(int u, int v) {
        return this;
    }

    public class_4588 method_22917(int u, int v) {
        return this;
    }

    @Override
    public class_4588 method_22914(float x, float y, float z) {
        return this;
    }
}
