package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class StringListStorage {
    private List list = new ArrayList();
    private static final Gson GSON = new com.google.gson.GsonBuilder().setPrettyPrinting().create();

    public boolean remove(String arguments2) {
        boolean var2 = false;
        boolean var3 = false;

        var2 = this.list.remove(arguments2);
        if (var2) {
            this.save();
        }

        var3 = var2;
        return var3;
    }

    public abstract String Cls_223();

    public void add(String arguments2) {
        if (arguments2 != null) {
            if (!arguments2.trim().isEmpty()) {
                if (!this.list.contains(arguments2)) {
                    this.list.add(arguments2);
                    this.save();
                }
            }
        }
    }

    public void save() {
        try {
            if (!LauncherSession.isVerified()) {
                LauncherSession.markUnverified();
            }

            Files.createDirectories(Path.of(ClientPaths.FRIENDS_PATH));

            try (FileWriter fileWriter = new FileWriter(this.getPath().toFile())) {
                GSON.toJson(this.list, fileWriter);
            }
        } catch (IOException exception) {
            throw new RuntimeException("Failed to save: " + this.getPath(), exception);
        }
    }

    public void id_5901() {
        try {
            Files.createDirectories(Path.of(ClientPaths.FRIENDS_PATH));
            File file = this.getPath().toFile();
            if (!file.exists()) {
                file.createNewFile();
                this.save();
                return;
            }

            FileReader fileReader = new FileReader(file);

            try {
                Type type = new StringListType(this).getType();
                this.list = (List)GSON.fromJson(fileReader, type);
                if (this.list == null) {
                    this.list = new ArrayList();
                }
            } catch (Throwable throwable) {
                try {
                    id_5902(fileReader);
                } catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }

                throw throwable;
            }

            fileReader.close();
        } catch (IOException exception) {
            this.list = new ArrayList();
        }
    }

    private Path getPath() {
        return Path.of(ClientPaths.FRIENDS_PATH, new String[]{this.Cls_223() + ".json"});
    }

    public List createList() {
        return new ArrayList(this.list);
    }

    public void clear() {
        if (LauncherSession.isVerified()) {
            this.list.clear();
            this.save();
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public int getListCount() {
        return this.list.size();
    }

    public boolean contains(String arguments2) {
        return this.list.contains(arguments2);
    }

    private static void id_5902(FileReader fileReader) {
        try { fileReader.close(); } catch (IOException ignored) {}
    }
}
