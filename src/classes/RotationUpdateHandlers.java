package us.m0vy.moondlc.m0vyguard;

public class RotationUpdateHandlers extends HandlerList {
    private static RotationUpdateHandlers rotationUpdateHandlers = new RotationUpdateHandlers();

    public static RotationUpdateHandlers getInstance() {
        return rotationUpdateHandlers;
    }
}
