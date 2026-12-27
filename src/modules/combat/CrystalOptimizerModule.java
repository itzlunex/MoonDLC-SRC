package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "Crystal Optimizer", category = ModuleCategory.COMBAT, desc = "Optimizes crystal placing and breaking packet flow")
public class CrystalOptimizerModule extends ModuleBase {
    private static CrystalOptimizerModule instance;

    {
        instance = this;
    }

    private final SliderSetting breakDelay = new SliderSetting(this, "Break Delay")
        .min(0.0F)
        .max(200.0F)
        .step(10.0F)
        .defaultValue(50.0F);
    private final SliderSetting placeDelay = new SliderSetting(this, "Place Delay")
        .min(10.0F)
        .max(200.0F)
        .step(10.0F)
        .defaultValue(60.0F);
    private final BooleanSetting instantBreak = new BooleanSetting(this, "Instant Break").defaultValue(true);
    private final SliderSetting packetLimit = new SliderSetting(this, "Packet Limit").min(1.0F).max(5.0F).step(1.0F).defaultValue(2.0F);
    private final BooleanSetting adaptivePacketLimit = new BooleanSetting(this, "Adaptive Packet Limit").defaultValue(true);
    private final SliderSetting maxPing = new SliderSetting(this, "Max Ping")
        .min(20.0F)
        .max(300.0F)
        .step(10.0F)
        .defaultValue(100.0F);
    private final BooleanSetting breakCrystals = new BooleanSetting(this, "Break Crystals").defaultValue(true);
    private final BooleanSetting placeCrystals = new BooleanSetting(this, "Place Crystals").defaultValue(true);
    private final ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
    private int id_1344;
    private int id_8232;
    private long lastTime2;
    private long lastTime;
    private boolean Cls_110;
    private boolean id_4313;
    private boolean id_11501;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<EntityDeathEvent> entityDeathListener = this::onEntityDeath;
    private final EventListener<AttackPacketEvent> attackPacketListener = this::onAttackPacket;
    private static final int id_9390 = 836928516;
    private static final int id_8783 = 106735983;

    @Override
    public void onEnable() {
        this.id_1344 = 0;
        this.id_8232 = 0;
        this.Cls_110 = false;
        this.id_4313 = false;
        this.id_11501 = false;
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.Cls_110 = false;
        this.id_4313 = false;
        this.id_11501 = false;
    }

    private int id_6058() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else if (mc.getNetworkHandler() != null && mc.player != null) {
            PlayerListEntry playerListEntry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            return playerListEntry == null ? 0 : playerListEntry.getLatency();
        } else {
            return 0;
        }
    }

    private boolean canPlaceCrystal(BlockPos blockPos) {
        if (mc.world == null) {
            return false;
        }

        BlockPos up = blockPos.up();
        if (!mc.world.isAir(up)) {
            return false;
        }

        Box box = new Box(
            up.getX(), up.getY(), up.getZ(), up.getX() + 1.0, up.getY() + 2.0, up.getZ() + 1.0
        );
        List otherEntities = mc.world.getOtherEntities(null, box);
        return otherEntities.isEmpty();
    }

    private boolean isOf(BlockPos blockPos) {
        if (mc.world == null) {
            return false;
        }

        BlockState blockState = mc.world.getBlockState(blockPos);
        return blockState.isOf(Blocks.OBSIDIAN) || blockState.isOf(Blocks.BEDROCK);
    }

    private void placeCrystal(BlockHitResult hitResult) {
        if (this.isEnabled() && mc.player != null && mc.world != null) {
            this.id_11501 = true;

            try {
                ActionResult actionResult = mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hitResult);
                if (actionResult.isAccepted()) {
                    mc.player.swingHand(Hand.MAIN_HAND);
                    this.lastTime = System.currentTimeMillis();
                }
            } finally {
                this.id_11501 = false;
                this.Cls_110 = false;
            }
        } else {
            this.Cls_110 = false;
        }
    }

    public static CrystalOptimizerModule getInstance() {
        return instance;
    }

    private void onEntityDeath(EntityDeathEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (event.getEntity() == mc.player) {
            this.setEnabledSilently(false);
        }
    }

    private boolean shouldRemove() {
        return mc.crosshairTarget instanceof EntityHitResult entityHitResult && this.shouldRemove(entityHitResult.getEntity());
    }

    private void onAttackPacket(AttackPacketEvent event) {
        if (this.isEnabled() && mc.player != null && !this.id_4313 && this.shouldRemove(event.getEntity())) {
            if (this.id_1344 >= this.getPacketLimit()) {
                event.cancel();
            } else {
                long now = System.currentTimeMillis();
                if (now - this.lastTime2 < Math.round(this.breakDelay.getValue())) {
                    event.cancel();
                } else {
                    if (this.instantBreak.isEnabled() && this.id_1344 >= 1) {
                        this.removeEntity(event.getEntity());
                    }

                    this.id_1344++;
                    this.lastTime2 = now;
                }
            }
        }
    }

    public ActionResult computeActionResult(PlayerEntity player, Hand hand, BlockHitResult blockHitResult) {
        if (this.isEnabled() && player == mc.player && !this.id_11501 && this.placeCrystals.isEnabled()) {
            ItemStack stackInHand = player.getStackInHand(hand);
            if (!stackInHand.isOf(Items.END_CRYSTAL)) {
                return ActionResult.PASS;
            }

            if (this.id_1344 >= this.getPacketLimit()) {
                return ActionResult.FAIL;
            }

            BlockPos blockPos = blockHitResult.getBlockPos();
            return (ActionResult)(this.isOf(blockPos) && this.canPlaceCrystal(blockPos) ? ActionResult.PASS : ActionResult.FAIL);
        } else {
            return ActionResult.PASS;
        }
    }

    private boolean id_1658() {
        return mc.player != null && mc.world != null && !this.Cls_110;
    }

    private void onTick(TickEvent event) {
        this.id_8282();
    }

    private void breakCrystal() {
        long now = System.currentTimeMillis();
        if (now - this.lastTime2 >= Math.round(this.breakDelay.getValue())) {
            Entity target = this.getEntity();
            if (target != null) {
                if (this.instantBreak.isEnabled() && this.id_1344 >= 1) {
                    this.removeEntity(target);
                }

                this.id_4313 = true;

                try {
                    mc.interactionManager.attackEntity(mc.player, target);
                    mc.player.swingHand(Hand.MAIN_HAND);
                } finally {
                    this.id_4313 = false;
                }

                this.id_1344++;
                this.lastTime2 = now;
            }
        }
    }

    private void id_7339() {
        long now = System.currentTimeMillis();
        if (now - this.lastTime >= Math.round(this.placeDelay.getValue())) {
            BlockHitResult hitResult = this.getBlockHitResult();
            if (hitResult != null) {
                BlockPos blockPos = hitResult.getBlockPos();
                if (this.isOf(blockPos) && this.canPlaceCrystal(blockPos)) {
                    this.Cls_110 = true;
                    this.newSingleThreadScheduledExecutor.schedule(() -> this.execute(hitResult), 10L, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    private BlockHitResult getBlockHitResult() {
        Vec3d eyePos = mc.player.getEyePos();
        Vec3d position = this.getPosition();
        return mc.world
            .raycast(new RaycastContext(eyePos, eyePos.add(position.multiply(4.5)), ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
    }

    private Entity getEntity() {
        if (mc.crosshairTarget instanceof EntityHitResult entityHitResult) {
            Entity entity = entityHitResult.getEntity();
            if (this.shouldRemove(entity)) {
                return entity;
            }
        }

        return null;
    }

    private boolean shouldRemove(Entity entity) {
        return entity instanceof EndCrystalEntity && this.breakCrystals.isEnabled();
    }

    private void execute(BlockHitResult hitResult) {
        mc.execute(() -> this.placeCrystal(hitResult));
    }

    private Vec3d getPosition() {
        float var1 = 0.0F;
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float y = 0.0F;

        if (LauncherSession.isTampered()) {
            throw null;
        }

        var1 = 0.017453292F;
        var2 = 3.1415927F;
        var3 = MathHelper.cos(-mc.player.getYaw() * var1 - var2);
        var4 = MathHelper.sin(-mc.player.getYaw() * var1 - var2);
        var5 = -MathHelper.cos(-mc.player.getPitch() * var1);
        y = MathHelper.sin(-mc.player.getPitch() * var1);
        return new Vec3d(var4 * var5, y, var3 * var5).normalize();
    }

    private int getPacketLimit() {
        int var1 = 0;
        int packetLimit = 0;

        if (!LauncherSession.isTampered()) {
            if (!this.adaptivePacketLimit.isEnabled()) {
                packetLimit = Math.round(this.packetLimit.getValue());
            } else {
                var1 = this.id_6058();
                if (var1 > this.maxPing.getValue()) {
                    packetLimit = Math.max(1, Math.round(this.packetLimit.getValue()) - 1);
                } else if (var1 < 50) {
                    packetLimit = 1;
                } else {
                    packetLimit = Math.round(this.packetLimit.getValue());
                }
            }

            return packetLimit;
        }

        throw null;
    }

    private void removeEntity(Entity target) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        target.discard();
        target.setRemoved(RemovalReason.KILLED);
        target.onRemoved();
    }

    private void id_8282() {
        if (this.isEnabled() && this.id_1658()) {
            if (mc.options.attackKey.isPressed()) {
                this.id_8232++;
            } else {
                this.id_8232 = 0;
            }

            if (this.id_8232 <= 2) {
                if (!mc.options.useKey.isPressed() && !mc.options.attackKey.isPressed()) {
                    this.id_1344 = 0;
                }

                if (this.id_1344 < this.getPacketLimit()) {
                    if (this.shouldRemove() && mc.options.attackKey.isPressed()) {
                        this.breakCrystal();
                    }

                    if (this.placeCrystals.isEnabled() && mc.player.getMainHandStack().isOf(Items.END_CRYSTAL) && mc.options.useKey.isPressed()) {
                        this.id_7339();
                    }
                }
            }
        }
    }
}
