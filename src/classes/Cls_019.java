package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

public class Cls_019 extends Cls_241 {
    private final List<Cls_658> Cls_709 = new ArrayList<>();
    private List<Cls_658> id_0513 = new ArrayList<>();
    private boolean id_0514;
    private int id_0515;
    private boolean id_0516 = false;
    private static final int y0d4y47u = 1232132782;
    private static final int ae1r08bl = 1472341217;

    public Cls_019(Cls_570 var1, String var2, String var3) {
        super(var1, var2);
    }

    public Cls_019(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_019(Cls_570 var1, String var2, String var3, BooleanSupplier var4) {
        super(var1, var2, var4);
    }

    public Cls_019(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }



    @Override
    public void id_0470(JsonElement var1) {
        this.id_0513.clear();
        if (var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            if (var2.has("order")) {
                JsonArray var3 = var2.getAsJsonArray("order");
                ArrayList<Cls_658> var4 = new ArrayList<>();

                for (JsonElement var6 : var3) {
                    String var7 = var6.getAsString();
                    this.Cls_709.stream().filter(c -> id_0517(var7, c)).findFirst().ifPresent(var4::add);
                }

                for (Cls_658 var17 : this.Cls_709) {
                    if (!var4.contains(var17)) {
                        var4.add(var17);
                    }
                }

                this.Cls_709.clear();
                this.Cls_709.addAll(var4);
            }

            if (var2.has("selected")) {
                for (JsonElement var13 : var2.getAsJsonArray("selected")) {
                    String var16 = var13.getAsString();
                    this.Cls_709.stream().filter(c -> id_0518(var16, c)).findFirst().ifPresent(this.id_0513::add);
                }
            }
        } else if (var1.isJsonArray()) {
            for (JsonElement var11 : var1.getAsJsonArray()) {
                String var14 = var11.getAsString();
                this.Cls_709.stream().filter(c -> id_0519(var14, c)).findFirst().ifPresent(this.id_0513::add);
            }
        }

        for (Cls_658 var12 : this.Cls_709) {
            if (var12.id_0520() && !this.id_0513.contains(var12)) {
                this.id_0513.add(var12);
            }
        }

        if (this.id_0513.size() < this.id_0515) {
            this.Cls_709.stream().filter(this::id_0521).limit(this.id_0515 - this.id_0513.size()).forEach(this.id_0513::add);
        }
    }

    @Override
    public JsonElement Cls_455() {
        JsonObject var1 = new JsonObject();
        JsonArray var2 = new JsonArray();

        for (Cls_658 var4 : this.id_0513) {
            var2.add(new JsonPrimitive(var4.getName()));
        }

        var1.add("selected", var2);
        JsonArray var6 = new JsonArray();

        for (Cls_658 var5 : this.Cls_709) {
            var6.add(new JsonPrimitive(var5.getName()));
        }

        var1.add("order", var6);
        return var1;
    }

    public Cls_019 id_0522(int var1) {
        this.id_0515 = Math.max(0, var1);
        return this;
    }

    private static boolean id_0517(String var0, Cls_658 var1) {
        return var1.getName().equalsIgnoreCase(var0);
    }

    public void id_0523(boolean var1) {
        this.id_0514 = var1;
    }

    public boolean id_0524(String var1) {
        for (Cls_658 var3 : this.Cls_709) {
            if (var3.getName().equals(var1) && var3.id_0525()) {
                return true;
            }
        }

        return false;
    }

    public void id_0526(Cls_658 var1) {
        if (!this.id_0513.contains(var1)) {
            this.id_0513.add(var1);
        }
    }

    public boolean id_0527() {
        return this.id_0516;
    }

    private static CallSite w4tcqiqpqnjyn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ y0d4y47u ^ var1.hashCode()) + var5 + ae1r08bl + var8 ^ y0d4y47u, 19) + ae1r08bl);
            }

            String[] var9 = pyqxlmav9mr8pv(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] pyqxlmav9mr8pv(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_019 id_0528(boolean var1) {
        this.id_0516 = var1;
        return this;
    }

    public Cls_019 id_0529() {
        this.id_0514 = true;
        return this;
    }

    public void id_0530(Cls_658 var1) {
        this.Cls_709.add(var1);
    }

    public boolean Cls_382() {
        return this.id_0514;
    }

    private static boolean id_0519(String var0, Cls_658 var1) {
        return var1.getName().equalsIgnoreCase(var0);
    }

    public int id_0531() {
        return this.id_0515;
    }

    private static boolean id_0518(String var0, Cls_658 var1) {
        return var1.getName().equalsIgnoreCase(var0);
    }

    public void id_0532(List var1) {
        this.id_0513 = var1;
    }

    public List<Cls_658> id_0533() {
        return this.Cls_709;
    }

    public void id_0534(int var1) {
        this.id_0515 = var1;
    }

    public List id_0535() {
        return this.id_0513;
    }

    private boolean id_0521(Cls_658 var1) {
        return !this.id_0513.contains(var1);
    }
}
