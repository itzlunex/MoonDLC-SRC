package us.m0vy.moondlc.m0vyguard;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.function.Predicate;

public class PriorityTaskQueue {
    private int tickCounter = 0;
    private final PriorityQueue<PriorityTask> priorityTasks = new PriorityQueue<>(Comparator.comparingInt(PriorityTaskQueue::computePriority).reversed());

    private static boolean id_6721(Object object, PriorityTask o) {
        return o.owner == object;
    }

    private static boolean id_6722(Object owner) {
        boolean hudWidgetModule2 = false;

        if (owner instanceof HudWidgetModule) {
            HudWidgetModule hudWidgetModule = (HudWidgetModule)owner;
            hudWidgetModule2 = hudWidgetModule.isEnabled();
        } else if (owner instanceof IModule) {
            IModule module = (IModule)owner;
            hudWidgetModule2 = module.isEnabled();
        } else {
            hudWidgetModule2 = false;
        }

        return hudWidgetModule2;
    }

    public Object getRequest() {
        Object request = null;

        loop2:
        while (true) {
            block1: {
                if (!this.priorityTasks.isEmpty()) {
                    if (((PriorityTask)this.priorityTasks.peek()).expiresIn > this.tickCounter) {
                        if (id_6722(((PriorityTask)this.priorityTasks.peek()).owner)) {
                            break block1;
                        }
                    }

                    this.priorityTasks.poll();
                    continue loop2;
                }
            }

            if (this.priorityTasks.isEmpty()) {
                request = null;
            } else {
                request = ((PriorityTask)this.priorityTasks.peek()).request;
            }

            return request;
        }
    }

    public void id_6724(Object object) {
        this.priorityTasks.removeIf(o -> id_6721(object, o));
    }

    private static boolean id_6727(PriorityTask priorityTask, PriorityTask o) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return o.owner == priorityTask.owner;
        }
    }

    public void id_6728(int var1) {
        this.tickCounter += var1;

        while (!this.priorityTasks.isEmpty() && ((PriorityTask)this.priorityTasks.peek()).expiresIn <= this.tickCounter) {
            PriorityTask priorityTask = (PriorityTask)this.priorityTasks.poll();
            priorityTask.id_0191();
        }
    }

    public void add(PriorityTask priorityTask) {
        this.priorityTasks.removeIf(o -> id_6727(priorityTask, o));
        priorityTask.expiresIn = priorityTask.expiresIn + this.tickCounter;
        this.priorityTasks.add(priorityTask);
    }

    private static int computePriority(PriorityTask priorityTask) {
        return priorityTask.priority;
    }
}
