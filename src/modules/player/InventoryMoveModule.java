package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.util.InputUtil.Key;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "InventoryMove", category = ModuleCategory.PLAYER, desc = "Lets you move while inventory screens are open")
public class InventoryMoveModule extends ModuleBase {
    private final BooleanSetting moveInInventory = new BooleanSetting(this, "Move In Inventory").defaultValue(true);
    private final BooleanSetting moveInClickGui = new BooleanSetting(this, "Move In Click GUI").defaultValue(true);
    private final Deque queue = new ArrayDeque();
    private InventoryMoveState idle = InventoryMoveState.IDLE;
    private KeyBinding[] keyBindings;
    private static InventoryMoveModule instance;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<PacketSendEvent> packetSendListener = this::onPacketSend;
    private static final int id_0999 = -1368039688;
    private static final int id_7103 = 1343052403;

    public InventoryMoveModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        if (!LauncherSession.isTampered()) {
            this.queue.clear();
            this.idle = InventoryMoveState.IDLE;
            this.releaseMovementKeys();
            return;
        }

        throw null;
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.sendQueuedPackets();
        this.idle = InventoryMoveState.IDLE;
        this.releaseMovementKeys();
    }

    public boolean id_1277() {
        return false;
    }

    private void onPacketSend(PacketSendEvent event) {
        if (mc.player != null && event.getPacket() instanceof ClickSlotC2SPacket packet) {
            if (this.isInventoryOpen() && (this.id_7321() || this.idle != InventoryMoveState.IDLE)) {
                this.queue.addLast(packet);
                event.cancel();
                this.idle = InventoryMoveState.STOPPING;
                this.releaseMovementKeys();
            }
        }
    }

    private void onTick(TickEvent event) {
        if (mc.player != null) {
            if (mc.world != null) {
                if (!this.isInventoryOpen()) {
                    if (!this.queue.isEmpty()) {
                        this.sendQueuedPackets();
                        this.idle = InventoryMoveState.IDLE;
                    }
                }

                if (this.idle == InventoryMoveState.STOPPING) {
                    this.releaseMovementKeys();
                    this.idle = InventoryMoveState.SENDING;
                    return;
                }

                if (this.idle == InventoryMoveState.SENDING) {
                    this.sendQueuedPackets();
                    this.idle = InventoryMoveState.IDLE;
                }

                if (!this.id_6405()) {
                    if (mc.currentScreen != null) {
                        this.releaseMovementKeys();
                    }
                } else {
                    this.id_8989();
                }

                return;
            }
        }

        this.queue.clear();
        this.idle = InventoryMoveState.IDLE;
        this.releaseMovementKeys();
    }

    public static InventoryMoveModule getInstance() {
        return instance;
    }

    private boolean id_7321() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return mc.player != null
            && mc.player.input != null
            && (mc.player.input.movementForward != 0.0F || mc.player.input.movementSideways != 0.0F);
    }

    private boolean isInventoryOpen() {
        return mc.currentScreen instanceof HandledScreen && !(mc.currentScreen instanceof CreativeInventoryScreen) && !(mc.currentScreen instanceof AnvilScreen);
    }

    private void releaseMovementKeys() {
        this.updateKeyBindings();
        if (this.keyBindings != null) {
            for (KeyBinding keyBinding : this.keyBindings) {
                keyBinding.setPressed(false);
            }
        }
    }

    private void updateKeyBindings() {
        if (this.keyBindings == null) {
            if (mc.options != null) {
                KeyBinding[] keyBindings = new KeyBinding[6];
                keyBindings[0] = mc.options.forwardKey;
                keyBindings[1] = mc.options.backKey;
                keyBindings[2] = mc.options.leftKey;
                keyBindings[3] = mc.options.rightKey;
                keyBindings[4] = mc.options.jumpKey;
                keyBindings[5] = mc.options.sprintKey;
                this.keyBindings = keyBindings;
            }
        }
    }

    private void id_8989() {
        this.updateKeyBindings();
        if (this.keyBindings != null) {
            long handle = mc.getWindow().getHandle();

            for (KeyBinding keyBinding : this.keyBindings) {
                keyBinding.setPressed(InputUtil.isKeyPressed(handle, keyBinding.getDefaultKey().getCode()));
            }
        }
    }

    private void sendQueuedPackets() {
        if (!this.queue.isEmpty()) {
            if (mc.getNetworkHandler() == null) {
                this.queue.clear();
                Moondlc.LOGGER
                    .warn(
                        "Discarded delayed inventory packets"
                    );
            } else {
                ClickSlotC2SPacket pollFirst;
                while ((pollFirst = (ClickSlotC2SPacket)this.queue.pollFirst()) != null) {
                    this.id_8994(pollFirst);
                }
            }
        }
    }

    private void id_8994(Packet packet) {
        if (mc.getNetworkHandler() != null) {
            boolean var2 = ModuleFlags.id_4385;
            ModuleFlags.id_4385 = true;

            try {
                mc.getNetworkHandler().sendPacket(packet);
            } catch (RuntimeException exception) {
                Moondlc.LOGGER.error("Failed to send a delayed inventory packet", exception);
            } finally {
                ModuleFlags.id_4385 = var2;
            }
        }
    }

    private boolean id_6405() {
        if (mc.currentScreen != null && !(mc.currentScreen instanceof ChatScreen) && !(mc.currentScreen instanceof SignEditScreen) && !(mc.currentScreen instanceof AnvilScreen)) {
            boolean var1 = this.isInventoryOpen() && this.moveInInventory.isEnabled();
            boolean var2 = mc.currentScreen instanceof ModernClickGuiScreen && this.moveInClickGui.isEnabled();
            return var1 || var2;
        } else {
            return false;
        }
    }
}
