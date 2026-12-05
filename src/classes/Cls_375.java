package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_375 {
    private boolean id_6427;
    private final String id_6428;
    private final Cls_323 id_6429 = new Cls_323(250L, Cls_086.id_1740);
    private static final int z6rns5lu7vh = 695025814;
    private static final int zawuyybysh = 1172274148;

    public String getName() {
        return this.id_6428;
    }

    public Cls_375(String var1, boolean var2) {
        this.id_6427 = var2;
        this.id_6428 = var1;
    }

    public Cls_375(Cls_329 var1, String var2, boolean var3) {
        this.id_6427 = var3;
        this.id_6428 = var2;
        var1.id_5880.add(this);
    }



    private static String[] d2whduubeyxy(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_5896(boolean var1) {
        this.id_6427 = var1;
    }

    public Cls_323 id_6430() {
        return this.id_6429;
    }

    private static CallSite k0i1fhlxmc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ z6rns5lu7vh ^ var1.hashCode() ^ var5 + zawuyybysh + var8 * 2091037875) + z6rns5lu7vh) ^ zawuyybysh
                );
            }

            String[] var9 = d2whduubeyxy(new String(var7));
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

    public static Cls_375 id_6431(String var0, boolean var1) {
        return new Cls_375(var0, var1);
    }

    public boolean Cls_128() {
        return this.id_6427;
    }

    public void id_6053() {
        this.id_6427 = !this.id_6427;
    }

    public static Cls_375 id_6365(String var0) {
        return new Cls_375(var0, true);
    }
}
