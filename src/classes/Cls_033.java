package us.m0vy.moondlc.m0vyguard;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Cls_033 {
    private static final Cls_033 id_0911 = new Cls_033();
    private final Path id_0912 = Paths.get(Cls_096.id_0913, "last_skin");
    private final id_0914 Cls_594 = new id_0914();

    public static Cls_033 id_0915() {
        return id_0911;
    }

    public String id_0916() {
        try {
            if (Files.exists(this.id_0912)) {
                String var1 = Files.readString(this.id_0912);
                boolean var2 = var1.isEmpty();
                if (!var2) {
                    Cls_667.id_0917 = true;
                }

                return var2 ? null : var1;
            }
        } catch (IOException var3) {
            var3.printStackTrace();
        }

        return null;
    }

    public void id_0918() {
        if (Cls_667.id_0917 && this.Cls_594.id_0919(2000L)) {
            Cls_667.id_0920 = Cls_667.id_0921(this.id_0916());
            this.Cls_594.id_0922();
        }
    }

    public void id_0923() {
        try {
            if (!Files.exists(this.id_0912.getParent())) {
                Files.createDirectories(this.id_0912.getParent());
            }

            if (!Files.exists(this.id_0912)) {
                Files.createFile(this.id_0912);
                Files.writeString(this.id_0912, "");
            }
        } catch (IOException var2) {
            var2.printStackTrace();
        }

        this.id_0916();
    }

    public void id_0924(String var1) {
        try {
            if (var1 != null && !var1.trim().isEmpty()) {
                Files.writeString(this.id_0912, var1.trim());
            } else {
                Files.writeString(this.id_0912, "");
            }
        } catch (IOException var3) {
            var3.printStackTrace();
        }
    }

    private static String[] n981j5ch2mw9o(String var0) {
        return var0.split("\u0003\u0011", -1);
    }
}
