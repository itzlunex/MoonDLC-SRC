package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.Vec3d;

public final class Cls_345 {
    public final Vec3d id_6127;
    public final float id_1471;
    public final float id_6128;
    public final float id_2195;
    public final float Cls_521;
    public final float id_1933;
    public final boolean Cls_429;
    public final Cls_206[] id_6129;
    public final float id_6130;
    public final long id_6131;
    public final List<Cls_346> id_6132 = new ArrayList<>();
    public long id_1957;

    public Cls_345(Vec3d var1, float var2, float var3, float var4, float var5, float var6, boolean var7, Cls_206[] var8, float var9, long var10) {
        this.id_6127 = var1;
        this.id_1471 = var2;
        this.id_6128 = var3;
        this.id_2195 = var4;
        this.Cls_521 = var5;
        this.id_1933 = var6;
        this.Cls_429 = var7;
        this.id_6129 = var8;
        this.id_6130 = var9;
        this.id_6131 = var10;
        this.id_1957 = var10;
    }

    public float Cls_329(long var1) {
        return (float)(var1 - this.id_6131);
    }

    public float id_1601() {
        return this.id_1471 - this.id_2195;
    }
}
