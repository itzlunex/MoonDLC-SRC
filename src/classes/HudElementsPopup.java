package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;

public final class HudElementsPopup implements ClientHolder {
    private static HudElementsPopup hudElementsPopup = new HudElementsPopup();
    private final List<HudElementRow> hudElementRows = new ArrayList<>();
    private final MenuAnimation menuAnimation = new MenuAnimation(300L, 0.0F, MenuEasing.OVERSHOOT_SOFT);
    private float mouseX2;
    private float mouseY2;
    private float mouseX;
    private float mouseY;
    private float width = 96.0F;
    private float height2;
    private float height;
    private float contentHeight;
    private float id_4881;
    private float id_6445;
    private boolean open;
    private boolean Cls_085 = true;
    private boolean id_4377;

    private HudElementsPopup() {
    }

    private void id_7538() {
        this.hudElementRows.clear();

        for (MultiSelectOption item : HUDModule.getInstance().widgets.getOptions()) {
            this.hudElementRows.add(new HudElementRow(this, item));
        }
    }

    private void id_8540(float mouseX, float mouseY) {
        boolean var3 = this.Cls_085 || !this.id_4377;
        this.id_7538();
        this.open = true;
        this.Cls_085 = false;
        this.id_4881 = 0.0F;
        this.id_6445 = 0.0F;
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        if (var3) {
            this.id_4377 = false;
        }

        this.layout();
    }

    private boolean isHovered(float mouseX, float mouseY, int var3) {
        if (var3 != 0 && var3 != 1) {
            return false;
        }

        float y = this.mouseY2 + 19.6F;
        if (!MouseSensitivityUtil.isHovered(mouseX, mouseY, this.mouseX2, y, this.width, this.height)) {
            return false;
        }

        for (HudElementRow hudElementRow : this.hudElementRows) {
            if (hudElementRow.id_2042(mouseX, mouseY)) {
                return true;
            }
        }

        return false;
    }

    private void layout() {
        this.width = this.id_8543();
        this.contentHeight = this.hudElementRows.size() * 11.0F;
        float var1 = 17.0F + this.contentHeight + 7.0F;
        float scaledWidth = mc.getWindow().getScaledWidth();
        float scaledHeight = mc.getWindow().getScaledHeight();
        float var4 = Math.max(57.0F, scaledHeight - 10.0F);
        this.height2 = Math.min(var1, var4);
        this.height = Math.max(11.0F, this.height2 - 17.0F - 7.0F);
        this.mouseX = MathHelper.clamp(this.mouseX, 5.0F, Math.max(5.0F, scaledWidth - this.width - 5.0F));
        this.mouseY = MathHelper.clamp(this.mouseY, 5.0F, Math.max(5.0F, scaledHeight - this.height2 - 5.0F));
        if (!this.id_4377) {
            this.mouseX2 = this.mouseX;
            this.mouseY2 = this.mouseY;
            this.id_4377 = true;
        } else {
            this.mouseX2 = this.mouseX2 + (this.mouseX - this.mouseX2) * 0.26F;
            this.mouseY2 = this.mouseY2 + (this.mouseY - this.mouseY2) * 0.26F;
            if (Math.abs(this.mouseX - this.mouseX2) < 0.08F) {
                this.mouseX2 = this.mouseX;
            }

            if (Math.abs(this.mouseY - this.mouseY2) < 0.08F) {
                this.mouseY2 = this.mouseY;
            }
        }
    }

    private void clampScroll() {
        float max = Math.max(0.0F, this.contentHeight - this.height);
        this.id_4881 = MathHelper.clamp(this.id_4881, 0.0F, max);
        this.id_6445 = MathHelper.clamp(this.id_6445, 0.0F, max);
    }

    private float getMouseY() {
        return (float)(mc.mouse.getY() / mc.getWindow().getScaleFactor());
    }

    private boolean isAvailable() {
        return mc.player != null && mc.world != null && mc.currentScreen instanceof ChatScreen && HUDModule.getInstance().isEnabled();
    }

    private float id_8543() {
        float var1 = Math.max(96.0F, 18.0F + Fonts.SF_MEDIUM_FONT.getWidth("HUD Elements", 6.5F));

        for (HudElementRow hudElementRow : this.hudElementRows) {
            float var4 = 6.0F + Fonts.SF_SEMIBOLD_FONT.getWidth(hudElementRow.item.getName(), 6.5F) + 6.0F + this.id_0968() + 6.0F;
            var1 = Math.max(var1, var4);
        }

        return Math.min(154.0F, var1);
    }

    private int id_8548(float var1) {
        return Math.max(0, Math.min(255, Math.round(var1)));
    }

    private String id_1804(String text, float var2) {
        if (Fonts.SF_SEMIBOLD_FONT.getWidth(text, 6.5F) <= var2) {
            return text;
        }

        String text2 = "...";
        float width = Fonts.SF_SEMIBOLD_FONT.getWidth(text2, 6.5F);
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            String text3 = "" + builder + text.charAt(i);
            if (Fonts.SF_SEMIBOLD_FONT.getWidth(text3, 6.5F) + width > var2) {
                break;
            }

            builder.append(text.charAt(i));
        }

        return builder + text2;
    }

    public boolean id_8549(int var1, int var2) {
        if (var2 != 1) {
            return false;
        }

        if (!this.isAvailable()) {
            this.close();
            return false;
        }

        float mouseX = this.getMouseX();
        float mouseY = this.getMouseY();
        if (!this.Cls_085 && this.open) {
            if (this.isMouseOver(mouseX, mouseY)) {
                return this.isHovered(mouseX, mouseY, var1) || var1 == 0 || var1 == 1;
            }

            if (var1 == 0) {
                this.close();
                return true;
            }
        }

        if (var1 == 1) {
            this.id_8540(mouseX, mouseY);
            return true;
        } else {
            return false;
        }
    }

    private void drawRoundedRect(MatrixStack matrices, float alpha) {
        if (!(this.contentHeight <= this.height + 0.5F)) {
            float height = Math.max(18.0F, this.height * (this.height / this.contentHeight));
            float var4 = Math.max(1.0F, this.contentHeight - this.height);
            float x = this.mouseX2 + this.width - 3.2F;
            float y = this.mouseY2 + 19.6F + (this.height - height) * (this.id_6445 / var4);
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, this.mouseY2 + 19.6F, 1.2F, this.height, 0.8F, new Color(255, 255, 255, this.id_8548(10.0F * alpha)));
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, 1.2F, height, 0.8F, MaskStack.getThemeColor(0.45F * alpha));
        }
    }

    private boolean isMouseOver(float mouseX, float mouseY) {
        return MouseSensitivityUtil.isInsideRounded(mouseX, mouseY, this.mouseX2, this.mouseY2, this.width, this.height2, 5.0F);
    }

    private float getMouseX() {
        return (float)(mc.mouse.getX() / mc.getWindow().getScaleFactor());
    }

    public boolean id_8550(double var1, double var3) {
        if (!this.Cls_085 && this.open && this.isAvailable() && this.isMouseOver(this.getMouseX(), this.getMouseY())) {
            this.id_4881 -= (float)var3 * 22.0F;
            this.clampScroll();
            return true;
        } else {
            return false;
        }
    }

    private float id_0968() {
        return 12.5F;
    }

    public static HudElementsPopup getInstance() {
        return hudElementsPopup;
    }

    public void render(MatrixStack matrices) {
        if (!this.Cls_085) {
            if (!this.isAvailable()) {
                this.close();
            }

            this.menuAnimation.animate(this.open);
            float value = this.menuAnimation.getValue();
            float alpha = MathHelper.clamp(value, 0.0F, 1.0F);
            if (!this.open && alpha <= 0.02F && this.menuAnimation.isFinished()) {
                this.Cls_085 = true;
                this.id_4377 = false;
                this.hudElementRows.clear();
            } else if (!(alpha <= 0.001F)) {
                this.layout();
                this.clampScroll();
                this.id_6445 = this.id_6445 + (this.id_4881 - this.id_6445) * 0.22F;
                float x2 = MathHelper.clamp(0.5F + value * 0.5F, 0.5F, 1.06F);
                matrices.push();
                matrices.translate(0.0F, 0.0F, 2000.0F);
                RenderHelpers.lineRenderer.id_3724(matrices, this.mouseX2 + this.width / 6.0F, this.mouseY2 + this.height2 / 6.0F, x2);

                try {
                    MaskStack.drawGlass(matrices, this.mouseX2, this.mouseY2, this.width, this.height2, alpha);
                    MaskStack.drawRoundedRect(matrices, this.mouseX2, this.mouseY2, this.width, this.height2, 5.0F, 0.35F, alpha);
                    MaskStack.drawRoundedRect(matrices, this.mouseX2 + 1.0F, this.mouseY2 + 16.0F, this.width - 2.0F, alpha);
                    Fonts.SF_MEDIUM_FONT.draw(matrices, "HUD Elements", this.mouseX2 + 9.0F, this.mouseY2 + 5.05F, 6.5F, MaskStack.whiteWithAlpha(alpha), 0.0F);
                    float x = this.mouseX2;
                    float y2 = this.mouseY2 + 19.6F;
                    float w = this.width;
                    float height = this.height;
                    float y = y2 - this.id_6445;
                    MenuScissor.push(matrices, x, y2, w, height);

                    try {
                        for (HudElementRow hudElementRow : this.hudElementRows) {
                            hudElementRow.id_8551(x, y, w, 11.0F);
                            if (y + 11.0F >= y2 - 1.0F && y <= y2 + height + 1.0F) {
                                hudElementRow.id_8552(matrices, this.getMouseX(), this.getMouseY(), alpha);
                            }

                            y += 11.0F;
                        }
                    } finally {
                        MenuScissor.pop(matrices);
                    }

                    this.drawRoundedRect(matrices, alpha);
                } finally {
                    RenderHelpers.lineRenderer.id_3304(matrices);
                    matrices.pop();
                }
            }
        }
    }

    public void close() {
        this.open = false;
    }
}
