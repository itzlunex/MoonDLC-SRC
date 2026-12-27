package us.m0vy.moondlc.m0vyguard;

public class BacktrackReceiveListener implements EventListener<PacketReceiveEvent> {
    public final BacktrackModule backtrackModule;

    public BacktrackReceiveListener(BacktrackModule backtrackModule) {
        this.backtrackModule = backtrackModule;
    }

    @Override
    public int getPriority() {
        return -100;
    }

    public void onEvent(PacketReceiveEvent event) {
        this.backtrackModule.checkVersionChange();
        if (this.backtrackModule.version.isSelected(this.backtrackModule.newValue)) {
            this.backtrackModule.Cls_172(event);
        } else {
            this.backtrackModule.id_4336(event);
        }
    }
}
