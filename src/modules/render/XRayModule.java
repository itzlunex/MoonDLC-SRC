package us.m0vy.moondlc.m0vyguard;

import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;

@ModuleInfo(name = "XRay", category = ModuleCategory.Cls_213, desc = "Allows you to see ores through walls")
public class XRayModule extends ModuleBase {
    private static XRayModule id_10452;
    private final Cls_350 Cls_711 = new Cls_350(this, "Blocks");
    private final Cls_214 id_10453 = new Cls_214(this, "Cave Air").id_0305(true);
    private final Cls_366 id_3436 = new Cls_366(this, "Refresh")
        .id_0154(250.0F)
        .id_0155(5000.0F)
        .id_0156(250.0F)
        .id_0157(1000.0F);
    private long id_10454;
    private boolean id_7693;
    private final Cls_255<Cls_832> Cls_119 = this::id_10455;
    private static final int id_10456 = 217340925;
    private static final int id_9464 = -1270234396;

    public XRayModule() {
        id_10452 = this;
        Cls_350 var10000 = this.Cls_711;
        Block[] var10001 = new Block[21];
        var10001[0] = Blocks.DIAMOND_ORE;
        var10001[1] = Blocks.DEEPSLATE_DIAMOND_ORE;
        var10001[2] = Blocks.ANCIENT_DEBRIS;
        var10001[3] = Blocks.EMERALD_ORE;
        var10001[4] = Blocks.DEEPSLATE_EMERALD_ORE;
        var10001[5] = Blocks.GOLD_ORE;
        var10001[6] = Blocks.DEEPSLATE_GOLD_ORE;
        var10001[7] = Blocks.IRON_ORE;
        var10001[8] = Blocks.DEEPSLATE_IRON_ORE;
        var10001[9] = Blocks.LAPIS_ORE;
        var10001[10] = Blocks.DEEPSLATE_LAPIS_ORE;
        var10001[11] = Blocks.REDSTONE_ORE;
        var10001[12] = Blocks.DEEPSLATE_REDSTONE_ORE;
        var10001[13] = Blocks.COAL_ORE;
        var10001[14] = Blocks.DEEPSLATE_COAL_ORE;
        var10001[15] = Blocks.COPPER_ORE;
        var10001[16] = Blocks.DEEPSLATE_COPPER_ORE;
        var10001[17] = Blocks.SPAWNER;
        var10001[18] = Blocks.CHEST;
        var10001[19] = Blocks.ENDER_CHEST;
        var10001[20] = Blocks.TRAPPED_CHEST;
        var10000.id_3436(var10001);
    }

    @Override
    public void nt() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_7693 = true;
        this.id_10454 = 0L;
    }

    @Override
    public void nc() {
        if (id_10459()) {
            this.id_7693 = true;
            this.id_10458();
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    private static String[] eoyaop6avc8fo(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static XRayModule id_10460() {
        return id_10452;
    }

    public boolean id_8391() {
        return this.id_0007();
    }

    public boolean id_10461(BlockState var1) {
        if (!this.id_0007() || var1 == null) {
            return true;
        } else {
            return var1.isAir() ? this.id_10453.id_0179() : this.Cls_711.id_5811(var1.getBlock());
        }
    }

    private void id_10455(Cls_832 var1) {
        if (!this.id_7693) {
            if ((float)(System.currentTimeMillis() - this.id_10454) < this.id_3436.id_0175()) {
                return;
            }
        }

        this.id_10458();
    }

    private void id_10458() {
        if (!id_6735()) {
            if (mc.worldRenderer != null) {
                mc.worldRenderer.reload();
            }

            this.id_7693 = false;
            this.id_10454 = System.currentTimeMillis();
            return;
        }

        throw null;
    }

    private static boolean id_10459() {
        return Cls_834.id_0021();
    }

    private static String[] id_10462(String var0) {
        return var0.split("\b\u001b", -1);
    }

    private static String id_10463(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1561550734) + id_10456 ^ Integer.reverse(var2 + var5 * 365205777), 20) - id_9464);
        }

        return new String(var4);
    }

    private static boolean id_6735() {
        return Cls_834.id_0025();
    }
}
