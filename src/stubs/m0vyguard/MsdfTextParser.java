package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.text.Text;

public final class MsdfTextParser {
    private MsdfTextParser() {}

    public static List<MsdfTextSegment> computeMsdfTextSegments(Text text, int color) {
        return List.of(new MsdfTextSegment(text == null ? "" : text.getString(), color));
    }
}
