package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

@ModuleInfo(name = "Ambience", category = ModuleCategory.Cls_213, desc = "Custom world time, weather and fog")
public class AmbienceModule extends ModuleBase {
    private static AmbienceModule id_10302;
    public final Cls_575 id_3494 = new Cls_575(this, "Time");
    public final Cls_575 id_10303 = new Cls_575(this, "Weather");
    private static final int id_10304 = -739243463;
    private static final int id_10305 = 814690548;

    public AmbienceModule() {
        id_10302 = this;

        for (Cls_823 var4 : Cls_823.values()) {
            new Cls_743(this.id_3494, var4.getName());
        }

        for (Cls_425 var8 : Cls_425.values()) {
            new Cls_743(this.id_10303, var8.getName());
        }

        this.id_3494.id_1215((Cls_743)this.id_3494.id_1202().get(1));
        this.id_10303.id_1215((Cls_743)this.id_10303.id_1202().get(1));
    }

    public float Cls_452() {
        return 0.0F;
    }

    public long id_7649(long var1) {
        long var3 = 0L;

        block1: {
            if (mc.world != null) {
                if (this.id_0007()) {
                    if (this.id_3494.id_1907("Dawn")) {
                        var3 = 23041L;
                        break block1;
                    }

                    if (!this.id_3494.id_1907("Day")) {
                        if (this.id_3494.id_1907("Noon")) {
                            var3 = 6000L;
                            break block1;
                        }

                        if (this.id_3494.id_1907("Dusk")) {
                            var3 = 12610L;
                            break block1;
                        }

                        if (!this.id_3494.id_1907("Night")) {
                            if (this.id_3494.id_1907("Mid Night")) {
                                var3 = 18000L;
                                break block1;
                            }

                            var3 = var1;
                            break block1;
                        }

                        var3 = 13000L;
                        break block1;
                    }

                    var3 = 1000L;
                    break block1;
                }
            }

            var3 = var1;
        }

        return var3;
    }

    public boolean id_10309() {
        return false;
    }

    public boolean id_8572() {
        return false;
    }

    public Cls_349 id_3897() {
        return Cls_349.Cls_121;
    }

    public Identifier id_0194() {
        return null;
    }

    public boolean id_2529() {
        return false;
    }

    public float id_10310() {
        return 1.0F;
    }

    public boolean id_3033() {
        return false;
    }

    public boolean id_10311() {
        return false;
    }

    public Cls_683 id_1138() {
        return null;
    }

    public Cls_349 id_10312() {
        return Cls_349.Cls_121;
    }

    public static AmbienceModule id_10313() {
        return id_10302;
    }

    public boolean id_7114() {
        return false;
    }

    public Cls_349 id_9049() {
        return Cls_349.Cls_121;
    }
}
