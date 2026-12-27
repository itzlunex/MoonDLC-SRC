package us.m0vy.moondlc.m0vyguard;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import javax.imageio.ImageIO;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceManager;

public final class DashTrailTexture {
    private final Identifier identifier;
    private int width = -1;
    private int height = -1;

    public DashTrailTexture(Identifier identifier) {
        this.identifier = identifier;
    }

    public int getWidth() {
        this.loadSize();
        int width = this.width;
        if (LauncherSession.getStateCode() == 0) {
            width ^= 62433;
        }

        return width;
    }

    public Identifier getIdentifier() {
        return this.identifier;
    }

    public int getHeight() {
        int height = 0;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.loadSize();
        height = this.height;
        return height;
    }

    private void loadSize() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.width <= 0 || this.height <= 0) {
            MinecraftClient client = MinecraftClient.getInstance();

            try (InputStream inputStream = client.getResourceManager().open(this.identifier)) {
                BufferedImage bufferedImage = ImageIO.read(inputStream);
                this.width = bufferedImage != null ? bufferedImage.getWidth() : 32;
                this.height = bufferedImage != null ? bufferedImage.getHeight() : 32;
            } catch (Exception exception) {
                this.width = 32;
                this.height = 32;
            }
        }
    }
}
