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
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class Cls_478 implements Cls_412 {
    private static double[] id_8234 = new double[65536];
    static {
        for (int i = 0; i < 65536; i++) {
            id_8234[i] = Math.sin(i * 6.283185307179586 / 65536.0);
        }
    }
    private static final int id_3594 = -1244664419;
    private static final int id_8235 = -353673032;

    private Cls_478() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static int id_4952(String var0, String var1) {
        int var2 = id_2844(var0);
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
                int var10 = var0.charAt(var6 - 1) == var1.charAt(var8 - 1) ? 0 : 1;
                var4[var8] = Math.min(Math.min(var4[var8] + 1, var4[var8 - 1] + 1), var7 + var10);
                var7 = var9;
            }
        }

        return var4[var3];
    }

    private static Vec3d id_8236(Box var0) {
        return var0.getCenter();
    }

    public static HitResult id_8237(double var0, float var2, float var3, Entity var4) {
        Vec3d var5 = mc.player.getCameraPosVec(1.0F);
        Vec3d var6 = id_8238(var3, var2);
        Vec3d var7 = var5.add(var6.x * var0, var6.y * var0, var6.z * var0);
        return mc.world.raycast(new RaycastContext(var5, var7, ShapeType.OUTLINE, FluidHandling.NONE, var4));
    }

    private static BlockState id_5379(ClientWorld var0, BlockPos var1) {
        return var0.getBlockState(var1);
    }

    public static boolean id_8239(Entity var0, Vec3d var1, Vec3d var2, Box var3, Predicate var4, double var5, Entity var7) {
        if (!Cls_834.id_0021()) {
            Cls_607();
            throw null;
        }

        World var8 = var0.getWorld();
        double var9 = var5;

        for (Entity var12 : var8.getOtherEntities(var0, var3, (java.util.function.Predicate<Entity>)var4)) {
            Box var13 = var12.getBoundingBox().expand(id_8240(var12));
            Optional var14 = id_7684(var13, var1, var2);
            if (var13.contains(var1)) {
                if (var9 >= 0.0) {
                    if (var12 == var7) {
                        return true;
                    }

                    var9 = 0.0;
                }
            } else if (var14.isPresent()) {
                Vec3d var15 = (Vec3d)var14.get();
                double var16 = var1.squaredDistanceTo(var15);
                if (var12.getRootVehicle() == id_7581(var0)) {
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

    private static float id_7419(float var0) {
        return MathHelper.cos(var0);
    }

    private static int TimerModule(int var0) {
        return Integer.reverse(var0);
    }

    public static double id_0256(double var0) {
        if (!Cls_834.id_0021()) {
            id_8241();
            throw null;
        } else {
            int var2 = (int)(var0 * 10430.378350470453) & 65535;
            return id_8234[var2];
        }
    }

    public static double id_8242(double var0) {
        int var2 = (int)(var0 * 10430.378350470453 + 16384.0)
            & 65535;
        return id_8234[var2];
    }

    private static boolean id_4937() {
        return Cls_834.id_0021();
    }

    private static Optional id_7684(Box var0, Vec3d var1, Vec3d var2) {
        return var0.raycast(var1, var2);
    }

    public static float Cls_010(float var0, float var1) {
        float var2 = (var0 - var1) % Float.intBitsToFloat(id_8244(70991872, 4));
        if (var2 < -180.0F) {
            var2 += 360.0F;
        } else if (var2 > 180.0F) {
            var2 -= 360.0F;
        }

        return var2;
    }

    private static Vec3d id_2511(Vec3d var0, Vec3d var1) {
        return var0.add(var1);
    }

    public static float id_0264(double var0, double var2) {
        float var4 = 0.0F;

        if (!id_4937()) {
            Cls_834.id_0022();
        }

        var4 = (float)(var0 + (var2 - var0) * Math.random());
        return var4;
    }

    private static BlockHitResult id_7094(ClientWorld var0, RaycastContext var1) {
        return var0.raycast(var1);
    }

    public static float id_3554(double var0, double var2, double var4) {
        if (!id_8247()) {
            Cls_834.id_0022();
            throw null;
        }

        return (float)(var0 + (var2 - var0) * var4);
    }

    public static double id_1979(double var0, double var2, double var4, double var6, double var8) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return Math.pow(1.0 - var0, 3.0) * var2
                + 3.0
                    * var0
                    * Math.pow(1.0 - var0, 2.0)
                    * var4
                + 3.0
                    * Math.pow(var0, 2.0)
                    * (1.0 - var0)
                    * var6
                + Math.pow(var0, 3.0) * var8;
        }
    }

    private static String[] id_8250(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    private static Vec3d id_2687(Vec3d var0, double var1) {
        return var0.multiply(var1);
    }

    private static Entity id_7581(Entity var0) {
        return var0.getRootVehicle();
    }

    private static Type id_7288(HitResult var0) {
        return var0.getType();
    }

    private static int id_2844(String var0) {
        return var0.length();
    }

    public static boolean id_8251(Vec3d var0) {
        return mc.world.raycast(new RaycastContext(id_8252(mc.player), var0, ShapeType.COLLIDER, FluidHandling.NONE, mc.player)).getType()
            == Type.MISS;
    }

    public static String id_8253(String var0) {
        var0 = var0.replaceAll("\\s+", "");
        if (var0.isEmpty()) {
            return "";
        }

        try {
            double var1 = new id_2213(var0).id_8254().id_8255();
            return String.valueOf(var1);
        } catch (IllegalArgumentException var3) {
            var3.printStackTrace();
            return var0;
        }
    }

    private static boolean id_8256(VoxelShape var0) {
        return var0.isEmpty();
    }

    private static String[] dowbr979xnho22(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static boolean id_8258(Vec3d var0) {
        Vec3d var1 = mc.player.getEyePos();
        Vec3d var2 = var0.subtract(var1);
        double var3 = id_8259(var2);
        var2 = var2.normalize();
        HashSet var5 = new HashSet();
        int var6 = 0;
        double var7 = 0.25;

        for (double var9 = 0.0; var9 <= var3; var9 += var7) {
            Vec3d var11 = var1.add(var2.multiply(var9));
            BlockPos var12 = BlockPos.ofFloored(var11);
            if (!var5.contains(var12)) {
                var5.add(var12);
                BlockState var13 = id_5379(mc.world, var12);
                if (!var13.isAir()) {
                    Block var14 = var13.getBlock();
                    if (!var13.isOf(Blocks.GLASS)
                        && !var13.isOf(Blocks.GLASS_PANE)
                        && !(var13.getBlock() instanceof TrapdoorBlock)) {
                        VoxelShape var15 = var13.getCollisionShape(mc.world, var12);
                        if (!id_8256(var15)) {
                            var6++;
                        }
                    }
                }
            }
        }

        AtomicBoolean var22 = new AtomicBoolean(false);
        BossBarHud var10 = mc.inGameHud.getBossBarHud();
        if (var10 != null) {
            Class<BossBarHud> var23 = BossBarHud.class;

            try {
                Field var24 = var23.getDeclaredField("byName");
                Map<UUID, ClientBossBar> var25 = (Map<UUID, ClientBossBar>)var24.get(var10);

                for (UUID var27 : var25.keySet()) {
                    ClientBossBar var16 = (ClientBossBar)var25.get(var27);
                    List<Text> var17 = var16.getName().getSiblings();
                    var17.stream().allMatch(x -> Cls_478.id_8264(var22, x));
                }
            } catch (Exception var20) {
            }
        }

        return var6 <= (var22.get() ? 3 : (mc.player.getInventory().selectedSlot == 0 ? 2 : 1));
    }

    private static boolean id_8264(AtomicBoolean var0, Text var1) {
        if (var1.getString().contains("룳ꈣꈃ룲ꈣꈅ")) {
            var0.set(true);
        }

        return true;
    }

    public static Vec3d id_8238(float var0, float var1) {
        float var2 = -var1 * 0.017453292F - 3.1415927F;
        float var3 = -var0 * 0.017453292F;
        float var4 = id_7419(var2);
        float var5 = id_8265(var2);
        float var6 = -MathHelper.cos(var3);
        float var7 = MathHelper.sin(var3);
        return new Vec3d(var5 * var6, var7, var4 * var6);
    }

    private static Vec3d id_8266(HitResult var0) {
        return var0.getPos();
    }

    private static boolean id_8267(Entity var0) {
        return !var0.isSpectator() && var0.canHit();
    }

    private static void id_8241() {
        Cls_834.id_0022();
    }

    private static Vec3d id_8252(ClientPlayerEntity var0) {
        return var0.getEyePos();
    }

    private static boolean id_8247() {
        return Cls_834.id_0021();
    }

    private static Vec3d id_8268(float var0, float var1) {
        return id_8238(var0, var1);
    }

    private static Box id_8269(Entity var0) {
        return var0.getBoundingBox();
    }

    private static Box id_8270(Box var0, Vec3d var1) {
        return var0.stretch(var1);
    }

    private static float id_8265(float var0) {
        return MathHelper.sin(var0);
    }

    private static double id_8259(Vec3d var0) {
        return var0.length();
    }

    private static void Cls_607() {
        Cls_834.id_0022();
    }

    private static String id_8261(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -926887347) + id_3594 ^ Integer.reverse(var2 + var5 * 870221835), 18) - id_8235);
        }

        return new String(var4);
    }

    private static float id_8240(Entity var0) {
        return var0.getTargetingMargin();
    }

    private static int id_8244(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public static boolean id_8271(double var0, float var2, float var3, Entity var4, Entity var5, boolean var6) {
        if (var5 != null && var4 != null && mc.world != null) {
            float var7 = mc.getRenderTickCounter().getTickDelta(false);
            Vec3d var8 = var4.getCameraPosVec(var7);
            Vec3d var9 = id_8236(var5.getBoundingBox());
            if (var6) {
                BlockHitResult var10 = id_7094(mc.world, new RaycastContext(var8, var9, ShapeType.COLLIDER, FluidHandling.NONE, var4));
                if (var10 != null && id_7288(var10) == Type.BLOCK) {
                    double var11 = id_8266(var10).squaredDistanceTo(var8);
                    double var13 = var9.squaredDistanceTo(var8);
                    if (var11 < var13) {
                        int var22 = 0;
                        if (Cls_834.id_0661() == 0) {
                            var22 = 0 ^ 24432;
                        }

                        return var22 != 0;
                    }
                }
            }

            Vec3d var17 = id_8268(var3, var2);
            Vec3d var18 = id_2511(var8, var17.multiply(var0));
            Box var12 = id_8270(id_8269(var4), id_2687(var17, var0)).expand(1.0);
            return id_8239(var4, var8, var18, var12, e -> Cls_478.id_8267((Entity)e), var0 * var0, var5);
        } else {
            return false;
        }
    }
}
