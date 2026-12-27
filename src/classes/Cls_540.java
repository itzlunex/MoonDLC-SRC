package us.m0vy.moondlc.m0vyguard;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineEvent.Type;
import javazoom.jl.player.Player;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.Resource;
import us.movy.moondlc.Moondlc;

public class Cls_540 {
    private static final int Cls_692 = -1289887015;
    private static final int id_8746 = 912323919;

    private static void id_8748(Identifier var0) {
        try {
            Optional var1 = MinecraftClient.getInstance().getResourceManager().getResource(var0);
            if (var1.isEmpty()) {
                System.err.println("Sound resource not found: " + var0);
                return;
            }

            Resource var2 = (Resource)var1.get();
            new Thread(() -> Cls_408(var2)).start();
        } catch (Exception var5) {
            System.err.println("Error loading sound resource: " + var5.getMessage());
            var5.printStackTrace();
        }
    }

    private static void id_7639(byte[] var0, float var1) {
        id_8750(var0, var1);
    }

    private static void id_4651(String var0) {
        InputStream var1 = Cls_540.class.getResourceAsStream(var0);
        if (var1 == null) {
            String var2 = var0.startsWith("/") ? var0.substring(1) : var0;
            var1 = Thread.currentThread().getContextClassLoader().getResourceAsStream(var2);
        }

        if (var1 == null) {
            String var11 = var0.startsWith("/") ? var0.substring(1) : var0;
            var1 = FabricLoader.getInstance().getModContainer("moondlc").flatMap(varC -> id_8751(var11, varC)).map(Cls_540::id_2802).orElse(null);
        }

        if (var1 == null) {
            Moondlc.id_0872.error("Sound stream is null for path: " + var0);
        } else {
            try (InputStream var12 = var1) {
                Player var3 = new Player(var12);
                var3.play();
            } catch (Exception var9) {
                Moondlc.id_0872.error("Error playing direct MP3: " + var9.getMessage(), var9);
            }
        }
    }

    private static void id_6686(byte[] var0, float var1) {
        id_8750(var0, var1);
    }

    public static void id_0454(String var0, int var1) {
        Identifier var2 = Identifier.of("moondlc", "sounds/" + var0);
        id_6998().execute(() -> id_8752(var2, var1));
    }

    public static void id_8754(String var0) {
        if (id_6682()) {
            throw null;
        }

        Identifier var1 = id_8755("moondlc", "sounds/" + var0);
        MinecraftClient.getInstance().execute(() -> id_8748(var1));
    }

    public static void id_4976(String var0) {
        new Thread(() -> id_4651(var0)).start();
    }

    private static void id_3760(String var0) {
        InputStream var1 = Cls_540.class.getResourceAsStream(var0);
        if (var1 == null) {
            String var2 = var0.startsWith("/") ? var0.substring(1) : var0;
            var1 = Thread.currentThread().getContextClassLoader().getResourceAsStream(var2);
        }

        if (var1 == null) {
            String var10 = var0.startsWith("/") ? var0.substring(1) : var0;
            var1 = FabricLoader.getInstance().getModContainer("moondlc").flatMap(varC -> id_3149(var10, varC)).map(Cls_540::id_8756).orElse(null);
        }

        if (var1 == null) {
            Moondlc.id_0872.error("Sound stream is null for path: " + var0);
        } else {
            try (InputStream var11 = var1) {
                byte[] var3 = var11.readAllBytes();
                id_8750(var3, 1.0F);
            } catch (Exception var9) {
                Moondlc.id_0872.error("Error playing direct WAV: " + var9.getMessage(), var9);
            }
        }
    }

    private static String id_8757(String var0, int var1, int var2, int var3) {
        return id_8758(var0, var1, var2, var3);
    }

    private static Optional<Path> id_3149(String var0, ModContainer var1) {
        return var1.findPath(var0);
    }

    private static float Cls_691(float var0, float var1) {
        return Math.max(var0, var1);
    }

    private static String id_5637(String var0, int var1, int var2, int var3) {
        return id_8758(var0, var1, var2, var3);
    }

    private static boolean id_6682() {
        return Cls_834.id_0025();
    }

    private static void Cls_290(FloatControl var0, float var1) {
        var0.setValue(var1);
    }

    private static InputStream id_2802(Path var0) {
        try {
            return Files.newInputStream(var0);
        } catch (Exception var4) {
            return null;
        }
    }

    public static void id_8759(String var0) {
        if (!Cls_834.id_0021()) {
            id_8760();
            throw null;
        }

        new Thread(() -> id_3760(var0)).start();
    }

    private static InputStream id_8756(Path var0) {
        try {
            return Files.newInputStream(var0);
        } catch (Exception var4) {
            return null;
        }
    }

    public static void id_8761(String var0) {
        Identifier var1 = Identifier.of("moondlc", "sounds/" + var0);
        MinecraftClient.getInstance().execute(() -> id_8762(var1));
    }

    private static void id_8763(Throwable var0, Throwable var1) {
        var0.addSuppressed(var1);
    }

    private static Optional<Path> id_8751(String var0, ModContainer var1) {
        return var1.findPath(var0);
    }

    private static void id_8764(Clip var0, LineEvent var1) {
        if (var1.getType() == Type.STOP) {
            var0.close();
        }
    }

    private static void id_8750(byte[] var0, float var1) {
        try {
            try (AudioInputStream var2 = AudioSystem.getAudioInputStream(new ByteArrayInputStream(var0))) {
                Clip var3 = AudioSystem.getClip();
                var3.open(var2);
                FloatControl var4 = (FloatControl)var3.getControl(javax.sound.sampled.FloatControl.Type.MASTER_GAIN);
                float var5 = (float)(20.0 * Math.log10(var1));
                Cls_290(var4, Math.min(Cls_691(var5, var4.getMinimum()), var4.getMaximum()));
                var3.start();
                var3.addLineListener(varEv -> id_8764(var3, varEv));
            }
        } catch (Exception var10) {
            System.err.println("Error playing sound: " + var10.getMessage());
            var10.printStackTrace();
        }
    }

    private static void id_8762(Identifier var0) {
        try {
            Optional var1 = MinecraftClient.getInstance().getResourceManager().getResource(var0);
            if (var1.isEmpty()) {
                System.err.println("Sound resource not found: " + var0);
                return;
            }

            Resource var2 = (Resource)var1.get();

            try (InputStream var3 = var2.getInputStream()) {
                byte[] var4 = var3.readAllBytes();
                float var5 = 1.0F;
                new Thread(() -> id_7639(var4, var5)).start();
            }
        } catch (Exception var10) {
            System.err.println("Error loading sound: " + var10.getMessage());
            var10.printStackTrace();
        }
    }

    private static String id_8758(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1203059645 ^ var2 - var5) + id_8746, 8) ^ Cls_692 + var5 * -1474273375);
        }

        return new String(var4);
    }

    private static void id_8760() {
        Cls_834.id_0022();
    }

    private static Identifier id_8755(String var0, String var1) {
        return Identifier.of(var0, var1);
    }

    private static MinecraftClient id_6998() {
        return MinecraftClient.getInstance();
    }

    private static void id_8752(Identifier var0, int var1) {
        try {
            Optional var2 = MinecraftClient.getInstance().getResourceManager().getResource(var0);
            if (var2.isEmpty()) {
                System.err.println("Sound resource not found: " + var0);
                return;
            }

            Resource var3 = (Resource)var2.get();

            try (InputStream var4 = var3.getInputStream()) {
                byte[] var5 = var4.readAllBytes();
                float var6 = Math.max(0.01F, var1 / 100.0F);
                new Thread(() -> id_6686(var5, var6)).start();
            }
        } catch (Exception var11) {
            System.err.println("Error loading sound: " + var11.getMessage());
            var11.printStackTrace();
        }
    }

    private static void Cls_408(Resource var0) {
        try {
            if (Cls_834.id_0025()) {
                throw null;
            }

            try (InputStream var1 = var0.getInputStream()) {
                Player var2 = new Player(var1);
                var2.play();
            }
        } catch (Exception var8) {
            System.err.println("Error playing MP3: " + var8.getMessage());
            var8.printStackTrace();
        }
    }

    private static String[] id_8753(String var0) {
        return var0.split("\b\u0016", -1);
    }
}
