package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;

public class NoOpVertexConsumers implements VertexConsumerProvider, VertexConsumer {
    private boolean vertices = false;

    public NoOpVertexConsumers(ChamsModule mod, BufferBuilder buf, Vec3d pos, java.awt.Color color, float c) {
    }

    public boolean hasVertices() {
        return this.vertices;
    }

    @Override
    public VertexConsumer getBuffer(RenderLayer layer) {
        return this;
    }

    @Override
    public VertexConsumer vertex(float x, float y, float z) {
        this.vertices = true;
        return this;
    }

    @Override
    public VertexConsumer color(int red, int green, int blue, int alpha) {
        return this;
    }

    @Override
    public VertexConsumer texture(float u, float v) {
        return this;
    }

    @Override
    public VertexConsumer overlay(int u, int v) {
        return this;
    }

    @Override
    public VertexConsumer light(int u, int v) {
        return this;
    }

    @Override
    public VertexConsumer normal(float x, float y, float z) {
        return this;
    }
}
