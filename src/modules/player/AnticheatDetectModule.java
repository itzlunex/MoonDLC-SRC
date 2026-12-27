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

@ModuleInfo(name = "Anticheat Detect", category = ModuleCategory.id_2774, desc = "Detects server anticheat from packets, brand and text hints")
public class AnticheatDetectModule extends ModuleBase {
    private final Cls_366 id_1298 = new Cls_366(this, "Samples")
        .id_0154(4.0F)
        .id_0155(16.0F)
        .id_0156(1.0F)
        .id_0157(8.0F);
    private final Cls_214 id_9333 = new Cls_214(this, "Brand").id_0305(true);
    private final Cls_214 id_8312 = new Cls_214(this, "Text Hints").id_0305(true);
    private final Cls_214 id_10389 = new Cls_214(this, "Notify").id_0305(true);
    private final Cls_214 id_10390 = new Cls_214(this, "Auto Disable").id_0305(false);
    private final List<Integer> id_10391 = new ArrayList<>();
    private String id_10392 = "";
    private String id_7461 = "";
    private int id_4750;
    private boolean id_10393;
    private final Cls_255<Cls_261> id_3745 = this::id_10394;
    private static final int id_10395 = 591688510;
    private static final int id_10396 = -758776351;

    @Override
    public void nt() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_10398();
        this.id_10393 = mc.player != null && mc.world != null;
        this.id_2587();
    }

    @Override
    public void nc() {
        this.id_10398();
    }

    private void id_9208(String var1, int var2) {
        if (var1 != null && !var1.isBlank()) {
            if (var2 >= this.id_4750 || !this.id_7461.equals(var1)) {
                boolean var3 = !this.id_7461.equals(var1) || var2 > this.id_4750;
                this.id_7461 = var1;
                this.id_4750 = Math.max(this.id_4750, var2);
                if (var3 && this.id_10389.id_0179()) {
                    String var4 = var1 + " (" + this.id_4750 + "%)";
                    if (mc.player != null) {
                        mc.player.sendMessage(Text.literal(Formatting.GRAY + "Anticheat detected: " + Formatting.WHITE + var4), false);
                    }

                    Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_3476, var4);
                }

                if (this.id_10390.id_0179() && this.id_4750 >= (80)) {
                    this.id_2790();
                }
            }
        }
    }

    private Cls_164 id_5936() {
        if (this.id_10391.size() < 5) {
            return null;
        }

        ArrayList var1 = new ArrayList();

        for (int var2 = 1; var2 < this.id_10391.size(); var2++) {
            var1.add((Integer)this.id_10391.get(var2) - (Integer)this.id_10391.get(var2 - 1));
        }

        int var5 = (Integer)this.id_10391.get(0);
        if (this.id_10402(var1, 1)) {
            if (this.id_5012(var5, -23780, -23750)) {
                return new Cls_164("Vulcan", 88);
            } else if (this.id_5012(var5, 90, 110)
                || this.id_5012(var5, -20010, -19990)) {
                return new Cls_164("Matrix", 86);
            } else if (this.id_5012(var5, -32780, -32750)) {
                return new Cls_164("Grizzly", 82);
            } else {
                return this.id_5012(var5, -30780, -30750)
                    ? new Cls_164("Vulcan", 78)
                    : new Cls_164("Verus", 68);
            }
        } else if (this.id_10402(var1, -1)) {
            if (this.id_5012(var5, -8, 2)) {
                return new Cls_164("Grim", 85);
            } else if (this.id_5012(var5, -3005, -2990)) {
                return new Cls_164("Karhu", 82);
            } else {
                return var5 < (-3000)
                    ? new Cls_164("Intave", 78)
                    : new Cls_164("Polar", 70);
            }
        } else if (((Integer)this.id_10391.get(0)).equals(this.id_10391.get(1)) && this.id_6891(2, 1)) {
            return new Cls_164("Verus", 82);
        } else if ((Integer)var1.get(0) >= 100 && (Integer)var1.get(1) == -1 && this.id_10403(2, -1)) {
            return new Cls_164("Grim / Polar", 75);
        } else if (var5 < -3000 && this.id_10391.contains(0)) {
            return new Cls_164("Intave", 70);
        } else {
            return this.id_10391.size() >= 4
                    && this.id_10391.get(0) == -30767
                    && this.id_10391.get(1) == -30766
                    && this.id_10391.get(2) == -25767
                    && this.id_6891(3, 1)
                ? new Cls_164("Old Vulcan", 88)
                : null;
        }
    }

    private void id_2587() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        String var1 = mc.getCurrentServerEntry() != null ? this.id_10404(mc.getCurrentServerEntry().address) : "";
        if (!var1.isEmpty()) {
            if (var1.contains("hypixel")) {
                this.id_9208("Watchdog", 90);
            } else if (!var1.contains("grim") && !var1.contains("grimac")) {
                if (var1.contains(id_10406("ꮄ剬竌ʬष㆓", Integer.reverse(203800196) ^ -1700087103, 1674122400, 576007226))) {
                    this.id_9208("Vulcan", 85);
                } else if (var1.contains("matrix")) {
                    this.id_9208("Matrix", 85);
                } else if (var1.contains(id_10406("䛇伳ញ翫②", -1951963743, Integer.rotateLeft(-55484776, 4), 576007226))) {
                    this.id_9208("Polar", 80);
                }
            } else {
                this.id_9208("Grim", 85);
            }
        }
    }

    private boolean id_5012(int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1 >= var2 && var1 <= var3;
        }
    }

    private void id_10409(String var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        String var2 = this.id_10404(var1);
        if (!var2.isEmpty()) {
            if (var2.contains("grimac") || var2.contains("grim anti".concat("cheat")) || var2.contains("[grim")) {
                this.id_9208("Grim", 95);
            } else if (var2.contains("vulcan")) {
                this.id_9208("Vulcan", 95);
            } else if (var2.contains("matrix")) {
                this.id_9208(
                    id_10406(
                        "ᖀే⓫㲂뜀⾺",
                        Integer.rotateLeft(-939772623, 2),
                        1443327276,
                        -20913231
                    ),
                    95
                );
            } else if (var2.contains("polar")) {
                this.id_9208(
                    id_10406("甠賴ꑎ尬ឦ", -1509044947, 324715730, Integer.rotateLeft(-654352271, 9)),
                    90
                );
            } else if (var2.contains("karhu")) {
                this.id_9208("Karhu", 90);
            } else if (var2.contains("intave")) {
                this.id_9208("Intave", 90);
            } else if (var2.contains("watchdog")) {
                this.id_9208("Watchdog", 90);
            } else if (var2.contains("verus")) {
                this.id_9208("Verus", 85);
            } else if (var2.contains("aac")) {
                this.id_9208("AAC", 80);
            } else if (var2.contains("ncp") || var2.contains("no cheat plus") || var2.contains("nocheatplus")) {
                this.id_9208("NoCheatPlus", 80);
            }
        }
    }

    private void id_10394(Cls_261 var1) {
        if (var1.id_1704() instanceof GameJoinS2CPacket) {
            this.id_10398();
            this.id_10393 = true;
            this.id_2587();
        } else {
            if (this.id_9333.id_0179() && var1.id_1704() instanceof CustomPayloadS2CPacket var2 && var2.payload() instanceof BrandCustomPayload var3) {
                this.id_10392 = this.id_10404(var3.brand());
                this.NitroFireworkModule();
            }

            if (this.id_10393 && var1.id_1704() instanceof CommonPingS2CPacket var8) {
                this.Cls_792(var8.getParameter());
            }

            if (this.id_8312.id_0179()) {
                if (var1.id_1704() instanceof GameMessageS2CPacket var9) {
                    this.id_10409(var9.content().getString());
                } else if (var1.id_1704() instanceof ProfilelessChatMessageS2CPacket var11) {
                    this.id_10409(var11.message().getString());
                } else if (var1.id_1704() instanceof PlayerListHeaderS2CPacket var13) {
                    this.id_10409(var13.header().getString() + " " + var13.footer().getString());
                }
            }
        }
    }

    private void Cls_792(int var1) {
        this.id_10391.add((Integer)var1);
        int var2 = Math.round(this.id_1298.id_0175());
        if (this.id_10391.size() > var2) {
            this.id_10391.remove(0);
        }

        if (this.id_10391.size() >= Math.min(5, var2)) {
            Cls_164 var3 = this.id_5936();
            if (var3 != null) {
                this.id_9208(var3.name(), var3.confidence());
            }
        }
    }

    private void NitroFireworkModule() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (!this.id_10392.isEmpty()) {
            if (this.id_10392.contains("paper")
                || this.id_10392.contains("purpur")
                || this.id_10392.contains(id_10406("뱓떻洛պừᙛ", 1229409183, Integer.reverse(1561706613) ^ -997725781, -1907945913))) {
                this.id_9208("Server brand: " + this.id_10392, 25);
            }

            this.id_10409(this.id_10392);
        }
    }

    private boolean id_10403(int var1, int var2) {
        for (int var3 = var1; var3 < this.id_10391.size() - 1; var3++) {
            if ((Integer)this.id_10391.get(var3 + 1) - (Integer)this.id_10391.get(var3) != var2) {
                int var9 = 0;
                if (Cls_834.id_0661() == 0) {
                    var9 = 0 ^ 16286;
                }

                return var9 != 0;
            }
        }

        return true;
    }

    private boolean id_10402(List<Integer> var1, int var2) {
        if (var1.isEmpty()) {
            return false;
        }

        for (int var4 : var1) {
            if (var4 != var2) {
                return false;
            }
        }

        return true;
    }

    private boolean id_6891(int var1, int var2) {
        for (int var3 = var1 + 1; var3 < this.id_10391.size(); var3++) {
            if ((Integer)this.id_10391.get(var3) - (Integer)this.id_10391.get(var3 - 1) != var2) {
                int var9 = 0;
                if (Cls_834.id_0661() == 0) {
                    var9 = 0 ^ 29935;
                }

                return var9 != 0;
            }
        }

        return true;
    }

    private void id_10398() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_10391.clear();
        this.id_10392 = "";
        this.id_7461 = "";
        this.id_4750 = 0;
        this.id_10393 = false;
    }

    private String id_10404(String var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1 == null ? "" : var1.toLowerCase(Locale.ROOT).replace("§", "").trim();
        }
    }

    private static String id_10406(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1132216463 ^ var2 - var5) + id_10396, 21) ^ id_10395 + var5 * 1197404055);
        }

        return new String(var4);
    }
}
