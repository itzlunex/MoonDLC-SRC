package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;

public abstract class PresetTheme extends ColorTheme {
    public PresetTheme(String name) {
        super(name);
    }

    public abstract Color createColor();

    public abstract Color id_0432();

    public abstract Color id_0433();

    public abstract Color id_0434();

    public abstract Color id_0435();

    public abstract Color id_0436();

    public abstract Color Cls_136();

    public abstract Color id_0437();

    public abstract Color id_0438();

    public PresetTheme getPresetTheme() {
        for (NamedColor namedColor : (java.util.List<NamedColor>)this.getNamedColors()) {
            switch (namedColor.getName()) {
                case "Primary":
                    namedColor.setColor(this.id_0434());
                    break;
                case "Secondary":
                    namedColor.setColor(this.id_0438());
                    break;
                case "Blur":
                    namedColor.setColor(this.id_0435());
                    break;
                case "Widget blur":
                    namedColor.setColor(this.createColor());
                    break;
                case "Background blur":
                    namedColor.setColor(this.id_0437());
                    break;
                case "Text":
                    namedColor.setColor(this.id_0436());
                    break;
                case "Inactive text":
                    namedColor.setColor(this.id_0432());
                    break;
                case "Knob":
                    namedColor.setColor(this.Cls_136());
                    break;
                case "Inactive knob":
                    namedColor.setColor(this.id_0433());
            }
        }

        return this;
    }
}
