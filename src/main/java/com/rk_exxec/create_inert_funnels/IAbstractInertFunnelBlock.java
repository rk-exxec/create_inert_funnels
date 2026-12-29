package com.rk_exxec.create_inert_funnels;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public interface IAbstractInertFunnelBlock {
    default void tick(BlockState state, ServerLevel worldIn, BlockPos pos, RandomSource r){
        if(state.getOptionalValue(BlockStateProperties.POWERED).orElse(false))
            worldIn.setBlock(pos, state.setValue(BlockStateProperties.POWERED, false), Block.UPDATE_NONE);
    }
}
