package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class GuiComponentFactory {
    private GuiComponentFactory() {
    }

    public static List id_8497(List<Setting> settings) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        ArrayList list = new ArrayList();

        for (Setting setting : settings) {
            id_10694(list, setting, GuiComponentFactory::id_10692);
        }

        return list;
    }

    private static boolean id_10692() {
        return true;
    }

    private static void id_10694(List list, Setting setting2, VisibilityCondition visibilityCondition) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        VisibilityCondition visible = () -> isVisible(visibilityCondition, setting2);
        if (setting2 instanceof BooleanSetting booleanSetting) {
            list.add(new GuiToggleComponent(booleanSetting, visible));
        } else if (setting2 instanceof ModeSetting modeSetting) {
            GuiModeComponent guiModeComponent = new GuiModeComponent(modeSetting, visible);
            guiModeComponent.id_5627(modeSetting.id_3453());
            list.add(guiModeComponent);
        } else if (setting2 instanceof MultiSelectSetting multiSelectSetting) {
            GuiMultiSelectComponent guiMultiSelectComponent = new GuiMultiSelectComponent(multiSelectSetting, visible);
            guiMultiSelectComponent.id_5884(multiSelectSetting.id_0527());
            list.add(guiMultiSelectComponent);
        } else if (setting2 instanceof RangeSetting rangeSetting) {
            list.add(new GuiRangeSettingComponent(rangeSetting, visible));
        } else if (setting2 instanceof SliderSetting slider) {
            list.add(new GuiSliderComponent(slider, visible));
        } else if (setting2 instanceof RotationPatternSetting setting) {
            list.add(new GuiPatternComponent(setting, visible));
        } else if (setting2 instanceof TextSetting textSetting) {
            list.add(new GuiTextComponent(textSetting, visible::visible));
        } else if (setting2 instanceof ButtonSetting buttonSetting) {
            GuiButtonComponent guiButtonComponent = new GuiButtonComponent(buttonSetting.getName(), () -> GuiComponentFactory.id_10696(buttonSetting));
            Objects.requireNonNull(visible);
            guiButtonComponent.setSupplier(visible::visible);
            list.add(guiButtonComponent);
        } else if (setting2 instanceof ColorSetting colorSetting) {
            list.add(new GuiColorComponent(colorSetting, visible));
        } else if (setting2 instanceof KeyBindSetting keyBindSetting) {
            list.add(new GuiBindComponent(keyBindSetting, visible));
        } else if (setting2 instanceof BlockListSetting blockListSetting) {
            list.add(new GuiBlockListComponent(blockListSetting, visible));
        }
    }

    private static void id_10696(ButtonSetting buttonSetting) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        Runnable action = buttonSetting.getAction();
        if (action != null) {
            action.run();
        }
    }

    public static int id_10698(Integer key) {
        int key2 = 0;

        block1: {
            if (key != null) {
                if (key != -999) {
                    if (!(key < -100)) {
                        if (((int)key) <= (-96)) {
                            key2 = key + 100;
                            break block1;
                        }
                    }

                    key2 = key;
                    break block1;
                }
            }

            key2 = -1;
        }

        return key2;
    }

    public static int id_2341(int keyCode) {
        if (keyCode == -1) {
            return -999;
        } else {
            return keyCode >= 0 && keyCode <= 4 ? keyCode - 100 : keyCode;
        }
    }

    private static boolean isVisible(VisibilityCondition visibilityCondition, Setting setting) {
        return visibilityCondition.visible() && setting.isVisible();
    }

    public static void id_6666(List<GuiComponent> list) {
        for (GuiComponent guiComponent : list) {
            if (guiComponent instanceof GuiToggleComponent guiToggleComponent) {
                guiToggleComponent.id_7477();
                guiToggleComponent.getGuiAnimation2().animate(guiToggleComponent.isBooleanSetting());
            } else if (guiComponent instanceof GuiModeComponent guiModeComponent) {
                guiModeComponent.id_1204();
                guiModeComponent.getGuiAnimation2().animate(guiModeComponent.isExpanded());

                for (GuiModeOption guiModeOption : (List<GuiModeOption>)guiModeComponent.getGuiModeOptions()) {
                    guiModeOption.getGuiAnimation().animate(guiModeOption.isSelected());
                }
            } else if (guiComponent instanceof GuiMultiSelectComponent guiMultiSelectComponent) {
                guiMultiSelectComponent.id_10507();
                guiMultiSelectComponent.getGuiAnimation2().animate(guiMultiSelectComponent.id_5885());

                for (GuiMultiSelectOptionBase guiMultiSelectOptionBase : guiMultiSelectComponent.getGuiMultiSelectOptionBases()) {
                    guiMultiSelectOptionBase.getGuiAnimation().animate(guiMultiSelectOptionBase.isMultiSelectOption());
                }
            } else if (guiComponent instanceof GuiSliderComponent guiSliderComponent) {
                guiSliderComponent.id_2631();
            } else if (guiComponent instanceof GuiBindComponent guiBindComponent) {
                guiBindComponent.id_10704();
            } else if (guiComponent instanceof GuiColorComponent guiColorComponent) {
                guiColorComponent.setDefaultColor();
            }
        }
    }
}
