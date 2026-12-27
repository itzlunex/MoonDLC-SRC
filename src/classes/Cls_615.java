package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class Cls_615 extends Cls_211 {
    public final List<Cls_641> id_9537 = new ArrayList<>();
    private Cls_641 id_9538;
    private boolean id_9539 = false;
    private boolean id_9540 = false;
    private final Cls_323 id_9541 = new Cls_323(250L, Cls_086.id_1740);

    public Cls_615(String var1, String... var2) {
        super(var1);
        String[] var3 = var2;
        int var4 = var2.length;

        for (int var5 = 0; var5 < var4; var5++) {
            String var6 = var3[var5];
            if (!var6.isEmpty()) {
                new Cls_641(this, var6);
            }
        }

        if (!this.id_9537.isEmpty()) {
            this.id_9538 = (Cls_641)this.id_9537.getFirst();
        }
    }

    public Cls_615(String var1, Supplier var2, String... var3) {
        super(var1);
        String[] var4 = var3;
        int var5 = var3.length;

        for (int var6 = 0; var6 < var5; var6++) {
            String var7 = var4[var6];
            if (!var7.isEmpty()) {
                new Cls_641(this, var7);
            }
        }

        if (!this.id_9537.isEmpty()) {
            this.id_9538 = (Cls_641)this.id_9537.getFirst();
        }

        this.id_2242(var2);
    }

    public void id_9542(boolean var1) {
        this.id_9540 = var1;
    }

    public boolean id_1205(String var1) {
        return this.id_9538 != null && this.id_9538.getName().equals(var1);
    }

    public Cls_323 Cls_060() {
        return this.id_9541;
    }

    @Override
    public void id_1210(JsonObject var1) {
        var1.addProperty(String.valueOf(this.id_2748), this.id_1219());
    }

    public boolean id_9543() {
        return this.id_9539;
    }

    private static boolean id_9544(String var0, Cls_641 var1) {
        return var1.getName().equals(var0);
    }

    public Cls_641 id_9545() {
        return this.id_9538;
    }

    public boolean Cls_578(Cls_641 var1) {
        return this.id_9538 == var1;
    }

    private void id_9546(Cls_641 var1) {
        this.id_9538 = var1;
    }

    @Override
    public void id_1218(JsonObject var1) {
        this.id_1221(var1.get(String.valueOf(this.id_2748)).getAsString());
    }

    public boolean id_9547() {
        return this.id_9540;
    }

    public List Cls_276() {
        return this.id_9537;
    }

    public void id_1209(Cls_641 var1) {
        this.id_9538 = var1;
    }

    public void id_1221(String var1) {
        this.id_9537.stream().filter(m -> id_9544(var1, m)).findFirst().ifPresent(this::id_9546);
    }

    public Cls_641 Cls_670() {
        List var1 = this.id_9537.stream().filter(Cls_641::id_9548).toList();
        return !var1.isEmpty() ? (Cls_641)var1.get(new Random().nextInt(var1.size())) : null;
    }

    public String id_1219() {
        return this.id_9538 != null ? this.id_9538.getName() : "";
    }

    public void id_5627(boolean var1) {
        this.id_9539 = var1;
    }
}
