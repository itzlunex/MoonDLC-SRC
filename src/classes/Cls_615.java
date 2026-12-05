package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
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
    private static final int qo5y3n4v6 = -440430063;
    private static final int e6axfs9diw4 = 950979851;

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



    private static CallSite ywyda40iz9xb2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ qo5y3n4v6 ^ var1.hashCode()) + var5 + e6axfs9diw4 + var8 ^ qo5y3n4v6, 9) + e6axfs9diw4
                );
            }

            String[] var9 = o06oss56nt(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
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

    private static String[] o06oss56nt(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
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
