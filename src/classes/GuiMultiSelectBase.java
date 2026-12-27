package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GuiMultiSelectBase extends GuiComponent {
    public final List<GuiMultiSelectOptionBase> list;
    private boolean id_5881 = false;
    private boolean NightVisionModule = false;
    private final GuiAnimation guiAnimation2 = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);

    public GuiMultiSelectBase(String name) {
        super(name);
        this.list = new ArrayList();
    }

    public GuiMultiSelectBase(String name, GuiMultiSelectOptionBase... guiMultiSelectOptionBases) {
        super(name);
        this.list = new ArrayList<>(Arrays.asList(guiMultiSelectOptionBases));
    }

    public List getList() {
        return this.list.stream().filter(GuiMultiSelectOptionBase::isMultiSelectOption).collect(Collectors.toList());
    }

    public void id_5883(boolean var1) {
        this.NightVisionModule = var1;
    }

    public void id_5884(boolean var1) {
        this.id_5881 = var1;
    }

    public boolean id_5885() {
        return this.NightVisionModule;
    }

    @Override
    public void addProperty(JsonObject json) {
        StringBuilder builder = new StringBuilder();

        for (GuiMultiSelectOptionBase guiMultiSelectOptionBase : this.getGuiMultiSelectOptionBases()) {
            if (this.orElse(guiMultiSelectOptionBase.getName()).isMultiSelectOption()) {
                builder.append(guiMultiSelectOptionBase.getName()).append("\n");
            }
        }

        json.addProperty(this.getName(), builder.toString());
    }

    private static boolean id_5886(String name, GuiMultiSelectOptionBase x) {
        return x.getName().equalsIgnoreCase(name);
    }

    public List id_5887() {
        return this.list.stream().filter(GuiMultiSelectOptionBase::isMultiSelectOption).map(GuiMultiSelectOptionBase::getName).collect(Collectors.toList());
    }

    private static GuiMultiSelectOptionBase createGuiMultiSelectOptionBase(String name) {
        return new GuiMultiSelectOptionBase(name, true);
    }

    public static GuiMultiSelectBase create(String text, List<String> strings) {
        GuiMultiSelectOptionBase[] guiMultiSelectOptionBases = strings.stream().map(GuiMultiSelectBase::createGuiMultiSelectOptionBase).toArray(GuiMultiSelectBase::computeGuiMultiSelectOptionBases);
        return new GuiMultiSelectBase(text, guiMultiSelectOptionBases);
    }

    public GuiAnimation getGuiAnimation2() {
        return this.guiAnimation2;
    }

    public boolean isMultiSelectOption(int var1) {
        if (var1 >= this.getGuiMultiSelectOptionBases().size()) {
            return false;
        }

        GuiMultiSelectOptionBase guiMultiSelectOptionBase = this.computeGuiMultiSelectOptionBase(var1);
        return guiMultiSelectOptionBase != null && guiMultiSelectOptionBase.isMultiSelectOption();
    }

    public boolean id_5894() {
        return this.id_5881;
    }

    private static GuiMultiSelectOptionBase[] computeGuiMultiSelectOptionBases(int var0) {
        return new GuiMultiSelectOptionBase[var0];
    }

    private static void setMultiSelectOption2(GuiMultiSelectOptionBase guiMultiSelectOptionBase) {
        guiMultiSelectOptionBase.setMultiSelectOption2(false);
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
        this.getGuiMultiSelectOptionBases().forEach(GuiMultiSelectBase::setMultiSelectOption2);
        String[] parts = json.get(String.valueOf(this.name)).getAsString().split("\n");
        String[] parts2 = parts;
        int partCount = parts.length;

        for (int i = 0; i < partCount; i++) {
            String name = parts2[i];
            GuiMultiSelectOptionBase guiMultiSelectOptionBase = this.orElse(name);
            if (guiMultiSelectOptionBase != null) {
                this.orElse(name).setMultiSelectOption2(true);
            }
        }
    }

    public GuiMultiSelectOptionBase computeGuiMultiSelectOptionBase(int var1) {
        return (GuiMultiSelectOptionBase)this.list.get(var1);
    }

    public List<GuiMultiSelectOptionBase> getGuiMultiSelectOptionBases() {
        return this.list;
    }

    public boolean isMultiSelectOption(String name) {
        GuiMultiSelectOptionBase guiMultiSelectOptionBase = this.orElse(name);
        return guiMultiSelectOptionBase != null && guiMultiSelectOptionBase.isMultiSelectOption();
    }

    public GuiMultiSelectOptionBase orElse(String name) {
        return this.list.stream().filter(x -> GuiMultiSelectBase.id_5886(name, x)).findFirst().orElse(null);
    }
}
