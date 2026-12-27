package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "FreeCam", category = ModuleCategory.RENDER, desc = "Detaches the camera from your player")
public class FreeCamModule extends ModuleBase {
    private static FreeCamModule instance;
    public final SliderSetting speed = new SliderSetting(this, "Speed")
        .min(0.1F)
        .max(5.0F)
        .step(0.05F)
        .defaultValue(0.85F);
    public final SliderSetting motionY = new SliderSetting(this, "Motion Y")
        .min(0.1F)
        .max(5.0F)
        .step(0.05F)
        .defaultValue(0.3F);
    public final BooleanSetting noChunkCull = new BooleanSetting(this, "No Chunk Cull").defaultValue(false);
    public final ModeSetting renderPosition = new ModeSetting(this, "Render Position");
    public final ModeOption hitbox = new ModeOption(this.renderPosition, "Hitbox").select();
    public final ModeOption player = new ModeOption(this.renderPosition, "Player");
    public final ColorSetting hitboxFill = new ColorSetting(this, "Hitbox Fill", this::id_2105)
        .defaultColor(
            new ClientColor(
                255.0F,
                50.0F,
                150.0F,
                100.0F
            )
        );
    public final ColorSetting hitboxOutline = new ColorSetting(this, "Hitbox Outline", this::id_2107)
        .defaultColor(
            new ClientColor(
                50.0F,
                150.0F,
                255.0F,
                255.0F
            )
        );
    private boolean hasNoGravity;
    private boolean bobView;
    private boolean onGround;
    private float yaw;
    private float pitch;
    private float yaw3;
    private float pitch3;
    private double x;
    private double eyeY;
    private double z;
    private double x2;
    private double eyeY2;
    private double z2;
    private float yaw2;
    private float pitch2;
    private final EventListener<MoveFixEvent> moveFixListener = FreeCamModule::onMoveFix;
    private final EventListener<DisconnectEvent> disconnectListener = this::onDisconnect;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_2128 = -160290377;
    private static final int id_2129 = 1038713110;

    public FreeCamModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null) {
            this.hasNoGravity = mc.player.hasNoGravity();
            mc.player.setNoGravity(true);
            this.bobView = (Boolean)mc.options.getBobView().getValue();
            mc.options.getBobView().setValue(false);
            if (this.noChunkCull.isEnabled()) {
                mc.chunkCullingEnabled = false;
            }

            this.yaw = mc.player.getYaw();
            this.pitch = mc.player.getPitch();
            this.yaw3 = this.yaw;
            this.pitch3 = this.pitch;
            this.x = mc.player.getX();
            this.eyeY = mc.player.getEyeY();
            this.z = mc.player.getZ();
            this.x2 = this.x;
            this.eyeY2 = this.eyeY;
            this.z2 = this.z;
            this.onGround = mc.player.isOnGround();
            this.yaw2 = mc.player.getYaw();
            this.pitch2 = mc.player.getPitch();
            mc.player.setVelocity(Vec3d.ZERO);
        } else {
            this.setEnabledSilently(false);
        }
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null) {
            mc.player.setNoGravity(this.hasNoGravity);
            mc.player.setVelocity(Vec3d.ZERO);
        }

        mc.options.getBobView().setValue(this.bobView);
        mc.chunkCullingEnabled = true;
    }

    private double lerp(double yaw3, double yaw, float tickDelta) {
        double var6 = 0.0;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        var6 = yaw3 + (yaw - yaw3) * tickDelta;
        return var6;
    }

    public float id_2138() {
        return (float)this.lerp(this.yaw3, this.yaw, mc.getRenderTickCounter().getTickDelta(true));
    }

    public float id_2139() {
        return (float)this.lerp((double)this.pitch3, (double)this.pitch, mc.getRenderTickCounter().getTickDelta(true));
    }

    public float getPitch2() {
        return this.pitch2;
    }

    public Vec3d getPosition() {
        return this.getPos();
    }

    public float getYaw2() {
        return this.yaw2;
    }

    public boolean id_2147() {
        return mc.player != null;
    }

    public boolean id_2148() {
        return this.isEnabled() && this.renderPosition.getSelected() == this.player;
    }

    public boolean isOnGround() {
        return this.onGround;
    }

    public static FreeCamModule getInstance() {
        return instance;
    }

    public double id_2171() {
        return this.lerp(this.x2, this.x, mc.getRenderTickCounter().getTickDelta(true));
    }

    public double Cls_323() {
        return this.lerp(this.z2, this.z, mc.getRenderTickCounter().getTickDelta(true));
    }

    public boolean id_0542() {
        if (mc.player == null) {
            return false;
        }

        Vec3d position2 = BlockPlaceUtil.computePosition(mc.player);
        Vec3d position = new Vec3d(this.x, this.eyeY, this.z);
        return position2.squaredDistanceTo(position) > 1.0;
    }

    public double id_2173() {
        return this.lerp(this.eyeY2, this.eyeY, mc.getRenderTickCounter().getTickDelta(true));
    }

    private void onRender3D(Render3DEvent event) {
        if (mc.player != null && this.renderPosition.getSelected() == this.hitbox) {
            Box box = mc.player.getBoundingBox();
            WorldRenderUtil.beginWorldRendering(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            MatrixStack ms = event.getMatrices();
            ms.push();
            WorldRenderUtil.translateToWorldOrigin(ms);
            Tessellator tessellator = Tessellator.getInstance();
            ClientColor b = this.hitboxFill.getColor();
            ClientColor b2 = this.hitboxOutline.getColor();
            if (b.getAlpha() > 0.0F) {
                BufferBuilder buffer = tessellator.begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                BoxOutlineRenderer.drawBox(ms, buffer, box, b);
                WorldRenderUtil.drawBuffer(buffer);
            }

            if (b2.getAlpha() > 0.0F) {
                RenderSystem.lineWidth(2.0F);
                BufferBuilder buffer = tessellator.begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
                BoxOutlineRenderer.drawOutline(ms, buffer, box, b2);
                WorldRenderUtil.drawBuffer(buffer);
            }

            ms.pop();
            WorldRenderUtil.endWorldRendering();
            RenderSystem.lineWidth(1.0F);
        }
    }

    private void id_2179(Vec3d pos) {
        if (!LauncherSession.isTampered()) {
            float[] values = BlockPlaceUtil.calculateRotations(BlockPlaceUtil.computePosition(mc.player), pos);
            this.yaw2 = values[0];
            this.pitch2 = values[1];
            return;
        }

        throw null;
    }

    private void onTick(TickEvent event) {
        if (LauncherSession.isVerified()) {
            if (mc.player != null) {
                block1: {
                    if (mc.options.useKey.isPressed()) {
                        if (!mc.player.getMainHandStack().isOf(Items.ENDER_PEARL)) {
                            if (!mc.player.getOffHandStack().isOf(Items.ENDER_PEARL)) {
                                break block1;
                            }
                        }

                        this.setEnabledSilently(false);
                        return;
                    }
                }

                mc.player.setNoGravity(true);
                if (mc.player.getVelocity().lengthSquared() < 0.001) {
                    mc.player.setVelocity(Vec3d.ZERO);
                }

                if (mc.player.isOnGround() != this.onGround) {
                    this.onGround = mc.player.isOnGround();
                }

                this.yaw3 = this.yaw;
                this.pitch3 = this.pitch;
                this.yaw = mc.player.getYaw();
                this.pitch = mc.player.getPitch();
                this.x2 = this.x;
                this.eyeY2 = this.eyeY;
                this.z2 = this.z;
                this.id_2180();
                if (!this.id_0542()) {
                    this.yaw2 = this.yaw;
                    this.pitch2 = this.pitch;
                    return;
                }

                block2: {
                    if (mc.crosshairTarget != null) {
                        if (mc.crosshairTarget.getType() != Type.MISS) {
                            this.id_2179(mc.crosshairTarget.getPos());
                            break block2;
                        }
                    }

                    this.yaw2 = this.yaw;
                    this.pitch2 = this.pitch;
                }

                return;
            }

            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public BlockHitResult computeBlockHitResult(BlockHitResult blockHitResult) {
        if (mc.player != null && mc.world != null && blockHitResult != null) {
            BlockPos blockPos = blockHitResult.getBlockPos();
            Vec3d start = BlockPlaceUtil.computePosition(mc.player);
            double blockInteractionRange = mc.player.getBlockInteractionRange();
            double var6 = blockInteractionRange * blockInteractionRange;
            Vec3d vec = computePosition(blockPos, start);
            if (start.squaredDistanceTo(vec) > var6) {
                return null;
            }

            BlockHitResult blockHitResult2 = mc.world
                .raycast(new RaycastContext(start, blockHitResult.getPos(), ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
            if (blockHitResult2.getType() == Type.BLOCK && blockHitResult2.getBlockPos().equals(blockPos)) {
                return blockHitResult2;
            }

            blockHitResult2 = mc.world.raycast(new RaycastContext(start, Vec3d.ofCenter(blockPos), ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
            if (blockHitResult2.getType() == Type.BLOCK && blockHitResult2.getBlockPos().equals(blockPos)) {
                return blockHitResult2;
            }

            Vec3d vec2 = computePosition(blockPos, blockHitResult.getSide());
            return start.squaredDistanceTo(vec2) > var6 ? null : new BlockHitResult(vec2, blockHitResult.getSide(), blockPos, false);
        } else {
            return null;
        }
    }

    public float id_2184() {
        return MathHelper.clamp(
            this.pitch2, -90.0F, 90.0F
        );
    }

    public float id_2185() {
        return MathHelper.wrapDegrees(this.yaw2);
    }

    private static Vec3d computePosition(BlockPos blockPos, Vec3d start) {
        double x = MathHelper.clamp(start.x, (double)blockPos.getX(), blockPos.getX() + 1.0);
        double y = MathHelper.clamp(start.y, (double)blockPos.getY(), blockPos.getY() + 1.0);
        double z = MathHelper.clamp(start.z, (double)blockPos.getZ(), blockPos.getZ() + 1.0);
        return new Vec3d(x, y, z);
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private static Vec3d computePosition(BlockPos blockPos, Direction side) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        double x = blockPos.getX() + 0.5;
        double y = blockPos.getY() + 0.5;
        double z = blockPos.getZ() + 0.5;

        return switch (side.ordinal()) {
            case 1 -> new Vec3d(x, blockPos.getY() + 1.0, z);
            case 2 -> new Vec3d(x, blockPos.getY(), z);
            case 3 -> new Vec3d(x, y, blockPos.getZ());
            case 4 -> new Vec3d(x, y, blockPos.getZ() + 1.0);
            case 5 -> new Vec3d(blockPos.getX(), y, z);
            case 6 -> new Vec3d(blockPos.getX() + 1.0, y, z);
            default -> throw new MatchException(null, null);
        };
    }

    private Vec3d getPos() {
        Vec3d pos = null;

        block1: {
            if (mc.crosshairTarget != null) {
                if (mc.crosshairTarget.getType() != Type.MISS) {
                    pos = mc.crosshairTarget.getPos();
                    break block1;
                }
            }

            Vec3d position = new Vec3d(this.x, this.eyeY, this.z);
            Vec3d position2 = computePosition(this.yaw, this.pitch);
            pos = position.add(position2.multiply(60.0));
        }

        return pos;
    }

    private static Vec3d computePosition(float yaw, float pitch) {
        float value = (float)Math.toRadians(yaw);
        float var3 = (float)Math.toRadians(pitch);
        float var4 = MathHelper.cos(-var3);
        return new Vec3d(-MathHelper.sin(value) * var4, -MathHelper.sin(-var3), MathHelper.cos(value) * var4);
    }

    private void id_2180() {
        double var1 = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;

        var1 = 0.0;
        var3 = 0.0;
        if (mc.options.forwardKey.isPressed()) {
            var1++;
        }

        if (mc.options.backKey.isPressed()) {
            var1--;
        }

        if (mc.options.leftKey.isPressed()) {
            var3++;
        }

        if (mc.options.rightKey.isPressed()) {
            var3--;
        }

        block1: {
            var5 = Math.toRadians((double)this.yaw);
            if (var1 == 0.0) {
                if (var3 == 0.0) {
                    break block1;
                }
            }

            var7 = Math.sqrt(var1 * var1 + var3 * var3);
            var1 /= var7;
            var3 /= var7;
            this.x = this.x + (-Math.sin(var5) * var1 + Math.cos(var5) * var3) * this.speed.getCurrentValue();
            this.z = this.z + (Math.cos(var5) * var1 + Math.sin(var5) * var3) * this.speed.getCurrentValue();
        }

        if (mc.options.jumpKey.isPressed()) {
            this.eyeY = this.eyeY + this.motionY.getCurrentValue();
        }

        if (mc.options.sneakKey.isPressed()) {
            this.eyeY = this.eyeY - this.motionY.getCurrentValue();
        }
    }

    private boolean id_2105() {
        return this.renderPosition.getSelected() != this.hitbox;
    }

    private boolean id_2107() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.renderPosition.getSelected() != this.hitbox;
        }
    }

    private void onDisconnect(DisconnectEvent event) {
        if (this.isEnabled()) {
            this.setEnabledSilently(false);
        }
    }

    private static void onMoveFix(MoveFixEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        event.setForward(0.0F);
        event.setStrafe(0.0F);
        event.setJump(false);
        event.setSneak(false);
        event.setSprint(false);
    }
}
