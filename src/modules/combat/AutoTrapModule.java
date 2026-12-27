package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Auto Trap", category = ModuleCategory.COMBAT, desc = "Automatically places traps around targets")
public class AutoTrapModule extends AbstractTrapModule {
    private static AutoTrapModule autoTrapModule = new AutoTrapModule();
    public boolean id_4616 = false;
    private final EventListener<TickEvent> tickListener = new AutoTrapTickListener(this);

    private AutoTrapModule() {
    }

    @Override
    public void onDisable() {
        this.id_4616 = false;
        super.onDisable();
    }

    private float id_0974(float var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (LauncherSession.isTampered()) {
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

    private double id_4656(PlayerEntity entity2) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return 360.0;
        }

        Vec3d eyePos = client.player.getEyePos();
        double var4 = entity2.getX() - eyePos.x;
        double var6 = entity2.getY()
            + entity2.getBoundingBox().getLengthY() / 2.0
            - eyePos.y;
        double var8 = entity2.getZ() - eyePos.z;
        double var10 = Math.sqrt(var4 * var4 + var8 * var8);
        float var12 = (float)Math.toDegrees(Math.atan2(var8, var4)) - 90.0F;
        float var13 = (float)(-Math.toDegrees(Math.atan2(var6, var10)));
        float var14 = Math.abs(this.id_0974(client.player.getYaw() - var12));
        float var15 = Math.abs(client.player.getPitch() - var13);
        return Math.sqrt(var14 * var14 + var15 * var15);
    }

    private static boolean id_4665(AutoTrapModule autoTrapModule) {
        return autoTrapModule != null && autoTrapModule.isEnabled();
    }

    public boolean id_4669() {
        return this.isEnabled() && this.id_4616;
    }

    public static boolean id_4670() {
        return id_4665(autoTrapModule) && autoTrapModule.id_4616;
    }

    public static AutoTrapModule getInstance() {
        return autoTrapModule;
    }

    public PlayerEntity getPlayer() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.world != null) {
            AuraModule auraModule = AuraModule.getInstance();
            if (auraModule.isEnabled() && auraModule.getTarget() instanceof PlayerEntity entity && entity.isAlive() && !entity.isSpectator() && !AntiBotModule.isBot(entity)) {
                double var17 = client.player.squaredDistanceTo(entity);
                double var6 = this.range.getValue() + 1.0;
                if (var17 <= var6 * var6) {
                    return entity;
                }
            }

            PlayerEntity entity22 = null;
            double var18 = 180.0;
            double var19 = this.range.getValue() * this.range.getValue();

            for (PlayerEntity entity2 : client.world.getPlayers()) {
                if (entity2 != client.player
                    && entity2.isAlive()
                    && !entity2.isSpectator()
                    && !AntiBotModule.isBot(entity2)
                    && !Moondlc.getInstance().getFriendManager().isFriend(entity2.getName().getString())) {
                    double var10 = client.player.squaredDistanceTo(entity2);
                    if (var10 <= var19) {
                        double var12 = this.id_4656(entity2);
                        if (var12 < var18) {
                            var18 = var12;
                            entity22 = entity2;
                        }
                    }
                }
            }

            return entity22;
        } else {
            return null;
        }
    }
}
