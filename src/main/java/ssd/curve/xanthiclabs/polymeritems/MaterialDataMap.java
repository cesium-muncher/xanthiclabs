package ssd.curve.xanthiclabs.polymeritems;

import eu.pb4.polymer.core.api.item.PolymerBlockItem;
import eu.pb4.polymer.core.api.item.PolymerItem;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;

public class MaterialDataMap {
    public Item INGOT;
    public Item RAW;
    public Block ORE;
    public String NAME;
    public int TOOL_TIER;

    public MaterialDataMap(String name) {
        this.NAME = name;
    }

    public  MaterialDataMap(String name, Item ing, Item raw, Block ore, int tt) {
        this.NAME = name;
        this.RAW = raw;
        this.INGOT = ing;
        this.ORE = ore;
        this.TOOL_TIER = tt;
    }
}
