package us.m0vy.moondlc.m0vyguard;

import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.TridentItem;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.MaceItem;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hitbox", category = ModuleCategory.id_2772, desc = "Expands targeting bounds with reach-safe aim correction")
public final class HitboxModule extends ModuleBase {
    private static HitboxModule id_3025;
    private final Cls_575 id_3026 = new Cls_575(this, "Target Scope");
    private final Cls_743 id_3027 = new Cls_743(this.id_3026, "Players").id_1416();
    private final Cls_743 id_3028 = new Cls_743(this.id_3026, "Creatures");
    private final Cls_743 id_3029 = new Cls_743(this.id_3026, "Any Living");
    private final Cls_214 id_2874 = new Cls_214(this, "Combat Item Check").id_0305(false);
    private final Cls_214 id_3030 = new Cls_214(this, "Protected Players Only", this::id_3031).id_0305(false);
    private final Cls_214 id_3032 = new Cls_214(this, "Remember Struck Target").id_0305(false);
    private final Cls_366 id_3033 = new Cls_366(this, "Target Memory", this::id_3034)
        .id_0154(1.0F)
        .id_0155(7.0F)
        .id_0156(0.5F)
        .id_0157(3.0F);
    private final Cls_214 id_3035 = new Cls_214(this, "Concealed Debug Box").id_0305(false);
    private final Cls_214 id_3036 = new Cls_214(this, "Suppress Extended Indicator").id_0305(true);
    private final Cls_214 id_3037 = new Cls_214(this, "Preset Expansion").id_0305(true);
    private final Cls_366 id_2007 = new Cls_366(this, "Preset Amount", this::id_3038)
        .id_0154(0.0F)
        .id_0155(0.9F)
        .id_0156(0.05F)
        .id_0157(0.4F);
    private final Cls_366 id_3039 = new Cls_366(this, "Adjustable Amount", this.id_3037::id_0179)
        .id_0154(0.0F)
        .id_0155(4.7F)
        .id_0156(0.05F)
        .id_0157(0.4F);
    private final Cls_366 id_2545 = new Cls_366(this, "Adjustment Floor", this.id_3037::id_0179)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.0F);
    private final Cls_366 id_3040 = new Cls_366(this, "Adjustment Ceiling", this.id_3037::id_0179)
        .id_0154(0.5F)
        .id_0155(4.7F)
        .id_0156(0.1F)
        .id_0157(1.7F);
    private final Cls_366 id_3041 = new Cls_366(this, "Adjustment Increment", this.id_3037::id_0179)
        .id_0154(0.05F)
        .id_0155(0.5F)
        .id_0156(0.05F)
        .id_0157(0.1F);
    private final Cls_214 id_3042 = new Cls_214(this, "Debug Box Transition").id_0305(true);
    private final Cls_366 id_0223 = new Cls_366(this, "Transition Responsiveness", this::id_0135)
        .id_0154(1.0F)
        .id_0155(15.0F)
        .id_0156(0.5F)
        .id_0157(6.0F);
    private final Cls_095 id_3043 = new Cls_095(this, "Grow Key");
    private final Cls_095 id_3044 = new Cls_095(this, "Shrink Key");
    private final Cls_095 id_3045 = new Cls_095(this, "Restore Key");
    private final Cls_214 id_3046 = new Cls_214(this, "Reset While Using").id_0305(true);
    private final Cls_214 id_3047 = new Cls_214(this, "Server Box Correction").id_0305(true);
    private final Cls_575 id_3048 = new Cls_575(this, "Correction Profile", this::id_3049);
    private final Cls_743 id_3050 = new Cls_743(this.id_3048, "Smooth Pull").id_1416();
    private final Cls_743 id_3051 = new Cls_743(this.id_3048, "Humanized Pull");
    private final Cls_366 id_3052 = new Cls_366(this, "Correction Scan Range", this::id_3053)
        .id_0154(3.0F)
        .id_0155(10.0F)
        .id_0156(0.5F)
        .id_0157(5.0F);
    private final Cls_366 id_3054 = new Cls_366(this, "Correction Pull", this::id_3055)
        .id_0154(0.1F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.85F);
    private final Cls_366 id_3056 = new Cls_366(this, "Correction Tracking", this::id_3057)
        .id_0154(0.1F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.85F);
    private final Cls_214 id_3058 = new Cls_214(this, "Server Reach Guard").id_0305(true);
    private final Cls_366 id_3059 = new Cls_366(this, "Accepted Server Reach", this::id_3060)
        .id_0154(1.0F)
        .id_0155(3.0F)
        .id_0156(0.01F)
        .id_0157(2.85F);
    private final Cls_214 id_3061 = new Cls_214(this, "Animate Rejected Hit", this::Cls_702).id_0305(true);
    private LivingEntity id_3062;
    private long id_3063;
    private boolean id_3064;
    private float id_1156;
    private long id_3065;
    private boolean id_3066;
    private LivingEntity id_3067;
    private long id_3068;
    private float id_3069;
    private float Cls_018;
    private boolean id_3070;
    private boolean Cls_161;
    private boolean id_3071;
    private boolean id_3072;
    private final Cls_255<Cls_024> id_3073 = this::id_3074;
    private final Cls_255<Cls_055> id_3075 = this::NoWebModule;
    private static final int id_3076 = 1174262794;
    private static final int id_3077 = -1455799186;

    public HitboxModule() {
        id_3025 = this;
    }

    @Override
    public void nt() {
        this.id_3079();
        this.id_3080();
        this.id_3081();
        id_3082(this);
        Cls_021(this);
    }

    @Override
    public void nc() {
        if (id_3083()) {
            throw null;
        }

        id_3084(this);
        id_3085(this);
        this.id_3081();
        this.id_3086();
        this.id_3064 = false;
    }

    private boolean id_3087(LivingEntity var1) {
        if (this.id_3088(var1) && (!this.id_2874.id_0179() || this.id_3089())) {
            return this.id_3032.id_0179() && var1 != this.id_3062 ? false : !(var1 instanceof PlayerEntity var2 && this.id_3030.id_0179() && !this.id_3090(var2));
        } else {
            return false;
        }
    }

    private void id_3091() {
        boolean var1 = false;
        boolean var2 = false;
        boolean var3 = false;
        float var4 = 0.0F;
        float var5 = 0.0F;

        var1 = this.id_3092(this.id_3043);
        var2 = this.id_3092(this.id_3044);
        var3 = this.id_3092(this.id_3045);
        if (!this.id_3037.id_0179()) {
            var4 = Math.min(this.id_2545.id_0175(), this.id_3040.id_0175());
            var5 = Math.max(this.id_2545.id_0175(), this.id_3040.id_0175());
            if (var1) {
                if (!this.Cls_161) {
                    this.id_3039.id_2628(Math.min(var5, this.id_3039.id_0175() + this.id_3041.id_0175()));
                }
            }

            if (var2) {
                if (!this.id_3071) {
                    this.id_3039.id_2628(Math.max(var4, this.id_3039.id_0175() - this.id_3041.id_0175()));
                }
            }

            if (var3) {
                if (!this.id_3072) {
                    this.id_3039.id_2628(0.4F);
                }
            }
        }

        this.Cls_161 = var1;
        this.id_3071 = var2;
        this.id_3072 = var3;
    }

    private boolean id_3031() {
        return this.id_3028.id_0328();
    }

    private boolean id_3038() {
        return !this.id_3037.id_0179();
    }

    private boolean id_3034() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_3032.id_0179();
        }
    }

    private static boolean id_3095(HitboxModule var0, LivingEntity var1) {
        return var0.id_3087(var1);
    }

    public float id_3096(Entity var1) {
        return id_3098(this) && !this.id_3064 && var1 instanceof LivingEntity var2 && this.id_3087(var2) ? this.id_3099() : 0.0F;
    }

    public static HitboxModule id_3100() {
        return id_3025;
    }

    private static boolean id_3101(HitboxModule var0, LivingEntity var1) {
        return var0.id_3102(var1);
    }

    private static void id_3082(HitboxModule var0) {
        var0.id_3086();
    }

    private boolean id_0135() {
        return !this.id_3042.id_0179();
    }

    private boolean id_3060() {
        return !this.id_3058.id_0179();
    }

    private boolean id_3057() {
        return !this.id_3047.id_0179();
    }

    private boolean id_3053() {
        return !this.id_3047.id_0179();
    }

    private boolean id_3049() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_3047.id_0179();
    }

    private boolean id_3055() {
        return !this.id_3047.id_0179();
    }

    private void NoWebModule(Cls_055 var1) {
        this.id_3103();
    }

    public void id_3104(Entity var1) {
        if (id_3105()) {
            throw null;
        }

        if (Cls_680(this) && this.id_3032.id_0179() && var1 instanceof LivingEntity var2 && this.id_3088(var2)) {
            this.id_3062 = var2;
            this.id_3063 = System.currentTimeMillis() + Math.round(id_3106(this.id_3033) * 1000.0F);
        }
    }

    private boolean Cls_702() {
        return !this.id_3058.id_0179() && !this.id_3047.id_0179();
    }

    public Box id_3107(Entity var1, Box var2, float var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var2 != null && this.id_0007() && !this.id_3035.id_0179() && var1 instanceof LivingEntity var4 && id_3108(this, var4)) {
            if (!this.id_3066) {
                this.id_3066 = true;
                this.id_1156 = 0.0F;
                this.id_3065 = System.nanoTime();
            }

            float var5 = this.id_3064 ? 0.0F : id_3109(this);
            this.id_3110(var5);
            return this.id_1156 <= 1.0E-4F ? var2 : id_3111(var2, this.id_1156);
        } else {
            return var2;
        }
    }

    private void id_3074(Cls_024 var1) {
        if (mc.player != null) {
            if (mc.world != null) {
                this.id_3112();
                this.id_3113();
                this.id_1760();
                this.id_3091();
                return;
            }
        }

        this.id_3079();
        this.id_3080();
        this.id_3081();
        this.id_3086();
        this.id_3064 = false;
    }

    public boolean id_3114(Entity var1) {
        if (!this.id_0007() || !(mc.player != null && var1 instanceof LivingEntity var2) || this.id_3096(var2) <= 0.0F) {
            return false;
        } else if (this.id_3058.id_0179() && id_3115(id_3116(mc.player), id_3117(var2)) > id_3118(this.id_3059.id_0175())) {
            return true;
        } else {
            return this.id_3047.id_0179() && id_3101(this, var2)
                ? this.id_3067 != var2 || !this.id_3070 || !this.id_3119(var2.getBoundingBox(), mc.player.getEyePos(), id_3120(this.id_3069, this.Cls_018), this.id_3052.id_0175())
                : false;
        }
    }

    private void id_1760() {
        boolean var1 = mc.getEntityRenderDispatcher().shouldRenderHitboxes();
        if (var1 && !this.id_3066) {
            this.id_1156 = 0.0F;
            this.id_3065 = System.nanoTime();
        } else if (!var1) {
            this.id_1156 = 0.0F;
            this.id_3065 = 0L;
        }

        this.id_3066 = var1;
    }

    private void id_3110(float var1) {
        if (!this.id_3042.id_0179()) {
            this.id_1156 = var1;
            this.id_3065 = System.nanoTime();
        } else {
            long var2 = System.nanoTime();
            if (this.id_3065 == 0L) {
                this.id_3065 = var2;
                this.id_1156 = 0.0F;
            } else {
                double var4 = Math.min(0.1, (var2 - this.id_3065) / 1.0E9);
                if (!(var4 < 0.001)) {
                    this.id_3065 = var2;
                    float var6 = 1.0F - (float)Math.exp(-this.id_0223.id_0175() * var4);
                    this.id_1156 = this.id_1156 + (var1 - this.id_1156) * var6;
                    if (Math.abs(var1 - this.id_1156) < 1.0E-4F) {
                        this.id_1156 = var1;
                    }
                }
            }
        }
    }

    public void id_3121() {
        if (this.id_3061.id_0179()) {
            if (mc.player != null) {
                id_3122(mc.player, Hand.MAIN_HAND);
                Cls_514(mc.player);
            }
        }
    }

    private void id_3103() {
        if (!this.id_3047.id_0179() || this.id_3064 || mc.player == null || mc.world == null) {
            this.id_3080();
        } else if (Cls_187.id_3123 != null) {
            this.id_3080();
        } else {
            LivingEntity var1 = this.id_3124();
            if (var1 == null) {
                this.id_3080();
            } else {
                long var2 = System.currentTimeMillis();
                if (var1 != this.id_3067) {
                    this.id_3067 = var1;
                    this.id_3068 = var2;
                    this.id_3069 = mc.player.getYaw();
                    this.Cls_018 = mc.player.getPitch();
                    this.id_3070 = true;
                }

                Vec3d var4 = this.id_3125(var1);
                float[] var5 = this.id_3126(var4);
                float var6 = MathHelper.wrapDegrees(var5[0] - this.id_3069);
                float var7 = var5[1] - this.Cls_018;
                double var8 = Math.hypot(var6, var7);
                float var10 = var8 > 2.0 ? this.id_3054.id_0175() : this.id_3056.id_0175();
                double var11 = MathHelper.clamp(var10, 0.05F, 1.0F);
                if (this.id_3051.id_0328()) {
                    double var13 = MathHelper.clamp((var2 - this.id_3068) / 200.0, 0.0, 1.0);
                    double var15 = var13 * var13 * (3.0 - 2.0 * var13);
                    double var17 = MathHelper.clamp(var8 / 15.0, 0.15, 1.0);
                    var11 = MathHelper.clamp(var10 * var15 * var17 * ThreadLocalRandom.current().nextDouble(0.9, 1.1), 0.01, 1.0);
                }

                float var19 = Math.max(Cls_009.id_0282(), 1.0E-4F);
                float var14 = WorldParticlesModule((float)(var6 * var11), var19);
                float var20 = WorldParticlesModule((float)(var7 * var11), var19);
                if (var14 == 0.0F && Math.abs(var6) > var19) {
                    var14 = Math.copySign(var19, var6);
                }

                if (var20 == 0.0F && Math.abs(var7) > var19) {
                    var20 = Math.copySign(var19, var7);
                }

                this.id_3069 = this.id_3069 + Math.copySign(Math.min(Math.abs(var14), Math.abs(var6)), var6);
                this.Cls_018 = MathHelper.clamp(this.Cls_018 + Math.copySign(Math.min(Math.abs(var20), Math.abs(var7)), var7), -90.0F, 90.0F);
                Cls_187.id_0613(this.id_3069, this.Cls_018);
            }
        }
    }

    private void id_3113() {
        if (mc.player != null && mc.options != null) {
            this.id_3064 = this.id_3046.id_0179() && (mc.player.isUsingItem() || mc.options.useKey != null && mc.options.useKey.isPressed());
            if (this.id_3064) {
                this.id_3080();
            }
        } else {
            this.id_3064 = false;
        }
    }

    private float[] id_3126(Vec3d var1) {
        Vec3d var2 = mc.player.getEyePos();
        double var3 = var1.x - var2.x;
        double var5 = var1.y - var2.y;
        double var7 = var1.z - var2.z;
        double var9 = Math.sqrt(var3 * var3 + var7 * var7);
        return new float[]{(float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var5, var9)))};
    }

    private LivingEntity id_3124() {
        Vec3d var1 = mc.player.getEyePos();
        Vec3d var2 = mc.player.getRotationVec(1.0F);
        double var3 = this.id_3052.id_0175();
        LivingEntity var5 = null;
        double var6 = var3 * var3;

        for (Entity var9 : mc.world.getEntities()) {
            if (var9 instanceof LivingEntity var10 && id_3095(this, var10)) {
                float var11 = id_3127(this, var10);
                if (!(var11 <= 0.0F)) {
                    Box var12 = Cls_074(var10);
                    if (!id_3128(this, var12, var1, var2, var3) && this.id_3119(id_3129(var12, var11), var1, var2, var3)) {
                        double var13 = mc.player.squaredDistanceTo(var10);
                        if (var13 < var6) {
                            var6 = var13;
                            var5 = var10;
                        }
                    }
                }
            }
        }

        return var5;
    }

    private Vec3d id_3125(LivingEntity var1) {
        Box var2 = id_3130(var1);
        float var3 = this.id_3096(var1);
        Vec3d var4 = id_3131(mc.player);
        Vec3d var5 = mc.player.getRotationVec(1.0F);
        Vec3d var6 = var4.add(id_3132(var5, id_3133(this.id_3052)));
        Vec3d var7 = id_1023(id_3134(var2, var3), var4, var6).orElse(var2.getCenter());
        double var8 = id_3135(
            0.2,
            Math.min(var2.getLengthX(), var2.getLengthZ()) * 0.25
        );
        Vec3d var10 = var7.add(var1.getVelocity().multiply(0.1));
        return new Vec3d(
            MathHelper.clamp(var10.x, var2.minX + var8, var2.maxX - var8),
            MathHelper.clamp(
                var10.y,
                var2.minY + 0.05,
                var2.maxY - 0.05
            ),
            MathHelper.clamp(var10.z, var2.minZ + var8, var2.maxZ - var8)
        );
    }

    private boolean id_3102(LivingEntity var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            float var2 = this.id_3096(var1);
            if (!(var2 <= 0.0F) && mc.player != null) {
                Vec3d var3 = mc.player.getEyePos();
                Vec3d var4 = mc.player.getRotationVec(1.0F);
                double var5 = this.id_3052.id_0175();
                Box var7 = var1.getBoundingBox();
                return !this.id_3119(var7, var3, var4, var5) && this.id_3119(id_3111(var7, var2), var3, var4, var5);
            } else {
                return false;
            }
        }
    }

    private boolean id_3088(LivingEntity var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.player != null && var1 != mc.player && var1.isAlive() && !var1.isRemoved()) {
            if (var1 instanceof PlayerEntity var2
                && (var2.isSpectator() || AntiBotModule.id_3137(var2) || Moondlc.getInstance().getFriendManager().id_0177(var2.getGameProfile().getName()))) {
                return false;
            } else if (this.id_3029.id_0328()) {
                return true;
            } else {
                return this.id_3027.id_0328() ? var1 instanceof PlayerEntity : this.id_3028.id_0328() && var1 instanceof MobEntity;
            }
        } else {
            return false;
        }
    }

    private boolean id_3090(PlayerEntity var1) {
        int var2 = 0;
        boolean var3 = false;

        var2 = 0;
        loop1:
        while (true) {
            if (var2 >= var1.getInventory().armor.size()) {
                var3 = false;
            } else {
                if (((ItemStack)var1.getInventory().armor.get(var2)).isEmpty()) {
                    var2++;
                    continue loop1;
                }

                var3 = true;
            }

            return var3;
        }
    }

    private boolean id_3138(ItemStack var1) {
        return !var1.isEmpty()
            && (
                var1.getItem() instanceof SwordItem
                    || var1.getItem() instanceof AxeItem
                    || var1.getItem() instanceof TridentItem
                    || var1.getItem() instanceof MaceItem
            );
    }

    private boolean id_3089() {
        return this.id_3138(mc.player.getMainHandStack()) || this.id_3138(mc.player.getOffHandStack());
    }

    private float id_3099() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return Math.max(0.0F, this.id_3037.id_0179() ? this.id_2007.id_0175() : this.id_3039.id_0175());
        }
    }

    private void id_3112() {
        if (!this.id_3032.id_0179()) {
            this.id_3079();
        } else {
            if (this.id_3062 != null && (!this.id_3062.isAlive() || this.id_3062.isRemoved() || System.currentTimeMillis() >= this.id_3063)) {
                this.id_3079();
            }
        }
    }

    private boolean id_3119(Box var1, Vec3d var2, Vec3d var3, double var4) {
        return var1.contains(var2) || var1.raycast(var2, var2.add(var3.multiply(var4))).isPresent();
    }

    private static Box id_3111(Box var0, double var1) {
        return new Box(var0.minX - var1, var0.minY, var0.minZ - var1, var0.maxX + var1, var0.maxY, var0.maxZ + var1);
    }

    private static Vec3d id_3139(float var0, float var1) {
        float var2 = var1 * 0.017453292F;
        float var3 = -var0 * 0.017453292F;
        float var4 = MathHelper.cos(var2);
        return new Vec3d(MathHelper.sin(var3) * var4, -MathHelper.sin(var2), MathHelper.cos(var3) * var4);
    }

    private void id_3086() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.Cls_161 = false;
        this.id_3071 = false;
        this.id_3072 = false;
    }

    private boolean id_3092(Cls_095 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.id_1934() != -1 && Cls_119.id_0080(var1.id_1934()) && mc.currentScreen == null;
        }
    }

    private void id_3080() {
        this.id_3067 = null;
        this.id_3068 = 0L;
        this.id_3069 = 0.0F;
        this.Cls_018 = 0.0F;
        this.id_3070 = false;
    }

    private static double id_3115(Vec3d var0, Box var1) {
        double var2 = var0.x - MathHelper.clamp(var0.x, var1.minX, var1.maxX);
        double var4 = var0.y - MathHelper.clamp(var0.y, var1.minY, var1.maxY);
        double var6 = var0.z - MathHelper.clamp(var0.z, var1.minZ, var1.maxZ);
        return var2 * var2 + var4 * var4 + var6 * var6;
    }

    private static float WorldParticlesModule(float var0, float var1) {
        return Math.round(var0 / var1) * var1;
    }

    private void id_3079() {
        this.id_3062 = null;
        this.id_3063 = 0L;
    }

    private void id_3081() {
        this.id_1156 = 0.0F;
        this.id_3065 = 0L;
        this.id_3066 = false;
    }

    private static boolean id_3098(HitboxModule var0) {
        return var0.id_0007();
    }

    private static Vec3d id_3116(ClientPlayerEntity var0) {
        return var0.getEyePos();
    }

    private static void id_3084(HitboxModule var0) {
        var0.id_3079();
    }

    private static String id_3140(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1063210387) + id_3076 ^ Integer.reverse(var2 + var5 * -712361471), 5) - id_3077);
        }

        return new String(var4);
    }

    private static float id_3106(Cls_366 var0) {
        return var0.id_0175();
    }

    private static Vec3d id_3120(float var0, float var1) {
        return id_3139(var0, var1);
    }

    private static void Cls_021(HitboxModule var0) {
        var0.id_3113();
    }

    private static void id_3085(HitboxModule var0) {
        var0.id_3080();
    }

    private static boolean id_3108(HitboxModule var0, LivingEntity var1) {
        return var0.id_3087(var1);
    }

    private static boolean id_3105() {
        return Cls_834.id_0025();
    }

    private static float id_3118(float var0) {
        return MathHelper.square(var0);
    }

    private static float id_3109(HitboxModule var0) {
        return var0.id_3099();
    }

    private static Box id_3117(LivingEntity var0) {
        return var0.getBoundingBox();
    }

    private static void id_3122(ClientPlayerEntity var0, Hand var1) {
        var0.swingHand(var1);
    }

    private static boolean id_3083() {
        return Cls_834.id_0025();
    }

    private static boolean Cls_680(HitboxModule var0) {
        return var0.id_0007();
    }

    private static String[] id_3094(String var0) {
        return var0.split("\u0006\u0018", -1);
    }

    private static double id_3135(double var0, double var2) {
        return Math.min(var0, var2);
    }

    private static Box Cls_074(LivingEntity var0) {
        return var0.getBoundingBox();
    }

    private static Box id_3134(Box var0, double var1) {
        return id_3111(var0, var1);
    }

    private static Vec3d id_3132(Vec3d var0, double var1) {
        return var0.multiply(var1);
    }

    private static float id_3133(Cls_366 var0) {
        return var0.id_0175();
    }

    private static Vec3d id_3131(ClientPlayerEntity var0) {
        return var0.getEyePos();
    }

    private static float id_3127(HitboxModule var0, Entity var1) {
        return var0.id_3096(var1);
    }

    private static Box id_3129(Box var0, double var1) {
        return id_3111(var0, var1);
    }

    private static void Cls_514(ClientPlayerEntity var0) {
        var0.resetLastAttackedTicks();
    }

    private static Optional<Vec3d> id_1023(Box var0, Vec3d var1, Vec3d var2) {
        return var0.raycast(var1, var2);
    }

    private static Box id_3130(LivingEntity var0) {
        return var0.getBoundingBox();
    }

    private static boolean Cls_391(HitboxModule var0) {
        return var0.id_0007();
    }

    private static boolean id_3128(HitboxModule var0, Box var1, Vec3d var2, Vec3d var3, double var4) {
        return var0.id_3119(var1, var2, var3, var4);
    }

    public boolean id_2800() {
        return Cls_391(this) && this.id_3036.id_0179() && mc.targetedEntity instanceof LivingEntity var1 && this.id_3087(var1) && this.id_3102(var1);
    }
}
