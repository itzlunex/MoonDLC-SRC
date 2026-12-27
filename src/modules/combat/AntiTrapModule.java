package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.decoration.painting.PaintingEntity;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.block.AbstractBannerBlock;
import net.minecraft.block.Block;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.BlockState;

@ModuleInfo(name = "AntiTrap", category = ModuleCategory.COMBAT, desc = "Makes selected entities and thin blocks non-interactive")
public class AntiTrapModule extends ModuleBase {
    private static AntiTrapModule instance;
    private final BooleanSetting paintings = new BooleanSetting(this, "Paintings").defaultValue(true);
    private final BooleanSetting itemFrames = new BooleanSetting(this, "Item Frames").defaultValue(true);
    private final BooleanSetting minecarts = new BooleanSetting(this, "Minecarts").defaultValue(true);
    private final BooleanSetting fallingBlocks = new BooleanSetting(this, "Falling Blocks").defaultValue(false);
    private final BooleanSetting armorStands = new BooleanSetting(this, "Armor Stands").defaultValue(false);
    private final BooleanSetting banners = new BooleanSetting(this, "Banners").defaultValue(false);
    private final BooleanSetting villagers = new BooleanSetting(this, "Villagers").defaultValue(false);
    private final BooleanSetting horses = new BooleanSetting(this, "Horses").defaultValue(false);
    private final BooleanSetting signs = new BooleanSetting(this, "Signs").defaultValue(false);
    private final BooleanSetting boats = new BooleanSetting(this, "Boats").defaultValue(false);
    private static final int id_2418 = 758526367;
    private static final int Cls_730 = -358377085;

    public AntiTrapModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        this.reloadChunks();
    }

    @Override
    public void onDisable() {
        this.reloadChunks();
    }

    public static AntiTrapModule getInstance() {
        return instance;
    }

    public boolean isPaintings(Entity entity) {
        boolean paintings = false;

        block1: {
            if (this.isEnabled()) {
                if (entity != null) {
                    if (entity instanceof PaintingEntity) {
                        paintings = this.paintings.isEnabled();
                        break block1;
                    }

                    if (entity instanceof ItemFrameEntity) {
                        paintings = this.itemFrames.isEnabled();
                        break block1;
                    }

                    if (!(entity instanceof AbstractMinecartEntity)) {
                        if (!(entity instanceof FallingBlockEntity)) {
                            if (entity instanceof ArmorStandEntity) {
                                paintings = this.armorStands.isEnabled();
                                break block1;
                            }

                            if (entity instanceof VillagerEntity) {
                                paintings = this.villagers.isEnabled();
                                break block1;
                            }

                            if (entity instanceof AbstractHorseEntity) {
                                paintings = this.horses.isEnabled();
                                break block1;
                            }

                            if (entity instanceof AbstractBoatEntity) {
                                paintings = this.boats.isEnabled();
                                break block1;
                            }

                            paintings = false;
                            break block1;
                        }

                        paintings = this.fallingBlocks.isEnabled();
                        break block1;
                    }

                    paintings = this.minecarts.isEnabled();
                    break block1;
                }
            }

            paintings = false;
        }

        return paintings;
    }

    public boolean id_2426(BlockState state) {
        if (this.isEnabled() && state != null) {
            Block block = state.getBlock();
            return block instanceof AbstractBannerBlock && this.banners.isEnabled() || block instanceof AbstractSignBlock && this.signs.isEnabled();
        } else {
            return false;
        }
    }

    private void reloadChunks() {
        if (mc != null && mc.worldRenderer != null) {
            mc.worldRenderer.reload();
        }
    }

    public boolean id_2430(BlockState state) {
        return this.id_2426(state);
    }
}
