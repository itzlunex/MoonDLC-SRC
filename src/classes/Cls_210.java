package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public abstract class Cls_210 implements Cls_595, Cls_290 {
    private final String id_4393;

    public Cls_210(String var1) {
        this.id_4393 = var1;
    }

    @Override
    public String getName() {
        return this.id_4393;
    }

    public Cls_356 id_4394(Cls_356 var1, Cls_356 var2) {
        return this.id_4398(var1, var2, null, null);
    }

    public Cls_356 id_3648(Cls_356 var1, Cls_356 var2, Vec3d var3) {
        return this.id_4398(var1, var2, var3, null);
    }

    public abstract Cls_356 id_4398(Cls_356 var1, Cls_356 var2, Vec3d var3, Entity var4);
}
