package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;

public class NamedColor {
    private final String text;
    private Color color;

    public String getName() {
        return this.text;
    }

    public NamedColor(String text, Color color) {
        this.text = text;
        this.color = color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return this.color;
    }
}
