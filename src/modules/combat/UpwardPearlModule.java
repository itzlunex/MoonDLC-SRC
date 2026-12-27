package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SwordItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "Upward Pearl", category = ModuleCategory.id_2772, desc = "Throws a pearl and wind charge upward in sequence")
public class UpwardPearlModule extends ModuleBase {
    private final Cls_095 id_5934 = new Cls_095(this, "Execute Key");
    private final Cls_095 id_0610 = new Cls_095(this, "Jump Execute Key");
    private final Cls_366 Cls_781 = new Cls_366(this, "Wind Delay").id_0154(1.0F).id_0155(8.0F).id_0156(1.0F).id_0157(2.0F);
    private final Cls_366 id_5935 = new Cls_366(this, "Hop Height")
        .id_0154(0.4F)
        .id_0155(2.5F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_366 id_5936 = new Cls_366(this, "Hop Timeout")
        .id_0154(2.0F)
        .id_0155(20.0F)
        .id_0156(1.0F)
        .id_0157(8.0F);
    private Cls_123 id_1268 = Cls_123.id_2608;
    private Cls_693 id_0825;
    private Cls_693 id_5539;
    private boolean id_4885;
    private boolean id_0757;
    private boolean id_5937;
    private boolean id_5938;
    private boolean id_5939;
    private boolean id_5940;
    private int id_5941 = -1;
    private int id_5942;
    private int id_2642;
    private double Cls_712;
    private float AutoTrapModule;
    private float id_5943;
    private final Cls_255<Cls_024> id_5944 = this::id_3158;
    private final Cls_255<Cls_055> id_5945 = this::id_5946;
    private static final int id_5947 = 95327083;
    private static final int id_5948 = -725968595;

    @Override
    public void nt() {
        if (Cls_834.id_0021()) {
            this.id_5939 = false;
            this.id_5940 = false;
            this.id_5632();
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    @Override
    public void nc() {
        if (Cls_834.id_0021()) {
            this.id_5962();
            this.id_5939 = false;
            this.id_5940 = false;
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    private static void id_5954(int var0, int var1) {
    }

    private int id_4687(Item var1) {
        int var2 = 0;
        int var3 = 0;

        var2 = 9;
        loop1:
        while (true) {
            if (var2 < (36)) {
                if (mc.player.getInventory().getStack(var2).isOf(var1)) {
                    var3 = var2;
                } else {
                    var2++;
                    continue loop1;
                }
            } else {
                var3 = -1;
            }

            return var3;
        }
    }

    private boolean id_5957(Cls_693 var1, Item var2) {
        boolean var3 = false;

        block1: {
            if (var1 != null) {
                if (mc.player.getInventory().getStack(var1.slot()).isOf(var2)) {
                    ((ClientPlayerInteractionManagerAccessor)mc.interactionManager).invokeSendSequencedPacket(mc.world, this::id_5960);
                    mc.player.swingHand(Hand.MAIN_HAND);
                    var3 = true;
                    break block1;
                }
            }

            this.id_5962();
            var3 = false;
        }

        return var3;
    }

    private int id_2101(Item var1) {
        int var2 = 0;
        int var3 = 0;

        var2 = 0;
        loop1:
        while (true) {
            if (var2 >= 9) {
                var3 = -1;
            } else if (mc.player.getInventory().getStack(var2).isOf(var1)) {
                var3 = var2;
            } else {
                var2++;
                continue loop1;
            }

            return var3;
        }
    }

    private Packet id_5960(int var1) {
        return new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var1, this.AutoTrapModule, this.id_5943);
    }

    private void id_5946(Cls_055 var1) {
        if (this.id_1268 != Cls_123.id_2608) {
            if (mc.player != null && mc.world != null && mc.interactionManager != null) {
                switch (this.id_1268) {
                    case id_2609:
                        if (this.id_0825.move() != null) {
                            id_3873.id_5955(this.id_0825.move().inventorySlot(), this.id_0825.move().hotbarSlot());
                            this.id_4885 = true;
                        }

                        this.id_1268 = Cls_123.id_2610;
                        break;
                    case id_2610:
                        if (this.id_5539.move() != null) {
                            id_3873.id_5955(this.id_5539.move().inventorySlot(), this.id_5539.move().hotbarSlot());
                            this.id_0757 = true;
                        }

                        this.id_1268 = this.id_5964();
                        break;
                    case id_2611:
                        if (!mc.player.isOnGround()) {
                            this.id_1268 = Cls_123.Cls_449;
                            return;
                        }

                        id_0432.id_3491(this.id_5539.slot());
                        this.id_1268 = Cls_123.id_2612;
                        break;
                    case id_2612:
                        if (this.id_5937 && this.id_5957(this.id_5539, Items.WIND_CHARGE)) {
                            this.id_2642 = 0;
                            this.id_1268 = Cls_123.id_2613;
                        }

                        this.id_5937 = false;
                    case id_2613:
                    case id_0336:
                    default:
                        break;
                    case Cls_449:
                        id_0432.id_3491(this.id_0825.slot());
                        this.id_1268 = Cls_123.id_2614;
                        break;
                    case id_2614:
                        if (this.id_5937 && this.id_5957(this.id_0825, Items.ENDER_PEARL)) {
                            this.id_5942 = Math.max(1, Math.round(this.Cls_781.id_0175()));
                            this.id_1268 = Cls_123.id_0336;
                        }

                        this.id_5937 = false;
                        break;
                    case id_2615:
                        id_0432.id_3491(this.id_5539.slot());
                        this.id_1268 = Cls_123.id_2616;
                        break;
                    case id_2616:
                        if (this.id_5937 && this.id_5957(this.id_5539, Items.WIND_CHARGE)) {
                            this.id_1268 = Cls_123.id_0768;
                        }

                        this.id_5937 = false;
                        break;
                    case id_0768:
                        id_0432.id_3491(this.id_5941);
                        this.id_1268 = this.id_0757 ? Cls_123.id_1236 : (this.id_4885 ? Cls_123.id_2617 : Cls_123.id_2608);
                        if (this.id_1268 == Cls_123.id_2608) {
                            this.id_5632();
                        }
                        break;
                    case id_1236:
                        this.id_4287(this.id_5539);
                        this.id_0757 = false;
                        this.id_1268 = this.id_4885 ? Cls_123.id_2617 : Cls_123.id_2608;
                        if (this.id_1268 == Cls_123.id_2608) {
                            this.id_5632();
                        }
                        break;
                    case id_2617:
                        this.id_4287(this.id_0825);
                        this.id_4885 = false;
                        this.id_5632();
                }
            } else {
                this.id_5962();
            }
        }
    }

    private Cls_123 id_5964() {
        return this.id_5938 ? Cls_123.id_2611 : Cls_123.Cls_449;
    }

    private void id_5966() {
        if (this.id_1268 == Cls_123.id_2613) {
            this.id_2642++;
            double var1 = mc.player.getY() - this.Cls_712;
            boolean var3 = this.id_2642 >= Math.round(this.id_5936.id_0175());
            boolean var4 = var1 >= this.id_5935.id_0175() && mc.player.getVelocity().y <= 0.08;
            if (var3 || var4) {
                this.id_1268 = Cls_123.Cls_449;
            }
        } else if (this.id_1268 == Cls_123.id_0336 && --this.id_5942 <= 0) {
            this.id_1268 = Cls_123.id_2615;
        }
    }

    private void id_4170(boolean var1) {
        boolean[] var2 = new boolean[9];
        int var3 = this.id_2101(Items.ENDER_PEARL);
        int var4 = this.id_2101(Items.WIND_CHARGE);
        if (var3 != -1) {
            var2[var3] = true;
        }

        if (var4 != -1) {
            var2[var4] = true;
        }

        Cls_693 var5 = this.id_5967(Items.ENDER_PEARL, var3, var2);
        Cls_693 var6 = this.id_5967(Items.WIND_CHARGE, var4, var2);
        if (var5 != null && var6 != null) {
            this.id_0825 = var5;
            this.id_5539 = var6;
            this.id_5941 = mc.player.getInventory().selectedSlot;
            this.id_5938 = var1;
            this.id_1268 = Cls_123.id_2609;
        } else {
            this.id_5632();
        }
    }

    private void id_5970(float var1) {
        this.AutoTrapModule = mc.player.getYaw();
        this.id_5943 = var1;
        Cls_187.id_0613(this.AutoTrapModule, this.id_5943);
        this.id_5937 = true;
    }

    private void id_5971() {
        this.id_5937 = false;
        if (this.id_1268 == Cls_123.id_2612) {
            if (!mc.player.isOnGround()) {
                this.id_1268 = Cls_123.Cls_449;
                return;
            }

            this.Cls_712 = mc.player.getY();
            mc.player.jump();
            this.id_5970(89.5F);
        } else if (this.id_1268 == Cls_123.id_2614 || this.id_1268 == Cls_123.id_2616) {
            this.id_5970(-89.5F);
        }
    }

    private void id_3158(Cls_024 var1) {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            boolean var2 = this.id_5934.id_1934() != -1 && Cls_119.id_0080(this.id_5934.id_1934());
            if (var2 && !this.id_5939 && this.id_1268 == Cls_123.id_2608 && mc.currentScreen == null) {
                this.id_4170(false);
            }

            this.id_5939 = var2;
            boolean var3 = this.id_0610.id_1934() != -1 && Cls_119.id_0080(this.id_0610.id_1934());
            if (var3 && !this.id_5940 && this.id_1268 == Cls_123.id_2608 && mc.currentScreen == null) {
                this.id_4170(true);
            }

            this.id_5940 = var3;
            this.id_5966();
            this.id_5971();
        } else {
            this.id_5962();
        }
    }

    private Cls_693 id_5967(Item var1, int var2, boolean[] var3) {
        int var4 = 0;
        int var5 = 0;
        Cls_693 var6 = null;

        if (var2 != -1) {
            var6 = new Cls_693(var2, null);
        } else {
            var4 = this.id_4687(var1);
            if (var4 == -1) {
                var6 = null;
            } else {
                var5 = this.id_5973(var3);
                if (var5 == -1) {
                    var6 = null;
                } else {
                    var3[var5] = true;
                    var6 = new Cls_693(var5, new Cls_320(var4, var5));
                }
            }
        }

        return var6;
    }

    private int id_5973(boolean[] var1) {
        for (int var2 = 0; var2 < 9; var2++) {
            if (!var1[var2] && mc.player.getInventory().getStack(var2).isEmpty()) {
                int var10 = var2;
                if (Cls_834.id_0661() == 0) {
                    var10 = var2 ^ 48745;
                }

                return var10;
            }
        }

        for (int var5 = 0; var5 < (9); var5++) {
            if (!var1[var5] && var5 != mc.player.getInventory().selectedSlot && !(mc.player.getInventory().getStack(var5).getItem() instanceof SwordItem)) {
                return var5;
            }
        }

        for (int var6 = 0; var6 < 9; var6++) {
            if (!var1[var6] && var6 != mc.player.getInventory().selectedSlot) {
                return var6;
            }
        }

        for (int var7 = 0; var7 < (9); var7++) {
            if (!var1[var7]) {
                return var7;
            }
        }

        return -1;
    }

    private void id_5962() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null) {
            if (mc.interactionManager != null) {
                if (!(this.id_5941 < 0)) {
                    if (this.id_5941 < 9) {
                        id_0432.id_3491(this.id_5941);
                    }
                }

                if (this.id_0757) {
                    this.id_4287(this.id_5539);
                }

                if (this.id_4885) {
                    this.id_4287(this.id_0825);
                }
            }
        }

        this.id_5632();
    }

    private void id_5632() {
        this.id_1268 = Cls_123.id_2608;
        this.id_0825 = null;
        this.id_5539 = null;
        this.id_4885 = false;
        this.id_0757 = false;
        this.id_5937 = false;
        this.id_5941 = -1;
        this.id_5942 = 0;
        this.id_2642 = 0;
        this.Cls_712 = 0.0;
        this.AutoTrapModule = 0.0F;
        this.id_5943 = 0.0F;
    }

    private void id_4287(Cls_693 var1) {
        if (!Cls_834.id_0025()) {
            if (var1 != null) {
                if (var1.move() != null) {
                    id_5954(var1.move().inventorySlot(), var1.move().hotbarSlot());
                }
            }

            return;
        }

        throw null;
    }
}
