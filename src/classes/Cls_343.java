package us.m0vy.moondlc.m0vyguard;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;

public class Cls_343 implements Cls_595 {
    private static Cls_343 id_0043 = new Cls_343();
    private final File id_6101 = new File(Cls_096.id_0913 + "/macros.json");
    private final List<Cls_800> id_6102 = new ArrayList<>();
    private static final int hhvato7dw = -782717065;
    private static final int vwcgzyb = 1551319897;



    private static void id_1139(Cls_800 var0) {
        if (var0.Cls_758.startsWith("/")) {
            mc.field_1724.field_3944.method_45730(var0.Cls_758.replace("/", ""));
        } else {
            mc.field_1724.field_3944.method_45729(var0.Cls_758);
        }
    }

    public File id_6103() {
        return this.id_6101;
    }

    public List id_6104() {
        return this.id_6102;
    }

    public boolean id_3850(String var1) {
        return this.id_6102.stream().anyMatch(x -> Cls_343.id_6105(var1, x));
    }

    public void id_6106() {
        id_6107.id_6108().id_6109(this.id_6101, this.id_6102);
    }

    private static boolean id_4395(String var0, Cls_800 var1) {
        return var1.getName().equalsIgnoreCase(var0);
    }

    private static boolean id_6110(int var0, Cls_800 var1) {
        return var1.id_6111() == var0;
    }

    private static boolean id_6105(String var0, Cls_800 var1) {
        return var1.getName().equalsIgnoreCase(var0);
    }

    public void id_6112() {
        id_6107.id_6108().id_6113(this.id_6101, this.id_6102);
    }

    private static CallSite oqhgc9jwqr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ hhvato7dw ^ var1.hashCode() ^ var5 + vwcgzyb + var8 * 936745117) + hhvato7dw) ^ vwcgzyb
                );
            }

            String[] var9 = tshwb9yp7e6h(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public void id_6114() {
        this.id_6102.clear();
        this.id_6112();
    }

    public void id_6115(String var1) {
        this.id_6102.removeIf(x -> Cls_343.id_4395(var1, x));
        this.id_6112();
    }

    public static Cls_343 Cls_342() {
        return id_0043;
    }

    public void Cls_457(String var1, String var2, int var3) {
        this.id_6102.add(new Cls_800(var1, var2, var3));
        this.id_6112();
    }

    public void id_1488(int var1) {
        if (mc.field_1724 != null) {
            this.id_6102.stream().filter(x -> Cls_343.id_6110(var1, x)).findFirst().ifPresent(Cls_343::id_1139);
        }
    }

    private static String[] tshwb9yp7e6h(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
