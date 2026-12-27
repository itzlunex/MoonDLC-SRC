package us.m0vy.moondlc.m0vyguard;

public class Cls_062 extends RuntimeException {
    private final String id_1305;
    private static final int id_1306 = -216525867;
    private static final int id_1108 = -292298089;

    public Cls_062(String var1) {
        super("%s is not found!".formatted(var1));
        this.id_1305 = var1;
    }

    public String getModuleName() {
        return this.id_1305;
    }
}
