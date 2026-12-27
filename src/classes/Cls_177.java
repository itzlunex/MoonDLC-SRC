package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.item.Item;

public class Cls_177 {
    protected final List<Cls_500> id_3366;

    public Cls_177(List<Cls_500> var1) {
        this.id_3366 = var1;
    }

    public Cls_500 Cls_378(Item var1) {
        Cls_500 var2 = null;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var2 = this.id_3366.stream().filter(x -> Cls_177.id_3368(var1, x)).findFirst().orElse(null);
        return var2;
    }

    private static int id_3369(Cls_500 var0) {
        return var0.Cls_184().getCount();
    }

    private static boolean id_3372(Item var0, Cls_500 var1) {
        return var1.Cls_539(var0);
    }

    public List id_3373(Item var1) {
        if (Cls_834.id_0025()) {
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

    private static boolean id_3368(Item var0, Cls_500 var1) {
        return var1.Cls_539(var0);
    }

    public Cls_500 id_3380() {
        return (Cls_500)this.id_3366.stream().filter(Cls_500::id_3381).findFirst().orElse(null);
    }

    private static boolean CometsModule(Predicate var0, Cls_500 var1) {
        return var1.id_3379(var0);
    }

    public Cls_500 id_3383(Predicate var1) {
        return (Cls_500)this.id_3366.stream().filter(x -> Cls_177.CometsModule(var1, x)).findFirst().orElse(null);
    }

    private static boolean id_3375(Item var0, Cls_500 var1) {
        return var1.Cls_539(var0);
    }

    public List id_3385(Predicate var1) {
        return this.id_3366.stream().filter(x -> Cls_177.id_3378(var1, x)).toList();
    }

    private static boolean id_3386(Item var0, Cls_500 var1) {
        return var1.Cls_539(var0);
    }

    public int id_3387(Item var1) {
        return this.id_3366.stream().filter(x -> Cls_177.id_3386(var1, x)).mapToInt(Cls_177::id_3369).sum();
    }

    public boolean id_3388(Item var1) {
        return this.id_3366.stream().anyMatch(x -> Cls_177.id_3372(var1, x));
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
