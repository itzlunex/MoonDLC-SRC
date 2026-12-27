package us.m0vy.moondlc.m0vyguard;

public final class StyledChar {
    private final char c;
    private final int color;

    public StyledChar(char c, int color) {
        this.c = c;
        this.color = color;
    }

    public char c() {
        return this.c;
    }

    public int color() {
        return this.color;
    }
}
