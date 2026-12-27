package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.text.Text;

public final class MenuTextParser {
    private MenuTextParser() {}

    public static List<MenuTextSegment> computeMenuTextSegments(Text text, int color) {
        return List.of(new MenuTextSegment(text == null ? "" : text.getString(), color));
    }
}
