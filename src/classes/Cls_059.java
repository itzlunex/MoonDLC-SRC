package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.List;

public final class Cls_059 extends Cls_615 {
    private final Cls_575 id_0763;

    public Cls_059(Cls_575 var1, Cls_015 var2) {
        super(var1.getName(), var2::visible, var1.id_1202().stream().map(Cls_743::getName).toArray(Cls_059::id_1203));
        this.id_0763 = var1;
        this.id_1204();
    }

    @Override
    public boolean id_1205(String var1) {
        return id_1207(this).equalsIgnoreCase(var1);
    }

    private static String[] id_1203(int var0) {
        return new String[var0];
    }

    public void id_1204() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        List var1 = id_1208(this.id_0763);
        int var2 = var1.indexOf(this.id_0763.id_0343());
        if (var2 < 0 || var2 >= this.Cls_276().size()) {
            var2 = 0;
        }

        if (!id_0227(this).isEmpty()) {
            super.id_1209((Cls_641)this.Cls_276().get(var2));
        }
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    private static List id_1212(Cls_575 var0) {
        return var0.id_1202();
    }

    private static List id_1208(Cls_575 var0) {
        return var0.id_1202();
    }

    private static Cls_743 id_1213(Cls_575 var0) {
        return var0.id_0343();
    }

    private static void id_1214(Cls_575 var0, Cls_743 var1) {
        var0.id_1215(var1);
    }

    private static List id_1216(Cls_059 var0) {
        return var0.Cls_276();
    }

    private static String[] ghbl919sz(String var0) {
        return var0.split("\u0007\u000f", -1);
    }

    private static List id_0227(Cls_059 var0) {
        return var0.Cls_276();
    }

    private static Cls_743 id_1217(Cls_575 var0) {
        return var0.id_0343();
    }

    private static String[] Cls_371(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    private static String id_1207(Cls_059 var0) {
        return var0.id_1219();
    }

    @Override
    public void id_1209(Cls_641 var1) {
        if (var1 != null) {
            int var2 = id_1216(this).indexOf(var1);
            if (var2 >= 0 && var2 < id_1220(this.id_0763).size()) {
                id_1214(this.id_0763, (Cls_743)id_1212(this.id_0763).get(var2));
            }

            super.id_1209(var1);
        }
    }

    private static List id_1220(Cls_575 var0) {
        return var0.id_1202();
    }

    @Override
    public void id_1221(String var1) {
        for (Cls_743 var3 : this.id_0763.id_1202()) {
            if (var3.getName().equalsIgnoreCase(var1)) {
                id_1222(this.id_0763, var3);
                break;
            }
        }

        this.id_1204();
    }

    private static String id_1223(Cls_743 var0) {
        return var0.getName();
    }

    private static void id_1222(Cls_575 var0, Cls_743 var1) {
        var0.id_1215(var1);
    }

    @Override
    public String id_1219() {
        return id_1213(this.id_0763) == null ? "" : id_1223(id_1217(this.id_0763));
    }
}
