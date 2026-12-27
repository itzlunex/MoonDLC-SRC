package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;

@ModuleInfo(name = "Disabler", category = ModuleCategory.id_2774, desc = "Packet and movement spoofs for specific anticheats")
public class DisablerModule extends ModuleBase {
    private final Cls_214 Cls_695 = new Cls_214(this, "FunSky").id_0305(false);
    private final Cls_214 Cls_050 = new Cls_214(this, "CancelHandSwing").id_0305(false);
    private final Cls_214 id_8713 = new Cls_214(this, "CancelPlayerAction").id_0305(false);
    private final Cls_214 id_8714 = new Cls_214(this, "NoSprint").id_0305(false);
    private final Cls_214 id_8715 = new Cls_214(this, "PingSpoof").id_0305(false);
    private final Cls_366 id_8716 = new Cls_366(this, "Delay", this::id_7253)
        .id_0154(100.0F)
        .id_0155(4000.0F)
        .id_0156(50.0F)
        .id_0157(1000.0F);
    private final Cls_214 id_8717 = new Cls_214(this, "RoyalPixels").id_0305(false);
    private final Cls_214 id_4089 = new Cls_214(this, "NoRotationDisabler").id_0305(false);
    private final Cls_575 id_0736 = new Cls_575(this, "RotMode", this::id_7026);
    private final Cls_743 id_8718 = new Cls_743(this.id_0736, "Zero");
    private final Cls_743 id_8719 = new Cls_743(this.id_0736, "OffsetYaw");
    private final Cls_366 id_0090 = new Cls_366(this, "OffsetAmount", this::id_8720)
        .id_0154(-180.0F)
        .id_0155(180.0F)
        .id_0156(1.0F)
        .id_0157(6.0F);
    private final Cls_214 id_8721 = new Cls_214(this, "MatrixElytraSpoofs").id_0305(false);
    private final Cls_214 id_8722 = new Cls_214(this, "HAC").id_0305(false);
    private final Cls_214 id_8723 = new Cls_214(this, "AAC5").id_0305(false);
    private final List<id_0672> id_3833 = new ArrayList<>();
    private long id_0786;
    private long id_8709;
    private long id_3165;
    private boolean id_6374;
    private boolean id_8724;
    private final Cls_255<Cls_261> id_1116 = this::id_8725;
    private final Cls_255<Cls_729> id_8726 = this::Cls_070;
    private final Cls_255<Cls_024> id_8727 = this::id_8728;
    private static final int id_8729 = 1193948338;
    private static final int id_8730 = 430810823;

    @Override
    public void nt() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_3833.clear();
        this.id_0786 = 0L;
        this.id_8709 = 0L;
        this.id_3165 = 0L;
        if (mc.player != null) {
            this.id_6374 = mc.player.getAbilities().allowFlying;
            this.id_8724 = mc.player.getAbilities().flying;
        }
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_3289();
        if (mc.player != null) {
            mc.player.getAbilities().allowFlying = this.id_6374;
            mc.player.getAbilities().flying = this.id_8724;
        }
    }

    private boolean id_8720() {
        int var5 = this.id_4089.id_0179() && this.id_8719.id_0328() ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 12397;
        }

        return var5 != 0;
    }

    private boolean id_7026() {
        return !this.id_4089.id_0179();
    }

    private Packet id_8735(PlayerMoveC2SPacket var1) {
        float var2 = this.id_8719.id_0328() ? var1.getYaw(mc.player.getYaw()) + this.id_0090.id_0175() : 0.0F;
        float var3 = this.id_8719.id_0328() ? var1.getPitch(mc.player.getPitch()) : 0.0F;
        return (Packet)(var1.changesPosition()
            ? new Full(
                var1.getX(mc.player.getX()),
                var1.getY(mc.player.getY()),
                var1.getZ(mc.player.getZ()),
                var2,
                var3,
                var1.isOnGround(),
                mc.player.horizontalCollision
            )
            : new LookAndOnGround(var2, var3, var1.isOnGround(), mc.player.horizontalCollision));
    }

    private void id_8736() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (!this.id_8715.id_0179()) {
            this.id_3289();
        } else {
            long var1 = System.currentTimeMillis();
            Iterator var3 = this.id_3833.iterator();

            while (var3.hasNext()) {
                id_0672 var4 = (id_0672)var3.next();
                if (var1 >= var4.id_8738) {
                    if (mc.getNetworkHandler() != null) {
                        mc.getNetworkHandler().sendPacket(new CommonPongC2SPacket(var4.id_8741));
                    }

                    var3.remove();
                }
            }
        }
    }

    private boolean id_7253() {
        return !this.id_8715.id_0179();
    }

    private void id_8728(Cls_024 var1) {
        if (mc.player != null && mc.world != null) {
            if (this.Cls_695.id_0179() && mc.player.isOnGround()) {
                double var2 = Math.floor(mc.player.getX()) + 0.5;
                double var4 = Math.floor(mc.player.getZ()) + 0.5;
                mc.player.setPosition(var2, mc.player.getY(), var4);
            }

            if (this.id_8717.id_0179()) {
                mc.player.getAbilities().allowFlying = true;
            }

            if (this.id_8721.id_0179()
                && mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
                && !mc.player.isOnGround()
                && System.currentTimeMillis() - this.id_0786 >= (250L)) {
                if (mc.getNetworkHandler() != null) {
                    mc.getNetworkHandler().sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_FALL_FLYING));
                }

                this.id_0786 = System.currentTimeMillis();
            }

            if (this.id_8722.id_0179() && System.currentTimeMillis() - this.id_8709 >= (200L)) {
                if (mc.getNetworkHandler() != null) {
                    mc.getNetworkHandler()
                        .sendPacket(
                            new PositionAndOnGround(
                                mc.player.getX(),
                                mc.player.getY() - 0.05,
                                mc.player.getZ(),
                                false,
                                mc.player.horizontalCollision
                            )
                        );
                }

                this.id_8709 = System.currentTimeMillis();
            }

            if (this.id_8723.id_0179() && System.currentTimeMillis() - this.id_3165 >= (450L)) {
                if (mc.getNetworkHandler() != null) {
                    mc.getNetworkHandler()
                        .sendPacket(
                            new PositionAndOnGround(
                                mc.player.getX(),
                                mc.player.getY() + 0.03,
                                mc.player.getZ(),
                                false,
                                mc.player.horizontalCollision
                            )
                        );
                    mc.getNetworkHandler()
                        .sendPacket(
                            new PositionAndOnGround(
                                mc.player.getX(), mc.player.getY(), mc.player.getZ(), false, mc.player.horizontalCollision
                            )
                        );
                }

                this.id_3165 = System.currentTimeMillis();
            }

            this.id_8736();
        } else {
            this.id_3833.clear();
        }
    }

    private void id_8725(Cls_261 var1) {
        if (!var1.id_4319() && mc.player != null) {
            if (this.id_8715.id_0179() && var1.id_1704() instanceof CommonPingS2CPacket var3) {
                BacktrackModule var4 = BacktrackModule.id_4392();
                if (var4.id_0007() && (var4.id_4372() || var4.id_4332())) {
                    return;
                }

                this.id_3833.add(new id_0672(var3.getParameter(), System.currentTimeMillis() + (long)this.id_8716.id_0175()));
                var1.id_4322();
            }
        }
    }

    private void Cls_070(Cls_729 var1) {
        if (mc.player != null) {
            Packet var2 = var1.id_2280();
            if (this.Cls_050.id_0179() && var2 instanceof HandSwingC2SPacket) {
                var1.id_4322();
            } else if (this.id_8713.id_0179() && var2 instanceof PlayerActionC2SPacket) {
                var1.id_4322();
            } else if (this.id_8714.id_0179() && var2 instanceof ClientCommandC2SPacket var3 && var3.getMode() == Mode.START_SPRINTING) {
                var1.id_4322();
            } else {
                if (this.id_4089.id_0179() && var2 instanceof PlayerMoveC2SPacket var6 && var6.changesLook()) {
                    var1.id_4322();
                    if (mc.getNetworkHandler() != null) {
                        mc.getNetworkHandler().sendPacket(this.id_8735(var6));
                    }
                }
            }
        }
    }

    private void id_3289() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        for (id_0672 var2 : this.id_3833) {
            if (mc.getNetworkHandler() != null) {
                mc.getNetworkHandler().sendPacket(new CommonPongC2SPacket(var2.id_8741));
            }
        }

        this.id_3833.clear();
    }
}
