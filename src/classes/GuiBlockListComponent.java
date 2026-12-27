package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;

public final class GuiBlockListComponent extends GuiTextFieldBase {
    private final BlockListSetting blockListSetting;

    public GuiBlockListComponent(BlockListSetting blockListSetting, VisibilityCondition visible) {
        super(blockListSetting.getName(), visible::visible);
        this.blockListSetting = blockListSetting;
    }

    @Override
    public List createList(int var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        List list = this.blockListSetting.getBlocks();
        return list.size() <= var1 ? list : new ArrayList(list.subList(0, var1));
    }

    @Override
    public String getPath(Block block) {
        return Registries.BLOCK.getId(block).getPath();
    }

    @Override
    public List id_8505(int var1) {
        ArrayList list = new ArrayList();
        String text = this.id_8506().toLowerCase();

        for (Block block : Registries.BLOCK) {
            String id = Registries.BLOCK.getId(block).toString().toLowerCase();
            if (id.contains(text)) {
                list.add(block);
                if (list.size() >= var1) {
                    break;
                }
            }
        }

        return list;
    }

    @Override
    public void id_4264() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        for (Block block : new ArrayList<Block>(this.blockListSetting.getBlocks())) {
            this.blockListSetting.remove(block);
        }
    }

    @Override
    public boolean id_2719(Block block) {
        return this.blockListSetting.contains(block);
    }

    @Override
    public int getBlockCount() {
        return this.blockListSetting.getBlocks().size();
    }

    @Override
    public void id_4547(Block block) {
        if (!this.blockListSetting.contains(block)) {
            this.blockListSetting.add(block);
        } else {
            this.blockListSetting.remove(block);
        }
    }
}
