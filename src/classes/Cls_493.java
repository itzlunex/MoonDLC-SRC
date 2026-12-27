package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.hit.HitResult.Type;

public abstract class Cls_493 implements Cls_595 {
    public static final Cls_054 id_4042 = null;
    public static final Cls_054 id_8358 = null;
    public static LivingEntity id_4035;
    public float id_8359 = 0.0F;
    public float id_8360 = 0.0F;
    public static float id_8361;
    public static float id_6800;
    private static double id_1133;
    private static double id_8362;
    private static double id_0405;
    private static double id_1899;
    private static double id_4067;
    private static double id_6392;

    private LivingEntity id_8363() {
        if (TargetEspModule.Cls_479().Cls_696().id_0179()) {
            return mc.world != null
                    && mc.crosshairTarget instanceof EntityHitResult var1
                    && var1.getType() == Type.ENTITY
                    && var1.getEntity() instanceof LivingEntity var4
                ? var4
                : null;
        } else {
            return Cls_052.id_1118();
        }
    }

    public float id_1501(float var1) {
        return MathHelper.lerp(var1, id_6800, id_8361);
    }

    private static RenderTickCounter id_5589(MinecraftClient var0) {
        return var0.getRenderTickCounter();
    }

    private static LivingEntity id_8213() {
        return Cls_052.id_1118();
    }

    public static double id_4037() {
        return id_0405;
    }

    public abstract void id_0448();

    public void id_8172(long var1, String var3, float var4, float var5, float var6) {
        this.id_8359 = (float)id_4042.id_1127();
        this.id_8360 = (float)id_8358.id_1127();
        id_8358.id_1128();

        double var7 = switch (var3) {
            case "In" -> var5;
            case "Out" -> var6;
            default -> var4;
        };
        id_8358.Cls_652(this.id_8365() ? var4 : var7, var1, Cls_381.id_4355);
        id_4042.id_1128();
        id_4042.Cls_652(this.id_8365() ? 1.0 : 0.0, var1, Cls_381.id_4355);
    }

    public void id_3804() {
        LivingEntity var1 = this.id_8363();
        if (var1 != null) {
            id_4035 = var1;
        }
    }

    public static void id_8161() {
        float var0 = (float)id_4042.id_1127();
        float var1 = (float)id_4042.id_1132();
        boolean var2 = TargetEspModule.Cls_479().id_8088.id_0179();
        boolean var3 = var2 && var1 == 0.0 && var0 <= 0.9F;
        if (id_4035 != null && !var3) {
            id_1899 = Cls_798.id_7414((float)id_4035.prevX, (float)id_4035.getX());
            id_4067 = Cls_798.id_7414((float)id_4035.prevY, (float)id_4035.getY());
            id_6392 = Cls_798.id_7414((float)id_4035.prevZ, (float)id_4035.getZ());
        }

        id_1133 = id_1899;
        id_8362 = id_4067;
        id_0405 = id_6392;
        id_6800 = id_8361;
        boolean var4 = mc.player != null && !mc.player.isOnGround() && !mc.player.isClimbing() && !mc.player.isSwimming();
        float var5 = var4 ? 1.15F : 1.0F;
        id_8361 = MathHelper.lerp(0.1F, id_8361, var5);
    }

    public abstract void Cls_562(Cls_657 var1);

    public boolean id_5399() {
        return false;
    }

    public LivingEntity id_1493() {
        return id_4035;
    }

    public boolean id_8365() {
        if (id_8366().Cls_696().id_0179()) {
            return mc.world != null && mc.crosshairTarget instanceof EntityHitResult var1 && var1.getType() == Type.ENTITY
                ? var1.getEntity() instanceof LivingEntity
                : false;
        } else {
            return id_8213() != null;
        }
    }

    public Vec3d id_1500(LivingEntity var1) {
        float var2 = id_5589(mc).getTickDelta(false);
        double var3 = Cls_798.id_1130(var1.prevX, id_4532(var1), var2);
        double var5 = Cls_798.id_1130(var1.prevY, var1.getY(), var2);
        double var7 = Cls_798.id_1130(var1.prevZ, var1.getZ(), var2);
        return new Vec3d(var3, var5, var7);
    }

    public float id_1494() {
        return (float)id_4042.id_1127();
    }

    public static double id_4040() {
        return id_8362;
    }

    public static double id_4036() {
        return id_1133;
    }

    public boolean id_4034() {
        return mc.player != null && mc.world != null ? id_4042.id_1127() > 0.0 : false;
    }

    private static double id_4532(LivingEntity var0) {
        return var0.getX();
    }

    private static TargetEspModule id_8366() {
        return TargetEspModule.Cls_479();
    }
}
