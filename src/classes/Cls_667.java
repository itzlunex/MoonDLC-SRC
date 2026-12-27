package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.mixin.accessors.PlayerListEntryAccessor;

public class Cls_667 {
    public static Supplier id_0920;
    public static boolean id_0917;
    private static final int Cls_811 = -2065077904;
    private static final int id_6053 = -1638331420;

    public static Supplier id_2663() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_0917 ? id_0920 : null;
        }
    }

    public Cls_046 id_8082() {
        return Cls_104.id_0856("skin", Cls_667::id_10011).id_0854("action", p -> id_10012((Cls_142)p)).id_0854("name", p -> id_10013((Cls_142)p)).id_0855(this::id_10014).id_0839();
    }

    private void id_10014(Cls_041 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)var1.arguments().get(1);
        if ("off".equalsIgnoreCase(var2)) {
            if (!id_0917) {
                id_0847.id_0848(Text.of("Skin already reset!"));
            } else {
                id_0920 = null;
                id_0917 = false;
                Cls_033.id_0915().id_0924(null);
                id_0847.id_0848(Text.of("Skin successfully reset!"));
            }
        } else if ("set".equalsIgnoreCase(var2)) {
            if (var3 == null || var3.trim().isEmpty()) {
                id_0847.id_0850(Text.of("Please specify a skin name!"));
                return;
            }

            try {
                id_0920 = id_0921(var3);
                id_0917 = true;
                Cls_033.id_0915().id_0924(var3);
                id_0847.id_0848(Text.of("Skin set: " + var3));
            } catch (Exception var7) {
                id_0847.id_0850(
                    Text.of(
                        id_1951("뚖\ue193\u18fd돛\uea3cԘ밾흕ྫྷꛆ퇻id_10019ꌹ\uda30畁궾쒞翴障셥砂", Integer.reverse(-2005952095) ^ -534899756, 278313884, -2033796991)
                    )
                );
            }
        }
    }

    private static void id_10013(Cls_142 var0) {
        var0.id_0827();
    }

    private static void id_10011(Cls_104 var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var0.WaypointsModule("Manage custom skin");
    }

    private static void id_10012(Cls_142 var0) {
        var0.id_0831("off", "set");
    }

    public static Supplier id_0921(String var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        UUID var1 = new id_7851().uuidByName(var0);
        if (var1 == null) {
            var1 = id_8113.id_10023(var0);
        }

        MinecraftClient var2 = MinecraftClient.getInstance();
        ProfileResult var3 = var2.getSessionService().fetchProfile(var1, false);
        GameProfile var4 = var3 == null ? null : var3.profile();
        if (var4 == null) {
            var4 = new GameProfile(var1, var0);
        }

        return PlayerListEntryAccessor.callTexturesSupplier(var4);
    }

    private static String id_1951(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1859240593 ^ var2 ^ var5 * -65681249 ^ Cls_811, 26) ^ id_6053);
        }

        return new String(var4);
    }
}
