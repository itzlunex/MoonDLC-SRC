package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

public class MultiSelectSetting extends AbstractSetting {
    private final List<MultiSelectOption> options = new ArrayList<>();
    private List<MultiSelectOption> selected = new ArrayList<>();
    private boolean id_0514;
    private int id_0515;
    private boolean id_0516 = false;

    public MultiSelectSetting(SettingContainer container, String text, String text2) {
        super(container, text);
    }

    public MultiSelectSetting(SettingContainer container, String text) {
        super(container, text);
    }

    public MultiSelectSetting(SettingContainer container, String text, String text2, BooleanSupplier condition) {
        super(container, text, condition);
    }

    public MultiSelectSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    @Override
    public void load(JsonElement json) {
        this.selected.clear();
        if (json.isJsonObject()) {
            JsonObject json2 = json.getAsJsonObject();
            if (json2.has("order")) {
                JsonArray order = json2.getAsJsonArray("order");
                ArrayList<MultiSelectOption> multiSelectOptions = new ArrayList<>();

                for (JsonElement jsonElement : order) {
                    String text = jsonElement.getAsString();
                    this.options.stream().filter(c -> id_0517(text, c)).findFirst().ifPresent(multiSelectOptions::add);
                }

                for (MultiSelectOption multiSelectOption : this.options) {
                    if (!multiSelectOptions.contains(multiSelectOption)) {
                        multiSelectOptions.add(multiSelectOption);
                    }
                }

                this.options.clear();
                this.options.addAll(multiSelectOptions);
            }

            if (json2.has("selected")) {
                for (JsonElement jsonElement : json2.getAsJsonArray("selected")) {
                    String text = jsonElement.getAsString();
                    this.options.stream().filter(c -> id_0518(text, c)).findFirst().ifPresent(this.selected::add);
                }
            }
        } else if (json.isJsonArray()) {
            for (JsonElement jsonElement : json.getAsJsonArray()) {
                String text = jsonElement.getAsString();
                this.options.stream().filter(c -> id_0519(text, c)).findFirst().ifPresent(this.selected::add);
            }
        }

        for (MultiSelectOption multiSelectOption : this.options) {
            if (multiSelectOption.id_0520() && !this.selected.contains(multiSelectOption)) {
                this.selected.add(multiSelectOption);
            }
        }

        if (this.selected.size() < this.id_0515) {
            this.options.stream().filter(this::id_0521).limit(this.id_0515 - this.selected.size()).forEach(this.selected::add);
        }
    }

    @Override
    public JsonElement save() {
        JsonObject json = new JsonObject();
        JsonArray jsonArray = new JsonArray();

        for (MultiSelectOption multiSelectOption : this.selected) {
            jsonArray.add(new JsonPrimitive(multiSelectOption.getName()));
        }

        json.add("selected", jsonArray);
        JsonArray jsonArray2 = new JsonArray();

        for (MultiSelectOption multiSelectOption : this.options) {
            jsonArray2.add(new JsonPrimitive(multiSelectOption.getName()));
        }

        json.add("order", jsonArray2);
        return json;
    }

    public MultiSelectSetting computeMultiSelectSetting(int var1) {
        this.id_0515 = Math.max(0, var1);
        return this;
    }

    private static boolean id_0517(String text, MultiSelectOption c) {
        return c.getName().equalsIgnoreCase(text);
    }

    public void id_0523(boolean var1) {
        this.id_0514 = var1;
    }

    public boolean isSelected(String name) {
        for (MultiSelectOption multiSelectOption : this.options) {
            if (multiSelectOption.getName().equals(name) && multiSelectOption.isSelected()) {
                return true;
            }
        }

        return false;
    }

    public void id_0526(MultiSelectOption multiSelectOption) {
        if (!this.selected.contains(multiSelectOption)) {
            this.selected.add(multiSelectOption);
        }
    }

    public boolean id_0527() {
        return this.id_0516;
    }

    public MultiSelectSetting id_0528(boolean var1) {
        this.id_0516 = var1;
        return this;
    }

    public MultiSelectSetting getMultiSelectSetting() {
        this.id_0514 = true;
        return this;
    }

    public void id_0530(MultiSelectOption multiSelectOption) {
        this.options.add(multiSelectOption);
    }

    public boolean Cls_382() {
        return this.id_0514;
    }

    private static boolean id_0519(String text, MultiSelectOption c) {
        return c.getName().equalsIgnoreCase(text);
    }

    public int id_0531() {
        return this.id_0515;
    }

    private static boolean id_0518(String text, MultiSelectOption c) {
        return c.getName().equalsIgnoreCase(text);
    }

    public void setSelected(List selected) {
        this.selected = selected;
    }

    public List<MultiSelectOption> getOptions() {
        return this.options;
    }

    public void id_0534(int var1) {
        this.id_0515 = var1;
    }

    public List getSelected() {
        return this.selected;
    }

    private boolean id_0521(MultiSelectOption multiSelectOption) {
        return !this.selected.contains(multiSelectOption);
    }
}
