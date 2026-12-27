package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class AuraPresetSetting extends ModeSetting {
    private static final int Cls_667 = 1841229735;
    private static final int id_0476 = -457290493;

    public AuraPresetSetting(AuraModule auraModule, SettingContainer container, String text) {
        super(container, text);
    }

    @Override
    public void load(JsonElement json) {
        if (json != null && json.isJsonPrimitive()) {
            String text = json.getAsString();
            if ("Balanced".equalsIgnoreCase(text) || "Balant".equalsIgnoreCase(text)) {
                super.load(
                    new JsonPrimitive(
                        "Blatant"
                    )
                );
                return;
            }

            if ("Legit".equalsIgnoreCase(text)) {
                super.load(
                    new JsonPrimitive("Normal")
                );
                return;
            }
        }

        super.load(json);
    }
}
