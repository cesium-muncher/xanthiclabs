package ssd.curve.xanthiclabs.classes.miner;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import ssd.curve.xanthiclabs.classes.CXPAtt;

public class Miner {
    public static void BreakDetect(BlockState block, BlockPos pos, PlayerEntity plr) {
        if (block.isIn(ConventionalBlockTags.STONES)) {

            CXPAtt.addCxp(plr, CXPAtt.cxp_miner, 1);
        }
    }
}
