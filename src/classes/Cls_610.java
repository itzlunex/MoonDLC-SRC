package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.class_2561;
import us.movy.moondlc.Moondlc;

public class Cls_610 {
    private static final int id_9418 = 87085321;
    private static final int id_9419 = -694894781;

    private static String id_9421(String var0, int var1, int var2, int var3) {
        return id_9422(var0, var1, var2, var3);
    }

    private static String id_8797(String var0, int var1, int var2, int var3) {
        return id_9422(var0, var1, var2, var3);
    }

    private static void id_7984(Cls_142 var0) {
        String[] var10001 = new String[6];
        var10001[0] = "add";
        var10001[1] = "remove";
        var10001[2] = "del";
        var10001[3] = "delete";
        var10001[4] = "clear";
        var10001[5] = "list";
        var0.id_0831(var10001);
    }

    private static List id_6357(Cls_041 var0) {
        return var0.arguments();
    }

    private void id_9423(Cls_104 var1) {
        var1.VehicleBoostModule("friends").WaypointsModule("commands.friends.description").id_0854("action", Cls_610::id_7984).id_0854("id", Cls_610::id_9424).id_0855(this::id_9425);
    }

    private void id_9426() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        List var1 = Moondlc.getInstance().getFriendManager().id_1107();
        if (var1.isEmpty()) {
            id_0847.id_0848(
                id_2592(
                    Cls_681.id_1398(
                        "commands.frie"
                            .concat(id_9422("￫Ȓꄔ읾樤軟⽓䳘鉤", 531623883, id_9427(-2013094828) ^ 973648005, -1865160290))
                    )
                )
            );
        } else {
            id_0847.id_0848(
                id_9428(
                    Cls_681.id_1398(
                        id_9422("鼕恪쇹ꑎ\u0ad3\ue8af侴ⶬ\ueec0䲛㙾蟲穏\udcd7븬Ĥ\ue648䌙⻭轠毖", Cls_306(1445980648) ^ -225408373, -1774398145, -1865160290)
                    )
                )
            );

            for (int var2 = 0; var2 < var1.size(); var2++) {
                id_0847.id_0848(id_9429("[" + (var2 + 1) + "] " + (String)var1.get(var2)));
            }
        }
    }

    private void id_9425(Cls_041 var1) {
        String var2 = (String)id_9431(var1).get(0);
        String var3 = (String)id_6357(var1).get(1);
        Cls_769 var4 = id_9432(Moondlc.getInstance());
        String var5 = var2.toLowerCase();
        switch (var5) {
            case "add":
                var4.id_7603(var3);
                break;
            case "remove":
            case "del":
            case "delete":
                var4.id_7625(var3);
                break;
            case "clear":
                id_9433(var4);
                break;
            case "list":
                this.id_9426();
        }
    }

    public Cls_046 id_9434() {
        return Cls_104.id_0856("friend", this::id_9423).id_0839();
    }

    private static List id_9431(Cls_041 var0) {
        return var0.arguments();
    }

    private static String id_0142(String var0, int var1, int var2, int var3) {
        return id_9422(var0, var1, var2, var3);
    }

    private static void id_9433(Cls_769 var0) {
        var0.id_9435();
    }

    private static Cls_769 id_9432(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static class_2561 id_2592(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String[] kd88tobj(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int Cls_306(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_9424(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static class_2561 id_9428(String var0) {
        return class_2561.method_30163(var0);
    }

    private static int id_9427(int var0) {
        return Integer.reverse(var0);
    }

    private static String[] id_7911(String var0) {
        return var0.split("\u0004\u001c", -1);
    }

    private static String id_9422(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -988749898 ^ var2 - var5) + id_9419, 26) ^ id_9418 + var5 * -617128527);
        }

        return new String(var4);
    }

    private static class_2561 id_9429(String var0) {
        return class_2561.method_30163(var0);
    }
}
