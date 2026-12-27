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

@ModuleInfo(name = "Disabler", category = ModuleCategory.PLAYER, desc = "Packet and movement spoofs for specific anticheats")
public class DisablerModule extends ModuleBase {
    private final BooleanSetting funSky = new BooleanSetting(this, "FunSky").defaultValue(false);
    private final BooleanSetting cancelHandSwing = new BooleanSetting(this, "CancelHandSwing").defaultValue(false);
    private final BooleanSetting cancelPlayerAction = new BooleanSetting(this, "CancelPlayerAction").defaultValue(false);
    private final BooleanSetting noSprint = new BooleanSetting(this, "NoSprint").defaultValue(false);
    private final BooleanSetting pingSpoof = new BooleanSetting(this, "PingSpoof").defaultValue(false);
    private final SliderSetting delay = new SliderSetting(this, "Delay", this::id_7253)
        .min(100.0F)
        .max(4000.0F)
        .step(50.0F)
        .defaultValue(1000.0F);
    private final BooleanSetting royalPixels = new BooleanSetting(this, "RoyalPixels").defaultValue(false);
    private final BooleanSetting noRotationDisabler = new BooleanSetting(this, "NoRotationDisabler").defaultValue(false);
    private final ModeSetting rotMode = new ModeSetting(this, "RotMode", this::id_7026);
    private final ModeOption zero = new ModeOption(this.rotMode, "Zero");
    private final ModeOption offsetYaw = new ModeOption(this.rotMode, "OffsetYaw");
    private final SliderSetting offsetAmount = new SliderSetting(this, "OffsetAmount", this::id_8720)
        .min(-180.0F)
        .max(180.0F)
        .step(1.0F)
        .defaultValue(6.0F);
    private final BooleanSetting matrixElytraSpoofs = new BooleanSetting(this, "MatrixElytraSpoofs").defaultValue(false);
    private final BooleanSetting hac = new BooleanSetting(this, "HAC").defaultValue(false);
    private final BooleanSetting aac5 = new BooleanSetting(this, "AAC5").defaultValue(false);
    private final List<PendingPing> pendingPings = new ArrayList<>();
    private long lastTime;
    private long lastTime2;
    private long lastTime3;
    private boolean allowFlying;
    private boolean flying;
    private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    private final EventListener<PacketSendEvent> packetSendListener = this::onPacketSend;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_8729 = 1193948338;
    private static final int id_8730 = 430810823;

    @Override
    public void onEnable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.pendingPings.clear();
        this.lastTime = 0L;
        this.lastTime2 = 0L;
        this.lastTime3 = 0L;
        if (mc.player != null) {
            this.allowFlying = mc.player.getAbilities().allowFlying;
            this.flying = mc.player.getAbilities().flying;
        }
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.flushPings();
        if (mc.player != null) {
            mc.player.getAbilities().allowFlying = this.allowFlying;
            mc.player.getAbilities().flying = this.flying;
        }
    }

    private boolean id_8720() {
        int var5 = this.noRotationDisabler.isEnabled() && this.offsetYaw.isSelected() ? 0 : 1;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 12397;
        }

        return var5 != 0;
    }

    private boolean id_7026() {
        return !this.noRotationDisabler.isEnabled();
    }

    private Packet computePacket(PlayerMoveC2SPacket packet) {
        float yaw = this.offsetYaw.isSelected() ? packet.getYaw(mc.player.getYaw()) + this.offsetAmount.getValue() : 0.0F;
        float pitch = this.offsetYaw.isSelected() ? packet.getPitch(mc.player.getPitch()) : 0.0F;
        return (Packet)(packet.changesPosition()
            ? new Full(
                packet.getX(mc.player.getX()),
                packet.getY(mc.player.getY()),
                packet.getZ(mc.player.getZ()),
                yaw,
                pitch,
                packet.isOnGround(),
                mc.player.horizontalCollision
            )
            : new LookAndOnGround(yaw, pitch, packet.isOnGround(), mc.player.horizontalCollision));
    }

    private void flushPendingPings() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (!this.pingSpoof.isEnabled()) {
            this.flushPings();
        } else {
            long now = System.currentTimeMillis();
            Iterator iterator = this.pendingPings.iterator();

            while (iterator.hasNext()) {
                PendingPing pendingPing = (PendingPing)iterator.next();
                if (now >= pendingPing.sendTime) {
                    if (mc.getNetworkHandler() != null) {
                        mc.getNetworkHandler().sendPacket(new CommonPongC2SPacket(pendingPing.parameter));
                    }

                    iterator.remove();
                }
            }
        }
    }

    private boolean id_7253() {
        return !this.pingSpoof.isEnabled();
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            if (this.funSky.isEnabled() && mc.player.isOnGround()) {
                double x = Math.floor(mc.player.getX()) + 0.5;
                double z = Math.floor(mc.player.getZ()) + 0.5;
                mc.player.setPosition(x, mc.player.getY(), z);
            }

            if (this.royalPixels.isEnabled()) {
                mc.player.getAbilities().allowFlying = true;
            }

            if (this.matrixElytraSpoofs.isEnabled()
                && mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
                && !mc.player.isOnGround()
                && System.currentTimeMillis() - this.lastTime >= 250L) {
                if (mc.getNetworkHandler() != null) {
                    mc.getNetworkHandler().sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_FALL_FLYING));
                }

                this.lastTime = System.currentTimeMillis();
            }

            if (this.hac.isEnabled() && System.currentTimeMillis() - this.lastTime2 >= 200L) {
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

                this.lastTime2 = System.currentTimeMillis();
            }

            if (this.aac5.isEnabled() && System.currentTimeMillis() - this.lastTime3 >= 450L) {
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

                this.lastTime3 = System.currentTimeMillis();
            }

            this.flushPendingPings();
        } else {
            this.pendingPings.clear();
        }
    }

    private void onPacketReceive(PacketReceiveEvent event) {
        if (!event.isCancelled() && mc.player != null) {
            if (this.pingSpoof.isEnabled() && event.getPacket() instanceof CommonPingS2CPacket packet) {
                BacktrackModule backtrackModule = BacktrackModule.getInstance();
                if (backtrackModule.isEnabled() && (backtrackModule.id_4372() || backtrackModule.shouldHoldPackets())) {
                    return;
                }

                this.pendingPings.add(new PendingPing(packet.getParameter(), System.currentTimeMillis() + (long)this.delay.getValue()));
                event.cancel();
            }
        }
    }

    private void onPacketSend(PacketSendEvent event) {
        if (mc.player != null) {
            Packet packet = event.getPacket();
            if (this.cancelHandSwing.isEnabled() && packet instanceof HandSwingC2SPacket) {
                event.cancel();
            } else if (this.cancelPlayerAction.isEnabled() && packet instanceof PlayerActionC2SPacket) {
                event.cancel();
            } else if (this.noSprint.isEnabled() && packet instanceof ClientCommandC2SPacket packet2 && packet2.getMode() == Mode.START_SPRINTING) {
                event.cancel();
            } else {
                if (this.noRotationDisabler.isEnabled() && packet instanceof PlayerMoveC2SPacket packet3 && packet3.changesLook()) {
                    event.cancel();
                    if (mc.getNetworkHandler() != null) {
                        mc.getNetworkHandler().sendPacket(this.computePacket(packet3));
                    }
                }
            }
        }
    }

    private void flushPings() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        for (PendingPing pendingPing : this.pendingPings) {
            if (mc.getNetworkHandler() != null) {
                mc.getNetworkHandler().sendPacket(new CommonPongC2SPacket(pendingPing.parameter));
            }
        }

        this.pendingPings.clear();
    }
}
