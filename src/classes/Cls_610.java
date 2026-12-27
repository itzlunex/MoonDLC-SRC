package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.text.Text;
import us.movy.moondlc.Moondlc;

public class Cls_610 {
    private static final int id_9418 = 87085321;
    private static final int id_9419 = -694894781;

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
                Text.of(Cls_681.id_1398(
                        "commands.frie"
                            .concat(id_9422("￫Ȓꄔ읾樤軟⽓䳘鉤", 531623883, Integer.reverse(-2013094828) ^ 973648005, -1865160290))
                    ))
            );
        } else {
            id_0847.id_0848(
                Text.of(Cls_681.id_1398(
                        id_9422("鼕恪쇹ꑎ\u0ad3\ue8af侴ⶬ\ueec0䲛㙾蟲穏\udcd7븬Ĥ\ue648䌙⻭轠毖", Integer.reverse(1445980648) ^ -225408373, -1774398145, -1865160290)
                    ))
            );

            for (int var2 = 0; var2 < var1.size(); var2++) {
                id_0847.id_0848(Text.of("[" + (var2 + 1) + "] " + (String)var1.get(var2)));
            }
        }
    }

    private void id_9425(Cls_041 var1) {
        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)var1.arguments().get(1);
        Cls_769 var4 = Moondlc.getInstance().getFriendManager();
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
                var4.id_9435();
                break;
            case "list":
                this.id_9426();
        }
    }

    public Cls_046 id_9434() {
        return Cls_104.id_0856("friend", this::id_9423).id_0839();
    }

    private static void id_9424(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static String id_9422(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -988749898 ^ var2 - var5) + id_9419, 26) ^ id_9418 + var5 * -617128527);
        }

        return new String(var4);
    }
}
