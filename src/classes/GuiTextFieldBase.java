package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.block.Block;

public class GuiTextFieldBase extends GuiComponent {
    private String id_8502 = "";
    private boolean id_2899;

    public GuiTextFieldBase(String name, Supplier supplier) {
        super(name);
        this.setSupplier(supplier);
    }

    public List createList(int var1) {
        return new ArrayList();
    }

    public String getPath(Block block) {
        return "";
    }

    public List id_8505(int var1) {
        return new ArrayList();
    }

    @Override
    public void addProperty(JsonObject json) {
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
    }

    public String id_8506() {
        return this.id_8502;
    }

    public void id_8507(char var1) {
        if (!Character.isISOControl(var1)) {
            this.id_8502 = this.id_8502 + var1;
        }
    }

    public boolean id_8508() {
        return this.id_2899;
    }

    public void id_8509(boolean var1) {
        this.id_2899 = var1;
    }

    public void id_2103(String text) {
        this.id_8502 = text == null ? "" : text;
    }

    public void id_4264() {
    }

    public boolean id_2719(Block item) {
        return false;
    }

    public int getBlockCount() {
        return 0;
    }

    public void id_4547(Block list) {
    }

    public void id_5528() {
        if (!this.id_8502.isEmpty()) {
            this.id_8502 = this.id_8502.substring(0, this.id_8502.length() - 1);
        }
    }
}
