package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_3675;

public class Cls_160 extends Cls_797 {
    private final Cls_740 id_2989;
    private final Cls_740 id_2990;
    private final Cls_740 Cls_513;
    private final Cls_740 id_2991;
    private final Cls_740 id_2992;
    private static Cls_349 id_1333 = new Cls_349(242.0F, 242.0F, 248.0F, 255.0F);
    private static Cls_349 Cls_761 = new Cls_349(24.0F, 24.0F, 30.0F, 255.0F);
    private static Cls_349 id_2993 = new Cls_349(113.0F, 113.0F, 122.0F, 255.0F);
    private final IModule id_2994;
    private final Cls_539 id_2995;
    private boolean id_0484;
    private boolean id_1731;
    private long id_2996 = 0L;
    private boolean id_2409 = false;
    private boolean id_2997 = false;
    private static final int hbr42460erbp9 = 777084754;
    private static final int eb7sfjk5 = -148012695;

    public Cls_160(IModule var1, Cls_539 var2) {
        this.id_2994 = var1;
        this.id_2995 = var2;
        this.id_2989 = new Cls_740(280L, 1.0F, Cls_546.id_0201);
        this.id_2990 = new Cls_740(280L, 1.0F, Cls_546.id_0201);
        this.Cls_513 = new Cls_740(240L, 0.0F, Cls_546.Cls_367);
        this.id_2991 = new Cls_740(90L, Cls_546.id_0201);
        this.id_2992 = new Cls_740(500L, Cls_546.id_0201);
    }



    public boolean id_2998() {
        return this.id_2997;
    }

    @Override
    public void id_0230(double var1, double var3, Cls_402 var5) {
        Cls_445 var6 = Cls_445.getCurrentScreen();
        if (this.id_2997) {
            this.id_2994.id_0942(var5.getButtonIndex());
            this.id_2997 = false;
        } else {
            float var7 = this.id_0233 + 8.0F;
            String var8 = this.id_2994.id_1799() ? id_2999(this.id_2994.id_2791()) : "";
            if (!var8.isEmpty()) {
                float var9 = Cls_295.id_2372.id_1295(6.5F).id_0234(var8);
                float var10 = Math.max(13.0F, var9 + 6.0F);
                if (Cls_066.id_1351(var7, this.id_0245 + 4.0F, var10, 14.0, var1, var3)) {
                    this.id_2997 = true;
                    return;
                }
            }

            float var11 = 22.0F;
            float var12 = this.id_0233 + this.id_0246 - var11 - 8.0F;
            if (Cls_066.id_1351(var12, this.id_0245 + 5.0F, var11, 14.0, var1, var3) && var5 == Cls_402.id_0232) {
                this.id_2994.id_3000();
                Cls_582.id_3001.play(0.8F);
            } else {
                switch (Cls_278.id_3002[var5.ordinal()]) {
                    case 1:
                        this.id_2994.id_3000();
                        Cls_582.id_3001.play(0.8F);
                        break;
                    case 2:
                        if (var6 != null && this.id_3003()) {
                            var6.openFlyingSettingsTab(this, (float)var1, (float)var3);
                            Cls_582.id_1508.play(0.8F);
                        }
                        break;
                    case 3:
                        if (var6 != null) {
                            var6.openKeybindPopup(this, (float)var1, (float)var3);
                            Cls_582.id_1508.play(0.8F);
                        }
                }
            }
        }
    }

    private static CallSite kas8w6oq8o(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ hbr42460erbp9 ^ var1.hashCode()) + var5 + eb7sfjk5 + var8 ^ hbr42460erbp9, 17) + eb7sfjk5
                );
            }

            String[] var9 = gp3c18ekbj6(new String(var7));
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

    public void id_3004(Cls_128 var1) {
        this.id_3005(var1, 1.0F);
    }

    @Override
    protected void Cls_332(Cls_128 var1) {
        this.id_3006(var1, 1.0F);
    }

    public void id_3007(Cls_128 var1) {
        this.id_1467(var1, 1.0F);
    }

    public boolean id_3003() {
        return this.id_2994.id_1382() != null && this.id_2994.id_1382().stream().anyMatch(Cls_113::id_1936);
    }

    public void id_3008(boolean var1) {
        this.id_2997 = var1;
    }

    public void id_3009(Cls_128 var1) {
        this.MotionBlurModule(var1, 1.0F);
    }

    public void id_3010(Cls_128 var1) {
        this.id_3011(var1, 1.0F);
    }

    public void id_3005(Cls_128 var1, float var2) {
        float var3 = this.id_2989.id_0228() * var2;
        boolean var4 = Cls_305.id_3012().id_3013();
        Cls_349 var5 = var4 ? new Cls_349(250.0F, 250.0F, 250.0F, 255.0F) : Cls_761;
        float var6 = this.id_0233 + 8.0F + this.id_2991.id_0228() * 1.5F;
        String var7 = this.id_2997 ? "..." : (this.id_2994.id_1799() ? id_2999(this.id_2994.id_2791()) : "");
        if (!var7.isEmpty()) {
            float var8 = Cls_295.id_2372.id_1295(6.5F).id_0234(var7);
            float var9 = Math.max(13.0F, var8 + 6.0F);
            float var10 = 11.0F;
            float var11 = this.id_0245 + 6.0F;
            Cls_349 var12 = this.id_2997 ? Cls_312.id_1988 : (var4 ? new Cls_349(180.0F, 180.0F, 185.0F, 255.0F) : new Cls_349(100.0F, 100.0F, 105.0F, 255.0F));
            var1.drawCenteredText(Cls_295.id_2372.id_1295(6.5F), var7, var6 + var9 / 2.0F, var11 + 2.5F, var12.id_0251(var3));
            var6 += var9 + 4.0F;
        }

        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.id_2994.getName(), var6, this.id_0245 + 8.5F, var5.id_0251(var3));
    }

    public Cls_740 id_2757() {
        return this.id_2990;
    }

    public void id_1467(Cls_128 var1, float var2) {
        float var3 = this.Cls_513.id_0228();
        float var4 = this.id_2989.id_0228() * var2;
        boolean var5 = Cls_305.id_3012().id_3013();
        Cls_349 var6 = Cls_305.id_3012().id_3014(this.id_0233);
        String var7 = this.id_2997 ? "..." : (this.id_2994.id_1799() ? id_2999(this.id_2994.id_2791()) : "");
        if (!var7.isEmpty()) {
            float var8 = this.id_0233 + 8.0F + this.id_2991.id_0228() * 1.5F;
            float var9 = Cls_295.id_2372.id_1295(6.5F).id_0234(var7);
            float var10 = Math.max(13.0F, var9 + 6.0F);
            float var11 = 11.0F;
            float var12 = var8;
            float var13 = this.id_0245 + 6.0F;
            Cls_349 var14 = this.id_2997 ? var6 : (var5 ? new Cls_349(24.0F, 24.0F, 27.0F, 255.0F) : new Cls_349(225.0F, 225.0F, 230.0F, 255.0F));
            var1.drawRoundedRect(var12, var13, var10, var11, Cls_691.all(3.0F), var14.id_0251(var4));
        }

        float var15 = 20.0F;
        float var16 = 11.0F;
        float var17 = this.id_0233 + this.id_0246 - var15 - 8.0F;
        float var18 = this.id_0245 + 6.0F;
        Cls_349 var19 = var6;
        Cls_349 var20 = var5 ? new Cls_349(28.0F, 28.0F, 32.0F, 255.0F) : new Cls_349(200.0F, 204.0F, 212.0F, 255.0F);
        var1.drawRoundedRect(var17, var18, var15, var16, Cls_691.all(5.5F), var20.id_0248(var19, var3).id_0251(var4));
    }

    public void MotionBlurModule(Cls_128 var1, float var2) {
        float var3 = this.Cls_513.id_0228();
        float var4 = this.id_2989.id_0228() * var2;
        float var5 = 20.0F;
        float var6 = this.id_0233 + this.id_0246 - var5 - 8.0F;
        float var7 = this.id_0245 + 6.0F;
        float var8 = 7.0F;
        float var9 = var6 + 2.0F + 9.0F * var3;
        var1.drawRoundedRect(var9, var7 + 2.0F, var8, var8, Cls_691.all(3.5F), Cls_312.id_1988.id_0251(var4));
    }

    public IModule id_3015() {
        return this.id_2994;
    }

    public void id_3006(Cls_128 var1, float var2) {
        this.Cls_513.id_0254(Cls_546.Cls_367);
        this.Cls_513.id_0240(this.id_2994.id_0007());
        this.id_2992.id_0240(this.id_0484);
        this.id_2991.id_0255(this.id_0484 ? (this.id_1731 ? 1.0F : -1.0F) : 0.0F);
        if (this.id_2992.id_0228() == 1.0F) {
            this.id_0484 = false;
        }

        if (this.id_2991.id_0228() == 1.0F) {
            this.id_1731 = false;
        }

        if (this.id_2991.id_0228() == -1.0F) {
            this.id_1731 = true;
        }

        float var3 = this.id_2989.id_0228() * var2;
        boolean var4 = Cls_305.id_3012().id_3013();
        Cls_349 var5 = var4 ? new Cls_349(16.0F, 16.0F, 17.0F, 255.0F) : id_1333;
        var1.drawRoundedRect(this.id_0233, this.id_0245, this.id_0246, this.id_0238, Cls_691.all(5.0F), var5.id_0251(var3));
    }

    public void id_3011(Cls_128 var1, float var2) {
        float var3 = this.id_2989.id_0228() * var2;
        boolean var4 = Cls_305.id_3012().id_3013();
        Cls_349 var5 = var4 ? new Cls_349(135.0F, 135.0F, 142.0F, 255.0F) : id_2993;
        String var6 = this.id_2994.id_0624();
        if (var6 != null && !var6.isEmpty()) {
            float var7 = this.id_0246 - 16.0F;
            float var8 = Cls_295.id_1294.id_1295(7.0F).id_0234(var6);
            boolean var9 = this.id_0241(var1);
            if (var9 && !this.id_2409) {
                this.id_2996 = System.currentTimeMillis();
            }

            this.id_2409 = var9;
            if (var8 <= var7) {
                var1.drawText(Cls_295.id_1294.id_1295(7.0F), var6, this.id_0233 + 8.0F, this.id_0245 + 21.0F, var5.id_0251(var3));
            } else if (var9) {
                long var10 = Math.max(0L, System.currentTimeMillis() - this.id_2996);
                float var12 = var8 - var7 + 8.0F;
                float var13 = 0.0F;
                if (var10 > 400L) {
                    float var14 = (float)((var10 - 400L) % 3200L) / 3200.0F;
                    float var15 = (float)(Math.sin(var14 * 3.141592653589793 * 2.0 - 1.5707963267948966) * 0.5 + 0.5);
                    var13 = var15 * var12;
                }

                Cls_074.id_0244(var1.method_51448(), this.id_0233 + 8.0F, this.id_0245 + 19.0F, var7, 14.0F);
                var1.drawText(Cls_295.id_1294.id_1295(7.0F), var6, this.id_0233 + 8.0F - var13, this.id_0245 + 21.0F, var5.id_0251(var3));
                Cls_074.id_0258();
            } else {
                String var16 = var6;

                while (var16.length() > 3 && Cls_295.id_1294.id_1295(7.0F).id_0234(var16 + "...") > var7) {
                    var16 = var16.substring(0, var16.length() - 1);
                }

                var16 = var16 + "...";
                var1.drawText(Cls_295.id_1294.id_1295(7.0F), var16, this.id_0233 + 8.0F, this.id_0245 + 21.0F, var5.id_0251(var3));
            }
        }
    }

    public Cls_740 id_3016() {
        return this.id_2989;
    }

    public static String id_2999(int var0) {
        if (var0 == 0 || var0 == -1 || var0 == -999) {
            return "";
        }

        if (var0 >= 0 && var0 <= 7) {
            return switch (var0) {
                case 0 -> "M1";
                case 1 -> "M2";
                case 2 -> "M3";
                case 3 -> "M4";
                case 4 -> "M5";
                case 5 -> "M6";
                case 6 -> "M7";
                case 7 -> "M8";
                default -> "M" + (var0 + 1);
            };
        } else if (var0 >= -100 && var0 <= -90) {
            int var6 = var0 + 100;

            return switch (var6) {
                case 0 -> "M1";
                case 1 -> "M2";
                case 2 -> "M3";
                case 3 -> "M4";
                case 4 -> "M5";
                case 5 -> "M6";
                case 6 -> "M7";
                case 7 -> "M8";
                default -> "M" + (var6 + 1);
            };
        } else {
            String var1 = Cls_322.getKeyName(var0);
            if (var1 == null || var1.equals("KEY_NONE") || var1.equalsIgnoreCase("none")) {
                try {
                    var1 = class_3675.method_15985(var0, -1).method_1441();
                    var1 = var1.replace("key.keyboard.", "").replace("key.", "").replace(".", "");
                } catch (Exception var3) {
                    var1 = String.valueOf(var0);
                }
            }

            var1 = var1.replace("KEY_", "").replace("KEY", "");
            if (var1.startsWith("NUMPAD_")) {
                var1 = "Num" + var1.substring(7);
            }

            if (var1.equals("LEFT_CONTROL") || var1.equals("RIGHT_CONTROL")) {
                var1 = "Ctrl";
            }

            if (var1.equals("LEFT_SHIFT") || var1.equals("RIGHT_SHIFT")) {
                var1 = "Shift";
            }

            if (var1.equals("LEFT_ALT") || var1.equals("RIGHT_ALT")) {
                var1 = "Alt";
            }

            if (var1.equals("GRAVE_ACCENT")) {
                var1 = "`";
            }

            if (var1.equals("APOSTROPHE")) {
                var1 = "'";
            }

            if (var1.equals("SEMICOLON")) {
                var1 = ";";
            }

            if (var1.equals("BACKSLASH")) {
                var1 = "\\";
            }

            if (var1.equals("SLASH")) {
                var1 = "/";
            }

            if (var1.equals("LEFT_BRACKET")) {
                var1 = "[";
            }

            if (var1.equals("RIGHT_BRACKET")) {
                var1 = "]";
            }

            if (var1.equals("MINUS")) {
                var1 = "-";
            }

            if (var1.equals("EQUAL")) {
                var1 = "=";
            }

            if (var1.equals("PERIOD")) {
                var1 = ".";
            }

            if (var1.equals("COMMA")) {
                var1 = ",";
            }

            return var1.toUpperCase();
        }
    }

    public Cls_539 id_3017() {
        return this.id_2995;
    }

    private static String[] gp3c18ekbj6(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
