package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.client.util.SkinTextures.Model;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Capes", category = ModuleCategory.RENDER, desc = "Selects and smoothly animates player capes")
public class CapesModule extends ModuleBase {
    private static Identifier clientTexture = Identifier.of("moondlc", "capes/client");
    private static final Map<String, Identifier> IDENTIFIER_MAP = new java.util.HashMap<>();
    private static CapesModule instance;
    private final ModeSetting cape = new ModeSetting(this, "Cape");
    private final MultiSelectSetting targets = new MultiSelectSetting(this, "Targets");
    private final MultiSelectOption self = new MultiSelectOption(this.targets, "Self").select();
    private final MultiSelectOption friends = new MultiSelectOption(this.targets, "Friends");
    private final MultiSelectOption enemies = new MultiSelectOption(this.targets, "Enemies");
    private final BooleanSetting elytra = new BooleanSetting(this, "Elytra").defaultValue(false);
    private final BooleanSetting waveCape = new BooleanSetting(this, "Wave Cape").defaultValue(true);
    private final SliderSetting waveStrength = new SliderSetting(this, "Wave Strength", this::id_10531)
        .min(0.0F)
        .max(6.0F)
        .step(0.1F)
        .defaultValue(2.2F);
    private final SliderSetting waveSpeed = new SliderSetting(this, "Wave Speed", this::id_9506)
        .min(0.5F)
        .max(4.0F)
        .step(0.1F)
        .defaultValue(1.8F);
    private final SliderSetting waveSmoothness = new SliderSetting(this, "Wave Smoothness", this::id_10534)
        .min(3.0F)
        .max(20.0F)
        .step(0.5F)
        .defaultValue(11.0F);
    private final Map<Integer, CapePhysics> capePhysicsMap = new HashMap<>();
    private NativeImageBackedTexture nativeImageBackedTexture;
    private static final int id_10535 = 1369772023;
    private static final int id_9614 = 801273334;

    public CapesModule() {
        instance = this;
        new ModeOption(this.cape, "Client").select();
        new ModeOption(this.cape, "Vanilla");

        for (String name : IDENTIFIER_MAP.keySet()) {
            new ModeOption(this.cape, name);
        }
    }

    @Override
    public void onDisable() {
        if (this.nativeImageBackedTexture != null) {
            if (mc.getTextureManager() != null) {
                mc.getTextureManager().destroyTexture(clientTexture);
            }
        }

        this.nativeImageBackedTexture = null;
        this.capePhysicsMap.clear();
    }

    public boolean id_7282(PlayerEntityRenderState state) {
        return this.isEnabled()
            && this.waveCape.isEnabled()
            && state != null
            && !state.invisible
            && state.capeVisible
            && state.skinTextures != null
            && state.skinTextures.capeTexture() != null
            && this.capePhysicsMap.containsKey(state.id);
    }

    public boolean id_7030(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, PlayerEntityRenderState state) {
        return CapeRenderer.id_2900(this, matrices, vertexConsumers, light, state);
    }

    public SkinTextures computeSkinTextures(SkinTextures returnValue, GameProfile gameProfile) {
        if (this.isEnabled() && returnValue != null && gameProfile != null && this.isFriend(gameProfile)) {
            Identifier capeTexture;
            if (this.cape.isSelected("Vanilla")) {
                capeTexture = returnValue.capeTexture();
            } else if (this.cape.isSelected("Client")) {
                capeTexture = this.getIdentifier();
            } else {
                capeTexture = (Identifier)IDENTIFIER_MAP.get(this.cape.getSelected().getName());
            }

            if (capeTexture == null) {
                return returnValue;
            }

            Identifier identifier = this.elytra.isEnabled()
                ? capeTexture
                : (
                    returnValue.elytraTexture() != null
                        ? returnValue.elytraTexture()
                        : Identifier.ofVanilla("textures/entity/equipment/wings/elytra.png")
                );
            return new SkinTextures(returnValue.texture(), returnValue.textureUrl(), capeTexture, identifier, returnValue.model(), returnValue.secure());
        } else {
            return returnValue;
        }
    }

    private boolean id_9506() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.waveCape.isEnabled();
    }

    public CapePhysics computeCapePhysics(int id) {
        return (CapePhysics)this.capePhysicsMap.get(id);
    }

    public void id_1018(AbstractClientPlayerEntity player, PlayerEntityRenderState state, float value) {
        if (this.isEnabled()
            && this.waveCape.isEnabled()
            && player != null
            && state != null
            && state.skinTextures != null
            && state.skinTextures.capeTexture() != null
            && this.isFriend(player.getGameProfile())) {
            long now = System.nanoTime();
            CapePhysics capePhysics = this.capePhysicsMap.computeIfAbsent(state.id, var3x -> CapesModule.createCapePhysics(player, now, var3x));
            capePhysics.id_9140(value, now);
            capePhysics.id_9141(player, this.waveStrength.getValue(), this.waveSpeed.getValue(), this.waveSmoothness.getValue());
            if (this.capePhysicsMap.size() > 256) {
                this.capePhysicsMap.entrySet().removeIf(entry -> CapesModule.id_10550(now, entry));
            }
        } else {
            if (state != null) {
                this.capePhysicsMap.remove(state.id);
            }
        }
    }

    private boolean id_10534() {
        return !this.waveCape.isEnabled();
    }

    private boolean id_10531() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.waveCape.isEnabled();
        }
    }

    public static CapesModule getInstance() {
        return instance;
    }

    private static boolean id_10550(long now, Entry entry) {
        return now - ((CapePhysics)entry.getValue()).lastTime > 15000000000L;
    }

    private boolean isFriend(GameProfile gameProfile) {
        boolean var2 = mc.uuidEquals(gameProfile.getId());
        String name = gameProfile.getName();
        boolean var4 = name != null && Moondlc.getInstance().getFriendManager().isFriend(name);
        boolean var5 = !var2 && !var4;
        return var2 && this.self.isSelected() || var4 && this.friends.isSelected() || var5 && this.enemies.isSelected();
    }

    private Identifier getIdentifier() {
        if (this.nativeImageBackedTexture != null) {
            return clientTexture;
        }

        try (InputStream resourceAsStream = CapesModule.class.getResourceAsStream("/assets/moondlc/textures/m0vy/2p/2pud0th4inazv.png")) {
            if (resourceAsStream == null) {
                Moondlc.LOGGER
                    .error(
                        "Client cape texture is missing from mod resources"
                    );
                return null;
            } else {
                NativeImage image = computeNativeImage(resourceAsStream);
                this.nativeImageBackedTexture = new NativeImageBackedTexture(image);
                mc.getTextureManager().registerTexture(clientTexture, this.nativeImageBackedTexture);
                return clientTexture;
            }
        } catch (Exception exception) {
            Moondlc.LOGGER.error("Failed to load client cape texture", exception);
            return null;
        }
    }

    private static CapePhysics createCapePhysics(AbstractClientPlayerEntity player, long now, Integer var3x) {
        return new CapePhysics(player.age, now);
    }

    private static NativeImage computeNativeImage(InputStream stream) {
        try {
            return NativeImage.read(stream);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }
}
