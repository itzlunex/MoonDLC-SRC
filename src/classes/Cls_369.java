package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.LinkedHashMap;
import net.minecraft.client.util.Window;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;

public class Cls_369 implements Cls_595 {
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

    public Cls_369(IModule var1, String var2, float var3, float var4) {
        this.module = var1;
        this.name = var2;
        this.x = this.roundToHalf(var3);
        this.y = this.roundToHalf(var4);
        this.initialXVal = var3;
        this.initialYVal = var4;
        Cls_617.id_6410().id_2266(new Cls_775<Cls_617>(-1, this::deobf_lambda_new_0));
    }

    public IModule getModule() {
        return this.module;
    }

    public boolean isActive() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return this.dragging || this.resizing;
        }
    }

    private void deobf_lambda_new_0(Cls_617 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (this.dragging) {
            this.clampToScreen();
        }
    }

    public void setScale(float var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1 <= 0.55F) {
            var1 = 1.0F;
        }

        this.scale = Math.max(Float.intBitsToFloat(Integer.rotateLeft(1008, 20)), Math.min(2.0F, var1));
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

    public void setResizeStartMouseY(float var1) {
        this.resizeStartMouseY = var1;
    }

    public void setResizeStartHeight(float var1) {
        this.resizeStartHeight = var1;
    }

    public float getResizeHandleSize() {
        return Math.max(
            6.0F,
            7.0F * Math.min(this.scale, 1.25F)
        );
    }

    public void setResizeStartMouseX(float var1) {
        this.resizeStartMouseX = var1;
    }

    public void setResizeStartScale(float var1) {
        this.resizeStartScale = var1;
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

    public void setResizeStartWidth(float var1) {
        this.resizeStartWidth = var1;
    }

    public boolean isDragging() {
        return this.dragging;
    }

    public void setX(float var1) {
        this.x = var1;
    }

    public void setStartY(float var1) {
        this.startY = var1;
    }

    public void setStartX(float var1) {
        this.startX = var1;
    }

    public void setWidth(float var1) {
        this.width = var1;
    }

    public void setY(float var1) {
        this.y = var1;
    }

    public void setHeight(float var1) {
        this.height = var1;
    }

    public int normaliseY() {
        return (int)(mc.mouse.getY() / mc.getWindow().getScaleFactor());
    }

    public final void onClick(int var1) {
        boolean var2 = false;

        if (!dragBlocked) {
            block1: {
                if (var1 == 0) {
                    if (this.isHovering()) {
                        var2 = ((java.util.Collection<Cls_369>)Cls_133.id_1797().id_2692().values()).stream().anyMatch(Cls_369::isActive);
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
            float var6 = this.normaliseX() - this.startX;
            float var7 = this.normaliseY() - this.startY;
            if (this.isShiftPressed()) {
                if (this.shiftAxis == 0) {
                    float var8 = Math.abs(var6 - this.dragStartX);
                    float var9 = Math.abs(var7 - this.dragStartY);
                    if (Math.max(var8, var9) > 2.0F) {
                        this.shiftAxis = var8 >= var9 ? 1 : 2;
                    }
                }

                if (this.shiftAxis == 1) {
                    var7 = this.dragStartY;
                } else if (this.shiftAxis == 2) {
                    var6 = this.dragStartX;
                }
            } else {
                this.shiftAxis = 0;
            }

            this.x = this.roundToHalf(Cls_798.id_1903(this.x, var6, 0.15F));
            this.y = this.roundToHalf(Cls_798.id_1903(this.y, var7, 0.15F));
            this.clampToScreen();
        }
    }

    public final void onRelease(int var1) {
        if (var1 == 0) {
            boolean var2 = this.dragging || this.resizing;
            this.dragging = false;
            this.resizing = false;
            this.shiftAxis = 0;
            if (var2) {
                Cls_133.id_1797().id_1798();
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

        if (!Cls_834.id_0025()) {
            var3 = Math.round(var1 / var2) * var2;
            return var3;
        }

        throw null;
    }

    private float roundToHalf(float var1) {
        return Math.round(var1 * 2.0F) / 2.0F;
    }

    public boolean isResizeHovering() {
        if (!(this.getScaledWidth() <= 0.0F) && !(this.getScaledHeight() <= 0.0F)) {
            float var1 = this.getResizeHandleSize();
            float var2 = this.x + this.getScaledWidth() - var1;
            float var3 = this.y + this.getScaledHeight() - var1;
            return this.normaliseX() >= var2 && this.normaliseX() <= var2 + var1 && this.normaliseY() >= var3 && this.normaliseY() <= var3 + var1;
        } else {
            return false;
        }
    }

    private void clampToScreen() {
        float var1 = 0.0F;
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (Cls_834.id_0021()) {
            var1 = 3.0F;
            var2 = mc.getWindow().getScaledWidth();
            var3 = mc.getWindow().getScaledHeight();
            if (this.x < var1) {
                this.x = var1;
            }

            block1: {
                if (this.y < var1) {
                    this.y = var1;
                    if (!(this.x + this.getScaledWidth() > var2 - var1)) {
                        break block1;
                    }
                } else if (!(this.x + this.getScaledWidth() > var2 - var1)) {
                    break block1;
                }

                this.x = var2 - this.getScaledWidth() - var1;
            }

            if (this.y + this.getScaledHeight() > var3 - var1) {
                this.y = var3 - this.getScaledHeight() - var1;
            }

            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    private boolean isShiftPressed() {
        return Cls_119.id_0080(340) || Cls_119.id_0080(344);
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

    public void setInitialXVal(float var1) {
        this.initialXVal = var1;
    }

    public void setDragStartX(float var1) {
        this.dragStartX = var1;
    }

    public void setDragStartY(float var1) {
        this.dragStartY = var1;
    }

    public void setDragging(boolean var1) {
        this.dragging = var1;
    }

    public void setResizing(boolean var1) {
        this.resizing = var1;
    }

    public void setInitialYVal(float var1) {
        this.initialYVal = var1;
    }

    public void setShiftAxis(int var1) {
        this.shiftAxis = var1;
    }
}
