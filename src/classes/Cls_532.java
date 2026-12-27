package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public class Cls_532 {
    public final int id_8620;
    public final String id_0179;
    public final int id_8621;
    public final boolean id_8622;
    public final class_1799 id_7464;
    private static final int id_8623 = 1813414934;
    private static final int Cls_599 = 1714902037;

    public Cls_532(int var1, String var2, int var3, boolean var4, class_1799 var5) {
        this.id_8620 = var1;
        this.id_0179 = var2;
        this.id_8621 = var3;
        this.id_8622 = var4;
        this.id_7464 = var5;
    }

    private static Integer id_1982(int var0) {
        return var0;
    }

    public boolean id_8624(class_1799 var1, boolean var2) {
        if (!this.id_8622) {
            if (var1 == null || var1.method_7960()) {
                return false;
            } else {
                return var2 && this.id_7464 != null && !id_6720(this.id_7464)
                    ? id_8626(this.id_7464, var1)
                    : this.id_0179.equals(class_7923.field_41178.method_10221(var1.method_7909()).toString());
            }
        } else {
            return var1 == null || id_8627(var1);
        }
    }

    public boolean id_8628() {
        return this.id_8622;
    }

    public JsonObject id_8629() {
        if (!Cls_834.id_0021()) {
            id_8630();
            throw null;
        }

        JsonObject var1 = new JsonObject();
        id_7647(var1, "screenSlot", this.id_8620);
        var1.addProperty("empty", this.id_8622);
        if (!this.id_8622) {
            id_8537(var1, "itemId", this.id_0179);
            var1.addProperty("count", id_1982(this.id_8621));
        }

        return var1;
    }

    private static void id_7647(JsonObject var0, String var1, Number var2) {
        var0.addProperty(var1, var2);
    }

    private static String id_7691(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1014783517 ^ var2 - var5) + Cls_599, 22) ^ id_8623 + var5 * 529880535);
        }

        return new String(var4);
    }

    private static String id_6526(String var0, int var1, int var2, int var3) {
        return id_7691(var0, var1, var2, var3);
    }

    private static boolean id_8627(class_1799 var0) {
        return var0.method_7960();
    }

    private static void id_8630() {
        Cls_834.id_0022();
    }

    public static Cls_532 id_8632(int var0, class_1799 var1) {
        Cls_532 var3 = null;

        block1: {
            if (var1 != null) {
                if (!var1.method_7960()) {
                    String var2 = class_7923.field_41178.method_10221(var1.method_7909()).toString();
                    var3 = new Cls_532(var0, var2, var1.method_7947(), false, id_8633(var1));
                    break block1;
                }
            }

            var3 = new Cls_532(var0, "", 0, true, class_1799.field_8037);
        }

        return var3;
    }

    private static String id_8634(String var0, int var1, int var2, int var3) {
        return id_7691(var0, var1, var2, var3);
    }

    private static boolean id_6720(class_1799 var0) {
        return var0.method_7960();
    }

    private static JsonElement id_5551(JsonObject var0, String var1) {
        return var0.get(var1);
    }

    private static String id_8635(String var0, int var1, int var2, int var3) {
        return id_7691(var0, var1, var2, var3);
    }

    private static void id_8537(JsonObject var0, String var1, String var2) {
        var0.addProperty(var1, var2);
    }

    public static Cls_532 id_8636(JsonObject var0) {
        int var1 = id_8637(var0.get("screenSlot"));
        boolean var2 = id_8638(var0, "empty").getAsBoolean();
        if (var2) {
            return new Cls_532(var1, "", 0, true, class_1799.field_8037);
        }

        String var3 = id_5551(var0, "itemId").getAsString();
        int var4 = var0.has("count") ? id_8639(var0, "count").getAsInt() : 1;
        class_1792 var5 = (class_1792)class_7923.field_41178.method_63535(class_2960.method_60654(var3));
        class_1799 var6 = new class_1799(var5, var4);
        return new Cls_532(var1, var3, var4, false, var6);
    }

    private static String id_3863(String var0, int var1, int var2, int var3) {
        return id_7691(var0, var1, var2, var3);
    }

    private static JsonElement id_8639(JsonObject var0, String var1) {
        return var0.get(var1);
    }

    private static String[] vy8odg2r(String var0) {
        return var0.split("\u0001\u001a", -1);
    }

    private static String id_8640(String var0, int var1, int var2, int var3) {
        return id_7691(var0, var1, var2, var3);
    }

    private static class_1799 id_8633(class_1799 var0) {
        return var0.method_7972();
    }

    private static int id_8637(JsonElement var0) {
        return var0.getAsInt();
    }

    private static JsonElement id_8638(JsonObject var0, String var1) {
        return var0.get(var1);
    }

    private static boolean id_8626(class_1799 var0, class_1799 var1) {
        return class_1799.method_31577(var0, var1);
    }
}
