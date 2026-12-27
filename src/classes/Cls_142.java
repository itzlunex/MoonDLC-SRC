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

    public void id_2817(String... var1) {
        this.id_2800 = List.of(var1);
    }

    public Cls_142 id_0831(String... var1) {
        String var2 = Arrays.stream(var1)
            .map(Cls_142::id_2813)
            .collect(Collectors.joining(id_2814("id_2818", Integer.rotateLeft(-199666596, 12), Integer.reverse(-196416854) ^ -1218893953, 925902060)));
        this.id_2799 = new Cls_547(this, var1, var2);
        this.id_2800 = List.of(var1);
        return this;
    }

    public Cls_142 id_0828(Cls_677 var1) {
        this.id_2799 = var1;
        return this;
    }
}
