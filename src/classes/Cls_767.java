package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.mixin.accessors.EntityAccessor;

public class Cls_767 implements Cls_595 {
    private static final Cls_767 id_2791 = new Cls_767();
    private Cls_335 id_11083;
    private final Cls_389 id_4218 = new Cls_389();
    private Cls_356 id_7477;
    private Cls_356 id_11102;
    private Cls_356 id_4666 = Cls_356.id_6260;

    public void id_3898() {
        id_11104(Cls_239.Cls_810(), new Cls_775<Cls_605>(this::id_11105));
        Cls_628.id_9597().id_2266(new Cls_775<Cls_724>(this::Cls_523));
        id_0975().id_2266(new Cls_775<Cls_270>(Cls_767::id_4098));
        id_5823(Cls_426.DisablerModule(), new Cls_775<Cls_426>(this::id_8588));
    }

    private float id_9956(float var1, float var2) {
        return MathHelper.wrapDegrees(var1 - var2);
    }

    private static Object Cls_588(Cls_389 var0) {
        return var0.id_4105();
    }

    public Cls_356 Cls_411() {
        return this.id_7477;
    }

    public Cls_335 id_11106() {
        return this.id_4218.id_4105() != null ? (Cls_335)Cls_588(this.id_4218) : this.id_11083;
    }

    public static Cls_767 id_6267() {
        return id_2791;
    }

    public Cls_356 id_8041() {
        if (!Cls_834.id_0021()) {
            id_8850();
            throw null;
        } else if (mc.player == null) {
            return Cls_356.id_6260;
        } else {
            return this.id_7477 != null ? this.id_7477 : Cls_449.id_6030(id_11107(mc.player));
        }
    }

    private static Cls_356 id_7629(Vec2f var0) {
        return Cls_449.id_6030(var0);
    }

    private static float id_11048(Cls_356 var0) {
        return var0.id_6263();
    }

    private static String[] id_1414(String var0) {
        return var0.split("\u0004\u000f", -1);
    }

    private static Cls_356 id_2500(Cls_469 var0) {
        return var0.rotation();
    }

    public Cls_356 id_0563() {
        return this.id_4666;
    }

    private static void id_8850() {
        Cls_834.id_0022();
    }

    private static void id_4098(Cls_270 var0) {
    }

    public void id_7489(Cls_356 var1, Cls_642 var2, Cls_084 var3, Object var4) {
        id_2742(this, var2.id_9251(var1, var4), var3, var4);
    }

    private void id_11105(Cls_605 var1) {
        if (Cls_187.id_3576 != null) {
            var1.id_9394(EntityAccessor.callMovementInputToVelocity(var1.id_9393(), var1.id_9391(), Cls_187.id_3576));
            return;
        }

        if (this.id_11106() != null) {
            if (this.id_11106().id_6020()) {
                var1.id_9394(EntityAccessor.callMovementInputToVelocity(var1.id_9393(), var1.id_9391(), this.id_8041().id_4529()));
                return;
            }
        }
    }

    private void id_11108(Cls_356 var1) {
        this.id_11102 = var1 == null
            ? (this.id_7477 != null ? this.id_7477 : (mc.player != null ? new Cls_356(mc.player.getYaw(), id_11109(mc.player)) : Cls_356.id_6260))
            : this.id_7477;
        this.id_7477 = var1;
    }

    private void Cls_523(Cls_724 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var1.isSend()) {
            Cls_356 var2;
            if (var1.packet() instanceof PlayerMoveC2SPacket var4) {
                if (!var4.changesLook()) {
                    return;
                }

                var2 = new Cls_356(var4.getYaw(1.0F), var4.getPitch(1.0F));
            } else {
                if (!(var1.packet() instanceof PlayerPositionLookS2CPacket var3)) {
                    return;
                }

                var2 = new Cls_356(var3.change().yaw(), var3.change().pitch());
            }

            if (!Cls_628.id_9597().id_9595()) {
                this.id_4666 = var2;
            }
        }
    }

    private void id_8588(Cls_426 var1) {
        if (mc.player != null) {
            this.id_10585();
            return;
        }
    }

    private void id_11110(Cls_335 var1, Cls_084 var2, Object var3) {
        if (!id_11111()) {
            this.id_4218.id_6729(new Cls_007(var1.id_6027(), var2.getPriority(), var3, var1));
            return;
        }

        throw null;
    }

    public void id_8583(Cls_469 var1, LivingEntity var2, Cls_642 var3, Cls_084 var4, Object var5) {
        this.id_11110(var3.id_4612(id_2500(var1), var1.vec(), var2, var5), var4, var5);
    }

    private void id_10585() {
        this.id_11112(true);
    }

    private void id_11112(boolean var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Cls_335 var2 = this.id_11106();
        if (var2 != null) {
            Cls_356 var3 = id_7629(mc.player.getRotationClient());
            Cls_335 var4 = (Cls_335)this.id_4218.id_4105();
            if (var4 == null) {
                double var5 = id_11113(this, this.id_4666, var3);
                if (var5 < var2.id_6031()) {
                    if (this.id_7477 != null) {
                        float var7 = Cls_009.id_0282();
                        float var8 = id_11114(mc.player) - this.id_7477.id_4529();
                        float var9 = mc.player.getPitch() - this.id_7477.id_6263();
                        long var10 = id_11115(var8 / var7);
                        long var12 = Math.round(var9 / var7);
                        mc.player.setYaw(this.id_7477.id_4529() + (float)var10 * var7);
                        mc.player.setPitch(id_11048(this.id_7477) + (float)var12 * var7);
                    }

                    this.id_11108(null);
                    this.id_11083 = null;
                    return;
                }
            }

            Cls_356 var16 = id_11116(id_11117(var2, this.id_7477 != null ? this.id_7477 : var3, var4 == null));
            this.id_11108(var16);
            if (var2.id_6029()) {
                mc.player.setYaw(var16.id_4529());
                mc.player.setPitch(var16.id_6263());
            }

            this.id_11083 = var2;
            if (var1) {
                id_11118(this.id_4218, 1);
            }
        }
    }

    public void id_8683() {
        if (mc.player != null) {
            this.id_11112(false);
            return;
        }
    }

    public void id_8703(Object var1) {
        id_11119(this.id_4218, var1);
        if (this.id_11083 != null && id_11120(this.id_11083) == var1) {
            this.id_11083 = null;
        }

        Cls_335 var2 = (Cls_335)this.id_4218.id_4105();
        if (var2 == null || id_11121(var2) == var1) {
            this.id_11108(null);
        }
    }

    private static Object id_11121(Cls_335 var0) {
        return var0.Cls_278();
    }

    private static void id_11119(Cls_389 var0, Object var1) {
        var0.id_6724(var1);
    }

    public void id_11122(Cls_356 var1) {
        this.id_4666 = var1;
    }

    public Cls_389 id_11123() {
        return this.id_4218;
    }

    public void id_11124(Cls_335 var1) {
        this.id_11083 = var1;
    }

    private static Cls_377 id_11104(Cls_239 var0, Cls_775 var1) {
        return var0.id_2266(var1);
    }

    private static Cls_508 id_0975() {
        return Cls_508.id_8485();
    }

    private double id_11125(Cls_356 var1, Cls_356 var2) {
        return Math.hypot(MathHelper.abs(this.id_9956(id_11126(var1), var2.id_4529())), id_11127(this.id_9956(var1.id_6263(), var2.id_6263())));
    }

    public void id_11128(Cls_356 var1) {
        this.id_11102 = var1;
    }

    public void id_11129(Cls_356 var1) {
        this.id_7477 = var1;
    }

    private static float id_11109(ClientPlayerEntity var0) {
        return var0.getPitch();
    }

    private static Vec2f id_11107(ClientPlayerEntity var0) {
        return var0.getRotationClient();
    }

    private static void id_2742(Cls_767 var0, Cls_335 var1, Cls_084 var2, Object var3) {
        var0.id_11110(var1, var2, var3);
    }

    public Cls_335 id_11130() {
        return this.id_11083;
    }

    private static boolean id_11111() {
        return Cls_834.id_0025();
    }

    private static Cls_377 id_5823(Cls_426 var0, Cls_775 var1) {
        return var0.id_2266(var1);
    }

    private static Object id_11120(Cls_335 var0) {
        return var0.Cls_278();
    }

    private static float id_11127(float var0) {
        return MathHelper.abs(var0);
    }

    private static float id_11114(ClientPlayerEntity var0) {
        return var0.getYaw();
    }

    private static void id_11118(Cls_389 var0, int var1) {
        var0.id_6728(var1);
    }

    private static Cls_356 id_11116(Cls_356 var0) {
        return var0.id_6269();
    }

    private static double id_11113(Cls_767 var0, Cls_356 var1, Cls_356 var2) {
        return var0.id_11125(var1, var2);
    }

    private static float id_11126(Cls_356 var0) {
        return var0.id_4529();
    }

    private static int id_11115(float var0) {
        return Math.round(var0);
    }

    private static Cls_356 id_11117(Cls_335 var0, Cls_356 var1, boolean var2) {
        return var0.id_6022(var1, var2);
    }

    public Cls_356 id_11131() {
        if (mc.player == null) {
            return Cls_356.id_6260;
        } else {
            return this.id_11102 != null ? this.id_11102 : Cls_449.id_6030(mc.player.getRotationClient());
        }
    }
}
