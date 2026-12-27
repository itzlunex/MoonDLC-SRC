package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

public class Cls_565 {
    private final Identifier id_7975;

    public Cls_565(String var1) {
        if (var1.contains(":")) {
            this.id_7975 = Identifier.of(var1);
        } else if (var1.contains("/")) {
            this.id_7975 = Cls_126.id(var1);
        } else {
            this.id_7975 = Cls_126.id("icons/category/" + var1);
        }
    }

    public Identifier id_6290() {
        return this.id_7975;
    }
}
