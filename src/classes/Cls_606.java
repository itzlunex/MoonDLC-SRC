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

public class Cls_606 {
    private final ConcurrentHashMap<Type, List<Cls_255>> id_6814 = new ConcurrentHashMap<>();
    private final Map<Class<?>, Field[]> id_2426 = new HashMap<>();
    private final Comparator<Cls_255> id_9395 = Comparator.comparingInt(Cls_606::id_1747).reversed();
    private final BiConsumer<List<Cls_255>, Comparator<Cls_255>> Cls_485 = List::sort;
    private final Consumer<Throwable> id_9000 = Throwable::printStackTrace;

    public void id_9397(Cls_395 var1) {
        Class var2 = var1.getClass();
        List<Cls_255> var3 = (List<Cls_255>)id_3652(this.id_6814, var2);
        if (var3 != null && !Moondlc.INSTANCE.isPanic()) {
            for (Cls_255 var5 : var3) {
                try {
                    var5.onEvent(var1);
                } catch (Throwable var9) {
                    this.id_9000.accept(var9);
                }
            }
        }
    }

    private void id_9398(Type var1, Cls_255 var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        CopyOnWriteArrayList var3 = (CopyOnWriteArrayList)this.id_6814.get(var1);
        if (var3 != null) {
            var3.remove(var2);
            if (var3.isEmpty()) {
                this.id_6814.remove(var1);
            }
        }
    }

    public void id_3618(Object var1) {
        if (!Cls_834.id_0021()) {
            id_9401();
        }

        id_9402(this, var1, this::id_7478);
    }

    public void id_2585(Object var1) {
        if (!Cls_834.id_0025()) {
            this.id_9403(var1, this::id_9398);
            return;
        }

        throw null;
    }

    private void id_7478(Type var1, Cls_255 var2) {
        this.id_6814.computeIfAbsent(var1, Cls_606::id_7038).add(var2);
        this.Cls_485.accept((List)this.id_6814.get(var1), this.id_9395);
    }

    private static int id_1747(Cls_255 var0) {
        return var0.getPriority();
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private Cls_255 id_9404(Object var1, Field var2) {
        boolean var3 = var2.canAccess(var1);
        var2.setAccessible(true);
        boolean var11 = false /* VF: Semaphore variable */;

        Cls_255 var5;
        label41: {
            Object var4;
            try {
                var11 = true;
                var5 = (Cls_255)var2.get(var1);
                var11 = false;
                break label41;
            } catch (IllegalAccessException var12) {
                this.id_9000.accept(var12);
                var4 = null;
                var11 = false;
            } finally {
                if (var11) {
                    var2.setAccessible(var3);
                }
            }

            var2.setAccessible(var3);
            return (Cls_255)var4;
        }

        var2.setAccessible(var3);
        return var5;
    }

    private void id_9403(Object var1, BiConsumer<Type, Cls_255> var2) {
        for (Field var6 : id_1250(this, var1.getClass())) {
            if (var6.getType() == Cls_255.class) {
                Cls_255 var7 = this.id_9404(var1, var6);
                if (var7 != null) {
                    Type var8 = ((ParameterizedType)var6.getGenericType()).getActualTypeArguments()[0];
                    var2.accept(var8, var7);
                }
            }
        }
    }

    private static void id_9402(Cls_606 var0, Object var1, BiConsumer<Type, Cls_255> var2) {
        var0.id_9403(var1, var2);
    }

    private static CopyOnWriteArrayList<Cls_255> id_7038(Type var0) {
        return new CopyOnWriteArrayList<>();
    }

    private static Object id_3652(ConcurrentHashMap var0, Object var1) {
        return var0.get(var1);
    }

    private static Field[] id_1250(Cls_606 var0, Class var1) {
        return var0.id_9405(var1);
    }

    private Field[] id_9405(Class var1) {
        return this.id_2426.computeIfAbsent(var1, Cls_606::id_9406);
    }

    private static String[] ydgvx5rb(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Field[] id_9406(Class var0) {
        ArrayList<Field> var1 = new ArrayList<>();

        for (Class var2 = var0; var2 != null && var2 != Object.class; var2 = var2.getSuperclass()) {
            for (Field var6 : var2.getDeclaredFields()) {
                var1.add(var6);
            }
        }

        return var1.toArray(new Field[0]);
    }

    private static void id_9401() {
        Cls_834.id_0022();
    }
}
