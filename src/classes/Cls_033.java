package us.m0vy.moondlc.m0vyguard;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Cls_033 {
    private static final Cls_033 id_0911 = new Cls_033();
    private final Path id_0912 = Paths.get(Cls_096.id_0913, "last_skin");
    private final id_0914 Cls_594 = new id_0914();
    private static final int lhuq457haxo = -1322509373;
    private static final int je7t00ll6 = 472908510;



    public static Cls_033 id_0915() {
        return id_0911;
    }

    public String id_0916() {
        try {
            if (Files.exists(this.id_0912)) {
                String var1 = Files.readString(this.id_0912);
                boolean var2 = var1.isEmpty();
                if (!var2) {
                    Cls_667.id_0917 = true;
                }

                return var2 ? null : var1;
            }
        } catch (IOException var3) {
            var3.printStackTrace();
        }

        return null;
    }

    public void id_0918() {
        if (Cls_667.id_0917 && this.Cls_594.id_0919(2000L)) {
            Cls_667.id_0920 = Cls_667.id_0921(this.id_0916());
            this.Cls_594.id_0922();
        }
    }

    public void id_0923() {
        try {
            if (!Files.exists(this.id_0912.getParent())) {
                Files.createDirectories(this.id_0912.getParent());
            }

            if (!Files.exists(this.id_0912)) {
                Files.createFile(this.id_0912);
                Files.writeString(this.id_0912, "");
            }
        } catch (IOException var2) {
            var2.printStackTrace();
        }

        this.id_0916();
    }

    private static CallSite v8ebduknku(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ lhuq457haxo ^ var1.hashCode() ^ var5 + je7t00ll6 + var8 * -1367777927) + lhuq457haxo) ^ je7t00ll6
                );
            }

            String[] var9 = n981j5ch2mw9o(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public void id_0924(String var1) {
        try {
            if (var1 != null && !var1.trim().isEmpty()) {
                Files.writeString(this.id_0912, var1.trim());
            } else {
                Files.writeString(this.id_0912, "");
            }
        } catch (IOException var3) {
            var3.printStackTrace();
        }
    }

    private static String[] n981j5ch2mw9o(String var0) {
        return var0.split("\u0003\u0011", -1);
    }
}
