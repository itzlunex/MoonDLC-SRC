package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class Cls_017 extends Cls_575 {
    private static final int Cls_667 = 1841229735;
    private static final int id_0476 = -457290493;

    public Cls_017(AuraModule var1, Cls_570 var2, String var3) {
        super(var2, var3);
    }

    @Override
    public void id_0470(JsonElement var1) {
        if (var1 != null && var1.isJsonPrimitive()) {
            String var2 = id_0479(var1);
            if (id_0480("Balanced", var2) || "Balant".equalsIgnoreCase(var2)) {
                super.id_0470(
                    new JsonPrimitive(
                        id_0481(
                            "\ue521⁈沼ꯢ혮ᵮ塍",
                            -2138671127,
                            id_0482(1329422941, 3),
                            169171609
                        )
                    )
                );
                return;
            }

            if ("Legit".equalsIgnoreCase(var2)) {
                super.id_0470(
                    new JsonPrimitive(id_0483("瀉땯曆㻟䌊衈", -1947292835, id_0484(1379107014, 26), 169171609))
                );
                return;
            }
        }

        super.id_0470(var1);
    }

    private static String[] id_0485(String var0) {
        return var0.split("\u0004\u001f", -1);
    }

    private static String[] y82jxd95604h(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_0486(String var0, int var1, int var2, int var3) {
        return id_0481(var0, var1, var2, var3);
    }

    private static boolean id_0480(String var0, String var1) {
        return var0.equalsIgnoreCase(var1);
    }

    private static String id_0479(JsonElement var0) {
        return var0.getAsString();
    }

    private static int id_0482(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_0481(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1011749785 ^ var2 - var5) + id_0476, 17) ^ Cls_667 + var5 * 138525497);
        }

        return new String(var4);
    }

    private static int id_0484(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_0483(String var0, int var1, int var2, int var3) {
        return id_0481(var0, var1, var2, var3);
    }
}
