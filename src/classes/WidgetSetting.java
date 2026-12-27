package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public abstract class WidgetSetting {
    private final String name;
    protected Object value;
    private final List<Consumer> listeners = new ArrayList<>();

    public String getName() {
        return this.name;
    }

    public WidgetSetting(String name, Object value) {
        this.name = name;
        this.value = value;
    }

    public abstract String serialize();

    public abstract void deserialize(String text);

    public WidgetSetting onChange(Consumer listener) {
        this.listeners.add(listener);
        return this;
    }

    public void setValue(Object value) {
        if (this.value == null || !this.value.equals(value)) {
            this.value = value;

            for (Consumer consumer : this.listeners) {
                consumer.accept(value);
            }

            WidgetSettingsStorage.getInstance().save();
        }
    }

    public Object getValue() {
        return this.value;
    }
}
