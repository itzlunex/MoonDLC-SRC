package us.m0vy.moondlc.m0vyguard;

public abstract class MenuElement implements ClientHolder {
    protected float id_8340;
    protected float id_8341;
    protected float width;
    protected float height;

    protected MenuElement(float var1, float var2, float width, float height) {
        this.id_8340 = var1;
        this.id_8341 = var2;
        this.width = width;
        this.height = height;
    }

    protected MenuElement() {
        this(0.0F, 0.0F, 0.0F, 0.0F);
    }

    public void id_2012(double var1, double var3, MenuMouseButton menuMouseButton) {
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public float getHeight() {
        return this.height;
    }

    public void id_6536(double var1, double var3, double var5, double var7) {
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public void id_8344(float var1) {
        this.id_8341 = var1;
    }

    public void id_0374(double var1, double var3, MenuMouseButton menuMouseButton) {
    }

    public float id_1758() {
        return this.id_8341;
    }

    public void id_8345(int var1, int var2, int var3) {
    }

    public float id_0917() {
        return this.id_8340;
    }

    public void id_8346() {
    }

    public void id_8347(MenuDrawContext context) {
        this.id_8348(context);
        this.id_8349(context);
    }

    public void id_8350(float var1, float var2) {
        this.id_8340 = var1;
        this.id_8341 = var2;
    }

    public boolean id_8351(char var1, int var2) {
        return false;
    }

    public boolean isHovered(float mouseX, float mouseY) {
        return MenuMouseUtil.isHovered(this.id_8340, this.id_8341, this.width, this.height, mouseX, mouseY);
    }

    public boolean id_8353(double mouseX, double mouseY) {
        return MenuMouseUtil.isHovered(this.id_8340, this.id_8341, this.width, this.height, mouseX, mouseY);
    }

    public float getWidth() {
        return this.width;
    }

    public void id_8355(float var1, float var2, float width, float height) {
        this.id_8340 = var1;
        this.id_8341 = var2;
        this.width = width;
        this.height = height;
    }

    protected abstract void id_8349(MenuDrawContext context);

    public void id_8356(float var1) {
        this.id_8340 = var1;
    }

    public boolean isHovered(MenuDrawContext context) {
        return this.isHovered(context.getMouseX(), context.getMouseY());
    }

    public void id_8348(MenuDrawContext context) {
    }
}
