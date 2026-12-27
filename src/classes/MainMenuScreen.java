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

public class MainMenuScreen extends MenuScreenBase {
    private static boolean id_5930;
    private static List<MenuButton> menuButtons = new java.util.concurrent.CopyOnWriteArrayList<>();
    public static Identifier desktopWallpaperTexture2;
    public static boolean introPlayed;
    private float id_8444 = 0.0F;
    private float id_0142 = 0.0F;
    private boolean open = false;
    private final MenuAnimation menuAnimation = new MenuAnimation(1000L, 0.0F, MenuEasing.EASE_IN_OUT);
    private String[] id_10942;
    private int id_3529 = 0;
    private int id_10943 = 0;
    private boolean id_4589 = true;
    private boolean id_9839 = false;
    private long lastTime = 0L;

    @Override
    public void render(MenuDrawContext context) {
        MenuFonts.ensureLoaded();
        MenuSizedFont menuSizedFont = MenuFonts.roundBold.createMenuSizedFont(65.0F);
        MenuSizedFont menuSizedFont2 = MenuFonts.mediumFont.createMenuSizedFont(16.0F);
        MenuSizedFont menuSizedFont3 = MenuFonts.semiboldFont.createMenuSizedFont(10.0F);
        this.menuAnimation.animate(this.open);
        float value = 255.0F * (0.5F + 0.5F * this.menuAnimation.getValue());
        float y = MenuMathUtil.lerp(this.height / 2.0F - 20.0F, 80.0, this.menuAnimation.getValue());
        context.drawRoundedRect(0.0F, 0.0F, this.width, this.height, MenuBorderRadius.borderRadius, new MenuVerticalGradient(new MenuColor(26.0F, 34.0F, 56.0F), new MenuColor(5.0F, 3.0F, 12.0F)));
        float var7 = (context.getMouseX() - this.width / 2.0F) / Math.max(1.0F, this.width / 2.0F);
        float var8 = (context.getMouseY() - this.height / 2.0F) / Math.max(1.0F, this.height / 2.0F);
        var7 = Math.max(-1.0F, Math.min(1.0F, var7));
        var8 = Math.max(-1.0F, Math.min(1.0F, var8));
        float var9 = -var7 * 22.0F;
        float var10 = -var8 * 16.0F;
        this.id_8444 = this.id_8444 + (var9 - this.id_8444) * 0.075F;
        this.id_0142 = this.id_0142 + (var10 - this.id_0142) * 0.075F;
        float x = 1.12F - 0.06F * this.menuAnimation.getValue();
        float var12 = 20.0F;
        context.getMatrices().push();
        context.getMatrices().translate(this.width / 2.0F + this.id_8444, this.height / 2.0F + this.id_0142, 0.0F);
        context.getMatrices().scale(x, x, 1.0F);
        context.getMatrices().translate(-this.width / 2.0F, -this.height / 2.0F, 0.0F);
        Identifier texture = desktopWallpaperTexture2 != null ? desktopWallpaperTexture2 : Identifier.of("moondlc", "image/mainmenu/background.png");
        context.drawTexture(texture, -var12, -var12, this.width + var12 * 2.0F, this.height + var12 * 2.0F);
        context.getMatrices().pop();
        context.drawRoundedRect(0.0F, 0.0F, this.width, this.height, MenuBorderRadius.borderRadius, new MenuColor(0.0F, 0.0F, 0.0F).createColor(80.0F));
        if (MenuRenderUtil.menuBlurRenderer != null) {
            MenuRenderUtil.menuBlurRenderer.id_5515();
        }
        context.drawCenteredText(menuSizedFont, "Moondlc", this.width / 2.0F, y, MenuColor.color.createColor(value));
        this.updateTypewriter();
        String text2 = this.id_10942 != null ? this.id_10942[this.id_3529] : "";
        String text = text2.substring(0, Math.min(this.id_10943, text2.length())) + (System.currentTimeMillis() % 600L < 300L ? "|" : "");
        context.drawCenteredText(menuSizedFont2, text, this.width / 2.0F, y + menuSizedFont.getHeight() + 4.0F, MenuColor.color.createColor(value));
        context.drawRoundedRect(
            this.width / 2.0F - 36.0F, this.height - 5 - 3.0F * this.menuAnimation.getValue(), 72.0F, 3.0F, MenuBorderRadius.all(1.0F), MenuColor.color.createColor(255.0F * this.menuAnimation.getValue())
        );
        context.drawCenteredText(
            menuSizedFont3, "Click to unlock", this.width / 2.0F, this.height - 15 + 3.0F * this.menuAnimation.getValue(), MenuColor.color.createColor(155.0F * (1.0F - this.menuAnimation.getValue()))
        );
        this.drawButtons(context);
    }

    private void lambdaInit0() {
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
        String text = "image/mainmenu/icons/";
        if (!id_5930) {
            menuButtons.clear();
            menuButtons.add(new MenuButton(text + "single.png", 10.0F, "Single Player", this::lambdaInit0));
            menuButtons.add(new MenuButton(text + "multi.png", 10.0F, "Multi Player", this::lambdaInit1));
            menuButtons.add(new MenuButton(text + "settings.png", 10.0F, "Settings", this::lambdaInit2));
            menuButtons.add(new MenuButton(text + "quit.png", 11.0F, "Quit", this.client::stop));
            id_5930 = true;
        }

        this.id_10942 = new String[]{"U made a right choice " + this.client.getSession().getUsername(), "Unleash the full potential of your game."};
        this.loadWallpaper();
        super.init();
    }

    private void lambdaInit1() {
        this.client.setScreen(new MultiplayerScreen(this));
    }

    private void lambdaInit2() {
        this.client.setScreen(new OptionsScreen(this, this.client.options));
    }

    @Override
    public void onMouseReleased(double var1, double var3, MenuMouseButton menuMouseButton) {
        super.onMouseReleased(var1, var3, menuMouseButton);
    }

    @Override
    public void onMouseClicked(double mouseX, double mouseY, MenuMouseButton menuMouseButton) {
        for (MenuButton menuButton : menuButtons) {
            if (menuButton.contains(mouseX, mouseY) && menuButton.getMenuAnimation().getValue() == 1.0F) {
                menuButton.id_9855(mouseX, mouseY, menuMouseButton.getButtonIndex());
                return;
            }
        }

        this.open = !this.open;
        super.onMouseClicked(mouseX, mouseY, menuMouseButton);
    }

    private void updateTypewriter() {
        if (this.id_10942 != null) {
            long now = System.currentTimeMillis();
            String text = this.id_10942[this.id_3529];
            if (this.id_9839) {
                if (now - this.lastTime > 3500L) {
                    this.id_9839 = false;
                    this.id_4589 = false;
                    this.lastTime = now;
                }
            } else if (this.id_4589) {
                if (now - this.lastTime > 110L) {
                    this.id_10943 = Math.min(this.id_10943 + 1, text.length());
                    this.lastTime = now;
                    if (this.id_10943 >= text.length()) {
                        this.id_9839 = true;
                        this.lastTime = now;
                    }
                }
            } else if (now - this.lastTime > 55L) {
                this.id_10943 = Math.max(this.id_10943 - 1, 0);
                this.lastTime = now;
                if (this.id_10943 == 0) {
                    this.id_3529 = (this.id_3529 + 1) % this.id_10942.length;
                    this.id_4589 = true;
                }
            }
        }
    }

    private void drawButtons(MenuDrawContext context) {
        float menuAnimation = this.menuAnimation.getValue();
        float var3 = this.width / 2.0F;
        float var4 = 94.0F;
        float var5 = this.height - (this.height / 2.0F + 20.0F);
        float var6;
        if (var5 < var4 + 20.0F) {
            var6 = this.height - var4 - 20.0F;
        } else {
            var6 = this.height / 2.0F + 30.0F;
        }

        MenuButton menuButtons2 = (MenuButton)menuButtons.get(0);
        MenuButton menuButtons3 = (MenuButton)menuButtons.get(1);
        MenuButton menuButtons4 = (MenuButton)menuButtons.get(2);
        MenuButton menuButtons5 = (MenuButton)menuButtons.get(3);
        float[] values = new float[]{0.2F, 0.4F, 0.6F, 0.6F};

        for (int i = 0; i < menuButtons.size(); i++) {
            ((MenuButton)menuButtons.get(i)).getMenuAnimation().animate(menuAnimation > values[i]);
        }

        float var19 = var6;
        float var13 = var6 + 28.0F + 5.0F;
        float var14 = var6 + 66.0F;
        float var15 = 15.0F * (1.0F - menuButtons2.getMenuAnimation().getValue());
        menuButtons2.set(var3 - 95.0F, var19 + var15, 190.0F, 28.0F);
        menuButtons2.render(context);
        float var16 = 15.0F * (1.0F - menuButtons3.getMenuAnimation().getValue());
        menuButtons3.set(var3 - 95.0F, var13 + var16, 190.0F, 28.0F);
        menuButtons3.render(context);
        float var17 = 15.0F * (1.0F - menuButtons4.getMenuAnimation().getValue());
        menuButtons4.set(var3 - 95.0F, var14 + var17, 92.0F, 28.0F);
        menuButtons4.render(context);
        float var18 = 15.0F * (1.0F - menuButtons5.getMenuAnimation().getValue());
        menuButtons5.set(var3 - 95.0F + 92.0F + 6.0F, var14 + var18, 92.0F, 28.0F);
        menuButtons5.render(context);
    }

    private void loadWallpaper() {
        if (!introPlayed) {
            introPlayed = true;
            File file2 = null;
            String text = System.getenv("APPDATA");
            if (text != null) {
                File file = new File(text, "Microsoft\\Windows\\Themes\\TranscodedWallpaper");
                if (file.exists() && file.length() > 0L) {
                    file2 = file;
                }
            }

            if (file2 == null) {
                try {
                    Process process = Runtime.getRuntime().exec("reg query \"HKCU\\Control Panel\\Desktop\" /v Wallpaper");
                    process.waitFor();
                    Scanner scanner = new Scanner(process.getInputStream());

                    while (scanner.hasNextLine()) {
                        String nextLine = scanner.nextLine();
                        if (nextLine.contains("REG_SZ")) {
                            String text2 = nextLine.substring(nextLine.indexOf("REG_SZ") + 6).trim();
                            File file = new File(text2);
                            if (file.exists()) {
                                file2 = file;
                            }
                            break;
                        }
                    }

                    scanner.close();
                } catch (Exception exception) {
                }
            }

            if (file2 != null) {
                try {
                    BufferedImage bufferedImage = ImageIO.read(file2);
                    if (bufferedImage != null) {
                        NativeImage nativeImage = new NativeImage(Format.RGBA, bufferedImage.getWidth(), bufferedImage.getHeight(), false);

                        for (int y = 0; y < bufferedImage.getHeight(); y++) {
                            for (int x = 0; x < bufferedImage.getWidth(); x++) {
                                nativeImage.setColorArgb(x, y, bufferedImage.getRGB(x, y));
                            }
                        }

                        NativeImageBackedTexture nativeImageBackedTexture = new NativeImageBackedTexture(nativeImage);
                        Identifier desktopWallpaperTexture = Identifier.of("moondlc", "desktop_wallpaper");
                        this.client.getTextureManager().registerTexture(desktopWallpaperTexture, nativeImageBackedTexture);
                        desktopWallpaperTexture2 = desktopWallpaperTexture;
                    }
                } catch (Exception exception) {
                    System.out.println("Failed to load custom desktop wallpaper: " + exception.getMessage());
                }
            }
        }
    }
}
