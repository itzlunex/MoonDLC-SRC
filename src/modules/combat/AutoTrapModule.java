package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Auto Trap", category = ModuleCategory.id_2772, desc = "Automatically places traps around targets")
public class AutoTrapModule extends Cls_672 {
    private static AutoTrapModule id_0037 = new AutoTrapModule();
    public boolean id_4616 = false;
    private final Cls_255<Cls_024> id_4650 = new Cls_689(this);

    private AutoTrapModule() {
    }

    @Override
    public void nc() {
        this.id_4616 = false;
        super.nc();
    }

    private static String[] oetlmm0rwh5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private float id_0974(float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (id_4655()) {
            throw null;
        }

        var2 = var1 % 360.0F;
        if (var2 >= 180.0F) {
            var2 -= 360.0F;
        }

        if (var2 < -180.0F) {
            var2 += 360.0F;
        }

        var3 = var2;
        return var3;
    }

    private double id_4656(PlayerEntity var1) {
        MinecraftClient var2 = id_4657();
        if (var2.player == null) {
            return 360.0;
        }

        Vec3d var3 = id_4658(var2.player);
        double var4 = var1.getX() - var3.x;
        double var6 = var1.getY()
            + var1.getBoundingBox().getLengthY() / 2.0
            - var3.y;
        double var8 = var1.getZ() - var3.z;
        double var10 = Math.sqrt(var4 * var4 + var8 * var8);
        float var12 = (float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F;
        float var13 = (float)(-Math.toDegrees(Math.atan2(var6, var10)));
        float var14 = Math.abs(this.id_0974(id_4659(var2.player) - var12));
        float var15 = id_4660(var2.player.getPitch() - var13);
        return Math.sqrt(var14 * var14 + var15 * var15);
    }

    private static Text id_4661(PlayerEntity var0) {
        return var0.getName();
    }

    private static float id_4660(float var0) {
        return Math.abs(var0);
    }

    private static boolean id_4662(PlayerEntity var0) {
        return var0.isAlive();
    }

    private static boolean id_4663(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static boolean id_4665(AutoTrapModule var0) {
        return var0 != null && var0.id_0007();
    }

    private static Vec3d id_4658(ClientPlayerEntity var0) {
        return var0.getEyePos();
    }

    private static Cls_769 id_4666(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static double id_4667(AutoTrapModule var0, PlayerEntity var1) {
        return var0.id_4656(var1);
    }

    private static float id_4668(Cls_366 var0) {
        return var0.id_0175();
    }

    private static boolean id_4655() {
        return Cls_834.id_0025();
    }

    private static float id_4659(ClientPlayerEntity var0) {
        return var0.getYaw();
    }

    private static MinecraftClient id_4657() {
        return MinecraftClient.getInstance();
    }

    public boolean id_4669() {
        return this.id_0007() && this.id_4616;
    }

    public static boolean id_4670() {
        return id_4665(id_0037) && id_0037.id_4616;
    }

    public static AutoTrapModule id_4671() {
        return id_0037;
    }

    public PlayerEntity id_4672() {
        MinecraftClient var1 = MinecraftClient.getInstance();
        if (var1.player != null && var1.world != null) {
            AuraModule var2 = AuraModule.id_4217();
            if (var2.id_0007() && var2.id_4673() instanceof PlayerEntity var3 && id_4662(var3) && !var3.isSpectator() && !AntiBotModule.id_3137(var3)) {
                double var17 = var1.player.squaredDistanceTo(var3);
                double var6 = this.id_3431.id_0175() + 1.0;
                if (var17 <= var6 * var6) {
                    return var3;
                }
            }

            PlayerEntity var16 = null;
            double var18 = 180.0;
            double var19 = id_4668(this.id_3431) * this.id_3431.id_0175();

            for (PlayerEntity var9 : var1.world.getPlayers()) {
                if (var9 != var1.player
                    && var9.isAlive()
                    && !var9.isSpectator()
                    && !AntiBotModule.id_3137(var9)
                    && !id_4663(id_4666(Moondlc.getInstance()), id_4661(var9).getString())) {
                    double var10 = var1.player.squaredDistanceTo(var9);
                    if (var10 <= var19) {
                        double var12 = id_4667(this, var9);
                        if (var12 < var18) {
                            var18 = var12;
                            var16 = var9;
                        }
                    }
                }
            }

            return var16;
        } else {
            return null;
        }
    }
}
