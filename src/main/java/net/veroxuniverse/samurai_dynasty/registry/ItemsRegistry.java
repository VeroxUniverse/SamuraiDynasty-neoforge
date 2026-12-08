package net.veroxuniverse.samurai_dynasty.registry;

import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.curios.MaskCurioItem;
import net.veroxuniverse.samurai_dynasty.curios.MaskKind;
import net.veroxuniverse.samurai_dynasty.entity.ModEntityTypes;
import net.veroxuniverse.samurai_dynasty.item.*;
import net.veroxuniverse.samurai_dynasty.item.armor.*;
import net.veroxuniverse.samurai_dynasty.item.special.SpecialWeaponItem;
import net.veroxuniverse.samurai_dynasty.item.special.SpecialWeaponKind;
import net.veroxuniverse.samurai_dynasty.item.special.TenguYumiItem;
import net.veroxuniverse.samurai_dynasty.utils.ModTags;

public class ItemsRegistry {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SamuraiDynastyMod.MOD_ID);
    public static final DeferredRegister.Items ITEMS_BUILDING = DeferredRegister.createItems(SamuraiDynastyMod.MOD_ID);

    public static final DeferredItem<Item> DUO_BOSS_TEST_WAND = ITEMS.registerItem("duo_boss_test_wand",
            p -> new DuoBossSpawnerItem(p),
            p -> p.stacksTo(1));

    public static final DeferredHolder<Item, NetheriteSamuraiArmorItem> NETHERITE_SAMURAI_HELMET = ITEMS.registerItem("netherite_samurai_helmet",
            p -> new NetheriteSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorType.HELMET, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorType.HELMET).fireResistant());
    public static final DeferredHolder<Item, NetheriteSamuraiArmorItem> NETHERITE_SAMURAI_CHESTPLATE = ITEMS.registerItem("netherite_samurai_chestplate",
            p -> new NetheriteSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorType.CHESTPLATE, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorType.CHESTPLATE).fireResistant());
    public static final DeferredHolder<Item, NetheriteSamuraiArmorItem> NETHERITE_SAMURAI_LEGGINGS = ITEMS.registerItem("netherite_samurai_leggings",
            p -> new NetheriteSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorType.LEGGINGS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorType.LEGGINGS).fireResistant());
    public static final DeferredHolder<Item, NetheriteSamuraiArmorItem> NETHERITE_SAMURAI_BOOTS = ITEMS.registerItem("netherite_samurai_boots",
            p -> new NetheriteSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorType.BOOTS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorType.BOOTS).fireResistant());

    public static final DeferredHolder<Item, SteelSamuraiArmorItem> STEEL_SAMURAI_HELMET = ITEMS.registerItem("steel_samurai_helmet",
            p -> new SteelSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.HELMET, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.HELMET));
    public static final DeferredHolder<Item, SteelSamuraiArmorItem> STEEL_SAMURAI_CHESTPLATE = ITEMS.registerItem("steel_samurai_chestplate",
            p -> new SteelSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.CHESTPLATE, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.CHESTPLATE));
    public static final DeferredHolder<Item, SteelSamuraiArmorItem> STEEL_SAMURAI_LEGGINGS = ITEMS.registerItem("steel_samurai_leggings",
            p -> new SteelSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.LEGGINGS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.LEGGINGS));
    public static final DeferredHolder<Item, SteelSamuraiArmorItem> STEEL_SAMURAI_BOOTS = ITEMS.registerItem("steel_samurai_boots",
            p -> new SteelSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.BOOTS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.BOOTS));

    public static final DeferredHolder<Item, LightSamuraiArmorItem> LIGHT_SAMURAI_HELMET = ITEMS.registerItem("light_samurai_helmet",
            p -> new LightSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorType.HELMET, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorType.HELMET));
    public static final DeferredHolder<Item, LightSamuraiArmorItem> LIGHT_SAMURAI_CHESTPLATE = ITEMS.registerItem("light_samurai_chestplate",
            p -> new LightSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorType.CHESTPLATE, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorType.CHESTPLATE));
    public static final DeferredHolder<Item, LightSamuraiArmorItem> LIGHT_SAMURAI_LEGGINGS = ITEMS.registerItem("light_samurai_leggings",
            p -> new LightSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorType.LEGGINGS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorType.LEGGINGS));
    public static final DeferredHolder<Item, LightSamuraiArmorItem> LIGHT_SAMURAI_BOOTS = ITEMS.registerItem("light_samurai_boots",
            p -> new LightSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorType.BOOTS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorType.BOOTS));

    public static final DeferredHolder<Item, MasterSamuraiArmorItem> MASTER_SAMURAI_HELMET = ITEMS.registerItem("master_samurai_helmet",
            p -> new MasterSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorType.HELMET, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorType.HELMET).fireResistant());
    public static final DeferredHolder<Item, MasterSamuraiArmorItem> MASTER_SAMURAI_CHESTPLATE = ITEMS.registerItem("master_samurai_chestplate",
            p -> new MasterSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorType.CHESTPLATE, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorType.CHESTPLATE).fireResistant());
    public static final DeferredHolder<Item, MasterSamuraiArmorItem> MASTER_SAMURAI_LEGGINGS = ITEMS.registerItem("master_samurai_leggings",
            p -> new MasterSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorType.LEGGINGS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorType.LEGGINGS).fireResistant());
    public static final DeferredHolder<Item, MasterSamuraiArmorItem> MASTER_SAMURAI_BOOTS = ITEMS.registerItem("master_samurai_boots",
            p -> new MasterSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorType.BOOTS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorType.BOOTS).fireResistant());

    public static final DeferredHolder<Item, RaijinSamuraiArmorItem> RAIJIN_SAMURAI_HELMET = ITEMS.registerItem("raijin_samurai_helmet",
            p -> new RaijinSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorType.HELMET, p),
            p -> ArmorMaterialsRegistry.unbreakableArmor(p, ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorType.HELMET));
    public static final DeferredHolder<Item, RaijinSamuraiArmorItem> RAIJIN_SAMURAI_CHESTPLATE = ITEMS.registerItem("raijin_samurai_chestplate",
            p -> new RaijinSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorType.CHESTPLATE, p),
            p -> ArmorMaterialsRegistry.unbreakableArmor(p, ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorType.CHESTPLATE));
    public static final DeferredHolder<Item, RaijinSamuraiArmorItem> RAIJIN_SAMURAI_LEGGINGS = ITEMS.registerItem("raijin_samurai_leggings",
            p -> new RaijinSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorType.LEGGINGS, p),
            p -> ArmorMaterialsRegistry.unbreakableArmor(p, ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorType.LEGGINGS));
    public static final DeferredHolder<Item, RaijinSamuraiArmorItem> RAIJIN_SAMURAI_BOOTS = ITEMS.registerItem("raijin_samurai_boots",
            p -> new RaijinSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorType.BOOTS, p),
            p -> ArmorMaterialsRegistry.unbreakableArmor(p, ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorType.BOOTS));

    public static final DeferredHolder<Item, SteelArmorItem> STEEL_HELMET = ITEMS.registerItem("steel_helmet",
            p -> new SteelArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.HELMET, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.HELMET));
    public static final DeferredHolder<Item, SteelArmorItem> STEEL_CHESTPLATE = ITEMS.registerItem("steel_chestplate",
            p -> new SteelArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.CHESTPLATE, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.CHESTPLATE));
    public static final DeferredHolder<Item, SteelArmorItem> STEEL_LEGGINGS = ITEMS.registerItem("steel_leggings",
            p -> new SteelArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.LEGGINGS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.LEGGINGS));
    public static final DeferredHolder<Item, SteelArmorItem> STEEL_BOOTS = ITEMS.registerItem("steel_boots",
            p -> new SteelArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.BOOTS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorType.BOOTS));
    
    public static final DeferredHolder<Item, SteelNinjaArmorItem> STEEL_NINJA_HELMET = ITEMS.registerItem("steel_ninja_helmet",
            p -> new SteelNinjaArmorItem(ArmorMaterialsRegistry.NINJA_STEEL, ArmorType.HELMET, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.NINJA_STEEL, ArmorType.HELMET));
    public static final DeferredHolder<Item, SteelNinjaArmorItem>  STEEL_NINJA_CHESTPLATE = ITEMS.registerItem("steel_ninja_chestplate",
            p -> new SteelNinjaArmorItem(ArmorMaterialsRegistry.NINJA_STEEL, ArmorType.CHESTPLATE, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.NINJA_STEEL, ArmorType.CHESTPLATE));
    public static final DeferredHolder<Item, SteelNinjaArmorItem>  STEEL_NINJA_BOOTS = ITEMS.registerItem("steel_ninja_boots",
            p -> new SteelNinjaArmorItem(ArmorMaterialsRegistry.NINJA_STEEL, ArmorType.BOOTS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.NINJA_STEEL, ArmorType.BOOTS));

    public static final DeferredHolder<Item, NetheriteNinjaArmorItem> NETHERITE_NINJA_HELMET = ITEMS.registerItem("netherite_ninja_helmet",
            p -> new NetheriteNinjaArmorItem(ArmorMaterialsRegistry.NINJA_NETHERITE, ArmorType.HELMET, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.NINJA_NETHERITE, ArmorType.HELMET).fireResistant());
    public static final DeferredHolder<Item, NetheriteNinjaArmorItem> NETHERITE_NINJA_CHESTPLATE = ITEMS.registerItem("netherite_ninja_chestplate",
            p -> new NetheriteNinjaArmorItem(ArmorMaterialsRegistry.NINJA_NETHERITE, ArmorType.CHESTPLATE, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.NINJA_NETHERITE, ArmorType.CHESTPLATE).fireResistant());
    public static final DeferredHolder<Item, NetheriteNinjaArmorItem> NETHERITE_NINJA_BOOTS = ITEMS.registerItem("netherite_ninja_boots",
            p -> new NetheriteNinjaArmorItem(ArmorMaterialsRegistry.NINJA_NETHERITE, ArmorType.BOOTS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.NINJA_NETHERITE, ArmorType.BOOTS).fireResistant());

    public static final DeferredHolder<Item, SteelNinjaArmorItem> NINJA_LEGGINGS = ITEMS.registerItem("ninja_leggings",
            p -> new SteelNinjaArmorItem(ArmorMaterialsRegistry.CLOTH, ArmorType.LEGGINGS, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.CLOTH, ArmorType.LEGGINGS));


    public static final DeferredHolder<Item, KimonoArmorItem> KIMONO = ITEMS.registerItem("kimono",
            p -> new KimonoArmorItem(ArmorMaterialsRegistry.CLOTH, ArmorType.CHESTPLATE, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.CLOTH, ArmorType.CHESTPLATE));

    public static final DeferredHolder<Item, StrawHatArmorItem> STRAW_HAT = ITEMS.registerItem("straw_hat",
            p -> new StrawHatArmorItem(ArmorMaterialsRegistry.STRAW, ArmorType.HELMET, p),
            p -> p.humanoidArmor(ArmorMaterialsRegistry.STRAW, ArmorType.HELMET));

    public static final DeferredItem<Item> ONI_MASK = ITEMS.registerItem("oni_mask",
            p -> new MaskCurioItem(MaskKind.ONI_MENPO, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> ONI_MASK_RED = ITEMS.registerItem("oni_mask_red",
            p -> new MaskCurioItem(MaskKind.ONI_MENPO, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> ONI_MASK_WHITE = ITEMS.registerItem("oni_mask_white",
            p -> new MaskCurioItem(MaskKind.ONI_MENPO, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> ONI_MASK_BLUE = ITEMS.registerItem("oni_mask_blue",
            p -> new MaskCurioItem(MaskKind.ONI_MENPO, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> ONI_FACE_MASK = ITEMS.registerItem("oni_face_mask",
            p -> new MaskCurioItem(MaskKind.ONI, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> ONI_FACE_MASK_BLACK = ITEMS.registerItem("oni_face_mask_black",
            p -> new MaskCurioItem(MaskKind.ONI, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> ONI_FACE_MASK_WHITE = ITEMS.registerItem("oni_face_mask_white",
            p -> new MaskCurioItem(MaskKind.ONI, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> ONI_FACE_MASK_BLUE = ITEMS.registerItem("oni_face_mask_blue",
            p -> new MaskCurioItem(MaskKind.ONI, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> KITSUNE_MASK = ITEMS.registerItem("kitsune_mask",
            p -> new MaskCurioItem(MaskKind.KITSUNE, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> KITSUNE_MASK_RED = ITEMS.registerItem("kitsune_mask_red",
            p -> new MaskCurioItem(MaskKind.KITSUNE, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> KITSUNE_MASK_BLACK = ITEMS.registerItem("kitsune_mask_black",
            p -> new MaskCurioItem(MaskKind.KITSUNE, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> KITSUNE_MASK_BLUE = ITEMS.registerItem("kitsune_mask_blue",
            p -> new MaskCurioItem(MaskKind.KITSUNE, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> TENGU_MASK = ITEMS.registerItem("tengu_mask",
            p -> new MaskCurioItem(MaskKind.TENGU, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> TENGU_MASK_BLACK = ITEMS.registerItem("tengu_mask_black",
            p -> new MaskCurioItem(MaskKind.TENGU, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> TENGU_MASK_WHITE = ITEMS.registerItem("tengu_mask_white",
            p -> new MaskCurioItem(MaskKind.TENGU, p),
            p -> p.fireResistant().stacksTo(1));
    public static final DeferredItem<Item> TENGU_MASK_BLUE = ITEMS.registerItem("tengu_mask_blue",
            p -> new MaskCurioItem(MaskKind.TENGU, p),
            p -> p.fireResistant().stacksTo(1));

    public static final DeferredItem<Item> KNIVE_HANDLE = ITEMS.registerItem("knive_handle",
            p -> new Item(p));
    public static final DeferredItem<Item> KATANA_HANDLE = ITEMS.registerItem("katana_handle",
            p -> new Item(p));
    public static final DeferredItem<Item> SPEAR_HANDLE = ITEMS.registerItem("spear_handle",
            p -> new Item(p));

    public static final DeferredItem<Item> KATANA = ITEMS.registerItem("katana",
            p -> new KatanaItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, 1, -2.0f));
    public static final DeferredItem<Item> WAKIZASHI = ITEMS.registerItem("wakizashi",
            p -> new WakizashiItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, 0, -1.7f));
    public static final DeferredItem<Item> NAGINATA = ITEMS.registerItem("naginata",
            p -> new NaginataItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, 1, -2.7f));
    public static final DeferredItem<Item> NAGAMAKI = ITEMS.registerItem("nagamaki",
            p -> new NagamakiItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, 1, -2.6f));
    public static final DeferredItem<Item> SHUKO = ITEMS.registerItem("shuko",
            p -> new TekkoKagiItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, -2, -1.5f));
    public static final DeferredItem<Item> TETSUBO = ITEMS.registerItem("tetsubo",
            p -> new TetsuboItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, 6, -3.4f));
    public static final DeferredItem<Item> ODACHI = ITEMS.registerItem("odachi",
            p -> new OdachiItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, 2, -2.4f));
    public static final DeferredItem<Item> TONBUKIRI = ITEMS.registerItem("tonbukiri",
            p -> new TonbukiriItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, 1, -2.7f));
    public static final DeferredItem<Item> KAMAYARI = ITEMS.registerItem("kamayari",
            p -> new KamayariItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, 1, -2.6f));
    public static final DeferredItem<Item> KUNAI = ITEMS.registerItem("kunai",
            p -> new KunaiItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, -2, -2.0f));
    public static final DeferredItem<Item> KAMA = ITEMS.registerItem("kama",
            p -> new Item(p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, -2, -1.5f));
    public static final DeferredItem<Item> SAI = ITEMS.registerItem("sai",
            p -> new Item(p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, -2, -1.5f));
    public static final DeferredItem<Item> MASAKARI = ITEMS.registerItem("masakari",
            p -> new MasakariItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, -2, -1.5f));
    public static final DeferredItem<Item> KABUTOWARI = ITEMS.registerItem("kabutowari",
            p -> new KabutowariItem(ItemMaterialsRegistry.STEEL, p),
            p -> p.sword(ItemMaterialsRegistry.STEEL, -2, -1.5f));

    public static final DeferredItem<Item> SHURIKEN = ITEMS.registerItem("shuriken",
            p -> new ShurikenItem(p),
            p -> p.stacksTo(16));

    public static final DeferredItem<Item> KATANA_NETHERITE = ITEMS.registerItem("katana_netherite",
            p -> new KatanaNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 2, -2.0f).fireResistant());
    public static final DeferredItem<Item> WAKIZASHI_NETHERITE = ITEMS.registerItem("wakizashi_netherite",
            p -> new WakizashiNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 1, -1.7f).fireResistant());

    public static final DeferredItem<Item> ODACHI_ONI = ITEMS.registerItem("odachi_oni",
            p -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, p, SpecialWeaponKind.ONI),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 3, -2.4f).rarity(Rarity.RARE).fireResistant());
    public static final DeferredItem<Item> KATANA_KITSUNE = ITEMS.registerItem("katana_kitsune",
            p -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, p, SpecialWeaponKind.KITSUNE),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 2, -2.0f).rarity(Rarity.RARE).fireResistant());
    public static final DeferredItem<Item> KATANA_KITSUNE_BLUE = ITEMS.registerItem("katana_kitsune_blue",
            p -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, p, SpecialWeaponKind.KITSUNE_BLUE),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 2, -2.0f).rarity(Rarity.RARE).fireResistant());
    public static final DeferredItem<Item> NAGAMAKI_ONIBI = ITEMS.registerItem("nagamaki_onibi",
            p -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, p, SpecialWeaponKind.ONIBI),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 2, -2.6f).rarity(Rarity.RARE).fireResistant());
    public static final DeferredItem<Item> KAMA_AKANAME = ITEMS.registerItem("kama_akaname",
            p -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, p, SpecialWeaponKind.AKANAME),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, -1, -1.5f).rarity(Rarity.RARE).fireResistant());
    public static final DeferredItem<Item> SAI_JOROGUMO = ITEMS.registerItem("sai_jorogumo",
            p -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, p, SpecialWeaponKind.JOROGUMO),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, -1, -1.5f).rarity(Rarity.RARE).fireResistant());

    public static final DeferredItem<Item> NAGINATA_NETHERITE = ITEMS.registerItem("naginata_netherite",
            p -> new NaginataNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 2, -2.7f).fireResistant());
    public static final DeferredItem<Item> NAGAMAKI_NETHERITE = ITEMS.registerItem("nagamaki_netherite",
            p -> new NagamakiNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 2, -2.6f).fireResistant());
    public static final DeferredItem<Item> SHUKO_NETHERITE = ITEMS.registerItem("shuko_netherite",
            p -> new TekkoKagiNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, -1, -1.5f).fireResistant());
    public static final DeferredItem<Item> TETSUBO_NETHERITE = ITEMS.registerItem("tetsubo_netherite",
            p -> new TetsuboNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 8, -3.4f).fireResistant());
    public static final DeferredItem<Item> ODACHI_NETHERITE = ITEMS.registerItem("odachi_netherite",
            p -> new OdachiNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 3, -2.4f).fireResistant());
    public static final DeferredItem<Item> TONBUKIRI_NETHERITE = ITEMS.registerItem("tonbukiri_netherite",
            p -> new TonbukiriNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 2, -2.7f).fireResistant());
    public static final DeferredItem<Item> KAMAYARI_NETHERITE = ITEMS.registerItem("kamayari_netherite",
            p -> new KamayariNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, 2, -2.6f).fireResistant());
    public static final DeferredItem<Item> KUNAI_NETHERITE = ITEMS.registerItem("kunai_netherite",
            p -> new NetheriteKunaiItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, -1, -2.0f).fireResistant());
    public static final DeferredItem<Item> KAMA_NETHERITE = ITEMS.registerItem("kama_netherite",
            p -> new Item(p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, -1, -1.5f).fireResistant());
    public static final DeferredItem<Item> SAI_NETHERITE = ITEMS.registerItem("sai_netherite",
            p -> new Item(p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, -1, -1.5f).fireResistant());
    public static final DeferredItem<Item> MASAKARI_NETHERITE = ITEMS.registerItem("masakari_netherite",
            p -> new MasakariNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, -1, -1.5f).fireResistant());
    public static final DeferredItem<Item> KABUTOWARI_NETHERITE = ITEMS.registerItem("kabutowari_netherite",
            p -> new KabutowariNetheriteItem(ItemMaterialsRegistry.NETHERITE, p),
            p -> p.sword(ItemMaterialsRegistry.NETHERITE, -1, -1.5f).fireResistant());

    public static final DeferredItem<Item> YUMI = ITEMS.registerItem("yumi",
            p -> new YumiBow(p),
            p -> p.durability(930).enchantable(1));
    public static final DeferredItem<Item> YUMI_TENGU = ITEMS.registerItem("yumi_tengu",
            p -> new TenguYumiItem(p),
            p -> p.durability(1240).rarity(Rarity.RARE).enchantable(1));

    public static final DeferredItem<Item> AKANAME_SPAWN_EGG = ITEMS.registerItem("akaname_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.AKANAME.get()));
    public static final DeferredItem<Item> ENENRA_SPAWN_EGG = ITEMS.registerItem("enenra_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.ENENRA.get()));
    public static final DeferredItem<Item> ONI_SPAWN_EGG = ITEMS.registerItem("oni_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.ONI.get()));
    public static final DeferredItem<Item> TENGU_SPAWN_EGG = ITEMS.registerItem("tengu_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.TENGU.get()));
    public static final DeferredItem<Item> KITSUNE_SPAWN_EGG = ITEMS.registerItem("kitsune_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.KITSUNE.get()));

    public static final DeferredItem<Item> KITSUNE_SMALL_SPAWN_EGG = ITEMS.registerItem("kitsune_small_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.TWOTAILED.get()));
    public static final DeferredItem<Item> STORM_CRYSTAL = ITEMS.registerItem("storm_crystal",
            p -> new StormCrystalItem(p),
            p -> p.rarity(Rarity.RARE).stacksTo(16));
    public static final DeferredItem<Item> KODAMA_SPAWN_EGG = ITEMS.registerItem("kodama_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.KODAMA.get()));
    public static final DeferredItem<Item> ONIBI_SPAWN_EGG = ITEMS.registerItem("onibi_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.ONIBI.get()));
    public static final DeferredItem<Item> JOROGUMO_SPAWN_EGG = ITEMS.registerItem("jorogumo_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.JOROGUMO.get()));

    public static final DeferredItem<Item> KOMAINU_SPAWN_EGG = ITEMS.registerItem("komainu_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.KOMAINU.get()));

    public static final DeferredItem<Item> TANUKI_SPAWN_EGG = ITEMS.registerItem("tanuki_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.TANUKI.get()));

    public static final DeferredItem<Item> KAWAUSO_SPAWN_EGG = ITEMS.registerItem("kawauso_spawn_egg",
            SpawnEggItem::new,
            p -> p.spawnEgg(ModEntityTypes.KAWAUSO.get()));

    public static final DeferredItem<Item> JADE = ITEMS.registerItem("jade",
            p -> new Item(p));
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.registerItem("steel_ingot",
            p -> new Item(p));
    public static final DeferredItem<Item> STEEL_NUGGET = ITEMS.registerItem("steel_nugget",
            p -> new Item(p));

    public static final DeferredItem<Item> KITSUNE_HIDE = ITEMS.registerItem("kitsune_hide",
            p -> new Item(p));

    public static final DeferredItem<Item> KITSUNE_TAIL = ITEMS.registerItem("kitsune_tail",
            p -> new Item(p));

    public static final DeferredItem<Item> AKANAME_TONGUE = ITEMS.registerItem("akaname_tongue",
            p -> new Item(p));

    public static final DeferredItem<Item> SPIRIT_FLAME = ITEMS.registerItem("spirit_flame",
            p -> new Item(p));

    public static final DeferredItem<Item> JOROGUMO_EYE = ITEMS.registerItem("jorogumo_eye",
            p -> new Item(p));

    public static final DeferredItem<Item> ONI_HORN = ITEMS.registerItem("oni_horn",
            p -> new Item(p));
    public static final DeferredItem<Item> TENGU_FEATHER = ITEMS.registerItem("tengu_feather",
            p -> new Item(p));

    public static final DeferredItem<Item> STORM_KEY = ITEMS.registerItem("storm_key",
            p -> new StormKeyItem(p),
            p -> p.stacksTo(16).rarity(Rarity.EPIC));

    public static final DeferredItem<Item> CLOTH = ITEMS.registerItem("cloth",
            p -> new Item(p));

    public static final DeferredItem<Item> LOTUS_BANNER_PATTERN = ITEMS.registerItem("lotus_banner_pattern",
            p -> new Item(p),
            p -> p.stacksTo(1).delayedComponent(DataComponents.PROVIDES_BANNER_PATTERNS, context -> context.getOrThrow(ModTags.LOTUS_PATTERN_ITEM)));

    public static final DeferredItem<Item> SPIRIT_UPGRADE_SMITHING_TEMEPLATE = ITEMS.registerItem("spirit_upgrade_smithing_template",
            p -> new Item(p));

    public static final DeferredItem<Item> CLOUD_BUCKET = ITEMS_BUILDING.registerItem("cloud_bucket",
            p -> new SolidBucketItem(BlocksRegistry.CLOUD.get(), SoundEvents.BUCKET_EMPTY_POWDER_SNOW,p),
            p -> p.stacksTo(1).useItemDescriptionPrefix());


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
    public static void registerBuilding(IEventBus eventBus) {
        ITEMS_BUILDING.register(eventBus);
    }

    public static Item.Properties getItemProperties() {
        return new Item.Properties();
    }
}
