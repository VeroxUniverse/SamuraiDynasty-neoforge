package net.veroxuniverse.samurai_dynasty.registry;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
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

    public static final DeferredItem<Item> DUO_BOSS_TEST_WAND = ITEMS.register("duo_boss_test_wand",
            () -> new DuoBossSpawnerItem(new Item.Properties().stacksTo(1)));

    public static final DeferredHolder<Item, NetheriteSamuraiArmorItem> NETHERITE_SAMURAI_HELMET = ITEMS.register("netherite_samurai_helmet",
            () -> new NetheriteSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(37)).fireResistant()));
    public static final DeferredHolder<Item, NetheriteSamuraiArmorItem> NETHERITE_SAMURAI_CHESTPLATE = ITEMS.register("netherite_samurai_chestplate",
            () -> new NetheriteSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(37)).fireResistant()));
    public static final DeferredHolder<Item, NetheriteSamuraiArmorItem> NETHERITE_SAMURAI_LEGGINGS = ITEMS.register("netherite_samurai_leggings",
            () -> new NetheriteSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(37)).fireResistant()));
    public static final DeferredHolder<Item, NetheriteSamuraiArmorItem> NETHERITE_SAMURAI_BOOTS = ITEMS.register("netherite_samurai_boots",
            () -> new NetheriteSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_NETHERITE, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(37)).fireResistant()));

    public static final DeferredHolder<Item, SteelSamuraiArmorItem> STEEL_SAMURAI_HELMET = ITEMS.register("steel_samurai_helmet",
            () -> new SteelSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(33))));
    public static final DeferredHolder<Item, SteelSamuraiArmorItem> STEEL_SAMURAI_CHESTPLATE = ITEMS.register("steel_samurai_chestplate",
            () -> new SteelSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(33))));
    public static final DeferredHolder<Item, SteelSamuraiArmorItem> STEEL_SAMURAI_LEGGINGS = ITEMS.register("steel_samurai_leggings",
            () -> new SteelSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(33))));
    public static final DeferredHolder<Item, SteelSamuraiArmorItem> STEEL_SAMURAI_BOOTS = ITEMS.register("steel_samurai_boots",
            () -> new SteelSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(33))));

    public static final DeferredHolder<Item, LightSamuraiArmorItem> LIGHT_SAMURAI_HELMET = ITEMS.register("light_samurai_helmet",
            () -> new LightSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(26))));
    public static final DeferredHolder<Item, LightSamuraiArmorItem> LIGHT_SAMURAI_CHESTPLATE = ITEMS.register("light_samurai_chestplate",
            () -> new LightSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(26))));
    public static final DeferredHolder<Item, LightSamuraiArmorItem> LIGHT_SAMURAI_LEGGINGS = ITEMS.register("light_samurai_leggings",
            () -> new LightSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(26))));
    public static final DeferredHolder<Item, LightSamuraiArmorItem> LIGHT_SAMURAI_BOOTS = ITEMS.register("light_samurai_boots",
            () -> new LightSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RONIN, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(26))));

    public static final DeferredHolder<Item, MasterSamuraiArmorItem> MASTER_SAMURAI_HELMET = ITEMS.register("master_samurai_helmet",
            () -> new MasterSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(43)).fireResistant()));
    public static final DeferredHolder<Item, MasterSamuraiArmorItem> MASTER_SAMURAI_CHESTPLATE = ITEMS.register("master_samurai_chestplate",
            () -> new MasterSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(43)).fireResistant()));
    public static final DeferredHolder<Item, MasterSamuraiArmorItem> MASTER_SAMURAI_LEGGINGS = ITEMS.register("master_samurai_leggings",
            () -> new MasterSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(43)).fireResistant()));
    public static final DeferredHolder<Item, MasterSamuraiArmorItem> MASTER_SAMURAI_BOOTS = ITEMS.register("master_samurai_boots",
            () -> new MasterSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_GHOST, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(43)).fireResistant()));

    public static final DeferredHolder<Item, RaijinSamuraiArmorItem> RAIJIN_SAMURAI_HELMET = ITEMS.register("raijin_samurai_helmet",
            () -> new RaijinSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final DeferredHolder<Item, RaijinSamuraiArmorItem> RAIJIN_SAMURAI_CHESTPLATE = ITEMS.register("raijin_samurai_chestplate",
            () -> new RaijinSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final DeferredHolder<Item, RaijinSamuraiArmorItem> RAIJIN_SAMURAI_LEGGINGS = ITEMS.register("raijin_samurai_leggings",
            () -> new RaijinSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final DeferredHolder<Item, RaijinSamuraiArmorItem> RAIJIN_SAMURAI_BOOTS = ITEMS.register("raijin_samurai_boots",
            () -> new RaijinSamuraiArmorItem(ArmorMaterialsRegistry.SAMURAI_RAIJIN, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final DeferredHolder<Item, SteelArmorItem> STEEL_HELMET = ITEMS.register("steel_helmet",
            () -> new SteelArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(33))));
    public static final DeferredHolder<Item, SteelArmorItem> STEEL_CHESTPLATE = ITEMS.register("steel_chestplate",
            () -> new SteelArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(33))));
    public static final DeferredHolder<Item, SteelArmorItem> STEEL_LEGGINGS = ITEMS.register("steel_leggings",
            () -> new SteelArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(33))));
    public static final DeferredHolder<Item, SteelArmorItem> STEEL_BOOTS = ITEMS.register("steel_boots",
            () -> new SteelArmorItem(ArmorMaterialsRegistry.SAMURAI_STEEL, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(33))));
    
    public static final DeferredHolder<Item, SteelNinjaArmorItem> STEEL_NINJA_HELMET = ITEMS.register("steel_ninja_helmet",
            () -> new SteelNinjaArmorItem(ArmorMaterialsRegistry.NINJA_STEEL, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(33))));
    public static final DeferredHolder<Item, SteelNinjaArmorItem>  STEEL_NINJA_CHESTPLATE = ITEMS.register("steel_ninja_chestplate",
            () -> new SteelNinjaArmorItem(ArmorMaterialsRegistry.NINJA_STEEL, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(33))));
    public static final DeferredHolder<Item, SteelNinjaArmorItem>  STEEL_NINJA_BOOTS = ITEMS.register("steel_ninja_boots",
            () -> new SteelNinjaArmorItem(ArmorMaterialsRegistry.NINJA_STEEL, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(33))));

    public static final DeferredHolder<Item, NetheriteNinjaArmorItem> NETHERITE_NINJA_HELMET = ITEMS.register("netherite_ninja_helmet",
            () -> new NetheriteNinjaArmorItem(ArmorMaterialsRegistry.NINJA_NETHERITE, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(37)).fireResistant()));
    public static final DeferredHolder<Item, NetheriteNinjaArmorItem> NETHERITE_NINJA_CHESTPLATE = ITEMS.register("netherite_ninja_chestplate",
            () -> new NetheriteNinjaArmorItem(ArmorMaterialsRegistry.NINJA_NETHERITE, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(37)).fireResistant()));
    public static final DeferredHolder<Item, NetheriteNinjaArmorItem> NETHERITE_NINJA_BOOTS = ITEMS.register("netherite_ninja_boots",
            () -> new NetheriteNinjaArmorItem(ArmorMaterialsRegistry.NINJA_NETHERITE, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(37)).fireResistant()));

    public static final DeferredHolder<Item, SteelNinjaArmorItem> NINJA_LEGGINGS = ITEMS.register("ninja_leggings",
            () -> new SteelNinjaArmorItem(ArmorMaterialsRegistry.CLOTH, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(26))));


    public static final DeferredHolder<Item, KimonoArmorItem> KIMONO = ITEMS.register("kimono",
            () -> new KimonoArmorItem(ArmorMaterialsRegistry.CLOTH, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(26))));

    public static final DeferredHolder<Item, StrawHatArmorItem> STRAW_HAT = ITEMS.register("straw_hat",
            () -> new StrawHatArmorItem(ArmorMaterialsRegistry.STRAW, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(15))));

    public static final DeferredItem<Item> ONI_MASK = ITEMS.register("oni_mask",
            () -> new MaskCurioItem(MaskKind.ONI_MENPO, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> ONI_MASK_RED = ITEMS.register("oni_mask_red",
            () -> new MaskCurioItem(MaskKind.ONI_MENPO, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> ONI_MASK_WHITE = ITEMS.register("oni_mask_white",
            () -> new MaskCurioItem(MaskKind.ONI_MENPO, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> ONI_MASK_BLUE = ITEMS.register("oni_mask_blue",
            () -> new MaskCurioItem(MaskKind.ONI_MENPO, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> ONI_FACE_MASK = ITEMS.register("oni_face_mask",
            () -> new MaskCurioItem(MaskKind.ONI, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> ONI_FACE_MASK_BLACK = ITEMS.register("oni_face_mask_black",
            () -> new MaskCurioItem(MaskKind.ONI, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> ONI_FACE_MASK_WHITE = ITEMS.register("oni_face_mask_white",
            () -> new MaskCurioItem(MaskKind.ONI, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> ONI_FACE_MASK_BLUE = ITEMS.register("oni_face_mask_blue",
            () -> new MaskCurioItem(MaskKind.ONI, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> KITSUNE_MASK = ITEMS.register("kitsune_mask",
            () -> new MaskCurioItem(MaskKind.KITSUNE, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> KITSUNE_MASK_RED = ITEMS.register("kitsune_mask_red",
            () -> new MaskCurioItem(MaskKind.KITSUNE, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> KITSUNE_MASK_BLACK = ITEMS.register("kitsune_mask_black",
            () -> new MaskCurioItem(MaskKind.KITSUNE, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> KITSUNE_MASK_BLUE = ITEMS.register("kitsune_mask_blue",
            () -> new MaskCurioItem(MaskKind.KITSUNE, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> TENGU_MASK = ITEMS.register("tengu_mask",
            () -> new MaskCurioItem(MaskKind.TENGU, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> TENGU_MASK_BLACK = ITEMS.register("tengu_mask_black",
            () -> new MaskCurioItem(MaskKind.TENGU, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> TENGU_MASK_WHITE = ITEMS.register("tengu_mask_white",
            () -> new MaskCurioItem(MaskKind.TENGU, new Item.Properties().fireResistant().stacksTo(1)));
    public static final DeferredItem<Item> TENGU_MASK_BLUE = ITEMS.register("tengu_mask_blue",
            () -> new MaskCurioItem(MaskKind.TENGU, new Item.Properties().fireResistant().stacksTo(1)));

    public static final DeferredItem<Item> KNIVE_HANDLE = ITEMS.register("knive_handle",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> KATANA_HANDLE = ITEMS.register("katana_handle",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPEAR_HANDLE = ITEMS.register("spear_handle",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> KATANA = ITEMS.register("katana",
            () -> new KatanaItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL, 1,-2.0f))));
    public static final DeferredItem<Item> WAKIZASHI = ITEMS.register("wakizashi",
            () -> new WakizashiItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,0,-1.7f))));
    public static final DeferredItem<Item> NAGINATA = ITEMS.register("naginata",
            () -> new NaginataItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,1,-2.7f))));
    public static final DeferredItem<Item> NAGAMAKI = ITEMS.register("nagamaki",
            () -> new NagamakiItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,1,-2.6f))));
    public static final DeferredItem<Item> SHUKO = ITEMS.register("shuko",
            () -> new TekkoKagiItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,-2,-1.5f))));
    public static final DeferredItem<Item> TETSUBO = ITEMS.register("tetsubo",
            () -> new TetsuboItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,6,-3.4f))));
    public static final DeferredItem<Item> ODACHI = ITEMS.register("odachi",
            () -> new OdachiItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,2,-2.4f))));
    public static final DeferredItem<Item> TONBUKIRI = ITEMS.register("tonbukiri",
            () -> new TonbukiriItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,1,-2.7f))));
    public static final DeferredItem<Item> KAMAYARI = ITEMS.register("kamayari",
            () -> new KamayariItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,1,-2.6f))));
    public static final DeferredItem<Item> KUNAI = ITEMS.register("kunai",
            () -> new KunaiItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,-2,-2.0f))));
    public static final DeferredItem<Item> KAMA = ITEMS.register("kama",
            () -> new SwordItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,-2,-1.5f))));
    public static final DeferredItem<Item> SAI = ITEMS.register("sai",
            () -> new SwordItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,-2,-1.5f))));
    public static final DeferredItem<Item> MASAKARI = ITEMS.register("masakari",
            () -> new MasakariItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,-2,-1.5f))));
    public static final DeferredItem<Item> KABUTOWARI = ITEMS.register("kabutowari",
            () -> new KabutowariItem(ItemMaterialsRegistry.STEEL, new Item.Properties().
                    attributes(SwordItem.createAttributes(ItemMaterialsRegistry.STEEL,-2,-1.5f))));

    public static final DeferredItem<Item> SHURIKEN = ITEMS.register("shuriken",
            () -> new ShurikenItem(new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> KATANA_NETHERITE = ITEMS.register("katana_netherite",
            () -> new KatanaNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE,2 , -2.0f)).fireResistant()));
    public static final DeferredItem<Item> WAKIZASHI_NETHERITE = ITEMS.register("wakizashi_netherite",
            () -> new WakizashiNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, 1, -1.7f)).fireResistant()));

    public static final DeferredItem<Item> ODACHI_ONI = ITEMS.register("odachi_oni",
            () -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, 3, -2.4f)).rarity(Rarity.RARE).fireResistant(), SpecialWeaponKind.ONI));
    public static final DeferredItem<Item> KATANA_KITSUNE = ITEMS.register("katana_kitsune",
            () -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, 2, -2.0f)).rarity(Rarity.RARE).fireResistant(), SpecialWeaponKind.KITSUNE));
    public static final DeferredItem<Item> KATANA_KITSUNE_BLUE = ITEMS.register("katana_kitsune_blue",
            () -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, 2, -2.0f)).rarity(Rarity.RARE).fireResistant(), SpecialWeaponKind.KITSUNE_BLUE));
    public static final DeferredItem<Item> NAGAMAKI_ONIBI = ITEMS.register("nagamaki_onibi",
            () -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, 2, -2.6f)).rarity(Rarity.RARE).fireResistant(), SpecialWeaponKind.ONIBI));
    public static final DeferredItem<Item> KAMA_AKANAME = ITEMS.register("kama_akaname",
            () -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, -1, -1.5f)).rarity(Rarity.RARE).fireResistant(), SpecialWeaponKind.AKANAME));
    public static final DeferredItem<Item> SAI_JOROGUMO = ITEMS.register("sai_jorogumo",
            () -> new SpecialWeaponItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, -1, -1.5f)).rarity(Rarity.RARE).fireResistant(), SpecialWeaponKind.JOROGUMO));

    public static final DeferredItem<Item> NAGINATA_NETHERITE = ITEMS.register("naginata_netherite",
            () -> new NaginataNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, 2, -2.7f)).fireResistant()));
    public static final DeferredItem<Item> NAGAMAKI_NETHERITE = ITEMS.register("nagamaki_netherite",
            () -> new NagamakiNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, 2, -2.6f)).fireResistant()));
    public static final DeferredItem<Item> SHUKO_NETHERITE = ITEMS.register("shuko_netherite",
            () -> new TekkoKagiNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, -1, -1.5f)).fireResistant()));
    public static final DeferredItem<Item> TETSUBO_NETHERITE = ITEMS.register("tetsubo_netherite",
            () -> new TetsuboNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, 8,-3.4f)).fireResistant()));
    public static final DeferredItem<Item> ODACHI_NETHERITE = ITEMS.register("odachi_netherite",
            () -> new OdachiNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE,3,-2.4f)).fireResistant()));
    public static final DeferredItem<Item> TONBUKIRI_NETHERITE = ITEMS.register("tonbukiri_netherite",
            () -> new TonbukiriNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE,2,-2.7f)).fireResistant()));
    public static final DeferredItem<Item> KAMAYARI_NETHERITE = ITEMS.register("kamayari_netherite",
            () -> new KamayariNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, 2,-2.6f)).fireResistant()));
    public static final DeferredItem<Item> KUNAI_NETHERITE = ITEMS.register("kunai_netherite",
            () -> new NetheriteKunaiItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, -1,-2.0f)).fireResistant()));
    public static final DeferredItem<Item> KAMA_NETHERITE = ITEMS.register("kama_netherite",
            () -> new SwordItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, -1, -1.5f)).fireResistant()));
    public static final DeferredItem<Item> SAI_NETHERITE = ITEMS.register("sai_netherite",
            () -> new SwordItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, -1, -1.5f)).fireResistant()));
    public static final DeferredItem<Item> MASAKARI_NETHERITE = ITEMS.register("masakari_netherite",
            () -> new MasakariNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, -1, -1.5f)).fireResistant()));
    public static final DeferredItem<Item> KABUTOWARI_NETHERITE = ITEMS.register("kabutowari_netherite",
            () -> new KabutowariNetheriteItem(ItemMaterialsRegistry.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ItemMaterialsRegistry.NETHERITE, -1, -1.5f)).fireResistant()));

    public static final DeferredItem<Item> YUMI = ITEMS.register("yumi",
            () -> new YumiBow(new Item.Properties().durability(930)));
    public static final DeferredItem<Item> YUMI_TENGU = ITEMS.register("yumi_tengu",
            () -> new TenguYumiItem(new Item.Properties().durability(1240).rarity(Rarity.RARE)));

    public static final DeferredItem<Item> AKANAME_SPAWN_EGG = ITEMS.register("akaname_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.AKANAME, 0x212422, 0x3E5A4C,
                    new Item.Properties()));
    public static final DeferredItem<Item> ENENRA_SPAWN_EGG = ITEMS.register("enenra_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.ENENRA, 0x201F1E, 0x5E5A57,
                    new Item.Properties()));
    public static final DeferredItem<Item> ONI_SPAWN_EGG = ITEMS.register("oni_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.ONI, 0x6E192F, 0x29262D,
                    new Item.Properties()));
    public static final DeferredItem<Item> TENGU_SPAWN_EGG = ITEMS.register("tengu_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.TENGU, 0x7A1530, 0xC9BDB0,
                    new Item.Properties()));
    public static final DeferredItem<Item> KITSUNE_SPAWN_EGG = ITEMS.register("kitsune_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.KITSUNE, 0xD8C1B4, 0xC22E4F,
                    new Item.Properties()));

    public static final DeferredItem<Item> KITSUNE_SMALL_SPAWN_EGG = ITEMS.register("kitsune_small_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.TWOTAILED, 0xDAC3B3, 0xA22440,
                    new Item.Properties()));
    public static final DeferredItem<Item> STORM_CRYSTAL = ITEMS.register("storm_crystal",
            () -> new StormCrystalItem(new Item.Properties().rarity(Rarity.RARE).stacksTo(16)));
    public static final DeferredItem<Item> KODAMA_SPAWN_EGG = ITEMS.register("kodama_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.KODAMA, 0x9FE8CF, 0x2FCF8A,
                    new Item.Properties()));
    public static final DeferredItem<Item> ONIBI_SPAWN_EGG = ITEMS.register("onibi_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.ONIBI, 0xB5FEF7, 0x04C4F7,
                    new Item.Properties()));
    public static final DeferredItem<Item> JOROGUMO_SPAWN_EGG = ITEMS.register("jorogumo_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.JOROGUMO, 0x1D2221, 0x4E3A63,
                    new Item.Properties()));

    public static final DeferredItem<Item> KOMAINU_SPAWN_EGG = ITEMS.register("komainu_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.KOMAINU, 0x8BB59A, 0xFF892F,
                    new Item.Properties()));

    public static final DeferredItem<Item> TANUKI_SPAWN_EGG = ITEMS.register("tanuki_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.TANUKI, 0x3C2F29, 0xC5A56D,
                    new Item.Properties()));

    public static final DeferredItem<Item> KAWAUSO_SPAWN_EGG = ITEMS.register("kawauso_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.KAWAUSO, 0x533723, 0x00D5BA,
                    new Item.Properties()));

    public static final DeferredItem<Item> JADE = ITEMS.register("jade",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.register("steel_ingot",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_NUGGET = ITEMS.register("steel_nugget",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> KITSUNE_HIDE = ITEMS.register("kitsune_hide",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> KITSUNE_TAIL = ITEMS.register("kitsune_tail",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> AKANAME_TONGUE = ITEMS.register("akaname_tongue",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SPIRIT_FLAME = ITEMS.register("spirit_flame",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> JOROGUMO_EYE = ITEMS.register("jorogumo_eye",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ONI_HORN = ITEMS.register("oni_horn",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TENGU_FEATHER = ITEMS.register("tengu_feather",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> STORM_KEY = ITEMS.register("storm_key",
            () -> new StormKeyItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> CLOTH = ITEMS.register("cloth",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> LOTUS_BANNER_PATTERN = ITEMS.register("lotus_banner_pattern",
            () -> new BannerPatternItem(ModTags.LOTUS_PATTERN_ITEM, new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> SPIRIT_UPGRADE_SMITHING_TEMEPLATE = ITEMS.register("spirit_upgrade_smithing_template",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> CLOUD_BUCKET = ITEMS_BUILDING.register("cloud_bucket",
            () -> new SolidBucketItem(BlocksRegistry.CLOUD.get(), SoundEvents.BUCKET_EMPTY_POWDER_SNOW,new Item.Properties().stacksTo(1)));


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
