package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static final File FILE = new File("moondlc/configs");
    public static final String id_5135 = "dlc";
    private final List<ClientFile> clientFiles = new ArrayList<>();

    public FileManager() {
        try {
            if (!FILE.exists()) {
                Files.createDirectories(Path.of(FILE.toURI()));
            }
        } catch (IOException exception) {
            System.err.println("Error creating directory: " + exception.getMessage());
        }

        this.id_9305();
    }

    public void id_9305() {
        this.clientFiles.add(new ClientSettingsFile());
    }

    private static boolean id_7574(String text, ClientFile c) {
        return c.getAnnotation().name().equalsIgnoreCase(text);
    }

    public ClientFile computeClientFile(String text) {
        ClientFile first = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        first = this.clientFiles.stream().filter(c -> id_7574(text, c)).findFirst().orElse(null);
        return first;
    }

    public void load(ClientFile clientFile) {
        try {
            if (clientFile.getFile().exists()) {
                clientFile.load();
            }
        } catch (Exception exception) {
            System.err.println("Error reading file: " + exception.getMessage());
        }
    }

    public List getClientFiles() {
        return this.clientFiles;
    }

    public void id_5940(ClientFile clientFile) {
        try {
            if (!clientFile.getFile().exists()) {
                clientFile.getFile().createNewFile();
            }

            clientFile.save();
        } catch (IOException exception) {
            System.err.println("Error saving file: " + exception.getMessage());
        }
    }

    public void id_9314() {
        for (ClientFile clientFile : this.clientFiles) {
            this.load(clientFile);
        }
    }

    public void id_9316() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        for (ClientFile clientFile : this.clientFiles) {
            this.id_5940(clientFile);
        }
    }

    public void id_9102(String text) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        ClientFile clientFile = this.computeClientFile(text);
        if (clientFile != null) {
            this.load(clientFile);
        }
    }

    public void save(String text) {
        ClientFile clientFile = this.computeClientFile(text);
        if (clientFile != null) {
            clientFile.save();
        }
    }
}
