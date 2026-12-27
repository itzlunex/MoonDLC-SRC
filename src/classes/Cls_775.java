package us.m0vy.moondlc.m0vyguard;

import java.util.function.Consumer;

public class Cls_775<T> implements Comparable<Cls_775<T>> {
    private static int id_11179;
    private final int id_2228;
    private final Consumer<T> id_9907;
    private final long id_1967;

    public Cls_775(int var1, Consumer<T> var2) {
        this.id_2228 = var1;
        this.id_9907 = var2;
        this.id_1967 = id_11179++;
    }

    public Cls_775(Consumer<T> var1) {
        this(0, var1);
    }

    public int compareTo(Cls_775<T> var1) {
        int var2 = Integer.compare(var1.id_2228, this.id_2228);
        return var2 != 0 ? var2 : Long.compare(this.id_1967, var1.id_1967);
    }

    public int getPriority() {
        return this.id_2228;
    }

    public Consumer getHandler() {
        return this.id_9907;
    }

    private static String[] awxbs6za1(String var0) {
        return var0.split("\u0001\u001c", -1);
    }

    private static String[] izj1a9at2(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
