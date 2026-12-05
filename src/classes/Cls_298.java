package us.m0vy.moondlc.m0vyguard;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import us.movy.moondlc.mixin.accessors.NativeImageAccessor;

public class Cls_298 {
    private static Logger id_5549;
    private static List<Cls_298> id_5550 = new java.util.concurrent.CopyOnWriteArrayList<>();
    private final Map<class_2960, Cls_756> id_5551 = new HashMap<>();
    private final List<Cls_671> id_5552 = new ArrayList<>();
    private class_2960 id_5553;
    private boolean id_1244 = false;
    private final int id_5554;
    private final int id_5555;
    private static final int gzjrcm37ao = -2015516943;
    private static final int bh5j9xxyo6 = 775435338;

    private Cls_298(int var1, int var2) {
        this.id_5554 = var1;
        this.id_5555 = var2;
    }



    public static Cls_298 id_5556(int var0, int var1) {
        for (Cls_298 var3 : id_5550) {
            if (var3.id_5554 == var0 && var3.id_5555 == var1 && !var3.id_5557()) {
                return var3;
            }
        }

        Cls_298 var4 = new Cls_298(var0, var1);
        id_5550.add(var4);
        return var4;
    }

    public void id_5558(class_2960 var1) {
        try {
            InputStream var2 = null;

            try {
                class_3300 var3 = class_310.method_1551() != null ? class_310.method_1551().method_1478() : null;
                if (var3 != null) {
                    Optional var4 = var3.method_14486(var1);
                    if (var4.isPresent()) {
                        var2 = ((class_3298)var4.get()).method_14482();
                    }
                }
            } catch (Throwable var16) {
            }

            if (var2 == null) {
                String var20 = "assets/" + var1.method_12836() + "/" + var1.method_12832();
                var2 = Cls_298.class.getClassLoader().getResourceAsStream(var20);
                if (var2 == null) {
                    var2 = Cls_298.class.getResourceAsStream("/" + var20);
                }

                if (var2 == null
                    && Thread.currentThread().getContextClassLoader()
                        != null) {
                    var2 = Thread.currentThread().getContextClassLoader().getResourceAsStream(var20);
                }
            }

            if (var2 == null) {
                throw new RuntimeException("File not found: " + var1);
            }

            Cls_828 var21 = null;
            ArrayList<class_1011> var22 = new ArrayList<>();

            try (
                InputStream var5 = var2;
                ZipInputStream var6 = new ZipInputStream(var5);
            ) {
                TreeMap<String, byte[]> var7 = new TreeMap<>();

                ZipEntry var8;
                while ((var8 = var6.getNextEntry()) != null) {
                    String var9 = var8.getName();
                    if ("meta.json".equals(var9)) {
                        ByteArrayOutputStream var24 = new ByteArrayOutputStream();
                        byte[] var26 = new byte[1024];

                        int var28;
                        while ((var28 = var6.read(var26)) > 0) {
                            var24.write(var26, 0, var28);
                        }

                        String var13 = var24.toString(StandardCharsets.UTF_8);
                        var21 = Cls_828.id_1741(var13);
                    } else if (var9.startsWith("frames/") && var9.endsWith(".png")) {
                        ByteArrayOutputStream var10 = new ByteArrayOutputStream();
                        byte[] var11 = new byte[1024];

                        int var12;
                        while ((var12 = var6.read(var11)) > 0) {
                            var10.write(var11, 0, var12);
                        }

                        var7.put(var9, var10.toByteArray());
                    }

                    var6.closeEntry();
                }

                for (byte[] var25 : var7.values()) {
                    class_1011 var27 = class_1011.method_4309(new ByteArrayInputStream(var25));
                    var22.add(var27);
                }
            }

            if (var21 == null) {
                throw new RuntimeException("meta.json not found in " + var1);
            }

            if (var22.isEmpty()) {
                throw new RuntimeException("SpeedModule frames for animation " + var1);
            }

            if (((class_1011)var22.get(0)).method_4307() == this.id_5554 && ((class_1011)var22.get(0)).method_4323() == this.id_5555) {
                this.id_5559(var1, var21, var22);
            } else {
                throw new RuntimeException(
                    String.format(
                        "Frame size of animation %s (%dx%d) does not match the size of this atlas (%dx%d)",
                        var1,
                        ((class_1011)var22.get(0)).method_4307(),
                        ((class_1011)var22.get(0)).method_4323(),
                        this.id_5554,
                        this.id_5555
                    )
                );
            }
        } catch (Exception var19) {
            throw new RuntimeException("Error loading animation from " + var1, var19);
        }
    }

    public void id_5560() {
        if (this.id_1244) {
            id_5549.warn("Atlas is already built!");
        } else if (this.id_5552.isEmpty()) {
            id_5549.warn("SpeedModule frames to build atlas!");
        } else {
            int var1 = this.id_5552.size();
            int var2 = (int)Math.ceil(Math.sqrt(var1));
            int var3 = (int)Math.ceil((double)var1 / var2);
            int var4 = var2 * this.id_5554;
            int var5 = var3 * this.id_5555;
            class_1011 var6 = new class_1011(var4, var5, false);

            for (int var7 = 0; var7 < var4; var7++) {
                for (int var8 = 0; var8 < var5; var8++) {
                    ((NativeImageAccessor)(Object)var6).invokeSetColor(var7, var8, 0);
                }
            }

            for (int var20 = 0; var20 < var1; var20++) {
                int var22 = var20 % var2;
                int var9 = var20 / var2;
                int var10 = var22 * this.id_5554;
                int var11 = var9 * this.id_5555;
                class_1011 var12 = ((Cls_671)this.id_5552.get(var20)).id_5561;

                for (int var13 = 0; var13 < this.id_5554; var13++) {
                    for (int var14 = 0; var14 < this.id_5555; var14++) {
                        ((NativeImageAccessor)(Object)var6).invokeSetColor(var10 + var13, var11 + var14, ((NativeImageAccessor)(Object)var12).invokeGetColor(var13, var14));
                    }
                }
            }

            this.id_5553 = class_2960.method_60655("moondlc", "global_animation_atlas_" + this.id_5554 + "x" + this.id_5555);
            class_1043 var21 = new class_1043(var6);
            class_310.method_1551().method_1531().method_4616(this.id_5553, var21);

            for (Cls_756 var24 : this.id_5551.values()) {
                var24.id_5562 = this.id_5553;
                ArrayList var25 = new ArrayList();

                for (int var26 = 0; var26 < var24.id_5563; var26++) {
                    int var27 = var24.id_1596 + var26;
                    int var28 = var27 % var2;
                    int var29 = var27 / var2;
                    float var15 = (float)var28 / var2;
                    float var16 = (float)var29 / var3;
                    float var17 = (float)(var28 + 1) / var2;
                    float var18 = (float)(var29 + 1) / var3;
                    Cls_397 var19 = new Cls_397(this.id_5553, var15, var16, var17, var18, this.id_5554, this.id_5555);
                    var25.add(var19);
                }

                var24.id_5564 = var25;
            }

            this.id_1244 = true;
            id_5549.info("Atlas {}x{} built with {} animations and {} frames", new Object[]{this.id_5554, this.id_5555, this.id_5551.size(), var1});
        }
    }

    public void id_5559(class_2960 var1, Cls_828 var2, List<class_1011> var3) {
        if (this.id_1244) {
            throw new RuntimeException("Atlas is already built! Register animations before calling buildAtlas()");
        }

        if (var3.isEmpty()) {
            id_5549.warn("Empty animation: {}", var1);
        } else {
            for (class_1011 var5 : var3) {
                if (var5.method_4307() != this.id_5554 || var5.method_4323() != this.id_5555) {
                    throw new RuntimeException(
                        String.format(
                            "Frame size of animation %s (%dx%d) does not match the size of this atlas (%dx%d)",
                            var1,
                            var5.method_4307(),
                            var5.method_4323(),
                            this.id_5554,
                            this.id_5555
                        )
                    );
                }
            }

            int var6 = this.id_5552.size();

            for (int var7 = 0; var7 < var3.size(); var7++) {
                this.id_5552.add(new Cls_671(var1, var7, (class_1011)var3.get(var7)));
            }

            Cls_756 var8 = new Cls_756(var1, var2, var6, var3.size(), null);
            this.id_5551.put(var1, var8);
            id_5549.info("Registered animation {} with {} frames in atlas {}x{}", new Object[]{var1, var3.size(), this.id_5554, this.id_5555});
        }
    }

    public boolean id_5557() {
        return this.id_1244;
    }

    private static CallSite auhepkph1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ gzjrcm37ao ^ var1.hashCode()) + var5 + bh5j9xxyo6 + var8 ^ gzjrcm37ao, 3) + bh5j9xxyo6
                );
            }

            String[] var9 = x365snth4s(new String(var7));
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

    public static Cls_756 id_5565(class_2960 var0) {
        for (Cls_298 var2 : id_5550) {
            Cls_756 var3 = (Cls_756)var2.id_5551.get(var0);
            if (var3 != null) {
                return var3;
            }
        }

        return null;
    }

    public class_2960 id_5566() {
        return this.id_5553;
    }

    private static String[] x365snth4s(String var0) {
        return var0.split("\u0007\u001b", -1);
    }

    public void id_5567() {
        if (this.id_5553 != null) {
            class_310.method_1551().method_1531().method_4615(this.id_5553);
        }

        for (Cls_671 var2 : this.id_5552) {
            try {
                var2.id_5561.close();
            } catch (Exception var4) {
            }
        }

        this.id_5551.clear();
        this.id_5552.clear();
        this.id_1244 = false;
    }

    public static void id_5568() {
        for (Cls_298 var1 : id_5550) {
            var1.id_5567();
        }

        id_5550.clear();
    }
}
