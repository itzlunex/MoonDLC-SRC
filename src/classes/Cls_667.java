package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_2561;
import net.minecraft.class_310;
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

    private static class_2561 id_4726(String var0) {
        return class_2561.method_30163(var0);
    }

    public Cls_046 id_8082() {
        return id_10009(id_10010(Cls_104.id_0856("skin", Cls_667::id_10011), "action", p -> id_10012((Cls_142)p)), "name", p -> id_10013((Cls_142)p)).id_0855(this::id_10014).id_0839();
    }

    private static String id_9565(String var0, int var1, int var2, int var3) {
        return id_1951(var0, var1, var2, var3);
    }

    private static String id_9860(String var0, int var1, int var2, int var3) {
        return id_1951(var0, var1, var2, var3);
    }

    private static String id_7536(String var0, int var1, int var2, int var3) {
        return id_1951(var0, var1, var2, var3);
    }

    private void id_10014(Cls_041 var1) {
        if (!Cls_834.id_0021()) {
            id_10015();
        }

        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)Cls_315(var1).get(1);
        if ("off".equalsIgnoreCase(var2)) {
            if (!id_0917) {
                id_0847.id_0848(id_4726("Skin already reset!"));
            } else {
                id_0920 = null;
                id_0917 = false;
                id_1722().id_0924(null);
                id_10016(class_2561.method_30163("Skin successfully reset!"));
            }
        } else if ("set".equalsIgnoreCase(var2)) {
            if (var3 == null || var3.trim().isEmpty()) {
                id_0847.id_0850(id_10017("Please specify a skin name!"));
                return;
            }

            try {
                id_0920 = id_0051(var3);
                id_0917 = true;
                id_10018(Cls_033.id_0915(), var3);
                id_0847.id_0848(class_2561.method_30163("Skin set: " + var3));
            } catch (Exception var7) {
                id_0847.id_0850(
                    class_2561.method_30163(
                        id_7536(
                            "뚖\ue193\u18fd돛\uea3cԘ밾흕ྫྷꛆ퇻id_10019ꌹ\uda30畁궾쒞翴障셥砂",
                            id_10020(-2005952095) ^ -534899756,
                            278313884,
                            -2033796991
                        )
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

    private static List Cls_315(Cls_041 var0) {
        return var0.arguments();
    }

    private static void id_10016(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static Cls_104 id_10009(Cls_104 var0, String var1, Consumer var2) {
        return var0.id_0854(var1, var2);
    }

    public static Supplier id_0921(String var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        UUID var1 = new id_7851().uuidByName(var0);
        if (var1 == null) {
            var1 = id_10022(var0);
        }

        class_310 var2 = class_310.method_1551();
        ProfileResult var3 = var2.method_1495().fetchProfile(var1, false);
        GameProfile var4 = var3 == null ? null : var3.profile();
        if (var4 == null) {
            var4 = new GameProfile(var1, var0);
        }

        return PlayerListEntryAccessor.callTexturesSupplier(var4);
    }

    private static int id_10020(int var0) {
        return Integer.reverse(var0);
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

    private static Cls_104 id_10010(Cls_104 var0, String var1, Consumer var2) {
        return var0.id_0854(var1, var2);
    }

    private static class_2561 id_10017(String var0) {
        return class_2561.method_30163(var0);
    }

    private static Cls_033 id_1722() {
        return Cls_033.id_0915();
    }

    private static UUID id_10022(String var0) {
        return id_8113.id_10023(var0);
    }

    private static String[] id_10021(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Supplier id_0051(String var0) {
        return id_0921(var0);
    }

    private static void id_10015() {
        Cls_834.id_0022();
    }

    private static void id_10018(Cls_033 var0, String var1) {
        var0.id_0924(var1);
    }

    private static String id_10024(String var0, int var1, int var2, int var3) {
        return id_1951(var0, var1, var2, var3);
    }

    private static String[] yue51ha63wjvyn(String var0) {
        return var0.split("\u0005\u001b", -1);
    }
}
