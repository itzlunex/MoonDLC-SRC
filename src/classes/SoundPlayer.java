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

public class SoundPlayer {
    private static final int Cls_692 = -1289887015;
    private static final int id_8746 = 912323919;

    private static void id_8748(Identifier id) {
        try {
            Optional resource = MinecraftClient.getInstance().getResourceManager().getResource(id);
            if (resource.isEmpty()) {
                System.err.println("Sound resource not found: " + id);
                return;
            }

            Resource resource2 = (Resource)resource.get();
            new Thread(() -> Cls_408(resource2)).start();
        } catch (Exception exception) {
            System.err.println("Error loading sound resource: " + exception.getMessage());
            exception.printStackTrace();
        }
    }

    private static void id_7639(byte[] allBytes, float var1) {
        play(allBytes, var1);
    }

    private static void id_4651(String text) {
        InputStream resourceAsStream = SoundPlayer.class.getResourceAsStream(text);
        if (resourceAsStream == null) {
            String text2 = text.startsWith("/") ? text.substring(1) : text;
            resourceAsStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(text2);
        }

        if (resourceAsStream == null) {
            String text2 = text.startsWith("/") ? text.substring(1) : text;
            resourceAsStream = FabricLoader.getInstance().getModContainer("moondlc").flatMap(varC -> computePath(text2, varC)).map(SoundPlayer::computeInputStream).orElse(null);
        }

        if (resourceAsStream == null) {
            Moondlc.LOGGER.error("Sound stream is null for path: " + text);
        } else {
            try (InputStream resourceAsStream2 = resourceAsStream) {
                Player player = new Player(resourceAsStream2);
                player.play();
            } catch (Exception exception) {
                Moondlc.LOGGER.error("Error playing direct MP3: " + exception.getMessage(), exception);
            }
        }
    }

    private static void id_6686(byte[] allBytes, float var1) {
        play(allBytes, var1);
    }

    public static void id_0454(String text, int volume) {
        Identifier soundsTexture = Identifier.of("moondlc", "sounds/" + text);
        MinecraftClient.getInstance().execute(() -> id_8752(soundsTexture, volume));
    }

    public static void id_8754(String text) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        Identifier soundsTexture = Identifier.of("moondlc", "sounds/" + text);
        MinecraftClient.getInstance().execute(() -> id_8748(soundsTexture));
    }

    public static void id_4976(String text) {
        new Thread(() -> id_4651(text)).start();
    }

    private static void id_3760(String text) {
        InputStream resourceAsStream = SoundPlayer.class.getResourceAsStream(text);
        if (resourceAsStream == null) {
            String text2 = text.startsWith("/") ? text.substring(1) : text;
            resourceAsStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(text2);
        }

        if (resourceAsStream == null) {
            String text2 = text.startsWith("/") ? text.substring(1) : text;
            resourceAsStream = FabricLoader.getInstance().getModContainer("moondlc").flatMap(varC -> findPath(text2, varC)).map(SoundPlayer::id_8756).orElse(null);
        }

        if (resourceAsStream == null) {
            Moondlc.LOGGER.error("Sound stream is null for path: " + text);
        } else {
            try (InputStream resourceAsStream2 = resourceAsStream) {
                byte[] allBytes = resourceAsStream2.readAllBytes();
                play(allBytes, 1.0F);
            } catch (Exception exception) {
                Moondlc.LOGGER.error("Error playing direct WAV: " + exception.getMessage(), exception);
            }
        }
    }

    private static Optional<Path> findPath(String text, ModContainer varC) {
        return varC.findPath(text);
    }

    private static InputStream computeInputStream(Path path) {
        try {
            return Files.newInputStream(path);
        } catch (Exception exception) {
            return null;
        }
    }

    public static void id_8759(String text) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        new Thread(() -> id_3760(text)).start();
    }

    private static InputStream id_8756(Path path) {
        try {
            return Files.newInputStream(path);
        } catch (Exception exception) {
            return null;
        }
    }

    public static void id_8761(String text) {
        Identifier soundsTexture = Identifier.of("moondlc", "sounds/" + text);
        MinecraftClient.getInstance().execute(() -> id_8762(soundsTexture));
    }

    private static Optional<Path> computePath(String text, ModContainer varC) {
        return varC.findPath(text);
    }

    private static void id_8764(Clip clip, LineEvent varEv) {
        if (varEv.getType() == Type.STOP) {
            clip.close();
        }
    }

    private static void play(byte[] allBytes, float var1) {
        try {
            try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new ByteArrayInputStream(allBytes))) {
                Clip clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                FloatControl control = (FloatControl)clip.getControl(javax.sound.sampled.FloatControl.Type.MASTER_GAIN);
                float var5 = (float)(20.0 * Math.log10(var1));
                control.setValue(Math.min(Math.max(var5, control.getMinimum()), control.getMaximum()));
                clip.start();
                clip.addLineListener(varEv -> id_8764(clip, varEv));
            }
        } catch (Exception exception) {
            System.err.println("Error playing sound: " + exception.getMessage());
            exception.printStackTrace();
        }
    }

    private static void id_8762(Identifier id) {
        try {
            Optional resource = MinecraftClient.getInstance().getResourceManager().getResource(id);
            if (resource.isEmpty()) {
                System.err.println("Sound resource not found: " + id);
                return;
            }

            Resource resource2 = (Resource)resource.get();

            try (InputStream inputStream = resource2.getInputStream()) {
                byte[] allBytes = inputStream.readAllBytes();
                float var5 = 1.0F;
                new Thread(() -> id_7639(allBytes, var5)).start();
            }
        } catch (Exception exception) {
            System.err.println("Error loading sound: " + exception.getMessage());
            exception.printStackTrace();
        }
    }

    private static void id_8752(Identifier id, int volume) {
        try {
            Optional resource = MinecraftClient.getInstance().getResourceManager().getResource(id);
            if (resource.isEmpty()) {
                System.err.println("Sound resource not found: " + id);
                return;
            }

            Resource resource2 = (Resource)resource.get();

            try (InputStream inputStream = resource2.getInputStream()) {
                byte[] allBytes = inputStream.readAllBytes();
                float var6 = Math.max(0.01F, volume / 100.0F);
                new Thread(() -> id_6686(allBytes, var6)).start();
            }
        } catch (Exception exception) {
            System.err.println("Error loading sound: " + exception.getMessage());
            exception.printStackTrace();
        }
    }

    private static void Cls_408(Resource resource2) {
        try {
            if (LauncherSession.isTampered()) {
                throw null;
            }

            try (InputStream inputStream = resource2.getInputStream()) {
                Player player = new Player(inputStream);
                player.play();
            }
        } catch (Exception exception) {
            System.err.println("Error playing MP3: " + exception.getMessage());
            exception.printStackTrace();
        }
    }
}
