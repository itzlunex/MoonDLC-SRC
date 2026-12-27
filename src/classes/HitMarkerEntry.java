package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public final class HitMarkerEntry {
    public final LivingEntity entity;
    public final double id_2019;
    public final double id_2020;
    public final double id_2021;
    public final float id_2022;
    public final int id_2023;
    public final long lastTime = System.currentTimeMillis();
    public Vec3d position;
    public float bodyYaw;

    public HitMarkerEntry(LivingEntity entity, double var2, double var4, double var6, float var8, int var9, Vec3d position) {
        this.entity = entity;
        this.id_2019 = var2;
        this.id_2020 = var4;
        this.id_2021 = var6;
        this.id_2022 = var8;
        this.id_2023 = var9;
        this.position = position;
        this.bodyYaw = entity.bodyYaw;
    }
}
