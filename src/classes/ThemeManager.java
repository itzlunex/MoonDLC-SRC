package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.Moondlc;

public class ThemeManager {
    public static final ClientColor[] COLORS = new ClientColor[0];
    private ClientColor color = null;
    private ClientTheme clientTheme = ClientTheme.id_0523;

    public ClientColor getFlatColor() {
        return this.getTheme().getFlatColor();
    }

    public ClientColor getEnabledModulesColor() {
        return this.getTheme().getEnabledModulesColor();
    }

    public ClientColor getOutlineColor() {
        return this.getTheme().getOutlineColor();
    }

    public void setTextColor(ClientColor color) {
        this.getTheme().setTextColor(color);
    }

    public void setBackgroundColor(ClientColor color) {
        this.getTheme().setBackgroundColor(color);
    }

    public ClientColor getColor() {
        return this.color;
    }

    public ClientColor getAdditionalColor() {
        return this.getTheme().getAdditionalColor();
    }

    public ClientColor getBackgroundColor() {
        return this.getTheme().getBackgroundColor();
    }

    public void updateColor(int var1) {
        if (var1 >= 0 && var1 < COLORS.length) {
            this.color = COLORS[var1];
        }
    }

    public void setColor(ClientColor color) {
        this.color = color;
    }

    public void updateClientTheme() {
        this.clientTheme = this.clientTheme == ClientTheme.id_0523 ? ClientTheme.id_7018 : ClientTheme.id_0523;
    }

    public ClientTheme getTheme() {
        return this.clientTheme;
    }

    public ClientColor getTextColor() {
        return this.getTheme().getTextColor();
    }

    public ClientColor id_8228() {
        ClientColor primaryAccentColor = ThemeSettings.getInstance().getPrimaryAccentColor();
        return primaryAccentColor != null ? primaryAccentColor : this.getTheme().getAccentColor();
    }

    public void updateColor() {
        this.color = null;
    }

    public ClientColor getIconsColor() {
        return this.getTheme().getIconsColor();
    }

    public void setAccentColor(ClientColor color) {
        this.getTheme().setAccentColor(color);
    }

    public void setClientTheme(ClientTheme clientTheme) {
        this.clientTheme = clientTheme;
    }

    public void setAdditionalColor(ClientColor color) {
        this.getTheme().setAdditionalColor(color);
    }

    public void id_8232() {
        try {
            Moondlc.getInstance().getFileManager().save("client");
        } catch (Exception exception) {
        }
    }
}
