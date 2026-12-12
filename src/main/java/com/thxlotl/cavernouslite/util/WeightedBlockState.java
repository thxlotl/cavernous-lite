package com.thxlotl.cavernouslite.util;

import net.minecraft.world.level.block.state.BlockState;

public class WeightedBlockState {
    public BlockState state;
    public int weight;

    public WeightedBlockState(BlockState state, int weight) {
        this.state = state;
        this.weight = weight;
    }
    public WeightedBlockState(BlockState state) {
        this.state = state;
        this.weight = 1;
    }

    // Easy creation
    public static WeightedBlockState of(BlockState state, int weight) {
        return new WeightedBlockState(state, weight);
    }
    // Creation with default weight (1)
    public static WeightedBlockState of(BlockState state) {
        return new WeightedBlockState(state, 1);
    }
}
