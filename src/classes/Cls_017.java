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
                        "Blatant"
                    )
                );
                return;
            }

            if ("Legit".equalsIgnoreCase(var2)) {
                super.id_0470(
                    new JsonPrimitive("Normal")
                );
                return;
            }
        }

        super.id_0470(var1);
    }
}
