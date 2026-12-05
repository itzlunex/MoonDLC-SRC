package us.movy.moondlc;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import us.m0vy.moondlc.m0vyguard.Cls_021;
import us.m0vy.moondlc.m0vyguard.Cls_024;
import us.m0vy.moondlc.m0vyguard.Cls_563;
import us.m0vy.moondlc.m0vyguard.Cls_657;
import us.m0vy.moondlc.m0vyguard.Cls_721;
import us.m0vy.moondlc.m0vyguard.Cls_832;

public final class MoondlcClientHooks {
    private static volatile boolean initialized = false;
    private static volatile boolean ready = false;

    private MoondlcClientHooks() {}

    public static void init() {
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            if (!initialized) {
                initialized = true;
                try {
                    Moondlc.INSTANCE.initialize();
                    ready = true;
                } catch (Throwable t) {
                    Moondlc.id_0872.error("Failed to initialize Moondlc", t);
                }
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (ready && Moondlc.INSTANCE.getEventManager() != null) {
                Moondlc.INSTANCE.getEventManager().id_9397(new Cls_024());
                Moondlc.INSTANCE.getEventManager().id_9397(new Cls_832());
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (ready && Moondlc.INSTANCE.getEventManager() != null) {
                Cls_721 ctx = Cls_721.of(drawContext);
                float tickDelta = tickCounter.method_60637(true);
                Moondlc.INSTANCE.getEventManager().id_9397(new Cls_021(ctx, tickDelta));
                Moondlc.INSTANCE.getEventManager().id_9397(new Cls_563(ctx, tickDelta));
            }
        });

        WorldRenderEvents.LAST.register(context -> {
            if (ready && Moondlc.INSTANCE.getEventManager() != null) {
                Moondlc.INSTANCE.getEventManager().id_9397(
                    new Cls_657(
                        context.matrixStack(),
                        context.positionMatrix(),
                        context.projectionMatrix(),
                        context.camera(),
                        context.tickCounter().method_60637(true)
                    )
                );
            }
        });
    }
}
