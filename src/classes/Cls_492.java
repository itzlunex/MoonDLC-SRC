package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public abstract class Cls_492 implements Cls_595 {
    protected float id_8340;
    protected float id_8341;
    protected float id_8342;
    protected float id_8343;
    private static final int la8pynjxzx3ik = 367057582;
    private static final int yd63awg9uo1it = 2041886829;

    protected Cls_492(float var1, float var2, float var3, float var4) {
        this.id_8340 = var1;
        this.id_8341 = var2;
        this.id_8342 = var3;
        this.id_8343 = var4;
    }

    protected Cls_492() {
        this(0.0F, 0.0F, 0.0F, 0.0F);
    }



    private static String[] sapmhj9otroeq(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_2012(double var1, double var3, Cls_669 var5) {
    }

    public void id_4280(float var1) {
        this.id_8343 = var1;
    }

    public float Cls_533() {
        return this.id_8343;
    }

    public void id_6536(double var1, double var3, double var5, double var7) {
    }

    public void id_7993(float var1) {
        this.id_8342 = var1;
    }

    public void id_8344(float var1) {
        this.id_8341 = var1;
    }

    public void id_0374(double var1, double var3, Cls_669 var5) {
    }

    public float id_1758() {
        return this.id_8341;
    }

    public void id_8345(int var1, int var2, int var3) {
    }

    public float id_0917() {
        return this.id_8340;
    }

    private static CallSite me1qhnvi(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateRight((var4 ^ la8pynjxzx3ik ^ var1.hashCode()) + var5 + yd63awg9uo1it + var8 ^ la8pynjxzx3ik, 21) + yd63awg9uo1it
                );
            }

            String[] var9 = sapmhj9otroeq(new String(var7));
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

    public void id_8346() {
    }

    public void id_8347(Cls_220 var1) {
        this.id_8348(var1);
        this.id_8349(var1);
    }

    public void id_8350(float var1, float var2) {
        this.id_8340 = var1;
        this.id_8341 = var2;
    }

    public boolean id_8351(char var1, int var2) {
        return false;
    }

    public boolean id_8352(float var1, float var2) {
        return Cls_759.id_7286(this.id_8340, this.id_8341, this.id_8342, this.id_8343, var1, var2);
    }

    public boolean id_8353(double var1, double var3) {
        return Cls_759.id_7286(this.id_8340, this.id_8341, this.id_8342, this.id_8343, var1, var3);
    }

    public float id_8354() {
        return this.id_8342;
    }

    public void id_8355(float var1, float var2, float var3, float var4) {
        this.id_8340 = var1;
        this.id_8341 = var2;
        this.id_8342 = var3;
        this.id_8343 = var4;
    }

    protected abstract void id_8349(Cls_220 var1);

    public void id_8356(float var1) {
        this.id_8340 = var1;
    }

    public boolean id_8357(Cls_220 var1) {
        return this.id_8352(var1.getMouseX(), var1.getMouseY());
    }

    public void id_8348(Cls_220 var1) {
    }
}
