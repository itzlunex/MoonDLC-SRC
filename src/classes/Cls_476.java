package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import us.movy.moondlc.Moondlc;

public class Cls_476 {
    public static final Cls_349[] id_3753 = new Cls_349[0];
    private Cls_349 id_8219 = null;
    private Cls_410 id_3311 = Cls_410.id_0523;
    private static final int iiufqy4i7iu = 830067972;
    private static final int ofru6tcfwxc = 623040608;



    public Cls_349 Cls_772() {
        return this.id_2364().getFlatColor();
    }

    private static CallSite bw8a1lti8ypby(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ iiufqy4i7iu ^ var1.hashCode()) + var5 + ofru6tcfwxc + var8 ^ iiufqy4i7iu, 24) + ofru6tcfwxc
                );
            }

            String[] var9 = enj51ke6lcpcxz(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static String[] enj51ke6lcpcxz(String var0) {
        return var0.split("\u0003\u001c", -1);
    }

    public Cls_349 id_5535() {
        return this.id_2364().getEnabledModulesColor();
    }

    public Cls_349 id_8220() {
        return this.id_2364().getOutlineColor();
    }

    public void id_3546(Cls_349 var1) {
        this.id_2364().setTextColor(var1);
    }

    public void id_8221(Cls_349 var1) {
        this.id_2364().setBackgroundColor(var1);
    }

    public Cls_349 id_8222() {
        return this.id_8219;
    }

    public Cls_349 id_8223() {
        return this.id_2364().getAdditionalColor();
    }

    public Cls_349 id_8224() {
        return this.id_2364().getBackgroundColor();
    }

    public void id_8225(int var1) {
        if (var1 >= 0 && var1 < id_3753.length) {
            this.id_8219 = id_3753[var1];
        }
    }

    public void id_8065(Cls_349 var1) {
        this.id_8219 = var1;
    }

    public void id_8226() {
        this.id_3311 = this.id_3311 == Cls_410.id_0523 ? Cls_410.id_7018 : Cls_410.id_0523;
    }

    public Cls_410 id_2364() {
        return this.id_3311;
    }

    public Cls_349 id_8227() {
        return this.id_2364().getTextColor();
    }

    public Cls_349 id_8228() {
        Cls_349 var1 = Cls_305.id_3012().Cls_757();
        return var1 != null ? var1 : this.id_2364().getAccentColor();
    }

    public void id_3943() {
        this.id_8219 = null;
    }

    public Cls_349 id_8229() {
        return this.id_2364().getIconsColor();
    }

    public void id_8230(Cls_349 var1) {
        this.id_2364().setAccentColor(var1);
    }

    public void id_2503(Cls_410 var1) {
        this.id_3311 = var1;
    }

    public void id_8231(Cls_349 var1) {
        this.id_2364().setAdditionalColor(var1);
    }

    public void id_8232() {
        try {
            Moondlc.getInstance().getFileManager().id_2358("client");
        } catch (Exception var2) {
        }
    }
}
