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

@ModuleInfo(name = "Crystal Optimizer", category = ModuleCategory.id_2772, desc = "Optimizes crystal placing and breaking packet flow")
public class CrystalOptimizerModule extends ModuleBase {
    private static CrystalOptimizerModule id_11497;

    {
        id_11497 = this;
    }

    private final Cls_366 id_6004 = new Cls_366(this, "Break Delay")
        .id_0154(0.0F)
        .id_0155(200.0F)
        .id_0156(10.0F)
        .id_0157(50.0F);
    private final Cls_366 id_11498 = new Cls_366(this, "Place Delay")
        .id_0154(10.0F)
        .id_0155(200.0F)
        .id_0156(10.0F)
        .id_0157(60.0F);
    private final Cls_214 id_8688 = new Cls_214(this, "Instant Break").id_0305(true);
    private final Cls_366 id_0739 = new Cls_366(this, "Packet Limit").id_0154(1.0F).id_0155(5.0F).id_0156(1.0F).id_0157(2.0F);
    private final Cls_214 id_11499 = new Cls_214(this, "Adaptive Packet Limit").id_0305(true);
    private final Cls_366 id_5963 = new Cls_366(this, "Max Ping")
        .id_0154(20.0F)
        .id_0155(300.0F)
        .id_0156(10.0F)
        .id_0157(100.0F);
    private final Cls_214 id_7787 = new Cls_214(this, "Break Crystals").id_0305(true);
    private final Cls_214 id_11500 = new Cls_214(this, "Place Crystals").id_0305(true);
    private final ScheduledExecutorService id_10439 = Executors.newSingleThreadScheduledExecutor();
    private int id_1344;
    private int id_8232;
    private long id_7376;
    private long id_4109;
    private boolean Cls_110;
    private boolean id_4313;
    private boolean id_11501;
    private final Cls_255<Cls_024> id_11502 = this::id_11503;
    private final Cls_255<Cls_235> id_11504 = this::id_11505;
    private final Cls_255<Cls_265> FragEffectsModule = this::id_11506;
    private static final int id_9390 = 836928516;
    private static final int id_8783 = 106735983;

    @Override
    public void nt() {
        this.id_1344 = 0;
        this.id_8232 = 0;
        this.Cls_110 = false;
        this.id_4313 = false;
        this.id_11501 = false;
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.Cls_110 = false;
        this.id_4313 = false;
        this.id_11501 = false;
    }

    private int id_6058() {
        if (Cls_834.id_0025()) {
            throw null;
        } else if (mc.getNetworkHandler() != null && mc.player != null) {
            PlayerListEntry var1 = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            return var1 == null ? 0 : id_3145(var1);
        } else {
            return 0;
        }
    }

    private static boolean id_3396(CrystalOptimizerModule var0, BlockPos var1) {
        return var0.id_7018(var1);
    }

    private boolean id_0863(BlockPos var1) {
        if (mc.world == null) {
            return false;
        }

        BlockPos var2 = var1.up();
        if (!mc.world.isAir(var2)) {
            return false;
        }

        Box var3 = new Box(
            var2.getX(), var2.getY(), var2.getZ(), var2.getX() + 1.0, var2.getY() + 2.0, var2.getZ() + 1.0
        );
        List var4 = mc.world.getOtherEntities(null, var3);
        return var4.isEmpty();
    }

    private boolean id_7018(BlockPos var1) {
        if (mc.world == null) {
            return false;
        }

        BlockState var2 = mc.world.getBlockState(var1);
        return var2.isOf(Blocks.OBSIDIAN) || var2.isOf(Blocks.BEDROCK);
    }

    private static long id_8869() {
        return System.currentTimeMillis();
    }

    private static float id_11507(ClientPlayerEntity var0) {
        return var0.getPitch();
    }

    private static float Cls_669(ClientPlayerEntity var0) {
        return var0.getPitch();
    }

    private static int id_3145(PlayerListEntry var0) {
        return var0.getLatency();
    }

    private static String[] id_0388(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_11510() {
        return Cls_834.id_0025();
    }

    private static int id_5564(CrystalOptimizerModule var0) {
        return var0.id_6058();
    }

    private static boolean id_11511(CrystalOptimizerModule var0, Entity var1) {
        return var0.id_7035(var1);
    }

    private static float id_5743(float var0) {
        return MathHelper.sin(var0);
    }

    private static String id_10952(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1270661849 ^ var2 - var5) + id_8783, 21) ^ id_9390 + var5 * 1485378339);
        }

        return new String(var4);
    }

    private void id_6441(BlockHitResult var1) {
        if (this.id_0007() && mc.player != null && mc.world != null) {
            this.id_11501 = true;

            try {
                ActionResult var2 = mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, var1);
                if (var2.isAccepted()) {
                    mc.player.swingHand(Hand.MAIN_HAND);
                    this.id_4109 = System.currentTimeMillis();
                }
            } finally {
                this.id_11501 = false;
                this.Cls_110 = false;
            }
        } else {
            this.Cls_110 = false;
        }
    }

    private static float id_5666(float var0) {
        return MathHelper.cos(var0);
    }

    private static float id_11512(ClientPlayerEntity var0) {
        return var0.getYaw();
    }

    public static CrystalOptimizerModule id_2618() {
        return id_11497;
    }

    private static float ClickGUIModule(Cls_366 var0) {
        return var0.id_0175();
    }

    private static float id_11513(Cls_366 var0) {
        return var0.id_0175();
    }

    private static float id_11514(ClientPlayerEntity var0) {
        return var0.getYaw();
    }

    private static void id_1813() {
        Cls_834.id_0022();
    }

    private static boolean id_5270(ItemStack var0, Item var1) {
        return var0.isOf(var1);
    }

    private void id_11505(Cls_235 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1.id_4797() == mc.player) {
            this.Cls_368(false);
        }
    }

    private boolean id_1477() {
        return mc.crosshairTarget instanceof EntityHitResult var1 && this.id_7035(var1.getEntity());
    }

    private void id_11506(Cls_265 var1) {
        if (this.id_0007() && mc.player != null && !this.id_4313 && this.id_7035(var1.id_5242())) {
            if (this.id_1344 >= this.id_3882()) {
                var1.id_4322();
            } else {
                long var2 = System.currentTimeMillis();
                if (var2 - this.id_7376 < Math.round(this.id_6004.id_0175())) {
                    var1.id_4322();
                } else {
                    if (this.id_8688.id_0179() && this.id_1344 >= 1) {
                        this.id_11516(var1.id_5242());
                    }

                    this.id_1344++;
                    this.id_7376 = var2;
                }
            }
        }
    }

    public ActionResult id_11517(PlayerEntity var1, Hand var2, BlockHitResult var3) {
        if (this.id_0007() && var1 == mc.player && !this.id_11501 && this.id_11500.id_0179()) {
            ItemStack var4 = var1.getStackInHand(var2);
            if (!id_5270(var4, Items.END_CRYSTAL)) {
                return ActionResult.PASS;
            }

            if (this.id_1344 >= this.id_3882()) {
                return ActionResult.FAIL;
            }

            BlockPos var5 = var3.getBlockPos();
            return (ActionResult)(id_3396(this, var5) && this.id_0863(var5) ? ActionResult.PASS : ActionResult.FAIL);
        } else {
            return ActionResult.PASS;
        }
    }

    private boolean id_1658() {
        return mc.player != null && mc.world != null && !this.Cls_110;
    }

    private void id_11503(Cls_024 var1) {
        this.id_8282();
    }

    private void id_1868() {
        long var1 = id_8869();
        if (var1 - this.id_7376 >= Math.round(this.id_6004.id_0175())) {
            Entity var3 = this.id_8593();
            if (var3 != null) {
                if (this.id_8688.id_0179() && this.id_1344 >= 1) {
                    this.id_11516(var3);
                }

                this.id_4313 = true;

                try {
                    mc.interactionManager.attackEntity(mc.player, var3);
                    mc.player.swingHand(Hand.MAIN_HAND);
                } finally {
                    this.id_4313 = false;
                }

                this.id_1344++;
                this.id_7376 = var1;
            }
        }
    }

    private void id_7339() {
        long var1 = System.currentTimeMillis();
        if (var1 - this.id_4109 >= Math.round(this.id_11498.id_0175())) {
            BlockHitResult var3 = this.id_0413();
            if (var3 != null) {
                BlockPos var4 = var3.getBlockPos();
                if (this.id_7018(var4) && this.id_0863(var4)) {
                    this.Cls_110 = true;
                    this.id_10439.schedule(() -> this.id_11518(var3), 10L, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    private BlockHitResult id_0413() {
        Vec3d var1 = mc.player.getEyePos();
        Vec3d var2 = this.id_11519();
        return mc.world
            .raycast(new RaycastContext(var1, var1.add(var2.multiply(4.5)), ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
    }

    private Entity id_8593() {
        if (mc.crosshairTarget instanceof EntityHitResult var1) {
            Entity var5 = var1.getEntity();
            if (id_11511(this, var5)) {
                return var5;
            }
        }

        return null;
    }

    private boolean id_7035(Entity var1) {
        return var1 instanceof EndCrystalEntity && this.id_7787.id_0179();
    }

    private void id_11518(BlockHitResult var1) {
        mc.execute(() -> this.id_6441(var1));
    }

    private Vec3d id_11519() {
        float var1 = 0.0F;
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;

        if (Cls_834.id_0025()) {
            throw null;
        }

        var1 = 0.017453292F;
        var2 = 3.1415927F;
        var3 = MathHelper.cos(-id_11512(mc.player) * var1 - var2);
        var4 = id_5743(-id_11514(mc.player) * var1 - var2);
        var5 = -id_5666(-id_11507(mc.player) * var1);
        var6 = MathHelper.sin(-Cls_669(mc.player) * var1);
        return new Vec3d(var4 * var5, var6, var3 * var5).normalize();
    }

    private int id_3882() {
        int var1 = 0;
        int var2 = 0;

        if (!id_11510()) {
            if (!this.id_11499.id_0179()) {
                var2 = Math.round(id_11513(this.id_0739));
            } else {
                var1 = id_5564(this);
                if (var1 > this.id_5963.id_0175()) {
                    var2 = Math.max(1, Math.round(ClickGUIModule(this.id_0739)) - 1);
                } else if (var1 < 50) {
                    var2 = 1;
                } else {
                    var2 = Math.round(this.id_0739.id_0175());
                }
            }

            return var2;
        }

        throw null;
    }

    private void id_11516(Entity var1) {
        if (!Cls_834.id_0021()) {
            id_1813();
        }

        var1.discard();
        var1.setRemoved(RemovalReason.KILLED);
        var1.onRemoved();
    }

    private void id_8282() {
        if (this.id_0007() && this.id_1658()) {
            if (mc.options.attackKey.isPressed()) {
                this.id_8232++;
            } else {
                this.id_8232 = 0;
            }

            if (this.id_8232 <= 2) {
                if (!mc.options.useKey.isPressed() && !mc.options.attackKey.isPressed()) {
                    this.id_1344 = 0;
                }

                if (this.id_1344 < this.id_3882()) {
                    if (this.id_1477() && mc.options.attackKey.isPressed()) {
                        this.id_1868();
                    }

                    if (this.id_11500.id_0179() && mc.player.getMainHandStack().isOf(Items.END_CRYSTAL) && mc.options.useKey.isPressed()) {
                        this.id_7339();
                    }
                }
            }
        }
    }
}
