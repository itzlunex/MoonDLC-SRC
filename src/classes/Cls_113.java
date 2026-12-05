package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;

public interface Cls_113 {
    String getName();

    void id_0470(JsonElement var1);

    JsonElement Cls_455();

    default boolean id_1936() {
        return !this.id_2292().getAsBoolean();
    }

    BooleanSupplier id_2292();

    String id_2293();

    void id_2294(Cls_570 var1);
}
