package us.m0vy.moondlc.m0vyguard;

public class ToggleWidgetSetting extends WidgetSetting {
    public ToggleWidgetSetting(String name, boolean value) {
        super(name, value);
    }

    @Override
    public String serialize() {
        return String.valueOf(this.value);
    }

    public void id_9889() {
        this.setValue(!this.isEnabled());
    }

    public boolean isEnabled() {
        return Boolean.TRUE.equals(this.value);
    }

    @Override
    public void deserialize(String text) {
        if (text != null) {
            this.setValue(Boolean.parseBoolean(text.trim()));
        }
    }

    public void setEnabled(boolean value) {
        this.setValue(value);
    }
}
