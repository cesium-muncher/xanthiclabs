package ssd.curve.xanthiclabs.polymeritems;

import eu.pb4.polymer.blocks.api.PolymerTexturedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import xyz.nucleoid.packettweaker.PacketContext;

public class STPBlock extends Block implements PolymerTexturedBlock {
    private final BlockState model;
    public STPBlock(Settings settings, BlockState pblock) {
        super(settings);
        this.model = pblock;
    }

    @Override
    public BlockState getPolymerBlockState(BlockState state, PacketContext context) {
        return this.model;
    }
}
