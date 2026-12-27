package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import us.movy.moondlc.Moondlc;

public class Cls_502 implements Cls_412 {
    private static final int id_8419 = 304144557;
    private static final int id_7069 = -272097380;

    public Cls_046 id_8421() {
        return id_7344(
            id_8422(Cls_104.id_2195("fakeplayer"), new String[]{"fp"})
                .WaypointsModule(
                    id_8423(
                        "ト䫢☹澜鵙\uf171ଢ\ue5b0ힴ벪쀔⫛婬㠮粋脣止ᤈ\uf7c6ಏꂬ툚㩕䡰\u2d28悅鍅禔܀\uecd1ỹ",
                        1544332703,
                        id_8319(-1046554986, 15),
                        1839144580
                    )
                )
                .id_0854("action", Cls_502::id_8424)
                .id_0855(this::id_0053)
        );
    }

    private static void id_8425(FakePlayerModule var0, boolean var1, boolean var2) {
        var0.id_1384(var1, (boolean)var2);
    }

    private static void id_4594(FakePlayerModule var0, boolean var1, boolean var2) {
        var0.id_1384((boolean)var1, var2);
    }

    private static Cls_046 id_7344(Cls_104 var0) {
        return var0.id_0839();
    }

    private static void id_8426(FakePlayerModule var0, boolean var1, boolean var2) {
        var0.id_1384(var1, (boolean)var2);
    }

    private static int id_8319(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void id_8430(FakePlayerModule var0, boolean var1, boolean var2) {
        var0.id_1384((boolean)var1, var2);
    }

    private static String id_6677(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1126243390) + id_8419 ^ Integer.reverse(var2 + var5 * -1556456007), 4) - id_7069);
        }

        return new String(var4);
    }

    private static void id_8424(Cls_142 var0) {
        var0.id_0831("add", "del");
    }

    private void id_0053(Cls_041 var1) {
        String var2 = (String)id_7593(var1).getFirst();
        FakePlayerModule var3 = (FakePlayerModule)Moondlc.getInstance().getModuleManager().id_0006(FakePlayerModule.class);
        if (var3 != null) {
            String var4 = var2.toLowerCase();
            switch (var4) {
                case "add":
                    if (!var3.id_0007()) {
                        id_8430(var3, true, false);
                    } else {
                        id_4594(var3, false, false);
                        id_8426(var3, true, false);
                    }
                    break;
                case "del":
                    if (var3.id_0007()) {
                        id_8425(var3, false, false);
                    }
            }
        }
    }

    private static Cls_104 id_8422(Cls_104 var0, String[] var1) {
        return var0.VehicleBoostModule(var1);
    }

    private static String id_8423(String var0, int var1, int var2, int var3) {
        return id_6677(var0, var1, var2, var3);
    }

    private static String id_8431(String var0, int var1, int var2, int var3) {
        return id_6677(var0, var1, var2, var3);
    }

    private static List id_7593(Cls_041 var0) {
        return var0.arguments();
    }
}
