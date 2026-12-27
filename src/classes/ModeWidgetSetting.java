package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public class ModeWidgetSetting extends WidgetSetting {
    private final List<String> strings;

    public ModeWidgetSetting(String name, List<String> strings, String text) {
        super(name, strings.contains(text) ? text : (String)strings.get(0));
        this.strings = List.copyOf(strings);
    }

    public boolean isSelected(String name) {
        return this.value != null && ((String)this.value).equalsIgnoreCase(name);
    }

    @Override
    public String serialize() {
        return (String)this.value;
    }

    public int id_7947() {
        return Math.max(0, this.strings.indexOf(this.value));
    }

    @Override
    public void deserialize(String text) {
        if (text != null) {
            this.id_9552(text.trim());
        }
    }

    public void id_9553(int var1) {
        if (var1 >= 0 && var1 < this.strings.size()) {
            this.setValue((String)this.strings.get(var1));
        }
    }

    public void id_9552(String text) {
        for (String value : this.strings) {
            if (value.equalsIgnoreCase(text)) {
                this.setValue(value);
                return;
            }
        }
    }

    public List getStrings() {
        return this.strings;
    }
}
