package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_4587;

public class Cls_331 implements Cls_412 {
    private double id_5920;
    private double id_5921;
    private double id_5922;
    private double id_5923;
    public static final double id_5924 = 1.0;
    private final Cls_740 id_5925 = new Cls_740(100L, Cls_546.Cls_561);
    private static final int x6woguvnxd = 981679194;
    private static final int kk46gf7cd = 984177230;

    public Cls_331() {
        this.id_5921 = 0.0;
        this.id_5922 = 0.0;
        this.id_5923 = 28.0;
    }



    public void id_5926(double var1) {
        this.id_5922 = Math.min(Math.max(this.id_5922 + var1 * this.id_5923, this.id_5920), 0.0);
    }

    public void id_5927() {
        this.id_5922 = Math.min(Math.max(this.id_5922, this.id_5920), 0.0);
        double var1 = (this.id_5922 - this.id_5921) * 0.18;
        this.id_5921 += var1;
        if (Math.abs(this.id_5922 - this.id_5921) < 0.05) {
            this.id_5921 = this.id_5922;
        }
    }

    public void id_5024(double var1) {
        this.id_5922 = var1;
    }

    public double id_5928() {
        return this.id_5922;
    }

    public double id_1682() {
        return -this.id_5921;
    }

    public double id_1274() {
        return this.id_5920;
    }

    public void id_0569() {
        this.id_5921 = 0.0;
        this.id_5922 = 0.0;
    }

    public void id_5929(double var1) {
        this.id_5920 = var1;
        this.id_5922 = Math.min(Math.max(this.id_5922, this.id_5920), 0.0);
    }

    public void id_0890(int var1) {
        if (var1 == 265) {
            this.id_5926(1.0);
        } else if (var1 == 264) {
            this.id_5926(-1.0);
        }
    }

    public void id_5930(class_4587 var1, double var2, double var4, double var6, double var8, double var10) {
        if (!(var10 <= var8)) {
            double var12 = 50.0;
            double var14 = var4 + this.id_5921 / this.id_5920 * (var8 - var12);
        }
    }

    private static CallSite n9yevltcnp0sd(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ x6woguvnxd ^ var1.hashCode()) + var5 + kk46gf7cd + var8 ^ x6woguvnxd, 17) + kk46gf7cd
                );
            }

            String[] var9 = w6p8yyxw(new String(var7));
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

    public void id_5931(double var1) {
        this.id_5923 = var1;
    }

    private static String[] w6p8yyxw(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public double id_5932() {
        return this.id_5923;
    }

    public void id_5933(double var1) {
        this.id_5921 = var1;
    }

    public Cls_740 Cls_421() {
        return this.id_5925;
    }
}
