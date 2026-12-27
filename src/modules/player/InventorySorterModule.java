package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.text.MutableText;
import net.minecraft.client.network.ClientPlayerInteractionManager;

@ModuleInfo(name = "Inventory Sorter", category = ModuleCategory.id_2774, desc = "Restores your inventory layout from a saved layout")
public class InventorySorterModule extends ModuleBase {
    private static Gson id_10183 = new com.google.gson.GsonBuilder().setPrettyPrinting().create();
    private final Path id_9549 = Path.of(Cls_096.id_0913, "inventory_sorter_layout.json");
    private final Cls_095 id_4314 = new Cls_095(this, "Save Layout Key");
    private final Cls_095 id_4193 = new Cls_095(this, "Load Layout Key");
    private final Cls_742 id_10184 = new Cls_742(this, "Save Layout").id_10185(this::id_2911);
    private final Cls_742 id_2313 = new Cls_742(this, "Load Layout").id_10185(this::id_10186);
    private final Cls_575 id_10187 = new Cls_575(this, "Speed Mode");
    private final Cls_743 id_0969 = new Cls_743(this.id_10187, "Instant").id_1416();
    private final Cls_743 id_10188 = new Cls_743(this.id_10187, "Delayed");
    private final Cls_366 id_10189 = new Cls_366(this, "Instant Actions", this::id_9623)
        .id_0154(1.0F)
        .id_0155(120.0F)
        .id_0156(1.0F)
        .id_0157(60.0F);
    private final Cls_366 id_10190 = new Cls_366(this, "Actions Per Tick", this::id_10191)
        .id_0154(1.0F)
        .id_0155(10.0F)
        .id_0156(1.0F)
        .id_0157(1.0F);
    private final Cls_366 id_8227 = new Cls_366(this, "Delay Ticks", this::id_10192).id_0154(0.0F).id_0155(20.0F).id_0156(1.0F).id_0157(2.0F);
    private final Cls_575 id_7955 = new Cls_575(this, "Extra Items");
    private final Cls_743 id_10193 = new Cls_743(this.id_7955, "Keep").id_1416();
    private final Cls_743 id_6704 = new Cls_743(this.id_7955, "Move To Empty");
    private final Cls_743 id_10142 = new Cls_743(this.id_7955, "Drop");
    private final Cls_214 id_10194 = new Cls_214(this, "Restore Empty Slots").id_0305(true);
    private final Cls_214 id_10195 = new Cls_214(this, "Include Armor").id_0305(true);
    private final Cls_214 id_10196 = new Cls_214(this, "Include Offhand").id_0305(true);
    private final Cls_214 id_6551 = new Cls_214(this, "Exact Item Data").id_0305(false);
    private final Cls_214 id_10197 = new Cls_214(this, "Allow Inventory Screen").id_0305(true);
    private final Cls_214 id_9547 = new Cls_214(this, "Stop On Container").id_0305(true);
    private final Map<Object, Cls_532> id_3313 = new LinkedHashMap<>();
    private boolean id_6721;
    private boolean id_9699;
    private boolean id_0055;
    private int id_1261;
    private int id_9219;
    private final Cls_255<Cls_024> id_0067 = this::id_10198;
    private static final int id_6939 = -1475863182;
    private static final int id_10199 = -1262665887;

    public InventorySorterModule() {
        this.id_0280(false);
    }

    @Override
    public void nc() {
        this.id_0055 = false;
        this.id_1261 = 0;
        this.id_9219 = 0;
    }

    private static String id_9991(String var0, int var1, int var2, int var3) {
        return id_7423(var0, var1, var2, var3);
    }

    private ItemStack Cls_482(int var1) {
        ItemStack var2 = null;

        if (Cls_834.id_0021()) {
            block1: {
                if (mc.player != null) {
                    if (mc.player.playerScreenHandler != null) {
                        if (var1 >= 0) {
                            if (!(var1 >= mc.player.playerScreenHandler.slots.size())) {
                                var2 = id_3215(mc.player.playerScreenHandler, var1).getStack();
                                break block1;
                            }
                        }

                        var2 = ItemStack.EMPTY;
                        break block1;
                    }
                }

                var2 = ItemStack.EMPTY;
            }

            return var2;
        }

        id_10201();
        throw null;
    }

    private boolean id_10202(boolean var1) {
        boolean var2 = false;

        block1: {
            if (mc.player != null) {
                if (mc.world != null) {
                    if (mc.interactionManager != null) {
                        if (mc.currentScreen instanceof CreativeInventoryScreen) {
                            if (var1) {
                                id_10204(Text.literal("Inventory Sorter does not support creative inventory."));
                            }

                            var2 = false;
                            break block1;
                        }

                        block3: {
                            block2: {
                                if (mc.currentScreen != null) {
                                    if (this.id_10197.id_0179()) {
                                        if (mc.currentScreen instanceof InventoryScreen) {
                                            if (mc.player.currentScreenHandler == mc.player.playerScreenHandler) {
                                                break block2;
                                            }

                                            break block3;
                                        }
                                    }

                                    if (var1) {
                                        id_0847.id_4240(
                                            id_7811(
                                                "Open only normal inventory or"
                                                    .concat(
                                                        id_7423(
                                                            "ᅼ皒\ude6a➴輛ᓘ籲얓ⵜ늬ᨾ揀쬣僧롏ƚ楢캏",
                                                            1221444491,
                                                            id_10203(2041647724) ^ -803091660,
                                                            1273150384
                                                        )
                                                    )
                                            )
                                        );
                                    }

                                    var2 = false;
                                    break block1;
                                }

                                if (mc.player.currentScreenHandler != mc.player.playerScreenHandler) {
                                    break block3;
                                }
                            }

                            var2 = true;
                            break block1;
                        }

                        if (var1) {
                            id_0847.id_4240(
                                Text.literal(
                                    "Close chests and containers be"
                                        .concat(
                                            id_10205(
                                                "\ue67a臞⤴탾砈\ue38e譽㋕\uda00䗠\ued30钔㰮",
                                                -1647694013,
                                                -1291070068,
                                                id_8711(2106705598) ^ 914436622
                                            )
                                        )
                                )
                            );
                        }

                        var2 = false;
                        break block1;
                    }
                }
            }

            if (var1) {
                id_0847.id_4240(Text.literal("Player/world is not ready."));
            }

            var2 = false;
        }

        return var2;
    }

    private List<Integer> id_10206() {
        ArrayList var1 = new ArrayList();
        if (this.id_10195.id_0179()) {
            var1.add(5);
            var1.add(6);
            var1.add(id_10207(7));
            var1.add(8);
        }

        for (int var2 = 9; var2 <= 35; var2++) {
            var1.add(var2);
        }

        for (int var6 = 36; var6 <= 44; var6++) {
            var1.add(var6);
        }

        if (this.id_10196.id_0179()) {
            var1.add(45);
        }

        return var1;
    }

    private void id_0280(boolean var1) {
        if (Files.exists(this.id_9549)) {
            try {
                JsonObject var2 = (JsonObject)id_10183.fromJson(Files.readString(this.id_9549), JsonObject.class);
                if (var2 == null || !var2.has("slots")) {
                    return;
                }

                this.id_3313.clear();
                JsonArray var3 = var2.getAsJsonArray("slots");

                for (int var4 = 0; var4 < var3.size(); var4++) {
                    Cls_532 var5 = Cls_532.id_8636(var3.get(var4).getAsJsonObject());
                    if (var5 != null) {
                        this.id_3313.put(var5.id_8620, var5);
                    }
                }

                if (var1) {
                    id_0847.id_0848(Text.literal("Inventory layout loaded from file."));
                }
            } catch (Exception var8) {
                if (var1) {
                    id_0847.id_0850(Text.literal("Failed to load inventory layout file."));
                }

                var8.printStackTrace();
            }
        }
    }

    private void id_10208() {
        JsonObject var1 = new JsonObject();
        id_10209(var1, id_7423("咐㌮鯎戒쪻全㦆", id_10210(1559820985) ^ 917285243, 2041858851, 1124286328), 1);
        var1.addProperty("savedAt", id_6134());
        JsonArray var2 = new JsonArray();

        for (Cls_532 var4 : this.id_3313.values()) {
            var2.add(var4.id_8629());
        }

        var1.add("slots", var2);

        try {
            Files.createDirectories(this.id_9549.getParent());
            Files.writeString(this.id_9549, id_10183.toJson(var1));
        } catch (IOException var7) {
            id_0847.id_0850(Text.literal("Failed to save inventory layout file."));
            var7.printStackTrace();
        }
    }

    private static Slot id_3215(PlayerScreenHandler var0, int var1) {
        return var0.getSlot(var1);
    }

    private static MutableText id_10211(String var0) {
        return Text.literal(var0);
    }

    private static boolean id_10212(InventorySorterModule var0, int var1) {
        return var0.id_10213(var1);
    }

    private static boolean id_10214(InventorySorterModule var0, ItemStack var1) {
        return var0.id_10215(var1);
    }

    private static boolean id_2335(Cls_532 var0, ItemStack var1, boolean var2) {
        return var0.id_8624(var1, var2);
    }

    private static String id_0057(String var0, int var1, int var2, int var3) {
        return id_7423(var0, var1, var2, var3);
    }

    private static int id_10210(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_10203(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_3147(InventorySorterModule var0) {
        var0.id_10208();
    }

    private static int id_8711(int var0) {
        return Integer.reverse(var0);
    }

    private static long id_6134() {
        return System.currentTimeMillis();
    }

    private static void id_10209(JsonObject var0, String var1, Number var2) {
        var0.addProperty(var1, var2);
    }

    private static String[] id_10216(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_10217(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static Integer id_10218(int var0) {
        return var0;
    }

    private static String id_10205(String var0, int var1, int var2, int var3) {
        return id_7423(var0, var1, var2, var3);
    }

    private static ItemStack id_4585(InventorySorterModule var0, int var1) {
        return var0.Cls_482(var1);
    }

    private static List<Integer> id_2519(InventorySorterModule var0) {
        return var0.id_10206();
    }

    private static List id_5983(InventorySorterModule var0) {
        return var0.id_10206();
    }

    private static void id_10219(Text var0) {
        id_0847.id_0848(var0);
    }

    private static boolean id_10220(Cls_532 var0) {
        return var0.id_8628();
    }

    private static void id_10204(Text var0) {
        id_0847.id_4240(var0);
    }

    private static Integer id_10207(int var0) {
        return var0;
    }

    private static void id_10221(Text var0) {
        id_0847.id_4240(var0);
    }

    private static boolean id_6741(Cls_532 var0, ItemStack var1, boolean var2) {
        return var0.id_8624(var1, (boolean)var2);
    }

    private static boolean id_10222(Cls_214 var0) {
        return var0.id_0179();
    }

    private static void id_10201() {
        Cls_834.id_0022();
    }

    private static int id_5406(Integer var0) {
        return var0;
    }

    private static MutableText id_7811(String var0) {
        return Text.literal(var0);
    }

    private static String id_7423(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 938596287 ^ var2 ^ var5 * 1511010511 ^ id_6939, 7) ^ id_10199);
        }

        return new String(var4);
    }

    private static boolean id_10223(Cls_743 var0) {
        return var0.id_0328();
    }

    private static void Cls_561(ClientPlayerInteractionManager var0, int var1, int var2, int var3, SlotActionType var4, PlayerEntity var5) {
        var0.clickSlot(var1, var2, var3, var4, var5);
    }

    private static String id_5262(String var0, int var1, int var2, int var3) {
        return id_7423(var0, var1, var2, var3);
    }

    private void id_2911() {
        if (this.id_10202(true)) {
            this.id_3313.clear();
            Iterator var1 = id_5983(this).iterator();

            while (var1.hasNext()) {
                int var2 = id_5406((Integer)var1.next());
                ItemStack var3 = this.Cls_482(var2);
                Cls_532 var4 = Cls_532.id_8632(var2, var3);
                this.id_3313.put(var2, var4);
            }

            id_3147(this);
            id_10219(Text.literal("Inventory layout saved: " + this.id_3313.size() + " slots."));
        }
    }

    private boolean id_10191() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_10188.id_0328();
        }
    }

    private void id_10186() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_3313.isEmpty()) {
            this.id_0280(true);
        }

        if (this.id_3313.isEmpty()) {
            id_10221(id_10211("SpeedModule saved inventory layout."));
        } else if (this.id_10202(true)) {
            this.id_0055 = true;
            this.id_1261 = 0;
            this.id_9219 = 0;
            id_0847.id_0848(
                Text.literal(
                    "Inventory resto"
                        .concat(id_5262("埗ね食慑짥別㫙荪殨\uf454峉", 91562617, 282201998, id_10217(934022099, 14)))
                )
            );
        }
    }

    private boolean id_9623() {
        return !this.id_0969.id_0328();
    }

    private void id_10198(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null) {
            boolean var2 = this.id_4314.id_1934() != -1 && Cls_119.id_0080(this.id_4314.id_1934());
            if (var2 && !this.id_6721) {
                this.id_2911();
            }

            this.id_6721 = var2;
            boolean var3 = this.id_4193.id_1934() != -1 && Cls_119.id_0080(this.id_4193.id_1934());
            if (var3 && !this.id_9699) {
                this.id_10186();
            }

            this.id_9699 = var3;
            if (this.id_0055) {
                this.id_2922();
            }
        }
    }

    private void id_2922() {
        if (!this.id_10202(false)) {
            if (this.id_9547.id_0179()) {
                this.id_0055 = false;
                id_0847.id_4240(Text.literal("Inventory restore stopped: wrong screen/container."));
            }
        } else if (this.id_0969.id_0328()) {
            int var3 = (int)this.id_10189.id_1840();

            for (int var4 = 0; var4 < var3; var4++) {
                if (!this.id_10182()) {
                    this.id_10225();
                    return;
                }
            }
        } else if (this.id_1261 > 0) {
            this.id_1261--;
        } else {
            int var1 = (int)this.id_10190.id_1840();

            for (int var2 = 0; var2 < var1; var2++) {
                if (!this.id_10182()) {
                    this.id_10225();
                    return;
                }
            }

            this.id_1261 = (int)this.id_8227.id_1840();
        }
    }

    private boolean id_10215(ItemStack var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        for (Cls_532 var3 : this.id_3313.values()) {
            if (!var3.id_8628() && id_2335(var3, var1, id_10222(this.id_6551))) {
                return true;
            }
        }

        return false;
    }

    private boolean id_7522(int var1) {
        Cls_532 var2 = (Cls_532)this.id_3313.get(var1);
        if (var2 == null) {
            return false;
        }

        ItemStack var3 = this.Cls_482(var1);
        return var2.id_8628() ? var3.isEmpty() : var2.id_8624(var3, this.id_6551.id_0179());
    }

    private int Cls_637(Cls_532 var1, int var2) {
        for (int var4 : this.id_10206()) {
            if (var4 != var2) {
                ItemStack var5 = this.Cls_482(var4);
                if (!var5.isEmpty() && !this.id_7522(var4) && id_6741(var1, var5, this.id_6551.id_0179())) {
                    return var4;
                }
            }
        }

        return -1;
    }

    private boolean id_10182() {
        if (this.id_9219++ > 400) {
            this.id_0055 = false;
            id_0847.id_4240(Text.literal("Inventory restore stopped: safety limit."));
            int var13 = 0;
            if (Cls_834.id_0661() == 0) {
                var13 = 0 ^ 32722;
            }

            return var13 != 0;
        } else {
            for (int var2 : id_2519(this)) {
                Cls_532 var3 = (Cls_532)this.id_3313.get(var2);
                if (var3 != null) {
                    ItemStack var4 = this.Cls_482(var2);
                    if (id_10220(var3)) {
                        if (this.id_10194.id_0179() && !var4.isEmpty() && !this.id_10215(var4) && this.id_10213(var2)) {
                            return true;
                        }
                    } else if (!var3.id_8624(var4, this.id_6551.id_0179())) {
                        int var5 = this.Cls_637(var3, var2);
                        if (var5 != -1) {
                            this.id_5821(var5, var2);
                            return true;
                        }

                        if (!var4.isEmpty() && !id_10214(this, var4) && this.id_10213(var2)) {
                            return true;
                        }
                    }
                }
            }

            for (int var9 : this.id_10206()) {
                ItemStack var10 = id_4585(this, var9);
                if (!var10.isEmpty() && !this.id_10215(var10) && id_10212(this, var9)) {
                    return true;
                }
            }

            return false;
        }
    }

    private void id_10225() {
        this.id_0055 = false;
        this.id_1261 = 0;
        this.id_9219 = 0;
        id_0847.id_0848(Text.literal("Inventory restore finished."));
    }

    private void id_5821(int var1, int var2) {
        int var3 = 0;

        if (mc.player == null) {
            return;
        }

        if (mc.interactionManager == null) {
            return;
        }

        if (var1 == var2) {
            return;
        }

        var3 = mc.player.currentScreenHandler.syncId;
        mc.interactionManager.clickSlot(var3, var1, 0, SlotActionType.PICKUP, mc.player);
        mc.interactionManager.clickSlot(var3, var2, 0, SlotActionType.PICKUP, mc.player);
        mc.interactionManager.clickSlot(var3, var1, 0, SlotActionType.PICKUP, mc.player);
    }

    private boolean id_10213(int var1) {
        if (this.id_10193.id_0328()) {
            return false;
        }

        if (id_10223(this.id_10142)) {
            this.id_10226(var1);
            return true;
        }

        if (this.id_6704.id_0328()) {
            int var2 = this.id_2225(var1);
            if (var2 != -1) {
                this.id_5821(var1, var2);
                return true;
            }
        }

        return false;
    }

    private int id_2225(int var1) {
        for (int var3 : this.id_10206()) {
            if (var3 != var1) {
                Cls_532 var4 = (Cls_532)this.id_3313.get(id_10218(var3));
                if (var4 != null && var4.id_8628() && this.Cls_482(var3).isEmpty()) {
                    return var3;
                }
            }
        }

        return -1;
    }

    private void id_10226(int var1) {
        int var2 = 0;

        if (mc.player != null) {
            if (mc.interactionManager != null) {
                var2 = mc.player.currentScreenHandler.syncId;
                Cls_561(mc.interactionManager, var2, var1, 1, SlotActionType.THROW, mc.player);
                return;
            }
        }
    }

    private boolean id_10192() {
        return !this.id_10188.id_0328();
    }
}
