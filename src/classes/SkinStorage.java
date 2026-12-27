package us.m0vy.moondlc.m0vyguard;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class SkinStorage {
    private static final SkinStorage SKIN_STORAGE = new SkinStorage();
    private final Path path = Paths.get(ClientPaths.FRIENDS_PATH, "last_skin");
    private final SkinReloadCooldown skinReloadCooldown = new SkinReloadCooldown();

    public static SkinStorage getInstance() {
        return SKIN_STORAGE;
    }

    public String load() {
        try {
            if (Files.exists(this.path)) {
                String text = Files.readString(this.path);
                boolean var2 = text.isEmpty();
                if (!var2) {
                    SkinCommand.id_0917 = true;
                }

                return var2 ? null : text;
            }
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        return null;
    }

    public void id_0918() {
        if (SkinCommand.id_0917 && this.skinReloadCooldown.id_0919(2000L)) {
            SkinCommand.supplier = SkinCommand.computeSupplier(this.load());
            this.skinReloadCooldown.id_0922();
        }
    }

    public void init() {
        try {
            if (!Files.exists(this.path.getParent())) {
                Files.createDirectories(this.path.getParent());
            }

            if (!Files.exists(this.path)) {
                Files.createFile(this.path);
                Files.writeString(this.path, "");
            }
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        this.load();
    }

    public void save(String arguments2) {
        try {
            if (arguments2 != null && !arguments2.trim().isEmpty()) {
                Files.writeString(this.path, arguments2.trim());
            } else {
                Files.writeString(this.path, "");
            }
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }
}
