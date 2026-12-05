package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1799;
import net.minecraft.class_1829;
import net.minecraft.class_9280;
import net.minecraft.class_9334;

@ModuleInfo(name = "Sword Replace", category = ModuleCategory.id_2772, desc = "Replaces custom 3D sword models via resourcepack model data")
public class SwordReplaceModule extends ModuleBase {
    public static String[] id_10722 = new String[]{"Katana"};
    private static SwordReplaceModule id_8243 = new SwordReplaceModule();
    private final Cls_575 id_9913 = new Cls_575(this, "Model").id_6387(true);
    private final Map id_10723 = new HashMap();
    private static final int id_1476 = -1565204944;
    private static final int id_10724 = -1204735954;
    private static final int id_1181 = -97290525;
    private static final int id_7871 = 562974194;
    private static final int sa7slr4 = -1495664441;
    private static final int tji0tfth2w = -1672710801;

    public SwordReplaceModule() {
        if (id_10722 != null) {
            for (String var4 : id_10722) {
                Cls_743 var5 = new Cls_743(this.id_9913, var4);
                if ("Katana".equalsIgnoreCase(var4)) {
                    var5.id_1416();
                }

                this.id_10723.put(var4, new class_9280(List.of(), List.of(), List.of(var4), List.of()));
            }
        }
    }



    public static SwordReplaceModule id_5073() {
        int var0 = -1452093406;
        var0 = Integer.rotateLeft(var0 * -65443649, 12) ^ 723629294;
        int var1 = var0 ^ -1371616183;
        if ((var1 ^ var0) != -1371616183) {
            int var10000 = (122428523 ^ var0) + 1956129412;
        }

        return id_8243;
    }

    public class_9280 id_10725() {
        int var4 = id_10726.id_10727(1923356394);
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 25);
        int var5 = var4 ^ 18686508;
        if ((var5 ^ var4) != 18686508) {
            int var10000 = Integer.rotateRight(1941517510 ^ var4, 17) - 130745141;
        }

        if (!this.id_0007()) {
            return null;
        }

        Cls_743 var1 = this.id_9913.id_0343();
        if (var1 == null) {
            return null;
        }

        String var2 = var1.getName();
        class_9280 var3 = (class_9280)this.id_10723.get(var2);
        if (var3 == null) {
            var3 = new class_9280(List.of(), List.of(), Cls_348(var2), List.of());
            this.id_10723.put(var2, var3);
        }

        return var3;
    }

    private static String[] e3vlh34fva8s(String var0) {
        return var0.split("\u0002\u001e", -1);
    }

    private static String[] id_10527(String var0) {
        int var5 = -406432177;
        var5 = Integer.rotateLeft(var5 * -390329129, 6) ^ -1704538168;
        int var6 = var5 ^ 1813253589;
        if ((var6 ^ var5) != 1813253589) {
            int var10000 = (-1949148262 ^ var5) + -1991104333;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static List Cls_348(Object var0) {
        int var1 = -592330523;
        var1 = Integer.rotateLeft(var1 * 1473588025, 3) ^ -1358314367;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ -983938761;
        if ((var2 ^ var1) != -983938761) {
            int var10000 = (434866642 ^ var1) - 885601170;
        }

        return List.of(var0);
    }

    private static CallSite id_10728(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1274830983;
            var15 = Integer.rotateLeft(var15 * -1484020335, 28) ^ 1756372022;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 5);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 69213816;
            if ((var16 ^ var15) != 69213816) {
                int var10000 = (-1339850495 ^ var15) - 2001493300;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1181 ^ var1.hashCode() ^ var5 + id_7871 ^ var8 * 152774923 ^ id_1181, 3) ^ id_7871);
            }

            String[] var9 = id_10527(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public class_1799 id_7457(class_1799 var1) {
        if (this.id_0007() && var1 != null && !var1.method_7960() && var1.method_7909() instanceof class_1829) {
            class_9280 var2 = this.id_10725();
            if (var2 == null) {
                return var1;
            }

            class_1799 var3 = var1.method_7972();
            var3.method_57379(class_9334.field_49637, var2);
            return var3;
        } else {
            return var1;
        }
    }

    private static CallSite g95yjqd3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ sa7slr4 ^ var1.hashCode() ^ var5 + tji0tfth2w + var8 * -140784363) + sa7slr4) ^ tji0tfth2w
                );
            }

            String[] var9 = e3vlh34fva8s(new String(var7));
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

    private static String id_8704(String var0, int var1, int var2, int var3) {
        int var6 = 1416125753;
        var6 = Integer.rotateLeft(var6 * -1793374393, 7) ^ 473202981;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateRight(var1 ^ var6, 4);
        int var7 = var6 ^ -1553237833;
        if ((var7 ^ var6) != -1553237833) {
            int var10000 = (-150788722 ^ var6) + -2035657869;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1477729833) + var5 ^ id_1476, 16) ^ var2 + id_10724);
        }

        return new String(var4);
    }
}
