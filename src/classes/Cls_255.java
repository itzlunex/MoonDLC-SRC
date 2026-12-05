package us.m0vy.moondlc.m0vyguard;

public interface Cls_255<T extends Cls_395> {
    default int getPriority() {
        return 0;
    }

    void onEvent(T var1);
}
