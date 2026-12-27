package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Timer", category = ModuleCategory.id_2773, desc = "Changes the game tick speed")
public class TimerModule extends ModuleBase {
    private final Cls_366 id_6809 = new Cls_366(this, "Multiplier")
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    private final Cls_255<Cls_024> id_9411 = this::id_9412;
    private static final int TotemAnimationModule = 1812005206;
    private static final int id_9413 = -1207742340;

    @Override
    public void nc() {
        Cls_557.id_8787();
    }

    private void id_9412(Cls_024 var1) {
        if (mc.field_1724 != null) {
            if (mc.field_1687 != null) {
                Cls_557.id_5332(this.id_6809.id_0175());
                return;
            }
        }
    }

    private static String id_9415(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1062997571) + var5 ^ TotemAnimationModule, 26) ^ var2 + id_9413);
        }

        return new String(var4);
    }

    private static String[] id_9416(String var0) {
        return var0.split("\u0004\u0017", -1);
    }
}
