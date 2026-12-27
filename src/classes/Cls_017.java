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
            String var2 = var1.getAsString();
            if ("Balanced".equalsIgnoreCase(var2) || "Balant".equalsIgnoreCase(var2)) {
                super.id_0470(
                    new JsonPrimitive(
                        id_0481(
                            "\ue521⁈沼ꯢ혮ᵮ塍",
                            -2138671127,
                            Integer.rotateLeft(1329422941, 3),
                            169171609
                        )
                    )
                );
                return;
            }

            if ("Legit".equalsIgnoreCase(var2)) {
                super.id_0470(
                    new JsonPrimitive(id_0481("瀉땯曆㻟䌊衈", -1947292835, Integer.rotateLeft(1379107014, 26), 169171609))
                );
                return;
            }
        }

        super.id_0470(var1);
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
}
