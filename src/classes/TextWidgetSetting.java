package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TextWidgetSetting extends WidgetSetting {
    private final List list;

    public TextWidgetSetting(String name, List list, Set set) {
        super(name, new HashSet(set));
        this.list = new ArrayList(list);
    }

    @Override
    public String serialize() {
        return String.join(",", (Iterable<? extends CharSequence>)this.value);
    }

    public void id_5709(String list2) {
        HashSet value = new HashSet((Collection)this.value);
        if (value.contains(list2)) {
            value.remove(list2);
        } else {
            value.add(list2);
        }

        this.setValue(value);
    }

    public List getList() {
        return this.list;
    }

    public boolean contains(String text) {
        return ((Set)this.value).contains(text);
    }

    @Override
    public void deserialize(String text) {
        if (text != null && !text.trim().isEmpty()) {
            HashSet value = new HashSet();
            String[] parts = text.split(",");

            for (String text2 : parts) {
                String text3 = text2.trim();
                if (this.list.contains(text3)) {
                    value.add(text3);
                }
            }

            this.setValue(value);
        }
    }
}
