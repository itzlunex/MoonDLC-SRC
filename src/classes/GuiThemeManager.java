package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;

public class GuiThemeManager extends AbstractGuiElement {
    private static final GuiThemeManager GUI_THEME_MANAGER = new GuiThemeManager();
    private final List<GuiThemeCard> guiThemeCards = new ArrayList<>();
    private final List list = new ArrayList();
    private final ColorTheme moondlcTheme = new ColorTheme("Moondlc");
    private ColorTheme moondlcTheme2 = this.moondlcTheme;
    protected ColorTheme colorTheme;
    private final String id_2634 = "Create custom theme...";
    private String id_2161 = "";
    private boolean id_7037;
    private GuiRectangle guiRectangle = new GuiRectangle(-1.0F, -1.0F, -1.0F);
    private final TimedAnimation timedAnimation = new TimedAnimation();
    private boolean Cls_397;
    private float id_7039;

    public GuiThemeManager() {
        this.id_6332(this.scaled(95.0F));
        this.id_5259(this.scaled(150.0F));
        DragHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler<DragHandlers>(-1, this::id_7040));
    }

    public static GuiThemeManager getInstance() {
        return GUI_THEME_MANAGER;
    }

    public TimedAnimation getTimedAnimation() {
        return this.timedAnimation;
    }

    public GuiRectangle getGuiRectangle() {
        return this.guiRectangle;
    }

    public String id_7043() {
        return "Create custom theme...";
    }

    public void id_7044(float var1) {
        this.id_7039 = var1;
    }

    public boolean Cls_728() {
        return this.id_7037;
    }

    public boolean id_7045() {
        return this.Cls_397;
    }

    public ColorTheme getMoondlcTheme2() {
        return this.moondlcTheme2;
    }

    private int id_7046() {
        return (int)(this.timedAnimation.getValue() * this.id_7039 * 255.0);
    }

    public ColorTheme getMoondlcTheme() {
        return this.moondlcTheme;
    }

    public List<GuiThemeCard> getGuiThemeCards() {
        return this.guiThemeCards;
    }

    private void id_7040(DragHandlers dragHandlers) {
        this.id_6332(this.scaled(95.0F));
    }

    public List getList() {
        return this.list;
    }

    public void load() {
        CustomThemeStorage.getInstance().load();
        ColorTheme colorTheme = CustomThemeStorage.getInstance().getColorTheme();
        String text = colorTheme == null ? this.moondlcTheme.getName() : colorTheme.getName();

        for (GuiThemeCard guiThemeCard : this.guiThemeCards) {
            if (guiThemeCard != null && guiThemeCard.getColorTheme() != null && guiThemeCard.getColorTheme().getName().equalsIgnoreCase(text)) {
                this.moondlcTheme2 = guiThemeCard.getColorTheme();
                return;
            }
        }

        this.moondlcTheme2 = colorTheme == null ? this.moondlcTheme : colorTheme;
        this.guiThemeCards.add(new GuiThemeCard(this.moondlcTheme2));
    }

    public String id_7050() {
        return this.id_2161;
    }

    public void id_7051() {
        this.id_7052();
    }

    public float id_7053() {
        return this.id_7039;
    }

    public void setMoondlcTheme2(ColorTheme moondlcTheme) {
        this.moondlcTheme2 = moondlcTheme;
    }

    private void id_7052() {
        CustomThemeStorage.getInstance().load();
    }

    public void save(boolean var1) {
        if (!var1) {
            CustomThemeStorage.getInstance().Cls_460();
        } else if (this.moondlcTheme2 != null) {
            CustomThemeStorage.getInstance().save(this.moondlcTheme2);
        }
    }

    public ColorTheme getColorTheme() {
        return this.colorTheme;
    }

    public void id_6322(boolean var1) {
        this.Cls_397 = var1;
    }
}
