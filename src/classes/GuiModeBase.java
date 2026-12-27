package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class GuiModeBase extends GuiComponent {
    public final List<GuiModeOption> guiModeOptions = new ArrayList<>();
    private GuiModeOption guiModeOption;
    private boolean id_9539 = false;
    private boolean expanded = false;
    private final GuiAnimation guiAnimation2 = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);

    public GuiModeBase(String name, String... parts) {
        super(name);
        String[] parts2 = parts;
        int partCount = parts.length;

        for (int i = 0; i < partCount; i++) {
            String text = parts2[i];
            if (!text.isEmpty()) {
                new GuiModeOption(this, text);
            }
        }

        if (!this.guiModeOptions.isEmpty()) {
            this.guiModeOption = (GuiModeOption)this.guiModeOptions.getFirst();
        }
    }

    public GuiModeBase(String name, Supplier supplier, String... parts) {
        super(name);
        String[] parts2 = parts;
        int partCount = parts.length;

        for (int i = 0; i < partCount; i++) {
            String text = parts2[i];
            if (!text.isEmpty()) {
                new GuiModeOption(this, text);
            }
        }

        if (!this.guiModeOptions.isEmpty()) {
            this.guiModeOption = (GuiModeOption)this.guiModeOptions.getFirst();
        }

        this.setSupplier(supplier);
    }

    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
    }

    public boolean id_1205(String name) {
        return this.guiModeOption != null && this.guiModeOption.getName().equals(name);
    }

    public GuiAnimation getGuiAnimation2() {
        return this.guiAnimation2;
    }

    @Override
    public void addProperty(JsonObject json) {
        json.addProperty(String.valueOf(this.name), this.getSelectedName());
    }

    public boolean id_9543() {
        return this.id_9539;
    }

    private static boolean id_9544(String name, GuiModeOption m) {
        return m.getName().equals(name);
    }

    public GuiModeOption getGuiModeOption() {
        return this.guiModeOption;
    }

    public boolean Cls_578(GuiModeOption guiModeOption) {
        return this.guiModeOption == guiModeOption;
    }

    private void setGuiModeOption(GuiModeOption guiModeOption) {
        this.guiModeOption = guiModeOption;
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
        this.select(json.get(String.valueOf(this.name)).getAsString());
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    public List getGuiModeOptions() {
        return this.guiModeOptions;
    }

    public void updateGuiModeOption(GuiModeOption guiModeOptions) {
        this.guiModeOption = guiModeOptions;
    }

    public void select(String name) {
        this.guiModeOptions.stream().filter(m -> id_9544(name, m)).findFirst().ifPresent(this::setGuiModeOption);
    }

    public GuiModeOption Cls_670() {
        List guiModeOptions = this.guiModeOptions.stream().filter(GuiModeOption::isSelected).toList();
        return !guiModeOptions.isEmpty() ? (GuiModeOption)guiModeOptions.get(new Random().nextInt(guiModeOptions.size())) : null;
    }

    public String getSelectedName() {
        return this.guiModeOption != null ? this.guiModeOption.getName() : "";
    }

    public void id_5627(boolean var1) {
        this.id_9539 = var1;
    }
}
