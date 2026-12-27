package us.m0vy.moondlc.m0vyguard;

public class MenuBounds {
    public static MenuBounds menuBounds = new MenuBounds();
    protected float x;
    protected float y;
    protected float width;
    protected float height;

    public MenuBounds(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public MenuBounds() {
    }

    public boolean id_10763(float x, float y, float width, float height) {
        return this.x > x && this.x + this.width < x + width && this.y > y && this.y + this.height < y + height;
    }

    public MenuBounds createMenuBounds(float x) {
        return new MenuBounds(x, this.y, this.width, this.height);
    }

    public MenuBounds computeMenuBounds(float var1) {
        return new MenuBounds(this.x + var1, this.y + var1, this.width - var1 * 2.0F, this.height - var1 * 2.0F);
    }

    public MenuBounds id_0582(float y) {
        return new MenuBounds(this.x, y, this.width, this.height);
    }

    public float getY() {
        return this.y;
    }

    public boolean contains(double mouseX, double mouseY) {
        return MenuMouseUtil.isHovered(this.x, this.y, this.width, this.height, mouseX, mouseY);
    }

    public static MenuBounds create(MenuBounds menuBounds, MenuBounds menuBounds2, double var2) {
        float x = (float)(menuBounds.x + (menuBounds2.x - menuBounds.x) * var2);
        float y = (float)(menuBounds.y + (menuBounds2.y - menuBounds.y) * var2);
        float width = (float)(menuBounds.width + (menuBounds2.width - menuBounds.width) * var2);
        float height = (float)(menuBounds.height + (menuBounds2.height - menuBounds.height) * var2);
        return new MenuBounds(x, y, width, height);
    }

    public float getWidth() {
        return this.width;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public void set(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public float getX() {
        return this.x;
    }

    public float getHeight() {
        return this.height;
    }

    public MenuBounds id_6414(float height) {
        return new MenuBounds(this.x, this.y, this.width, height);
    }

    public void setY(float y) {
        this.y = y;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public MenuBounds id_10768(float width) {
        return new MenuBounds(this.x, this.y, width, this.height);
    }

    public void setX(float x) {
        this.x = x;
    }

    public boolean id_10770(float x, float y, float width, float height) {
        return this.x + this.width > x && this.x < x + width && this.y + this.height > y && this.y < y + height;
    }

    public boolean id_10563(MenuBounds menuBounds) {
        return this.id_10763(menuBounds.getX(), menuBounds.getY(), menuBounds.getWidth(), menuBounds.getHeight());
    }

    public boolean id_10771(MenuBounds menuBounds) {
        return this.id_10770(menuBounds.getX(), menuBounds.getY(), menuBounds.getWidth(), menuBounds.getHeight());
    }
}
