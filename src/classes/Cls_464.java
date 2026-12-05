package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import us.movy.moondlc.Moondlc;

public class Cls_464 {
    private static Cls_464 id_5917 = new Cls_464();
    private final String id_7926;
    private final File id_2711;
    private final File id_6376;
    private static Charset id_4953;
    private static final int p2yeey441p = 538314062;
    private static final int hnj3f8g = -1649267616;

    public Cls_464(String var1) {
        this.id_7926 = var1;
        this.id_2711 = new File(var1);
        this.id_6376 = new File(this.id_2711, "last_selected");
        this.id_2020();
    }

    public Cls_464() {
        this(Cls_096.id_1943);
    }



    private void id_6177() {
        Cls_736[] var1 = new Cls_736[]{new Cls_736("MoonDLC"), new Cls_012().id_2961(), new Cls_287().id_2961(), new Cls_328().id_2961()};
        ArrayList var2 = new ArrayList();

        for (Cls_736 var6 : var1) {
            var2.add(new Cls_439(var6));
        }

        Cls_411.id_1619().id_1620().addAll(var2);
    }

    private static boolean id_5377(File var0, String var1) {
        return var1.toLowerCase().endsWith(".moon");
    }

    public Cls_736 id_2918(File var1) {
        if (var1 != null && var1.exists()) {
            Map<String, String> var2 = this.Cls_395(var1.toPath());
            String var3 = var2.getOrDefault("name", this.id_7927(var1.getName()));
            Cls_736 var4 = new Cls_736(var3);

            for (Cls_774 var6 : var4.id_1636()) {
                String var7 = var6.getName();
                if (var2.containsKey(var7)) {
                    try {
                        int var8 = Integer.parseInt((String)var2.get(var7));
                        var6.id_1637(new Color(var8, true));
                    } catch (NumberFormatException var9) {
                    }
                }
            }

            return var4;
        } else {
            return null;
        }
    }

    private void id_2020() {
        if (!this.id_2711.exists()) {
            this.id_2711.mkdirs();
            this.id_6177();
        }
    }

    public boolean id_3886(String var1) {
        if (var1 != null && !var1.isEmpty()) {
            this.id_2020();
            File[] var2 = this.id_2711.listFiles(Cls_464::id_5377);
            if (var2 == null) {
                return false;
            }

            for (File var6 : var2) {
                try {
                    String var7;
                    try (Stream<String> var8 = Files.lines(var6.toPath(), id_4953)) {
                        var7 = var8.findFirst().orElse("");
                    }

                    if (var7.startsWith("name=") && var1.equalsIgnoreCase(var7.substring(5).trim())) {
                        return Files.deleteIfExists(var6.toPath());
                    }
                } catch (IOException var13) {
                    Moondlc.id_0872.error("Failed to remove theme file '{}'", var6, var13);
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public Cls_736 id_5183() {
        if (!this.id_6376.exists()) {
            return null;
        }

        try {
            String var1 = Files.readString(this.id_6376.toPath(), id_4953).trim();
            if (var1.isEmpty()) {
                return null;
            }

            File var2 = new File(this.id_2711, var1 + ".moon");
            return var2.exists() ? this.id_2918(var2) : null;
        } catch (IOException var3) {
            var3.printStackTrace();
            return null;
        }
    }

    public void id_2502(Cls_736 var1) {
        if (var1 != null) {
            this.id_2020();

            try {
                Files.writeString(this.id_6376.toPath(), this.id_7928(var1.getName()), id_4953, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException var3) {
                var3.printStackTrace();
            }
        }
    }

    public String id_7928(String var1) {
        return var1 == null ? "theme" : var1.replaceAll("[\\\\/:*?\"<>|]", "_");
    }

    public String id_7929() {
        return this.id_7926;
    }

    public void Cls_460() {
        for (Cls_439 var2 : Cls_411.id_1619().id_1620()) {
            if (var2 != null && var2.id_1626() != null) {
                this.id_1643(var2.id_1626());
            }
        }
    }

    public void id_1643(Cls_736 var1) {
        if (var1 != null) {
            this.id_2020();
            Path var2 = this.id_2711.toPath().resolve(this.id_7928(var1.getName()) + ".moon");
            ArrayList var3 = new ArrayList();
            var3.add("name=" + var1.getName());

            for (Cls_774 var5 : var1.id_1636()) {
                var3.add(var5.getName() + "=" + var5.id_7930().getRGB());
            }

            try {
                Files.write(var2, var3, id_4953, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException var6) {
                var6.printStackTrace();
            }
        }
    }

    public void id_7049() {
        List var1 = Cls_411.id_1619().id_1620();
        var1.clear();
        this.id_2020();
        File[] var2 = this.id_2711.listFiles(Cls_464::id_7931);
        if (var2 != null && var2.length != 0) {
            Arrays.sort(var2, Comparator.comparing(File::getName, String.CASE_INSENSITIVE_ORDER));

            for (File var6 : var2) {
                Cls_736 var7 = this.id_2918(var6);
                if (var7 != null) {
                    var1.add(new Cls_439(var7));
                }
            }
        } else {
            this.id_6177();
        }
    }

    public Cls_736 id_7932(String var1) {
        if (var1 != null && !var1.isEmpty()) {
            File var2 = new File(this.id_2711, this.id_7928(var1) + ".moon");
            return var2.exists() ? this.id_2918(var2) : null;
        } else {
            return null;
        }
    }

    public File Cls_030() {
        return this.id_6376;
    }

    private String id_7927(String var1) {
        int var2 = var1.lastIndexOf(46);
        return var2 <= 0 ? var1 : var1.substring(0, var2);
    }

    public static Cls_464 id_1642() {
        return id_5917;
    }

    private Map Cls_395(Path var1) {
        HashMap var2 = new HashMap();

        try {
            for (String var5 : Files.readAllLines(var1, id_4953)) {
                String var6 = var5.trim();
                if (!var6.isEmpty() && !var6.startsWith("#")) {
                    int var7 = var6.indexOf(61);
                    if (var7 > 0) {
                        String var8 = var6.substring(0, var7);
                        String var9 = var6.substring(var7 + 1);
                        var2.put(var8, var9);
                    }
                }
            }
        } catch (IOException var10) {
            var10.printStackTrace();
        }

        return var2;
    }

    public File id_7933() {
        return this.id_2711;
    }

    private static String[] ci71cnxn(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite p9l1ubznirf7et(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ p2yeey441p ^ var1.hashCode() ^ var5 + hnj3f8g + var8 * 1059607779) + p2yeey441p) ^ hnj3f8g
                );
            }

            String[] var9 = ci71cnxn(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static boolean id_7931(File var0, String var1) {
        return var1.toLowerCase().endsWith(".moon");
    }
}
