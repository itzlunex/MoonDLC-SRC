package us.m0vy.moondlc.m0vyguard;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface ModuleInfo {
    String name();

    int key() default -1;

    String desc() default "This function has no description";

    ModuleCategory category();

    boolean disableOnQuit() default false;

    boolean enabledByDefault() default false;
}
