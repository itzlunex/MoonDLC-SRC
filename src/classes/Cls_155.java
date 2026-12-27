package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;

public abstract class Cls_155 extends Cls_736 {
    public Cls_155(String var1) {
        super(var1);
    }

    public abstract Color id_0431();

    public abstract Color id_0432();

    public abstract Color id_0433();

    public abstract Color id_0434();

    public abstract Color id_0435();

    public abstract Color id_0436();

    public abstract Color Cls_136();

    public abstract Color id_0437();

    public abstract Color id_0438();

    private static String[] fwz4xs2p(String var0) {
        return var0.split("\u0003\u001a", -1);
    }

    public Cls_155 id_2961() {
        for (Cls_774 var2 : (java.util.List<Cls_774>)this.id_1636()) {
            switch (var2.getName()) {
                case "Primary":
                    var2.id_1637(this.id_0434());
                    break;
                case "Secondary":
                    var2.id_1637(this.id_0438());
                    break;
                case "Blur":
                    var2.id_1637(this.id_0435());
                    break;
                case "Widget blur":
                    var2.id_1637(this.id_0431());
                    break;
                case "Background blur":
                    var2.id_1637(this.id_0437());
                    break;
                case "Text":
                    var2.id_1637(this.id_0436());
                    break;
                case "Inactive text":
                    var2.id_1637(this.id_0432());
                    break;
                case "Knob":
                    var2.id_1637(this.Cls_136());
                    break;
                case "Inactive knob":
                    var2.id_1637(this.id_0433());
            }
        }

        return this;
    }
}
