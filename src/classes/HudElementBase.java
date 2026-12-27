package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HudElementBase implements ClientHolder {
    private final List list = new ArrayList();
    private final List<HandlerSubscription> handlerSubscriptions = new ArrayList<>();

    public List getHandlerSubscriptions() {
        return this.handlerSubscriptions;
    }

    public void id_0612(HandlerSubscription... handlerSubscriptions) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.handlerSubscriptions.addAll(Arrays.asList(handlerSubscriptions));
    }

    public void id_0068() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.handlerSubscriptions.forEach(HandlerSubscription::unsubscribe);
    }

    public void id_7273(WidgetValue widgetValue) {
        if (!LauncherSession.isTampered()) {
            if (widgetValue != null) {
                this.list.add(widgetValue);
            }

            return;
        }

        throw null;
    }

    public void id_7275(WidgetValue... widgetValues) {
        this.list.addAll(Arrays.asList(widgetValues));
    }

    public void id_7276(List list) {
        this.list.addAll(list);
    }

    public void id_7277(List list) {
        if (LauncherSession.isVerified()) {
            this.handlerSubscriptions.addAll(list);
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public void id_5790(List list) {
        this.handlerSubscriptions.removeAll(list);
    }

    public List getList() {
        return this.list;
    }

    public void id_7279(HandlerSubscription... handlerSubscriptions) {
        this.handlerSubscriptions.removeAll(Arrays.asList(handlerSubscriptions));
    }

    public void id_0114() {
    }
}
