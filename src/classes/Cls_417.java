package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_417 {
    private final Cls_754 id_7062;
    private final String id_7063;
    private final Cls_447 id_7064 = new Cls_447();
    private final long id_7065;
    private final Cls_740 Cls_559 = new Cls_740(300L, Cls_546.id_7066);
    private final Cls_740 id_7067 = new Cls_740(300L, Cls_546.id_2327);
    private static final int i2xyvx9ode94o = 1670914578;
    private static final int hwqngihv = -1283494844;

    public Cls_417(Cls_754 var1, String var2) {
        this.id_7062 = var1;
        this.id_7063 = var2;
        this.id_7065 = 1000L;
    }



    public boolean id_5701() {
        return this.Cls_559.id_0228() == 0.0F && this.id_7064.Cls_363(this.id_7065);
    }

    public void id_5695() {
        this.Cls_559.id_0255(this.id_7064.Cls_363(this.id_7065) ? 0.0F : 1.0F);
    }

    public String TotemAnimationModule() {
        return this.id_7063;
    }

    public Cls_447 id_7068() {
        return this.id_7064;
    }

    public Cls_740 id_7069() {
        return this.id_7067;
    }

    public long id_7070() {
        return this.id_7065;
    }

    private static String[] hnbnzkeuy(String var0) {
        return var0.split("\u0006\u0018", -1);
    }

    public Cls_754 id_7071() {
        return this.id_7062;
    }

    public Cls_740 id_7072() {
        return this.Cls_559;
    }

    private static CallSite a7xfs4j96ksh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ i2xyvx9ode94o ^ var1.hashCode() ^ var5 + hwqngihv ^ var8 * -522130289 ^ i2xyvx9ode94o, 8) ^ hwqngihv
                );
            }

            String[] var9 = hnbnzkeuy(new String(var7));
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
