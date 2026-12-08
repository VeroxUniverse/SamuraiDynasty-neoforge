package net.veroxuniverse.samurai_dynasty.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class ESWeaponItem extends Item {

    protected final ToolMaterial material;

    public ESWeaponItem(ToolMaterial tier, Properties properties) {
        super(properties);
        this.material = tier;
    }

    public ToolMaterial getMaterial() {
        return this.material;
    }
}
