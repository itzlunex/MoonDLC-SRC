package us.m0vy.moondlc.m0vyguard;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.render.VertexFormat.DrawMode;

@ModuleInfo(name = "Blink", category = ModuleCategory.MOVEMENT, desc = "Queues movement packets and releases them later")
public class BlinkModule extends ModuleBase {
    private final ModeSetting release = new ModeSetting(this, "Release");
    private final ModeOption manual = new ModeOption(this.release, "Manual");
    private final ModeOption pulse = new ModeOption(this.release, "Pulse");
    private final SliderSetting pulseDelay = new SliderSetting(this, "Pulse Delay", this::id_4715)
        .min(50.0F)
        .max(5000.0F)
        .step(50.0F)
        .defaultValue(750.0F);
    private final SliderSetting packetLimit = new SliderSetting(this, "Packet Limit")
        .min(20.0F)
        .max(1000.0F)
        .step(10.0F)
        .defaultValue(250.0F);
    private final BooleanSetting moveOnly = new BooleanSetting(this, "Move Only").defaultValue(true);
    private final BooleanSetting actions = new BooleanSetting(this, "Actions", this::isMoveOnly).defaultValue(false);
    private final BooleanSetting hurtRelease = new BooleanSetting(this, "Hurt Release").defaultValue(true);
    private final BooleanSetting render = new BooleanSetting(this, "Render").defaultValue(true);
    private final ColorSetting color = new ColorSetting(this, "Color", this::id_4721).defaultColor(ThemeColorSetting.color4);
    private final Queue queue = new ConcurrentLinkedQueue();
    private final Timer timer = new Timer();
    private Box box;
    private Vec3d zero = Vec3d.ZERO;
    private boolean flushing;
    private int hurtTime;
    private final EventListener<PacketSendEvent> packetSendListener = this::onPacketSend;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_2641 = -1389110377;
    private static final int id_4733 = -314412348;

    @Override
    public void onEnable() {
        this.queue.clear();
        this.timer.reset();
        this.storePosition();
        this.hurtTime = mc.player != null ? mc.player.hurtTime : 0;
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isVerified()) {
            this.flushPackets();
            this.queue.clear();
            this.box = null;
            this.zero = Vec3d.ZERO;
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private boolean id_4740(Packet packet) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            boolean var2 = packet instanceof PlayerMoveC2SPacket || packet instanceof PlayerInputC2SPacket || packet instanceof VehicleMoveC2SPacket;
            if (this.moveOnly.isEnabled()) {
                return var2;
            } else {
                return var2
                    ? true
                    : this.actions.isEnabled()
                        && (
                            packet instanceof PlayerActionC2SPacket
                                || packet instanceof PlayerInteractBlockC2SPacket
                                || packet instanceof PlayerInteractEntityC2SPacket
                                || packet instanceof PlayerInteractItemC2SPacket
                                || packet instanceof HandSwingC2SPacket
                                || packet instanceof UpdateSelectedSlotC2SPacket
                                || packet instanceof ClickSlotC2SPacket
                        );
            }
        }
    }

    private boolean id_4715() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.release.isSelected(this.pulse);
    }

    private void onRender3D(Render3DEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (this.render.isEnabled()) {
            if (this.box != null) {
                if (mc.player != null) {
                    if (this.zero != Vec3d.ZERO) {
                        ClientColor color = this.color.getColor();
                        ClientColor b = color.withAlpha(45.0F);
                        ClientColor b2 = color.withAlpha(230.0F);
                        WorldRenderUtil.beginWorldRendering(false);
                        event.getMatrices().push();
                        WorldRenderUtil.translateToWorldOrigin(event.getMatrices());
                        Tessellator tessellator = Tessellator.getInstance();
                        BufferBuilder buffer = tessellator.begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                        BoxOutlineRenderer.drawBox(event.getMatrices(), buffer, this.box, b);
                        WorldRenderUtil.drawBuffer(buffer);
                        BufferBuilder buffer2 = tessellator.begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
                        BoxOutlineRenderer.drawOutline(event.getMatrices(), buffer2, this.box, b2);
                        WorldRenderUtil.drawBuffer(buffer2);
                        event.getMatrices().pop();
                        WorldRenderUtil.endWorldRendering();
                        return;
                    }
                }
            }
        }
    }

    private void onTick(TickEvent event) {
        if (mc.player == null) {
            return;
        }

        if (this.hurtRelease.isEnabled()) {
            if (mc.player.hurtTime > this.hurtTime) {
                this.flushPackets();
            }
        }

        this.hurtTime = mc.player.hurtTime;
        if (this.release.isSelected(this.pulse)) {
            if (this.timer.hasElapsed((long)this.pulseDelay.getValue())) {
                this.flushPackets();
            }
        }
    }

    private boolean isMoveOnly() {
        return this.moveOnly.isEnabled();
    }

    private boolean id_4721() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.render.isEnabled();
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void flushPackets() {
        if (this.queue.isEmpty()) {
            this.timer.reset();
            this.storePosition();
        } else {
            this.flushing = true;

            while (true) {
                boolean var6 = false /* VF: Semaphore variable */;

                try {
                    var6 = true;
                    Packet packet;
                    if ((packet = (Packet)this.queue.poll()) == null) {
                        var6 = false;
                        break;
                    }

                    this.id_4746(packet);
                } finally {
                    if (var6) {
                        this.flushing = false;
                        this.timer.reset();
                        this.storePosition();
                    }
                }
            }

            this.flushing = false;
            this.timer.reset();
            this.storePosition();
        }
    }

    private void storePosition() {
        if (mc.player == null) {
            this.box = null;
            this.zero = Vec3d.ZERO;
        } else {
            this.box = mc.player.getBoundingBox();
            this.zero = mc.player.getPos();
        }
    }

    private void id_4746(Packet packet) {
        if (mc.getNetworkHandler() != null) {
            boolean var2 = ModuleFlags.id_4385;
            ModuleFlags.id_4385 = true;

            try {
                mc.getNetworkHandler().sendPacket(packet);
            } finally {
                ModuleFlags.id_4385 = var2;
            }
        }
    }

    private void onPacketSend(PacketSendEvent event) {
        if (!this.flushing && mc.player != null && !mc.isInSingleplayer()) {
            Packet packet = event.getPacket();
            if (this.id_4740(packet)) {
                this.queue.add(packet);
                event.cancel();
                if (this.queue.size() >= this.packetLimit.getValue()) {
                    this.flushPackets();
                }
            }
        }
    }
}
