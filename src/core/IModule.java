package us.m0vy.moondlc.m0vyguard;

public interface IModule extends Cls_527, Cls_412, Cls_341, Cls_570 {
    String getName();

    default void Cls_368(boolean var1) {
        this.id_1384(var1, true);
    }

    void ncK();

    void id_2790();

    void Cls_149();

    void id_1384(boolean var1, boolean var2);

    boolean id_0007();

    default boolean id_1799() {
        return this.id_2791() != -1 && this.id_2791() != 0;
    }

    default int id_1407() {
        return this.id_2791();
    }

    default String id_0624() {
        String var1 = "modules.descriptions.%s".formatted(this.getName().toLowerCase().replace(" ", "_"));
        String var2 = Cls_681.id_1398(var1);
        if (!var1.equals(var2) && !var2.isBlank()) {
            return var2;
        }

        ModuleInfo var3 = this.id_2792();
        return var3 != null && !id_2793(var3.desc()).isBlank() ? id_2793(var3.desc()) : "SpeedModule description available";
    }

    ModuleInfo id_2792();

    boolean id_2794();

    int id_2791();

    Cls_740 id_2795();

    void id_0942(int var1);

    ModuleCategory id_2796();

    default boolean id_1408() {
        return false;
    }

    static String id_2793(String var0) {
        if (var0 == null) {
            return var0;
        }

        if (var0.length() < 2) {
            return var0;
        }

        if (var0.charAt(0) != 8291) {
            return var0;
        }

        int var1 = var0.charAt(1) - '\ue200';
        if (var1 >= 0 && var1 <= 255) {
            int var2 = var0.length() - 2;
            if ((var2 & 1) != 0) {
                return var0;
            }

            int var3 = var2 >> 1;
            char[] var4 = new char[var3];

            for (int var5 = 0; var5 < var3; var5++) {
                int var6 = 2 + (var5 << 1);
                int var7 = var0.charAt(var6) - '\ue000';
                int var8 = var0.charAt(var6 + 1) - '\ue100';
                int var9 = (var7 & 0xFF) << 8 | var8 & 0xFF;
                int var10 = (var1 * 131 ^ var5 * 17 ^ 24301) & 65535;
                var4[var5] = (char)(var9 ^ var10);
            }

            return new String(var4);
        } else {
            return var0;
        }
    }

    default void id_1381(boolean var1) {
    }
}
