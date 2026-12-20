package ssd.curve.xanthiclabs.classes;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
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
    level 7 = iron armor and various gadgets
    level 8 = invar tools
    level 9 = blast furnace and steel
    level 10 = precision machinery (for tier 2 classes. tiny mechanisms, machine casings, etc.)
    level 11 = better alloying (stainless steel, eldritch pewter, black bronze)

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
        RecipeLockData.lockRecipe(XanPolymerThings.COPPER_PLATE, CXPAtt.cxp_blacksmith, 1);
        RecipeLockData.lockRecipe(Items.COPPER_BOOTS, CXPAtt.cxp_blacksmith, 2);
        RecipeLockData.lockRecipe(Items.COPPER_HELMET, CXPAtt.cxp_blacksmith, 2);
        RecipeLockData.lockRecipe(Items.COPPER_CHESTPLATE, CXPAtt.cxp_blacksmith, 2);
        RecipeLockData.lockRecipe(Items.COPPER_LEGGINGS, CXPAtt.cxp_blacksmith, 2);


    }
}
