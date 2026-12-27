package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import org.joml.Vector2f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "DamageMarkers", category = ModuleCategory.Cls_213, desc = "Shows dealt damage in 3D")
public class DamageMarkersModule extends ModuleBase {
    private final Cls_366 id_9077 = new Cls_366(this, "Size")
        .id_0154(0.5F)
        .id_0155(2.5F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_366 Cls_138 = new Cls_366(this, "Life Time")
        .id_0154(300.0F)
        .id_0155(2500.0F)
        .id_0156(100.0F)
        .id_0157(1000.0F);
    private final Cls_214 id_8421 = new Cls_214(this, "Self Damage").id_0305(true);
    private final Cls_214 id_9078 = new Cls_214(this, "Friend Hits").id_0305(true);
    private final Cls_575 id_7719 = new Cls_575(this, "Color");
    private final Cls_743 id_9079 = new Cls_743(this.id_7719, "Damage").id_1416();
    private final Cls_743 id_3379 = new Cls_743(this.id_7719, "Custom");
    private final Cls_208 id_8546 = new Cls_208(this, "Custom Color", this::id_9080).id_0303(Cls_349.id_1261(-48060));
    private final Map<Integer, Float> TimerModule = new HashMap<>();
    private final Map<Integer, Long> id_1334 = new HashMap<>();
    private final Map<Integer, Long> id_0334 = new HashMap<>();
    private final Map<Integer, Long> id_9081 = new HashMap<>();
    private final ArrayList<Cls_824> id_7598 = new ArrayList<>();
    private final Cls_255<Cls_048> id_9082 = this::id_9083;
    private final Cls_255<Cls_261> id_9084 = this::id_9085;
    private final Cls_255<Cls_024> NametagsModule = this::id_8411;
    private final Cls_255<Cls_021> id_2979 = this::id_9086;
    private static final int id_9087 = 954039775;
    private static final int id_9088 = 1094303023;

    @Override
    public void nc() {
        this.id_7014();
    }

    private static void id_3413() {
        Cls_834.id_0022();
    }

    private static String[] z97xgdnomyfqc(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Cls_769 id_4803(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static int id_9091(Color var0) {
        return var0.getRed();
    }

    private boolean id_9092(LivingEntity var1) {
        if (!Cls_834.id_0021()) {
            id_3413();
        }

        if (var1 == mc.player) {
            return this.id_8421.id_0179();
        }

        Long var2 = (Long)this.id_1334.get(var1.getId());
        if (var2 != null && System.currentTimeMillis() - var2 <= (2500L)) {
            return true;
        }

        Long var3 = (Long)this.id_0334.get(var1.getId());
        if (var3 != null && System.currentTimeMillis() - var3 <= (2500L)) {
            return true;
        }

        LivingEntity var4 = var1.getAttacker();
        if (var4 == null) {
            var4 = var1.getPrimeAdversary();
        }

        if (var4 == mc.player) {
            return true;
        } else {
            return this.id_9078.id_0179() && id_3543(this, var4) ? true : this.id_9078.id_0179() && id_9093(this, var1);
        }
    }

    private boolean id_9080() {
        return !this.id_3379.id_0328();
    }

    private boolean id_7206(Entity var1) {
        return var1 instanceof PlayerEntity var2 && id_9094(id_4803(Moondlc.getInstance()), id_9095(var2).getName());
    }

    private boolean id_7162(LivingEntity var1) {
        if (id_9096()) {
            throw null;
        }

        long var2 = System.currentTimeMillis();

        for (Entry<Integer, Long> var5 : this.id_9081.entrySet()) {
            if (var2 - (Long)var5.getValue() <= (2500L)) {
                Entity var6 = mc.world != null ? id_9097(mc.world, (Integer)var5.getKey()) : null;
                if (this.id_7206(var6) && var6.squaredDistanceTo(var1) <= 16.0) {
                    return true;
                }
            }
        }

        return false;
    }

    private void id_9083(Cls_048 var1) {
        if (var1.id_0453() instanceof LivingEntity var2 && var2 != mc.player) {
            this.id_1334.put(var2.getId(), System.currentTimeMillis());
        }
    }

    private void id_8411(Cls_024 var1) {
        if (mc.player != null && mc.world != null) {
            long var2 = System.currentTimeMillis();
            this.id_1334.entrySet().removeIf(var -> id_9099(var2, var));
            this.id_0334.entrySet().removeIf(var -> id_9100(var2, var));
            this.id_9081.entrySet().removeIf(var -> id_9101(var2, var));

            for (Entity var5 : mc.world.getEntities()) {
                if (var5 instanceof LivingEntity var6
                    && !(var5.squaredDistanceTo(mc.player) > 144.0)) {
                    int var7 = var5.getId();
                    float var8 = var6.getHealth();
                    Float var9 = this.TimerModule.put(var7, var8);
                    if (var9 != null) {
                        float var10 = var9 - var8;
                        if (!(var10 <= 0.0F) && this.id_9092(var6)) {
                            this.id_3569(var6, var10);
                        }
                    }
                }
            }

            this.id_7598.removeIf(var -> id_8015(var2, var));
        } else {
            this.id_7014();
        }
    }

    private void id_9086(Cls_021 var1) {
        if (mc.player != null && mc.world != null && !this.id_7598.isEmpty()) {
            long var2 = System.currentTimeMillis();
            Iterator var4 = this.id_7598.iterator();

            while (var4.hasNext()) {
                Cls_824 var5 = (Cls_824)var4.next();
                float var6 = MathHelper.clamp((float)(var2 - var5.id_9102) / (float)var5.id_0075, 0.0F, 1.0F);
                if (var6 >= 1.0F) {
                    var4.remove();
                } else {
                    Vec3d var7 = var5.id_9103.add(0.0, var6 * 0.55, 0.0);
                    Vector2f var8 = Cls_602.FlameHandsModule(var7);
                    if (var8.x != 3.4028235E38F
                        && var8.y != 3.4028235E38F) {
                        float var9 = 1.0F - var6;
                        float var10 = this.id_9077.id_0175() * (1.0F + (1.0F - var6) * 0.12F);
                        float var11 = 8.0F * var10;
                        Color var12 = this.id_7550(this.id_9104(var5.id_9105), Math.round(255.0F * var9));
                        float var13 = Cls_121.id_1879.id_1795(var5.id_9106, var11);
                        var1.id_0821().getMatrices().push();
                        var1.id_0821().getMatrices().translate(var8.x, var8.y, 0.0F);
                        Cls_121.id_1879.id_1789(var1.id_0821().getMatrices(), var5.id_9106, -var13 / 2.0F, 0.0F, var11, var12, 0.0F);
                        var1.id_0821().getMatrices().pop();
                    }
                }
            }
        }
    }

    private void id_9085(Cls_261 var1) {
        if (mc.player != null && mc.world != null) {
            if (var1.id_1704() instanceof EntityDamageS2CPacket var6) {
                Entity var9 = var6.createDamageSource(mc.world).getAttacker();
                if (var9 == mc.player || this.id_7206(var9) || var6.entityId() == mc.player.getId()) {
                    this.id_0334.put(var6.entityId(), System.currentTimeMillis());
                }
            } else {
                if (var1.id_1704() instanceof EntityAnimationS2CPacket var2 && (var2.getAnimationId() == 0 || var2.getAnimationId() == 3)) {
                    Entity var8 = mc.world.getEntityById(var2.getEntityId());
                    if (this.id_7206(var8)) {
                        this.id_9081.put(var2.getEntityId(), System.currentTimeMillis());
                    }
                }
            }
        }
    }

    private void id_3569(LivingEntity var1, float var2) {
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;

        if (!id_9107()) {
            String var3 = id_9108(BigDecimal.valueOf(var2), 1, RoundingMode.HALF_UP).toPlainString();
            ThreadLocalRandom var4 = ThreadLocalRandom.current();
            var5 = var1.getX()
                + var4.nextDouble(
                    -0.25, 0.25
                );
            var7 = id_9109(var1).minY
                + var1.getHeight() * 0.62
                + var4.nextDouble(
                    -0.05,
                    0.12
                );
            var9 = var1.getZ()
                + var4.nextDouble(
                    -0.25,
                    0.25
                );
            this.id_7598.add(new Cls_824(var1, var3, var2, new Vec3d(var5, var7, var9), System.currentTimeMillis(), Math.round(id_9110(this.Cls_138))));
            return;
        }

        throw null;
    }

    private Color id_9104(float var1) {
        Color var2 = null;

        if (!id_9111()) {
            Cls_834.id_0022();
        }

        if (!this.id_3379.id_0328()) {
            if (!(var1 >= 5.0F)) {
                if (var1 >= 3.0F) {
                    var2 = new Color(-22016, true);
                } else if (!(var1 >= 1.0F)) {
                    var2 = new Color(-11141291, true);
                } else {
                    var2 = new Color(-171, true);
                }
            } else {
                var2 = new Color(-48060, true);
            }
        } else {
            var2 = new Color(id_9112(this.id_8546).Cls_623(), true);
        }

        return var2;
    }

    private Color id_7550(Color var1, int var2) {
        if (!id_5537()) {
            id_5798();
            throw null;
        } else {
            return new Color(id_9091(var1), var1.getGreen(), var1.getBlue(), MathHelper.clamp(var2, 0, 255));
        }
    }

    private static void id_5798() {
        Cls_834.id_0022();
    }

    private static BigDecimal id_9108(BigDecimal var0, int var1, RoundingMode var2) {
        return var0.setScale(var1, var2);
    }

    private static Box id_9109(LivingEntity var0) {
        return var0.getBoundingBox();
    }

    private static boolean id_9111() {
        return Cls_834.id_0021();
    }

    private static boolean id_9100(long var0, Entry var2) {
        int var8 = var0 - (Long)var2.getValue() > (2500L) ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var8 ^= 61087;
        }

        return var8 != 0;
    }

    private static boolean id_9096() {
        return Cls_834.id_0025();
    }

    private static Entity id_9097(ClientWorld var0, int var1) {
        return var0.getEntityById(var1);
    }

    private static boolean id_5537() {
        return Cls_834.id_0021();
    }

    private static boolean id_9093(DamageMarkersModule var0, LivingEntity var1) {
        return var0.id_7162(var1);
    }

    private static GameProfile id_9095(PlayerEntity var0) {
        return var0.getGameProfile();
    }

    private static float id_9110(Cls_366 var0) {
        return var0.id_0175();
    }

    private static boolean id_3543(DamageMarkersModule var0, Entity var1) {
        return var0.id_7206(var1);
    }

    private static Cls_349 id_9112(Cls_208 var0) {
        return var0.id_0337();
    }

    private void id_7014() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_7598.clear();
        this.TimerModule.clear();
        this.id_1334.clear();
        this.id_0334.clear();
        this.id_9081.clear();
    }

    private static boolean id_9099(long var0, Entry var2) {
        return var0 - (Long)var2.getValue() > (2500L);
    }

    private static boolean id_8015(long var0, Cls_824 var2) {
        return var0 - var2.id_9102 >= var2.id_0075 || var2.JumpEffectModule.isRemoved();
    }

    private static boolean id_9101(long var0, Entry var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return var0 - (Long)var2.getValue() > (2500L);
    }

    private static String id_9114(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1281647318) + var5 ^ id_9087, 25) ^ var2 + id_9088);
        }

        return new String(var4);
    }

    private static boolean id_9094(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static boolean id_9107() {
        return Cls_834.id_0025();
    }
}
