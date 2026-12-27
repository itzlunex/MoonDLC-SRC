package us.m0vy.moondlc.m0vyguard;

import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.text.Text;

public final class Cls_379 {
    private final Cls_209 id_6473 = Cls_209.id_4223();
    private static final int id_6474 = -2019545937;
    private static final int id_6475 = 1928054873;

    public Cls_046 id_6478() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_6473.id_4192();
        return Cls_104.id_2195("neuro").WaypointsModule("Records, trains and plays the learned Aura rotation").id_0854("action", p -> id_2758((Cls_142)p))
            .id_0855(this::id_6483)
            .id_0839();
    }

    private void id_6483(Cls_041 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        String var2 = ((String)var1.arguments().getFirst()).toLowerCase(Locale.ROOT);
        String var4 = var2;
        byte var5 = -1;
        switch (var4.hashCode()) {
            case -934908847:
                if (var4.equals("record")) {
                    var5 = 0;
                }
                break;
            case -892481550:
                if (var4.equals("status")) {
                    var5 = 3;
                }
                break;
            case 3443508:
                if (var4.equals("play")) {
                    var5 = 4;
                }
                break;
            case 3540994:
                if (var4.equals("stop")) {
                    var5 = 1;
                }
                break;
            case 94746189:
                if (var4.equals("clear")) {
                    var5 = 2;
                }
        }
        String var3 = switch (var5) {
            case 0 -> this.id_6473.id_4215();
            case 1 -> this.id_6473.id_4227();
            case 2 -> this.id_6473.id_4207();
            case 3 -> this.id_6473.id_0005();
            case 4 -> this.id_6473.id_4229();
            default -> throw new IllegalArgumentException("Unsupported Neuro action: " + var2);
        };
        id_0847.id_0848(Text.of(var3));
    }

    private static void id_2758(Cls_142 var0) {
        if (!Cls_834.id_0025()) {
            var0.id_0831("record", "stop", "clear", "status", "play");
            return;
        }

        throw null;
    }
}
