package us.m0vy.moondlc.m0vyguard;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;
import java.util.Scanner;
import javax.imageio.ImageIO;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.texture.NativeImage.Format;

public class Cls_760 extends Cls_544 {
    private static boolean id_5930;
    private static List<Cls_648> id_10936 = new java.util.concurrent.CopyOnWriteArrayList<>();
    public static Identifier id_10937;
    public static boolean id_10938;
    private float id_8444 = 0.0F;
    private float id_0142 = 0.0F;
    private boolean id_10941 = false;
    private final Cls_462 id_0802 = new Cls_462(1000L, 0.0F, Cls_195.id_3847);
    private String[] id_10942;
    private int id_3529 = 0;
    private int id_10943 = 0;
    private boolean id_4589 = true;
    private boolean id_9839 = false;
    private long id_7923 = 0L;

    @Override
    public void render(Cls_220 var1) {
        Cls_316.ensureLoaded();
        Cls_099 var2 = Cls_316.roundBold.id_9859(65.0F);
        Cls_099 var3 = Cls_316.id_3133.id_9859(16.0F);
        Cls_099 var4 = Cls_316.id_3020.id_9859(10.0F);
        this.id_0802.id_3998(this.id_10941);
        float var5 = 255.0F * (0.5F + 0.5F * this.id_0802.id_2732());
        float var6 = Cls_728.id_9198(this.height / 2.0F - 20.0F, 80.0, this.id_0802.id_2732());
        var1.drawRoundedRect(0.0F, 0.0F, this.width, this.height, Cls_146.id_2845, new Cls_421(new Cls_574(26.0F, 34.0F, 56.0F), new Cls_574(5.0F, 3.0F, 12.0F)));
        float var7 = (var1.getMouseX() - this.width / 2.0F) / Math.max(1.0F, this.width / 2.0F);
        float var8 = (var1.getMouseY() - this.height / 2.0F) / Math.max(1.0F, this.height / 2.0F);
        var7 = Math.max(-1.0F, Math.min(1.0F, var7));
        var8 = Math.max(-1.0F, Math.min(1.0F, var8));
        float var9 = -var7 * 22.0F;
        float var10 = -var8 * 16.0F;
        this.id_8444 = this.id_8444 + (var9 - this.id_8444) * 0.075F;
        this.id_0142 = this.id_0142 + (var10 - this.id_0142) * 0.075F;
        float var11 = 1.12F - 0.06F * this.id_0802.id_2732();
        float var12 = 20.0F;
        var1.getMatrices().push();
        var1.getMatrices().translate(this.width / 2.0F + this.id_8444, this.height / 2.0F + this.id_0142, 0.0F);
        var1.getMatrices().scale(var11, var11, 1.0F);
        var1.getMatrices().translate(-this.width / 2.0F, -this.height / 2.0F, 0.0F);
        Identifier var13 = id_10937 != null ? id_10937 : Identifier.of("moondlc", "image/mainmenu/background.png");
        var1.drawTexture(var13, -var12, -var12, this.width + var12 * 2.0F, this.height + var12 * 2.0F);
        var1.getMatrices().pop();
        var1.drawRoundedRect(0.0F, 0.0F, this.width, this.height, Cls_146.id_2845, new Cls_574(0.0F, 0.0F, 0.0F).id_2315(80.0F));
        if (Cls_446.id_6549 != null) {
            Cls_446.id_6549.id_5515();
        }
        var1.drawCenteredText(var2, "Moondlc", this.width / 2.0F, var6, Cls_574.id_2298.id_2315(var5));
        this.updateTypewriter();
        String var14 = this.id_10942 != null ? this.id_10942[this.id_3529] : "";
        String var15 = var14.substring(0, Math.min(this.id_10943, var14.length())) + (System.currentTimeMillis() % 600L < 300L ? "|" : "");
        var1.drawCenteredText(var3, var15, this.width / 2.0F, var6 + var2.id_2010() + 4.0F, Cls_574.id_2298.id_2315(var5));
        var1.drawRoundedRect(
            this.width / 2.0F - 36.0F, this.height - 5 - 3.0F * this.id_0802.id_2732(), 72.0F, 3.0F, Cls_146.all(1.0F), Cls_574.id_2298.id_2315(255.0F * this.id_0802.id_2732())
        );
        var1.drawCenteredText(
            var4, "Click to unlock", this.width / 2.0F, this.height - 15 + 3.0F * this.id_0802.id_2732(), Cls_574.id_2298.id_2315(155.0F * (1.0F - this.id_0802.id_2732()))
        );
        this.drawButtons(var1);
    }

    private void deobf_lambda_init_0() {
        this.client.setScreen(new SelectWorldScreen(this));
    }

    public boolean keyPressed(int var1, int var2, int var3) {
        if (Screen.hasControlDown() && var1 == 82) {
            this.client.setScreen(new MultiplayerScreen(this));
        }

        if (Screen.hasControlDown() && var1 == 84) {
            this.client.setScreen(new SelectWorldScreen(this));
        }

        return super.keyPressed(var1, var2, var3);
    }

    public boolean shouldCloseOnEsc() {
        return false;
    }

    protected void init() {
        String var1 = "image/mainmenu/icons/";
        if (!id_5930) {
            id_10936.clear();
            id_10936.add(new Cls_648(var1 + "single.png", 10.0F, "Single Player", this::deobf_lambda_init_0));
            id_10936.add(new Cls_648(var1 + "multi.png", 10.0F, "Multi Player", this::deobf_lambda_init_1));
            id_10936.add(new Cls_648(var1 + "settings.png", 10.0F, "Settings", this::deobf_lambda_init_2));
            id_10936.add(new Cls_648(var1 + "quit.png", 11.0F, "Quit", this.client::stop));
            id_5930 = true;
        }

        this.id_10942 = new String[]{"U made a right choice " + this.client.getSession().getUsername(), "Unleash the full potential of your game."};
        this.loadWallpaper();
        super.init();
    }

    private void deobf_lambda_init_1() {
        this.client.setScreen(new MultiplayerScreen(this));
    }

    private void deobf_lambda_init_2() {
        this.client.setScreen(new OptionsScreen(this, this.client.options));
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
        float var3 = this.width / 2.0F;
        float var4 = 94.0F;
        float var5 = this.height - (this.height / 2.0F + 20.0F);
        float var6;
        if (var5 < var4 + 20.0F) {
            var6 = this.height - var4 - 20.0F;
        } else {
            var6 = this.height / 2.0F + 30.0F;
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
                        NativeImage var12 = new NativeImage(Format.RGBA, var11.getWidth(), var11.getHeight(), false);

                        for (int var13 = 0; var13 < var11.getHeight(); var13++) {
                            for (int var15 = 0; var15 < var11.getWidth(); var15++) {
                                var12.setColorArgb(var15, var13, var11.getRGB(var15, var13));
                            }
                        }

                        NativeImageBackedTexture var14 = new NativeImageBackedTexture(var12);
                        Identifier var16 = Identifier.of("moondlc", "desktop_wallpaper");
                        this.client.getTextureManager().registerTexture(var16, var14);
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
}
