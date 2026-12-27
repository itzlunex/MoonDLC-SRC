package us.m0vy.moondlc.m0vyguard;

import net.minecraft.text.Text;

public sealed interface Cls_714 permits Cls_034, Cls_609 {
    static Cls_034 Cls_521(Object var0) {
        return new Cls_034(var0);
    }

    static Cls_609 id_0857(String var0) {
        id_0847.id_0850(Text.of(var0));
        return new Cls_609(var0);
    }
}
