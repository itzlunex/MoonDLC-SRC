package us.m0vy.moondlc.m0vyguard;

import com.google.gson.reflect.TypeToken;
import java.util.Map;

public class DraggableMapType extends TypeToken<Map<String, DraggableElement>> {
    public DraggableMapType(DraggableManager draggableManager) {
    }
}
