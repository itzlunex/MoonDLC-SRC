package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToLongFunction;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "TotemAnimation", category = ModuleCategory.id_2772, desc = "Renders a soul model when a player pops a totem")
public class TotemAnimationModule extends ModuleBase {
    private static TotemAnimationModule id_2747;
    private static final ThreadLocal id_10758 = new ThreadLocal();
    public final Cls_575 Cls_742 = new Cls_575(this, "Style");
    public final Cls_743 id_8310 = new Cls_743(this.Cls_742, "Texture");
    public final Cls_743 Cls_514 = new Cls_743(this.Cls_742, "Classic");
    public final Cls_743 id_0927 = new Cls_743(this.Cls_742, "Detailed");
    public final Cls_743 id_11572 = new Cls_743(this.Cls_742, "Mirror");
    public final Cls_743 id_10468 = new Cls_743(this.Cls_742, "Liquid");
    public final Cls_743 id_3223 = new Cls_743(this.Cls_742, "Glass");
    public final Cls_743 Cls_218 = new Cls_743(this.Cls_742, "Smoke");
    public final Cls_743 id_9270 = new Cls_743(this.Cls_742, "Solid");
    public final Cls_214 id_7601 = new Cls_214(this, "Self").id_0305(true);
    public final Cls_214 Cls_459 = new Cls_214(this, "Friends").id_0305(true);
    public final Cls_214 id_11456 = new Cls_214(this, "Others").id_0305(true);
    public final Cls_214 id_11357 = new Cls_214(this, "Self First Person", this::id_10573).id_0305(false);
    public final Cls_575 id_4206 = new Cls_575(this, "Color Mode");
    public final Cls_743 id_6419 = new Cls_743(this.id_4206, "Target");
    public final Cls_743 id_5282 = new Cls_743(this.id_4206, "Theme");
    public final Cls_743 id_4475 = new Cls_743(this.id_4206, "Custom");
    public final Cls_208 id_11358 = new Cls_208(this, "Custom Color", this::id_11573)
        .id_0303(
            new Cls_349(
                110.0F,
                185.0F,
                255.0F,
                210.0F
            )
        );
    public final Cls_208 id_0918 = new Cls_208(this, "Self Color", this::id_9241)
        .id_0303(
            new Cls_349(
                135.0F,
                190.0F,
                255.0F,
                220.0F
            )
        );
    public final Cls_208 id_11516 = new Cls_208(this, "Friend Color", this::id_11574)
        .id_0303(
            new Cls_349(
                85.0F,
                235.0F,
                120.0F,
                220.0F
            )
        );
    public final Cls_208 id_11575 = new Cls_208(this, "Other Color", this::id_7837)
        .id_0303(
            new Cls_349(
                255.0F,
                95.0F,
                110.0F,
                220.0F
            )
        );
    public final Cls_366 id_8308 = new Cls_366(this, "Alpha")
        .id_0154(10.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(155.0F);
    public final Cls_366 id_7734 = new Cls_366(this, "Duration")
        .id_0154(0.5F)
        .id_0155(7.0F)
        .id_0156(0.1F)
        .id_0157(2.4F);
    public final Cls_366 id_9274 = new Cls_366(this, "Rise Speed")
        .id_0154(0.0F)
        .id_0155(2.4F)
        .id_0156(0.02F)
        .id_0157(0.72F);
    public final Cls_366 id_7674 = new Cls_366(this, "Scale")
        .id_0154(0.45F)
        .id_0155(1.8F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 id_0835 = new Cls_366(this, "Fade Time")
        .id_0154(0.0F)
        .id_0155(1600.0F)
        .id_0156(20.0F)
        .id_0157(420.0F);
    public final Cls_366 id_4207 = new Cls_366(this, "Bobbing")
        .id_0154(0.0F)
        .id_0155(0.25F)
        .id_0156(0.005F)
        .id_0157(0.035F);
    public final Cls_366 id_3092 = new Cls_366(this, "Spin")
        .id_0154(-180.0F)
        .id_0155(180.0F)
        .id_0156(5.0F)
        .id_0157(0.0F);
    public final Cls_366 id_11576 = new Cls_366(this, "Max Distance")
        .id_0154(16.0F)
        .id_0155(160.0F)
        .id_0156(4.0F)
        .id_0157(72.0F);
    public final Cls_366 id_6306 = new Cls_366(this, "Max Souls")
        .id_0154(1.0F)
        .id_0155(32.0F)
        .id_0156(1.0F)
        .id_0157(12.0F);
    public final Cls_214 id_8319 = new Cls_214(this, "Through Walls").id_0305(true);
    public final Cls_214 id_4903 = new Cls_214(this, "Full Bright").id_0305(true);
    public final Cls_214 id_4747 = new Cls_214(this, "Equipment").id_0305(false);
    public final Cls_366 id_6000 = new Cls_366(this, "Fill Alpha", this::id_9690)
        .id_0154(5.0F)
        .id_0155(200.0F)
        .id_0156(5.0F)
        .id_0157(45.0F);
    public final Cls_366 id_8332 = new Cls_366(this, "Line Width", this::id_11577)
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(1.4F);
    public final Cls_366 id_8327 = new Cls_366(this, "Layers", this::id_7591).id_0154(1.0F).id_0155(3.0F).id_0156(1.0F).id_0157(1.0F);
    public final Cls_366 id_8328 = new Cls_366(this, "Tint Strength", this::Cls_403)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.34F);
    public final Cls_366 id_8330 = new Cls_366(this, "Color Opacity", this::id_2989)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.75F);
    public final Cls_366 id_3034 = new Cls_366(this, "Liquid Distortion", this::id_4096)
        .id_0154(0.0F)
        .id_0155(0.08F)
        .id_0156(0.002F)
        .id_0157(0.024F);
    public final Cls_366 id_8331 = new Cls_366(this, "Liquid Speed", this::id_6506)
        .id_0154(0.05F)
        .id_0155(1.0F)
        .id_0156(0.01F)
        .id_0157(0.16F);
    public final Cls_208 id_6156 = new Cls_208(this, "Solid Color", this::id_11578)
        .id_0303(
            new Cls_349(
                95.0F,
                185.0F,
                255.0F,
                220.0F
            )
        );
    public final Cls_366 id_8325 = new Cls_366(this, "Glass Blur", this::id_11579)
        .id_0154(4.0F)
        .id_0155(120.0F)
        .id_0156(2.0F)
        .id_0157(36.0F);
    public final Cls_366 id_2731 = new Cls_366(this, "Glass Refraction", this::id_5922)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.65F);
    public final Cls_366 id_4065 = new Cls_366(this, "Glass Brightness", this::id_10325)
        .id_0154(0.5F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(1.12F);
    public final Cls_214 Cls_410 = new Cls_214(this, "Glass Chromatic", this::id_11580).id_0305(true);
    public final Cls_208 id_8326 = new Cls_208(this, "Smoke Color", this::id_4385)
        .id_0303(
            new Cls_349(
                155.0F,
                170.0F,
                180.0F,
                210.0F
            )
        );
    public final Cls_366 id_8304 = new Cls_366(this, "Smoke Intensity", this::id_11581)
        .id_0154(0.1F)
        .id_0155(3.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 id_4006 = new Cls_366(this, "Smoke Speed", this::id_8071)
        .id_0154(0.05F)
        .id_0155(2.0F)
        .id_0156(0.01F)
        .id_0157(0.45F);
    public final List<Cls_567> Cls_768 = new ArrayList<>();
    public final Cls_020 id_11582 = new Cls_020();
    public final Cls_255<Cls_261> id_9889 = this::id_6176;
    public final Cls_255<Cls_024> id_9443 = this::Cls_662;
    public final Cls_255<Cls_657> id_8599 = this::id_11583;
    private static final int id_0781 = -1644194780;
    private static final int id_0678 = -1255328870;

    public TotemAnimationModule() {
        id_2747 = this;
        id_2747 = this;
    }

    @Override
    public void nt() {
        this.Cls_768.clear();
    }

    @Override
    public void nc() {
        if (!id_11585()) {
            Cls_834.id_0022();
            throw null;
        }

        this.Cls_768.clear();
        this.id_11582.id_0781();
        id_10758.remove();
    }

    public boolean id_9241() {
        int var6 = this.id_4206.id_0343() != this.id_6419 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 63621;
        }

        return var6 != 0;
    }

    public boolean id_10325() {
        return !this.id_8315();
    }

    public void id_6176(Cls_261 var1) {
        if (var1.id_1704() instanceof EntityStatusS2CPacket var2 && var2.getStatus() == 35) {
            mc.execute(() -> this.id_6884(var2));
        }
    }

    private static Cls_743 id_6174(Cls_575 var0) {
        return var0.id_0343();
    }

    public boolean id_7837() {
        return this.id_4206.id_0343() != this.id_6419;
    }

    public void id_10345() {
        int var1 = 0;

        if (Cls_834.id_0025()) {
            throw null;
        }

        var1 = Math.max(1, Math.round(AutoMessageModule(this.id_6306)));
        if (this.Cls_768.size() <= var1) {
            return;
        }

        this.Cls_768.sort(java.util.Comparator.comparingLong(Cls_567::spawnTime));
        while (this.Cls_768.size() > var1) {
            this.Cls_768.removeFirst();
        }
    }

    public Cls_385 id_6130(AbstractClientPlayerEntity var1) {
        if (var1 == mc.player) {
            return Cls_385.id_6679;
        }

        boolean var2 = id_11587().getFriendManager().id_0177(id_1753(var1).getString());
        return var2 ? Cls_385.id_1220 : Cls_385.id_1640;
    }

    public void id_8796(Cls_567 var1, float var2) {
        id_10758.set(new Cls_488(this, var1, var2));
    }

    public boolean Cls_403() {
        return !this.id_3168();
    }

    public boolean id_4385() {
        int var4 = !this.id_8314() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 26989;
        }

        return var4 != 0;
    }

    private static void id_6439(PlayerEntityRenderer var0, AbstractClientPlayerEntity var1, PlayerEntityRenderState var2, float var3) {
        var0.updateRenderState(var1, var2, var3);
    }

    private static float AutoMessageModule(Cls_366 var0) {
        return var0.id_0175();
    }

    public void Cls_072(Entity var1) {
        if (!Cls_834.id_0021()) {
            id_5628();
            throw null;
        }

        if (var1 instanceof AbstractClientPlayerEntity var2 && mc.world != null && mc.player != null) {
            Cls_385 var3 = this.id_6130(var2);
            if (var3 != Cls_385.id_6679 || this.id_7601.id_0179() && (this.id_11357.id_0179() || id_9960(mc.options) != Perspective.FIRST_PERSON)) {
                if (var3 != Cls_385.id_1220 || this.Cls_459.id_0179()) {
                    if (var3 != Cls_385.id_1640 || this.id_11456.id_0179()) {
                        if (Cls_158(mc.getEntityRenderDispatcher(), var2) instanceof PlayerEntityRenderer var5) {
                            PlayerEntityRenderState var6 = var5.createRenderState();
                            id_6439(var5, var2, var6, 1.0F);
                            Vec3d var7 = new Vec3d(var6.x, var6.y, var6.z);
                            this.id_11588(var6);
                            this.Cls_768.add(new Cls_567(var2, var5, var6, var7, var3, var2.getName().getString(), System.currentTimeMillis(), this.Cls_768.size()));
                            id_11589(this);
                        }
                    }
                }
            }
        }
    }

    public void Cls_662(Cls_024 var1) {
        if (mc.player == null) {
            this.Cls_768.clear();
        } else {
            long var2 = System.currentTimeMillis();
            long var4 = this.id_11590();
            double var6 = this.id_11576.id_0175() * this.id_11576.id_0175();
            Vec3d var8 = mc.player.getPos();
            Iterator var9 = this.Cls_768.iterator();

            while (var9.hasNext()) {
                Cls_567 var10 = (Cls_567)var9.next();
                if (var2 - var10.spawnTime() >= var4 || var10.position().squaredDistanceTo(var8) > var6) {
                    var9.remove();
                }
            }

            this.id_10345();
        }
    }

    private static String id_8076(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1418757283) + var2 ^ var5 * -2108216105) ^ id_0781) + id_0678);
        }

        return new String(var4);
    }

    public boolean id_8071() {
        return !this.id_8314();
    }

    public boolean id_9690() {
        return !this.id_8316();
    }

    public boolean id_6506() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_8333();
        }
    }

    private static boolean id_6499(TotemAnimationModule var0) {
        return var0.id_3168();
    }

    public boolean id_10573() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_7601.id_0179();
    }

    public static TotemAnimationModule id_0928() {
        return id_2747;
    }

    public boolean id_11574() {
        return this.id_4206.id_0343() != this.id_6419;
    }

    public boolean id_11573() {
        return this.id_4206.id_0343() != this.id_4475;
    }

    public boolean id_2989() {
        int var5 = !this.id_3168() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 35205;
        }

        return var5 != 0;
    }

    public boolean id_11577() {
        return !this.id_8316();
    }

    public boolean id_7591() {
        return !this.id_8306();
    }

    public boolean id_5922() {
        return !this.id_8315();
    }

    public boolean id_11579() {
        int var5 = !this.id_8315() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 22800;
        }

        return var5 != 0;
    }

    public boolean id_11580() {
        int var5 = !this.id_8315() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 30419;
        }

        return var5 != 0;
    }

    public boolean id_11578() {
        return !this.id_8311();
    }

    public boolean id_4096() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_8333();
        }
    }

    public boolean id_11581() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_8314();
        }
    }

    public void id_11583(Cls_657 var1) {
        if (!this.Cls_768.isEmpty() && mc.gameRenderer != null) {
            Vec3d var2 = mc.gameRenderer.getCamera().getPos();
            Immediate var3 = mc.getBufferBuilders().getEntityVertexConsumers();
            long var4 = System.currentTimeMillis();
            long var6 = this.id_11590();

            for (Cls_567 var9 : List.copyOf(this.Cls_768)) {
                float var10 = var9.alphaFactor(var4, var6, this.id_0835.id_0175());
                if (!(var10 <= 0.01F)) {
                    float var11 = (float)(var4 - var9.spawnTime()) / 1000.0F;
                    float var12 = MathHelper.clamp((float)(var4 - var9.spawnTime()) / (float)var6, 0.0F, 1.0F);
                    double var13 = this.id_9274.id_0175() * var11;
                    double var15 = Math.sin(
                            var12
                                * 3.141592653589793
                                * 2.0
                        )
                        * this.id_4207.id_0175();
                    float var17 = this.id_7674.id_0175()
                        * (0.96F + id_9124(var12) * 0.04F);
                    int var18 = this.id_4903.id_0179() ? 15728880 : mc.getEntityRenderDispatcher().getLight(var9.player(), var1.id_0333());
                    var1.id_0335().push();
                    var1.id_0335()
                        .translate(
                            var9.position().x - var2.x,
                            var9.position().y + var13 + var15 - var2.y,
                            var9.position().z - var2.z
                        );
                    if (this.id_3092.id_0175() != 0.0F) {
                        var1.id_0335().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var11 * this.id_3092.id_0175()));
                    }

                    if (var17 != 1.0F) {
                        var1.id_0335().scale(var17, var17, var17);
                    }

                    this.id_8796(var9, var10);

                    try {
                        var9.renderer().render(var9.state(), var1.id_0335(), var3, var18);
                    } finally {
                        this.id_10530();
                        var1.id_0335().pop();
                    }
                }
            }

            var3.draw();
        }
    }

    public void id_11588(PlayerEntityRenderState var1) {
        var1.displayName = null;
        var1.customName = null;
        var1.nameLabelPos = null;
        var1.leashData = null;
        var1.onFire = false;
        var1.hurt = false;
        var1.hasOutline = false;
        var1.invisible = false;
        var1.invisibleToPlayer = false;
        var1.positionOffset = Vec3d.ZERO;
        var1.stuckArrowCount = 0;
        var1.stingerCount = 0;
        var1.handSwinging = false;
        var1.capeVisible = false;
        if (!this.id_4747.id_0179()) {
            var1.equippedHeadStack = ItemStack.EMPTY;
            var1.equippedChestStack = ItemStack.EMPTY;
            var1.equippedLegsStack = ItemStack.EMPTY;
            var1.equippedFeetStack = ItemStack.EMPTY;
            var1.rightHandItemState.clear();
            var1.leftHandItemState.clear();
            var1.headItemRenderState.clear();
            var1.spyglassState.clear();
        }
    }

    public static Cls_488 id_6221() {
        return (Cls_488)id_10758.get();
    }

    public void id_10530() {
        id_10758.remove();
    }

    public static int id_11593(int var0) {
        Cls_488 var1 = (Cls_488)id_10758.get();
        return var1 == null ? var0 : id_11594(var1, var0);
    }

    public static boolean id_7748() {
        Cls_488 var0 = (Cls_488)id_10758.get();
        return var0 != null && var0.id_8320();
    }

    public Cls_349 id_8312(Cls_567 var1) {
        if (!Cls_834.id_0021()) {
            id_0396();
        }

        if (this.id_4206.id_0343() == this.id_5282) {
            return Cls_312.AutoToolModule();
        }

        if (id_8671(this.id_4206) == this.id_4475) {
            return id_11595(this.id_11358);
        }

        return switch (id_9677(var1).ordinal()) {
            case 0 -> this.id_0918.id_0337();
            case 1 -> Cls_672(this.id_11516);
            case 2 -> this.id_11575.id_0337();
            default -> throw new MatchException(null, null);
        };
    }

    public static boolean id_8386() {
        return id_10758.get() != null;
    }

    public void id_5881(MatrixStack var1, PlayerEntityModel var2, PlayerEntityRenderState var3) {
        Cls_488 var4 = (Cls_488)id_10758.get();
        if (var4 != null && var4.id_8305()) {
            this.id_11582.id_0751(var1, var2, var4);
        }
    }

    public static RenderLayer id_11596(Identifier var0, RenderLayer var1) {
        Cls_488 var2 = (Cls_488)id_10758.get();
        return var2 == null ? var1 : var2.id_8323(var0, var1);
    }

    public boolean id_8316() {
        return id_9893(this.Cls_742) == this.id_0927;
    }

    public boolean id_3854() {
        return id_11597(this.Cls_742) == this.id_11572;
    }

    public boolean id_8333() {
        return this.Cls_742.id_0343() == this.id_10468;
    }

    public boolean id_8314() {
        return this.Cls_742.id_0343() == this.Cls_218;
    }

    public boolean id_3168() {
        return this.id_3854() || this.id_8333() || this.id_8315() || this.id_8314();
    }

    public int id_11590() {
        return Math.max(1, Math.round(id_11598(this.id_7734) * 1000.0F));
    }

    public static float id_9124(float var0) {
        float var1 = MathHelper.clamp(var0, 0.0F, 1.0F);
        return 1.0F - (float)Math.pow(1.0F - var1, 3.0);
    }

    public void id_6884(EntityStatusS2CPacket var1) {
        if (mc.world != null) {
            Entity var2 = var1.getEntity(mc.world);
            if (var2 != null) {
                this.Cls_072(var2);
            }
        }
    }

    public boolean id_8311() {
        if (id_3273()) {
            throw null;
        } else {
            return id_6174(this.Cls_742) == this.id_9270;
        }
    }

    public boolean id_8306() {
        if (!Cls_834.id_0021()) {
            id_11600();
            throw null;
        } else {
            return this.id_8316() || id_6499(this) || this.id_8311();
        }
    }

    private static boolean id_11585() {
        return Cls_834.id_0021();
    }

    public boolean id_8315() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.Cls_742.id_0343() == this.id_3223;
        }
    }

    private static void id_5628() {
        Cls_834.id_0022();
    }

    private static Perspective id_9960(GameOptions var0) {
        return var0.getPerspective();
    }

    private static Cls_349 Cls_672(Cls_208 var0) {
        return var0.id_0337();
    }

    private static Cls_743 id_9893(Cls_575 var0) {
        return var0.id_0343();
    }

    private static boolean id_3273() {
        return Cls_834.id_0025();
    }

    private static float id_11598(Cls_366 var0) {
        return var0.id_0175();
    }

    private static void id_11600() {
        Cls_834.id_0022();
    }

    private static Cls_385 id_9677(Cls_567 var0) {
        return var0.target();
    }

    private static String[] elgaxd91f(String var0) {
        return var0.split("\u0005\u0016", -1);
    }

    private static void id_11589(TotemAnimationModule var0) {
        var0.id_10345();
    }

    private static Comparator id_11586(ToLongFunction var0) {
        return Comparator.comparingLong(var0);
    }

    private static Cls_743 id_11597(Cls_575 var0) {
        return var0.id_0343();
    }

    private static Moondlc id_11587() {
        return Moondlc.getInstance();
    }

    private static Text id_1753(AbstractClientPlayerEntity var0) {
        return var0.getName();
    }

    private static Cls_349 id_11595(Cls_208 var0) {
        return var0.id_0337();
    }

    private static EntityRenderer Cls_158(EntityRenderDispatcher var0, Entity var1) {
        return var0.getRenderer(var1);
    }

    private static Cls_743 id_8671(Cls_575 var0) {
        return var0.id_0343();
    }

    private static void id_0396() {
        Cls_834.id_0022();
    }

    private static int id_11594(Cls_488 var0, int var1) {
        return var0.id_8307(var1);
    }
}
