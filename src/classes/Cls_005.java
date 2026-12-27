package us.m0vy.moondlc.m0vyguard;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_437;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;

public abstract class Cls_005 extends Cls_427 implements Cls_595 {
    protected static final long id_0044 = 1000000000L;
    private final String id_0045;
    private final id_0046 id_0047;
    private int id_0048;
    private boolean id_0049;
    private boolean id_0050;
    private final String NoPushModule;
    private boolean id_0051;
    private static final int id_0052 = 582794302;
    private static final int Cls_381 = 1337105895;

    public String getName() {
        return this.id_0045;
    }

    public Cls_005() {
        id_0057 var1 = this.getClass().getAnnotation(id_0057.class);
        if (var1 == null) {
            try {
                throw new Exception("SpeedModule data for " + this.getClass().getName());
            } catch (Exception var3) {
                throw new RuntimeException(var3);
            }
        } else {
            this.id_0045 = id_0058(var1.name());
            this.id_0047 = id_0059(var1.name(), var1.category());
            this.id_0048 = var1.bind();
            this.NoPushModule = id_0060(var1.desc());
        }
    }

    protected class_1268 id_0061() {
        return class_1268.field_5808;
    }

    protected class_315 id_0062() {
        class_310 var1 = this.id_0063();
        return var1 != null ? var1.field_1690 : null;
    }

    private static class_310 id_0064() {
        return Cls_595.id_0065();
    }

    public void id_0066(class_1657 var1, class_1937 var2, class_1268 var3, class_1297 var4, class_3966 var5) {
    }

    private static void id_0067(Cls_005 var0) {
        var0.id_0068();
    }

    public void id_0069() {
        if (!Cls_834.id_0021()) {
            id_0070();
        }

        this.id_0071(!this.id_0050, false);
    }

    public void id_0072(boolean var1) {
        if (!Cls_834.id_0021()) {
            id_0074();
        }

        if (!this.id_0049) {
            return;
        }

        id_0073(this, (boolean)(this.id_0050 ^ var1), false);
    }

    private static void id_0070() {
        Cls_834.id_0022();
    }

    protected void id_0075(class_1268 var1) {
        class_310 var2 = this.id_0063();
        if (var2 != null && var2.field_1724 != null && var2.field_1761 != null) {
            id_0076(var2.field_1761, var2.field_1724, var1);
        }
    }

    private static class_1269 id_0076(class_636 var0, class_1657 var1, class_1268 var2) {
        return var0.method_2919(var1, var2);
    }

    public boolean id_0077() {
        return this.id_0050;
    }

    private boolean id_0078() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_0050 ^ (id_0079(this) && Cls_119.id_0080(this.id_0048));
        }
    }

    private static Cls_311 id_0081(Moondlc var0) {
        return var0.getNotificationManager();
    }

    public void id_0082() {
    }

    protected class_638 id_0083() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            class_310 var1 = this.id_0063();
            return var1 != null ? var1.field_1687 : null;
        }
    }

    public void id_0084(WorldRenderContext var1) {
    }

    private static boolean id_0085() {
        return Cls_834.id_0021();
    }

    private static Moondlc CapesModule() {
        return Moondlc.getInstance();
    }

    public void id_0087(id_0088 var1) {
    }

    public int id_0089() {
        return this.id_0048;
    }

    protected boolean id_0090() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        class_310 var1 = this.id_0063();
        return var1 == null || var1.field_1724 == null || var1.field_1687 == null;
    }

    public String id_0091() {
        return id_0092(this);
    }

    public void id_0093(int var1) {
        this.id_0048 = var1;
    }

    protected class_1657 id_0094() {
        class_310 var1 = this.id_0063();
        return var1 != null ? var1.field_1724 : null;
    }

    public void id_0095(WorldRenderContext var1) {
    }

    private static String id_0060(String var0) {
        if (var0 == null) {
            return var0;
        }

        if (var0.length() < 2) {
            return var0;
        }

        if (var0.charAt(0) != 8291) {
            return var0;
        }

        int var1 = var0.charAt(1) - (57856);
        if (var1 >= 0 && var1 <= (255)) {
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
                int var9 = (var7 & (255)) << 8 | var8 & (255);
                int var10 = (var1 * (131) ^ var5 * (17) ^ 24301)
                    & (65535);
                var4[var5] = (char)(var9 ^ var10);
            }

            return new String(var4);
        } else {
            return var0;
        }
    }

    public boolean id_0096() {
        return this.id_0049;
    }

    protected boolean id_0097(class_1309 var1) {
        if (!id_0085()) {
            Cls_834.id_0022();
        }

        return var1 instanceof class_1657 var2 && id_0098(this, var2);
    }

    private static void id_0099() {
        Cls_834.id_0022();
    }

    public boolean id_0100() {
        return this.id_0051;
    }

    public boolean id_0102() {
        return this.id_0048 != -999;
    }

    public String id_0103() {
        return this.NoPushModule;
    }

    public String id_0104() {
        return this.NoPushModule;
    }

    public void id_0105(boolean var1) {
        this.id_0049 = var1;
        boolean var2 = var1 ? id_0106(this) : this.id_0050;
        id_0107(this, var2, false);
    }

    public void id_0071(boolean var1, boolean var2) {
        if (!id_0108()) {
            id_0109();
            throw null;
        }

        this.id_0050 = var1;
        boolean var3 = this.id_0049 ? id_0110(this) : var1;
        this.id_0111(var3, (boolean)var2);
    }

    public void id_0112(boolean var1) {
        if (!id_0113()) {
            Cls_834.id_0022();
        }

        this.id_0071(var1, false);
    }

    private void id_0111(boolean var1, boolean var2) {
        if (this.id_0051 != var1) {
            this.id_0051 = var1;
            if (this.id_0051) {
                this.id_0082();
                if (this.id_0051) {
                    this.id_0114();
                }
            } else {
                this.id_0115();
                id_0067(this);
            }

            if (this.id_0051 == var1) {
                if (!var2 && !"ClickGui".equalsIgnoreCase(this.getName())) {
                    ToggleSoundsModule.id_0116(var1);
                    if (id_0117(CapesModule()) != null) {
                        id_0081(Moondlc.getInstance()).id_0118(var1 ? Cls_754.id_0119 : Cls_754.id_0120, id_0121(this), var1 ? "Enabled" : "Disabled");
                    }
                }
            }
        }
    }

    public void id_0115() {
    }

    public void id_0122(WorldRenderContext var1) {
    }

    public void id_0123(WorldRenderContext var1) {
    }

    public class_1269 id_0124(class_1657 var1, class_1937 var2, class_1268 var3, class_1297 var4, class_3966 var5) {
        return class_1269.field_5811;
    }

    public void Cls_061(WorldRenderContext var1) {
    }

    public void id_0125(id_0126 var1) {
    }

    protected class_638 id_0127() {
        class_310 var1 = this.id_0063();
        return var1 != null ? var1.field_1687 : null;
    }

    public class_1269 id_0128(class_1657 var1, class_1937 var2, class_1268 var3, class_3965 var4) {
        return class_1269.field_5811;
    }

    protected id_0129 id_0130() {
        return null;
    }

    protected class_1661 id_0131() {
        class_746 var1 = this.id_0132();
        return var1 != null ? var1.method_31548() : null;
    }

    protected boolean id_0133() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0090();
        }
    }

    protected class_310 id_0063() {
        return id_0064();
    }

    protected class_746 id_0132() {
        class_310 var1 = id_0134(this);
        return var1 != null ? var1.field_1724 : null;
    }

    public void Cls_572(id_0135 var1) {
    }

    protected class_437 id_0136() {
        if (!Cls_834.id_0021()) {
            id_0099();
        }

        class_310 var1 = id_0137(this);
        return var1 != null ? var1.field_1755 : null;
    }

    private static id_0046 id_0059(String var0, id_0046 var1) {
        String var2 = id_0060(var0);
        int var3 = var2.indexOf(0);
        if (var3 >= 0) {
            int var4 = var2.length() - 1;
            return var3 < var4 ? id_0046.valueOf(var2.substring(var3 + 1)) : var1;
        } else {
            return var1;
        }
    }

    private static boolean id_0113() {
        return Cls_834.id_0021();
    }

    private static void id_0109() {
        Cls_834.id_0022();
    }

    private static boolean id_0110(Cls_005 var0) {
        return var0.id_0078();
    }

    private static String id_0092(Cls_005 var0) {
        return Cls_722.id_0138(var0);
    }

    private static String id_0058(String var0) {
        String var1 = id_0060(var0);
        int var2 = var1.indexOf(0);
        return var2 >= 0 ? var1.substring(0, var2) : var1;
    }

    private static boolean id_0106(Cls_005 var0) {
        return var0.id_0078();
    }

    private static void id_0074() {
        Cls_834.id_0022();
    }

    private static void id_0073(Cls_005 var0, boolean var1, boolean var2) {
        var0.id_0111(var1, var2);
    }

    private static boolean id_0108() {
        return Cls_834.id_0021();
    }

    private static class_310 id_0134(Cls_005 var0) {
        return var0.id_0063();
    }

    private static boolean id_0079(Cls_005 var0) {
        return var0.id_0102();
    }

    private static class_310 id_0139(Cls_005 var0) {
        return var0.id_0063();
    }

    protected class_634 id_0140() {
        class_310 var1 = id_0139(this);
        return var1 != null ? var1.method_1562() : null;
    }

    protected void id_0141(String var1) {
    }

    protected class_636 Cls_152() {
        class_310 var1 = id_0144(this);
        return var1 != null ? var1.field_1761 : null;
    }

    public id_0046 id_0145() {
        return this.id_0047;
    }

    private static Cls_311 id_0117(Moondlc var0) {
        return var0.getNotificationManager();
    }

    private static String id_0121(Cls_005 var0) {
        return var0.getName();
    }

    private static String id_0146(String var0, int var1, int var2, int var3) {
        return id_0147(var0, var1, var2, var3);
    }

    private static class_310 id_0137(Cls_005 var0) {
        return var0.id_0063();
    }

    private static void id_0107(Cls_005 var0, boolean var1, boolean var2) {
        var0.id_0111(var1, var2);
    }

    protected boolean id_0148(class_1657 var1) {
        return var1 != null && Cls_277.id_0149().id_0150(id_0151(var1).getString());
    }

    private static String[] vpi9yc8n(String var0) {
        return var0.split("\u0005\u001d", -1);
    }

    private static class_310 id_0144(Cls_005 var0) {
        return var0.id_0063();
    }

    private static class_2561 id_0151(class_1657 var0) {
        return var0.method_5477();
    }

    private static boolean id_0098(Cls_005 var0, class_1657 var1) {
        return var0.id_0148(var1);
    }

    @Override
    public abstract void id_0114();

    private static String id_0147(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 265479501) + id_0052 ^ Integer.reverse(var2 + var5 * 870862653), 18) - Cls_381);
        }

        return new String(var4);
    }
}
