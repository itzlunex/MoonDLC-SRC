package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import us.movy.moondlc.Moondlc;

public class GuiThemeProvider {
    private GuiTheme moonDLCTheme2;
    private final List<GuiTheme> guiThemes = new ArrayList<>();
    private final GuiTheme moonDLCTheme = new GuiTheme("MoonDLC", new Color(190, 141, 255).getRGB(), new Color(168, 108, 255).getRGB());
    private final GuiTheme darkTheme = new GuiTheme("Dark", new Color(40, 40, 40).getRGB(), new Color(20, 20, 20).getRGB());
    private final GuiTheme lightTheme = new GuiTheme("Light", new Color(240, 240, 240).getRGB(), new Color(200, 200, 200).getRGB());

    public GuiThemeProvider() {
        this.guiThemes.add(this.moonDLCTheme);
        this.guiThemes.add(this.darkTheme);
        this.guiThemes.add(this.lightTheme);
        this.moonDLCTheme2 = this.moonDLCTheme;

        try {
            if (GuiThemeManager.getInstance().getGuiThemeCards().isEmpty()) {
                GuiThemeManager.getInstance().load();
            }

            this.reloadThemes();
        } catch (RuntimeException exception) {
            Moondlc.LOGGER.error("Failed to initialize ClickGUI themes", exception);
        }
    }

    public List<GuiTheme> getGuiThemes() {
        for (GuiTheme guiTheme : this.guiThemes) {
            guiTheme.getGuiAnimation2().animate(guiTheme == this.moonDLCTheme2);
        }

        return new ArrayList(this.guiThemes);
    }

    public void reloadThemes() {
        ArrayList list = new ArrayList();
        list.add(this.moonDLCTheme);
        list.add(this.darkTheme);
        list.add(this.lightTheme);

        try {
            for (GuiThemeCard guiThemeCard : GuiThemeManager.getInstance().getGuiThemeCards()) {
                if (guiThemeCard != null && guiThemeCard.getColorTheme() != null) {
                    String name = guiThemeCard.getColorTheme().getName();
                    if (!name.equalsIgnoreCase("MoonDLC")
                        && !name.equalsIgnoreCase("Dark")
                        && !name.equalsIgnoreCase("Light")
                        && !name.equalsIgnoreCase("Moondlc")) {
                        int rgb = guiThemeCard.getColorTheme().getPrimaryColor().getRGB();
                        int rgb2 = guiThemeCard.getColorTheme().getSecondaryColor().getRGB();
                        GuiTheme guiTheme = findGuiTheme(this.guiThemes, name);
                        if (guiTheme == null) {
                            guiTheme = new GuiTheme(name, rgb, rgb2);
                        } else if (guiTheme.getRgb() != rgb || guiTheme.getRgb2() != rgb2) {
                            guiTheme.startTransition(guiTheme.getRgb(), guiTheme.getRgb2());
                            guiTheme.setRgb(rgb);
                            guiTheme.setRgb2(rgb2);
                        }

                        if (findGuiTheme(list, name) == null) {
                            list.add(guiTheme);
                        }
                    }
                }
            }
        } catch (RuntimeException exception) {
            Moondlc.LOGGER.error("Failed to refresh ClickGUI themes", exception);
        }

        String name = this.moonDLCTheme2 == null ? null : this.moonDLCTheme2.getName();
        this.guiThemes.clear();
        this.guiThemes.addAll(list);
        GuiTheme guiTheme = findGuiTheme(this.guiThemes, name);
        this.moonDLCTheme2 = guiTheme == null ? this.moonDLCTheme : guiTheme;
    }

    private static GuiTheme findGuiTheme(List<GuiTheme> guiThemes, String name) {
        if (name == null) {
            return null;
        }

        for (GuiTheme guiTheme : guiThemes) {
            if (guiTheme != null && guiTheme.getName().equalsIgnoreCase(name)) {
                return guiTheme;
            }
        }

        return null;
    }

    private static ColorTheme findColorTheme(GuiTheme moonDLCTheme) {
        ColorTheme colorTheme = new ColorTheme(moonDLCTheme.getName());

        for (NamedColor namedColor : (List<NamedColor>)colorTheme.getNamedColors()) {
            if (namedColor.getName().equalsIgnoreCase("Primary")) {
                namedColor.setColor(new Color(moonDLCTheme.getRgb(), true));
            } else if (namedColor.getName().equalsIgnoreCase("Secondary")) {
                namedColor.setColor(new Color(moonDLCTheme.getRgb2(), true));
            }
        }

        return colorTheme;
    }

    public GuiTheme getGuiTheme() {
        try {
            ColorTheme moondlcTheme2 = GuiThemeManager.getInstance().getMoondlcTheme2();
            if (moondlcTheme2 != null && (this.moonDLCTheme2 == null || !this.moonDLCTheme2.getName().equalsIgnoreCase(moondlcTheme2.getName()))) {
                GuiTheme guiTheme = findGuiTheme(this.guiThemes, moondlcTheme2.getName());
                if (guiTheme != null) {
                    this.moonDLCTheme2 = guiTheme;
                } else {
                    int rgb = moondlcTheme2.getPrimaryColor().getRGB();
                    int rgb2 = moondlcTheme2.getSecondaryColor().getRGB();
                    guiTheme = new GuiTheme(moondlcTheme2.getName(), rgb, rgb2);
                    this.guiThemes.add(guiTheme);
                    this.moonDLCTheme2 = guiTheme;
                }
            }
        } catch (RuntimeException exception) {
            Moondlc.LOGGER.error("Failed to synchronize the selected ClickGUI theme", exception);
        }

        if (this.moonDLCTheme2 == null) {
            this.moonDLCTheme2 = this.moonDLCTheme;
        }

        this.moonDLCTheme2.getGuiAnimation().computeCategoryIndex(1.0F);
        return this.moonDLCTheme2;
    }

    public void selectTheme(GuiTheme moonDLCTheme) {
        if (moonDLCTheme != null) {
            GuiTheme guiTheme = this.getGuiTheme();
            moonDLCTheme.startTransition(guiTheme.getRgb(), guiTheme.getRgb2());
            this.moonDLCTheme2 = moonDLCTheme;

            try {
                ColorTheme moondlcTheme = null;

                for (GuiThemeCard guiThemeCard : GuiThemeManager.getInstance().getGuiThemeCards()) {
                    if (guiThemeCard != null && guiThemeCard.getColorTheme() != null && guiThemeCard.getColorTheme().getName().equalsIgnoreCase(moonDLCTheme.getName())) {
                        moondlcTheme = guiThemeCard.getColorTheme();
                        break;
                    }
                }

                if (moondlcTheme == null) {
                    moondlcTheme = findColorTheme(moonDLCTheme);
                    GuiThemeManager.getInstance().getGuiThemeCards().add(new GuiThemeCard(moondlcTheme));
                    CustomThemeStorage.getInstance().id_1643(moondlcTheme);
                }

                GuiThemeManager.getInstance().setMoondlcTheme2(moondlcTheme);
                GuiThemeManager.getInstance().save(true);
            } catch (RuntimeException exception) {
                Moondlc.LOGGER.error("Failed to persist selected theme '{}'", moonDLCTheme.getName(), exception);
            }
        }
    }

    public GuiColor computeColor(int var1) {
        GuiTheme guiTheme = this.getGuiTheme();
        return guiTheme == null ? new GuiColor(255, 255, 255, 255) : GuiColorUtil.id_1647(3, var1, guiTheme.Cls_140(), guiTheme.id_1648());
    }

    public GuiTheme getMoonDLCTheme() {
        return this.moonDLCTheme;
    }
}
