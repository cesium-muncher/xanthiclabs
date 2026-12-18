package ssd.curve.xanthiclabs.classes;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.block.BlockState;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import ssd.curve.xanthiclabs.polymeritems.MaterialDataMap;
import ssd.curve.xanthiclabs.polymeritems.XanPolymerThings;

import java.util.HashMap;
import java.util.Map;

public class Miner {

    public static Map<MaterialDataMap, Integer> levelreqforores = new HashMap<>();

    /*
       mining values

       1: copper
       2: tin lead
       3: silver gold
       4: iron
       5: nickel (invar)
       6:
       7:
       8: aluminum
       9:
       10:titanium
       11:tungsten
       12:
       13:chromium
       14:uranium
       15:thorium
    */

    public static MaterialDataMap[] ore_gen_high = {
            XanPolymerThings.COPPER,
            XanPolymerThings.LEAD,
            XanPolymerThings.TIN
    };
    public static MaterialDataMap[] ore_gen_medium = {
            XanPolymerThings.COPPER,
            XanPolymerThings.LEAD,
            XanPolymerThings.TIN,
            XanPolymerThings.IRON,
            XanPolymerThings.NICKEL,
            XanPolymerThings.ALUMINUM,
    };
    public static MaterialDataMap[] ore_gen_deep = {
            XanPolymerThings.CHROMIUM,
            XanPolymerThings.TUNGSTEN,
            XanPolymerThings.TITANIUM,
            XanPolymerThings.URANIUM,
            XanPolymerThings.THORIUM,
            XanPolymerThings.ALUMINUM,
            XanPolymerThings.SILVER,
            XanPolymerThings.GOLD,
    };
    public static MaterialDataMap[] ore_gen_nether = {
            XanPolymerThings.GOLD,
            XanPolymerThings.TUNGSTEN,
            XanPolymerThings.TITANIUM,
            XanPolymerThings.THORIUM,
            XanPolymerThings.URANIUM,
    };

    public static void BreakDetect(BlockState block, BlockPos pos, PlayerEntity plr) {
        if (block.isIn(ConventionalBlockTags.STONES)) {

            CXPAtt.addCxp(plr, CXPAtt.cxp_miner, 1);
        }
        int plrlevel = CXPAtt.getActualLevel(CXPAtt.cxp_miner, plr);

        levelreqforores.forEach((mat, level) -> {
                    if (block.getBlock() == mat.ORE) {
                        if (plrlevel >= level) {
                            int plrtooltier = getToolTierTierIndexThing(plr.getMainHandStack().getItem());
                            if (plrtooltier >= mat.TOOL_TIER) {
                                int cxpgainforore = (int) (5 * Math.pow(1.1, level)) - 3;
                                CXPAtt.addCxp(plr, CXPAtt.cxp_miner, cxpgainforore);
                                ItemStack raw_items = new ItemStack(mat.RAW, (int)(Math.random() * 3) + 1);
                                ItemEntity raw_item_entity = new ItemEntity(plr.getEntityWorld(), pos.toCenterPos().x, pos.toCenterPos().y, pos.toCenterPos().z, raw_items);
                                raw_item_entity.setToDefaultPickupDelay();
                                plr.getEntityWorld().spawnEntity(raw_item_entity);
                            } else {
                                plr.sendMessage(Text.literal("This ore requires a stronger pickaxe to extract"), false);
                            }


                        } else {
                            plr.sendMessage(Text.literal("You are not high enough level to mine this ore! (Level " + level + ")"), false);

                        }


                    }

        });
    }
    public static int getToolTierTierIndexThing(Item i) {
        if (i == Items.WOODEN_PICKAXE) {
            return 1;
        }
        if (i == Items.STONE_PICKAXE) {
            return 2;
        }
        if (i == Items.COPPER_PICKAXE) {
            return 3;
        }
        if (i == Items.IRON_PICKAXE) {
            return 4;
        }
        if (i == Items.DIAMOND_PICKAXE) {
            return 5;
        }
        if (i == Items.NETHERITE_PICKAXE) {
            return 6;
        }
        return 0;
    }
}
