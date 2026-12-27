package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.util.math.Vec3d;

public class Cls_212 extends Cls_395 {
    private final LivingEntity id_4403;
    private Vec3d id_4404;
    private final FireworkRocketEntity id_0066;

    public Cls_212(LivingEntity var1, Vec3d var2, FireworkRocketEntity var3) {
        this.id_4403 = var1;
        this.id_4404 = var2;
        this.id_0066 = var3;
    }

    public void id_2655(Vec3d var1) {
        this.id_4404 = var1;
    }

    public FireworkRocketEntity id_4405() {
        return this.id_0066;
    }

    public LivingEntity id_4406() {
        return this.id_4403;
    }

    public Vec3d id_4407() {
        return this.id_4404;
    }
}
