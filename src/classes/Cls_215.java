package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_215 {
    public final String id_4417;
    public final String id_4418;
    public final String id_4419;
    private static final int hg6llsiz9 = 1249296986;
    private static final int x5vt95o4gqbxk = -1996748328;

    public Cls_215(String orig, String big, String small) {
        this.id_4417 = orig;
        this.id_4418 = big;
        this.id_4419 = small;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = -1557169358;
        var2 = Integer.rotateLeft(var2 * 2004907819, 18) ^ 655297897;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 20);
        int var3 = var2 ^ 995785037;
        if ((var3 ^ var2) != 995785037) {
            int var10000 = (-1737162113 ^ var2) + -550269067;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_215 that)) return false;
        return java.util.Objects.equals(this.id_4417, that.id_4417) && java.util.Objects.equals(this.id_4418, that.id_4418) && java.util.Objects.equals(this.id_4419, that.id_4419);
    }

    @Override
    public final String toString() {
        int var1 = id_4420.id_4421(-947102931);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ 157877290;
        if ((var2 ^ var1) != 157877290) {
            int var10000 = Integer.rotateRight(-823828729 ^ var1, 12) - 304357652;
        }

        return "Cls_215[" + "id_4417=" + this.id_4417 + ", " + "id_4418=" + this.id_4418 + ", " + "id_4419=" + this.id_4419 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 1873079202;
        var1 = Integer.rotateLeft(var1 * 2021490385, 3) ^ 637954293;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1443107333;
        if ((var2 ^ var1) != 1443107333) {
            int var10000 = (966850983 ^ var1) + 1939405730;
        }

        return java.util.Objects.hash(this.id_4417, this.id_4418, this.id_4419);
    }

    public String big() {
        int var1 = -2063105483;
        var1 = Integer.rotateLeft(var1 * -625984443, 22) ^ 296321572;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1481815024;
        if ((var2 ^ var1) != -1481815024) {
            int var10000 = (581619237 ^ var1) - 208628779;
        }

        return this.id_4418;
    }

    public String orig() {
        int var1 = id_4420.id_4421(648722599);
        int var2 = var1 ^ 882191394;
        if ((var2 ^ var1) != 882191394) {
            int var10000 = Integer.rotateLeft(306156677 ^ var1, 5) - 974166870;
            var10000 = (int)(-3419011979487679665L ^ var1 ^ -8646767136091927349L);
        }

        return this.id_4417;
    }

    public String small() {
        int var1 = 1591691435;
        var1 = Integer.rotateLeft(var1 * 2035991843, 21) ^ 418240437;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -1758966811;
        if ((var2 ^ var1) != -1758966811) {
            int var10000 = (-906558642 ^ var1) + 1869881993;
        }

        return this.id_4419;
    }

    private static String[] supxi55q4282po(String var0) {
        return var0.split("\u0002\u000f", -1);
    }

    private static CallSite xsj3wcoy6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ hg6llsiz9 ^ var1.hashCode() ^ var5 + x5vt95o4gqbxk ^ var8 * -1519390349 ^ hg6llsiz9, 15)
                        ^ x5vt95o4gqbxk
                );
            }

            String[] var9 = supxi55q4282po(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
