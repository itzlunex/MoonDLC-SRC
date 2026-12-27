package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.class_1792;

public class Cls_177 {
    protected final List<Cls_500> id_3366;

    public Cls_177(List<Cls_500> var1) {
        this.id_3366 = var1;
    }

    public Cls_500 Cls_378(class_1792 var1) {
        Cls_500 var2 = null;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var2 = this.id_3366.stream().filter(x -> Cls_177.id_3368(var1, x)).findFirst().orElse(null);
        return var2;
    }

    private static int id_3369(Cls_500 var0) {
        return var0.Cls_184().method_7947();
    }

    private static boolean id_3372(class_1792 var0, Cls_500 var1) {
        return var1.Cls_539(var0);
    }

    public List id_3373(class_1792 var1) {
        if (id_3374()) {
            throw null;
        } else {
            return this.id_3366.stream().filter(x -> Cls_177.id_3375(var1, x)).toList();
        }
    }

    public List id_3376() {
        return this.id_3366;
    }

    public Cls_177 id_3377(Cls_177 var1) {
        ArrayList var2 = new ArrayList(this.id_3366.size() + var1.id_3366.size());
        var2.addAll(this.id_3366);
        var2.addAll(var1.id_3366);
        return new Cls_177(var2);
    }

    private static boolean id_3378(Predicate var0, Cls_500 var1) {
        return var1.id_3379(var0);
    }

    private static String[] id_0392(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_3368(class_1792 var0, Cls_500 var1) {
        return var1.Cls_539(var0);
    }

    public Cls_500 id_3380() {
        return (Cls_500)id_0959(this.id_3366.stream().filter(Cls_500::id_3381).findFirst(), null);
    }

    private static boolean CometsModule(Predicate var0, Cls_500 var1) {
        return var1.id_3379(var0);
    }

    public Cls_500 id_3383(Predicate var1) {
        return (Cls_500)id_3384(this.id_3366.stream().filter(x -> Cls_177.CometsModule(var1, x)).findFirst(), null);
    }

    private static boolean id_3375(class_1792 var0, Cls_500 var1) {
        return var1.Cls_539(var0);
    }

    public List id_3385(Predicate var1) {
        return this.id_3366.stream().filter(x -> Cls_177.id_3378(var1, x)).toList();
    }

    private static Object id_3384(Optional var0, Object var1) {
        return var0.orElse(var1);
    }

    private static String[] tk2o1xjt4(String var0) {
        return var0.split("\u0007\u001d", -1);
    }

    private static boolean id_3386(class_1792 var0, Cls_500 var1) {
        return var1.Cls_539(var0);
    }

    private static Object id_0959(Optional var0, Object var1) {
        return var0.orElse(var1);
    }

    public int id_3387(class_1792 var1) {
        return this.id_3366.stream().filter(x -> Cls_177.id_3386(var1, x)).mapToInt(Cls_177::id_3369).sum();
    }

    public boolean id_3388(class_1792 var1) {
        return this.id_3366.stream().anyMatch(x -> Cls_177.id_3372(var1, x));
    }

    private static boolean id_3374() {
        return Cls_834.id_0025();
    }

    public Cls_177 id_3389(Cls_500 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        ArrayList var2 = new ArrayList(this.id_3366);
        var2.add(var1);
        return new Cls_177(var2);
    }
}
