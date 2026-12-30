package ssd.curve.xanthiclabs.classes;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import ssd.curve.xanthiclabs.Xanthiclabs;
import ssd.curve.xanthiclabs.polymeritems.XanPolymerThings;

import java.util.HashMap;
import java.util.Map;

public class Blacksmith {

    /*

    level 1 = stone tools
    level 2 = copper tools and copper lanterns and such
    level 3 = copper armor and shields
    level 4 = alloying shit (bronze, pewter) and bronze tools
    level 5 = bronze armor
    level 6 = iron tools
    level 7 = iron armor
    level 8 = anvil for repairing items
    level 9 = invar tools
    level 10 = blast furnace and steel
    level 11 = steel armor
    level 12 = precision machinery (for tier 2 classes. tiny mechanisms, machine casings, etc.)
    level 13 = aluminum working (for tier 2 classes)
    level 14 = better alloying (stainless steel, eldritch pewter, black bronze)
    level 15 = steel anvil for even better and easier item repair

     */

    public static void registerRecipeLocks() {
        RecipeLockData.lockRecipe(Items.STONE_AXE, CXPAtt.cxp_blacksmith, 1);
        RecipeLockData.lockRecipe(Items.STONE_PICKAXE, CXPAtt.cxp_blacksmith, 1);
        RecipeLockData.lockRecipe(Items.STONE_SHOVEL, CXPAtt.cxp_blacksmith, 1);
        RecipeLockData.lockRecipe(Items.STONE_HOE, CXPAtt.cxp_blacksmith, 1);
        RecipeLockData.lockRecipe(Items.STONE_SWORD, CXPAtt.cxp_blacksmith, 1);
        RecipeLockData.lockRecipe(Items.STONE_SPEAR, CXPAtt.cxp_blacksmith, 1);
        RecipeLockData.lockRecipe(XanPolymerThings.TOOLHANDLE, CXPAtt.cxp_blacksmith, 1);

        RecipeLockData.lockRecipe(Items.COPPER_AXE, CXPAtt.cxp_blacksmith, 2);
        RecipeLockData.lockRecipe(Items.COPPER_PICKAXE, CXPAtt.cxp_blacksmith, 2);
        RecipeLockData.lockRecipe(Items.COPPER_SHOVEL, CXPAtt.cxp_blacksmith, 2);
        RecipeLockData.lockRecipe(Items.COPPER_HOE, CXPAtt.cxp_blacksmith, 2);
        RecipeLockData.lockRecipe(Items.COPPER_SWORD, CXPAtt.cxp_blacksmith, 2);
        RecipeLockData.lockRecipe(Items.COPPER_SPEAR, CXPAtt.cxp_blacksmith, 2);
        RecipeLockData.lockRecipe(XanPolymerThings.COPPER_PLATE, CXPAtt.cxp_blacksmith, 2);

        RecipeLockData.lockRecipe(Items.COPPER_BOOTS, CXPAtt.cxp_blacksmith, 3);
        RecipeLockData.lockRecipe(Items.COPPER_HELMET, CXPAtt.cxp_blacksmith, 3);
        RecipeLockData.lockRecipe(Items.COPPER_CHESTPLATE, CXPAtt.cxp_blacksmith, 3);
        RecipeLockData.lockRecipe(Items.COPPER_LEGGINGS, CXPAtt.cxp_blacksmith, 3);
        RecipeLockData.lockRecipe(Items.SHIELD, CXPAtt.cxp_blacksmith, 3);

        // alloy furnace
        // bronze tools

        // bronze armor

        RecipeLockData.lockRecipe(XanPolymerThings.CHAINMAIL, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.CHAINMAIL_BOOTS, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.CHAINMAIL_CHESTPLATE, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.CHAINMAIL_HELMET, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.CHAINMAIL_LEGGINGS, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.IRON_PICKAXE, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.IRON_AXE, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.IRON_SHOVEL, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.IRON_HOE, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.IRON_SWORD, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(Items.IRON_SPEAR, CXPAtt.cxp_blacksmith, 6);
        RecipeLockData.lockRecipe(XanPolymerThings.IRON_PLATE, CXPAtt.cxp_blacksmith, 6);

        RecipeLockData.lockRecipe(Items.IRON_CHESTPLATE, CXPAtt.cxp_blacksmith, 7);
        RecipeLockData.lockRecipe(Items.IRON_LEGGINGS, CXPAtt.cxp_blacksmith, 7);
        RecipeLockData.lockRecipe(Items.IRON_BOOTS, CXPAtt.cxp_blacksmith, 7);
        RecipeLockData.lockRecipe(Items.IRON_HELMET, CXPAtt.cxp_blacksmith, 7);

        RecipeLockData.lockRecipe(Items.ANVIL, CXPAtt.cxp_blacksmith, 8 );

        // invar tools

        RecipeLockData.lockRecipe(Items.BLAST_FURNACE, CXPAtt.cxp_blacksmith, 10);
        RecipeLockData.lockRecipe(Items.DIAMOND_PICKAXE, CXPAtt.cxp_blacksmith, 10);
        RecipeLockData.lockRecipe(Items.DIAMOND_AXE, CXPAtt.cxp_blacksmith, 10);
        RecipeLockData.lockRecipe(Items.DIAMOND_SHOVEL, CXPAtt.cxp_blacksmith, 10);
        RecipeLockData.lockRecipe(Items.DIAMOND_HOE, CXPAtt.cxp_blacksmith, 10);
        RecipeLockData.lockRecipe(Items.DIAMOND_SWORD, CXPAtt.cxp_blacksmith, 10);
        RecipeLockData.lockRecipe(Items.DIAMOND_SPEAR, CXPAtt.cxp_blacksmith, 10);
        RecipeLockData.lockRecipe(XanPolymerThings.STEEL_PLATE, CXPAtt.cxp_blacksmith, 10);

        RecipeLockData.lockRecipe(Items.DIAMOND_CHESTPLATE, CXPAtt.cxp_blacksmith, 11);
        RecipeLockData.lockRecipe(Items.DIAMOND_LEGGINGS, CXPAtt.cxp_blacksmith, 11);
        RecipeLockData.lockRecipe(Items.DIAMOND_HELMET, CXPAtt.cxp_blacksmith, 11);
        RecipeLockData.lockRecipe(Items.DIAMOND_BOOTS, CXPAtt.cxp_blacksmith, 11);

        // tier 2 class gizmos

        // aluminum tools

        // alloy furnace and doohickeys that come with it
        RecipeLockData.lockRecipe(XanPolymerThings.STAINLESS_PLATE, CXPAtt.cxp_blacksmith, 14);
        RecipeLockData.lockRecipe(XanPolymerThings.ELDPEWTER_PLATE, CXPAtt.cxp_blacksmith, 14);

        // steel anvil


    }
}
