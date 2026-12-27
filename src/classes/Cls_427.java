package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Cls_427 implements Cls_595 {
    private final List id_7271 = new ArrayList();
    private final List<Cls_377> id_7272 = new ArrayList<>();

    public List id_6631() {
        return this.id_7272;
    }

    public void id_0612(Cls_377... var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_7272.addAll(Arrays.asList(var1));
    }

    public void id_0068() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_7272.forEach(Cls_377::unsubscribe);
    }

    public void id_7273(Cls_281 var1) {
        if (!Cls_834.id_0025()) {
            if (var1 != null) {
                this.id_7271.add(var1);
            }

            return;
        }

        throw null;
    }

    public void id_7275(Cls_281... var1) {
        this.id_7271.addAll(Arrays.asList(var1));
    }

    public void id_7276(List var1) {
        this.id_7271.addAll(var1);
    }

    public void id_7277(List var1) {
        if (Cls_834.id_0021()) {
            this.id_7272.addAll(var1);
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    public void id_5790(List var1) {
        this.id_7272.removeAll(var1);
    }

    public List id_7278() {
        return this.id_7271;
    }

    public void id_7279(Cls_377... var1) {
        this.id_7272.removeAll(Arrays.asList(var1));
    }

    private static String[] ze1c20y8z(String var0) {
        return var0.split("\u0003\u001d", -1);
    }

    public void id_0114() {
    }
}
