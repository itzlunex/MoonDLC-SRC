package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

public class MenuButton extends MenuBounds {
    private final String text;
    private final float width2;
    private final String text2;
    private final Runnable action;
    private final MenuAnimation menuAnimation = new MenuAnimation(400L, 0.0F, MenuEasing.OVERSHOOT_STRONG);
    private final MenuAnimation menuAnimation2 = new MenuAnimation(200L, 0.0F, MenuEasing.EASE_IN_OUT);

    public MenuButton(String text, float width, String text2, Runnable action) {
        this.text = text;
        this.width2 = width;
        this.text2 = text2;
        this.action = action;
    }

    public void id_9855(double mouseX, double mouseY, int buttonIndex) {
        if (this.contains(mouseX, mouseY) && buttonIndex == 0 && this.menuAnimation.getValue() == 1.0F) {
            this.action.run();
        }
    }

    public MenuAnimation getMenuAnimation() {
        return this.menuAnimation;
    }

    public void render(MenuDrawContext context) {
        boolean open = this.contains(context.getMouseX(), context.getMouseY()) && this.menuAnimation.getValue() == 1.0F;
        this.menuAnimation2.animate(open);
        float menuAnimation = this.menuAnimation.getValue();
        float menuAnimation2 = this.menuAnimation2.getValue();
        float var5 = 0.38F * menuAnimation;
        float value = 20.0F;
        float value2 = 20.0F;
        float value3 = 30.0F;
        context.drawRoundedRect(this.x, this.y, this.width, this.height, MenuBorderRadius.all(6.0F), new MenuColor(value, value2, value3).createColor(255.0F * var5));
        float value4 = 255.0F * menuAnimation;
        float var10 = 10.0F;
        float y = this.y + (this.height - this.width2) / 2.0F;
        context.drawTexture(Identifier.of("moondlc", this.text), this.x + var10, y, this.width2, this.width2, MenuColor.color.createColor(value4));
        MenuSizedFont menuSizedFont = MenuFonts.mediumFont.createMenuSizedFont(12.0F);
        float x = this.x + var10 + this.width2 + 7.0F;
        float y2 = this.y + (this.height - menuSizedFont.getHeight()) / 2.0F - 1.0F;
        context.drawText(menuSizedFont, this.text2, x, y2, MenuColor.color.createColor(value4));
    }
}
