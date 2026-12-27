package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class GuiTextComponent extends GuiComponent {
    private final TextSetting textSetting;

    public GuiTextComponent(TextSetting textSetting, Supplier supplier) {
        super(textSetting.getName());
        this.textSetting = textSetting;
        this.setSupplier(supplier);
    }

    public void setText(char var1) {
        this.setText(this.getSettingText() + var1);
    }

    @Override
    public void addProperty(JsonObject json) {
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
    }

    public void setText(String text) {
        this.textSetting.setText(text == null ? "" : text);
    }

    public void id_4409() {
        String text = this.getSettingText();
        if (!text.isEmpty()) {
            this.setText(text.substring(0, text.length() - 1));
        }
    }

    public String getSettingText() {
        return this.textSetting.getText() == null ? "" : this.textSetting.getText();
    }
}
