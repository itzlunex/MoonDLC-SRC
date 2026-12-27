package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import us.movy.moondlc.Moondlc;

public abstract class ModuleBase implements IModule {
    private final ModuleInfo id_5586 = this.getClass().getAnnotation(ModuleInfo.class);
    private int id_1376;
    private ModuleCategory id_2211;
    private boolean id_5587;
    private boolean id_5588;
    private boolean id_5589 = false;
    private String id_5590;
    private List id_5591 = new ArrayList();
    private final Cls_740 Cls_063 = new Cls_740(300L, 0.0F, Cls_546.id_0201);
    private static final int id_5592 = 958895131;
    private static final int Cls_627 = -187196671;

    @Override
    public String getName() {
        return this.id_5590;
    }

    public ModuleBase() {
        this.id_5590 = id_5594(this.id_5586.name());
        ModuleInfo var10001 = this.id_5586;
        this.id_2211 = id_5595(this.id_5586.name(), var10001.category());
        this.id_1376 = this.id_5586.key();
    }

    @Override
    public void nt() {
    }

    @Override
    public void nc() {
    }

    @Override
    public void Cls_368(boolean var1) {
        if (!Cls_430()) {
            id_5596();
            throw null;
        }

        this.id_1384((boolean)var1, true);
    }

    @Override
    public void ncK() {
    }

    @Override
    public void id_2790() {
        id_5597(this, false, false);
    }

    @Override
    public void id_3000() {
        if (!Cls_834.id_0021()) {
            id_5599();
        }

        id_3861(this, !this.id_5587, false);
    }

    @Override
    public void Cls_149() {
        Cls_221(this, true, false);
    }

    @Override
    public void id_1384(boolean var1, boolean var2) {
        if (!id_5600()) {
            Cls_834.id_0022();
            throw null;
        }

        if (this.id_5587 != var1) {
            this.id_5587 = var1;
            if (!(this instanceof MenuModule) && !var2) {
                ToggleSoundsModule.id_0116(this.id_5587);
            }

            if (this.id_5587) {
                id_5601(Moondlc.getInstance()).id_3618(this);
                if (!var2) {
                    id_5602(
                        Moondlc.getInstance().getNotificationManager(),
                        Cls_754.id_0119,
                        this.id_5590.replace(" ", "")
                            + " "
                            + id_5603(id_5604("㨎㨅㨊㨉㨇㨎㨏", id_5605(-408735973, 21), -1387757636, -743182911))
                            + (Cls_681.id_5606() == Cls_474.Cls_259 ? id_3556.id_5607(this.id_5590) : "")
                    );
                }

                id_5608(this);
            } else {
                Moondlc.getInstance().getEventManager().id_2585(this);
                if (!var2) {
                    id_5609(Moondlc.getInstance())
                        .id_1397(
                            Cls_754.id_0120,
                            this.id_5590.replace(" ", "")
                                + " "
                                + id_5610(id_5611("㽼㽱㽫㽹㽺㽴㽽㽼", -596620317, id_5612(-2137145174, 11), -743182911))
                                + (id_5286() == Cls_474.Cls_259 ? id_3556.id_5607(this.id_5590) : "")
                        );
                }

                this.nc();
            }
        }
    }

    @Override
    public boolean id_0007() {
        return this.id_5587;
    }

    private static void id_5602(Cls_311 var0, Cls_754 var1, String var2) {
        var0.id_1397(var1, var2);
    }

    private static String id_5613(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -337256019) + var5 ^ id_5592, 12) ^ var2 + Cls_627);
        }

        return new String(var4);
    }

    private static boolean id_5600() {
        return Cls_834.id_0021();
    }

    private static boolean Cls_430() {
        return Cls_834.id_0021();
    }

    private static String Cls_352(ModuleBase var0) {
        return var0.getName();
    }

    private static String id_5614(String var0, CharSequence var1, CharSequence var2) {
        return var0.replace(var1, var2);
    }

    private static Cls_311 id_5609(Moondlc var0) {
        return var0.getNotificationManager();
    }

    private static String id_3433(String var0, int var1, int var2, int var3) {
        return id_5613(var0, var1, var2, var3);
    }

    private static ModuleCategory id_5595(String var0, ModuleCategory var1) {
        String var2 = id_2793(var0);
        int var3 = var2.indexOf(0);
        if (var3 >= 0) {
            int var4 = var2.length() - 1;
            return var3 < var4 ? ModuleCategory.valueOf(var2.substring(var3 + 1)) : var1;
        } else {
            return var1;
        }
    }

    private static Cls_474 id_5286() {
        return Cls_681.id_5606();
    }

    private static int id_5615(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_5616(String var0, int var1, int var2, int var3) {
        return id_5613(var0, var1, var2, var3);
    }

    private static int id_5612(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_5603(String var0) {
        return Cls_681.id_1398(var0);
    }

    private static void id_5596() {
        Cls_834.id_0022();
    }

    private static void id_5597(ModuleBase var0, boolean var1, boolean var2) {
        var0.id_1384((boolean)var1, var2);
    }

    private static String id_5611(String var0, int var1, int var2, int var3) {
        return id_5613(var0, var1, var2, var3);
    }

    private static String[] euac73uddw(String var0) {
        return var0.split("\u0005\u0015", -1);
    }

    private static String id_5610(String var0) {
        return Cls_681.id_1398(var0);
    }

    private static void id_3861(ModuleBase var0, boolean var1, boolean var2) {
        var0.id_1384((boolean)var1, (boolean)var2);
    }

    private static String[] id_5598(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static void id_5608(ModuleBase var0) {
        var0.nt();
    }

    private static Cls_606 id_5601(Moondlc var0) {
        return var0.getEventManager();
    }

    private static String id_5604(String var0, int var1, int var2, int var3) {
        return id_5613(var0, var1, var2, var3);
    }

    private static void id_5599() {
        Cls_834.id_0022();
    }

    private static int id_5605(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void Cls_221(ModuleBase var0, boolean var1, boolean var2) {
        var0.id_1384(var1, (boolean)var2);
    }

    @Override
    public List<Cls_113> id_1382() {
        return this.id_5591;
    }

    @Override
    public ModuleInfo id_2792() {
        return this.id_5586;
    }

    public String id_0573(String var1) {
        return "modules.settings."
            + id_5614(
                Cls_352(this).toLowerCase(),
                id_3433("꺺", 1045365731, 277863644, id_5615(-333242272, 3)),
                "_"
            )
            + "."
            + var1;
    }

    public void id_5617(ModuleCategory var1) {
        this.id_2211 = var1;
    }

    @Override
    public boolean id_2794() {
        return this.id_5588;
    }

    @Override
    public int id_2791() {
        return this.id_1376;
    }

    @Override
    public Cls_740 id_2795() {
        return this.Cls_063;
    }

    @Override
    public void id_0942(int var1) {
        this.id_1376 = var1;
    }

    @Override
    public ModuleCategory id_2796() {
        return this.id_2211;
    }

    public void id_1612(boolean var1) {
        this.id_5588 = var1;
    }

    public void id_5618(String var1) {
        this.id_5590 = var1;
    }

    public void id_5619(List var1) {
        this.id_5591 = var1;
    }

    @Override
    public boolean id_1408() {
        return this.id_5589;
    }

    private static String id_2793(String var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var0 == null) {
            return var0;
        }

        if (var0.length() < 2) {
            return var0;
        }

        if (var0.charAt(0) != (8291)) {
            return var0;
        }

        int var1 = var0.charAt(1) - (57856);
        if (var1 >= 0 && var1 <= 255) {
            int var2 = var0.length() - 2;
            if ((var2 & 1) != 0) {
                return var0;
            }

            int var3 = var2 >> 1;
            char[] var4 = new char[var3];

            for (int var5 = 0; var5 < var3; var5++) {
                int var6 = 2 + (var5 << 1);
                int var7 = var0.charAt(var6) - (57344);
                int var8 = var0.charAt(var6 + 1) - (57600);
                int var9 = (var7 & 255) << 8 | var8 & 255;
                int var10 = (var1 * (131) ^ var5 * 17 ^ 24301)
                    & (65535);
                var4[var5] = (char)(var9 ^ var10);
            }

            return new String(var4);
        } else {
            return var0;
        }
    }

    private static String id_5594(String var0) {
        String var1 = id_2793(var0);
        int var2 = var1.indexOf(0);
        return var2 >= 0 ? var1.substring(0, var2) : var1;
    }

    @Override
    public void id_1381(boolean var1) {
        this.id_5589 = var1;
    }
}
