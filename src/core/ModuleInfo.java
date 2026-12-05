package us.m0vy.moondlc.m0vyguard;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface ModuleInfo {
    String name();

    int key() default -1;

    String desc() default "\u2063\ue29c\ue011\ue16d\ue011\ue140\ue011\ue172\ue011\ue179\ue011\ue15d\ue011\ue10a\ue011\ue12a\ue011\ue120\ue011\ue1d2\ue011\ue1d4\ue011\ue1fa\ue011\ue1ed\ue011\ue19b\ue011\ue1c4\ue011\ue1bf\ue011\ue1a7\ue010\ue15a\ue010\ue138\ue010\ue165\ue010\ue115\ue010\ue14d\ue010\ue138\ue010\ue12a\ue010\ue1cd\ue010\ue1c2\ue010\ue1e2\ue010\ue1ea\ue010\ue182\ue010\ue191\ue010\ue1bd\ue010\ue1a8\ue013\ue158";

    ModuleCategory category();

    boolean disableOnQuit() default false;

    boolean enabledByDefault() default false;
}
