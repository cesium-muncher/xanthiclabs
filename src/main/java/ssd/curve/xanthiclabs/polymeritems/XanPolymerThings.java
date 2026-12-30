package ssd.curve.xanthiclabs.polymeritems;

import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.blocks.api.PolymerBlockModel;
import eu.pb4.polymer.blocks.api.PolymerBlockResourceUtils;
import eu.pb4.polymer.core.api.block.SimplePolymerBlock;
import eu.pb4.polymer.core.api.item.PolymerBlockItem;
import eu.pb4.polymer.core.api.item.PolymerItem;
import eu.pb4.polymer.core.api.item.SimplePolymerItem;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import ssd.curve.xanthiclabs.Xanthiclabs;
import ssd.curve.xanthiclabs.classes.Miner;


public class XanPolymerThings {



    private static Item registerItem(String name, Item.Settings settings) {
        Identifier id = Identifier.of(Xanthiclabs.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        PolymerItem i = Registry.register(Registries.ITEM, key, new SimplePolymerItem(settings.registryKey(key)));

        return (Item) i;
    }

    private static Block registerBlock(String name, AbstractBlock.Settings s) {
        Identifier id = Identifier.of(Xanthiclabs.MOD_ID, name);
        RegistryKey<Block> regkey = RegistryKey.of(RegistryKeys.BLOCK, id);
        Identifier modelid = Identifier.of(Xanthiclabs.MOD_ID, "block/" +name);
        PolymerBlockModel model = PolymerBlockModel.of(modelid);
        BlockState requestedstate =  PolymerBlockResourceUtils.requestBlock(BlockModelType.FULL_BLOCK, model);
        STPBlock block = Registry.register(Registries.BLOCK, regkey, new STPBlock(s, requestedstate));



        RegistryKey<Item> itemkey = RegistryKey.of(RegistryKeys.ITEM, id);
        PolymerBlockItem blockitem = Registry.register(Registries.ITEM, itemkey, new PolymerBlockItem(block, new Item.Settings().registryKey(itemkey).useBlockPrefixedTranslationKey()));



        return block;
    }
    private static Block registerBlockNoCmodel(String name, AbstractBlock.Settings s, Block blockbase) {
        Identifier id = Identifier.of(Xanthiclabs.MOD_ID, name);
        RegistryKey<Block> regkey = RegistryKey.of(RegistryKeys.BLOCK, id);
        SimplePolymerBlock block = Registry.register(Registries.BLOCK, regkey, new SimplePolymerBlock(s, blockbase));



        RegistryKey<Item> itemkey = RegistryKey.of(RegistryKeys.ITEM, id);
        PolymerBlockItem blockitem = Registry.register(Registries.ITEM, itemkey, new PolymerBlockItem(block, new Item.Settings().registryKey(itemkey).useBlockPrefixedTranslationKey()));



        return block;
    }




    public static MaterialDataMap registerNaturalMetal(String name, int orelevel, int tooltier) {
        MaterialDataMap material = new MaterialDataMap(name);
        material.INGOT = registerItem(name + "_ingot", new Item.Settings());
        material.RAW = registerItem("raw_" + name, new Item.Settings());
        material.ORE = registerBlock(name + "_ore", Blocks.IRON_ORE.getSettings());

        Miner.levelreqforores.put(material, orelevel);
        material.TOOL_TIER = tooltier;
        return material;
    }
    public static MaterialDataMap registerNaturalMetal(String name) {
        return registerNaturalMetal(name, 1, 1);
    }
    public static MaterialDataMap registerAlloy(String name) {
        MaterialDataMap material = new MaterialDataMap(name);
        material.INGOT = registerItem(name + "_ingot", new Item.Settings());
        //material.RAW = registerItem("raw_" + name, new Item.Settings());
        //material.ORE = registerBlock(name + "_ore", Blocks.IRON_ORE.getSettings());
        return material;
    }



    public static final MaterialDataMap LEAD = registerNaturalMetal("lead", 2, 2);
    public static final MaterialDataMap SILVER = registerNaturalMetal("silver", 3, 2);
    public static final MaterialDataMap TIN = registerNaturalMetal("tin", 2, 3);
    public static final MaterialDataMap ALUMINUM = registerNaturalMetal("aluminum", 8, 4);
    public static final MaterialDataMap TUNGSTEN = registerNaturalMetal("tungsten", 11,5);
    public static final MaterialDataMap TITANIUM = registerNaturalMetal("titanium", 10, 5);
    public static final MaterialDataMap NICKEL = registerNaturalMetal("nickel", 5, 4);
    public static final MaterialDataMap CHROMIUM = registerNaturalMetal("chromium", 13, 4);
    public static final MaterialDataMap URANIUM = registerNaturalMetal("uranium", 14, 6);
    public static final MaterialDataMap THORIUM = registerNaturalMetal("thorium", 15, 6);

    public static final MaterialDataMap BRONZE = registerAlloy("bronze");
    public static final MaterialDataMap STEEL = registerAlloy("steel");
    public static final MaterialDataMap PEWTER = registerAlloy("pewter");
    public static final MaterialDataMap SOLDERING = registerAlloy("soldering_alloy");
    public static final MaterialDataMap INVAR = registerAlloy("invar");
    public static final MaterialDataMap U235 = registerAlloy("uranium_235");
    public static final MaterialDataMap U238 = registerAlloy("uranium_238");
    public static final MaterialDataMap ELDPEWTER = registerAlloy("eldritch_pewter");
    public static final MaterialDataMap BLACKBRONZE = registerAlloy("black_bronze");
    public static final MaterialDataMap STAINLESS = registerAlloy("stainless_steel");

    public static final MaterialDataMap COPPER = new MaterialDataMap("copper", Items.COPPER_INGOT, Items.RAW_COPPER, Blocks.COPPER_ORE, 2);
    public static final MaterialDataMap IRON = new MaterialDataMap("iron", Items.IRON_INGOT, Items.RAW_IRON, Blocks.IRON_ORE, 3);
    public static final MaterialDataMap GOLD = new MaterialDataMap("gold", Items.GOLD_INGOT, Items.RAW_GOLD, Blocks.GOLD_ORE, 4);
    public static final MaterialDataMap COAL = new MaterialDataMap("coal", Items.COAL, Items.COAL, Blocks.COAL_ORE, 2);




    public static final Item COPPER_PLATE = registerItem("copper_plate", new Item.Settings());
    public static final Item IRON_PLATE = registerItem("iron_plate", new Item.Settings());
    public static final Item BRONZE_PLATE = registerItem("bronze_plate", new Item.Settings());
    public static final Item INVAR_PLATE = registerItem("invar_plate", new Item.Settings());
    public static final Item STEEL_PLATE = registerItem("steel_plate", new Item.Settings());
    public static final Item STAINLESS_PLATE = registerItem("stainless_steel_plate", new Item.Settings());
    public static final Item ELDPEWTER_PLATE = registerItem("eldritch_pewter_plate", new Item.Settings());


    public static final Item TOOLHANDLE = registerItem("tool_handle", new Item.Settings());
    public static final Item CHAINMAIL = registerItem("chainmail", new Item.Settings());



    /*
    xeeh mazing
    anyway, heres uhhh....
    rock representations
    js remove all the recipes for these
     */

    public static void register() {
        Miner.levelreqforores.put(COPPER, 1);
        Miner.levelreqforores.put(IRON, 4);
        Miner.levelreqforores.put(GOLD, 3);
        Miner.levelreqforores.put(COAL, 0);



    }
}
