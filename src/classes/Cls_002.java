package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import us.movy.moondlc.Moondlc;

public abstract class Cls_002 extends Cls_314 {
    protected final Cls_740 id_0004 = new Cls_740(350L, Cls_546.Cls_561);
    protected boolean id_0005 = false;
    private static final int leib7cyrmn4cj = 1510751450;
    private static final int zvgr1d7 = -451316098;



    public boolean isClosing() {
        return this.id_0005;
    }

    public void finishCloseAnimation() {
        this.id_0005 = true;
        MenuModule var1 = (MenuModule)Moondlc.getInstance().getModuleManager().id_0006(MenuModule.class);
        if (var1 != null && var1.id_0007()) {
            var1.Cls_368(false);
        }

        if (Moondlc.getInstance().getMenuScreen() == this) {
            Moondlc.getInstance().setMenuScreen(null);
        }
    }

    private static CallSite zvw8oowwxtn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ leib7cyrmn4cj ^ var1.hashCode()) + var5 + zvgr1d7 + var8 ^ leib7cyrmn4cj, 23) + zvgr1d7
                );
            }

            String[] var9 = jycx67j1h(new String(var7));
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

    public Cls_740 getMenuAnimation() {
        return this.id_0004;
    }

    public void setClosing(boolean var1) {
        this.id_0005 = var1;
    }

    private static String[] jycx67j1h(String var0) {
        return var0.split("\u0005\u000e", -1);
    }
}
