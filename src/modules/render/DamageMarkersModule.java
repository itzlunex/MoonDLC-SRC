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

@ModuleInfo(name = "DamageMarkers", category = ModuleCategory.RENDER, desc = "Shows dealt damage in 3D")
public class DamageMarkersModule extends ModuleBase {
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.5F)
        .max(2.5F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final SliderSetting lifeTime = new SliderSetting(this, "Life Time")
        .min(300.0F)
        .max(2500.0F)
        .step(100.0F)
        .defaultValue(1000.0F);
    private final BooleanSetting selfDamage = new BooleanSetting(this, "Self Damage").defaultValue(true);
    private final BooleanSetting friendHits = new BooleanSetting(this, "Friend Hits").defaultValue(true);
    private final ModeSetting color = new ModeSetting(this, "Color");
    private final ModeOption damage = new ModeOption(this.color, "Damage").select();
    private final ModeOption custom = new ModeOption(this.color, "Custom");
    private final ColorSetting customColor = new ColorSetting(this, "Custom Color", this::id_9080).defaultColor(ClientColor.fromArgb(-48060));
    private final Map<Integer, Float> map = new HashMap<>();
    private final Map<Integer, Long> map2 = new HashMap<>();
    private final Map<Integer, Long> map3 = new HashMap<>();
    private final Map<Integer, Long> map4 = new HashMap<>();
    private final ArrayList<DamageMarker> damageMarkers = new ArrayList<>();
    private final EventListener<AttackEntityEvent> attackEntityListener = this::onAttackEntity;
    private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int id_9087 = 954039775;
    private static final int id_9088 = 1094303023;

    @Override
    public void onDisable() {
        this.reset();
    }

    private boolean id_9092(LivingEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (entity == mc.player) {
            return this.selfDamage.isEnabled();
        }

        Long map2 = (Long)this.map2.get(entity.getId());
        if (map2 != null && System.currentTimeMillis() - map2 <= 2500L) {
            return true;
        }

        Long map3 = (Long)this.map3.get(entity.getId());
        if (map3 != null && System.currentTimeMillis() - map3 <= 2500L) {
            return true;
        }

        LivingEntity attacker = entity.getAttacker();
        if (attacker == null) {
            attacker = entity.getPrimeAdversary();
        }

        if (attacker == mc.player) {
            return true;
        } else {
            return this.friendHits.isEnabled() && this.isFriend(attacker) ? true : this.friendHits.isEnabled() && this.id_7162(entity);
        }
    }

    private boolean id_9080() {
        return !this.custom.isSelected();
    }

    private boolean isFriend(Entity attacker) {
        return attacker instanceof PlayerEntity player && Moondlc.getInstance().getFriendManager().isFriend(player.getGameProfile().getName());
    }

    private boolean id_7162(LivingEntity entity) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        long now = System.currentTimeMillis();

        for (Entry<Integer, Long> entry : this.map4.entrySet()) {
            if (now - (Long)entry.getValue() <= 2500L) {
                Entity attacker = mc.world != null ? mc.world.getEntityById((int)((Integer)entry.getKey())) : null;
                if (this.isFriend(attacker) && attacker.squaredDistanceTo(entity) <= 16.0) {
                    return true;
                }
            }
        }

        return false;
    }

    private void onAttackEntity(AttackEntityEvent event) {
        if (event.getTarget() instanceof LivingEntity entity && entity != mc.player) {
            this.map2.put(entity.getId(), System.currentTimeMillis());
        }
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null) {
            long now = System.currentTimeMillis();
            this.map2.entrySet().removeIf(var -> id_9099(now, var));
            this.map3.entrySet().removeIf(var -> id_9100(now, var));
            this.map4.entrySet().removeIf(var -> id_9101(now, var));

            for (Entity entity2 : mc.world.getEntities()) {
                if (entity2 instanceof LivingEntity entity
                    && !(entity2.squaredDistanceTo(mc.player) > 144.0)) {
                    int id = entity2.getId();
                    float health = entity.getHealth();
                    Float var9 = this.map.put(id, health);
                    if (var9 != null) {
                        float var10 = var9 - health;
                        if (!(var10 <= 0.0F) && this.id_9092(entity)) {
                            this.id_3569(entity, var10);
                        }
                    }
                }
            }

            this.damageMarkers.removeIf(var -> isRemoved(now, var));
        } else {
            this.reset();
        }
    }

    private void onRender2D(Render2DEvent event) {
        if (mc.player != null && mc.world != null && !this.damageMarkers.isEmpty()) {
            long now = System.currentTimeMillis();
            Iterator iterator = this.damageMarkers.iterator();

            while (iterator.hasNext()) {
                DamageMarker damageMarker = (DamageMarker)iterator.next();
                float var6 = MathHelper.clamp((float)(now - damageMarker.lastTime) / (float)damageMarker.lifeTime, 0.0F, 1.0F);
                if (var6 >= 1.0F) {
                    iterator.remove();
                } else {
                    Vec3d position = damageMarker.position.add(0.0, var6 * 0.55, 0.0);
                    Vector2f vector2f = ScreenProjector.computeVector2f(position);
                    if (vector2f.x != 3.4028235E38F
                        && vector2f.y != 3.4028235E38F) {
                        float var9 = 1.0F - var6;
                        float var10 = this.size.getValue() * (1.0F + (1.0F - var6) * 0.12F);
                        float size = 8.0F * var10;
                        Color color = this.computeColor(this.computeColor(damageMarker.id_9105), Math.round(255.0F * var9));
                        float width = Fonts.PRODUCT_SANS_BOLD.getWidth(damageMarker.plainString, size);
                        event.getContext().getMatrices().push();
                        event.getContext().getMatrices().translate(vector2f.x, vector2f.y, 0.0F);
                        Fonts.PRODUCT_SANS_BOLD.draw(event.getContext().getMatrices(), damageMarker.plainString, -width / 2.0F, 0.0F, size, color, 0.0F);
                        event.getContext().getMatrices().pop();
                    }
                }
            }
        }
    }

    private void onPacketReceive(PacketReceiveEvent event) {
        if (mc.player != null && mc.world != null) {
            if (event.getPacket() instanceof EntityDamageS2CPacket packet) {
                Entity attacker = packet.createDamageSource(mc.world).getAttacker();
                if (attacker == mc.player || this.isFriend(attacker) || packet.entityId() == mc.player.getId()) {
                    this.map3.put(packet.entityId(), System.currentTimeMillis());
                }
            } else {
                if (event.getPacket() instanceof EntityAnimationS2CPacket packet2 && (packet2.getAnimationId() == 0 || packet2.getAnimationId() == 3)) {
                    Entity entityById = mc.world.getEntityById(packet2.getEntityId());
                    if (this.isFriend(entityById)) {
                        this.map4.put(packet2.getEntityId(), System.currentTimeMillis());
                    }
                }
            }
        }
    }

    private void id_3569(LivingEntity entity, float var2) {
        double x = 0.0;
        double y = 0.0;
        double z = 0.0;

        if (!LauncherSession.isTampered()) {
            String plainString = BigDecimal.valueOf(var2).setScale(1, RoundingMode.HALF_UP).toPlainString();
            ThreadLocalRandom current = ThreadLocalRandom.current();
            x = entity.getX()
                + current.nextDouble(
                    -0.25, 0.25
                );
            y = entity.getBoundingBox().minY
                + entity.getHeight() * 0.62
                + current.nextDouble(
                    -0.05,
                    0.12
                );
            z = entity.getZ()
                + current.nextDouble(
                    -0.25,
                    0.25
                );
            this.damageMarkers.add(new DamageMarker(entity, plainString, var2, new Vec3d(x, y, z), System.currentTimeMillis(), Math.round(this.lifeTime.getValue())));
            return;
        }

        throw null;
    }

    private Color computeColor(float var1) {
        Color color = null;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (!this.custom.isSelected()) {
            if (!(var1 >= 5.0F)) {
                if (var1 >= 3.0F) {
                    color = new Color(-22016, true);
                } else if (!(var1 >= 1.0F)) {
                    color = new Color(-11141291, true);
                } else {
                    color = new Color(-171, true);
                }
            } else {
                color = new Color(-48060, true);
            }
        } else {
            color = new Color(this.customColor.getColor().toArgb(), true);
        }

        return color;
    }

    private Color computeColor(Color color, int value) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return new Color(color.getRed(), color.getGreen(), color.getBlue(), MathHelper.clamp(value, 0, 255));
        }
    }

    private static boolean id_9100(long now, Entry entry) {
        int var8 = now - (Long)entry.getValue() > 2500L ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var8 ^= 61087;
        }

        return var8 != 0;
    }

    private void reset() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.damageMarkers.clear();
        this.map.clear();
        this.map2.clear();
        this.map3.clear();
        this.map4.clear();
    }

    private static boolean id_9099(long now, Entry entry) {
        return now - (Long)entry.getValue() > 2500L;
    }

    private static boolean isRemoved(long now, DamageMarker damageMarker) {
        return now - damageMarker.lastTime >= damageMarker.lifeTime || damageMarker.entity.isRemoved();
    }

    private static boolean id_9101(long now, Entry entry) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return now - (Long)entry.getValue() > 2500L;
    }
}
