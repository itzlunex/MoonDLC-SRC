package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.client.util.InputUtil.Key;

@ModuleInfo(name = "ElytraHelper", category = ModuleCategory.id_2773, desc = "Provides helper utilities for safer elytra flight")
public class ElytraHelperModule extends ModuleBase {
    private final Cls_095 id_11018 = new Cls_095(this, "Firework Key").id_1937(-1);
    private final Cls_214 id_11019 = new Cls_214(this, "Auto Start").id_0305(true);
    private final Cls_214 id_1535 = new Cls_214(this, "Fast Start", this::id_7846).id_0305(true);
    private final Cls_214 id_1096 = new Cls_214(this, "Combat Relaunch").id_0305(true);
    private final Cls_366 id_8155 = new Cls_366(this, "Relaunch Delay", this::id_11020)
        .id_0154(0.0F)
        .id_0155(1000.0F)
        .id_0156(25.0F)
        .id_0157(175.0F);
    private final Cls_214 id_10360 = new Cls_214(this, "Relaunch Firework", this::id_6413).id_0305(true);
    private final Cls_214 id_3672 = new Cls_214(this, "Auto Firework").id_0305(false);
    private final Cls_366 id_4740 = new Cls_366(this, "Delay", this::Cls_233)
        .id_0154(100.0F)
        .id_0155(2000.0F)
        .id_0156(25.0F)
        .id_0157(650.0F);
    private final Cls_214 id_11021 = new Cls_214(this, "Only With Target", this::id_5484).id_0305(false);
    private final Cls_214 id_4956 = new Cls_214(this, "Only While Gliding", this::id_11022).id_0305(true);
    private final Cls_447 Cls_553 = new Cls_447();
    private final Cls_447 id_7161 = new Cls_447();
    private boolean id_11023 = false;
    private boolean id_0915 = false;
    private boolean Cls_719 = false;
    private Cls_228 id_2692 = Cls_228.id_4674;
    private boolean id_2795;
    private final Cls_255<Cls_024> id_0218 = this::id_9045;
    private static final int id_5755 = -869962450;
    private static final int Cls_148 = 1413921618;

    @Override
    public void nt() {
        this.id_11023 = false;
        this.id_0915 = false;
        this.Cls_719 = false;
        this.id_2692 = Cls_228.id_4674;
        this.id_2795 = false;
        this.Cls_553.id_0237();
        this.id_7161.id_0237();
    }

    @Override
    public void nc() {
        this.id_11023 = false;
        this.id_0915 = false;
        this.Cls_719 = false;
        this.id_11025();
        this.id_2692 = Cls_228.id_4674;
        this.id_2795 = false;
    }

    private boolean id_11020() {
        return !this.id_1096.id_0179();
    }

    private void id_9045(Cls_024 var1) {
        boolean var2 = false;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player == null) {
            return;
        }

        if (mc.world != null) {
            if (!this.id_11028()) {
                var2 = this.id_11029();
                if (!var2) {
                    this.id_8968();
                }

                this.id_11030();
                this.id_11031();
                return;
            }

            return;
        }
    }

    private boolean id_6413() {
        return !this.id_1096.id_0179();
    }

    private boolean id_11022() {
        return !this.id_3672.id_0179();
    }

    private boolean Cls_233() {
        return !this.id_3672.id_0179();
    }

    private boolean id_11029() {
        boolean var1 = false;
        boolean var2 = false;

        block1: {
            if (this.id_1096.id_0179()) {
                var1 = mc.player
                    .getEquippedStack(
                        EquipmentSlot.CHEST
                    )
                    .isOf(
                        Items.ELYTRA
                    );
                if (var1) {
                    if (!mc.player.isTouchingWater()) {
                        if (!mc.player.isSubmergedInWater()) {
                            if (!mc.player.isInLava()) {
                                if (!mc.player.isGliding()) {
                                    if (this.id_0915) {
                                        if (mc.player.isOnGround()) {
                                            var2 = true;
                                            break block1;
                                        }

                                        this.id_11032(
                                            this.Cls_719
                                        );
                                        this.id_11023 = true;
                                        this.id_0915 = false;
                                        this.Cls_719 = false;
                                        this.id_7161.id_0237();
                                        var2 = true;
                                        break block1;
                                    }

                                    if (!mc.player.isOnGround()) {
                                        var2 = false;
                                        break block1;
                                    }

                                    if (this.id_7161.Cls_363((long)this.id_8155.id_0175())) {
                                        mc.player.jump();
                                        this.id_0915 = true;
                                        this.Cls_719 = this.id_10360.id_0179();
                                        this.id_11023 = true;
                                        this.id_7161.id_0237();
                                        var2 = true;
                                        break block1;
                                    }

                                    var2 = true;
                                    break block1;
                                }

                                this.id_0915 = false;
                                this.Cls_719 = false;
                                var2 = false;
                                break block1;
                            }
                        }
                    }
                }

                this.id_0915 = false;
                this.Cls_719 = false;
                var2 = false;
            } else {
                this.id_0915 = false;
                this.Cls_719 = false;
                var2 = false;
            }
        }

        return var2;
    }

    private void id_11032(boolean var1) {
        if (this.id_2692 == Cls_228.id_4674) {
            if (mc.player != null) {
                if (!mc.player.isOnGround()) {
                    this.id_2795 = (boolean)var1;
                    mc.options.jumpKey.setPressed(false);
                    this.id_2692 = Cls_228.id_4675;
                    return;
                }
            }
        }
    }

    private void id_8968() {
        boolean var1 = mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
        if (!var1) {
            this.id_11023 = false;
        } else if (mc.player.isOnGround() || mc.player.isTouchingWater() || mc.player.isSubmergedInWater() || mc.player.isInLava()) {
            this.id_11023 = false;
        } else if (this.id_11019.id_0179() && !mc.player.isGliding() && !(mc.player.fallDistance <= 0.0F)) {
            this.id_11032((boolean)(this.id_1535.id_0179() && !this.id_11023));
            this.id_11023 = true;
        }
    }

    private boolean id_11028() {
        boolean var1 = false;

        block1: {
            if (this.id_2692 != Cls_228.id_4674) {
                if (mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
                    if (!mc.player.isOnGround()) {
                        if (!mc.player.isTouchingWater()) {
                            if (!mc.player.isSubmergedInWater()) {
                                if (!mc.player.isInLava()) {
                                    if (this.id_2692 != Cls_228.id_4675) {
                                        this.id_11025();
                                        this.id_2692 = Cls_228.id_4674;
                                        var1 = true;
                                        break block1;
                                    }

                                    mc.player.startGliding();
                                    mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_FALL_FLYING));
                                    mc.options.jumpKey.setPressed(true);
                                    if (this.id_2795) {
                                        this.id_11037();
                                        this.Cls_553.id_0237();
                                    }

                                    this.id_2795 = false;
                                    this.id_2692 = Cls_228.id_4676;
                                    var1 = true;
                                    break block1;
                                }
                            }
                        }
                    }
                }

                this.id_11025();
                this.id_2692 = Cls_228.id_4674;
                this.id_2795 = false;
                var1 = true;
            } else {
                var1 = false;
            }
        }

        return var1;
    }

    private void id_11025() {
        if (mc.options != null) {
            if (mc.getWindow() != null) {
                mc.options.jumpKey.setPressed(InputUtil.isKeyPressed(mc.getWindow().getHandle(), mc.options.jumpKey.getDefaultKey().getCode()));
                return;
            }
        }
    }

    private void id_11030() {
        if (!mc.player.isGliding()) {
            return;
        }

        if (this.id_11018.id_1934() != -1) {
            if (Cls_119.id_0080(this.id_11018.id_1934())) {
                if (this.Cls_553.Cls_363(500L)) {
                    this.id_11037();
                    this.Cls_553.id_0237();
                }
            }
        }
    }

    private void id_11031() {
        if (this.id_3672.id_0179()) {
            if (!this.id_4956.id_0179() || mc.player.isGliding()) {
                LivingEntity var1 = AuraModule.id_4217().id_4673();
                boolean var2 = var1 != null;
                if (!this.id_11021.id_0179() || var2) {
                    if (this.Cls_553.Cls_363((long)this.id_4740.id_0175())) {
                        double var3 = Math.hypot(mc.player.getVelocity().x, mc.player.getVelocity().z)
                            * 20.0;
                        if (var2) {
                            double var5 = mc.player.getPos().distanceTo(var1.getPos());
                            double var7 = Math.hypot(var1.getVelocity().x, var1.getVelocity().z)
                                * 20.0;
                            if (var5 < 5.0
                                && var3 > var7 * 0.9) {
                                return;
                            }
                        } else if (var3 > 22.0) {
                            return;
                        }

                        this.id_11037();
                        this.Cls_553.id_0237();
                    }
                }
            }
        }
    }

    private void id_11037() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.player != null && mc.interactionManager != null) {
            int var1 = -1;

            for (int var2 = 0; var2 < (9); var2++) {
                ItemStack var3 = mc.player.getInventory().getStack(var2);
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
    }

    private boolean id_7846() {
        return !this.id_11019.id_0179();
    }

    private boolean id_5484() {
        return !this.id_3672.id_0179();
    }
}
