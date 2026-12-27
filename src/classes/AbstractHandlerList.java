package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.function.Consumer;

public abstract class AbstractHandlerList implements HandlerSource, HandlerRegistry, HandlerInvoker {
    private final ConcurrentSkipListSet set = new ConcurrentSkipListSet();
    private volatile PrioritizedHandler[] prioritizedHandlers = new PrioritizedHandler[0];
    private volatile boolean sorted = true;

    @Override
    public void dispatch(Object object) {
        for (PrioritizedHandler prioritizedHandler : getPrioritizedHandlers(this)) {
            prioritizedHandler.getHandler().accept(object);
        }
    }

    @Override
    public PrioritizedHandler[] getPrioritizedHandlers() {
        PrioritizedHandler[] prioritizedHandlers = null;

        if (this.sorted) {
            this.prioritizedHandlers = (PrioritizedHandler[])this.set.toArray(new PrioritizedHandler[0]);
            this.sorted = false;
        }

        prioritizedHandlers = this.prioritizedHandlers;
        return prioritizedHandlers;
    }

    public HandlerSubscription computeHandlerSubscription(PrioritizedHandler prioritizedHandler) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.set.add(prioritizedHandler);
        this.sorted = true;
        return new HandlerSubscription(() -> this.id_2268(prioritizedHandler));
    }

    public void updateSorted(PrioritizedHandler prioritizedHandler) {
        if (this.set.remove(prioritizedHandler)) {
            this.sorted = true;
        }
    }

    private void id_2268(PrioritizedHandler prioritizedHandler) {
        this.updateSorted(prioritizedHandler);
    }

    private static PrioritizedHandler[] getPrioritizedHandlers(AbstractHandlerList abstractHandlerList) {
        return abstractHandlerList.getPrioritizedHandlers();
    }
}
