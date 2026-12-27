package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

public class DraggableManager {
    private static final DraggableManager DRAGGABLE_MANAGER = new DraggableManager();
    private final LinkedHashMap draggables = new LinkedHashMap();
    private final File file = new File(ClientPaths.FRIENDS_PATH + "/drags.json");
    private final Gson gson = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();
    private static final int id_2689 = 1429608372;
    private static final int id_2457 = -1695464118;

    public LinkedHashMap getDraggables() {
        return this.draggables;
    }

    public DraggableElement computeDraggableElement(IModule module, String name, float initialXVal, float initialYVal) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            this.draggables.put(name, new DraggableElement(module, name, initialXVal, initialYVal));
            return (DraggableElement)this.draggables.get(name);
        }
    }

    public void save() {
        if (!this.file.exists()) {
            this.file.getParentFile().mkdirs();
        }

        if (this.file.toPath().getFileSystem().isOpen()) {
            try {
                Files.writeString(this.file.toPath(), this.gson.toJson(this.draggables));
            } catch (IOException exception) {
                exception.printStackTrace();
            }
        } else {
            System.err.println("File system closed. Could not save drag data.");
        }
    }

    public void load() {
        if (!this.file.exists()) {
            this.file.getParentFile().mkdirs();
        } else {
            try {
                String text = Files.readString(this.file.toPath());
                Map<String, DraggableElement> draggableElementMap = (Map<String, DraggableElement>)this.gson.fromJson(text, new DraggableMapType(this).getType());
                if (draggableElementMap != null) {
                    for (Entry<String, DraggableElement> entry : draggableElementMap.entrySet()) {
                        String key = (String)entry.getKey();
                        DraggableElement draggableElement = (DraggableElement)entry.getValue();
                        if (draggableElement != null) {
                            DraggableElement draggables = (DraggableElement)this.draggables.get(key);
                            if (draggables == null) {
                                draggables = this.computeDraggableElement(key);
                            }

                            if (draggables != null) {
                                draggables.setX(draggableElement.getX());
                                draggables.setY(draggableElement.getY());
                                draggables.setScale(draggableElement.getScale());
                                this.draggables.put(draggables.getName(), draggables);
                            }
                        }
                    }
                }
            } catch (IOException exception) {
                exception.printStackTrace();
            }
        }
    }

    private DraggableElement computeDraggableElement(String key) {
        String text = this.id_2711(key);
        return (DraggableElement)((java.util.Collection<DraggableElement>)this.draggables.values()).stream().filter(w -> this.id_2713(text, w)).findFirst().orElse(null);
    }

    private boolean id_2713(String text, DraggableElement w) {
        boolean var9 = this.id_2711(w.getName()).equalsIgnoreCase(text);
        if (LauncherSession.getStateCode() == 0) {
            var9 = !var9;
        }

        return var9;
    }

    private String id_2711(String name) {
        int var2 = name.indexOf(32);
        return var2 >= 0 ? name.substring(var2 + 1) : name;
    }

    public static DraggableManager getInstance() {
        return DRAGGABLE_MANAGER;
    }

    public DraggableElement orElse() {
        return ((java.util.Collection<DraggableElement>)this.draggables.values()).stream().filter(DraggableElement::isActive).findFirst().orElse(null);
    }
}
