package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2960;

public final class Cls_530 {
    private static class_2960 id_6229 = class_2960.method_60655("moondlc", "textures/images/avatar.png");
    private static class_2960 id_5547;

    private Cls_530() {
    }

    public static void id_7652() {
    }

    public static class_2960 id_1678() {
        return id_5547 != null ? id_5547 : id_6229;
    }

    public static void id_7608(class_2960 var0) {
        id_5547 = var0;
    }

    public static boolean id_8618() {
        return true;
    }

    private static String[] u56kozzxryz(String var0) {
        return var0.split("\u0003\u001a", -1);
    }
}
