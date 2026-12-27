package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.Moondlc;

public class Cls_236 {
    private final Cls_255<Cls_024> id_2002 = Cls_236::id_0655;
    private final Cls_255<Cls_657> id_4853 = Cls_236::id_4854;
    private final Cls_255<Cls_517> id_4855 = this::id_4856;

    public Cls_236() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    private static void id_4854(Cls_657 var0) {
        Moondlc.getInstance().getRotationHandler().id_4858(var0.id_0333());
    }

    private void id_4856(Cls_517 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Cls_802 var2 = Moondlc.INSTANCE.getRotationHandler();
        Cls_790 var3 = var2.id_0503();
        if (!var2.id_0504() && var3 != null && var3.id_3662() == Cls_299.id_3496 && !this.id_4859()) {
            var1.id_4860(Moondlc.getInstance().getRotationHandler().id_0505().id_0036());
        }
    }

    private boolean id_4859() {
        AuraModule var1 = AuraModule.id_4217();
        return var1.id_0007() && var1.id_4673() != null && (id_4861(var1.id_0501, var1.id_4862) || id_4863(var1.id_0501, var1.id_4864));
    }

    private static void id_0655(Cls_024 var0) {
        Moondlc.getInstance().getRotationHandler().id_0559();
    }

    private static boolean id_4861(Cls_575 var0, Cls_743 var1) {
        return var0.id_0172(var1);
    }

    private static boolean id_4863(Cls_575 var0, Cls_743 var1) {
        return var0.id_0172(var1);
    }
}
