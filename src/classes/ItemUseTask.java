package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

public class ItemUseTask implements ClientAccess {
    private Item item = null;
    private HotbarSlot hotbarSlot = null;
    private boolean id_11636 = false;
    private InventorySlot inventorySlot = null;
    private final Timer timer = new Timer();
    private ItemUseState idle = ItemUseState.IDLE;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_7375 = 619276747;
    private static final int id_11639 = -1516968709;

    public ItemUseTask() {
        Moondlc.getInstance().getEventManager().register(this);
    }

    private static Packet createPacket(int sequence) {
        return new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, sequence, mc.player.getYaw(), mc.player.getPitch());
    }

    private void updateIdle() {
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
                                HotbarSlot hotbarSlot = SlotActions.getHotbarSlot();
                                SlotActions.swap(this.inventorySlot.getScreenSlot(), this.hotbarSlot.getIndex());
                                this.reset();
                                var3 = -1498318693 + var2;
                                var3 = (int)(-1029658440 + var2 ^ -4428631138966377031L ^ -4428631138966377031L);
                                var4 += 5;
                                continue;
                            }

                            if (var4 == 2093881887) {
                                this.id_11636 = false;
                                this.idle = ItemUseState.IDLE;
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
                        switch (this.idle.ordinal()) {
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
                        if (!(this.inventorySlot instanceof HotbarSlot)) {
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
                        this.idle = ItemUseState.IDLE;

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
                        SlotActions.id_11643(this.hotbarSlot);
                        this.reset();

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
                    this.idle = ItemUseState.IDLE;
                    var3 = -1029658440 + var2 ^ 437065140 ^ 437065140;
                    continue;
                }

                if (var4 == -1383149992) {
                    var3 = 545621175 + var2 + -979830011 - -979830011;
                    var3 = (int)(1051828646 + var2 ^ -8038854531643792117L ^ -8038854531643792117L);
                    continue;
                }

                if (var4 == -1200782009) {
                    ((ClientPlayerInteractionManagerAccessor)mc.interactionManager).invokeSendSequencedPacket(mc.world, ItemUseTask::createPacket);
                    this.idle = ItemUseState.USED;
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

    private void onTick(TickEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.id_11636) {
            this.updateIdle();
        }
    }

    private void reset() {
        this.id_11636 = false;
        this.idle = ItemUseState.IDLE;
        this.item = null;
        this.hotbarSlot = null;
        this.inventorySlot = null;
    }

    public void id_11648(Item item) {
        if (mc.player != null && mc.world != null && mc.interactionManager != null && mc.currentScreen == null && !this.id_11636) {
            InventorySlots inventorySlots = SlotCollections.id_11645().computeInventorySlots(SlotCollections.getInventorySlots());
            InventorySlot inventorySlot = inventorySlots.computeInventorySlot(item);
            if (inventorySlot == null) {
                Moondlc.getInstance()
                    .getNotificationManager()
                    .addIslandNotification(NotificationType.DISABLED, "Item SpeedModulet Found", "You need to have " + item.getName().getString() + " in your inventory");
            } else if (!mc.player.getItemCooldownManager().isCoolingDown(inventorySlot.getStack())) {
                this.item = item;
                this.hotbarSlot = SlotActions.getHotbarSlot();
                this.inventorySlot = inventorySlot;
                this.id_11636 = true;
                this.idle = ItemUseState.SWAPPED;
                this.timer.reset();
                if (inventorySlot instanceof HotbarSlot hotbarSlot) {
                    if (SlotActions.getHotbarSlot().getItem() != item) {
                    }
                } else if ((Object)inventorySlot instanceof HandSlotProvider handSlotProvider) {
                    HotbarSlot hotbarSlot2 = SlotActions.getHotbarSlot();
                    SlotActions.swap(handSlotProvider.Cls_649(), hotbarSlot2.getIndex());
                }
            }
        }
    }
}
