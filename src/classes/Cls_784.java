package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Files;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cls_784 {
    private static Cls_784 id_3613 = new Cls_784();
    private final File id_9527 = new File(Cls_096.id_0913 + "/widget_settings.json");
    private final Gson id_6528 = new GsonBuilder().setPrettyPrinting().create();
    private static final int qo4rs236d6rpg = -1873974878;
    private static final int c45cp6h1iru = 331605221;

    private Cls_784() {
    }



    public void id_1586() {
        if (this.id_9527.exists()) {
            try {
                String var1 = Files.readString(this.id_9527.toPath());
                Map var2 = (Map)this.id_6528.fromJson(var1, new com.google.gson.reflect.TypeToken<Map<String, Object>>() {}.getType());
                if (var2 == null) {
                    return;
                }

                for (Cls_541 var4 : Cls_353.id_6251().id_6252()) {
                    Map var5 = (Map)var2.get(var4.id_4984());
                    if (var5 != null) {
                        for (Cls_093 var7 : var4.Cls_066()) {
                            String var8 = (String)var5.get(var7.getName());
                            if (var8 != null) {
                                var7.id_1923(var8);
                            }
                        }
                    }
                }
            } catch (Exception var9) {
                var9.printStackTrace();
            }
        }
    }

    public void id_1925() {
        try {
            if (!this.id_9527.getParentFile().exists()) {
                this.id_9527.getParentFile().mkdirs();
            }

            LinkedHashMap var1 = new LinkedHashMap();

            for (Cls_541 var3 : Cls_353.id_6251().id_6252()) {
                if (!var3.Cls_066().isEmpty()) {
                    LinkedHashMap var4 = new LinkedHashMap();

                    for (Cls_093 var6 : var3.Cls_066()) {
                        var4.put(var6.getName(), var6.Cls_385());
                    }

                    var1.put(var3.id_4984(), var4);
                }
            }

            Files.writeString(this.id_9527.toPath(), this.id_6528.toJson(var1));
        } catch (IOException var7) {
            var7.printStackTrace();
        }
    }

    private static String[] f3ys9rng2(String var0) {
        return var0.split("\u0004\u0017", -1);
    }

    private static CallSite pij7z3gv3h(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ qo4rs236d6rpg ^ var1.hashCode() ^ var5 + c45cp6h1iru ^ var8 * 186672071 ^ qo4rs236d6rpg, 18)
                        ^ c45cp6h1iru
                );
            }

            String[] var9 = f3ys9rng2(new String(var7));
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

    public static Cls_784 id_0998() {
        return id_3613;
    }
}
