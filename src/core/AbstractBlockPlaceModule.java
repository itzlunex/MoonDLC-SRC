package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.Hand;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public abstract class AbstractBlockPlaceModule extends ModuleBase {
    public final ModeSetting timing = new ModeSetting(this, "Timing");
    public final ModeOption vanilla = new ModeOption(this.timing, "Vanilla");
    public final ModeOption instant = new ModeOption(this.timing, "Instant");
    public final SliderSetting blocksPerAction = new SliderSetting(this, "Blocks Per Action")
        .min(1.0F)
        .max(10.0F)
        .step(1.0F)
        .defaultValue(4.0F);
    public final SliderSetting delayPerAction = new SliderSetting(this, "Delay Per Action", this::Cls_646).min(0.0F).max(20.0F).step(1.0F).defaultValue(0.0F);
    public final BooleanSetting clientLook = new BooleanSetting(this, "Client Look").defaultValue(true);
    public final ModeSetting rotationMode = new ModeSetting(this, "Rotation Mode");
    public final ModeOption grimSilent = new ModeOption(this.rotationMode, "Grim Silent");
    public final ModeOption packet = new ModeOption(this.rotationMode, "Packet");
    public final ModeOption custom = new ModeOption(this.rotationMode, "Custom");
    public final ModeOption none = new ModeOption(this.rotationMode, "None");
    public final ModeSetting customRotationStyle = new ModeSetting(this, "Custom Rotation Style", this::id_3399);
    public final ModeOption silent = new ModeOption(this.customRotationStyle, "Silent");
    public final ModeOption packetOption = new ModeOption(this.customRotationStyle, "Packet");
    public final ModeSetting customMoveCorrection = new ModeSetting(this, "Custom Move Correction", this::id_3400);
    public final ModeOption silentOption = new ModeOption(this.customMoveCorrection, "Silent");
    public final ModeOption direct = new ModeOption(this.customMoveCorrection, "Direct");
    public final ModeOption noneOption = new ModeOption(this.customMoveCorrection, "None");
    public final SliderSetting customYawSpeed = new SliderSetting(this, "Custom Yaw Speed", this::id_3403)
        .min(1.0F)
        .max(180.0F)
        .step(1.0F)
        .defaultValue(180.0F);
    public final SliderSetting customPitchSpeed = new SliderSetting(this, "Custom Pitch Speed", this::id_3405)
        .min(1.0F)
        .max(180.0F)
        .step(1.0F)
        .defaultValue(180.0F);
    public final SliderSetting customYawRandom = new SliderSetting(this, "Custom Yaw Random", this::id_3407)
        .min(0.0F)
        .max(20.0F)
        .step(0.1F)
        .defaultValue(0.0F);
    public final SliderSetting customPitchRandom = new SliderSetting(this, "Custom Pitch Random", this::id_3408)
        .min(0.0F)
        .max(20.0F)
        .step(0.1F)
        .defaultValue(0.0F);
    public final ModeSetting customJitterMode = new ModeSetting(this, "Custom Jitter Mode", this::id_3410);
    public final ModeOption customJitterModeNone = new ModeOption(this.customJitterMode, "None");
    public final ModeOption random = new ModeOption(this.customJitterMode, "Random");
    public final ModeOption sineWave = new ModeOption(this.customJitterMode, "Sine Wave");
    public final ModeOption noise = new ModeOption(this.customJitterMode, "Noise");
    public final SliderSetting customJitterFreq = new SliderSetting(this, "Custom Jitter Freq", this::Cls_631)
        .min(0.1F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    public final SliderSetting customSmoothness = new SliderSetting(this, "Custom Smoothness", this::id_3414)
        .min(0.05F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting customAcceleration = new SliderSetting(this, "Custom Acceleration", this::id_0447)
        .min(0.05F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting customReturnSpeed = new SliderSetting(this, "Custom Return Speed", this::id_3416)
        .min(1.0F)
        .max(180.0F)
        .step(1.0F)
        .defaultValue(180.0F);
    public final SliderSetting customMinPitch = new SliderSetting(this, "Custom Min Pitch", this::id_3417)
        .min(-90.0F)
        .max(90.0F)
        .step(1.0F)
        .defaultValue(-90.0F);
    public final SliderSetting customMaxPitch = new SliderSetting(this, "Custom Max Pitch", this::id_3419)
        .min(-90.0F)
        .max(90.0F)
        .step(1.0F)
        .defaultValue(90.0F);
    public final ModeSetting placeMode = new ModeSetting(this, "Place Mode");
    public final ModeOption placeModePacket = new ModeOption(this.placeMode, "Packet");
    public final ModeOption normal = new ModeOption(this.placeMode, "Normal");
    public final ModeSetting interactMode = new ModeSetting(this, "Interact Mode");
    public final ModeOption grim = new ModeOption(this.interactMode, "Grim");
    public final ModeOption strict = new ModeOption(this.interactMode, "Strict");
    public final ModeOption vanillaOption = new ModeOption(this.interactMode, "Vanilla");
    public final ModeOption airplace = new ModeOption(this.interactMode, "Airplace");
    public final ModeSetting switchMode = new ModeSetting(this, "Switch Mode");
    public final ModeOption switchModeSilent = new ModeOption(this.switchMode, "Silent");
    public final ModeOption normalOption = new ModeOption(this.switchMode, "Normal");
    public final ModeOption alternative = new ModeOption(this.switchMode, "Alternative");
    public final ModeOption switchModeNone = new ModeOption(this.switchMode, "None");
    public final SliderSetting range = new SliderSetting(this, "Range")
        .min(1.0F)
        .max(6.0F)
        .step(0.1F)
        .defaultValue(4.1F);
    public final SliderSetting wallRange = new SliderSetting(this, "Wall Range")
        .min(1.0F)
        .max(6.0F)
        .step(0.1F)
        .defaultValue(4.2F);
    public final BooleanSetting throughWalls = new BooleanSetting(this, "Through Walls").defaultValue(true);
    public final BooleanSetting alternativeBlock = new BooleanSetting(this, "Alternative Block").defaultValue(false);
    public final BlockListSetting alternativeBlocks = new BlockListSetting(this, "Alternative Blocks", this::Cls_788).findBlockListSetting(Blocks.OAK_PLANKS);
    public final MultiSelectSetting pause = new MultiSelectSetting(this, "Pause");
    public final MultiSelectOption mining = new MultiSelectOption(this.pause, "Mining").select();
    public final MultiSelectOption eating = new MultiSelectOption(this.pause, "Eating").select();
    public final MultiSelectOption inventory = new MultiSelectOption(this.pause, "Inventory").select();
    public final MultiSelectOption onFlag = new MultiSelectOption(this.pause, "On Flag").select();
    public final ModeSetting renderMode = new ModeSetting(this, "Render Mode");
    public final ModeOption both = new ModeOption(this.renderMode, "Both");
    public final ModeOption outline = new ModeOption(this.renderMode, "Outline");
    public final ModeOption fill = new ModeOption(this.renderMode, "Fill");
    public final ModeOption renderModeNone = new ModeOption(this.renderMode, "None");
    public final ModeSetting renderAnimation = new ModeSetting(this, "Render Animation");
    public final ModeOption fade = new ModeOption(this.renderAnimation, "Fade");
    public final ModeOption slide = new ModeOption(this.renderAnimation, "Slide");
    public final ModeOption renderAnimationNone = new ModeOption(this.renderAnimation, "None");
    public final BooleanSetting syncColors = new BooleanSetting(this, "Sync Colors").defaultValue(false);
    public final ColorSetting fillColor = new ColorSetting(this, "Fill Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    public final ColorSetting outlineColor = new ColorSetting(this, "Outline Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    protected long time = 0L;
    protected final List<PlacedBlockHighlight> placedBlockHighlights = new CopyOnWriteArrayList<>();
    protected float id_3454 = 0.0F;
    protected float id_0449 = 0.0F;
    public static int selectedSlot3;
    private final EventListener<PlaceSlotRestoreEvent> placeSlotRestoreListener = AbstractBlockPlaceModule::onPlaceSlotRestore;
    protected int id_3458 = 0;
    protected long lastTime = 0L;
    protected boolean id_0511 = false;
    private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_3463 = -1229128525;
    private static final int id_3464 = 233879412;

    @Override
    public void onEnable() {
        this.id_3458 = 0;
        this.id_0511 = false;
        this.time = 0L;
        this.id_3454 = 0.0F;
        this.id_0449 = 0.0F;
        super.onEnable();
    }

    @Override
    public void onDisable() {
        restoreSlot();
        this.id_3458 = 0;
        this.id_0511 = false;
        this.id_3454 = 0.0F;
        this.id_0449 = 0.0F;
        super.onDisable();
    }

    private void addQuad(
        BufferBuilder buffer,
        Matrix4f matrix,
        double x,
        double y,
        double z,
        double x2,
        double y2,
        double z2,
        double x3,
        double y3,
        double z3,
        double x4,
        double y4,
        double z4,
        ClientColor color
    ) {
        int red = (int)color.getRed();
        int green = (int)color.getGreen();
        int blue = (int)color.getBlue();
        int alpha = (int)color.getAlpha();
        buffer.vertex(matrix, (float)x, (float)y, (float)z).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x2, (float)y2, (float)z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x3, (float)y3, (float)z3).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x4, (float)y4, (float)z4).color(red, green, blue, alpha);
    }

    private boolean id_3399() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.rotationMode.isSelected("Custom");
        }
    }

    public static void restoreSlot() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null) {
            if (selectedSlot3 != -1) {
                int selectedSlot32 = selectedSlot3;
                selectedSlot3 = -1;
                id_3472(selectedSlot32);
            }
        }
    }

    private boolean id_3400() {
        return !this.rotationMode.isSelected("Custom");
    }

    private boolean id_3403() {
        return !this.rotationMode.isSelected("Custom");
    }

    private boolean id_3408() {
        return !this.rotationMode.isSelected("Custom");
    }

    private boolean Cls_631() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.rotationMode.isSelected("Custom") || this.customJitterMode.isSelected("None") || this.customJitterMode.isSelected("Random");
        }
    }

    private boolean id_3410() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.rotationMode.isSelected("Custom");
        }
    }

    private boolean id_3405() {
        return !this.rotationMode.isSelected("Custom");
    }

    private boolean id_3407() {
        int var6 = !this.rotationMode.isSelected("Custom") ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 46028;
        }

        return var6 != 0;
    }

    private boolean id_3416() {
        return !this.rotationMode.isSelected("Custom");
    }

    private boolean id_3417() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.rotationMode.isSelected("Custom");
        }
    }

    private boolean id_3414() {
        return !this.rotationMode.isSelected("Custom");
    }

    private boolean id_0447() {
        int var5 = !this.rotationMode.isSelected("Custom") ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 30515;
        }

        return var5 != 0;
    }

    private boolean id_3419() {
        return !this.rotationMode.isSelected("Custom");
    }

    private boolean Cls_788() {
        return !this.alternativeBlock.isEnabled();
    }

    private static boolean isSpectator(LivingEntity entity) {
        int var5 = !entity.isSpectator() && entity.isAlive() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 49515;
        }

        return var5 != 0;
    }

    private EndCrystalEntity computeEndCrystalEntity(BlockPos pos) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            return null;
        }

        Box box = new Box(pos);
        List entitiesByClass = client.world.getEntitiesByClass(EndCrystalEntity.class, box, AbstractBlockPlaceModule::id_3474);
        return entitiesByClass.isEmpty() ? null : (EndCrystalEntity)entitiesByClass.get(0);
    }

    protected boolean id_3475(BlockPos pos) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            int var10 = 0;
            if (LauncherSession.getStateCode() == 0) {
                var10 = 0 ^ 28979;
            }

            return var10 != 0;
        } else {
            Box box = new Box(pos);
            List entitiesByClass = client.world.getEntitiesByClass(LivingEntity.class, box, AbstractBlockPlaceModule::isSpectator);
            return !entitiesByClass.isEmpty();
        }
    }

    private static boolean id_3474(EndCrystalEntity endCrystalEntity) {
        return true;
    }

    private void onPacketReceive(PacketReceiveEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            String text = null;
            if (event.getPacket() instanceof GameMessageS2CPacket packet) {
                text = packet.content().getString();
            } else if (event.getPacket() instanceof ProfilelessChatMessageS2CPacket packet2) {
                text = packet2.message().getString();
            }

            if (text != null) {
                String text2 = text.toLowerCase(Locale.ROOT);
                String text3 = client.player.getName().getString().toLowerCase(Locale.ROOT);
                if (text2.contains(text3) && (text2.contains("failed") || text2.contains("flagged")) && this.onFlag.isSelected()) {
                    long now = System.currentTimeMillis();
                    if (now - this.lastTime > 10000L) {
                        this.id_3458 = 0;
                    }

                    this.id_3458++;
                    this.lastTime = now;
                    Moondlc.getInstance().getNotificationManager().add(NotificationType.INFO, "Flag detected! (" + this.id_3458 + "/3)");
                    if (this.id_3458 >= 3) {
                        this.id_0511 = true;
                        Moondlc.getInstance()
                            .getNotificationManager()
                            .add(NotificationType.DISABLED, "Pausing placement for 5 seconds due to repeated flags!");
                    }
                }
            }
        }
    }

    private void onRender3D(Render3DEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null && !this.renderMode.isSelected("None")) {
            long now = System.currentTimeMillis();
            long var5 = 500L;
            this.placedBlockHighlights.removeIf(x -> AbstractBlockPlaceModule.id_3477(now, var5, x));
            MatrixStack matrices = event.getMatrices();
            Vec3d pos = client.gameRenderer.getCamera().getPos();
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);

            for (PlacedBlockHighlight placedBlockHighlight : this.placedBlockHighlights) {
                double var12 = now - placedBlockHighlight.lastTime;
                double var14 = var12 / var5;
                float var16 = placedBlockHighlight.id_3478 && this.fade.isSelected() ? (float)(1.0 - var14) : 1.0F;
                Box box = new Box(placedBlockHighlight.pos);
                if (placedBlockHighlight.id_3478 && this.slide.isSelected()) {
                    double x = 0.5 * var14;
                    box = box.shrink(x, x, x);
                }

                Box box2 = box.offset(-pos.x, -pos.y, -pos.z);
                ClientColor color = placedBlockHighlight.color;
                ClientColor color2 = placedBlockHighlight.color2;
                if (var16 < 1.0F) {
                    color = color.withAlpha(color.getAlpha() * var16);
                    color2 = color2.withAlpha(color2.getAlpha() * var16);
                }

                if (color.getAlpha() > 0.0F) {
                    BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                    this.addQuad(
                        buffer,
                        positionMatrix,
                        box2.minX,
                        box2.minY,
                        box2.minZ,
                        box2.maxX,
                        box2.minY,
                        box2.minZ,
                        box2.maxX,
                        box2.maxY,
                        box2.minZ,
                        box2.minX,
                        box2.maxY,
                        box2.minZ,
                        color
                    );
                    this.addQuad(
                        buffer,
                        positionMatrix,
                        box2.minX,
                        box2.minY,
                        box2.maxZ,
                        box2.maxX,
                        box2.minY,
                        box2.maxZ,
                        box2.maxX,
                        box2.maxY,
                        box2.maxZ,
                        box2.minX,
                        box2.maxY,
                        box2.maxZ,
                        color
                    );
                    this.addQuad(
                        buffer,
                        positionMatrix,
                        box2.minX,
                        box2.minY,
                        box2.minZ,
                        box2.minX,
                        box2.minY,
                        box2.maxZ,
                        box2.minX,
                        box2.maxY,
                        box2.maxZ,
                        box2.minX,
                        box2.maxY,
                        box2.minZ,
                        color
                    );
                    this.addQuad(
                        buffer,
                        positionMatrix,
                        box2.maxX,
                        box2.minY,
                        box2.minZ,
                        box2.maxX,
                        box2.minY,
                        box2.maxZ,
                        box2.maxX,
                        box2.maxY,
                        box2.maxZ,
                        box2.maxX,
                        box2.maxY,
                        box2.minZ,
                        color
                    );
                    this.addQuad(
                        buffer,
                        positionMatrix,
                        box2.minX,
                        box2.minY,
                        box2.minZ,
                        box2.maxX,
                        box2.minY,
                        box2.minZ,
                        box2.maxX,
                        box2.minY,
                        box2.maxZ,
                        box2.minX,
                        box2.minY,
                        box2.maxZ,
                        color
                    );
                    this.addQuad(
                        buffer,
                        positionMatrix,
                        box2.minX,
                        box2.maxY,
                        box2.minZ,
                        box2.maxX,
                        box2.maxY,
                        box2.minZ,
                        box2.maxX,
                        box2.maxY,
                        box2.maxZ,
                        box2.minX,
                        box2.maxY,
                        box2.maxZ,
                        color
                    );
                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                }

                if (color2.getAlpha() > 0.0F) {
                    RenderSystem.lineWidth(1.5F);
                    BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
                    this.addLine(buffer, positionMatrix, box2.minX, box2.minY, box2.minZ, box2.maxX, box2.minY, box2.minZ, color2);
                    this.addLine(buffer, positionMatrix, box2.maxX, box2.minY, box2.minZ, box2.maxX, box2.minY, box2.maxZ, color2);
                    this.addLine(buffer, positionMatrix, box2.maxX, box2.minY, box2.maxZ, box2.minX, box2.minY, box2.maxZ, color2);
                    this.addLine(buffer, positionMatrix, box2.minX, box2.minY, box2.maxZ, box2.minX, box2.minY, box2.minZ, color2);
                    this.addLine(buffer, positionMatrix, box2.minX, box2.maxY, box2.minZ, box2.maxX, box2.maxY, box2.minZ, color2);
                    this.addLine(buffer, positionMatrix, box2.maxX, box2.maxY, box2.minZ, box2.maxX, box2.maxY, box2.maxZ, color2);
                    this.addLine(buffer, positionMatrix, box2.maxX, box2.maxY, box2.maxZ, box2.minX, box2.maxY, box2.maxZ, color2);
                    this.addLine(buffer, positionMatrix, box2.minX, box2.maxY, box2.maxZ, box2.minX, box2.maxY, box2.minZ, color2);
                    this.addLine(buffer, positionMatrix, box2.minX, box2.minY, box2.minZ, box2.minX, box2.maxY, box2.minZ, color2);
                    this.addLine(buffer, positionMatrix, box2.maxX, box2.minY, box2.minZ, box2.maxX, box2.maxY, box2.minZ, color2);
                    this.addLine(buffer, positionMatrix, box2.minX, box2.minY, box2.maxZ, box2.minX, box2.maxY, box2.maxZ, color2);
                    this.addLine(buffer, positionMatrix, box2.maxX, box2.minY, box2.maxZ, box2.maxX, box2.maxY, box2.maxZ, color2);
                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                    RenderSystem.lineWidth(1.0F);
                }
            }

            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            this.placedBlockHighlights.clear();
        }
    }

    private static void onPlaceSlotRestore(PlaceSlotRestoreEvent event) {
        restoreSlot();
    }

    protected boolean id_3483() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.world != null) {
            if (this.onFlag.isSelected() && this.id_0511) {
                if (System.currentTimeMillis() - this.lastTime <= 5000L) {
                    return true;
                }

                this.id_0511 = false;
                this.id_3458 = 0;
                Moondlc.getInstance().getNotificationManager().add(NotificationType.ENABLED, "Resuming placement after flag cooldown.");
            }

            if (this.inventory.isSelected() && client.currentScreen != null) {
                return true;
            } else {
                return this.eating.isSelected() && EntityUtil.isUsingItem() ? true : this.mining.isSelected() && client.interactionManager != null && client.interactionManager.isBreakingBlock();
            }
        } else {
            return true;
        }
    }

    private void sendFullPacket() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            client.player
                .networkHandler
                .sendPacket(
                    new Full(
                        client.player.getX(),
                        client.player.getY(),
                        client.player.getZ(),
                        client.player.getYaw(),
                        client.player.getPitch(),
                        client.player.isOnGround(),
                        client.player.horizontalCollision
                    )
                );
        }
    }

    protected boolean id_3487(List distinct, List list2, boolean var3) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) {
            return false;
        }

        if (!distinct.isEmpty() && !list2.isEmpty() && !this.id_3483()) {
            long time = client.world.getTime();
            if (time < this.time) {
                this.time = 0L;
            }

            if (this.timing.isSelected("Vanilla") && (float)(time - this.time) < this.delayPerAction.getValue()) {
                return false;
            }

            int selectedSlot = client.player.getInventory().selectedSlot;
            int selectedSlot2 = selectedSlot;
            int var9 = 0;
            boolean var10 = false;
            ArrayList<BlockPos> poses = new ArrayList<BlockPos>(distinct);
            ArrayList f = new ArrayList();

            boolean var13;
            do {
                var13 = false;
                ArrayList list = new ArrayList();

                for (BlockPos pos : poses) {
                    if (var9 >= this.blocksPerAction.getValue() || var3 && this.rotationMode.isSelected("Grim Silent") && !this.timing.isSelected("Instant") && var9 >= 1) {
                        break;
                    }

                    if (!client.world.getBlockState(pos).isReplaceable()) {
                        list.add(pos);
                    } else {
                        EndCrystalEntity entity = this.computeEndCrystalEntity(pos);
                        if (entity != null) {
                            PlayerInteractEntityC2SPacket packet = PlayerInteractEntityC2SPacket.attack(entity, client.player.isSneaking());
                            client.player.networkHandler.sendPacket(packet);
                            client.player.swingHand(Hand.MAIN_HAND);
                        } else {
                            List list3 = list2;
                            if (this.alternativeBlock.isEnabled() && !BlockPlaceHelper.id_3418(pos)) {
                                list3 = this.alternativeBlocks.getBlocks();
                            }

                            int a2 = this.id_3489(list3);
                            if (a2 != -1) {
                                if (selectedSlot2 != a2 && !this.switchMode.isSelected("None")) {
                                    if (this.switchMode.isSelected("Silent")) {
                                        selectedSlot3 = selectedSlot;
                                        var10 = true;
                                    } else if (this.switchMode.isSelected("Normal")) {
                                    } else {
                                        this.switchToBlock(a2, list3);
                                        var10 = true;
                                    }

                                    selectedSlot2 = a2;
                                }

                                ItemSwapMode b = this.getItemSwapMode();
                                PlacementSwing c = PlacementSwing.PLACEMENT_SWING;
                                PlacementRotation placementRotation = BlockPlaceHelper.computePlacementRotation(pos, a2, b, c, this.range.getValue(), this.range.getValue(), f, this.throughWalls.isEnabled());
                                if (placementRotation != null) {
                                    if (var3) {
                                        if (this.rotationMode.isSelected("Grim Silent")) {
                                            BlockPlaceUtil.updateOverrideYaw(placementRotation.yaw(), placementRotation.pitch());
                                            if (this.clientLook.isEnabled()) {
                                                RotationAngles rotation = new RotationAngles(placementRotation.yaw(), placementRotation.pitch());
                                                Moondlc.getInstance().getRotationHandler().rotate(rotation, MovementCorrection.SILENT, 180.0F, 180.0F, 180.0F, TaskPriority.VERY_HIGH);
                                            }
                                        } else if (this.rotationMode.isSelected("Packet")) {
                                            if (this.clientLook.isEnabled()) {
                                                RotationAngles rotation = new RotationAngles(placementRotation.yaw(), placementRotation.pitch());
                                                Moondlc.getInstance().getRotationHandler().rotate(rotation, MovementCorrection.SILENT, 180.0F, 180.0F, 180.0F, TaskPriority.VERY_HIGH);
                                            }

                                            this.sendFullPacket(placementRotation.yaw(), placementRotation.pitch());
                                        } else if (this.rotationMode.isSelected("Custom")) {
                                            float yaw = placementRotation.yaw();
                                            float pitch = placementRotation.pitch();
                                            if (client.player != null) {
                                                float a = client.player.getYaw();
                                                float pitch2 = client.player.getPitch();
                                                float var27 = AngleUtil.angleDifference(a, yaw);
                                                float var28 = pitch - pitch2;
                                                float customYawSpeed = this.customYawSpeed.getValue();
                                                float customPitchSpeed = this.customPitchSpeed.getValue();
                                                float customAcceleration = this.customAcceleration.getValue();
                                                this.id_3454 = Math.min(customYawSpeed, this.id_3454 + customYawSpeed * customAcceleration);
                                                this.id_0449 = Math.min(customPitchSpeed, this.id_0449 + customPitchSpeed * customAcceleration);
                                                if (Math.abs(var27) < 1.0F) {
                                                    this.id_3454 = 0.0F;
                                                }

                                                if (Math.abs(var28) < 1.0F) {
                                                    this.id_0449 = 0.0F;
                                                }

                                                float var32 = Math.max(-this.id_3454, Math.min(this.id_3454, var27));
                                                float var33 = Math.max(-this.id_0449, Math.min(this.id_0449, var28));
                                                float customSmoothness = this.customSmoothness.getValue();
                                                var32 *= customSmoothness;
                                                var33 *= customSmoothness;
                                                float var35 = 0.0F;
                                                float var36 = 0.0F;
                                                float customYawRandom = this.customYawRandom.getValue();
                                                float customPitchRandom = this.customPitchRandom.getValue();
                                                if (this.customJitterMode.isSelected("Random")) {
                                                    if (customYawRandom > 0.0F) {
                                                        var35 = (float)ThreadLocalRandom.current().nextDouble(-customYawRandom, customYawRandom);
                                                    }

                                                    if (customPitchRandom > 0.0F) {
                                                        var36 = (float)ThreadLocalRandom.current().nextDouble(-customPitchRandom, customPitchRandom);
                                                    }
                                                } else if (this.customJitterMode.isSelected("Sine Wave")) {
                                                    float var39 = (float)(System.currentTimeMillis() % 100000L) * 0.001F * this.customJitterFreq.getValue();
                                                    var35 = (float)Math.sin(var39) * customYawRandom;
                                                    var36 = (float)Math.cos(var39 * 1.2F) * customPitchRandom;
                                                } else if (this.customJitterMode.isSelected("Noise")) {
                                                    float var54 = (float)(System.currentTimeMillis() % 100000L) * 0.001F * this.customJitterFreq.getValue();
                                                    var35 = (float)(Math.sin(var54) * Math.sin(var54 * 1.567F) + Math.cos(var54 * 0.345F)) * 0.5F * customYawRandom;
                                                    var36 = (float)(Math.cos(var54 * 0.987F) * Math.sin(var54 * 1.234F) + Math.sin(var54 * 0.456F))
                                                        * 0.5F
                                                        * customPitchRandom;
                                                }

                                                var32 += var35;
                                                var33 += var36;
                                                yaw = a + var32;
                                                pitch = Math.max(this.customMinPitch.getValue(), Math.min(this.customMaxPitch.getValue(), pitch2 + var33));
                                            }

                                            MovementCorrection movementCorrection = MovementCorrection.SILENT;
                                            if (this.customMoveCorrection.isSelected("Direct")) {
                                                movementCorrection = MovementCorrection.TARGETED;
                                            } else if (this.customMoveCorrection.isSelected("None")) {
                                                movementCorrection = MovementCorrection.NONE;
                                            }

                                            if (this.customRotationStyle.isSelected("Silent")) {
                                                BlockPlaceUtil.updateOverrideYaw(yaw, pitch);
                                                if (this.clientLook.isEnabled()) {
                                                    RotationAngles rotation = new RotationAngles(yaw, pitch);
                                                    Moondlc.getInstance()
                                                        .getRotationHandler()
                                                        .rotate(rotation, movementCorrection, this.customYawSpeed.getValue(), this.customPitchSpeed.getValue(), this.customReturnSpeed.getValue(), TaskPriority.VERY_HIGH);
                                                }
                                            } else if (this.customRotationStyle.isSelected("Packet")) {
                                                if (this.clientLook.isEnabled()) {
                                                    RotationAngles rotation = new RotationAngles(yaw, pitch);
                                                    Moondlc.getInstance()
                                                        .getRotationHandler()
                                                        .rotate(rotation, movementCorrection, this.customYawSpeed.getValue(), this.customPitchSpeed.getValue(), this.customReturnSpeed.getValue(), TaskPriority.VERY_HIGH);
                                                }

                                                this.sendFullPacket(yaw, pitch);
                                            }
                                        }
                                    }

                                    this.placeBlock(placementRotation.hitResult());
                                    var9++;
                                    var13 = true;
                                    f.add(pos);
                                    list.add(pos);
                                    if (var3 && (this.rotationMode.isSelected("Packet") || this.rotationMode.isSelected("Custom") && this.customRotationStyle.isSelected("Packet"))) {
                                        this.sendFullPacket(client.player.getYaw(), client.player.getPitch());
                                    }

                                    if (!this.renderMode.isSelected("None")) {
                                        boolean var43 = this.renderMode.isSelected("Both") || this.renderMode.isSelected("Fill");
                                        boolean var44 = this.renderMode.isSelected("Both") || this.renderMode.isSelected("Outline");
                                        ClientColor color = var43 ? this.fillColor.getColor() : new ClientColor(0.0F, 0.0F, 0.0F, 0.0F);
                                        ClientColor color2 = var44 ? this.outlineColor.getColor() : new ClientColor(0.0F, 0.0F, 0.0F, 0.0F);
                                        this.placedBlockHighlights.add(new PlacedBlockHighlight(pos, color, color2, !this.renderAnimation.isSelected("None")));
                                    }
                                }
                            }
                        }
                    }
                }

                poses.removeAll(list);
            } while (!(var9 >= this.blocksPerAction.getValue()) && (!var3 || !this.rotationMode.isSelected("Grim Silent") || this.timing.isSelected("Instant") || var9 < 1) && var13 && !poses.isEmpty());

            if (var10 && selectedSlot2 != selectedSlot && !this.switchMode.isSelected("Silent")) {
                this.switchBack(selectedSlot);
            }

            if (var9 > 0) {
                this.time = time;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    protected boolean placeBlocks(List distinct, List list) {
        return this.id_3487(distinct, list, true);
    }

    private int id_3502(List list) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            int var10 = -1;
            if (LauncherSession.getStateCode() == 0) {
                var10 = ~'꧙';
            }

            return var10;
        } else {
            for (int index = 9; index <= 44; index++) {
                ItemStack stack = client.player.currentScreenHandler.getSlot(index).getStack();
                if (!stack.isEmpty() && stack.getItem() instanceof BlockItem blockItem && list.contains(blockItem.getBlock())) {
                    return index;
                }
            }

            return -1;
        }
    }

    private void switchToBlock(int selectedSlot, List list) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null) {
            if (this.switchMode.isSelected("Alternative")) {
                int slotId = this.id_3502(list);
                if (slotId != -1) {
                    client.interactionManager.clickSlot(client.player.currentScreenHandler.syncId, slotId, 0, SlotActionType.SWAP, client.player);
                    client.player.getInventory().selectedSlot = 0;
                }
            } else {
                client.player.getInventory().selectedSlot = selectedSlot;
                client.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(selectedSlot));
            }
        }
    }

    private static Packet createPacket(BlockHitResult blockHitResult, int sequence) {
        return new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockHitResult, sequence);
    }

    private void switchBack(int selectedSlot) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null) {
            if (this.switchMode.isSelected("Alternative")) {
                client.interactionManager.clickSlot(client.player.currentScreenHandler.syncId, selectedSlot, 0, SlotActionType.SWAP, client.player);
            } else {
                client.player.getInventory().selectedSlot = selectedSlot;
                client.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(selectedSlot));
            }
        }
    }

    private void placeBlock(BlockHitResult hitResult) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null) {
            Block block = client.world.getBlockState(hitResult.getBlockPos()).getBlock();
            boolean var4 = BlockPlaceUtil.isInteractableBlock(block) && !client.player.isSneaking();
            if (var4) {
                client.player.networkHandler.sendPacket(new ClientCommandC2SPacket(client.player, Mode.PRESS_SHIFT_KEY));
            }

            if (!this.placeMode.isSelected("Packet") && !this.switchMode.isSelected("Silent")) {
                client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, hitResult);
            } else {
                SequencedPacketUtil.sendSequenced(varSeq -> createPacket(hitResult, varSeq));
            }

            client.player.swingHand(Hand.MAIN_HAND);
            if (var4) {
                client.player.networkHandler.sendPacket(new ClientCommandC2SPacket(client.player, Mode.RELEASE_SHIFT_KEY));
            }
        }
    }

    protected int id_3489(List list) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return -1;
        }

        for (int i = 0; i <= 8; i++) {
            ItemStack stack = client.player.getInventory().getStack(i);
            if (!stack.isEmpty() && stack.getItem() instanceof BlockItem blockItem && list.contains(blockItem.getBlock())) {
                return i;
            }
        }

        return -1;
    }

    private void sendFullPacket(float yaw, float pitch) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            client.player
                .networkHandler
                .sendPacket(
                    new Full(
                        client.player.getX(),
                        client.player.getY(),
                        client.player.getZ(),
                        yaw,
                        pitch,
                        client.player.isOnGround(),
                        client.player.horizontalCollision
                    )
                );
        }
    }

    private void addLine(BufferBuilder buffer, Matrix4f matrix, double x, double y, double z, double x2, double y2, double z2, ClientColor color2) {
        int red = (int)color2.getRed();
        int green = (int)color2.getGreen();
        int blue = (int)color2.getBlue();
        int alpha = (int)color2.getAlpha();
        buffer.vertex(matrix, (float)x, (float)y, (float)z).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x2, (float)y2, (float)z2).color(red, green, blue, alpha);
    }

    private static void id_3472(int selectedSlot32) {
    }

    private static boolean id_3477(long now, long var2, PlacedBlockHighlight x) {
        return now - x.lastTime > var2;
    }

    private boolean Cls_646() {
        return !this.timing.isSelected("Vanilla");
    }

    protected ItemSwapMode getItemSwapMode() {
        ItemSwapMode grim = null;

        if (this.interactMode.isSelected("Grim")) {
            grim = ItemSwapMode.GRIM;
        } else if (this.interactMode.isSelected("Strict")) {
            grim = ItemSwapMode.STRICT;
        } else if (!this.interactMode.isSelected("Vanilla")) {
            grim = ItemSwapMode.NONE;
        } else {
            grim = ItemSwapMode.VANILLA;
        }

        return grim;
    }
}
