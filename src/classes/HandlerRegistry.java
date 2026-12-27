package us.m0vy.moondlc.m0vyguard;

public interface HandlerRegistry<T> {
    HandlerSubscription computeHandlerSubscription(PrioritizedHandler<T> prioritizedHandler);

    void updateSorted(PrioritizedHandler<T> prioritizedHandler);
}
