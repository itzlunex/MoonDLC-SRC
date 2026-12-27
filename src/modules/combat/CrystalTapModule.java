package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.Direction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;

@ModuleInfo(name = "Crystal Tap", category = ModuleCategory.COMBAT, desc = "Automatically places and detonates crystals under your crosshair")
public class CrystalTapModule extends ModuleBase {
    private static CrystalTapModule instance;

    {
        instance = this;
    }

    public final BooleanSetting autoPlaceCrystal = new BooleanSetting(this, "Auto Place Crystal").defaultValue(true);
    public final SliderSetting placeDelay = new SliderSetting(this, "Place Delay").min(0.0F).max(5.0F).step(1.0F).defaultValue(0.0F);
    public final SliderSetting attackDelay = new SliderSetting(this, "Attack Delay")
        .min(0.0F)
        .max(5.0F)
        .step(1.0F)
        .defaultValue(0.0F);
    private int id_2926;
    private int Cls_385;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_7180 = -2120891609;
    private static final int id_4522 = 245565919;

    @Override
    public void onEnable() {
        this.id_2926 = 0;
        this.Cls_385 = 0;
    }

    @Override
    public void onDisable() {
        this.id_2926 = 0;
        this.Cls_385 = 0;
    }

    private void onTick(TickEvent event) {
        this.attackEntity();
    }

    public static CrystalTapModule getInstance() {
        return instance;
    }

    private void tickPlaceCrystal() {
        if (mc.crosshairTarget instanceof BlockHitResult blockHitResult2) {
            if (mc.world.getBlockState(blockHitResult2.getBlockPos()).getBlock() != Blocks.OBSIDIAN) {
                this.Cls_385 = 0;
            } else {
                for (Entity entity : mc.world.getEntities()) {
                    if (entity instanceof EndCrystalEntity endCrystalEntity && endCrystalEntity.getBlockPos().down().equals(blockHitResult2.getBlockPos())) {
                        this.Cls_385 = 0;
                        return;
                    }
                }

                if (mc.player.getMainHandStack().getItem() != Items.END_CRYSTAL) {
                    this.Cls_385 = 0;
                } else {
                    Direction side = blockHitResult2.getSide();
                    BlockHitResult blockHitResult = new BlockHitResult(blockHitResult2.getPos(), side, blockHitResult2.getBlockPos(), true);
                    if (this.Cls_385 >= this.placeDelay.getCurrentValue()) {
                        mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, blockHitResult);
                        mc.player.swingHand(Hand.MAIN_HAND);
                        this.Cls_385 = 0;
                    } else {
                        this.Cls_385++;
                    }
                }
            }
        } else {
            this.Cls_385 = 0;
        }
    }

    private void attackEntity() {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            if (this.autoPlaceCrystal.isEnabled()) {
                this.tickPlaceCrystal();
            }

            if (mc.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() instanceof EndCrystalEntity target) {
                if (target.isRemoved() || !target.isAlive()) {
                    return;
                }

                if (this.id_2926 >= this.attackDelay.getCurrentValue()) {
                    mc.interactionManager.attackEntity(mc.player, target);
                    mc.player.swingHand(Hand.MAIN_HAND);
                    this.id_2926 = 0;
                    return;
                }

                this.id_2926++;
            } else {
                this.id_2926 = 0;
            }
        }
    }
}
