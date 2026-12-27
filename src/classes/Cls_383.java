package us.m0vy.moondlc.m0vyguard;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import javax.imageio.ImageIO;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;

public final class Cls_383 {
    private final class_2960 id_6662;
    private int id_6663 = -1;
    private int id_6664 = -1;

    public Cls_383(class_2960 var1) {
        this.id_6662 = var1;
    }

    private static class_310 id_6667() {
        return class_310.method_1551();
    }

    public int id_6670() {
        this.id_6671();
        int var6 = this.id_6663;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 62433;
        }

        return var6;
    }

    public class_2960 id_5624() {
        return this.id_6662;
    }

    public int id_4432() {
        int var1 = 0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        id_6672(this);
        var1 = this.id_6664;
        return var1;
    }

    private static String[] hglh5qn3z60wk(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_6671() {
        if (id_6673()) {
            throw null;
        }

        if (this.id_6663 <= 0 || this.id_6664 <= 0) {
            class_310 var1 = id_6667();

            try (InputStream var2 = id_6674(var1).open(this.id_6662)) {
                BufferedImage var3 = ImageIO.read(var2);
                this.id_6663 = var3 != null ? var3.getWidth() : 32;
                this.id_6664 = var3 != null ? var3.getHeight() : 32;
            } catch (Exception var9) {
                this.id_6663 = 32;
                this.id_6664 = 32;
            }
        }
    }

    private static String[] id_6676(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_6673() {
        return Cls_834.id_0025();
    }

    private static void id_6672(Cls_383 var0) {
        var0.id_6671();
    }

    private static class_3300 id_6674(class_310 var0) {
        return var0.method_1478();
    }
}
