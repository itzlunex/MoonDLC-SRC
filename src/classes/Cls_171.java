package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import us.movy.moondlc.Moondlc;

public class Cls_171 implements Cls_255<Cls_024> {


    public void onEvent(Cls_024 var1) {
        for (IModule var3 : Moondlc.getInstance().getModuleManager().id_1400()) {
            if (var3.id_0007()) {
                var3.ncK();
            }
        }

        Cls_067.id_0873().id_1399();
    }
}
