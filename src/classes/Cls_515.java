package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.class_2248;

public class Cls_515 extends Cls_211 {
    private String id_8502 = "";
    private boolean id_2899;

    public Cls_515(String var1, Supplier var2) {
        super(var1);
        this.id_2242(var2);
    }

    public List id_8503(int var1) {
        return new ArrayList();
    }

    public String id_8504(class_2248 var1) {
        return "";
    }

    public List id_8505(int var1) {
        return new ArrayList();
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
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

    public void id_2103(String var1) {
        this.id_8502 = var1 == null ? "" : var1;
    }

    public void id_4264() {
    }

    public boolean id_2719(class_2248 var1) {
        return false;
    }

    public int id_6715() {
        return 0;
    }

    public void id_4547(class_2248 var1) {
    }

    private static String[] wnwmlh9lqc8v(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_5528() {
        if (!this.id_8502.isEmpty()) {
            this.id_8502 = this.id_8502.substring(0, this.id_8502.length() - 1);
        }
    }
}
