package us.m0vy.moondlc.m0vyguard;

public class HandlerList extends AbstractHandlerList {
    private boolean id_9029 = false;

    protected Object id_9121() {
        return this;
    }

    public void id_9594(boolean var1) {
        this.id_9029 = var1;
    }

    public boolean id_9595() {
        return this.id_9029;
    }

    public boolean id_3018(Object object) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_9029 = false;
        this.dispatch(object);
        return this.id_9029;
    }

    public boolean id_9596() {
        this.id_9029 = false;
        this.dispatch(this.id_9121());
        boolean var4 = this.id_9029;
        if (LauncherSession.getStateCode() == 0) {
            var4 = !var4;
        }

        return var4;
    }
}
