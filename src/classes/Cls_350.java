package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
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
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public class Cls_350 extends Cls_241 {
    private final List<String> id_6216 = new ArrayList<>();
    private final List id_4472 = new ArrayList();
    private static final int ems573l7 = 284061631;
    private static final int clypib80y1e7 = -511594673;

    public Cls_350(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_350(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }



    @Override
    public void id_0470(JsonElement var1) {
        this.id_6216.clear();
        this.id_4472.clear();
        if (var1.isJsonArray()) {
            for (JsonElement var3 : var1.getAsJsonArray()) {
                String var4 = var3.getAsString();
                this.id_6216.add(var4);
                class_2248 var5 = (class_2248)class_7923.field_41175.method_63535(class_2960.method_60654(var4));
                if (var5 != null) {
                    this.id_4472.add(var5);
                }
            }
        }
    }

    @Override
    public JsonElement Cls_455() {
        JsonArray var1 = new JsonArray();

        for (String var3 : this.id_6216) {
            var1.add(new JsonPrimitive(var3));
        }

        return var1;
    }

    private static CallSite a89py0nztrt8(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ems573l7 ^ var1.hashCode()) + var5 + clypib80y1e7 + var8 ^ ems573l7, 18) + clypib80y1e7
                );
            }

            String[] var9 = qnflv0384(new String(var7));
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

    public Cls_350 id_3436(class_2248... var1) {
        for (class_2248 var5 : var1) {
            this.id_6217(var5);
        }

        return this;
    }

    private static String[] qnflv0384(String var0) {
        return var0.split("\u0001\u0019", -1);
    }

    public void id_6218(class_2248 var1) {
        String var2 = class_7923.field_41175.method_10221(var1).toString();
        this.id_6216.remove(var2);
        this.id_4472.remove(var1);
    }

    public List id_3488() {
        if (this.id_4472.isEmpty() && !this.id_6216.isEmpty()) {
            for (String var2 : this.id_6216) {
                class_2248 var3 = (class_2248)class_7923.field_41175.method_63535(class_2960.method_60654(var2));
                if (var3 != null && !this.id_4472.contains(var3)) {
                    this.id_4472.add(var3);
                }
            }
        }

        return this.id_4472;
    }

    public void id_6217(class_2248 var1) {
        String var2 = class_7923.field_41175.method_10221(var1).toString();
        if (!this.id_6216.contains(var2)) {
            this.id_6216.add(var2);
            this.id_4472.add(var1);
        }
    }

    public boolean id_5811(class_2248 var1) {
        String var2 = class_7923.field_41175.method_10221(var1).toString();
        return this.id_6216.contains(var2);
    }
}
