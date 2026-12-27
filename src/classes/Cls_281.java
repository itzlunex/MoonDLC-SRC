package us.m0vy.moondlc.m0vyguard;

import java.util.function.Supplier;

public abstract class Cls_281 {
    protected String id_5451;
    protected Object id_4366;
    protected Supplier id_5452 = Cls_281::id_5453;
    protected Runnable id_5454;

    public String getName() {
        return this.id_5451;
    }

    public Cls_281(String var1) {
        this.id_5451 = var1;
    }

    public Runnable id_3067() {
        return this.id_5454;
    }

    public Supplier id_0204() {
        return this.id_5452;
    }

    public Cls_281 id_5455(Supplier var1) {
        return this.Cls_746(var1);
    }

    public void id_5456() {
        if (this.id_5454 != null) {
            this.id_5454.run();
        }
    }

    private static String[] iu7ub5vk(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_5457(Supplier var1) {
        this.id_5452 = var1;
    }

    public void id_5458(Runnable var1) {
        this.id_5454 = var1;
    }

    public Object id_5459() {
        return this.id_4366;
    }

    public void id_5460(String var1) {
        this.id_5451 = var1;
    }

    public String id_5461() {
        return this.id_5451;
    }

    public String id_5462() {
        return Cls_722.id_5463(this);
    }

    protected boolean id_1570(Object var1) {
        return this.id_4366 != null && var1 != null ? this.id_4366 == var1 : false;
    }

    public Cls_281 id_5464(Runnable var1) {
        return this.Cls_594(var1);
    }

    private static Boolean id_5453() {
        return true;
    }

    public Cls_281 Cls_746(Supplier var1) {
        this.id_5452 = var1;
        return this;
    }

    public void id_5465(Object var1) {
        this.id_4366 = var1;
    }

    public Cls_281 Cls_594(Runnable var1) {
        this.id_5454 = var1;
        return this;
    }

    public boolean id_5466() {
        return (Boolean)this.id_5452.get();
    }

    public abstract Cls_281 InventorySorterModule(Object var1);
}
