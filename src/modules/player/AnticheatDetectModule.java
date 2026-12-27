package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListHeaderS2CPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
import net.minecraft.network.packet.BrandCustomPayload;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Anticheat Detect", category = ModuleCategory.PLAYER, desc = "Detects server anticheat from packets, brand and text hints")
public class AnticheatDetectModule extends ModuleBase {
    private final SliderSetting samples = new SliderSetting(this, "Samples")
        .min(4.0F)
        .max(16.0F)
        .step(1.0F)
        .defaultValue(8.0F);
    private final BooleanSetting brand = new BooleanSetting(this, "Brand").defaultValue(true);
    private final BooleanSetting textHints = new BooleanSetting(this, "Text Hints").defaultValue(true);
    private final BooleanSetting notify = new BooleanSetting(this, "Notify").defaultValue(true);
    private final BooleanSetting autoDisable = new BooleanSetting(this, "Auto Disable").defaultValue(false);
    private final List<Integer> list = new ArrayList<>();
    private String address = "";
    private String name2 = "";
    private int id_4750;
    private boolean id_10393;
    private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    private static final int id_10395 = 591688510;
    private static final int id_10396 = -758776351;

    @Override
    public void onEnable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.reset();
        this.id_10393 = mc.player != null && mc.world != null;
        this.reportAnticheat();
    }

    @Override
    public void onDisable() {
        this.reset();
    }

    private void reportAnticheat(String name, int confidence) {
        if (name != null && !name.isBlank()) {
            if (confidence >= this.id_4750 || !this.name2.equals(name)) {
                boolean var3 = !this.name2.equals(name) || confidence > this.id_4750;
                this.name2 = name;
                this.id_4750 = Math.max(this.id_4750, confidence);
                if (var3 && this.notify.isEnabled()) {
                    String message = name + " (" + this.id_4750 + "%)";
                    if (mc.player != null) {
                        mc.player.sendMessage(Text.literal(Formatting.GRAY + "Anticheat detected: " + Formatting.WHITE + message), false);
                    }

                    Moondlc.getInstance().getNotificationManager().add(NotificationType.INFO, message);
                }

                if (this.autoDisable.isEnabled() && this.id_4750 >= 80) {
                    this.disable();
                }
            }
        }
    }

    private AnticheatMatch getAnticheatMatch() {
        if (this.list.size() < 5) {
            return null;
        }

        ArrayList list = new ArrayList();

        for (int i = 1; i < this.list.size(); i++) {
            list.add((Integer)this.list.get(i) - (Integer)this.list.get(i - 1));
        }

        int list2 = (Integer)this.list.get(0);
        if (this.allEqual(list, 1)) {
            if (this.isBetween(list2, -23780, -23750)) {
                return new AnticheatMatch("Vulcan", 88);
            } else if (this.isBetween(list2, 90, 110)
                || this.isBetween(list2, -20010, -19990)) {
                return new AnticheatMatch("Matrix", 86);
            } else if (this.isBetween(list2, -32780, -32750)) {
                return new AnticheatMatch("Grizzly", 82);
            } else {
                return this.isBetween(list2, -30780, -30750)
                    ? new AnticheatMatch("Vulcan", 78)
                    : new AnticheatMatch("Verus", 68);
            }
        } else if (this.allEqual(list, -1)) {
            if (this.isBetween(list2, -8, 2)) {
                return new AnticheatMatch("Grim", 85);
            } else if (this.isBetween(list2, -3005, -2990)) {
                return new AnticheatMatch("Karhu", 82);
            } else {
                return list2 < (-3000)
                    ? new AnticheatMatch("Intave", 78)
                    : new AnticheatMatch("Polar", 70);
            }
        } else if (((Integer)this.list.get(0)).equals(this.list.get(1)) && this.id_6891(2, 1)) {
            return new AnticheatMatch("Verus", 82);
        } else if ((Integer)list.get(0) >= 100 && (Integer)list.get(1) == -1 && this.id_10403(2, -1)) {
            return new AnticheatMatch("Grim / Polar", 75);
        } else if (list2 < -3000 && this.list.contains(0)) {
            return new AnticheatMatch("Intave", 70);
        } else {
            return this.list.size() >= 4
                    && this.list.get(0) == -30767
                    && this.list.get(1) == -30766
                    && this.list.get(2) == -25767
                    && this.id_6891(3, 1)
                ? new AnticheatMatch("Old Vulcan", 88)
                : null;
        }
    }

    private void reportAnticheat() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        String text = mc.getCurrentServerEntry() != null ? this.normalizeAddress(mc.getCurrentServerEntry().address) : "";
        if (!text.isEmpty()) {
            if (text.contains("hypixel")) {
                this.reportAnticheat("Watchdog", 90);
            } else if (!text.contains("grim") && !text.contains("grimac")) {
                if (text.contains("vulcan")) {
                    this.reportAnticheat("Vulcan", 85);
                } else if (text.contains("matrix")) {
                    this.reportAnticheat("Matrix", 85);
                } else if (text.contains("polar")) {
                    this.reportAnticheat("Polar", 80);
                }
            } else {
                this.reportAnticheat("Grim", 85);
            }
        }
    }

    private boolean isBetween(int list2, int var2, int var3) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return list2 >= var2 && list2 <= var3;
        }
    }

    private void reportAnticheat(String address) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        String text = this.normalizeAddress(address);
        if (!text.isEmpty()) {
            if (text.contains("grimac") || text.contains("grim anticheat") || text.contains("[grim")) {
                this.reportAnticheat("Grim", 95);
            } else if (text.contains("vulcan")) {
                this.reportAnticheat("Vulcan", 95);
            } else if (text.contains("matrix")) {
                this.reportAnticheat(
                    "Matrix",
                    95
                );
            } else if (text.contains("polar")) {
                this.reportAnticheat(
                    "Polar",
                    90
                );
            } else if (text.contains("karhu")) {
                this.reportAnticheat("Karhu", 90);
            } else if (text.contains("intave")) {
                this.reportAnticheat("Intave", 90);
            } else if (text.contains("watchdog")) {
                this.reportAnticheat("Watchdog", 90);
            } else if (text.contains("verus")) {
                this.reportAnticheat("Verus", 85);
            } else if (text.contains("aac")) {
                this.reportAnticheat("AAC", 80);
            } else if (text.contains("ncp") || text.contains("no cheat plus") || text.contains("nocheatplus")) {
                this.reportAnticheat("NoCheatPlus", 80);
            }
        }
    }

    private void onPacketReceive(PacketReceiveEvent event) {
        if (event.getPacket() instanceof GameJoinS2CPacket) {
            this.reset();
            this.id_10393 = true;
            this.reportAnticheat();
        } else {
            if (this.brand.isEnabled() && event.getPacket() instanceof CustomPayloadS2CPacket packet && packet.payload() instanceof BrandCustomPayload brandCustomPayload) {
                this.address = this.normalizeAddress(brandCustomPayload.brand());
                this.NitroFireworkModule();
            }

            if (this.id_10393 && event.getPacket() instanceof CommonPingS2CPacket packet2) {
                this.reportAnticheat(packet2.getParameter());
            }

            if (this.textHints.isEnabled()) {
                if (event.getPacket() instanceof GameMessageS2CPacket packet3) {
                    this.reportAnticheat(packet3.content().getString());
                } else if (event.getPacket() instanceof ProfilelessChatMessageS2CPacket packet4) {
                    this.reportAnticheat(packet4.message().getString());
                } else if (event.getPacket() instanceof PlayerListHeaderS2CPacket packet5) {
                    this.reportAnticheat(packet5.header().getString() + " " + packet5.footer().getString());
                }
            }
        }
    }

    private void reportAnticheat(int parameter) {
        this.list.add((Integer)parameter);
        int samples = Math.round(this.samples.getValue());
        if (this.list.size() > samples) {
            this.list.remove(0);
        }

        if (this.list.size() >= Math.min(5, samples)) {
            AnticheatMatch anticheatMatch = this.getAnticheatMatch();
            if (anticheatMatch != null) {
                this.reportAnticheat(anticheatMatch.name(), anticheatMatch.confidence());
            }
        }
    }

    private void NitroFireworkModule() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (!this.address.isEmpty()) {
            if (this.address.contains("paper")
                || this.address.contains("purpur")
                || this.address.contains("spigot")) {
                this.reportAnticheat("Server brand: " + this.address, 25);
            }

            this.reportAnticheat(this.address);
        }
    }

    private boolean id_10403(int i2, int var2) {
        for (int i = i2; i < this.list.size() - 1; i++) {
            if ((Integer)this.list.get(i + 1) - (Integer)this.list.get(i) != var2) {
                int var9 = 0;
                if (LauncherSession.getStateCode() == 0) {
                    var9 = 0 ^ 16286;
                }

                return var9 != 0;
            }
        }

        return true;
    }

    private boolean allEqual(List<Integer> list, int var2) {
        if (list.isEmpty()) {
            return false;
        }

        for (int var4 : list) {
            if (var4 != var2) {
                return false;
            }
        }

        return true;
    }

    private boolean id_6891(int var1, int var2) {
        for (int i = var1 + 1; i < this.list.size(); i++) {
            if ((Integer)this.list.get(i) - (Integer)this.list.get(i - 1) != var2) {
                int var9 = 0;
                if (LauncherSession.getStateCode() == 0) {
                    var9 = 0 ^ 29935;
                }

                return var9 != 0;
            }
        }

        return true;
    }

    private void reset() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.list.clear();
        this.address = "";
        this.name2 = "";
        this.id_4750 = 0;
        this.id_10393 = false;
    }

    private String normalizeAddress(String address) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return address == null ? "" : address.toLowerCase(Locale.ROOT).replace("§", "").trim();
        }
    }
}
