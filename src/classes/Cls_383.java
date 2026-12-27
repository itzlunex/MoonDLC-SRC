package us.m0vy.moondlc.m0vyguard;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import javax.imageio.ImageIO;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceManager;

public final class Cls_383 {
    private final Identifier id_6662;
    private int id_6663 = -1;
    private int id_6664 = -1;

    public Cls_383(Identifier var1) {
        this.id_6662 = var1;
    }

    public int id_6670() {
        this.id_6671();
        int var6 = this.id_6663;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 62433;
        }

        return var6;
    }

    public Identifier id_5624() {
        return this.id_6662;
    }

    public int id_4432() {
        int var1 = 0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_6671();
        var1 = this.id_6664;
        return var1;
    }

    private void id_6671() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_6663 <= 0 || this.id_6664 <= 0) {
            MinecraftClient var1 = MinecraftClient.getInstance();

            try (InputStream var2 = var1.getResourceManager().open(this.id_6662)) {
                BufferedImage var3 = ImageIO.read(var2);
                this.id_6663 = var3 != null ? var3.getWidth() : 32;
                this.id_6664 = var3 != null ? var3.getHeight() : 32;
            } catch (Exception var9) {
                this.id_6663 = 32;
                this.id_6664 = 32;
            }
        }
    }
}
