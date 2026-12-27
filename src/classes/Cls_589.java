package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;

public final class Cls_589 extends Cls_515 {
    private final Cls_350 id_3725;

    public Cls_589(Cls_350 var1, Cls_015 var2) {
        super(var1.getName(), var2::visible);
        this.id_3725 = var1;
    }

    @Override
    public List id_8503(int var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        List var2 = this.id_3725.id_3488();
        return var2.size() <= var1 ? var2 : new ArrayList(var2.subList(0, var1));
    }

    @Override
    public String id_8504(Block var1) {
        return Registries.BLOCK.getId(var1).getPath();
    }

    @Override
    public List id_8505(int var1) {
        ArrayList var2 = new ArrayList();
        String var3 = this.id_8506().toLowerCase();

        for (Block var5 : Registries.BLOCK) {
            String var6 = Registries.BLOCK.getId(var5).toString().toLowerCase();
            if (var6.contains(var3)) {
                var2.add(var5);
                if (var2.size() >= var1) {
                    break;
                }
            }
        }

        return var2;
    }

    @Override
    public void id_4264() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        for (Block var3 : new ArrayList<Block>(this.id_3725.id_3488())) {
            this.id_3725.id_6218(var3);
        }
    }

    @Override
    public boolean id_2719(Block var1) {
        return this.id_3725.id_5811(var1);
    }

    @Override
    public int id_6715() {
        return this.id_3725.id_3488().size();
    }

    @Override
    public void id_4547(Block var1) {
        if (!this.id_3725.id_5811(var1)) {
            this.id_3725.id_6217(var1);
        } else {
            this.id_3725.id_6218(var1);
        }
    }
}
