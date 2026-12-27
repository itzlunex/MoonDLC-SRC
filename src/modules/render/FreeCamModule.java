package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "FreeCam", category = ModuleCategory.Cls_213, desc = "Detaches the camera from your player")
public class FreeCamModule extends ModuleBase {
    private static FreeCamModule id_2099;
    public final Cls_366 id_2100 = new Cls_366(this, "Speed")
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.05F)
        .id_0157(0.85F);
    public final Cls_366 id_2101 = new Cls_366(this, "Motion Y")
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.05F)
        .id_0157(0.3F);
    public final Cls_214 id_2102 = new Cls_214(this, "SpeedModule Chunk Cull").id_0305(false);
    public final Cls_575 id_2103 = new Cls_575(this, "Render Position");
    public final Cls_743 id_0642 = new Cls_743(this.id_2103, "Hitbox").id_1416();
    public final Cls_743 id_2104 = new Cls_743(this.id_2103, "Player");
    public final Cls_208 Cls_756 = new Cls_208(this, "Hitbox Fill", this::id_2105)
        .id_0303(
            new Cls_349(
                255.0F,
                50.0F,
                150.0F,
                100.0F
            )
        );
    public final Cls_208 id_2106 = new Cls_208(this, "Hitbox Outline", this::id_2107)
        .id_0303(
            new Cls_349(
                50.0F,
                150.0F,
                255.0F,
                255.0F
            )
        );
    private boolean id_2108;
    private boolean id_2109;
    private boolean id_2110;
    private float id_2111;
    private float id_1387;
    private float id_2112;
    private float id_2113;
    private double id_2114;
    private double Cls_288;
    private double Cls_820;
    private double id_2115;
    private double id_2116;
    private double id_2117;
    private float id_2118;
    private float id_2119;
    private final Cls_255<Cls_517> id_2120 = FreeCamModule::id_2121;
    private final Cls_255<Cls_451> id_2122 = this::id_2123;
    private final Cls_255<Cls_657> id_2124 = this::id_2125;
    private final Cls_255<Cls_024> id_2126 = this::id_2127;
    private static final int id_2128 = -160290377;
    private static final int id_2129 = 1038713110;

    public FreeCamModule() {
        id_2099 = this;
    }

    @Override
    public void nt() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null && mc.world != null) {
            this.id_2108 = id_2132(mc.player);
            mc.player.setNoGravity(true);
            this.id_2109 = (Boolean)mc.options.getBobView().getValue();
            Cls_601(mc.options).setValue(false);
            if (this.id_2102.id_0179()) {
                mc.chunkCullingEnabled = false;
            }

            this.id_2111 = mc.player.getYaw();
            this.id_1387 = mc.player.getPitch();
            this.id_2112 = this.id_2111;
            this.id_2113 = this.id_1387;
            this.id_2114 = id_2133(mc.player);
            this.Cls_288 = mc.player.getEyeY();
            this.Cls_820 = mc.player.getZ();
            this.id_2115 = this.id_2114;
            this.id_2116 = this.Cls_288;
            this.id_2117 = this.Cls_820;
            this.id_2110 = id_2134(mc.player);
            this.id_2118 = mc.player.getYaw();
            this.id_2119 = id_2135(mc.player);
            mc.player.setVelocity(Vec3d.ZERO);
        } else {
            this.Cls_368(false);
        }
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.player != null) {
            mc.player.setNoGravity(this.id_2108);
            mc.player.setVelocity(Vec3d.ZERO);
        }

        id_2136(mc.options).setValue(this.id_2109);
        mc.chunkCullingEnabled = true;
    }

    private double id_2137(double var1, double var3, float var5) {
        double var6 = 0.0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var6 = var1 + (var3 - var1) * var5;
        return var6;
    }

    public float id_2138() {
        return (float)this.id_2137(this.id_2112, this.id_2111, mc.getRenderTickCounter().getTickDelta(true));
    }

    public float id_2139() {
        return (float)id_2140(this, this.id_2113, this.id_1387, id_2141(mc).getTickDelta(true));
    }

    public float id_2142() {
        return this.id_2119;
    }

    private static SimpleOption Cls_601(GameOptions var0) {
        return var0.getBobView();
    }

    private static boolean id_2134(ClientPlayerEntity var0) {
        return var0.isOnGround();
    }

    public Vec3d id_2144() {
        return this.id_2145();
    }

    public float id_2146() {
        return this.id_2118;
    }

    public boolean id_2147() {
        return mc.player != null;
    }

    public boolean id_2148() {
        return this.id_0007() && this.id_2103.id_0343() == this.id_2104;
    }

    private static String IModule(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1371633211 ^ var2 ^ var5 * -629506809 ^ id_2128, 22) ^ id_2129);
        }

        return new String(var4);
    }

    private static boolean id_2132(ClientPlayerEntity var0) {
        return var0.hasNoGravity();
    }

    private static double id_2133(ClientPlayerEntity var0) {
        return var0.getX();
    }

    private static float id_2135(ClientPlayerEntity var0) {
        return var0.getPitch();
    }

    private static SimpleOption id_2136(GameOptions var0) {
        return var0.getBobView();
    }

    private static double id_2149(Vec3d var0, Vec3d var1) {
        return var0.squaredDistanceTo(var1);
    }

    private static String[] rgu7ozp397(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_2150(float var0) {
        return MathHelper.cos(var0);
    }

    private static double id_2151(Vec3d var0, Vec3d var1) {
        return var0.squaredDistanceTo(var1);
    }

    private static float id_2152(float var0) {
        return MathHelper.sin(var0);
    }

    private static double id_2153(double var0) {
        return Math.cos(var0);
    }

    private static Type id_2154(HitResult var0) {
        return var0.getType();
    }

    private static double id_1572(double var0) {
        return Math.toRadians(var0);
    }

    private static int id_2155(BlockPos var0) {
        return var0.getZ();
    }

    private static int id_2156(BlockPos var0) {
        return var0.getY();
    }

    private static float[] id_2157(Vec3d var0, Vec3d var1) {
        return Cls_187.id_1224(var0, var1);
    }

    private static int id_2158(BlockPos var0) {
        return var0.getY();
    }

    private static double id_2159(FreeCamModule var0, double var1, double var3, float var5) {
        return var0.id_2137(var1, var3, var5);
    }

    private static RenderTickCounter id_2141(MinecraftClient var0) {
        return var0.getRenderTickCounter();
    }

    private static double id_2160(FreeCamModule var0, double var1, double var3, float var5) {
        return var0.id_2137(var1, var3, var5);
    }

    private static boolean id_2161(KeyBinding var0) {
        return var0.isPressed();
    }

    private static float Cls_012(Cls_366 var0) {
        return var0.id_1840();
    }

    private static int id_2162(BlockPos var0) {
        return var0.getX();
    }

    private static String[] id_2163(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static BlockPos id_2164(BlockHitResult var0) {
        return var0.getBlockPos();
    }

    private static double id_2140(FreeCamModule var0, double var1, double var3, float var5) {
        return var0.id_2137(var1, var3, var5);
    }

    private static double Cls_295(double var0, double var2, double var4) {
        return MathHelper.clamp(var0, var2, var4);
    }

    private static double id_2165(double var0, double var2, double var4) {
        return MathHelper.clamp(var0, var2, var4);
    }

    private static boolean id_2166() {
        return Cls_834.id_0025();
    }

    private static RenderTickCounter id_2167(MinecraftClient var0) {
        return var0.getRenderTickCounter();
    }

    private static Type id_2168(BlockHitResult var0) {
        return var0.getType();
    }

    private static boolean id_2169(KeyBinding var0) {
        return var0.isPressed();
    }

    public boolean id_2170() {
        return this.id_2110;
    }

    public static FreeCamModule id_1990() {
        return id_2099;
    }

    public double id_2171() {
        return this.id_2137(this.id_2115, this.id_2114, id_2167(mc).getTickDelta(true));
    }

    public double Cls_323() {
        return id_2160(this, this.id_2117, this.Cls_820, mc.getRenderTickCounter().getTickDelta(true));
    }

    public boolean id_0542() {
        if (mc.player == null) {
            return false;
        }

        Vec3d var1 = Cls_187.id_2172(mc.player);
        Vec3d var2 = new Vec3d(this.id_2114, this.Cls_288, this.Cls_820);
        return var1.squaredDistanceTo(var2) > 1.0;
    }

    public double id_2173() {
        return id_2159(this, this.id_2116, this.Cls_288, mc.getRenderTickCounter().getTickDelta(true));
    }

    private void id_2125(Cls_657 var1) {
        if (mc.player != null && this.id_2103.id_0343() == this.id_0642) {
            Box var2 = mc.player.getBoundingBox();
            Cls_653.id_2174(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            MatrixStack var3 = var1.id_0335();
            var3.push();
            Cls_653.Cls_510(var3);
            Tessellator var4 = Tessellator.getInstance();
            Cls_349 var5 = this.Cls_756.id_0337();
            Cls_349 var6 = this.id_2106.id_0337();
            if (var5.id_0326() > 0.0F) {
                BufferBuilder var7 = var4.begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                id_1594.id_2175(var3, var7, var2, var5);
                Cls_653.id_2176(var7);
            }

            if (var6.id_0326() > 0.0F) {
                RenderSystem.lineWidth(2.0F);
                BufferBuilder var11 = var4.begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
                id_1594.id_2177(var3, var11, var2, var6);
                Cls_653.id_2176(var11);
            }

            var3.pop();
            Cls_653.id_2178();
            RenderSystem.lineWidth(1.0F);
        }
    }

    private void id_2179(Vec3d var1) {
        if (!id_2166()) {
            float[] var2 = id_2157(Cls_187.id_2172(mc.player), var1);
            this.id_2118 = var2[0];
            this.id_2119 = var2[1];
            return;
        }

        throw null;
    }

    private void id_2127(Cls_024 var1) {
        if (Cls_834.id_0021()) {
            if (mc.player != null) {
                block1: {
                    if (mc.options.useKey.isPressed()) {
                        if (!mc.player.getMainHandStack().isOf(Items.ENDER_PEARL)) {
                            if (!mc.player.getOffHandStack().isOf(Items.ENDER_PEARL)) {
                                break block1;
                            }
                        }

                        this.Cls_368(false);
                        return;
                    }
                }

                mc.player.setNoGravity(true);
                if (mc.player.getVelocity().lengthSquared() < 0.001) {
                    mc.player.setVelocity(Vec3d.ZERO);
                }

                if (mc.player.isOnGround() != this.id_2110) {
                    this.id_2110 = mc.player.isOnGround();
                }

                this.id_2112 = this.id_2111;
                this.id_2113 = this.id_1387;
                this.id_2111 = mc.player.getYaw();
                this.id_1387 = mc.player.getPitch();
                this.id_2115 = this.id_2114;
                this.id_2116 = this.Cls_288;
                this.id_2117 = this.Cls_820;
                this.id_2180();
                if (!this.id_0542()) {
                    this.id_2118 = this.id_2111;
                    this.id_2119 = this.id_1387;
                    return;
                }

                block2: {
                    if (mc.crosshairTarget != null) {
                        if (mc.crosshairTarget.getType() != Type.MISS) {
                            this.id_2179(mc.crosshairTarget.getPos());
                            break block2;
                        }
                    }

                    this.id_2118 = this.id_2111;
                    this.id_2119 = this.id_1387;
                }

                return;
            }

            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    public BlockHitResult id_2181(BlockHitResult var1) {
        if (mc.player != null && mc.world != null && var1 != null) {
            BlockPos var2 = var1.getBlockPos();
            Vec3d var3 = Cls_187.id_2172(mc.player);
            double var4 = mc.player.getBlockInteractionRange();
            double var6 = var4 * var4;
            Vec3d var8 = id_2182(var2, var3);
            if (id_2149(var3, var8) > var6) {
                return null;
            }

            BlockHitResult var9 = mc.world
                .raycast(new RaycastContext(var3, var1.getPos(), ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
            if (id_2168(var9) == Type.BLOCK && id_2164(var9).equals(var2)) {
                return var9;
            }

            var9 = mc.world.raycast(new RaycastContext(var3, Vec3d.ofCenter(var2), ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
            if (var9.getType() == Type.BLOCK && var9.getBlockPos().equals(var2)) {
                return var9;
            }

            Vec3d var10 = id_2183(var2, var1.getSide());
            return id_2151(var3, var10) > var6 ? null : new BlockHitResult(var10, var1.getSide(), var2, false);
        } else {
            return null;
        }
    }

    public float id_2184() {
        return MathHelper.clamp(
            this.id_2119, -90.0F, 90.0F
        );
    }

    public float id_2185() {
        return MathHelper.wrapDegrees(this.id_2118);
    }

    private static Vec3d id_2182(BlockPos var0, Vec3d var1) {
        double var2 = id_2165(var1.x, var0.getX(), var0.getX() + 1.0);
        double var4 = id_2129(var1.y, id_2156(var0), var0.getY() + 1.0);
        double var6 = Cls_295(var1.z, var0.getZ(), var0.getZ() + 1.0);
        return new Vec3d(var2, var4, var6);
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private static Vec3d id_2183(BlockPos var0, Direction var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        double var2 = var0.getX() + 0.5;
        double var4 = var0.getY() + 0.5;
        double var6 = var0.getZ() + 0.5;

        return switch (var1.ordinal()) {
            case 1 -> new Vec3d(var2, var0.getY() + 1.0, var6);
            case 2 -> new Vec3d(var2, id_2158(var0), var6);
            case 3 -> new Vec3d(var2, var4, id_2155(var0));
            case 4 -> new Vec3d(var2, var4, var0.getZ() + 1.0);
            case 5 -> new Vec3d(var0.getX(), var4, var6);
            case 6 -> new Vec3d(id_2162(var0) + 1.0, var4, var6);
            default -> throw new MatchException(null, null);
        };
    }

    private Vec3d id_2145() {
        Vec3d var3 = null;

        block1: {
            if (mc.crosshairTarget != null) {
                if (id_2154(mc.crosshairTarget) != Type.MISS) {
                    var3 = mc.crosshairTarget.getPos();
                    break block1;
                }
            }

            Vec3d var1 = new Vec3d(this.id_2114, this.Cls_288, this.Cls_820);
            Vec3d var2 = id_2187(this.id_2111, this.id_1387);
            var3 = var1.add(var2.multiply(60.0));
        }

        return var3;
    }

    private static Vec3d id_2187(float var0, float var1) {
        float var2 = (float)Math.toRadians(var0);
        float var3 = (float)Math.toRadians(var1);
        float var4 = id_2150(-var3);
        return new Vec3d(-MathHelper.sin(var2) * var4, -id_2152(-var3), MathHelper.cos(var2) * var4);
    }

    private void id_2180() {
        double var1 = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;

        var1 = 0.0;
        var3 = 0.0;
        if (mc.options.forwardKey.isPressed()) {
            var1++;
        }

        if (id_2169(mc.options.backKey)) {
            var1--;
        }

        if (mc.options.leftKey.isPressed()) {
            var3++;
        }

        if (mc.options.rightKey.isPressed()) {
            var3--;
        }

        block1: {
            var5 = id_1572(this.id_2111);
            if (var1 == 0.0) {
                if (var3 == 0.0) {
                    break block1;
                }
            }

            var7 = Math.sqrt(var1 * var1 + var3 * var3);
            var1 /= var7;
            var3 /= var7;
            this.id_2114 = this.id_2114 + (-Math.sin(var5) * var1 + id_2153(var5) * var3) * this.id_2100.id_1840();
            this.Cls_820 = this.Cls_820 + (Math.cos(var5) * var1 + Math.sin(var5) * var3) * this.id_2100.id_1840();
        }

        if (id_2161(mc.options.jumpKey)) {
            this.Cls_288 = this.Cls_288 + this.id_2101.id_1840();
        }

        if (mc.options.sneakKey.isPressed()) {
            this.Cls_288 = this.Cls_288 - Cls_012(this.id_2101);
        }
    }

    private static double id_2129(double var0, double var2, double var4) {
        return MathHelper.clamp(var0, var2, var4);
    }

    private boolean id_2105() {
        return this.id_2103.id_0343() != this.id_0642;
    }

    private boolean id_2107() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_2103.id_0343() != this.id_0642;
        }
    }

    private void id_2123(Cls_451 var1) {
        if (this.id_0007()) {
            this.Cls_368(false);
        }
    }

    private static void id_2121(Cls_517 var0) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        var0.id_0511(0.0F);
        var0.id_0512(0.0F);
        var0.id_2188(false);
        var0.id_1547(false);
        var0.id_0494(false);
    }
}
