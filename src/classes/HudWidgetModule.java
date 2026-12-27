package us.m0vy.moondlc.m0vyguard;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.world.World;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.Moondlc;

public abstract class HudWidgetModule extends HudElementBase implements ClientHolder {
    protected static final long id_0044 = 1000000000L;
    private final String id_0045;
    private final HudWidgetCategory hudWidgetCategory;
    private int bind;
    private boolean id_0049;
    private boolean id_0050;
    private final String NoPushModule;
    private boolean enabled;
    private static final int id_0052 = 582794302;
    private static final int Cls_381 = 1337105895;

    public String getName() {
        return this.id_0045;
    }

    public HudWidgetModule() {
        HudWidgetInfo annotation = this.getClass().getAnnotation(HudWidgetInfo.class);
        if (annotation == null) {
            try {
                throw new Exception("No data for " + this.getClass().getName());
            } catch (Exception exception) {
                throw new RuntimeException(exception);
            }
        } else {
            this.id_0045 = id_0058(annotation.name());
            this.hudWidgetCategory = computeHudWidgetCategory(annotation.name(), annotation.category());
            this.bind = annotation.bind();
            this.NoPushModule = decodeText(annotation.desc());
        }
    }

    protected Hand getHand() {
        return Hand.MAIN_HAND;
    }

    protected GameOptions getGameOptions() {
        MinecraftClient client = this.id_0063();
        return client != null ? client.options : null;
    }

    public void id_0066(PlayerEntity player, World world, Hand hand, Entity entity, EntityHitResult entityHitResult) {
    }

    public void id_0069() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_0071(!this.id_0050, false);
    }

    public void id_0072(boolean var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (!this.id_0049) {
            return;
        }

        this.updateEnabled(this.id_0050 ^ var1, false);
    }

    protected void interactItem(Hand hand) {
        MinecraftClient client = this.id_0063();
        if (client != null && client.player != null && client.interactionManager != null) {
            client.interactionManager.interactItem(client.player, hand);
        }
    }

    public boolean id_0077() {
        return this.id_0050;
    }

    private boolean isPressed() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.id_0050 ^ (this.id_0102() && KeyNameUtil.isPressed(this.bind));
        }
    }

    public void id_0082() {
    }

    protected ClientWorld getWorld() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            MinecraftClient client = this.id_0063();
            return client != null ? client.world : null;
        }
    }

    public void id_0084(WorldRenderContext worldRenderContext) {
    }

    public void id_0087(id_0088 var1) {
    }

    public int getBind() {
        return this.bind;
    }

    protected boolean id_0090() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        MinecraftClient client = this.id_0063();
        return client == null || client.player == null || client.world == null;
    }

    public String id_0091() {
        return ConfigKeyUtil.id_0138(this);
    }

    public void setBind(int bind) {
        this.bind = bind;
    }

    protected PlayerEntity getPlayer() {
        MinecraftClient client = this.id_0063();
        return client != null ? client.player : null;
    }

    public void id_0095(WorldRenderContext worldRenderContext) {
    }

    private static String decodeText(String desc) {
        if (desc == null) {
            return desc;
        }

        if (desc.length() < 2) {
            return desc;
        }

        if (desc.charAt(0) != 8291) {
            return desc;
        }

        int var1 = desc.charAt(1) - 57856;
        if (var1 >= 0 && var1 <= 255) {
            int var2 = desc.length() - 2;
            if ((var2 & 1) != 0) {
                return desc;
            }

            int var3 = var2 >> 1;
            char[] chars = new char[var3];

            for (int i = 0; i < var3; i++) {
                int var6 = 2 + (i << 1);
                int var7 = desc.charAt(var6) - 57344;
                int var8 = desc.charAt(var6 + 1) - 57600;
                int var9 = (var7 & 255) << 8 | var8 & 255;
                int var10 = (var1 * 131 ^ i * 17 ^ 24301)
                    & 65535;
                chars[i] = (char)(var9 ^ var10);
            }

            return new String(chars);
        } else {
            return desc;
        }
    }

    public boolean id_0096() {
        return this.id_0049;
    }

    protected boolean id_0097(LivingEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return entity instanceof PlayerEntity player && this.id_0148(player);
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean id_0102() {
        return this.bind != -999;
    }

    public String id_0103() {
        return this.NoPushModule;
    }

    public String id_0104() {
        return this.NoPushModule;
    }

    public void id_0105(boolean var1) {
        this.id_0049 = var1;
        boolean enabled = var1 ? this.isPressed() : this.id_0050;
        this.updateEnabled(enabled, false);
    }

    public void id_0071(boolean var1, boolean var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.id_0050 = var1;
        boolean enabled = this.id_0049 ? this.isPressed() : var1;
        this.updateEnabled(enabled, var2);
    }

    public void id_0112(boolean var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_0071(var1, false);
    }

    private void updateEnabled(boolean enabled, boolean var2) {
        if (this.enabled != enabled) {
            this.enabled = enabled;
            if (this.enabled) {
                this.id_0082();
                if (this.enabled) {
                    this.id_0114();
                }
            } else {
                this.id_0115();
                this.id_0068();
            }

            if (this.enabled == enabled) {
                if (!var2 && !"ClickGui".equalsIgnoreCase(this.getName())) {
                    ToggleSoundsModule.playToggleSound(enabled);
                    if (Moondlc.getInstance().getNotificationManager() != null) {
                        Moondlc.getInstance().getNotificationManager().addIslandNotification(enabled ? NotificationType.ENABLED : NotificationType.DISABLED, this.getName(), enabled ? "Enabled" : "Disabled");
                    }
                }
            }
        }
    }

    public void id_0115() {
    }

    public void id_0122(WorldRenderContext worldRenderContext) {
    }

    public void id_0123(WorldRenderContext worldRenderContext) {
    }

    public ActionResult computeActionResult(PlayerEntity player, World world, Hand hand, Entity entity, EntityHitResult entityHitResult) {
        return ActionResult.PASS;
    }

    public void Cls_061(WorldRenderContext worldRenderContext) {
    }

    public void id_0125(id_0126 var1) {
    }

    protected ClientWorld id_0127() {
        MinecraftClient client = this.id_0063();
        return client != null ? client.world : null;
    }

    public ActionResult computeActionResult(PlayerEntity player, World world, Hand hand, BlockHitResult blockHitResult) {
        return ActionResult.PASS;
    }

    protected id_0129 id_0130() {
        return null;
    }

    protected PlayerInventory getPlayerInventory() {
        ClientPlayerEntity player = this.id_0132();
        return player != null ? player.getInventory() : null;
    }

    protected boolean id_0133() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.id_0090();
        }
    }

    protected MinecraftClient id_0063() {
        return ClientHolder.getClient();
    }

    protected ClientPlayerEntity id_0132() {
        MinecraftClient client = this.id_0063();
        return client != null ? client.player : null;
    }

    public void Cls_572(id_0135 var1) {
    }

    protected Screen getScreen() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        MinecraftClient client = this.id_0063();
        return client != null ? client.currentScreen : null;
    }

    private static HudWidgetCategory computeHudWidgetCategory(String name, HudWidgetCategory category) {
        String text = decodeText(name);
        int var3 = text.indexOf(0);
        if (var3 >= 0) {
            int var4 = text.length() - 1;
            return var3 < var4 ? HudWidgetCategory.valueOf(text.substring(var3 + 1)) : category;
        } else {
            return category;
        }
    }

    private static String id_0058(String name) {
        String text = decodeText(name);
        int var2 = text.indexOf(0);
        return var2 >= 0 ? text.substring(0, var2) : text;
    }

    protected ClientPlayNetworkHandler getClientPlayNetworkHandler() {
        MinecraftClient client = this.id_0063();
        return client != null ? client.getNetworkHandler() : null;
    }

    protected void id_0141(String text) {
    }

    protected ClientPlayerInteractionManager getClientPlayerInteractionManager() {
        MinecraftClient client = this.id_0063();
        return client != null ? client.interactionManager : null;
    }

    public HudWidgetCategory getHudWidgetCategory() {
        return this.hudWidgetCategory;
    }

    protected boolean id_0148(PlayerEntity player) {
        return player != null && FriendStorage.getInstance().contains(player.getName().getString());
    }

    @Override
    public abstract void id_0114();
}
