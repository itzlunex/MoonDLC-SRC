package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_1297;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_591;
import us.movy.moondlc.Moondlc;

public class Cls_006 extends class_3887 {
    private final Cls_572 id_0168 = new Cls_572();
    private static final class_2960 id_0169 = class_2960.method_60655("moondlc", "textures/m0vy/santa_hat.png");

    public Cls_006(class_3883 var1) {
        super(var1);
    }



    @Override
    public void method_4199(class_4587 var1, class_4597 var2, int var3, class_10017 var4, float var5, float var6) {
        if (!(var4 instanceof class_10055 state)) return;
        HatModule var7 = HatModule.getInstance();
        if (var7 != null && var7.id_0007()) {
            if (var7.type.id_0172(var7.santaHat)) {
                if (this.shouldRenderHat(var7, state)) {
                    var1.method_22903();
                    class_591 var8 = (class_591)this.method_17165();
                    var8.field_3398.method_22703(var1);
                    float var9 = var7.scale.id_0175();
                    var1.method_22905(var9, -var9, var9);
                    this.id_0168.id_0176(var1, var2, var3, id_0169);
                    var1.method_22909();
                }
            }
        }
    }

    private boolean shouldRenderHat(HatModule var1, class_10055 var2) {
        class_310 var3 = class_310.method_1551();
        if (var3.field_1724 != null && var3.field_1687 != null) {
            if (var2.field_53528 != var3.field_1724.method_5628()) {
                class_1297 var4 = var3.field_1687.method_8469(var2.field_53528);
                if (var4 == null) {
                    return false;
                }

                boolean var5 = Moondlc.getInstance().getFriendManager().id_0177(var4.method_5477().getString());
                return var5 ? var1.onFriends.id_0179() : var1.onPlayers.id_0179();
            } else {
                return var1.onSelf.id_0179() && !var3.field_1690.method_31044().method_31034();
            }
        } else {
            return false;
        }
    }
}
