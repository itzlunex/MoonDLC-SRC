package us.m0vy.moondlc.m0vyguard;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface id_0057 {
    String name() default "";
    id_0046 category() default id_0046.OTHER;
    int bind() default -1;
    String desc() default "";
}
