package us.m0vy.moondlc.m0vyguard;

import java.util.function.BooleanSupplier;

public abstract class AbstractSetting implements Setting {
    private final String text2;
    private final BooleanSupplier condition;

    @Override
    public String getName() {
        return this.text2;
    }

    public AbstractSetting(SettingContainer container, String text, BooleanSupplier condition) {
        this.text2 = text;
        this.condition = condition;
        this.setContainer(container);
    }

    public AbstractSetting(SettingContainer container, String text) {
        this(container, text, AbstractSetting::FastBreakModule);
    }

    private static boolean FastBreakModule() {
        return false;
    }

    @Override
    public BooleanSupplier getHiddenCondition() {
        return this.condition;
    }

    @Override
    public String id_2293() {
        return this.getName() + ".description";
    }

    @Override
    public void setContainer(SettingContainer container) {
        container.getSettings().add(this);
    }
}
