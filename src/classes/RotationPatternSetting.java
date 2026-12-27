package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.function.BooleanSupplier;
import net.minecraft.util.math.MathHelper;
import us.movy.moondlc.Moondlc;

public final class RotationPatternSetting extends AbstractSetting {
    public static final int id_10808 = 2;
    public static final int Cls_254 = 32;
    public static final int id_3826 = 5;
    private static float[] id_9468 = new float[0];
    private static float[] id_10809 = new float[0];
    private float[] values;
    private float[] values2;

    public RotationPatternSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
        this.values = (float[])id_9468.clone();
        this.values2 = (float[])id_10809.clone();
    }

    @Override
    public void load(JsonElement json) {
        if (json != null && json.isJsonObject()) {
            JsonObject json2 = json.getAsJsonObject();
            this.loadPoints(json2, "yaw", PatternAxis.YAW);
            this.loadPoints(json2, "pitch", PatternAxis.PITCH);
        } else {
            Moondlc.LOGGER.warn("Ignoring non-object value for pattern setting '{}'", this.getName());
        }
    }

    @Override
    public JsonElement save() {
        JsonObject json = new JsonObject();
        json.add("yaw", this.findJsonArray(this.values));
        json.add("pitch", this.findJsonArray(this.values2));
        return json;
    }

    public float id_10814(PatternAxis patternAxis, int var2) {
        float[] values = this.getPoints(patternAxis);
        return values[this.checkIndex(values, var2)];
    }

    public void id_10817(PatternAxis patternAxis, int var2, float value) {
        if (Float.isFinite(value)) {
            float[] values = this.getPoints(patternAxis);
            values[this.checkIndex(values, var2)] = MathHelper.clamp(value, -1.0F, 1.0F);
        }
    }

    private float[] getPoints(PatternAxis patternAxis) {
        return patternAxis == PatternAxis.YAW ? this.values : this.values2;
    }

    public boolean id_10818(PatternAxis yaw, float value, float value2) {
        float[] values = this.getPoints(yaw);
        if (values.length < 32 && Float.isFinite(value) && Float.isFinite(value2)) {
            int var5 = MathHelper.clamp((int)Math.ceil(MathHelper.clamp(value, 0.0F, 1.0F) * values.length), 1, values.length - 1);
            float[] values2 = new float[values.length + 1];
            System.arraycopy(values, 0, values2, 0, var5);
            values2[var5] = MathHelper.clamp(value2, -1.0F, 1.0F);
            System.arraycopy(values, var5, values2, var5 + 1, values.length - var5);
            this.setPoints(yaw, values2);
            return true;
        } else {
            return false;
        }
    }

    private void loadPoints(JsonObject json, String text, PatternAxis yaw) {
        if (json.has(text) && json.get(text).isJsonArray()) {
            try {
                JsonArray jsonArray = json.getAsJsonArray(text);
                if (jsonArray.size() < 2 || jsonArray.size() > 32) {
                    Moondlc.LOGGER.warn("Pattern setting '{}' has an invalid '{}' point count: {}", new Object[]{this.getName(), text, jsonArray.size()});
                    return;
                }

                float[] values = new float[jsonArray.size()];

                for (int i = 0; i < values.length; i++) {
                    float value = jsonArray.get(i).getAsFloat();
                    if (!Float.isFinite(value)) {
                        Moondlc.LOGGER.warn("Pattern setting '{}' has a non-finite '{}' point at index {}", new Object[]{this.getName(), text, i});
                        return;
                    }

                    values[i] = MathHelper.clamp(value, -1.0F, 1.0F);
                }

                this.setPoints(yaw, values);
            } catch (RuntimeException exception) {
                Moondlc.LOGGER.warn("Failed to load '{}' curve for pattern setting '{}'", new Object[]{text, this.getName(), exception});
            }
        } else {
            Moondlc.LOGGER.warn("Pattern setting '{}' has no valid '{}' curve; keeping the current curve", this.getName(), text);
        }
    }

    public float id_10820(PatternAxis patternAxis, float value) {
        float[] values = this.getPoints(patternAxis);
        float value2 = MathHelper.clamp(value, 0.0F, 1.0F);
        float var5 = value2 * (values.length - 1);
        int var6 = Math.min((int)var5, values.length - 2);
        float delta = var5 - var6;
        return MathHelper.lerp(delta, values[var6], values[var6 + 1]);
    }

    private void setPoints(PatternAxis yaw, float[] values) {
        if (yaw == PatternAxis.YAW) {
            this.values = values;
        } else {
            this.values2 = values;
        }
    }

    public void id_10821(PatternAxis patternAxis) {
        float[] values = this.getPoints(patternAxis);

        for (int i = 0; i < values.length; i++) {
            values[i] = 0.0F;
        }
    }

    private JsonArray findJsonArray(float[] values) {
        JsonArray jsonArray = new JsonArray(values.length);

        for (float value : values) {
            jsonArray.add(value);
        }

        return jsonArray;
    }

    public int computePointCount(PatternAxis patternAxis) {
        return this.getPoints(patternAxis).length;
    }

    public void Cls_731(PatternAxis yaw) {
        float[] values = yaw == PatternAxis.YAW ? id_9468 : id_10809;
        this.setPoints(yaw, (float[])values.clone());
    }

    private int checkIndex(float[] values, int var2) {
        if (var2 >= 0 && var2 < values.length) {
            return var2;
        } else {
            throw new IndexOutOfBoundsException("Pattern point index must be between 0 and " + (values.length - 1) + ": " + var2);
        }
    }
}
