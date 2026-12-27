package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class GuiColorBase extends GuiComponent {
    private GuiColor defaultColor;
    private final DefaultColorSupplier defaultColorSupplier;

    public GuiColorBase(String text, GuiColor defaultColor, Supplier supplier) {
        this(text, defaultColor, supplier, () -> defaultColor);
    }

    public GuiColorBase(String name, DefaultColorSupplier defaultColorSupplier) {
        this(name, defaultColorSupplier.getDefaultColor(), defaultColorSupplier);
    }

    public GuiColorBase(String name, GuiColor defaultColor) {
        this(name, defaultColor, (DefaultColorSupplier)(() -> defaultColor));
    }

    public GuiColorBase(String name, GuiColor defaultColor, DefaultColorSupplier defaultColorSupplier) {
        super(name);
        if (defaultColor == null) {
            throw new RuntimeException(name + " color is null");
        }

        this.defaultColor = defaultColor;
        this.setDefaultColor(defaultColor);
        this.defaultColorSupplier = defaultColorSupplier;
    }

    public GuiColorBase(String name, GuiColor defaultColor, Supplier supplier, DefaultColorSupplier defaultColorSupplier) {
        this(name, defaultColor, defaultColorSupplier);
        this.setSupplier(supplier);
    }

    public void updateDefaultColor() {
        this.defaultColor = this.defaultColorSupplier.getDefaultColor();
    }

    public void updateDefaultColor(int rgb) {
        this.defaultColor = new GuiColor(rgb);
    }

    @Override
    public void addProperty(JsonObject json) {
        json.addProperty(String.valueOf(this.name), this.toArgb());
    }

    public void setDefaultColor(GuiColor defaultColor) {
        this.defaultColor = defaultColor;
    }

    public GuiColor computeColor(float var1) {
        return this.defaultColor.multiplyAlpha(var1);
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
        this.updateDefaultColor(json.get(String.valueOf(this.name)).getAsInt());
    }

    public void id_0558() {
    }

    public int toArgb() {
        return this.defaultColor.toArgb();
    }

    public GuiColor getDefaultColor() {
        return this.defaultColor;
    }
}
