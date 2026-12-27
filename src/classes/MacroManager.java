package us.m0vy.moondlc.m0vyguard;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MacroManager implements ClientHolder {
    private static MacroManager macroManager = new MacroManager();
    private final File file = new File(ClientPaths.FRIENDS_PATH + "/macros.json");
    private final List<Macro> macros = new ArrayList<>();

    private static void runMacro(Macro macro) {
        if (macro.content.startsWith("/")) {
            mc.player.networkHandler.sendChatCommand(macro.content.replace("/", ""));
        } else {
            mc.player.networkHandler.sendChatMessage(macro.content);
        }
    }

    public File getFile() {
        return this.file;
    }

    public List getMacros() {
        return this.macros;
    }

    public boolean hasMacro(String arguments2) {
        return this.macros.stream().anyMatch(x -> MacroManager.id_6105(arguments2, x));
    }

    public void id_6106() {
        MacroStorage.getInstance().id_6109(this.file, this.macros);
    }

    private static boolean id_4395(String arguments2, Macro x) {
        return x.getName().equalsIgnoreCase(arguments2);
    }

    private static boolean id_6110(int var0, Macro x) {
        return x.getKeyCode() == var0;
    }

    private static boolean id_6105(String arguments2, Macro x) {
        return x.getName().equalsIgnoreCase(arguments2);
    }

    public void save() {
        MacroStorage.getInstance().id_6113(this.file, this.macros);
    }

    public void id_6114() {
        this.macros.clear();
        this.save();
    }

    public void id_6115(String arguments2) {
        this.macros.removeIf(x -> MacroManager.id_4395(arguments2, x));
        this.save();
    }

    public static MacroManager getInstance() {
        return macroManager;
    }

    public void Cls_457(String arguments2, String content, int keyCode) {
        this.macros.add(new Macro(arguments2, content, keyCode));
        this.save();
    }

    public void id_1488(int var1) {
        if (mc.player != null) {
            this.macros.stream().filter(x -> MacroManager.id_6110(var1, x)).findFirst().ifPresent(MacroManager::runMacro);
        }
    }
}
