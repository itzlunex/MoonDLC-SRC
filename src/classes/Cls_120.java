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
        Pattern var1 = id_2571(id_2572("ꔀꕗꕐꕎꔁꕿꕐꔉꔙꕿꕐꔉꔂꔈꕻꕾꔂꕽꔋꔉꔃ", 1832637521, AnimationModule(-287192530) ^ 1113682631, -633178768));
        Matcher var2 = var1.matcher(var0);
        return var2.find() ? var2.group(1).replace("\\/", "/") : null;
    }

    private static void id_2573(HttpURLConnection var0, int var1) {
        var0.setConnectTimeout(var1);
    }

    private static String[] id_2569(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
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

    private static String id_2574(String var0, int var1, int var2, int var3) {
        return id_2572(var0, var1, var2, var3);
    }

    private static int AnimationModule(int var0) {
        return Integer.reverse(var0);
    }

    private static String[] bf7lpyfitm61x(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static String id_2575(String var0) throws IOException {
        if (Cls_834.id_0025()) {
            throw null;
        }

        URL var1 = new URL(var0);
        HttpURLConnection var2 = (HttpURLConnection)var1.openConnection();
        id_2576(var2, "User-Agent", "Mozilla/5.0");
        id_2573(var2, 5000);
        var2.setReadTimeout(10000);

        try (InputStream var3 = var2.getInputStream()) {
            return new String(var3.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static String id_2577(String var0, int var1, int var2, int var3) {
        return id_2572(var0, var1, var2, var3);
    }

    public static void id_2578(String var0) {
        try {
            Desktop.getDesktop().browse(new URI(var0));
        } catch (Exception var4) {
            id_2579(System.err, "Failed to open link: " + var0 + " - " + var4.getMessage());
        }
    }

    private static void id_2580(InputStream var0) {
        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }

    private static String id_2572(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 188100133) + var5 ^ id_2565, 3) ^ var2 + id_2566);
        }

        return new String(var4);
    }

    private static String Cls_042(String var0, int var1, int var2, int var3) {
        return id_2572(var0, var1, var2, var3);
    }

    private static void id_2579(PrintStream var0, String var1) {
        var0.println(var1);
    }

    private static Pattern id_2571(String var0) {
        return Pattern.compile(var0);
    }

    private static String id_2583(String var0, int var1, int var2, int var3) {
        return id_2572(var0, var1, var2, var3);
    }

    private static void id_2576(HttpURLConnection var0, String var1, String var2) {
        var0.setRequestProperty(var1, var2);
    }
}
