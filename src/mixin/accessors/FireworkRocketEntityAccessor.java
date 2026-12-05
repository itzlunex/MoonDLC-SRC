package us.movy.moondlc.mixin.accessors;

import org.spongepowered.asm.mixin.gen.Accessor;

public interface FireworkRocketEntityAccessor {
    @Accessor("life")
    void setLife(int var1);

    @Accessor("life")
    int getLife();

    @Accessor("lifeTime")
    int getLifeTime();

    @Accessor("lifeTime")
    void setLifeTime(int var1);
}
