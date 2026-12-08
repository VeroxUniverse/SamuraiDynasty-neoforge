package net.veroxuniverse.samurai_dynasty.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ToolMaterial;
import net.veroxuniverse.samurai_dynasty.utils.ModTags;

public class ItemMaterialsRegistry {

    public static final ToolMaterial STEEL = new ToolMaterial(
            BlockTags.NEEDS_DIAMOND_TOOL, 1561, 12.0f, 5.0f, 12,
            ModTags.Items.STEEL_TOOL_MATERIALS);

    public static final ToolMaterial NETHERITE = new ToolMaterial(
            BlockTags.NEEDS_DIAMOND_TOOL, 2561, 12.0f, 5.0f, 25,
            ItemTags.NETHERITE_TOOL_MATERIALS);
}
