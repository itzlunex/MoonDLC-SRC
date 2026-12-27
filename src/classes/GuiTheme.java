package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.math.MatrixStack;

public class GuiTheme {
    private GuiAnimation guiAnimation = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);
    private GuiAnimation guiAnimation2 = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);
    private float Cls_157;
    private float id_3747;
    private String name;
    private int rgb;
    private int rgb2;
    private int rgb3;
    private int rgb22;

    public String getName() {
        return this.name;
    }

    public GuiTheme(String name, int rgb, int rgb2) {
        this.name = name;
        this.rgb = rgb;
        this.rgb2 = rgb2;
        this.rgb3 = this.rgb;
        this.rgb22 = this.rgb2;
    }

    public void setRgb2(int rgb2) {
        this.rgb2 = rgb2;
    }

    public void setGuiAnimation2(GuiAnimation guiAnimation) {
        this.guiAnimation2 = guiAnimation;
    }

    public GuiAnimation getGuiAnimation() {
        return this.guiAnimation;
    }

    public void startTransition(int rgb, int rgb2) {
        this.rgb3 = rgb;
        this.rgb22 = rgb2;
        this.guiAnimation = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);
    }

    public GuiColor getColor() {
        float progress = this.guiAnimation.getCategoryIndex();
        return GuiColorUtil.interpolate(new GuiColor(this.rgb3), new GuiColor(this.rgb), progress);
    }

    public int id_7307() {
        int var2 = 1;
        var2 = var2 * 59 + Float.floatToIntBits(this.id_7308());
        var2 = var2 * 59 + Float.floatToIntBits(this.id_7309());
        var2 = var2 * 59 + this.getRgb();
        var2 = var2 * 59 + this.getRgb2();
        var2 = var2 * 59 + this.getRgb3();
        var2 = var2 * 59 + this.getRgb22();
        GuiAnimation guiAnimation = this.getGuiAnimation();
        var2 = var2 * 59 + (guiAnimation == null ? 43 : guiAnimation.hashCode());
        GuiAnimation guiAnimation2 = this.getGuiAnimation2();
        var2 = var2 * 59 + (guiAnimation2 == null ? 43 : guiAnimation2.hashCode());
        String name = this.getName();
        return var2 * 59 + (name == null ? 43 : name.hashCode());
    }

    public boolean id_7311(Object object) {
        if (object == this) {
            return true;
        } else if (!(object instanceof GuiTheme guiTheme)) {
            return false;
        } else {
            if (!guiTheme.id_3996(this)) {
                return false;
            }

            if (Float.compare(this.id_7308(), guiTheme.id_7308()) != 0) {
                return false;
            }

            if (Float.compare(this.id_7309(), guiTheme.id_7309()) != 0) {
                return false;
            }

            if (this.getRgb() != guiTheme.getRgb()) {
                return false;
            }

            if (this.getRgb2() != guiTheme.getRgb2()) {
                return false;
            }

            if (this.getRgb3() != guiTheme.getRgb3()) {
                return false;
            }

            if (this.getRgb22() != guiTheme.getRgb22()) {
                return false;
            }

            GuiAnimation guiAnimation = this.getGuiAnimation();
            GuiAnimation guiAnimation2 = guiTheme.getGuiAnimation();
            if (guiAnimation == null) {
                if (guiAnimation2 != null) {
                    return false;
                }
            } else if (!guiAnimation.equals(guiAnimation2)) {
                return false;
            }

            GuiAnimation guiAnimation22 = this.getGuiAnimation2();
            GuiAnimation guiAnimation23 = guiTheme.getGuiAnimation2();
            if (guiAnimation22 == null ? guiAnimation23 == null : guiAnimation22.equals(guiAnimation23)) {
                String name = this.getName();
                String name2 = guiTheme.getName();
                if (name == null) {
                    if (name2 != null) {
                        return false;
                    }
                } else if (!name.equals(name2)) {
                    return false;
                }

                return true;
            } else {
                return false;
            }
        }
    }

    public GuiColor id_1648() {
        float progress = this.guiAnimation.getCategoryIndex();
        return GuiColorUtil.interpolate(new GuiColor(this.rgb22), new GuiColor(this.rgb2), progress);
    }

    public int getRgb3() {
        return this.rgb3;
    }

    public GuiColor id_7312() {
        float progress = this.guiAnimation.getCategoryIndex();
        return GuiColorUtil.interpolate(new GuiColor(this.rgb3), new GuiColor(this.rgb), progress);
    }

    public GuiColor id_7313() {
        float progress = this.guiAnimation.getCategoryIndex();
        return GuiColorUtil.interpolate(new GuiColor(this.rgb3), new GuiColor(this.rgb), progress);
    }

    public void addQuad(MatrixStack matrices, double alpha) {
        GuiRenderUtil.addQuad(
            matrices,
            this.Cls_157 - 34.0F,
            this.id_3747 + 2.5F,
            27.0F,
            10.0F,
            GuiBorderRadius.all(2.0F),
            new GuiColor(this.rgb).createColor((int)alpha).computeColor(0.4F + this.guiAnimation2.getCategoryIndex() * 0.7F),
            new GuiColor(this.rgb).createColor((int)alpha).computeColor(0.4F + this.guiAnimation2.getCategoryIndex() * 0.7F),
            new GuiColor(this.rgb2).createColor((int)alpha).computeColor(0.4F + this.guiAnimation2.getCategoryIndex() * 0.7F),
            new GuiColor(this.rgb2).createColor((int)alpha).computeColor(0.4F + this.guiAnimation2.getCategoryIndex() * 0.7F)
        );
    }

    public void id_7315(float var1) {
        this.id_3747 = var1;
    }

    public void setRgb3(int rgb) {
        this.rgb3 = rgb;
    }

    public void setGuiAnimation(GuiAnimation guiAnimation) {
        this.guiAnimation = guiAnimation;
    }

    public float id_7309() {
        return this.id_3747;
    }

    public GuiAnimation getGuiAnimation2() {
        return this.guiAnimation2;
    }

    public GuiColor id_7318() {
        float progress = this.guiAnimation.getCategoryIndex();
        return GuiColorUtil.interpolate(new GuiColor(this.rgb3), new GuiColor(this.rgb), progress);
    }

    public int getRgb() {
        return this.rgb;
    }

    public String id_7319() {
        String guiAnimation = String.valueOf(this.getGuiAnimation());
        return "Theme(animation="
            + guiAnimation
            + ", checkAnimation="
            + this.getGuiAnimation2()
            + ", x="
            + this.id_7308()
            + ", y="
            + this.id_7309()
            + ", name="
            + this.getName()
            + ", color1="
            + this.getRgb()
            + ", color2="
            + this.getRgb2()
            + ", fromColor1="
            + this.getRgb3()
            + ", fromColor2="
            + this.getRgb22()
            + ")";
    }

    public GuiColor createColor() {
        return new GuiColor(32, 255, 32, 255);
    }

    public void setRgb(int rgb) {
        this.rgb = rgb;
    }

    public GuiColor id_3180() {
        float progress = this.guiAnimation.getCategoryIndex();
        return GuiColorUtil.interpolate(new GuiColor(this.rgb3), new GuiColor(this.rgb), progress);
    }

    public GuiColor id_7207() {
        float progress = this.guiAnimation.getCategoryIndex();
        return GuiColorUtil.interpolate(new GuiColor(this.rgb3), new GuiColor(this.rgb), progress);
    }

    public void setRgb22(int rgb22) {
        this.rgb22 = rgb22;
    }

    public float id_7308() {
        return this.Cls_157;
    }

    public void id_3754(float var1) {
        this.Cls_157 = var1;
    }

    public int getRgb2() {
        return this.rgb2;
    }

    protected boolean id_3996(Object object) {
        return object instanceof GuiTheme;
    }

    public GuiColor Cls_140() {
        float progress = this.guiAnimation.getCategoryIndex();
        return GuiColorUtil.interpolate(new GuiColor(this.rgb3), new GuiColor(this.rgb), progress);
    }

    public void setName(String name) {
        this.name = name;
    }

    public GuiColor id_3366() {
        float progress = this.guiAnimation.getCategoryIndex();
        return GuiColorUtil.interpolate(new GuiColor(this.rgb3), new GuiColor(this.rgb), progress);
    }

    public int getRgb22() {
        return this.rgb22;
    }
}
