package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.LinkedHashMap;
import net.minecraft.client.util.Window;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;

public class DraggableElement implements ClientHolder {
    @Expose
    @SerializedName("x")
    private float x;
    @Expose
    @SerializedName("y")
    private float y;
    public float initialXVal;
    public float initialYVal;
    private float startX;
    private float startY;
    private float dragStartX;
    private float dragStartY;
    private float resizeStartMouseX;
    private float resizeStartMouseY;
    private float resizeStartScale;
    private float resizeStartWidth;
    private float resizeStartHeight;
    private int shiftAxis;
    private boolean dragging;
    private boolean resizing;
    private float width = 0.0F;
    private float height = 0.0F;
    @Expose
    @SerializedName("scale")
    private float scale = 1.0F;
    @Expose
    @SerializedName("name")
    private final String name;
    private final IModule module;
    public static boolean dragBlocked;

    public String getName() {
        return this.name;
    }

    public DraggableElement(IModule module, String name, float initialXVal, float initialYVal) {
        this.module = module;
        this.name = name;
        this.x = this.roundToHalf(initialXVal);
        this.y = this.roundToHalf(initialYVal);
        this.initialXVal = initialXVal;
        this.initialYVal = initialYVal;
        DragHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler<DragHandlers>(-1, this::lambdaInit0));
    }

    public IModule getModule() {
        return this.module;
    }

    public boolean isActive() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return this.dragging || this.resizing;
        }
    }

    private void lambdaInit0(DragHandlers dragHandlers) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (this.dragging) {
            this.clampToScreen();
        }
    }

    public void setScale(float scale) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (scale <= 0.55F) {
            scale = 1.0F;
        }

        this.scale = Math.max(0.5F, Math.min(2.0F, scale));
    }

    public float getY() {
        return this.y;
    }

    public float getScale() {
        return this.scale;
    }

    public float getX() {
        return this.x;
    }

    public float getStartY() {
        return this.startY;
    }

    public float getStartX() {
        return this.startX;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public float getResizeStartScale() {
        return this.resizeStartScale;
    }

    public float getResizeStartMouseX() {
        return this.resizeStartMouseX;
    }

    public void setResizeStartMouseY(float resizeStartMouseY) {
        this.resizeStartMouseY = resizeStartMouseY;
    }

    public void setResizeStartHeight(float resizeStartHeight) {
        this.resizeStartHeight = resizeStartHeight;
    }

    public float getResizeHandleSize() {
        return Math.max(
            6.0F,
            7.0F * Math.min(this.scale, 1.25F)
        );
    }

    public void setResizeStartMouseX(float resizeStartMouseX) {
        this.resizeStartMouseX = resizeStartMouseX;
    }

    public void setResizeStartScale(float resizeStartScale) {
        this.resizeStartScale = resizeStartScale;
    }

    public float getResizeStartMouseY() {
        return this.resizeStartMouseY;
    }

    public float getResizeStartWidth() {
        return this.resizeStartWidth;
    }

    public float getResizeStartHeight() {
        return this.resizeStartHeight;
    }

    public void setResizeStartWidth(float resizeStartWidth) {
        this.resizeStartWidth = resizeStartWidth;
    }

    public boolean isDragging() {
        return this.dragging;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setStartY(float startY) {
        this.startY = startY;
    }

    public void setStartX(float startX) {
        this.startX = startX;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public int normaliseY() {
        return (int)(mc.mouse.getY() / mc.getWindow().getScaleFactor());
    }

    public final void onClick(int button) {
        boolean var2 = false;

        if (!dragBlocked) {
            block1: {
                if (button == 0) {
                    if (this.isHovering()) {
                        var2 = ((java.util.Collection<DraggableElement>)DraggableManager.getInstance().getDraggables().values()).stream().anyMatch(DraggableElement::isActive);
                        if (!var2) {
                            if (this.isResizeHovering()) {
                                this.resizing = true;
                                this.resizeStartMouseX = this.normaliseX();
                                this.resizeStartMouseY = this.normaliseY();
                                this.resizeStartScale = this.scale;
                                this.resizeStartWidth = this.getScaledWidth();
                                this.resizeStartHeight = this.getScaledHeight();
                                break block1;
                            }
                        }

                        if (var2) {
                            break block1;
                        }

                        this.dragging = true;
                        this.startX = (int)(this.normaliseX() - this.x);
                        this.startY = (int)(this.normaliseY() - this.y);
                        this.dragStartX = this.x;
                        this.dragStartY = this.y;
                        this.shiftAxis = 0;
                    }

                    return;
                }
            }

            return;
        }
    }

    public boolean isResizing() {
        return this.resizing;
    }

    public int normaliseX() {
        return (int)(mc.mouse.getX() / mc.getWindow().getScaleFactor());
    }

    public final void onDraw() {
        if (this.resizing) {
            float var1 = Math.max(20.0F, this.resizeStartWidth / Math.max(0.01F, this.resizeStartScale));
            float var2 = Math.max(20.0F, this.resizeStartHeight / Math.max(0.01F, this.resizeStartScale));
            float var3 = (this.normaliseX() - this.resizeStartMouseX) / var1;
            float var4 = (this.normaliseY() - this.resizeStartMouseY) / var2;
            float var5 = Math.abs(var3) > Math.abs(var4) ? var3 : var4;
            this.setScale(this.roundToStep(this.resizeStartScale + var5, 0.02F));
            this.clampToScreen();
        } else if (this.dragging) {
            float dragStartX = this.normaliseX() - this.startX;
            float dragStartY = this.normaliseY() - this.startY;
            if (this.isShiftPressed()) {
                if (this.shiftAxis == 0) {
                    float var8 = Math.abs(dragStartX - this.dragStartX);
                    float var9 = Math.abs(dragStartY - this.dragStartY);
                    if (Math.max(var8, var9) > 2.0F) {
                        this.shiftAxis = var8 >= var9 ? 1 : 2;
                    }
                }

                if (this.shiftAxis == 1) {
                    dragStartY = this.dragStartY;
                } else if (this.shiftAxis == 2) {
                    dragStartX = this.dragStartX;
                }
            } else {
                this.shiftAxis = 0;
            }

            this.x = this.roundToHalf(RandomMath.id_1903(this.x, dragStartX, 0.15F));
            this.y = this.roundToHalf(RandomMath.id_1903(this.y, dragStartY, 0.15F));
            this.clampToScreen();
        }
    }

    public final void onRelease(int button) {
        if (button == 0) {
            boolean var2 = this.dragging || this.resizing;
            this.dragging = false;
            this.resizing = false;
            this.shiftAxis = 0;
            if (var2) {
                DraggableManager.getInstance().save();
            }
        }
    }

    public boolean isHovering() {
        return this.normaliseX() > Math.min(this.x, this.x + this.getScaledWidth())
            && this.normaliseX() < Math.max(this.x, this.x + this.getScaledWidth())
            && this.normaliseY() > Math.min(this.y, this.y + this.getScaledHeight())
            && this.normaliseY() < Math.max(this.y, this.y + this.getScaledHeight());
    }

    private float roundToStep(float var1, float var2) {
        float var3 = 0.0F;

        if (!LauncherSession.isTampered()) {
            var3 = Math.round(var1 / var2) * var2;
            return var3;
        }

        throw null;
    }

    private float roundToHalf(float initialXVal) {
        return Math.round(initialXVal * 2.0F) / 2.0F;
    }

    public boolean isResizeHovering() {
        if (!(this.getScaledWidth() <= 0.0F) && !(this.getScaledHeight() <= 0.0F)) {
            float resizeHandleSize = this.getResizeHandleSize();
            float var2 = this.x + this.getScaledWidth() - resizeHandleSize;
            float var3 = this.y + this.getScaledHeight() - resizeHandleSize;
            return this.normaliseX() >= var2 && this.normaliseX() <= var2 + resizeHandleSize && this.normaliseY() >= var3 && this.normaliseY() <= var3 + resizeHandleSize;
        } else {
            return false;
        }
    }

    private void clampToScreen() {
        float x = 0.0F;
        float scaledWidth = 0.0F;
        float scaledHeight = 0.0F;

        if (LauncherSession.isVerified()) {
            x = 3.0F;
            scaledWidth = mc.getWindow().getScaledWidth();
            scaledHeight = mc.getWindow().getScaledHeight();
            if (this.x < x) {
                this.x = x;
            }

            block1: {
                if (this.y < x) {
                    this.y = x;
                    if (!(this.x + this.getScaledWidth() > scaledWidth - x)) {
                        break block1;
                    }
                } else if (!(this.x + this.getScaledWidth() > scaledWidth - x)) {
                    break block1;
                }

                this.x = scaledWidth - this.getScaledWidth() - x;
            }

            if (this.y + this.getScaledHeight() > scaledHeight - x) {
                this.y = scaledHeight - this.getScaledHeight() - x;
            }

            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private boolean isShiftPressed() {
        return KeyNameUtil.isPressed(340) || KeyNameUtil.isPressed(344);
    }

    public float getScaledHeight() {
        return this.height * this.scale;
    }

    public float getScaledWidth() {
        return this.width * this.scale;
    }

    public float getDragStartX() {
        return this.dragStartX;
    }

    public float getDragStartY() {
        return this.dragStartY;
    }

    public float getInitialXVal() {
        return this.initialXVal;
    }

    public float getInitialYVal() {
        return this.initialYVal;
    }

    public int getShiftAxis() {
        return this.shiftAxis;
    }

    public void setInitialXVal(float initialXVal) {
        this.initialXVal = initialXVal;
    }

    public void setDragStartX(float dragStartX) {
        this.dragStartX = dragStartX;
    }

    public void setDragStartY(float dragStartY) {
        this.dragStartY = dragStartY;
    }

    public void setDragging(boolean dragging) {
        this.dragging = dragging;
    }

    public void setResizing(boolean resizing) {
        this.resizing = resizing;
    }

    public void setInitialYVal(float initialYVal) {
        this.initialYVal = initialYVal;
    }

    public void setShiftAxis(int shiftAxis) {
        this.shiftAxis = shiftAxis;
    }
}
