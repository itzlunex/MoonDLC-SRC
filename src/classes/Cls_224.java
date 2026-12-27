package us.m0vy.moondlc.m0vyguard;

import org.lwjgl.glfw.GLFW;

public enum Cls_224 {
    id_4540(GLFW.glfwCreateStandardCursor(221185)),
    id_1101(GLFW.glfwCreateStandardCursor(221188)),
    id_2377(GLFW.glfwCreateStandardCursor(221189)),
    id_2374(GLFW.glfwCreateStandardCursor(221190)),
    id_0242(GLFW.glfwCreateStandardCursor(221186)),
    id_2376(GLFW.glfwCreateStandardCursor(221187)),
    id_4541(GLFW.glfwCreateStandardCursor(221194)),
    id_4542(GLFW.glfwCreateStandardCursor(221193));

    private final long id_4543;
    private static final Cls_224[] Cls_070 = $values();

    Cls_224(long var3) {
        this.id_4543 = var3;
    }

    private static Cls_224[] $values() {
        Cls_224[] var3 = new Cls_224[8];
        var3[0] = id_4540;
        var3[1] = id_1101;
        var3[2] = id_2377;
        var3[3] = id_2374;
        var3[4] = id_0242;
        var3[5] = id_2376;
        var3[6] = id_4541;
        var3[7] = id_4542;
        return var3;
    }

    public long getCode() {
        return this.id_4543;
    }

    private static String[] hs9w63he(String var0) {
        return var0.split("\u0005\u001c", -1);
    }
}
