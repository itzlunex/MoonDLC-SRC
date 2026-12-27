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

public class Cls_586 {
    public static final Gson id_4952 = new GsonBuilder().setPrettyPrinting().create();
    public static final File id_2782 = new File("moondlc/configs");
    public static final String id_5135 = "dlc";
    private final List<Cls_141> id_8363 = new ArrayList<>();

    public Cls_586() {
        try {
            if (!id_2782.exists()) {
                Files.createDirectories(Path.of(id_2782.toURI()));
            }
        } catch (IOException var2) {
            System.err.println("Error creating directory: " + var2.getMessage());
        }

        this.id_9305();
    }

    public void id_9305() {
        this.id_8363.add(new Cls_242());
    }

    private static boolean id_7574(String var0, Cls_141 var1) {
        return var1.id_2785().name().equalsIgnoreCase(var0);
    }

    public Cls_141 id_9308(String var1) {
        Cls_141 var2 = null;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var2 = this.id_8363.stream().filter(c -> id_7574(var1, c)).findFirst().orElse(null);
        return var2;
    }

    public void id_9309(Cls_141 var1) {
        try {
            if (var1.id_2786().exists()) {
                var1.id_1431();
            }
        } catch (Exception var5) {
            id_9310(System.err, "Error reading file: " + var5.getMessage());
        }
    }

    public List id_9311() {
        return this.id_8363;
    }

    private static void id_9310(PrintStream var0, String var1) {
        var0.println(var1);
    }

    private static void id_9312(PrintStream var0, String var1) {
        var0.println(var1);
    }

    public void id_5940(Cls_141 var1) {
        try {
            if (!id_9313(id_7542(var1))) {
                var1.id_2786().createNewFile();
            }

            var1.id_2787();
        } catch (IOException var5) {
            id_9312(System.err, "Error saving file: " + var5.getMessage());
        }
    }

    public void id_9314() {
        for (Cls_141 var2 : this.id_8363) {
            id_9315(this, var2);
        }
    }

    public void id_9316() {
        if (!id_9317()) {
            Cls_834.id_0022();
            throw null;
        }

        for (Cls_141 var2 : this.id_8363) {
            this.id_5940(var2);
        }
    }

    public void id_9102(String var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_141 var2 = this.id_9308(var1);
        if (var2 != null) {
            id_9318(this, var2);
        }
    }

    public void id_2358(String var1) {
        Cls_141 var2 = this.id_9308(var1);
        if (var2 != null) {
            var2.id_2787();
        }
    }

    private static boolean id_9317() {
        return Cls_834.id_0021();
    }

    private static void id_9318(Cls_586 var0, Cls_141 var1) {
        var0.id_9309(var1);
    }

    private static File id_7542(Cls_141 var0) {
        return var0.id_2786();
    }

    private static boolean id_9313(File var0) {
        return var0.exists();
    }

    private static void id_9315(Cls_586 var0, Cls_141 var1) {
        var0.id_9309(var1);
    }

    private static String[] egzvaiyfg(String var0) {
        return var0.split("\u0002\u001d", -1);
    }
}
