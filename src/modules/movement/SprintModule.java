package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1294;

@ModuleInfo(name = "Sprint", category = ModuleCategory.id_2773, desc = "Automatically enables sprint when moving")
public class SprintModule extends ModuleBase {
    private final Cls_575 id_5376 = new Cls_575(this, "Mode");
    public final Cls_743 id_5377 = new Cls_743(this.id_5376, "Legit").id_1416();
    public final Cls_743 id_5378 = new Cls_743(this.id_5376, "Packet");
    public final Cls_743 id_4689 = new Cls_743(this.id_5376, "None");
    private static SprintModule id_5379;
    private final Cls_255<Cls_024> id_4461 = this::id_4989;
    private final Cls_255<Cls_517> id_5380 = this::id_5381;
    private static final int id_5382 = -1555978915;
    private static final int id_5383 = 1582753409;

    public SprintModule() {
        id_5379 = this;
        this.id_1384(true, true);
    }

    private void id_4989(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (!this.id_4689.id_0328()) {
                boolean var2 = mc.field_1724.field_3913 != null
                    && mc.field_1724.field_3913.field_3905 > 0.0F
                    && !mc.field_1724.method_5715()
                    && !mc.field_1724.method_6059(class_1294.field_5919)
                    && (mc.field_1724.method_31549().field_7480 || mc.field_1724.method_7344().method_7586() > (6));
                if (this.id_5377.id_0328()) {
                    var2 = var2 && !mc.field_1724.field_5976 && !mc.field_1724.method_6115();
                }

                if (var2 && !AuraModule.id_4446) {
                    mc.field_1724.method_5728(true);
                }
            }
        }
    }

    private void id_5381(Cls_517 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (!this.id_4689.id_0328()) {
                if (var1.id_0506() > 0.0F && !var1.id_5386() && !AuraModule.id_4446) {
                    boolean var2 = mc.field_1724.method_31549().field_7480
                        || mc.field_1724.method_7344().method_7586() > 6;
                    boolean var3 = !mc.field_1724.method_6059(class_1294.field_5919);
                    if (var2 && var3 && (!this.id_5377.id_0328() || !mc.field_1724.field_5976 && !mc.field_1724.method_6115())) {
                        var1.id_0494(true);
                    }
                }
            }
        }
    }

    public void id_5387(boolean var1) {
        if (mc.field_1724 != null) {
            mc.field_1690.field_1867.method_23481((boolean)var1);
            mc.field_1724.method_5728((boolean)var1);
            return;
        }
    }

    public static SprintModule id_5388() {
        return id_5379;
    }

    private static String[] id_5385(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_5389(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1159805524 ^ var2 ^ var5 * 1114066085 ^ id_5382, 19) ^ id_5383);
        }

        return new String(var4);
    }

    private static String[] opbpaiys9e(String var0) {
        return var0.split("\u0001\u0013", -1);
    }

    public Cls_575 id_5390() {
        return this.id_5376;
    }
}
