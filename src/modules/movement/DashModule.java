package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "Dash", category = ModuleCategory.MOVEMENT, desc = "Charges a short timer dash while sneaking")
public final class DashModule extends ModuleBase {
    private static ClientColor color = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color2 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static volatile float id_3135;
    private int id_6760;
    private int id_6761;
    private int id_3308;
    private int id_0827;
    private int id_6762;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;

    @Override
    public void onEnable() {
        this.reset();
    }

    @Override
    public void onDisable() {
        this.reset();
    }

    private void onRender2D(Render2DEvent event) {
        this.drawRect(event);
    }

    private void id_6768() {
        this.id_6761 = this.id_6760;
        this.id_0827 = this.id_3308;
        if (mc.player != null && mc.world != null) {
            if (mc.player.isSneaking()) {
                if (this.id_6760 == 0) {
                    this.id_6762 = 3;
                }

                if (this.id_6760 < 20) {
                    this.id_6760++;
                }
            } else if (this.id_6760 > 0) {
                if (this.id_6760 < 20) {
                    float var1 = 1.0F - this.id_6762 / 3.0F;
                    this.id_3308 = Math.max(1, Math.round(20.0F * var1));
                }

                this.id_6760 = 0;
            }

            boolean var2 = this.id_6762 > 0 && mc.player.isSneaking();
            if (this.id_6762 > 0) {
                this.id_6762--;
            }

            if (this.id_3308 > 0) {
                this.id_3308--;
            }

            id_3135 = var2 ? 0.22222222F : (this.id_3308 > 0 ? 4.5F : 1.0F);
        } else {
            this.reset();
        }
    }

    private void drawRect(Render2DEvent event) {
        if (mc.player != null && !mc.options.hudHidden) {
            float delta = MathHelper.clamp(event.getTickDelta(), 0.0F, 1.0F);
            float var3 = MathHelper.lerp(delta, this.id_6761, this.id_6760);
            float var4 = MathHelper.lerp(delta, this.id_0827, this.id_3308);
            if (!(var3 <= 0.001F) || !(var4 <= 0.001F)) {
                ClientDrawContext context = event.getContext();
                float width = 70.0F;
                float height = 10.0F;
                float x = (mc.getWindow().getScaledWidth() - width) * 0.5F;
                float y = mc.getWindow().getScaledHeight() * 0.25F - height * 0.5F;
                float var10 = MathHelper.clamp(var3 / 20.0F, 0.0F, 1.0F);
                float var11 = MathHelper.clamp(var4 / 20.0F, 0.0F, 1.0F);
                context.drawRect(x, y, width * var10, height * 0.5F, color);
                context.drawRect(x, y + height * 0.5F, width * var11, height * 0.5F, color);
                context.drawRect(x - 1.0F, y - 1.0F, width + 2.0F, 1.0F, color2);
                context.drawRect(x - 1.0F, y + height, width + 2.0F, 1.0F, color2);
                context.drawRect(x - 1.0F, y, 1.0F, height, color2);
                context.drawRect(x + width, y, 1.0F, height, color2);
                context.drawRect(x, y + height * 0.5F - 0.5F, width, 1.0F, color2);
            }
        }
    }

    private void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_6760 = 0;
        this.id_6761 = 0;
        this.id_3308 = 0;
        this.id_0827 = 0;
        this.id_6762 = 0;
        id_3135 = 1.0F;
    }

    private void onTick(TickEvent event) {
        this.id_6768();
    }

    public static float id_6771() {
        return id_3135;
    }
}
