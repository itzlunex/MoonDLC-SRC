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
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_1384((boolean)var1, true);
    }

    @Override
    public void ncK() {
    }

    @Override
    public void id_2790() {
        this.id_1384((boolean)false, false);
    }

    @Override
    public void id_3000() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_1384((boolean)(!this.id_5587), (boolean)false);
    }

    @Override
    public void Cls_149() {
        this.id_1384(true, (boolean)false);
    }

    @Override
    public void id_1384(boolean var1, boolean var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (this.id_5587 != var1) {
            this.id_5587 = var1;
            if (!(this instanceof MenuModule) && !var2) {
                ToggleSoundsModule.id_0116(this.id_5587);
            }

            if (this.id_5587) {
                Moondlc.getInstance().getEventManager().id_3618(this);
                if (!var2) {
                    Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_0119, this.id_5590.replace(" ", "")
                            + " "
                            + Cls_681.id_1398(id_5613("㨎㨅㨊㨉㨇㨎㨏", Integer.rotateLeft(-408735973, 21), -1387757636, -743182911))
                            + (Cls_681.id_5606() == Cls_474.Cls_259 ? id_3556.id_5607(this.id_5590) : ""));
                }

                this.nt();
            } else {
                Moondlc.getInstance().getEventManager().id_2585(this);
                if (!var2) {
                    Moondlc.getInstance().getNotificationManager()
                        .id_1397(
                            Cls_754.id_0120,
                            this.id_5590.replace(" ", "")
                                + " "
                                + Cls_681.id_1398(id_5613("㽼㽱㽫㽹㽺㽴㽽㽼", -596620317, Integer.rotateLeft(-2137145174, 11), -743182911))
                                + (Cls_681.id_5606() == Cls_474.Cls_259 ? id_3556.id_5607(this.id_5590) : "")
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
            + this.getName().toLowerCase().replace(id_5613("꺺", 1045365731, 277863644, Integer.rotateLeft(-333242272, 3)), "_")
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
