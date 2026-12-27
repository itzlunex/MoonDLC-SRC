package us.m0vy.moondlc.m0vyguard;

public interface EventListener<T extends Event> {
    default int getPriority() {
        return 0;
    }

    void onEvent(T event);
}
