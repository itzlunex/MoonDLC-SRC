package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Objects;

public class Cls_641 {
    private final Cls_615 id_9741;
    private final String id_4879;
    private final String id_2788;
    private final Cls_323 id_9742 = new Cls_323(250L, Cls_086.id_1740);
    private static final int cgodrd1uvdkh = -1924671827;
    private static final int avbug83l = 1124410458;

    public String getName() {
        return this.id_4879;
    }

    public Cls_641(Cls_615 var1, String var2) {
        this.id_9741 = var1;
        this.id_4879 = var2;
        this.id_2788 = "";
        if (var1.id_9537.isEmpty()) {
            this.id_7172();
        }

        var1.id_9537.add(this);
    }

    public Cls_641(Cls_615 var1, String var2, String var3) {
        this.id_9741 = var1;
        this.id_4879 = var2;
        this.id_2788 = var3;
        if (var1.id_9537.isEmpty()) {
            this.id_7172();
        }

        var1.id_9537.add(this);
    }



    private static String[] vrdw00hg4wrr30(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite hpf8evg8bm(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ cgodrd1uvdkh ^ var1.hashCode() ^ var5 + avbug83l ^ var8 * 907387561 ^ cgodrd1uvdkh, 4) ^ avbug83l
                );
            }

            String[] var9 = vrdw00hg4wrr30(new String(var7));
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

    public int id_9743() {
        return Objects.hash(this.id_9741, this.id_4879, this.id_2788);
    }

    public String id_9744() {
        return this.id_2788;
    }

    public Cls_615 id_8573() {
        return this.id_9741;
    }

    public String Cls_240() {
        return this.id_4879;
    }

    public Cls_323 id_9745() {
        return this.id_9742;
    }

    public boolean id_9548() {
        return this.id_9741.id_9545() == this;
    }

    public Cls_641 id_7172() {
        this.id_9741.id_1209(this);
        return this;
    }

    public boolean id_4179(Object var1) {
        if (var1 == this) {
            return true;
        } else if (var1 != null && var1.getClass() == this.getClass()) {
            Cls_641 var2 = (Cls_641)var1;
            return Objects.equals(this.id_9741, var2.id_9741) && Objects.equals(this.id_4879, var2.id_4879) && Objects.equals(this.id_2788, var2.id_2788);
        } else {
            return false;
        }
    }
}
