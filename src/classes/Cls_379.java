package us.m0vy.moondlc.m0vyguard;

import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.class_2561;

public final class Cls_379 {
    private final Cls_209 id_6473 = Cls_209.id_4223();
    private static final int id_6474 = -2019545937;
    private static final int id_6475 = 1928054873;

    private static boolean id_6477() {
        return Cls_834.id_0025();
    }

    public Cls_046 id_6478() {
        if (id_6477()) {
            throw null;
        }

        this.id_6473.id_4192();
        return id_6479(
                id_6480(
                    Cls_104.id_2195("neuro"),
                    id_6481(
                        "쀡\u0ff1畞ꃉ\u0fbd뀔竪⬮햋骸䀇\uf5ff덮泆▢큚誂䅪\uffc9뛶搏ᾌ텨賋㾨\uf45cꪑ捦\ue9d2㋸簭㦏፲壆ꆳ\uec23튋攰⿸\uf657령侍ᔵ\ud8cc湈㠼\uf290荮䗪ቋꠣ",
                        -1253485259,
                        id_6482(-1858288402) ^ 1167254250,
                        -1799437135
                    )
                ),
                "action",
                p -> id_2758((Cls_142)p)
            )
            .id_0855(this::id_6483)
            .id_0839();
    }

    private void id_6483(Cls_041 var1) {
        if (!id_6484()) {
            id_6485();
            throw null;
        }

        String var2 = ((String)var1.arguments().getFirst()).toLowerCase(Locale.ROOT);
        String var4 = var2;
        byte var5 = -1;
        switch (id_6486(var4)) {
            case -934908847:
                if (var4.equals("record")) {
                    var5 = 0;
                }
                break;
            case -892481550:
                if (id_6487(var4, "status")) {
                    var5 = 3;
                }
                break;
            case 3443508:
                if (var4.equals("play")) {
                    var5 = 4;
                }
                break;
            case 3540994:
                if (var4.equals("stop")) {
                    var5 = 1;
                }
                break;
            case 94746189:
                if (var4.equals("clear")) {
                    var5 = 2;
                }
        }
        String var3 = switch (var5) {
            case 0 -> this.id_6473.id_4215();
            case 1 -> this.id_6473.id_4227();
            case 2 -> this.id_6473.id_4207();
            case 3 -> this.id_6473.id_0005();
            case 4 -> id_6488(this.id_6473);
            default -> throw new IllegalArgumentException("Unsupported Neuro action: " + var2);
        };
        id_6489(id_6311(var3));
    }

    private static int id_6486(String var0) {
        return var0.hashCode();
    }

    private static String id_6481(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1452564583 ^ var2 - var5) + id_6475, 25) ^ id_6474 + var5 * 1925297689);
        }

        return new String(var4);
    }

    private static boolean id_6484() {
        return Cls_834.id_0021();
    }

    private static int id_6482(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_6490(String var0, int var1, int var2, int var3) {
        return id_6481(var0, var1, var2, var3);
    }

    private static void id_6485() {
        Cls_834.id_0022();
    }

    private static String id_6488(Cls_209 var0) {
        return var0.id_4229();
    }

    private static boolean id_6487(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static void id_6489(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static Cls_104 id_6480(Cls_104 var0, String var1) {
        return var0.WaypointsModule(var1);
    }

    private static String id_6493(String var0, int var1, int var2, int var3) {
        return id_6481(var0, var1, var2, var3);
    }

    private static Cls_104 id_6479(Cls_104 var0, String var1, Consumer var2) {
        return var0.id_0854(var1, var2);
    }

    private static void id_2758(Cls_142 var0) {
        if (!Cls_834.id_0025()) {
            var0.id_0831("record", "stop", "clear", "status", "play");
            return;
        }

        throw null;
    }

    private static class_2561 id_6311(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String[] fqrre435h3ej(String var0) {
        return var0.split("\u0002\u001a", -1);
    }
}
