package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class EnumWidgetValue extends WidgetValue {
    private final List list = new ArrayList();

    public EnumWidgetValue(String text) {
        super(text);
    }

    @Override
    public WidgetValue computeWidgetValue(Object object) {
        this.object = object;
        return this;
    }

    public EnumWidgetValue values(String... parts) {
        this.list.addAll(Arrays.asList(parts));
        if (this.object == null && !this.list.isEmpty()) {
            this.object = this.list.getFirst();
        }

        return this;
    }

    public EnumWidgetValue values(Enum... enums) {
        this.list.addAll(Arrays.stream(enums).map(EnumWidgetValue::id_2520).toList());
        if (this.object == null && !this.list.isEmpty()) {
            this.object = this.list.getFirst();
        }

        return this;
    }

    public boolean id_2326(String text) {
        return ((String)this.object).equals(text);
    }

    public List id_8526() {
        return this.getList().stream().map(x -> this.id_8299(String.valueOf(x))).toList();
    }

    public boolean id_8527(Enum enumValue) {
        if (enumValue == null) {
            return false;
        }

        String text = enumValue instanceof Named ? ((Named)enumValue).getName() : enumValue.name();
        return ((String)this.object).equals(text);
    }

    public String id_8528() {
        return ConfigKeyUtil.id_8529(this, (String)this.getObject());
    }

    private static String id_2520(Enum enumValue) {
        return enumValue instanceof Named ? ((Named)enumValue).getName() : enumValue.name();
    }

    public List getList() {
        return this.list;
    }

    public EnumWidgetValue withSupplier(Supplier supplier) {
        return (EnumWidgetValue)super.withSupplier(supplier);
    }

    public void id_5465(String text) {
        if (!this.id_1570(text)) {
            super.setObject(text);
            this.id_5456();
        }
    }

    public EnumWidgetValue withAction(Runnable action) {
        return (EnumWidgetValue)super.withAction(action);
    }

    private String id_8299(String x) {
        return ConfigKeyUtil.id_8529(this, x);
    }

    public EnumWidgetValue computeEnumWidgetValue(Enum enumValue) {
        return this.computeEnumWidgetValue(enumValue != null ? (enumValue instanceof Named ? ((Named)enumValue).getName() : enumValue.name()) : null);
    }

    public EnumWidgetValue computeEnumWidgetValue(String text) {
        this.id_5465(text);
        return this;
    }
}
