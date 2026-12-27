package us.m0vy.moondlc.m0vyguard;

import java.awt.Desktop;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.texture.NativeImage;

public final class Cls_120 {
    private static final int id_2565 = 4627965;
    private static final int id_2566 = 1212060109;

    private Cls_120() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static String id_2570(String var0) {
        Pattern var1 = Pattern.compile(id_2572("ꔀꕗꕐꕎꔁꕿꕐꔉꔙꕿꕐꔉꔂꔈꕻꕾꔂꕽꔋꔉꔃ", 1832637521, Integer.reverse(-287192530) ^ 1113682631, -633178768));
        Matcher var2 = var1.matcher(var0);
        return var2.find() ? var2.group(1).replace("\\/", "/") : null;
    }

    public static NativeImage id_1230(BufferedImage var0, boolean var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        int var2 = var0.getWidth();
        int var3 = var0.getHeight();
        NativeImage var4 = new NativeImage(var2, var3, true);

        for (int var5 = 0; var5 < var3; var5++) {
            for (int var6 = 0; var6 < var2; var6++) {
                int var7 = var0.getRGB(var6, var5);
                var4.setColorArgb(var6, var5, var7);
            }
        }

        return var4;
    }

    public static String id_2575(String var0) throws IOException {
        if (Cls_834.id_0025()) {
            throw null;
        }

        URL var1 = new URL(var0);
        HttpURLConnection var2 = (HttpURLConnection)var1.openConnection();
        var2.setRequestProperty("User-Agent", "Mozilla/5.0");
        var2.setConnectTimeout(5000);
        var2.setReadTimeout(10000);

        try (InputStream var3 = var2.getInputStream()) {
            return new String(var3.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    public static void id_2578(String var0) {
        try {
            Desktop.getDesktop().browse(new URI(var0));
        } catch (Exception var4) {
            System.err.println("Failed to open link: " + var0 + " - " + var4.getMessage());
        }
    }

    private static String id_2572(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 188100133) + var5 ^ id_2565, 3) ^ var2 + id_2566);
        }

        return new String(var4);
    }
}
