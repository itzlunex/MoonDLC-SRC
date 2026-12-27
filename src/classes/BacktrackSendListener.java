package us.m0vy.moondlc.m0vyguard;

public class BacktrackSendListener implements EventListener<PacketSendEvent> {
    public final BacktrackModule backtrackModule;

    public BacktrackSendListener(BacktrackModule backtrackModule) {
        this.backtrackModule = backtrackModule;
    }

    @Override
    public int getPriority() {
        return 100;
    }

    public void onEvent(PacketSendEvent event) {
        this.backtrackModule.checkVersionChange();
        if (this.backtrackModule.version.isSelected(this.backtrackModule.newValue)) {
            this.backtrackModule.id_4352(event);
        } else {
            this.backtrackModule.id_4318(event);
        }
    }
}
