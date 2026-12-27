package us.m0vy.moondlc.m0vyguard;

import java.util.Set;
import net.minecraft.class_10182;
import net.minecraft.class_10264;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2684;
import net.minecraft.class_2777;
import net.minecraft.class_638;
import net.minecraft.class_7422;

public final class Cls_762 {
    private final class_7422 id_10749 = new class_7422();

    public Cls_762() {
    }

    private static Set id_3481(class_2777 var0) {
        return var0.comp_3239();
    }

    private static float JumpCirclesModule(class_1297 var0) {
        return var0.method_36455();
    }

    private static void id_5021(class_7422 var0, class_243 var1) {
        var0.method_43494(var1);
    }

    public class_243 id_4327() {
        return this.id_10749.method_60933();
    }

    private static class_243 id_10953(class_10182 var0) {
        return var0.comp_3148();
    }

    private static class_243 id_10954(class_1297 var0) {
        return var0.method_18798();
    }

    public void id_4362(class_1297 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        id_10955(this.id_10749, id_10956(var1.method_43389()));
    }

    private class_243 id_7590(class_2777 var1, class_1297 var2) {
        class_243 var4 = null;

        if (id_3481(var1).isEmpty()) {
            var4 = id_10953(var1.comp_3238());
        } else {
            class_10182 var3 = new class_10182(this.id_10749.method_60933(), id_10954(var2), var2.method_36454(), JumpCirclesModule(var2));
            var4 = class_10182.method_63639(var3, var1.comp_3238(), var1.comp_3239()).comp_3148();
        }

        return var4;
    }

    public void id_4381(class_243 var1) {
        if (id_6145()) {
            throw null;
        }

        this.id_10749.method_43494(var1);
    }

    public class_243 id_4343(class_2596 var1, class_638 var2, class_1297 var3) {
        class_243 var4;
        if (var1 instanceof class_2684 var6 && var6.method_22826() && var6.method_11645(var2) == var3) {
            var4 = this.id_10749.method_43489(var6.method_36150(), var6.method_36151(), var6.method_36152());
        } else if (var1 instanceof class_2777 var7 && var7.comp_3237() == var3.method_5628()) {
            var4 = this.id_7590(var7, var3);
        } else {
            if (!(var1 instanceof class_10264 var5) || var5.comp_3223() != var3.method_5628()) {
                return null;
            }

            var4 = id_10959(var5).comp_3148();
        }

        id_5021(this.id_10749, var4);
        return var4;
    }

    private static class_243 id_10956(class_7422 var0) {
        return var0.method_60933();
    }

    private static class_10182 id_10959(class_10264 var0) {
        return var0.comp_3224();
    }

    private static void id_10955(class_7422 var0, class_243 var1) {
        var0.method_43494(var1);
    }

    private static boolean id_6145() {
        return Cls_834.id_0025();
    }
}
