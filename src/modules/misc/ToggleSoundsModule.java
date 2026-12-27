package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Toggle Sounds", category = ModuleCategory.id_2775, desc = "Plays a sound when toggling modules")
public class ToggleSoundsModule extends ModuleBase {
    private static ToggleSoundsModule id_11229;
    public final Cls_575 id_6699 = new Cls_575(this, "Sound");
    public final Cls_743 id_5044 = new Cls_743(this.id_6699, "Smooth");
    public final Cls_743 id_2438 = new Cls_743(this.id_6699, "Celestial");
    public final Cls_743 id_6107 = new Cls_743(this.id_6699, "Nursultan");
    public final Cls_743 BlinkModule = new Cls_743(this.id_6699, "Akrien");
    public final Cls_743 id_11626 = new Cls_743(this.id_6699, "Tech");
    public final Cls_743 id_2950 = new Cls_743(this.id_6699, "Blop");
    public final Cls_743 id_1972 = new Cls_743(this.id_6699, "MoonDLC");
    public final Cls_366 id_8748 = new Cls_366(this, "Volume")
        .id_0154(1.0F)
        .id_0155(500.0F)
        .id_0156(1.0F)
        .id_0157(60.0F);
    private static final int id_9232 = -270551089;
    private static final int id_4318 = -197070904;

    public ToggleSoundsModule() {
        id_11229 = this;
    }

    private static boolean id_11627(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String[] zda0dqpt46(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_10579(String var0, int var1, int var2, int var3) {
        return id_8491(var0, var1, var2, var3);
    }

    private static int Cls_786(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11628(String var0, int var1, int var2, int var3) {
        return id_8491(var0, var1, var2, var3);
    }

    private static String id_3980(String var0, int var1, int var2, int var3) {
        return id_8491(var0, var1, var2, var3);
    }

    private static String id_5485(String var0, int var1, int var2, int var3) {
        return id_8491(var0, var1, var2, var3);
    }

    private static boolean Cls_132(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String id_8491(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 2079108123) + var2 ^ var5 * -28444775) ^ id_9232) + id_4318);
        }

        return new String(var4);
    }

    private static String Cls_714(String var0, int var1, int var2, int var3) {
        return id_8491(var0, var1, var2, var3);
    }

    public static ToggleSoundsModule id_9283() {
        return id_11229;
    }

    public static void id_0116(boolean var0) {
        if (id_11229 != null && id_11229.id_0007()) {
            String var1 = id_11229.id_6699.id_0343().getName();
            int var2 = -1;
            switch (var1.hashCode()) {
                case -1814666802:
                    if (var1.equals("Smooth")) {
                        var2 = 5;
                    }
                    break;
                case -1392969222:
                    if (var1.equals("MoonDLC")) {
                        var2 = 6;
                    }
                    break;
                case -842721352:
                    if (var1.equals("Celestial")) {
                        var2 = 1;
                    }
                    break;
                case 2073547:
                    if (var1.equals("Blop")) {
                        var2 = 4;
                    }
                    break;
                case 2602678:
                    if (Cls_132(var1, id_11628("趂ᱜ㚚辰", 177286141, 772265801, Cls_786(-918786843, 2)))) {
                        var2 = 3;
                    }
                    break;
                case 2792514:
                    if (id_11627(var1, "Nursultan")) {
                        var2 = 0;
                    }
                    break;
                case 1963211882:
                    if (var1.equals("Akrien")) {
                        var2 = 2;
                    }
            }
            Cls_580.id_3035(switch (var2) {
                case 0 -> var0 ? Cls_580.id_9238 : Cls_580.id_9240;
                case 1 -> var0 ? Cls_580.id_9235 : Cls_580.id_9237;
                case 2 -> var0 ? Cls_580.id_9241 : Cls_580.id_9243;
                case 3 -> var0 ? Cls_580.id_1908 : Cls_580.id_9244;
                case 4 -> var0 ? Cls_580.id_7291 : Cls_580.id_1111;
                case 5 -> var0 ? Cls_580.id_3823 : Cls_580.Cls_640;
                case 6 -> var0 ? Cls_580.id_9246 : Cls_580.id_9248;
                default -> Cls_580.id_9252;
            });
        }
    }
}
