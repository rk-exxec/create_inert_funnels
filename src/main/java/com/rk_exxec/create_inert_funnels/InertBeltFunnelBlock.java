package com.rk_exxec.create_inert_funnels;

import com.simibubi.create.content.logistics.funnel.BeltFunnelBlock;
import com.simibubi.create.content.logistics.funnel.FunnelBlock;
import com.simibubi.create.foundation.block.IBE;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class InertBeltFunnelBlock extends BeltFunnelBlock implements IAbstractInertFunnelBlock {
	public InertBeltFunnelBlock(BlockEntry<? extends FunnelBlock> parent, BlockBehaviour.Properties p_i48377_1_) {
        super(parent, p_i48377_1_);
    }

    @Override
    public void tick(BlockState state, ServerLevel worldIn, BlockPos pos, RandomSource r) {
//        if(state.getOptionalValue(POWERED).orElse(false))
//            worldIn.setBlock(pos, state.setValue(POWERED, false), Block.UPDATE_NONE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockState stateForPlacement = super.getStateForPlacement(ctx);
        return stateForPlacement.setValue(POWERED, false);
    }
}