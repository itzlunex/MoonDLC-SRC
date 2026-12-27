package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.Moondlc;

public class Cls_216 implements Cls_412 {
    private int id_4429;
    private float Cls_585 = 0.94F;
    private boolean id_4430;
    private long id_4431;
    private long id_4432;
    private long id_4433 = 0L;
    private long id_3687 = 0L;
    private boolean id_4434 = true;

    private static boolean id_4436() {
        return Cls_834.id_0021();
    }

    private static boolean id_4140(Cls_216 var0, ClientPlayerEntity var1) {
        return var0.id_1439(var1);
    }

    private static String[] id_4437(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_4438(ClientPlayerEntity var1, boolean var2, boolean var3, boolean var4, boolean var5) {
        if (var1 == null) {
            return false;
        }

        if (var2) {
            return System.nanoTime() >= this.id_4431;
        }

        boolean var6 = id_2373.id_4439();
        boolean var7 = id_4440(var1) || var6 && !HitMarkerModule(var1) || CriticalsModule.nfI() != null && CriticalsModule.nfI().id_0007() && CriticalsModule.nfI().nU();
        float var8 = !var5 && !var7 ? this.id_4441(var3, var4, var5) : 0.9F;
        if (var1.getAttackCooldownProgress(0.5F) < var8) {
            this.id_4433 = 0L;
            return false;
        }

        if (!var5 && !this.id_4434 && !var7) {
            if (this.id_4433 == 0L) {
                this.id_4433 = id_4442();
                this.id_3687 = (long)(
                    (
                            5.0
                                + id_4443() * 15.0
                        )
                        * 1000000.0
                );
            }

            return System.nanoTime() - this.id_4433 >= this.id_3687;
        } else {
            this.id_4433 = 0L;
            return true;
        }
    }

    public float id_4444(ClientPlayerEntity var1, boolean var2, boolean var3, boolean var4, boolean var5) {
        if (var2) {
            return Math.max(0.0F, (float)(this.id_4431 - System.nanoTime()) / 5.0E7F);
        }

        if (var1 == null) {
            return 1.0F / 0.0F;
        }

        double var6 = var1.getAttributeValue(EntityAttributes.ATTACK_SPEED);
        if (var6 <= 0.0) {
            return 1.0F / 0.0F;
        }

        float var8 = (float)(20.0 / var6);
        float var9 = var1.getAttackCooldownProgress(0.5F);
        float var10 = this.id_4441(var3, var4, var5);
        return Math.max(0.0F, (var10 - var9) * var8);
    }

    public void id_4445(ClientPlayerEntity var1) {
        if (var1 != null) {
            if (this.id_4430) {
                var1.setSprinting(true);
            }
        }

        this.id_4430 = false;
        this.id_4432 = 0L;
        AuraModule.id_4446 = false;
    }

    public boolean id_4447(
        ClientPlayerEntity var1,
        LivingEntity var2,
        Box var3,
        float var4,
        float var5,
        double var6,
        boolean var8,
        Cls_307 var9,
        Cls_830 var10,
        boolean var11,
        boolean var12,
        boolean var13,
        boolean var14,
        boolean var15,
        boolean var16,
        Runnable var17,
        boolean var18,
        boolean var19,
        boolean var20,
        boolean var21,
        float var22,
        float var23
    ) {
        if (var1 != null && var2 != null && var2.isAlive()) {
            this.id_2993(var1, var9, var10);
            if (var12 && id_2373.id_4448()) {
                this.id_4445(var1);
                return false;
            }

            Box var24 = var3 != null ? var3.expand(var2.getTargetingMargin()) : var2.getBoundingBox().expand(var2.getTargetingMargin());
            if (id_4449.id_0578(var1, var24) > var6) {
                this.id_4445(var1);
                return false;
            }

            boolean var25 = this.id_4450(var1, var9, var16, var21);
            if (var10 != Cls_830.id_4451 && var25 && !this.id_1439(var1)) {
                boolean var26 = var1.isSprinting() || this.id_4452();
                this.id_4453(var1, var26);
                if (var26 && var10 == Cls_830.id_4454) {
                    return false;
                }
            }

            if (!this.id_4438(var1, var18, var19, var20, var21)) {
                if (!var25 && !this.id_1439(var1)) {
                    this.id_4445(var1);
                }

                return false;
            } else if (!var14) {
                if (!var25 && !this.id_1439(var1)) {
                    this.id_4445(var1);
                }

                return false;
            } else {
                boolean var28 = var8 && !var13;
                if (!id_4449.id_4455(var1, var24, var4, var5, var6, var28)) {
                    if (!var25 && !this.id_1439(var1)) {
                        this.id_4445(var1);
                    }

                    return false;
                } else {
                    boolean var27 = var15 && var9 != Cls_307.id_4456 && this.id_4457(var1);
                    if (var27) {
                        var1.jump();
                        return false;
                    }

                    if (!this.id_1091(var1, var2, var6, var9, var21)) {
                        if (!var25 && !this.id_1439(var1)) {
                            this.id_4445(var1);
                        }

                        return false;
                    } else {
                        if (var17 != null) {
                            var17.run();
                        }

                        this.id_4458(var1, var2, var11);
                        this.id_4433 = 0L;
                        if (var18) {
                            this.id_4459(var22, var23, var19, var21);
                        } else {
                            this.Cls_585 = this.id_4460();
                        }

                        AuraModule.id_4446 = false;
                        this.id_4432 = 0L;
                        if (this.id_4430) {
                            this.id_4430 = false;
                        }

                        return true;
                    }
                }
            }
        } else {
            this.id_4445(var1);
            return false;
        }
    }

    public void id_4461() {
        this.id_4434 = true;
        this.id_4433 = 0L;
    }

    private boolean id_1439(ClientPlayerEntity var1) {
        boolean var2 = false;

        block1: {
            if (AuraModule.id_4446) {
                if (var1 != null) {
                    if (!var1.isOnGround()) {
                        if (System.currentTimeMillis() <= this.id_4432) {
                            var2 = true;
                            break block1;
                        }

                        this.id_4445(var1);
                        var2 = false;
                        break block1;
                    }
                }

                this.id_4445(var1);
                var2 = false;
            } else {
                var2 = false;
            }
        }

        return var2;
    }

    private float id_4462() {
        float var1 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var1 = id_4463(this);
        return id_4464(Float.intBitsToFloat(id_4465(872415240, 27)) / var1, 1.0F, 3.0F);
    }

    private int id_4467(ClientPlayerEntity var1) {
        if (id_4449.id_4468(var1)) {
            return 0;
        }

        boolean var2 = !var1.isOnGround();
        double var3 = var1.getVelocity().y;
        if (!var2) {
            boolean var5 = mc.options != null && mc.options.jumpKey.isPressed();
            if (!var5) {
                return -1;
            }

            var3 = 0.42;
        }

        float var7 = var1.fallDistance;

        for (int var6 = 1; var6 <= 8; var6++) {
            var3 = (var3 - 0.08) * 0.98;
            if (var3 < 0.0) {
                var7 += (float)(-var3);
                if (var7 > 0.0F) {
                    return var6;
                }
            }
        }

        return -1;
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void id_4458(ClientPlayerEntity var1, LivingEntity var2, boolean var3) {
        if (!id_4436()) {
            Cls_834.id_0022();
        }

        int var4 = var1.getInventory().selectedSlot;
        int var5 = -1;
        int var6 = -1;
        int var7 = -1;
        if (var3 && id_4469(this, var2)) {
            var5 = id_4470(this, var1);
            if (var5 == -1) {
                var6 = this.id_3287(var1);
                if (var6 != -1) {
                    var7 = id_0432.id_4471();
                    if (var7 != -1) {
                        var5 = var7;
                    }
                }
            }
        }

        boolean var8 = var5 != -1 && var5 != var4;
        if (var8) {
            var1.getInventory().selectedSlot = var5;
        }

        boolean var14 = false /* VF: Semaphore variable */;

        try {
            var14 = true;
            id_3002(mc.interactionManager, var1, var2);
            var1.swingHand(Hand.MAIN_HAND);
            var14 = false;
        } finally {
            if (var14) {
                if (var8) {
                    id_4473(var1).selectedSlot = var4;
                }
            }
        }

        if (var8) {
            var1.getInventory().selectedSlot = var4;
        }

        this.id_4434 = false;
        this.id_4429++;
    }

    private static float id_4474(float var0, float var1) {
        return Math.min(var0, var1);
    }

    private boolean id_0571(ClientPlayerEntity var1, LivingEntity var2, double var3) {
        if (var1 != null && var2 != null) {
            double var5 = id_4476(var1, var2.getBoundingBox().expand(id_4477(var2)));
            if (var5 >= var3 - 0.15000000596046448) {
                Vec3d var7 = var1.getVelocity();
                Vec3d var8 = var2.getVelocity();
                double var9 = var2.getX() - id_4478(var1);
                double var11 = var2.getZ() - var1.getZ();
                double var13 = Math.hypot(var9, var11);
                if (var13 > 1.0E-4) {
                    double var15 = var8.x - var7.x;
                    double var17 = var8.z - var7.z;
                    double var19 = (var15 * var9 + var17 * var11) / var13;
                    return var19 > 0.05;
                }
            }

            return false;
        } else {
            int var25 = 0;
            if (Cls_834.id_0661() == 0) {
                var25 = 0 ^ 14092;
            }

            return var25 != 0;
        }
    }

    private static ItemStack id_4479(PlayerEntity var0) {
        return var0.getActiveItem();
    }

    private static double id_4443() {
        return Math.random();
    }

    private static boolean LogoutSpotModule(PlayerEntity var0) {
        return var0.isUsingItem();
    }

    private void id_4480(ClientPlayerEntity var1) {
        if (!Cls_834.id_0021()) {
            id_0372();
        }

        if (var1 != null) {
            var1.setSprinting(false);
            if (mc.options != null) {
                if (mc.options.sprintKey != null) {
                    mc.options.sprintKey.setPressed(false);
                }

                return;
            }
        }
    }

    private boolean id_1091(ClientPlayerEntity var1, LivingEntity var2, double var3, Cls_307 var5, boolean var6) {
        if (var1.getMainHandStack().isOf(Items.MACE)) {
            return true;
        }

        if (var5 == Cls_307.id_4456) {
            return true;
        }

        CriticalsModule var7 = id_4481();
        if (var7 != null && id_4482(var7) && id_4483(var7)) {
            return true;
        }

        if (!id_4449.id_4484(var1)) {
            return true;
        }

        boolean var8 = id_4449.id_4468(var1);
        if (var5 == Cls_307.id_4485) {
            return var8;
        }

        if (var5 != Cls_307.id_4486) {
            return true;
        }

        if (var8) {
            return true;
        }

        if (!id_4487(var1)) {
            return false;
        }

        boolean var9 = mc.options != null && id_4488(mc.options.jumpKey);
        return !var9;
    }

    public boolean id_0493() {
        return this.id_1439(mc.player);
    }

    private boolean id_4490(LivingEntity var1) {
        if (!(var1 instanceof PlayerEntity var2)) {
            int var12 = 0;
            if (Cls_834.id_0661() == 0) {
                var12 = 0 ^ '\uf8fd';
            }

            return var12 != 0;
        } else {
            ItemStack var3 = var2.getOffHandStack();
            ItemStack var4 = id_4491(var2);
            boolean var5 = var3.getItem() instanceof ShieldItem || var4.getItem() instanceof ShieldItem;
            if (!var5) {
                return false;
            }

            if (var2.isBlocking()) {
                return true;
            }

            if (!LogoutSpotModule(var2)) {
                return false;
            }

            ItemStack var6 = id_4479(var2);
            return id_4492(var6) instanceof ShieldItem || var6.isEmpty() && (var3.getItem() instanceof ShieldItem || Cls_464(var4) instanceof ShieldItem);
        }
    }

    private void id_4453(ClientPlayerEntity var1, boolean var2) {
        this.id_4430 |= var2;
        this.id_4432 = System.currentTimeMillis() + (1200L);
        AuraModule.id_4446 = true;
        this.id_4480(var1);
    }

    private void id_2993(ClientPlayerEntity var1, Cls_307 var2, Cls_830 var3) {
        if (var3 != Cls_830.id_4451) {
            if (var2 != Cls_307.id_4456) {
                if (!var1.getMainHandStack().isOf(Items.MACE)) {
                    if (!id_4140(this, var1)) {
                        return;
                    }

                    id_4493(this, var1);
                    return;
                }
            }
        }

        this.id_4445(var1);
    }

    private boolean id_4452() {
        return mc.options != null && mc.options.sprintKey.isPressed();
    }

    private float id_4441(boolean var1, boolean var2, boolean var3) {
        if (var3) {
            return 1.0F;
        }

        float var4 = 1.0F;
        if (var2) {
            var4 = 0.97F
                + (float)(Math.random() * 0.029999999329447746);
        }

        return Math.min(var4, 1.0F);
    }

    private float id_4460() {
        return 1.0F;
    }

    private float id_4494() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        float var1 = 20.0F;
        if (Moondlc.getInstance().getTpsHandler() != null) {
            var1 = Moondlc.getInstance().getTpsHandler().id_4495();
        }

        return Float.isFinite(var1) && var1 > 0.0F ? var1 : 20.0F;
    }

    private void id_4459(float var1, float var2, boolean var3, boolean var4) {
        float var5 = Math.max(1.0F, id_4474(var1, var2));
        float var6 = Math.max(var5, id_4496(var1, var2));
        float var7 = var4 ? var6 : var5 + (float)(Math.random() * (var6 - var5));
        long var8 = (long)(1.0E9F / var7);
        if (var3) {
            var8 = Math.max(50000000L, (long)((float)var8 * this.id_4462()));
        }

        this.id_4431 = id_4498() + var8;
    }

    private boolean id_4450(ClientPlayerEntity var1, Cls_307 var2, boolean var3, boolean var4) {
        if (var2 == Cls_307.id_4456 || var1.getMainHandStack().isOf(Items.MACE)) {
            return false;
        }

        if (this.id_4499(var1)) {
            return false;
        }

        if (AuraModule.id_4446 && !var1.isOnGround()) {
            return true;
        }

        if (!var1.isOnGround() && var1.fallDistance > 0.0F) {
            return true;
        }

        if (!var3) {
            return !var1.isOnGround() && var1.getVelocity().y < 0.0;
        }

        int var5 = this.id_4467(var1);
        int var6 = var4 ? 1 : 2;
        return var5 >= 0 && var5 <= var6;
    }

    private boolean id_4457(ClientPlayerEntity var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.isOnGround()
                && !var1.isClimbing()
                && !var1.isTouchingWater()
                && !var1.isInLava()
                && !var1.hasVehicle()
                && !var1.getAbilities().flying;
        }
    }

    private int id_3287(ClientPlayerEntity var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        int var2 = -1;
        int var3 = -1;

        for (int var4 = 9; var4 < (36); var4++) {
            ItemStack var5 = var1.getInventory().getStack(var4);
            if (var5.getItem() instanceof AxeItem) {
                int var6 = this.id_4500(var5);
                if (var6 > var3) {
                    var3 = var6;
                    var2 = var4;
                }
            }
        }

        return var2;
    }

    private int id_4500(ItemStack var1) {
        int var2 = 0;

        if (var1 == null) {
            var2 = -1;
        } else if (!(var1.getItem() instanceof AxeItem)) {
            var2 = -1;
        } else if (var1.isOf(Items.NETHERITE_AXE)) {
            var2 = 6;
        } else if (var1.isOf(Items.DIAMOND_AXE)) {
            var2 = 5;
        } else if (var1.isOf(Items.IRON_AXE)) {
            var2 = 4;
        } else if (!var1.isOf(Items.STONE_AXE)) {
            if (!var1.isOf(Items.GOLDEN_AXE)) {
                if (var1.isOf(Items.WOODEN_AXE)) {
                    var2 = 1;
                } else {
                    var2 = 0;
                }
            } else {
                var2 = 2;
            }
        } else {
            var2 = 3;
        }

        return var2;
    }

    private int id_1900(ClientPlayerEntity var1) {
        int var2 = -1;
        int var3 = -1;

        for (int var4 = 0; var4 < 9; var4++) {
            ItemStack var5 = var1.getInventory().getStack(var4);
            if (var5.getItem() instanceof AxeItem) {
                int var6 = this.id_4500(var5);
                if (var6 > var3) {
                    var3 = var6;
                    var2 = var4;
                }
            }
        }

        return var2;
    }

    private boolean id_4499(ClientPlayerEntity var1) {
        return var1.isClimbing()
            || var1.isTouchingWater()
            || var1.isInLava()
            || var1.hasVehicle()
            || var1.getAbilities().flying
            || var1.isGliding()
            || var1.hasStatusEffect(StatusEffects.BLINDNESS)
            || var1.hasStatusEffect(StatusEffects.LEVITATION)
            || var1.hasStatusEffect(StatusEffects.SLOW_FALLING);
    }

    public void id_4501() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_4429 = 0;
        this.id_4434 = true;
        this.id_4431 = 0L;
        this.Cls_585 = 0.94F;
        this.id_4430 = false;
        this.id_4432 = 0L;
        AuraModule.id_4446 = false;
    }

    public void id_4502() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_4429 = 0;
        this.id_4434 = true;
        this.id_4431 = 0L;
        this.Cls_585 = this.id_4460();
        this.id_4430 = false;
        this.id_4432 = 0L;
        AuraModule.id_4446 = false;
    }

    private static Item id_4492(ItemStack var0) {
        return var0.getItem();
    }

    private static boolean HitMarkerModule(ClientPlayerEntity var0) {
        return var0.isOnGround();
    }

    private static int id_4465(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_4487(ClientPlayerEntity var0) {
        return var0.isOnGround();
    }

    private static double id_4478(ClientPlayerEntity var0) {
        return var0.getX();
    }

    private static float id_4464(float var0, float var1, float var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private static String[] o702elfe(String var0) {
        return var0.split("\u0007\u0015", -1);
    }

    private static float id_4496(float var0, float var1) {
        return Math.max(var0, var1);
    }

    private static boolean id_4482(CriticalsModule var0) {
        return var0.id_0007();
    }

    private static boolean id_4483(CriticalsModule var0) {
        return var0.nU();
    }

    private static double id_4476(ClientPlayerEntity var0, Box var1) {
        return id_4449.id_0578(var0, var1);
    }

    private static Item Cls_464(ItemStack var0) {
        return var0.getItem();
    }

    private static void id_0372() {
        Cls_834.id_0022();
    }

    private static boolean id_4469(Cls_216 var0, LivingEntity var1) {
        return var0.id_4490(var1);
    }

    private static CriticalsModule id_4481() {
        return CriticalsModule.nfI();
    }

    private static long id_4442() {
        return System.nanoTime();
    }

    private static boolean id_4440(ClientPlayerEntity var0) {
        return id_4449.id_4468(var0);
    }

    private static ItemStack id_4491(PlayerEntity var0) {
        return var0.getMainHandStack();
    }

    public float id_4503() {
        return this.Cls_585;
    }

    private static void id_3002(ClientPlayerInteractionManager var0, PlayerEntity var1, Entity var2) {
        var0.attackEntity(var1, var2);
    }

    private static void id_4493(Cls_216 var0, ClientPlayerEntity var1) {
        var0.id_4480(var1);
    }

    private static float id_4463(Cls_216 var0) {
        return var0.id_4494();
    }

    private static int id_4470(Cls_216 var0, ClientPlayerEntity var1) {
        return var0.id_1900(var1);
    }

    private static boolean id_4488(KeyBinding var0) {
        return var0.isPressed();
    }

    public int id_2379() {
        return this.id_4429;
    }

    private static PlayerInventory id_4473(ClientPlayerEntity var0) {
        return var0.getInventory();
    }

    private static float id_4477(LivingEntity var0) {
        return var0.getTargetingMargin();
    }

    private static long id_4498() {
        return System.nanoTime();
    }
}
