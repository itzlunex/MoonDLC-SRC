package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_305 {
    private static Cls_305 INSTANCE = new Cls_305();
    private boolean id_5659 = false;
    private Cls_349 id_5660 = new Cls_349(228.0F, 96.0F, 255.0F, 255.0F);
    private Cls_349 id_5661 = new Cls_349(99.0F, 255.0F, 123.0F, 255.0F);
    private boolean id_0241 = true;
    private Cls_703 id_5662 = Cls_703.id_5663;
    private float id_2740 = 150.0F;
    private float id_5664 = 400.0F;
    private boolean id_0256 = false;
    private float id_5665 = 85.0F;
    public static Cls_349[] id_5666 = new Cls_349[0];
    private static final int hgs0hd7a48 = -1390518751;
    private static final int qu1no5tf1i = -1914637339;

    public Cls_305() {
        this.id_5667();
    }



    public void id_5668(Cls_703 var1) {
        this.id_5662 = var1;
        this.id_4754();
    }

    public static Cls_305 id_3012() {
        return INSTANCE;
    }

    private static String[] cqoyt53b8(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite sx6uui96q(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ hgs0hd7a48 ^ var1.hashCode()) + var5 + qu1no5tf1i + var8 ^ hgs0hd7a48, 28) + qu1no5tf1i
                );
            }

            String[] var9 = cqoyt53b8(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public void id_5669(boolean var1) {
        this.id_0256 = var1;
        this.id_4754();
    }

    public void id_5667() {
        try {
            File var1 = new File(Cls_096.id_0220, "theme_settings.json");
            if (!var1.exists()) {
                return;
            }

            try (FileReader var2 = new FileReader(var1)) {
                JsonObject var3 = JsonParser.parseReader(var2).getAsJsonObject();
                if (var3.has("darkMode")) {
                    this.id_5659 = var3.get("darkMode").getAsBoolean();
                }

                if (var3.has("transparent")) {
                    this.id_0256 = var3.get("transparent").getAsBoolean();
                }

                if (var3.has("bgOpacity")) {
                    this.id_5665 = var3.get("bgOpacity").getAsFloat();
                }

                if (var3.has("primaryAccent")) {
                    this.id_5660 = Cls_349.id_2386(var3.get("primaryAccent").getAsString());
                }

                if (var3.has("secondaryAccent")) {
                    this.id_5661 = Cls_349.id_2386(var3.get("secondaryAccent").getAsString());
                }

                if (var3.has("animGradient")) {
                    this.id_0241 = var3.get("animGradient").getAsBoolean();
                }

                if (var3.has("animType")) {
                    String var4 = var3.get("animType").getAsString();
                    if (var4.equalsIgnoreCase("FLAME")) {
                        var4 = "FADE";
                    }

                    this.id_5662 = Cls_703.valueOf(var4);
                }

                if (var3.has("sidebarSpeedMs")) {
                    this.id_2740 = var3.get("sidebarSpeedMs").getAsFloat();
                }

                if (var3.has("animSpeedMs")) {
                    this.id_5664 = var3.get("animSpeedMs").getAsFloat();
                }
            }
        } catch (Exception var7) {
        }
    }

    public Cls_349 id_5670() {
        return this.id_3014(0.0F);
    }

    public void id_2372(boolean var1) {
        this.id_0241 = var1;
        this.id_4754();
    }

    public boolean id_2023() {
        return this.id_0256;
    }

    public void id_5521(float var1) {
        this.id_2740 = Math.max(10.0F, Math.min(300.0F, var1));
        this.id_4754();
    }

    public void id_1827(float var1) {
        this.id_5665 = Math.max(0.0F, Math.min(100.0F, var1));
        this.id_4754();
    }

    public void id_5671(Cls_349 var1) {
        this.id_5661 = var1;
        this.id_4754();
    }

    public void id_4754() {
        try {
            File var1 = new File(Cls_096.id_0220);
            if (!var1.exists()) {
                var1.mkdirs();
            }

            File var2 = new File(var1, "theme_settings.json");
            JsonObject var3 = new JsonObject();
            var3.addProperty("darkMode", this.id_5659);
            var3.addProperty("transparent", this.id_0256);
            var3.addProperty("bgOpacity", this.id_5665);
            var3.addProperty("primaryAccent", this.id_5660.id_2385());
            var3.addProperty("secondaryAccent", this.id_5661.id_2385());
            var3.addProperty("animGradient", this.id_0241);
            var3.addProperty("animType", this.id_5662.name());
            var3.addProperty("sidebarSpeedMs", this.id_2740);
            var3.addProperty("animSpeedMs", this.id_5664);

            try (FileWriter var4 = new FileWriter(var2)) {
                var4.write(var3.toString());
            }
        } catch (Exception var9) {
        }
    }

    public Cls_349 id_4525() {
        return this.id_5661;
    }

    public float id_5672() {
        return this.id_2740;
    }

    public float id_5673() {
        return this.id_5665;
    }

    public float id_3553() {
        return this.id_5664;
    }

    public boolean id_3013() {
        return this.id_5659;
    }

    public Cls_703 id_3555() {
        return this.id_5662;
    }

    public void id_5674(Cls_349 var1) {
        this.id_5660 = var1;
        this.id_4754();
    }

    public Cls_349 id_3014(float var1) {
        if (!this.id_0241) {
            return this.id_5660;
        }

        double var2 = System.currentTimeMillis() / 800.0;
        double var4 = var1 * 0.008;
        float var6 = (float)Math.sin(var2 + var4) * 0.5F + 0.5F;
        return this.id_5660.id_0248(this.id_5661, var6);
    }

    public Cls_349 Cls_757() {
        return this.id_5660;
    }

    public boolean id_5675() {
        return this.id_0241;
    }

    public void id_5676(float var1) {
        this.id_5664 = Math.max(100.0F, Math.min(1000.0F, var1));
        this.id_4754();
    }

    public void id_5677(boolean var1) {
        this.id_5659 = var1;
        this.id_4754();
    }
}
