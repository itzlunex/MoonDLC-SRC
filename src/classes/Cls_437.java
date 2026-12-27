package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.Optional;

public final class Cls_437 {
    private static Cls_677 Cls_220;
    private static final int id_7456 = -479563045;
    private static final int id_7457 = -2137814327;

    private static String[] id_7459(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_1086(Cls_041 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Cls_163 var2 = (Cls_163)var1.arguments().get(0);
        String var3 = (String)var1.arguments().get(1);
        var2.createHandler().accept(var3);
    }

    private void id_7461(List var1, Cls_104 var2) {
        var2.VehicleBoostModule("cfg").WaypointsModule("commands.config.description").id_0854("action", Cls_437::id_7462).id_0854("id", x -> Cls_437.id_7463(var1, x)).id_0855(this::id_1086);
    }

    public Cls_046 id_4169() {
        List var1 = Cls_067.id_0873().id_1392();
        return id_0001(Cls_104.id_0856("config", x -> this.id_7461(var1, x)));
    }

    private static String id_3299(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 293676690 ^ var2 ^ var5 * 1806673131 ^ id_7456, 22) ^ id_7457);
        }

        return new String(var4);
    }

    private static Cls_714 id_7464(String var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Optional var1 = Cls_163.from(var0);
        return var1.isPresent() ? Cls_714.Cls_521((Cls_163)var1.get()) : Cls_714.id_0857(Cls_681.id_1398("commands.config.invalid_action"));
    }

    private static void id_7462(Cls_142 var0) {
        var0.id_0828(Cls_437::id_7464).id_2808(Cls_163.allNames());
    }

    private static Cls_046 id_0001(Cls_104 var0) {
        return var0.id_0839();
    }

    private static void id_7463(List var0, Cls_142 var1) {
        var1.id_0827().id_0828(Cls_220).id_2808(var0);
    }
}
