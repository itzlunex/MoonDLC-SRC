package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Supplier;

public abstract class Cls_281 {
    protected String id_5451;
    protected Object id_4366;
    protected Supplier id_5452 = Cls_281::id_5453;
    protected Runnable id_5454;
    private static final int qtwz9hg = 1624073315;
    private static final int zoxjurjqx0yq = 1984937261;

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

    private static CallSite ee0g7si2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ qtwz9hg ^ var1.hashCode() ^ var5 + zoxjurjqx0yq + var8 * -1871931369) + qtwz9hg) ^ zoxjurjqx0yq
                );
            }

            String[] var9 = iu7ub5vk(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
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
