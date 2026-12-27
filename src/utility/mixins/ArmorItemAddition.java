package us.movy.moondlc.utility.mixins;

import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentType;

public interface ArmorItemAddition {
    EquipmentType moondlc$getType();

    ArmorMaterial moondlc$getMaterial();
}
