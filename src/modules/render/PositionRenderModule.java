package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Position Render", category = ModuleCategory.Cls_213, desc = "Periodically renders static player models at their past positions")
public class PositionRenderModule extends ModuleBase {
    private static PositionRenderModule id_9291;
    private static ThreadLocal id_10061 = new ThreadLocal();
    public final Cls_575 id_2380 = new Cls_575(this, "Style");
    public final Cls_743 id_9402 = new Cls_743(this.id_2380, "Texture");
    public final Cls_743 id_4950 = new Cls_743(this.id_2380, "Classic");
    public final Cls_743 id_1152 = new Cls_743(this.id_2380, "Detailed");
    public final Cls_743 id_2317 = new Cls_743(this.id_2380, "Mirror");
    public final Cls_743 id_2787 = new Cls_743(this.id_2380, "Liquid");
    public final Cls_743 HitColorModule = new Cls_743(this.id_2380, "Glass");
    public final Cls_743 id_10062 = new Cls_743(this.id_2380, "Smoke");
    public final Cls_743 id_10063 = new Cls_743(this.id_2380, "Solid");
    public final Cls_214 id_8524 = new Cls_214(this, "Self").id_0305(true);
    public final Cls_214 id_2977 = new Cls_214(this, "Friends").id_0305(false);
    public final Cls_214 id_1835 = new Cls_214(this, "Others").id_0305(false);
    public final Cls_214 Cls_017 = new Cls_214(this, "Self First Person", this::id_10064).id_0305(false);
    public final Cls_575 id_8613 = new Cls_575(this, "Color Mode");
    public final Cls_743 id_10065 = new Cls_743(this.id_8613, "Target");
    public final Cls_743 id_10066 = new Cls_743(this.id_8613, "Theme");
    public final Cls_743 id_10067 = new Cls_743(this.id_8613, "Custom");
    public final Cls_208 id_10068 = new Cls_208(this, "Custom Color", this::id_2909)
        .id_0303(
            new Cls_349(
                110.0F,
                185.0F,
                255.0F,
                210.0F
            )
        );
    public final Cls_208 id_10069 = new Cls_208(this, "Self Color", this::id_5824)
        .id_0303(
            new Cls_349(
                135.0F,
                190.0F,
                255.0F,
                220.0F
            )
        );
    public final Cls_208 id_10070 = new Cls_208(this, "Friend Color", this::id_10071)
        .id_0303(
            new Cls_349(
                85.0F,
                235.0F,
                120.0F,
                220.0F
            )
        );
    public final Cls_208 id_7864 = new Cls_208(this, "Other Color", this::id_1649)
        .id_0303(
            new Cls_349(
                255.0F,
                95.0F,
                110.0F,
                220.0F
            )
        );
    public final Cls_366 id_9728 = new Cls_366(this, "Interval (ms)")
        .id_0154(50.0F)
        .id_0155(5000.0F)
        .id_0156(50.0F)
        .id_0157(500.0F);
    public final Cls_366 id_6241 = new Cls_366(this, "Duration (s)")
        .id_0154(0.5F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    public final Cls_366 id_10072 = new Cls_366(this, "Alpha")
        .id_0154(10.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(155.0F);
    public final Cls_366 id_7795 = new Cls_366(this, "Scale")
        .id_0154(0.5F)
        .id_0155(1.5F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 AmbienceModule = new Cls_366(this, "Fade Time (ms)")
        .id_0154(0.0F)
        .id_0155(2000.0F)
        .id_0156(50.0F)
        .id_0157(400.0F);
    public final Cls_366 id_10073 = new Cls_366(this, "Max Distance")
        .id_0154(16.0F)
        .id_0155(160.0F)
        .id_0156(4.0F)
        .id_0157(72.0F);
    public final Cls_366 id_4443 = new Cls_366(this, "Max Ghosts")
        .id_0154(1.0F)
        .id_0155(100.0F)
        .id_0156(1.0F)
        .id_0157(30.0F);
    public final Cls_214 id_10074 = new Cls_214(this, "Through Walls").id_0305(true);
    public final Cls_214 id_4116 = new Cls_214(this, "Full Bright").id_0305(true);
    public final Cls_214 id_6915 = new Cls_214(this, "Equipment").id_0305(false);
    public final Cls_214 id_7697 = new Cls_214(this, "Only When Moving").id_0305(true);
    public final Cls_366 id_10075 = new Cls_366(this, "Fill Alpha", this::id_10076)
        .id_0154(5.0F)
        .id_0155(200.0F)
        .id_0156(5.0F)
        .id_0157(45.0F);
    public final Cls_366 id_10077 = new Cls_366(this, "Line Width", this::id_6018)
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(1.4F);
    public final Cls_366 id_10078 = new Cls_366(this, "Layers", this::id_1288)
        .id_0154(1.0F)
        .id_0155(3.0F)
        .id_0156(1.0F)
        .id_0157(1.0F);
    public final Cls_366 id_10079 = new Cls_366(this, "Tint Strength", this::id_10080)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.34F);
    public final Cls_366 id_10081 = new Cls_366(this, "Color Opacity", this::id_10082)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.75F);
    public final Cls_366 id_1171 = new Cls_366(this, "Liquid Distortion", this::Cls_776)
        .id_0154(0.0F)
        .id_0155(0.08F)
        .id_0156(0.002F)
        .id_0157(0.024F);
    public final Cls_366 id_0935 = new Cls_366(this, "Liquid Speed", this::id_9497)
        .id_0154(0.05F)
        .id_0155(1.0F)
        .id_0156(0.01F)
        .id_0157(0.16F);
    public final Cls_208 id_0264 = new Cls_208(this, "Solid Color", this::id_9079)
        .id_0303(
            new Cls_349(
                95.0F,
                185.0F,
                255.0F,
                220.0F
            )
        );
    public final Cls_366 id_10083 = new Cls_366(this, "Glass Blur", this::id_7077)
        .id_0154(4.0F)
        .id_0155(120.0F)
        .id_0156(2.0F)
        .id_0157(36.0F);
    public final Cls_366 id_10084 = new Cls_366(this, "Glass Refraction", this::id_10085)
        .id_0154(0.0F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(0.65F);
    public final Cls_366 BoatTpModule = new Cls_366(this, "Glass Brightness", this::id_3857)
        .id_0154(0.5F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(1.12F);
    public final Cls_214 id_10086 = new Cls_214(this, "Glass Chromatic", this::id_5249).id_0305(true);
    public final Cls_208 id_10087 = new Cls_208(this, "Smoke Color", this::id_3993)
        .id_0303(
            new Cls_349(
                155.0F,
                170.0F,
                180.0F,
                210.0F
            )
        );
    public final Cls_366 id_10088 = new Cls_366(this, "Smoke Intensity", this::id_10089)
        .id_0154(0.1F)
        .id_0155(3.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 id_3244 = new Cls_366(this, "Smoke Speed", this::id_10090)
        .id_0154(0.05F)
        .id_0155(2.0F)
        .id_0156(0.01F)
        .id_0157(0.45F);
    public final List<Cls_761> id_10091 = new ArrayList<>();
    public final Map<Object, Long> id_10092 = new WeakHashMap<>();
    public final Map id_10093 = new WeakHashMap();
    public final Cls_805 id_10094 = new Cls_805();
    public final Cls_255<Cls_024> id_10095 = this::Cls_526;
    public final Cls_255<Cls_657> id_10096 = this::id_8579;
    private static final int id_10097 = 1523495626;
    private static final int id_5617 = -1229467275;

    public PositionRenderModule() {
        id_9291 = this;
    }

    @Override
    public void nt() {
        this.id_10091.clear();
        this.id_10092.clear();
        this.id_10093.clear();
    }

    @Override
    public void nc() {
        this.id_10091.clear();
        this.id_10092.clear();
        this.id_10093.clear();
        id_3446(this.id_10094);
        id_10061.remove();
    }

    private static String[] id_10099(String var0) {
        return var0.split("\u0007\u000f", -1);
    }

    public Cls_783 id_3394(AbstractClientPlayerEntity var1) {
        if (var1 == mc.player) {
            return Cls_783.id_10100;
        }

        boolean var2 = id_10101(id_10102()).id_0177(id_10103(var1).getString());
        return var2 ? Cls_783.id_9339 : Cls_783.id_10104;
    }

    private static void id_3446(Cls_805 var0) {
        var0.id_10106();
    }

    public boolean id_2909() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return this.id_8613.id_0343() != this.id_10067;
        }
    }

    private static boolean id_9715() {
        return Cls_834.id_0021();
    }

    public boolean id_9079() {
        return !this.id_10107();
    }

    public boolean id_9497() {
        return !this.id_9214();
    }

    public void id_10108() {
        int var1 = 0;

        var1 = Math.max(1, id_10109(id_10110(this.id_4443)));
        if (this.id_10091.size() <= var1) {
            return;
        }

        this.id_10091.sort(Comparator.comparingLong(Cls_761::spawnTime));
        while (this.id_10091.size() > var1) {
            this.id_10091.removeFirst();
        }
    }

    public static Cls_833 id_10111() {
        return (Cls_833)id_10061.get();
    }

    public static boolean id_8074() {
        Cls_833 var0 = (Cls_833)id_10061.get();
        return var0 != null && var0.id_10112();
    }

    public boolean id_1649() {
        return this.id_8613.id_0343() != this.id_10065;
    }

    public boolean id_1701() {
        return id_10113(this.id_2380) == this.HitColorModule;
    }

    private static Cls_349 id_7441(Cls_208 var0) {
        return var0.id_0337();
    }

    public void id_10114() {
        id_10061.remove();
    }

    private static Cls_783 id_2504(Cls_761 var0) {
        return var0.target();
    }

    public boolean id_10078() {
        int var5 = !this.id_9361() && !id_10115(this) && !this.id_1701() && !this.id_8582() ? 0 : 1;
        if (id_10116() == 0) {
            var5 ^= 34525;
        }

        return var5 != 0;
    }

    public boolean id_10064() {
        return !this.id_8524.id_0179();
    }

    public boolean id_5824() {
        return this.id_8613.id_0343() != this.id_10065;
    }

    public static PositionRenderModule id_0209() {
        return id_9291;
    }

    public boolean id_10071() {
        return this.id_8613.id_0343() != this.id_10065;
    }

    public boolean id_10076() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_10117();
        }
    }

    public boolean id_6018() {
        return !this.id_10117();
    }

    public boolean id_7077() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_1701();
    }

    public boolean id_1288() {
        return !this.id_10118();
    }

    public boolean id_10080() {
        return !this.id_10078();
    }

    public boolean id_10082() {
        return !this.id_10078();
    }

    public boolean Cls_776() {
        return !this.id_9214();
    }

    public void Cls_526(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null && mc.world != null) {
            long var2 = System.currentTimeMillis();
            long var4 = this.id_10119();
            double var6 = this.id_10073.id_0175() * this.id_10073.id_0175();
            Vec3d var8 = mc.player.getPos();
            Iterator var9 = this.id_10091.iterator();

            while (var9.hasNext()) {
                Cls_761 var10 = (Cls_761)var9.next();
                if (var2 - var10.spawnTime() >= var4 || var10.position().squaredDistanceTo(var8) > var6) {
                    var9.remove();
                }
            }

            long var22 = this.id_10120();

            for (AbstractClientPlayerEntity var13 : mc.world.getPlayers()) {
                Cls_783 var14 = this.id_3394(var13);
                if (var14 != null
                    && (var14 != Cls_783.id_10100 || this.id_8524.id_0179())
                    && (var14 != Cls_783.id_9339 || this.id_2977.id_0179())
                    && (var14 != Cls_783.id_10104 || this.id_1835.id_0179())
                    && !var13.isInvisible()
                    && var13.isAlive()) {
                    long var15 = this.id_10092.getOrDefault(var13, 0L);
                    if (var2 - var15 >= var22) {
                        Vec3d var17 = var13.getPos();
                        Vec3d var18 = (Vec3d)this.id_10093.get(var13);
                        if (!this.id_7697.id_0179()
                            || var18 == null
                            || !(var17.squaredDistanceTo(var18) < 0.01)) {
                            this.id_5665(var13, var14, var2);
                            this.id_10092.put(var13, var2);
                            this.id_10093.put(var13, var17);
                        }
                    }
                }
            }

            this.id_10108();
        } else {
            this.id_10091.clear();
            this.id_10092.clear();
            this.id_10093.clear();
        }
    }

    public void id_8579(Cls_657 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (!this.id_10091.isEmpty() && mc.gameRenderer != null) {
            Vec3d var2 = mc.gameRenderer.getCamera().getPos();
            Immediate var3 = mc.getBufferBuilders().getEntityVertexConsumers();
            long var4 = System.currentTimeMillis();
            long var6 = this.id_10119();

            for (Cls_761 var9 : List.copyOf(this.id_10091)) {
                float var10 = var9.alphaFactor(var4, var6, this.AmbienceModule.id_0175());
                if (!(var10 <= 0.01F)) {
                    int var11 = this.id_4116.id_0179() ? 15728880 : mc.getEntityRenderDispatcher().getLight(var9.player(), var1.id_0333());
                    var1.id_0335().push();
                    var1.id_0335()
                        .translate(
                            var9.position().x - var2.x,
                            var9.position().y - var2.y,
                            var9.position().z - var2.z
                        );
                    float var12 = this.id_7795.id_0175();
                    if (var12 != 1.0F) {
                        var1.id_0335().scale(var12, var12, var12);
                    }

                    this.id_10121(var9, var10);

                    try {
                        var9.renderer().render(var9.state(), var1.id_0335(), var3, var11);
                    } finally {
                        this.id_10114();
                        var1.id_0335().pop();
                    }
                }
            }

            var3.draw();
        }
    }

    public boolean id_10085() {
        return !this.id_1701();
    }

    public boolean id_3993() {
        return !this.id_8582();
    }

    public boolean id_3857() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_1701();
        }
    }

    public boolean id_10090() {
        return !this.id_8582();
    }

    public boolean id_5249() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_1701();
        }
    }

    public boolean id_10089() {
        return !this.id_8582();
    }

    public void id_2038(PlayerEntityRenderState var1) {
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
        if (!this.id_6915.id_0179()) {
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

    public void id_5665(AbstractClientPlayerEntity var1, Cls_783 var2, long var3) {
        if (var2 != Cls_783.id_10100 || this.Cls_017.id_0179() || mc.options.getPerspective() != Perspective.FIRST_PERSON) {
            if (mc.getEntityRenderDispatcher().getRenderer(var1) instanceof PlayerEntityRenderer var6) {
                PlayerEntityRenderState var7 = var6.createRenderState();
                id_10122(var6, var1, var7, 1.0F);
                Vec3d var8 = new Vec3d(var7.x, var7.y, var7.z);
                id_10123(this, var7);
                this.id_10091.add(new Cls_761(var1, var6, var7, var8, var2, var1.getName().getString(), var3));
                id_8494(this);
            }
        }
    }

    public static boolean id_10124() {
        return id_10061.get() != null;
    }

    public Cls_349 id_10125(Cls_761 var1) {
        if (this.id_8613.id_0343() == this.id_10066) {
            return Cls_312.AutoToolModule();
        }

        if (id_7064(this.id_8613) == this.id_10067) {
            return this.id_10068.id_0337();
        }

        return switch (id_2504(var1).ordinal()) {
            case 0 -> id_7441(this.id_10069);
            case 1 -> this.id_10070.id_0337();
            case 2 -> id_10126(this.id_7864);
            default -> throw new MatchException(null, null);
        };
    }

    public int id_10120() {
        return Math.max(1, Math.round(this.id_9728.id_0175()));
    }

    public static RenderLayer id_10127(Identifier var0, RenderLayer var1) {
        Cls_833 var2 = (Cls_833)id_10061.get();
        return var2 == null ? var1 : var2.id_5285(var0, var1);
    }

    public boolean id_10117() {
        if (!id_9715()) {
            id_10128();
        }

        return this.id_2380.id_0343() == this.id_1152;
    }

    public int id_10119() {
        return Math.max(1, Math.round(Cls_216(this.id_6241) * Float.intBitsToFloat(id_10129(-2106978732) ^ 1846171201)));
    }

    public void id_10121(Cls_761 var1, float var2) {
        id_10061.set(new Cls_833(this, var1, var2));
    }

    public boolean id_9361() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return id_10130(this.id_2380) == this.id_2317;
        }
    }

    public static int id_10131(int var0) {
        Cls_833 var1 = (Cls_833)id_10061.get();
        return var1 == null ? var0 : var1.id_10132(var0);
    }

    public void id_10133(MatrixStack var1, PlayerEntityModel var2, PlayerEntityRenderState var3) {
        Cls_833 var4 = (Cls_833)id_10061.get();
        if (var4 != null && var4.id_9234()) {
            this.id_10094.id_8741(var1, var2, var4);
        }
    }

    public boolean id_10107() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return this.id_2380.id_0343() == this.id_10063;
        }
    }

    public static float id_10134(float var0) {
        float var1 = MathHelper.clamp(var0, 0.0F, 1.0F);
        return 1.0F - (float)Math.pow(1.0F - var1, 3.0);
    }

    private static void id_8494(PositionRenderModule var0) {
        var0.id_10108();
    }

    private static void id_10122(PlayerEntityRenderer var0, AbstractClientPlayerEntity var1, PlayerEntityRenderState var2, float var3) {
        var0.updateRenderState(var1, var2, var3);
    }

    private static float id_10110(Cls_366 var0) {
        return var0.id_0175();
    }

    private static Cls_769 id_10101(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static void id_10128() {
        Cls_834.id_0022();
    }

    public boolean id_9214() {
        if (id_10135()) {
            throw null;
        } else {
            return this.id_2380.id_0343() == this.id_2787;
        }
    }

    private static boolean id_10135() {
        return Cls_834.id_0025();
    }

    private static Cls_743 id_7064(Cls_575 var0) {
        return var0.id_0343();
    }

    private static float Cls_216(Cls_366 var0) {
        return var0.id_0175();
    }

    private static void id_10123(PositionRenderModule var0, PlayerEntityRenderState var1) {
        var0.id_2038(var1);
    }

    private static String id_10136(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 875626495 ^ var2 - var5) + id_5617, 21) ^ id_10097 + var5 * 496344807);
        }

        return new String(var4);
    }

    private static Moondlc id_10102() {
        return Moondlc.getInstance();
    }

    private static Text id_10103(AbstractClientPlayerEntity var0) {
        return var0.getName();
    }

    private static int id_10129(int var0) {
        return Integer.reverse(var0);
    }

    private static Cls_743 id_10130(Cls_575 var0) {
        return var0.id_0343();
    }

    private static Cls_743 id_10113(Cls_575 var0) {
        return var0.id_0343();
    }

    private static boolean id_10115(PositionRenderModule var0) {
        return var0.id_9214();
    }

    private static int id_10109(float var0) {
        return Math.round(var0);
    }

    private static Cls_349 id_10126(Cls_208 var0) {
        return var0.id_0337();
    }

    public boolean id_10118() {
        return this.id_10117() || this.id_10078() || this.id_10107();
    }

    public boolean id_8582() {
        return this.id_2380.id_0343() == this.id_10062;
    }

    private static int id_10116() {
        return Cls_834.id_0661();
    }

    private static String[] twbj8xq6(String var0) {
        return var0.split("\u0004\u000e", -1);
    }
}
