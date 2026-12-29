package com.rk_exxec.create_inert_funnels;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.logistics.funnel.AndesiteFunnelBlock;
import com.simibubi.create.content.logistics.funnel.BeltFunnelBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;


public class InertAndesiteFunnelBlock extends AndesiteFunnelBlock implements IAbstractInertFunnelBlock {
    public InertAndesiteFunnelBlock(BlockBehaviour.Properties p_i48415_1_) {
        super(p_i48415_1_);
    }

    @Override
    public BlockState getEquivalentBeltFunnel(BlockGetter world, BlockPos pos, BlockState state) {
        Direction facing = getFunnelFacing(state);
        return InertBlocks.ANDESITE_BELT_FUNNEL_INERT.getDefaultState()
                .setValue(BeltFunnelBlock.HORIZONTAL_FACING, facing)
                .setValue(POWERED, false);
    }

    @Override
    protected boolean canInsertIntoFunnel(BlockState state) {
        return !state.getValue(EXTRACTING);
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
