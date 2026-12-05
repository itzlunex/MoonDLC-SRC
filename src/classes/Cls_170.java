package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_170 {
    private static Cls_546 id_3285 = Cls_546.id_2327;
    private final long id_3286;
    private final Cls_740 id_3287;
    private final Cls_740 id_3288;
    private final Cls_740 id_3289;
    private final Cls_740 id_3290;
    private static final int jeijww28 = 1088019022;
    private static final int z9pfvetab = -384391484;

    public Cls_170(long var1, Cls_349 var3) {
        this(var1, var3, id_3285);
    }

    public Cls_170(long var1, Cls_349 var3, Cls_546 var4) {
        this.id_3286 = var1;
        this.id_3287 = new Cls_740(var1, var3.id_0349(), var4);
        this.id_3288 = new Cls_740(var1, var3.id_0325(), var4);
        this.id_3289 = new Cls_740(var1, var3.id_0352(), var4);
        this.id_3290 = new Cls_740(var1, var3.id_0326(), var4);
    }

    public Cls_170(long var1) {
        this(var1, id_3285);
    }

    public Cls_170(long var1, Cls_546 var3) {
        this.id_3286 = var1;
        this.id_3287 = new Cls_740(var1, var3);
        this.id_3288 = new Cls_740(var1, var3);
        this.id_3289 = new Cls_740(var1, var3);
        this.id_3290 = new Cls_740(var1, var3);
    }



    public void id_0868(Cls_546 var1) {
        this.id_3287.id_0254(var1);
        this.id_3288.id_0254(var1);
        this.id_3289.id_0254(var1);
        this.id_3290.id_0254(var1);
    }

    public void id_3292(long var1) {
        this.id_3287.id_0252(var1);
        this.id_3288.id_0252(var1);
        this.id_3289.id_0252(var1);
        this.id_3290.id_0252(var1);
    }

    public Cls_349 id_2375() {
        return new Cls_349((int)this.id_3287.id_0228(), (int)this.id_3288.id_0228(), (int)this.id_3289.id_0228(), (int)this.id_3290.id_0228());
    }

    private static CallSite c4139drsg7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ jeijww28 ^ var1.hashCode() ^ var5 + z9pfvetab + var8 * 1243249469) + jeijww28) ^ z9pfvetab
                );
            }

            String[] var9 = vasel6xs1nfcrc(new String(var7));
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

    public void id_2356(Cls_349 var1) {
        if (var1 == null) {
            throw new NullPointerException("targetColor is marked non-null but is null");
        }

        this.id_3287.id_0255(var1.id_0349());
        this.id_3288.id_0255(var1.id_0325());
        this.id_3289.id_0255(var1.id_0352());
        this.id_3290.id_0255(var1.id_0326());
    }

    public void id_2352(Cls_349 var1) {
        if (var1 == null) {
            throw new NullPointerException("color is marked non-null but is null");
        }

        this.id_3287.id_3293(var1.id_0349());
        this.id_3288.id_3293(var1.id_0325());
        this.id_3289.id_3293(var1.id_0352());
        this.id_3290.id_3293(var1.id_0326());
    }

    private static String[] vasel6xs1nfcrc(String var0) {
        return var0.split("\u0002\u0011", -1);
    }
}
