package us.movy.moondlc.utility.mixins;

import us.m0vy.moondlc.m0vyguard.StatusEffectMarker;
import us.m0vy.moondlc.m0vyguard.Animation;

public interface StatusEffectInstanceAddition {
    Animation moondlc$getAnimPotion();

    StatusEffectMarker moondlc$getTimeAnimation();
}
