package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.Moondlc;

public class Cls_448 implements Cls_412 {
    private final Cls_255<Cls_021> id_4253 = Cls_448::id_7097;

    public Cls_448() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    private static void id_7097(Cls_021 var0) {
        Cls_002 var1 = Moondlc.getInstance().getMenuScreen();
        if (var1 != null) {
            var1.getMenuAnimation().id_0255(var1.isClosing() ? 0.0F : 1.0F);
            if (var1.isClosing() && !(mc.currentScreen instanceof Cls_002)) {
                if (var1.getMenuAnimation().id_0228() > 0.01F) {
                    Cls_128 var2 = Cls_128.of(var0.id_0821(), -1, -1, mc.getRenderTickCounter().getTickDelta(false));
                    var1.render(var2);
                } else {
                    var1.finishCloseAnimation();
                }
            }
        }
    }
}
