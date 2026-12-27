package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;

@ModuleInfo(name = "ElytraMotion", category = ModuleCategory.id_2772, desc = "Freezes player when flying on elytra and close to Aura target")
public class ElytraMotionModule extends ModuleBase {
    private final Cls_366 id_8435 = new Cls_366(this, "Distance")
        .id_0154(0.1F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(3.0F);
    private final Cls_214 id_4436 = new Cls_214(this, "Swap Chestplate").id_0305(true);
    private final Cls_214 id_5639 = new Cls_214(this, "Use Firework", this::id_8436).id_0305(true);
    private final Cls_214 Cls_255 = new Cls_214(this, "Legit", this::Cls_827).id_0305(false);
    private boolean id_6793 = false;
    private final Cls_255<Cls_024> id_5525 = this::id_6399;
    private static final int id_8437 = 735873918;
    private static final int id_8438 = -1210306737;

    @Override
    public void nt() {
        this.id_6793 = false;
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_6793) {
            id_2036(this);
            this.id_6793 = false;
        }
    }

    private boolean id_8436() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_4436.id_0179();
        }
    }

    private void id_8442() {
        int var1 = 0;

        if (mc.player == null) {
            return;
        }

        if (mc.interactionManager != null) {
            Item[] var10001 = new Item[6];
            var10001[0] = Items.NETHERITE_CHESTPLATE;
            var10001[1] = Items.DIAMOND_CHESTPLATE;
            var10001[2] = Items.IRON_CHESTPLATE;
            var10001[3] = Items.GOLDEN_CHESTPLATE;
            var10001[4] = Items.CHAINMAIL_CHESTPLATE;
            var10001[5] = Items.LEATHER_CHESTPLATE;
            var1 = id_7490(this, var10001);
            if (var1 != -1) {
                mc.interactionManager
                    .clickSlot(
                        mc.player.currentScreenHandler.syncId, var1, 6, SlotActionType.SWAP, mc.player
                    );
            }

            return;
        }
    }

    private void id_8443() {
        int var1 = 0;

        if (mc.player != null) {
            if (mc.interactionManager != null) {
                var1 = this.id_7086(Items.ELYTRA);
                if (var1 != -1) {
                    mc.interactionManager
                        .clickSlot(mc.player.currentScreenHandler.syncId, var1, 6, SlotActionType.SWAP, mc.player);
                    if (!mc.player.isGliding()) {
                        mc.player.startGliding();
                        mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_FALL_FLYING));
                        if (this.id_5639.id_0179()) {
                            this.id_0516();
                        }
                    }
                }

                return;
            }
        }
    }

    private boolean Cls_827() {
        return !this.id_4436.id_0179() || !this.id_5639.id_0179();
    }

    private static void id_8444() {
        Cls_834.id_0022();
    }

    private static ItemStack id_8445(PlayerInventory var0, int var1) {
        return var0.getStack(var1);
    }

    private static int Cls_004(DefaultedList var0) {
        return var0.size();
    }

    private static String[] pgnrxaoirl(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_0516() {
        if (!Cls_834.id_0021()) {
            id_8444();
        }

        int var1 = -1;

        for (int var2 = 0; var2 < 9; var2++) {
            ItemStack var3 = id_8445(mc.player.getInventory(), var2);
            if (!var3.isEmpty() && var3.getItem() == Items.FIREWORK_ROCKET) {
                var1 = var2;
                break;
            }
        }

        if (var1 != -1) {
            int var7 = mc.player.getInventory().selectedSlot;
            mc.player.getInventory().selectedSlot = var1;
            mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
            mc.player.swingHand(Hand.MAIN_HAND);
            mc.player.getInventory().selectedSlot = var7;
        }
    }

    private int id_7086(Item... var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player == null) {
            return -1;
        }

        for (Item var5 : var1) {
            for (int var6 = 0; var6 < Cls_004(mc.player.currentScreenHandler.slots); var6++) {
                ItemStack var7 = mc.player.currentScreenHandler.getSlot(var6).getStack();
                if (!var7.isEmpty() && var7.getItem() == var5) {
                    return var6;
                }
            }
        }

        return -1;
    }

    private static String id_3728(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 925379457 ^ var2 - var5) + id_8438, 12) ^ id_8437 + var5 * -1796832797);
        }

        return new String(var4);
    }

    private static void id_2036(ElytraMotionModule var0) {
        var0.id_8443();
    }

    private static int id_7490(ElytraMotionModule var0, Item[] var1) {
        return var0.id_7086(var1);
    }

    private void id_6399(Cls_024 var1) {
        if (mc.player != null && mc.world != null) {
            LivingEntity var2 = AuraModule.id_4217().id_4673();
            if (var2 == null) {
                if (this.id_6793) {
                    this.id_8443();
                    this.id_6793 = false;
                }
            } else {
                Vec3d var3 = var2.getPos();
                float var4 = (float)var3.distanceTo(mc.player.getEyePos());
                boolean var5 = mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
                if (var4 < this.id_8435.id_0175() && (this.id_6793 || mc.player.isGliding())) {
                    if (var5 && this.id_4436.id_0179()) {
                        this.id_8442();
                        this.id_6793 = true;
                    }

                    mc.player.setVelocity(Vec3d.ZERO);
                } else if (this.id_6793) {
                    this.id_8443();
                    this.id_6793 = false;
                }
            }
        }
    }
}
