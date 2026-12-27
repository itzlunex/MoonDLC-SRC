package us.m0vy.moondlc.m0vyguard;

public class ModuleNotFoundException extends RuntimeException {
    private final String simpleName;
    private static final int id_1306 = -216525867;
    private static final int id_1108 = -292298089;

    public ModuleNotFoundException(String simpleName) {
        super("%s is not found!".formatted(simpleName));
        this.simpleName = simpleName;
    }

    public String getModuleName() {
        return this.simpleName;
    }
}
