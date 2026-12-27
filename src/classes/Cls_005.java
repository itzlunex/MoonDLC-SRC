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

public abstract class Cls_005 extends Cls_427 implements Cls_595 {
    protected static final long id_0044 = 1000000000L;
    private final String id_0045;
    private final id_0046 id_0047;
    private int id_0048;
    private boolean id_0049;
    private boolean id_0050;
    private final String NoPushModule;
    private boolean id_0051;
    private static final int id_0052 = 582794302;
    private static final int Cls_381 = 1337105895;

    public String getName() {
        return this.id_0045;
    }

    public Cls_005() {
        id_0057 var1 = this.getClass().getAnnotation(id_0057.class);
        if (var1 == null) {
            try {
                throw new Exception("SpeedModule data for " + this.getClass().getName());
            } catch (Exception var3) {
                throw new RuntimeException(var3);
            }
        } else {
            this.id_0045 = id_0058(var1.name());
            this.id_0047 = id_0059(var1.name(), var1.category());
            this.id_0048 = var1.bind();
            this.NoPushModule = id_0060(var1.desc());
        }
    }

    protected Hand id_0061() {
        return Hand.MAIN_HAND;
    }

    protected GameOptions id_0062() {
        MinecraftClient var1 = this.id_0063();
        return var1 != null ? var1.options : null;
    }

    public void id_0066(PlayerEntity var1, World var2, Hand var3, Entity var4, EntityHitResult var5) {
    }

    public void id_0069() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_0071(!this.id_0050, false);
    }

    public void id_0072(boolean var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (!this.id_0049) {
            return;
        }

        this.id_0111((boolean)(this.id_0050 ^ var1), false);
    }

    protected void id_0075(Hand var1) {
        MinecraftClient var2 = this.id_0063();
        if (var2 != null && var2.player != null && var2.interactionManager != null) {
            var2.interactionManager.interactItem(var2.player, var1);
        }
    }

    public boolean id_0077() {
        return this.id_0050;
    }

    private boolean id_0078() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_0050 ^ (this.id_0102() && Cls_119.id_0080(this.id_0048));
        }
    }

    public void id_0082() {
    }

    protected ClientWorld id_0083() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            MinecraftClient var1 = this.id_0063();
            return var1 != null ? var1.world : null;
        }
    }

    public void id_0084(WorldRenderContext var1) {
    }

    public void id_0087(id_0088 var1) {
    }

    public int id_0089() {
        return this.id_0048;
    }

    protected boolean id_0090() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        MinecraftClient var1 = this.id_0063();
        return var1 == null || var1.player == null || var1.world == null;
    }

    public String id_0091() {
        return Cls_722.id_0138(this);
    }

    public void id_0093(int var1) {
        this.id_0048 = var1;
    }

    protected PlayerEntity id_0094() {
        MinecraftClient var1 = this.id_0063();
        return var1 != null ? var1.player : null;
    }

    public void id_0095(WorldRenderContext var1) {
    }

    private static String id_0060(String var0) {
        if (var0 == null) {
            return var0;
        }

        if (var0.length() < 2) {
            return var0;
        }

        if (var0.charAt(0) != 8291) {
            return var0;
        }

        int var1 = var0.charAt(1) - (57856);
        if (var1 >= 0 && var1 <= (255)) {
            int var2 = var0.length() - 2;
            if ((var2 & 1) != 0) {
                return var0;
            }

            int var3 = var2 >> 1;
            char[] var4 = new char[var3];

            for (int var5 = 0; var5 < var3; var5++) {
                int var6 = 2 + (var5 << 1);
                int var7 = var0.charAt(var6) - (57344);
                int var8 = var0.charAt(var6 + 1) - (57600);
                int var9 = (var7 & (255)) << 8 | var8 & (255);
                int var10 = (var1 * (131) ^ var5 * (17) ^ 24301)
                    & (65535);
                var4[var5] = (char)(var9 ^ var10);
            }

            return new String(var4);
        } else {
            return var0;
        }
    }

    public boolean id_0096() {
        return this.id_0049;
    }

    protected boolean id_0097(LivingEntity var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return var1 instanceof PlayerEntity var2 && this.id_0148(var2);
    }

    public boolean id_0100() {
        return this.id_0051;
    }

    public boolean id_0102() {
        return this.id_0048 != -999;
    }

    public String id_0103() {
        return this.NoPushModule;
    }

    public String id_0104() {
        return this.NoPushModule;
    }

    public void id_0105(boolean var1) {
        this.id_0049 = var1;
        boolean var2 = var1 ? this.id_0078() : this.id_0050;
        this.id_0111(var2, false);
    }

    public void id_0071(boolean var1, boolean var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_0050 = var1;
        boolean var3 = this.id_0049 ? this.id_0078() : var1;
        this.id_0111(var3, (boolean)var2);
    }

    public void id_0112(boolean var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_0071(var1, false);
    }

    private void id_0111(boolean var1, boolean var2) {
        if (this.id_0051 != var1) {
            this.id_0051 = var1;
            if (this.id_0051) {
                this.id_0082();
                if (this.id_0051) {
                    this.id_0114();
                }
            } else {
                this.id_0115();
                this.id_0068();
            }

            if (this.id_0051 == var1) {
                if (!var2 && !"ClickGui".equalsIgnoreCase(this.getName())) {
                    ToggleSoundsModule.id_0116(var1);
                    if (Moondlc.getInstance().getNotificationManager() != null) {
                        Moondlc.getInstance().getNotificationManager().id_0118(var1 ? Cls_754.id_0119 : Cls_754.id_0120, this.getName(), var1 ? "Enabled" : "Disabled");
                    }
                }
            }
        }
    }

    public void id_0115() {
    }

    public void id_0122(WorldRenderContext var1) {
    }

    public void id_0123(WorldRenderContext var1) {
    }

    public ActionResult id_0124(PlayerEntity var1, World var2, Hand var3, Entity var4, EntityHitResult var5) {
        return ActionResult.PASS;
    }

    public void Cls_061(WorldRenderContext var1) {
    }

    public void id_0125(id_0126 var1) {
    }

    protected ClientWorld id_0127() {
        MinecraftClient var1 = this.id_0063();
        return var1 != null ? var1.world : null;
    }

    public ActionResult id_0128(PlayerEntity var1, World var2, Hand var3, BlockHitResult var4) {
        return ActionResult.PASS;
    }

    protected id_0129 id_0130() {
        return null;
    }

    protected PlayerInventory id_0131() {
        ClientPlayerEntity var1 = this.id_0132();
        return var1 != null ? var1.getInventory() : null;
    }

    protected boolean id_0133() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0090();
        }
    }

    protected MinecraftClient id_0063() {
        return Cls_595.id_0065();
    }

    protected ClientPlayerEntity id_0132() {
        MinecraftClient var1 = this.id_0063();
        return var1 != null ? var1.player : null;
    }

    public void Cls_572(id_0135 var1) {
    }

    protected Screen id_0136() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        MinecraftClient var1 = this.id_0063();
        return var1 != null ? var1.currentScreen : null;
    }

    private static id_0046 id_0059(String var0, id_0046 var1) {
        String var2 = id_0060(var0);
        int var3 = var2.indexOf(0);
        if (var3 >= 0) {
            int var4 = var2.length() - 1;
            return var3 < var4 ? id_0046.valueOf(var2.substring(var3 + 1)) : var1;
        } else {
            return var1;
        }
    }

    private static String id_0058(String var0) {
        String var1 = id_0060(var0);
        int var2 = var1.indexOf(0);
        return var2 >= 0 ? var1.substring(0, var2) : var1;
    }

    protected ClientPlayNetworkHandler id_0140() {
        MinecraftClient var1 = this.id_0063();
        return var1 != null ? var1.getNetworkHandler() : null;
    }

    protected void id_0141(String var1) {
    }

    protected ClientPlayerInteractionManager Cls_152() {
        MinecraftClient var1 = this.id_0063();
        return var1 != null ? var1.interactionManager : null;
    }

    public id_0046 id_0145() {
        return this.id_0047;
    }

    protected boolean id_0148(PlayerEntity var1) {
        return var1 != null && Cls_277.id_0149().id_0150(var1.getName().getString());
    }

    @Override
    public abstract void id_0114();
}
