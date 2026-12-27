package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public abstract class GuiComponent {
    protected final String name;
    private final GuiAnimation guiAnimation = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);
    protected Supplier supplier;

    public String getName() {
        return this.name;
    }

    public GuiComponent(String name) {
        this.name = name;
        this.setSupplier(GuiComponent::id_4400);
    }

    public GuiAnimation getGuiAnimation() {
        return this.guiAnimation;
    }

    public abstract void addProperty(JsonObject json);

    public abstract void updateDefaultColor(JsonObject json);

    public boolean isSupplier() {
        return (Boolean)this.supplier.get();
    }

    public Supplier getSupplier() {
        return this.supplier;
    }

    private static Boolean id_4400() {
        return true;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}
