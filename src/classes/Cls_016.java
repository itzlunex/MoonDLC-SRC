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
            String var2 = var1.getAsString();
            if ("TEST".equalsIgnoreCase(var2)) {
                super.id_0470(new JsonPrimitive("Legit"));
                return;
            }
        }

        super.id_0470(var1);
    }
}
