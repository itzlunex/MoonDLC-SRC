package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.Moondlc;

public abstract class Cls_002 extends Cls_314 {
    protected final Cls_740 id_0004 = new Cls_740(350L, Cls_546.Cls_561);
    protected boolean id_0005 = false;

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
