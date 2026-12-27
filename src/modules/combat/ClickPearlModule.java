package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "Click Pearl", category = ModuleCategory.id_2772, desc = "Throws an ender pearl instantly from a bind")
public class ClickPearlModule extends ModuleBase {
    private final Cls_095 id_10663 = new Cls_095(this, "Throw Key");
    private final Cls_214 id_11192 = new Cls_214(this, "Legit").id_0305(false);
    private Cls_809 id_5926 = Cls_809.id_11193;
    private boolean Cls_406;
    private boolean id_6121;
    private int id_5856 = -1;
    private int id_6446 = -1;
    private int id_1069 = -1;
    private final Cls_255<Cls_024> id_10223 = this::id_9696;
    private final Cls_255<Cls_055> id_11194 = this::id_0656;
    private static final int id_4360 = -1395775532;
    private static final int id_9935 = 1777760156;

    @Override
    public void nt() {
        this.Cls_406 = false;
        this.id_5396();
    }

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_11196();
        this.Cls_406 = false;
    }

    private void id_9696(Cls_024 var1) {
        if (mc.player != null && mc.world != null && mc.interactionManager != null) {
            boolean var2 = this.id_10663.id_1934() != -1 && Cls_119.id_0080(this.id_10663.id_1934());
            if (var2 && !this.Cls_406 && this.id_5926 == Cls_809.id_11193 && mc.currentScreen == null) {
                this.id_10230();
            }

            this.Cls_406 = var2;
        } else {
            this.id_11196();
        }
    }

    private void id_0656(Cls_055 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_5926 != Cls_809.id_11193) {
            if (mc.player != null && mc.world != null && mc.interactionManager != null) {
                switch (this.id_5926) {
                    case id_11199:
                        id_3873.id_5955(this.id_1069, this.id_6446);
                        this.id_6121 = true;
                        this.id_5926 = Cls_809.id_9399;
                        break;
                    case id_9399:
                        this.id_9147();
                        if (this.id_11192.id_0179()) {
                            this.id_5926 = Cls_809.id_11200;
                        } else {
                            this.id_11201();
                        }
                        break;
                    case id_11200:
                        this.id_11201();
                        break;
                    case id_0460:
                        this.id_7090();
                        this.id_5926 = this.id_6121 ? Cls_809.id_8053 : Cls_809.id_11193;
                        if (this.id_5926 == Cls_809.id_11193) {
                            this.id_5396();
                        }
                        break;
                    case id_8053:
                        id_3873.id_5955(this.id_1069, this.id_6446);
                        this.id_5396();
                        break;
                    default:
                        this.id_5396();
                }
            } else {
                this.id_11196();
            }
        }
    }

    private void id_10230() {
        int var1 = this.id_0380();
        if (var1 != -1) {
            this.id_5856 = mc.player.getInventory().selectedSlot;
            if (var1 == (45)) {
                this.id_6446 = 45;
                this.id_5926 = Cls_809.id_11200;
            } else if (var1 < 9) {
                this.id_6446 = var1;
                this.id_5926 = var1 == this.id_5856 ? Cls_809.id_11200 : Cls_809.id_9399;
            } else {
                int var2 = this.id_11209();
                if (var2 == -1) {
                    this.id_5396();
                } else {
                    this.id_1069 = var1;
                    this.id_6446 = var2;
                    this.id_5926 = Cls_809.id_11199;
                }
            }
        }
    }

    private void id_9147() {
        if (this.id_6446 >= 0) {
            if (this.id_6446 <= (8)) {
                if (this.id_6446 != this.id_5856) {
                    if (this.id_11192.id_0179()) {
                        id_0432.id_3491(this.id_6446);
                    } else {
                        id_11204(this.id_6446);
                    }

                    return;
                }
            }
        }
    }

    private void id_11201() {
        Hand var1 = this.id_6446 == 45 ? Hand.OFF_HAND : Hand.MAIN_HAND;
        if (!this.id_11205(var1)) {
            this.id_11196();
        } else {
            Cls_772 var2 = Moondlc.getInstance().getRotationHandler().Cls_820();
            float var3 = var2.id_0036();
            float var4 = var2.id_0029();
            boolean var5 = Cls_768.id_4385;
            Cls_768.id_4385 = true;

            try {
                ((ClientPlayerInteractionManagerAccessor)mc.interactionManager).invokeSendSequencedPacket(mc.world, varSeq -> ClickPearlModule.id_4103(var1, var3, var4, varSeq));
                mc.player.swingHand(var1);
            } finally {
                Cls_768.id_4385 = var5;
            }

            if (this.id_6446 != (45) && this.id_6446 != this.id_5856) {
                this.id_5926 = Cls_809.id_0460;
            } else if (this.id_6121) {
                this.id_5926 = Cls_809.id_8053;
            } else {
                this.id_5396();
            }
        }
    }

    private boolean id_11205(Hand var1) {
        if (var1 == Hand.OFF_HAND) {
            int var6 = mc.player.getOffHandStack().isOf(Items.ENDER_PEARL) ? 1 : 0;
            if (Cls_834.id_0661() == 0) {
                var6 ^= 3492;
            }

            return var6 != 0;
        } else {
            return this.id_6446 >= 0
                && this.id_6446 < (9)
                && mc.player.getInventory().getStack(this.id_6446).isOf(Items.ENDER_PEARL);
        }
    }

    private static Packet id_4103(Hand var0, float var1, float var2, int var3) {
        return new PlayerInteractItemC2SPacket(var0, var3, var1, var2);
    }

    private int id_0380() {
        int var1 = 0;
        int var2 = 0;

        block1: {
            if (mc.player.getOffHandStack().isOf(Items.ENDER_PEARL)) {
                var2 = Integer.rotateLeft(1474560, 17);
            } else {
                var1 = 0;
                while (var1 < (36)) {
                    if (!mc.player.getInventory().getStack(var1).isOf(Items.ENDER_PEARL)) {
                        var1++;
                    } else {
                        var2 = var1;
                        break block1;
                    }
                }
                var2 = -1;
            }
        }

        return var2;
    }

    private int id_11209() {
        for (int var1 = 0; var1 < 9; var1++) {
            if (mc.player.getInventory().getStack(var1).isEmpty()) {
                return var1;
            }
        }

        for (int var5 = 0; var5 < 9; var5++) {
            if (var5 != this.id_5856) {
                return var5;
            }
        }

        return this.id_5856;
    }

    private void id_7090() {
        if (this.id_5856 >= 0 && this.id_5856 <= 8 && mc.player != null) {
            if (this.id_11192.id_0179()) {
                id_7496(this.id_5856);
            } else {
                id_7766(this.id_5856);
            }
        }
    }

    private void id_11196() {
        if (this.id_5926 == Cls_809.id_11193) {
            this.id_5396();
            return;
        }

        if (mc.player != null) {
            if (mc.interactionManager != null) {
                this.id_7090();
                if (this.id_6121) {
                    if (this.id_1069 >= (9)) {
                        if (this.id_1069 < (36)) {
                            if (this.id_6446 >= 0) {
                                if (!(this.id_6446 >= 9)) {
                                    id_3873.id_5955(this.id_1069, this.id_6446);
                                }
                            }
                        }
                    }
                }
            }
        }

        this.id_5396();
    }

    private static void id_7496(int var0) {
    }

    private static void id_7766(int var0) {
    }

    private void id_5396() {
        this.id_5926 = Cls_809.id_11193;
        this.id_6121 = false;
        this.id_5856 = -1;
        this.id_6446 = -1;
        this.id_1069 = -1;
    }

    private static void id_11204(int var0) {
    }
}
