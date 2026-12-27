package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class Cls_016 extends Cls_575 {
    private static final int id_0466 = 1954695665;
    private static final int id_0467 = 118190870;

    public Cls_016(AuraModule var1, Cls_570 var2, String var3) {
        super(var2, var3);
    }

    @Override
    public void id_0470(JsonElement var1) {
        if (var1 != null && var1.isJsonPrimitive()) {
            String var2 = id_0472(var1);
            if (Cls_291("뻡͠헆Ꙑ", id_0473(996055445, 13), -1272641352, 169170648).equalsIgnoreCase(var2)) {
                super.id_0470(new JsonPrimitive("Legit"));
                return;
            }
        }

        super.id_0470(var1);
    }

    private static String[] u8tdcmzinc8(String var0) {
        return var0.split("\u0006\u001a", -1);
    }

    private static String id_0472(JsonElement var0) {
        return var0.getAsString();
    }

    private static int id_0473(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String[] id_0475(String var0) {
        return var0.split("\u0005\u0018", -1);
    }

    private static String Cls_291(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1011749786 ^ var2 ^ var5 * -653811413 ^ id_0466, 12) ^ id_0467);
        }

        return new String(var4);
    }
}
