package us.m0vy.moondlc.m0vyguard;

import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;

@ModuleInfo(name = "XRay", category = ModuleCategory.RENDER, desc = "Allows you to see ores through walls")
public class XRayModule extends ModuleBase {
    private static XRayModule instance;
    private final BlockListSetting blocks = new BlockListSetting(this, "Blocks");
    private final BooleanSetting caveAir = new BooleanSetting(this, "Cave Air").defaultValue(true);
    private final SliderSetting refresh = new SliderSetting(this, "Refresh")
        .min(250.0F)
        .max(5000.0F)
        .step(250.0F)
        .defaultValue(1000.0F);
    private long lastTime;
    private boolean id_7693;
    private final EventListener<WorldChangeEvent> worldChangeListener = this::onWorldChange;
    private static final int id_10456 = 217340925;
    private static final int id_9464 = -1270234396;

    public XRayModule() {
        instance = this;
        BlockListSetting blocks = this.blocks;
        Block[] blocks2 = new Block[21];
        blocks2[0] = Blocks.DIAMOND_ORE;
        blocks2[1] = Blocks.DEEPSLATE_DIAMOND_ORE;
        blocks2[2] = Blocks.ANCIENT_DEBRIS;
        blocks2[3] = Blocks.EMERALD_ORE;
        blocks2[4] = Blocks.DEEPSLATE_EMERALD_ORE;
        blocks2[5] = Blocks.GOLD_ORE;
        blocks2[6] = Blocks.DEEPSLATE_GOLD_ORE;
        blocks2[7] = Blocks.IRON_ORE;
        blocks2[8] = Blocks.DEEPSLATE_IRON_ORE;
        blocks2[9] = Blocks.LAPIS_ORE;
        blocks2[10] = Blocks.DEEPSLATE_LAPIS_ORE;
        blocks2[11] = Blocks.REDSTONE_ORE;
        blocks2[12] = Blocks.DEEPSLATE_REDSTONE_ORE;
        blocks2[13] = Blocks.COAL_ORE;
        blocks2[14] = Blocks.DEEPSLATE_COAL_ORE;
        blocks2[15] = Blocks.COPPER_ORE;
        blocks2[16] = Blocks.DEEPSLATE_COPPER_ORE;
        blocks2[17] = Blocks.SPAWNER;
        blocks2[18] = Blocks.CHEST;
        blocks2[19] = Blocks.ENDER_CHEST;
        blocks2[20] = Blocks.TRAPPED_CHEST;
        blocks.findBlockListSetting(blocks2);
    }

    @Override
    public void onEnable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_7693 = true;
        this.lastTime = 0L;
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isVerified()) {
            this.id_7693 = true;
            this.reloadChunks();
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public static XRayModule getInstance() {
        return instance;
    }

    public boolean id_8391() {
        return this.isEnabled();
    }

    public boolean id_10461(BlockState state) {
        if (!this.isEnabled() || state == null) {
            return true;
        } else {
            return state.isAir() ? this.caveAir.isEnabled() : this.blocks.contains(state.getBlock());
        }
    }

    private void onWorldChange(WorldChangeEvent event) {
        if (!this.id_7693) {
            if ((float)(System.currentTimeMillis() - this.lastTime) < this.refresh.getValue()) {
                return;
            }
        }

        this.reloadChunks();
    }

    private void reloadChunks() {
        if (!LauncherSession.isTampered()) {
            if (mc.worldRenderer != null) {
                mc.worldRenderer.reload();
            }

            this.id_7693 = false;
            this.lastTime = System.currentTimeMillis();
            return;
        }

        throw null;
    }
}
