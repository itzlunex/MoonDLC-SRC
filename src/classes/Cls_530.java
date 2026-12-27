package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

public final class Cls_530 {
    private static Identifier id_6229 = Identifier.of("moondlc", "textures/images/avatar.png");
    private static Identifier id_5547;

    private Cls_530() {
    }

    public static void id_7652() {
    }

    public static Identifier id_1678() {
        return id_5547 != null ? id_5547 : id_6229;
    }

    public static void id_7608(Identifier var0) {
        id_5547 = var0;
    }

    public static boolean id_8618() {
        return true;
    }

    private static String[] u56kozzxryz(String var0) {
        return var0.split("\u0003\u001a", -1);
    }
}
