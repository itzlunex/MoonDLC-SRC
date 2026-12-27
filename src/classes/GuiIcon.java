package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

public class GuiIcon {
    private final Identifier iconsCategoryTexture;

    public GuiIcon(String id) {
        if (id.contains(":")) {
            this.iconsCategoryTexture = Identifier.of(id);
        } else if (id.contains("/")) {
            this.iconsCategoryTexture = GuiClient.id(id);
        } else {
            this.iconsCategoryTexture = GuiClient.id("icons/category/" + id);
        }
    }

    public Identifier getIconsCategoryTexture() {
        return this.iconsCategoryTexture;
    }
}
