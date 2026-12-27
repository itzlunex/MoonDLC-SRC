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

@ModuleInfo(name = "AntiTrap", category = ModuleCategory.id_2772, desc = "Makes selected entities and thin blocks non-interactive")
public class AntiTrapModule extends ModuleBase {
    private static AntiTrapModule id_2410;
    private final Cls_214 id_2411 = new Cls_214(this, "Paintings").id_0305(true);
    private final Cls_214 id_2412 = new Cls_214(this, "Item Frames").id_0305(true);
    private final Cls_214 Cls_122 = new Cls_214(this, "Minecarts").id_0305(true);
    private final Cls_214 id_2413 = new Cls_214(this, "Falling Blocks").id_0305(false);
    private final Cls_214 id_2414 = new Cls_214(this, "Armor Stands").id_0305(false);
    private final Cls_214 id_2415 = new Cls_214(this, "Banners").id_0305(false);
    private final Cls_214 id_2416 = new Cls_214(this, "Villagers").id_0305(false);
    private final Cls_214 Cls_022 = new Cls_214(this, "Horses").id_0305(false);
    private final Cls_214 id_0433 = new Cls_214(this, "Signs").id_0305(false);
    private final Cls_214 id_2417 = new Cls_214(this, "Boats").id_0305(false);
    private static final int id_2418 = 758526367;
    private static final int Cls_730 = -358377085;

    public AntiTrapModule() {
        id_2410 = this;
    }

    @Override
    public void nt() {
        this.id_2422();
    }

    @Override
    public void nc() {
        id_2423(this);
    }

    public static AntiTrapModule id_2424() {
        return id_2410;
    }

    public boolean id_2425(Entity var1) {
        boolean var2 = false;

        block1: {
            if (this.id_0007()) {
                if (var1 != null) {
                    if (var1 instanceof PaintingEntity) {
                        var2 = this.id_2411.id_0179();
                        break block1;
                    }

                    if (var1 instanceof ItemFrameEntity) {
                        var2 = this.id_2412.id_0179();
                        break block1;
                    }

                    if (!(var1 instanceof AbstractMinecartEntity)) {
                        if (!(var1 instanceof FallingBlockEntity)) {
                            if (var1 instanceof ArmorStandEntity) {
                                var2 = this.id_2414.id_0179();
                                break block1;
                            }

                            if (var1 instanceof VillagerEntity) {
                                var2 = this.id_2416.id_0179();
                                break block1;
                            }

                            if (var1 instanceof AbstractHorseEntity) {
                                var2 = this.Cls_022.id_0179();
                                break block1;
                            }

                            if (var1 instanceof AbstractBoatEntity) {
                                var2 = this.id_2417.id_0179();
                                break block1;
                            }

                            var2 = false;
                            break block1;
                        }

                        var2 = this.id_2413.id_0179();
                        break block1;
                    }

                    var2 = this.Cls_122.id_0179();
                    break block1;
                }
            }

            var2 = false;
        }

        return var2;
    }

    public boolean id_2426(BlockState var1) {
        if (id_2427(this) && var1 != null) {
            Block var2 = var1.getBlock();
            return var2 instanceof AbstractBannerBlock && this.id_2415.id_0179() || var2 instanceof AbstractSignBlock && this.id_0433.id_0179();
        } else {
            return false;
        }
    }

    private static void id_2423(AntiTrapModule var0) {
        var0.id_2422();
    }

    private static String[] mtdqjf2ndov(String var0) {
        return var0.split("\u0004\u0017", -1);
    }

    private void id_2422() {
        if (mc != null && mc.worldRenderer != null) {
            mc.worldRenderer.reload();
        }
    }

    private static String[] id_2428(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_2429(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1290472836 ^ var2 ^ var5 * 1338195353 ^ id_2418, 23) ^ Cls_730);
        }

        return new String(var4);
    }

    private static boolean id_2427(AntiTrapModule var0) {
        return var0.id_0007();
    }

    public boolean id_2430(BlockState var1) {
        return this.id_2426(var1);
    }
}
