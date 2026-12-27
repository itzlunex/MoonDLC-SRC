package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import us.movy.moondlc.Moondlc;

public class Cls_142 {
    private final String id_2797;
    private boolean Cls_299 = true;
    private boolean id_2798 = false;
    private Cls_677 id_2799;
    public List<String> id_2800;
    public static final Cls_677 id_2801 = null;
    public static final Cls_677 id_2802 = null;
    private static final int id_2803 = -1696222218;
    private static final int id_2804 = 1263822990;

    private Cls_142(String var1) {
        this.id_2797 = var1;
    }

    public void id_2808(List var1) {
        this.id_2800 = var1;
    }

    public Cls_142 id_0827() {
        Cls_142 var1 = null;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.Cls_299 = false;
        var1 = this;
        return var1;
    }

    private static int id_2810(int var0) {
        return Integer.reverse(var0);
    }

    private static Cls_714 id_2807(String var0) {
        try {
            if (Cls_834.id_0025()) {
                throw null;
            }

            IModule var1 = Moondlc.getInstance().getModuleManager().id_2811(var0);
            return Cls_714.Cls_521(var1);
        } catch (Cls_062 var4) {
            return Cls_714.id_0857("Module with name '%s' was not found".formatted(var0));
        }
    }

    public static Cls_142 id_2203(String var0) {
        return new Cls_142(var0);
    }

    public Cls_142 id_2812() {
        this.id_2798 = true;
        return this;
    }

    private static String id_2813(String var0) {
        return "'" + var0 + "'";
    }

    public Cls_647 id_2204() {
        Cls_677 var1 = this.id_2799;
        if (this.id_2800 != null) {
            Cls_677 var2 = var1;
            var1 = new Cls_545(this, var2);
        }

        return new Cls_647(this.id_2797, this.Cls_299, this.id_2798, var1);
    }

    private static String id_2814(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 486199553) + var5 ^ id_2803, 7) ^ var2 + id_2804);
        }

        return new String(var4);
    }

    private static Cls_714 id_2806(String var0) {
        try {
            if (!Cls_834.id_0021()) {
                Cls_834.id_0022();
            }

            return Cls_714.Cls_521(Integer.parseInt(var0));
        } catch (NumberFormatException var4) {
            return Cls_714.id_0857("'" + var0 + "' is not a number");
        }
    }

    private static int id_2816(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public void id_2817(String... var1) {
        this.id_2800 = List.of(var1);
    }

    private static String[] id_1372(String var0) {
        return var0.split("\u0005\u0015", -1);
    }

    public Cls_142 id_0831(String... var1) {
        String var2 = Arrays.stream(var1)
            .map(Cls_142::id_2813)
            .collect(Collectors.joining(id_2814("id_2818", id_2816(-199666596, 12), id_2810(-196416854) ^ -1218893953, 925902060)));
        this.id_2799 = new Cls_547(this, var1, var2);
        this.id_2800 = List.of(var1);
        return this;
    }

    public Cls_142 id_0828(Cls_677 var1) {
        this.id_2799 = var1;
        return this;
    }

    private static String[] eyym2jwflhtc(String var0) {
        return var0.split("\u0006\u0011", -1);
    }
}
