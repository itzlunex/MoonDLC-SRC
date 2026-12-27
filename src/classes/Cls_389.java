package us.m0vy.moondlc.m0vyguard;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.function.Predicate;

public class Cls_389 {
    private int id_6718 = 0;
    private final PriorityQueue<Cls_007> id_1028 = new PriorityQueue<>(Comparator.comparingInt(Cls_389::id_6719).reversed());

    private static boolean id_3449(Cls_005 var0) {
        return var0.id_0100();
    }

    private static boolean id_6721(Object var0, Cls_007 var1) {
        return var1.id_0186 == var0;
    }

    private static boolean id_6722(Object var0) {
        boolean var2 = false;

        if (var0 instanceof Cls_005) {
            Cls_005 var1 = (Cls_005)var0;
            var2 = id_3449(var1);
        } else if (var0 instanceof IModule) {
            IModule var16 = (IModule)var0;
            var2 = var16.id_0007();
        } else {
            var2 = false;
        }

        return var2;
    }

    private static Object id_6723(PriorityQueue var0) {
        return var0.peek();
    }

    public Object id_4105() {
        Object var1 = null;

        loop2:
        while (true) {
            block1: {
                if (!this.id_1028.isEmpty()) {
                    if (((Cls_007)id_6723(this.id_1028)).id_0184 > this.id_6718) {
                        if (id_6722(((Cls_007)this.id_1028.peek()).id_0186)) {
                            break block1;
                        }
                    }

                    this.id_1028.poll();
                    continue loop2;
                }
            }

            if (this.id_1028.isEmpty()) {
                var1 = null;
            } else {
                var1 = ((Cls_007)this.id_1028.peek()).FallingStarsModule;
            }

            return var1;
        }
    }

    public void id_6724(Object var1) {
        this.id_1028.removeIf(o -> id_6721(var1, o));
    }

    private static boolean id_6727(Cls_007 var0, Cls_007 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.id_0186 == var0.id_0186;
        }
    }

    public void id_6728(int var1) {
        this.id_6718 += var1;

        while (!this.id_1028.isEmpty() && ((Cls_007)this.id_1028.peek()).id_0184 <= this.id_6718) {
            Cls_007 var2 = (Cls_007)this.id_1028.poll();
            var2.id_0191();
        }
    }

    public void id_6729(Cls_007 var1) {
        id_6732(this.id_1028, o -> id_6727(var1, o));
        var1.id_0184 = var1.id_0184 + this.id_6718;
        this.id_1028.add(var1);
    }

    private static int id_6719(Cls_007 var0) {
        return var0.id_0185;
    }

    private static String[] id_6726(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_6732(PriorityQueue<Cls_007> var0, Predicate<Cls_007> var1) {
        return var0.removeIf(var1);
    }
}
