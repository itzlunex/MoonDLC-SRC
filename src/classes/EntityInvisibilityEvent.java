package us.m0vy.moondlc.m0vyguard;

public class EntityInvisibilityEvent extends Event {
    private int color;

    public EntityInvisibilityEvent(int color) {
        this.color = color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public int getColor() {
        return this.color;
    }
}
