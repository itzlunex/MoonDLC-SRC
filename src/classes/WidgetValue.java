package us.m0vy.moondlc.m0vyguard;

import java.util.function.Supplier;

public abstract class WidgetValue {
    protected String text;
    protected Object object;
    protected Supplier supplier = WidgetValue::id_5453;
    protected Runnable action;

    public String getName() {
        return this.text;
    }

    public WidgetValue(String text) {
        this.text = text;
    }

    public Runnable getAction() {
        return this.action;
    }

    public Supplier getSupplier() {
        return this.supplier;
    }

    public WidgetValue id_5455(Supplier supplier) {
        return this.withSupplier(supplier);
    }

    public void id_5456() {
        if (this.action != null) {
            this.action.run();
        }
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public void setAction(Runnable action) {
        this.action = action;
    }

    public Object getObject() {
        return this.object;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }

    public String id_5462() {
        return ConfigKeyUtil.id_5463(this);
    }

    protected boolean id_1570(Object object) {
        return this.object != null && object != null ? this.object == object : false;
    }

    public WidgetValue id_5464(Runnable action) {
        return this.withAction(action);
    }

    private static Boolean id_5453() {
        return true;
    }

    public WidgetValue withSupplier(Supplier supplier) {
        this.supplier = supplier;
        return this;
    }

    public void setObject(Object object) {
        this.object = object;
    }

    public WidgetValue withAction(Runnable action) {
        this.action = action;
        return this;
    }

    public boolean isSupplier() {
        return (Boolean)this.supplier.get();
    }

    public abstract WidgetValue computeWidgetValue(Object object);
}
