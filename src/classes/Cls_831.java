package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

public class Cls_831 implements Cls_412 {
    private Item id_7852 = null;
    private Cls_391 id_10539 = null;
    private boolean id_11636 = false;
    private Cls_500 id_11637 = null;
    private final Cls_447 id_8881 = new Cls_447();
    private Cls_662 id_0990 = Cls_662.id_9983;
    private final Cls_255<Cls_024> id_4285 = this::id_11638;
    private static final int id_7375 = 619276747;
    private static final int id_11639 = -1516968709;

    public Cls_831() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    private static Cls_177 id_2824() {
        return id_7043.id_11348();
    }

    private static Packet id_6442(int var0) {
        return new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, mc.player.getYaw(), mc.player.getPitch());
    }

    private static int id_0590(Cls_391 var0) {
        return var0.id_5805();
    }

    private static String id_11354(String var0, int var1, int var2, int var3) {
        return id_11640(var0, var1, var2, var3);
    }

    private static String[] id_7484(String var0) {
        return var0.split("\u0002\u000e", -1);
    }

    private void id_11641() {
        int var4 = 0;
        int var2 = 1961488691;
        var2 = Integer.rotateLeft(var2 * 331286873, 22) ^ -1196887919;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = 1051828646 + var2;

        while (true) {
            var4 = var3 - var2;
            if (var4 > -59721682) {
                if (var4 > 577176348) {
                    if (var4 > 1415916703) {
                        if (var4 > 1551929689) {
                            if (var4 == 1667680166) {
                                Cls_391 var1 = id_6887();
                                id_3873.id_5955(this.id_11637.Cls_649(), this.id_10539.id_5805());
                                this.id_11642();
                                var3 = -1498318693 + var2;
                                var3 = (int)(-1029658440 + var2 ^ -4428631138966377031L ^ -4428631138966377031L);
                                var4 += 5;
                                continue;
                            }

                            if (var4 == 2093881887) {
                                this.id_11636 = false;
                                this.id_0990 = Cls_662.id_9983;
                                var3 = -1811872532 + var2 + 98904751 - 98904751;
                                var3 = Integer.reverse(Integer.reverse(-1029658440 + var2));
                                var4 += 2;
                                continue;
                            }
                        } else {
                            if (var4 == 1496279435) {
                                var3 = -1114376989 + var2 ^ 1379937646 ^ 1379937646;
                                var3 = (int)(1051828646 + var2 ^ 3951737611790379795L ^ 3951737611790379795L);
                                var4 -= 2;
                                continue;
                            }

                            if (var4 == 1551929689) {
                                var3 = 1534905902 + var2 ^ 223699620 ^ 223699620;
                                var3 = Integer.reverse(Integer.reverse(1051828646 + var2));
                                continue;
                            }
                        }
                    } else {
                        if (var4 == 1051828646) {
                            if (mc.player != null) {
                                var4 -= 3;
                                var3 = (int)(-2078145878 + var2 ^ 7495856572725069759L ^ 7495856572725069759L);

                                var4 -= 3;
                            } else {
                                var3 = Integer.reverse(Integer.reverse(2093881887 + var2));
                            }
                            continue;
                        }

                        if (var4 == 1075592115) {
                            var3 = -1798488717 + var2 + -963431233 - -963431233;
                            var3 = (int)(1051828646 + var2 ^ -662062104493824290L ^ -662062104493824290L);
                            var4 += 2;
                            continue;
                        }

                        if (var4 == 1415916703) {
                            var3 = -1606578525 + var2;
                            var3 = 1051828646 + var2 + -832586277 - -832586277;
                            continue;
                        }
                    }
                } else if (var4 > 213404605) {
                    if (var4 == 225730320) {
                        var3 = 1051828646 + var2 ^ -337149485 ^ -337149485;
                        continue;
                    }

                    if (var4 == 436263125) {
                        switch (this.id_0990.ordinal()) {
                            case 1:
                                var3 = -1200782009 + var2 + -1796908138 - -1796908138;

                                var4 -= 4;
                                continue;
                            case 2:
                                var3 = (int)(1180541300 + var2 ^ 2679022583556340206L ^ 2679022583556340206L);
                                var3 = 577176348 + var2;
                                var4++;
                                continue;
                            default:
                                var3 = Integer.reverse(Integer.reverse(142990966 + var2));

                                var4++;
                                continue;
                        }
                    }

                    if (var4 == 577176348) {
                        if (!(this.id_11637 instanceof Cls_391)) {
                            var3 = Integer.reverse(Integer.reverse(-399557970 + var2));
                            var3 = 1667680166 + var2;
                            var4 -= 3;
                        } else {
                            var3 = (int)(-1033820807 + var2 ^ 8238356267817433669L ^ 8238356267817433669L);
                            var4 += 4;
                        }
                        continue;
                    }
                } else {
                    if (var4 == 108756778) {
                        if (mc.interactionManager == null) {
                            var4 += 2;
                            var3 = Integer.reverse(Integer.reverse(2093881887 + var2));

                            var4 += 5;
                        } else {
                            var4 += 5;
                            var3 = -384470498 + var2 + 1014562897 - 1014562897;

                            var4 -= 3;
                        }
                        continue;
                    }

                    if (var4 == 142990966) {
                        this.id_11636 = false;
                        this.id_0990 = Cls_662.id_9983;

                        var4--;
                        var3 = Integer.reverse(Integer.reverse(-1029658440 + var2));
                        continue;
                    }

                    if (var4 == 213404605) {
                        var4 += 3;
                        var3 = (int)(1051828646 + var2 ^ 277717559004242712L ^ 277717559004242712L);

                        var4 -= 4;
                        continue;
                    }
                }
            } else if (var4 > -1200782009) {
                if (var4 > -802634129) {
                    if (var4 > -384470498) {
                        if (var4 == -61911414) {
                            var3 = 1815409986 + var2 + 1122217833 - 1122217833;

                            var3 = (int)(1051828646 + var2 ^ -1820867515377953390L ^ -1820867515377953390L);

                            var4 += 2;
                            continue;
                        }

                        if (var4 == -59721682) {
                            var4++;
                            var3 = 1051828646 + var2 + 1627160591 - 1627160591;
                            continue;
                        }
                    } else {
                        if (var4 == -437578496) {
                            var3 = Integer.reverse(Integer.reverse(1051828646 + var2));
                            var4 += 4;
                            continue;
                        }

                        if (var4 == -384470498) {
                            if (mc.player.getItemCooldownManager() == null) {
                                var4 += 3;
                                var3 = Integer.reverse(Integer.reverse(2093881887 + var2));

                                var4 += 4;
                            } else {
                                var3 = 436263125 + var2;
                                var4 -= 4;
                            }
                            continue;
                        }
                    }
                } else {
                    if (var4 == -1033820807) {
                        id_3873.id_11643(this.id_10539);
                        this.id_11642();

                        var3 = -1029658440 + var2 ^ 1236008393 ^ 1236008393;

                        var4++;
                        continue;
                    }

                    if (var4 == -1029658440) {
                        return;
                    }

                    if (var4 == -802634129) {
                        var4--;
                        var3 = 1051828646 + var2 + 141943060 - 141943060;
                        continue;
                    }
                }
            } else if (var4 > -1582832719) {
                if (var4 == -1559907971) {
                    this.id_11636 = false;
                    this.id_0990 = Cls_662.id_9983;
                    var3 = -1029658440 + var2 ^ 437065140 ^ 437065140;
                    continue;
                }

                if (var4 == -1383149992) {
                    var3 = 545621175 + var2 + -979830011 - -979830011;
                    var3 = (int)(1051828646 + var2 ^ -8038854531643792117L ^ -8038854531643792117L);
                    continue;
                }

                if (var4 == -1200782009) {
                    ((ClientPlayerInteractionManagerAccessor)mc.interactionManager).invokeSendSequencedPacket(mc.world, Cls_831::id_6442);
                    this.id_0990 = Cls_662.id_1386;
                    var3 = -1029658440 + var2 ^ 442274890 ^ 442274890;
                    var4 -= 2;
                    continue;
                }
            } else {
                if (var4 == -2078145878) {
                    if (mc.world != null) {
                        var3 = (int)(108756778 + var2 ^ 5672498476015841371L ^ 5672498476015841371L);
                    } else {
                        var3 = 2015715187 + var2 + -1568569146 - -1568569146;
                        var3 = -1559907971 + var2 ^ -1674961713 ^ -1674961713;
                    }
                    continue;
                }

                if (var4 == -1951318673) {
                    var4++;
                    var3 = Integer.reverse(Integer.reverse(1051828646 + var2));
                    continue;
                }

                if (var4 == -1582832719) {
                    var3 = 1780290970 + var2 + -823265675 - -823265675;

                    var4++;
                    var3 = 1051828646 + var2 ^ 1252785587 ^ 1252785587;
                    continue;
                }
            }

            var3 = (int)(1051828646 + var2 ^ 3783886903272711902L ^ 3783886903272711902L);
        }
    }

    private void id_11638(Cls_024 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_11636) {
            this.id_11641();
        }
    }

    private void id_11642() {
        this.id_11636 = false;
        this.id_0990 = Cls_662.id_9983;
        this.id_7852 = null;
        this.id_10539 = null;
        this.id_11637 = null;
    }

    private static String id_11640(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1519810664) + var2 ^ var5 * 1561773321) ^ id_7375) + id_11639);
        }

        return new String(var4);
    }

    private static Cls_177 id_11644() {
        return id_7043.id_11645();
    }

    private static ItemStack Cls_165(Cls_500 var0) {
        return var0.Cls_184();
    }

    private static Cls_391 id_6887() {
        return id_3873.id_11646();
    }

    private static String id_11647(String var0, String var1) {
        return var0.concat(var1);
    }

    private static Item id_10661(Cls_391 var0) {
        return var0.id_8401();
    }

    public void id_11648(Item var1) {
        if (mc.player != null && mc.world != null && mc.interactionManager != null && mc.currentScreen == null && !this.id_11636) {
            Cls_177 var2 = id_11644().id_3377(id_2824());
            Cls_500 var3 = var2.Cls_378(var1);
            if (var3 == null) {
                Moondlc.getInstance()
                    .getNotificationManager()
                    .id_0118(Cls_754.id_0120, id_11647("Item SpeedModule", "t Found"), "You need to have " + var1.getName().getString() + " in your inventory");
            } else if (!mc.player.getItemCooldownManager().isCoolingDown(Cls_165(var3))) {
                this.id_7852 = var1;
                this.id_10539 = id_3873.id_11646();
                this.id_11637 = var3;
                this.id_11636 = true;
                this.id_0990 = Cls_662.id_9984;
                this.id_8881.id_0237();
                if (var3 instanceof Cls_391 var4) {
                    if (id_10661(id_3873.id_11646()) != var1) {
                    }
                } else if ((Object)var3 instanceof id_4772 var5) {
                    Cls_391 var6 = id_3873.id_11646();
                    id_3873.id_5955(var5.Cls_649(), id_0590(var6));
                }
            }
        }
    }

    private static String[] utfuaa9f2i9p7(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
