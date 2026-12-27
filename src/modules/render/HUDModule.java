package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "HUD", category = us.m0vy.moondlc.m0vyguard.ModuleCategory.Cls_213, enabledByDefault = true, desc = "Displays and configures HUD widgets")
public class HUDModule extends ModuleBase {
    private static HUDModule id_4075;
    public final Cls_019 id_4076 = new Cls_019(this, "Widgets").id_0528(true);
    public final Cls_658 id_4077 = new Cls_658(this.id_4076, "Watermark").id_0577();
    public final Cls_658 id_4078 = new Cls_658(this.id_4076, "Keybinds").id_0577();
    public final Cls_658 id_4079 = new Cls_658(this.id_4076, "Potions").id_0577();
    public final Cls_658 Cls_767 = new Cls_658(this.id_4076, "Cooldowns").id_0577();
    public final Cls_658 ModuleCategory = new Cls_658(this.id_4076, "Staffs").id_0577();
    public final Cls_658 id_0453 = new Cls_658(this.id_4076, "Target Info").id_0577();
    public final Cls_658 id_4080 = new Cls_658(this.id_4076, "Armor").id_0577();
    public final Cls_658 id_0782 = new Cls_658(this.id_4076, "Inventory").id_0577();
    public final Cls_658 id_4081 = new Cls_658(this.id_4076, "Radar");
    public final Cls_658 id_4082 = new Cls_658(this.id_4076, "Speed Graph");
    public final Cls_658 id_4083 = new Cls_658(this.id_4076, "XYZ").id_0577();
    public final Cls_658 id_0906 = new Cls_658(this.id_4076, "MusicBar");
    public final Cls_658 id_4084 = new Cls_658(this.id_4076, "Notifications").id_0577();
    public final Cls_214 Cls_643 = new Cls_214(this, "MoonDLC Armor Bar", this::id_3499).id_0305(true);
    public final Cls_214 Cls_600 = new Cls_214(this, "TargetHUD Tracking", this::id_4085).id_0305(true);
    public final Cls_575 id_4086 = new Cls_575(this, "HotBar");
    public final Cls_743 id_4087 = new Cls_743(this.id_4086, "Vanilla");
    public final Cls_743 id_4088 = new Cls_743(this.id_4086, "Modern");
    public final Cls_575 id_1906 = new Cls_575(this, "Status Bars Mode", this::id_4089);
    public final Cls_743 id_4090 = new Cls_743(this.id_1906, "Bars").id_1416();
    public final Cls_743 id_4091 = new Cls_743(this.id_1906, "Default");
    public final Cls_214 id_1695 = new Cls_214(this, "Show Binds", this::id_4092).id_0305(false);
    public final Cls_214 id_1876 = new Cls_214(this, "Bars Glow", this::id_4093).id_0305(true);
    public final Cls_214 id_1878 = new Cls_214(this, "Bars Text", this::id_4094).id_0305(true);
    public final Cls_214 id_1896 = new Cls_214(this, "Custom XP Bar", this::PhysicsAuditorModule).id_0305(true);
    public final Cls_019 id_1795 = new Cls_019(this, "Watermark Elements", this::id_4095);
    public final Cls_658 id_4096 = new Cls_658(this.id_1795, "Name").id_0577();
    public final Cls_658 id_4097 = new Cls_658(this.id_1795, "User").id_0577();
    public final Cls_658 id_4098 = new Cls_658(this.id_1795, "IP").id_0577();
    public final Cls_658 id_4099 = new Cls_658(this.id_1795, "FPS").id_0577();
    public final Cls_658 id_4100 = new Cls_658(this.id_1795, "Time").id_0577();
    public final Cls_658 id_4101 = new Cls_658(this.id_1795, "Lyrics").id_0577();
    public final Cls_366 ModuleBase = new Cls_366(this, "Scale")
        .id_0157(0.9F)
        .id_0154(0.6F)
        .id_0155(1.5F)
        .id_0156(0.05F);
    public final Cls_366 id_0432 = new Cls_366(this, "Glassy")
        .id_0157(0.4F)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.1F);
    public final Cls_366 id_4102 = new Cls_366(this, "Darkness")
        .id_0157(20.0F)
        .id_0154(0.0F)
        .id_0155(100.0F)
        .id_0156(1.0F);
    public final Cls_575 id_4103 = new Cls_575(this, "Widget Style");
    public final Cls_743 id_4104 = new Cls_743(this.id_4103, "Liquid Glass");
    public final Cls_743 id_4105 = new Cls_743(this.id_4103, "Classic");
    public final Cls_743 id_2684 = new Cls_743(this.id_4103, "Transparent").id_1416();
    public final Cls_366 LogoutSpotModule = new Cls_366(this, "Passes")
        .id_0157(3.0F)
        .id_0154(1.0F)
        .id_0155(5.0F)
        .id_0156(1.0F);
    public final Cls_366 id_4106 = new Cls_366(this, "Offset")
        .id_0157(12.0F)
        .id_0154(5.0F)
        .id_0155(25.0F)
        .id_0156(1.0F);
    private static final int id_4107 = 1292676695;
    private static final int EchoHandModule = -799309418;

    public HUDModule() {
        id_4075 = this;
    }

    private boolean id_3499() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_4076.id_0524("Target Info");
        }
    }

    private static HUDModule id_4109() {
        return id_1874();
    }

    public boolean id_4110() {
        return true;
    }

    public boolean id_1662() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_4112(this)
                && this.id_4086
                    .id_0343()
                    .getName()
                    .equals(id_4113("ꭊ\uf4f4薅\udb53쇰\uec42", id_4114(-472911595, 9), 1752645523, -1459949543));
        }
    }

    private static boolean id_1253(Cls_575 var0, String var1) {
        return var0.id_1907(var1);
    }

    private boolean PhysicsAuditorModule() {
        return !this.id_4086.id_1907("Modern") || !this.id_1906.id_1907("Bars");
    }

    public static float id_4115() {
        return id_1874().id_4102.id_1840();
    }

    private static int id_4116(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public static HUDModule id_1874() {
        return id_4075;
    }

    private boolean id_4093() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_4086.id_1907("Modern") || !this.id_1906.id_1907("Bars");
        }
    }

    private boolean id_4094() {
        return !this.id_4086.id_1907("Modern") || !this.id_1906.id_1907("Bars");
    }

    private boolean id_4085() {
        return !this.id_4076.id_0524("Target Info");
    }

    private boolean id_4089() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_4086.id_1907("Modern");
    }

    private boolean id_4092() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_4086.id_1907("Modern");
    }

    private boolean id_4095() {
        return !this.id_4076.id_0524("Watermark");
    }

    public void id_4119() {
    }

    public static float id_4120() {
        return 1.0F - id_1874().id_0432.id_1840();
    }

    public static boolean id_1887() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return id_4121() != null && id_4122(id_1874()) && id_1874().id_4103.id_1907("Classic");
        }
    }

    public static boolean id_4123() {
        return id_1874() != null
            && id_4124().id_0007()
            && id_1874().id_4103.id_1907(id_4125("榈㎺䝳ᩃ耂ⵇ톥螈\ue4fb븷쬿", id_4126(-1284123980) ^ 200571928, 1748201325, -840711068));
    }

    public static float id_4127() {
        return id_4115();
    }

    public static float id_4128() {
        return id_1874().ModuleBase.id_1840();
    }

    public static boolean id_1884() {
        return id_1874() != null
            && id_1874().id_0007()
            && id_1253(
                id_1874().id_4103,
                "Liquid G"
                    .concat(
                        id_4129(
                            "༃夢∊续",
                            -2087712051,
                            -1560735704,
                            id_4116(1312625713, 21)
                        )
                    )
            );
    }

    public static int Cls_777() {
        return (int)id_4130().LogoutSpotModule.id_1840();
    }

    public static float id_4131() {
        return id_4109().id_4106.id_1840();
    }

    public static String id_4132() {
        String var0 = null;

        if (Cls_834.id_0021()) {
            var0 = "Modern";
            return var0;
        }

        Cls_834.id_0022();
        throw null;
    }

    public boolean id_0187() {
        return id_4133(this);
    }

    private static String id_4134(String var0, int var1, int var2, int var3) {
        return id_4129(var0, var1, var2, var3);
    }

    private static String id_4129(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -881670889) + var2 ^ var5 * 777662079) ^ id_4107) + EchoHandModule);
        }

        return new String(var4);
    }

    private static boolean id_4133(HUDModule var0) {
        return var0.id_4110();
    }

    private static int id_4114(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static HUDModule id_4130() {
        return id_1874();
    }

    private static int id_4126(int var0) {
        return Integer.reverse(var0);
    }

    private static HUDModule id_4121() {
        return id_1874();
    }

    private static boolean id_4122(HUDModule var0) {
        return var0.id_0007();
    }

    private static String[] id_4118(String var0) {
        return var0.split("\u0006\u0018", -1);
    }

    private static String id_4125(String var0, int var1, int var2, int var3) {
        return id_4129(var0, var1, var2, var3);
    }

    private static String id_4113(String var0, int var1, int var2, int var3) {
        return id_4129(var0, var1, var2, var3);
    }

    private static boolean id_4112(HUDModule var0) {
        return var0.id_0007();
    }

    private static HUDModule id_4124() {
        return id_1874();
    }
}
