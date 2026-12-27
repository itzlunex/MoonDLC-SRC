package us.m0vy.moondlc.m0vyguard;

import dev.redstones.mediaplayerinfo.IMediaSession;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import us.movy.moondlc.Moondlc;

public class Cls_771 {
    public String id_6007;
    public String id_2834;
    public IMediaSession id_6003;

    public Cls_771() {
    }

    public class_1044 id_6006() {
        Cls_751 var1 = Moondlc.getInstance().getMusicTracker();
        if (var1 != null) {
            class_2960 var2 = var1.Cls_107();
            if (var2 != null) {
                return class_310.method_1551().method_1531().method_4619(var2);
            }
        }

        return null;
    }

    private static String[] zxs53o4agwfc(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
