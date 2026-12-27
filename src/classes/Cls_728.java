package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.text.Text;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class Cls_728 implements Cls_596 {
    private static double[] id_9536 = new double[65536];
    static {
        for (int i = 0; i < 65536; i++) {
            id_9536[i] = Math.sin(i * 6.283185307179586 / 65536.0);
        }
    }
    private static final int id_3079 = -1191520000;
    private static final int id_10618 = -298013416;

    private Cls_728() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static float id_10628(Entity var0) {
        return var0.getTargetingMargin();
    }

    private static RenderTickCounter id_6182(MinecraftClient var0) {
        return var0.getRenderTickCounter();
    }

    private static Vec3d id_8774(Vec3d var0, Vec3d var1) {
        return var0.subtract(var1);
    }

    public static boolean id_10663(Vec3d var0) {
        Vec3d var1 = mc.player.getEyePos();
        Vec3d var2 = id_8774(var0, var1);
        double var3 = id_1763(var2);
        var2 = id_10664(var2);
        HashSet var5 = new HashSet();
        int var6 = 0;
        double var7 = 0.25;

        for (double var9 = 0.0; var9 <= var3; var9 += var7) {
            Vec3d var11 = var1.add(var2.multiply(var9));
            BlockPos var12 = BlockPos.ofFloored(var11);
            if (!var5.contains(var12)) {
                var5.add(var12);
                BlockState var13 = id_1006(mc.world, var12);
                if (!var13.isAir()) {
                    Block var14 = id_10665(var13);
                    if (!var13.isOf(Blocks.GLASS)
                        && !var13.isOf(Blocks.GLASS_PANE)
                        && !(var13.getBlock() instanceof TrapdoorBlock)) {
                        VoxelShape var15 = var13.getCollisionShape(mc.world, var12);
                        if (!var15.isEmpty()) {
                            var6++;
                        }
                    }
                }
            }
        }

        AtomicBoolean var22 = new AtomicBoolean(false);
        BossBarHud var10 = id_10666(mc.inGameHud);
        if (var10 != null) {
            Class<BossBarHud> var23 = BossBarHud.class;

            try {
                Field var24 = var23.getDeclaredField("byName");
                Map<UUID, ClientBossBar> var25 = (Map<UUID, ClientBossBar>)var24.get(var10);

                for (UUID var27 : var25.keySet()) {
                    ClientBossBar var16 = var25.get(var27);
                    List<Text> var17 = id_9507(var16).getSiblings();
                    var17.stream().allMatch(varC -> id_8495(var22, varC));
                }
            } catch (Exception var20) {
            }
        }

        return var6 <= (var22.get() ? 3 : (mc.player.getInventory().selectedSlot == 0 ? 2 : 1));
    }

    private static Text id_9507(ClientBossBar var0) {
        return var0.getName();
    }

    public static boolean id_6630(Entity var0, Vec3d var1, Vec3d var2, Box var3, Predicate<Entity> var4, double var5, Entity var7) {
        World var8 = var0.getWorld();
        double var9 = var5;

        for (Entity var12 : var8.getOtherEntities(var0, var3, var4)) {
            Box var13 = id_10670(var12).expand(id_10628(var12));
            Optional var14 = var13.raycast(var1, var2);
            if (id_10671(var13, var1)) {
                if (var9 >= 0.0) {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = 0.0;
                }
            } else if (var14.isPresent()) {
                Vec3d var15 = (Vec3d)id_10672(var14);
                double var16 = id_10571(var1, var15);
                if (var12.getRootVehicle() == var0.getRootVehicle()) {
                    if (var9 == 0.0 && var12 == var7) {
                        return true;
                    }
                } else {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = var16;
                }
            }
        }

        return false;
    }

    public static boolean id_0444(Vec3d var0) {
        return Cls_024(id_10673(mc.world, new RaycastContext(mc.player.getEyePos(), var0, ShapeType.COLLIDER, FluidHandling.NONE, mc.player)))
            == Type.MISS;
    }

    private static Vec3d Cls_823(Box var0) {
        return var0.getCenter();
    }

    private static boolean id_7337() {
        return Cls_834.id_0021();
    }

    public static double id_8097(double var0, double var2, double var4, double var6, double var8) {
        return Math.pow(1.0 - var0, 3.0) * var2
            + 3.0
                * var0
                * Math.pow(1.0 - var0, 2.0)
                * var4
            + 3.0
                * id_10674(var0, 2.0)
                * (1.0 - var0)
                * var6
            + Math.pow(var0, 3.0) * var8;
    }

    private static Box id_10434(Entity var0) {
        return var0.getBoundingBox();
    }

    public static float id_3199(double var0, double var2) {
        return (float)(var0 + (var2 - var0) * Math.random());
    }

    private static int id_10104() {
        return Cls_834.id_0661();
    }

    private static Box id_2057(Box var0, double var1) {
        return var0.expand(var1);
    }

    public static float id_3740(float var0, float var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float var2 = (var0 - var1) % 360.0F;
        if (var2 < -180.0F) {
            var2 += 360.0F;
        } else if (var2 > 180.0F) {
            var2 -= 360.0F;
        }

        return var2;
    }

    private static void CustomFogModule() {
        Cls_834.id_0022();
    }

    public static double id_2992(double var0) {
        if (!id_10676()) {
            Cls_834.id_0022();
        }

        int var2 = (int)(var0 * 10430.378350470453 + 16384.0) & 65535;
        return id_9536[var2];
    }

    public static double id_0904(double var0) {
        int var2 = (int)(var0 * 10430.378350470453) & (65535);
        return id_9536[var2];
    }

    private static double id_1763(Vec3d var0) {
        return var0.length();
    }

    private static Vec3d Cls_328(Entity var0, float var1) {
        return var0.getCameraPosVec(var1);
    }

    private static BlockState id_1006(ClientWorld var0, BlockPos var1) {
        return var0.getBlockState(var1);
    }

    public static float id_9198(double var0, double var2, double var4) {
        if (!Cls_834.id_0021()) {
            CustomFogModule();
            throw null;
        }

        return (float)(var0 + (var2 - var0) * var4);
    }

    private static boolean id_8495(AtomicBoolean var0, Text var1) {
        if (!Cls_834.id_0025()) {
            if (var1.getString().contains("룳ꈣꈃ룲ꈣꈅ")) {
                var0.set(true);
            }

            return true;
        }

        throw null;
    }

    public static int id_2359(String var0, String var1) {
        int var2 = var0.length();
        int var3 = var1.length();
        int[] var4 = new int[var3 + 1];
        int var5 = 0;

        while (var5 <= var3) {
            var4[var5] = var5++;
        }

        for (int var6 = 1; var6 <= var2; var6++) {
            int var7 = var4[0];
            var4[0] = var6;

            for (int var8 = 1; var8 <= var3; var8++) {
                int var9 = var4[var8];
                int var10 = id_10677(var0, var6 - 1) == var1.charAt(var8 - 1) ? 0 : 1;
                var4[var8] = Math.min(id_10678(var4[var8] + 1, var4[var8 - 1] + 1), var7 + var10);
                var7 = var9;
            }
        }

        int var16 = var4[var3];
        if (id_10104() == 0) {
            var16 ^= 41216;
        }

        return var16;
    }

    public static boolean id_10679(double var0, float var2, float var3, Entity var4, Entity var5, boolean var6) {
        if (var5 != null && var4 != null && mc.world != null) {
            float var7 = id_6182(mc).getTickDelta(false);
            Vec3d var8 = Cls_328(var4, var7);
            Vec3d var9 = Cls_823(var5.getBoundingBox());
            if (var6) {
                BlockHitResult var10 = mc.world.raycast(new RaycastContext(var8, var9, ShapeType.COLLIDER, FluidHandling.NONE, var4));
                if (var10 != null && var10.getType() == Type.BLOCK) {
                    double var11 = var10.getPos().squaredDistanceTo(var8);
                    double var13 = var9.squaredDistanceTo(var8);
                    if (var11 < var13) {
                        int var23 = 0;
                        if (Cls_834.id_0661() == 0) {
                            var23 = 0 ^ '谔';
                        }

                        return var23 != 0;
                    }
                }
            }

            Vec3d var18 = id_10680(var3, var2);
            Vec3d var19 = var8.add(var18.multiply(var0));
            Box var12 = id_2057(id_10434(var4).stretch(var18.multiply(var0)), 1.0);
            return id_6630(var4, var8, var19, var12, Cls_728::id_10681, var0 * var0, var5);
        } else {
            return false;
        }
    }

    private static boolean id_10681(Entity var0) {
        return !var0.isSpectator() && var0.canHit();
    }

    public static Vec3d id_10682(float var0, float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        Vec3d var8 = null;

        if (!id_7337()) {
            Cls_834.id_0022();
        }

        var2 = -var1 * 0.017453292F - 3.1415927F;
        var3 = -var0 * 0.017453292F;
        var4 = MathHelper.cos(var2);
        var5 = MathHelper.sin(var2);
        var6 = -MathHelper.cos(var3);
        var7 = MathHelper.sin(var3);
        var8 = new Vec3d(var5 * var6, var7, var4 * var6);
        return var8;
    }

    public static HitResult id_10683(double var0, float var2, float var3, Entity var4) {
        Vec3d var5 = mc.player.getCameraPosVec(1.0F);
        Vec3d var6 = id_10682(var3, var2);
        Vec3d var7 = var5.add(var6.x * var0, var6.y * var0, var6.z * var0);
        return mc.world.raycast(new RaycastContext(var5, var7, ShapeType.OUTLINE, FluidHandling.NONE, var4));
    }

    public static String id_10684(String var0) {
        var0 = var0.replaceAll("\\s+", "");
        if (var0.isEmpty()) {
            return "";
        }

        try {
            double var1 = new id_3301(var0).id_10685().id_10686();
            return String.valueOf(var1);
        } catch (IllegalArgumentException var3) {
            var3.printStackTrace();
            return var0;
        }
    }

    private static Block id_10665(BlockState var0) {
        return var0.getBlock();
    }

    private static double id_10674(double var0, double var2) {
        return Math.pow(var0, var2);
    }

    private static BossBarHud id_10666(InGameHud var0) {
        return var0.getBossBarHud();
    }

    private static String id_10667(String var0, int var1, int var2, int var3) {
        return id_10687(var0, var1, var2, var3);
    }

    private static String id_10687(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1867944542 ^ var2 - var5) + id_10618, 4) ^ id_3079 + var5 * 496611235);
        }

        return new String(var4);
    }

    private static Box id_10670(Entity var0) {
        return var0.getBoundingBox();
    }

    private static boolean id_10676() {
        return Cls_834.id_0021();
    }

    private static Type Cls_024(BlockHitResult var0) {
        return var0.getType();
    }

    private static char id_10677(String var0, int var1) {
        return var0.charAt(var1);
    }

    private static int id_10668(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_10678(int var0, int var1) {
        return Math.min(var0, var1);
    }

    private static Vec3d id_10664(Vec3d var0) {
        return var0.normalize();
    }

    private static Object id_10672(Optional var0) {
        return var0.get();
    }

    private static Vec3d id_10680(float var0, float var1) {
        return id_10682(var0, var1);
    }

    private static boolean id_10671(Box var0, Vec3d var1) {
        return var0.contains(var1);
    }

    private static double id_10571(Vec3d var0, Vec3d var1) {
        return var0.squaredDistanceTo(var1);
    }

    private static String[] id_10669(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static BlockHitResult id_10673(ClientWorld var0, RaycastContext var1) {
        return var0.raycast(var1);
    }
}
