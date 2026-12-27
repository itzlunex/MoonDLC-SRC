package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2248;
import net.minecraft.class_7923;

public final class Cls_589 extends Cls_515 {
    private final Cls_350 id_3725;

    public Cls_589(Cls_350 var1, Cls_015 var2) {
        super(var1.getName(), var2::visible);
        this.id_3725 = var1;
    }

    @Override
    public List id_8503(int var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        List var2 = this.id_3725.id_3488();
        return var2.size() <= var1 ? var2 : new ArrayList(var2.subList(0, var1));
    }

    @Override
    public String id_8504(class_2248 var1) {
        return class_7923.field_41175.method_10221(var1).method_12832();
    }

    @Override
    public List id_8505(int var1) {
        ArrayList var2 = new ArrayList();
        String var3 = this.id_8506().toLowerCase();

        for (class_2248 var5 : class_7923.field_41175) {
            String var6 = class_7923.field_41175.method_10221(var5).toString().toLowerCase();
            if (id_9325(var6, var3)) {
                var2.add(var5);
                if (var2.size() >= var1) {
                    break;
                }
            }
        }

        return var2;
    }

    private static void id_9328(Cls_350 var0, class_2248 var1) {
        var0.id_6218(var1);
    }

    private static List id_9329(Cls_350 var0) {
        return var0.id_3488();
    }

    private static boolean id_9330() {
        return Cls_834.id_0021();
    }

    private static void id_9331() {
        Cls_834.id_0022();
    }

    private static boolean id_9325(String var0, CharSequence var1) {
        return var0.contains(var1);
    }

    @Override
    public void id_4264() {
        if (!id_9330()) {
            id_9331();
            throw null;
        }

        for (class_2248 var3 : new ArrayList<class_2248>(this.id_3725.id_3488())) {
            id_8675(this.id_3725, var3);
        }
    }

    private static void id_8675(Cls_350 var0, class_2248 var1) {
        var0.id_6218(var1);
    }

    @Override
    public boolean id_2719(class_2248 var1) {
        return this.id_3725.id_5811(var1);
    }

    @Override
    public int id_6715() {
        return id_9329(this.id_3725).size();
    }

    @Override
    public void id_4547(class_2248 var1) {
        if (!this.id_3725.id_5811(var1)) {
            this.id_3725.id_6217(var1);
        } else {
            id_9328(this.id_3725, var1);
        }
    }

    private static String[] ngn5d66owz9(String var0) {
        return var0.split("\u0003\u001e", -1);
    }
}
