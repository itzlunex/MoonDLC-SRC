package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.List;

public class Cls_513 implements Cls_525, Comparable<Cls_513> {
    private final IModule id_0103;
    public final String id_4529;
    public final Cls_750 id_4532;
    public final String id_3836;
    private final List id_8494;
    private final Cls_323 id_8459 = new Cls_323(250L, Cls_086.id_1740);
    private final Cls_323 id_1623 = new Cls_323(250L, Cls_086.id_1740);
    private final Cls_715 id_1703;

    public String getName() {
        return this.id_4529;
    }

    public Cls_513(IModule var1) {
        this.id_0103 = var1;
        this.id_4529 = var1.getName();
        this.id_4532 = convertCategory(var1.id_2796());
        this.id_3836 = var1.id_0624();
        this.id_8494 = Cls_730.id_8497(var1.id_1382());
        this.id_1703 = new Cls_218(this);
    }

    public int compareTo(Cls_513 var1) {
        return em38xyic237(var1).compareToIgnoreCase(this.id_4529);
    }

    public void load(JsonObject var1) {
    }

    public boolean isEnabled() {
        return this.id_0103.id_0007();
    }

    public JsonObject save() {
        return new JsonObject();
    }

    public IModule getSource() {
        return this.id_0103;
    }

    public Cls_715 getInfo() {
        return this.id_1703;
    }

    public Cls_750 getCategory() {
        return this.id_4532;
    }

    public void setToggled(boolean var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_0103.id_1384(var1, true);
    }

    public void onDisable() {
        if (Cls_834.id_0021()) {
            this.id_0103.id_1384(false, true);
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    public void onEnable() {
        this.id_0103.id_1384(true, true);
    }

    public void setKeyCode(int var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_0103.id_0942(toMoonBind(var1));
    }

    public int getKeyCode() {
        return qj5yh7q2(this.id_0103.id_2791());
    }

    private static int toMoonBind(int var0) {
        if (var0 == -1) {
            return -999;
        } else {
            return var0 >= 0 && var0 <= 4 ? var0 - (100) : var0;
        }
    }

    private static int qj5yh7q2(int var0) {
        return toJavelinBind(var0);
    }

    private static void dcw5b2do(Cls_323 var0, boolean var1) {
        var0.id_1625(var1);
    }

    public void setEnabled(boolean var1) {
        this.id_0103.id_1384(var1, true);
    }

    public void refreshAnimations() {
        dcw5b2do(this.id_8459, this.isEnabled());
        Cls_730.id_6666(this.id_8494);
    }

    private static Cls_750 convertCategory(ModuleCategory var0) {
        if (var0 == null) {
            return Cls_750.id_8499;
        }

        return switch (Cls_219.id_1416[var0.ordinal()]) {
            case 1 -> Cls_750.id_4796;
            case 2 -> Cls_750.id_8500;
            case 3 -> Cls_750.id_8501;
            case 4 -> Cls_750.id_2421;
            case 5 -> Cls_750.id_8499;
            default -> throw new MatchException(null, null);
        };
    }

    private static int toJavelinBind(int var0) {
        if (var0 == -999) {
            return -1;
        } else {
            return var0 >= (-100) && var0 <= -96
                ? var0 + (100)
                : var0;
        }
    }

    public Cls_323 getDescAnimation() {
        return this.id_1623;
    }

    public Cls_323 getAnimation() {
        return this.id_8459;
    }

    private static String em38xyic237(Cls_513 var0) {
        return var0.getName();
    }

    private static String[] sn7rxtkwt66v0(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] bncmzkr6ctkg(String var0) {
        return var0.split("\u0005\u001e", -1);
    }

    public List<Cls_211> getSettings() {
        return this.id_8494;
    }

    public void toggle() {
        this.id_0103.id_3000();
    }
}
