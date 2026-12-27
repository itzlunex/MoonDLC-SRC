package us.m0vy.moondlc.m0vyguard;

public class SearchBarSelection {
    public final boolean id_0273;
    public int cursorPosition;
    public int cursorPosition2;

    public SearchBarSelection(boolean var1, int cursorPosition, int cursorPosition2) {
        this.id_0273 = var1;
        this.cursorPosition = cursorPosition;
        this.cursorPosition2 = cursorPosition2;
    }

    public int getEnd() {
        return Math.max(this.cursorPosition2, this.cursorPosition);
    }

    public int getStart() {
        return Math.min(this.cursorPosition2, this.cursorPosition);
    }
}
