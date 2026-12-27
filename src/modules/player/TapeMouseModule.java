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
        if (mc.player != null) {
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
        if (var2.Cls_363((long)(var1 * Float.intBitsToFloat(Integer.rotateLeft(536871177, 22))))) {
            var3.run();
            var2.id_0237();
        }
    }

    private static void id_7264() {
        ((MinecraftClientAccessor)mc).invokeDoItemUse();
    }

    private static void id_6015() {
        ((MinecraftClientAccessor)mc).invokeDoAttack();
    }
}
