package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;

public interface Setting {
    String getName();

    void load(JsonElement json);

    JsonElement save();

    default boolean isVisible() {
        return !this.getHiddenCondition().getAsBoolean();
    }

    BooleanSupplier getHiddenCondition();

    String id_2293();

    void setContainer(SettingContainer container);
}
