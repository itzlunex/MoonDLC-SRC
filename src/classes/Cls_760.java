package us.m0vy.moondlc.m0vyguard;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javax.imageio.ImageIO;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_429;
import net.minecraft.class_437;
import net.minecraft.class_500;
import net.minecraft.class_526;
import net.minecraft.class_1011.class_1012;

public class Cls_760 extends Cls_544 {
    private static boolean id_5930;
    private static List<Cls_648> id_10936 = new java.util.concurrent.CopyOnWriteArrayList<>();
    public static class_2960 id_10937;
    public static boolean id_10938;
    private float id_8444 = 0.0F;
    private float id_0142 = 0.0F;
    private static final float id_10939 = 22.0F;
    private static final float id_10940 = 16.0F;
    private static final float Cls_325 = 0.075F;
    private boolean id_10941 = false;
    private final Cls_462 id_0802 = new Cls_462(1000L, 0.0F, Cls_195.id_3847);
    private String[] id_10942;
    private int id_3529 = 0;
    private int id_10943 = 0;
    private boolean id_4589 = true;
    private boolean id_9839 = false;
    private long id_7923 = 0L;
    private static final long id_10944 = 110L;
    private static final long id_1998 = 55L;
    private static final long id_10945 = 3500L;
    private static final float id_6315 = 190.0F;
    private static final float id_10946 = 92.0F;
    private static final float Cls_010 = 28.0F;
    private static final float id_10947 = 5.0F;
    private static final int d4p6lhs2skxxx = -531440246;
    private static final int me9jpgdfrx0i5 = -1972600776;



    @Override
    public void render(Cls_220 var1) {
        Cls_316.ensureLoaded();
        Cls_099 var2 = Cls_316.Cls_636.id_9859(65.0F);
        Cls_099 var3 = Cls_316.id_3133.id_9859(16.0F);
        Cls_099 var4 = Cls_316.id_3020.id_9859(10.0F);
        this.id_0802.id_3998(this.id_10941);
        float var5 = 255.0F * (0.5F + 0.5F * this.id_0802.id_2732());
        float var6 = Cls_728.id_9198(this.field_22790 / 2.0F - 20.0F, 80.0, this.id_0802.id_2732());
        var1.drawRoundedRect(0.0F, 0.0F, this.field_22789, this.field_22790, Cls_146.id_2845, new Cls_421(new Cls_574(26.0F, 34.0F, 56.0F), new Cls_574(5.0F, 3.0F, 12.0F)));
        float var7 = (var1.getMouseX() - this.field_22789 / 2.0F) / Math.max(1.0F, this.field_22789 / 2.0F);
        float var8 = (var1.getMouseY() - this.field_22790 / 2.0F) / Math.max(1.0F, this.field_22790 / 2.0F);
        var7 = Math.max(-1.0F, Math.min(1.0F, var7));
        var8 = Math.max(-1.0F, Math.min(1.0F, var8));
        float var9 = -var7 * 22.0F;
        float var10 = -var8 * 16.0F;
        this.id_8444 = this.id_8444 + (var9 - this.id_8444) * 0.075F;
        this.id_0142 = this.id_0142 + (var10 - this.id_0142) * 0.075F;
        float var11 = 1.12F - 0.06F * this.id_0802.id_2732();
        float var12 = 20.0F;
        var1.method_51448().method_22903();
        var1.method_51448().method_46416(this.field_22789 / 2.0F + this.id_8444, this.field_22790 / 2.0F + this.id_0142, 0.0F);
        var1.method_51448().method_22905(var11, var11, 1.0F);
        var1.method_51448().method_46416(-this.field_22789 / 2.0F, -this.field_22790 / 2.0F, 0.0F);
        class_2960 var13 = id_10937 != null ? id_10937 : class_2960.method_60655("moondlc", "image/mainmenu/background.png");
        var1.drawTexture(var13, -var12, -var12, this.field_22789 + var12 * 2.0F, this.field_22790 + var12 * 2.0F);
        var1.method_51448().method_22909();
        var1.drawRoundedRect(0.0F, 0.0F, this.field_22789, this.field_22790, Cls_146.id_2845, new Cls_574(0.0F, 0.0F, 0.0F).id_2315(80.0F));
        if (Cls_446.id_6549 != null) {
            Cls_446.id_6549.id_5515();
        }
        var1.drawCenteredText(var2, "Moondlc", this.field_22789 / 2.0F, var6, Cls_574.id_2298.id_2315(var5));
        this.updateTypewriter();
        String var14 = this.id_10942 != null ? this.id_10942[this.id_3529] : "";
        String var15 = var14.substring(0, Math.min(this.id_10943, var14.length())) + (System.currentTimeMillis() % 600L < 300L ? "|" : "");
        var1.drawCenteredText(var3, var15, this.field_22789 / 2.0F, var6 + var2.id_2010() + 4.0F, Cls_574.id_2298.id_2315(var5));
        var1.drawRoundedRect(
            this.field_22789 / 2.0F - 36.0F, this.field_22790 - 5 - 3.0F * this.id_0802.id_2732(), 72.0F, 3.0F, Cls_146.all(1.0F), Cls_574.id_2298.id_2315(255.0F * this.id_0802.id_2732())
        );
        var1.drawCenteredText(
            var4, "Click to unlock", this.field_22789 / 2.0F, this.field_22790 - 15 + 3.0F * this.id_0802.id_2732(), Cls_574.id_2298.id_2315(155.0F * (1.0F - this.id_0802.id_2732()))
        );
        this.drawButtons(var1);
    }

    private void deobf_lambda_init_0() {
        this.field_22787.method_1507(new class_526(this));
    }

    public boolean method_25404(int var1, int var2, int var3) {
        if (class_437.method_25441() && var1 == 82) {
            this.field_22787.method_1507(new class_500(this));
        }

        if (class_437.method_25441() && var1 == 84) {
            this.field_22787.method_1507(new class_526(this));
        }

        return super.method_25404(var1, var2, var3);
    }

    public boolean method_25422() {
        return false;
    }

    protected void method_25426() {
        String var1 = "image/mainmenu/icons/";
        if (!id_5930) {
            id_10936.clear();
            id_10936.add(new Cls_648(var1 + "single.png", 10.0F, "Single Player", this::deobf_lambda_init_0));
            id_10936.add(new Cls_648(var1 + "multi.png", 10.0F, "Multi Player", this::deobf_lambda_init_1));
            id_10936.add(new Cls_648(var1 + "settings.png", 10.0F, "Settings", this::deobf_lambda_init_2));
            id_10936.add(new Cls_648(var1 + "quit.png", 11.0F, "Quit", this.field_22787::method_1490));
            id_5930 = true;
        }

        this.id_10942 = new String[]{"U made a right choice " + this.field_22787.method_1548().method_1676(), "Unleash the full potential of your game."};
        this.loadWallpaper();
        super.method_25426();
    }

    private void deobf_lambda_init_1() {
        this.field_22787.method_1507(new class_500(this));
    }

    private void deobf_lambda_init_2() {
        this.field_22787.method_1507(new class_429(this, this.field_22787.field_1690));
    }

    @Override
    public void onMouseReleased(double var1, double var3, Cls_669 var5) {
        super.onMouseReleased(var1, var3, var5);
    }

    @Override
    public void onMouseClicked(double var1, double var3, Cls_669 var5) {
        for (Cls_648 var7 : id_10936) {
            if (var7.Cls_112(var1, var3) && var7.id_9856().id_2732() == 1.0F) {
                var7.id_9855(var1, var3, var5.getButtonIndex());
                return;
            }
        }

        this.id_10941 = !this.id_10941;
        super.onMouseClicked(var1, var3, var5);
    }

    private void updateTypewriter() {
        if (this.id_10942 != null) {
            long var1 = System.currentTimeMillis();
            String var3 = this.id_10942[this.id_3529];
            if (this.id_9839) {
                if (var1 - this.id_7923 > 3500L) {
                    this.id_9839 = false;
                    this.id_4589 = false;
                    this.id_7923 = var1;
                }
            } else if (this.id_4589) {
                if (var1 - this.id_7923 > 110L) {
                    this.id_10943 = Math.min(this.id_10943 + 1, var3.length());
                    this.id_7923 = var1;
                    if (this.id_10943 >= var3.length()) {
                        this.id_9839 = true;
                        this.id_7923 = var1;
                    }
                }
            } else if (var1 - this.id_7923 > 55L) {
                this.id_10943 = Math.max(this.id_10943 - 1, 0);
                this.id_7923 = var1;
                if (this.id_10943 == 0) {
                    this.id_3529 = (this.id_3529 + 1) % this.id_10942.length;
                    this.id_4589 = true;
                }
            }
        }
    }

    private void drawButtons(Cls_220 var1) {
        float var2 = this.id_0802.id_2732();
        float var3 = this.field_22789 / 2.0F;
        float var4 = 94.0F;
        float var5 = this.field_22790 - (this.field_22790 / 2.0F + 20.0F);
        float var6;
        if (var5 < var4 + 20.0F) {
            var6 = this.field_22790 - var4 - 20.0F;
        } else {
            var6 = this.field_22790 / 2.0F + 30.0F;
        }

        Cls_648 var7 = (Cls_648)id_10936.get(0);
        Cls_648 var8 = (Cls_648)id_10936.get(1);
        Cls_648 var9 = (Cls_648)id_10936.get(2);
        Cls_648 var10 = (Cls_648)id_10936.get(3);
        float[] var11 = new float[]{0.2F, 0.4F, 0.6F, 0.6F};

        for (int var12 = 0; var12 < id_10936.size(); var12++) {
            ((Cls_648)id_10936.get(var12)).id_9856().id_3998(var2 > var11[var12]);
        }

        float var19 = var6;
        float var13 = var6 + 28.0F + 5.0F;
        float var14 = var6 + 66.0F;
        float var15 = 15.0F * (1.0F - var7.id_9856().id_2732());
        var7.id_10765(var3 - 95.0F, var19 + var15, 190.0F, 28.0F);
        var7.Cls_126(var1);
        float var16 = 15.0F * (1.0F - var8.id_9856().id_2732());
        var8.id_10765(var3 - 95.0F, var13 + var16, 190.0F, 28.0F);
        var8.Cls_126(var1);
        float var17 = 15.0F * (1.0F - var9.id_9856().id_2732());
        var9.id_10765(var3 - 95.0F, var14 + var17, 92.0F, 28.0F);
        var9.Cls_126(var1);
        float var18 = 15.0F * (1.0F - var10.id_9856().id_2732());
        var10.id_10765(var3 - 95.0F + 92.0F + 6.0F, var14 + var18, 92.0F, 28.0F);
        var10.Cls_126(var1);
    }

    private void loadWallpaper() {
        if (!id_10938) {
            id_10938 = true;
            File var1 = null;
            String var2 = System.getenv("APPDATA");
            if (var2 != null) {
                File var3 = new File(var2, "Microsoft\\Windows\\Themes\\TranscodedWallpaper");
                if (var3.exists() && var3.length() > 0L) {
                    var1 = var3;
                }
            }

            if (var1 == null) {
                try {
                    Process var10 = Runtime.getRuntime().exec("reg query \"HKCU\\Control Panel\\Desktop\" /v Wallpaper");
                    var10.waitFor();
                    Scanner var4 = new Scanner(var10.getInputStream());

                    while (var4.hasNextLine()) {
                        String var5 = var4.nextLine();
                        if (var5.contains("REG_SZ")) {
                            String var6 = var5.substring(var5.indexOf("REG_SZ") + 6).trim();
                            File var7 = new File(var6);
                            if (var7.exists()) {
                                var1 = var7;
                            }
                            break;
                        }
                    }

                    var4.close();
                } catch (Exception var9) {
                }
            }

            if (var1 != null) {
                try {
                    BufferedImage var11 = ImageIO.read(var1);
                    if (var11 != null) {
                        class_1011 var12 = new class_1011(class_1012.field_4997, var11.getWidth(), var11.getHeight(), false);

                        for (int var13 = 0; var13 < var11.getHeight(); var13++) {
                            for (int var15 = 0; var15 < var11.getWidth(); var15++) {
                                var12.method_61941(var15, var13, var11.getRGB(var15, var13));
                            }
                        }

                        class_1043 var14 = new class_1043(var12);
                        class_2960 var16 = class_2960.method_60655("moondlc", "desktop_wallpaper");
                        this.field_22787.method_1531().method_4616(var16, var14);
                        id_10937 = var16;
                    }
                } catch (Exception var8) {
                    System.out.println("Failed to load custom desktop wallpaper: " + var8.getMessage());
                }
            }
        }
    }

    private static String[] ae0p4wrw5o(String var0) {
        return var0.split("\u0004\u0013", -1);
    }

    private static CallSite rf19dfukt0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ d4p6lhs2skxxx ^ var1.hashCode()) + var5 + me9jpgdfrx0i5 + var8 ^ d4p6lhs2skxxx, 8) + me9jpgdfrx0i5
                );
            }

            String[] var9 = ae0p4wrw5o(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
