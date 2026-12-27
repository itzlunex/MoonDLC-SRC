package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import us.movy.moondlc.Moondlc;

public class Cls_502 implements Cls_412 {
    private static final int id_8419 = 304144557;
    private static final int id_7069 = -272097380;

    public Cls_046 id_8421() {
        return Cls_104.id_2195("fakeplayer").VehicleBoostModule(new String[]{"fp"})
                .WaypointsModule(
                    id_6677("ト䫢☹澜鵙\uf171ଢ\ue5b0ힴ벪쀔⫛婬㠮粋脣止ᤈ\uf7c6ಏꂬ툚㩕䡰\u2d28悅鍅禔܀\uecd1ỹ", 1544332703, Integer.rotateLeft(-1046554986, 15), 1839144580)
                )
                .id_0854("action", Cls_502::id_8424)
                .id_0855(this::id_0053).id_0839();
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
        String var2 = (String)var1.arguments().getFirst();
        FakePlayerModule var3 = (FakePlayerModule)Moondlc.getInstance().getModuleManager().id_0006(FakePlayerModule.class);
        if (var3 != null) {
            String var4 = var2.toLowerCase();
            switch (var4) {
                case "add":
                    if (!var3.id_0007()) {
                        var3.id_1384((boolean)true, false);
                    } else {
                        var3.id_1384((boolean)false, false);
                        var3.id_1384(true, (boolean)false);
                    }
                    break;
                case "del":
                    if (var3.id_0007()) {
                        var3.id_1384(false, (boolean)false);
                    }
            }
        }
    }
}
