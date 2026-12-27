package us.m0vy.moondlc.m0vyguard;

public abstract class UiBounds implements ClientAccess {
    protected float x;
    protected float y;
    protected float width;
    protected float height;

    protected UiBounds(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    protected UiBounds() {
        this(0.0F, 0.0F, 0.0F, 0.0F);
    }

    public void update(UiDrawContext context) {
    }

    public void onMouseClicked(double mouseX, double mouseY, MouseButton button) {
    }

    public boolean contains(float mouseX, float mouseY) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        return MouseHoverUtil.isHovered((double)this.x, (double)this.y, (double)this.width, (double)this.height, (double)mouseX, (double)mouseY);
    }

    protected abstract void draw(UiDrawContext context);

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void id_11330() {
    }

    public boolean onCharTyped(char character, int modifiers) {
        return false;
    }

    public float getX() {
        return this.x;
    }

    public boolean isHovered(double mouseX, double mouseY) {
        boolean hovered = MouseHoverUtil.isHovered((double)this.x, (double)this.y, (double)this.width, (double)this.height, mouseX, mouseY);
        if (LauncherSession.getStateCode() == 0) {
            hovered = !hovered;
        }

        return hovered;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void render(UiDrawContext context) {
        this.update(context);
        this.draw(context);
    }

    public boolean isHovered(UiDrawContext context) {
        return this.contains(context.getMouseX(), context.getMouseY());
    }

    public void setBounds(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public float getY() {
        return this.y;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public void onMouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
    }

    public void onKeyPressed(int keyCode, int scanCode, int modifiers) {
    }

    public void onMouseReleased(double mouseX, double mouseY, MouseButton button) {
    }
}
