package us.m0vy.moondlc.m0vyguard;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface HudWidgetInfo {
    String name() default "";
    HudWidgetCategory category() default HudWidgetCategory.OTHER;
    int bind() default -1;
    String desc() default "";
}
