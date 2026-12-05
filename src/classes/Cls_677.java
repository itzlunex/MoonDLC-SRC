package us.m0vy.moondlc.m0vyguard;

import java.util.Collections;
import java.util.List;

@FunctionalInterface
public interface Cls_677 {
    Cls_714 validate(String var1);

    default List<String> suggestions(String var1) {
        return Collections.emptyList();
    }
}
