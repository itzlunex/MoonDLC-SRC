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
        return this.id_1219().equalsIgnoreCase(var1);
    }

    private static String[] id_1203(int var0) {
        return new String[var0];
    }

    public void id_1204() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        List var1 = this.id_0763.id_1202();
        int var2 = var1.indexOf(this.id_0763.id_0343());
        if (var2 < 0 || var2 >= this.Cls_276().size()) {
            var2 = 0;
        }

        if (!this.Cls_276().isEmpty()) {
            super.id_1209((Cls_641)this.Cls_276().get(var2));
        }
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    @Override
    public void id_1209(Cls_641 var1) {
        if (var1 != null) {
            int var2 = this.Cls_276().indexOf(var1);
            if (var2 >= 0 && var2 < this.id_0763.id_1202().size()) {
                this.id_0763.id_1215((Cls_743)this.id_0763.id_1202().get(var2));
            }

            super.id_1209(var1);
        }
    }

    @Override
    public void id_1221(String var1) {
        for (Cls_743 var3 : this.id_0763.id_1202()) {
            if (var3.getName().equalsIgnoreCase(var1)) {
                this.id_0763.id_1215(var3);
                break;
            }
        }

        this.id_1204();
    }

    @Override
    public String id_1219() {
        return this.id_0763.id_0343() == null ? "" : this.id_0763.id_0343().getName();
    }
}
