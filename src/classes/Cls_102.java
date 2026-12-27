package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public final class Cls_102 {
    public final LivingEntity Cls_321;
    public final double id_2019;
    public final double id_2020;
    public final double id_2021;
    public final float id_2022;
    public final int id_2023;
    public final long id_2024 = System.currentTimeMillis();
    public Vec3d id_2025;
    public float id_2026;

    public Cls_102(LivingEntity var1, double var2, double var4, double var6, float var8, int var9, Vec3d var10) {
        this.Cls_321 = var1;
        this.id_2019 = var2;
        this.id_2020 = var4;
        this.id_2021 = var6;
        this.id_2022 = var8;
        this.id_2023 = var9;
        this.id_2025 = var10;
        this.id_2026 = var1.bodyYaw;
    }
}
