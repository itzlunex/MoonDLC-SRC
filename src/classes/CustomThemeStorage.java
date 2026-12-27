package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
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

public class CustomThemeStorage {
    private static CustomThemeStorage customThemeStorage = new CustomThemeStorage();
    private final String text;
    private final File file;
    private final File file2;
    private static Charset utf8 = java.nio.charset.StandardCharsets.UTF_8;

    public CustomThemeStorage(String text) {
        this.text = text;
        this.file = new File(text);
        this.file2 = new File(this.file, "last_selected");
        this.ensureFolder();
    }

    public CustomThemeStorage() {
        this(ClientPaths.id_1943);
    }

    private void createDefaults() {
        ColorTheme[] colorThemes = new ColorTheme[]{new ColorTheme("MoonDLC"), new LavenderTheme().getPresetTheme(), new CandyLoveTheme().getPresetTheme(), new CrimsonTheme().getPresetTheme()};
        ArrayList list = new ArrayList();

        for (ColorTheme moondlcTheme : colorThemes) {
            list.add(new GuiThemeCard(moondlcTheme));
        }

        GuiThemeManager.getInstance().getGuiThemeCards().addAll(list);
    }

    private static boolean id_5377(File file, String text) {
        return text.toLowerCase().endsWith(".moon");
    }

    public ColorTheme computeColorTheme(File file) {
        if (file != null && file.exists()) {
            Map<String, String> map = this.Cls_395(file.toPath());
            String name2 = map.getOrDefault("name", this.id_7927(file.getName()));
            ColorTheme colorTheme = new ColorTheme(name2);

            for (NamedColor namedColor : colorTheme.getNamedColors()) {
                String name = namedColor.getName();
                if (map.containsKey(name)) {
                    try {
                        int var8 = Integer.parseInt((String)map.get(name));
                        namedColor.setColor(new Color(var8, true));
                    } catch (NumberFormatException exception) {
                    }
                }
            }

            return colorTheme;
        } else {
            return null;
        }
    }

    private void ensureFolder() {
        if (!this.file.exists()) {
            this.file.mkdirs();
            this.createDefaults();
        }
    }

    public boolean id_3886(String name) {
        if (name != null && !name.isEmpty()) {
            this.ensureFolder();
            File[] files = this.file.listFiles(CustomThemeStorage::id_5377);
            if (files == null) {
                return false;
            }

            for (File file : files) {
                try {
                    String first;
                    try (Stream<String> stream = Files.lines(file.toPath(), utf8)) {
                        first = stream.findFirst().orElse("");
                    }

                    if (first.startsWith("name=") && name.equalsIgnoreCase(first.substring(5).trim())) {
                        return Files.deleteIfExists(file.toPath());
                    }
                } catch (IOException exception) {
                    Moondlc.LOGGER.error("Failed to remove theme file '{}'", file, exception);
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public ColorTheme getColorTheme() {
        if (!this.file2.exists()) {
            return null;
        }

        try {
            String text = Files.readString(this.file2.toPath(), utf8).trim();
            if (text.isEmpty()) {
                return null;
            }

            File file = new File(this.file, text + ".moon");
            return file.exists() ? this.computeColorTheme(file) : null;
        } catch (IOException exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void save(ColorTheme moondlcTheme2) {
        if (moondlcTheme2 != null) {
            this.ensureFolder();

            try {
                Files.writeString(this.file2.toPath(), this.sanitizeName(moondlcTheme2.getName()), utf8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException exception) {
                exception.printStackTrace();
            }
        }
    }

    public String sanitizeName(String name) {
        return name == null ? "theme" : name.replaceAll("[\\\\/:*?\"<>|]", "_");
    }

    public String getText() {
        return this.text;
    }

    public void Cls_460() {
        for (GuiThemeCard guiThemeCard : GuiThemeManager.getInstance().getGuiThemeCards()) {
            if (guiThemeCard != null && guiThemeCard.getColorTheme() != null) {
                this.id_1643(guiThemeCard.getColorTheme());
            }
        }
    }

    public void id_1643(ColorTheme moondlcTheme) {
        if (moondlcTheme != null) {
            this.ensureFolder();
            Path path = this.file.toPath().resolve(this.sanitizeName(moondlcTheme.getName()) + ".moon");
            ArrayList list = new ArrayList();
            list.add("name=" + moondlcTheme.getName());

            for (NamedColor namedColor : moondlcTheme.getNamedColors()) {
                list.add(namedColor.getName() + "=" + namedColor.getColor().getRGB());
            }

            try {
                Files.write(path, list, utf8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException exception) {
                exception.printStackTrace();
            }
        }
    }

    public void load() {
        List guiThemeCards = GuiThemeManager.getInstance().getGuiThemeCards();
        guiThemeCards.clear();
        this.ensureFolder();
        File[] files = this.file.listFiles(CustomThemeStorage::id_7931);
        if (files != null && files.length != 0) {
            Arrays.sort(files, Comparator.comparing(File::getName, String.CASE_INSENSITIVE_ORDER));

            for (File file : files) {
                ColorTheme moondlcTheme = this.computeColorTheme(file);
                if (moondlcTheme != null) {
                    guiThemeCards.add(new GuiThemeCard(moondlcTheme));
                }
            }
        } else {
            this.createDefaults();
        }
    }

    public ColorTheme computeColorTheme(String name) {
        if (name != null && !name.isEmpty()) {
            File file = new File(this.file, this.sanitizeName(name) + ".moon");
            return file.exists() ? this.computeColorTheme(file) : null;
        } else {
            return null;
        }
    }

    public File getFile2() {
        return this.file2;
    }

    private String id_7927(String name) {
        int var2 = name.lastIndexOf(46);
        return var2 <= 0 ? name : name.substring(0, var2);
    }

    public static CustomThemeStorage getInstance() {
        return customThemeStorage;
    }

    private Map Cls_395(Path path) {
        HashMap map = new HashMap();

        try {
            for (String allLine : Files.readAllLines(path, utf8)) {
                String allLine2 = allLine.trim();
                if (!allLine2.isEmpty() && !allLine2.startsWith("#")) {
                    int var7 = allLine2.indexOf(61);
                    if (var7 > 0) {
                        String text = allLine2.substring(0, var7);
                        String text2 = allLine2.substring(var7 + 1);
                        map.put(text, text2);
                    }
                }
            }
        } catch (IOException exception) {
            exception.printStackTrace();
        }

        return map;
    }

    public File getFile() {
        return this.file;
    }

    private static boolean id_7931(File file, String text) {
        return text.toLowerCase().endsWith(".moon");
    }
}
