package us.m0vy.moondlc.m0vyguard;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import us.movy.moondlc.Moondlc;

public class Cls_060 {
    private static final Map Cls_290 = new java.util.HashMap();
    private final String id_1224;
    private final Path id_1225;
    private static final int vu1alfu = -120283802;
    private static final int ucr4dg55skdl = -933311259;

    public Cls_060(String var1, Path var2) {
        this.id_1224 = var1;
        this.id_1225 = var2;
    }



    public void id_1226() {
        Cls_067.id_0873().id_1227(this.id_1224);
    }

    public class_2960 id_1228() {
        String var1 = this.id_1229();
        if (var1 != null && !var1.trim().isEmpty()) {
            File var2 = new File(var1.trim().replace("\"", ""));
            if (var2.exists() && var2.isFile()) {
                String var3 = this.id_1224 + "_" + var2.lastModified() + "_" + var2.getAbsolutePath();
                if (Cls_290.containsKey(var3)) {
                    return (class_2960)Cls_290.get(var3);
                }

                try {
                    BufferedImage var4 = ImageIO.read(var2);
                    if (var4 != null) {
                        class_2960 var5 = Moondlc.id("config_img_" + Math.abs(var3.hashCode()));
                        class_310.method_1551().method_1531().method_4616(var5, new class_1043(Cls_120.id_1230(var4, true)));
                        Cls_290.put(var3, var5);
                        return var5;
                    }
                } catch (Exception var6) {
                }

                return null;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    public String id_1231() {
        return Cls_067.id_0873().id_1232(this.id_1224);
    }

    public String id_1233() {
        return this.id_1224;
    }

    public static void id_1234() {
        Cls_290.clear();
    }

    public List id_1235() {
        return Cls_067.id_0873().id_1236(this.id_1224);
    }

    public String id_1237() {
        long var1 = this.id_1238().exists() ? this.id_1238().lastModified() : System.currentTimeMillis();
        return new SimpleDateFormat("dd.MM.yyyy HH:mm").format(new Date(var1));
    }

    public void id_1239() {
        Cls_067.id_0873().id_1240(this.id_1224);
    }

    public void id_1241(String var1, List var2, String var3) {
        Cls_067.id_0873().Cls_331(this.id_1224, var1, var2, var3);
    }

    public void id_1242() {
        Cls_067.id_0873().id_0874(this.id_1224);
    }

    public File id_1238() {
        return this.id_1225.toFile();
    }

    public String id_1229() {
        return Cls_067.id_0873().id_1243(this.id_1224);
    }

    public void id_1244(List var1) {
        Cls_067.id_0873().id_1245(this.id_1224, var1);
    }

    public String id_1246() {
        return "ConfigFile{" + this.id_1224 + "}";
    }

    private static CallSite eu5ody4z43k(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ vu1alfu ^ var1.hashCode() ^ var5 + ucr4dg55skdl + var8 * 1595395567) + vu1alfu) ^ ucr4dg55skdl
                );
            }

            String[] var9 = uw9dygxtzjk(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] uw9dygxtzjk(String var0) {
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
