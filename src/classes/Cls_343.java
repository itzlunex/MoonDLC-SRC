package us.m0vy.moondlc.m0vyguard;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Cls_343 implements Cls_595 {
    private static Cls_343 id_0043 = new Cls_343();
    private final File id_6101 = new File(Cls_096.id_0913 + "/macros.json");
    private final List<Cls_800> id_6102 = new ArrayList<>();

    private static void id_1139(Cls_800 var0) {
        if (var0.Cls_758.startsWith("/")) {
            mc.player.networkHandler.sendChatCommand(var0.Cls_758.replace("/", ""));
        } else {
            mc.player.networkHandler.sendChatMessage(var0.Cls_758);
        }
    }

    public File id_6103() {
        return this.id_6101;
    }

    public List id_6104() {
        return this.id_6102;
    }

    public boolean id_3850(String var1) {
        return this.id_6102.stream().anyMatch(x -> Cls_343.id_6105(var1, x));
    }

    public void id_6106() {
        id_6107.id_6108().id_6109(this.id_6101, this.id_6102);
    }

    private static boolean id_4395(String var0, Cls_800 var1) {
        return var1.getName().equalsIgnoreCase(var0);
    }

    private static boolean id_6110(int var0, Cls_800 var1) {
        return var1.id_6111() == var0;
    }

    private static boolean id_6105(String var0, Cls_800 var1) {
        return var1.getName().equalsIgnoreCase(var0);
    }

    public void id_6112() {
        id_6107.id_6108().id_6113(this.id_6101, this.id_6102);
    }

    public void id_6114() {
        this.id_6102.clear();
        this.id_6112();
    }

    public void id_6115(String var1) {
        this.id_6102.removeIf(x -> Cls_343.id_4395(var1, x));
        this.id_6112();
    }

    public static Cls_343 Cls_342() {
        return id_0043;
    }

    public void Cls_457(String var1, String var2, int var3) {
        this.id_6102.add(new Cls_800(var1, var2, var3));
        this.id_6112();
    }

    public void id_1488(int var1) {
        if (mc.player != null) {
            this.id_6102.stream().filter(x -> Cls_343.id_6110(var1, x)).findFirst().ifPresent(Cls_343::id_1139);
        }
    }
}
