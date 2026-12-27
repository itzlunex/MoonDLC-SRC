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

public final class ImageUtil {
    private static final int id_2565 = 4627965;
    private static final int id_2566 = 1212060109;

    private ImageUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static String id_2570(String text) {
        Pattern pattern = Pattern.compile("\"url\"\\s*:\\s*\"([^\"]+)\"");
        Matcher matcher = pattern.matcher(text);
        return matcher.find() ? matcher.group(1).replace("\\/", "/") : null;
    }

    public static NativeImage findNativeImage(BufferedImage bufferedImage, boolean var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        NativeImage nativeImage = new NativeImage(width, height, true);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = bufferedImage.getRGB(x, y);
                nativeImage.setColorArgb(x, y, rgb);
            }
        }

        return nativeImage;
    }

    public static String id_2575(String text) throws IOException {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        URL url = new URL(text);
        HttpURLConnection openConnection = (HttpURLConnection)url.openConnection();
        openConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
        openConnection.setConnectTimeout(5000);
        openConnection.setReadTimeout(10000);

        try (InputStream inputStream = openConnection.getInputStream()) {
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    public static void id_2578(String text) {
        try {
            Desktop.getDesktop().browse(new URI(text));
        } catch (Exception exception) {
            System.err.println("Failed to open link: " + text + " - " + exception.getMessage());
        }
    }
}
