package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Cls_329 extends Cls_211 {
    public final List<Cls_375> id_5880;
    private boolean id_5881 = false;
    private boolean NightVisionModule = false;
    private final Cls_323 id_5882 = new Cls_323(250L, Cls_086.id_1740);
    private static final int o33mlc02wkfe = 1653653585;
    private static final int wd5dp15yn = -1684708461;

    public Cls_329(String var1) {
        super(var1);
        this.id_5880 = new ArrayList();
    }

    public Cls_329(String var1, Cls_375... var2) {
        super(var1);
        this.id_5880 = new ArrayList<>(Arrays.asList(var2));
    }



    public List id_3406() {
        return this.id_5880.stream().filter(Cls_375::Cls_128).collect(Collectors.toList());
    }

    private static CallSite rw56ok1bmoo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ o33mlc02wkfe ^ var1.hashCode()) + var5 + wd5dp15yn + var8 ^ o33mlc02wkfe, 17) + wd5dp15yn
                );
            }

            String[] var9 = tjiu77ypb(new String(var7));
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

    public void id_5883(boolean var1) {
        this.NightVisionModule = var1;
    }

    public void id_5884(boolean var1) {
        this.id_5881 = var1;
    }

    public boolean id_5885() {
        return this.NightVisionModule;
    }

    @Override
    public void id_1210(JsonObject var1) {
        StringBuilder var2 = new StringBuilder();
        int var3 = 0;

        for (Cls_375 var5 : this.id_3175()) {
            if (this.id_4546(var5.getName()).Cls_128()) {
                var2.append(var5.getName()).append("\n");
            }

            var3++;
        }

        var1.addProperty(this.getName(), var2.toString());
    }

    private static boolean id_5886(String var0, Cls_375 var1) {
        return var1.getName().equalsIgnoreCase(var0);
    }

    public List id_5887() {
        return this.id_5880.stream().filter(Cls_375::Cls_128).map(Cls_375::getName).collect(Collectors.toList());
    }

    private static Cls_375 id_5888(String var0) {
        return new Cls_375(var0, true);
    }

    public static Cls_329 id_5889(String var0, List<String> var1) {
        Cls_375[] var2 = var1.stream().map(Cls_329::id_5888).toArray(Cls_329::id_5890);
        return new Cls_329(var0, var2);
    }

    public Cls_323 id_5891() {
        return this.id_5882;
    }

    public boolean id_5892(int var1) {
        if (var1 >= this.id_3175().size()) {
            return false;
        }

        Cls_375 var2 = this.id_5893(var1);
        return var2 != null && var2.Cls_128();
    }

    public boolean id_5894() {
        return this.id_5881;
    }

    private static Cls_375[] id_5890(int var0) {
        return new Cls_375[var0];
    }

    private static void id_5895(Cls_375 var0) {
        var0.id_5896(false);
    }

    private static String[] tjiu77ypb(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public void id_1218(JsonObject var1) {
        this.id_3175().forEach(Cls_329::id_5895);
        String[] var2 = var1.get(String.valueOf(this.id_2748)).getAsString().split("\n");
        String[] var3 = var2;
        int var4 = var2.length;

        for (int var5 = 0; var5 < var4; var5++) {
            String var6 = var3[var5];
            Cls_375 var7 = this.id_4546(var6);
            if (var7 != null) {
                this.id_4546(var6).id_5896(true);
            }
        }
    }

    public Cls_375 id_5893(int var1) {
        return (Cls_375)this.id_5880.get(var1);
    }

    public List<Cls_375> id_3175() {
        return this.id_5880;
    }

    public boolean id_5897(String var1) {
        Cls_375 var2 = this.id_4546(var1);
        return var2 != null && var2.Cls_128();
    }

    public Cls_375 id_4546(String var1) {
        return this.id_5880.stream().filter(x -> Cls_329.id_5886(var1, x)).findFirst().orElse(null);
    }
}
