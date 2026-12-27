package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.MinecraftClient;

public class AutoTrapTickListener implements EventListener<TickEvent> {
    public final AutoTrapModule autoTrapModule;

    public AutoTrapTickListener(AutoTrapModule autoTrapModule) {
        this.autoTrapModule = autoTrapModule;
    }

    @Override
    public int getPriority() {
        return 100;
    }

    public void onEvent(TickEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        this.autoTrapModule.id_4616 = false;
        if (client.player != null && client.world != null) {
            long time = client.world.getTime();
            if (time < this.autoTrapModule.time) {
                this.autoTrapModule.time = 0L;
            }

            if (!((float)(time - this.autoTrapModule.time) < this.autoTrapModule.delayPerAction.getValue())) {
                if (!AutoWebModule.isReplaceable()) {
                    PlayerEntity entity = this.autoTrapModule.getPlayer();
                    if (entity != null) {
                        this.autoTrapModule.id_4616 = this.autoTrapModule.id_10038(entity);
                    }
                }
            }
        }
    }
}
