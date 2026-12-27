package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public final class Cls_567 {
    private final AbstractClientPlayerEntity id_7091;
    private final PlayerEntityRenderer id_4792;
    private final PlayerEntityRenderState id_9118;
    private final Vec3d id_9119;
    private final Cls_385 id_2961;
    private final String id_9120;
    private final long id_9121;
    private final int id_9122;

    public int index() {
        return this.id_9122;
    }

    public Cls_567(AbstractClientPlayerEntity player, PlayerEntityRenderer renderer, PlayerEntityRenderState state, Vec3d position, Cls_385 target, String name, long spawnTime, int index) {
        this.id_7091 = player;
        this.id_4792 = renderer;
        this.id_9118 = state;
        this.id_9119 = position;
        this.id_2961 = target;
        this.id_9120 = name;
        this.id_9121 = spawnTime;
        this.id_9122 = index;
    }

    public String name() {
        return this.id_9120;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_567 that)) return false;
        return java.util.Objects.equals(this.id_7091, that.id_7091) && java.util.Objects.equals(this.id_4792, that.id_4792) && java.util.Objects.equals(this.id_9118, that.id_9118) && java.util.Objects.equals(this.id_9119, that.id_9119) && java.util.Objects.equals(this.id_2961, that.id_2961) && java.util.Objects.equals(this.id_9120, that.id_9120) && java.util.Objects.equals(this.id_9121, that.id_9121) && java.util.Objects.equals(this.id_9122, that.id_9122);
    }

    public Cls_385 target() {
        return this.id_2961;
    }

    @Override
    public final String toString() {
        return "Cls_567[" + "id_7091=" + this.id_7091 + ", " + "id_4792=" + this.id_4792 + ", " + "id_9118=" + this.id_9118 + ", " + "id_9119=" + this.id_9119 + ", " + "id_2961=" + this.id_2961 + ", " + "id_9120=" + this.id_9120 + ", " + "id_9121=" + this.id_9121 + ", " + "id_9122=" + this.id_9122 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_7091, this.id_4792, this.id_9118, this.id_9119, this.id_2961, this.id_9120, this.id_9121, this.id_9122);
    }

    public Vec3d position() {
        return this.id_9119;
    }

    public PlayerEntityRenderState state() {
        return this.id_9118;
    }

    public AbstractClientPlayerEntity player() {
        return this.id_7091;
    }

    public PlayerEntityRenderer renderer() {
        return this.id_4792;
    }

    public float alphaFactor(long var1, long var3, float var5) {
        float var6 = p1vwoipcmy93s(0.0F, (float)(var1 - this.id_9121));
        float var7 = Math.max(0.0F, (float)var3 - var6);
        float var8 = mqjwxc38i(1.0F, var5);
        float var9 = var5 <= 0.0F ? 1.0F : jp7dixvudwc(var6 / var8, 0.0F, 1.0F);
        float var10 = var5 <= 0.0F ? 1.0F : MathHelper.clamp(var7 / var8, 0.0F, 1.0F);
        return TotemAnimationModule.id_9124(Math.min(var9, var10));
    }

    public long spawnTime() {
        return this.id_9121;
    }

    private static float jp7dixvudwc(float var0, float var1, float var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private static String[] azpi8ts333tyi5(String var0) {
        return var0.split("\u0002\u0012", -1);
    }

    private static float p1vwoipcmy93s(float var0, float var1) {
        return Math.max(var0, var1);
    }

    private static String[] uaoydszds7fp(String var0) {
        return var0.split("\u0003\u000e", -1);
    }

    private static float mqjwxc38i(float var0, float var1) {
        return Math.max(var0, var1);
    }
}
