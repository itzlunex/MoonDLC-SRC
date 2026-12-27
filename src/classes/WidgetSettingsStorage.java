package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.LinkedHashMap;
import java.util.Map;

public class WidgetSettingsStorage {
    private static WidgetSettingsStorage widgetSettingsStorage = new WidgetSettingsStorage();
    private final File file = new File(ClientPaths.FRIENDS_PATH + "/widget_settings.json");
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private WidgetSettingsStorage() {
    }

    public void load() {
        if (this.file.exists()) {
            try {
                String text2 = Files.readString(this.file.toPath());
                Map map = (Map)this.gson.fromJson(text2, new com.google.gson.reflect.TypeToken<Map<String, Object>>() {}.getType());
                if (map == null) {
                    return;
                }

                for (Widget widget : WidgetManager.getInstance().getWidgets()) {
                    Map map2 = (Map)map.get(widget.getShortName());
                    if (map2 != null) {
                        for (WidgetSetting widgetSetting : widget.getWidgetSettings()) {
                            String text = (String)map2.get(widgetSetting.getName());
                            if (text != null) {
                                widgetSetting.deserialize(text);
                            }
                        }
                    }
                }
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void save() {
        try {
            if (!this.file.getParentFile().exists()) {
                this.file.getParentFile().mkdirs();
            }

            LinkedHashMap map = new LinkedHashMap();

            for (Widget widget : WidgetManager.getInstance().getWidgets()) {
                if (!widget.getWidgetSettings().isEmpty()) {
                    LinkedHashMap map2 = new LinkedHashMap();

                    for (WidgetSetting widgetSetting : widget.getWidgetSettings()) {
                        map2.put(widgetSetting.getName(), widgetSetting.serialize());
                    }

                    map.put(widget.getShortName(), map2);
                }
            }

            Files.writeString(this.file.toPath(), this.gson.toJson(map));
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    public static WidgetSettingsStorage getInstance() {
        return widgetSettingsStorage;
    }
}
