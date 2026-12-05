package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_647 {
    private final String id_4622;
    private final boolean id_9850;
    private final boolean id_0508;
    private final Cls_677 id_9851;
    private static final int pzne0svq03 = -1197658774;
    private static final int gims1sz = -1113041277;

    public Cls_647(String name, boolean required, boolean vararg, Cls_677 validator) {
        this.id_4622 = name;
        this.id_9850 = required;
        this.id_0508 = vararg;
        this.id_9851 = validator;
    }



    public String name() {
        int var1 = -1926568907;
        var1 = Integer.rotateLeft(var1 * 4319669, 19) ^ 2140851928;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1420386636;
        if ((var2 ^ var1) != -1420386636) {
            int var10000 = (645692033 ^ var1) - -745183686;
        }

        return this.id_4622;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = -425146354;
        var2 = Integer.rotateLeft(var2 * 2114894269, 6) ^ -34390288;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 15);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 799150853;
        if ((var3 ^ var2) != 799150853) {
            int var10000 = (-922035445 ^ var2) - -801674854;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_647 that)) return false;
        return java.util.Objects.equals(this.id_4622, that.id_4622) && java.util.Objects.equals(this.id_9850, that.id_9850) && java.util.Objects.equals(this.id_0508, that.id_0508) && java.util.Objects.equals(this.id_9851, that.id_9851);
    }

    @Override
    public final String toString() {
        int var1 = id_3824.id_9852(1790750703);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -1050890340;
        if ((var2 ^ var1) != -1050890340) {
            int var10000 = (Integer.rotateRight(-1411383181 ^ var1, 8) + -729961176) * -1411383181;
        }

        return "Cls_647[" + "id_4622=" + this.id_4622 + ", " + "id_9850=" + this.id_9850 + ", " + "id_0508=" + this.id_0508 + ", " + "id_9851=" + this.id_9851 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -1467661452;
        var1 = Integer.rotateLeft(var1 * -1072529233, 7) ^ -2064521066;
        int var2 = var1 ^ -841197178;
        if ((var2 ^ var1) != -841197178) {
            int var10000 = (1700338418 ^ var1) + -1873016297;
        }

        return java.util.Objects.hash(this.id_4622, this.id_9850, this.id_0508, this.id_9851);
    }

    public boolean required() {
        int var1 = 295576981;
        var1 = Integer.rotateLeft(var1 * 1206484419, 5) ^ 704395708;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -247088055;
        if ((var2 ^ var1) != -247088055) {
            int var10000 = (-522479140 ^ var1) + -2082700391;
        }

        return this.id_9850;
    }

    public Cls_677 validator() {
        int var1 = id_3824.id_9852(320591753);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1600484941;
        if ((var2 ^ var1) != -1600484941) {
            int var10000 = (Integer.rotateRight(-1283367366 ^ var1, 9) + -1056438207) * -1283367365;
        }

        return this.id_9851;
    }

    public boolean vararg() {
        int var1 = id_3824.id_9852(-1323919603);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -614488172;
        if ((var2 ^ var1) != -614488172) {
            int var10000 = (Integer.rotateLeft(1783181465 ^ var1, 16) + -482704958) * 1783181465;
            var10000 = (int)(-6270243628303193265L ^ var1 ^ -4595779271272104922L);
        }

        return this.id_0508;
    }

    private static String[] vxqi59517jkj11(String var0) {
        return var0.split("\b\u000f", -1);
    }

    private static CallSite rpm43u16pfr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ pzne0svq03 ^ var1.hashCode() ^ var5 + gims1sz ^ var8 * -1087642929 ^ pzne0svq03, 15) ^ gims1sz
                );
            }

            String[] var9 = vxqi59517jkj11(new String(var7));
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
}
