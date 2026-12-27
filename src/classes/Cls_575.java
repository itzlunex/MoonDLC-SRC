package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.BooleanSupplier;

public class Cls_575 extends Cls_241 {
    private final List<Cls_743> id_9207 = new ArrayList<>();
    private Cls_743 id_9208;
    private boolean Cls_583 = false;

    public Cls_575(Cls_570 var1, String var2, String var3) {
        super(var1, var2);
    }

    public Cls_575(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_575(Cls_570 var1, String var2, String var3, BooleanSupplier var4) {
        super(var1, var2, var4);
    }

    public Cls_575(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    @Override
    public void id_0470(JsonElement var1) {
        String var2 = var1.getAsString();

        for (Cls_743 var4 : this.id_9207) {
            if (var4.getName().equalsIgnoreCase(var2)) {
                this.id_9208 = var4;
                break;
            }
        }
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive(this.id_9208.getName());
    }

    public Cls_743 id_0343() {
        return this.id_9208;
    }

    public Cls_743 id_1670() {
        List var1 = this.id_9207.stream().filter(Cls_743::id_0328).toList();
        if (!var1.isEmpty()) {
            Random var2 = new Random();
            return (Cls_743)var1.get(var2.nextInt(var1.size()));
        } else {
            return null;
        }
    }

    public void Cls_764(Cls_743 var1) {
        this.id_9207.add(var1);
        if (this.id_9208 == null) {
            this.id_9208 = var1;
        }
    }

    public List<Cls_743> id_1202() {
        return this.id_9207;
    }

    public Cls_575 id_6387(boolean var1) {
        this.Cls_583 = var1;
        return this;
    }

    public boolean id_3453() {
        return this.Cls_583;
    }

    public List id_9209() {
        ArrayList var1 = new ArrayList();

        for (Cls_743 var3 : this.id_9207) {
            var1.add(var3.getName());
        }

        return var1;
    }

    public void id_1215(Cls_743 var1) {
        this.id_9208 = var1;
    }

    private static String[] pp1w6dr4ra(String var0) {
        return var0.split("\u0001\u0014", -1);
    }

    public List id_9210() {
        return this.id_9209();
    }

    public boolean id_1907(String var1) {
        return this.id_9208 != null && this.id_9208.getName().equalsIgnoreCase(var1);
    }

    public boolean id_0172(Cls_743 var1) {
        return this.id_9208 == var1;
    }
}
