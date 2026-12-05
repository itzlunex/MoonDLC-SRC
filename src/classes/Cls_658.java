package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Objects;
import java.util.function.BooleanSupplier;

public class Cls_658 {
    private final Cls_019 id_0030;
    private final String id_9960;
    private final String id_9809;
    private final Cls_740 id_9313 = new Cls_740(300L, Cls_546.id_0201);
    private final Cls_740 id_7745 = new Cls_740(300L, Cls_546.id_0201);
    private final Cls_740 id_9961 = new Cls_740(300L, Cls_546.Cls_561);
    private float id_9962;
    private boolean id_2302;
    private final BooleanSupplier id_7870;
    private Cls_342 id_1710;
    private Cls_342 Cls_813;
    private Cls_342 id_1155;
    private boolean id_9963;
    private static final int dxbr3s7 = 999906984;
    private static final int pahawzi94dfa = 1849464663;

    public String getName() {
        return this.id_9960;
    }

    public Cls_658(Cls_019 var1, String var2) {
        this(var1, var2, "", Cls_658::id_9964);
    }

    public Cls_658(Cls_019 var1, String var2, String var3, BooleanSupplier var4) {
        this.id_0030 = var1;
        this.id_9960 = var2;
        this.id_9809 = var3;
        this.id_7870 = var4;
        var1.id_0530(this);
    }

    public Cls_658(Cls_019 var1, String var2, String var3) {
        this(var1, var2, var3, Cls_658::id_9965);
    }



    public boolean id_0520() {
        return this.id_2302;
    }

    public Cls_658 id_6050() {
        if (this.id_2302) {
            return this;
        }

        if (this.id_0030.id_0535().contains(this)) {
            if (this.id_0030.id_0535().size() > this.id_0030.id_0531()) {
                this.id_0030.id_0535().remove(this);
            }
        } else {
            this.id_0030.id_0535().add(this);
        }

        return this;
    }

    public boolean id_0525() {
        return this.id_0030.id_0535().contains(this);
    }

    public boolean id_5271() {
        return this.id_9963;
    }

    public Cls_342 id_1588() {
        return this.id_1710;
    }

    public void id_6522(float var1) {
        this.id_9962 = var1;
    }

    private static String[] qxdtc7nptjc506(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float id_9966() {
        return this.id_9962;
    }

    public BooleanSupplier id_9967() {
        return this.id_7870;
    }

    public Cls_342 id_9968() {
        return this.Cls_813;
    }

    private static boolean id_9965() {
        return false;
    }

    public void id_9969(boolean var1) {
        this.id_2302 = var1;
    }

    public Cls_019 id_1733() {
        return this.id_0030;
    }

    private static boolean id_9964() {
        return false;
    }

    public void id_7505(Cls_342 var1) {
        this.id_1155 = var1;
    }

    public Cls_658 id_9970() {
        this.id_2302 = true;
        this.id_0030.id_0526(this);
        return this;
    }

    public boolean id_1373(Object var1) {
        if (var1 == this) {
            return true;
        } else if (var1 != null && var1.getClass() == this.getClass()) {
            Cls_658 var2 = (Cls_658)var1;
            return Objects.equals(this.id_0030, var2.id_0030) && Objects.equals(this.id_9960, var2.id_9960) && Objects.equals(this.id_9809, var2.id_9809);
        } else {
            return false;
        }
    }

    public Cls_740 id_9971() {
        return this.id_7745;
    }

    public Cls_658 id_0577() {
        if (!this.id_0030.id_0535().contains(this)) {
            this.id_0030.id_0535().add(this);
        }

        return this;
    }

    private static CallSite h1m41y8p6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ dxbr3s7 ^ var1.hashCode()) + var5 + pahawzi94dfa + var8 ^ dxbr3s7, 11) + pahawzi94dfa
                );
            }

            String[] var9 = qxdtc7nptjc506(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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

    public Cls_740 id_9972() {
        return this.id_9961;
    }

    public void id_9973(boolean var1) {
        this.id_9963 = var1;
    }

    public String id_2849() {
        return this.id_9809;
    }

    public void id_9974(Cls_342 var1) {
        this.id_1710 = var1;
    }

    public int id_9975() {
        return Objects.hash(this.id_0030, this.id_9960, this.id_9809);
    }

    public Cls_342 id_9976() {
        return this.id_1155;
    }

    public boolean id_2857() {
        return this.id_7870 != null && this.id_7870.getAsBoolean();
    }

    public String id_9977() {
        return this.id_9960;
    }

    public void Cls_059(Cls_342 var1) {
        this.Cls_813 = var1;
    }

    public Cls_740 id_9978() {
        return this.id_9313;
    }
}
