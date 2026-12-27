package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.BooleanSupplier;

public class ModeSetting extends AbstractSetting {
    private final List<ModeOption> options = new ArrayList<>();
    private ModeOption selected;
    private boolean Cls_583 = false;

    public ModeSetting(SettingContainer container, String text, String text2) {
        super(container, text);
    }

    public ModeSetting(SettingContainer container, String text) {
        super(container, text);
    }

    public ModeSetting(SettingContainer container, String text, String text2, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public ModeSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    @Override
    public void load(JsonElement json) {
        String text = json.getAsString();

        for (ModeOption selected : this.options) {
            if (selected.getName().equalsIgnoreCase(text)) {
                this.selected = selected;
                break;
            }
        }
    }

    @Override
    public JsonElement save() {
        return new JsonPrimitive(this.selected.getName());
    }

    public ModeOption getSelected() {
        return this.selected;
    }

    public ModeOption getModeOption() {
        List options = this.options.stream().filter(ModeOption::isSelected).toList();
        if (!options.isEmpty()) {
            Random random = new Random();
            return (ModeOption)options.get(random.nextInt(options.size()));
        } else {
            return null;
        }
    }

    public void updateSelected(ModeOption selected) {
        this.options.add(selected);
        if (this.selected == null) {
            this.selected = selected;
        }
    }

    public List<ModeOption> getOptions() {
        return this.options;
    }

    public ModeSetting computeModeSetting(boolean var1) {
        this.Cls_583 = var1;
        return this;
    }

    public boolean id_3453() {
        return this.Cls_583;
    }

    public List id_9209() {
        ArrayList list = new ArrayList();

        for (ModeOption modeOption : this.options) {
            list.add(modeOption.getName());
        }

        return list;
    }

    public void select(ModeOption option) {
        this.selected = option;
    }

    public List id_9210() {
        return this.id_9209();
    }

    public boolean isSelected(String name) {
        return this.selected != null && this.selected.getName().equalsIgnoreCase(name);
    }

    public boolean isSelected(ModeOption option) {
        return this.selected == option;
    }
}
