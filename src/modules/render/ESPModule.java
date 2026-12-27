package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Vector2f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "ESP", category = ModuleCategory.RENDER, desc = "Renders players, items, and entities through walls.")
public class ESPModule extends ModuleBase {
    private final MultiSelectSetting entities = new MultiSelectSetting(this, "Entities");
    private final MultiSelectOption players = new MultiSelectOption(this.entities, "Players").select();
    private final MultiSelectOption items = new MultiSelectOption(this.entities, "Items").select();
    private final MultiSelectOption tnt = new MultiSelectOption(this.entities, "TNT");
    private final MultiSelectSetting playerVisuals = new MultiSelectSetting(this, "Player Visuals", this::id_4558);
    private final MultiSelectOption corner2d = new MultiSelectOption(this.playerVisuals, "Corner 2D");
    private final MultiSelectOption full2d = new MultiSelectOption(this.playerVisuals, "Full 2D").select();
    private final MultiSelectOption option3dBox = new MultiSelectOption(this.playerVisuals, "3D Box").select();
    private final MultiSelectOption skeleton = new MultiSelectOption(this.playerVisuals, "Skeleton");
    private final MultiSelectOption hpBar = new MultiSelectOption(this.playerVisuals, "HP Bar").select();
    private final MultiSelectOption eyeLine = new MultiSelectOption(this.playerVisuals, "Eye Line").select();
    private final MultiSelectSetting labels = new MultiSelectSetting(this, "Labels", this::id_4563);
    private final MultiSelectOption itemLabel = new MultiSelectOption(this.labels, "Item Label").select();
    private final MultiSelectOption tntLabel = new MultiSelectOption(this.labels, "TNT Label").select();
    private final ModeSetting colorMode = new ModeSetting(this, "Color Mode", this::id_2050);
    private final ModeOption theme = new ModeOption(this.colorMode, "Theme");
    private final ModeOption custom = new ModeOption(this.colorMode, "Custom");
    private final ModeOption animated = new ModeOption(this.colorMode, "Animated");
    private final ColorSetting playerColor = new ColorSetting(this, "Player Color", this::id_4570)
        .defaultColor(
            new ClientColor(
                255.0F,
                110.0F,
                80.0F,
                255.0F
            )
        );
    private final ColorSetting secondaryColor = new ColorSetting(this, "Secondary Color", this::id_4572)
        .defaultColor(
            new ClientColor(
                125.0F,
                180.0F,
                255.0F,
                255.0F
            )
        );
    private final ColorSetting friendColor = new ColorSetting(this, "Friend Color", this::id_4574)
        .defaultColor(
            new ClientColor(
                85.0F,
                220.0F,
                95.0F,
                255.0F
            )
        );
    private final ColorSetting itemColor = new ColorSetting(this, "Item Color", this::id_4576)
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final ColorSetting tntColor = new ColorSetting(this, "TNT Color", this::id_4578)
        .defaultColor(
            new ClientColor(
                255.0F,
                96.0F,
                96.0F,
                255.0F
            )
        );
    private final BooleanSetting backdrop = new BooleanSetting(this, "Backdrop", this::id_1941).defaultValue(true);
    private final SliderSetting option2dFillAlpha = new SliderSetting(this, "2D Fill Alpha", this::Cls_108)
        .min(0.0F)
        .max(180.0F)
        .step(1.0F)
        .defaultValue(45.0F);
    private final SliderSetting option2dLineWidth = new SliderSetting(this, "2D Line Width", this::id_4582)
        .min(0.0F)
        .max(4.0F)
        .step(0.1F)
        .defaultValue(1.5F);
    private final SliderSetting option3dFillAlpha = new SliderSetting(this, "3D Fill Alpha", this::id_4584)
        .min(0.0F)
        .max(200.0F)
        .step(1.0F)
        .defaultValue(42.0F);
    private final SliderSetting option3dLineWidth = new SliderSetting(this, "3D Line Width", this::id_4586)
        .min(0.0F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(2.1F);
    private final SliderSetting skeletonWidth = new SliderSetting(this, "Skeleton Width", this::id_4587)
        .min(0.0F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(2.8F);
    private final SliderSetting hpBarWidth = new SliderSetting(this, "HP Bar Width", this::id_4589)
        .min(0.0F)
        .max(5.0F)
        .step(0.1F)
        .defaultValue(2.4F);
    private final SliderSetting animationSpeed = new SliderSetting(this, "Animation Speed", this::id_4590)
        .min(2.0F)
        .max(30.0F)
        .step(1.0F)
        .defaultValue(12.0F);
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int id_4593 = -1849859144;
    private static final int id_4594 = 999306144;

    private void drawLine(MatrixStack matrices, PlayerEntity player, float delta, ClientColor color) {
        Vec3d position = new Vec3d(
            MathHelper.lerp(delta, player.prevX, player.getX()),
            MathHelper.lerp(delta, player.prevY, player.getY()),
            MathHelper.lerp(delta, player.prevZ, player.getZ())
        );
        float lineWidth = this.skeletonWidth.getValue();
        if (!(lineWidth <= 0.0F)) {
            float pos = player.limbAnimator.getPos(delta);
            float speed = player.limbAnimator.getSpeed(delta);
            float var9 = MathHelper.lerpAngleDegrees(delta, player.prevBodyYaw, player.bodyYaw);
            float var10 = (float)Math.toRadians(-var9 + 90.0F);
            boolean var11 = player.isSwimming() || player.isGliding();
            float var12 = player.isSneaking() ? 0.2F : 0.0F;
            float var13 = var11 ? 0.6F : 0.0F;
            Vec3d start = position.add(0.0, 1.62F - var12 - var13, 0.0);
            Vec3d end = position.add(0.0, 1.4F - var12 - var13, 0.0);
            Vec3d end2 = position.add(0.0, 0.9F - var12 - var13, 0.0);
            Vec3d end3 = position.add(0.0, 0.6F - var12 - var13, 0.0);
            this.drawLine(matrices, start, end, color, lineWidth);
            this.drawLine(matrices, end, end2, color, lineWidth);
            this.drawLine(matrices, end2, end3, color, lineWidth);
            float var18 = MathHelper.cos(pos * 0.6662F) * speed * 0.5F;
            float var19 = MathHelper.cos(pos * 0.6662F + 3.1415927F) * speed * 0.5F;
            float var20 = MathHelper.cos(pos * 0.6662F + 3.1415927F) * speed * 0.7F;
            float var21 = MathHelper.cos(pos * 0.6662F) * speed * 0.7F;
            Vec3d start2 = end.add(Math.sin(var10) * 0.3, -0.1, Math.cos(var10) * 0.3);
            Vec3d end4 = start2.add(
                Math.sin(var10) * 0.05 + Math.sin(var10 + 1.5707963267948966) * var18 * 0.15,
                -0.25 - Math.abs(var18) * 0.1,
                Math.cos(var10) * 0.05 + Math.cos(var10 + 1.5707963267948966) * var18 * 0.15
            );
            Vec3d end5 = end4.add(
                Math.sin(var10 + 1.5707963267948966) * var18 * 0.1, -0.25 - Math.abs(var18) * 0.05, Math.cos(var10 + 1.5707963267948966) * var18 * 0.1
            );
            Vec3d start3 = end.add(-Math.sin(var10) * 0.3, -0.1, -Math.cos(var10) * 0.3);
            Vec3d end6 = start3.add(
                -Math.sin(var10) * 0.05 + Math.sin(var10 + 1.5707963267948966) * var19 * 0.15,
                -0.25 - Math.abs(var19) * 0.1,
                -Math.cos(var10) * 0.05 + Math.cos(var10 + 1.5707963267948966) * var19 * 0.15
            );
            Vec3d end7 = end6.add(
                Math.sin(var10 + 1.5707963267948966) * var19 * 0.1, -0.25 - Math.abs(var19) * 0.05, Math.cos(var10 + 1.5707963267948966) * var19 * 0.1
            );
            Vec3d start4 = end3.add(Math.sin(var10) * 0.15, 0.0, Math.cos(var10) * 0.15);
            Vec3d end8 = start4.add(
                Math.sin(var10 + 1.5707963267948966) * var20 * 0.1, -0.35 + Math.max(0.0F, var20) * 0.05, Math.cos(var10 + 1.5707963267948966) * var20 * 0.1
            );
            Vec3d end9 = end8.add(
                Math.sin(var10 + 1.5707963267948966) * var20 * 0.08, -0.35 - Math.max(0.0F, -var20) * 0.05, Math.cos(var10 + 1.5707963267948966) * var20 * 0.08
            );
            Vec3d start5 = end3.add(-Math.sin(var10) * 0.15, 0.0, -Math.cos(var10) * 0.15);
            Vec3d end10 = start5.add(
                Math.sin(var10 + 1.5707963267948966) * var21 * 0.1, -0.35 + Math.max(0.0F, var21) * 0.05, Math.cos(var10 + 1.5707963267948966) * var21 * 0.1
            );
            Vec3d end11 = end10.add(
                Math.sin(var10 + 1.5707963267948966) * var21 * 0.08, -0.35 - Math.max(0.0F, -var21) * 0.05, Math.cos(var10 + 1.5707963267948966) * var21 * 0.08
            );
            this.drawLine(matrices, start2, end4, color, lineWidth);
            this.drawLine(matrices, end4, end5, color, lineWidth);
            this.drawLine(matrices, start3, end6, color, lineWidth);
            this.drawLine(matrices, end6, end7, color, lineWidth);
            this.drawLine(matrices, start4, end8, color, lineWidth);
            this.drawLine(matrices, end8, end9, color, lineWidth);
            this.drawLine(matrices, start5, end10, color, lineWidth);
            this.drawLine(matrices, end10, end11, color, lineWidth);
            this.drawLine(matrices, start2, start3, color, lineWidth);
            this.drawLine(matrices, start4, start5, color, lineWidth);
        }
    }

    private boolean id_4572() {
        return !this.players.isSelected() || !this.animated.isSelected();
    }

    private boolean id_1941() {
        return !this.isPlayer2dEnabled();
    }

    private String id_4456(ItemEntity itemEntity) {
        String text = itemEntity.getStack().getName().getString();
        if (itemEntity.getStack().getCount() > 1) {
            text = text + " x" + itemEntity.getStack().getCount();
        }

        return text;
    }

    private boolean id_4558() {
        return !this.players.isSelected();
    }

    private boolean id_4576() {
        int var4 = !this.items.isSelected() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 40463;
        }

        return var4 != 0;
    }

    private boolean id_4563() {
        return !this.items.isSelected() && !this.tnt.isSelected();
    }

    private boolean id_2050() {
        return !this.players.isSelected();
    }

    private boolean id_4570() {
        return !this.players.isSelected() || this.theme.isSelected();
    }

    private boolean id_4574() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.players.isSelected();
        }
    }

    private boolean id_4584() {
        return !this.isPlayerBoxEnabled();
    }

    private boolean id_4582() {
        int var4 = !this.isPlayer2dEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 56331;
        }

        return var4 != 0;
    }

    private boolean id_4578() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.tnt.isSelected();
    }

    private boolean Cls_108() {
        return !this.isPlayer2dEnabled();
    }

    private boolean id_4586() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.isPlayerBoxEnabled();
        }
    }

    private boolean id_4587() {
        return !this.id_4605();
    }

    private boolean isValidEntity(Entity entity2) {
        if (entity2 != null && entity2.isAlive() && !(entity2 instanceof ArmorStandEntity) && !(entity2 instanceof ExperienceOrbEntity)) {
            if (entity2 == mc.player && mc.options.getPerspective() == Perspective.FIRST_PERSON) {
                return false;
            }

            if (entity2 instanceof PlayerEntity entity) {
                if (!this.players.isSelected()) {
                    return false;
                }

                AntiBotModule module = (AntiBotModule)Moondlc.getInstance().getModuleManager().getModule(AntiBotModule.class);
                return module == null || !module.isEnabled() || !AntiBotModule.isBot(entity);
            } else if (entity2 instanceof ItemEntity) {
                return this.items.isSelected();
            } else {
                return entity2 instanceof TntEntity ? this.tnt.isSelected() : false;
            }
        } else {
            return false;
        }
    }

    private void drawPlayer(ClientDrawContext context, PlayerEntity player, ScreenBounds screenBounds) {
        ColorPair colorPair = this.computeColorPair(player);
        if (this.corner2d.isSelected()) {
            this.drawScreenBounds(context, screenBounds, colorPair);
        }

        if (this.full2d.isSelected()) {
            this.id_4610(context, screenBounds, colorPair);
        }

        if (this.hpBar.isSelected()) {
            this.drawRect(context, player, screenBounds);
        }
    }

    private boolean id_4590() {
        return !this.players.isSelected() || !this.animated.isSelected();
    }

    private void drawScreenBounds(ClientDrawContext context, ScreenBounds screenBounds, ColorPair colorPair) {
        float minX = screenBounds.minX;
        float minY = screenBounds.minY;
        float maxX = screenBounds.maxX;
        float maxY = screenBounds.maxY;
        float var8 = maxX - minX;
        float var9 = maxY - minY;
        if (!(var8 <= 0.0F) && !(var9 <= 0.0F)) {
            this.drawGradientRoundedRect(context, minX, minY, maxX, maxY, colorPair);
            float option2dLineWidth = Math.max(0.5F, this.option2dLineWidth.getValue());
            float var11 = Math.min(var8, var9) * 0.25F;
            ClientColor color = new ClientColor(0.0F, 0.0F, 0.0F, 255.0F);
            if (this.backdrop.isEnabled()) {
                for (int i = 0; i < 4; i++) {
                    float var14 = (i & 1) == 0 ? minX : maxX;
                    float var15 = (i & 2) == 0 ? minY : maxY;
                    float var16 = (i & 1) == 0 ? 1.0F : -1.0F;
                    float var17 = (i & 2) == 0 ? 1.0F : -1.0F;
                    this.drawRect(context, var14, var15, var16 * var11, 0.0F, option2dLineWidth, true, color);
                    this.drawRect(context, var14, var15, 0.0F, var17 * var11, option2dLineWidth, true, color);
                }
            }

            for (int i = 0; i < 4; i++) {
                float var20 = (i & 1) == 0 ? minX : maxX;
                float var21 = (i & 2) == 0 ? minY : maxY;
                float var22 = (i & 1) == 0 ? 1.0F : -1.0F;
                float var23 = (i & 2) == 0 ? 1.0F : -1.0F;
                ClientColor color2 = (i & 1) == 0 ? colorPair.primary : colorPair.secondary;
                this.drawRect(context, var20, var21, var22 * var11, 0.0F, option2dLineWidth, false, color2);
                this.drawRect(context, var20, var21, 0.0F, var23 * var11, option2dLineWidth, false, color2);
            }
        }
    }

    private void onRender2D(Render2DEvent event) {
        if (mc.player != null && mc.world != null && !mc.options.hudHidden) {
            WorldToScreen.begin();

            try {
                for (Entity entity : mc.world.getEntities()) {
                    if (this.isValidEntity(entity)) {
                        ScreenBounds screenBounds = this.findScreenBounds(entity, event.getTickDelta());
                        if (screenBounds != null) {
                            if (entity instanceof PlayerEntity player) {
                                this.drawPlayer(event.getContext(), player, screenBounds);
                            } else if (entity instanceof ItemEntity itemEntity && this.items.isSelected() && this.itemLabel.isSelected()) {
                                this.drawRect(event.getContext(), this.id_4456(itemEntity), screenBounds, this.computeColor(this.itemColor.getColor(), itemEntity));
                            } else if (entity instanceof TntEntity && this.tnt.isSelected() && this.tntLabel.isSelected()) {
                                this.drawRect(event.getContext(), "TNT", screenBounds, this.computeColor(this.tntColor.getColor(), entity));
                            }
                        }
                    }
                }
            } finally {
                WorldToScreen.end();
            }
        }
    }

    private void onRender3D(Render3DEvent event) {
        if (mc.player != null && mc.world != null && this.players.isSelected()) {
            for (Entity entity : mc.world.getEntities()) {
                if (entity instanceof PlayerEntity player && this.isValidEntity(entity)) {
                    ColorPair colorPair = this.computeColorPair(player);
                    if (this.option3dBox.isSelected()) {
                        this.drawColorPair(player, colorPair, event.getTickDelta(), event.getMatrices());
                    }

                    if (this.skeleton.isSelected()) {
                        this.drawLine(event.getMatrices(), player, event.getTickDelta(), colorPair.primary);
                    }

                    if (this.eyeLine.isSelected()) {
                        this.id_4623(event.getMatrices(), player, event.getTickDelta(), colorPair.secondary);
                    }
                }
            }
        }
    }

    private boolean id_4589() {
        return !this.players.isSelected() || !this.hpBar.isSelected();
    }

    private void drawColorPair(PlayerEntity player, ColorPair colorPair, float delta, MatrixStack ms) {
        double var5 = MathHelper.lerp(delta, player.prevX, player.getX());
        double var7 = MathHelper.lerp(delta, player.prevY, player.getY());
        double var9 = MathHelper.lerp(delta, player.prevZ, player.getZ());
        Box box = player.getBoundingBox().offset(var5 - player.getX(), var7 - player.getY(), var9 - player.getZ());
        float option3dLineWidth = this.option3dLineWidth.getValue();
        ClientColor b2 = colorPair.primary;
        ClientColor secondary = colorPair.secondary.withAlpha(Math.min(255.0F, b2.getAlpha()));
        ClientColor b = colorPair.primary.interpolate(colorPair.secondary, 0.5F).withAlpha(this.option3dFillAlpha.getValue());
        WorldRenderUtil.beginWorldRendering(false);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        if (option3dLineWidth > 0.0F) {
            RenderSystem.lineWidth(option3dLineWidth);
        }

        ms.push();
        WorldRenderUtil.translateToWorldOrigin(ms);
        Tessellator tessellator = Tessellator.getInstance();
        if (b.getAlpha() > 0.0F) {
            BufferBuilder buffer = tessellator.begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            BoxOutlineRenderer.drawBox(ms, buffer, box, b);
            WorldRenderUtil.drawBuffer(buffer);
        }

        if (option3dLineWidth > 0.0F) {
            BufferBuilder buffer = tessellator.begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
            BoxOutlineRenderer.drawOutline(ms, buffer, box, b2);
            WorldRenderUtil.drawBuffer(buffer);
            RenderSystem.lineWidth(Math.max(0.5F, option3dLineWidth - 0.35F));
            BufferBuilder buffer2 = tessellator.begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
            BoxOutlineRenderer.drawOutline(ms, buffer2, box.expand(0.005), secondary.withAlpha(145.0F));
            WorldRenderUtil.drawBuffer(buffer2);
        }

        ms.pop();
        WorldRenderUtil.endWorldRendering();
        RenderSystem.lineWidth(1.0F);
    }

    private void drawLine(MatrixStack matrices, Vec3d start, Vec3d end, ClientColor color, float lineWidth) {
        Vec3d vec = mc.gameRenderer.getCamera().getPos();
        Vec3d pos1Obj = start.subtract(vec);
        Vec3d pos2Obj = end.subtract(vec);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
        RenderSystem.lineWidth(lineWidth);
        BufferBuilder bufObj = Tessellator.getInstance().begin(DrawMode.LINES, VertexFormats.LINES);
        BoxOutlineRenderer.addLine(matrices, bufObj, pos1Obj, pos2Obj, color);
        BufferRenderer.drawWithGlobalProgram(bufObj.end());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_4623(MatrixStack matrices, PlayerEntity player, float delta, ClientColor color) {
        Vec3d start = new Vec3d(
            MathHelper.lerp(delta, player.prevX, player.getX()),
            MathHelper.lerp(delta, player.prevY, player.getY()) + player.getEyeHeight(player.getPose()),
            MathHelper.lerp(delta, player.prevZ, player.getZ())
        );
        Vec3d vec = player.getRotationVec(delta).multiply(0.85);
        this.drawLine(matrices, start, start.add(vec), color, Math.max(1.0F, this.skeletonWidth.getValue() - 0.8F));
    }

    private void drawRect(ClientDrawContext context, PlayerEntity player, ScreenBounds screenBounds) {
        float width = Math.max(0.5F, this.hpBarWidth.getValue() * 0.5F);
        float var5 = screenBounds.maxY - screenBounds.minY;
        if (!(var5 <= 0.0F)) {
            float x = screenBounds.minX - 2.0F - width;
            float progress = MathHelper.clamp(player.getHealth() / Math.max(1.0F, player.getMaxHealth()), 0.0F, 1.0F);
            ClientColor color = new ClientColor(0.0F, 0.0F, 0.0F, 255.0F);
            ClientColor color2 = new ClientColor(255.0F, 0.0F, 0.0F, 255.0F);
            ClientColor other = new ClientColor(0.0F, 255.0F, 0.0F, 255.0F);
            ClientColor color3 = color2.interpolate(other, progress);
            this.drawRect(context, x - width, screenBounds.minY - width, 1.5F + (width - 0.5F), var5 + 1.5F, color);
            this.drawRect(context, x, screenBounds.minY + var5 * (1.0F - progress), width, var5 * progress + width, color3);
            if (player.getAbsorptionAmount() > 0.0F) {
                float var12 = MathHelper.clamp(player.getAbsorptionAmount() / Math.max(1.0F, player.getMaxHealth()), 0.0F, 0.4F);
                float var13 = var5 * var12;
                this.drawRect(
                    context, x, Math.max(screenBounds.minY, screenBounds.minY + var5 * (1.0F - progress) - var13), width, Math.min(var13, var5), new ClientColor(255.0F, 215.0F, 0.0F, 255.0F)
                );
            }
        }
    }

    private void drawGradientRoundedRect(ClientDrawContext context, float minX, float minY, float maxX, float maxY, ColorPair colorPair) {
        float alpha = this.option2dFillAlpha.getValue();
        if (!(alpha <= 0.0F)) {
            float option2dLineWidth = this.option2dLineWidth.getValue();
            float width = Math.max(0.0F, maxX - minX - option2dLineWidth);
            float height = Math.max(0.0F, maxY - minY - option2dLineWidth);
            if (!(width <= 0.0F) && !(height <= 0.0F)) {
                this.drawGradientRoundedRect(
                    context, minX + option2dLineWidth * 0.5F, minY + option2dLineWidth * 0.5F, width, height, colorPair.primary.withAlpha(alpha), colorPair.secondary.withAlpha(alpha), colorPair.secondary.withAlpha(alpha), colorPair.primary.withAlpha(alpha)
                );
            }
        }
    }

    private ScreenBounds findScreenBounds(Entity entity, float delta) {
        double var3 = MathHelper.lerp((double)delta, entity.prevX, entity.getX());
        double var5 = MathHelper.lerp(delta, entity.prevY, entity.getY());
        double var7 = MathHelper.lerp(delta, entity.prevZ, entity.getZ());
        Box box = entity.getBoundingBox().offset(var3 - entity.getX(), var5 - entity.getY(), var7 - entity.getZ());
        float minX = 3.4028235E38F;
        float minY = 3.4028235E38F;
        float maxX = -3.4028235E38F;
        float maxY = -3.4028235E38F;
        boolean var14 = false;

        for (int i = 0; i < 8; i++) {
            double x = (i & 1) == 0 ? box.minX : box.maxX;
            double y = (i & 2) == 0 ? box.minY : box.maxY;
            double z = (i & 4) == 0 ? box.minZ : box.maxZ;
            Vector2f vector2f = WorldToScreen.computeVector2f(x, y, z);
            if (vector2f.x != 3.4028235E38F && vector2f.y != 3.4028235E38F) {
                var14 = true;
                minX = Math.min(minX, vector2f.x);
                minY = Math.min(minY, vector2f.y);
                maxX = Math.max(maxX, vector2f.x);
                maxY = Math.max(maxY, vector2f.y);
            }
        }

        return var14 ? new ScreenBounds(minX, minY, maxX, maxY) : null;
    }

    private void drawRect(ClientDrawContext context, String text, ScreenBounds screenBounds, ClientColor color) {
        float size = 5.8F;
        float width = MsdfFonts.SEMIBOLD.getWidth(text, size);
        float x = screenBounds.centerX() - width * 0.5F;
        float y = screenBounds.minY - 9.5F;
        this.drawRect(context, x - 3.0F, y - 2.0F, width + 6.0F, 8.5F, new ClientColor(15.0F, 15.0F, 15.0F, 145.0F));
        MsdfTextDrawer.drawText(MsdfFonts.SEMIBOLD, text, size, color.toArgb(), context.getMatrices().peek().getPositionMatrix(), x, y, 0.0F);
    }

    private void drawGradientRoundedRect(ClientDrawContext context, float x, float y, float width, float height, ClientColor primary, ClientColor secondary, ClientColor secondary2, ClientColor primary2) {
        RenderUtil.drawGradientRoundedRect(context.getMatrices(), x, y, width, height, BorderRadius.BORDER_RADIUS, GradientColors.createGradientColors(primary, secondary, secondary2, primary2));
    }

    private ColorPair computeColorPair(Entity entity) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else if (entity instanceof PlayerEntity player && Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString())) {
            ClientColor primary = this.computeColor(this.friendColor.getColor(), entity);
            return new ColorPair(primary, primary.interpolate(ClientColor.BLACK, 0.12F));
        } else if (this.theme.isSelected()) {
            ClientColor primary = ThemeColorSetting.AutoToolModule();
            return new ColorPair(primary, primary.interpolate(ClientColor.COLOR, 0.15F));
        } else if (this.animated.isSelected()) {
            ClientColor primary = this.computeColor(this.computeColor(entity, 0.0F), entity);
            ClientColor secondary = this.computeColor(this.computeColor(entity, 0.28F), entity);
            return new ColorPair(primary, secondary);
        } else {
            ClientColor primary = this.computeColor(this.playerColor.getColor(), entity);
            return new ColorPair(primary, primary.interpolate(ClientColor.BLACK, 0.05F));
        }
    }

    private ClientColor computeColor(ClientColor other, Entity entity) {
        if (entity instanceof LivingEntity entity2 && entity2.hurtTime > 0) {
            float progress = MathHelper.clamp(entity2.hurtTime / 8.0F, 0.0F, 1.0F);
            return ClientColor.fromHex("#ff5050").withAlpha(other.getAlpha()).interpolate(other, progress);
        } else {
            return other;
        }
    }

    private ClientColor computeColor(Entity entity, float var2) {
        double var3 = 0.0;
        double var5 = 0.0;
        float var7 = 0.0F;
        float progress = 0.0F;
        ClientColor color = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        var3 = this.animationSpeed.getValue() * 0.12;
        var5 = System.currentTimeMillis() / 1000.0 * var3
            + entity.getId() * 0.17
            + var2;
        var7 = (float)(
            (
                    Math.sin(
                            var5
                                * 3.141592653589793
                                * 2.0
                        )
                        + 1.0
                )
                * 0.5
        );
        progress = var7 * var7 * (3.0F - 2.0F * var7);
        color = this.playerColor.getColor().interpolate(this.secondaryColor.getColor(), progress);
        return color;
    }

    private boolean isPlayerBoxEnabled() {
        return this.players.isSelected() && this.option3dBox.isSelected();
    }

    private boolean isPlayer2dEnabled() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.players.isSelected() && (this.corner2d.isSelected() || this.full2d.isSelected());
        }
    }

    private boolean id_4605() {
        int var6 = this.players.isSelected() && this.skeleton.isSelected() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 23575;
        }

        return var6 != 0;
    }

    private void drawRect(ClientDrawContext context, float var2, float var3, float var4, float var5, float option2dLineWidth, boolean var7, ClientColor color) {
        float x = Math.min(var2, var2 + var4) - (var4 == 0.0F ? 0.25F : 0.0F);
        float y = Math.min(var3, var3 + var5) - (var5 == 0.0F ? 0.25F : 0.0F);
        float width = var4 == 0.0F ? option2dLineWidth : Math.abs(var4);
        float height = var5 == 0.0F ? option2dLineWidth : Math.abs(var5);
        if (var7) {
            this.drawRect(context, x - option2dLineWidth, y - option2dLineWidth, width + 1.0F, height + 1.0F, color);
        } else {
            this.drawRect(context, x, y, width, height, color);
        }
    }

    private void drawRect(ClientDrawContext context, float x, float y, float width, float height, ClientColor color) {
        context.drawRect(x, y, width, height, color);
    }

    private void id_4610(ClientDrawContext context, ScreenBounds screenBounds, ColorPair colorPair) {
        float minX = screenBounds.minX;
        float minY = screenBounds.minY;
        float maxX = screenBounds.maxX;
        float maxY = screenBounds.maxY;
        float var8 = maxX - minX;
        float var9 = maxY - minY;
        if (!(var8 <= 0.0F) && !(var9 <= 0.0F)) {
            this.drawGradientRoundedRect(context, minX, minY, maxX, maxY, colorPair);
            float option2dLineWidth = Math.max(0.5F, this.option2dLineWidth.getValue());
            float var11 = Math.min(var8, var9) * 0.5F;
            ClientColor color = new ClientColor(0.0F, 0.0F, 0.0F, 255.0F);
            if (this.backdrop.isEnabled()) {
                for (int i = 0; i < 4; i++) {
                    float var14 = (i & 1) == 0 ? minX : maxX;
                    float var15 = (i & 2) == 0 ? minY : maxY;
                    float var16 = (i & 1) == 0 ? 1.0F : -1.0F;
                    float var17 = (i & 2) == 0 ? 1.0F : -1.0F;
                    this.drawRect(context, var14, var15, var16 * var11, 0.0F, option2dLineWidth, true, color);
                    this.drawRect(context, var14, var15, 0.0F, var17 * var11, option2dLineWidth, true, color);
                }
            }

            for (int i = 0; i < 4; i++) {
                float var20 = (i & 1) == 0 ? minX : maxX;
                float var21 = (i & 2) == 0 ? minY : maxY;
                float var22 = (i & 1) == 0 ? 1.0F : -1.0F;
                float var23 = (i & 2) == 0 ? 1.0F : -1.0F;
                ClientColor color2 = (i & 1) == 0 ? colorPair.primary : colorPair.secondary;
                this.drawRect(context, var20, var21, var22 * var11, 0.0F, option2dLineWidth, false, color2);
                this.drawRect(context, var20, var21, 0.0F, var23 * var11, option2dLineWidth, false, color2);
            }
        }
    }
}
