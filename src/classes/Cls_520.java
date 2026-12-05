package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class Cls_520 extends Cls_281 {
    private final List id_8525 = new ArrayList();
    private static final int fgjap9ty = 1223044366;
    private static final int szs26j7wq73v6 = 1912087779;

    public Cls_520(String var1) {
        super(var1);
    }

    @Override
    public Cls_281 InventorySorterModule(Object var1) {
        this.id_4366 = var1;
        return this;
    }



    public Cls_520 values(String... var1) {
        this.id_8525.addAll(Arrays.asList(var1));
        if (this.id_4366 == null && !this.id_8525.isEmpty()) {
            this.id_4366 = this.id_8525.getFirst();
        }

        return this;
    }

    public Cls_520 values(Enum... var1) {
        this.id_8525.addAll(Arrays.stream(var1).map(Cls_520::id_2520).toList());
        if (this.id_4366 == null && !this.id_8525.isEmpty()) {
            this.id_4366 = this.id_8525.getFirst();
        }

        return this;
    }

    private static String[] n6n6boz10hj8jt(String var0) {
        return var0.split("\u0003\u001c", -1);
    }

    public boolean id_2326(String var1) {
        return ((String)this.id_4366).equals(var1);
    }

    public List id_8526() {
        return this.Cls_459().stream().map(x -> this.id_8299(String.valueOf(x))).toList();
    }

    public boolean id_8527(Enum var1) {
        if (var1 == null) {
            return false;
        }

        String var2 = var1 instanceof Cls_290 ? ((Cls_290)var1).getName() : var1.name();
        return ((String)this.id_4366).equals(var2);
    }

    private static CallSite qzbq2ht9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ fgjap9ty ^ var1.hashCode()) + var5 + szs26j7wq73v6 + var8 ^ fgjap9ty, 7) + szs26j7wq73v6
                );
            }

            String[] var9 = n6n6boz10hj8jt(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public String id_8528() {
        return Cls_722.id_8529(this, (String)this.id_5459());
    }

    private static String id_2520(Enum var0) {
        return var0 instanceof Cls_290 ? ((Cls_290)var0).getName() : var0.name();
    }

    public List Cls_459() {
        return this.id_8525;
    }

    public Cls_520 Cls_746(Supplier var1) {
        return (Cls_520)super.Cls_746(var1);
    }

    public void id_5465(String var1) {
        if (!this.id_1570(var1)) {
            super.id_5465(var1);
            this.id_5456();
        }
    }

    public Cls_520 Cls_594(Runnable var1) {
        return (Cls_520)super.Cls_594(var1);
    }

    private String id_8299(String var1) {
        return Cls_722.id_8529(this, var1);
    }

    public Cls_520 InventorySorterModule(Enum var1) {
        return this.InventorySorterModule(var1 != null ? (var1 instanceof Cls_290 ? ((Cls_290)var1).getName() : var1.name()) : null);
    }

    public Cls_520 InventorySorterModule(String var1) {
        this.id_5465(var1);
        return this;
    }
}
