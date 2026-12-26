package us.movy.moondlc;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import us.m0vy.moondlc.m0vyguard.Cls_021;
import us.m0vy.moondlc.m0vyguard.Cls_024;
import us.m0vy.moondlc.m0vyguard.Cls_097;
import us.m0vy.moondlc.m0vyguard.Cls_563;
import us.m0vy.moondlc.m0vyguard.Cls_657;
import us.m0vy.moondlc.m0vyguard.Cls_721;
import us.m0vy.moondlc.m0vyguard.Cls_832;
import us.m0vy.moondlc.m0vyguard.CustomFogModule;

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

                CustomFogModule customFog = CustomFogModule.getInstance();
                if (customFog != null && customFog.id_0007() && Cls_097.id_1955 != null) {
                    float blurStrength = customFog.id_7446().id_0175();
                    if (blurStrength > 0.0F) {
                        float fogStart = customFog.id_7447().id_2246();
                        float fogEnd = Math.max(fogStart + 1.0F, customFog.id_7447().id_2250());
                        float blurOffset = customFog.id_7444().id_0175();
                        float blurStart = Math.max(0.0F, fogStart + blurOffset);
                        float blurEnd = Math.max(blurStart + 1.0F, fogEnd + blurOffset);
                        float strength = Math.min(1.0F, blurStrength / 10.0F);
                        int iterations = Math.max(1, Math.min(8, Math.round(blurStrength)));
                        float kawaseOffset = Math.max(1.0F, blurStrength * 0.5F);
                        boolean skipSky = customFog.Cls_761().id_0179();
                        Cls_097.id_1955.id_4031(blurStart, blurEnd, strength, iterations, kawaseOffset, 0.0F, skipSky);
                    }
                }
            }
        });
    }
}
