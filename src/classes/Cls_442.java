package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Cls_442 extends Cls_093 {
    private final List id_7473;

    public Cls_442(String var1, List var2, Set var3) {
        super(var1, new HashSet(var3));
        this.id_7473 = new ArrayList(var2);
    }

    @Override
    public String Cls_385() {
        return String.join(",", (Iterable<? extends CharSequence>)this.id_1922);
    }

    public void id_5709(String var1) {
        HashSet var2 = new HashSet((Collection)this.id_1922);
        if (var2.contains(var1)) {
            var2.remove(var1);
        } else {
            var2.add(var1);
        }

        this.id_1924(var2);
    }

    private static String[] iss2ett6ibaajq(String var0) {
        return var0.split("\u0003\u0010", -1);
    }

    public List id_4160() {
        return this.id_7473;
    }

    public boolean id_4769(String var1) {
        return ((Set)this.id_1922).contains(var1);
    }

    @Override
    public void id_1923(String var1) {
        if (var1 != null && !var1.trim().isEmpty()) {
            HashSet var2 = new HashSet();
            String[] var3 = var1.split(",");

            for (String var7 : var3) {
                String var8 = var7.trim();
                if (this.id_7473.contains(var8)) {
                    var2.add(var8);
                }
            }

            this.id_1924(var2);
        }
    }
}
