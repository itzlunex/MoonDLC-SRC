package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class Cls_651 extends Cls_211 {
    private final Cls_682 id_4028;

    public Cls_651(Cls_682 var1, Supplier var2) {
        super(var1.getName());
        this.id_4028 = var1;
        this.id_2242(var2);
    }

    public void id_9890(char var1) {
        this.id_9891(this.id_6665() + var1);
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    public void id_9891(String var1) {
        this.id_4028.id_7601(var1 == null ? "" : var1);
    }

    public void id_4409() {
        String var1 = this.id_6665();
        if (!var1.isEmpty()) {
            this.id_9891(var1.substring(0, var1.length() - 1));
        }
    }

    public String id_6665() {
        return this.id_4028.id_1111() == null ? "" : this.id_4028.id_1111();
    }

    private static String[] atlftgj1e2w384(String var0) {
        return var0.split("\u0007\u0017", -1);
    }
}
