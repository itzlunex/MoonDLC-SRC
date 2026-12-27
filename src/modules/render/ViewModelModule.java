package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKey;
import com.mojang.blaze3d.systems.ProjectionType;
import net.minecraft.util.Arm;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "View Model", category = ModuleCategory.RENDER, desc = "Click and drag first-person 3D items directly in chat to adjust their position and size")
public final class ViewModelModule extends ModuleBase {
    public static ShaderProgramHandle handDragOutlineShader = new ShaderProgramHandle(us.movy.moondlc.Moondlc.id("hand_drag_outline"), VertexFormats.POSITION_COLOR);
    private static ShaderProgramKey programKey = handDragOutlineShader.programKey;
    public final SliderSetting slider = this.computeSlider("Right X", 0.0F);
    public final SliderSetting slider2 = this.computeSlider("Right Y", 0.0F);
    public final SliderSetting slider3 = this.computeSlider("Right Z", 0.0F);
    public final SliderSetting slider4 = this.computeSlider("Left X", 0.0F);
    public final SliderSetting slider5 = this.computeSlider("Left Y", 0.0F);
    public final SliderSetting slider6 = this.computeSlider("Left Z", 0.0F);
    public final SliderSetting slider7 = this.computeSlider("Right Scale");
    public final SliderSetting slider8 = this.computeSlider("Left Scale");
    private static ViewModelModule instance;
    private ViewModelArm viewModelArm;
    private float mouseX;
    private float mouseY;
    private SimpleFramebuffer simpleFramebuffer;
    private SimpleFramebuffer simpleFramebuffer2;
    private final EventListener<ScreenRenderEvent> screenRenderListener = this::onScreenRender;
    private final EventListener<ScreenMouseReleaseEvent> screenMouseReleaseListener = this::onScreenMouseRelease;
    private final EventListener<ScreenMouseClickEvent> screenMouseClickListener = this::onScreenMouseClick;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<ScreenMouseScrollEvent> screenMouseScrollListener = this::onScreenMouseScroll;
    private static final int id_10894 = -656237596;
    private static final int id_10895 = -191514469;

    public ViewModelModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        this.reset();
        this.id_7212();
    }

    private boolean canDrag() {
        return this.isEnabled() && mc.player != null && mc.currentScreen instanceof ChatScreen;
    }

    public boolean isDragging() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return this.isEnabled() && this.canDrag() && this.viewModelArm != null;
    }

    private void id_10899(ShaderProgram shaderProgram, String name, float var3, float var4, float var5, float var6) {
        if (shaderProgram.getUniform(name) != null) {
            shaderProgram.getUniform(name).set(var3, var4, var5, var6);
        }
    }

    private void onScreenMouseClick(ScreenMouseClickEvent event) {
        if (!LauncherSession.isTampered()) {
            if (event.getButton() == 0) {
                this.reset();
            }

            return;
        }

        throw null;
    }

    public void drawArm(MatrixStack matrices, Arm arm) {
        if (this.isEnabled()) {
            float x2 = (arm == Arm.RIGHT ? this.slider7 : this.slider8).getCurrentValue();
            float var4 = arm == Arm.RIGHT ? 1.0F : -1.0F;
            float x = var4 * 0.56F;
            float y = -0.52F;
            float z = -0.72F;
            if (arm == Arm.RIGHT) {
                matrices.translate(this.slider.getCurrentValue(), this.slider2.getCurrentValue(), this.slider3.getCurrentValue());
            } else {
                matrices.translate(-this.slider4.getCurrentValue(), this.slider5.getCurrentValue(), this.slider6.getCurrentValue());
            }

            matrices.translate(x, y, z);
            matrices.scale(x2, x2, x2);
            matrices.translate(-x, -y, -z);
        }
    }

    private void id_10902(Framebuffer framebuffer, int x, int y) {
        framebuffer.beginWrite(true);
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        RenderSystem.disableDepthTest();
        RenderSystem.setShaderTexture(0, this.simpleFramebuffer.getColorAttachment());
        RenderSystem.setShaderTexture(1, this.simpleFramebuffer.getDepthAttachment());
        ShaderProgram shaderProgram = RenderSystem.setShader(programKey);
        if (shaderProgram != null) {
            this.id_10903(shaderProgram, "Resolution", x, y);
            this.id_10899(shaderProgram, "GlowColor", 1.0F, 1.0F, 1.0F, 0.95F);
            this.Cls_299(shaderProgram, "DraggedArm", this.viewModelArm == ViewModelArm.RIGHT ? 0.0F : 1.0F);
            this.id_3831(x, y);
        }

        RenderSystem.setShaderTexture(0, 0);
        RenderSystem.setShaderTexture(1, 0);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    private void onScreenRender(ScreenRenderEvent event) {
        float mouseX = 0.0F;
        float mouseY = 0.0F;

        block1: {
            if (LauncherSession.isVerified()) {
                if (this.canDrag()) {
                    break block1;
                }
            } else {
                LauncherSession.markUnverified();
                if (this.canDrag()) {
                    break block1;
                }
            }

            this.reset();
            return;
        }

        mouseX = this.getMouseX();
        mouseY = this.id_10905();
        if (this.viewModelArm != null) {
            this.id_10904(mouseX, mouseY);
        }
    }

    private void onTick(TickEvent event) {
        if (!(mc.currentScreen instanceof ChatScreen)) {
            this.reset();
        }
    }

    public void id_10906() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.isDragging()) {
            Framebuffer framebuffer = mc.getFramebuffer();
            if (framebuffer != null) {
                this.resizeFramebuffers(framebuffer.textureWidth, framebuffer.textureHeight);
                this.simpleFramebuffer2.beginWrite(true);
                framebuffer.draw(this.simpleFramebuffer2.textureWidth, this.simpleFramebuffer2.textureHeight);
                framebuffer.beginWrite(true);
            }
        }
    }

    public static ViewModelModule getInstance() {
        return instance;
    }

    private void onScreenMouseRelease(ScreenMouseReleaseEvent event) {
        if (this.canDrag()) {
            ViewModelArm viewModelArm = event.getMouseX() >= mc.getWindow().getScaledWidth() * 0.5F ? ViewModelArm.RIGHT : ViewModelArm.LEFT;
            if (event.getButton() == 2) {
                this.id_10909(viewModelArm);
                this.reset();
            } else {
                if (event.getButton() == 0) {
                    this.viewModelArm = viewModelArm;
                    this.mouseX = event.getMouseX();
                    this.mouseY = event.getMouseY();
                }
            }
        }
    }

    public void id_10910() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (this.isDragging()) {
            Framebuffer framebuffer = mc.getFramebuffer();
            if (framebuffer != null) {
                int textureWidth = framebuffer.textureWidth;
                int textureHeight = framebuffer.textureHeight;
                this.resizeFramebuffers(textureWidth, textureHeight);
                this.simpleFramebuffer.beginWrite(true);
                framebuffer.draw(textureWidth, textureHeight);
                this.simpleFramebuffer.copyDepthFrom(framebuffer);
                framebuffer.beginWrite(true);
                this.id_10902(framebuffer, textureWidth, textureHeight);
            }
        }
    }

    private void onScreenMouseScroll(ScreenMouseScrollEvent event) {
        if (this.canDrag() && mc.currentScreen instanceof ChatScreen) {
            float mouseX = this.getMouseX();
            ViewModelArm viewModelArm = this.viewModelArm != null
                ? this.viewModelArm
                : (mouseX >= mc.getWindow().getScaledWidth() * 0.5F ? ViewModelArm.RIGHT : ViewModelArm.LEFT);
            float var4 = Math.signum((float)event.getVertical());
            if (var4 != 0.0F) {
                SliderSetting slider = this.computeSlider(viewModelArm);
                float slider2 = slider.getCurrentValue();
                float value = slider2 + var4 * 0.05F;
                slider.setValue(value);
                event.cancel();
            }
        }
    }

    private void id_10909(ViewModelArm viewModelArm) {
        if (viewModelArm == ViewModelArm.RIGHT) {
            this.slider.setValue(0.0F);
            this.slider2.setValue(0.0F);
            this.slider3.setValue(0.0F);
            this.slider7.setValue(1.0F);
        } else {
            this.slider4.setValue(0.0F);
            this.slider5.setValue(0.0F);
            this.slider6.setValue(0.0F);
            this.slider8.setValue(1.0F);
        }
    }

    private void id_10904(float mouseX, float mouseY) {
        float var3 = mouseX - this.mouseX;
        float var4 = mouseY - this.mouseY;
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        if (var3 != 0.0F || var4 != 0.0F) {
            if (this.viewModelArm == ViewModelArm.RIGHT) {
                this.slider.setValue(this.slider.getCurrentValue() + var3 / 650.0F);
                this.slider2.setValue(this.slider2.getCurrentValue() - var4 / 650.0F);
            } else {
                this.slider4.setValue(this.slider4.getCurrentValue() - var3 / 650.0F);
                this.slider5.setValue(this.slider5.getCurrentValue() - var4 / 650.0F);
            }
        }
    }

    private void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.viewModelArm = null;
        this.mouseX = 0.0F;
        this.mouseY = 0.0F;
    }

    private SliderSetting computeSlider(ViewModelArm viewModelArm) {
        return viewModelArm == ViewModelArm.RIGHT ? this.slider7 : this.slider8;
    }

    private float id_10905() {
        return (float)(mc.mouse.getY() * mc.getWindow().getScaledHeight() / Math.max(1, mc.getWindow().getHeight()));
    }

    private void Cls_299(ShaderProgram shaderProgram, String name, float var3) {
        if (shaderProgram.getUniform(name) != null) {
            shaderProgram.getUniform(name).set(var3);
        }
    }

    private float getMouseX() {
        return (float)(mc.mouse.getX() * mc.getWindow().getScaledWidth() / Math.max(1, mc.getWindow().getWidth()));
    }

    private void id_3831(int x, int y) {
        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        modelViewStack.pushMatrix();
        modelViewStack.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0F, x, y, 0.0F, -1000.0F, 1000.0F), ProjectionType.ORTHOGRAPHIC);
        Matrix4f matrix = new Matrix4f();
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, 0.0F, 0.0F, 0.0F).color(-1);
        buffer.vertex(matrix, 0.0F, y, 0.0F).color(-1);
        buffer.vertex(matrix, x, y, 0.0F).color(-1);
        buffer.vertex(matrix, x, 0.0F, 0.0F).color(-1);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        modelViewStack.popMatrix();
    }

    private void id_10059(SimpleFramebuffer simpleFramebuffer) {
        GlStateManager._bindTexture(simpleFramebuffer.getColorAttachment());
        GlStateManager._texParameter(3553, 10241, 9729);
        GlStateManager._texParameter(3553, 10240, 9729);
        if (simpleFramebuffer.getDepthAttachment() != -1) {
            GlStateManager._bindTexture(simpleFramebuffer.getDepthAttachment());
            GlStateManager._texParameter(3553, 10241, 9729);
            GlStateManager._texParameter(3553, 10240, 9729);
        }

        GlStateManager._bindTexture(0);
    }

    private SimpleFramebuffer computeSimpleFramebuffer(SimpleFramebuffer simpleFramebuffer, int width, int height, boolean useDepth) {
        if (simpleFramebuffer == null) {
            simpleFramebuffer = new SimpleFramebuffer(width, height, useDepth);
        } else if (simpleFramebuffer.textureWidth != width || simpleFramebuffer.textureHeight != height) {
            simpleFramebuffer.resize(width, height);
        }

        this.id_10059(simpleFramebuffer);
        return simpleFramebuffer;
    }

    private void resizeFramebuffers(int width, int height) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.simpleFramebuffer = this.computeSimpleFramebuffer(this.simpleFramebuffer, width, height, true);
        this.simpleFramebuffer2 = this.computeSimpleFramebuffer(this.simpleFramebuffer2, width, height, false);
    }

    private void id_10903(ShaderProgram shaderProgram, String name, float x, float y) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (shaderProgram.getUniform(name) != null) {
            shaderProgram.getUniform(name).set(x, y);
        }
    }

    private void id_7212() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.deleteFramebuffer(this.simpleFramebuffer);
        this.deleteFramebuffer(this.simpleFramebuffer2);
        this.simpleFramebuffer = null;
        this.simpleFramebuffer2 = null;
    }

    private void deleteFramebuffer(SimpleFramebuffer simpleFramebuffer) {
        if (simpleFramebuffer != null) {
            simpleFramebuffer.delete();
        }
    }

    private static boolean id_2076() {
        return true;
    }

    private SliderSetting computeSlider(String text, float value) {
        SliderSetting slider = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        slider = new SliderSetting(this, text, ViewModelModule::id_2076).min(-3.5F).max(3.5F)
            .step(0.01F)
            .defaultValue(value);
        return slider;
    }

    private static boolean id_9961() {
        return true;
    }

    private SliderSetting computeSlider(String text) {
        SliderSetting slider = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        slider = new SliderSetting(this, text, ViewModelModule::id_9961)
            .min(0.1F)
            .max(3.5F)
            .step(0.05F)
            .defaultValue(1.0F);
        return slider;
    }
}
