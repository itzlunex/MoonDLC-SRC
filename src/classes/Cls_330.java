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

public abstract class Cls_330 {
    private List id_0751 = new ArrayList();
    private static final Gson id_0634 = new com.google.gson.GsonBuilder().setPrettyPrinting().create();

    public boolean id_5898(String var1) {
        boolean var2 = false;
        boolean var3 = false;

        var2 = this.id_0751.remove(var1);
        if (var2) {
            this.id_5899();
        }

        var3 = var2;
        return var3;
    }

    public abstract String Cls_223();

    public void id_3367(String var1) {
        if (var1 != null) {
            if (!var1.trim().isEmpty()) {
                if (!this.id_0751.contains(var1)) {
                    this.id_0751.add(var1);
                    this.id_5899();
                }
            }
        }
    }

    public void id_5899() {
        try {
            if (!Cls_834.id_0021()) {
                Cls_834.id_0022();
            }

            Files.createDirectories(Path.of(Cls_096.id_0913));

            try (FileWriter var1 = new FileWriter(this.id_5900().toFile())) {
                id_0634.toJson(this.id_0751, var1);
            }
        } catch (IOException var8) {
            throw new RuntimeException("Failed to save: " + this.id_5900(), var8);
        }
    }

    public void id_5901() {
        try {
            Files.createDirectories(Path.of(Cls_096.id_0913));
            File var1 = this.id_5900().toFile();
            if (!var1.exists()) {
                var1.createNewFile();
                this.id_5899();
                return;
            }

            FileReader var2 = new FileReader(var1);

            try {
                Type var3 = new Cls_794(this).getType();
                this.id_0751 = (List)id_0634.fromJson(var2, var3);
                if (this.id_0751 == null) {
                    this.id_0751 = new ArrayList();
                }
            } catch (Throwable var8) {
                try {
                    id_5902(var2);
                } catch (Throwable var7) {
                    id_5903(var8, var7);
                }

                throw var8;
            }

            var2.close();
        } catch (IOException var10) {
            this.id_0751 = new ArrayList();
        }
    }

    private Path id_5900() {
        return id_5904(Cls_096.id_0913, new String[]{this.Cls_223() + ".json"});
    }

    public List id_4068() {
        return new ArrayList(this.id_0751);
    }

    public void Cls_534() {
        if (Cls_834.id_0021()) {
            this.id_0751.clear();
            this.id_5899();
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    public int id_5907() {
        return this.id_0751.size();
    }

    private static Path id_5904(String var0, String[] var1) {
        return Path.of(var0, var1);
    }

    private static void Cls_686(Throwable var0, Throwable var1) {
        var0.addSuppressed(var1);
    }

    public boolean id_0150(String var1) {
        return this.id_0751.contains(var1);
    }

    private static void id_5903(Throwable var0, Throwable var1) {
        var0.addSuppressed(var1);
    }

    private static String[] id_5906(String var0) {
        return var0.split("\b\u001b", -1);
    }

    private static void id_5902(FileReader var0) {
        try { var0.close(); } catch (IOException ignored) {}
    }

    private static String[] ehmdu53yn8dxf(String var0) {
        return var0.split("\u0001\u0012", -1);
    }
}
