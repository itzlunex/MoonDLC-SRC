package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class AuraTestModeSetting extends ModeSetting {
    private static final int id_0466 = 1954695665;
    private static final int id_0467 = 118190870;

    public AuraTestModeSetting(AuraModule auraModule, SettingContainer container, String text) {
        super(container, text);
    }

    @Override
    public void load(JsonElement json) {
        if (json != null && json.isJsonPrimitive()) {
            String text = json.getAsString();
            if ("TEST".equalsIgnoreCase(text)) {
                super.load(new JsonPrimitive("Legit"));
                return;
            }
        }

        super.load(json);
    }
}
