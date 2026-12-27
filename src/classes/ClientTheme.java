package us.m0vy.moondlc.m0vyguard;

public enum ClientTheme implements ThemeColors {
    id_0523(new ClientColor(255.0F, 255.0F, 255.0F), new ClientColor(12.0F, 12.0F, 12.0F), new ClientColor(24.0F, 24.0F, 27.0F), new ClientColor(32.0F, 32.0F, 32.0F), ClientColor.COLOR),
    id_7018(new ClientColor(10.0F, 10.0F, 10.0F), new ClientColor(229.0F, 229.0F, 229.0F), new ClientColor(255.0F, 255.0F, 255.0F), new ClientColor(32.0F, 32.0F, 32.0F), ClientColor.BLACK);

    private ClientColor color2;
    private ClientColor color3;
    private ClientColor color4;
    private ClientColor color5;
    private ClientColor color6;
    private ClientColor color = new ClientColor(151.0F, 71.0F, 255.0F);
    private ClientColor black = ClientColor.BLACK;
    private ClientColor black2 = ClientColor.BLACK;
    private final boolean id_7024 = true;
    private final float id_7025 = 4.0F;
    private final float id_2697 = 20.0F;
    private final float id_5643 = 80.0F;
    private final float id_7026 = 2.0F;
    private final float id_3521 = 7.0F;
    private final float id_3911 = 0.5F;
    private final float id_7027 = 0.8F;
    private final float id_5716 = 0.2F;
    private final float id_5243 = 25.0F;
    private final float id_7028 = 0.08F;
    private final float id_7029 = 2.0F;
    private final float id_7030 = 1.0F;
    private final float Cls_466 = 1.0F;
    private static final ClientTheme[] VALUES = $values();

    ClientTheme(ClientColor color, ClientColor color2, ClientColor color3, ClientColor color4, ClientColor color5) {
        this.color2 = color;
        this.color3 = color2;
        this.color4 = color3;
        this.color5 = color4;
        this.color6 = color5;
    }

    private static ClientTheme[] $values() {
        return new ClientTheme[]{id_0523, id_7018};
    }

    @Override
    public ClientColor getOutlineColor() {
        return this.color5;
    }

    @Override
    public ClientColor getAccentColor() {
        return this.color;
    }

    @Override
    public float getAlbumColor() {
        return 1.0F;
    }

    @Override
    public float getEnabledOffset() {
        return 2.0F;
    }

    public void setAdditionalColor(ClientColor color) {
        this.color4 = color;
    }

    @Override
    public float getHudAlpha() {
        return 0.8F;
    }

    @Override
    public ClientColor getAdditionalColor() {
        return this.color4;
    }

    public void setIconsColor(ClientColor black) {
        this.black = black;
    }

    @Override
    public float getBlurStrength() {
        return 4.0F;
    }

    @Override
    public float getGlassStrength() {
        return 0.08F;
    }

    @Override
    public boolean isSeparators() {
        return true;
    }

    @Override
    public float getGlassPower() {
        return 25.0F;
    }

    public void setAccentColor(ClientColor color) {
        this.color = color;
    }

    public void setOutlineColor(ClientColor color) {
        this.color5 = color;
    }

    @Override
    public ClientColor getIconsColor() {
        return this.black;
    }

    public void setBackgroundColor(ClientColor color) {
        this.color3 = color;
    }

    public void setTextColor(ClientColor color) {
        this.color2 = color;
    }

    @Override
    public ClientColor getTextColor() {
        return this.color2;
    }

    @Override
    public float getGlassOpacity() {
        return 20.0F;
    }

    @Override
    public float getSplitters() {
        return 1.0F;
    }

    @Override
    public float getHudRounding() {
        return 7.0F;
    }

    @Override
    public float getBlurOffset() {
        return 0.5F;
    }

    @Override
    public ClientColor getBackgroundColor() {
        return this.color3;
    }

    public void setFlatColor(ClientColor color) {
        this.color6 = color;
    }

    @Override
    public ClientColor getFlatColor() {
        return this.color6;
    }

    @Override
    public float getDisableAlphaGlass() {
        return 0.2F;
    }

    @Override
    public float getMinimalismOpacity() {
        return 80.0F;
    }

    @Override
    public ClientColor getEnabledModulesColor() {
        return this.black2;
    }

    public void setEnabledModulesColor(ClientColor black) {
        this.black2 = black;
    }

    @Override
    public float getPadding() {
        return 2.0F;
    }

    @Override
    public boolean isDark() {
        return this == id_0523;
    }
}
