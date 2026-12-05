package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2960;
import net.minecraft.class_4587;

public abstract class Cls_541 implements Cls_595, Cls_444 {
    private static final float id_4484 = 0.001F;
    private final Cls_381 id_8765 = Cls_381.id_4355;
    private final long id_2491 = 100L;
    private final Cls_740 id_0826 = new Cls_740(300L, 0.0F, Cls_546.id_2327);
    private final Cls_369 id_3333;
    private boolean id_8766;
    private final List id_1365 = new ArrayList();
    private static final int h5f4fcu3y63rk = 621078332;
    private static final int ydatpu0k9ylpd = 1711482905;

    public abstract String getName();

    protected Cls_541(float var1, float var2) {
        this.id_3333 = this.id_8767(var1, var2, this.getName());
    }



    public void id_6243(Cls_822 var1, boolean var2) {
        this.id_0826.id_0254(var2 ? Cls_546.id_2327 : Cls_546.id_2363);
        this.id_0826.id_0240(var2);
        float var3 = Math.max(0.0F, this.id_0826.id_0228());
        if (var2 || !(var3 <= 0.001F)) {
            float var4 = Math.min(1.0F, var3);
            float var5 = 0.5F + var3 * 0.5F;
            float var6 = this.id_3333.getX() + this.id_3333.getScaledWidth() * 0.5F;
            float var7 = this.id_3333.getY() + this.id_3333.getScaledHeight() * 0.5F;
            float[] var8 = RenderSystem.getShaderColor();
            float var9 = var8[0];
            float var10 = var8[1];
            float var11 = var8[2];
            float var12 = var8[3];
            class_4587 var13 = var1.matrixStack();
            var13.method_22903();
            var13.method_46416(var6, var7, 0.0F);
            var13.method_22905(var5, var5, 1.0F);
            var13.method_46416(-var6, -var7, 0.0F);
            RenderSystem.setShaderColor(var9, var10, var11, var12 * var4);

            try {
                this.id_1772(var1);
            } finally {
                RenderSystem.setShaderColor(var9, var10, var11, var12);
                var13.method_22909();
            }
        }
    }

    public Cls_381 id_3497() {
        return this.id_8765;
    }

    public float id_5517() {
        return this.id_8768(3.0F);
    }

    public void id_1772(Cls_822 var1) {
        this.id_5473(var1.matrixStack(), () -> this.id_5474(var1));
    }

    public Cls_369 id_1768() {
        return this.id_3333;
    }

    public void id_1771(Cls_093 var1) {
        this.id_1365.add(var1);
    }

    public boolean id_6905() {
        String var1 = this.id_4984().toLowerCase();
        return var1.contains("keybind")
            || var1.contains("potion")
            || var1.contains("cooldown")
            || var1.contains("staff")
            || var1.contains("inventory")
            || var1.contains("notification")
            || var1.contains("xyz");
    }

    public Cls_148 id_3302() {
        return Cls_121.id_1890;
    }

    public String id_6909() {
        String var1 = this.id_4984();
        if (var1.toLowerCase().startsWith("moondlc ")) {
            var1 = var1.substring("moondlc ".length());
        }

        if (var1.equalsIgnoreCase("Target Info")) {
            return "Target HUD";
        } else if (var1.equalsIgnoreCase("Armor")) {
            return "Armor HUD";
        } else if (var1.equalsIgnoreCase("MusicBar")) {
            return "Music Bar";
        } else if (var1.equalsIgnoreCase("Speed Graph")) {
            return "Speed Graph";
        } else if (var1.equalsIgnoreCase("Keybinds")) {
            return "Keybinds";
        } else if (var1.equalsIgnoreCase("Potions")) {
            return "Potions";
        } else if (var1.equalsIgnoreCase("Cooldowns")) {
            return "Cooldowns";
        } else if (var1.equalsIgnoreCase("Staffs")) {
            return "Staff List";
        } else if (var1.equalsIgnoreCase("Inventory")) {
            return "Inventory";
        } else if (var1.equalsIgnoreCase("XYZ")) {
            return "XYZ";
        } else if (var1.equalsIgnoreCase("Watermark")) {
            return "Watermark";
        } else if (var1.equalsIgnoreCase("Radar")) {
            return "Radar";
        } else {
            return var1.equalsIgnoreCase("Notifications") ? "Notifications" : var1;
        }
    }

    public Cls_148 id_6906() {
        String var1 = this.id_4984().toLowerCase();
        return !var1.contains("notification") && !var1.contains("xyz") && !var1.contains("inventory") && !var1.contains("cooldown") ? Cls_121.Cls_517 : Cls_121.id_2593;
    }

    public List<Cls_093> Cls_066() {
        if (this.id_1365.isEmpty() && this.id_3333 != null) {
            Cls_454 var1 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_3333.getScale(), "%.1f");
            var1.id_1769(v -> this.id_8769((Float)v));
            this.id_1365.add(var1);
        }

        return this.id_1365;
    }

    private void id_8769(Float var1) {
        this.id_3333.setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    public boolean Cls_361() {
        return HUDModule.id_1874() != null && HUDModule.id_1874().id_4076.id_0524(this.id_4984());
    }

    public void id_8770(boolean var1) {
        this.id_8766 = var1;
        if (HUDModule.id_1874() != null) {
            for (Cls_658 var3 : (List<Cls_658>)HUDModule.id_1874().id_4076.id_0533()) {
                if (var3.getName().equals(this.id_4984())) {
                    boolean var4 = var3.id_0525();
                    if (var1 && !var4) {
                        var3.id_0577();
                    } else if (!var1 && var4) {
                        var3.id_6050();
                    }
                    break;
                }
            }
        }
    }

    public String id_4984() {
        return this.getName();
    }

    public String id_6907() {
        String var1 = this.id_4984().toLowerCase();
        if (var1.contains("notification")) {
            return "i";
        } else if (var1.contains("cooldown")) {
            return "i";
        } else if (var1.contains("xyz")) {
            return "q";
        } else if (var1.contains("inventory")) {
            return "g";
        } else if (var1.contains("keybind")) {
            return "K";
        } else if (var1.contains("potion")) {
            return "P";
        } else {
            return var1.contains("staff") ? "S" : "";
        }
    }

    public float id_8768(float var1) {
        return Cls_280.id_5448().id_5447(var1);
    }

    public class_2960 id_6908() {
        String var1 = this.id_4984().toLowerCase();
        if (var1.contains("target")) {
            return class_2960.method_60655("moondlc", "textures/icons/widget_settings/target_hud.png");
        } else if (var1.contains("armor")) {
            return class_2960.method_60655("moondlc", "textures/icons/widget_settings/armor_hud.png");
        } else if (var1.contains("watermark")) {
            return class_2960.method_60655("moondlc", "textures/icons/widget_settings/watermark.png");
        } else if (var1.contains("radar")) {
            return class_2960.method_60655("moondlc", "textures/icons/widget_settings/radar.png");
        } else if (var1.contains("speed")) {
            return class_2960.method_60655("moondlc", "textures/icons/widget_settings/speed_graph.png");
        } else {
            return var1.contains("music")
                ? class_2960.method_60655("moondlc", "textures/icons/widget_settings/music_bar.png")
                : class_2960.method_60655("moondlc", "textures/icons/hud/drag.png");
        }
    }

    protected void id_5473(class_4587 var1, Runnable var2) {
        float var3 = this.id_3333.getScale();
        if (Math.abs(var3 - 1.0F) < 0.001F) {
            var2.run();
        } else {
            var1.method_22903();
            var1.method_46416(this.id_3333.getX(), this.id_3333.getY(), 0.0F);
            var1.method_22905(var3, var3, 1.0F);
            var1.method_46416(-this.id_3333.getX(), -this.id_3333.getY(), 0.0F);
            var2.run();
            var1.method_22909();
        }
    }

    public Cls_148 id_1004() {
        return Cls_121.id_1879;
    }

    public long id_8771() {
        return 100L;
    }

    private void id_5474(Cls_822 var1) {
        this.id_1772(var1.matrixStack());
    }

    public boolean id_4985() {
        return false;
    }

    public float id_8772() {
        return Cls_280.id_5448().id_5449();
    }

    private Cls_369 id_8767(float var1, float var2, String var3) {
        return Cls_133.id_1797().id_1124(HUDModule.id_1874(), var3, var1, var2);
    }

    private static String[] kydx5w8mi9(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_740 id_8773() {
        return this.id_0826;
    }

    private static CallSite ilyoszd9c51y(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ h5f4fcu3y63rk ^ var1.hashCode() ^ var5 + ydatpu0k9ylpd ^ var8 * 1681733915 ^ h5f4fcu3y63rk, 4)
                        ^ ydatpu0k9ylpd
                );
            }

            String[] var9 = kydx5w8mi9(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
