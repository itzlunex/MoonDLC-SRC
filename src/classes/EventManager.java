package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import us.movy.moondlc.Moondlc;

public class EventManager {
    private final ConcurrentHashMap<Type, List<EventListener>> listeners = new ConcurrentHashMap<>();
    private final Map<Class<?>, Field[]> fieldCache = new HashMap<>();
    private final Comparator<EventListener> priorityComparator = Comparator.comparingInt(EventManager::priorityOf).reversed();
    private final BiConsumer<List<EventListener>, Comparator<EventListener>> sorter = List::sort;
    private final Consumer<Throwable> errorHandler = Throwable::printStackTrace;

    public void post(Event event) {
        Class type = event.getClass();
        List<EventListener> listeners = (List<EventListener>)this.listeners.get(type);
        if (listeners != null && !Moondlc.INSTANCE.isPanic()) {
            for (EventListener eventListener : listeners) {
                try {
                    eventListener.onEvent(event);
                } catch (Throwable throwable) {
                    this.errorHandler.accept(throwable);
                }
            }
        }
    }

    private void removeListener(Type eventType, EventListener listener) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        CopyOnWriteArrayList listeners = (CopyOnWriteArrayList)this.listeners.get(eventType);
        if (listeners != null) {
            listeners.remove(listener);
            if (listeners.isEmpty()) {
                this.listeners.remove(eventType);
            }
        }
    }

    public void register(Object target) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.forEachListener(target, this::addListener);
    }

    public void unregister(Object target) {
        if (!LauncherSession.isTampered()) {
            this.forEachListener(target, this::removeListener);
            return;
        }

        throw null;
    }

    private void addListener(Type eventType, EventListener listener) {
        this.listeners.computeIfAbsent(eventType, EventManager::createListenerList).add(listener);
        this.sorter.accept((List)this.listeners.get(eventType), this.priorityComparator);
    }

    private static int priorityOf(EventListener listener) {
        return listener.getPriority();
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private EventListener readListener(Object target, Field field) {
        boolean canAccess = field.canAccess(target);
        field.setAccessible(true);
        boolean var11 = false /* VF: Semaphore variable */;

        EventListener field2;
        label41: {
            Object object;
            try {
                var11 = true;
                field2 = (EventListener)field.get(target);
                var11 = false;
                break label41;
            } catch (IllegalAccessException exception) {
                this.errorHandler.accept(exception);
                object = null;
                var11 = false;
            } finally {
                if (var11) {
                    field.setAccessible(canAccess);
                }
            }

            field.setAccessible(canAccess);
            return (EventListener)object;
        }

        field.setAccessible(canAccess);
        return field2;
    }

    private void forEachListener(Object target, BiConsumer<Type, EventListener> action) {
        for (Field field : getFields(this, target.getClass())) {
            if (field.getType() == EventListener.class) {
                EventListener listener = this.readListener(target, field);
                if (listener != null) {
                    Type actualTypeArgument = ((ParameterizedType)field.getGenericType()).getActualTypeArguments()[0];
                    action.accept(actualTypeArgument, listener);
                }
            }
        }
    }

    private static CopyOnWriteArrayList<EventListener> createListenerList(Type eventType) {
        return new CopyOnWriteArrayList<>();
    }

    private static Field[] getFields(EventManager manager, Class type) {
        return manager.getFields(type);
    }

    private Field[] getFields(Class type) {
        return this.fieldCache.computeIfAbsent(type, EventManager::findFields);
    }

    private static Field[] findFields(Class superclass2) {
        ArrayList<Field> fields = new ArrayList<>();

        for (Class superclass = superclass2; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                fields.add(field);
            }
        }

        return fields.toArray(new Field[0]);
    }
}
