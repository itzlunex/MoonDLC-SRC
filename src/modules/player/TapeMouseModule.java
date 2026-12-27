package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.mixin.accessors.MinecraftClientAccessor;

@ModuleInfo(name = "Tape Mouse", category = ModuleCategory.id_2774, desc = "Automatically holds down mouse buttons")
public class TapeMouseModule extends ModuleBase {
    private final Cls_214 id_1688 = new Cls_214(this, "Attack").id_0305(true);
    private final Cls_214 id_2879 = new Cls_214(this, "Use").id_0305(false);
    private final Cls_366 id_5080 = new Cls_366(this, "Attack delay", this::PositionRenderModule)
        .id_0154(1.0F)
        .id_0155(20.0F)
        .id_0156(1.0F)
        .id_0157(10.0F);
    private final Cls_366 id_7256 = new Cls_366(this, "Use delay", this::id_1944)
        .id_0154(1.0F)
        .id_0155(20.0F)
        .id_0156(1.0F)
        .id_0157(10.0F);
    private final Cls_447 id_7257 = new Cls_447();
    private final Cls_447 id_7258 = new Cls_447();
    private final Cls_255<Cls_024> id_7259 = this::id_7260;
    private static final int id_7261 = -102266505;
    private static final int Cls_245 = -1126216868;

    private boolean id_1944() {
        return !this.id_2879.id_0179();
    }

    private void id_7260(Cls_024 var1) {
        if (mc.field_1724 != null) {
            if (this.id_1688.id_0179()) {
                this.id_7263(this.id_5080.id_0175(), this.id_7257, TapeMouseModule::id_6015);
            }

            if (this.id_2879.id_0179()) {
                this.id_7263(this.id_7256.id_0175(), this.id_7258, TapeMouseModule::id_7264);
            }

            return;
        }
    }

    private boolean PositionRenderModule() {
        return !this.id_1688.id_0179();
    }

    private void id_7263(float var1, Cls_447 var2, Runnable var3) {
        if (var2.Cls_363((long)(var1 * Float.intBitsToFloat(id_7267(536871177, 22))))) {
            var3.run();
            var2.id_0237();
        }
    }

    private static int id_7267(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String[] pwz7pytm2u(String var0) {
        return var0.split("\u0005\u001a", -1);
    }

    private static void id_7264() {
        ((MinecraftClientAccessor)mc).invokeDoItemUse();
    }

    private static String id_7269(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1087548128) + var2 ^ var5 * 1077628667) ^ id_7261) + Cls_245);
        }

        return new String(var4);
    }

    private static String[] id_7266(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_6015() {
        ((MinecraftClientAccessor)mc).invokeDoAttack();
    }
}
