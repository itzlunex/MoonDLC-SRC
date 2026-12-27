package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class ColorTheme {
    private final String name;
    private final List<NamedColor> namedColors = new ArrayList<>();

    public String getName() {
        return this.name;
    }

    public ColorTheme(String name) {
        this.name = name;
        this.namedColors.add(new NamedColor("Primary", new Color(190, 141, 255)));
        this.namedColors.add(new NamedColor("Secondary", new Color(168, 108, 255)));
        this.namedColors.add(new NamedColor("Blur", new Color(37, 33, 46)));
        this.namedColors.add(new NamedColor("Widget blur", new Color(23, 23, 32, 255)));
        this.namedColors.add(new NamedColor("Background blur", new Color(35, 29, 47, 255)));
        this.namedColors.add(new NamedColor("Text", new Color(231, 217, 255, 255)));
        this.namedColors.add(new NamedColor("Inactive text", new Color(152, 152, 152)));
        this.namedColors.add(new NamedColor("Knob", new Color(181, 151, 252)));
        this.namedColors.add(new NamedColor("Inactive knob", new Color(255, 255, 255)));
        this.namedColors.add(new NamedColor("Positive", new Color(130, 255, 130)));
        this.namedColors.add(new NamedColor("Middle", new Color(255, 200, 95)));
        this.namedColors.add(new NamedColor("Negative", new Color(255, 80, 80)));
    }

    public Color getColor() {
        return this.getColor("Widget blur");
    }

    public Color getColor(String name) {
        for (NamedColor namedColor : this.namedColors) {
            if (namedColor.getName().equalsIgnoreCase(name)) {
                return namedColor.getColor();
            }
        }

        return new Color(-1);
    }

    public Color id_4071() {
        return this.getColor("Inactive text");
    }

    public Color getSecondaryColor() {
        return this.getColor("Secondary");
    }

    public Color getPrimaryColor() {
        return this.getColor("Primary");
    }

    public List<NamedColor> getNamedColors() {
        return this.namedColors;
    }

    public Color id_4519() {
        return this.getColor("Blur");
    }

    public Color id_10731() {
        return this.getColor("Knob");
    }

    public Color id_4517() {
        return this.getColor("Middle");
    }

    public Color Cls_333() {
        return this.getColor("Negative");
    }

    public Color getTextColor() {
        return this.getColor("Text");
    }

    public Color id_4513() {
        return this.getColor("Inactive knob");
    }

    public Color id_4510() {
        return this.getColor("Background blur");
    }

    public Color id_4524() {
        return this.getColor("Positive");
    }
}
